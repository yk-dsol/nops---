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

HOST_NM=`hostname`

if [ "$HOST_NM" = "ksdtsn51" -o "$HOST_NM" = "ksdtsn52" -o "$HOST_NM" = "ksdtsn53" -o "$HOST_NM" = "ksdtsn58" ];then
  echo "[INFO ]|`date +%Y/%m/%d`|`date +%T`|suspendForRecoveryMonitoringStationpath 10.229.10.76"
${JAVA_HOME}/jre/bin/java ${VM_MEMARGS} ${VM_PROPERTIES} jp.co.ntt_f.ops.base.services.rmi.client.stationedpath.MonitoringStationedPathSuspendForRecoveryRmiClient -ip 10.229.10.76 -port 1099
  echo "[INFO ]|`date +%Y/%m/%d`|`date +%T`|suspendForRecoveryMonitoringStationpath 10.229.10.67"
${JAVA_HOME}/jre/bin/java ${VM_MEMARGS} ${VM_PROPERTIES} jp.co.ntt_f.ops.base.services.rmi.client.stationedpath.MonitoringStationedPathSuspendForRecoveryRmiClient -ip 10.229.10.67 -port 1099
  echo "[INFO ]|`date +%Y/%m/%d`|`date +%T`|suspendForRecoveryMonitoringStationpath 10.229.10.66"
${JAVA_HOME}/jre/bin/java ${VM_MEMARGS} ${VM_PROPERTIES} jp.co.ntt_f.ops.base.services.rmi.client.stationedpath.MonitoringStationedPathSuspendForRecoveryRmiClient -ip 10.229.10.66 -port 1099
  echo "[INFO ]|`date +%Y/%m/%d`|`date +%T`|suspendForRecoveryMonitoringStationpath 10.229.10.65"
${JAVA_HOME}/jre/bin/java ${VM_MEMARGS} ${VM_PROPERTIES} jp.co.ntt_f.ops.base.services.rmi.client.stationedpath.MonitoringStationedPathSuspendForRecoveryRmiClient -ip 10.229.10.65 -port 1099
fi

if [ "$HOST_NM" = "ksdtsn55" -o "$HOST_NM" = "ksdtsn56" -o "$HOST_NM" = "ksdtsn57" -o "$HOST_NM" = "ksdtsn54" ];then
  echo "[INFO ]|`date +%Y/%m/%d`|`date +%T`|suspendForRecoveryMonitoringStationpath 10.229.10.75"
${JAVA_HOME}/jre/bin/java ${VM_MEMARGS} ${VM_PROPERTIES} jp.co.ntt_f.ops.base.services.rmi.client.stationedpath.MonitoringStationedPathSuspendForRecoveryRmiClient -ip 10.229.10.75 -port 1099
  echo "[INFO ]|`date +%Y/%m/%d`|`date +%T`|suspendForRecoveryMonitoringStationpath 10.229.10.70"
${JAVA_HOME}/jre/bin/java ${VM_MEMARGS} ${VM_PROPERTIES} jp.co.ntt_f.ops.base.services.rmi.client.stationedpath.MonitoringStationedPathSuspendForRecoveryRmiClient -ip 10.229.10.70 -port 1099
  echo "[INFO ]|`date +%Y/%m/%d`|`date +%T`|suspendForRecoveryMonitoringStationpath 10.229.10.69"
${JAVA_HOME}/jre/bin/java ${VM_MEMARGS} ${VM_PROPERTIES} jp.co.ntt_f.ops.base.services.rmi.client.stationedpath.MonitoringStationedPathSuspendForRecoveryRmiClient -ip 10.229.10.69 -port 1099
  echo "[INFO ]|`date +%Y/%m/%d`|`date +%T`|suspendForRecoveryMonitoringStationpath 10.229.10.68"
${JAVA_HOME}/jre/bin/java ${VM_MEMARGS} ${VM_PROPERTIES} jp.co.ntt_f.ops.base.services.rmi.client.stationedpath.MonitoringStationedPathSuspendForRecoveryRmiClient -ip 10.229.10.68 -port 1099
fi

if [ "$HOST_NM" = "ksdtsn61" -o "$HOST_NM" = "ksdtsn64" ];then
  echo "[INFO ]|`date +%Y/%m/%d`|`date +%T`|suspendForRecoveryMonitoringStationpath 10.229.10.78"
${JAVA_HOME}/jre/bin/java ${VM_MEMARGS} ${VM_PROPERTIES} jp.co.ntt_f.ops.base.services.rmi.client.stationedpath.MonitoringStationedPathSuspendForRecoveryRmiClient -ip 10.229.10.78 -port 1099
  echo "[INFO ]|`date +%Y/%m/%d`|`date +%T`|suspendForRecoveryMonitoringStationpath 10.229.10.71"
${JAVA_HOME}/jre/bin/java ${VM_MEMARGS} ${VM_PROPERTIES} jp.co.ntt_f.ops.base.services.rmi.client.stationedpath.MonitoringStationedPathSuspendForRecoveryRmiClient -ip 10.229.10.71 -port 1099
fi

if [ "$HOST_NM" = "ksdtsn62" -o "$HOST_NM" = "ksdtsn63" ];then
  echo "[INFO ]|`date +%Y/%m/%d`|`date +%T`|suspendForRecoveryMonitoringStationpath 10.229.10.77"
${JAVA_HOME}/jre/bin/java ${VM_MEMARGS} ${VM_PROPERTIES} jp.co.ntt_f.ops.base.services.rmi.client.stationedpath.MonitoringStationedPathSuspendForRecoveryRmiClient -ip 10.229.10.77 -port 1099
  echo "[INFO ]|`date +%Y/%m/%d`|`date +%T`|suspendForRecoveryMonitoringStationpath 10.229.10.72"
${JAVA_HOME}/jre/bin/java ${VM_MEMARGS} ${VM_PROPERTIES} jp.co.ntt_f.ops.base.services.rmi.client.stationedpath.MonitoringStationedPathSuspendForRecoveryRmiClient -ip 10.229.10.72 -port 1099
fi



