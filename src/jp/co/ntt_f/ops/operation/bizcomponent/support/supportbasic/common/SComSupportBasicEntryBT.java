package jp.co.ntt_f.ops.operation.bizcomponent.support.supportbasic.common;

import java.sql.SQLException;

import jp.co.ntt_f.ops.base.bizcomponent.AbstractBusinessTransactionComponent;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.common.bizcomponent.eventhistory.EventHistoryManageBO;
//CWK2-0028MA 追加開始
import jp.co.ntt_f.ops.common.bizcomponent.supportbasic.SComSupportEventInfoBO;
import jp.co.ntt_f.ops.common.bizcomponent.supportbasic.SComSupportEventInfoGetBC;
//CWK2-0028MA 追加終了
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
//III-V1-5-1 追加行
import jp.co.ntt_f.ops.common.util.db.OperatingSiteStateManager;
import jp.co.ntt_f.ops.message.cs.support.common.SComSupportBasicEntryBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 対応基本登録共通クラスビジネストランザクションです。</p>
 * <p>[詳 細] RMIから対応基本登録共通クラスを呼びます。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2006/06/28 CWK2-0176PT2 対応。<br>
 *            2006/08/02 CWK2-0028MA 対応。<br>
 *            2017/05/17 III-V1-5-1 変更。</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.2 $</p>
 * @author 邊 煕福 初版
 * @author 2006/06/28 内海 淳 CWK2-0176PT2 対応
 * @author 2006/08/02 内海 淳 CWK2-0028MA 対応
 * @author 2017/05/17 李 恵真 III-V1-5-1 変更
 */
public class SComSupportBasicEntryBT extends AbstractBusinessTransactionComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SComSupportBasicEntryBT.java,v 1.2 2017/05/17 05:50:20 h-lee Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(SComSupportBasicEntryBT.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "対応基本登録共通クラスビジネストランザクション";

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージ ID です。
     */
    private static final String RELEASE_ERROR = "LZ00110";

    /**
     * イベント履歴用登録パターンＩＤです。
     */
    private static final String MESSAGEID_INSERT = "BF05011";

    /**
     * イベント履歴用登録パターンＩＤです。
     */
    private static final String MESSAGEID_UPDATE = "BF05071";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public SComSupportBasicEntryBT(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] コンポーネントのメイン処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException  業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException  業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("Start " + this.getClass().getName());
        }
        DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();
        DBConnection conn = null;

        // リクエストオブジェクトを取得
        SComSupportBasicEntryBO req = (SComSupportBasicEntryBO) context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        String strUserId = req.getUserId();
        int iReqSbtCd = req.getReqSbtCd();

        // コネクションの取得
        try {
            conn = dscProxy.getDBConnection(req.getOpcSbtCd());
            if (conn == null) {
                throw new EscapeBusinessComponentException();
                // III-V1-5-1 変更開始
                //} else if (OpcStateManager.getGekijinFlg(conn, req.getOpcSbtCd())
                //        == GekijinFlgConstants.CHANGE_DELIVERY) {
                //// 激甚エラー
            }else if(!OperatingSiteStateManager.isOperatingSite(conn)) {
                // 自サーバが運用中サイトサーバではない場合
                // III-V1-5-1 変更終了    
                WarningLogHelper logHelper = new WarningLogHelper();
                logHelper.setExecutorName(FUNCTION_NAME);
                logHelper.setUserId(req.getUserId());
                logHelper.setMessageId("LZ00118");
                logHelper.writeLog();

                // エラーメッセージの設定
                req.setErrorNaiyo(SComSupportBasicEntryBO.ERROR_NAIYO_SVRE);
                req.setDialogMessageId("CZ00116");
                req.setDialogMessage(MessageHandlerUtil.getMessage("CZ00116"));
                req.setProcessResult(ProcessResultConstants.ERROR);

                // レスポンスをコンテキストに登録
                context.put(ICsMessage.RESPONSE_MESSAGE_KEY, req);
                throw new EscapeBusinessComponentException();

            }

            // コネクションの格納 SComSupportBasicEntryBC
            context.put(DB_CONNECTION_KEY, conn);
            SComSupportBasicEntryRemoteBC sComSupportBC = new SComSupportBasicEntryRemoteBC(context);
            sComSupportBC.action();
            //CWK2-0028MA 追加開始
            SComSupportBasicEntryBO resBo = (SComSupportBasicEntryBO) context.get(ICsMessage.RESPONSE_MESSAGE_KEY);
            SComSupportEventInfoBO eventBo = null;
            if (resBo.getProcessResult() != ProcessResultConstants.ERROR
                    && resBo.getTaiouId() != NullValueConstants.LONG_NULL) {
                eventBo = new SComSupportEventInfoBO(resBo);
                eventBo.setTaiouId(resBo.getTaiouId());
                eventBo = getSupportEventInfo(eventBo, context);
            }
            //CWK2-0028MA 追加終了
            conn.commit();

            //CWK2-0028MA 削除開始
            //SComSupportBasicEntryBO resBo = (SComSupportBasicEntryBO) context.get(ICsMessage.RESPONSE_MESSAGE_KEY);
            //CWK2-0028MA 削除終了

            if (resBo.getProcessResult() != ProcessResultConstants.ERROR) {
                conn.close();
                conn = null;

                String messageId = null;

                // イベント履歴管理機能実行
                EventHistoryManageBO bo = new EventHistoryManageBO(req);

                if (SupportInfoReqSbtCdConstants.INSERT == (iReqSbtCd)) {
                    messageId = MESSAGEID_INSERT;
                    bo.setItemNumId(EventHistoryManageBO.ITEMNUMID_INSERT);
                } else {
                    messageId = MESSAGEID_UPDATE;
                    bo.setItemNumId(EventHistoryManageBO.ITEMNUMID_UPDATE);
                }
                bo.setSenderFunctionName(req.getSenderFunctionName());
                bo.setOpcSbtCd(req.getOpcSbtCd());
                bo.setMessageId(messageId);
                bo.setUserId(req.getUserId());
                bo.setUserKbnCd(req.getUserKbnCd());
                bo.setCompanyNm(req.getCompanyNm());
                bo.setBusyoNm(req.getBusyoNm());
                bo.setPersonalUserName(req.getPersonalUserName());
                bo.setSenderIpAddress(req.getSenderIpAddress());

                //CWK2-0028MA 修正開始
                //bo.setSitenCd(req.getSitenCd());
                //bo.setSitenRid(req.getSitenRid());
                //bo.setEigyoCd(req.getEigyoCd());
                //bo.setEigyoRid(req.getEigyoRid());
                //bo.setScCd(req.getScCd());
                //bo.setScRid(req.getScRid());
                //bo.setBillId(req.getBillId());
                //bo.setBillRid(req.getBillRid());
                //bo.setBillTaNm(req.getBillNm());
                //bo.setSisnkaiBkRid(req.getSisnkaiBkRid());
                //bo.setFloorCd(req.getFloorCd());
                ////CWK2-0176PT2 修正開始
                ////bo.setFloorNm(req.getFloorNm());
                //bo.setFloorTaNm(req.getFloorNm());
                ////CWK2-0176PT2 修正終了
                //bo.setSotiId(req.getSotiId());
                //bo.setKsouchiRid(req.getKsouchiRid());
                //bo.setTaiouSotNm(req.getTaiouSotNm());
                //bo.setSisnkaiSotaCd(req.getSisnkaiSoCd());
                //bo.setSisnkaiSoRid(req.getSisnkaiSoRid());
                //bo.setSisnkaiTaNm(req.getSisnkaiTaNm());
                //bo.setSisnjgshCd(req.getSisnjgshCd());
                //bo.setSisnjgshRid(req.getSisnjgshRid());
                //bo.setKeihousbtNm(req.getKeihousbtNm());
                //bo.setKeihouNm(req.getKeihouNm());
                //bo.setTaioubunruiNm(req.getTaioubunruiNm());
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

            // 終了ログを出力する。

            throw e;
        } catch (BusinessComponentException e) {

            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException es) {
                    throw new BusinessComponentException(es.getMessage(), es);
                }
            }

            // 終了ログを出力する。

            throw e;
        } catch (Exception e) {

            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException es) {
                    throw new BusinessComponentException(es.getMessage(), es);
                }
            }

            // 終了ログを出力する。

            throw new BusinessComponentException(e.getMessage(), e);
        } finally {
            if (conn != null) {
                try {
                    conn.close();
                } catch (SQLException e) {
                    writeWarningLog(context, e, strUserId);
                }
            }
        }
        if (MHH.isDebug()) {
            MHH.debug("End   " + this.getClass().getName());
        }
    }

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
     * <p>[概 要] 警告ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param e 警告ログの出力原因となった例外
     * @param strUserId ユーザＩＤ
     */
    private void writeWarningLog(BusinessComponentContext context, Exception e, String strUserId) {
        WarningLogHelper logHelper = new WarningLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId(strUserId);
        logHelper.setMessageId(RELEASE_ERROR);
        logHelper.setException(e);
        logHelper.writeLog();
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
 * $Log: SComSupportBasicEntryBT.java,v $
 * Revision 1.2  2017/05/17 05:50:20  h-lee
 * III-V1-5-1 変更 コーディング完了
 *
 */
