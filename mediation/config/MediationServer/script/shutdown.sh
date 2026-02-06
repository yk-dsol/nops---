#
# Launcher script for rmi client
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

#export SERVERNAME=`hostname`
#export IFCFG=/etc/sysconfig/network-scripts/ifcfg-`hostname`
#IPADDR="-ip "`cat ${IFCFG} | grep IPADDR | cut -b8-`
#export EXEC_PARAM="${IPADDR} -port 1099"

export EXEC_PARAM="-ip "`host \`hostname\` | cut -d " " -f 4`
export EXEC_PARAM="${EXEC_PARAM} -port 1099"

${JAVA_HOME}/jre/bin/java ${VM_MEMARGS} ${VM_PROPERTIES} jp.co.ntt_f.ops.base.services.rmi.client.msgrcpt.MediationShutdownRmiClient ${EXEC_PARAM}

echo "done." ; exit 0 ; break

