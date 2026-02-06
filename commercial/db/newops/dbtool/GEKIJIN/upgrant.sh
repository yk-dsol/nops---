#!/usr/bin/csh
#-----------------------------------------------------------------------
#
# システム名    ：新ＯｐＳ　Ｖ１Ｒ１
#
# モジュール名  ：upgrant.sh　激甚切替時の権限振り直し
#
# ファイルタイプ：Ｃシェルスクリプト
#
# ファイル名    ：upgrant.sh
#
# 機能概要      ：通常運用時、業務AP用のORACLEユーザは、東サイトでは、
#				　西スキーマに属すテーブルにはアクセスできない。
#				　西サイトでは、東スキーマに属すテーブルにはアクセス
#				　できない。
#				　これを激甚運用時は、東サイトでは、西スキーマに属す
#				　テーブルへのアクセスも許可し、西サイトでは、東スキーマ
#				　に属すテーブルへのアクセスも許可するよう権限（ロール）
#				　の振り直しを行う。
#				　また、激甚切戻し後は、切替時に許可した権限（ロール）を
#				　剥奪する必要があるので、切替時に許可した権限（ロール）
#				　を取消（検索権限のみにする）も本ツールで可能とする。
#
#				※2005.10.27
#				　ロールは使用しないこととなった。直接テーブルに対する
#				　オブジェクト権限をユーザに付与するが、本スクリプトの
#				　説明の記述はロールという記述のままの方がわかりやすい
#				　ためそのままとし、ロールをオブジェクト権限に読み替え
#				　ることとする。
#
# コール方法    ：upgrant.sh $1
#
# 引数          ：$1	更新権限付与、更新権限取消（検索権限のみ）識別
#						0		更新権限取消（検索権限のみにする）
#								※激甚切り戻し時に使用
#						1		更新権限付与
#								※激甚切り替え時に使用
#
# 標準入力　　　：なし
# 標準出力　　　：なし
# 標準エラー出力：なし
#
# 終了ステータス：正常　0
#　　　　　　　 ：異常　1
#
# 処理内容      ：
#
# ・通常運用時のユーザに付与されたロールを以下に示す
#	◇ 東DBサーバ
#	ユーザ名	通常運用時付与するロール
#	dbkse		W_KSE_ROLE, R_KSW_ROLE
#	dbksw		R_KSW_ROLE, R_KSE_ROLE
#	dboge		W_OGE_ROLE, R_OGW_ROLE
#	dbogw		R_OGW_ROLE, R_OGE_ROLE
#	dbhse		W_HSE_ROLE, R_HSW_ROLE
#	dbhsw		R_HSW_ROLE, R_HSE_ROLE
#	dbkr		R_KRE_ROLE, R_KRW_ROLE
#	dbsk		R_SKE_ROLE, R_SKW_ROLE
#	dbkk		R_KKE_ROLE, R_KKW_ROLE
#	dbbke		R_BKE_ROLE, R_BKW_ROLE
#	dbbkw		R_BKE_ROLE, R_BKW_ROLE
#	◇ 西DBサーバ
#	ユーザ名	通常運用時付与するロール
#	dbkse		R_KSE_ROLE, R_KSW_ROLE
#	dbksw		W_KSW_ROLE, R_KSE_ROLE
#	dboge		R_OGE_ROLE, R_OGW_ROLE
#	dbogw		W_OGW_ROLE, R_OGE_ROLE
#	dbhse		R_HSE_ROLE, R_HSW_ROLE
#	dbhsw		W_HSW_ROLE, R_HSE_ROLE
#	dbkr		R_KRE_ROLE, R_KRW_ROLE
#	dbsk		R_SKE_ROLE, R_SKW_ROLE
#	dbkk		R_KKE_ROLE, R_KKW_ROLE
#	dbbke		R_BKE_ROLE, R_BKW_ROLE
#	dbbkw		R_BKE_ROLE, R_BKW_ROLE
#
# ・激甚運用時、ユーザに付与されたロールを以下のようにする
#	※変更するものだけ記述
#	◇ 東DBサーバ
#	ユーザ名	通常運用時付与するロール	激甚運運用時付与するロール
#	dbkse		W_KSE_ROLE, R_KSW_ROLE
#	dbksw		R_KSW_ROLE, R_KSE_ROLE	⇒	W_KSW_ROLE, R_KSE_ROLE
#	dboge		W_OGE_ROLE, R_OGW_ROLE
#	dbogw		R_OGW_ROLE, R_OGE_ROLE	⇒	W_OGW_ROLE, R_OGE_ROLE
#	dbhse		W_HSE_ROLE, R_HSW_ROLE
#	dbhsw		R_HSW_ROLE, R_HSE_ROLE	⇒	W_HSW_ROLE, R_HSE_ROLE
#	◇ 西DBサーバ
#	ユーザ名	通常運用時付与するロール	激甚運運用時付与するロール
#	dbkse		R_KSE_ROLE, R_KSW_ROLE	⇒	W_KSE_ROLE, R_KSW_ROLE
#	dbksw		W_KSW_ROLE, R_KSE_ROLE
#	dboge		R_OGE_ROLE, R_OGW_ROLE	⇒	W_OGE_ROLE, R_OGW_ROLE
#	dbogw		W_OGW_ROLE, R_OGE_ROLE
#	dbhse		R_HSE_ROLE, R_HSW_ROLE	⇒	W_HSE_ROLE, R_HSW_ROLE
#	dbhsw		W_HSW_ROLE, R_HSE_ROLE
#
# 特記事項      ：
#	１．どちらのサイト（東サイト及び西サイト）で激甚運用及び通常運用への
#		戻しかを判断するのは、ホスト名（hostname）で行う。
#	２．本スクリプトからSQLファイルを読み込む	2005.10.27
#
# 作成          ：新規作成	2005.06.05	杉本昌司
#				：修正		2005.10.27	ロールを使った権限の変更は接続中
#										のセッションに対しては、効かない
#										ため直接テーブルに対する
#										オブジェクト権限をユーザに付与、
#										剥奪するように追加した。
#										また、シーケンスの権限もロール
#										ではなく、ユーザに振り直す必要
#										があるので追加した。
#				　修正		2005.10.28	激甚切戻し時の更新権限剥奪では、
#										コネクションプールを使っていると
#										効かないようなので、激甚運用
#										していた側の副スキーマにアクセス
#										していたユーザのセッションを
#										KILLする。
#				　修正		2005.11.08	激甚切替機能APからはUNIXユーザ
#										ORACLEで実行されるがseskill.sh
#										へのPATHがなかったので絶対PATH
#										に変更した。
#										同時に権限付与、剥奪のSQLも絶対
#										PATHに変更した。
#				　修正		2006.03.01	地図情報表示システムは激甚切戻時
#										のセッションKILLを行うとiLiteを
#										再起動しなければならず、現状では
#										運用対処をしなければならなくなる
#										ため地図情報表示システムのユーザ
#										DBOGE,DBOGWはセッションKILLを
#										しないようにした。
#
#				 修正		2012.08.01	MaRIA2 地図情報表示システムユーザ削除
#-----------------------------------------------------------------------
#-----------------------------------------------------------------------
#	前処理（各種変数の設定）
#-----------------------------------------------------------------------
# プロセスIDを設定
set Pid=$$

# 本ツールのPATHを設定
set Tooldir='/newops/dbtool/GEKIJIN'

# ログファイルの設定
set Logfile='/var/aplog/dbtool/upgrant.'$Pid'.log'

# SQLPLUSログインユーザ（SYSTEM）のアカウントを設定する
set User='SYSTEM'
set Passwd='SYSTEM0'
set Account=$User'/'$Passwd

# ログファイルを一旦作成する
touch $Logfile

#-----------------------------------------------------------------------
#	前処理（環境変数の設定）
#-----------------------------------------------------------------------
set path=(. /opt/oracle/product/11.2.0 /usr/sbin /usr/bin /opt/ansic/bin /usr/ccs/bin /usr/contrib/bin /usr/contrib/Q4/bin /opt/perl/bin /opt/ipf/bin /opt/hparray/bin /opt/nettladm/bin /opt/fcms/bin /opt/atok/bin /usr/bin/X11 /opt/sec_mgmt/bastille/bin /opt/resmon/bin /opt/gnome/bin /opt/ignite/bin /usr/contrib/kwdb/bin /opt/mozilla /opt/wbem/bin /opt/wbem/sbin /opt/graphics/common/bin /opt/mx/bin /opt/sec_mgmt/spc/bin /opt/upgrade/bin /usr/contrib/bin/X11 /opt/aCC/bin /opt/caliper/bin /opt/perf/bin /opt/langtools/bin /opt/sps/sbin /opt/OV/bin/OpC /opt/OV/bin /opt/omni/bin /sbin /home/root)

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
	set Sight = 'EAST'
else if($Host == "ksedbs22") then
	setenv ORACLE_SID ale2
	set Sight = 'EAST'
else if($Host == "kswdbs21") then
	setenv ORACLE_SID alw1
	set Sight = 'WEST'
else if($Host == "kswdbs22") then
	setenv ORACLE_SID alw2
	set Sight = 'WEST'
else
	echo 'ERROR: 取得したホスト名はDBサーバでないか不明なサーバです。' | tee -a $Logfile
	exit 1
endif

#-----------------------------------------------------------------------
#	引数の確認
#-----------------------------------------------------------------------
# 引数の数チェック
if($#argv != 1) then
	# 引数の数が１つでない場合は全てエラー
	echo 'ERROR: 引数に更新権限付与・取消識別を１つだけ指定してください。' | tee -a $Logfile
	exit 1
endif

if($argv[1] != 0 && $argv[1] != 1) then
	# 引数の値が０か１でない場合は全てエラー 
	echo 'ERROR: 引数の値は"0"（更新権限取消）か"1"（更新権限付与）でないとなりません。' | tee -a $Logfile
	exit 1
endif

# 引数の更新権限付与・取消識別を変数に設定する
set Gflg = $argv[1]

#-----------------------------------------------------------------------
#	本処理
#-----------------------------------------------------------------------
if($Gflg == 0) then			# 更新権限取消（検索権限のみにする）の場合
	# サイトにより更新権限を付与するロールを判断する（EAST or WEST）

	#-------------------------------------------------------------------
	#
	# 東サイトで行っていた激甚運用が通常運用に戻る場合
	#
	if($Sight == "EAST") then
		#ユーザ名	激甚運用時付与するロール	通常運用時付与するロール
		#dbksw		W_KSW_ROLE, R_KSE_ROLE	⇒	R_KSW_ROLE, R_KSE_ROLE
		#dbogw		W_OGW_ROLE, R_OGE_ROLE	⇒	R_OGW_ROLE, R_OGE_ROLE
		#dbhsw		W_HSW_ROLE, R_HSE_ROLE	⇒	R_HSW_ROLE, R_HSE_ROLE
		# 上記のようにロールを付与しなおして西スキーマに属するテーブル
		# は検索しかできないようにする
		sqlplus $Account <<SQL >>& $Logfile 
			GRANT R_KSW_ROLE TO DBKSW;
			REVOKE W_KSW_ROLE FROM DBKSW;

----#			GRANT R_OGW_ROLE TO DBOGW;
----#			REVOKE W_OGW_ROLE FROM DBOGW;
----#
			GRANT R_HSW_ROLE TO DBHSW;
			REVOKE W_HSW_ROLE FROM DBHSW;

			exit;
SQL
#		ロールはロールで残すので、ロールに対する操作も必要なため、
#		上記は残したままで、以下を追加	2005.10.27
#
# 		西スキーマに属するテーブルは検索しかできないようにする
#		検索権限を西ユーザに付与
		set Sqlfile=$Tooldir'/grant_r_west.sql'	# 2005.11.08
		sqlplus $Account <<SQL >>& $Logfile 
			@ $Sqlfile
			exit;
SQL
#		更新権限を西ユーザから剥奪
		set Sqlfile=$Tooldir'/revoke_w_west.sql'	# 2005.11.08
		sqlplus $Account <<SQL >>& $Logfile 
			@ $Sqlfile
			exit;
SQL
		# 副スキーマにアクセスしていたユーザのセッションKILL
		$Tooldir/seskill.sh DBKSW
#	2006.03.01 地図情報表示システムはセッションKILLしないため
#		$Tooldir/seskill.sh DBOGW
		$Tooldir/seskill.sh DBHSW
	#-------------------------------------------------------------------
	#
	# 西サイトで行っていた激甚運用が通常運用に戻る場合
	#
	else if($Sight == "WEST") then
		#ユーザ名	激甚運用時付与するロール	通常運用時付与するロール
		#dbkse		W_KSE_ROLE, R_KSW_ROLE	⇒	R_KSE_ROLE, R_KSW_ROLE
		#dboge		W_OGE_ROLE, R_OGW_ROLE	⇒	R_OGE_ROLE, R_OGW_ROLE
		#dbhse		W_HSE_ROLE, R_HSW_ROLE	⇒	R_HSE_ROLE, R_HSW_ROLE
		# 上記のようにロールを付与しなおして東スキーマに属するテーブル
		# は検索しかできないようにする
		sqlplus $Account <<SQL >>& $Logfile 
			GRANT R_KSE_ROLE TO DBKSE;
			REVOKE W_KSE_ROLE FROM DBKSE;

----#			GRANT R_OGE_ROLE TO DBOGE;
----#			REVOKE W_OGE_ROLE FROM DBOGE;
----#
			GRANT R_HSE_ROLE TO DBHSE;
			REVOKE W_HSE_ROLE FROM DBHSE;

			exit;
SQL
#		ロールはロールで残すので、ロールに対する操作も必要なため、
#		上記は残したままで、以下を追加	2005.10.27
#
# 		東スキーマに属するテーブルは検索しかできないようにする
#		検索権限を東ユーザに付与
		set Sqlfile=$Tooldir'/grant_r_east.sql'	# 2005.11.08
		sqlplus $Account <<SQL >>& $Logfile 
			@ $Sqlfile
			exit;
SQL
#		更新権限を東ユーザから剥奪
		set Sqlfile=$Tooldir'/revoke_w_east.sql'	# 2005.11.08
		sqlplus $Account <<SQL >>& $Logfile 
			@ $Sqlfile
			exit;
SQL
		# 副スキーマにアクセスしていたユーザのセッションKILL
		$Tooldir/seskill.sh DBKSE
#	2006.03.01 地図情報表示システムはセッションKILLしないため
#		$Tooldir/seskill.sh DBOGE
		$Tooldir/seskill.sh DBHSE
	endif
else if($Gflg == 1) then	# 更新権限付与の場合
	# サイトにより更新権限を付与するロールを判断する（EAST or WEST）

	#-------------------------------------------------------------------
	#
	# 東サイトで激甚運用する場合
	#
	if($Sight == "EAST") then
		#ユーザ名	通常運用時付与するロール	激甚運用時付与するロール
		#dbksw		R_KSW_ROLE, R_KSE_ROLE	⇒	W_KSW_ROLE, R_KSE_ROLE
		#dbogw		R_OGW_ROLE, R_OGE_ROLE	⇒	W_OGW_ROLE, R_OGE_ROLE
		#dbhsw		R_HSW_ROLE, R_HSE_ROLE	⇒	W_HSW_ROLE, R_HSE_ROLE
		# 上記のようにロールを付与しなおして西スキーマに属するテーブル
		# を更新できるようにする
		sqlplus $Account <<SQL >>& $Logfile 
			GRANT W_KSW_ROLE TO DBKSW;
			REVOKE R_KSW_ROLE FROM DBKSW;

----#			GRANT W_OGW_ROLE TO DBOGW;
----#			REVOKE R_OGW_ROLE FROM DBOGW;
----#
			GRANT W_HSW_ROLE TO DBHSW;
			REVOKE R_HSW_ROLE FROM DBHSW;

			exit;
SQL
#		ロールはロールで残すので、ロールに対する操作も必要なため、
#		上記は残したままで、以下を追加	2005.10.27
#
#		西スキーマに属するテーブルを更新できるようにする
#		更新権限を西ユーザに付与
		set Sqlfile=$Tooldir'/grant_w_west.sql'	# 2005.11.08
		sqlplus $Account <<SQL >>& $Logfile 
			@ $Sqlfile
			exit;
SQL
#		シーケンスの検索権限を西ユーザに付与
		set Sqlfile=$Tooldir'/grant_seq_west.sql'	# 2005.11.08
		sqlplus $Account <<SQL >>& $Logfile 
			@ $Sqlfile
			exit;
SQL
#		検索権限を西ユーザから剥奪
		set Sqlfile=$Tooldir'/revoke_r_west.sql'	# 2005.11.08
		sqlplus $Account <<SQL >>& $Logfile 
			@ $Sqlfile
			exit;
SQL
	#-------------------------------------------------------------------
	#
	# 西サイトで激甚運用する場合
	#
	else if($Sight == "WEST") then
		#ユーザ名	通常運用時付与するロール	激甚運用時付与するロール
		#dbkse		R_KSE_ROLE, R_KSW_ROLE	⇒	W_KSE_ROLE, R_KSW_ROLE
		#dboge		R_OGE_ROLE, R_OGW_ROLE	⇒	W_OGE_ROLE, R_OGW_ROLE
		#dbhse		R_HSE_ROLE, R_HSW_ROLE	⇒	W_HSE_ROLE, R_HSW_ROLE
		# 上記のようにロールを付与しなおして東スキーマに属するテーブル
		# を更新できるようにする
		sqlplus $Account <<SQL >>& $Logfile 
			GRANT W_KSE_ROLE TO DBKSE;
			REVOKE R_KSE_ROLE FROM DBKSE;

----#			GRANT W_OGE_ROLE TO DBOGE;
----#			REVOKE R_OGE_ROLE FROM DBOGE;
----#
			GRANT W_HSE_ROLE TO DBHSE;
			REVOKE R_HSE_ROLE FROM DBHSE;

			exit;
SQL
#		ロールはロールで残すので、ロールに対する操作も必要なため、
#		上記は残したままで、以下を追加	2005.10.27
#
#		東スキーマに属するテーブルを更新できるようにする
#		更新権限を東ユーザに付与
		set Sqlfile=$Tooldir'/grant_w_east.sql'	# 2005.11.08
		sqlplus $Account <<SQL >>& $Logfile 
			@ $Sqlfile
			exit;
SQL
#		シーケンスの検索権限を西ユーザに付与
		set Sqlfile=$Tooldir'/grant_seq_east.sql'	# 2005.11.08
		sqlplus $Account <<SQL >>& $Logfile 
			@ $Sqlfile
			exit;
SQL
#		検索権限を東ユーザから剥奪
		set Sqlfile=$Tooldir'/revoke_r_east.sql'	# 2005.11.08
		sqlplus $Account <<SQL >>& $Logfile 
			@ $Sqlfile
			exit;
SQL
	endif
endif

#-----------------------------------------------------------------------
#   ログファイルに異常がないか確認する
#-----------------------------------------------------------------------
egrep 'ORA-|Error' $Logfile > /dev/null
set Status=$status
if ($Status != 1) then  #復旧実行異常時
	echo 'ERROR: ORACLEエラーが発生しました。' | tee -a $Logfile
	egrep 'ORA-|Error' $Logfile
	exit 1
endif

#-----------------------------------------------------------------------
#	後処理
#-----------------------------------------------------------------------
rm -f $Logfile

# 正常終了を標準出力
echo 'END:'

exit 0

