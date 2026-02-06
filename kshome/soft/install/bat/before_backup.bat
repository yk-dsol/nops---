@echo off

rem before_backup.bat ( BACKUP TO TEMP FILE )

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
if not exist "%TMP_DIR%" mkdir "%TMP_DIR%"

set LOG_DIR=%TMP_DIR%\log
if not exist "%LOG_DIR%" mkdir "%LOG_DIR%"
set LOG_FILE=%LOG_DIR%\backup.log
del "%LOG_FILE%"

echo before_backup start >> "%LOG_FILE%"
date /t >> "%LOG_FILE%"
time /t >> "%LOG_FILE%"
echo. >> "%LOG_FILE%"

copy /y "%~d0%~p0after_restore.bat" "%TMP_DIR%"
if %errorlevel% == 0 (
   echo "after_restore.bat" copy complete >> "%LOG_FILE%"
) else (
   echo "after_restore.bat" copy failure >> "%LOG_FILE%"
   set ERR_FLAG=1
)
copy /y "%~d0%~p0before_backup.bat" "%TMP_DIR%"
if %errorlevel% == 0 (
   echo "before_backup.bat" copy complete >> "%LOG_FILE%"
) else (
   echo "before_backup.bat" copy failure >> "%LOG_FILE%"
   set ERR_FLAG=1
)

if not exist %KSIN_FILE% (
   echo "%KSIN_FILE%" not exist >> "%LOG_FILE%"
   exit 0
)

FOR /F "eol=[ tokens=2 delims==" %%i IN (%KSIN_FILE%)  DO set KSHOME_DIR=%%i

if exist "%KSHOME_DIR%\apconfig\alarmNotice.xml" (
   copy /y "%KSHOME_DIR%\apconfig\alarmNotice.xml" "%TMP_DIR%"
   if %errorlevel% == 0 (
      echo "apconfig\alarmNotice.xml ---> inst_tmp\alarmNotice.xml" copy complete >> "%LOG_FILE%"
    ) else (
      echo "apconfig\alarmNotice.xml ---> inst_tmp\alarmNotice.xml" copy failure >> "%LOG_FILE%"
      set ERR_FLAG=1
    )
 ) else (
   echo "apconfig\alarmNotice.xml" not exist >> "%LOG_FILE%"
 )

if exist "%KSHOME_DIR%\apconfig\extensionNum.xml" (
   copy /y "%KSHOME_DIR%\apconfig\extensionNum.xml" "%TMP_DIR%"
   if %errorlevel% == 0 (
      echo "apconfig\extensionNum.xml ---> inst_tmp\extensionNum.xml" copy complete >> "%LOG_FILE%"
    ) else (
      echo "apconfig\extensionNum.xml ---> inst_tmp\extensionNum.xml" copy failure >> "%LOG_FILE%"
      set ERR_FLAG=1
    )
 ) else (
   echo "apconfig\extensionNum.xml" not exist >> "%LOG_FILE%"
 )

if exist "%KSHOME_DIR%\apconfig\OpcDefaultSort.properties" (
   copy /y "%KSHOME_DIR%\apconfig\OpcDefaultSort.properties" "%TMP_DIR%"
   if %errorlevel% == 0 (
      echo "apconfig\OpcDefaultSort.properties ---> inst_tmp\OpcDefaultSort.properties" copy complete >> "%LOG_FILE%"
    ) else (
      echo "apconfig\OpcDefaultSort.properties ---> inst_tmp\OpcDefaultSort.properties" copy failure >> "%LOG_FILE%"
      set ERR_FLAG=1
    )
 ) else (
   echo "apconfig\OpcDefaultSort.properties" not exist >> "%LOG_FILE%"
 )

if exist "%KSHOME_DIR%\apconfig\totaldiv.xml" (
   copy /y "%KSHOME_DIR%\apconfig\totaldiv.xml" "%TMP_DIR%"
   if %errorlevel% == 0 (
      echo "apconfig\totaldiv.xml ---> inst_tmp\totaldiv.xml" copy complete >> "%LOG_FILE%"
    ) else (
      echo "apconfig\totaldiv.xml ---> inst_tmp\totaldiv.xml" copy failure >> "%LOG_FILE%"
      set ERR_FLAG=1
    )
 ) else (
   echo "apconfig\totaldiv.xml" not exist >> "%LOG_FILE%"
 )

rem mantis1433 APPEND START
if exist "%KSHOME_DIR%\apconfig\TermIndividualSetting.xml" (
   copy /y "%KSHOME_DIR%\apconfig\TermIndividualSetting.xml" "%TMP_DIR%"
   if %errorlevel% == 0 (
      echo "apconfig\TermIndividualSetting.xml ---> inst_tmp\TermIndividualSetting.xml" copy complete >> "%LOG_FILE%"
    ) else (
      echo "apconfig\TermIndividualSetting.xml ---> inst_tmp\TermIndividualSetting.xml" copy failure >> "%LOG_FILE%"
      set ERR_FLAG=1
    )
 ) else (
   echo "apconfig\TermIndividualSetting.xml" not exist >> "%LOG_FILE%"
 )
rem mantis1433 APPEND END

rem mantis2117 APPEND START
if exist "%KSHOME_DIR%\apconfig\CLSequenceNum.xml" (
   copy /y "%KSHOME_DIR%\apconfig\CLSequenceNum.xml" "%TMP_DIR%"
   if %errorlevel% == 0 (
      echo "apconfig\CLSequenceNum.xml ---> inst_tmp\CLSequenceNum.xml" copy complete >> "%LOG_FILE%"
    ) else (
      echo "apconfig\CLSequenceNum.xml ---> inst_tmp\CLSequenceNum.xml" copy failure >> "%LOG_FILE%"
      set ERR_FLAG=1
    )
 ) else (
   echo "apconfig\CLSequenceNum.xml" not exist >> "%LOG_FILE%"
 )
rem mantis2117 APPEND END

rem r0000235 APPEND START
if exist "%KSHOME_DIR%\apconfig\ExcludeTaiokubun.xml" (
   copy /y "%KSHOME_DIR%\apconfig\ExcludeTaiokubun.xml" "%TMP_DIR%"
   if %errorlevel% == 0 (
      echo "apconfig\ExcludeTaiokubun.xml ---> inst_tmp\ExcludeTaiokubun.xml" copy complete >> "%LOG_FILE%"
    ) else (
      echo "apconfig\ExcludeTaiokubun.xml ---> inst_tmp\ExcludeTaiokubun.xml" copy failure >> "%LOG_FILE%"
      set ERR_FLAG=1
    )
 ) else (
   echo "apconfig\ExcludeTaiokubun.xml" not exist >> "%LOG_FILE%"
 )
rem r0000235 APPEND END

if exist "%KSHOME_DIR%\patlamp\patlampInit.ini" (
   copy /y "%KSHOME_DIR%\patlamp\patlampInit.ini" "%TMP_DIR%"
   if %errorlevel% == 0 (
      echo "patlamp\patlampInit.ini ---> inst_tmp\patlampInit.ini" copy complete >> "%LOG_FILE%"
    ) else (
      echo "patlamp\patlampInit.ini ---> inst_tmp\patlampInit.ini" copy failure >> "%LOG_FILE%"
      set ERR_FLAG=1
    )
 ) else (
   echo "patlamp\patlampInit.ini" not exist >> "%LOG_FILE%"
 )

if exist "%KSHOME_DIR%\patlamp\Wav-B1.wav" (
   copy /y "%KSHOME_DIR%\patlamp\Wav-B1.wav" "%TMP_DIR%"
   if %errorlevel% == 0 (
      echo "patlamp\Wav-B1.wav ---> inst_tmp\Wav-B1.wav" copy complete >> "%LOG_FILE%"
    ) else (
      echo "patlamp\Wav-B1.wav ---> inst_tmp\Wav-B1.wav" copy failure >> "%LOG_FILE%"
      set ERR_FLAG=1
    )
 ) else (
   echo "patlamp\Wav-B1.wav" not exist >> "%LOG_FILE%"
 )

if exist "%KSHOME_DIR%\patlamp\Wav-B2.wav" (
   copy /y "%KSHOME_DIR%\patlamp\Wav-B2.wav" "%TMP_DIR%"
   if %errorlevel% == 0 (
      echo "patlamp\Wav-B2.wav ---> inst_tmp\Wav-B2.wav" copy complete >> "%LOG_FILE%"
    ) else (
      echo "patlamp\Wav-B2.wav ---> inst_tmp\Wav-B2.wav" copy failure >> "%LOG_FILE%"
      set ERR_FLAG=1
    )
 ) else (
   echo "patlamp\Wav-B2.wav" not exist >> "%LOG_FILE%"
 )

if exist "%KSHOME_DIR%\patlamp\Wav-B3.wav" (
   copy /y "%KSHOME_DIR%\patlamp\Wav-B3.wav" "%TMP_DIR%"
   if %errorlevel% == 0 (
      echo "patlamp\Wav-B3.wav ---> inst_tmp\Wav-B3.wav" copy complete >> "%LOG_FILE%"
    ) else (
      echo "patlamp\Wav-B3.wav ---> inst_tmp\Wav-B3.wav" copy failure >> "%LOG_FILE%"
      set ERR_FLAG=1
    )
 ) else (
   echo "patlamp\Wav-B3.wav" not exist >> "%LOG_FILE%"
 )

if exist "%KSHOME_DIR%\patlamp\Wav-B4.wav" (
   copy /y "%KSHOME_DIR%\patlamp\Wav-B4.wav" "%TMP_DIR%"
   if %errorlevel% == 0 (
      echo "patlamp\Wav-B4.wav ---> inst_tmp\Wav-B4.wav" copy complete >> "%LOG_FILE%"
    ) else (
      echo "patlamp\Wav-B4.wav ---> inst_tmp\Wav-B4.wav" copy failure >> "%LOG_FILE%"
      set ERR_FLAG=1
    )
 ) else (
   echo "patlamp\Wav-B4.wav" not exist >> "%LOG_FILE%"
 )

if exist "%KSHOME_DIR%\patlamp\Wav-B5.wav" (
   copy /y "%KSHOME_DIR%\patlamp\Wav-B5.wav" "%TMP_DIR%"
   if %errorlevel% == 0 (
      echo "patlamp\Wav-B5.wav ---> inst_tmp\Wav-B5.wav" copy complete >> "%LOG_FILE%"
    ) else (
      echo "patlamp\Wav-B5.wav ---> inst_tmp\Wav-B5.wav" copy failure >> "%LOG_FILE%"
      set ERR_FLAG=1
    )
 ) else (
   echo "patlamp\Wav-B5.wav" not exist >> "%LOG_FILE%"
 )

if exist "%KSHOME_DIR%\patlamp\Wav-B6.wav" (
   copy /y "%KSHOME_DIR%\patlamp\Wav-B6.wav" "%TMP_DIR%"
   if %errorlevel% == 0 (
      echo "patlamp\Wav-B6.wav ---> inst_tmp\Wav-B6.wav" copy complete >> "%LOG_FILE%"
    ) else (
      echo "patlamp\Wav-B6.wav ---> inst_tmp\Wav-B6.wav" copy failure >> "%LOG_FILE%"
      set ERR_FLAG=1
    )
 ) else (
   echo "patlamp\Wav-B6.wav" not exist >> "%LOG_FILE%"
 )

if exist "%KSHOME_DIR%\patlamp\ALM.wav" (
   copy /y "%KSHOME_DIR%\patlamp\ALM.wav" "%TMP_DIR%"
   if %errorlevel% == 0 (
      echo "patlamp\ALM.wav ---> inst_tmp\ALM.wav" copy complete >> "%LOG_FILE%"
    ) else (
      echo "patlamp\ALM.wav ---> inst_tmp\ALM.wav" copy failure >> "%LOG_FILE%"
      set ERR_FLAG=1
    )
 ) else (
   echo "patlamp\ALM.wav" not exist >> "%LOG_FILE%"
 )

if exist "%KSHOME_DIR%\patlamp\SISabnormal.wav" (
   copy /y "%KSHOME_DIR%\patlamp\SISabnormal.wav" "%TMP_DIR%"
   if %errorlevel% == 0 (
      echo "patlamp\SISabnormal.wav ---> inst_tmp\SISabnormal.wav" copy complete >> "%LOG_FILE%"
    ) else (
      echo "patlamp\SISabnormal.wav ---> inst_tmp\SISabnormal.wav" copy failure >> "%LOG_FILE%"
      set ERR_FLAG=1
    )
 ) else (
   echo "patlamp\SISabnormal.wav" not exist >> "%LOG_FILE%"
 )

if exist "%KSHOME_DIR%\inh\inh_opestatinfosetup.xml" (
   copy /y "%KSHOME_DIR%\inh\inh_opestatinfosetup.xml" "%TMP_DIR%"
   if %errorlevel% == 0 (
      echo "inh\inh_opestatinfosetup.xml ---> inst_tmp\inh_opestatinfosetup.xml" copy complete >> "%LOG_FILE%"
    ) else (
      echo "inh\inh_opestatinfosetup.xml ---> inst_tmp\inh_opestatinfosetup.xml" copy failure >> "%LOG_FILE%"
      set ERR_FLAG=1
    )
 ) else (
   echo "inh\inh_opestatinfosetup.xml" not exist >> "%LOG_FILE%"
 )

if exist "%KSHOME_DIR%\inh\inh_regintmeasdisp.xml" (
   copy /y "%KSHOME_DIR%\inh\inh_regintmeasdisp.xml" "%TMP_DIR%"
   if %errorlevel% == 0 (
      echo "inh\inh_regintmeasdisp.xml ---> inst_tmp\inh_regintmeasdisp.xml" copy complete >> "%LOG_FILE%"
    ) else (
      echo "inh\inh_regintmeasdisp.xml ---> inst_tmp\inh_regintmeasdisp.xml" copy failure >> "%LOG_FILE%"
      set ERR_FLAG=1
    )
 ) else (
   echo "inh\inh_regintmeasdisp.xml" not exist >> "%LOG_FILE%"
 )

if exist "%KSHOME_DIR%\inh\inh_remotectrlsetup.xml" (
   copy /y "%KSHOME_DIR%\inh\inh_remotectrlsetup.xml" "%TMP_DIR%"
   if %errorlevel% == 0 (
      echo "inh\inh_remotectrlsetup.xml ---> inst_tmp\inh_remotectrlsetup.xml" copy complete >> "%LOG_FILE%"
    ) else (
      echo "inh\inh_remotectrlsetup.xml ---> inst_tmp\inh_remotectrlsetup.xml" copy failure >> "%LOG_FILE%"
      set ERR_FLAG=1
    )
 ) else (
   echo "inh\inh_remotectrlsetup.xml" not exist >> "%LOG_FILE%"
 )

cd C:\Program Files\ops\kshome
rd /s /q rect

echo. >> "%LOG_FILE%"
echo before_backup end >> "%LOG_FILE%"
date /t >> "%LOG_FILE%"
time /t >> "%LOG_FILE%"

if %ERR_FLAG% == 1 (
   exit 1
 ) else (
   exit 0
 )