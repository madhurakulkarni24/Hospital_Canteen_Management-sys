# How to Run on Windows (JDK + Eclipse + Maven Wrapper)

This guide helps you run the project on Windows without installing Maven globally.

## 1) Install JDK 17

Install any JDK 17 distribution (Temurin, Oracle, etc.).

After install, note your JDK path, for example:
- `C:\Program Files\Eclipse Adoptium\jdk-17.0.12.7-hotspot`

## 2) Set JAVA_HOME and PATH (PowerShell)

Open **PowerShell as Administrator** and run:

```powershell
[Environment]::SetEnvironmentVariable("JAVA_HOME", "C:\Program Files\Eclipse Adoptium\jdk-17.0.12.7-hotspot", "Machine")
[Environment]::SetEnvironmentVariable("Path", $env:Path + ";%JAVA_HOME%\bin", "Machine")
```

Close and reopen terminal, then verify:

```powershell
java -version
javac -version
```

If both commands show version `17.x`, Java is configured.

## 3) Update MySQL configuration

Edit:
- `src/main/resources/application.properties`

Set your DB credentials:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/hospital_canteen_db?createDatabaseIfNotExist=true
spring.datasource.username=root
spring.datasource.password=your_mysql_password
```

## 4) Import in Eclipse

1. Open Eclipse
2. Go to `File -> Import -> Maven -> Existing Maven Projects`
3. Select root folder:
   - `D:\OneDrive\Desktop\Hospital Canteen Management`
4. Click `Finish`
5. Right click project -> `Maven -> Update Project`

## 5) Build and run with Maven Wrapper

Open terminal in project root and run:

```powershell
.\mvnw.cmd clean install
.\mvnw.cmd spring-boot:run
```

App will start at:
- `http://localhost:8080`

## 6) Optional: Run directly from Eclipse

- Open `CanteenOrderingSystemApplication`
- Right click -> `Run As -> Java Application`

## 7) Common issues

- **`java is not recognized`**
  - Recheck `JAVA_HOME` and restart terminal/PC.
- **MySQL connection failed**
  - Ensure MySQL service is running and credentials are correct.
- **Port 8080 already in use**
  - Change `server.port` in `application.properties` to another port (for example `8081`).
