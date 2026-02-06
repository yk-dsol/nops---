export DIR_HOME=/home/build/nops
export ANT_HOME=/usr/local/jenkins/apache-ant-1.9.7
export JAVA_HOME_1_8=/usr/lib/jvm/jdk1.8.0_121

export WL_SERVER=/opt/Oracle/Middleware/wls12.2.1.2.0/wlserver/server

export PATH=${PATH}:${ANT_HOME}/bin

export DIR_NOPS_PROJECT=repo/nops
export DIR_SOPHIA_PROJECT=repo/sophia
export DIR_BASE_SOPHIA=${DIR_HOME}/${DIR_NOPS_PROJECT}/common/base1.3
export DIR_NOPS=${DIR_HOME}/${DIR_NOPS_PROJECT}/operation
export DIR_NOPS_LIB=${DIR_HOME}/${DIR_NOPS_PROJECT}/lib
export DIR_SOPHIA=${DIR_HOME}/${DIR_SOPHIA_PROJECT}/operation
export BUILD_TARGET=all

export JAVA_HOME=${JAVA_HOME_1_8}

ant -buildfile ${DIR_BASE_SOPHIA}/build.xml

ant -buildfile ${DIR_SOPHIA}/build.xml ${BUILD_TARGET}

. ${WL_SERVER}/bin/setWLSEnv.sh

export ANT_HOME=/opt/Oracle/Middleware/wls12.2.1.2.0/oracle_common/modules/org.apache.ant_1.9.2
export CLASSPATH=${DIR_NOPS_LIB}/raspberry.jar:${CLASSPATH}
export CLASSPATH=${DIR_NOPS_LIB}/parts.jar:${CLASSPATH}
export CLASSPATH=${DIR_HOME}/work/classes:${CLASSPATH}
export CLASSPATH=${WL_SERVER}/lib/webservices.jar:${CLASSPATH}
export ANT_OPTS="-Xms1024M -Xmx1024M"

export DIR_COMMON_RMI=${DIR_HOME}/${DIR_NOPS_PROJECT}/common/rmi

${ANT_HOME}/bin/ant -buildfile ${DIR_COMMON_RMI}/build.xml ${BUILD_TARGET}

${ANT_HOME}/bin/ant -buildfile ${DIR_NOPS}/build.xml ${BUILD_TARGET}

