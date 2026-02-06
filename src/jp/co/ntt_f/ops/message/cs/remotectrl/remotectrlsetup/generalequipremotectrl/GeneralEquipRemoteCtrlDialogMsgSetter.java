package jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.generalequipremotectrl;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;


/**
 * <p>[概 要] メッセージダイアログ情報設定クラスです。</p>
 * <p>[詳 細] 応答電文にメッセージダイアログ情報を設定するクラスです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/04/11 CWK2-0012SP 対応。</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伊藤 正顕
 * @author 2006/04/11 伊藤正顕 CWK2-0012 SP 故障改修
 */
public final class GeneralEquipRemoteCtrlDialogMsgSetter {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: GeneralEquipRemoteCtrlDialogMsgSetter.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 制御項目が取得できない場合に出力する画面用メッセージＩＤです。
     */
    public static final String ITEM_GET_ERROR = "CD03001";

    /**
     * 強制実行確認時に出力する画面用メッセージＩＤです。
     */
    public static final String COMPUL_ACT_CONFIRM = "CD03002";

    /**
     * 制御項目が実行できない場合に出力する画面用メッセージＩＤです。
     */
    public static final String CTRL_EXECUTE_ERROR = "CD03003";

    /**
     * 通信異常により定間隔情報が取得できない場合に出力する画面用メッセージＩＤです。
     */
    public static final String INFO_GET_ERROR = "CD03004";

    /**
     * ビル警報表示が取得できない場合に出力する画面用メッセージＩＤです。
     */
    public static final String DISP_GET_ERROR = "CD03005";

    /**
     * 計測対象の装置が存在しない場合に出力する画面用メッセージＩＤです。
     */
    public static final String SOTI_NODATA_ERROR = "CD03006";

    /**
     * 計測中の場合に出力する画面用メッセージＩＤです。
     */
    public static final String MEASURE_ERROR = "CD03008";

    /**
     * 手元試験中の場合に出力する画面用メッセージＩＤです。
     */
    public static final String LOCAL_TEST_ERROR = "CD03009";

    /**
     * 業務規制中の場合に出力する画面用メッセージＩＤです。
     */
    public static final String REGULATION_DURING = "CD03010";

    /**
     * 制御依頼情報が残っている場合に出力する画面用メッセージＩＤです。
     */
    public static final String INFO_REMAIN_ERROR = "CD03011";

    /**
     * 選択設備異常により、制御が実行できない場合に出力する画面用メッセージＩＤです。
     */
    public static final String SOTI_ABNORMAl_ERROR = "CD03012";

    /**
     * 制御依頼した設備が制御設定できなかった場合に出力する画面用メッセージＩＤです。
     */
    public static final String REQEQUIP_UNCTRL_ERROR = "CD03013";

    /**
     * 制御依頼した設備でエラーが発生した場合に出力する画面用メッセージＩＤです。
     */
    public static final String REQEQUIP_ERROR = "CD03014";

    /**
     * ビル・関連情報の該当データが無い場合（画面初期表示）に出力する画面用メッセージＩＤです。
     */
    public static final String BILLEQUIPRELINFO_NODATA_ERROR1 = "CD03015";

    /**
     * ビル・関連情報の該当データが無い場合（画面初期表示以外）に出力する画面用メッセージＩＤです。
     */
    public static final String BILLEQUIPRELINFO_NODATA_ERROR2 = "CD03016";
    //CWK2-0012SP 修正開始
    /**
     * 要求制限エラーの場合に出力する画面用メッセージＩＤです。
     */
    public static final String REQUEST_LIMIT_ERROR = "CD03017";
    //CWK2-0012SP 修正終了
    /**
     * 該当データ無しの場合に出力する画面用メッセージＩＤです。
     */
    public static final String NODATA_ERROR = "CZ00106";

    /**
     * 接続の取得に失敗した場合に出力する画面用メッセージＩＤです。
     */
    public static final String CONNECTION_TIMEOUT_ERROR = "CZ00108";


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private GeneralEquipRemoteCtrlDialogMsgSetter() {

    }


    /**
     * <p>[概 要] ダイアログメッセージを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param messageId メッセージＩＤ
     * @param processResult 処理結果
     */
    public static void setDialogMessage(BusinessComponentContext context, String messageId,
                    String processResult) {

        // クライアント応答電文の取得
        AbstractCsMessage reply = (AbstractCsMessage) context.get(ICsMessage.RESPONSE_MESSAGE_KEY);

        // ダイアログメッセージをクライアント応答電文へ格納
        reply.setDialogMessageId(messageId);
        reply.setDialogMessage(MessageHandlerUtil.getMessage(messageId));
        reply.setProcessResult(processResult);
        // コンポーネントコンテキストにクライアント応答電文をセット
        context.put(ICsMessage.RESPONSE_MESSAGE_KEY, reply);
    }


    /**
     * <p>[概 要] ダイアログメッセージを設定します。</p>
     * <p>[詳 細] msgValuseによって埋め込み文字列を指定します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param messageId メッセージＩＤ
     * @param msgValuse 埋め込み文字列
     * @param processResult 処理結果
     */
    public static void setDialogMessage(BusinessComponentContext context, String messageId,
                    Object[] msgValuse, String processResult) {

        // クライアント応答電文の取得
        AbstractCsMessage reply = (AbstractCsMessage) context.get(ICsMessage.RESPONSE_MESSAGE_KEY);

        // ダイアログメッセージをクライアント応答電文へ格納
        reply.setDialogMessageId(messageId);
        if (msgValuse != null) {
            reply.setDialogMessage(MessageHandlerUtil.getMessage(messageId, msgValuse));
        } else {
            reply.setDialogMessage(MessageHandlerUtil.getMessage(messageId));
        }
        reply.setProcessResult(processResult);
        // コンポーネントコンテキストにクライアント応答電文をセット
        context.put(ICsMessage.RESPONSE_MESSAGE_KEY, reply);
    }
}

/*
 * $Log: GeneralEquipRemoteCtrlDialogMsgSetter.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
