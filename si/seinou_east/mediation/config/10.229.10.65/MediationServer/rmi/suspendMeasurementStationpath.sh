#
# Launcher script for rmi client
#

export RASPBERRY_HOME=/opt/newops/raspberry
export JAVA_HOME=/usr/lib/jvm/java-1.8.0-openjdk-1.8.0.121-0.b13.el7_3.x86_64

export RB_HOME=${RASPBERRY_HOME}/base
export RMILIB_HOME=${RASPBERRY_HOME}/MediationServer/rmi/lib

export CLASSPATH=${RMILIB_HOME}/log4j.jar
export CLASSPATH=${CLASSPATH}:${RMILIB_HOME}/wlclient.jar
export CLASSPATH=${CLASSPATH}:${RMILIB_HOME}/ops_base_rmi_client.jar
export CLASSPATH=${CLASSPATH}:${RMILIB_HOME}/ops_base_rmi_stub.jar
export CLASSPATH=${CLASSPATH}:${RMILIB_HOME}

export VM_MEMARGS="-Xms128M -Xmx128M -XX:MaxMetaspaceSize=128M"
export VM_PROPERTIES="-Djava.rmi.server.codebase=file://${RMILIB_HOME}/"
export VM_PROPERTIES="${VM_PROPERTIES} -Djava.rmi.server.logCalls=true"
export VM_PROPERTIES="${VM_PROPERTIES} -Djava.security.policy=${RMILIB_HOME}/java.policy"


${JAVA_HOME}/jre/bin/java ${VM_MEMARGS} ${VM_PROPERTIES} jp.co.ntt_f.ops.base.services.rmi.client.stationedpath.MeasurementStationedPathSuspendRmiClient -ip 10.229.10.65 -port 1099
${JAVA_HOME}/jre/bin/java ${VM_MEMARGS} ${VM_PROPERTIES} jp.co.ntt_f.ops.base.services.rmi.client.stationedpath.MeasurementStationedPathSuspendRmiClient -ip 10.229.10.66 -port 1099
${JAVA_HOME}/jre/bin/java ${VM_MEMARGS} ${VM_PROPERTIES} jp.co.ntt_f.ops.base.services.rmi.client.stationedpath.MeasurementStationedPathSuspendRmiClient -ip 10.229.10.67 -port 1099
${JAVA_HOME}/jre/bin/java ${VM_MEMARGS} ${VM_PROPERTIES} jp.co.ntt_f.ops.base.services.rmi.client.stationedpath.MeasurementStationedPathSuspendRmiClient -ip 10.229.10.68 -port 1099
${JAVA_HOME}/jre/bin/java ${VM_MEMARGS} ${VM_PROPERTIES} jp.co.ntt_f.ops.base.services.rmi.client.stationedpath.MeasurementStationedPathSuspendRmiClient -ip 10.229.10.69 -port 1099
${JAVA_HOME}/jre/bin/java ${VM_MEMARGS} ${VM_PROPERTIES} jp.co.ntt_f.ops.base.services.rmi.client.stationedpath.MeasurementStationedPathSuspendRmiClient -ip 10.229.10.70 -port 1099

