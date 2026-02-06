# *****************************************************************************
# MaRIAIII期
# [機能名] 配布ファイル展開処理（ユーザ切替）　検証環境
# [コマンド書式] ./extract_su.sh $1
# [SV種別] 監視SV,計測SV,通信SV,配信・業務SV
# [パラメータ説明]
# $1 パッケージフォルダ名
# [履歴]2017/08/01 更新 飯島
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

LOGAPDIR="/var/aplog/"
#LOGAPDIR="/tmp/shtest/aplog/"
LOGSVDIR="${SHNAME}log"
LOGDIR=$LOGAPDIR$LOGSVDIR

if [ ! -d "$LOGAPDIR/$LOGSVDIR" ]; then
	cd $LOGAPDIR
	mkdir $LOGSVDIR
	chmod o+w $LOGSVDIR
fi

get_date      # 日付取得
SYS_TYP="KS"  # システム区分
FNC_TYP="Extract(su)"  # 機能名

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
chmod o+w ${LOGDIR}/${SERVERNAME}_${DATE_DATA2}.log
}


###   MAIN   ###
# 配布ファイル展開処理（ユーザ切替）初期設定 #
SERVERNAME=`hostname`
SERVERTYPE=""
HOST=`nslookup ${SERVERNAME} | grep Address: | tail -n 1 | awk '{print $2}'`

#execdir="/tmp/shtest/newops/raspberry"
execdir="/opt/newops/raspberry"
#logdir="/tmp/shtest/aplog/extractlog"
logdir="/var/aplog/extractlog"
newlmdir="${execdir}/newlm"
packagedir="${newlmdir}/$1"
errlogfile="${logdir}/${SERVERNAME}_`date +%Y%m%d`_err.log"

echo "`date` ${HOST} ${SERVERNAME} Extract-Process(su) Start"
SHNAME="extract"

#ログフォルダ整理
if [ ! -d ${logdir} ] ; then
    mkdir ${logdir}
	chmod o+w ${logdir}
fi

# ログ情報セット #
PRIORITY="INFO " USR_ID="" MSG_ID="ESUI001"
MSG="Extract(su) Start"     # メッセージ
# ログ出力 #
ap_log


# コマンドオプション数チェック #

if [ $# -ne 1 ]; then
   echo "`date` ${HOST} Invalid Number of Parameter. Extract(su) Failed"
   # ログ出力 #
   PRIORITY="ERROR" USR_ID="" MSG_ID="ESUE001"
   MSG="Invalid Number of Parameter."            # メッセージ
   ap_log
   exit 1
fi

#パッケージフォルダ名形式チェック
chkParam=`echo "$1" | sed 's/20[0-9][0-9][01][0-9][0-3][0-9]_[0-9][0-9]_[0-9][0-9]_[0-9][0-9]/OK/'`

if [ "${chkParam}" = "OK" ]; then
   echo "`date` ${HOST} Format of Package Folder Name  Check OK"
else
   echo "`date` ${HOST} Invalid Value of Parameter. Extract(su) Failed."
   # ログ出力 #
   PRIORITY="ERROR" USR_ID="" MSG_ID="ESUE002"
   MSG="Invalid Value of Parameter."    # メッセージ
   ap_log
   exit 1
fi

#サーバ別にユーザ変更＆配布ファイルを展開
case ${SERVERNAME} in

  ks?kei*)
	USERID="weblogic"
	GROUP="weblogic"
	SERVERTYPE="nops_MeasurementServer"
	;;

  # 170720 変更行
  #ks?tsn24 | ks?tsn28 | ks?tsn32)
  ks?tsn54 | ks?tsn58 | ks?tsn63 | ks?tsn64)
	USERID="newops01"
	GROUP="newops"
	SERVERTYPE="nops_MediationServer_SIRU"
	;;

  ks?tsn*)
	USERID="newops01"
	GROUP="newops"
	SERVERTYPE="nops_MediationServer_MS"
	;;

  ks?kns*)
	USERID="weblogic"
	GROUP="weblogic"
	SERVERTYPE="nops_MonitoringServer"
	;;

  ks?hag*)
	USERID="weblogic"
	GROUP="weblogic"
	if [ -e "${packagedir}/nops_OperationServer.tar.gz" ];then
		SERVERTYPE="nops_OperationServer"
	else
		if [ -e "${packagedir}/nops_PublishingServer.tar.gz" ];then
			SERVERTYPE="nops_PublishingServer"
		fi
	fi

	;;
*)
	echo "`date` specify servertype failed.　Extract(su) Failed."
	# ログ出力 #
	PRIORITY="ERROR" USR_ID="" MSG_ID="ESUE003"
	MSG="specify servertype failed."                     # メッセージ
	ap_log
	exit 1
	;;
esac


if [ ! -e "${packagedir}/${SERVERTYPE}.tar.gz" ];then
	echo "`date` Distribute file not found. Extract(su) Failed."
	# ログ出力 #
	PRIORITY="ERROR" USR_ID="" MSG_ID="ESUE004"                                # メッセージＩＤ xxxxxxx
	MSG="Distribute file not found."                     # メッセージ
	ap_log
	exit 1

else

	#パーミッション設定
	err_flg="1"
	chown "${USERID}:${GROUP}" "${packagedir}/${SERVERTYPE}.tar.gz" 2>> "${errlogfile}"
	if [ "$?" = "0" ];then 
		chmod u+rw "${packagedir}/${SERVERTYPE}.tar.gz" 2>> "${errlogfile}"

		if [ "$?" = "0" ];then 
			chmod uo+rw "${newlmdir}" 2>> "${errlogfile}"

			if [ "$?" = "0" ];then 
				chmod uo+rw "${packagedir}" 2>> "${errlogfile}"

				if [ "$?" = "0" ];then 
#					chmod  uo+x "${execdir}/extract_uxtest.sh" 2>> "${errlogfile}"
					chmod uo+x "${execdir}/extract.sh" 2>> "${errlogfile}"
					if [ "$?" = "0" ];then 
						err_flg="0"
					fi
				fi
			fi
		fi
	fi

	if [ "${err_flg}" != "0" ];then 
		echo "`date` Permission setting Failed. Extract(su) Failed."
		# ログ出力 #
		PRIORITY="ERROR" USR_ID="" MSG_ID="ESUE005"
		MSG="Permission setting Failed."                     # メッセージ
		ap_log
		exit 1
	fi

	#配布ファイル移動
	mv "${packagedir}"/*.tar.gz "${newlmdir}" 2>> "${errlogfile}"

	if [ "$?" != "0" ]; then
		echo "`date` Disribute File move Failed. Extract(su) Failed."
		# ログ出力 #
		PRIORITY="ERROR" USR_ID="" MSG_ID="ESUE006"
		MSG="Disribute File move Failed."                     # メッセージ
		ap_log
		exit 1
	fi

	su - "${USERID}" -c "${execdir}/extract.sh ${SERVERTYPE}" 2>> "${errlogfile}"
#	su - "${USERID}" -c "${execdir}/extract_uxtest.sh ${SERVERTYPE}" 2>> "${errlogfile}"

	if [ "$?" != "0" ]; then
		echo "`date` switch user failed. Extract(su) Failed."
		# ログ出力 #
		PRIORITY="ERROR" USR_ID="" MSG_ID="ESUE007"                                # メッセージＩＤ xxxxxxx
		MSG="switch user failed."                     # メッセージ
		ap_log
		exit 1
	fi
fi

echo "`date` ${HOST} ${SERVERNAME} Extract-Process(su) Completed"
# ログ出力 #
PRIORITY="INFO " USR_ID="" MSG_ID="ESUI002"                                   # メッセージＩＤ xxxxxxx
MSG="Extract-Process(su) Completed" # メッセージ
ap_log
exit 0
