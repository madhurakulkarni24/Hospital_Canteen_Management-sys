@REM ----------------------------------------------------------------------------
@REM Licensed to the Apache Software Foundation (ASF) under one
@REM or more contributor license agreements.  See the NOTICE file
@REM distributed with this work for additional information
@REM regarding copyright ownership.  The ASF licenses this file
@REM to you under the Apache License, Version 2.0 (the
@REM "License"); you may not use this file except in compliance
@REM with the License.  You may obtain a copy of the License at
@REM
@REM    https://www.apache.org/licenses/LICENSE-2.0
@REM
@REM Unless required by applicable law or agreed to in writing,
@REM software distributed under the License is distributed on an
@REM "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY
@REM KIND, either express or implied.  See the License for the
@REM specific language governing permissions and limitations
@REM under the License.
@REM ----------------------------------------------------------------------------

@IF "%__MVNW_ARGV__%"=="" (SET __MVNW_ARGV__=%*)
@SET __MVNW_CMD__=
@SET __MVNW_ERROR__=
@SET __MVNW_PSMODULEP_SAVE=%PSModulePath%
@SET PSModulePath=

@for %%a in ("%~dp0.") do @set __MVNW_BASE_DIR__=%%~fa
@set __MVNW_VERBOSE__=
@set __MVNW_DEBUG__=
@set __MVNW_DOWNLOAD_URL__=
@set __MVNW_DOWNLOAD_USER__=
@set __MVNW_DOWNLOAD_PASSWORD__=
@set __MVNW_REPOURL__=
@set __MVNW_USERNAME__=
@set __MVNW_PASSWORD__=
@set __MVNW_CURL__=
@set __MVNW_WGET__=
@set __MVNW_OPENSSL__=
@set __MVNW_TAR__=

@if not exist "%__MVNW_BASE_DIR__%\.mvn\wrapper\maven-wrapper.properties" goto error
@for /F "usebackq tokens=1,* delims==" %%A in ("%__MVNW_BASE_DIR__%\.mvn\wrapper\maven-wrapper.properties") do (
  @if "%%A"=="distributionUrl" set __MVNW_DOWNLOAD_URL__=%%B
)

@if "%__MVNW_DOWNLOAD_URL__%"=="" goto error

where java >nul 2>nul
if errorlevel 1 (
  echo Error: JAVA_HOME is not set and no 'java' command could be found in your PATH. 1>&2
  exit /b 1
)

set "__MVNW_MAVEN_HOME__=%USERPROFILE%\.m2\wrapper\dists\apache-maven"
if not exist "%__MVNW_MAVEN_HOME__%" mkdir "%__MVNW_MAVEN_HOME__%" >nul 2>nul

set "__MVNW_ARCHIVE__=%TEMP%\apache-maven-wrapper-bin.zip"

powershell -NoProfile -ExecutionPolicy Bypass -Command "& { [Net.ServicePointManager]::SecurityProtocol = [Net.SecurityProtocolType]::Tls12; Invoke-WebRequest -Uri '%__MVNW_DOWNLOAD_URL__%' -OutFile '%__MVNW_ARCHIVE__%' }"
if errorlevel 1 (
  echo Failed to download Maven distribution from %__MVNW_DOWNLOAD_URL__% 1>&2
  exit /b 1
)

powershell -NoProfile -ExecutionPolicy Bypass -Command "& { Expand-Archive -Path '%__MVNW_ARCHIVE__%' -DestinationPath '%__MVNW_MAVEN_HOME__%' -Force }"
if errorlevel 1 (
  echo Failed to extract Maven archive. 1>&2
  exit /b 1
)

for /d %%D in ("%__MVNW_MAVEN_HOME__%\apache-maven-*") do set "__MVNW_EXTRACTED__=%%~fD"
if "%__MVNW_EXTRACTED__%"=="" (
  echo Maven extraction failed: no apache-maven-* directory found. 1>&2
  exit /b 1
)

"%__MVNW_EXTRACTED__%\bin\mvn.cmd" %__MVNW_ARGV__%
exit /b %ERRORLEVEL%

:error
echo Could not locate .mvn/wrapper/maven-wrapper.properties 1>&2
exit /b 1
