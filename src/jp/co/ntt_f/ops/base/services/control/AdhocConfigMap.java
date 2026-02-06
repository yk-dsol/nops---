package jp.co.ntt_f.ops.base.services.control;

import java.util.HashMap;
import java.util.Map;

/**
 * <p>[概 要] 分類できない設定値を格納するマップです。</p>
 * <p>[詳 細] 通常、設定値（システム定数）は任意のサービスを提供するクラス自身が
 *            保持しますが、一部の設定値についてはそれが不可能なものもあるため、
 *            そのような設定値はこのクラスで保持します。</p>
 * <p>[備 考] このクラスで保持する設定値は全てこのクラスの初期処理で与えられる
 *            ものとします。</p>
 * <p>[同 期] スレッド互換 - このクラスを安全に並行して使用するためには
 *            外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 */
public final class AdhocConfigMap {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AdhocConfigMap.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 設定値を格納するマップです。
     */
    private static Map configMap = new HashMap();

    /**
     * ノード（サーバ）間の通信がオフラインかどうかを示します。
     */
    private static boolean nodeOffline;

    /**
     * ノード（サーバ）と MURE/IMRE との通信がオフラインかどうかを示します。
     */
    private static boolean mureOffline;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private AdhocConfigMap() {
    }

    /**
     * <p>[概 要] 初期処理を実行します。</p>
     * <p>[詳 細] 引数のマップに格納されている設定値を自分自身の内部に保持します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param map 設定値を格納したマップ
     */
    public static void initialize(Map map) {

        Map newMap = new HashMap(map);

        String s1 = (String)newMap.get("NODE_ONLINE");
        String s2 = (String)newMap.get("MURE_ONLINE");

        boolean b1 = !(Boolean.valueOf(s1).booleanValue());
        boolean b2 = !(Boolean.valueOf(s2).booleanValue());

        Map oldMap = configMap;
        configMap = newMap;
        oldMap.clear();

        nodeOffline = b1;
        mureOffline = b2;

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
        return (String)configMap.get(key);
    }

    /**
     * <p>[概 要] ノード間の通信モードがオフラインかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return オフラインなら true、そうでなければ false
     */
    public static boolean isNodeOffline() {
        return nodeOffline;
    }

    /**
     * <p>[概 要] ノード・MURE/IMRE 間の通信モードがオフラインかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return オフラインなら true、そうでなければ false
     */
    public static boolean isMureOffline() {
        return mureOffline;
    }

}

/*
 * $Log: AdhocConfigMap.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
