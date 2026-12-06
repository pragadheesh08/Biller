@echo off
setlocal

echo =================================
echo Database Initialization
echo =================================

:: Configuration
set DB_HOST=localhost
set DB_PORT=5432
set DB_NAME=biller
set DB_USER=postgres

:: Check PostgreSQL connection
pg_isready -h %DB_HOST% -p %DB_PORT%

if errorlevel 1 (
    echo ERROR: PostgreSQL is not running.
    exit /b 1
)

:: Create database if it does not exist
echo Checking database...

psql -h %DB_HOST% -p %DB_PORT% -U %DB_USER% -d postgres -tAc "SELECT 1 FROM pg_database WHERE datname='%DB_NAME%'" | findstr "1" >nul

if errorlevel 1 (
    echo Creating database...
    createdb -h %DB_HOST% -p %DB_PORT% -U %DB_USER% %DB_NAME%

    if errorlevel 1 exit /b 1
)
:: Apply Flyway migrations
echo Applying Flyway migrations...

powershell -NoProfile -Command ^
    "$secure = Read-Host 'Database password' -AsSecureString; " ^
    "$env:FLYWAY_PASSWORD = [System.Net.NetworkCredential]::new('', $secure).Password; " ^
    "try { " ^
    "  & '.\gradlew.bat' ':app:flywayMigrate'; " ^
    "  if ($LASTEXITCODE -ne 0) { exit $LASTEXITCODE }; " ^
    "  & '.\gradlew.bat' ':app:flywayInfo'; " ^
    "  exit $LASTEXITCODE " ^
    "} " ^
    "finally { Remove-Item Env:FLYWAY_PASSWORD -ErrorAction SilentlyContinue; $secure.Dispose() }"

if errorlevel 1 (
    echo ERROR: Flyway migration failed.
    exit /b 1
)

echo Flyway migrations completed successfully.
:: Create initial admin
echo Checking initial admin...

psql -h %DB_HOST% -p %DB_PORT% -U %DB_USER% -d %DB_NAME% -f scripts/create-admin.sql

if errorlevel 1 (
    echo ERROR: Admin initialization failed.
    exit /b 1
)

echo =================================
echo Initialization completed.
echo =================================

endlocal