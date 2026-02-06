#!/bin/sh
#
# Raspberryのビジネス層の開始終了を行うためのEJBクライアントを起動する
# シェルスクリプトです。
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
export JAVA_HOME=/usr/java/latest
export WL_HOME=/opt/Oracle/Middleware/wlserver

# 環境変数"RASPBERRY_HOME"は必ず設定してください。
if [ "x$RASPBERRY_HOME" = "x" ]; then
    echo The RASPBERRY_HOME environment variable is not defined correctly
    exit 1
fi

# 環境変数"JAVA_HOME"は必ず設定してください。
if [ "x$JAVA_HOME" = "x" ]; then
    echo The JAVA_HOME environment variable is not defined correctly
    exit 1
fi

# --------------------------------------------------------------------------
# EJBクライアントに指定するオプションを設定します。
# --------------------------------------------------------------------------

# JNDIのInitialContextFactoryのオブジェクトを指定します。
FACTORY="weblogic.jndi.WLInitialContextFactory"

# JNDIのプロバイダのURLを指定します。
SERVERNAME=`hostname`
HOSTIP=`nslookup ${SERVERNAME} | grep Address: | tail -n 1 | awk '{print $2}'`
URL="t3://"${HOSTIP}":7001"

# 認証に必要なユーザ名を指定します。
USER=weblogic

# 認証に必要なパスワードを指定します。
PASSWD=weblogic999

# EJBの remote home の参照名を指定します。
EJB_REF="ejb/MeasurementServerInitFinEJB"

# アプリケーション名を指定します。
APP_NAME=MeasurementServer

# --------------------------------------------------------------------------
# インストールされている環境に合わせて設定してください。
# --------------------------------------------------------------------------

# Weblogicのクライアントとして動作させるためのjarファイルを置いてある
# ディレクトリを指定します。
CLIENT=${WL_HOME}/server/lib

CLIENT_LIBS="/opt/Oracle/Middleware/oracle_common/modules/javax.jms.javax.jms-api.jar:${CLIENT}/weblogic.jar"
RB_HOME=${RASPBERRY_HOME}/base
RB_LIB="${RB_HOME}/lib"
RB_LIBS="${RB_LIB}/raspberry.jar"
RB_LIBS="${RB_LIBS}:${RB_LIB}/parts.jar"
RB_LIBS="${RB_LIBS}:${RB_HOME}/lib/log4j.jar"

CLASSPATH="${CLIENT_LIBS}:${RB_LIBS}"

JAVA="${JAVA_HOME}/bin/java"

# --------------------------------------------------------------------------

export CLASSPATH

INITFINC="jp.co.nttcom.raspberry.services.control.InitFinClient"

if [ x$1 = "x" ]
then
    echo "InitFinWebLogic.sh: specify 'init' to initialize, 'fin' to terminate"
elif [ $1 = "init" ]
then
    echo "initializing Raspberry Business tier ..."
    ${JAVA} -Draspberry.home=${RASPBERRY_HOME} ${INITFINC} -factory ${FACTORY} -url ${URL} -username ${USER} -password ${PASSWD} -ejbref ${EJB_REF} -appname ${APP_NAME} $1
    echo "done"

elif [ $1 = "fin" ]
then
    echo "terminating Raspberry Business tier ..."
    ${JAVA} -Draspberry.home=${RASPBERRY_HOME} ${INITFINC} -factory ${FACTORY} -url ${URL} -username ${USER} -password ${PASSWD} -ejbref ${EJB_REF} -appname ${APP_NAME} $1
    echo "done"
fi

