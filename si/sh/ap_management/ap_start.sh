#!/bin/sh
# *****************************************************************************
# MaRIAⅢ期
# [機能名] WebLoic/Raspberry起動処理　性能評価環境・障害評価環境
# [コマンド書式] ./ap_start.sh $1
# [SV種別] 監視SV,計測SV,通信SV,配信・業務SV
# [パラメータ説明]
# $1 サーバ種別
#    g:業務SV
#    h:配信SV
#    hg:配信＋業務SV
#    all:全SV
# [履歴]2017/08/07 更新 飯島
#       2018/04/09 更新 飯島
# *****************************************************************************

### 時間取得処理 ###
get_date(){

    DATE_YY=`date +%Y`
    DATE_MM=`date +%m`
    DATE_DD=`date +%d`
    DATE_hh=`date +%H`
    DATE_mm=`date +%M`
    DATE_ss=`date +%S`
    DATE_DATA="$DATE_YY/$DATE_MM/$DATE_DD"  # 日付
    TIME_DATA="$DATE_hh:$DATE_mm:$DATE_ss"  # 時刻
    DATE_DATA2="$DATE_YY$DATE_MM$DATE_DD"   # 日付2
}


### log出力処理 ###
ap_log(){

    LOGAPDIR="/var/aplog/"
    LOGSVDIR="${SHNAME}log"
    LOGDIR=$LOGAPDIR$LOGSVDIR

    if [ ! -d "$LOGDIR" ]; then
        cd $LOGAPDIR
        mkdir $LOGSVDIR
    fi

    get_date      # 日付取得
    SYS_TYP="KS"  # システム区分
    FNC_TYP="WebLogic/Raspberry起動処理"  # 機能名

    case ${PRIORITY} in
    "DEBUG")
        LOG_TYP="DBG"  # ログ種類 デバッグ
        echo [${PRIORITY}]'|'${DATE_DATA}'|'${TIME_DATA}'|'${LOG_TYP}'|'${SYS_TYP}'|'${FNC_TYP}'|'${USR_ID}'|'${SERVER}'|'${HOST}'|'${SERVERNAME}'|'${MSG_ID}'|'${MSG}  >>  ${LOGDIR}/${SERVERNAME}_${DATE_DATA2}.log
        ;;
    "INFO ")
        LOG_TYP="INF"  # ログ種類 情報
        echo [${PRIORITY}]'|'${DATE_DATA}'|'${TIME_DATA}'|'${LOG_TYP}'|'${SYS_TYP}'|'${FNC_TYP}'|'${USR_ID}'|'${SERVER}'|'${HOST}'|'${SERVERNAME}'|'${MSG_ID}'|'${MSG}  >>  ${LOGDIR}/${SERVERNAME}_${DATE_DATA2}.log
        ;;
    "WARN ")
        LOG_TYP="WRN"  # ログ種類 警告
        echo [${PRIORITY}]'|'${DATE_DATA}'|'${TIME_DATA}'|'${LOG_TYP}'|'${SYS_TYP}'|'${FNC_TYP}'|'${USR_ID}'|'${SERVER}'|'${HOST}'|'${SERVERNAME}'|'${MSG_ID}'|'${MSG}  >>  ${LOGDIR}/${SERVERNAME}_${DATE_DATA2}.log
        ;;
    "ERROR")
        LOG_TYP="ERR"  # ログ種類 エラー
        echo [${PRIORITY}]'|'${DATE_DATA}'|'${TIME_DATA}'|'${LOG_TYP}'|'${SYS_TYP}'|'${FNC_TYP}'|'${USR_ID}'|'${SERVER}'|'${HOST}'|'${SERVERNAME}'|'${MSG_ID}'|'${MSG}  >>  ${LOGDIR}/${SERVERNAME}_${DATE_DATA2}.log
        ;;
    "FATAL")
        LOG_TYP="FTL"  # ログ種類 致命的なエラー
        echo [${PRIORITY}]'|'${DATE_DATA}'|'${TIME_DATA}'|'${LOG_TYP}'|'${SYS_TYP}'|'${FNC_TYP}'|'${USR_ID}'|'${SERVER}'|'${HOST}'|'${SERVERNAME}'|'${MSG_ID}'|'${MSG}  >>  ${LOGDIR}/${SERVERNAME}_${DATE_DATA2}.log
        ;;
    esac
}


### WebLogic/Raspberry起動状態確認 ###
stat_start(){
    EXITCODE=0

    case ${SERVER} in
    KNS)
        # 監視SV
        # 監視SV 起動状態のチェック
        stat_kns_start
        ;;
    KEI)
        # 計測SV
        # 計測SV 起動状態のチェック
        stat_kei_start
        ;;
    HAG)
        # 業務SV
        # 配信・業務SV 起動状態のチェック
        stat_hag_start
        ;;
    TSM | TSB)
        # 通信SV
        # 通信SV 起動状態のチェック
        stat_tsn_start
        ;;
    *)
        echo "`date` $HOST ${SERVER}不正 WebLogic起動処理異常終了"
        EXITCODE=100
        exit $EXITCODE
        ;;
    esac
}


###  監視SV 起動状態のチェック  ###
stat_kns_start(){

    # WebLogic/Raspberryの起動状態確認
    if [ ${STARTFLG} = "WLC" -o ${STARTFLG} = "ALL" ]; then
        i=0
        while [ ${i} -ne $SLP_COUNT ]
        do
            if [ ${STARTFLG} = "WLC" ]; then
                stat1=`ps -ef | grep java | grep -v grep | grep -v OV | wc -l | awk {'print ($1 >= 1)'}`
            elif [ ${STARTFLG} = "ALL" ]; then
                stat1=`ps -ef | grep java | grep -v grep | grep -v OV | wc -l | awk {'print ($1 >= 2)'}`
            fi
            if [ ${stat1} != 1 ]; then
                echo "ap start status chk retry ${i}"
                sleep $SLP_TIME
                i=$((i+1))
            elif [ ${stat1} = 1 ]; then
                # ログ出力 #
                PRIORITY="INFO " USR_ID="" MSG_ID="STRI011" MSG="WebLogic or Raspberry java process Active" # メッセージ
                ap_log
                break
            fi
        done
        if [ ${stat1} != 1 ]; then
            if [ $STARTMODE = "ON" ]; then
                echo "`date` $HOST $SERVERNAME WebLogic or Raspberry java process Not Active"
                EXITCODE=100
            else
                echo "`date` $HOST $SERVERNAME WebLogic or Raspberry java process check retry over"
                # ログ出力 #
                PRIORITY="WARN " USR_ID="" MSG_ID="STRW001" MSG="WebLogic or Raspberry java process check retry over" # メッセージ
                ap_log
                EXITCODE=100
            fi
        fi
    fi

    for args in :60000 :51001 :51002 :51003 :1099 :7001
    do
        NETSTAT_PORT=$args
        if [ ${STARTFLG} = "WLC" -o ${STARTFLG} = "ALL" ]; then
            # WebLogicの起動状態確認
            if [ ${NETSTAT_PORT} = :7001 ]; then
                i=0
                while [ ${i} -ne $SLP_COUNT ]
                do
                    stat2=`netstat -an | grep 'LISTEN' | grep ${NETSTAT_PORT} | grep '^tcp' | wc -l`
                    if [ ${stat2} != 1 ]; then
                        echo "ap start status chk retry ${i}"
                        sleep $SLP_TIME
                        i=$((i+1))
                    elif [ ${stat2} = 1 ]; then
                        # ログ出力 #
                        PRIORITY="INFO " USR_ID="" MSG_ID="STRI012" MSG="WebLogic port=${NETSTAT_PORT} Active" # メッセージ
                        ap_log
                        break
                    fi
                done
                if [ ${stat2} != 1 ]; then
                    if [ $STARTMODE = "ON" ]; then
                        echo "`date` $HOST $SERVERNAME WebLogic port=${NETSTAT_PORT} Not Active"
                        EXITCODE=100
                    else
                        echo "`date` $HOST $SERVERNAME WebLogic port=${NETSTAT_PORT} check retry over"
                        # ログ出力 #
                        PRIORITY="WARN " USR_ID="" MSG_ID="STRW002" MSG="WebLogic port=${NETSTAT_PORT} check retry over" # メッセージ
                        ap_log
                        EXITCODE=100
                    fi
                fi
            fi
        fi
        if [ ${STARTFLG} = "RBY" -o ${STARTFLG} = "ALL" ]; then
            # Raspberryの起動状態確認
            if [ ${NETSTAT_PORT} = :60000 -o ${NETSTAT_PORT} = :51001 -o \
                ${NETSTAT_PORT} = :51002 -o ${NETSTAT_PORT} = :51003 -o \
                ${NETSTAT_PORT} = :1099 ]; then
                i=0
                while [ ${i} -ne $SLP_COUNT ]
                do
                    stat2=`netstat -an | grep 'LISTEN' | grep ${NETSTAT_PORT} | grep '^tcp' | wc -l`
                    if [ ${stat2} != 1 ]; then
                        echo "ap start status chk retry ${i}"
                        sleep $SLP_TIME
                        i=$((i+1))
                    elif [ ${stat2} = 1 ]; then
                    # ログ出力 #
                    PRIORITY="INFO " USR_ID="" MSG_ID="STRI013" MSG="Raspberry port=${NETSTAT_PORT} Active" # メッセージ
                    ap_log
                    break
                    fi
                done
                if [ ${stat2} != 1 ]; then
                    if [ $STARTMODE = "ON" ]; then
                        echo "`date` $HOST $SERVERNAME Raspberry port=${NETSTAT_PORT} Not Active"
                        EXITCODE=100
                    else
                        echo "`date` $HOST $SERVERNAME Raspberry port=${NETSTAT_PORT} check retry over"
                        # ログ出力 #
                        PRIORITY="WARN " USR_ID="" MSG_ID="STRW003" MSG="Raspberry port=${NETSTAT_PORT} check retry over" # メッセージ
                        ap_log
                        EXITCODE=100
                    fi
                fi
            fi
        fi
    done
}


###  計測SV 起動状態のチェック  ###
stat_kei_start(){

    # WebLogic/Raspberryの起動状態確認
    if [ ${STARTFLG} = "WLC" -o ${STARTFLG} = "ALL" ]; then
        i=0
        while [ ${i} -ne $SLP_COUNT ]
        do
            stat1=`ps -ef | grep java | grep -v grep | grep -v OV | wc -l | awk {'print ($1 >= 1)'}`
            if [ ${stat1} != 1 ]; then
                echo "ap start status chk retry ${i}"
                sleep $SLP_TIME
                i=$((i+1))
            elif [ ${stat1} = 1 ]; then
                # ログ出力 #
                PRIORITY="INFO " USR_ID="" MSG_ID="STRI014" MSG="WebLogic or Raspberry java process Active" # メッセージ
                ap_log
                break
            fi
        done
        if [ ${stat1} != 1 ]; then
            if [ $STARTMODE = "ON" ]; then
                echo "`date` $HOST $SERVERNAME WebLogic or Raspberry java process Not Active"
                EXITCODE=100
            else
                echo "`date` $HOST $SERVERNAME WebLogic or Raspberry java process check retry over"
                # ログ出力 #
                PRIORITY="WARN " USR_ID="" MSG_ID="STRW004" MSG="WebLogic or Raspberry java process check retry over" # メッセージ
                ap_log
                EXITCODE=100
            fi
        fi
    fi

    for args in :52001 :60000 :7001 :65000
    do
        NETSTAT_PORT=$args
        if [ ${STARTFLG} = "WLC" -o ${STARTFLG} = "ALL" ]; then
            # WebLogicの起動状態確認
            if [ ${NETSTAT_PORT} = :7001 ]; then
                i=0
                while [ ${i} -ne $SLP_COUNT ]
                do
                    stat2=`netstat -an | grep 'LISTEN' | grep ${NETSTAT_PORT} | grep '^tcp' | wc -l`
                    if [ ${stat2} != 1 ]; then
                        echo "ap start status chk retry ${i}"
                        sleep $SLP_TIME
                        i=$((i+1))
                    elif [ ${stat2} = 1 ]; then
                        # ログ出力 #
                        PRIORITY="INFO " USR_ID="" MSG_ID="STRI015" MSG="WebLogic port=${NETSTAT_PORT} Active" # メッセージ
                        ap_log
                        break
                    fi
                done
                if [ ${stat2} != 1 ]; then
                    if [ $STARTMODE = "ON" ]; then
                        echo "`date` $HOST $SERVERNAME WebLogic port=${NETSTAT_PORT} Not Active"
                        EXITCODE=100
                    else
                        echo "`date` $HOST $SERVERNAME WebLogic port=${NETSTAT_PORT} check retry over"
                        # ログ出力 #
                        PRIORITY="WARN " USR_ID="" MSG_ID="STRW005" MSG="WebLogic port=${NETSTAT_PORT} check retry over" # メッセージ
                        ap_log
                        EXITCODE=100
                    fi
                fi
            fi
        fi
        if [ ${STARTFLG} = "RBY" -o ${STARTFLG} = "ALL" ]; then
            # Raspberryの起動状態確認
            if [ ${NETSTAT_PORT} = :52001 -o ${NETSTAT_PORT} = :60000 -o \
                 ${NETSTAT_PORT} = :65000 ]; then
                i=0
                while [ ${i} -ne $SLP_COUNT ]
                do
                    stat2=`netstat -an | grep 'LISTEN' | grep ${NETSTAT_PORT} | grep '^tcp' | wc -l`
                    if [ ${stat2} != 1 ]; then
                        echo "ap start status chk retry ${i}"
                        sleep $SLP_TIME
                        i=$((i+1))
                    elif [ ${stat2} = 1 ]; then
                        # ログ出力 #
                        PRIORITY="INFO " USR_ID="" MSG_ID="STRI016" MSG="Raspberry port=${NETSTAT_PORT} Active" # メッセージ
                        ap_log
                        break
                    fi
                done
                if [ ${stat2} != 1 ]; then
                    if [ $STARTMODE = "ON" ]; then
                        echo "`date` $HOST $SERVERNAME Raspberry port=${NETSTAT_PORT} Not Active"
                        EXITCODE=100
                    else
                        echo "`date` $HOST $SERVERNAME Raspberry port=${NETSTAT_PORT} check retry over"
                        # ログ出力 #
                        PRIORITY="WARN " USR_ID="" MSG_ID="STRW006" MSG="Raspberry port=${NETSTAT_PORT} check retry over" # メッセージ
                        ap_log
                        EXITCODE=100
                    fi
                fi
            fi
        fi
    done
}


###  配信・業務SV 起動状態のチェック  ###
stat_hag_start(){

    # WebLogic/Raspberryの起動状態確認
    if [ ${STARTFLG} = "WLC" -o ${STARTFLG} = "ALL" ]; then
        i=0
        while [ ${i} -ne $SLP_COUNT ]
        do
            if [ ${STARTFLG} = "WLC" ]; then
                stat1=`ps -ef | grep java | grep -v grep | grep -v OV | wc -l | awk {'print ($1 >= 1)'}`
            elif [ ${STARTFLG} = "ALL" ]; then
                stat1=`ps -ef | grep java | grep -v grep | grep -v OV | wc -l | awk {'print ($1 >= 2)'}`
            fi
            if [ ${stat1} != 1 ]; then
                echo "ap start status chk retry ${i}"
                sleep $SLP_TIME
                i=$((i+1))
            elif [ ${stat1} = 1 ]; then
                # ログ出力 #
                PRIORITY="INFO " USR_ID="" MSG_ID="STRI017" MSG="WebLogic or Raspberry java process Active" # メッセージ
                ap_log
                break
            fi
        done
        if [ ${stat1} != 1 ]; then
            if [ $STARTMODE = "ON" ]; then
                echo "`date` $HOST $SERVERNAME WebLogic or Raspberry java process Not Active"
                EXITCODE=100
            else
                echo "`date` $HOST $SERVERNAME WebLogic or Raspberry java process check retry over"
                # ログ出力 #
                PRIORITY="WARN " USR_ID="" MSG_ID="STRW007" MSG="WebLogic or Raspberry java process check retry over" # メッセージ
                ap_log
                EXITCODE=100
            fi
        fi
    fi

    for args in :53001 :53002 :54001 :54002 :65000 :65001 :60000 :60001 :1099 :7001 :51002
    do
        NETSTAT_PORT=$args
        if [ ${STARTFLG} = "WLC" -o ${STARTFLG} = "ALL" ]; then
            # WebLogicの起動状態確認
            if [ ${NETSTAT_PORT} = :7001 ]; then
                i=0
                while [ ${i} -ne $SLP_COUNT ]
                do
                    stat2=`netstat -an | grep 'LISTEN' | grep ${NETSTAT_PORT} | grep '^tcp' | wc -l`
                    if [ ${stat2} != 1 ]; then
                        echo "ap start status chk retry ${i}"
                        sleep $SLP_TIME
                        i=$((i+1))
                    elif [ ${stat2} = 1 ]; then
                        # ログ出力 #
                        PRIORITY="INFO " USR_ID="" MSG_ID="STRI018" MSG="WebLogic port=${NETSTAT_PORT} Active" # メッセージ
                        ap_log
                        break
                    fi
                done
                if [ ${stat2} != 1 ]; then
                    if [ $STARTMODE = "ON" ]; then
                        echo "`date` $HOST $SERVERNAME WebLogic port=${NETSTAT_PORT} Not Active"
                        EXITCODE=100
                    else
                        echo "`date` $HOST $SERVERNAME WebLogic port=${NETSTAT_PORT} check retry over"
                        # ログ出力 #
                        PRIORITY="WARN " USR_ID="" MSG_ID="STRW008" MSG="WebLogic port=${NETSTAT_PORT} check retry over" # メッセージ
                        ap_log
                        EXITCODE=100
                    fi
                fi
            fi
        fi
        if [ ${STARTFLG} = "RBY" -o ${STARTFLG} = "ALL" ]; then
            # Raspberryの起動状態確認
            if [ $PARM1 = "h" -o $PARM1 = "hg" -o $PARM1 = "all" ]; then
                if [ ${NETSTAT_PORT} = :51002 ]; then
                    i=0
                    while [ ${i} -ne $SLP_COUNT ]
                    do
                        stat2=`netstat -an | grep 'ESTABLISHED' | grep ${NETSTAT_PORT} | grep '^tcp' | wc -l | awk {'print ($1 >= 1)'}`
                        if [ ${stat2} != 1 ]; then
                            echo "ap start status chk retry ${i}"
                            sleep $SLP_TIME
                            i=$((i+1))
                        elif [ ${stat2} = 1 ]; then
                            # ログ出力 #
                            PRIORITY="INFO " USR_ID="" MSG_ID="STRI019" MSG="Raspberry port=${NETSTAT_PORT} Active" # メッセージ
                            ap_log
                            break
                        fi
                    done
                    if [ ${stat2} != 1 ]; then
                        if [ $STARTMODE = "ON" ]; then
                            echo "`date` $HOST $SERVERNAME Raspberry port=${NETSTAT_PORT} Not Active"
                            EXITCODE=100
                        else
                            echo "`date` $HOST $SERVERNAME Raspberry port=${NETSTAT_PORT} check retry over"
                            # ログ出力 #
                            PRIORITY="WARN " USR_ID="" MSG_ID="STRW009" MSG="Raspberry port=${NETSTAT_PORT} check retry over" # メッセージ
                            ap_log
                            EXITCODE=100
                        fi
                    fi
                fi
                if [ ${NETSTAT_PORT} = :53001 -o ${NETSTAT_PORT} = :53002 -o \
                     ${NETSTAT_PORT} = :65000 -o ${NETSTAT_PORT} = :60000 ]; then
                    # 配信SV
                    i=0
                    while [ ${i} -ne $SLP_COUNT ]
                    do
                        stat2=`netstat -an | grep 'LISTEN' | grep ${NETSTAT_PORT} | grep '^tcp' | wc -l`
                        if [ ${stat2} != 1 ]; then
                            echo "ap start status chk retry ${i}"
                            sleep $SLP_TIME
                            i=$((i+1))
                        elif [ ${stat2} = 1 ]; then
                            # ログ出力 #
                            PRIORITY="INFO " USR_ID="" MSG_ID="STRI020" MSG="Raspberry port=${NETSTAT_PORT} Active" # メッセージ
                            ap_log
                            break
                        fi
                    done
                    if [ ${stat2} != 1 ]; then
                        if [ $STARTMODE = "ON" ]; then
                            echo "`date` $HOST $SERVERNAME Raspberry port=${NETSTAT_PORT} Not Active"
                            EXITCODE=100
                        else
                            echo "`date` $HOST $SERVERNAME Raspberry port=${NETSTAT_PORT} check retry over"
                            # ログ出力 #
                            PRIORITY="WARN " USR_ID="" MSG_ID="STRW010" MSG="Raspberry port=${NETSTAT_PORT} check retry over" # メッセージ
                            ap_log
                            EXITCODE=100
                        fi
                    fi
                fi
            fi
            if [ $PARM1 = "g" -o $PARM1 = "hg" -o $PARM1 = "all" ]; then
                if [ ${NETSTAT_PORT} = :54001 -o ${NETSTAT_PORT} = :54002 -o \
                     ${NETSTAT_PORT} = :65001 -o ${NETSTAT_PORT} = :60001 -o \
                     ${NETSTAT_PORT} = :1099 ]; then
                    # 業務SV
                    i=0
                    while [ ${i} -ne $SLP_COUNT ]
                    do
                        stat2=`netstat -an | grep 'LISTEN' | grep ${NETSTAT_PORT} | grep '^tcp' | wc -l`
                        if [ ${stat2} != 1 ]; then
                            echo "ap start status chk retry ${i}"
                            sleep $SLP_TIME
                            i=$((i+1))
                        elif [ ${stat2} = 1 ]; then
                            # ログ出力 #
                            PRIORITY="INFO " USR_ID="" MSG_ID="STRI021" MSG="Raspberry port=${NETSTAT_PORT} Active" # メッセージ
                            ap_log
                            break
                        fi
                    done
                    if [ ${stat2} != 1 ]; then
                        if [ $STARTMODE = "ON" ]; then
                            echo "`date` $HOST $SERVERNAME Raspberry port=${NETSTAT_PORT} Not Active"
                            EXITCODE=100
                        else
                            echo "`date` $HOST $SERVERNAME Raspberry port=${NETSTAT_PORT} check retry over"
                            # ログ出力 #
                            PRIORITY="WARN " USR_ID="" MSG_ID="STRW011" MSG="Raspberry port=${NETSTAT_PORT} check retry over" # メッセージ
                            ap_log
                            EXITCODE=100
                        fi
                    fi
                fi
            fi
        fi
    done
}


###  通信SV 起動状態のチェック  ###
stat_tsn_start(){

    # Raspberryの起動状態確認
    if [ ${STARTFLG} = "ALL" ]; then
        i=0
        while [ ${i} -ne $SLP_COUNT ]
        do
            stat1=`ps -ef | grep java | grep -v grep | grep -v OV | wc -l | awk {'print ($1 >= 1)'}`
            if [ ${stat1} != 1 ]; then
                echo "ap start status chk retry ${i}"
                sleep $SLP_TIME
                i=$((i+1))
            elif [ ${stat1} = 1 ]; then
                # ログ出力 #
                PRIORITY="INFO " USR_ID="" MSG_ID="STRI022" MSG="Raspberry java process Active" # メッセージ
                ap_log
                break
            fi
        done
        if [ ${stat1} != 1 ]; then
            if [ $STARTMODE = "ON" ]; then
                echo "`date` $HOST $SERVERNAME Raspberry java process Not Active"
                EXITCODE=100
            else
                echo "`date` $HOST $SERVERNAME Raspberry java process check retry over"
                # ログ出力 #
                PRIORITY="WARN " USR_ID="" MSG_ID="STRW012" MSG="Raspberry java process check retry over" # メッセージ
                ap_log
                EXITCODE=100
            fi
        fi

        i=0
        while [ ${i} -ne $SLP_COUNT ]
        do
            stat2=`ps -ef | grep snmpd | grep -v grep | wc -l | awk {'print ($1 >= 1)'}`
            if [ ${stat2} != 1 ]; then
                echo "ap start status chk retry ${i}"
                sleep $SLP_TIME
                i=$((i+1))
            elif [ ${stat2} = 1 ]; then
                # ログ出力 #
                PRIORITY="INFO " USR_ID="" MSG_ID="STRI023" MSG="Raspberry snmpd process Active" # メッセージ
                ap_log
                break
            fi
        done
        if [ ${stat2} != 1 ]; then
            if [ $STARTMODE = "ON" ]; then
                echo "`date` $HOST $SERVERNAME Raspberry snmpd process Not Active"
                EXITCODE=100
            else
                echo "`date` $HOST $SERVERNAME Raspberry snmpd process check retry over"
                # ログ出力 #
                PRIORITY="WARN " USR_ID="" MSG_ID="STRW013" MSG="Raspberry snmpd process check retry over" # メッセージ
                ap_log
                EXITCODE=100
            fi
        fi
    fi

    for args in :50001 :50002 :60000 :15060 :65000 :1099 :51001 :52001
    do
        NETSTAT_PORT=$args
        case ${SERVER} in
        TSB)
            case ${NETSTAT_PORT} in
            :51001)
                i=0
                while [ ${i} -ne $SLP_COUNT ]
                do
                    stat3=`netstat -an | grep 'ESTABLISHED' | grep ${NETSTAT_PORT} | grep '^tcp' | wc -l | awk {'print ($1 >= 1)'}`
                    if [ ${stat3} != 1 ]; then
                        echo "ap start status chk retry ${i}"
                        sleep $SLP_TIME
                        i=$((i+1))
                    elif [ ${stat3} = 1 ]; then
                        # ログ出力 #
                        PRIORITY="INFO " USR_ID="" MSG_ID="STRI024" MSG="Raspberry port=${NETSTAT_PORT} Active" # メッセージ
                        ap_log
                        break
                    fi
                done
                if [ ${stat3} != 1 ]; then
                    if [ $STARTMODE = "ON" ]; then
                        echo "`date` $HOST $SERVERNAME Raspberry port=${NETSTAT_PORT} Not Active"
                        EXITCODE=100
                    else
                        echo "`date` $HOST $SERVERNAME Raspberry port=${NETSTAT_PORT} check retry over"
                        # ログ出力 #
                        PRIORITY="WARN " USR_ID="" MSG_ID="STRW014" MSG="Raspberry port=${NETSTAT_PORT} check retry over" # メッセージ
                        ap_log
                        EXITCODE=100
                    fi
                fi
                ;;
            :60000 | :65000 | :1099)
                i=0
                while [ ${i} -ne $SLP_COUNT ]
                do
                    stat3=`netstat -an | grep 'LISTEN' | grep ${NETSTAT_PORT} | grep '^tcp' | wc -l`
                    if [ ${stat3} != 1 ]; then
                        echo "ap start status chk retry ${i}"
                        sleep $SLP_TIME
                        i=$((i+1))
                    elif [ ${stat3} = 1 ]; then
                        # ログ出力 #
                        PRIORITY="INFO " USR_ID="" MSG_ID="STRI025" MSG="Raspberry port=${NETSTAT_PORT} Active" # メッセージ
                        ap_log
                        break
                    fi
                done
                if [ ${stat3} != 1 ]; then
                    if [ $STARTMODE = "ON" ]; then
                        echo "`date` $HOST $SERVERNAME Raspberry port=${NETSTAT_PORT} Not Active"
                        EXITCODE=100
                    else
                        echo "`date` $HOST $SERVERNAME Raspberry port=${NETSTAT_PORT} check retry over"
                        # ログ出力 #
                        PRIORITY="WARN " USR_ID="" MSG_ID="STRW015" MSG="Raspberry port=${NETSTAT_PORT} check retry over" # メッセージ
                        ap_log
                        EXITCODE=100
                    fi
                fi
                ;;
            esac
            ;;
        TSM)
            case ${NETSTAT_PORT} in
            :51001 | :52001)
                i=0
                while [ ${i} -ne $SLP_COUNT ]
                do
                    stat3=`netstat -an | grep 'ESTABLISHED' | grep ${NETSTAT_PORT} | grep '^tcp' | wc -l | awk {'print ($1 >= 1)'}`
                    if [ ${stat3} != 1 ]; then
                        echo "ap start status chk retry ${i}"
                        sleep $SLP_TIME
                        i=$((i+1))
                    elif [ ${stat3} = 1 ]; then
                        # ログ出力 #
                        PRIORITY="INFO " USR_ID="" MSG_ID="STRI026" MSG="Raspberry port=${NETSTAT_PORT} Active" # メッセージ
                        ap_log
                        break
                    fi
                done
                if [ ${stat3} != 1 ]; then
                    if [ $STARTMODE = "ON" ]; then
                        echo "`date` $HOST $SERVERNAME Raspberry port=${NETSTAT_PORT} Not Active"
                        EXITCODE=100
                    else
                        echo "`date` $HOST $SERVERNAME Raspberry port=${NETSTAT_PORT} check retry over"
                        # ログ出力 #
                        PRIORITY="WARN " USR_ID="" MSG_ID="STRW016" MSG="Raspberry port=${NETSTAT_PORT} check retry over" # メッセージ
                        ap_log
                        EXITCODE=100
                    fi
                fi
                ;;
            :50001 | :50002 | :60000 | :15060 | :65000 | :1099)
                i=0
                while [ ${i:=1} -ne $SLP_COUNT ]
                do
                    stat3=`netstat -an | grep 'LISTEN' | grep ${NETSTAT_PORT} | grep '^tcp' | wc -l`
                    if [ ${stat3} != 1 ]; then
                        echo "ap start status chk retry ${i}"
                        sleep $SLP_TIME
                        i=$((i+1))
                    elif [ ${stat3} = 1 ]; then
                        # ログ出力 #
                        PRIORITY="INFO " USR_ID="" MSG_ID="STRI027" MSG="Raspberry port=${NETSTAT_PORT} Active" # メッセージ
                        ap_log
                        break
                    fi
                done
                if [ ${stat3} != 1 ]; then
                    if [ $STARTMODE = "ON" ]; then
                        echo "`date` $HOST $SERVERNAME Raspberry port=${NETSTAT_PORT} Not Active"
                        EXITCODE=100
                    else
                        echo "`date` $HOST $SERVERNAME Raspberry port=${NETSTAT_PORT} check retry over"
                        # ログ出力 #
                        PRIORITY="WARN " USR_ID="" MSG_ID="STRW017" MSG="Raspberry port=${NETSTAT_PORT} check retry over" # メッセージ
                        ap_log
                        EXITCODE=100
                    fi
                fi
                ;;
            esac
            ;;
        esac
    done
}


###    MAIN    ###
# WebLogic/Raspberry起動処理初期設定 #

SHNAME="ap_start"
SERVERNAME=`hostname`
HOST=`nslookup ${SERVERNAME} | grep Address: | tail -n 1 | awk '{print $2}'`
echo "`date` $HOST アプリケーション起動処理開始"
EXITCODE=0
STARTFLG="RBY" # WLC,RBY,ALL
SLP_TIME="15"  # Set sleep time (sec)
SLP_COUNT=20    # Set loop count
STARTMODE="OFF"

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

# コマンドオプション数チェック #

if [ $# -ne 1 ]; then
    echo "`date` $HOST 引数の数が違います アプリケーション処理異常終了"
    # ログ出力 #
    PRIORITY="ERROR" USR_ID="" MSG_ID="STRE001" MSG="コマンドオプション数が違います" # メッセージ
    ap_log
    EXITCODE=100
    exit $EXITCODE
fi
if [ "$1" = "g" -o "$1" = "h" -o "$1" = "hg" -o "$1" = "all" ]; then
    echo 第一引数は$1です
    PARM1=$1
else
    echo "`date` $HOST 第二引数"$1"の値が違います アプリケーション処理異常終了"
    # ログ出力 #
    PRIORITY="ERROR" USR_ID="" MSG_ID="STRE002" MSG="コマンドオプション第二引数$1の値が違います" # メッセージ
    ap_log
    EXITCODE=100
    exit $EXITCODE
fi

case ${SERVERNAME} in

    ks?kei*)
        SERVER="KEI"
        echo "`date` ${HOST} ${SERVERNAME} ${SERVER} 設定"
        ;;

    ks?tsn54 | ks?tsn58 | ks?tsn63 | ks?tsn64)
        SERVER="TSB"
        echo "`date` $HOST ${SERVERNAME}  ${SERVER} 設定"
        ;;

    ks?tsn*)
        SERVER="TSM"
        echo "`date` $HOST ${SERVERNAME}  ${SERVER} 設定"
        ;;

    ks?kns*)
        SERVER="KNS"
        echo "`date` ${HOST} ${SERVERNAME} ${SERVER} 設定"
        ;;

    ks?hag*)
        SERVER="HAG"
        echo "`date` ${HOST} ${SERVERNAME} ${SERVER} 設定"
        ;;
    *)
        echo "`date` $HOST ${SERVERNAME}の値が違います アプリケーション処理異常終了"
        # ログ出力 #
        PRIORITY="ERROR" USR_ID="" MSG_ID="STRE003" MSG="サーバホスト名が違います" # メッセージ
        ap_log
        EXITCODE=100
        exit $EXITCODE
        ;;
esac


### WebLogic起動処理開始 ###
# ログ出力 #
PRIORITY="INFO " USR_ID="" MSG_ID="STRI001" MSG="WebLogic/Raspberry起動処理開始" # メッセージ
ap_log

if [ ${SERVER} != "TSM" -a ${SERVER} != "TSB" ]; then
    # WebLogic起動状態チェック #
    STARTFLG="WLC"
    SLP_TIME="0"    # Set sleep time (sec)
    SLP_COUNT=1     # Set loop count
    STARTMODE="ON"  # 最初にWebLogicが起動されているかを確認する ON/OFF
    stat_start

    if [ $EXITCODE = 0 -a $STARTMODE = "ON" ]; then
        echo "`date` $HOST WebLogicは起動されています"
        STARTMODE="OFF"
        # ログ出力 #
        PRIORITY="INFO " USR_ID="" MSG_ID="STRI003" MSG="WebLogicは起動されています" # メッセージ
        ap_log
    elif [ $EXITCODE != 0 -a $STARTMODE = "ON" ]; then
        # WebLogic停止 #
        STARTMODE="OFF"
        # ログ出力 #
        PRIORITY="INFO " USR_ID="" MSG_ID="STRI002" MSG="WebLogic起動処理開始" # メッセージ
        ap_log

        case ${SERVER} in
        KNS)
            # 監視SV
            echo "`date` $HOST ${SERVER} startWebLogic.sh 開始"
            cd /opt/Oracle/Middleware/user_projects/domains/wl${SERVERNAME}/
            ./startWebLogic.sh
            if [ $? -ne 0 ]; then
                echo "`date` $HOST startWebLogic.sh 異常終了"
                # ログ出力 #
                PRIORITY="ERROR" USR_ID="" MSG_ID="STRE004" MSG="startWebLogic.sh 異常終了" # メッセージ
                ap_log
                EXITCODE=100
                exit $EXITCODE
            fi
            ;;
         KEI)
            # 計測SV
            echo "`date` $HOST ${SERVER} startWebLogic.sh 開始"
            cd /opt/Oracle/Middleware/user_projects/domains/wl${SERVERNAME}/
            ./startWebLogic.sh
            if [ $? -ne 0 ]; then
                echo "`date` $HOST startWebLogic.sh 異常終了"
                # ログ出力 #
                PRIORITY="ERROR" USR_ID="" MSG_ID="STRE005" MSG="startWebLogic.sh 異常終了" # メッセージ
                ap_log
                EXITCODE=100
                exit $EXITCODE
            fi
            ;;
         HAG)
            if [ "$1" = "hg" -o "$1" = "all" ]; then
                # 配信・業務SV
                echo "`date` $HOST ${SERVER} startWebLogic.sh 開始"
                cd /opt/Oracle/Middleware/user_projects/domains/wl${SERVERNAME}/
                ./startWebLogic.sh
                if [ $? -ne 0 ]; then
                    echo "`date` $HOST startWebLogic.sh 異常終了"
                    # ログ出力 #
                    PRIORITY="ERROR" USR_ID="" MSG_ID="STRE006" MSG="startWebLogic.sh 異常終了" # メッセージ
                    ap_log
                    EXITCODE=100
                    exit $EXITCODE
                fi
            fi
            ;;
        esac

        #WebLogic起動状態
        STARTFLG="WLC"
        SLP_TIME="15"    # Set sleep time (sec)
        SLP_COUNT=20     # Set loop count
        stat_start

        if [ $EXITCODE = 0 ]; then
            echo "`date` $HOST WebLogic起動正常終了"
            # ログ出力 #
            PRIORITY="INFO " USR_ID="" MSG_ID="STRI004" MSG="WebLogic起動処理 startWebLogic.sh 正常終了" # メッセージ
            ap_log
        else
            echo "`date` $HOST WebLogic起動異常終了"
            # ログ出力 #
            PRIORITY="ERROR" USR_ID="" MSG_ID="STRE007" MSG="WebLogic起動処理 startWebLogic.sh 異常終了" # メッセージ
            ap_log
            exit $EXITCODE
        fi
    fi
fi


### Raspberry起動 ###
# ログ出力 #
PRIORITY="INFO " USR_ID="" MSG_ID="STRI005" MSG="Raspberry起動処理開始" # メッセージ
ap_log

#Raspberry起動状態
STARTFLG="RBY"
SLP_TIME="0"    # Set sleep time (sec)
SLP_COUNT=1     # Set loop count
STARTMODE="ON" # 最初にRaspberryが停止されているかを確認する ON/OFF
stat_start

if [ $EXITCODE = 0 -a $STARTMODE = "ON" ]; then
    echo "`date` $HOST Raspberryは起動されています"
    STARTMODE="OFF"
    # ログ出力 #
    PRIORITY="INFO " USR_ID="" MSG_ID="STRI006" MSG="Raspberryは起動されています" # メッセージ
    ap_log
elif [ $EXITCODE != 0 -a $STARTMODE = "ON" ]; then
    # Raspberry起動 #
    STARTMODE="OFF"
    # ログ出力 #
    PRIORITY="INFO " USR_ID="" MSG_ID="STRI007" MSG="Raspberry起動処理開始" # メッセージ
    ap_log

    case ${SERVER} in
    KNS)
        # 監視SV
        echo "`date` $HOST ${SERVER} launch.sh 開始"
        cd /opt/newops/raspberry/MonitoringSophiaServer/script/
        ./launch.sh
        if [ $? -ne 0 ]; then
            echo "`date` $HOST launch.sh 異常終了"
            # ログ出力 #
            PRIORITY="ERROR" USR_ID="" MSG_ID="STRE008" MSG="launch.sh 異常終了" # メッセージ
            ap_log
            EXITCODE=100
            exit $EXITCODE
        fi
        MSG1="launch.sh" # メッセージ

        echo "`date` $HOST ${SERVER} InitFinWebLogic.sh init 開始"
        cd /opt/newops/raspberry/MonitoringServer/script/
        ./InitFinWebLogic.sh init
        if [ $? -ne 0 ]; then
            echo "`date` $HOST InitFinWebLogic.sh init 異常終了"
            # ログ出力 #
            PRIORITY="ERROR" USR_ID="" MSG_ID="STRE009" MSG="InitFinWebLogic.sh init 異常終了" # メッセージ
            ap_log
            EXITCODE=100
            exit $EXITCODE
        fi
        MSG2="InitFinWebLogic.sh init" # メッセージ
        ;;
    KEI)
        # 計測SV
        echo "`date` $HOST ${SERVER} InitFinWebLogic.sh init 開始"
        cd /opt/newops/raspberry/MeasurementServer/script/
        ./InitFinWebLogic.sh init
        if [ $? -ne 0 ]; then
            echo "`date` $HOST InitFinWebLogic.sh init 異常終了"
            # ログ出力 #
            PRIORITY="ERROR" USR_ID="" MSG_ID="STRE010" MSG="InitFinWebLogic.sh init 異常終了" # メッセージ
            ap_log
            EXITCODE=100
            exit $EXITCODE
        fi
        /opt/Oracle/Middleware/wlserver/common/bin/wlst.sh /opt/newops/raspberry/resumeConsumption.py
        MSG2="InitFinWebLogic.sh init" # メッセージ
        ;;
    HAG)
        if [ "$1" = "g" -o "$1" = "hg" -o "$1" = "all" ]; then
            # 業務SV
            echo "`date` $HOST ${SERVER} launch.sh 開始"
            cd /opt/newops/raspberry/OperationSophiaServer/script/
            ./launch.sh
            if [ $? -ne 0 ]; then
                echo "`date` $HOST launch.sh 異常終了"
                # ログ出力 #
                PRIORITY="ERROR" USR_ID="" MSG_ID="STRE011" MSG="launch.sh 異常終了" # メッセージ
                ap_log
                EXITCODE=100
                exit $EXITCODE
            fi
            MSG1="launch.sh" # メッセージ

            echo "`date` $HOST ${SERVER} InitFinWebLogic.sh init 開始"
            cd /opt/newops/raspberry/OperationServer/script/
            ./InitFinWebLogic.sh init
            if [ $? -ne 0 ]; then
                echo "`date` $HOST InitFinWebLogic.sh init 異常終了"
                # ログ出力 #
                PRIORITY="ERROR" USR_ID="" MSG_ID="STRE012" MSG="InitFinWebLogic.sh init 異常終了" # メッセージ
                ap_log
                EXITCODE=100
                exit $EXITCODE
             fi
             MSG2="InitFinWebLogic.sh init" # メッセージ
        fi

        if [ "$1" = "h" -o "$1" = "hg" -o "$1" = "all" ]; then
            # 配信SV
            echo "`date` $HOST ${SERVER} InitFinWebLogic.sh init 開始"
            cd /opt/newops/raspberry/PublishingServer/script/
            ./InitFinWebLogic.sh init
            if [ $? -ne 0 ]; then
                echo "`date` $HOST InitFinWebLogic.sh init 異常終了"
                # ログ出力 #
                PRIORITY="ERROR" USR_ID="" MSG_ID="STRE013" MSG="InitFinWebLogic.sh init 異常終了" # メッセージ
                ap_log
                EXITCODE=100
                exit $EXITCODE
            fi
            MSG2="InitFinWebLogic.sh init" # メッセージ
        fi
        ;;
    TSM | TSB)
        # 通信SV
        echo "`date` $HOST ${SERVER} launch.sh 開始"
        cd /opt/newops/raspberry/MediationServer/script/
        ./launch.sh
        if [ $? -ne 0 ]; then
            echo "`date` $HOST launch.sh 異常終了"
            # ログ出力 #
            PRIORITY="ERROR" USR_ID="" MSG_ID="STRE014" MSG="launch.sh 異常終了" # メッセージ
            ap_log
            EXITCODE=100
            exit $EXITCODE
        fi
        MSG1="launch.sh" # メッセージ
        ;;
    esac

    #Raspberry起動状態
    STARTFLG="RBY"
    SLP_TIME="15"  # Set sleep time (sec)
    SLP_COUNT=20    # Set loop count
    stat_start
    if [ $EXITCODE = 0 ]; then
        echo "`date` $HOST Raspberry起動正常終了"
        # ログ出力 #
        PRIORITY="INFO " USR_ID="" MSG_ID="STRI008" MSG="Raspberry起動処理 ${MSG1} ${MSG2} 正常終了" # メッセージ
        ap_log
    else
        echo "`date` $HOST Raspberry停止異常終了"
        # ログ出力 #
        PRIORITY="ERROR" USR_ID="" MSG_ID="STRE015" MSG="Raspberry起動処理 ${MSG1} ${MSG2} 異常終了" # メッセージ
        # ログ出力 #
        ap_log
    fi
fi

if [ "$1" != "h" -a "$1" != "g" ]; then
    #WebLogic/Raspberry起動状態
    STARTFLG="ALL"
    stat_start

    if [ $EXITCODE = 0 ]; then
        echo "`date` $HOST WebLogic/Raspberry起動正常終了"
        # ログ出力 #
        PRIORITY="INFO " USR_ID="" MSG_ID="STRI009" MSG="WebLogic/Raspberry起動処理 ${MSG1} ${MSG2} 正常終了" # メッセージ
        ap_log
    else
        echo "`date` $HOST WebLogic/Raspberry起動異常終了"
        # ログ出力 #
        PRIORITY="ERROR" USR_ID="" MSG_ID="STRE016" MSG="WebLogic/Raspberry起動処理 ${MSG1} ${MSG2} 異常終了" # メッセージ
        ap_log
        exit $EXITCODE
    fi
fi


echo "`date` $HOST WebLogic/Raspberry起動処理正常終了"
# ログ出力 #
PRIORITY="INFO " USR_ID="" MSG_ID="STRI010" MSG="WebLogic/Raspberry起動処理正常終了" # メッセージ
ap_log
exit $EXITCODE
