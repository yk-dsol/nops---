export DIR_HOME=/home/build/nops
export ANT_HOME=/usr/local/jenkins/apache-ant-1.9.7
export JAVA_HOME_1_8=/usr/lib/jvm/jdk1.8.0_121


export PATH=${PATH}:${ANT_HOME}/bin

export DIR_NOPS_PROJECT=repo/nops
export DIR_SOPHIA_PROJECT=repo/sophia
export DIR_BASE_SOPHIA=${DIR_HOME}/${DIR_NOPS_PROJECT}/common/base1.3
export DIR_NOPS=${DIR_HOME}/${DIR_NOPS_PROJECT}/monitoring
export DIR_SOPHIA=${DIR_HOME}/${DIR_SOPHIA_PROJECT}/monitoring
export BUILD_TARGET=all

export JAVA_HOME=${JAVA_HOME_1_8}

ant -buildfile ${DIR_BASE_SOPHIA}/build.xml

ant -buildfile ${DIR_SOPHIA}/build.xml ${BUILD_TARGET}


export ANT_OPTS="-Xms1024M -Xmx1024M"

export DIR_COMMON_RMI=${DIR_HOME}/${DIR_NOPS_PROJECT}/common/rmi

ant -buildfile ${DIR_COMMON_RMI}/build.xml ${BUILD_TARGET}

ant -buildfile ${DIR_NOPS}/build.xml ${BUILD_TARGET}
