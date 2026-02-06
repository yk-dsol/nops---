package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.equipchgnotice.equipchgnotice;

/**
 * <p>[概 要] 設備変更通知機能の定数クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 長野 初美
 */
public final class EquipChgNoticeConstants {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EquipChgNoticeConstants.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 機能IDです。
     */
    static final String FUNCTION_ID = "C1101";

    /**
     * 実行機能名です。
     */
    static final String FUNCTION_NAME = "設備変更通知機能";

    /**
     * 設備変更通知要求振分処理の実行機能名（処理名）です。
     */
    static final String FUNCTION_NAME_DISTRB = "設備変更通知要求振分処理";

    /**
     * 設備変更通知センタ接続装置追加処理の実行機能名（処理名）です。
     */
    static final String FUNCTION_NAME_CENTERDIV = "設備変更通知センタ接続装置追加処理";

    /**
     * 設備変更通知情報転送装置追加・変更処理の実行機能名（処理名）です。
     */
    static final String FUNCTION_NAME_XFER = "設備変更通知情報転送装置追加・変更処理";

    /**
     * 設備変更通知監視装置追加・削除処理の実行機能名（処理名）です。
     */
    static final String FUNCTION_NAME_SOTI = "設備変更通知監視装置追加・削除処理";

    /**
     * 設備変更通知定間隔計測開始要求作成処理の実行機能名（処理名）です。
     */
    static final String FUNCTION_NAME_MAKE = "設備変更通知定間隔計測開始要求作成処理";

    /**
     * 設備変更通知定間隔計測開始要求送信処理の実行機能名（処理名）です。
     */
    static final String FUNCTION_NAME_SEND = "設備変更通知定間隔計測開始要求送信処理";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private EquipChgNoticeConstants() {
    }

}

/*
 * $Log: EquipChgNoticeConstants.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */