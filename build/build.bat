@echo on
rem ==============================================================
rem DO NOT MODIFY THIS FILE. IT'S BEING USED BY NIGHTLY BUILD TASK
rem ==============================================================
call setEnv.bat	
ant -f build.xml all
@echo on

