package jp.co.ntt_f.ops.operation.bizcomponent.support.supportbasic.supporthistoryentry;

import java.sql.SQLException;

import jp.co.ntt_f.ops.base.bizcomponent.AbstractBusinessTransactionComponent;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
// CWK2-0092FC2 削除行
//import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.common.bizcomponent.eventhistory.EventHistoryManageBO;
import jp.co.ntt_f.ops.common.bizcomponent.supportbasic.SComSupportEntryBC;
//CWK2-0028MA 追加開始
import jp.co.ntt_f.ops.common.bizcomponent.supportbasic.SComSupportEventInfoBO;
import jp.co.ntt_f.ops.common.bizcomponent.supportbasic.SComSupportEventInfoGetBC;
//CWK2-0028MA 追加終了
import jp.co.ntt_f.ops.common.constants.GekijinFlgConstants;
//CWK2-0028MA 追加開始
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
//CWK2-0028MA 追加終了
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.common.util.db.EventHistoryUtil;
import jp.co.ntt_f.ops.common.util.db.OpcStateManager;
import jp.co.ntt_f.ops.message.cs.support.supportbasic.common.SupportEntryBO;
import jp.co.ntt_f.ops.message.cs.support.supportbasic.common.SupportEntryReqBO;
import jp.co.ntt_f.ops.message.cs.support.supportbasic.common.SupportEntryResBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 対応履歴登録のビジネストランザクションクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/08/02 CWK2-0028MA  対応。
 *            2006/09/11 CWK2-0092FC2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 宋 万発 初版
 * @author 2006/08/02 内海 淳 CWK2-0028MA  対応
 * @author 2006/09/11 山口 優 CWK2-0092FC2 対応
 */
public class SupportHistoryEntryProcBT extends AbstractBusinessTransactionComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SupportHistoryEntryProcBT.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "対応履歴登録BT";

    /**
     * クラス名です。
     */
    private static final String CLASS_NAME = "SupportHistoryEntryProcBT";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(SupportHistoryEntryProcBT.class);

    /**
     * 開始ログのメッセージ ID です。
     */
    private static final String START_MESSAGE = "LZ00106";

    /**
     * 終了ログのメッセージ ID です。
     */
    private static final String END_MESSAGE = "LZ00107";

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージ ID です。
     */
    private static final String RELEASE_ERROR = "LZ00110";

    /**
     * 接続の取得に失敗した場合に出力する異常ログのメッセージ ID です。
     */
    private static final String CONNECTION_TIMEOUT_ERROR = "LZ00112";

    /**
     * 接続の取得に失敗した場合に出力する画面用のメッセージ ID です。
     */
    private static final String C_CONNECTION_TIMEOUT_ERROR = "CZ00108";

    /**
     * 機能のメッセージ ID です。
     */
    private static final String MESSAGEID = "BF06000";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public SupportHistoryEntryProcBT(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] コンポーネントのメイン処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
    */
    protected void doMain(BusinessComponentContext context)
            throws BusinessComponentException, EscapeBusinessComponentException {

        // 開始ログを出力する
        writeLog(context, START_MESSAGE, new String[]{FUNCTION_NAME});

        if (MHH.isDebug()) {
            MHH.debug("Start [" + CLASS_NAME + "] " + FUNCTION_NAME);
            MHH.debug("req:" + context.get(ICsMessage.REQUEST_MESSAGE_KEY));
        }

        // データソースコントローラの取得
        DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();
        // データコネクション
        DBConnection conn = null;
        // リクエストオブジェクトを取得
        SupportEntryReqBO req = (SupportEntryReqBO)
                            context.get(ICsMessage.REQUEST_MESSAGE_KEY);

        try {
            // コネクションの取得
            conn = dscProxy.getDBConnection(req.getOpcSbtCd());
            if (conn == null) {
                writeFatalLog(context, CONNECTION_TIMEOUT_ERROR, null);
                //エラー電文
                SupportEntryResBO resBO =
                    new SupportEntryResBO((AbstractCsMessage) context.get(ICsMessage.REQUEST_MESSAGE_KEY));

                // エラーメッセージの設定
                resBO.setDialogMessageId(C_CONNECTION_TIMEOUT_ERROR);
                resBO.setDialogMessage(
                    MessageHandlerUtil.getMessage(C_CONNECTION_TIMEOUT_ERROR));
                resBO.setProcessResult(ProcessResultConstants.ERROR);

                // レスポンスをコンテキストに登録
                context.put(ICsMessage.RESPONSE_MESSAGE_KEY, resBO);
                throw new EscapeBusinessComponentException();

            } else if (OpcStateManager.getGekijinFlg(conn, req.getOpcSbtCd())
                    == GekijinFlgConstants.CHANGE_DELIVERY) {
                // 激甚エラー

                WarningLogHelper logHelper = new WarningLogHelper();
                logHelper.setExecutorName(FUNCTION_NAME);
                logHelper.setUserId(req.getUserId());
                logHelper.setMessageId("LZ00118");
                logHelper.writeLog();

                // エラー電文
                SupportEntryResBO res =
                    new SupportEntryResBO((AbstractCsMessage) context.get(ICsMessage.REQUEST_MESSAGE_KEY));
                // エラーメッセージの設定
                res.setDialogMessageId("CZ00116");
                res.setDialogMessage(MessageHandlerUtil.getMessage("CZ00116"));
                res.setProcessResult(ProcessResultConstants.ERROR);

                // レスポンスをコンテキストに登録
                context.put(ICsMessage.RESPONSE_MESSAGE_KEY, res);
                throw new EscapeBusinessComponentException();

            }
            // コネクションの格納
            context.put(DB_CONNECTION_KEY, conn);

            // 処理実行
            IBusinessComponent bc = new SComSupportEntryBC(context);
            bc.action();
            //CWK2-0028MA 追加開始
            SupportEntryResBO resBo = (SupportEntryResBO) context.get(ICsMessage.RESPONSE_MESSAGE_KEY);
            SComSupportEventInfoBO eventBo = null;
            if (resBo.getProcessResult() != ProcessResultConstants.ERROR
                    && resBo.getTaiouId() != NullValueConstants.LONG_NULL) {
                // 対応履歴情報の検索を行う。
                eventBo = new SComSupportEventInfoBO(resBo);
                eventBo.setTaiouRid(resBo.getTaiouRid());
                eventBo = getSupportEventInfo(eventBo, context);
                if (eventBo.getSitenCd() == NullValueConstants.INT_NULL) {
                    // 対応履歴情報に値が設定されていない場合は、対応基本情報の検索を行う。
                    eventBo = new SComSupportEventInfoBO(resBo);
                    eventBo.setTaiouId(resBo.getTaiouId());
                    eventBo = getSupportEventInfo(eventBo, context);
                }
            }
            //CWK2-0028MA 追加終了
            conn.commit();
            conn.close();
            conn = null;

            //CWK2-0028MA 削除開始
            //SupportEntryResBO resBo = (SupportEntryResBO) context.get(ICsMessage.RESPONSE_MESSAGE_KEY);
            //CWK2-0028MA 削除終了
            if (resBo.getProcessResult() != ProcessResultConstants.ERROR) {
                // イベント履歴の追加
                SupportEntryBO dataBo = req.getEntryData();
                if (dataBo == null) {
                    dataBo = new SupportEntryBO();
                }
                EventHistoryManageBO bo = new EventHistoryManageBO(req);
                bo.setItemNumId(EventHistoryManageBO.ITEMNUMID_INSERT);
                bo.setSenderFunctionName(req.getSenderFunctionName());
                bo.setOpcSbtCd(req.getOpcSbtCd());
                bo.setMessageId(MESSAGEID);
                bo.setUserId(req.getUserId());
                bo.setCompanyNm(req.getCompanyNm());
                bo.setBusyoNm(req.getBusyoNm());
                bo.setPersonalUserName(req.getPersonalUserName());
                bo.setSenderIpAddress(req.getSenderIpAddress());
                //CWK2-0028MA 修正開始
                //bo.setSitenCd(dataBo.getSitenCd());
                //bo.setEigyoCd(dataBo.getEigyoCd());
                //bo.setScCd(dataBo.getScCd());
                //bo.setBillId(dataBo.getBillId());
                //bo.setBillTaNm(dataBo.getBillTaNm());
                //bo.setFloorCd(dataBo.getFloorCd());
                //bo.setFloorTaNm(dataBo.getFloorTaNm());
                //bo.setSotiId(dataBo.getSotiId());
                //bo.setTaiouSotNm(dataBo.getTaiouSotNm());
                //bo.setSisnkaiSotaCd(dataBo.getSisnkaiSotaCd());
                //bo.setSisnjgshCd(dataBo.getSisnjgshCd());
                //bo.setSisnkaiTaNm(dataBo.getSisnkaiTaNm());
                //// 警報内容名称、警報種別名称、対応分類名称を設定します
                //bo.setKeihouNm(req.getKeihouNm());
                //bo.setTaioubunruiNm(req.getTaioubunruiNm());
                //bo.setKeihousbtNm(req.getKeihousbtNm());
                //// ビル資産管理会社履歴IDを設定します。
                //bo.setSisnkaiBkRid(resBo.getSisnkaiBkRid());
                if (eventBo != null) {
                    bo.setSitenCd(eventBo.getSitenCd());
                    bo.setSitenRid(eventBo.getSitenRid());
                    bo.setEigyoCd(eventBo.getEigyoCd());
                    bo.setEigyoRid(eventBo.getEigyoRid());
                    bo.setScCd(eventBo.getScCd());
                    bo.setScRid(eventBo.getScRid());
                    bo.setBillId(eventBo.getBillId());
                    bo.setBillRid(eventBo.getBillRid());
                    bo.setBillTaNm(eventBo.getBillTaNm());
                    bo.setFloorCd(eventBo.getFloorCd());
                    bo.setFloorTaNm(eventBo.getFloorTaNm());
                    bo.setSotiId(eventBo.getSotiId());
                    bo.setKsouchiRid(eventBo.getKsouchiRid());
                    bo.setTaiouSotNm(eventBo.getTaiouSotNm());
                    bo.setSisnkaiBiCd(eventBo.getSisnkaiBkCd());
                    bo.setSisnkaiBkRid(eventBo.getSisnkaiBkRid());
                    bo.setSisnkaiSotaCd(eventBo.getSisnkaiSotaCd());
                    bo.setSisnkaiSoRid(eventBo.getSisnkaiSoRid());
                    bo.setSisnkaiTaNm(eventBo.getSisnkaiTaNm());
                    bo.setSisnjgshCd(eventBo.getSisnjgshCd());
                    bo.setSisnjgshRid(eventBo.getSisnjgshRid());
                    bo.setKeihouNm(eventBo.getKeihouNm());
                    bo.setKeihousbtNm(eventBo.getKeihousbtNm());
                    bo.setTaioubunruiNm(eventBo.getTaioubunruiNm());
                    bo.setEventContentsValues(new String[] {eventBo.getTaiouNo()});
                }
                //CWK2-0028MA 修正終了

                EventHistoryUtil.addEventHistory(bo);
            }
        } catch (EscapeBusinessComponentException e) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException es) {
                    throw new BusinessComponentException(es.getMessage(), es);
                }
            }
            throw e;
        } catch (BusinessComponentException e) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException es) {
                    throw new BusinessComponentException(es.getMessage(), es);
                }
            }
            throw e;
        } catch (Exception e) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException es) {
                    throw new BusinessComponentException(es.getMessage(), es);
                }
            }
            throw new BusinessComponentException(e.getMessage(), e);
        } finally {
            if (conn != null) {
                try {
                    conn.close();
                } catch (SQLException e) {
                    writeWarningLog(context, RELEASE_ERROR, e);
                }
            }

            if (MHH.isDebug()) {
                MHH.debug("res:" + context.get(ICsMessage.RESPONSE_MESSAGE_KEY));
                MHH.debug("End [" + CLASS_NAME + "] " + FUNCTION_NAME);
            }

            // 終了ログを出力する
            writeLog(context, END_MESSAGE, new String[]{FUNCTION_NAME});
        }
    }

    // CWK2-0092FC2 削除開始
//    /**
//     * <p>[概 要] 例外発生時の処理を実行します。</p>
//     * <p>[詳 細] 例外発生時の処理を行います。</p>
//     * <p>[備 考] CWK2-0092FC2 対応により削除。</p>
//     * @param context 共有オブジェクト格納オブジェクト
//     * @param e Exceptionから派生した例外
//     * @throws BusinessComponentException 例外発生時処理の実行に失敗した場合
//     * @throws EscapeBusinessComponentException 例外発生時処理の実行に失敗した場合
//     */
//    protected void doCatch(BusinessComponentContext context, Exception e) throws BusinessComponentException,
//            EscapeBusinessComponentException {
//        //CWK2-0028MA 追加開始
//        if (e != null && e instanceof EscapeBusinessComponentException) {
//            return;
//        }
//        //CWK2-0028MA 追加終了
//        AbstractCsMessage req = (AbstractCsMessage) context.get(ICsMessage.REQUEST_MESSAGE_KEY);
//        ErrorLogHelper logHelper = new ErrorLogHelper();
//        logHelper.setExecutorName(FUNCTION_NAME);
//        logHelper.setUserId(req.getUserId());
//        logHelper.setException(e);
//        logHelper.writeLog();
//    }
    // CWK2-0092FC2 削除終了

    //CWK2-0028MA 追加開始
    /**
     * <p>[概 要] 操作履歴登録用対応基本情報の取得機能を呼び出します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param eventBo 操作履歴登録情報
     * @param context 共有オブジェクト格納オブジェクト
     * @return 操作履歴登録用対応基本情報
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    private SComSupportEventInfoBO getSupportEventInfo(SComSupportEventInfoBO eventBo, BusinessComponentContext context)
            throws BusinessComponentException, EscapeBusinessComponentException {

        context.put(SComSupportEventInfoBO.REQUEST_MESSAGE_KEY, eventBo);
        SComSupportEventInfoGetBC eventBc = new SComSupportEventInfoGetBC(context);
        eventBc.action();
        return (SComSupportEventInfoBO)context.get(SComSupportEventInfoBO.RESPONSE_MESSAGE_KEY);
    }
    //CWK2-0028MA 追加終了

    /**
     * <p>[概 要] 実行機能名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 実行機能名
     */
    public String getFunctionName() {
        return FUNCTION_NAME;
    }

    /**
     * <p>[概 要] 異常ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param msgId ログ出力メッセージID
     * @param e 警告ログの出力原因となった例外
     */
    private void writeFatalLog(BusinessComponentContext context, String msgId, Exception e) {
        AbstractCsMessage req = (AbstractCsMessage) context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId(req.getUserId());
        logHelper.setMessageId(msgId);
        logHelper.setException(e);
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] 警告ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param msgId ログ出力メッセージID
     * @param e 警告ログの出力原因となった例外
     */
    private void writeWarningLog(BusinessComponentContext context, String msgId, Exception e) {
        AbstractCsMessage req = (AbstractCsMessage) context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        WarningLogHelper logHelper = new WarningLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId(req.getUserId());
        logHelper.setMessageId(msgId);
        logHelper.setException(e);
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] 情報ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param msgId ログ出力メッセージID
     * @param msgValues メッセージ編集パラメータ
     */
    public void writeLog(BusinessComponentContext context, String msgId, Object[] msgValues) {
        AbstractCsMessage req = (AbstractCsMessage) context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        InformationLogHelper logHelper = new InformationLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId(req.getUserId());
        logHelper.setMessageId(msgId);
        logHelper.setMessageValues(msgValues);
        logHelper.writeLog();
    }
}

/*
 * $Log: SupportHistoryEntryProcBT.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
