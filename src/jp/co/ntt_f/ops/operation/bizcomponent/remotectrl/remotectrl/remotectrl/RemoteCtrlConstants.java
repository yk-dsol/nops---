package jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrl.remotectrl;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;

/**
 * <p>[概 要] 遠隔制御の定数クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 広瀬 直之
 */
final class RemoteCtrlConstants {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RemoteCtrlConstants.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private RemoteCtrlConstants() {
    }

    /**
     * 機能IDです。
     */
    public static final String FUNCTION_ID = "D0201";

    /**
     * 機能名です。
     */
    public static final String FUNCTION_NAME = "遠隔制御機能";

    /**
     * 受付結果です。
     */
    public static final String UKETUKE = "0";

    /**
     * MACS空調遠隔制御設定IDのデフォルト値です。
     */
    public static final long DEFAULT_MACS_SEIGYOS_ID = NullValueConstants.LONG_NULL;

    /**
     * ゾーン番号のデフォルト値です。
     */
    public static final String DEFAULT_ZONE_NO = null;

    /**
     * MACS空調ユニット番号のデフォルト値です。
     */
    public static final String DEFAULT_UNIT_NO = null;

    /**
     * 温度設定値のデフォルト値です。
     */
    public static final String DEFAULT_ONDO_SET = null;

    /**
     * テキスト管理番号です。
     */
    public static final int DEFAULT_TEXT_NO = NullValueConstants.INT_NULL;

    /**
     * 処理番号です。
     */
    public static final String DEFAULT_SHORI_NO = null;

}

/*
 * $Log: RemoteCtrlConstants.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */