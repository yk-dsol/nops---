# *****************************************************************************
# MaRIAIII期
# [機能名] 配布ファイル展開処理　検証環境　商用環境
# [コマンド書式] ./extract.sh $1
# [SV種別] 監視SV,計測SV,通信SV,配信・業務SV
# [パラメータ説明]
# $1 サーバ種別（配布ファイル名の拡張子より前の文字列）
# [前提条件] /opt/newops/raspberry/newlmに資材を置くこと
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
fi

get_date      # 日付取得
SYS_TYP="KS"  # システム区分
FNC_TYP="Extract"  # 機能名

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

SERVERTYPE="$1"

newlmdir="/opt/newops/raspberry/newlm"
#newlmdir="/tmp/shtest/newops/raspberry/newlm"
logdir="/var/aplog/extractlog"
#logdir="/tmp/shtest/aplog/extractlog"
errlogfile="${logdir}/${SERVERTYPE}_`date +%Y%m%d`_err.log"

SERVERNAME=`hostname`
HOST=`nslookup ${SERVERNAME} | grep Address: | tail -n 1 | awk '{print $2}'`
echo "`date` ${HOST} ${SERVERNAME} Extract-Process Start"
SHNAME="extract"
OSTYPE=`uname`

# ログ出力 #
PRIORITY="INFO " USR_ID="" MSG_ID="EXRI001"
MSG="Extract-Process Start"     # メッセージ
ap_log

#　ディレクトリ移動
cd "${newlmdir}" 2>> "${errlogfile}"
if [ ! "$?" = "0" ]; then
	echo "`date` Chage Directory Failed. Extract Failed."
	# ログ出力 #
	PRIORITY="ERROR" USR_ID="" MSG_ID="EXRE001"
	MSG="Extract Distribute File Failed."                     # メッセージ
	ap_log
	exit 1
fi

#配布ファイルを展開
# ログ出力 #
echo "`date` ${HOST} ${SERVERNAME} Extract Distribute File."
PRIORITY="INFO " USR_ID="" MSG_ID="EXRI002"
MSG="Extract Distribute File."     # メッセージ
ap_log

if [ "${OSTYPE}" = "HP-UX" ];then
	gzcat "${newlmdir}/${SERVERTYPE}.tar.gz" | tar xvf - "${SERVERNAME}" 2>> "${errlogfile}"
else
	zcat "${newlmdir}/${SERVERTYPE}.tar.gz" | tar xvf - "${SERVERNAME}" 2>> "${errlogfile}"
fi
if [ ! "$?" = "0" ]; then
	echo "`date` Extract Distribute File Failed. Extract Failed."
	# ログ出力 #
	PRIORITY="ERROR" USR_ID="" MSG_ID="EXRE001"
	MSG="Extract Distribute File Failed."                     # メッセージ
	ap_log
	exit 1
fi

#配布ファイルを年月日時分秒でbackup
# ログ出力 #
echo "`date` ${HOST} ${SERVERNAME} File Backup."
PRIORITY="INFO " USR_ID="" MSG_ID="EXRI003"
MSG="File Backup."     # メッセージ
ap_log

mv "${newlmdir}/${SERVERTYPE}.tar.gz" "${newlmdir}/${SERVERTYPE}"`date "+%Y%m%d%H%M%S"`".tar.gz" 2>> "${errlogfile}"
if [ ! "$?" = "0" ]; then
	echo "`date` File Backup Failed. Extract Failed."
	# ログ出力 #
	PRIORITY="ERROR" USR_ID="" MSG_ID="EXRE002"
	MSG="File Backup Failed."                     # メッセージ
	ap_log
	exit 1
fi

#3世代前の配布ファイルを削除
# ログ出力 #
echo "`date` ${HOST} ${SERVERNAME} Delete exists file."
PRIORITY="INFO " USR_ID="" MSG_ID="EXRI004"                                   # メッセージＩＤ xxxxxxx
MSG="Delete exists file."     # メッセージ
ap_log

rmfile=`ls -t "${newlmdir}/$SERVERTYPE"*.tar.gz | awk '{data[FNR] = $0} END {print data[3]}'` 2>> "${errlogfile}"
if [ -e "${rmfile}" ]; then
	rm -f "${rmfile}" 2>> "${errlogfile}"
	if [ -e "${rmfile}" ]; then
		# ログ出力 #
		echo "`date` Delete exists file failed. Extract Failed."
		PRIORITY="ERROR" USR_ID="" MSG_ID="EXRE004"
		MSG="Delete exists file:"${rmfile}" failed."                     # メッセージ
		ap_log
		exit 1
	else
		# ログ出力 #
		echo "`date` ${HOST} ${SERVERNAME} Delete file:${rmfile}."
		PRIORITY="INFO " USR_ID="" MSG_ID="EXRI004"                                   # メッセージＩＤ xxxxxxx
		MSG="Delete file:${rmfile}."     # メッセージ
		ap_log
	fi
else
	# ログ出力 #
	echo "`date` ${HOST} ${SERVERNAME} Delete file nothing."
	PRIORITY="INFO " USR_ID="" MSG_ID="EXRI005"                                   # メッセージＩＤ xxxxxxx
	MSG="Delete file nothing."     # メッセージ
	ap_log
fi

echo "`date` ${HOST} ${SERVERNAME} Extract-Process Completed"
# ログ出力 #
PRIORITY="INFO " USR_ID="" MSG_ID="EXRI006"
MSG="Extract-Process Completed" # メッセージ
ap_log
exit 0
