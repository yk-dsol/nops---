#!/bin/sh

## for ksetsn08
## get info of outOfMemory 

HOST_NM=`hostname`
LOG_DATE=`date +%Y%m%d%H%M%S`
LOGAPDIR="/var/aplog/"
LOGDIR=$LOGAPDIR

# get time parameters
get_date(){

DATE_YY=`date +%Y`
DATE_MM=`date +%m`
DATE_DD=`date +%d`
DATE_hh=`date +%H`
DATE_mm=`date +%M`
DATE_ss=`date +%S`
DATE_DATA="$DATE_YY/$DATE_MM/$DATE_DD"  # date
TIME_DATA="$DATE_hh:$DATE_mm:$DATE_ss"  # time
DATE_DATA2="$DATE_YY$DATE_MM$DATE_DD"   # date2
}


# output log
ap_log(){

get_date      # get date info
SYS_TYP="KS"  # system type
FNC_TYP="killbyOV"  # function name

case ${PRIORITY} in
"DEBUG")
   LOG_TYP="DBG"  # log type debug
   echo [${PRIORITY}]'|'${DATE_DATA}'|'${TIME_DATA}'|'${LOG_TYP}'|'${SYS_TYP}'|'${FNC_TYP}'|'${USR_ID}'|'${SERVER}'|'${HOST}'|'${HOST_NM}'|'${MSG_ID}'|'${MSG}  >>  ${LOGDIR}/${HOST_NM}_${FNC_TYP}_${DATE_DATA2}.log
   ;;
"INFO ")
   LOG_TYP="INF"  # log type information
   echo [${PRIORITY}]'|'${DATE_DATA}'|'${TIME_DATA}'|'${LOG_TYP}'|'${SYS_TYP}'|'${FNC_TYP}'|'${USR_ID}'|'${SERVER}'|'${HOST}'|'${HOST_NM}'|'${MSG_ID}'|'${MSG}  >>  ${LOGDIR}/${HOST_NM}_${FNC_TYP}_${DATE_DATA2}.log
   ;;
"WARN ")
   LOG_TYP="WRN"  # log type warning
   echo [${PRIORITY}]'|'${DATE_DATA}'|'${TIME_DATA}'|'${LOG_TYP}'|'${SYS_TYP}'|'${FNC_TYP}'|'${USR_ID}'|'${SERVER}'|'${HOST}'|'${HOST_NM}'|'${MSG_ID}'|'${MSG}  >>  ${LOGDIR}/${HOST_NM}_${FNC_TYP}_${DATE_DATA2}.log
   ;;
"ERROR")
   LOG_TYP="ERR"  # log type error
   echo [${PRIORITY}]'|'${DATE_DATA}'|'${TIME_DATA}'|'${LOG_TYP}'|'${SYS_TYP}'|'${FNC_TYP}'|'${USR_ID}'|'${SERVER}'|'${HOST}'|'${HOST_NM}'|'${MSG_ID}'|'${MSG}  >>  ${LOGDIR}/${HOST_NM}_${FNC_TYP}_${DATE_DATA2}.log
   ;;
"FATAL")
   LOG_TYP="FTL"  # log type fatal error
   echo [${PRIORITY}]'|'${DATE_DATA}'|'${TIME_DATA}'|'${LOG_TYP}'|'${SYS_TYP}'|'${FNC_TYP}'|'${USR_ID}'|'${SERVER}'|'${HOST}'|'${HOST_NM}'|'${MSG_ID}'|'${MSG}  >>  ${LOGDIR}/${HOST_NM}_${FNC_TYP}_${DATE_DATA2}.log
   ;;
esac
}


# start Main---------------------------------------------------
JAVA_PID=`ps -eo pid,args | grep "/usr/lib/jvm/java-1.8.0-openjdk-1.8.0.121-0.b13.el7_3.x86_64/jre/bin/java" | grep -v grep | grep server| awk '{print $1}'`
if [ "${JAVA_PID}" = "" ]; then 
  PRIORITY="ERROR" USR_ID="" MSG_ID="KBOE001" MSG="get java_pid failed." # Message
  ap_log
  exit 1
fi

PRIORITY="INFO " USR_ID="" MSG_ID="KBOI001" MSG="$0 was started. java_pid=${JAVA_PID}" # Message
ap_log

# get pmap-------------------------------------------------------
pmap -d "${JAVA_PID}" > "${LOGAPDIR}${HOST_NM}_pmap_${LOG_DATE}.log"
if [ $? -ne 0 ]; then
  PRIORITY="ERROR" USR_ID="" MSG_ID="KBOE002" MSG="get pmap failed." # Message
  ap_log
  exit 2
else
  PRIORITY="INFO " USR_ID="" MSG_ID="KBOI002" MSG="get pmap." # Message
  ap_log
fi

# get threadDump-------------------------------------------------------
kill -3 "${JAVA_PID}"
if [ $? -ne 0 ]; then
  PRIORITY="ERROR" USR_ID="" MSG_ID="KBOE003" MSG="get threadDump failed." # Message
  ap_log
  exit 3
else
  PRIORITY="INFO " USR_ID="" MSG_ID="KBOI003" MSG="get threadDump." # Message
  ap_log
fi

# get core-------------------------------------------------------
kill -6 "${JAVA_PID}"
if [ $? -ne 0 ]; then
  PRIORITY="ERROR" USR_ID="" MSG_ID="KBOE004" MSG="get core failed." # Message
  ap_log
  exit 5
else
  PRIORITY="INFO " USR_ID="" MSG_ID="KBOI004" MSG="get core." # Message
  ap_log
fi
