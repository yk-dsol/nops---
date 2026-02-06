#
# Launcher script for mediation server
#
# Note : This script requires following environment variables.
#
# ${JAVA_HOME}
# ${RASPBERRY_HOME}
#
export RASPBERRY_HOME=/opt/newops/raspberry
export JAVA_HOME=/usr/java/j2sdk1.4.2_07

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
export CLASSPATH=${CLASSPATH}:${RBLIB_HOME}/rb_common.jar
export CLASSPATH=${CLASSPATH}:${RBLIB_HOME}/dev/rb_systemconnectionlib.jar

export CLASSPATH=${CLASSPATH}:${RB_HOME}/software/log4j1.2.8/log4j-1.2.8.jar

export CLASSPATH=${CLASSPATH}:${OPSLIB_HOME}/concurrent.jar
export CLASSPATH=${CLASSPATH}:${OPSLIB_HOME}/connector.jar
export CLASSPATH=${CLASSPATH}:${OPSLIB_HOME}/ojdbc14_g.jar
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

export VM_MEMARGS="-Xms2048M -Xmx2048M"
export VM_MEMARGS="${VM_MEMARGS} -XX:PermSize=128M -XX:MaxPermSize=128M"
export VM_MEMARGS="${VM_MEMARGS} -XX:NewSize=512M -XX:MaxNewSize=512M"
export VM_MEMARGS="${VM_MEMARGS} -XX:SurvivorRatio=8"

export VM_GCTRACE="-Xloggc:/var/aplog/`uname -n`_gc.log"
export VM_GCTRACE="${VM_GCTRACE} -XX:+PrintGCDetails"
export VM_GCTRACE="${VM_GCTRACE} -XX:+PrintGCTimeStamps"
export VM_GCTRACE="${VM_GCTRACE} -XX:+PrintHeapAtGC"

export VM_PROPERTIES=-Draspberry.home=${RASPBERRY_HOME}
export VM_PROPERTIES="${VM_PROPERTIES} -Djava.rmi.server.codebase=file://${OPSLIB_HOME}/"
export VM_PROPERTIES="${VM_PROPERTIES} -Djava.security.policy=${OPSCONFIG_HOME}/java.policy"
export VM_PROPERTIES="${VM_PROPERTIES} -Dsun.rmi.dgc.server.gcInterval=86400000"
export VM_PROPERTIES="${VM_PROPERTIES} -Dsun.rmi.dgc.client.gcInterval=86400000"

export LOGGING_FILTER="/usr/local/tool/cronolog-1.6.2/sbin/cronolog -H /var/aplog/`uname -n`_stdout.log /var/aplog/`uname -n`_stdout_%Y%m%d%H.log"

ulimit -c unlimited

${JAVA_HOME}/jre/bin/java ${VM_HOTSPOT} ${VM_MEMARGS} ${VM_GCTRACE} ${VM_PROPERTIES} jp.co.ntt_f.ops.mediation.base.services.control.MediationServer 2>&1 | ${LOGGING_FILTER} &

sleep 2
pgrep -f "${SERVERPS}" >/dev/null ; RC=$?
case $RC in
    0)  echo "done. server process started." ; exit 0 ;;
    1)  echo "faild. server process didn't start." ; exit 1 ;;
    *)  : ;;
esac

