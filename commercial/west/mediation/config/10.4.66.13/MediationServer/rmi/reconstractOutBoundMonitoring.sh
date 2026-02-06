#
# Launcher script for rmi client
#

export RASPBERRY_HOME=/opt/newops/raspberry
export JAVA_HOME=/usr/java/j2sdk1.4.2_07

export RB_HOME=${RASPBERRY_HOME}/base
export RMILIB_HOME=${RASPBERRY_HOME}/MediationServer/rmi/lib

export CLASSPATH=${RMILIB_HOME}/log4j-1.2.8.jar
export CLASSPATH=${CLASSPATH}:${RMILIB_HOME}/wlclient.jar
export CLASSPATH=${CLASSPATH}:${RMILIB_HOME}/ops_base_rmi_client.jar
export CLASSPATH=${CLASSPATH}:${RMILIB_HOME}/ops_base_rmi_stub.jar
export CLASSPATH=${CLASSPATH}:${RMILIB_HOME}

export VM_MEMARGS="-Xms128M -Xmx128M -XX:MaxPermSize=128M"
export VM_PROPERTIES="-Djava.rmi.server.codebase=file://${RMILIB_HOME}/"
export VM_PROPERTIES="${VM_PROPERTIES} -Djava.rmi.server.logCalls=true"
export VM_PROPERTIES="${VM_PROPERTIES} -Djava.security.policy=${RMILIB_HOME}/java.policy"
export EXEC_PARAM="-ip 10.4.66.13"
export EXEC_PARAM="${EXEC_PARAM} -port 1099"
export EXEC_PARAM="${EXEC_PARAM} -serverSbt 2"
export EXEC_PARAM="${EXEC_PARAM} -eisApplicationPrefix MediationOutboundMonitoring"
export EXEC_PARAM="${EXEC_PARAM} -connectionFactoryPrefix  OutboundMonitoringServer"

${JAVA_HOME}/jre/bin/java ${VM_MEMARGS} ${VM_PROPERTIES} jp.co.ntt_f.ops.base.services.rmi.client.outbound.MediationOutBoundRmiClient ${EXEC_PARAM}

