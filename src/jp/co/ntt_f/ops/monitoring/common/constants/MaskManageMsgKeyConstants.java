package jp.co.ntt_f.ops.monitoring.common.constants;

/**
 * <p>[概 要] マスク管理機能の各処理間で共通に使用するBusinessComponentContext用のキーの定義クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 島田 文男
 */
public final class MaskManageMsgKeyConstants {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MaskManageMsgKeyConstants.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";


    /**
     * 初期処理で使用するビルIDリストを受け渡すキーです。
     */
    public static final String BIL_ID_LIST = "MASK_MANAGE_BIL_ID_LIST_KEY";

    /**
     * 装置共有情報を取得する際に監視装置IDリストを受け渡すキーです。
     */
    public static final String SOTI_ID_LIST = "MASK_MANAGE_SOTI_ID_LIST_KEY";

    /**
     * マスク管理機能内にて使用する東西OPC識別CDを受け渡すキーです。
     */
    public static final String OPC_KEY = "MASK_MANAGE_OPC_SBT_CD_KEY";

    /**
     * 警報マスク中断警報発生/復旧処理に受け渡すビルIDのキーです。
     */
    public static final String SUSPEND_BIL = "ALARM_MASK_SUSPEND_BIL_KEY";

    /**
     * タイムアウト判定情報を受け渡すキーです。
     */
    public static final String TIMEOUT_KEY = "MASK_MANAGE_TIMEOUT_JUDGE_INFO_KEY";

    /**
     * 警報マスク変更時に処理対象情報を受け渡すキーです。
     */
    public static final String ALARM_MASK_CHG_KEY = "ALARM_MASK_CHG_TARGET_INFO_KEY";


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] インスタンス生成不可です。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private MaskManageMsgKeyConstants() {
    }

}

/*
 * $Log: MaskManageMsgKeyConstants.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
