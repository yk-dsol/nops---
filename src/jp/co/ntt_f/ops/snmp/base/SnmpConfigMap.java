package jp.co.ntt_f.ops.snmp.base;

import java.util.HashMap;
import java.util.Hashtable;
import java.util.Map;

/**
 * <p>[概 要] SNMP機能で使用する設定値を格納するマップです。</p>
 * <p>[詳 細] SNMP送受信処理で使用する設定値はこのクラスで保持します。</p>
 * <p>[備 考] このクラスで保持する設定値は全てこのクラスの初期処理で与えられる
 *            ものとします。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, Parts 6.3, Westhawk's SNMP stack 4.13</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 上田 友彦
 */
public final class SnmpConfigMap {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SnmpConfigMap.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * マップからTrapのポート番号を取得するためのキーです。
     */
    public static final String TRAP_PORT = "TRAP_PORT";

    /**
     * マップからTrapのコミュニティーを取得するためのキーです。
     */
    public static final String TRAP_COMMUNITY = "TRAP_COMMUNITY";

    /**
     * マップからGetRequest(GetNextRequest)のポート番号を取得するためのキーです。
     */
    public static final String GET_PORT = "GET_PORT";

    /**
     * マップからPDUタイプ GetRequestを取得するためのキーです。
     */
    public static final String PDUTYPE_GETREQUEST = "PDUTYPE_GETREQUEST";

    /**
     * マップからPDUタイプ GetNextRequestを取得するためのキーです。
     */
    public static final String PDUTYPE_GETNEXTREQUEST = "PDUTYPE_GETNEXTREQUEST";

    /**
     * マップからPDUタイプ Trapを取得するためのキーです。
     */
    public static final String PDUTYPE_TRAP = "PDUTYPE_TRAP";

    /**
     * マップからSNMP送受信のスレッドプールサイズを取得するためのキーです。
     */
    public static final String POOLSIZE_MANAGER = "POOLSIZE_MANAGER";

    /**
     * マップからSNMP集計のスレッドプールサイズを取得するためのキーです。
     */
    public static final String POOLSIZE_DISPOSER = "POOLSIZE_DISPOSER";

    /**
     * マップからSNMP送受信タイムアウト(mSecond)を取得するためのキーです。
     */
    public static final String SNMP_TIME_OUT = "SNMP_TIME_OUT";

    /**
     * マップからSNMP送受信リトライ回数を取得するためのキーです。
     */
    public static final String SNMP_RETRY_TIMES = "SNMP_RETRY_TIMES";

    /**
     * マップからSNMP送受信リトライ間隔を取得するためのキーです。
     */
    public static final String SNMP_RETRY_INTERVAL = "SNMP_RETRY_INTERVAL";

    /**
     * マップからSNMP Error Status 1.TooBigを取得するためのキーです。
     */
    public static final String SNMP_ERR_STATUS_1 = "SNMP_ERR_STATUS_1";

    /**
     * マップからSNMP Error Status 2.noSuchNameを取得するためのキーです。
     */
    public static final String SNMP_ERR_STATUS_2 = "SNMP_ERR_STATUS_2";

    /**
     * マップからSNMP Error Status 通信異常を取得するためのキーです。
     */
    public static final String COMMUNICATION_ERROR = "COMMUNICATION_ERROR";

    /**
     * マップからSNMP Error Status バージョン異常を取得するためのキーです。
     */
    public static final String VERSION_ERROR = "VERSION_ERROR";

    /**
     * マップからSNMP Error Status その他異常を取得するためのキーです。
     */
    public static final String OTHER_ERROR = "OTHER_ERROR";

    /**
     * 設定値を格納するマップです。
     */
    private static Map configMap = new HashMap();

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private SnmpConfigMap() {
    }

    /**
     * <p>[概 要] 初期処理を実行します。</p>
     * <p>[詳 細] 引数の Hashtable に格納されている設定値を自分自身の内部に保持します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param args 設定値を格納した Hashtable
     */
    public static void initialize(Hashtable args) {

        Map newMap = new HashMap(args);
        Map oldMap = configMap;
        configMap = newMap;
        oldMap.clear();
    }

    /**
     * <p>[概 要] 指定されたキーがマップに格納されているかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param key 対象となるキー
     * @return キーがマップに格納されていれば true、格納されていなければ false
     */
    public static boolean contains(String key) {
        return configMap.containsKey(key);
    }

    /**
     * <p>[概 要] 指定されたキーに対応する値を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 指定されたキーがマップに格納されていなければ null を返します。</p>
     * @param key 対象となるキー
     * @return 指定されたキーに対応する値
     */
    public static String get(String key) {
        return (String) configMap.get(key);
    }
}

/*
 * $Log: SnmpConfigMap.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
