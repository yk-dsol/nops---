#!/usr/bin/csh
#-----------------------------------------------------------------------
#
# システム名    ：新ＯｐＳ　Ｖ１Ｒ１
#
# モジュール名  ：orastop.sh　激甚切替時のPKG(ORACLE)の停止
#
# ファイルタイプ：Ｃシェルスクリプト
#
# ファイル名    ：orastop.sh
#
# 機能概要      ：cmhaltpkgコマンドによりPKGを停止することでORACLEを
#				　停止する。
#
# コール方法    ：orastop.sh
#
# 引数          ：なし
#
# 標準入力　　　：なし
# 標準出力　　　：なし
# 標準エラー出力：なし
#
# 終了ステータス：正常　0
#　　　　　　　 ：異常　1
#
# 処理内容      ：cmhaltpkgコマンドでPKG1とPKG2の両方を落とす。
#
# 特記事項      ：なし
#
# 作成          ：新規作成	2005.10.11	杉本昌司
#
#-----------------------------------------------------------------------
#-----------------------------------------------------------------------
#	前処理（各種変数の設定）
#-----------------------------------------------------------------------
# プロセスIDを設定
set Pid=$$

# ログファイルの設定
set Logfile='/var/aplog/dbtool/orastop.'$Pid'.log'

# ログファイルを一旦作成する
touch $Logfile

#-----------------------------------------------------------------------
#	前処理（環境変数の設定）
#-----------------------------------------------------------------------
set path=(. /opt/oracle/product/11.2.0/bin /usr/sbin /usr/bin /opt/ansic/bin /usr/ccs/bin /usr/contrib/bin /usr/contrib/Q4/bin /opt/perl/bin /opt/ipf/bin /opt/hparray/bin /opt/nettladm/bin /opt/fcms/bin /opt/atok/bin /usr/bin/X11 /opt/sec_mgmt/bastille/bin /opt/resmon/bin /opt/gnome/bin /opt/ignite/bin /usr/contrib/kwdb/bin /opt/mozilla /opt/wbem/bin /opt/wbem/sbin /opt/graphics/common/bin /opt/mx/bin /opt/sec_mgmt/spc/bin /opt/upgrade/bin /usr/contrib/bin/X11 /opt/aCC/bin /opt/caliper/bin /opt/perf/bin /opt/langtools/bin /opt/sps/sbin /opt/OV/bin/OpC /opt/OV/bin /opt/omni/bin /sbin /home/root)

# ホスト名の取得
set Host=`hostname`
# 取得したホスト名からORACLE_SIDを設定する
if($Host == "ksedbs21" || $Host == "ksedbs22" ) then
	set Pkg1 = 'ale1_pkg'
	set Pkg2 = 'ale2_pkg'
else if($Host == "kswdbs21" || $Host == "kswdbs22" ) then
	set Pkg1 = 'alw1_pkg'
	set Pkg2 = 'alw2_pkg'
endif

#-----------------------------------------------------------------------
#	本処理
#-----------------------------------------------------------------------
# cmhaltpkgをPKG実行する

# PKG1の停止
/usr/sbin/cmhaltpkg $Pkg1 >>& $Logfile
set Status1 = $status

# PKG2の停止
/usr/sbin/cmhaltpkg $Pkg2 >>& $Logfile
set Status2 = $status

# cmhaltpkgの実行結果確認
if ($Status1 == 1 || $Status2 == 1) then
	echo 'ERROR: PKG(ORACLE)の停止に失敗しました。' | tee -a $Logfile
	exit 1
endif

#-----------------------------------------------------------------------
#	後処理
#-----------------------------------------------------------------------
rm -f $Logfile

# 正常終了を標準出力
echo 'END:'

exit 0

