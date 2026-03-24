#!/bin/sh
# ----------------------------------------------------------------------------
# Licensed to the Apache Software Foundation (ASF) under one
# or more contributor license agreements. See the NOTICE file
# distributed with this work for additional information
# regarding copyright ownership. The ASF licenses this file
# to you under the Apache License, Version 2.0 (the
# "License"); you may not use this file except in compliance
# with the License. You may obtain a copy of the License at
#
#    https://www.apache.org/licenses/LICENSE-2.0
#
# Unless required by applicable law or agreed to in writing,
# software distributed under the License is distributed on an
# "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY
# KIND, either express or implied. See the License for the
# specific language governing permissions and limitations
# under the License.
# ----------------------------------------------------------------------------

set -euf

BASE_DIR=$(CDPATH= cd -- "$(dirname -- "$0")" && pwd)
WRAPPER_PROPERTIES="$BASE_DIR/.mvn/wrapper/maven-wrapper.properties"

if [ ! -f "$WRAPPER_PROPERTIES" ]; then
  echo "Could not locate .mvn/wrapper/maven-wrapper.properties" >&2
  exit 1
fi

DISTRIBUTION_URL=$(grep '^distributionUrl=' "$WRAPPER_PROPERTIES" | sed 's/^distributionUrl=//')
if [ -z "$DISTRIBUTION_URL" ]; then
  echo "distributionUrl is missing in maven-wrapper.properties" >&2
  exit 1
fi

DIST_DIR="${HOME}/.m2/wrapper/dists/apache-maven"
ARCHIVE="/tmp/apache-maven-wrapper-bin.zip"
mkdir -p "$DIST_DIR"

if command -v curl >/dev/null 2>&1; then
  curl -fsSL "$DISTRIBUTION_URL" -o "$ARCHIVE"
elif command -v wget >/dev/null 2>&1; then
  wget -q "$DISTRIBUTION_URL" -O "$ARCHIVE"
else
  echo "curl or wget is required to download Maven." >&2
  exit 1
fi

if command -v unzip >/dev/null 2>&1; then
  unzip -qo "$ARCHIVE" -d "$DIST_DIR"
else
  echo "unzip is required to extract Maven." >&2
  exit 1
fi

MAVEN_DIR=$(find "$DIST_DIR" -maxdepth 1 -type d -name "apache-maven-*" | head -n 1)
if [ -z "${MAVEN_DIR:-}" ]; then
  echo "Maven extraction failed: no apache-maven-* directory found." >&2
  exit 1
fi

exec "$MAVEN_DIR/bin/mvn" "$@"
