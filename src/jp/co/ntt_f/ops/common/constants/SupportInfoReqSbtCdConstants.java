package jp.co.ntt_f.ops.common.constants;

/**
 * <p>[概 要] 対応情報要求種別CDの定数を管理します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] 不変 - このクラスのインスタンスは定数として扱えます。
 *            外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/01/17 v2_2-50 変更。
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 瀬尾 高史
 * @author 2007/01/17 田中 正晃 v2_2-50 変更
 */
public final class SupportInfoReqSbtCdConstants {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SupportInfoReqSbtCdConstants.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 対応情報の登録要求を表します。
     */
    public static final int INSERT = 1;

    /**
     * 対応情報の更新要求を表します。
     */
    public static final int UPDATE = 2;

    /**
     * 対応情報の登録要求を表します。
     */
    public static final int INSERT_R = 3;

    /**
     * 対応情報の更新要求を表します。
     */
    public static final int UPDATE_R = 4;

    /**
     * 対応完了を表します。
     */
    public static final int FIN = 5;

    /**
     * 対応基本削除を表します。
     */
    public static final int DELETE = 6;

    /**
     * 対応履歴削除を表します。
     */
    public static final int DELETE_R = 7;

    /**
     * 再対応を表します。
     */
    public static final int RESET = 8;

    /**
     * 対応情報のＳＣ再引継ぎを表します。
     */
    public static final int SC_UPDATE = 9;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private SupportInfoReqSbtCdConstants() {
    }
}

/*
 * $Log: SupportInfoReqSbtCdConstants.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */