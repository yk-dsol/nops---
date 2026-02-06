#!/bin/sh
# *****************************************************************************
# MaRIAIII期
# [機能名] WebLoicアンデプロイ処理/デプロイ処理　検証環境
# [コマンド書式] ./ap_deploy.sh $1 $2
# [SV種別] 監視SV,計測SV,通信SV,配信・業務SV
# [パラメータ説明]
# $1 サーバ種別
#     g:業務SV
#     h:配信SV
#     all:全SV
# $2 デプロイ種別
#     dp:アンデプロイ処理/デプロイ処理のみ実行(不要file削除/展開情報移送しない)
# [履歴]2017/08/07 更新 飯島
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
}


### log出力処理 ###
ap_log(){

LOGAPDIR="/var/aplog/"
LOGSVDIR="${SHNAME}log"
LOGDIR=$LOGAPDIR$LOGSVDIR

if [ ! -d "$LOGDIR" ]; then
   cd $LOGAPDIR
   mkdir $LOGSVDIR
fi

get_date      # 日付取得
SYS_TYP="KS"  # システム区分
FNC_TYP="WebLoicアンデプロイ処理/デプロイ処理"  # 機能名

case ${PRIORITY} in
"DEBUG")
   LOG_TYP="DBG"  # ログ種類 デバッグ
   echo [${PRIORITY}]'|'${DATE_DATA}'|'${TIME_DATA}'|'${LOG_TYP}'|'${SYS_TYP}'|'${FNC_TYP}'|'${USR_ID}'|'${SERVER}'|'${HOST}'|'${SERVERNAME}'|'${MSG_ID}'|'${MSG}  >>  ${LOGDIR}/${SERVERNAME}_${DATE_DATA2}.log
   ;;
"INFO ")
   LOG_TYP="INF"  # ログ種類 情報
   echo [${PRIORITY}]'|'${DATE_DATA}'|'${TIME_DATA}'|'${LOG_TYP}'|'${SYS_TYP}'|'${FNC_TYP}'|'${USR_ID}'|'${SERVER}'|'${HOST}'|'${SERVERNAME}'|'${MSG_ID}'|'${MSG}  >>  ${LOGDIR}/${SERVERNAME}_${DATE_DATA2}.log
   ;;
"WARN ")
   LOG_TYP="WRN"  # ログ種類 警告
   echo [${PRIORITY}]'|'${DATE_DATA}'|'${TIME_DATA}'|'${LOG_TYP}'|'${SYS_TYP}'|'${FNC_TYP}'|'${USR_ID}'|'${SERVER}'|'${HOST}'|'${SERVERNAME}'|'${MSG_ID}'|'${MSG}  >>  ${LOGDIR}/${SERVERNAME}_${DATE_DATA2}.log
   ;;
"ERROR")
   LOG_TYP="ERR"  # ログ種類 エラー
   echo [${PRIORITY}]'|'${DATE_DATA}'|'${TIME_DATA}'|'${LOG_TYP}'|'${SYS_TYP}'|'${FNC_TYP}'|'${USR_ID}'|'${SERVER}'|'${HOST}'|'${SERVERNAME}'|'${MSG_ID}'|'${MSG}  >>  ${LOGDIR}/${SERVERNAME}_${DATE_DATA2}.log
   ;;
"FATAL")
   LOG_TYP="FTL"  # ログ種類 致命的なエラー
   echo [${PRIORITY}]'|'${DATE_DATA}'|'${TIME_DATA}'|'${LOG_TYP}'|'${SYS_TYP}'|'${FNC_TYP}'|'${USR_ID}'|'${SERVER}'|'${HOST}'|'${SERVERNAME}'|'${MSG_ID}'|'${MSG}  >>  ${LOGDIR}/${SERVERNAME}_${DATE_DATA2}.log
   ;;
esac
}


### WebLogic/Raspberry起動状態確認 ###
stat_start(){
EXITCODE=0

case ${SERVER} in
KNS)
    # 監視SV1-3号機
    # 監視SV 起動状態のチェック
    stat_kns_start
    ;;
KEI)
    # 計測SV1-2号機
    # 計測SV 起動状態のチェック
    stat_kei_start
    ;;
HAG)
    # 業務SV1-4号機
    # 配信・業務SV 起動状態のチェック
    stat_hag_start
    ;;
*)
    echo "`date` $HOST SERVERNAME不正 stat_start WebLogic起動状態確認"
    EXITCODE=100
    exit $EXITCODE
    ;;
esac
}


###  監視SV 起動状態のチェック  ###
stat_kns_start(){

# WebLogic/Raspberryの起動状態確認
if [ ${STARTFLG} = "WLC" ]; then
   i=0
   while [ ${i} -ne $SLP_COUNT ]
   do
      if [ ${STARTFLG} = "WLC" ]; then
         stat1=`ps -ef | grep java | grep -v grep | grep -v OV | wc -l | awk {'print ($1 >= 1)'}`
      fi
      if [ ${stat1} != 1 ]; then
         echo "ap start status chk retry ${i}"
         sleep $SLP_TIME
         i=$((i+1))
      elif [ ${stat1} = 1 ]; then
         # ログ出力 #
         PRIORITY="INFO " USR_ID="" MSG_ID="DPYI014" MSG="WebLogic or Raspberry java process Active" # メッセージ
         ap_log
         break
      fi
   done
   if [ ${stat1} != 1 ]; then
      if [ $STARTMODE = "ON" ]; then
         echo "`date` $HOST $SERVERNAME WebLogic or Raspberry java process Not Active"
         EXITCODE=100
      else
         echo "`date` $HOST $SERVERNAME WebLogic/Raspberry java process check retry over"
         # ログ出力 #
         PRIORITY="WARN " USR_ID="" MSG_ID="DPYW001" MSG="WebLogic/Raspberry java process check retry over" # メッセージ
         ap_log
         EXITCODE=100
      fi
   fi
fi

if [ ${STARTFLG} = "WLC" ]; then
   NETSTAT_PORT=7001
   # WebLogicの起動状態確認
   if [ ${NETSTAT_PORT} = 7001 ]; then
      i=0
      while [ ${i} -ne $SLP_COUNT ]
      do
         stat2=`netstat -an | grep 'LISTEN' | grep ${NETSTAT_PORT} | grep '^tcp' | wc -l`
         if [ ${stat2} != 1 ]; then
            echo "ap start status chk retry ${i}"
            sleep $SLP_TIME
            i=$((i+1))
         elif [ ${stat2} = 1 ]; then
            # ログ出力 #
            PRIORITY="INFO " USR_ID="" MSG_ID="DPYI015" MSG="WebLogic port=${NETSTAT_PORT} Active" # メッセージ
            ap_log
            break
         fi
      done
      if [ ${stat2} != 1 ]; then
         if [ $STARTMODE = "ON" ]; then
            echo "`date` $HOST $SERVERNAME WebLogic port=${NETSTAT_PORT} Not Active"
            EXITCODE=100
         else
            echo "`date` $HOST $SERVERNAME WebLogic port=${NETSTAT_PORT} check retry over"
            # ログ出力 #
            PRIORITY="WARN " USR_ID="" MSG_ID="DPYW002" MSG="WebLogic port=${NETSTAT_PORT} check retry over" # メッセージ
            ap_log
            EXITCODE=100
         fi
      fi
   fi
fi
}


###  計測SV 起動状態のチェック  ###
stat_kei_start(){

# WebLogic/Raspberryの起動状態確認
if [ ${STARTFLG} = "WLC" -o ${STARTFLG} = "ALL" ]; then
   i=0
   while [ ${i} -ne $SLP_COUNT ]
   do
      stat1=`ps -ef | grep java | grep -v grep | grep -v OV | wc -l | awk {'print ($1 >= 1)'}`
      if [ ${stat1} != 1 ]; then
         echo "ap start status chk retry ${i}"
         sleep $SLP_TIME
         i=$((i+1))
      elif [ ${stat1} = 1 ]; then
         # ログ出力 #
         PRIORITY="INFO " USR_ID="" MSG_ID="DPYI016" MSG="WebLogic or Raspberry java process Active" # メッセージ
         ap_log
         break
      fi
   done
   if [ ${stat1} != 1 ]; then
      if [ $STARTMODE = "ON" ]; then
         echo "`date` $HOST $SERVERNAME WebLogic or Raspberry java process Not Active"
         EXITCODE=100
      else
         echo "`date` $HOST $SERVERNAME WebLogic/Raspberry java process check retry over"
         # ログ出力 #
         PRIORITY="WARN " USR_ID="" MSG_ID="DPYW003" MSG="WebLogic/Raspberry java process check retry over" # メッセージ
         ap_log
         EXITCODE=100
      fi
   fi
fi

if [ ${STARTFLG} = "WLC" ]; then
   NETSTAT_PORT=7001
   # WebLogicの起動状態確認
   if [ ${NETSTAT_PORT} = 7001 ]; then
      i=0
      while [ ${i} -ne $SLP_COUNT ]
      do
         stat2=`netstat -an | grep 'LISTEN' | grep ${NETSTAT_PORT} | grep '^tcp' | wc -l`
         if [ ${stat2} != 1 ]; then
            echo "ap start status chk retry ${i}"
            sleep $SLP_TIME
            i=$((i+1))
         elif [ ${stat2} = 1 ]; then
            # ログ出力 #
            PRIORITY="INFO " USR_ID="" MSG_ID="DPYI017" MSG="WebLogic port=${NETSTAT_PORT} Active" # メッセージ
            ap_log
            break
         fi
      done
      if [ ${stat2} != 1 ]; then
         if [ $STARTMODE = "ON" ]; then
            echo "`date` $HOST $SERVERNAME WebLogic port=${NETSTAT_PORT} Not Active"
            EXITCODE=100
         else
            echo "`date` $HOST $SERVERNAME WebLogic port=${NETSTAT_PORT} check retry over"
            # ログ出力 #
            PRIORITY="WARN " USR_ID="" MSG_ID="DPYW004" MSG="WebLogic port=${NETSTAT_PORT} check retry over" # メッセージ
            ap_log
            EXITCODE=100
         fi
      fi
   fi
fi
}


###  配信・業務SV 起動状態のチェック  ###
stat_hag_start(){

# WebLogic/Raspberryの起動状態確認
if [ ${STARTFLG} = "WLC" ]; then
   i=0
   while [ ${i} -ne $SLP_COUNT ]
   do
      if [ ${STARTFLG} = "WLC" ]; then
         stat1=`ps -ef | grep java | grep -v grep | grep -v OV | wc -l | awk {'print ($1 >= 1)'}`
      fi
      if [ ${stat1} != 1 ]; then
         echo "ap start status chk retry ${i}"
         sleep $SLP_TIME
         i=$((i+1))
      elif [ ${stat1} = 1 ]; then
         # ログ出力 #
         PRIORITY="INFO " USR_ID="" MSG_ID="DPYI018" MSG="WebLogic or Raspberry java process Active" # メッセージ
         ap_log
         break
      fi
   done
   if [ ${stat1} != 1 ]; then
      if [ $STARTMODE = "ON" ]; then
         echo "`date` $HOST $SERVERNAME WebLogic or Raspberry java process Not Active"
         EXITCODE=100
      else
         echo "`date` $HOST $SERVERNAME WebLogic/Raspberry java process check retry over"
         # ログ出力 #
         PRIORITY="WARN " USR_ID="" MSG_ID="DPYW005" MSG="WebLogic/Raspberry java process check retry over" # メッセージ
         ap_log
         EXITCODE=100
      fi
   fi
fi

if [ ${STARTFLG} = "WLC" ]; then
   NETSTAT_PORT=7001
   # WebLogicの起動状態確認
   if [ ${NETSTAT_PORT} = 7001 ]; then
      i=0
      while [ ${i} -ne $SLP_COUNT ]
      do
         stat2=`netstat -an | grep 'LISTEN' | grep ${NETSTAT_PORT} | grep '^tcp' | wc -l`
         if [ ${stat2} != 1 ]; then
            echo "ap start status chk retry ${i}"
            sleep $SLP_TIME
            i=$((i+1))
         elif [ ${stat2} = 1 ]; then
            # ログ出力 #
            PRIORITY="INFO " USR_ID="" MSG_ID="DPYI019" MSG="WebLogic port=${NETSTAT_PORT} Active" # メッセージ
            ap_log
            break
         fi
      done
      if [ ${stat2} != 1 ]; then
         if [ $STARTMODE = "ON" ]; then
            echo "`date` $HOST $SERVERNAME WebLogic port=${NETSTAT_PORT} Not Active"
            EXITCODE=100
         else
            echo "`date` $HOST $SERVERNAME WebLogic port=${NETSTAT_PORT} check retry over"
            # ログ出力 #
            PRIORITY="WARN " USR_ID="" MSG_ID="DPYW006" MSG="WebLogic port=${NETSTAT_PORT} check retry over" # メッセージ
            ap_log
            EXITCODE=100
         fi
      fi
   fi
fi
}


###   MAIN   ###
# WebLogicデプロイ処理初期設定 #

SHNAME="ap_deploy"
SERVERNAME=`hostname`
SERVERDOMAIN=sv${SERVERNAME}
HOST=`nslookup ${SERVERNAME} | grep Address: | tail -n 1 | awk '{print $2}'`
echo "`date` ${HOST} ${SERVERNAME} WebLogicデプロイ処理開始"
EXITCODE=0
SLP_TIME="15"   # Set sleep time (sec)
SLP_COUNT=20    # Set loop count
STARTMODE="OFF"

# WebLogic初期設定 #

# 170720 変更
#WL_HOME="/opt/Oracle/Middleware/wlserver_10.3"
WL_HOME="/opt/Oracle/Middleware/wlserver"
# EARGETDIR="/tmp/shtest/newops/raspberry/newlm"
# EARDIR="/tmp/shtest/newops/raspberry"
EARGETDIR="/opt/newops/raspberry/newlm"
EARDIR="/opt/newops/raspberry"
CLASSPATH="${WL_HOME}/server/lib/weblogic.jar"
PRODUCTION_MODE="true"
WLS_USER="weblogic"
WLS_PW="weblogic999"


# 展開情報初期設定 #

V1=version.dat
VH=version_h.dat
VG=version_g.dat

# 監視SV #
M1=MonitoringInboundMediation
M2=MonitoringInboundOperation
M3=MonitoringServer
M4=MonitoringSophiaServer
M5=MonitoringServer.ear
M6=MonitoringInboundHealthCheck

# 配信SV #
P1=PublishingInboundPublishing
P2=PublishingServer
P3=PublishingServer.ear
P4=PublishingInboundHealthCheck
P5=PublishingInboundLoadBalancer

# 業務SV #
O1=OperationInboundMediation
O2=OperationServer
O3=OperationSophiaServer
O4=OperationServer.ear
O5=OperationInboundHealthCheck
O6=OperationInboundLoadBalancer

# 計測情報収集SV #
K1=MeasurementInboundMediation
K2=MeasurementServer
K3=MeasurementServer.ear
K4=MeasurementInboundHealthCheck
K5=MeasurementInboundLoadBalancer

# 通信SV #
T1=MediationInboundMeasurement
T2=MediationInboundMure
T3=MediationInboundOperation
T4=MediationOutboundMeasurement
T5=MediationOutboundOperation
T6=MediationServer
T7=MediationInboundHealthCheck
T8=MediationInboundLoadBalancer

### user check ###
case `hostname` in

  ks?tsn*)
        {
         if [ `id -un` != "newops01" ]; then
            echo "usercheck error. current id : [`id -un`]. please try again : [newops01]."
            exit 1
         fi
        }
        ;;

  *)
        {
         if [ `id -un` != "weblogic" ]; then
            echo "usercheck error. current id : [`id -un`]. please try again : [weblogic]."
            exit 1
         fi
        }
        ;;

esac

# コマンドオプション数チェック #

if [ $# -ne 1 ]; then
   if [ $# = 2 ]; then
      if [ "$2" = "dp" ]; then
         echo 第二引数は$2です
      else
         echo "`date` ${HOST} 第二引数$2の値が違います WebLogicアンデプロイ処理異常終了"
         # ログ出力 #
         PRIORITY="ERROR" USR_ID="" MSG_ID="DPYE002" MSG="コマンドオプション引数$2の値が違います" # メッセージ
         ap_log
         EXITCODE=100
         exit $EXITCODE
      fi
   fi
   echo "`date` ${HOST} 引数の数が違います WebLogicアンデプロイ処理異常終了"
   # ログ出力 #
   PRIORITY="ERROR" USR_ID="" MSG_ID="DPYE001" MSG="コマンドオプション数が違います" # メッセージ
   ap_log
   EXITCODE=100
   exit $EXITCODE
fi
if [ "$1" = "g" -o "$1" = "h" -o "$1" = "all" ]; then
   echo 第一引数は$1です
else
   echo "`date` ${HOST} 第一引数$1の値が違います WebLogicアンデプロイ処理異常終了"
   # ログ出力 #
   PRIORITY="ERROR" USR_ID="" MSG_ID="DPYE003" MSG="コマンドオプション引数$1の値が違います" # メッセージ
   ap_log
   EXITCODE=100
   exit $EXITCODE
fi

# サーバ種別設定 #

case ${SERVERNAME} in

  ks?kei*)
        SERVER="KEI"
        echo "`date` ${HOST} ${SERVERNAME} ${SERVER} 設定"
	;;

  # 170720 修正行
  #ks?tsn24 | ks?tsn28 | ks?tsn32)
  ks?tsn54 | ks?tsn58 | ks?tsn63 | ks?tsn64)
        SERVER="TSB"
        echo "`date` $HOST ${SERVERNAME}  ${SERVER} 設定"
	;;

  ks?tsn*)
        SERVER="TSM"
        echo "`date` $HOST ${SERVERNAME}  ${SERVER} 設定"
	;;

  ks?kns*)
        SERVER="KNS"
        echo "`date` ${HOST} ${SERVERNAME} ${SERVER} 設定"
	;;

  ks?hag*)
        SERVER="HAG"
        echo "`date` ${HOST} ${SERVERNAME} ${SERVER} 設定"
	;;
*)
   echo "`date` ${HOST} ${SERVERNAME}の値が違います WebLogicアンデプロイ処理異常終了"
   # ログ出力 #
   PRIORITY="ERROR" USR_ID="" MSG_ID="DPYE004" MSG="サーバホスト名が違います" # メッセージ
   ap_log
   EXITCODE=100
   exit $EXITCODE
	;;
esac

if [ ! -d "$EARGETDIR" ]; then
   echo "`date` ${HOST} ${EARGETDIR}がありません WebLogicアンデプロイ処理異常終了"
   # ログ出力 #
   PRIORITY="ERROR" USR_ID="" MSG_ID="DPYE005" MSG="${EARGETDIR}がありません" # メッセージ
   ap_log
   EXITCODE=100
   exit $EXITCODE
fi

if [ ! -d "$EARDIR" ]; then
   echo "`date` ${HOST} ${EARDIR}がありません WebLogicアンデプロイ処理異常終了"
   # ログ出力 #
   PRIORITY="ERROR" USR_ID="" MSG_ID="DPYE006" MSG="${EARDIR}がありません" # メッセージ
   ap_log
   EXITCODE=100
   exit $EXITCODE
fi

### アンデプロイ処理/デプロイ処理開始 ###
# ログ出力 #
PRIORITY="INFO " USR_ID="" MSG_ID="DPYI001" MSG="WebLoicアンデプロイ処理/デプロイ処理開始" # メッセージ
ap_log

if [ ${SERVER} != "TSM" -a ${SERVER} != "TSB" ]; then
   # WebLogic起動状態チェック #
   STARTFLG="WLC"
   SLP_TIME="0"   # Set sleep time (sec)
   SLP_COUNT=1    # Set loop count
   STARTMODE="ON" # 最初にWebLogicが起動されているかを確認する ON/OFF
   stat_start

   if [ $EXITCODE = 0 -a $STARTMODE = "ON" ]; then
      echo "`date` $HOST WebLogicは起動されています"
      STARTMODE="OFF"
      # ログ出力 #
      PRIORITY="INFO " USR_ID="" MSG_ID="DPYI003" MSG="WebLogicは起動されています" # メッセージ
      ap_log
   elif [ $EXITCODE != 0 -a $STARTMODE = "ON" ]; then
      # WebLogic停止 #
      STARTMODE="OFF"
      # ログ出力 #
      PRIORITY="INFO " USR_ID="" MSG_ID="DPYI002" MSG="WebLogic起動処理開始" # メッセージ
      ap_log

      case ${SERVER} in
      KNS)
         # 監視SV
         echo "`date` $HOST WebLogic起動処理 startWebLogic.sh 開始"
         cd /opt/Oracle/Middleware/user_projects/domains/wl${SERVERNAME}/
         ./startWebLogic.sh
         if [ $? -ne 0 ]; then
            echo "`date` $HOST WebLogic起動処理 startWebLogic.sh 異常終了"
            # ログ出力 #
            PRIORITY="ERROR" USR_ID="" MSG_ID="DPYE007" MSG="startWebLogic.sh 異常終了" # メッセージ
            ap_log
            EXITCODE=100
            exit $EXITCODE
         fi
         ;;
       KEI)
         # 計測SV
         echo "`date` $HOST WebLogic起動処理 startWebLogic.sh 開始"
         cd /opt/Oracle/Middleware/user_projects/domains/wl${SERVERNAME}/
         ./startWebLogic.sh
         if [ $? -ne 0 ]; then
            echo "`date` $HOST WebLogic起動処理 startWebLogic.sh 異常終了"
            # ログ出力 #
            PRIORITY="ERROR" USR_ID="" MSG_ID="DPYE008" MSG="startWebLogic.sh 異常終了" # メッセージ
            ap_log
            EXITCODE=100
            exit $EXITCODE
         fi
         ;;
       HAG)
         # 170720 修正行
         #if [ "$1" = "hg" -o "$1" = "all" ]; then
         if [ "$1" = "h" -o "$1" = "g" -o "$1" = "all" ]; then
            # 配信・業務SV
            echo "`date` $HOST WebLogic起動処理 startWebLogic.sh 開始"
            cd /opt/Oracle/Middleware/user_projects/domains/wl${SERVERNAME}/
            ./startWebLogic.sh
            if [ $? -ne 0 ]; then
               echo "`date` $HOST WebLogic起動処理 startWebLogic.sh 異常終了"
               # ログ出力 #
               PRIORITY="ERROR" USR_ID="" MSG_ID="DPYE009" MSG="startWebLogic.sh 異常終了" # メッセージ
               ap_log
               EXITCODE=100
               exit $EXITCODE
            fi
         fi
         ;;
      esac

      #WebLogic起動状態
      STARTFLG="WLC"
      SLP_TIME="15"   # Set sleep time (sec)
      SLP_COUNT=20    # Set loop count
      stat_start

      if [ $EXITCODE = 0 ]; then
         echo "`date` $HOST WebLogic起動正常終了"
         # ログ出力 #
         PRIORITY="INFO " USR_ID="" MSG_ID="DPYI004" MSG="WebLogic起動処理 startWebLogic.sh 正常終了" # メッセージ
         ap_log
      else
         echo "`date` $HOST WebLogic起動異常終了"
         # ログ出力 #
         PRIORITY="ERROR" USR_ID="" MSG_ID="DPYE010" MSG="WebLogic起動処理 startWebLogic.sh 異常終了" # メッセージ
         ap_log
         exit $EXITCODE
      fi
   fi
fi


# WebLogicアンデプロイ/デプロイ環境設定 #

case ${SERVER} in
KEI | HAG | KNS)
   # 170720 変更行
   #JAVA_HOME="/usr/java/j2sdk1.6.0_24"   # 計測SV,配信・業務SV,監視SV
   JAVA_HOME="/usr/java/latest"
   JAVA_VENDOR="Oracle"
   # 170720 削除行
   #. "${WL_HOME}/common/bin/commEnv.sh"
   export CLASSPATH PRODUCTION_MODE JAVA_VENDOR
   ;;
esac


# パラメータ設定 #

case ${SERVER} in
KNS)
   #監視SV
   ADMIN_URL=http://${HOST}:7001
   EARFILE="MonitoringServer.ear"
   ;;
KEI)
   #計測SV
   ADMIN_URL=http://${HOST}:7001
   EARFILE="MeasurementServer.ear"
   ;;
HAG)
   ADMIN_URL=http://${HOST}:7001
   if [ "$1" = "g" -o "$1" = "all" ]; then
      #業務SV
      EARFILE="OperationServer.ear"
   fi
   if [ "$1" = "h" -o "$1" = "all" ]; then
      #配信SV
      EARFILE2="PublishingServer.ear"
   fi
   ;;
esac


### WebLogicアンデプロイ実行 ###

#if [ ${SERVER} != "TSM" -a ${SERVER} != "TSB" ]; then
#   # ログ出力 #
#   PRIORITY="INFO " USR_ID="" MSG_ID="DPYI005" MSG="WebLogicアンデプロイ処理開始" # メッセージ
#   ap_log
#
#   case ${SERVER} in
#   KNS)
#      #監視SV
      APNAME=`echo $EARFILE | sed 's/.ear//'`
#      echo "`date` ${APNAME} アンデプロイ開始"
#
#      "${JAVA_HOME}/bin/java" weblogic.Deployer -undeploy -adminurl ${ADMIN_URL} \
#      -username ${WLS_USER} \
#      -password ${WLS_PW}   \
#      -targets  ${SERVERDOMAIN} \
#      -verbose \
#      -name ${APNAME} # \
#      # -source ${EARDIR}/${EARFILE}
#
#      if [ $? -ne 0 ]; then
#         echo "`date` ${HOST} ${APNAME} WebLogicアンデプロイ異常終了"
#         # ログ出力 #
#         PRIORITY="FATAL" USR_ID="" MSG_ID="DPYF001" MSG="WebLogic.Deployer ${APNAME} アンデプロイ異常終了" # メッセージ
#         ap_log
#         EXITCODE=100
#         exit $EXITCODE
#      fi
#      echo "`date` ${APNAME} アンデプロイ正常終了"
#      ;;
#   KEI)
#      #計測SV
      APNAME=`echo $EARFILE | sed 's/.ear//'`
#      echo "`date` ${APNAME} アンデプロイ開始"
#
#      "${JAVA_HOME}/bin/java" weblogic.Deployer -undeploy -adminurl ${ADMIN_URL} \
#      -username ${WLS_USER} \
#      -password ${WLS_PW}   \
#      -targets  ${SERVERDOMAIN} \
#      -verbose \
#      -name ${APNAME} # \
#      # -source ${EARDIR}/${EARFILE}
#
#      if [ $? -ne 0 ]; then
#         echo "`date` ${HOST} ${APNAME} WebLogicアンデプロイ異常終了"
#         # ログ出力 #
#         PRIORITY="FATAL" USR_ID="" MSG_ID="DPYF002" MSG="WebLogic.Deployer ${APNAME} アンデプロイ異常終了" # メッセージ
#         ap_log
#         EXITCODE=100
#         exit $EXITCODE
#      fi
#      echo "`date` ${APNAME} アンデプロイ正常終了"
#      ;;
#   HAG)
#      if [ "$1" = "g" -o "$1" = "all" ]; then
#         #業務SV
         APNAME=`echo $EARFILE | sed 's/.ear//'`
#         echo "`date` ${APNAME} アンデプロイ開始"
#
#         "${JAVA_HOME}/bin/java" weblogic.Deployer -undeploy -adminurl ${ADMIN_URL} \
#         -username ${WLS_USER} \
#         -password ${WLS_PW}   \
#         -targets  ${SERVERDOMAIN} \
#         -verbose \
#         -name ${APNAME} # \
#         # -source ${EARDIR}/${EARFILE}
#
#         if [ $? -ne 0 ]; then
#            echo "`date` ${HOST} ${APNAME} WebLogicアンデプロイ異常終了"
#            # ログ出力 #
#            PRIORITY="FATAL" USR_ID="" MSG_ID="DPYF003" MSG="WebLogic.Deployer ${APNAME} アンデプロイ異常終了" # メッセージ
#            ap_log
#            EXITCODE=100
#            exit $EXITCODE
#         fi
#         echo "`date` ${APNAME} アンデプロイ正常終了"
#      fi
#      if [ "$1" = "h" -o "$1" = "all" ]; then
#         #配信SV
         APNAME2=`echo $EARFILE2 | sed 's/.ear//'`
#         echo "`date` ${APNAME2} アンデプロイ開始"
#
#         "${JAVA_HOME}/bin/java" weblogic.Deployer -undeploy -adminurl ${ADMIN_URL} \
#         -username ${WLS_USER} \
#         -password ${WLS_PW}   \
#         -targets  ${SERVERDOMAIN} \
#         -verbose \
#         -name ${APNAME2} # \
#         # -source ${EARDIR}/${EARFILE2}
#
#         if [ $? -ne 0 ]; then
#            echo "`date` ${HOST} ${APNAME2} WebLogicアンデプロイ異常終了"
#            # ログ出力 #
#            PRIORITY="FATAL" USR_ID="" MSG_ID="DPYF004" MSG="WebLogic.Deployer ${APNAME2} アンデプロイ異常終了" # メッセージ
#            ap_log
#            EXITCODE=100
#            exit $EXITCODE
#         fi
#       echo "`date` ${APNAME2} アンデプロイ正常終了"
#      fi
#      ;;
#   esac
#
#   if [ $EXITCODE = 0 ]; then
#      # ログ出力 #
#      PRIORITY="INFO " USR_ID="" MSG_ID="DPYI006" MSG="WebLogic ${APNAME} ${APNAME2} アンデプロイ処理正常終了" # メッセージ
#      ap_log
#   fi
#fi
#

### 展開情報の有無チェック ###

case ${SERVER} in
KNS)
   #監視SV
   echo "`date` ${APNAME} ${SERVER} Monitoring*展開情報有無チェック開始"
   if [ ! -f "$EARGETDIR/${SERVERNAME}/${V1}" ]; then
      echo "`date` ${HOST} ${APNAME} ${EARGETDIR}/${SERVERNAME}に${V1}がありません"
      # ログ出力 #
      PRIORITY="ERROR" USR_ID="" MSG_ID="DPYE011" MSG="${EARGETDIR}/${SERVERNAME}に${V1}がありません 不要ファイル削除処理中止" # メッセージ
      ap_log
      EXITCODE=100
   fi
   if [ ! -d "$EARGETDIR/${SERVERNAME}/${M1}" ]; then
      echo "`date` ${HOST} ${APNAME} ${EARGETDIR}/${SERVERNAME}に${M1}がありません"
      # ログ出力 #
      PRIORITY="ERROR" USR_ID="" MSG_ID="DPYE012" MSG="${EARGETDIR}/${SERVERNAME}に${M1}がありません 不要ファイル削除処理中止" # メッセージ
      ap_log
      EXITCODE=100
   fi
   if [ ! -d "$EARGETDIR/${SERVERNAME}/${M2}" ]; then
      echo "`date` ${HOST} ${APNAME} ${EARGETDIR}/${SERVERNAME}に${M2}がありません"
      # ログ出力 #
      PRIORITY="ERROR" USR_ID="" MSG_ID="DPYE013" MSG="${EARGETDIR}/${SERVERNAME}に${M2}がありません 不要ファイル削除処理中止" # メッセージ
      ap_log
      EXITCODE=100
   fi
   if [ ! -d "$EARGETDIR/${SERVERNAME}/${M3}" ]; then
      echo "`date` ${HOST} ${APNAME} ${EARGETDIR}/${SERVERNAME}に${M3}がありません"
      # ログ出力 #
      PRIORITY="ERROR" USR_ID="" MSG_ID="DPYE014" MSG="${EARGETDIR}/${SERVERNAME}に${M3}がありません 不要ファイル削除処理中止" # メッセージ
      ap_log
      EXITCODE=100
   fi
   if [ ! -d "$EARGETDIR/${SERVERNAME}/${M4}" ]; then
      echo "`date` ${HOST} ${APNAME} ${EARGETDIR}/${SERVERNAME}に${M4}がありません"
      # ログ出力 #
      PRIORITY="ERROR" USR_ID="" MSG_ID="DPYE015" MSG="${EARGETDIR}/${SERVERNAME}に${M4}がありません 不要ファイル削除処理中止" # メッセージ
      ap_log
      EXITCODE=100
   fi
   if [ ! -f "$EARGETDIR/${SERVERNAME}/${M5}" ]; then
      echo "`date` ${HOST} ${APNAME} ${EARGETDIR}/${SERVERNAME}に${M5}がありません"
      # ログ出力 #
      PRIORITY="ERROR" USR_ID="" MSG_ID="DPYE016" MSG="${EARGETDIR}/${SERVERNAME}に${M5}がありません 不要ファイル削除処理中止" # メッセージ
      ap_log
      EXITCODE=100
   fi
   if [ ! -d "$EARGETDIR/${SERVERNAME}/${M6}" ]; then
      echo "`date` ${HOST} ${APNAME} ${EARGETDIR}/${SERVERNAME}に${M6}がありません"
      # ログ出力 #
      PRIORITY="ERROR" USR_ID="" MSG_ID="DPYE017" MSG="${EARGETDIR}/${SERVERNAME}に${M6}がありません 不要ファイル削除処理中止" # メッセージ
      ap_log
      EXITCODE=100
   fi
   ;;
KEI)
   #計測SV
   echo "`date` ${APNAME} ${SERVER} Measurement*展開情報有無チェック開始"
   if [ ! -f "$EARGETDIR/${SERVERNAME}/${V1}" ]; then
      echo "`date` ${HOST} ${APNAME} ${EARGETDIR}/${SERVERNAME}に${V1}がありません"
      # ログ出力 #
      PRIORITY="ERROR" USR_ID="" MSG_ID="DPYE018" MSG="${EARGETDIR}/${SERVERNAME}に${V1}がありません 不要ファイル削除処理中止" # メッセージ
      ap_log
      EXITCODE=100
   fi
   if [ ! -d "$EARGETDIR/${SERVERNAME}/${K1}" ]; then
      echo "`date` ${HOST} ${APNAME} ${EARGETDIR}/${SERVERNAME}に${K1}がありません"
      # ログ出力 #
      PRIORITY="ERROR" USR_ID="" MSG_ID="DPYE019" MSG="${EARGETDIR}/${SERVERNAME}に${K1}がありません 不要ファイル削除処理中止" # メッセージ
      ap_log
      EXITCODE=100
   fi
   if [ ! -d "$EARGETDIR/${SERVERNAME}/${K2}" ]; then
      echo "`date` ${HOST} ${APNAME} ${EARGETDIR}/${SERVERNAME}に${K2}がありません"
      # ログ出力 #
      PRIORITY="ERROR" USR_ID="" MSG_ID="DPYE020" MSG="${EARGETDIR}/${SERVERNAME}に${K2}がありません 不要ファイル削除処理中止" # メッセージ
      ap_log
      EXITCODE=100
   fi
   if [ ! -f "$EARGETDIR/${SERVERNAME}/${K3}" ]; then
      echo "`date` ${HOST} ${APNAME} ${EARGETDIR}/${SERVERNAME}に${K3}がありません"
      # ログ出力 #
      PRIORITY="ERROR" USR_ID="" MSG_ID="DPYE021" MSG="${EARGETDIR}/${SERVERNAME}に${K3}がありません 不要ファイル削除処理中止" # メッセージ
      ap_log
      EXITCODE=100
   fi
   if [ ! -d "$EARGETDIR/${SERVERNAME}/${K4}" ]; then
      echo "`date` ${HOST} ${APNAME} ${EARGETDIR}/${SERVERNAME}に${K4}がありません"
      # ログ出力 #
      PRIORITY="ERROR" USR_ID="" MSG_ID="DPYE022" MSG="${EARGETDIR}/${SERVERNAME}に${K4}がありません 不要ファイル削除処理中止" # メッセージ
      ap_log
      EXITCODE=100
   fi
   if [ ! -d "$EARGETDIR/${SERVERNAME}/${K5}" ]; then
      echo "`date` ${HOST} ${APNAME} ${EARGETDIR}/${SERVERNAME}に${K5}がありません"
      # ログ出力 #
      PRIORITY="ERROR" USR_ID="" MSG_ID="DPYE023" MSG="${EARGETDIR}/${SERVERNAME}に${K5}がありません 不要ファイル削除処理中止" # メッセージ
      ap_log
      EXITCODE=100
   fi
   ;;
HAG)
   if [ "$1" = "g" -o "$1" = "all" ]; then
      #業務SV
      echo "`date` ${APNAME} ${SERVER} Operation*展開情報有無チェック開始"
      if [ ! -f "$EARGETDIR/${SERVERNAME}/${VG}" ]; then
         echo "`date` ${HOST} ${APNAME} ${EARGETDIR}/${SERVERNAME}に${VG}がありません"
         # ログ出力 #
         PRIORITY="ERROR" USR_ID="" MSG_ID="DPYE024" MSG="${EARGETDIR}/${SERVERNAME}に${VG}がありません 不要ファイル削除処理中止" # メッセージ
         ap_log
         EXITCODE=100
      fi
      if [ ! -d "$EARGETDIR/${SERVERNAME}/${O1}" ]; then
         echo "`date` ${HOST} ${APNAME} ${EARGETDIR}/${SERVERNAME}に${O1}がありません"
         # ログ出力 #
         PRIORITY="ERROR" USR_ID="" MSG_ID="DPYE025" MSG="${EARGETDIR}/${SERVERNAME}に${O1}がありません 不要ファイル削除処理中止" # メッセージ
         ap_log
         EXITCODE=100
      fi
      if [ ! -d "$EARGETDIR/${SERVERNAME}/${O2}" ]; then
         echo "`date` ${HOST} ${APNAME} ${EARGETDIR}/${SERVERNAME}に${O2}がありません"
         # ログ出力 #
         PRIORITY="ERROR" USR_ID="" MSG_ID="DPYE026" MSG="${EARGETDIR}/${SERVERNAME}に${O2}がありません 不要ファイル削除処理中止" # メッセージ
         ap_log
         EXITCODE=100
      fi
#業務#5用に削除開始
#      if [ ! -d "$EARGETDIR/${SERVERNAME}/${O3}" ]; then
#         
#         echo "`date` ${HOST} ${APNAME} ${EARGETDIR}/${SERVERNAME}に${O3}がありません"
#          ログ出力 #
#         PRIORITY="ERROR" USR_ID="" MSG_ID="DPYE027" MSG="${EARGETDIR}/${SERVERNAME}に${O3}がありません 不要ファイル削除処理中止" # メッセージ
#         ap_log
#         EXITCODE=100
#      fi
#業務#5用に削除終了
      if [ ! -f "$EARGETDIR/${SERVERNAME}/${O4}" ]; then
         echo "`date` ${HOST} ${APNAME} ${EARGETDIR}/${SERVERNAME}に${O4}がありません"
         # ログ出力 #
         PRIORITY="ERROR" USR_ID="" MSG_ID="DPYE028" MSG="${EARGETDIR}/${SERVERNAME}に${O4}がありません 不要ファイル削除処理中止" # メッセージ
         ap_log
         EXITCODE=100
      fi
#業務#5用に削除開始
#      if [ ! -d "$EARGETDIR/${SERVERNAME}/${O5}" ]; then
#
#         echo "`date` ${HOST} ${APNAME} ${EARGETDIR}/${SERVERNAME}に${O5}がありません"
#          ログ出力 #
#         PRIORITY="ERROR" USR_ID="" MSG_ID="DPYE029" MSG="${EARGETDIR}/${SERVERNAME}に${O5}がありません 不要ファイル削除処理中止" # メッセージ
#         ap_log
#         EXITCODE=100
#      fi
#業務#5用に削除終了
      if [ ! -d "$EARGETDIR/${SERVERNAME}/${O6}" ]; then
         echo "`date` ${HOST} ${APNAME} ${EARGETDIR}/${SERVERNAME}に${O6}がありません"
         # ログ出力 #
         PRIORITY="ERROR" USR_ID="" MSG_ID="DPYE030" MSG="${EARGETDIR}/${SERVERNAME}に${O6}がありません 不要ファイル削除処理中止" # メッセージ
         ap_log
         EXITCODE=100
      fi
   fi
   if [ "$1" = "h" -o "$1" = "all" ]; then
      #配信SV
      echo "`date` ${APNAME2} ${SERVER} Publishing*展開情報有無チェック開始"
      if [ ! -f "$EARGETDIR/${SERVERNAME}/${VH}" ]; then
         echo "`date` ${HOST} ${APNAME} ${EARGETDIR}/${SERVERNAME}に${VH}がありません"
         # ログ出力 #
         PRIORITY="ERROR" USR_ID="" MSG_ID="DPYE031" MSG="${EARGETDIR}/${SERVERNAME}に${VH}がありません 不要ファイル削除処理中止" # メッセージ
         ap_log
         EXITCODE=100
      fi
      if [ ! -d "$EARGETDIR/${SERVERNAME}/${P1}" ]; then
         echo "`date` ${HOST} ${APNAME} ${EARGETDIR}/${SERVERNAME}に${P1}がありません"
         # ログ出力 #
         PRIORITY="ERROR" USR_ID="" MSG_ID="DPYE032" MSG="${EARGETDIR}/${SERVERNAME}に${P1}がありません 不要ファイル削除処理中止" # メッセージ
         ap_log
         EXITCODE=100
      fi
      if [ ! -d "$EARGETDIR/${SERVERNAME}/${P2}" ]; then
         echo "`date` ${HOST} ${APNAME} ${EARGETDIR}/${SERVERNAME}に${P2}がありません"
         # ログ出力 #
         PRIORITY="ERROR" USR_ID="" MSG_ID="DPYE033" MSG="${EARGETDIR}/${SERVERNAME}に${P2}がありません 不要ファイル削除処理中止" # メッセージ
         ap_log
         EXITCODE=100
      fi
      if [ ! -f "$EARGETDIR/${SERVERNAME}/${P3}" ]; then
         echo "`date` ${HOST} ${APNAME} ${EARGETDIR}/${SERVERNAME}に${P3}がありません"
         # ログ出力 #
         PRIORITY="ERROR" USR_ID="" MSG_ID="DPYE034" MSG="${EARGETDIR}/${SERVERNAME}に${P3}がありません 不要ファイル削除処理中止" # メッセージ
         ap_log
         EXITCODE=100
      fi
      if [ ! -d "$EARGETDIR/${SERVERNAME}/${P4}" ]; then
         echo "`date` ${HOST} ${APNAME} ${EARGETDIR}/${SERVERNAME}に${P4}がありません"
         # ログ出力 #
         PRIORITY="ERROR" USR_ID="" MSG_ID="DPYE035" MSG="${EARGETDIR}/${SERVERNAME}に${P4}がありません 不要ファイル削除処理中止" # メッセージ
         ap_log
         EXITCODE=100
      fi
      if [ ! -d "$EARGETDIR/${SERVERNAME}/${P5}" ]; then
         echo "`date` ${HOST} ${APNAME} ${EARGETDIR}/${SERVERNAME}に${P5}がありません"
         # ログ出力 #
         PRIORITY="ERROR" USR_ID="" MSG_ID="DPYE036" MSG="${EARGETDIR}/${SERVERNAME}に${P5}がありません 不要ファイル削除処理中止" # メッセージ
         ap_log
         EXITCODE=100
      fi
   fi
   ;;
TSM)
   #通信SV
   echo "`date` ${APNAME} ${SERVER} Mediation*展開情報有無チェック開始"
   if [ ! -f "$EARGETDIR/${SERVERNAME}/${V1}" ]; then
      echo "`date` ${HOST} ${APNAME} ${EARGETDIR}/${SERVERNAME}に${V1}がありません"
      # ログ出力 #
      PRIORITY="ERROR" USR_ID="" MSG_ID="DPYE037" MSG="${EARGETDIR}/${SERVERNAME}に${V1}がありません 不要ファイル削除処理中止" # メッセージ
      ap_log
      EXITCODE=100
   fi
   if [ ! -d "$EARGETDIR/${SERVERNAME}/${T1}" ]; then
      echo "`date` ${HOST} ${APNAME} ${EARGETDIR}/${SERVERNAME}に${T1}がありません"
      # ログ出力 #
      PRIORITY="ERROR" USR_ID="" MSG_ID="DPYE038" MSG="${EARGETDIR}/${SERVERNAME}に${T1}がありません 不要ファイル削除処理中止" # メッセージ
      ap_log
      EXITCODE=100
   fi
   if [ ! -d "$EARGETDIR/${SERVERNAME}/${T2}" ]; then
      echo "`date` ${HOST} ${APNAME} ${EARGETDIR}/${SERVERNAME}に${T2}がありません"
      # ログ出力 #
      PRIORITY="ERROR" USR_ID="" MSG_ID="DPYE039" MSG="${EARGETDIR}/${SERVERNAME}に${T2}がありません 不要ファイル削除処理中止" # メッセージ
      ap_log
      EXITCODE=100
   fi
   if [ ! -d "$EARGETDIR/${SERVERNAME}/${T3}" ]; then
      echo "`date` ${HOST} ${APNAME} ${EARGETDIR}/${SERVERNAME}に${T3}がありません"
      # ログ出力 #
      PRIORITY="ERROR" USR_ID="" MSG_ID="DPYE040" MSG="${EARGETDIR}/${SERVERNAME}に${T3}がありません 不要ファイル削除処理中止" # メッセージ
      ap_log
      EXITCODE=100
   fi
   if [ ! -d "$EARGETDIR/${SERVERNAME}/${T4}" ]; then
      echo "`date` ${HOST} ${APNAME} ${EARGETDIR}/${SERVERNAME}に${T4}がありません"
      # ログ出力 #
      PRIORITY="ERROR" USR_ID="" MSG_ID="DPYE041" MSG="${EARGETDIR}/${SERVERNAME}に${T4}がありません 不要ファイル削除処理中止" # メッセージ
      ap_log
      EXITCODE=100
   fi
   if [ ! -d "$EARGETDIR/${SERVERNAME}/${T5}" ]; then
      echo "`date` ${HOST} ${APNAME} ${EARGETDIR}/${SERVERNAME}に${T5}がありません"
      # ログ出力 #
      PRIORITY="ERROR" USR_ID="" MSG_ID="DPYE042" MSG="${EARGETDIR}/${SERVERNAME}に${T5}がありません 不要ファイル削除処理中止" # メッセージ
      ap_log
      EXITCODE=100
   fi
   if [ ! -d "$EARGETDIR/${SERVERNAME}/${T6}" ]; then
      echo "`date` ${HOST} ${APNAME} ${EARGETDIR}/${SERVERNAME}に${T6}がありません"
      # ログ出力 #
      PRIORITY="ERROR" USR_ID="" MSG_ID="DPYE043" MSG="${EARGETDIR}/${SERVERNAME}に${T6}がありません 不要ファイル削除処理中止" # メッセージ
      ap_log
      EXITCODE=100
   fi
   if [ ! -d "$EARGETDIR/${SERVERNAME}/${T7}" ]; then
      echo "`date` ${HOST} ${APNAME} ${EARGETDIR}/${SERVERNAME}に${T7}がありません"
      # ログ出力 #
      PRIORITY="ERROR" USR_ID="" MSG_ID="DPYE044" MSG="${EARGETDIR}/${SERVERNAME}に${T7}がありません 不要ファイル削除処理中止" # メッセージ
      ap_log
      EXITCODE=100
   fi
   if [ ! -d "$EARGETDIR/${SERVERNAME}/${T8}" ]; then
      echo "`date` ${HOST} ${APNAME} ${EARGETDIR}/${SERVERNAME}に${T8}がありません"
      # ログ出力 #
      PRIORITY="ERROR" USR_ID="" MSG_ID="DPYE045" MSG="${EARGETDIR}/${SERVERNAME}に${T8}がありません 不要ファイル削除処理中止" # メッセージ
      ap_log
      EXITCODE=100
   fi
   ;;
TSB)
   #通信SV4,8,12号機
   echo "`date` ${APNAME} ${SERVER} Mediation*展開情報有無チェック開始"
   if [ ! -f "$EARGETDIR/${SERVERNAME}/${V1}" ]; then
      echo "`date` ${HOST} ${APNAME} ${EARGETDIR}/${SERVERNAME}に${V1}がありません"
      # ログ出力 #
      PRIORITY="ERROR" USR_ID="" MSG_ID="DPYE046" MSG="${EARGETDIR}/${SERVERNAME}に${V1}がありません 不要ファイル削除処理中止" # メッセージ
      ap_log
      EXITCODE=100
   fi
   if [ ! -d "$EARGETDIR/${SERVERNAME}/${T6}" ]; then
      echo "`date` ${HOST} ${APNAME} ${EARGETDIR}/${SERVERNAME}に${T6}がありません"
      # ログ出力 #
      PRIORITY="ERROR" USR_ID="" MSG_ID="DPYE047" MSG="${EARGETDIR}/${SERVERNAME}に${T6}がありません 不要ファイル削除処理中止" # メッセージ
      ap_log
      EXITCODE=100
   fi
   if [ ! -d "$EARGETDIR/${SERVERNAME}/${T7}" ]; then
      echo "`date` ${HOST} ${APNAME} ${EARGETDIR}/${SERVERNAME}に${T7}がありません"
      # ログ出力 #
      PRIORITY="ERROR" USR_ID="" MSG_ID="DPYE048" MSG="${EARGETDIR}/${SERVERNAME}に${T7}がありません 不要ファイル削除処理中止" # メッセージ
      ap_log
      EXITCODE=100
   fi
   if [ ! -d "$EARGETDIR/${SERVERNAME}/${T8}" ]; then
      echo "`date` ${HOST} ${APNAME} ${EARGETDIR}/${SERVERNAME}に${T8}がありません"
      # ログ出力 #
      PRIORITY="ERROR" USR_ID="" MSG_ID="DPYE049" MSG="${EARGETDIR}/${SERVERNAME}に${T8}がありません 不要ファイル削除処理中止" # メッセージ
      ap_log
      EXITCODE=100
   fi
   ;;
esac

if [ $EXITCODE != 0 ]; then
   # ログ出力 #
   PRIORITY="ERROR" USR_ID="" MSG_ID="DPYE050" MSG="${APNAME} ${APNAME2} 展開情報がありません 不要ファイル削除処理を中止します" # メッセージ
   ap_log
   exit $EXITCODE
fi


if [ "$2" != "dp" ]; then
   ### 不要なファイルの削除(rm) ###
   # ログ出力 #
   PRIORITY="INFO " USR_ID="" MSG_ID="DPYI007" MSG="不要ファイル削除開始" # メッセージ
   ap_log

   cd ${EARDIR}

   case ${SERVER} in
   KNS)
      #監視SV
      echo "`date` ${APNAME} ${SERVER} Monitoring*(rm)開始"
      rm -rf Monitoring*
      if [ "$?" != "0" ]; then
         echo "`date` ${APNAME} ${SERVER} Monitoring*(rm)異常"
         # ログ出力 #
         PRIORITY="ERROR" USR_ID="" MSG_ID="DPYE051" MSG="不要ファイル ${APNAME} ${SERVER} Monitoring*(rm)異常終了" # メッセージ
         ap_log
         EXITCODE=100
         exit $EXITCODE
      fi
      MSG="不要ファイル ${APNAME} ${SERVER} Monitoring*(rm)完了" # メッセージ
      ;;
   KEI)
      #計測SV
      echo "`date` ${APNAME} ${SERVER} Measurement*(rm)開始"
      rm -rf Measurement*
      if [ "$?" != "0" ]; then
         echo "`date` ${APNAME} ${SERVER} Measurement*(rm)異常"
         # ログ出力 #
         PRIORITY="ERROR" USR_ID="" MSG_ID="DPYE052" MSG="不要ファイル ${APNAME} ${SERVER} Measurement*(rm)異常終了" # メッセージ
         ap_log
         EXITCODE=100
         exit $EXITCODE
      fi
      MSG="不要ファイル ${APNAME} ${SERVER} Measurement*(rm)完了" # メッセージ
      ;;
   HAG)
      if [ "$1" = "g" -o "$1" = "all" ]; then
         #業務SV
         echo "`date` ${APNAME} ${SERVER} Operation*(rm)開始"
         rm -rf Operation*
         if [ "$?" != "0" ]; then
            echo "`date` ${APNAME} ${SERVER} Operation*(rm)異常"
            # ログ出力 #
            PRIORITY="ERROR" USR_ID="" MSG_ID="DPYE053" MSG="不要ファイル ${APNAME} ${SERVER} Operation*(rm)異常終了" # メッセージ
            ap_log
            EXITCODE=100
            exit $EXITCODE
         fi
         MSG="不要ファイル ${APNAME} ${SERVER} Operation*(rm)完了" # メッセージ
      fi
      if [ "$1" = "h" -o "$1" = "all" ]; then
         #配信SV
         echo "`date` ${APNAME2} ${SERVER} Publishing*(rm)開始"
         rm -rf Publishing*
         if [ "$?" != "0" ]; then
            echo "`date` ${APNAME} ${SERVER} Publishing*(rm)異常"
            # ログ出力 #
            PRIORITY="ERROR" USR_ID="" MSG_ID="DPYE054" MSG="不要ファイル ${APNAME} ${SERVER} Publishing*(rm)異常終了" # メッセージ
            ap_log
            EXITCODE=100
            exit $EXITCODE
         fi
         MSG2="不要ファイル ${APNAME2} ${SERVER} Publishing*(rm)完了" # メッセージ
      fi
      ;;
   TSM)
      #通信SV1,2,3,5,6,7,9,10,11号機
      echo "`date` ${APNAME} ${SERVER} Mediation*(rm)開始"
      rm -rf Mediation*
      if [ "$?" != "0" ]; then
         echo "`date` ${APNAME} ${SERVER} Mediation*(rm)異常"
         # ログ出力 #
         PRIORITY="ERROR" USR_ID="" MSG_ID="DPYE055" MSG="不要ファイル ${APNAME} ${SERVER} Mediation*(rm)異常終了" # メッセージ
         ap_log
         EXITCODE=100
         exit $EXITCODE
      fi
      MSG="不要ファイル ${APNAME} ${SERVER} Mediation*(rm)完了" # メッセージ
      ;;
   TSB)
      #通信SV4,8,12号機
      echo "`date` ${APNAME} ${SERVER} Mediation*(rm)開始"
      rm -rf Mediation*
      if [ "$?" != "0" ]; then
         echo "`date` ${APNAME} ${SERVER} Mediation*(rm)異常"
         # ログ出力 #
         PRIORITY="ERROR" USR_ID="" MSG_ID="DPYE056" MSG="不要ファイル ${APNAME} ${SERVER} Mediation*(rm)異常終了" # メッセージ
         ap_log
         EXITCODE=100
         exit $EXITCODE
      fi
      MSG="不要ファイル ${APNAME} ${SERVER} Mediation*(rm)完了" # メッセージ
      ;;
   esac

   # ログ出力 #
   PRIORITY="INFO " USR_ID="" MSG_ID="DPYI008" MSG="不要ファイル ${APNAME} ${APNAME2} 削除完了" # メッセージ
   ap_log


   ### 展開情報移送(mv) ###

   # ログ出力 #
   PRIORITY="INFO " USR_ID="" MSG_ID="DPYI009" MSG="展開情報mv開始" # メッセージ
   ap_log

   cd ${EARDIR}

   case ${SERVER} in
   KNS)
      #監視SV1-3号機
      echo "`date` ${APNAME} ${SERVER} Monitoring*展開情報(mv)開始"
      mv -f ${EARGETDIR}/${SERVERNAME}/${V1} ${EARDIR}
      if [ "$?" != "0" ]; then
         echo "`date` ${APNAME} ${SERVER} ${V1}(mv)異常"
         # ログ出力 #
         PRIORITY="ERROR" USR_ID="" MSG_ID="DPYE057" MSG="不要ファイル ${APNAME} ${SERVER} ${V1}(mv)異常終了" # メッセージ
         ap_log
         EXITCODE=100
         exit $EXITCODE
      fi
      mv -f ${EARGETDIR}/${SERVERNAME}/Monitoring* ${EARDIR}
      if [ "$?" != "0" ]; then
         echo "`date` ${APNAME} ${SERVER} Monitoring*(mv)異常"
         # ログ出力 #
         PRIORITY="ERROR" USR_ID="" MSG_ID="DPYE058" MSG="不要ファイル ${APNAME} ${SERVER} Monitoring*(mv)異常終了" # メッセージ
         ap_log
         EXITCODE=100
         exit $EXITCODE
      fi
      chmod 755 ./MonitoringServer/script/InitFinWebLogic.sh
      if [ "$?" != "0" ]; then
         echo "`date` ${APNAME} ${SERVER} ./MonitoringServer/script/InitFinWebLogic.sh(chmod)異常"
         # ログ出力 #
         PRIORITY="ERROR" USR_ID="" MSG_ID="DPYE059" MSG="不要ファイル ${APNAME} ${SERVER} ./MonitoringServer/script/InitFinWebLogic.sh(chmod)異常終了" # メッセージ
         ap_log
         EXITCODE=100
         exit $EXITCODE
      fi
      chmod 755 ./MonitoringSophiaServer/script/launch.sh
      if [ "$?" != "0" ]; then
         echo "`date` ${APNAME} ${SERVER} ./MonitoringSophiaServer/script/launch.sh(chmod)異常"
         # ログ出力 #
         PRIORITY="ERROR" USR_ID="" MSG_ID="DPYE060" MSG="不要ファイル ${APNAME} ${SERVER} ./MonitoringSophiaServer/script/launch.sh(chmod)異常終了" # メッセージ
         ap_log
         EXITCODE=100
         exit $EXITCODE
      fi
      chmod 755 ./MonitoringSophiaServer/script/shutdown.sh
      if [ "$?" != "0" ]; then
         echo "`date` ${APNAME} ${SERVER} ./MonitoringSophiaServer/script/shutdown.sh(chmod)異常"
         # ログ出力 #
         PRIORITY="ERROR" USR_ID="" MSG_ID="DPYE061" MSG="不要ファイル ${APNAME} ${SERVER} ./MonitoringSophiaServer/script/shutdown.sh(chmod)異常終了" # メッセージ
         ap_log
         EXITCODE=100
         exit $EXITCODE
      fi
      ;;
   KEI)
      #計測SV1-2号機
      echo "`date` ${APNAME} ${SERVER} Measurement*展開情報(mv)開始"
      mv -f ${EARGETDIR}/${SERVERNAME}/${V1} ${EARDIR}
      if [ "$?" != "0" ]; then
         echo "`date` ${APNAME} ${SERVER} ${V1}(mv)異常"
         # ログ出力 #
         PRIORITY="ERROR" USR_ID="" MSG_ID="DPYE063" MSG="不要ファイル ${APNAME} ${SERVER} ${V1}(mv)異常終了" # メッセージ
         ap_log
         EXITCODE=100
         exit $EXITCODE
      fi
      mv -f ${EARGETDIR}/${SERVERNAME}/Measurement* ${EARDIR}
      if [ "$?" != "0" ]; then
         echo "`date` ${APNAME} ${SERVER} Measurement*(mv)異常"
         # ログ出力 #
         PRIORITY="ERROR" USR_ID="" MSG_ID="DPYE064" MSG="不要ファイル ${APNAME} ${SERVER} Measurement*(mv)異常終了" # メッセージ
         ap_log
         EXITCODE=100
         exit $EXITCODE
      fi
      chmod 755 ./MeasurementServer/script/InitFinWebLogic.sh
      if [ "$?" != "0" ]; then
         echo "`date` ${APNAME} ${SERVER} ./MeasurementServer/script/InitFinWebLogic.sh(chmod)異常"
         # ログ出力 #
         PRIORITY="ERROR" USR_ID="" MSG_ID="DPYE065" MSG="不要ファイル ${APNAME} ${SERVER} ./MeasurementServer/script/InitFinWebLogic.sh(chmod)異常終了" # メッセージ
         ap_log
         EXITCODE=100
         exit $EXITCODE
      fi
      chmod 777 /opt/newops/raspberry/MeasurementServer/rmi/*.sh
      if [ "$?" != "0" ]; then
         echo "`date` ${APNAME} ${SERVER} /opt/newops/raspberry/MeasurementServer/rmi/*.sh(chmod)異常"
         # ログ出力 #
         PRIORITY="ERROR" USR_ID="" MSG_ID="DPYE066" MSG="不要ファイル ${APNAME} ${SERVER} /opt/newops/raspberry/MeasurementServer/rmi/*.sh(chmod)異常終了" # メッセージ
         ap_log
         EXITCODE=100
         exit $EXITCODE
      fi
      ;;
   HAG)
      if [ "$1" = "g" -o "$1" = "all" ]; then
         #業務SV1-4号機
         echo "`date` ${APNAME} ${SERVER} Operation*展開情報(mv)開始"
         mv -f ${EARGETDIR}/${SERVERNAME}/${VG} ${EARDIR}
         if [ "$?" != "0" ]; then
            echo "`date` ${APNAME} ${SERVER} ${VG}(mv)異常"
            # ログ出力 #
            PRIORITY="ERROR" USR_ID="" MSG_ID="DPYE067" MSG="不要ファイル ${APNAME} ${SERVER} ${VG}(mv)異常終了" # メッセージ
            ap_log
            EXITCODE=100
            exit $EXITCODE
         fi
         mv -f ${EARGETDIR}/${SERVERNAME}/Operation* ${EARDIR}
         if [ "$?" != "0" ]; then
            echo "`date` ${APNAME} ${SERVER} Operation*(mv)異常"
            # ログ出力 #
            PRIORITY="ERROR" USR_ID="" MSG_ID="DPYE068" MSG="不要ファイル ${APNAME} ${SERVER} Operation*(mv)異常終了" # メッセージ
            ap_log
            EXITCODE=100
            exit $EXITCODE
         fi
         chmod 755 ./OperationServer/script/InitFinWebLogic.sh
         if [ "$?" != "0" ]; then
            echo "`date` ${APNAME} ${SERVER} ./OperationServer/script/InitFinWebLogic.sh(chmod)異常"
            # ログ出力 #
            PRIORITY="ERROR" USR_ID="" MSG_ID="DPYE069" MSG="不要ファイル ${APNAME} ${SERVER} ./OperationServer/script/InitFinWebLogic.sh(chmod)異常終了" # メッセージ
            ap_log
            EXITCODE=100
            exit $EXITCODE
         fi
#業務#5用に削除開始
#         chmod 777 /opt/newops/raspberry/OperationSophiaServer/script
#         if [ "$?" != "0" ]; then
#            echo "`date` ${APNAME} ${SERVER} /opt/newops/raspberry/OperationSophiaServer/script(chmod)異常"
#            # ログ出力 #
#            PRIORITY="ERROR" USR_ID="" MSG_ID="DPYE070" MSG="不要ファイル ${APNAME} ${SERVER} /opt/newops/raspberry/OperationSophiaServer/script(chmod)異常終了" # メッセージ
#            ap_log
#            EXITCODE=100
#            exit $EXITCODE
#         fi
#         chmod 777 /opt/newops/raspberry/OperationSophiaServer/script/*.sh
#         if [ "$?" != "0" ]; then
#            echo "`date` ${APNAME} ${SERVER} /opt/newops/raspberry/OperationSophiaServer/script/*.sh(chmod)異常"
#            # ログ出力 #
#            PRIORITY="ERROR" USR_ID="" MSG_ID="DPYE071" MSG="不要ファイル ${APNAME} ${SERVER} /opt/newops/raspberry/OperationSophiaServer/script/*.sh(chmod)異常終了" # メッセージ
#            ap_log
#            EXITCODE=100
#            exit $EXITCODE
#         fi
#業務#5用に削除終了
         chmod 777 /opt/newops/raspberry/OperationServer/rmi/*.sh
         if [ "$?" != "0" ]; then
            echo "`date` ${APNAME} ${SERVER} /opt/newops/raspberry/OperationServer/rmi/*.sh(chmod)異常"
            # ログ出力 #
            PRIORITY="ERROR" USR_ID="" MSG_ID="DPYE072" MSG="不要ファイル ${APNAME} ${SERVER} /opt/newops/raspberry/OperationServer/rmi/*.sh(chmod)異常終了" # メッセージ
            ap_log
            EXITCODE=100
            exit $EXITCODE
         fi
      fi
      if [ "$1" = "h" -o "$1" = "all" ]; then
         #配信SV1-4号機
         echo "`date` ${APNAME2} ${SERVER} Publishing*展開情報(mv)開始"
         mv -f ${EARGETDIR}/${SERVERNAME}/${VH} ${EARDIR}
         if [ "$?" != "0" ]; then
            echo "`date` ${APNAME} ${SERVER} ${VH}(mv)異常"
            # ログ出力 #
            PRIORITY="ERROR" USR_ID="" MSG_ID="DPYE073" MSG="不要ファイル ${APNAME} ${SERVER} ${VH}(mv)異常終了" # メッセージ
            ap_log
            EXITCODE=100
            exit $EXITCODE
         fi
         mv -f ${EARGETDIR}/${SERVERNAME}/Publishing* ${EARDIR}
         if [ "$?" != "0" ]; then
            echo "`date` ${APNAME} ${SERVER} Publishing*(mv)異常"
            # ログ出力 #
            PRIORITY="ERROR" USR_ID="" MSG_ID="DPYE074" MSG="不要ファイル ${APNAME} ${SERVER} Publishing*(mv)異常終了" # メッセージ
            ap_log
            EXITCODE=100
            exit $EXITCODE
         fi
         chmod 755 ./PublishingServer/script/InitFinWebLogic.sh
         if [ "$?" != "0" ]; then
            echo "`date` ${APNAME} ${SERVER} ./PublishingServer/script/InitFinWebLogic.sh(chmod)異常"
            # ログ出力 #
            PRIORITY="ERROR" USR_ID="" MSG_ID="DPYE075" MSG="不要ファイル ${APNAME} ${SERVER} ./PublishingServer/script/InitFinWebLogic.sh(chmod)異常終了" # メッセージ
            ap_log
            EXITCODE=100
            exit $EXITCODE
         fi
         chmod 777 /opt/newops/raspberry/PublishingServer/rmi/*.sh
         if [ "$?" != "0" ]; then
            echo "`date` ${APNAME} ${SERVER} /opt/newops/raspberry/PublishingServer/rmi/*.sh(chmod)異常"
            # ログ出力 #
            PRIORITY="ERROR" USR_ID="" MSG_ID="DPYE076" MSG="不要ファイル ${APNAME} ${SERVER} /opt/newops/raspberry/PublishingServer/rmi/*.sh(chmod)異常終了" # メッセージ
            ap_log
            EXITCODE=100
            exit $EXITCODE
         fi
      fi
      ;;
   TSM)
      #通信SV1-12号機
      echo "`date` ${APNAME} ${SERVER} Mediation*展開情報(mv)開始"
      mv -f ${EARGETDIR}/${SERVERNAME}/${V1} ${EARDIR}
      if [ "$?" != "0" ]; then
         echo "`date` ${APNAME} ${SERVER} ${V1}(mv)異常"
         # ログ出力 #
         PRIORITY="ERROR" USR_ID="" MSG_ID="DPYE077" MSG="不要ファイル ${APNAME} ${SERVER} ${V1}(mv)異常終了" # メッセージ
         ap_log
         EXITCODE=100
         exit $EXITCODE
      fi
      mv -f ${EARGETDIR}/${SERVERNAME}/Mediation* ${EARDIR}
      if [ "$?" != "0" ]; then
         echo "`date` ${APNAME} ${SERVER} Mediation*(mv)異常"
         # ログ出力 #
         PRIORITY="ERROR" USR_ID="" MSG_ID="DPYE078" MSG="不要ファイル ${APNAME} ${SERVER} Mediation*(mv)異常終了" # メッセージ
         ap_log
         EXITCODE=100
         exit $EXITCODE
      fi
      chmod 755 ./MediationServer/script/launch.sh
      if [ "$?" != "0" ]; then
         echo "`date` ${APNAME} ${SERVER} ./MediationServer/script/launch.sh(chmod)異常"
         # ログ出力 #
         PRIORITY="ERROR" USR_ID="" MSG_ID="DPYE079" MSG="不要ファイル ${APNAME} ${SERVER} ./MediationServer/script/launch.sh(chmod)異常終了" # メッセージ
         ap_log
         EXITCODE=100
         exit $EXITCODE
      fi
      chmod 755 ./MediationServer/script/shutdown.sh
      if [ "$?" != "0" ]; then
         echo "`date` ${APNAME} ${SERVER} ./MediationServer/script/shutdown.sh(chmod)異常"
         # ログ出力 #
         PRIORITY="ERROR" USR_ID="" MSG_ID="DPYE080" MSG="不要ファイル ${APNAME} ${SERVER} ./MediationServer/script/shutdown.sh(chmod)異常終了" # メッセージ
         ap_log
         EXITCODE=100
         exit $EXITCODE
      fi
      chmod 777 /opt/newops/raspberry/MediationServer/rmi/*.sh
      if [ "$?" != "0" ]; then
         echo "`date` ${APNAME} ${SERVER} /opt/newops/raspberry/MediationServer/rmi/*.sh(chmod)異常"
         # ログ出力 #
         PRIORITY="ERROR" USR_ID="" MSG_ID="DPYE081" MSG="不要ファイル ${APNAME} ${SERVER} /opt/newops/raspberry/MediationServer/rmi/*.sh(chmod)異常終了" # メッセージ
         ap_log
         EXITCODE=100
         exit $EXITCODE
      fi
      ;;
   TSB)
      #通信SV4,8,12号機
      echo "`date` ${APNAME} ${SERVER} Mediation*展開情報(mv)開始"
      mv -f ${EARGETDIR}/${SERVERNAME}/${V1} ${EARDIR}
      if [ "$?" != "0" ]; then
         echo "`date` ${APNAME} ${SERVER} ${V1}(mv)異常"
         # ログ出力 #
         PRIORITY="ERROR" USR_ID="" MSG_ID="DPYE082" MSG="不要ファイル ${APNAME} ${SERVER} ${V1}(mv)異常終了" # メッセージ
         ap_log
         EXITCODE=100
         exit $EXITCODE
      fi
      mv -f ${EARGETDIR}/${SERVERNAME}/Mediation* ${EARDIR}
      if [ "$?" != "0" ]; then
         echo "`date` ${APNAME} ${SERVER} Mediation*(mv)異常"
         # ログ出力 #
         PRIORITY="ERROR" USR_ID="" MSG_ID="DPYE083" MSG="不要ファイル ${APNAME} ${SERVER} Mediation*(mv)異常終了" # メッセージ
         ap_log
         EXITCODE=100
         exit $EXITCODE
      fi
      chmod 755 ./MediationServer/script/launch.sh
      if [ "$?" != "0" ]; then
         echo "`date` ${APNAME} ${SERVER} ./MediationServer/script/launch.sh(chmod)異常"
         # ログ出力 #
         PRIORITY="ERROR" USR_ID="" MSG_ID="DPYE084" MSG="不要ファイル ${APNAME} ${SERVER} ./MediationServer/script/launch.sh(chmod)異常終了" # メッセージ
         ap_log
         EXITCODE=100
         exit $EXITCODE
      fi
      chmod 755 ./MediationServer/script/shutdown.sh
      if [ "$?" != "0" ]; then
         echo "`date` ${APNAME} ${SERVER} ./MediationServer/script/shutdown.sh(chmod)異常"
         # ログ出力 #
         PRIORITY="ERROR" USR_ID="" MSG_ID="DPYE085" MSG="不要ファイル ${APNAME} ${SERVER} ./MediationServer/script/shutdown.sh(chmod)異常終了" # メッセージ
         ap_log
         EXITCODE=100
         exit $EXITCODE
      fi
      chmod 777 /opt/newops/raspberry/MediationServer/rmi/*.sh
      if [ "$?" != "0" ]; then
         echo "`date` ${APNAME} ${SERVER} /opt/newops/raspberry/MediationServer/rmi/*.sh(chmod)異常"
         # ログ出力 #
         PRIORITY="ERROR" USR_ID="" MSG_ID="DPYE086" MSG="不要ファイル ${APNAME} ${SERVER} /opt/newops/raspberry/MediationServer/rmi/*.sh(chmod)異常終了" # メッセージ
         ap_log
         EXITCODE=100
         exit $EXITCODE
      fi
      ;;
   esac

   echo "`date` ${SERVERNAME} 展開情報mv完了"
   # ログ出力 #
   PRIORITY="INFO " USR_ID="" MSG_ID="DPYI010" MSG="展開情報 ${APNAME} ${APNAME2} mv完了" # メッセージ
   ap_log
fi


### WebLogicデプロイ実行 ###

if [ ${SERVER} != "TSM" -a ${SERVER} != "TSB" ]; then
   # ログ出力 #
   PRIORITY="INFO " USR_ID="" MSG_ID="DPYI011" MSG="WebLogicデプロイ処理開始" # メッセージ
   ap_log

   case ${SERVER} in
   KNS)
      #監視SV
      echo "`date` ${APNAME} デプロイ開始"
      "$JAVA_HOME/bin/java" weblogic.Deployer -deploy -adminurl ${ADMIN_URL} \
      -username ${WLS_USER} \
      -password ${WLS_PW}   \
      -targets  ${SERVERDOMAIN} \
      -verbose \
      -name ${APNAME} \
      -nostage \
      -source ${EARDIR}/${EARFILE}

      if [ $? -ne 0 ]; then
         echo "`date` ${HOST} ${APNAME} WebLogicデプロイ異常終了"
         # ログ出力 #
         PRIORITY="FATAL" USR_ID="" MSG_ID="DPYF005" MSG="WebLogic.Deployer ${APNAME} デプロイ異常終了" # メッセージ
         ap_log
         EXITCODE=100
         exit $EXITCODE
      fi
      echo "`date` ${APNAME} デプロイ正常終了"
      ;;
   KEI)
      #計測SV
      echo "`date` ${APNAME} デプロイ開始"
      "$JAVA_HOME/bin/java" weblogic.Deployer -deploy -adminurl ${ADMIN_URL} \
      -username ${WLS_USER} \
      -password ${WLS_PW}   \
      -targets  ${SERVERDOMAIN} \
      -verbose \
      -name ${APNAME} \
      -nostage \
      -source ${EARDIR}/${EARFILE}

      if [ $? -ne 0 ]; then
         echo "`date` ${HOST} ${APNAME} WebLogicデプロイ異常終了"
         # ログ出力 #
         PRIORITY="FATAL" USR_ID="" MSG_ID="DPYF006" MSG="WebLogic.Deployer ${APNAME} デプロイ異常終了" # メッセージ
         ap_log
         EXITCODE=100
         exit $EXITCODE
      fi
      echo "`date` ${APNAME} デプロイ正常終了"
      ;;
   HAG)
      if [ "$1" = "g" -o "$1" = "all" ]; then
         echo "`date` ${APNAME} デプロイ開始"
         #業務SV
         "$JAVA_HOME/bin/java" weblogic.Deployer -deploy -adminurl ${ADMIN_URL} \
         -username ${WLS_USER} \
         -password ${WLS_PW}   \
         -targets  ${SERVERDOMAIN} \
         -verbose \
         -name ${APNAME} \
         -nostage \
         -source ${EARDIR}/${EARFILE}

         if [ $? -ne 0 ]; then
            echo "`date` ${HOST} ${APNAME} WebLogicデプロイ異常終了"
            # ログ出力 #
            PRIORITY="FATAL" USR_ID="" MSG_ID="DPYF007" MSG="WebLogic.Deployer ${APNAME} デプロイ異常終了" # メッセージ
            ap_log
            EXITCODE=100
            exit $EXITCODE
         fi
         echo "`date` ${APNAME} デプロイ正常終了"
      fi
      if [ "$1" = "h" -o "$1" = "all" ]; then
         echo "`date` ${APNAME2} デプロイ開始"
         #配信SV
         "$JAVA_HOME/bin/java" weblogic.Deployer -deploy -adminurl ${ADMIN_URL} \
         -username ${WLS_USER} \
         -password ${WLS_PW}   \
         -targets  ${SERVERDOMAIN} \
         -verbose \
         -name ${APNAME2} \
         -nostage \
         -source ${EARDIR}/${EARFILE2}

         if [ $? -ne 0 ]; then
            echo "`date` ${HOST} ${APNAME2} WebLogicデプロイ異常終了"
            # ログ出力 #
            PRIORITY="FATAL" USR_ID="" MSG_ID="DPYF008" MSG="WebLogic.Deployer ${APNAME2} デプロイ異常終了" # メッセージ
            ap_log
            EXITCODE=100
            exit $EXITCODE
         fi
         echo "`date` ${APNAME2} デプロイ正常終了"
      fi
      ;;
   esac

   if [ $EXITCODE = 0 ]; then
      # ログ出力 #
      PRIORITY="INFO " USR_ID="" MSG_ID="DPYI012" MSG="WebLogic ${APNAME} ${APNAME2} デプロイ処理正常終了" # メッセージ
      ap_log
   fi
fi


echo "`date` ${HOST} ${SERVERNAME} WebLogicデプロイ処理正常終了"
# ログ出力 #
PRIORITY="INFO " USR_ID="" MSG_ID="DPYI013" MSG="WebLoicアンデプロイ処理/デプロイ処理正常終了" # メッセージ
ap_log
exit $EXITCODE
