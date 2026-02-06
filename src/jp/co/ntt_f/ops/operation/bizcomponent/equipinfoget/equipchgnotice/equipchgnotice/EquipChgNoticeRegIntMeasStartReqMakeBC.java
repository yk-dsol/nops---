package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.equipchgnotice.equipchgnotice;

import java.util.ArrayList;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.YoukyuSbtConstants;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.equipstatmanage.equipstatmanage.AbstractEquipStatManageBO;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.equipstatmanage.equipstatmanage.EquipStatManageDistrbBC;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.equipstatmanage.equipstatmanage.RegIntMeasManageIdExpenReplyBO;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.equipstatmanage.equipstatmanage.RegIntMeasManageIdExpenReplyGroup;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.equipstatmanage.equipstatmanage.RegIntMeasManageIdExpenReqBO;
import jp.co.ntt_f.ops.operation.mdb.equipinfoget.regintmeasreq.regintmeasreq.RegIntMeasStartReqBO;
import jp.co.ntt_f.ops.operation.mdb.equipinfoget.regintmeasreq.regintmeasreq.RegIntMeasStartReqGroup;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 設備変更通知定間隔計測開始要求作成ビジネスコンポーネントです。</p>
 * <p>[詳 細] 設備変更通知定間隔計測開始要求作成処理を実行します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 長野 初美
 */
public class EquipChgNoticeRegIntMeasStartReqMakeBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EquipChgNoticeRegIntMeasStartReqMakeBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名（処理名）です。
     */
    private static final String FUNCTION_NAME = EquipChgNoticeConstants.FUNCTION_NAME_MAKE;

    /**
     * 機能 ID です。
     */
    private static final String FUNCTION_ID = EquipChgNoticeConstants.FUNCTION_ID;

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(EquipChgNoticeRegIntMeasStartReqMakeBC.class);

    /**
     * プログラム名です。
     */
    private static final String PG_NAME = "EquipChgNoticeRegIntMeasStartReqMakeBC";

    /**
     * 処理開始時のメッセージ ID です。
     */
    private static final String INFO_START = "LZ00106";

    /**
     * 処理終了時のメッセージ ID です。
     */
    private static final String INFO_END = "LZ00107";

    /**
     * 設備変更通知機能のエラーメッセージ ID です。
     */
    private static final String ERR_EQUIPCHGNOTICE = "LC13001";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public EquipChgNoticeRegIntMeasStartReqMakeBC() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public EquipChgNoticeRegIntMeasStartReqMakeBC(BusinessComponentContext context) {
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
        InformationLogHelper infoLogHelper = new InformationLogHelper();
        infoLogHelper.setExecutorName(FUNCTION_NAME);
        infoLogHelper.setMessageId(INFO_START);
        infoLogHelper.setMessageValues(new Object[] {FUNCTION_NAME});
        infoLogHelper.writeLog();
    }

    /**
     * <p>[概 要] 設備変更通知定間隔計測開始要求作成処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 設備変更通知定間隔計測開始要求作成処理に失敗した場合
     * @throws EscapeBusinessComponentException 設備変更通知定間隔計測開始要求作成処理に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {

        // ビル要求情報取得
        BilReqInfoBO bilInfoBO = (BilReqInfoBO) context.get(BilReqInfoBO.PARAM_KEY);

        if (bilInfoBO == null) {
            // ビル要求情報が存在しない
            if (MHH.isDebug()) {
                MHH.debug("ビル要求情報なし");
            }
            return;
        }

        ArrayList msgList = new ArrayList();

        for (int i = 0; i < bilInfoBO.getGroupNum(); i++) {
            BilReqInfoGroup group = bilInfoBO.getGroupList()[i];
            if (MHH.isDebug()) {
                MHH.debug("繰り返し：" + (i + 1) + "回目"
                          + "    ビル要求情報：" + group.toString());
            }

            // 定間隔計測管理 ID 払出要求を編集する
            RegIntMeasManageIdExpenReqBO expenReqBO = new RegIntMeasManageIdExpenReqBO();
            expenReqBO.setSenderFunctionId(FUNCTION_ID);
            expenReqBO.setSenderFunctionName(FUNCTION_NAME);
            expenReqBO.setUserId(group.getUserId());
            expenReqBO.setPersonalUserId(group.getUserId());
            expenReqBO.setTermId(group.getTermId());
            expenReqBO.setSenderIpAddress(group.getIpAddress());
            expenReqBO.setYoukyuSbt(YoukyuSbtConstants.REG_INT_MEASUREMENT);
            expenReqBO.setProcSbt(AbstractEquipStatManageBO.PROCSBT_ENTRY);
            expenReqBO.setGamenId(group.getGamenId());
            expenReqBO.setSessionId(group.getSessionId());
            expenReqBO.setHwebFlg(group.getHwebFlg());
            expenReqBO.setBillId(group.getBillId());
            if (MHH.isDebug()) {
                MHH.debug("定間隔計測管理 ID 払出要求：" + expenReqBO.toString());
            }
            // コンテキストにセット
            context.put(AbstractEquipStatManageBO.PARAM_KEY, expenReqBO);

            EquipStatManageDistrbBC equipStatManageDistrbBC = new EquipStatManageDistrbBC(context);
            equipStatManageDistrbBC.action();

            // 設備状態管理機能から定間隔計測管理 ID 払出応答を受信
            RegIntMeasManageIdExpenReplyBO expenReplyBO
                                = (RegIntMeasManageIdExpenReplyBO) context
                                .get(RegIntMeasManageIdExpenReplyBO.PARAM_KEY);
            if (MHH.isDebug()) {
                MHH.debug("定間隔計測管理 ID 払出応答：" + expenReplyBO.toString());
            }

            boolean nodataFlg = true;
            boolean demandingFlg = true;
            boolean normalFlg = false;
            RegIntMeasManageIdExpenReplyGroup expenReplyGroup = null;
            ArrayList groupList = new ArrayList();
            for (int j = 0; j < expenReplyBO.getGroupNum(); j++) {
                expenReplyGroup = expenReplyBO.getGroupList()[j];
                if (expenReplyGroup.getProcResult()
                                == RegIntMeasManageIdExpenReplyBO.PROCRESULT_NORMAL
                                || expenReplyGroup.getProcResult()
                                == RegIntMeasManageIdExpenReplyBO.PROCRESULT_DEMANDING) {
                    normalFlg = true;

                    // 定間隔計測開始要求を編集
                    RegIntMeasStartReqGroup sendGroup = new RegIntMeasStartReqGroup();
                    sendGroup.setStatKind(expenReplyGroup.getProcResult());
                    sendGroup.setTeikanKid(expenReplyGroup.getTeikanKid());
                    sendGroup.setXferId(expenReplyGroup.getXferId());
                    sendGroup.setSotiId(expenReplyGroup.getSotiId());
                    // 一時格納用リストにセット
                    groupList.add(sendGroup);
                }
                if (expenReplyGroup.getProcResult()
                                != RegIntMeasManageIdExpenReplyBO.PROCRESULT_DEMANDING) {
                    demandingFlg = false;
                }
                if (expenReplyGroup.getProcResult()
                                != RegIntMeasManageIdExpenReplyBO.PROCRESULT_NODATA) {
                    nodataFlg = false;
                }
            }
            if (demandingFlg) {
                // 処理結果が全て"既に要求中"の場合
                if (MHH.isDebug()) {
                    MHH.debug("処理結果が全て\"既に要求中\"。処理をスキップします。");
                }
                continue;
            }
            if (nodataFlg) {
                // 処理結果が全て"対象装置無"の場合
                // エラーログを出力
                writeEquipChgNoticeErrorLog(expenReqBO, expenReplyGroup.getProcResult());
                if (MHH.isDebug()) {
                    MHH.debug("処理結果が全て\"対象装置無\"。処理をスキップします。");
                }
                continue;
            }
            if (normalFlg) {
                // 処理結果が"正常"または"既に要求中"の場合
                RegIntMeasStartReqBO sendBO = new RegIntMeasStartReqBO();
                sendBO.setBillId(group.getBillId());
                // 一時格納用リストを配列に変換して、繰り返し部にセット
                sendBO.setGroupList((RegIntMeasStartReqGroup[])groupList.toArray(
                                new RegIntMeasStartReqGroup[groupList.size()]));
                // 定間隔計測開始要求を一時格納用リストにセット
                msgList.add(sendBO);
            }
        }
        RegIntMeasStartReqList sendBOList = new RegIntMeasStartReqList();

        // 一時格納用リストを配列に変換して、定間隔計測開始要求リストにセット
        sendBOList.setRegIntMeasStartReqList((RegIntMeasStartReqBO[])msgList.toArray(
                        new RegIntMeasStartReqBO[msgList.size()]));
        if (MHH.isDebug()) {
            MHH.debug("定間隔計測開始要求リスト：" + sendBOList.toString());
        }

        // コンテキストにセット
        context.put(RegIntMeasStartReqList.PARAM_KEY, sendBOList);
    }

    /**
     * <p>[概 要] 設備変更通知機能のエラーログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param expenReqBO 定間隔計測管理 ID 払出要求
     * @param procResult 処理結果
     */
    private static void writeEquipChgNoticeErrorLog(
                    RegIntMeasManageIdExpenReqBO expenReqBO, int procResult) {
        ErrorLogHelper logHelper = new ErrorLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId(expenReqBO.getUserId());
        logHelper.setMessageId(ERR_EQUIPCHGNOTICE);
        logHelper.setMessageValues(new Object[] {expenReqBO, new Integer(procResult)});
        logHelper.writeLog();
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
        InformationLogHelper infoLogHelper = new InformationLogHelper();
        infoLogHelper.setExecutorName(FUNCTION_NAME);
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
 * $Log: EquipChgNoticeRegIntMeasStartReqMakeBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */