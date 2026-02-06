export DIR_HOME=/home/build/nops
export ANT_HOME=/usr/local/jenkins/apache-ant-1.9.7
export JAVA_HOME_1_8=/usr/lib/jvm/jdk1.8.0_121

export PATH=${PATH}:${ANT_HOME}/bin

export DIR_NOPS_PROJECT=repo/nops
export DIR_NOPS=${DIR_HOME}/${DIR_NOPS_PROJECT}/mediation
export BUILD_TARGET=all

export JAVA_HOME=${JAVA_HOME_1_8}
export ANT_OPTS="-Xms1024M -Xmx1024M"

export DIR_COMMON_RMI=${DIR_HOME}/${DIR_NOPS_PROJECT}/common/rmi

ant -buildfile ${DIR_COMMON_RMI}/build.xml ${BUILD_TARGET}

ant -buildfile ${DIR_NOPS}/build_siru.xml ${BUILD_TARGET}
