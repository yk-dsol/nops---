#!/bin/sh
# *****************************************************************************
# MaRIAⅢ期
# [機能名] WebLoic/Raspberry停止処理　性能評価環境・障害評価環境
# [コマンド書式] ./ap_stop.sh $1 $2
# [SV種別] 監視SV,計測SV,通信SV,配信・業務SV
# [パラメータ説明]
# $1 WebLoic起動停止停止可否
#     down:WebLoic停止する WebLoic停止状態
#     up:WebLoic停止しない WebLoic稼動状態
# $2 サーバ種別
#     g:業務SV
#     h:配信SV
#     hg:配信＋業務SV
#     all:全SV
# [履歴]2017/08/07 更新 飯島
#       2018/04/09 更新 飯島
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
DATE_DATA2="$DATE_YY$DATE_MM$DATE_DD"   # 日付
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
FNC_TYP="WebLogic/Raspberry停止処理"  # 機能名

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


### WebLogic/Raspberry停止状態確認 ###
stat_stop(){
EXITCODE=0

case ${SERVER} in
KNS)
   # 監視SV
   # 監視SV 停止状態のチェック
   stat_kns_stop
   ;;
KEI)
   # 計測SV
   # 計測SV 停止状態のチェック
   stat_kei_stop
   ;;
HAG)
   # 業務SV
   # 配信・業務SV 停止状態のチェック
   stat_hag_stop
   ;;
TSM | TSB)
   # 通信SV
   # 通信SV 停止状態のチェック
   stat_tsn_stop
   ;;
*)
   echo "`date` $HOST ${SERVER}不正 WebLogic停止処理異常終了"
   EXITCODE=100
   exit $EXITCODE
   ;;
esac
}


###  監視SV 停止状態のチェック   ###
stat_kns_stop(){

# WebLogic/Raspberryの停止状態確認
if [ ${STOPFLG} = "WLC" -o ${STOPFLG} = "ALL" ]; then
   i=0
   while [ ${i} -ne $SLP_COUNT ]
   do
      if [ ${STOPFLG} = "WLC" ]; then
         stat1=`ps -ef | grep java | grep -v grep | grep -v OV | wc -l | awk {'print ($1 >= 1)'}`
      elif [ ${STOPFLG} = "ALL" ]; then
         stat1=`ps -ef | grep java | grep -v grep | grep -v OV | wc -l | awk {'print ($1 >= 2)'}`
      fi
      if [ ${stat1} != 0 ]; then
         echo "ap stop status chk retry ${i}"
         sleep $SLP_TIME
         i=$((i+1))
      elif [ ${stat1} = 0 ]; then
         # ログ出力 #
         PRIORITY="INFO " USR_ID="" MSG_ID="STPI012" MSG="WebLogic or Raspberry java process Not Active" # メッセージ
         ap_log
         break
      fi
   done
   if [ ${stat1} != 0 ]; then
      if [ $STOPMODE = "ON" ]; then
         echo "`date` $HOST $SERVERNAME WebLogic or Raspberry java process Active"
         EXITCODE=100
      else
         echo "`date` $HOST $SERVERNAME WebLogic or Raspberry java process check retry over"
         # ログ出力 #
         PRIORITY="WARN " USR_ID="" MSG_ID="STPW001" MSG="Raspberry java process check retry over" # メッセージ
         ap_log
         EXITCODE=100
      fi
   fi
fi

for args in :60000 :51001 :51002 :51003 :1099 :7001
do
   NETSTAT_PORT=$args
   if [ ${STOPFLG} = "WLC" -o ${STOPFLG} = "ALL" ]; then
      # WebLogicの停止状態確認
      if [ ${NETSTAT_PORT} = :7001 ]; then
         i=0
         while [ ${i} -ne $SLP_COUNT ]
         do
            stat2=`netstat -an | grep 'LISTEN' | grep ${NETSTAT_PORT} | grep '^tcp' | wc -l`
            if [ ${stat2} != 0 ]; then
               echo "ap stop status chk retry ${i}"
               sleep $SLP_TIME
               i=$((i+1))
            elif [ ${stat2} = 0 ]; then
               # ログ出力 #
               PRIORITY="INFO " USR_ID="" MSG_ID="STPI013" MSG="WebLogic port=${NETSTAT_PORT} Not Active" # メッセージ
               ap_log
               break
            fi
         done
         if [ ${stat2} != 0 ]; then
            if [ $STOPMODE = "ON" ]; then
               echo "`date` $HOST $SERVERNAME WebLogic port=${NETSTAT_PORT} Active"
               EXITCODE=100
            else
               echo "`date` $HOST $SERVERNAME WebLogic port=${NETSTAT_PORT} check retry over"
               # ログ出力 #
               PRIORITY="WARN " USR_ID="" MSG_ID="STPW002" MSG="WebLogic ${NETSTAT_PORT} port=${NETSTAT_PORT} check retry over" # メッセージ
               ap_log
               EXITCODE=100
            fi
         fi
      fi
   fi
   if [ ${STOPFLG} = "RBY" -o ${STOPFLG} = "ALL" ]; then
      # Raspberryの停止状態確認
      if [ ${NETSTAT_PORT} = :60000 -o ${NETSTAT_PORT} = :51001 -o \
           ${NETSTAT_PORT} = :51002 -o ${NETSTAT_PORT} = :51003 -o \
           ${NETSTAT_PORT} = :1099 ]; then
         i=0
         while [ ${i} -ne $SLP_COUNT ]
         do
            stat2=`netstat -an | grep 'LISTEN' | grep ${NETSTAT_PORT} | grep '^tcp' | wc -l`
            if [ ${stat2} != 0 ]; then
               echo "ap stop status chk retry ${i}"
               sleep $SLP_TIME
               i=$((i+1))
            elif [ ${stat2} = 0 ]; then
               # ログ出力 #
               PRIORITY="INFO " USR_ID="" MSG_ID="STPI014" MSG="Raspberry port=${NETSTAT_PORT} Not Active" # メッセージ
               ap_log
               break
            fi
         done
         if [ ${stat2} != 0 ]; then
            if [ $STOPMODE = "ON" ]; then
               echo "`date` $HOST $SERVERNAME Raspberry port=${NETSTAT_PORT} Active"
               EXITCODE=100
            else
               echo "`date` $HOST $SERVERNAME Raspberry port=${NETSTAT_PORT} check retry over"
               # ログ出力 #
               PRIORITY="WARN " USR_ID="" MSG_ID="STPW003" MSG="Raspberry ${NETSTAT_PORT} port=${NETSTAT_PORT} check retry over" # メッセージ
               ap_log
               EXITCODE=100
            fi
         fi
      fi
   fi
done
}


###  計測SV 停止状態のチェック   ###
stat_kei_stop(){

# WebLogic/Raspberryの停止状態確認
if [ ${STOPFLG} = "WLC" -o ${STOPFLG} = "ALL" ]; then
   i=0
   while [ ${i} -ne $SLP_COUNT ]
   do
      stat1=`ps -ef | grep java | grep -v grep | grep -v OV | wc -l | awk {'print ($1 >= 1)'}`
      if [ ${stat1} != 0 ]; then
         echo "ap stop status chk retry ${i}"
         sleep $SLP_TIME
         i=$((i+1))
      elif [ ${stat1} = 0 ]; then
         # ログ出力 #
         PRIORITY="INFO " USR_ID="" MSG_ID="STPI015" MSG="WebLogic or Raspberry java process Not Active" # メッセージ
         ap_log
         break
      fi
   done
   if [ ${stat1} != 0 ]; then
      if [ $STOPMODE = "ON" ]; then
         echo "`date` $HOST $SERVERNAME WebLogic or Raspberry java process Active"
         EXITCODE=100
      else
         echo "`date` $HOST $SERVERNAME WebLogic/Raspberry java process check retry over"
         # ログ出力 #
         PRIORITY="WARN " USR_ID="" MSG_ID="STPW004" MSG="Raspberry java process check retry over" # メッセージ
         ap_log
         EXITCODE=100
      fi
   fi
fi

for args in :52001 :60000 :7001 :65000
do
   NETSTAT_PORT=$args
   if [ ${STOPFLG} = "WLC" -o ${STOPFLG} = "ALL" ]; then
      # WebLogicの停止状態確認
      if [ ${NETSTAT_PORT} = :7001 ]; then
         i=0
         while [ ${i} -ne $SLP_COUNT ]
         do
            stat2=`netstat -an | grep 'LISTEN' | grep ${NETSTAT_PORT} | grep '^tcp' | wc -l`
            if [ ${stat2} != 0 ]; then
               echo "ap stop status chk retry ${i}"
               sleep $SLP_TIME
               i=$((i+1))
            elif [ ${stat2} = 0 ]; then
               # ログ出力 #
               PRIORITY="INFO " USR_ID="" MSG_ID="STPI016" MSG="WebLogic port=${NETSTAT_PORT} Not Active" # メッセージ
               ap_log
               break
            fi
         done
         if [ ${stat2} != 0 ]; then
            if [ $STOPMODE = "ON" ]; then
               echo "`date` $HOST $SERVERNAME WebLogic port=${NETSTAT_PORT} Active"
               EXITCODE=100
            else
               echo "`date` $HOST $SERVERNAME WebLogic port=${NETSTAT_PORT} check retry over"
               # ログ出力 #
               PRIORITY="WARN " USR_ID="" MSG_ID="STPW005" MSG="Raspberry ${NETSTAT_PORT} port=${NETSTAT_PORT} check retry over" # メッセージ
               ap_log
               EXITCODE=100
            fi
         fi
      fi
   fi
   if [ ${STOPFLG} = "RBY" -o ${STOPFLG} = "ALL" ]; then
      # Raspberryの停止状態確認
      if [ ${NETSTAT_PORT} = :52001 -o ${NETSTAT_PORT} = :60000 -o \
           ${NETSTAT_PORT} = :65000 ]; then
         i=0
         while [ ${i} -ne $SLP_COUNT ]
         do
            stat2=`netstat -an | grep 'LISTEN' | grep ${NETSTAT_PORT} | grep '^tcp' | wc -l`
            if [ ${stat2} != 0 ]; then
               echo "ap stop status chk retry ${i}"
               sleep $SLP_TIME
               i=$((i+1))
            elif [ ${stat2} = 0 ]; then
               # ログ出力 #
               PRIORITY="INFO " USR_ID="" MSG_ID="STPI017" MSG="Raspberry port=${NETSTAT_PORT} Not Active" # メッセージ
               ap_log
               break
            fi
         done
         if [ ${stat2} != 0 ]; then
            if [ $STOPMODE = "ON" ]; then
               echo "`date` $HOST $SERVERNAME Raspberry port=${NETSTAT_PORT} Not Active"
               EXITCODE=100
            else
               echo "`date` $HOST $SERVERNAME WebLogic port=${NETSTAT_PORT} check retry over"
               # ログ出力 #
               PRIORITY="WARN " USR_ID="" MSG_ID="STPW006" MSG="Raspberry ${NETSTAT_PORT} port=${NETSTAT_PORT} check retry over" # メッセージ
               ap_log
               EXITCODE=100
            fi
         fi
      fi
   fi
done
}


###  配信・業務SV 停止状態のチェック   ###
stat_hag_stop(){

# WebLogic/Raspberryの停止状態確認
if [ ${STOPFLG} = "WLC" -o ${STOPFLG} = "ALL" ]; then
   i=0
   while [ ${i} -ne $SLP_COUNT ]
   do
      stat1=`ps -ef | grep java | grep -v grep | grep -v OV | wc -l | awk {'print ($1 >= 2)'}`
      if [ ${stat1} != 0 ]; then
         echo "ap stop status chk retry ${i}"
         sleep $SLP_TIME
         i=$((i+1))
      elif [ ${stat1} = 0 ]; then
         # ログ出力 #
         PRIORITY="INFO " USR_ID="" MSG_ID="STPI018" MSG="WebLogic or Raspberry java process Not Active" # メッセージ
         ap_log
         break
      fi
   done
   if [ ${stat1} != 0 ]; then
      if [ $STOPMODE = "ON" ]; then
         echo "`date` $HOST $SERVERNAME WebLogic or Raspberry java process Active"
         EXITCODE=100
      else
         echo "`date` $HOST $SERVERNAME WebLogic/Raspberry java process check retry over"
         # ログ出力 #
         PRIORITY="WARN " USR_ID="" MSG_ID="STPW007" MSG="WebLogic/Raspberry java process check retry over" # メッセージ
         ap_log
         EXITCODE=100
      fi
   fi
fi

for args in :53001 :53002 :54001 :54002 :65000 :65001 :60000 :60001 :1099 :7001 :51002
do
   NETSTAT_PORT=$args
   if [ ${STOPFLG} = "WLC" -o ${STOPFLG} = "ALL" ]; then
      # WebLogicの停止状態確認
      if [ ${NETSTAT_PORT} = :7001 ]; then
         i=0
         while [ ${i} -ne $SLP_COUNT ]
         do
            stat2=`netstat -an | grep 'LISTEN' | grep ${NETSTAT_PORT} | grep '^tcp' | wc -l`
            if [ ${stat2} != 0 ]; then
               echo "ap stop status chk retry ${i}"
               sleep $SLP_TIME
               i=$((i+1))
            elif [ ${stat2} = 0 ]; then
               # ログ出力 #
               PRIORITY="INFO " USR_ID="" MSG_ID="STPI019" MSG="WebLogic port=${NETSTAT_PORT} Not Active" # メッセージ
               ap_log
               break
            fi
         done
         if [ ${stat2} != 0 ]; then
            if [ $STOPMODE = "ON" ]; then
               echo "`date` $HOST $SERVERNAME WebLogic port=${NETSTAT_PORT} Active"
               EXITCODE=100
            else
               echo "`date` $HOST $SERVERNAME WebLogic port=${NETSTAT_PORT} check retry over"
               # ログ出力 #
               PRIORITY="WARN " USR_ID="" MSG_ID="STPW008" MSG="WebLogic ${NETSTAT_PORT} port=${NETSTAT_PORT} check retry over" # メッセージ
               ap_log
               EXITCODE=100
            fi
         fi
      fi
   fi
   if [ ${STOPFLG} = "RBY" -o ${STOPFLG} = "ALL" ]; then
      # Raspberryの停止状態確認
      if [ $PARM2 = "h" -o $PARM2 = "hg" -o $PARM2 = "all" ]; then
         if [ ${NETSTAT_PORT} = :51002 ]; then
            i=0
            while [ ${i} -ne $SLP_COUNT ]
            do
               stat2=`netstat -an | grep 'ESTABLISHED' | grep ${NETSTAT_PORT} | grep '^tcp' | wc -l | awk {'print ($1 >= 1)'}`
               if [ ${stat2} != 0 ]; then
                  echo "ap stop status chk retry ${i}"
                  sleep $SLP_TIME
                  i=$((i+1))
               elif [ ${stat2} = 0 ]; then
                  # ログ出力 #
                  PRIORITY="INFO " USR_ID="" MSG_ID="STPI020" MSG="Raspberry port=${NETSTAT_PORT} Not Active" # メッセージ
                  ap_log
                  break
               fi
            done
            if [ ${stat2} != 0 ]; then
               if [ $STOPMODE = "ON" ]; then
                  echo "`date` $HOST $SERVERNAME Raspberry port=${NETSTAT_PORT} Active"
                  EXITCODE=100
               else
                  echo "`date` $HOST $SERVERNAME WebLogic port=${NETSTAT_PORT} check retry over"
                  # ログ出力 #
                  PRIORITY="WARN " USR_ID="" MSG_ID="STPW009" MSG="Raspberry ${NETSTAT_PORT} port=${NETSTAT_PORT} check retry over" # メッセージ
                  ap_log
                  EXITCODE=100
               fi
            fi
         fi
         if [ ${NETSTAT_PORT} = :53001 -o ${NETSTAT_PORT} = :53002 -o \
              ${NETSTAT_PORT} = :65000 -o ${NETSTAT_PORT} = :60000 ]; then
            # 配信SV
            i=0
            while [ ${i} -ne $SLP_COUNT ]
            do
               stat2=`netstat -an | grep 'LISTEN' | grep ${NETSTAT_PORT} | grep '^tcp' | wc -l`
               if [ ${stat2} != 0 ]; then
                  echo "ap stop status chk retry ${i}"
                  sleep $SLP_TIME
                  i=$((i+1))
               elif [ ${stat2} = 0 ]; then
                  # ログ出力 #
                  PRIORITY="INFO " USR_ID="" MSG_ID="STPI021" MSG="Raspberry port=${NETSTAT_PORT} Not Active" # メッセージ
                  ap_log
                  break
               fi
            done
            if [ ${stat2} != 0 ]; then
               if [ $STOPMODE = "ON" ]; then
                  echo "`date` $HOST $SERVERNAME Raspberry port=${NETSTAT_PORT} Active"
                  EXITCODE=100
               else
                  echo "`date` $HOST $SERVERNAME Raspberry port=${NETSTAT_PORT} check retry over"
                  # ログ出力 #
                  PRIORITY="WARN " USR_ID="" MSG_ID="STPW010" MSG="Raspberry ${NETSTAT_PORT} port=${NETSTAT_PORT} check retry over" # メッセージ
                  ap_log
                  EXITCODE=100
               fi
            fi
         fi
      fi
      if [ $PARM2 = "g" -o $PARM2 = "hg" -o $PARM2 = "all" ]; then
         if [ ${NETSTAT_PORT} = :54001 -o ${NETSTAT_PORT} = :54002 -o \
              ${NETSTAT_PORT} = :65001 -o ${NETSTAT_PORT} = :60001 -o \
              ${NETSTAT_PORT} = :1099 ]; then
            # 業務SV
            i=0
            while [ ${i} -ne $SLP_COUNT ]
            do
               stat2=`netstat -an | grep 'LISTEN' | grep ${NETSTAT_PORT} | grep '^tcp' | wc -l`
               if [ ${stat2} != 0 ]; then
                  echo "ap stop status chk retry ${i}"
                  sleep $SLP_TIME
                  i=$((i+1))
               elif [ ${stat2} = 0 ]; then
                  # ログ出力 #
                  PRIORITY="INFO " USR_ID="" MSG_ID="STPI021" MSG="Raspberry port=${NETSTAT_PORT} Not Active" # メッセージ
                  ap_log
                  break
               fi
            done
            if [ ${stat2} != 0 ]; then
               if [ $STOPMODE = "ON" ]; then
                  echo "`date` $HOST $SERVERNAME Raspberry port=${NETSTAT_PORT} Active"
                  EXITCODE=100
               else
                  echo "`date` $HOST $SERVERNAME Raspberry port=${NETSTAT_PORT} check retry over"
                  # ログ出力 #
                  PRIORITY="WARN " USR_ID="" MSG_ID="STPW011" MSG="Raspberry ${NETSTAT_PORT} port=${NETSTAT_PORT} check retry over" # メッセージ
                  ap_log
                  EXITCODE=100
               fi
            fi
         fi
      fi
   fi
done
}


###  通信SV 停止状態のチェック   ###
stat_tsn_stop(){

# Raspberryの停止状態確認
if [ ${STOPFLG} = "ALL" ]; then
   i=0
   while [ ${i} -ne $SLP_COUNT ]
   do
      stat1=`ps -ef | grep java | grep -v grep | grep -v OV | wc -l | awk {'print ($1 >= 1)'}`
      if [ ${stat1} != 0 ]; then
         echo "ap stop status chk retry ${i}"
         sleep $SLP_TIME
         i=$((i+1))
      elif [ ${stat1} = 0 ]; then
         # ログ出力 #
         PRIORITY="INFO " USR_ID="" MSG_ID="STPI022" MSG="Raspberry java process Not Active" # メッセージ
         ap_log
         break
      fi
   done
   if [ ${stat1} != 0 ]; then
      if [ $STOPMODE = "ON" ]; then
         echo "`date` $HOST $SERVERNAME Raspberry java process Active"
         EXITCODE=100
      else
         echo "`date` $HOST $SERVERNAME Raspberry java process check retry over"
         # ログ出力 #
         PRIORITY="WARN " USR_ID="" MSG_ID="STPW012" MSG="Raspberry java process check retry over" # メッセージ
         ap_log
         EXITCODE=100
      fi
   fi
fi

for args in :50001 :50002 :60000 :15060 :65000 :1099 :51001 :52001
do
   NETSTAT_PORT=$args
   case ${SERVER} in
   TSB)
      case ${NETSTAT_PORT} in
      :51001)
         i=0
         while [ ${i} -ne $SLP_COUNT ]
         do
            stat2=`netstat -an | grep 'ESTABLISHED' | grep ${NETSTAT_PORT} | grep '^tcp' | wc -l | awk {'print ($1 >= 1)'}`
            if [ ${stat2} != 0 ]; then
               echo "ap stop status chk retry ${i}"
               sleep $SLP_TIME
               i=$((i+1))
            elif [ ${stat2} = 0 ]; then
               # ログ出力 #
               PRIORITY="INFO " USR_ID="" MSG_ID="STPI023" MSG="Raspberry port=${NETSTAT_PORT} Not Active" # メッセージ
               ap_log
               break
            fi
         done
         if [ ${stat2} != 0 ]; then
            if [ $STOPMODE = "ON" ]; then
               echo "`date` $HOST $SERVERNAME Raspberry port=${NETSTAT_PORT} Active"
               EXITCODE=100
            else
               echo "`date` $HOST $SERVERNAME WebLogic port=${NETSTAT_PORT} check retry over"
               # ログ出力 #
               PRIORITY="WARN " USR_ID="" MSG_ID="STPW013" MSG="Raspberry ${NETSTAT_PORT} port=${NETSTAT_PORT} check retry over" # メッセージ
               ap_log
               EXITCODE=100
            fi
         fi
         ;;
      :60000 | :65000 | :1099)
         i=0
         while [ ${i} -ne $SLP_COUNT ]
         do
            stat2=`netstat -an | grep 'LISTEN' | grep ${NETSTAT_PORT} | grep '^tcp' | wc -l`
            if [ ${stat2} != 0 ]; then
               echo "ap stop status chk retry ${i}"
               sleep $SLP_TIME
               i=$((i+1))
            elif [ ${stat2} = 0 ]; then
               # ログ出力 #
               PRIORITY="INFO " USR_ID="" MSG_ID="STPI024" MSG="Raspberry port=${NETSTAT_PORT} Not Active" # メッセージ
               ap_log
               break
            fi
         done
         if [ ${stat2} != 0 ]; then
            if [ $STOPMODE = "ON" ]; then
               echo "`date` $HOST $SERVERNAME Raspberry port=${NETSTAT_PORT} Active"
               EXITCODE=100
            else
               echo "`date` $HOST $SERVERNAME WebLogic port=${NETSTAT_PORT} check retry over"
               # ログ出力 #
               PRIORITY="WARN " USR_ID="" MSG_ID="STPW014" MSG="Raspberry ${NETSTAT_PORT} port=${NETSTAT_PORT} check retry over" # メッセージ
               ap_log
               EXITCODE=100
            fi
         fi
         ;;
      esac
      ;;
   TSM)
      case ${NETSTAT_PORT} in
      :51001 | :52001)
         i=0
         while [ ${i} -ne $SLP_COUNT ]
         do
            stat2=`netstat -an | grep 'ESTABLISHED' | grep ${NETSTAT_PORT} | grep '^tcp' | wc -l | awk {'print ($1 >= 1)'}`
            if [ ${stat2} != 0 ]; then
               echo "ap stop status chk retry ${i}"
               sleep $SLP_TIME
               i=$((i+1))
            elif [ ${stat2} = 0 ]; then
               # ログ出力 #
               PRIORITY="INFO " USR_ID="" MSG_ID="STPI025" MSG="Raspberry port=${NETSTAT_PORT} Not Active" # メッセージ
               ap_log
               break
            fi
         done
         if [ ${stat2} != 0 ]; then
            if [ $STOPMODE = "ON" ]; then
               echo "`date` $HOST $SERVERNAME Raspberry port=${NETSTAT_PORT} Active"
               EXITCODE=100
            else
               echo "`date` $HOST $SERVERNAME WebLogic port=${NETSTAT_PORT} check retry over"
               # ログ出力 #
               PRIORITY="WARN " USR_ID="" MSG_ID="STPW015" MSG="Raspberry ${NETSTAT_PORT} port=${NETSTAT_PORT} check retry over" # メッセージ
               ap_log
               EXITCODE=100
            fi
         fi
         ;;
      :50001 | :50002 | :60000 | :15060 | :65000 | :1099)
         i=0
         while [ ${i} -ne $SLP_COUNT ]
         do
            stat2=`netstat -an | grep 'LISTEN' | grep ${NETSTAT_PORT} | grep '^tcp' | wc -l`
            if [ ${stat2} != 0 ]; then
               echo "ap stop status chk retry ${i}"
               sleep $SLP_TIME
               i=$((i+1))
            elif [ ${stat2} = 0 ]; then
               # ログ出力 #
               PRIORITY="INFO " USR_ID="" MSG_ID="STPI026" MSG="Raspberry port=${NETSTAT_PORT} Not Active" # メッセージ
               ap_log
               break
            fi
         done
         if [ ${stat2} != 0 ]; then
            if [ $STOPMODE = "ON" ]; then
               echo "`date` $HOST $SERVERNAME Raspberry port=${NETSTAT_PORT} Active"
               EXITCODE=100
            else
               echo "`date` $HOST $SERVERNAME WebLogic port=${NETSTAT_PORT} check retry over"
               # ログ出力 #
               PRIORITY="WARN " USR_ID="" MSG_ID="STPW016" MSG="Raspberry ${NETSTAT_PORT} port=${NETSTAT_PORT} check retry over" # メッセージ
               ap_log
               EXITCODE=100
            fi
         fi
         ;;
      esac
      ;;
   esac
done
}


###   MAIN   ###
# WebLogic/Raspberry停止処理初期設定

SHNAME="ap_stop"
SERVERNAME=`hostname`
HOST=`nslookup ${SERVERNAME} | grep Address: | tail -n 1 | awk '{print $2}'`
echo "`date` $HOST アプリケーション停止処理開始"
EXITCODE=0
STOPFLG=RBY    # WLC,RBY,ALL
SLP_TIME="15"  # Set sleep time (sec)
SLP_COUNT=20   # Set loop count
STOPMODE="OFF"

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

if [ $# -ne 2 ]; then
   echo "`date` $HOST 引数の数が違います アプリケーション処理異常終了"
   # ログ出力 #
   PRIORITY="ERROR" USR_ID="" MSG_ID="STPE001" MSG="コマンドオプション数が違います" # メッセージ
   ap_log
   EXITCODE=100
   exit $EXITCODE
fi
if [ "$1" = "up" -o "$1" = "down" ]; then
   echo 第一引数は$1です
   PARM1=$1
else
   echo "`date` $HOST 第一引数$1の値が違います アプリケーション処理異常終了"
   # ログ出力 #
   PRIORITY="ERROR" USR_ID="" MSG_ID="STPE002" MSG="コマンドオプション第一引数$1の値が違います" # メッセージ
   ap_log
   EXITCODE=100
   exit $EXITCODE
fi
if [ "$2" = "g" -o "$2" = "h" -o "$2" = "hg" -o "$2" = "all" ]; then
   echo 第二引数は$2です
   PARM2=$2
else
   echo "`date` $HOST 第二引数$2の値が違います アプリケーション処理異常終了"
   # ログ出力 #
   PRIORITY="ERROR" USR_ID="" MSG_ID="STPE003" MSG="コマンドオプション第二引数$2の値が違います" # メッセージ
   ap_log
   EXITCODE=100
   exit $EXITCODE
fi

case ${SERVERNAME} in

  ks?kei*)
        SERVER="KEI"
        echo "`date` ${HOST} ${SERVERNAME} ${SERVER} 設定"
	;;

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
   echo "`date` $HOST ${SERVERNAME}の値が違います アプリケーション処理異常終了"
   # ログ出力 #
   PRIORITY="ERROR" USR_ID="" MSG_ID="STPE004" MSG="サーバホスト名が違います" # メッセージ
   ap_log
   EXITCODE=100
   exit $EXITCODE
        ;;
esac


### Raspberry停止 ###
# ログ出力 #
PRIORITY="INFO " USR_ID="" MSG_ID="STPI001" MSG="Raspberry停止処理開始" # メッセージ
ap_log

#Raspberry停止状態
STOPFLG="RBY"
SLP_TIME="0"   # Set sleep time (sec)
SLP_COUNT=1    # Set loop count
STOPMODE="ON"  # 最初にRaspberryが停止されているかを確認する ON/OFF
stat_stop

if [ $EXITCODE = 0 -a $STOPMODE = "ON" ]; then
   echo "`date` $HOST Raspberryは停止されています"
   STOPMODE="OFF"
   # ログ出力 #
   PRIORITY="INFO " USR_ID="" MSG_ID="STPI003" MSG="Raspberryは停止されています" # メッセージ
   ap_log
elif [ $EXITCODE != 0 -a $STOPMODE = "ON" ]; then
   # Raspberry停止 #
   STOPMODE="OFF"
   # ログ出力 #
   PRIORITY="INFO " USR_ID="" MSG_ID="STPI002" MSG="Raspberry停止処理開始" # メッセージ
   ap_log

   case ${SERVER} in
   KNS)
      # 監視SV
      echo "`date` $HOST ${SERVER} InitFinWebLogic.sh fin 開始"
      cd /opt/newops/raspberry/MonitoringServer/script/
      ./InitFinWebLogic.sh fin
      if [ $? -ne 0 ]; then
         echo "`date` $HOST InitFinWebLogic.sh fin 異常終了"
         # ログ出力 #
         PRIORITY="ERROR" USR_ID="" MSG_ID="STPE005" MSG="InitFinWebLogic.sh fin 異常終了" # メッセージ
         ap_log
         EXITCODE=100
         exit $EXITCODE
      fi
      MSG1="InitFinWebLogic.sh fin" # メッセージ

      echo "`date` $HOST ${SERVER} shutdown.sh 開始"
      cd /opt/newops/raspberry/MonitoringSophiaServer/script/
      ./shutdown.sh
      if [ $? -ne 0 ]; then
         echo "`date` $HOST shutdown.sh 異常終了"
         # ログ出力 #
         PRIORITY="ERROR" USR_ID="" MSG_ID="STPE006" MSG="shutdown.sh 異常終了" # メッセージ
         ap_log
         EXITCODE=100
         exit $EXITCODE
      fi
      MSG2="shutdown.sh" # メッセージ
      ;;
   KEI)
      # 計測SV
      echo "`date` $HOST ${SERVER} InitFinWebLogic.sh fin 開始"
      cd /opt/newops/raspberry/MeasurementServer/script/
      ./InitFinWebLogic.sh fin
      if [ $? -ne 0 ]; then
         echo "`date` $HOST InitFinWebLogic.sh fin 異常終了"
         # ログ出力 #
         PRIORITY="ERROR" USR_ID="" MSG_ID="STPE007" MSG="InitFinWebLogic.sh fin 異常終了" # メッセージ
         ap_log
         EXITCODE=100
         exit $EXITCODE
      fi
      MSG1="InitFinWebLogic.sh fin" # メッセージ
      ;;
   HAG)
      if [ "$2" = "g" -o "$2" = "hg" -o "$2" = "all" ]; then
         # 業務SV
         echo "`date` $HOST ${SERVER} InitFinWebLogic.sh fin 開始"
         cd /opt/newops/raspberry/OperationServer/script/
         ./InitFinWebLogic.sh fin
         if [ $? -ne 0 ]; then
            echo "`date` $HOST InitFinWebLogic.sh fin 異常終了"
            # ログ出力 #
            PRIORITY="ERROR" USR_ID="" MSG_ID="STPE008" MSG="InitFinWebLogic.sh fin 異常終了" # メッセージ
            ap_log
            EXITCODE=100
            exit $EXITCODE
         fi
         MSG1="InitFinWebLogic.sh fin" # メッセージ

#業務#5用に削除開始
#         echo "`date` $HOST ${SERVER} shutdown.sh 開始"
#         cd /opt/newops/raspberry/OperationSophiaServer/script/
#         ./shutdown.sh
#         if [ $? -ne 0 ]; then
#            echo "`date` $HOST shutdown.sh 異常終了"
#            # ログ出力 #
#            PRIORITY="ERROR" USR_ID="" MSG_ID="STPE009" MSG="shutdown.sh 異常終了" # メッセージ
#            ap_log
#            EXITCODE=100
#            exit $EXITCODE
#         fi
#         MSG2="shutdown.sh" # メッセージ
#業務#5用に削除終了
      fi

      if [ "$2" = "h" -o "$2" = "hg" -o "$2" = "all" ]; then
         # 配信SV
         echo "`date` $HOST ${SERVER} InitFinWebLogic.sh fin 開始"
         cd /opt/newops/raspberry/PublishingServer/script/
         ./InitFinWebLogic.sh fin
         if [ $? -ne 0 ]; then
            echo "`date` $HOST InitFinWebLogic.sh fin 異常終了"
            # ログ出力 #
            PRIORITY="ERROR" USR_ID="" MSG_ID="STPE010" MSG="InitFinWebLogic.sh fin 異常終了" # メッセージ
            ap_log
            EXITCODE=100
            exit $EXITCODE
         fi
         MSG1="InitFinWebLogic.sh fin" # メッセージ
      fi
      ;;
   TSM | TSB)
      # 通信SV
      echo "`date` $HOST ${SERVER} shutdown.sh 開始"
      cd /opt/newops/raspberry/MediationServer/script/
      ./shutdown.sh
      if [ $? -ne 0 ]; then
         echo "`date` $HOST shutdown.sh 異常終了"
         # ログ出力 #
         PRIORITY="ERROR" USR_ID="" MSG_ID="STPE011" MSG="shutdown.sh 異常終了" # メッセージ
         ap_log
         EXITCODE=100
         exit $EXITCODE
      fi
      MSG2="shutdown.sh" # メッセージ
      ;;
   esac

   #Raspberry停止状態
   STOPFLG="RBY"
   SLP_TIME="15"  # Set sleep time (sec)
   SLP_COUNT=20   # Set loop count
   stat_stop
   if [ $EXITCODE = 0 ]; then
      echo "`date` $HOST Raspberry停止正常終了"
      # ログ出力 #
      PRIORITY="INFO " USR_ID="" MSG_ID="STPI004" MSG="Raspberry停止処理 ${MSG1} ${MSG2} 正常終了" # メッセージ
      ap_log
   else
      echo "`date` $HOST Raspberry停止異常終了"
      # ログ出力 #
      PRIORITY="ERROR" USR_ID="" MSG_ID="STPE013" MSG="Raspberry停止処理 ${MSG1} ${MSG2} 異常終了" # メッセージ
      # ログ出力 #
      ap_log
   fi
fi


### WebLogic停止 ###

if [ "$1" = "down" -a ${SERVER} != "TSM" -a ${SERVER} != "TSB" ]; then
   #WebLogic停止状態
   STOPFLG="WLC"
   SLP_TIME="0"   # Set sleep time (sec)
   SLP_COUNT=1    # Set loop count
   STOPMODE="ON"  # 最初にWebLogicが停止されているかを確認する ON/OFF
   stat_stop
   if [ $EXITCODE = 0 -a $STOPMODE = "ON" ]; then
      echo "`date` $HOST WebLogicは停止されています"
      STOPMODE="OFF"
      # ログ出力 #
      PRIORITY="INFO " USR_ID="" MSG_ID="STPI005" MSG="WebLogicは停止されています" # メッセージ
      ap_log
   elif [ $EXITCODE != 0 -a $STOPMODE = "ON" ]; then
      # WebLogic停止 #
      STOPMODE="OFF"
      # ログ出力 #
      PRIORITY="INFO " USR_ID="" MSG_ID="STPI006" MSG="WebLogic停止処理開始" # メッセージ
      ap_log

      case ${SERVER} in
      KNS)
         # 監視SV
         echo "`date` $HOST ${SERVER} stopWebLogic.sh 開始"
         cd /opt/Oracle/Middleware/user_projects/domains/wl${SERVERNAME}/bin
         ./stopWebLogic.sh
         if [ $? -ne 0 ]; then
            echo "`date` $HOST stopWebLogic.sh 異常終了"
            # ログ出力 #
            PRIORITY="ERROR" USR_ID="" MSG_ID="STPE014" MSG="stopWebLogic.sh 異常終了" # メッセージ
            ap_log
            EXITCODE=100
            exit $EXITCODE
         fi
         ;;
      KEI)
         # 計測SV
         echo "`date` $HOST ${SERVER} stopWebLogic.sh 開始"
         cd /opt/Oracle/Middleware/user_projects/domains/wl${SERVERNAME}/bin
         ./stopWebLogic.sh
         if [ $? -ne 0 ]; then
            echo "`date` $HOST stopWebLogic.sh 異常終了"
            # ログ出力 #
            PRIORITY="ERROR" USR_ID="" MSG_ID="STPE015" MSG="stopWebLogic.sh 異常終了" # メッセージ
            ap_log
            EXITCODE=100
            exit $EXITCODE
         fi
         ;;
      HAG)
         if [ "$2" = "hg" -o "$2" = "all" ]; then
            # 業務SV
            echo "`date` $HOST ${SERVER} stopWebLogic.sh 開始"
            cd /opt/Oracle/Middleware/user_projects/domains/wl${SERVERNAME}/bin
            ./stopWebLogic.sh
            if [ $? -ne 0 ]; then
               echo "`date` $HOST stopWebLogic.sh 異常終了"
               # ログ出力 #
               PRIORITY="ERROR" USR_ID="" MSG_ID="STPE016" MSG="stopWebLogic.sh 異常終了" # メッセージ
               ap_log
               EXITCODE=100
               exit $EXITCODE
            fi
         fi
         ;;
      esac

      #WebLogic停止状態
      STOPFLG="WLC"
      SLP_TIME="15"   # Set sleep time (sec)
      SLP_COUNT=20    # Set loop count
      stat_stop
      if [ $EXITCODE = 0 ]; then
         echo "`date` $HOST WebLogic停止正常終了"
         # ログ出力 #
         PRIORITY="INFO " USR_ID="" MSG_ID="STPI007" MSG="WebLogic停止処理 stopWebLogic.sh 正常終了" # メッセージ
         ap_log
      else
         echo "`date` $HOST WebLogic停止異常終了"
         # ログ出力 #
         PRIORITY="ERROR" USR_ID="" MSG_ID="STPE018" MSG="WebLogic停止処理 stopWebLogic.sh 異常終了" # メッセージ
         # ログ出力 #
         ap_log
      fi
   fi
elif [ "$1" = "up" ]; then
   echo "`date` $HOST WebLogic停止は実施しません"
fi


if [ "$1" = "down" ]; then
   #WebLogic/Raspberry停止状態
   STOPFLG="ALL"
   stat_stop
   if [ $EXITCODE = 0 ]; then
      echo "`date` $HOST WebLogic/Raspberry停止正常終了"
      # ログ出力 #
      PRIORITY="INFO " USR_ID="" MSG_ID="STPI008" MSG="WebLogic/Raspberry停止処理 ${MSG1} ${MSG2} 正常終了" # メッセージ
      ap_log
   else
      echo "`date` $HOST WebLogic/Raspberry停止異常終了"
      # ログ出力 #
      PRIORITY="ERROR" USR_ID="" MSG_ID="STPE019" MSG="WebLogic/Raspberry停止処理 ${MSG1} ${MSG2} 異常終了" # メッセージ
      ap_log
      exit $EXITCODE
   fi 
elif [ "$1" = "up" ]; then
   #Raspberry停止状態
   STOPFLG="RBY"
   stat_stop
   if [ $EXITCODE = 0 ]; then
      echo "`date` $HOST Raspberry停止正常終了"
      # ログ出力 #
      PRIORITY="INFO " USR_ID="" MSG_ID="STPI010" MSG="Raspberry停止処理 ${MSG1} ${MSG2} 正常終了" # メッセージ
      ap_log
   else
      echo "`date` $HOST Raspberry停止異常終了"
      # ログ出力 #
      PRIORITY="ERROR" USR_ID="" MSG_ID="STPE020" MSG="Raspberry停止処理 ${MSG1} ${MSG2} 異常終了" # メッセージ
      ap_log
      exit $EXITCODE
   fi
fi

echo "`date` $HOST WebLogic/Raspberry停止処理正常終了"
# ログ出力 #
PRIORITY="INFO " USR_ID="" MSG_ID="STPI011" MSG="WebLogic/Raspberry停止処理正常終了" # メッセージ
ap_log
exit $EXITCODE
