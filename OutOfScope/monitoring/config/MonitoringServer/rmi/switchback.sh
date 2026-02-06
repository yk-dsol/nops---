#
# Launcher script for rmi client
#

export RASPBERRY_HOME=/opt/newops/raspberry
export JAVA_HOME=/usr/java/latest

export RB_HOME=${RASPBERRY_HOME}/base
export RMILIB_HOME=${RASPBERRY_HOME}/MonitoringServer/rmi/lib

export CLASSPATH=${RMILIB_HOME}/log4j.jar
export CLASSPATH=${CLASSPATH}:${RMILIB_HOME}/wlclient.jar
export CLASSPATH=${CLASSPATH}:${RMILIB_HOME}/ops_base_rmi_client.jar
export CLASSPATH=${CLASSPATH}:${RMILIB_HOME}/ops_base_rmi_stub.jar
export CLASSPATH=${CLASSPATH}:${RMILIB_HOME}

export VM_MEMARGS="-Xms128M -Xmx128M"
export LOCAL_IP=`host \`hostname\` | cut -d " " -f 4`

${JAVA_HOME}/jre/bin/java ${VM_MEMARGS} jp.co.ntt_f.ops.base.services.rmi.client.switchback.MonitoringSwitchbackImitatorRmiClient -ip ${LOCAL_IP} -port 7001 -target $1
