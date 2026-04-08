@REM Maven wrapper for Windows
@echo off

set MAVEN_CMD_LINE_ARGS=%*
if ""%1""=="""" set MAVEN_CMD_LINE_ARGS=spring-boot:run

REM Check if Maven is installed
where /q mvn
if errorlevel 1 (
    echo Maven is not installed. Installing Maven Wrapper...
    REM Download Maven if needed
    if not exist ".mvn\wrapper\maven-wrapper.jar" (
        echo Downloading Maven Wrapper JAR...
        powershell -Command "(New-Object Net.WebClient).DownloadFile('https://repo.maven.apache.org/maven2/io/takari/maven-wrapper/0.5.6/maven-wrapper-0.5.6.jar', '.mvn\wrapper\maven-wrapper.jar')"
    )
    
    if not exist ".mvn\wrapper\MavenWrapperDownloader.java" (
        echo Creating Maven Wrapper Downloader...
        (
            echo import java.io.File;
            echo import java.io.FileOutputStream;
            echo import java.io.InputStream;
            echo import java.net.URL;
            echo.
            echo public class MavenWrapperDownloader {
            echo     public static void main(String[] args^) throws Exception {
            echo         URL url = new URL("https://repo.maven.apache.org/maven2/org/apache/maven/apache-maven/3.8.1/apache-maven-3.8.1-bin.zip"^);
            echo         InputStream in = url.openStream(^);
            echo         FileOutputStream out = new FileOutputStream("maven.zip"^);
            echo         byte[] buffer = new byte[1024];
            echo         int len;
            echo         while ((len = in.read(buffer^)^) != -1^) {
            echo             out.write(buffer, 0, len^);
            echo         }
            echo         in.close(^);
            echo         out.close(^);
            echo     }
            echo }
        ) > .mvn\wrapper\MavenWrapperDownloader.java
    )
    
    echo Maven not found. Please install Maven 3.8+ from https://maven.apache.org/download.cgi
    exit /b 1
)

mvn %MAVEN_CMD_LINE_ARGS%
