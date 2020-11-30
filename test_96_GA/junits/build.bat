@echo on
rem ==============================================================
rem DO NOT MODIFY THIS FILE. IT'S BEING USED BY NIGHTLY BUILD TASK
rem ==============================================================
call D:\svn\sag\estandards\hipaa\trunk\build\setEnv.bat	
ant "all" -f build.xml
@echo on

