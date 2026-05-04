@REM Licensed to the Apache Software Foundation (ASF)
@REM Maven Wrapper startup batch script
@echo off

set MAVEN_PROJECTBASEDIR=%~dp0
set WRAPPER_JAR="%MAVEN_PROJECTBASEDIR%.mvn\wrapper\maven-wrapper.jar"
set WRAPPER_URL="https://repo.maven.apache.org/maven2/org/apache/maven/wrapper/maven-wrapper/3.2.0/maven-wrapper-3.2.0.jar"

if not exist %WRAPPER_JAR% (
    powershell -Command "Invoke-WebRequest -Uri %WRAPPER_URL% -OutFile %WRAPPER_JAR%"
)

set MAVEN_OPTS=-Dfile.encoding=UTF-8 %MAVEN_OPTS%

"%JAVA_HOME%\bin\java.exe" %MAVEN_OPTS% -jar %WRAPPER_JAR% %* 2>nul
if %ERRORLEVEL% neq 0 (
    java %MAVEN_OPTS% -jar %WRAPPER_JAR% %*
)
