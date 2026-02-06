package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.startreq;

/**
 * <p>[概 要] データ作成開始要求の共通クラスです。</p>
 * <p>[詳 細] 共通定数の定義です。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 松村 康右
 */
public final class DataCreateRequestCommon {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: DataCreateRequestCommon.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 応答のステータスは０：正常です。
     */
    public static final String STATUS_0 = "0";

    /**
     * 応答のステータスは１：要求キー重複（強制モード可）です。
     */
    public static final String STATUS_1 = "1";

    /**
     * 応答のステータスは２：要求キー重複（強制モード不可）です。
     */
    public static final String STATUS_2 = "2";

    /**
     * 応答のステータスは６：更新ＤＢスキーマ不一致です。
     */
    public static final String STATUS_6 = "6";

    /**
     * 応答のステータスは７：高負荷です。
     */
    public static final String STATUS_7 = "7";

    /**
     * 応答のステータスは８：激甚です。
     */
    public static final String STATUS_8 = "8";

    /**
     * 応答のステータスは９：ＤＢ異常です。
     */
    public static final String STATUS_9 = "9";

    /**
     * Detail対象の強制モードフラグです。
     */
    public static final String COMPULSIONMODEFLAG = "999";

    /**
     * 件数なしです。
     */
    public static final String NO_DATA = "0";
}

/*
 * $Log: DataCreateRequestCommon.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
