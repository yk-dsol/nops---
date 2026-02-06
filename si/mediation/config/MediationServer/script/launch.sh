#
# Launcher script for mediation server
#
# Note : This script requires following environment variables.
#
# ${JAVA_HOME}
# ${RASPBERRY_HOME}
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

export RASPBERRY_HOME=/opt/newops/raspberry
export JAVA_HOME=/usr/lib/jvm/java-1.8.0-openjdk-1.8.0.121-0.b13.el7_3.x86_64

SERVERPS="^\S+java.*raspberry.*MediationServer$"

pgrep -f "${SERVERPS}" >/dev/null ; RC=$?
case $RC in
    0)  echo "launcher error: server process may be already started." ; exit 1 ;;
    *)  : ;;
esac

export RB_HOME=${RASPBERRY_HOME}/base
export RBLIB_HOME=${RB_HOME}/lib
export OPSLIB_HOME=${RASPBERRY_HOME}/MediationServer/lib
export OPSCONFIG_HOME=${RASPBERRY_HOME}/MediationServer/config

export CLASSPATH=${RBLIB_HOME}/parts.jar
export CLASSPATH=${CLASSPATH}:${RBLIB_HOME}/raspberry.jar

export CLASSPATH=${CLASSPATH}:${RBLIB_HOME}/log4j.jar

export CLASSPATH=${CLASSPATH}:${OPSLIB_HOME}/concurrent.jar
export CLASSPATH=${CLASSPATH}:${OPSLIB_HOME}/connector-api.jar
export CLASSPATH=${CLASSPATH}:${OPSLIB_HOME}/ojdbc7_g.jar
export CLASSPATH=${CLASSPATH}:${OPSLIB_HOME}/AdventNetSnmp.jar
export CLASSPATH=${CLASSPATH}:${OPSLIB_HOME}/AdventNetLogging.jar

export CLASSPATH=${CLASSPATH}:${OPSLIB_HOME}/ops_base.jar
export CLASSPATH=${CLASSPATH}:${OPSLIB_HOME}/ops_common.jar
export CLASSPATH=${CLASSPATH}:${OPSLIB_HOME}/ops_message_eis.jar
export CLASSPATH=${CLASSPATH}:${OPSLIB_HOME}/ops_mediation_base.jar
export CLASSPATH=${CLASSPATH}:${OPSLIB_HOME}/ops_mediation_bizcomponent.jar
export CLASSPATH=${CLASSPATH}:${OPSLIB_HOME}/ops_mediation_common.jar
export CLASSPATH=${CLASSPATH}:${OPSLIB_HOME}/ops_snmp_base.jar
export CLASSPATH=${CLASSPATH}:${OPSLIB_HOME}/ops_snmp_bizcomponent.jar
export CLASSPATH=${CLASSPATH}:${OPSLIB_HOME}/ops_snmp_common.jar

export VM_HOTSPOT="-server"

export VM_MEMARGS="-Xms4096M -Xmx4096M"
export VM_MEMARGS="${VM_MEMARGS} -XX:MaxMetaspaceSize=128M"
export VM_MEMARGS="${VM_MEMARGS} -XX:NewSize=512M -XX:MaxNewSize=512M"
#export VM_MEMARGS="${VM_MEMARGS} -XX:SurvivorRatio=8"

export VM_GCTRACE="-Xloggc:/var/aplog/`uname -n`_gc.log"
export VM_GCTRACE="${VM_GCTRACE} -XX:+PrintGCDetails"
export VM_GCTRACE="${VM_GCTRACE} -XX:+PrintGCTimeStamps"
export VM_GCTRACE="${VM_GCTRACE} -XX:+PrintHeapAtGC"

export VM_PROPERTIES=-Draspberry.home=${RASPBERRY_HOME}
export VM_PROPERTIES="${VM_PROPERTIES} -Djava.rmi.server.codebase=file://${OPSLIB_HOME}/"
export VM_PROPERTIES="${VM_PROPERTIES} -Djava.security.policy=${OPSCONFIG_HOME}/java.policy"
export VM_PROPERTIES="${VM_PROPERTIES} -Dsun.rmi.dgc.server.gcInterval=86400000"
export VM_PROPERTIES="${VM_PROPERTIES} -Dsun.rmi.dgc.client.gcInterval=86400000"
#CWIII-0067 SI 追加行
export VM_PROPERTIES="${VM_PROPERTIES} -Dsun.net.maxDatagramSockets=3000"

#export LOGGING_FILTER="/usr/local/tool/cronolog-1.6.2/sbin/cronolog -H /var/aplog/`uname -n`_stdout.log /var/aplog/`uname -n`_stdout_%Y%m%d%H.log"

#export WILY="-Xbootclasspath/p:/opt/wily/connectors/AutoProbeConnector.jar:/opt/wily/Agent.jar -Dcom.wily.introscope.agentProfile=/opt/wily/IntroscopeAgent.profile"

ulimit -c unlimited

#${JAVA_HOME}/jre/bin/java ${WILY} ${VM_HOTSPOT} ${VM_MEMARGS} ${VM_GCTRACE} ${VM_PROPERTIES} jp.co.ntt_f.ops.mediation.base.services.control.MediationServer 2>&1 | ${LOGGING_FILTER} &

${JAVA_HOME}/jre/bin/java ${VM_HOTSPOT} ${VM_MEMARGS} ${VM_GCTRACE} ${VM_PROPERTIES} jp.co.ntt_f.ops.mediation.base.services.control.MediationServer > /var/aplog/`uname -n`_stdout.log &

sleep 2
pgrep -f "${SERVERPS}" >/dev/null ; RC=$?
case $RC in
    0)  echo "done. server process started." ; exit 0 ;;
    1)  echo "faild. server process didn't start." ; exit 1 ;;
    *)  : ;;
esac

