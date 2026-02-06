#!/usr/bin/csh -x
#-----------------------------------------------------------------------
#
#	sqlplusによりセッションを切断する
#
#	2005.10.28  新規作成    by M.Sugimoto
#
#-----------------------------------------------------------------------
#-----------------------------------------------------------------------
#	前処理（変数設定）
#-----------------------------------------------------------------------
# ログファイルの設定
set Logfile = '/var/aplog/dbtool/seskill.'$$'.log'
touch $Logfile

setenv ORACLE_BASE /opt/oracle
setenv ORACLE_HOME $ORACLE_BASE/product/11.2.0
setenv ORA_NLS10   $ORACLE_HOME/nls/data
setenv NLS_LANG Japanese_Japan.JA16SJISTILDE
setenv LANG ja_JP.SJIS
setenv PATH $ORACLE_HOME/bin:$PATH
setenv SHLIB_PATH /usr/lib:$ORACLE_HOME/lib32
setenv LD_LIBRARY_PATH /usr/lib:$ORACLE_HOME/lib

# ホスト名の取得
set Host=`hostname`
# 取得したホスト名からORACLE_SIDを設定する
if($Host == "ksedbs21") then
	setenv ORACLE_SID ale1
else if($Host == "ksedbs22") then
	setenv ORACLE_SID ale2
else if($Host == "kswdbs21") then
	setenv ORACLE_SID alw1
else if($Host == "kswdbs22") then
	setenv ORACLE_SID alw2
else
	echo 'ERROR: 取得したホスト名はDBサーバでないか不明なサーバです。' | tee -a $Logfile
	exit 1
endif

set Userkind = $argv[1]

#-----------------------------------------------------------------------
#	本処理
#-----------------------------------------------------------------------
sqlplus system/system0 <<SQL > $Logfile
set linesize 1000
set colsep " "
set heading off
set trimspool on

SELECT 'SIRUSI',SID,SERIAL# FROM GV\$SESSION
		WHERE STATUS != 'KILLED' AND USERNAME LIKE '$Userkind';
exit;
SQL

set Sid=`awk '$1 ~ /^SIRUSI$/ {print $2","$3}' $Logfile`

foreach Csid ($Sid)
	sqlplus system/system0 <<SQL > $Logfile
		alter system kill session '$Csid';
		exit;
SQL
end

#-----------------------------------------------------------------------
#	後処理
#-----------------------------------------------------------------------
rm -f $Logfile
exit 0
