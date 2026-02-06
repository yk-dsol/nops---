package jp.co.ntt_f.ops.operation.bizcomponent.support.supportbasic.common;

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
//CWK2-0028MA 追加開始
import jp.co.ntt_f.ops.common.bizcomponent.supportbasic.SComSupportEventInfoBO;
import jp.co.ntt_f.ops.common.bizcomponent.supportbasic.SComSupportEventInfoGetBC;
//CWK2-0028MA 追加終了
import jp.co.ntt_f.ops.common.bizcomponent.supportbasic.SComSupportStatusChgAndDelBC;
// III-V1-5-1 削除行
//import jp.co.ntt_f.ops.common.constants.GekijinFlgConstants;
//CWK2-0028MA 追加開始
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
//CWK2-0028MA 追加終了
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.common.constants.SupportInfoReqSbtCdConstants;
import jp.co.ntt_f.ops.common.util.db.EventHistoryUtil;
// III-V1-5-1 削除行
//import jp.co.ntt_f.ops.common.util.db.OpcStateManager;
// III-V1-5-1 追加行
import jp.co.ntt_f.ops.common.util.db.OperatingSiteStateManager;
import jp.co.ntt_f.ops.message.cs.support.common.SComSupportStatusChgAndDelBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 対応完了・再対応・対応履歴削除のトランザクション制御クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE8</p>
 * <p>[履 歴] 2006/02/21 CWK2-0089 SI3 リソース改善対応。
 *            2006/06/12 CWK2-0158PT2 対応。
 *            2006/08/02 CWK2-0028MA  対応。
 *            2006/09/11 CWK2-0092FC2 対応。
 *            2017/05/15 III-V1-5-1 変更。</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.5 $</p>
 * @author 宋 万発 初版
 * @author 2006/02/21 内海 淳 CWK2-0089 SI3 リソース改善対応
 * @author 2006/06/12 藤本 勇人 CWK2-0158PT2 対応
 * @author 2006/08/02 内海 淳   CWK2-0028MA  対応
 * @author 2006/09/11 山口 優   CWK2-0092FC2 対応
 * @author 2017/05/15 李 恵真   III-V1-5-1 変更
 */
public class SComSupportStatusChgAndDelBT
        extends AbstractBusinessTransactionComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SComSupportStatusChgAndDelBT.java,v 1.5 2017/05/23 06:34:03 h-lee Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "対応完了・再対応・対応履歴削除のトランザクション制御";

    /**
     * クラス名です。
     */
    private static final String CLASS_NAME = "SComSupportStatusChgAndDelBT";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(SComSupportStatusChgAndDelBT.class);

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
     * イベント履歴用登録パターンＩＤ(対応基本)です。
     */
    private static final String MESSAGEID = "BF05071";

    /**
     * イベント履歴用登録パターンＩＤ(対応履歴)です。
     */
    private static final String MESSAGEID_R = "BF06011";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public SComSupportStatusChgAndDelBT(BusinessComponentContext context) {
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
    protected void doMain(BusinessComponentContext context) throws BusinessComponentException,
            EscapeBusinessComponentException {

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
        SComSupportStatusChgAndDelBO req = (SComSupportStatusChgAndDelBO) context.get(ICsMessage.REQUEST_MESSAGE_KEY);

        try {
            // コネクションの取得
            conn = dscProxy.getDBConnection(req.getOpcSbtCd());
            if (conn == null) {
                writeFatalLog(context, CONNECTION_TIMEOUT_ERROR, null);

                // エラーメッセージの設定
                req.setDialogMessageId(C_CONNECTION_TIMEOUT_ERROR);
                req.setDialogMessage(MessageHandlerUtil.getMessage(C_CONNECTION_TIMEOUT_ERROR));
                req.setProcessResult(ProcessResultConstants.ERROR);

                // レスポンスをコンテキストに登録
                context.put(ICsMessage.RESPONSE_MESSAGE_KEY, req);
                throw new EscapeBusinessComponentException();
            // III-V1-5-1 変更開始
            //} else if (OpcStateManager.getGekijinFlg(conn, req.getOpcSbtCd())
            //        == GekijinFlgConstants.CHANGE_DELIVERY) {
                //// 激甚エラー
            } else if (!OperatingSiteStateManager.isOperatingSite(conn)){
                //運用中サイトチェックエラー
            // III-V1-5-1 変更終了    
                WarningLogHelper logHelper = new WarningLogHelper();
                logHelper.setExecutorName(FUNCTION_NAME);
                logHelper.setUserId(req.getUserId());
                logHelper.setMessageId("LZ00118");
                logHelper.writeLog();

                // エラーメッセージの設定
                req.setDialogMessageId("CZ00116");
                req.setDialogMessage(MessageHandlerUtil.getMessage("CZ00116"));
                req.setProcessResult(SComSupportStatusChgAndDelBO.ERROR_SVRE);

                // レスポンスをコンテキストに登録
                context.put(ICsMessage.RESPONSE_MESSAGE_KEY, req);
                throw new EscapeBusinessComponentException();

            }
            // コネクションの格納
            context.put(DB_CONNECTION_KEY, conn);
            // ビジネスコンポーネント
            // 呼出共通ビジネスコンポーネント
            IBusinessComponent bc = new SComSupportStatusChgAndDelBC(context);
            //CWK2-0028MA 追加開始
            SComSupportEventInfoBO[] eventBo = null;
            //CWK2-0028MA 追加終了

            //CWK2-0089 SI3 リソース改善 修正開始
            try {
                //CWK2-0028MA 追加開始
                if (SupportInfoReqSbtCdConstants.DELETE_R == req.getReqSbtCd()) {
                    eventBo = new SComSupportEventInfoBO[req.getTaiouRidList().length];
                    for (int i = 0; i < req.getTaiouRidList().length; i++) {
                        if (req.getTaiouRidList()[i] != NullValueConstants.LONG_NULL) {
                            // 対応履歴情報の検索を行う。
                            eventBo[i] = new SComSupportEventInfoBO(req);
                            eventBo[i].setTaiouRid(req.getTaiouRidList()[i]);
                            eventBo[i] = getSupportEventInfo(eventBo[i], context);
                            if (eventBo[i].getSitenCd() == NullValueConstants.INT_NULL
                                    && eventBo[i].getTaiouId() != NullValueConstants.LONG_NULL) {
                                // 対応履歴情報に値が設定されていない場合は、対応基本情報の検索を行う。
                                long taiouId = eventBo[i].getTaiouId();
                                eventBo[i] = new SComSupportEventInfoBO(req);
                                eventBo[i].setTaiouId(taiouId);
                                eventBo[i] = getSupportEventInfo(eventBo[i], context);
                            }
                        }
                    }
                } else {
                    // 対応基本情報の検索を行う。
                    eventBo = new SComSupportEventInfoBO[req.getTaiouIdList().length];
                    for (int i = 0; i < req.getTaiouIdList().length; i++) {
                        if (req.getTaiouIdList()[i] != NullValueConstants.LONG_NULL) {
                            eventBo[i] = new SComSupportEventInfoBO(req);
                            eventBo[i].setTaiouId(req.getTaiouIdList()[i]);
                            eventBo[i] = getSupportEventInfo(eventBo[i], context);
                        }
                    }
                }
                //CWK2-0028MA 追加終了

                bc.action();
            } catch (EscapeBusinessComponentException e) {
            }
            //bc.action();
            //CWK2-0089 SI3 リソース改善 修正終了

            // 更新結果格納BO
            AbstractCsMessage res = (AbstractCsMessage) context.get(ICsMessage.RESPONSE_MESSAGE_KEY);
            if (res == null || res.getProcessResult() == null) {
                throw new BusinessComponentException("###実行結果未設定###");
            }

            // 業務ロジックエラー
            if (!res.isProcessResultNormal()) {
                throw new EscapeBusinessComponentException();
            }

            conn.commit();
            // CWK2-0092FC2 追加開始
            conn.close();
            conn = null;
            // CWK2-0092FC2 追加終了

            // イベント履歴を登録する
            if (MHH.isDebug()) {
                MHH.debug("### イベント履歴登録開始");
            }
            // イベント履歴管理機能実行
            //CWK2-0028MA 修正開始
            //EventHistoryManageBO bo = new EventHistoryManageBO(req);
            //
            //if (SupportInfoReqSbtCdConstants.FIN == req.getReqSbtCd()) {
            //    bo.setMessageId(MESSAGEID);
            //    bo.setItemNumId(EventHistoryManageBO.ITEMNUMID_OTHER);
            //
            //    EventHistoryUtil.addEventHistory(bo);
            //} else if (SupportInfoReqSbtCdConstants.DELETE == req.getReqSbtCd()) {
            //    bo.setMessageId(MESSAGEID);
            //    bo.setItemNumId(EventHistoryManageBO.ITEMNUMID_DELETE);
            //
            //    EventHistoryUtil.addEventHistory(bo);
            //} else if (SupportInfoReqSbtCdConstants.DELETE_R == req.getReqSbtCd()) {
            //    bo.setMessageId(MESSAGEID_R);
            //    bo.setItemNumId(EventHistoryManageBO.ITEMNUMID_DELETE);
            //
            //    EventHistoryUtil.addEventHistory(bo);
            //}
            EventHistoryManageBO bo = null;

            if (SupportInfoReqSbtCdConstants.FIN == req.getReqSbtCd()) {
                for (int i = 0; i < req.getTaiouIdList().length; i++) {
                    bo = new EventHistoryManageBO(req);
                    bo.setMessageId(MESSAGEID);
                    bo.setItemNumId(EventHistoryManageBO.ITEMNUMID_OTHER);

                    if (eventBo[i] != null) {
                        bo.setSitenCd(eventBo[i].getSitenCd());
                        bo.setSitenRid(eventBo[i].getSitenRid());
                        bo.setEigyoCd(eventBo[i].getEigyoCd());
                        bo.setEigyoRid(eventBo[i].getEigyoRid());
                        bo.setScCd(eventBo[i].getScCd());
                        bo.setScRid(eventBo[i].getScRid());
                        bo.setBillId(eventBo[i].getBillId());
                        bo.setBillRid(eventBo[i].getBillRid());
                        bo.setBillTaNm(eventBo[i].getBillTaNm());
                        bo.setFloorCd(eventBo[i].getFloorCd());
                        bo.setFloorTaNm(eventBo[i].getFloorTaNm());
                        bo.setSotiId(eventBo[i].getSotiId());
                        bo.setKsouchiRid(eventBo[i].getKsouchiRid());
                        bo.setTaiouSotNm(eventBo[i].getTaiouSotNm());
                        bo.setSisnkaiBiCd(eventBo[i].getSisnkaiBkCd());
                        bo.setSisnkaiBkRid(eventBo[i].getSisnkaiBkRid());
                        bo.setSisnkaiSotaCd(eventBo[i].getSisnkaiSotaCd());
                        bo.setSisnkaiSoRid(eventBo[i].getSisnkaiSoRid());
                        bo.setSisnkaiTaNm(eventBo[i].getSisnkaiTaNm());
                        bo.setSisnjgshCd(eventBo[i].getSisnjgshCd());
                        bo.setSisnjgshRid(eventBo[i].getSisnjgshRid());
                        bo.setKeihouNm(eventBo[i].getKeihouNm());
                        bo.setKeihousbtNm(eventBo[i].getKeihousbtNm());
                        bo.setTaioubunruiNm(eventBo[i].getTaioubunruiNm());
                        bo.setEventContentsValues(new String[] {eventBo[i].getTaiouNo()});
                    }
                    EventHistoryUtil.addEventHistory(bo);
                }
            } else if (SupportInfoReqSbtCdConstants.DELETE == req.getReqSbtCd()) {
                for (int i = 0; i < req.getTaiouIdList().length; i++) {
                    bo = new EventHistoryManageBO(req);
                    bo.setMessageId(MESSAGEID);
                    bo.setItemNumId(EventHistoryManageBO.ITEMNUMID_DELETE);

                    if (eventBo[i] != null) {
                        bo.setSitenCd(eventBo[i].getSitenCd());
                        bo.setSitenRid(eventBo[i].getSitenRid());
                        bo.setEigyoCd(eventBo[i].getEigyoCd());
                        bo.setEigyoRid(eventBo[i].getEigyoRid());
                        bo.setScCd(eventBo[i].getScCd());
                        bo.setScRid(eventBo[i].getScRid());
                        bo.setBillId(eventBo[i].getBillId());
                        bo.setBillRid(eventBo[i].getBillRid());
                        bo.setBillTaNm(eventBo[i].getBillTaNm());
                        bo.setFloorCd(eventBo[i].getFloorCd());
                        bo.setFloorTaNm(eventBo[i].getFloorTaNm());
                        bo.setSotiId(eventBo[i].getSotiId());
                        bo.setKsouchiRid(eventBo[i].getKsouchiRid());
                        bo.setTaiouSotNm(eventBo[i].getTaiouSotNm());
                        bo.setSisnkaiBiCd(eventBo[i].getSisnkaiBkCd());
                        bo.setSisnkaiBkRid(eventBo[i].getSisnkaiBkRid());
                        bo.setSisnkaiSotaCd(eventBo[i].getSisnkaiSotaCd());
                        bo.setSisnkaiSoRid(eventBo[i].getSisnkaiSoRid());
                        bo.setSisnkaiTaNm(eventBo[i].getSisnkaiTaNm());
                        bo.setSisnjgshCd(eventBo[i].getSisnjgshCd());
                        bo.setSisnjgshRid(eventBo[i].getSisnjgshRid());
                        bo.setKeihouNm(eventBo[i].getKeihouNm());
                        bo.setKeihousbtNm(eventBo[i].getKeihousbtNm());
                        bo.setTaioubunruiNm(eventBo[i].getTaioubunruiNm());
                        bo.setEventContentsValues(new String[] {eventBo[i].getTaiouNo()});
                    }
                    EventHistoryUtil.addEventHistory(bo);
                }
            } else if (SupportInfoReqSbtCdConstants.DELETE_R == req.getReqSbtCd()) {
                for (int i = 0; i < req.getTaiouRidList().length; i++) {
                    bo = new EventHistoryManageBO(req);
                    bo.setMessageId(MESSAGEID_R);
                    bo.setItemNumId(EventHistoryManageBO.ITEMNUMID_DELETE);

                    if (eventBo[i] != null) {
                        bo.setSitenCd(eventBo[i].getSitenCd());
                        bo.setSitenRid(eventBo[i].getSitenRid());
                        bo.setEigyoCd(eventBo[i].getEigyoCd());
                        bo.setEigyoRid(eventBo[i].getEigyoRid());
                        bo.setScCd(eventBo[i].getScCd());
                        bo.setScRid(eventBo[i].getScRid());
                        bo.setBillId(eventBo[i].getBillId());
                        bo.setBillRid(eventBo[i].getBillRid());
                        bo.setBillTaNm(eventBo[i].getBillTaNm());
                        bo.setFloorCd(eventBo[i].getFloorCd());
                        bo.setFloorTaNm(eventBo[i].getFloorTaNm());
                        bo.setSotiId(eventBo[i].getSotiId());
                        bo.setKsouchiRid(eventBo[i].getKsouchiRid());
                        bo.setTaiouSotNm(eventBo[i].getTaiouSotNm());
                        bo.setSisnkaiBiCd(eventBo[i].getSisnkaiBkCd());
                        bo.setSisnkaiBkRid(eventBo[i].getSisnkaiBkRid());
                        bo.setSisnkaiSotaCd(eventBo[i].getSisnkaiSotaCd());
                        bo.setSisnkaiSoRid(eventBo[i].getSisnkaiSoRid());
                        bo.setSisnkaiTaNm(eventBo[i].getSisnkaiTaNm());
                        bo.setSisnjgshCd(eventBo[i].getSisnjgshCd());
                        bo.setSisnjgshRid(eventBo[i].getSisnjgshRid());
                        bo.setKeihouNm(eventBo[i].getKeihouNm());
                        bo.setKeihousbtNm(eventBo[i].getKeihousbtNm());
                        bo.setTaioubunruiNm(eventBo[i].getTaioubunruiNm());
                        bo.setEventContentsValues(new String[] {eventBo[i].getTaiouNo()});
                    }
                    EventHistoryUtil.addEventHistory(bo);
                }
            }
            //CWK2-0028MA 修正終了

            if (MHH.isDebug()) {
                MHH.debug("### イベント履歴登録終了");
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
//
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
 * $Log: SComSupportStatusChgAndDelBT.java,v $
 * Revision 1.5  2017/05/23 06:34:03  h-lee
 * III-V1-5-1 変更CDレビュー反映（1.JavaDocの修正)
 *
 */
