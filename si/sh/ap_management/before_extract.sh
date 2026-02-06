#!/bin/bash
# 概要： extract.shの引数をこのシェルの引数とホスト名から判定して作り、extract.shを実行する
# 前提： ルートユーザであること
#        統合OPS検証環境用
#        /tmpにAP資材を置くこと
# 書式： before_extract.sh server_syubetu [ver_number]
# 引数： server_syubetu
#            サーバ種別を表す文字列。
#            kns: 監視, tsnm: 通信M系, tsnb: 通信B系, kei: 計測, pub: 配信, ope: 業務
#      ver_number
#            extract.shの引数の一番後ろの番号（バージョン番号）。デフォルトは01
# 作成： 2017/07/21 新規 飯島

# ユーザチェック
if [ `whoami` != 'root' ] ; then
    echo 'rootユーザで実行してください'
    exit
fi

server_name=null
# 引数チェック+各サーバ毎の値を設定する
case $1 in
    kns)
        syubetu_num=01
        server_name=MonitoringServer
        ;;
    tsnm)
        syubetu_num=02
        server_name=MediationServer_MS
        ;;
    tsnb)
        syubetu_num=03
        server_name=MediationServer_SIRU
        ;;
    kei)
        syubetu_num=04
        server_name=MeasurementServer
        ;;
    pub)
        syubetu_num=05
        server_name=PublishingServer
        ;;
    ope)
        syubetu_num=06
        server_name=OperationServer
        ;;
    *)
        echo '引数エラー。引数は次のいずれかを指定してください。kns: 監視, tsnm: 通信M系, tsnb: 通信B系, kei: 計測, pub: 配信, ope: 業務'
        exit
        ;;
esac

# 資材チェック
file=nops_${server_name}.tar.gz
if [ ! -f /tmp/$file ] ; then
    echo '資材が/tmpにありません。'
    exit
fi

ver_number=01
if [ $2 ] ; then
    ver_number=$2
fi


# 性能評価環境か障害評価環境かを判定する
host_number=`hostname | cut -c 7-`
case ${host_number} in
    5*) kankyou_num=01 ;;
    6*) kankyou_num=02 ;;
    *)
        echo 'ホスト名のサーバ号機がエラー。50番台か60番台でなければならない。'
        exit
        ;;
esac

# /tmpにある資材をraspberryに展開する
date=`date +'%Y%m%d'`

arg=${date}_${kankyou_num}_${syubetu_num}_${ver_number}

cd /opt/newops/raspberry/newlm
mkdir $arg
chmod 700 $arg
cd $arg

cp -p /tmp/$file ./
chown root:sys $file
chmod 700 $file

cd /opt/newops/raspberry
./extract_su.sh $arg

