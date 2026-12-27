@echo off
:: Usuario y contraseña para MySQL
set MYSQL_USER=root
::Comentar en el caso de que no se requiera de que la contraseña sea visible y se tome del archivo My.ini
set MYSQL_PASSWORD=TU_CONTRASENA

mysqldump -u %MYSQL_USER% -p%MYSQL_PASSWORD% biblioteca > "%~dp0respaldos\biblioteca_backup_full.sql"

pause
