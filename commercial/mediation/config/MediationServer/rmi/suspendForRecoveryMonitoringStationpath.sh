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

if [ "$HOST_NM" = "ksetsn51" -o "$HOST_NM" = "ksetsn52" -o "$HOST_NM" = "ksetsn53" -o "$HOST_NM" = "ksetsn58" ];then
  echo "[INFO ]|`date +%Y/%m/%d`|`date +%T`|suspendForRecoveryMonitoringStationpath 10.4.22.74"
  ${JAVA_HOME}/jre/bin/java ${VM_MEMARGS} ${VM_PROPERTIES} jp.co.ntt_f.ops.base.services.rmi.client.stationedpath.MonitoringStationedPathSuspendForRecoveryRmiClient -ip 10.4.22.74 -port 1099
  echo "[INFO ]|`date +%Y/%m/%d`|`date +%T`|suspendForRecoveryMonitoringStationpath 10.4.22.67"
  ${JAVA_HOME}/jre/bin/java ${VM_MEMARGS} ${VM_PROPERTIES} jp.co.ntt_f.ops.base.services.rmi.client.stationedpath.MonitoringStationedPathSuspendForRecoveryRmiClient -ip 10.4.22.67 -port 1099
  echo "[INFO ]|`date +%Y/%m/%d`|`date +%T`|suspendForRecoveryMonitoringStationpath 10.4.22.66"
  ${JAVA_HOME}/jre/bin/java ${VM_MEMARGS} ${VM_PROPERTIES} jp.co.ntt_f.ops.base.services.rmi.client.stationedpath.MonitoringStationedPathSuspendForRecoveryRmiClient -ip 10.4.22.66 -port 1099
  echo "[INFO ]|`date +%Y/%m/%d`|`date +%T`|suspendForRecoveryMonitoringStationpath 10.4.22.65"
  ${JAVA_HOME}/jre/bin/java ${VM_MEMARGS} ${VM_PROPERTIES} jp.co.ntt_f.ops.base.services.rmi.client.stationedpath.MonitoringStationedPathSuspendForRecoveryRmiClient -ip 10.4.22.65 -port 1099
fi

if [ "$HOST_NM" = "ksetsn55" -o "$HOST_NM" = "ksetsn56" -o "$HOST_NM" = "ksetsn57" -o "$HOST_NM" = "ksetsn54" ];then
  echo "[INFO ]|`date +%Y/%m/%d`|`date +%T`|suspendForRecoveryMonitoringStationpath 10.4.22.73"
  ${JAVA_HOME}/jre/bin/java ${VM_MEMARGS} ${VM_PROPERTIES} jp.co.ntt_f.ops.base.services.rmi.client.stationedpath.MonitoringStationedPathSuspendForRecoveryRmiClient -ip 10.4.22.73 -port 1099
  echo "[INFO ]|`date +%Y/%m/%d`|`date +%T`|suspendForRecoveryMonitoringStationpath 10.4.22.70"
  ${JAVA_HOME}/jre/bin/java ${VM_MEMARGS} ${VM_PROPERTIES} jp.co.ntt_f.ops.base.services.rmi.client.stationedpath.MonitoringStationedPathSuspendForRecoveryRmiClient -ip 10.4.22.70 -port 1099
  echo "[INFO ]|`date +%Y/%m/%d`|`date +%T`|suspendForRecoveryMonitoringStationpath 10.4.22.69"
  ${JAVA_HOME}/jre/bin/java ${VM_MEMARGS} ${VM_PROPERTIES} jp.co.ntt_f.ops.base.services.rmi.client.stationedpath.MonitoringStationedPathSuspendForRecoveryRmiClient -ip 10.4.22.69 -port 1099
  echo "[INFO ]|`date +%Y/%m/%d`|`date +%T`|suspendForRecoveryMonitoringStationpath 10.4.22.68"
  ${JAVA_HOME}/jre/bin/java ${VM_MEMARGS} ${VM_PROPERTIES} jp.co.ntt_f.ops.base.services.rmi.client.stationedpath.MonitoringStationedPathSuspendForRecoveryRmiClient -ip 10.4.22.68 -port 1099
fi

if [ "$HOST_NM" = "kswtsn51" -o "$HOST_NM" = "kswtsn52" -o "$HOST_NM" = "kswtsn53" -o "$HOST_NM" = "kswtsn58" ];then
  echo "[INFO ]|`date +%Y/%m/%d`|`date +%T`|suspendForRecoveryMonitoringStationpath 10.4.86.74"
  ${JAVA_HOME}/jre/bin/java ${VM_MEMARGS} ${VM_PROPERTIES} jp.co.ntt_f.ops.base.services.rmi.client.stationedpath.MonitoringStationedPathSuspendForRecoveryRmiClient -ip 10.4.86.74 -port 1099
  echo "[INFO ]|`date +%Y/%m/%d`|`date +%T`|suspendForRecoveryMonitoringStationpath 10.4.86.67"
  ${JAVA_HOME}/jre/bin/java ${VM_MEMARGS} ${VM_PROPERTIES} jp.co.ntt_f.ops.base.services.rmi.client.stationedpath.MonitoringStationedPathSuspendForRecoveryRmiClient -ip 10.4.86.67 -port 1099
  echo "[INFO ]|`date +%Y/%m/%d`|`date +%T`|suspendForRecoveryMonitoringStationpath 10.4.86.66"
  ${JAVA_HOME}/jre/bin/java ${VM_MEMARGS} ${VM_PROPERTIES} jp.co.ntt_f.ops.base.services.rmi.client.stationedpath.MonitoringStationedPathSuspendForRecoveryRmiClient -ip 10.4.86.66 -port 1099
  echo "[INFO ]|`date +%Y/%m/%d`|`date +%T`|suspendForRecoveryMonitoringStationpath 10.4.86.65"
  ${JAVA_HOME}/jre/bin/java ${VM_MEMARGS} ${VM_PROPERTIES} jp.co.ntt_f.ops.base.services.rmi.client.stationedpath.MonitoringStationedPathSuspendForRecoveryRmiClient -ip 10.4.86.65 -port 1099
fi

if [ "$HOST_NM" = "kswtsn55" -o "$HOST_NM" = "kswtsn56" -o "$HOST_NM" = "kswtsn57" -o "$HOST_NM" = "kswtsn54" ];then
  echo "[INFO ]|`date +%Y/%m/%d`|`date +%T`|suspendForRecoveryMonitoringStationpath 10.4.86.73"
  ${JAVA_HOME}/jre/bin/java ${VM_MEMARGS} ${VM_PROPERTIES} jp.co.ntt_f.ops.base.services.rmi.client.stationedpath.MonitoringStationedPathSuspendForRecoveryRmiClient -ip 10.4.86.73 -port 1099
  echo "[INFO ]|`date +%Y/%m/%d`|`date +%T`|suspendForRecoveryMonitoringStationpath 10.4.86.70"
  ${JAVA_HOME}/jre/bin/java ${VM_MEMARGS} ${VM_PROPERTIES} jp.co.ntt_f.ops.base.services.rmi.client.stationedpath.MonitoringStationedPathSuspendForRecoveryRmiClient -ip 10.4.86.70 -port 1099
  echo "[INFO ]|`date +%Y/%m/%d`|`date +%T`|suspendForRecoveryMonitoringStationpath 10.4.86.69"
  ${JAVA_HOME}/jre/bin/java ${VM_MEMARGS} ${VM_PROPERTIES} jp.co.ntt_f.ops.base.services.rmi.client.stationedpath.MonitoringStationedPathSuspendForRecoveryRmiClient -ip 10.4.86.69 -port 1099
  echo "[INFO ]|`date +%Y/%m/%d`|`date +%T`|suspendForRecoveryMonitoringStationpath 10.4.86.68"
  ${JAVA_HOME}/jre/bin/java ${VM_MEMARGS} ${VM_PROPERTIES} jp.co.ntt_f.ops.base.services.rmi.client.stationedpath.MonitoringStationedPathSuspendForRecoveryRmiClient -ip 10.4.86.68 -port 1099
fi


