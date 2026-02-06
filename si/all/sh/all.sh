#!/bin/sh
# *****************************************************************************
# [機能名] newopsビルド処理　検証
# [コマンド書式] ./all.sh
# [SV種別] 監視SV,計測SV,通信SV,配信・業務SV
# [パラメータ説明] なし
# *****************************************************************************

### 時間取得処理 ###
get_date(){

DATE_YY=`date +%Y`
DATE_MM=`date +%m`
DATE_DD=`date +%d`
DATE_hh=`date +%H`
DATE_mm=`date +%M`
DATE_ss=`date +%S`
DATE_DATA="$DATE_YY/$DATE_MM/$DATE_DD"  # 日付
TIME_DATA="$DATE_hh:$DATE_mm:$DATE_ss"  # 時刻
DATE_DATA2="$DATE_YY$DATE_MM$DATE_DD"   # 日付2
#DATE_DATA2="$DATE_YY$DATE_MM$DATE_DD$DATE_hh:$DATE_mm:$DATE_ss"  # 日付+時刻
}


### log出力処理 ###
ap_log(){

LOGAPDIR="/home/build/nops/repo/nops/si/all/sh/"
#LOGAPDIR="/tmp/shtest/build/nops/repo/nops/si/all/sh/"
LOGSVDIR="${SHNAME}log"
LOGDIR=$LOGAPDIR$LOGSVDIR

if [ ! -d "$LOGAPDIR/$LOGSVDIR" ]; then
   cd $LOGAPDIR
   mkdir $LOGSVDIR
fi

get_date      # 日付取得
SYS_TYP="KS"  # システム区分
FNC_TYP="newopsビルド処理"  # 機能名

case ${PRIORITY} in
"DEBUG")
   LOG_TYP="DBG"  # ログ種類 デバッグ
   if [ ! -f ${LOGDIR}/${SERVERNAME}_${DATE_DATA2}.log ]; then
      echo [${PRIORITY}]'|'${DATE_DATA}'|'${TIME_DATA}'|'${LOG_TYP}'|'${SYS_TYP}'|'${FNC_TYP}'|'${USR_ID}'|'${SERVER}'|'${HOST}'|'${SERVERNAME}'|'${MSG_ID}'|'${MSG}  >  ${LOGDIR}/${SERVERNAME}_${DATE_DATA2}.log
   else
      echo [${PRIORITY}]'|'${DATE_DATA}'|'${TIME_DATA}'|'${LOG_TYP}'|'${SYS_TYP}'|'${FNC_TYP}'|'${USR_ID}'|'${SERVER}'|'${HOST}'|'${SERVERNAME}'|'${MSG_ID}'|'${MSG}  >>  ${LOGDIR}/${SERVERNAME}_${DATE_DATA2}.log
   fi
   ;;
"INFO ")
   LOG_TYP="INF"  # ログ種類 情報
   if [ ! -f ${LOGDIR}/${SERVERNAME}_${DATE_DATA2}.log ]; then
      echo [${PRIORITY}]'|'${DATE_DATA}'|'${TIME_DATA}'|'${LOG_TYP}'|'${SYS_TYP}'|'${FNC_TYP}'|'${USR_ID}'|'${SERVER}'|'${HOST}'|'${SERVERNAME}'|'${MSG_ID}'|'${MSG}  >  ${LOGDIR}/${SERVERNAME}_${DATE_DATA2}.log
   else
      echo [${PRIORITY}]'|'${DATE_DATA}'|'${TIME_DATA}'|'${LOG_TYP}'|'${SYS_TYP}'|'${FNC_TYP}'|'${USR_ID}'|'${SERVER}'|'${HOST}'|'${SERVERNAME}'|'${MSG_ID}'|'${MSG}  >>  ${LOGDIR}/${SERVERNAME}_${DATE_DATA2}.log
   fi
   ;;
"WARN ")
   LOG_TYP="WRN"  # ログ種類 警告
   if [ ! -f ${LOGDIR}/${SERVERNAME}_${DATE_DATA2}.log ]; then
      echo [${PRIORITY}]'|'${DATE_DATA}'|'${TIME_DATA}'|'${LOG_TYP}'|'${SYS_TYP}'|'${FNC_TYP}'|'${USR_ID}'|'${SERVER}'|'${HOST}'|'${SERVERNAME}'|'${MSG_ID}'|'${MSG}  >  ${LOGDIR}/${SERVERNAME}_${DATE_DATA2}.log
   else
      echo [${PRIORITY}]'|'${DATE_DATA}'|'${TIME_DATA}'|'${LOG_TYP}'|'${SYS_TYP}'|'${FNC_TYP}'|'${USR_ID}'|'${SERVER}'|'${HOST}'|'${SERVERNAME}'|'${MSG_ID}'|'${MSG}  >>  ${LOGDIR}/${SERVERNAME}_${DATE_DATA2}.log
   fi
   ;;
"ERROR")
   LOG_TYP="ERR"  # ログ種類 エラー
   if [ ! -f ${LOGDIR}/${SERVERNAME}_${DATE_DATA2}.log ]; then
      echo [${PRIORITY}]'|'${DATE_DATA}'|'${TIME_DATA}'|'${LOG_TYP}'|'${SYS_TYP}'|'${FNC_TYP}'|'${USR_ID}'|'${SERVER}'|'${HOST}'|'${SERVERNAME}'|'${MSG_ID}'|'${MSG}  >  ${LOGDIR}/${SERVERNAME}_${DATE_DATA2}.log
   else
      echo [${PRIORITY}]'|'${DATE_DATA}'|'${TIME_DATA}'|'${LOG_TYP}'|'${SYS_TYP}'|'${FNC_TYP}'|'${USR_ID}'|'${SERVER}'|'${HOST}'|'${SERVERNAME}'|'${MSG_ID}'|'${MSG}  >>  ${LOGDIR}/${SERVERNAME}_${DATE_DATA2}.log
   fi
   ;;
"FATAL")
   LOG_TYP="FTL"  # ログ種類 致命的なエラー
   if [ ! -f ${LOGDIR}/${SERVERNAME}_${DATE_DATA2}.log ]; then
      echo [${PRIORITY}]'|'${DATE_DATA}'|'${TIME_DATA}'|'${LOG_TYP}'|'${SYS_TYP}'|'${FNC_TYP}'|'${USR_ID}'|'${SERVER}'|'${HOST}'|'${SERVERNAME}'|'${MSG_ID}'|'${MSG}  >  ${LOGDIR}/${SERVERNAME}_${DATE_DATA2}.log
   else
      echo [${PRIORITY}]'|'${DATE_DATA}'|'${TIME_DATA}'|'${LOG_TYP}'|'${SYS_TYP}'|'${FNC_TYP}'|'${USR_ID}'|'${SERVER}'|'${HOST}'|'${SERVERNAME}'|'${MSG_ID}'|'${MSG}  >>  ${LOGDIR}/${SERVERNAME}_${DATE_DATA2}.log
   fi
   ;;
esac
}

###   MAIN   ###
# newopsビルド処理初期設定 #

SHNAME="build"
SERVERNAME=`hostname`
SERVERTYPE=""
HOST=`grep ${SERVERNAME} /etc/hosts | head -n 1 | cut -d ' ' -f1`
echo "`date` ${HOST} ${SERVERNAME} ビルド処理開始"

logdir="./buildlog/"
client_logfile="${logdir}client_build.log"
client_win7_logfile="${logdir}client_win7_build.log"
measurement_logfile="${logdir}measurement_build.log"
mediation_ms_logfile="${logdir}mediation_ms_build.log"
mediation_siru_logfile="${logdir}mediation_siru_build.log"
monitoring_logfile="${logdir}monitoring_build.log"
operation_logfile="${logdir}operation_build.log"
publishing_logfile="${logdir}publishing_build.log"
err_logfile="${logdir}err_build.log"
operation5_logfile="${logdir}operation5_build.log"


if [ ! -d ${logdir} ] ; then
    mkdir ${logdir}
#else
#    ls ${logdir}* > /dev/null 2>&1 && rm ${logdir}*
fi

#ls | grep *.log > /dev/null && rm *.log

# ログ出力 #
PRIORITY="INFO " USR_ID="" MSG_ID="BLDI001"
MSG="環境１・環境２　newopsビルド処理開始"     # メッセージ
ap_log

while [ 0 ];
do
	echo ""
	echo ""
	echo ""
	echo "  リリースするバージョンタグを入力してください。  "
	echo "  （処理をキャンセルして終了する場合はqと入力してください。）  "
	echo -n "  ："

	read strVersion

	if [ "${strVersion}" = "" ] ; then
		echo "バージョンタグが入力されていません。"
	else
		if [ "${strVersion}" = "q" ]; then
			echo "done"
		else

#			perl -e "if (${strVersion} =~ /v1_20[0-9][0-9][01][0-9][0-3][0-9][0-2][0-9][0-5][0-9]_(AL|M1|M2)/ ) {exit(1);} else {exit(0)}"
#			if [ $? = 1 ] ; then
				echo ${strVersion} > ../../../../../dist/syougai_west/version.dat
				echo ${strVersion} > ../../../../../dist/seinou_east/version.dat
				break
#			else
#				echo ""
#				echo "リリースタグの形式が誤っています。"
#				echo ""
#				echo "【リリースタグ形式】　　全て1バイト文字"
#				echo "新OpSの１版 ＿ 開放日時 ＿ リリース先マシン番号"
#				echo ""
#				echo "例）　v1_200602141800_AL"
#				echo ""
#				echo ""
#			fi
		fi
	fi
done

failmes=""
while [ 0 ];
do
	echo ""
	echo ""
	echo "  ビルドアプリケーション選択メニュー   "
	echo ""
	echo "  0:全アプリケーション"
	echo "  1:計測情報収集サーバ  "
	echo "  2:通信サーバ（MURE/SNMP)  "
	echo "  3:通信サーバ（SIRU）  "
	echo "  4:監視サーバ  "
	echo "  5:業務サーバ  "
	echo "  6:配信サーバ  "
	echo "  7:端末（Windows10 x64）  "
	echo "  8:端末（Windows 7 x84）"
	echo "  9:業務サーバ5  "
	echo ""
	echo "  q:処理をキャンセルして終了する  "
	echo ""
	echo "  ビルドするアプリケーションの番号を入力してください  "
	echo "    (何も入力しなければ全アプリケーションをビルドします)  "
	echo -n "："

	read intMenuno

	case ${intMenuno} in
	  0 | "") 

		echo "`date` ${HOST} ${SERVERNAME} 全アプリケーションのビルド処理開始"
		# ログ出力 #
		PRIORITY="INFO " USR_ID="" MSG_ID="BLDI002"
		MSG="全アプリケーションのビルド処理開始"     # メッセージ
		ap_log

		echo "`date` ${HOST} ${SERVERNAME} Win10端末ビルド処理開始"
		# ログ出力 #
		PRIORITY="INFO " USR_ID="" MSG_ID="BLDI003" MSG="Win10端末ビルド処理開始"     # メッセージ
		ap_log

		./client.sh 1>> "${client_logfile}" 2>> "${err_logfile}"
		if [ "$?" != "0" ];then
			SERVERTYPE="Client"
			break
		fi

        echo "`date` ${HOST} ${SERVERNAME} Win7端末ビルド処理開始"
        # ログ出力 #
        PRIORITY="INFO " USR_ID="" MSG_ID="BLDI003" MSG="Win7端末ビルド処理開始"     # メッセージ
        ap_log

        ./client_win7.sh 1>> "${client_win7_logfile}" 2>> "${err_logfile}"
        if [ "$?" != "0" ];then
            SERVERTYPE="ClientWin7"
            break
        fi


		echo "`date` ${HOST} ${SERVERNAME} 計測情報収集サーバビルド処理開始"
		# ログ出力 #
		PRIORITY="INFO " USR_ID="" MSG_ID="BLDI004" MSG="計測情報収集サーバビルド処理開始"     # メッセージ
		ap_log

		./measurement.sh 1>> "${measurement_logfile}" 2>> "${err_logfile}"
		if [ "$?" != "0" ];then
			SERVERTYPE="MeasurementServer"
			break
		fi

		echo "`date` ${HOST} ${SERVERNAME} 通信サーバ（MURE/SNMP）ビルド処理開始"
		# ログ出力 #
		PRIORITY="INFO " USR_ID="" MSG_ID="BLDI005"
		MSG="通信サーバ（MURE/SNMP）ビルド処理開始"     # メッセージ
		ap_log

		./mediation_ms.sh 1>> "${mediation_ms_logfile}" 2>> "${err_logfile}"
		if [ "$?" != "0" ];then
			SERVERTYPE="MediationServer_MS"
			break
		fi

		echo "`date` ${HOST} ${SERVERNAME} 通信サーバ（SIRU）ビルド処理開始"
		# ログ出力 #
		PRIORITY="INFO " USR_ID="" MSG_ID="BLDI006"
		MSG="通信サーバ（SIRU）ビルド処理開始"     # メッセージ
		ap_log

		./mediation_siru.sh 1>> "${mediation_siru_logfile}" 2>> "${err_logfile}"
		if [ "$?" != "0" ];then
			SERVERTYPE="MediationServer_SIRU"
			break
		fi

		echo "`date` ${HOST} ${SERVERNAME} 監視サーバビルド処理開始"
		# ログ出力 #
		PRIORITY="INFO " USR_ID="" MSG_ID="BLDI007"
		MSG="監視サーバビルド処理開始"     # メッセージ
		ap_log

		./monitoring.sh 1>> "${monitoring_logfile}" 2>> "${err_logfile}"
		if [ "$?" != "0" ];then
			SERVERTYPE="MonitoringServer"
			break
		fi

		echo "`date` ${HOST} ${SERVERNAME} 業務サーバビルド処理開始"
		# ログ出力 #
		PRIORITY="INFO " USR_ID="" MSG_ID="BLDI008"
		MSG="業務サーバビルド処理開始"     # メッセージ
		ap_log

		./operation.sh 1>> ${operation_logfile} 2>> "${err_logfile}"
		if [ "$?" != "0" ];then
			SERVERTYPE="OperationServer"
			break
		fi

		echo "`date` ${HOST} ${SERVERNAME} 配信サーバビルド処理開始"
		# ログ出力 #
		PRIORITY="INFO " USR_ID="" MSG_ID="BLDI009"
		MSG="配信サーバビルド処理開始"     # メッセージ
		ap_log

		./publishing.sh 1>> ${publishing_logfile} 2>> "${err_logfile}"
		if [ "$?" != "0" ];then
			SERVERTYPE="PublishingServer"
			break
		fi

		break
		;;

	  1)
		echo "`date` ${HOST} ${SERVERNAME} 計測情報収集サーバビルド処理開始"
		# ログ出力 #
		PRIORITY="INFO " USR_ID="" MSG_ID="BLDI004"
		MSG="計測情報収集サーバビルド処理開始"     # メッセージ
		ap_log

		./measurement.sh 1>> "${measurement_logfile}" 2>> "${err_logfile}"
		if [ "$?" != "0" ];then
			SERVERTYPE="MeasurementServer"
		fi
		break
		;;

	  2)
		echo "`date` ${HOST} ${SERVERNAME} 通信サーバ（MURE/SNMP）ビルド処理開始"
		# ログ情報セット #
		PRIORITY="INFO " USR_ID="" MSG_ID="BLDI005"                                   # メッセージＩＤ xxxxxxx
		MSG="通信サーバ（MURE/SNMP）ビルド処理開始"     # メッセージ
		# ログ出力 #
		ap_log

		./mediation_ms.sh 1>> "${mediation_ms_logfile}" 2>> "${err_logfile}"
		if [ "$?" != "0" ];then
			SERVERTYPE="MediationServer_MS"
		fi
		break
		;;

	  3)
		echo "`date` ${HOST} ${SERVERNAME} 通信サーバ（SIRU）ビルド処理開始"
		# ログ出力 #
		PRIORITY="INFO " USR_ID="" MSG_ID="BLDI006"                                   # メッセージＩＤ xxxxxxx
		MSG="通信サーバ（SIRU）ビルド処理開始"     # メッセージ
		ap_log

		./mediation_siru.sh 1>> "${mediation_siru_logfile}" 2>> "${err_logfile}"
		if [ "$?" != "0" ];then
			SERVERTYPE="MediationServer_SIRU"
		fi
		break
		;;

	  4)
		echo "`date` ${HOST} ${SERVERNAME} 監視サーバビルド処理開始"
		# ログ出力 #
		PRIORITY="INFO " USR_ID="" MSG_ID="BLDI007"
		MSG="監視サーバビルド処理開始"     # メッセージ
		ap_log

		./monitoring.sh 1>> "${monitoring_logfile}" 2>> "${err_logfile}"
		if [ "$?" != "0" ];then
			SERVERTYPE="MonitoringServer"
		fi
		break
		;;

	  5)
		echo "`date` ${HOST} ${SERVERNAME} 業務サーバビルド処理開始"
		# ログ出力 #
		PRIORITY="INFO " USR_ID="" MSG_ID="BLDI008"
		MSG="業務サーバビルド処理開始"     # メッセージ
		ap_log

		./operation.sh 1>> ${operation_logfile} 2>> "${err_logfile}"
		if [ "$?" != "0" ];then
			SERVERTYPE="OperationServer"
		fi
		
		break
		;;

	  6)
		echo "`date` ${HOST} ${SERVERNAME} 配信サーバビルド処理開始"
		# ログ出力 #
		PRIORITY="INFO " USR_ID="" MSG_ID="BLDI009"
		MSG="配信サーバビルド処理開始"     # メッセージ
		ap_log

		./publishing.sh 1>> ${publishing_logfile} 2>> "${err_logfile}"
		if [ "$?" != "0" ];then
			SERVERTYPE="PublishingServer"
		fi
		break
		;;

	  7)
		echo "`date` ${HOST} ${SERVERNAME} Win10端末ビルド処理開始"
		# ログ出力 #
		PRIORITY="INFO " USR_ID="" MSG_ID="BLDI003"
		MSG="Win10端末ビルド処理開始"     # メッセージ
		ap_log

		./client.sh 1>> ${client_logfile} 2>> "${err_logfile}"
		if [ "$?" != "0" ];then
			SERVERTYPE="Client"
		fi
		break
		;;

      8)
        echo "`date` ${HOST} ${SERVERNAME} Win7端末ビルド処理開始"
        # ログ出力 #
        PRIORITY="INFO " USR_ID="" MSG_ID="BLDI003"
        MSG="Win7端末ビルド処理開始"     # メッセージ
        ap_log

        ./client_win7.sh 1>> ${client_logfile} 2>> "${err_logfile}"
        if [ "$?" != "0" ];then
            SERVERTYPE="Client"
        fi
        break
        ;;

      9)
		echo "`date` ${HOST} ${SERVERNAME} 業務サーバ5ビルド処理開始"
		# ログ出力 #
		PRIORITY="INFO " USR_ID="" MSG_ID="BLDI011"
		MSG="業務サーバ5ビルド処理開始"     # メッセージ
		ap_log

		./operation.sh 1>> ${operation5_logfile} 2>> "${err_logfile}"
		if [ "$?" != "0" ];then
			SERVERTYPE="OperationServer"
		fi
		break
		;;

	  q)
		break
		;;

	  *) echo "不正な番号が入力されました。"
		;;
	esac

done

if [ "${SERVERTYPE}" != "" ]; then
   echo "`date` ${HOST} ${SERVERNAME} ${SERVERTYPE}のビルドが失敗しました。 newopsビルド処理異常終了"
   # ログ出力 #
   PRIORITY="ERROR" USR_ID="" MSG_ID="BLDE001"
   MSG="${SERVERTYPE}のビルドが失敗しました"                  # メッセージ
   ap_log

	echo "BUILD FAILED"
   exit 1
fi

echo "`date` ${HOST} ${SERVERNAME} newopsビルド処理正常終了"
# ログ出力 #
PRIORITY="INFO " USR_ID="" MSG_ID="BLDI010"
MSG="環境１・環境２　newopsビルド処理正常終了" # メッセージ
ap_log

echo 'done'
exit 0
