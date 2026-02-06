#
# Launcher script for rmi client
#

export RASPBERRY_HOME=/opt/newops/raspberry
export JAVA_HOME=/usr/java/latest

export RB_HOME=${RASPBERRY_HOME}/base
export RMILIB_HOME=${RASPBERRY_HOME}/MeasurementServer/rmi/lib

export CLASSPATH=${RMILIB_HOME}/log4j.jar
export CLASSPATH=${CLASSPATH}:${RMILIB_HOME}/wlclient.jar
export CLASSPATH=${CLASSPATH}:${RMILIB_HOME}/ops_base_rmi_client.jar
export CLASSPATH=${CLASSPATH}:${RMILIB_HOME}/ops_base_rmi_stub.jar
export CLASSPATH=${CLASSPATH}:${RMILIB_HOME}

export VM_MEMARGS="-Xms128M -Xmx128M"
export EXEC_PARAM="-ip "`host \`hostname\` | cut -d " " -f 4`
export EXEC_PARAM="${EXEC_PARAM} -port 7001"
export EXEC_PARAM="${EXEC_PARAM} -serverSbt 1"
export EXEC_PARAM="${EXEC_PARAM} -eisApplicationPrefix MeasurementOutboundMediation"
export EXEC_PARAM="${EXEC_PARAM} -connectionFactoryPrefix  OutboundMediationServer"

${JAVA_HOME}/jre/bin/java ${VM_MEMARGS} jp.co.ntt_f.ops.base.services.rmi.client.outbound.MeasurementOutBoundRmiClient ${EXEC_PARAM}

