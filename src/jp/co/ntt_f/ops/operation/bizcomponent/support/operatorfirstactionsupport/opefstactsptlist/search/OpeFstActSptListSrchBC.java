package jp.co.ntt_f.ops.operation.bizcomponent.support.operatorfirstactionsupport.opefstactsptlist.search;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.ISelectDataAccessObject;
import jp.co.ntt_f.ops.base.util.db.OrderByClause;
import jp.co.ntt_f.ops.base.util.db.SelectClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
// CW32-0378 SI追加開始
import jp.co.ntt_f.ops.common.constants.KTermSbtConstants;
// CW32-0378 SI追加終了
import jp.co.ntt_f.ops.common.constants.KansiFlagConstants;
import jp.co.ntt_f.ops.common.constants.OracleErrCdConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.common.constants.TaioBunruiNoticeInfoCondFlgConstants;
//CW32-0378 SI追加開始
import jp.co.ntt_f.ops.common.constants.UserDivCdConstants;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.common.OpeFstActSptComComboListGetResBO;
// CW32-0378 SI追加終了
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.common.OpeFstActSptComKeihouNaiyoListBO;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.opefstactsptlist.OpeFstActSptListNoticeInfoJokenListBO;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.opefstactsptlist.OpeFstActSptListSrchReqBO;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.opefstactsptlist.OpeFstActSptListSrchResBO;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.opefstactsptlist.OpeFstActSptListTaioubunruiJokenListBO;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.opefstactsptlist.OpeFstActSptListTaioubunruiListBO;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.opefstactsptlist.OpeFstActSptListUpdResBO;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] オペレータ初動サポート一覧検索処理です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2008/01/11 v3_2-35 新規</p>
 * <p>[履 歴] 2008/04/01 CW32-0378SI 修正</p>
 * <p>[履 歴] 2008/04/23 CW32-0491SI 修正</p>
 * <p>Copyright(c) 2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2008/01/11 富永　賢士 初版
 * @author 2008/04/01 平山  剛士 CW32-0378SI修正
 * @author 2008/04/23 富永　賢士 CW32-0491SI修正
 */
public class OpeFstActSptListSrchBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: OpeFstActSptListSrchBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "オペレータ初動サポート一覧検索BC";

    /**
     * プログラム名です。
     */
    private static final String PROGRAM_NAME = "OpeFstActSptListSrchBC";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
            .getMessageHandlingHelper(OpeFstActSptListSrchBC.class);

    /**
     * SQLエラーメッセージIDです。
     */
    private static final String SQL_ERROR = "CZ00101";

    /**
     * 排他エラーメッセージIDです。
     */
    private static final String LOCK_ERROR = "CZ00120";

    /**
     * 該当データなしメッセージ ID です。
     */
    private static final String EXIST_ERROR = "CZ00121";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public OpeFstActSptListSrchBC(BusinessComponentContext context) {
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

        // リクエストBO
        OpeFstActSptListSrchReqBO req = null;
        // レスポンスBO
        OpeFstActSptListSrchResBO res = null;

        try {
            //コネクションの取得をします。
            DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);
            //電文からリクエストBOを取得
            req = (OpeFstActSptListSrchReqBO) context.get(ICsMessage.REQUEST_MESSAGE_KEY);
            res = new OpeFstActSptListSrchResBO(req);

            // 結果異常に設定
            res.setReqSbt(req.getReqSbt());
            res.setSrchId(req.getSrchId());
            res.setProcResult(OpeFstActSptListSrchResBO.PROCRESULT_ERR);
            res.setProcessResult(ProcessResultConstants.ERROR);

            // 要求種別を取得
            int []reqSbt = req.getReqSbt();
            List result = null;
            boolean jokenSrchNgFlg = false;
            OpeFstActSptListSrchResBO jokenSrchRes = null;

            // 要求種別数分、繰り返す
            for (int i = 0; i < reqSbt.length; i++) {
                switch (reqSbt[i]) {
                case OpeFstActSptListSrchReqBO.REQSBT_TAIOUBUNRUI:
                    // 対応分類一覧検索BC
                    result = srchTaiou(conn, req);
                    res.setResultListTaioubunrui(result);
                    break;
                case OpeFstActSptListSrchReqBO.REQSBT_SYSALM:
                    // アラーム一覧検索BC
                    result = srchNotice(conn, req);
                    res.setResultListSysalm(result);
                    break;
                case OpeFstActSptListSrchReqBO.REQSBT_KANNITHRHLD:
                    // 簡易しきい値一覧検索BC
                    result = srchKanniThrhld(conn, req);
                    res.setResultListKanniThrhld(result);
                    break;
                case OpeFstActSptListSrchReqBO.REQSBT_TAIOUBUNRUI_JOKEN:
                    // 対応分類条件一覧検索BC
                    jokenSrchRes = srchTaiouJoken(conn, req);
                    res.setResultListTaioubunruiJoken(jokenSrchRes.getResultListTaioubunruiJoken());
                    // CW32-0491 SI追加開始
                    // 検索結果の親名称を設定
                    res.setResultParentNm(jokenSrchRes.getResultParentNm());
                    // CW32-0491 SI追加終了
                    if (jokenSrchRes.getProcResult() != OpeFstActSptListSrchResBO.PROCRESULT_OK) {
                        jokenSrchNgFlg = true;
                    }
                    break;
                case OpeFstActSptListSrchReqBO.REQSBT_SYSALM_JOKEN:
                    // アラーム条件一覧検索BC
                    jokenSrchRes = srchNoticeJoken(conn, req);
                    res.setResultListSysalmJoken(jokenSrchRes.getResultListSysalmJoken());
                    // CW32-0491 SI追加開始
                    // 検索結果の親名称を設定
                    res.setResultParentNm(jokenSrchRes.getResultParentNm());
                    // CW32-0491 SI追加終了
                    if (jokenSrchRes.getProcResult() != OpeFstActSptListSrchResBO.PROCRESULT_OK) {
                        jokenSrchNgFlg = true;
                    }
                    break;
                case OpeFstActSptListSrchReqBO.REQSBT_KANNITHRHLD_JOKEN:
                    // 簡易しきい値詳細一覧検索BC
                    result = srchKanniThrhldJoken(conn, req);
                    res.setResultListKanniThrhldJoken(result);
                    if (result.size() <= 0) {
                        jokenSrchRes = new OpeFstActSptListSrchResBO(req);
                        jokenSrchRes.setDialogMessageId(EXIST_ERROR);
                        jokenSrchRes.setDialogMessage(MessageHandlerUtil.getMessage(EXIST_ERROR));
                        jokenSrchRes.setProcResult(OpeFstActSptListSrchResBO.PROC_RESULT_EXISTERR);
                        jokenSrchRes.setProcessResult(ProcessResultConstants.NORMAL);
                        jokenSrchNgFlg = true;
                    }
                    break;
                default:
                    break;
                }
            }

            // 条件検索結果異常
            if (jokenSrchNgFlg) {
                res.setDialogMessageId(jokenSrchRes.getDialogMessageId());
                res.setDialogMessage(jokenSrchRes.getDialogMessage());
                res.setProcResult(jokenSrchRes.getProcResult());
                res.setProcessResult(jokenSrchRes.getProcessResult());
            } else {
                res.setProcessResult(ProcessResultConstants.NORMAL);
                res.setProcResult(OpeFstActSptListSrchResBO.PROCRESULT_OK);
            }

        } catch (SQLException sqle) {
            // 競合発生の場合
            if (sqle.getErrorCode() == OracleErrCdConstants.ORA_00054) {
                // エラー電文
                res.setDialogMessageId(LOCK_ERROR);
                res.setDialogMessage(MessageHandlerUtil.getMessage(LOCK_ERROR));
                res.setProcResult(OpeFstActSptListUpdResBO.PROCRESULT_ERR);
                res.setProcessResult(ProcessResultConstants.ERROR);
            } else {
                // エラー電文
                res.setDialogMessageId(SQL_ERROR);
                res.setDialogMessage(MessageHandlerUtil.getMessage(SQL_ERROR,
                        new String[] {String.valueOf(sqle.getErrorCode())}));
                res.setProcResult(OpeFstActSptListUpdResBO.PROCRESULT_ERR);
                res.setProcessResult(ProcessResultConstants.ERROR);
            }
            throw new EscapeBusinessComponentException();
        } catch (Exception e) {
            throw new BusinessComponentException(e.getMessage(), e);
        } finally {
            context.put(ICsMessage.REQUEST_MESSAGE_KEY, req);
            context.put(ICsMessage.RESPONSE_MESSAGE_KEY, res);
        }
    }

    /**
     * <p>[概 要] 対応分類一覧検索処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param req 要求パラメータ
     * @return res 結果パラメータ
     * @throws SQLException DBアクセスエラー
     * @throws BusinessComponentException 終了処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 終了処理の実行に失敗した場合
     */
    protected List srchTaiou(DBConnection conn, OpeFstActSptListSrchReqBO req)
            throws SQLException, BusinessComponentException, EscapeBusinessComponentException {

        // 対応分類名称Enから、データ取得
        SelectClause selClause = new SelectClause();
        OrderByClause orderClause = new OrderByClause();
        HintClause hintClauseSel = new HintClause();

        hintClauseSel.setAccessPath("INDEX(E_TAIOUBUNRUI_MEI E_TAIOUBUNRUI_MEI_N1)");
        hintClauseSel.setComment(DBUtil.createSelHintComment(PROGRAM_NAME));
        selClause.column("A_TAIOUBUNRUI_CD");
        selClause.column("A_TAIOUBUNRUI_YUSEN");
        selClause.column("A_TAIOUBUNRUI_NM");
        List ret = (List) SimpleSQLExecuter.select(conn, "E_TAIOUBUNRUI_MEI",
                selClause, orderClause.column("A_TAIOUBUNRUI_YUSEN"), hintClauseSel);
        List result = new ArrayList();

        for (int i = 0; i < ret.size(); i++) {
            HashMap hash = (HashMap) ret.get(i);
            OpeFstActSptListTaioubunruiListBO row = new OpeFstActSptListTaioubunruiListBO();

            row.setTaioubunruiCd(Integer.parseInt(hash.get("A_TAIOUBUNRUI_CD").toString()));
            row.setTaioubunruiNm(hash.get("A_TAIOUBUNRUI_NM").toString());
            row.setTaioubunruiYusen(Integer.parseInt(hash.get("A_TAIOUBUNRUI_YUSEN").toString()));
            result.add(row);
        }

        // 検索結果正常
        return result;
    }

    /**
     * <p>[概 要] アラーム一覧検索処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param req 要求パラメータ
     * @return res 結果パラメータ
     * @throws SQLException DBアクセスエラー
     * @throws BusinessComponentException 終了処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 終了処理の実行に失敗した場合
     */
    protected List srchNotice(DBConnection conn, OpeFstActSptListSrchReqBO req)
            throws SQLException, BusinessComponentException, EscapeBusinessComponentException {

        // アラーム一覧検索DAO
        ISelectDataAccessObject dao = new OpeFstActSptListSrchNoticeInfoListDAO(req.getUserId());
        List result = null;
        result = (List) dao.select(conn, req);

        // 検索結果正常
        return result;
    }

    /**
     * <p>[概 要] 簡易しきい値一覧検索処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param req 要求パラメータ
     * @return res 結果パラメータ
     * @throws SQLException DBアクセスエラー
     * @throws BusinessComponentException 終了処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 終了処理の実行に失敗した場合
     */
    protected List srchKanniThrhld(DBConnection conn, OpeFstActSptListSrchReqBO req)
            throws SQLException, BusinessComponentException, EscapeBusinessComponentException {

        // 個別監視フラグの取得
        HintClause hintClauseSel = new HintClause();
        SelectClause selClause = new SelectClause();
        WhereClause whereClause = new WhereClause();

        //CW32-0378 SI修正開始
//      hintClauseSel.setAccessPath("INDEX(E_TERM E_TERM_U1)");
//      hintClauseSel.setComment(DBUtil.createSelHintComment(PROGRAM_NAME));
//      selClause.column("A_KANSI_FLG");
//      whereClause.stringColumn("A_TERM_ID").equal(req.getTermId());
//      whereClause.intColumn("A_USERKBN_CD").equal(req.getUserKbnCd());
//      Iterator it = SimpleSQLExecuter.select(conn, "E_TERM ",
//              selClause, whereClause, hintClauseSel).iterator();
//      List simpleResult = new ArrayList();
//      while (it.hasNext()) {
//          simpleResult.add(((HashMap)it.next()).get("A_KANSI_FLG"));
//      }
        hintClauseSel.setAccessPath("INDEX(E_TERM E_TERM_U1)");
        hintClauseSel.setComment(DBUtil.createSelHintComment(PROGRAM_NAME));
        selClause.column("A_KANSI_FLG");
        selClause.column("A_KTERM_SBT");
        whereClause.stringColumn("A_TERM_ID").equal(req.getTermId());
        whereClause.intColumn("A_USERKBN_CD").equal(req.getUserKbnCd());

        Iterator it = SimpleSQLExecuter.select(conn, "E_TERM ",
                selClause, whereClause, hintClauseSel).iterator();

        List simpleResult = new ArrayList();
        HashMap itReslt = new HashMap();

        while (it.hasNext()) {
            itReslt = (HashMap)it.next();
            simpleResult.add(itReslt.get("A_KANSI_FLG"));  // 個別監視フラグ
            simpleResult.add(itReslt.get("A_KTERM_SBT"));  // 監視端末種別CD
        }
        // CW32-0378 SI修正終了

        // 個別監視フラグ設定
        // 取得結果ありの場合
        if (simpleResult.size() > 0) {
            // 取得した個別監視フラグを要求パラメータに設定
            req.setKansiFlg(Integer.parseInt(simpleResult.get(0).toString()));
            // CW32-0378 SI修正開始
            // 取得した監視端末種別CDが2（ピンポイント端末）且つ、ユーザー区分CDが11（監視端末）の場合
            if (Integer.parseInt(simpleResult.get(1).toString()) == KTermSbtConstants.PINPOINT
                    && req.getUserKbnCd() == UserDivCdConstants.MONITORING_TERMINAL_USER) {
                // 個別監視フラグに3（ピンポイント）を設定
                req.setKansiFlg(OpeFstActSptComComboListGetResBO.KANSI_FLG_PINPOINT);
            }
            // CW32-0378 SI修正終了
        // 取得結果０件の場合
        } else {
            // 個別監視フラグに2（基本監視）を設定
            req.setKansiFlg(KansiFlagConstants.BASIC);
        }

        // 簡易しきい値一覧検索DAO
        ISelectDataAccessObject dao = new OpeFstActSptListSrchKanniThrhldListDAO(req.getUserId());
        List result = null;
        result = (List) dao.select(conn, req);

        // 検索結果正常
        return result;
    }

    /**
     * <p>[概 要] 対応分類条件一覧検索処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param req 要求パラメータ
     * @return res 結果パラメータ
     * @throws SQLException DBアクセスエラー
     * @throws BusinessComponentException 終了処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 終了処理の実行に失敗した場合
     */
    protected OpeFstActSptListSrchResBO srchTaiouJoken(DBConnection conn, OpeFstActSptListSrchReqBO req)
            throws SQLException, BusinessComponentException, EscapeBusinessComponentException {

        OpeFstActSptListSrchResBO res = new OpeFstActSptListSrchResBO(req);
        // 結果異常に設定
        res.setReqSbt(req.getReqSbt());
        res.setSrchId(req.getSrchId());
        res.setProcResult(OpeFstActSptListSrchResBO.PROCRESULT_ERR);
        res.setProcessResult(ProcessResultConstants.ERROR);

        // 対応分類CDのチェック
        SelectClause selClause = new SelectClause();
        WhereClause whereClause = new WhereClause();
        HintClause hintClauseSel = new HintClause();

        hintClauseSel.setAccessPath("INDEX(E_TAIOUBUNRUI_MEI E_TAIOUBUNRUI_MEI_P)");
        hintClauseSel.setComment(DBUtil.createSelHintComment(PROGRAM_NAME));
        selClause.column("A_TAIOUBUNRUI_CD");
        // CW32-0491 SI追加開始
        selClause.column("A_TAIOUBUNRUI_NM");
        // CW32-0491 SI追加終了
        whereClause.longColumn("A_TAIOUBUNRUI_CD").equal(req.getSrchId());

        List ret = (List) SimpleSQLExecuter.select(conn, "E_TAIOUBUNRUI_MEI",
                selClause, whereClause, hintClauseSel);
        //検索索結果０件
        if (ret.size() <= 0) {
            // エラー電文
            res.setDialogMessageId(EXIST_ERROR);
            res.setDialogMessage(MessageHandlerUtil.getMessage(EXIST_ERROR));
            res.setProcResult(OpeFstActSptListSrchResBO.PROC_RESULT_EXISTERR);
            res.setProcessResult(ProcessResultConstants.NORMAL);
            return res;
        // CW32-0491 SI追加開始
        // }
        // 検索結果１件以上
        } else {
            // 対応分類名称を検索結果親名称に設定
            HashMap hash = (HashMap) ret.get(0);
            res.setResultParentNm(hash.get("A_TAIOUBUNRUI_NM").toString());
        }
        // CW32-0491 SI追加終了

        // 対応分類条件一覧検索DAO
        ISelectDataAccessObject dao = new OpeFstActSptListSrchTaiouJokenListDAO(req.getUserId());
        List result = null;
        result = (List) dao.select(conn, req);

        // 警報の有効性判定チェック
        OpeFstActSptListTaioubunruiJokenListBO chkBO = new OpeFstActSptListTaioubunruiJokenListBO();
        OpeFstActSptComKeihouNaiyoListBO chkKeihouBO = null;
        List chkKeihouList = null;
        for (int i = 0; i < result.size(); i++) {
            // リストからBO取得
            chkBO = (OpeFstActSptListTaioubunruiJokenListBO) result.get(i);
            // 有効な場合、かつビルIDが指定されている場合
            if (chkBO.getSetJoYukoFlg()
                    && !TaioBunruiNoticeInfoCondFlgConstants.WIZ_BILL_IDW.equals(
                    chkBO.getResEnData().getBillIdw())) {
                // 警報リストを取得
                chkKeihouList = chkBO.getKeihouList();
                for (int k = 0; k < chkKeihouList.size(); k++) {
                    // 警報リストから警報取得
                    chkKeihouBO = (OpeFstActSptComKeihouNaiyoListBO) chkKeihouList.get(k);
                    List chkResult = null;
                    boolean chkNgFlg = false;
                    ISelectDataAccessObject chkdao = null;
                    long cnt = 0;
                    OpeFstActSptListSrchYukoChkReqBO chkReq = new OpeFstActSptListSrchYukoChkReqBO();
                    // チェック要求パラメータ設定
                    chkReq.setBillIdw(chkBO.getResEnData().getBillIdw());
                    chkReq.setSotiIdw(chkBO.getResEnData().getSotiIdw());
                    chkReq.setSotignCdw(chkBO.getResEnData().getSotignCdw());
                    chkReq.setSotisbtCdw(chkBO.getResEnData().getSotisbtCdw());
                    chkReq.setSisnkaiSotCdw(chkBO.getResEnData().getSisnkaiSotCdw());
                    chkReq.setKeihousbtCd(chkKeihouBO.getKeihousbtCd());
                    chkReq.setKeihouSibtCd(chkKeihouBO.getKeihouSibtCd());
                    chkReq.setKeihouSistCd(chkKeihouBO.getKeihouSistCd());
                    chkReq.setKeihouCdw(chkKeihouBO.getKeihouCd());
                    // 有効性パターンでチェック
                    switch (chkKeihouBO.getYukoChkPtn()) {
                    case OpeFstActSptComKeihouNaiyoListBO.YUKOCHKPTN_PTN1:
                        // 有効性判定パターン1DAO
                        chkdao = new OpeFstActSptListSrchYukoChkPtn1DAO(req.getUserId());
                        chkResult = (List) chkdao.select(conn, chkReq);
                        cnt = ((BigDecimal) chkResult.get(0)).longValue();
                        if (cnt <= 0) {
                            chkNgFlg = true;
                        }
                        break;
                    case OpeFstActSptComKeihouNaiyoListBO.YUKOCHKPTN_PTN2:
                        // 有効性判定パターン2DAO
                        chkdao = new OpeFstActSptListSrchYukoChkPtn2DAO(req.getUserId());
                        chkResult = (List) chkdao.select(conn, chkReq);
                        cnt = ((BigDecimal) chkResult.get(0)).longValue();
                        if (cnt <= 0) {
                            chkNgFlg = true;
                        }
                        break;
                    case OpeFstActSptComKeihouNaiyoListBO.YUKOCHKPTN_PTN3:
                        // 有効性判定パターン3DAO
                        chkdao = new OpeFstActSptListSrchYukoChkPtn3DAO(req.getUserId());
                        chkResult = (List) chkdao.select(conn, chkReq);
                        cnt = ((BigDecimal) chkResult.get(0)).longValue();
                        if (cnt <= 0) {
                            chkNgFlg = true;
                        }
                        break;
                    case OpeFstActSptComKeihouNaiyoListBO.YUKOCHKPTN_PTN4:
                        // 有効性判定パターン4DAO
                        chkdao = new OpeFstActSptListSrchYukoChkPtn4DAO(req.getUserId());
                        chkResult = (List) chkdao.select(conn, chkReq);
                        cnt = ((BigDecimal) chkResult.get(0)).longValue();
                        if (cnt <= 0) {
                            chkNgFlg = true;
                        }
                        break;
                    default:
                        break;
                    }
                    // チェック結果該当レコードなしの場合
                    if (chkNgFlg) {
                        // 無効を設定し、次chkBOをチェック
                        chkBO.setSetJoYukoFlg(false);
                        break;
                    }
                }
            }
            // チェック結果を結果に設定
            result.set(i, chkBO);
        }

        // 検索結果正常
        res.setProcessResult(ProcessResultConstants.NORMAL);
        res.setProcResult(OpeFstActSptListSrchResBO.PROCRESULT_OK);
        res.setResultListTaioubunruiJoken(result);
        return res;
    }

    /**
     * <p>[概 要] アラーム条件一覧検索処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param req 要求パラメータ
     * @return res 結果パラメータ
     * @throws SQLException DBアクセスエラー
     * @throws BusinessComponentException 終了処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 終了処理の実行に失敗した場合
     */
    protected OpeFstActSptListSrchResBO srchNoticeJoken(DBConnection conn, OpeFstActSptListSrchReqBO req)
            throws SQLException, BusinessComponentException, EscapeBusinessComponentException {

        OpeFstActSptListSrchResBO res = new OpeFstActSptListSrchResBO(req);
        // 結果異常に設定
        res.setReqSbt(req.getReqSbt());
        res.setSrchId(req.getSrchId());
        res.setProcResult(OpeFstActSptListSrchResBO.PROCRESULT_ERR);
        res.setProcessResult(ProcessResultConstants.ERROR);

        // アラームIDのチェック
        SelectClause selClause = new SelectClause();
        WhereClause whereClause = new WhereClause();
        HintClause hintClauseSel = new HintClause();

        hintClauseSel.setAccessPath("INDEX(E_SYALM E_SYALM_P)");
        hintClauseSel.setComment(DBUtil.createSelHintComment(PROGRAM_NAME));
        selClause.column("A_ALM_ID");
        // CW32-0491 SI追加開始
        selClause.column("A_ALM_NM");
        // CW32-0491 SI追加終了
        whereClause.longColumn("A_ALM_ID").equal(req.getSrchId());

        List ret = (List) SimpleSQLExecuter.select(conn, "E_SYALM", selClause, whereClause, hintClauseSel);
        //検索索結果０件
        if (ret.size() <= 0) {
            // エラー電文
            res.setDialogMessageId(EXIST_ERROR);
            res.setDialogMessage(MessageHandlerUtil.getMessage(EXIST_ERROR));
            res.setProcResult(OpeFstActSptListSrchResBO.PROC_RESULT_EXISTERR);
            res.setProcessResult(ProcessResultConstants.NORMAL);
            return res;
        // CW32-0491 SI追加開始
        // }
        // 検索結果１件以上
        } else {
            // アラームID、アラーム名称を設定
            HashMap hash = (HashMap) ret.get(0);
            res.setResultParentNm(hash.get("A_ALM_NM").toString());
        }
        // CW32-0491 SI追加終了

        // アラーム条件一覧検索DAO
        ISelectDataAccessObject dao = new OpeFstActSptListSrchNoticeInfoJokenListDAO(req.getUserId());
        List result = null;
        result = (List) dao.select(conn, req);

        // 警報の有効性判定チェック
        OpeFstActSptListNoticeInfoJokenListBO chkBO = new OpeFstActSptListNoticeInfoJokenListBO();
        OpeFstActSptComKeihouNaiyoListBO chkKeihouBO = null;
        List chkKeihouList = null;
        for (int i = 0; i < result.size(); i++) {
            // リストからBO取得
            chkBO = (OpeFstActSptListNoticeInfoJokenListBO) result.get(i);
            // 有効な場合、かつビルIDが指定されている場合
            if (chkBO.getSetJoYukoFlg()
                    && !TaioBunruiNoticeInfoCondFlgConstants.WIZ_BILL_IDW.equals(
                            chkBO.getResEnData().getBillIdw())) {
                // 警報リストを取得
                chkKeihouList = chkBO.getKeihouList();
                for (int k = 0; k < chkKeihouList.size(); k++) {
                    // 警報リストから警報取得
                    chkKeihouBO = (OpeFstActSptComKeihouNaiyoListBO) chkKeihouList.get(k);
                    List chkResult = null;
                    boolean chkNgFlg = false;
                    ISelectDataAccessObject chkdao = null;
                    long cnt = 0;
                    OpeFstActSptListSrchYukoChkReqBO chkReq = new OpeFstActSptListSrchYukoChkReqBO();
                    // チェック要求パラメータ設定
                    chkReq.setBillIdw(chkBO.getResEnData().getBillIdw());
                    chkReq.setSotiIdw(chkBO.getResEnData().getSotiIdw());
                    chkReq.setSotignCdw(chkBO.getResEnData().getSotignCdw());
                    chkReq.setSotisbtCdw(chkBO.getResEnData().getSotisbtCdw());
                    chkReq.setSisnkaiSotCdw(chkBO.getResEnData().getSisnkaiSotCdw());
                    chkReq.setKeihousbtCd(chkKeihouBO.getKeihousbtCd());
                    chkReq.setKeihouSibtCd(chkKeihouBO.getKeihouSibtCd());
                    chkReq.setKeihouSistCd(chkKeihouBO.getKeihouSistCd());
                    chkReq.setKeihouCdw(chkKeihouBO.getKeihouCd());
                    // 有効性パターンでチェック
                    switch (chkKeihouBO.getYukoChkPtn()) {
                    case OpeFstActSptComKeihouNaiyoListBO.YUKOCHKPTN_PTN1:
                        // 有効性判定パターン1DAO
                        chkdao = new OpeFstActSptListSrchYukoChkPtn1DAO(req.getUserId());
                        chkResult = (List) chkdao.select(conn, chkReq);
                        cnt = ((BigDecimal) chkResult.get(0)).longValue();
                        if (cnt <= 0) {
                            chkNgFlg = true;
                        }
                        break;
                    case OpeFstActSptComKeihouNaiyoListBO.YUKOCHKPTN_PTN2:
                        // 有効性判定パターン2DAO
                        chkdao = new OpeFstActSptListSrchYukoChkPtn2DAO(req.getUserId());
                        chkResult = (List) chkdao.select(conn, chkReq);
                        cnt = ((BigDecimal) chkResult.get(0)).longValue();
                        if (cnt <= 0) {
                            chkNgFlg = true;
                        }
                        break;
                    case OpeFstActSptComKeihouNaiyoListBO.YUKOCHKPTN_PTN3:
                        // 有効性判定パターン3DAO
                        chkdao = new OpeFstActSptListSrchYukoChkPtn3DAO(req.getUserId());
                        chkResult = (List) chkdao.select(conn, chkReq);
                        cnt = ((BigDecimal) chkResult.get(0)).longValue();
                        if (cnt <= 0) {
                            chkNgFlg = true;
                        }
                        break;
                    case OpeFstActSptComKeihouNaiyoListBO.YUKOCHKPTN_PTN4:
                        // 有効性判定パターン4DAO
                        chkdao = new OpeFstActSptListSrchYukoChkPtn4DAO(req.getUserId());
                        chkResult = (List) chkdao.select(conn, chkReq);
                        cnt = ((BigDecimal) chkResult.get(0)).longValue();
                        if (cnt <= 0) {
                            chkNgFlg = true;
                        }
                        break;
                    default:
                        break;
                    }
                    // チェック結果該当レコードなしの場合
                    if (chkNgFlg) {
                        // 無効を設定し、次chkBOをチェック
                        chkBO.setSetJoYukoFlg(false);
                        break;
                    }
                }
            }
            // チェック結果を結果に設定
            result.set(i, chkBO);
        }
        // 検索結果正常
        res.setProcessResult(ProcessResultConstants.NORMAL);
        res.setProcResult(OpeFstActSptListSrchResBO.PROCRESULT_OK);
        res.setResultListSysalmJoken(result);
        return res;
    }

    /**
     * <p>[概 要] 簡易しきい値条件一覧検索処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param req 要求パラメータ
     * @return res 結果パラメータ
     * @throws SQLException DBアクセスエラー
     * @throws BusinessComponentException 終了処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 終了処理の実行に失敗した場合
     */
    protected List srchKanniThrhldJoken(DBConnection conn, OpeFstActSptListSrchReqBO req)
            throws SQLException, BusinessComponentException, EscapeBusinessComponentException {

        // 簡易しきい値条件一覧検索DAO
        ISelectDataAccessObject dao = new OpeFstActSptListSrchKanniThrhldJokenListDAO(req.getUserId());
        List result = null;
        result = (List) dao.select(conn, req);
        return result;
    }

    /**
     * <p>[概 要] 初期処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 初期処理実行に失敗した場合
     * @throws EscapeBusinessComponentException 初期処理実行に失敗した場合
     */
    protected void init(BusinessComponentContext context)
            throws BusinessComponentException, EscapeBusinessComponentException {
        if (MHH.isDebug()) {
            MHH.debug(getFunctionName() + " ###### 処理開始 #####");
            MHH.debug("req:" + context.get(ICsMessage.REQUEST_MESSAGE_KEY));
        }
    }

    /**
     * <p>[概 要] 終了処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 終了処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 終了処理の実行に失敗した場合
     */
    protected void fin(BusinessComponentContext context)
            throws BusinessComponentException, EscapeBusinessComponentException {
        if (MHH.isDebug()) {
            MHH.debug("res:" + context.get(ICsMessage.RESPONSE_MESSAGE_KEY));
            MHH.debug(getFunctionName() + " ###### 処理終了 #####");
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
 * $Log: OpeFstActSptListSrchBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
