package jp.co.ntt_f.ops.operation.bizcomponent.support.supportcontact.custcontactlistofbill;

import java.sql.SQLException;
import java.util.HashMap;

import jp.co.ntt_f.ops.base.bizcomponent.AbstractBusinessTransactionComponent;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.common.bizcomponent.eventhistory.EventHistoryManageBO;
import jp.co.ntt_f.ops.common.bizcomponent.supportcontact.SComContactHeaderGetBC;
import jp.co.ntt_f.ops.common.bizcomponent.supportcontact.SComContactListDispDataGetBC;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.common.util.db.EventHistoryUtil;
import jp.co.ntt_f.ops.message.cs.support.supportcontact.common.SComContactHeaderGetResBO;
import jp.co.ntt_f.ops.message.cs.support.supportcontact.custcontactlistofbill.CustContactListOfBillReqBO;
import jp.co.ntt_f.ops.message.cs.support.supportcontact.custcontactlistofbill.CustContactListOfBillResBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] お客様連絡先一覧(ビル)取得用のビジネストランザクションです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/05/03 CWK2-0207 SI4 対応。</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 白石 昌照
 * @author 2006/05/08 辻本 雅章 CWK2-0207 SI4 バグ修正
 */
public class CustContactListOfBillBT extends AbstractBusinessTransactionComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CustContactListOfBillBT.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "お客様連絡先一覧(ビル)ビジネストランザクション";

    /**
     * 機能のメッセージ ID です。
     */
    private static final String MESSAGEID = "BF2100";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(CustContactListOfBillBT.class);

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
     * 実行区分（初期処理）です。
     */
    private static final int EXEC_KBN_INIT = 0;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public CustContactListOfBillBT(BusinessComponentContext context) {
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

        //データソースコントローラの取得
        DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();
        //データコネクション
        DBConnection conn = null;
        //リクエストオブジェクトを取得
        CustContactListOfBillReqBO req = (CustContactListOfBillReqBO)context.get(ICsMessage.REQUEST_MESSAGE_KEY);

        try {
            if (MHH.isDebug()) {
                MHH.debug("/* タイマーテスト検索開始  <LS-99> */");
            }

            //コネクションの取得
            conn = dscProxy.getDBConnection(req.getOpcSbtCd());
            if (conn == null) {
                writeFatalLog(context);
                //エラー電文(共通電文をコピーしている)
                CustContactListOfBillResBO resp =
                    new CustContactListOfBillResBO((AbstractCsMessage)context.get(ICsMessage.REQUEST_MESSAGE_KEY));
                resp.setDialogMessageId(C_CONNECTION_TIMEOUT_ERROR);
                resp.setDialogMessage(MessageHandlerUtil.getMessage(C_CONNECTION_TIMEOUT_ERROR));
                resp.setProcessResult(ProcessResultConstants.ERROR);
                //レスポンスをコンテキストに登録
                context.put(ICsMessage.RESPONSE_MESSAGE_KEY, resp);
                throw new EscapeBusinessComponentException();
            }
            //コネクションの格納
            context.put(DB_CONNECTION_KEY, conn);

            //ヘッダ情報取得処理実行します。
            IBusinessComponent ibc1 = new SComContactHeaderGetBC(context);
            ibc1.action();
            // CWK2-0207 SI4 修正開始
            CustContactListOfBillResBO headerRes
                    = (CustContactListOfBillResBO) context.get(ICsMessage.RESPONSE_MESSAGE_KEY);
            // ヘッダ検索以上の場合、処理を終了する。
            if (headerRes != null
                        && SComContactHeaderGetBC.RESULT_NO_HEADER_DATA.equals(
                                headerRes.getProcessResult())) {
                // リソースの開放
                conn.commit();
                conn.close();
                conn = null;
                // BT処理終了
                return;
            }
            // CWK2-0207 SI4 修正終了
            //Sophia情報取得処理を実行します。
            IBusinessComponent ibc2 = new CustContactListOfBillTranceBC(context);
            ibc2.action();
            //nops情報取得処理を実行します。
            IBusinessComponent ibc3 = new SComContactListDispDataGetBC(context);
            ibc3.action();

            conn.commit();
            conn.close();
            conn = null;

            /*
             *  実行区分が初期表示以外はイベント履歴登録処理は行わない
             */
            if (req.getExecKbn() != EXEC_KBN_INIT) {
                if (MHH.isDebug()) {
                    String str = (req.getExecKbn() == 1 ? "タイマー" : "再表示");
                    MHH.debug("実行区分が" + str + "はイベント履歴登録処理は行わない[DEBUG]");
                }
                return;
            } else {
                if (MHH.isDebug()) {
                    MHH.debug("実行区分が初期表示はイベント履歴登録処理は行う[DEBUG]");
                }
            }

            /*
             *  イベント履歴管理機能実行
             */
            EventHistoryManageBO bo = new EventHistoryManageBO(req);
            CustContactListOfBillResBO reqBO = (CustContactListOfBillResBO)context.get(ICsMessage.RESPONSE_MESSAGE_KEY);
            Object objSitenRid = null;         // ブロック支店履歴ID
            Object objEigyoRid = null;         //県域支店履歴ID
            Object objScRid = null;         //サービスセンタ履歴ID
            Object objBillRid = null;         //ビル履歴ID
            Object objSisnkaiRid = null;         // 資産管理会社履歴ID(ビル)
            Object objSisnkaiCd = null;         // 資産管理会社CD(ビル)
//            String strBillNm = null;            // ビル名称
//            String strSisnkaiNm = null;         // 資産管理会社名称
            
            bo.setMessageId(MESSAGEID);
            bo.setItemNumId(EventHistoryManageBO.ITEMNUMID_SELECT);
            
            //ブロック支店履歴ID
            objSitenRid = ((HashMap) reqBO.getHeaderInfo()).
                get(SComContactHeaderGetResBO.A_SITEN_RID);
            if (objSitenRid != null) {
                bo.setSitenRid(new Long(objSitenRid.toString()).longValue());
            } else {
                bo.setSitenRid(NullValueConstants.LONG_NULL);
            }

            // ブロック支店CD
            if (req.getSitenCd() != NullValueConstants.INT_NULL) {
                bo.setSitenCd(req.getSitenCd());
            } else {
                bo.setSitenCd(NullValueConstants.INT_NULL);
            }
            
            //県域支店履歴ID
            objEigyoRid = ((HashMap) reqBO.getHeaderInfo()).
                get(SComContactHeaderGetResBO.A_EIGYO_RID);
            if (objEigyoRid != null) {
                bo.setEigyoRid(new Long(objEigyoRid.toString()).longValue());
            } else {
                bo.setEigyoRid(NullValueConstants.LONG_NULL);
            }

            // 県域支店CD
            if (req.getEigyoCd() != NullValueConstants.INT_NULL) {
                bo.setEigyoCd(req.getEigyoCd());
            } else {
                bo.setEigyoCd(NullValueConstants.INT_NULL);
            }
            
            //サービスセンタ履歴ID
            objScRid = ((HashMap) reqBO.getHeaderInfo()).
                get(SComContactHeaderGetResBO.A_SC_RID);
            if (objScRid != null) {
                bo.setScRid(new Long(objScRid.toString()).longValue());
            } else {
                bo.setScRid(NullValueConstants.LONG_NULL);
            }

            // サービスセンターCD
            if (req.getScCd() != NullValueConstants.INT_NULL) {
                bo.setScCd(req.getScCd());
            } else {
                bo.setScCd(NullValueConstants.INT_NULL);
            }
            
            //ビル履歴ID
            objBillRid = ((HashMap) reqBO.getHeaderInfo()).
                get(SComContactHeaderGetResBO.A_BILL_RID);
            if (objBillRid != null) {
                bo.setBillRid(new Long(objBillRid.toString()).longValue());
            } else {
                bo.setBillRid(NullValueConstants.LONG_NULL);
            }
            // ビルID
            bo.setBillId(req.getBillId());

/*            // ビル名称
            strBillNm = (String) ((HashMap) reqBO.getHeaderInfo()).get(SComContactHeaderGetResBO.BILL_TA_NM);
            bo.setBillTaNm(SComEventFormatter.convertToNull(strBillNm));
*/
            
            //資産管理会社履歴ID(ビル)
            objSisnkaiRid = ((HashMap) reqBO.getHeaderInfo()).
                get(SComContactHeaderGetResBO.A_SISNKAI_BK_RID);
            if (objSisnkaiRid != null) {
                bo.setSisnkaiRid(new Long(objSisnkaiRid.toString()).longValue());
            } else {
                bo.setSisnkaiRid(NullValueConstants.LONG_NULL);
            }
            
            // 資産管理会社CD(ビル)
            objSisnkaiCd = ((HashMap) reqBO.getHeaderInfo())
                .get(SComContactHeaderGetResBO.A_SISNKAI_CD);
            if (objSisnkaiCd != null) {
                bo.setSisnkaiBiCd(new Integer(objSisnkaiCd.toString()).intValue());
            } else {
                bo.setSisnkaiBiCd(NullValueConstants.INT_NULL);
            }

/*            // 資産管理会社名称
            strSisnkaiNm = (String) ((HashMap) reqBO.getHeaderInfo()).get(SComContactHeaderGetResBO.SISNKAI_NM);
            bo.setSisnkaiTaNm(SComEventFormatter.convertToNull(strSisnkaiNm));
*/

            EventHistoryUtil.addEventHistory(bo);
        } catch (SQLException e) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException es) {
                    throw new BusinessComponentException(es.getMessage(), es);
                }
            }
            throw new BusinessComponentException(e.getMessage(), e);
        } catch (BusinessComponentException e) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException es) {
                    throw new BusinessComponentException(es.getMessage(), es);
                }
            }
            throw e;
        } finally {
            if (conn != null) {
                try {
                    conn.close();
                } catch (SQLException e) {
                    writeWarningLog(context, e);
                }
            }
        }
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

    /**
     * <p>[概 要] 異常ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    private void writeFatalLog(BusinessComponentContext context) {
        AbstractCsMessage req = (AbstractCsMessage)
        context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId(req.getUserId());
        logHelper.setMessageId(CONNECTION_TIMEOUT_ERROR);
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] 警告ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param e 警告ログの出力原因となった例外
     */
    private void writeWarningLog(BusinessComponentContext context, Exception e) {
        AbstractCsMessage req = (AbstractCsMessage)
        context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        WarningLogHelper logHelper = new WarningLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId(req.getUserId());
        logHelper.setMessageId(RELEASE_ERROR);
        logHelper.setException(e);
        logHelper.writeLog();
    }
}

/*
 * $Log: CustContactListOfBillBT.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
