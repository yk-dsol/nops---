@echo off

rem after_restore.bat ( RESTORE FROM TEMP FILE )

rem III-V1-4 UPDATE START
rem set KSIN_FILE=C:\WINDOWS\system32\ksinstall.ini
VER | find "Windows [Version 10." > nul
if not errorlevel 1 (
   set KSIN_FILE=C:\Windows\SysWOW64\ksinstall.ini
) else (
   set KSIN_FILE=C:\WINDOWS\system32\ksinstall.ini
)
rem III-V1-4 UPDATE END
set ERR_FLAG=0

set TMP_DIR=c:\temp\inst_tmp

set LOG_DIR=%TMP_DIR%\log
if not exist "%LOG_DIR%" mkdir "%LOG_DIR%"
set LOG_FILE=%LOG_DIR%\restore.log
del "%LOG_FILE%"

echo after_restore start >> "%LOG_FILE%"
date /t >> "%LOG_FILE%"
time /t >> "%LOG_FILE%"
echo. >> "%LOG_FILE%"

if not exist %KSIN_FILE% (
   echo "%KSIN_FILE%" not exist >> "%LOG_FILE%"
   exit 1
)

FOR /F "eol=[ tokens=2 delims==" %%i IN (%KSIN_FILE%)  DO set KSHOME_DIR=%%i

if exist "%TMP_DIR%\alarmNotice.xml" (
   copy /y "%TMP_DIR%\alarmNotice.xml" "%KSHOME_DIR%\apconfig"
   if %errorlevel% == 0 (
      echo "inst_tmp\alarmNotice.xml ---> apconfig\alarmNotice.xml" copy complete >> "%LOG_FILE%"
    ) else (
      echo "inst_tmp\alarmNotice.xml ---> apconfig\alarmNotice.xml" copy failure >> "%LOG_FILE%"
      set ERR_FLAG=1
    )
 ) else (
   echo "inst_tmp\alarmNotice.xml" not exist >> "%LOG_FILE%"
 )

if exist "%TMP_DIR%\extensionNum.xml" (
   copy /y "%TMP_DIR%\extensionNum.xml" "%KSHOME_DIR%\apconfig"
   if %errorlevel% == 0 (
      echo "inst_tmp\extensionNum.xml ---> apconfig\extensionNum.xml" copy complete >> "%LOG_FILE%"
    ) else (
      echo "inst_tmp\extensionNum.xml ---> apconfig\extensionNum.xml" copy failure >> "%LOG_FILE%"
      set ERR_FLAG=1
    )
 ) else (
   echo "inst_tmp\extensionNum.xml" not exist >> "%LOG_FILE%"
 )

if exist "%TMP_DIR%\OpcDefaultSort.properties" (
   copy /y "%TMP_DIR%\OpcDefaultSort.properties" "%KSHOME_DIR%\apconfig"
   if %errorlevel% == 0 (
      echo "inst_tmp\OpcDefaultSort.properties ---> apconfig\OpcDefaultSort.properties" copy complete >> "%LOG_FILE%"
    ) else (
      echo "inst_tmp\OpcDefaultSort.properties ---> apconfig\OpcDefaultSort.properties" copy failure >> "%LOG_FILE%"
      set ERR_FLAG=1
    )
 ) else (
   echo "inst_tmp\OpcDefaultSort.properties" not exist >> "%LOG_FILE%"
 )

if exist "%TMP_DIR%\totaldiv.xml" (
   copy /y "%TMP_DIR%\totaldiv.xml" "%KSHOME_DIR%\apconfig"
   if %errorlevel% == 0 (
      echo "inst_tmp\totaldiv.xml ---> apconfig\totaldiv.xml" copy complete >> "%LOG_FILE%"
    ) else (
      echo "inst_tmp\totaldiv.xml ---> apconfig\totaldiv.xml" copy failure >> "%LOG_FILE%"
      set ERR_FLAG=1
    )
 ) else (
   echo "inst_tmp\totaldiv.xml" not exist >> "%LOG_FILE%"
 )

rem mantis1433 APPEND START
if exist "%TMP_DIR%\TermIndividualSetting.xml" (
   copy /y "%TMP_DIR%\TermIndividualSetting.xml" "%KSHOME_DIR%\apconfig"
   if %errorlevel% == 0 (
      echo "inst_tmp\TermIndividualSetting.xml ---> apconfig\TermIndividualSetting.xml" copy complete >> "%LOG_FILE%"
    ) else (
      echo "inst_tmp\TermIndividualSetting.xml ---> apconfig\TermIndividualSetting.xml" copy failure >> "%LOG_FILE%"
      set ERR_FLAG=1
    )
 ) else (
   echo "inst_tmp\TermIndividualSetting.xml" not exist >> "%LOG_FILE%"
 )
rem mantis1433 APPEND END

rem mantis2117 APPEND START
if exist "%TMP_DIR%\CLSequenceNum.xml" (
   copy /y "%TMP_DIR%\CLSequenceNum.xml" "%KSHOME_DIR%\apconfig"
   if %errorlevel% == 0 (
      echo "inst_tmp\CLSequenceNum.xml ---> apconfig\CLSequenceNum.xml" copy complete >> "%LOG_FILE%"
    ) else (
      echo "inst_tmp\CLSequenceNum.xml ---> apconfig\CLSequenceNum.xml" copy failure >> "%LOG_FILE%"
      set ERR_FLAG=1
    )
 ) else (
   echo "inst_tmp\CLSequenceNum.xml" not exist >> "%LOG_FILE%"
 )
rem mantis2117 APPEND END

rem r0000235 APPEND START
if exist "%TMP_DIR%\ExcludeTaiokubun.xml" (
   copy /y "%TMP_DIR%\ExcludeTaiokubun.xml" "%KSHOME_DIR%\apconfig"
   if %errorlevel% == 0 (
      echo "inst_tmp\ExcludeTaiokubun.xml ---> apconfig\ExcludeTaiokubun.xml" copy complete >> "%LOG_FILE%"
    ) else (
      echo "inst_tmp\ExcludeTaiokubun.xml ---> apconfig\ExcludeTaiokubun.xml" copy failure >> "%LOG_FILE%"
      set ERR_FLAG=1
    )
 ) else (
   echo "inst_tmp\extensionNum.xml" not exist >> "%LOG_FILE%"
 )
rem r0000235 APPEND END

if exist "%TMP_DIR%\patlampInit.ini" (
   copy /y "%TMP_DIR%\patlampInit.ini" "%KSHOME_DIR%\patlamp"
   if %errorlevel% == 0 (
      echo "inst_tmp\patlampInit.ini ---> patlamp\patlampInit.ini" copy complete >> "%LOG_FILE%"
    ) else (
      echo "inst_tmp\patlampInit.ini ---> patlamp\patlampInit.ini" copy failure >> "%LOG_FILE%"
      set ERR_FLAG=1
    )
 ) else (
   echo "inst_tmp\patlampInit.ini" not exist >> "%LOG_FILE%"
 )

if exist "%TMP_DIR%\Wav-B1.wav" (
   copy /y "%TMP_DIR%\Wav-B1.wav" "%KSHOME_DIR%\patlamp"
   if %errorlevel% == 0 (
      echo "inst_tmp\Wav-B1.wav ---> patlamp\Wav-B1.wav" copy complete >> "%LOG_FILE%"
    ) else (
      echo "inst_tmp\Wav-B1.wav ---> patlamp\Wav-B1.wav" copy failure >> "%LOG_FILE%"
      set ERR_FLAG=1
    )
 ) else (
   echo "inst_tmp\Wav-B1.wav" not exist >> "%LOG_FILE%"
 )

if exist "%TMP_DIR%\Wav-B2.wav" (
   copy /y "%TMP_DIR%\Wav-B2.wav" "%KSHOME_DIR%\patlamp"
   if %errorlevel% == 0 (
      echo "inst_tmp\Wav-B2.wav ---> patlamp\Wav-B2.wav" copy complete >> "%LOG_FILE%"
    ) else (
      echo "inst_tmp\Wav-B2.wav ---> patlamp\Wav-B2.wav" copy failure >> "%LOG_FILE%"
      set ERR_FLAG=1
    )
 ) else (
   echo "inst_tmp\Wav-B2.wav" not exist >> "%LOG_FILE%"
 )

if exist "%TMP_DIR%\Wav-B3.wav" (
   copy /y "%TMP_DIR%\Wav-B3.wav" "%KSHOME_DIR%\patlamp"
   if %errorlevel% == 0 (
      echo "inst_tmp\Wav-B3.wav ---> patlamp\Wav-B3.wav" copy complete >> "%LOG_FILE%"
    ) else (
      echo "inst_tmp\Wav-B3.wav ---> patlamp\Wav-B3.wav" copy failure >> "%LOG_FILE%"
      set ERR_FLAG=1
    )
 ) else (
   echo "inst_tmp\Wav-B3.wav" not exist >> "%LOG_FILE%"
 )

if exist "%TMP_DIR%\Wav-B4.wav" (
   copy /y "%TMP_DIR%\Wav-B4.wav" "%KSHOME_DIR%\patlamp"
   if %errorlevel% == 0 (
      echo "inst_tmp\Wav-B4.wav ---> patlamp\Wav-B4.wav" copy complete >> "%LOG_FILE%"
    ) else (
      echo "inst_tmp\Wav-B4.wav ---> patlamp\Wav-B4.wav" copy failure >> "%LOG_FILE%"
      set ERR_FLAG=1
    )
 ) else (
   echo "inst_tmp\Wav-B4.wav" not exist >> "%LOG_FILE%"
 )

if exist "%TMP_DIR%\Wav-B5.wav" (
   copy /y "%TMP_DIR%\Wav-B5.wav" "%KSHOME_DIR%\patlamp"
   if %errorlevel% == 0 (
      echo "inst_tmp\Wav-B5.wav ---> patlamp\Wav-B5.wav" copy complete >> "%LOG_FILE%"
    ) else (
      echo "inst_tmp\Wav-B5.wav ---> patlamp\Wav-B5.wav" copy failure >> "%LOG_FILE%"
      set ERR_FLAG=1
    )
 ) else (
   echo "inst_tmp\Wav-B5.wav" not exist >> "%LOG_FILE%"
 )

if exist "%TMP_DIR%\Wav-B6.wav" (
   copy /y "%TMP_DIR%\Wav-B6.wav" "%KSHOME_DIR%\patlamp"
   if %errorlevel% == 0 (
      echo "inst_tmp\Wav-B6.wav ---> patlamp\Wav-B6.wav" copy complete >> "%LOG_FILE%"
    ) else (
      echo "inst_tmp\Wav-B6.wav ---> patlamp\Wav-B6.wav" copy failure >> "%LOG_FILE%"
      set ERR_FLAG=1
    )
 ) else (
   echo "inst_tmp\Wav-B6.wav" not exist >> "%LOG_FILE%"
 )

if exist "%TMP_DIR%\ALM.wav" (
   copy /y "%TMP_DIR%\ALM.wav" "%KSHOME_DIR%\patlamp"
   if %errorlevel% == 0 (
      echo "inst_tmp\ALM.wav ---> patlamp\ALM.wav" copy complete >> "%LOG_FILE%"
    ) else (
      echo "inst_tmp\ALM.wav ---> patlamp\ALM.wav" copy failure >> "%LOG_FILE%"
      set ERR_FLAG=1
    )
 ) else (
   echo "inst_tmp\ALM.wav" not exist >> "%LOG_FILE%"
 )

if exist "%TMP_DIR%\SISabnormal.wav" (
   copy /y "%TMP_DIR%\SISabnormal.wav" "%KSHOME_DIR%\patlamp"
   if %errorlevel% == 0 (
      echo "inst_tmp\SISabnormal.wav ---> patlamp\SISabnormal.wav" copy complete >> "%LOG_FILE%"
    ) else (
      echo "inst_tmp\SISabnormal.wav ---> patlamp\SISabnormal.wav" copy failure >> "%LOG_FILE%"
      set ERR_FLAG=1
    )
 ) else (
   echo "inst_tmp\SISabnormal.wav" not exist >> "%LOG_FILE%"
 )

if exist "%TMP_DIR%\inh_opestatinfosetup.xml" (
   copy /y "%TMP_DIR%\inh_opestatinfosetup.xml" "%KSHOME_DIR%\inh"
   if %errorlevel% == 0 (
      echo "inst_tmp\inh_opestatinfosetup.xml ---> inh\inh_opestatinfosetup.xml" copy complete >> "%LOG_FILE%"
    ) else (
      echo "inst_tmp\inh_opestatinfosetup.xml ---> inh\inh_opestatinfosetup.xml" copy failure >> "%LOG_FILE%"
      set ERR_FLAG=1
    )
 ) else (
   echo "inst_tmp\inh_opestatinfosetup.xml" not exist >> "%LOG_FILE%"
 )

if exist "%TMP_DIR%\inh_regintmeasdisp.xml" (
   copy /y "%TMP_DIR%\inh_regintmeasdisp.xml" "%KSHOME_DIR%\inh"
   if %errorlevel% == 0 (
      echo "inst_tmp\inh_regintmeasdisp.xml ---> inh\inh_regintmeasdisp.xml" copy complete >> "%LOG_FILE%"
    ) else (
      echo "inst_tmp\inh_regintmeasdisp.xml ---> inh\inh_regintmeasdisp.xml" copy failure >> "%LOG_FILE%"
      set ERR_FLAG=1
    )
 ) else (
   echo "inst_tmp\inh_regintmeasdisp.xml" not exist >> "%LOG_FILE%"
 )

if exist "%TMP_DIR%\inh_remotectrlsetup.xml" (
   copy /y "%TMP_DIR%\inh_remotectrlsetup.xml" "%KSHOME_DIR%\inh"
   if %errorlevel% == 0 (
      echo "inst_tmp\inh_remotectrlsetup.xml ---> inh\inh_remotectrlsetup.xml" copy complete >> "%LOG_FILE%"
    ) else (
      echo "inst_tmp\inh_remotectrlsetup.xml ---> inh\inh_remotectrlsetup.xml" copy failure >> "%LOG_FILE%"
      set ERR_FLAG=1
    )
 ) else (
   echo "inst_tmp\inh_remotectrlsetup.xml" not exist >> "%LOG_FILE%"
 )

echo. >> "%LOG_FILE%"
echo after_restore end >> "%LOG_FILE%"
date /t >> "%LOG_FILE%"
time /t >> "%LOG_FILE%"

if %ERR_FLAG% == 1 (
   exit 1
 ) else (
   exit 0
 )