package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.equipchgnotice.equipchgnotice;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.ntt_f.ops.operation.mdb.equipinfoget.equipchgnotice.equipchgnotice.EquipChgNoticeBO;
import jp.co.ntt_f.ops.operation.mdb.equipinfoget.equipchgnotice.equipchgnotice.EquipChgNoticeGroup;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 設備変更通知要求振分処理ビジネスコンポーネントです。</p>
 * <p>[詳 細] 設備変更通知要求振分処理を実行します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 長野 初美
 */
public class EquipChgNoticeReqDistrbBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EquipChgNoticeReqDistrbBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名（処理名）です。
     */
    private static final String FUNCTION_NAME = EquipChgNoticeConstants.FUNCTION_NAME_DISTRB;

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(EquipChgNoticeReqDistrbBC.class);

    /**
     * プログラム名です。
     */
    private static final String PG_NAME = "EquipChgNoticeReqDistrbBC";

    /**
     * 処理開始時のメッセージ ID です。
     */
    private static final String INFO_START = "LZ00106";

    /**
     * 処理終了時のメッセージ ID です。
     */
    private static final String INFO_END = "LZ00107";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public EquipChgNoticeReqDistrbBC() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public EquipChgNoticeReqDistrbBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] 初期処理を行います。</p>
     * <p>[詳 細] 開始ログを出力します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 初期処理実行に失敗した場合
     * @throws EscapeBusinessComponentException 初期処理実行に失敗した場合
     */
    protected void init(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {
        AbstractCsMessage req = (AbstractCsMessage) context
                        .get(ICsMessage.REQUEST_MESSAGE_KEY);
        InformationLogHelper infoLogHelper = new InformationLogHelper();
        infoLogHelper.setExecutorName(FUNCTION_NAME);
        infoLogHelper.setUserId(req.getUserId());
        infoLogHelper.setMessageId(INFO_START);
        infoLogHelper.setMessageValues(new Object[] {FUNCTION_NAME});
        infoLogHelper.writeLog();
    }

    /**
     * <p>[概 要] 設備変更通知要求振分処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 設備変更通知要求振分処理に失敗した場合
     * @throws EscapeBusinessComponentException 設備変更通知要求振分処理に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {

        // 設備変更通知電文取得
        EquipChgNoticeBO recvBO = (EquipChgNoticeBO) context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        if (MHH.isDebug()) {
            MHH.debug("設備変更通知：" + recvBO.toString());
        }

        if (recvBO.getStartEndSbt() == EquipChgNoticeBO.END) {

            // 開始・終了識別が"終了"の場合、繰り返し数分以下の処理を行う
            for (int i = 0; i < recvBO.getGroupNum(); i++) {

                EquipChgNoticeGroup group = recvBO.getGroupList()[i];
                if (MHH.isDebug()) {
                    MHH.debug("繰り返し：" + (i + 1) + "回目"
                              + "    設備変更通知：" + group.toString());
                }

                // センタ接続装置追加依頼電文に項目を設定
                CenterConnectEquipAddBO equipAddBO = new CenterConnectEquipAddBO();
                // データ作成対象 ID を文字列から数値に変換し、履歴 ID にセットする
                equipAddBO.setRirekilId(Long.parseLong(group.getDataSatblId()));
                equipAddBO.setSotiIfCd(group.getSotiIfCd());
                equipAddBO.setUpdateFlg(group.getUpdateFlg());

                // コンテキストにセット
                context.put(CenterConnectEquipAddBO.PARAM_KEY, equipAddBO);

                if (group.getUpdTablNm().equals(EquipChgNoticeGroup.CENTER_DIV)) {
                    if (group.getUpdateFlg() == EquipChgNoticeGroup.UPDFLG_ADD) {

                        // 設備変更通知センタ接続装置追加処理
                        EquipChgNoticeCenterConnectEquipAddBC bc
                                    = new EquipChgNoticeCenterConnectEquipAddBC(context);
                        bc.action();
                    }
                } else if (group.getUpdTablNm().equals(EquipChgNoticeGroup.XFER)) {
                    if (group.getUpdateFlg() == EquipChgNoticeGroup.UPDFLG_ADD
                                    || group.getUpdateFlg() == EquipChgNoticeGroup.UPDFLG_UPD) {

                        // 設備変更通知情報転送装置追加・変更処理
                        EquipChgNoticeInfoTransEquipAddChgBC bc
                                    = new EquipChgNoticeInfoTransEquipAddChgBC(context);
                        bc.action();
                    }
                } else if (group.getUpdTablNm().equals(EquipChgNoticeGroup.SOTI)) {
                    if (group.getUpdateFlg() == EquipChgNoticeGroup.UPDFLG_ADD
                                    || group.getUpdateFlg() == EquipChgNoticeGroup.UPDFLG_DEL) {

                        // 設備変更通知監視装置追加・削除処理
                        EquipChgNoticeMonitorEquipAddDelBC bc
                                    = new EquipChgNoticeMonitorEquipAddDelBC(context);
                        bc.action();
                    }
                }
            }
        }
    }

    /**
     * <p>[概 要] 終了処理を行います。</p>
     * <p>[詳 細] 終了ログを出力します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 終了処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 終了処理の実行に失敗した場合
     */
    protected void fin(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {
        AbstractCsMessage req = (AbstractCsMessage) context
                        .get(ICsMessage.REQUEST_MESSAGE_KEY);
        InformationLogHelper infoLogHelper = new InformationLogHelper();
        infoLogHelper.setExecutorName(FUNCTION_NAME);
        infoLogHelper.setUserId(req.getUserId());
        infoLogHelper.setMessageId(INFO_END);
        infoLogHelper.setMessageValues(new Object[] {FUNCTION_NAME});
        infoLogHelper.writeLog();
    }

    /**
     * <p>[概 要] 実行機能名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 実行機能名
     */
    public String getFunctionName() {
        return FUNCTION_NAME;
    }
}

/*
 * $Log: EquipChgNoticeReqDistrbBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */