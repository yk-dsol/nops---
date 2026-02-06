package jp.co.ntt_f.ops.monitoring.bizcomponent.support.supportalarmanalyze.autosupportpublish;

import java.util.HashMap;
import java.util.Hashtable;
import java.util.Map;

/**
 * <p>[概 要] Contactで使用する設定値を格納するマップです。</p>
 * <p>[詳 細] 初期起動されるContactConfigMapInitFinが
 *            値をセットします。</p>
 * <p>[備 考] このクラスで保持する設定値は全てこのクラスの初期処理で与えられる
 *            ものとします。</p>
 * <p>[同 期] スレッド互換 - このクラスを安全に並行して使用するためには
 *            外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 葛西 孝史
 */
public final class ContactConfigMap {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ContactConfigMap.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * マップからメール送信元名を取得するためのキーです。
     */
    public static final String MAIL_FROM_NAME = "MAIL_FROM_NAME";

    /**
     * マップからメール送信元アドレスを取得するためのキーです。
     */
    public static final String MAIL_FROM_ADDRESS = "MAIL_FROM_ADDRESS";

    /**
     * マップからFAX送信元名を取得するためのキーです。
     */
    public static final String FAX_SND_NAME = "FAX_SND_NAME";

    /**
     * マップからFAX送信元会社名を取得するためのキーです。
     */
    public static final String FAX_SND_COMPANY = "FAX_SND_COMPANY";

    /**
     * マップからFAX送信元部署名を取得するためのキーです。
     */
    public static final String FAX_SND_SECTION = "FAX_SND_SECTION";

    /**
     * 設定値を格納するマップです。
     */
    private static Map configMap = new HashMap();

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private ContactConfigMap() {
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
 * $Log: ContactConfigMap.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
