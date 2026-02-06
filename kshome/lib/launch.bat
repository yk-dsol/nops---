@ECHO OFF
REM v4-02変更開始
REM SETLOCAL
SETLOCAL ENABLEDELAYEDEXPANSION
REM v4-02変更終了

REM 標準エラー出力ログファイル名編集
SET NOW=%DATE:/=%%TIME::=%
SET NOW=%NOW: =0%
SET NOW=%NOW:~0,14%
SET CONSOLE_LOG=..\aplog\ops_console%NOW%.log

REM 2018/6/5 追加行
REM OSエラー出力ログファイル名編集
SET OS_ERROR_LOG=..\aplog\os_error%NOW%.log

REM Java VM 起動コマンドの定義
REM 【商  用】start /B javaw
REM 【検  証】start /B java

VER | find "Windows [Version 10." > nul
IF not errorlevel 1 (
 REM Windows10の場合
 SET JAVA_CMD=start /B C:\jdk1.8.0_121\bin\javaw

 REM ヒープメモリ関連のオプション定義
 SET MEM_ARGS=
 SET MEM_ARGS=!MEM_ARGS! -Xms2048m
 SET MEM_ARGS=!MEM_ARGS! -Xmx2048m
 SET MEM_ARGS=!MEM_ARGS! -XX:NewSize=512m
 SET MEM_ARGS=!MEM_ARGS! -XX:MaxNewSize=512m

 REM VM 引数の定義
 SET VM_OPTION=-Dswing.noxp=true
 SET VM_OPTION=!VM_OPTION! -Dcom.jacob.autogc=true
 SET VM_OPTION=!VM_OPTION! -XX:CompileCommand=exclude,javax/swing/SizeRequirements,expandedTile
 SET VM_OPTION=!VM_OPTION! -Djava.util.Arrays.useLegacyMergeSort=true
 SET VM_OPTION=!VM_OPTION! -Dops.consolelog=%CONSOLE_LOG%
 REM 2018/6/5 追加開始
 SET VM_OPTION=!VM_OPTION! -XX:+UseOSErrorReporting
 SET VM_OPTION=!VM_OPTION! -XX:ErrorFile=%OS_ERROR_LOG%
 REM 2018/6/5 追加終了

) else (
 REM Windows7の場合
 SET JAVA_CMD=start /B C:\jdk1.8.0_121\bin\javaw

 REM ヒープメモリ関連のオプション定義
 SET MEM_ARGS=
 SET MEM_ARGS=!MEM_ARGS! -Xms1152m
 SET MEM_ARGS=!MEM_ARGS! -Xmx1152m
 SET MEM_ARGS=!MEM_ARGS! -XX:NewSize=384m
 SET MEM_ARGS=!MEM_ARGS! -XX:MaxNewSize=384m

 REM VM 引数の定義
 SET VM_OPTION=-Dswing.noxp=true
 SET VM_OPTION=!VM_OPTION! -Dorg.jawin.hardlib="jawin.dll"
 SET VM_OPTION=!VM_OPTION! -Dcom.jacob.autogc=true
 SET VM_OPTION=!VM_OPTION! -XX:CompileCommand=exclude,javax/swing/SizeRequirements,expandedTile
 SET VM_OPTION=!VM_OPTION! -Djava.util.Arrays.useLegacyMergeSort=true
 SET VM_OPTION=!VM_OPTION! -Dops.consolelog=%CONSOLE_LOG%
 REM 2018/6/5 追加開始
 SET VM_OPTION=!VM_OPTION! -XX:+UseOSErrorReporting
 SET VM_OPTION=!VM_OPTION! -XX:ErrorFile=%OS_ERROR_LOG%
 REM 2018/6/5 追加終了
)
REM v4-02変更終了

REM HotSpot コンパイラの選択
SET HOTSPOT=

REM ガベージコレクションのトレース有無
REM 【商  用】不要
REM 【検  証】-Xloggc:..\aplog\gc_%NOW%.log

SET GC_TRACE=

%JAVA_CMD% %HOTSPOT% %MEM_ARGS% %GC_TRACE% %VM_OPTION% -jar ops_client.jar >%CONSOLE_LOG% 2>&1

ENDLOCAL
