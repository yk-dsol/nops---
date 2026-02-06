package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.regintmeasdisp.regintmeasdispoutsdconnect;

import java.util.ArrayList;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.common.constants.YoukyuSbtConstants;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.equipstatmanage.equipstatmanage.EquipStatManageDistrbBC;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.equipstatmanage.equipstatmanage.RegIntMeasManageIdExpenReplyBO;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.equipstatmanage.equipstatmanage.RegIntMeasManageIdExpenReplyGroup;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.equipstatmanage.equipstatmanage.RegIntMeasManageIdExpenReqBO;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.equipstatmanage.equipstatmanage.SimExeReqCheckBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] 定間隔計測管理ID取得要求処理コンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/04/18 CWK2-0023 SP 対応。</p>
 * <p>[履 歴] 2007/11/05 v3_2-35 変更。</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福島 徹 初版
 * @author 2006/04/18 伊藤 正顕 CWK2-0023 SP 故障改修
 * @author 2007/11/05 野崎 啓史 v3_2-35 変更
 */
public class RegIntMeasManageIdGetReqBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RegIntMeasManageIdGetReqBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "定間隔計測管理ID取得要求処理";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(RegIntMeasManageIdGetReqBC.class);


    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public RegIntMeasManageIdGetReqBC(BusinessComponentContext context) {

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
                        .get(RegIntMeasManageIdGetReqMsgBO.PARAM_KEY);

        // サーバ実行ログ（要求）
        InformationLogHelper infoLogHelper = new InformationLogHelper();
        infoLogHelper.setUserId(req.getUserId());
        infoLogHelper.setExecutorName(FUNCTION_NAME);
        infoLogHelper.setMessageId(RegIntMeasDispOutsdConnectConstants.INFO_START);
        infoLogHelper.setMessageValues(new Object[] {FUNCTION_NAME});
        infoLogHelper.writeLog();

    }


    /**
     * <p>[概 要] 定間隔計測管理ID取得要求処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {

        // クライアント要求電文の取得
        AbstractCsMessage req = (AbstractCsMessage) context
                        .get(RegIntMeasManageIdGetReqMsgBO.PARAM_KEY);

        // 定間隔計測管理ＩＤ取得要求電文の取得
        RegIntMeasManageIdGetReqMsgBO msgBO = (RegIntMeasManageIdGetReqMsgBO)context.get(
                        RegIntMeasManageIdGetReqMsgBO.PARAM_KEY);

        // 定間隔計測管理ID払出要求電文編集
        RegIntMeasManageIdExpenReqBO reqBO = new RegIntMeasManageIdExpenReqBO(req);
        reqBO.setYoukyuSbt(YoukyuSbtConstants.REG_INT_MEASUREMENT);
        reqBO.setProcSbt(RegIntMeasManageIdExpenReqBO.PROCSBT_ENTRY);
        reqBO.setGamenId(msgBO.getGamenId());
        reqBO.setSessionId(msgBO.getSessionId());
        reqBO.setHwebFlg(msgBO.getHwebFlg());
        reqBO.setBillId(msgBO.getBillId());
        reqBO.setYokyupId(msgBO.getRemoteCtrlReqManageId());
        reqBO.setLimitCheckFlg(true);
        // v3_2-35 追加行
        reqBO.setDispLimChkFlg(msgBO.getDispLimChkFlg());

        RegIntMeasDispOutsdConnectUtil.setInformation(reqBO, this);
        context.put(RegIntMeasManageIdExpenReqBO.PARAM_KEY, reqBO);

        // ログ出力
        if (MHH.isDebug()) {
            MHH.debug("定間隔計測管理ID払出要求電文 [ " + reqBO.toString() + " ]");
        }

        // 設備状態管理機能 設備状態管理振分処理へ
        EquipStatManageDistrbBC equipStatManageDistrbBC = new EquipStatManageDistrbBC(
                        context);

        equipStatManageDistrbBC.action();

        // 定間隔計測管理ID払出応答ＢＯ
        RegIntMeasManageIdExpenReplyBO replyBO = (RegIntMeasManageIdExpenReplyBO) context
                        .get(RegIntMeasManageIdExpenReplyBO.PARAM_KEY);

        // ログ出力
        if (MHH.isDebug()) {
            MHH.debug("定間隔計測管理ID払出応答電文 [ " + replyBO.toString() + " ]");
        }

        RegIntMeasManageIdGetReplyMsgBO replyMsgBO = new RegIntMeasManageIdGetReplyMsgBO(req);

        // 定間隔計測管理ID取得応答電文編集
        editRegIntMeasManageIdGetReplyMsgBO(replyBO, replyMsgBO);

        RegIntMeasDispOutsdConnectUtil.setInformation(replyMsgBO, this);
        // コンポーネントコンテキストへ遠隔制御開始応答ＢＯをセット
        context.put(RegIntMeasManageIdGetReplyMsgBO.PARAM_KEY, replyMsgBO);

    }

    /**
     * <p>[概 要] 定間隔計測管理ID取得応答電文を編集します。</p>
     * <p>[詳 細] 定間隔計測管理ID払出応答電文を基に定間隔計測管理ID取得応答電文を編集します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param replyBO 定間隔計測管理ID払出応答電文
     * @param replyMsgBO 定間隔計測管理ID取得応答電文
     */
    private void editRegIntMeasManageIdGetReplyMsgBO(RegIntMeasManageIdExpenReplyBO replyBO,
                    RegIntMeasManageIdGetReplyMsgBO replyMsgBO) {

        // 処理結果を取得
        int procRslt = replyBO.getGroupList()[0].getProcResult();
        if (procRslt == RegIntMeasManageIdExpenReplyBO.PROCRESULT_NODATA) {
            // 処理結果が「対象情報転送装置なし」の場合

            replyMsgBO.setProcessResult(ProcessResultConstants.ERROR);
            replyMsgBO.setDialogMessageId(RegIntMeasDispOutsdConnectConstants.MEAS_NON_AVAIL);
            replyMsgBO.setDialogMessage(MessageHandlerUtil.getMessage(
                            RegIntMeasDispOutsdConnectConstants.MEAS_NON_AVAIL));
            replyMsgBO.setStatus(RegIntMeasManageIdGetReplyMsgBO.STATUS_ERROR);
            replyMsgBO.setErrorNaiyo(procRslt);

        } else if (procRslt == SimExeReqCheckBO.DISPLAY_LIMIT_ERROR) {
            // 処理結果が「表示数制限エラー」の場合
            replyMsgBO.setProcessResult(ProcessResultConstants.ERROR);
            replyMsgBO.setDialogMessageId(RegIntMeasDispOutsdConnectConstants.DISPLAY_LIMIT_ERROR);
            replyMsgBO.setDialogMessage(MessageHandlerUtil.getMessage(
                            RegIntMeasDispOutsdConnectConstants.DISPLAY_LIMIT_ERROR));
            replyMsgBO.setStatus(RegIntMeasManageIdGetReplyMsgBO.STATUS_ERROR);
            replyMsgBO.setErrorNaiyo(procRslt);

        } else if (procRslt == SimExeReqCheckBO.REQUEST_LIMIT_ERROR) {
            // 処理結果が「要求数制限エラー」の場合
            replyMsgBO.setProcessResult(ProcessResultConstants.ERROR);
            replyMsgBO.setStatus(RegIntMeasManageIdGetReplyMsgBO.STATUS_ERROR);
            replyMsgBO.setErrorNaiyo(procRslt);

        } else {
            // 処理結果が上記以外の場合

            replyMsgBO.setProcessResult(ProcessResultConstants.NORMAL);
            replyMsgBO.setStatus(RegIntMeasManageIdGetReplyMsgBO.STATUS_NORMAL);

            // エラー内容に「正常」を設定
            replyMsgBO.setErrorNaiyo(RegIntMeasManageIdGetReplyMsgBO.PROCRESULT_NORMAL);
            ArrayList groupList = new ArrayList();

            for (int count = 0; count < replyBO.getGroupNum(); count++) {
                // 対象情報転送装置数分以下の処理を行う

                RegIntMeasManageIdGetReplyMsgGroup group = new RegIntMeasManageIdGetReplyMsgGroup();
                RegIntMeasManageIdExpenReplyGroup replyGroup = new RegIntMeasManageIdExpenReplyGroup();
                replyGroup = replyBO.getGroupList()[count];
                // ID払出処理結果を設定
                group.setIdExpenProcResult(replyGroup.getProcResult());
                // 定間隔計測管理IDを設定
                group.setTeikanKid(replyGroup.getTeikanKid());
                // 情報転送装置IDを設定
                group.setXferId(replyGroup.getXferId());
                // 監視装置IDを設定
                group.setSotiId(replyGroup.getSotiId());
                groupList.add(group);

                // 処理結果の判定
                if (replyGroup.getProcResult() == RegIntMeasManageIdExpenReplyBO.PROCRESULT_DEMANDING) {
                    // 「既に要求中」の場合

                    // エラー内容に「既に要求中」を設定
                    replyMsgBO.setErrorNaiyo(RegIntMeasManageIdGetReplyMsgBO.PROCRESULT_DEMANDING);
                }
            }
            // 応答内容の返却
            replyMsgBO.setGroupList((RegIntMeasManageIdGetReplyMsgGroup[]) groupList
                            .toArray(new RegIntMeasManageIdGetReplyMsgGroup[groupList.size()]));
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

        AbstractCsMessage msgBO = (AbstractCsMessage) context
                        .get(RegIntMeasManageIdGetReqMsgBO.PARAM_KEY);

        // サーバ実行ログ（結果）
        InformationLogHelper infoLogHelper = new InformationLogHelper();
        infoLogHelper.setUserId(msgBO.getUserId());
        infoLogHelper.setExecutorName(FUNCTION_NAME);
        infoLogHelper.setMessageId(RegIntMeasDispOutsdConnectConstants.INFO_END);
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
 * $Log: RegIntMeasManageIdGetReqBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
