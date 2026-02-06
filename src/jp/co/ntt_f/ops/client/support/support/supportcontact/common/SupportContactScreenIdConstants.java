package jp.co.ntt_f.ops.client.support.support.supportcontact.common;

/**
 * <p>[概 要] 対応連絡系クライアントで使用する画面IDの定数定義クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] 不変 - このクラスのインスタンスは定数として扱えます。
 *            外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/05/23 CWK2-022 FC、 CWK2-023 FC対応により追加。
 *            2007/02/15 v2_2-18 変更。</p>
 * <p>Copyright(c) 2006,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 森 美也子　初版
 * @author 松島 寿    変更
 */
public final class SupportContactScreenIdConstants {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SupportContactScreenIdConstants.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 画面ＩＤ（警報確認詳細）です。
     */
    public static final String SCREEN_ID_KEIHO_SHYOSAI = "A010200";

    /**
     * 画面ＩＤ（故障発生状況一覧）です。
     */
    public static final String SCREEN_ID_KOSYO_LIST = "A020100";

    /**
     * 画面ＩＤ（故障発生状況一覧（フィルタ））です。
     */
    public static final String SCREEN_ID_KOSYO_LIST_FLT = "A020200";

    /**
     * 画面ＩＤ（停電発生状況一覧）です。
     */
    public static final String SCREEN_ID_TEIDEN_LIST = "A020300";

    /**
     * 画面ＩＤ（停電発生状況一覧（フィルタ））です。
     */
    public static final String SCREEN_ID_TEIDEN_LIST_FLT = "A020400";

    /**
     * 画面ＩＤ（通信異常発生状況一覧）です。
     */
    public static final String SCREEN_ID_TSUSHIN_ABNML_LIST = "A020500";

    /**
     * 画面ＩＤ（通信異常発生状況一覧（フィルタ））です。
     */
    public static final String SCREEN_ID_TSUSHIN_ABNML_LIST_FIT = "A020600";

    /**
     * 画面ＩＤ（B系警報発生状況一覧）です。
     */
    public static final String SCREEN_ID_B_KEIHO_LIST = "A020700";

    /**
     * 画面ＩＤ（B系警報発生状況一覧（フィルタ））です。
     */
    public static final String SCREEN_ID_B_KEIHO_LIST_FLT = "A020800";

    /**
     * 画面ＩＤ（ビル状況詳細）です。
     */
    public static final String SCREEN_ID_BUIL_SYOSAI = "A021200";

    /**
     * 画面ＩＤ（ビル状況一覧）です。
     */
    public static final String SCREEN_ID_BUIL_LIST = "A021000";

    /**
     * 画面ＩＤ（ビル状況一覧（フィルタ））です。
     */
    public static final String SCREEN_ID_BUIL_LIST_FLT = "A021100";

    // v2_2-18 追加開始
    /**
     * 画面ＩＤ（停電監視）
     */
    public static final String SCREEN_ID_TEIDEN_KANSI = "A280100";
    // v2_2-18 追加終了

    /**
     * 画面ＩＤ（定間隔計測情報表示）です。
     */
    public static final String SCREEN_ID_TEIKAN_KEISOKU = "C080100";

    /**
     * 画面ＩＤ（運転状態情報表示）です。
     */
    public static final String SCREEN_ID_UNTEN = "C090200";

    /**
     * 画面ＩＤ（診断情報表示）です。
     */
    public static final String SCREEN_ID_SHINDAN = "C100100";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private SupportContactScreenIdConstants() {
    }

}

/*
 * $Log: SupportContactScreenIdConstants.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
