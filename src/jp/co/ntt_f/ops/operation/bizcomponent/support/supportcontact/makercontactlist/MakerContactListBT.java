package jp.co.ntt_f.ops.operation.bizcomponent.support.supportcontact.makercontactlist;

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
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.common.bizcomponent.eventhistory.EventHistoryManageBO;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.common.util.db.EventHistoryUtil;
import jp.co.ntt_f.ops.message.cs.support.supportcontact.common.SComContactHeaderGetResBO;
import jp.co.ntt_f.ops.message.cs.support.supportcontact.makercontactlist.MakerContactListReqBO;
import jp.co.ntt_f.ops.message.cs.support.supportcontact.makercontactlist.MakerContactListResBO;
import jp.co.ntt_f.ops.operation.bizcomponent.support.supportcontact.common.SComEventFormatter;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] メーカ連絡先一覧を取得用のビジネストランザクションです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/05/08 CWK2-0210 SI4 対応。</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 唐 俊輝
 * @author 2006/05/08 辻本 雅章 CWK2-0210 SI4 故障対応
 */
public class MakerContactListBT extends AbstractBusinessTransactionComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MakerContactListBT.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "メーカ連絡先一覧取得用BT";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
            .getMessageHandlingHelper(MakerContactListBT.class);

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
     * 実行区分（初期処理）です。
     */
    private static final int EXEC_KBN_INIT = 0;

    /**
     * 機能のメッセージ ID です。
     */
    private static final String MESSAGEID = "BF2104";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public MakerContactListBT(BusinessComponentContext context) {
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
        DataSourceControllerProxy dscProxy = DataSourceControllerProxy
                .getInstance();
        //データコネクション
        DBConnection conn = null;
        //リクエストオブジェクトを取得
        MakerContactListReqBO req = (MakerContactListReqBO) context
                .get(ICsMessage.REQUEST_MESSAGE_KEY);

        try {
            if (MHH.isDebug()) {
                MHH.debug("/* タイマーテスト検索開始  <LS-99> */");
            }

            //コネクションの取得
            conn = dscProxy.getDBConnection(req.getOpcSbtCd());
            if (conn == null) {
                writeFatalLog(context);
                //エラー電文(共通電文をコピーしている)
                MakerContactListResBO resp = new MakerContactListResBO(
                        (AbstractCsMessage) context
                                .get(ICsMessage.REQUEST_MESSAGE_KEY));
                resp.setDialogMessageId(C_CONNECTION_TIMEOUT_ERROR);
                resp.setDialogMessage(MessageHandlerUtil
                        .getMessage(C_CONNECTION_TIMEOUT_ERROR));
                resp.setProcessResult(ProcessResultConstants.ERROR);
                //レスポンスをコンテキストに登録
                context.put(ICsMessage.RESPONSE_MESSAGE_KEY, resp);
                throw new EscapeBusinessComponentException();
            }
            //コネクションの格納
            context.put(DB_CONNECTION_KEY, conn);

            //ヘッダ情報取得処理実行します。
            IBusinessComponent ibc1 = new MakeContactListHeaderGetBC(context);
            ibc1.action();

            // 更新結果格納BO
            AbstractCsMessage res = (AbstractCsMessage) context
                    .get(ICsMessage.RESPONSE_MESSAGE_KEY);
            if (res == null || res.getProcessResult() == null) {
                throw new BusinessComponentException("###実行結果未設定###");
            // CWK2-0210 SI4 修正開始
//            }
            // ヘッダ情報が正常に取得できなかった場合
            } else if (res.getProcessResult().equals(
                    MakerContactListResBO.RESULT_NO_HEADER_DATA)) {

                // リソースの開放
                conn.commit();
                conn.close();
                conn = null;

                // 処理終了
                return;
            }
            // CWK2-0210 SI4 修正終了

            //Sophia情報取得処理を実行します。
            IBusinessComponent ibc2 = new SophiaMakerInfoTranceBC(context);
            ibc2.action();

            // 更新結果格納BO
            res = (AbstractCsMessage) context
                    .get(ICsMessage.RESPONSE_MESSAGE_KEY);
            if (res == null || res.getProcessResult() == null) {
                throw new BusinessComponentException("###実行結果未設定###");
            }

            //nops情報取得処理を実行します。
            IBusinessComponent ibc3 = new NopsMakerInfoGetBC(context);
            ibc3.action();

            // 更新結果格納BO
            res = (AbstractCsMessage) context
                    .get(ICsMessage.RESPONSE_MESSAGE_KEY);
            if (res == null || res.getProcessResult() == null) {
                throw new BusinessComponentException("###実行結果未設定###");
            }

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
             * イベント履歴管理機能実行
             */
            EventHistoryManageBO bo = new EventHistoryManageBO(req);
            MakerContactListResBO reqBO = (MakerContactListResBO)context.get(ICsMessage.RESPONSE_MESSAGE_KEY);
            Object objSitenRid = null;         // ブロック支店履歴ID
            Object objEigyoRid = null;         // 県域支店履歴ID
            Object objScRid = null;            // サービスセンタ履歴ID
            Object objBillRid = null;          // ビル履歴ID
            Object objKsouchiRid = null;       // 監視装置履歴ID
            Object objFloorCd = null;          // フロアCD
            String strFloorNm = null;          // フロア名称
            Object objSisnkaiRid = null;       // 資産管理会社履歴ID(ビル)
            Object objSisnkaiCd = null;        // 資産管理会社CD(ビル)
            Object objSisnkaiSoRid = null;     // 資産管理会社履歴ID(装置)
            Object objSisnkaiSoCd = null;      // 資産管理会社CD(装置)
            Object objSisngyjRid = null;       // 資産管理事業所履歴ID
            Object objSisngyjCd = null;        // 資産管理事業所CD
//            String strBillNm = null;            // ビル名称
//            String strKansiSotiNm = null;       // 監視装置名称
//            String strFloorNm = null;           // フロア名称(混在)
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
            
            //監視装置履歴ID
            objKsouchiRid = ((HashMap) reqBO.getHeaderInfo()).
                get(SComContactHeaderGetResBO.A_KSOUCHI_RID);
            if (objKsouchiRid != null) {
                bo.setKsouchiRid(new Long(objKsouchiRid.toString()).longValue());
            } else {
                bo.setKsouchiRid(NullValueConstants.LONG_NULL);
            }
            
            // 監視装置ID
            bo.setSotiId(req.getSotiId());

/*            // 監視装置名称
            strKansiSotiNm = (String) ((HashMap) reqBO.getHeaderInfo()).get(SComContactHeaderGetResBO.TAIOU_SOT_NM);
            bo.setTaiouSotNm(SComEventFormatter.convertToNull(strKansiSotiNm));
*/

            // フロアCD
            objFloorCd = ((HashMap) reqBO.getHeaderInfo())
                .get(SComContactHeaderGetResBO.A_FLOOR_CD);
            if (objFloorCd != null) {
                bo.setFloorCd(new Integer(objFloorCd.toString()).intValue());
            } else {
                bo.setFloorCd(NullValueConstants.INT_NULL);
            }

            // フロア名称
            strFloorNm = (String) ((HashMap) reqBO.getHeaderInfo())
                .get(SComContactHeaderGetResBO.A_FLOOR_NM);
            bo.setFloorNm(SComEventFormatter.convertToNull(strFloorNm));

/*            // フロア名称（混在）
            strFloorNm = (String) ((HashMap) reqBO.getHeaderInfo()).get(SComContactHeaderGetResBO.FLOOR_TA_NM);
            bo.setFloorTaNm(SComEventFormatter.convertToNull(strFloorNm));
*/

/*            // 資産管理会社名称
            strSisnkaiNm = (String) ((HashMap) reqBO.getHeaderInfo()).get(SComContactHeaderGetResBO.SISNKAI_NM);
            bo.setSisnkaiTaNm(SComEventFormatter.convertToNull(strSisnkaiNm));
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
            
            //資産管理会社履歴ID(装置)
            objSisnkaiSoRid = ((HashMap) reqBO.getHeaderInfo()).
                get(SComContactHeaderGetResBO.A_SISNKAI_SO_RID);
            if (objSisnkaiSoRid != null) {
                bo.setSisnkaiSoRid(new Long(objSisnkaiSoRid.toString()).longValue());
            } else {
                bo.setSisnkaiSoRid(NullValueConstants.LONG_NULL);
            }
            
            // 資産管理会社CD(装置)
            objSisnkaiSoCd = ((HashMap) reqBO.getHeaderInfo())
               .get(SComContactHeaderGetResBO.A_SISNKAI_SO_CD);
            if (objSisnkaiSoCd != null) {
                bo.setSisnkaiSotaCd(new Integer(objSisnkaiSoCd.toString()).intValue());
            } else {
                bo.setSisnkaiSotaCd(NullValueConstants.INT_NULL);
            }
            
            //資産管理事業所履歴ID
            objSisngyjRid = ((HashMap) reqBO.getHeaderInfo()).
                get(SComContactHeaderGetResBO.A_SISNJGSH_RID);
            if (objSisngyjRid != null) {
                bo.setSisnjgshRid(new Long(objSisngyjRid.toString()).longValue());
            } else {
                bo.setSisnjgshRid(NullValueConstants.LONG_NULL);
            }
            
            // 資産管理事業所CD
            objSisngyjCd = ((HashMap) reqBO.getHeaderInfo())
               .get(SComContactHeaderGetResBO.A_SISNJGSH_CD);
            if (objSisngyjCd != null) {
                bo.setSisnjgshCd(new Integer(objSisngyjCd.toString()).intValue());
            } else {
                bo.setSisnjgshCd(NullValueConstants.INT_NULL);
            }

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
        AbstractCsMessage req = (AbstractCsMessage) context
                .get(ICsMessage.REQUEST_MESSAGE_KEY);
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
        AbstractCsMessage req = (AbstractCsMessage) context
                .get(ICsMessage.REQUEST_MESSAGE_KEY);
        WarningLogHelper logHelper = new WarningLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId(req.getUserId());
        logHelper.setMessageId(RELEASE_ERROR);
        logHelper.setException(e);
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] 情報ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param functionName 実行機能名
     * @param messageId メッセージID
     * @param className クラス名
     */
    public void writeLog(BusinessComponentContext context, String functionName,
            String messageId, String className) {

        InformationLogHelper logHelper = new InformationLogHelper();
        String[] valuse = new String[1];
        valuse[0] = className;
        logHelper.setExecutorName(functionName);
        logHelper.setMessageValues(valuse);
        logHelper.setMessageId(messageId);
        logHelper.writeLog();
    }
}

/*
 * $Log: MakerContactListBT.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
