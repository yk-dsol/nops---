#!/bin/sh

#
# Shutdown script for mediation server
#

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

SERVERPS="^\S+java.*raspberry.*MediationServer$"
PASS_SEC=0  ## initilize checking counter.
INTERVAL=2  ## check interval for the process.
TIMEOUT=10  ## after x seconds passed, stop the process with -KILL.


pgrep -f "${SERVERPS}" >/dev/null ; RC=$?
case $RC in
    0)  pkill -f "${SERVERPS}" ;;
    1)  echo "there's no process to stop." ; exit 0 ;;
    *)  echo "failed shutdown script."     ; exit 3 ;;
esac


while [ "${PASS_SEC}" -lt "${TIMEOUT}" ] ;
do
    sleep $INTERVAL
    PASS_SEC=`expr $PASS_SEC + $INTERVAL`
    LIVE_PS1=`pgrep -f "${SERVERPS}" 2>/dev/null` ; RC=$?
    if [ $RC -eq 1 ] ; then
        echo "done." ; exit 0 ; break
    fi
done


pkill -KILL -f "${SERVERPS}"
sleep $INTERVAL
LIVE_PS2=`pgrep -f "${SERVERPS}" 2>/dev/null` ; RC=$?
case $RC in
    1)  echo "done. (force shutdown (`echo ${LIVE_PS1}`))"                             ; exit 0 ;;
    0)  echo "process hasn't stopped. (please check the process (`echo ${LIVE_PS2}`))" ; exit 2 ;;
    *)  echo "failed shutdown script."                                                 ; exit 3 ;;
esac


