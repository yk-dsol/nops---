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

HOST_NM=`hostname`

if [ "$HOST_NM" = "ksetsn01" -o "$HOST_NM" = "ksetsn02" -o "$HOST_NM" = "ksetsn03" -o "$HOST_NM" = "ksetsn12" ];then
  echo "[INFO ]|`date +%Y/%m/%d`|`date +%T`|suspendForRecoveryMonitoringStationpath 10.4.2.12"
  ${JAVA_HOME}/jre/bin/java ${VM_MEMARGS} ${VM_PROPERTIES} jp.co.ntt_f.ops.base.services.rmi.client.stationedpath.MonitoringStationedPathSuspendForRecoveryRmiClient -ip 10.4.2.12 -port 1099
  echo "[INFO ]|`date +%Y/%m/%d`|`date +%T`|suspendForRecoveryMonitoringStationpath 10.4.2.3"
  ${JAVA_HOME}/jre/bin/java ${VM_MEMARGS} ${VM_PROPERTIES} jp.co.ntt_f.ops.base.services.rmi.client.stationedpath.MonitoringStationedPathSuspendForRecoveryRmiClient -ip 10.4.2.3 -port 1099
  echo "[INFO ]|`date +%Y/%m/%d`|`date +%T`|suspendForRecoveryMonitoringStationpath 10.4.2.2"
  ${JAVA_HOME}/jre/bin/java ${VM_MEMARGS} ${VM_PROPERTIES} jp.co.ntt_f.ops.base.services.rmi.client.stationedpath.MonitoringStationedPathSuspendForRecoveryRmiClient -ip 10.4.2.2 -port 1099
  echo "[INFO ]|`date +%Y/%m/%d`|`date +%T`|suspendForRecoveryMonitoringStationpath 10.4.2.1"
  ${JAVA_HOME}/jre/bin/java ${VM_MEMARGS} ${VM_PROPERTIES} jp.co.ntt_f.ops.base.services.rmi.client.stationedpath.MonitoringStationedPathSuspendForRecoveryRmiClient -ip 10.4.2.1 -port 1099
fi

if [ "$HOST_NM" = "ksetsn05" -o "$HOST_NM" = "ksetsn06" -o "$HOST_NM" = "ksetsn07" -o "$HOST_NM" = "ksetsn04" ];then
  echo "[INFO ]|`date +%Y/%m/%d`|`date +%T`|suspendForRecoveryMonitoringStationpath 10.4.2.4"
  ${JAVA_HOME}/jre/bin/java ${VM_MEMARGS} ${VM_PROPERTIES} jp.co.ntt_f.ops.base.services.rmi.client.stationedpath.MonitoringStationedPathSuspendForRecoveryRmiClient -ip 10.4.2.4 -port 1099
  echo "[INFO ]|`date +%Y/%m/%d`|`date +%T`|suspendForRecoveryMonitoringStationpath 10.4.2.7"
  ${JAVA_HOME}/jre/bin/java ${VM_MEMARGS} ${VM_PROPERTIES} jp.co.ntt_f.ops.base.services.rmi.client.stationedpath.MonitoringStationedPathSuspendForRecoveryRmiClient -ip 10.4.2.7 -port 1099
  echo "[INFO ]|`date +%Y/%m/%d`|`date +%T`|suspendForRecoveryMonitoringStationpath 10.4.2.6"
  ${JAVA_HOME}/jre/bin/java ${VM_MEMARGS} ${VM_PROPERTIES} jp.co.ntt_f.ops.base.services.rmi.client.stationedpath.MonitoringStationedPathSuspendForRecoveryRmiClient -ip 10.4.2.6 -port 1099
  echo "[INFO ]|`date +%Y/%m/%d`|`date +%T`|suspendForRecoveryMonitoringStationpath 10.4.2.5"
  ${JAVA_HOME}/jre/bin/java ${VM_MEMARGS} ${VM_PROPERTIES} jp.co.ntt_f.ops.base.services.rmi.client.stationedpath.MonitoringStationedPathSuspendForRecoveryRmiClient -ip 10.4.2.5 -port 1099
fi

if [ "$HOST_NM" = "ksetsn09" -o "$HOST_NM" = "ksetsn10" -o "$HOST_NM" = "ksetsn11" -o "$HOST_NM" = "ksetsn08" ];then
  echo "[INFO ]|`date +%Y/%m/%d`|`date +%T`|suspendForRecoveryMonitoringStationpath 10.4.2.8"
  ${JAVA_HOME}/jre/bin/java ${VM_MEMARGS} ${VM_PROPERTIES} jp.co.ntt_f.ops.base.services.rmi.client.stationedpath.MonitoringStationedPathSuspendForRecoveryRmiClient -ip 10.4.2.8 -port 1099
  echo "[INFO ]|`date +%Y/%m/%d`|`date +%T`|suspendForRecoveryMonitoringStationpath 10.4.2.11"
  ${JAVA_HOME}/jre/bin/java ${VM_MEMARGS} ${VM_PROPERTIES} jp.co.ntt_f.ops.base.services.rmi.client.stationedpath.MonitoringStationedPathSuspendForRecoveryRmiClient -ip 10.4.2.11 -port 1099
  echo "[INFO ]|`date +%Y/%m/%d`|`date +%T`|suspendForRecoveryMonitoringStationpath 10.4.2.10"
  ${JAVA_HOME}/jre/bin/java ${VM_MEMARGS} ${VM_PROPERTIES} jp.co.ntt_f.ops.base.services.rmi.client.stationedpath.MonitoringStationedPathSuspendForRecoveryRmiClient -ip 10.4.2.10 -port 1099
  echo "[INFO ]|`date +%Y/%m/%d`|`date +%T`|suspendForRecoveryMonitoringStationpath 10.4.2.9"
  ${JAVA_HOME}/jre/bin/java ${VM_MEMARGS} ${VM_PROPERTIES} jp.co.ntt_f.ops.base.services.rmi.client.stationedpath.MonitoringStationedPathSuspendForRecoveryRmiClient -ip 10.4.2.9 -port 1099
fi

if [ "$HOST_NM" = "kswtsn01" -o "$HOST_NM" = "kswtsn02" -o "$HOST_NM" = "kswtsn03" -o "$HOST_NM" = "kswtsn12" ];then
  echo "[INFO ]|`date +%Y/%m/%d`|`date +%T`|suspendForRecoveryMonitoringStationpath 10.4.66.12"
  ${JAVA_HOME}/jre/bin/java ${VM_MEMARGS} ${VM_PROPERTIES} jp.co.ntt_f.ops.base.services.rmi.client.stationedpath.MonitoringStationedPathSuspendForRecoveryRmiClient -ip 10.4.66.12 -port 1099
  echo "[INFO ]|`date +%Y/%m/%d`|`date +%T`|suspendForRecoveryMonitoringStationpath 10.4.66.3"
  ${JAVA_HOME}/jre/bin/java ${VM_MEMARGS} ${VM_PROPERTIES} jp.co.ntt_f.ops.base.services.rmi.client.stationedpath.MonitoringStationedPathSuspendForRecoveryRmiClient -ip 10.4.66.3 -port 1099
  echo "[INFO ]|`date +%Y/%m/%d`|`date +%T`|suspendForRecoveryMonitoringStationpath 10.4.66.2"
  ${JAVA_HOME}/jre/bin/java ${VM_MEMARGS} ${VM_PROPERTIES} jp.co.ntt_f.ops.base.services.rmi.client.stationedpath.MonitoringStationedPathSuspendForRecoveryRmiClient -ip 10.4.66.2 -port 1099
  echo "[INFO ]|`date +%Y/%m/%d`|`date +%T`|suspendForRecoveryMonitoringStationpath 10.4.66.1"
  ${JAVA_HOME}/jre/bin/java ${VM_MEMARGS} ${VM_PROPERTIES} jp.co.ntt_f.ops.base.services.rmi.client.stationedpath.MonitoringStationedPathSuspendForRecoveryRmiClient -ip 10.4.66.1 -port 1099
fi

if [ "$HOST_NM" = "kswtsn05" -o "$HOST_NM" = "kswtsn06" -o "$HOST_NM" = "kswtsn07" -o "$HOST_NM" = "kswtsn04" ];then
  echo "[INFO ]|`date +%Y/%m/%d`|`date +%T`|suspendForRecoveryMonitoringStationpath 10.4.66.4"
  ${JAVA_HOME}/jre/bin/java ${VM_MEMARGS} ${VM_PROPERTIES} jp.co.ntt_f.ops.base.services.rmi.client.stationedpath.MonitoringStationedPathSuspendForRecoveryRmiClient -ip 10.4.66.4 -port 1099
  echo "[INFO ]|`date +%Y/%m/%d`|`date +%T`|suspendForRecoveryMonitoringStationpath 10.4.66.7"
  ${JAVA_HOME}/jre/bin/java ${VM_MEMARGS} ${VM_PROPERTIES} jp.co.ntt_f.ops.base.services.rmi.client.stationedpath.MonitoringStationedPathSuspendForRecoveryRmiClient -ip 10.4.66.7 -port 1099
  echo "[INFO ]|`date +%Y/%m/%d`|`date +%T`|suspendForRecoveryMonitoringStationpath 10.4.66.6"
  ${JAVA_HOME}/jre/bin/java ${VM_MEMARGS} ${VM_PROPERTIES} jp.co.ntt_f.ops.base.services.rmi.client.stationedpath.MonitoringStationedPathSuspendForRecoveryRmiClient -ip 10.4.66.6 -port 1099
  echo "[INFO ]|`date +%Y/%m/%d`|`date +%T`|suspendForRecoveryMonitoringStationpath 10.4.66.5"
  ${JAVA_HOME}/jre/bin/java ${VM_MEMARGS} ${VM_PROPERTIES} jp.co.ntt_f.ops.base.services.rmi.client.stationedpath.MonitoringStationedPathSuspendForRecoveryRmiClient -ip 10.4.66.5 -port 1099
fi

if [ "$HOST_NM" = "kswtsn09" -o "$HOST_NM" = "kswtsn10" -o "$HOST_NM" = "kswtsn11" -o "$HOST_NM" = "kswtsn08" ];then
  echo "[INFO ]|`date +%Y/%m/%d`|`date +%T`|suspendForRecoveryMonitoringStationpath 10.4.66.8"
  ${JAVA_HOME}/jre/bin/java ${VM_MEMARGS} ${VM_PROPERTIES} jp.co.ntt_f.ops.base.services.rmi.client.stationedpath.MonitoringStationedPathSuspendForRecoveryRmiClient -ip 10.4.66.8 -port 1099
  echo "[INFO ]|`date +%Y/%m/%d`|`date +%T`|suspendForRecoveryMonitoringStationpath 10.4.66.11"
  ${JAVA_HOME}/jre/bin/java ${VM_MEMARGS} ${VM_PROPERTIES} jp.co.ntt_f.ops.base.services.rmi.client.stationedpath.MonitoringStationedPathSuspendForRecoveryRmiClient -ip 10.4.66.11 -port 1099
  echo "[INFO ]|`date +%Y/%m/%d`|`date +%T`|suspendForRecoveryMonitoringStationpath 10.4.66.10"
  ${JAVA_HOME}/jre/bin/java ${VM_MEMARGS} ${VM_PROPERTIES} jp.co.ntt_f.ops.base.services.rmi.client.stationedpath.MonitoringStationedPathSuspendForRecoveryRmiClient -ip 10.4.66.10 -port 1099
  echo "[INFO ]|`date +%Y/%m/%d`|`date +%T`|suspendForRecoveryMonitoringStationpath 10.4.66.9"
  ${JAVA_HOME}/jre/bin/java ${VM_MEMARGS} ${VM_PROPERTIES} jp.co.ntt_f.ops.base.services.rmi.client.stationedpath.MonitoringStationedPathSuspendForRecoveryRmiClient -ip 10.4.66.9 -port 1099
fi




