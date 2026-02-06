package jp.co.ntt_f.ops.client.monitoring.monitoring.confirmalarm.confirmalarmlist;

/**
 * <p>[概 要] 画面表示に利用する、色種別CDを定義したクラスです。</p>
 * <p>[詳 細] このクラスでは、警報などの種類毎にフィールドを設定しています。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] 不変 - このクラスのインスタンスは定数として扱えます。
 *            外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/01/05 v2_2-02 新規
 *            2007/04/17 CW22-0282SI 変更。
 *            2007/11/03 v3_1-23 変更。</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/01/05 方 頴慧 初版
 * @author 2007/04/17 方 頴慧 CW22-0282SI 変更
 * @author 2007/11/03 方 頴慧 v3_1-23 変更
 *
 */
public final class ConfirmAlarmListConstants {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ConfirmAlarmListConstants.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * SMJ警報発生色種別CDです。
     */
    public static final int SMJ_BUIL = 1;

    //v3_1-23 変更開始
    ///**
    // * MJ警報発生色種別CDです。
    // */
    //    public static final int MJ_BUIL = 2;
    //
    //    /**
    // * 通信異常警報発生色種別CDです。
    // */
    //public static final int COMM_TRBL_BUIL = 3;
    //
    ///**
    // * MN警報発生色種別CDです。
    // */
    //public static final int MN_BUIL = 4;
    //
    ///**
    // * ST警報発生色種別CDです。
    // */
    //public static final int ST_BUIL = 5;
    //
    ///**
    // * SMJ警報復旧色種別CDです。
    // */
    //public static final int SMJ_BUIL_REST = 6;
    //
    ///**
    // * MJ警報復旧色種別CDです。
    // */
    //    public static final int MJ_BUIL_REST = 7;
    //
    //    /**
    // * 通信異常警報復旧色種別CDです。
    // */
    //public static final int COMM_TRBL_BUIL_REST = 8;
    //
    ///**
    // * MN警報復旧色種別CDです。
    // */
    //public static final int MN_BUIL_REST = 9;
    //
    ///**
    // * ST警報復旧色種別CDです。
    // */
    //public static final int ST_BUIL_REST = 10;

    /**
     * SMJ警報復旧色種別CDです。
     */
    public static final int SMJ_BUIL_REST = 2;

    /**
     * MJ警報発生色種別CDです。
     */
    public static final int MJ_BUIL = 3;

    /**
     * 通信異常警報発生色種別CDです。
     */
    public static final int COMM_TRBL_BUIL = 4;

    /**
     * MN警報発生色種別CDです。
     */
    public static final int MN_BUIL = 5;

    /**
     * ST警報発生色種別CDです。
     */
    public static final int ST_BUIL = 6;

    /**
     * MJ警報復旧色種別CDです。
     */
    public static final int MJ_BUIL_REST = 7;

    /**
     * 通信異常警報復旧色種別CDです。
     */
    public static final int COMM_TRBL_BUIL_REST = 8;

    /**
     * MN警報復旧色種別CDです。
     */
    public static final int MN_BUIL_REST = 9;

    /**
     * ST警報復旧色種別CDです。
     */
    public static final int ST_BUIL_REST = 10;
    //v3_1-23 変更終了
    //v3_1-23 変更開始
    ///**
    // * SMJ警報発生種別CDです。
    // */
    //public static final int SMJ_KIND = 1;
    //
    ///**
    // * MJ警報発生種別CDです。
    // */
    //    public static final int MJ_KIND = 2;
    //
    //    /**
    // * 通信異常警報発生種別CDです。
    // */
    //public static final int COMM_TRBL_KIND = 3;
    //
    ///**
    // * MN警報発生種別CDです。
    // */
    //public static final int MN_KIND = 4;
    //
    ///**
    // * ST警報発生種別CDです。
    // */
    //public static final int ST_KIND = 5;
    ////CW22-0282SI 追加開始
    ///**
    // * SMJ警報復旧種別CDです。
    // */
    //public static final int SMJ_KIND_REST = 6;
    //
    ///**
    // * MJ警報復旧種別CDです。
    // */
    //    public static final int MJ_KIND_REST = 7;
    //
    //    /**
    // * 通信異常警報復旧種別CDです。
    // */
    //public static final int COMM_TRBL_KIND_REST = 8;
    //
    ///**
    // * MN警報復旧種別CDです。
    // */
    //public static final int MN_KIND_REST = 9;
    //
    ///**
    // * ST警報復旧種別CDです。
    // */
    //public static final int ST_KIND_REST = 10;
    //CW22-0282SI 追加終了
    /**
     * SMJ警報発生種別CDです。
     */
    public static final int SMJ_STATE = 1;
    /**
     * SMJ警報復旧種別CDです。
     */
    public static final int SMJ_STATE_REST = 2;
    //v3_1-23 変更終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 外部からのインスタンス化を禁止します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private ConfirmAlarmListConstants() {
    }

}
