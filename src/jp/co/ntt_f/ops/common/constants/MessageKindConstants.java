package jp.co.ntt_f.ops.common.constants;

/**
 * <p>[概 要] 電文種別の定数コレクションです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] 不変 - このクラスは定数のみを定義します。外部での同期は必要ありません。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2007/1/25 v2_2-18 変更
 *            2007/3/22 CW22-0154 SIバグ修正。
 *            2020/12/22 III-V2-2 変更。</p>
 * <p>Copyright(c) 2005,2021 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision$</p>
 * @author 大藪 有理
 * @author 2007/1/25  山田 直樹 v2_2-18変更
 * @author 2007/3/22  山田 直樹 CW22-0154 バグ修正
 * @author 2020/12/22 陳 ろ III-V2-2 変更。
 */
public final class MessageKindConstants {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id$";

    /**
     * 非同期警報であることを示します。
     */
    public static final int ALARM = 1;

    /**
     * 非同期状態変化であることを示します。
     */
    public static final int STATUS_CHG = 2;

    /**
     * 非同期警報マスク設定であることを示します。
     */
    public static final int ALARM_MASK = 3;

    /**
     * 初期ロード発生中警報であることを示します。
     */
    public static final int LOAD_DURING_GEN_ALARM = 4;

    /**
     * 初期ロード確認警報であることを示します。
     */
    public static final int LOAD_CONFIRM_ALARM = 5;

    /**
     * 初期ロード状態変化であることを示します。
     */
    public static final int LOAD_STATUS_CHG = 6;

    /**
     * 初期ロード警報マスク設定であることを示します。
     */
    public static final int LOAD_ALARM_MASK = 7;

    /**
     * 初期ロード多発警報であることを示します。
     */
    public static final int LOAD_MANY_ALARM = 8;

    /**
     * 非同期共有警報であることを示します。
     */
    public static final int COM_ALARM = 9;

    /**
     * 初期ロード共有警報であることを示します。
     */
    public static final int LOAD_COM_ALARM = 10;

    //v2_2-18 追加開始
    /**
     * 非同期停電警報であることを示します。
     */
    public static final int POWERFAIL_ALARM = 11;

    /**
     * 非同期ビル停電状態変化であることを示します。
     */
    public static final int POWERFAIL_STATUS_CHG = 12;

    /**
     * 初期ロードビル停電警報であることを示します。
     */
    public static final int LOAD_POWERFAIL_ALARM = 13;
    //v2_2-18 追加終了
    
    //CW22-0154 追加開始
    /**
     * 監視対象外ビル削除であることを示します。
     */
    public static final int MONITORING_EXCEPT_TARGET_DELETE_BIL = 14;
    
    /**
     * 監視対象ビル削除(再生成)であることを示します。
     */
    public static final int MONITORING_TARGET_DELETE_BIL = 15;
    //CW22-0154 追加終了

    // III-V2-2 追加開始
    /**
     * 配信SV送信用警報消込通知電文を示す値です。
     */
    public static final int CONFIRM_ALARM_NOTICE = 16;
    // III-V2-2 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private MessageKindConstants() {
    }

}

/*
 * $Log$
 */