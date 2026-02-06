package jp.co.ntt_f.ops.operation.bizcomponent.support.supportbasic.supportinfosearchcondsetupinit;

import java.sql.SQLException;
// v2_2-23 削除行
//import java.sql.Timestamp;
import java.util.ArrayList;
// v2_2-23 削除行
//import java.util.Iterator;
import java.util.List;
import java.util.Map;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
// CWK2-0092FC2 削除行
//import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
// v2_2-23 削除開始
//import jp.co.ntt_f.ops.base.util.db.DBUtil;
//import jp.co.ntt_f.ops.base.util.db.HintClause;
//import jp.co.ntt_f.ops.base.util.db.SelectClause;
//import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
//import jp.co.ntt_f.ops.base.util.db.WhereClause;
// v2_2-23 削除終了
// CWK2-0092FC2 削除行
//import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.bizcomponent.supportbasic.SComSupportBasicJudgeDAO;
// v2_2-23 削除開始
//import jp.co.ntt_f.ops.common.constants.JohoKbnCdConstants;
//import jp.co.ntt_f.ops.common.constants.KeihoSistCdConstants;
//import jp.co.ntt_f.ops.common.constants.KeihouSbtCdConstants;
// v2_2-23 削除終了
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.OracleErrCdConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
// v2_2-23 削除行
//import jp.co.ntt_f.ops.common.constants.TaiouYusenCdConstants;
import jp.co.ntt_f.ops.common.constants.UserDivCdConstants;
import jp.co.ntt_f.ops.message.cs.support.common.SComSupportBasicEntryBO;
import jp.co.ntt_f.ops.message.cs.support.common.SupportOpcChangeBO;
import jp.co.ntt_f.ops.message.cs.support.supportbasic.supportinfosearchcondsetupinit.SupportIssueManagementReqBO;
import jp.co.ntt_f.ops.message.cs.support.supportbasic.supportinfosearchcondsetupinit.SupportIssueManagementResBO;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.ntt_f.ops.operation.bizcomponent.support.common.supportopcchange.SupportOpcChangeBC;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 対応情報検索のビジネスコンポーネントクラスです。</p>
 * <p>[詳 細] 対応基本情報が存在する場合、ＯＰＣ表示区分をＯＦＦに更新する。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/09/11 CWK2-0092FC2 対応。
 *            2007/01/24 v2_2-23 変更。</p>
 * <p>Copyright(c) 2006,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/08/07 内海 淳 初版
 * @author 2006/09/11 山口 優 CWK2-0092FC2 対応
 * @author 2007/01/24 田中 正晃 v2_2-23 変更
 */
public class SupportIssueManagementBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SupportIssueManagementBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "対応情報検索業務ロジック";

    /**
     * クラス名です。
     */
    private static final String CLASS_NAME = "SupportCheckBC";

    /**
     * SQLエラーメッセージIDです。
     */
    private static final String SQL_ERROR = "CZ00101";

    /**
     * 排他エラーメッセージIDです。
     */
    private static final String LOCK_ERROR = "CZ00120";

    // v2_2-23 削除開始
    ///**
    // * ヒント句 (SELECT) です。
    // */
    //private static final String HINT_SEL =
        //DBUtil.createSelHintComment("SupportCheckBC");
    // v2_2-23 削除終了

    /**
     * 対応OPC表示フラグ．ONです。
     */
    private static final int SUPPORT_OPC_FLG_ON = 1;

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(SupportIssueManagementBC.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public SupportIssueManagementBC(BusinessComponentContext context) {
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

        // コネクションの取得
        DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);
        // リクエストパラメータ
        SupportIssueManagementReqBO reqBo = (SupportIssueManagementReqBO) context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        // レスポンスパラメータ
        SupportIssueManagementResBO resBo = new SupportIssueManagementResBO();
        // v2_2-23 削除開始
        //// 警報情報
        //Map mapKeihoInfo = null;
        // v2_2-23 削除終了
        // 対応基本ＩＤ
        long taiouId = NullValueConstants.LONG_NULL;

        try {
            // v2_2-23 変更開始
            // 警報情報取得
            //if (reqBo.getKeihoId() != NullValueConstants.LONG_NULL) {
            //    if (MHH.isDebug()) {
            //        MHH.debug("## 警報情報の取得を行います。");
            //    }
            //    mapKeihoInfo = getKeihoInfo(conn, reqBo.getKeihoId());
            //}
            //if (mapKeihoInfo != null) {
            //    // 対応情報存在判定
            //    if (MHH.isDebug()) {
            //        MHH.debug("## 対応情報の取得を行います。 mapKeihoInfo[" + mapKeihoInfo.toString() + "]");
            //    }
            //    taiouId = getTaiouId(conn, reqBo.getKeihoId());
            //    if (taiouId != NullValueConstants.LONG_NULL) {
            //        if (MHH.isDebug()) {
            //            MHH.debug("## 対応情報が存在する。");
            //        }
            //        // 対応基本有無(対応基本有り)
            //        resBo.setTaiouUmu(SupportIssueManagementResBO.TAIOU_UMU_FIND);
            //        if (MHH.isDebug()) {
            //            MHH.debug("## ＯＰＣ表示フラグ更新処理を行います。");
            //        }
            //        // OPC表示フラグ変更処理
            //        opcChange(context, reqBo, taiouId);
            //        // 更新結果(ＤＢ更新正常)
            //        resBo.setUpdResult(SupportIssueManagementResBO.UPD_RESULT_NORMAL);
            //    } else {
            //        if (MHH.isDebug()) {
            //            MHH.debug("## 対応情報が存在しない。");
            //        }
            //        // 対応基本有無(対応基本無し)
            //        resBo.setTaiouUmu(SupportIssueManagementResBO.TAIOU_UMU_NO_DATA);
            //    }
            //}
            //// 処理結果正常を返却します。
            //resBo.setProcessResult(ProcessResultConstants.NORMAL);

            // 対応情報存在判定
            if (MHH.isDebug()) {
                MHH.debug("## 対応情報の取得を行います。 keihoId[" + reqBo.getKeihoId() + "]");
                //HH.debug("## 対応情報の取得を行います。 mapKeihoInfo[" + mapKeihoInfo.toString() + "]");
            }

            taiouId = getTaiouId(conn, reqBo.getKeihoId());

            if (taiouId != NullValueConstants.LONG_NULL) {
                if (MHH.isDebug()) {
                    MHH.debug("## 対応情報が存在する。");
                }
                // 対応基本有無(対応基本有り)
                resBo.setTaiouUmu(SupportIssueManagementResBO.TAIOU_UMU_FIND);
                if (MHH.isDebug()) {
                    MHH.debug("## ＯＰＣ表示フラグ更新処理を行います。");
                }
                if (reqBo.getUserKbnCd() == UserDivCdConstants.RESCUE_TERMINAL_USER
                        || reqBo.getUserKbnCd() == UserDivCdConstants.INFO_TERMINAL_USER) {
                    resBo.setTaiouUmu(SupportIssueManagementResBO.TAIOU_UMU_FIND_2);
                } else {
                    // OPC表示フラグ変更処理
                    opcChange(context, reqBo, taiouId);
                    // 更新結果(ＤＢ更新正常)
                    resBo.setUpdResult(SupportIssueManagementResBO.UPD_RESULT_NORMAL);
                }
            } else {
                if (MHH.isDebug()) {
                    MHH.debug("## 対応情報が存在しない。");
                }
                // 対応基本有無(対応基本無し)
                resBo.setTaiouUmu(SupportIssueManagementResBO.TAIOU_UMU_NO_DATA);
            }
            // 処理結果正常を返却します。
            resBo.setProcessResult(ProcessResultConstants.NORMAL);
            // v2_2-23 変更終了

        } catch (SQLException e) {
            // 対応基本有無(対応基本エラー)
            resBo.setTaiouUmu(SupportIssueManagementResBO.TAIOU_UMU_ERROR);
            // エラーメッセージの設定
            resBo.setProcessResult(ProcessResultConstants.ERROR);
            if (e.getErrorCode() == OracleErrCdConstants.ORA_00054) {
                // 排他中の場合の処理をここに書きます。
                resBo.setDialogMessageId(LOCK_ERROR);
                resBo.setDialogMessage(MessageHandlerUtil.getMessage(LOCK_ERROR));
                if (MHH.isDebug()) {
                    MHH.debug("#####ERR :更新 排他エラー");
                }
            } else {
                resBo.setDialogMessageId(SQL_ERROR);
                resBo.setDialogMessage(MessageHandlerUtil.getMessage(SQL_ERROR));
                if (MHH.isDebug()) {
                    MHH.debug("#####ERR :更新 SQLエラー");
                }
            }
            // データベースアクセスエラー
            throw new BusinessComponentException(e.getMessage(), e);
        } catch (BusinessComponentException e) {
            // 更新結果(ＤＢ更新エラー)
            resBo.setUpdResult(SupportIssueManagementResBO.UPD_RESULT_ERROR);
            // ＯＰＣ更新情報のエラーメッセージを引き継ぎます。
            SupportOpcChangeBO reqOpc = null;
            if (context.get(SupportOpcChangeBO.RESPONSE_MESSAGE_KEY) != null) {
                reqOpc = (SupportOpcChangeBO) context.get(SupportOpcChangeBO.RESPONSE_MESSAGE_KEY);
                resBo.setProcessResult(reqOpc.getProcessResult());
                resBo.setDialogMessageId(reqOpc.getDialogMessageId());
                resBo.setDialogMessage(reqOpc.getDialogMessage());
            }
            throw e;
        } catch (EscapeBusinessComponentException e) {
            // 更新結果(ＤＢ更新エラー)
            resBo.setUpdResult(SupportIssueManagementResBO.UPD_RESULT_ERROR);
            // ＯＰＣ更新情報のエラーメッセージを引き継ぎます。
            SupportOpcChangeBO reqOpc = null;
            if (context.get(SupportOpcChangeBO.RESPONSE_MESSAGE_KEY) != null) {
                reqOpc = (SupportOpcChangeBO) context.get(SupportOpcChangeBO.RESPONSE_MESSAGE_KEY);
                resBo.setProcessResult(reqOpc.getProcessResult());
                resBo.setDialogMessageId(reqOpc.getDialogMessageId());
                resBo.setDialogMessage(reqOpc.getDialogMessage());
            }
            throw e;
        } finally {
            // レスポンスパラメータを設定する。
            context.put(ICsMessage.RESPONSE_MESSAGE_KEY, resBo);
        }
    }

    /**
     * <p>[概 要] 警報情報取得。</p>
     * <p>[詳 細] 警報履歴Enより警報情報の取得を行なう。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v2_2-23 削除</p>
     * @param conn DBコネクション
     * @param keihoId 警報ＩＤ
     * @return 警報情報
     * @throws SQLException SQL例外  コンポーネント実行例外
     */
    //private Map getKeihoInfo(DBConnection conn, long keihoId) throws SQLException {

        //// SELECT
        //SelectClause selClause = new SelectClause();
        //WhereClause where = new WhereClause();
        //Map data = null; //取得データ
        //HintClause hintClauseSel = new HintClause();
        //hintClauseSel.setComment(HINT_SEL);
        //hintClauseSel.setAccessPath("INDEX(E_KEIHOR E_KEIHOR_P)");

        //selClause.clear();
        //where.clear();
        //// 項目
        //selClause.setDistinct(true);

        //selClause.column("A_KHAFU_DT");
        //selClause.column("A_BILL_ID");
        //selClause.column("A_SOTI_ID");
        //selClause.column("A_KEIHOUSBT_CD");
        //selClause.column("A_KEIHO_SIST_CD");

        //// 検索条件
        //where.longColumn("A_KEIHO_ID").equal(keihoId);

        //// 処理実行
        //Iterator it = SimpleSQLExecuter.select(conn, "E_KEIHOR", selClause, where, hintClauseSel).iterator();

        //if (it.hasNext()) {
        //    data = (Map)it.next();
        //}

        //return data;
    //}

    /**
     * <p>[概 要] 対応情報取得機能です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn コネクション
     * @param keihoId 警報ＩＤ
     * @return 対応基本ＩＤ
     * @throws SQLException SQL例外  コンポーネント実行例外
     */
    // v2_2-23 変更開始
    //private long getTaiouId(DBConnection conn, Map keihoInfo)
    private long getTaiouId(DBConnection conn, long keihoId)
    // v2_2-23 変更終了
            throws SQLException {

        long taiouId = NullValueConstants.LONG_NULL;
        List chkRslt = null;
        SComSupportBasicJudgeDAO selDao = new SComSupportBasicJudgeDAO();
        SComSupportBasicEntryBO reqBo = new SComSupportBasicEntryBO();      // リクエストBO

        // パラメータ設定
        // v2_2-23 変更開始
        //reqBo.setJohokbnCd(JohoKbnCdConstants.BL_MONITOR_ON);
        //reqBo.setKeihousbtCd(Integer.parseInt(keihoInfo.get("A_KEIHOUSBT_CD").toString()));
        //reqBo.setHatuDt((Timestamp)keihoInfo.get("A_KHAFU_DT"));
        //reqBo.setBillId((String)keihoInfo.get("A_BILL_ID"));
        //reqBo.setSotiId((String)keihoInfo.get("A_SOTI_ID"));
        //if (keihoInfo.get("A_KEIHO_SIST_CD") != null) {
        //    reqBo.setKeihoSistCd(Integer.parseInt(keihoInfo.get("A_KEIHO_SIST_CD").toString()));
        //}
        //reqBo.setTaiouYusenCd(getUsendo(reqBo));
        reqBo.setKeihoId(keihoId);

        //chkRslt = (ArrayList)selDao.select(conn, reqBo);
        chkRslt = (ArrayList)selDao.selectKeiho(conn, reqBo);

        // v2_2-23 変更終了

        if (chkRslt != null) {
            Map data = (Map)chkRslt.get(0);
            if (data.get("A_TAIOU_ID") != null) {
                taiouId = Long.parseLong(data.get("A_TAIOU_ID").toString());
            }
        }

        return taiouId;
    }

    /**
     * <p>[概 要] OPC表示区分更新処理を呼び出します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param supportEntryBo 対応基本TBL登録行進用BO
     * @param taiouId 対応基本番号
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    private void opcChange(BusinessComponentContext context, SupportIssueManagementReqBO supportEntryBo, long taiouId)
            throws BusinessComponentException, EscapeBusinessComponentException {

        SupportOpcChangeBO reqBo = new SupportOpcChangeBO();
        reqBo.setTaiouId(taiouId);
        reqBo.setOpsDispKbn(SUPPORT_OPC_FLG_ON);
        reqBo.setTaiouUserId(supportEntryBo.getUserId());
        context.put(SupportOpcChangeBO.REQUEST_MESSAGE_KEY, reqBo);
        SupportOpcChangeBC bc = new SupportOpcChangeBC(context);
        bc.action();
    }

    /**
     * <p>[概 要] 優先度を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v2_2-23 削除。</p>
     * @param reqBo リクエストBO
     * @return usendo 処理結果
     */
    //private int getUsendo(SComSupportBasicEntryBO reqBo) {

        //// 対応優先CDで一般（初期値）を表します
        //int usendo = TaiouYusenCdConstants.GENERAL;

        //if (reqBo.getKeihousbtCd() == KeihouSbtCdConstants.US
                //&& (reqBo.getkeihoSistCd() == KeihoSistCdConstants.MAINTENANCE_MAX
                    //|| reqBo.getkeihoSistCd() == KeihoSistCdConstants.MAINTENANCE_MIN)) {
            //// 保全（保全ＵＳしきい値警報の時）を表します。
            //usendo = TaiouYusenCdConstants.PRESERVATION;
        //} else if (reqBo.getKeihousbtCd() == KeihouSbtCdConstants.SMJ
                //|| reqBo.getKeihousbtCd() == KeihouSbtCdConstants.POWER_FAILURE) {
            //// 重要（停電警報、ＳＭＪ）を表します。
            //usendo = TaiouYusenCdConstants.IMPORTANT;
        //}

        //return usendo;
    //}

    /**
     * <p>[概 要] 初期処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 初期処理実行に失敗した場合
     * @throws EscapeBusinessComponentException 初期処理実行に失敗した場合
     */
    protected void init(BusinessComponentContext context) throws BusinessComponentException,
            EscapeBusinessComponentException {
        if (MHH.isDebug()) {
            MHH.debug("Start [" + CLASS_NAME + "] " + FUNCTION_NAME);
            MHH.debug("req:" + context.get(ICsMessage.REQUEST_MESSAGE_KEY));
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
//        if (e != null && e instanceof EscapeBusinessComponentException) {
//            return;
//        }
//        AbstractCsMessage req = (AbstractCsMessage) context.get(ICsMessage.REQUEST_MESSAGE_KEY);
//        ErrorLogHelper logHelper = new ErrorLogHelper();
//        logHelper.setExecutorName(FUNCTION_NAME);
//        logHelper.setUserId(req.getUserId());
//        logHelper.setException(e);
//        logHelper.writeLog();
//    }
    // CWK2-0092FC2 削除終了

    /**
     * <p>[概 要] 終了処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 終了処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 終了処理の実行に失敗した場合
     */
    protected void fin(BusinessComponentContext context) throws BusinessComponentException,
            EscapeBusinessComponentException {
        if (MHH.isDebug()) {
            MHH.debug("res:" + context.get(ICsMessage.RESPONSE_MESSAGE_KEY));
            MHH.debug("End [" + CLASS_NAME + "] " + FUNCTION_NAME);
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

}

/*
 * $Log: SupportIssueManagementBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
