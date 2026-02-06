package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.regintmeasdisp.regintmeasdisp;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.ISelectDataAccessObject;
import jp.co.ntt_f.ops.base.util.db.SelectClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.HeHuFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihoSibtCdConstants;
import jp.co.ntt_f.ops.common.constants.KeihoSistCdConstants;
import jp.co.ntt_f.ops.common.constants.KeihouSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.common.constants.TidenMskcFlgConstants;
import jp.co.ntt_f.ops.common.constants.TikiTansiSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.TokuteiOnFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.SimpleSQLExecuterUtil;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.BilStatPowerfailMaskExistGetRsltBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.ComAlarmBSeriesInfoGetBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.ComAlarmCommTrblInfoGetRsltBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.ComAlarmEngInfoGetRsltBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.CommTrblAlarmBSeriesBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.CommTrblAlarmMSeriesBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.IComAlarmBilStatGetBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.IComAlarmBilStatGetRsltBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.ReTestBO;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] 共有警報・ビル状態取得処理ビジネスコンポネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2005/11/28 CWK2-0162PT 対応。
 *            2006/1/5 CWK2-0219PT 対応。
 *            2006/05/11 CWK2-0172SI4 対応。
 *            2006/06/15 CWK2-0166PT2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 * @author 2006/05/11 伊藤正顕 CWK2-0172SI4 故障改修
 * @author 2006/06/15 伊藤正顕 CWK2-0166PT2 故障改修
 */
public class ComAlarmBilStatGetBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ComAlarmBilStatGetBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(ComAlarmBilStatGetBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "共有警報・ビル状態取得処理ビジネスコンポネント";

    /**
     * 共有情報・ビル状態取得処理実行パラメータのバインドキーです。
     * <code>ComAlarmBilStatGetBC</code> を実行する際は
     * <code>BusinessComponentContext</code> に
     * このバインドキーで必ず設定する必要があります。
     */
    static final String REQUEST_BO_KEY = "ComAlarmBilStatGetBO";

    /**
     * 共有情報・ビル状態取得結果のバインドキーです。
     * <code>ComAlarmBilStatGetBC</code> を実行する際は <code>BusinessComponentContext</code>
     * にこのバインドキーで必ず設定する必要があります。
     */
    static final String RESPONSE_BO_KEY = "ComAlarmBilStatGetRsltBO";

    /**
     * プログラム名です。
     */
    private static final String PGNAME = "ComAlarmBilStatGetBC";

    /**
     * ヒント句（検索）です。
     */
    private static final String HINT = DBUtil.createSelHintComment(PGNAME);

    /**
     * 階層区分の未設定値です。
     */
    private static final int HIERARCHY_DIV_NON_SETUP = 9;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext ビジネスコンポネントコンテキスト
     */
    public ComAlarmBilStatGetBC(BusinessComponentContext componentContext) {

        super(componentContext);
    }


    /**
     * <p>[概 要] 共有警報・ビル状態取得処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
                    throws BusinessComponentException,
                    EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + "開始");
        }

        try {

            // 共有情報・ビル状態取得実行パラメータを取得
            IComAlarmBilStatGetBO requestBO = (IComAlarmBilStatGetBO)context.get(REQUEST_BO_KEY);

            // 共有情報・ビル状態取得結果を取得
            IComAlarmBilStatGetRsltBO responseBO = (IComAlarmBilStatGetRsltBO)context.get(RESPONSE_BO_KEY);

            // DBコネクションの取得
            DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

            // 共有警報(通信異常)情報取得結果
            ISelectDataAccessObject comAlarmCommTrblInfoGetDAO = null;
            List commTrblInfoList = null;
            if (requestBO.isNeededSisnkai()) {
                // 資産管理会社条件要否が「要」の場合
                comAlarmCommTrblInfoGetDAO = new CustTermComAlarmCommTrblInfoGetDAO(requestBO.getUserId());
                commTrblInfoList = (List)comAlarmCommTrblInfoGetDAO.select(conn, requestBO);

            } else {
                // 上記以外の場合
                comAlarmCommTrblInfoGetDAO = new ComAlarmCommTrblInfoGetDAO(requestBO.getUserId());
                commTrblInfoList = (List)comAlarmCommTrblInfoGetDAO.select(conn, requestBO);
            }

            // 共有警報(通信異常)
            int commTrbl = (commTrblInfoList.isEmpty()) ? IComAlarmBilStatGetRsltBO.FLG_OFF
                                                           : IComAlarmBilStatGetRsltBO.FLG_ON;

            // 共有警報(停電・自ビル)
            int powerfailThisBil = getComAlarmPowerfailExistThisBill(conn, requestBO);

            // 共有警報(停電・他ビル)
            int powerfailOtherBil = getComAlarmPowerfailExistOtherBill(conn, requestBO);

            // 共有警報(ENG)情報取得結果
            ComAlarmEngInfoGetDAO comAlarmEngInfoGetDAO = new ComAlarmEngInfoGetDAO(requestBO.getUserId());
            List engInfoList = (List)comAlarmEngInfoGetDAO.select(conn, requestBO);

            // 共有警報(ENG)
            int eng = getComAlarmEngInfo(engInfoList);

            //CWK2-0172SI4 修正開始
//            // 共有警報(B系)情報(自ビル)取得結果
//            List bSeriesInfoThisBilList = getComAlarmBSeriesInfo(conn, requestBO,
//                                            new ComAlarmBSeriesInfoGetThisBilDAO(requestBO.getUserId()));
//            // 共有警報(B系・自ビル)
//            int bSeriesThisBil = (bSeriesInfoThisBilList.isEmpty()) ? IComAlarmBilStatGetRsltBO.FLG_OFF
//                                                                        : IComAlarmBilStatGetRsltBO.FLG_ON;
//
//            // 共有警報(B系)情報(他ビル)取得結果
//            List bSeriesInfoOtherBilList = getComAlarmBSeriesInfo(conn, requestBO,
//                                            new ComAlarmBSeriesInfoGetOtherBilDAO(requestBO.getUserId()));
//            // 共有警報(B系・他ビル)
//            int bSeriesOtherBil = (bSeriesInfoOtherBilList.isEmpty()) ? IComAlarmBilStatGetRsltBO.FLG_OFF
//                                                                        : IComAlarmBilStatGetRsltBO.FLG_ON;
            List bSeriesInfoThisBilList = new ArrayList();
            int bSeriesThisBil = IComAlarmBilStatGetRsltBO.FLG_OFF;
            List bSeriesInfoOtherBilList = new ArrayList();
            int bSeriesOtherBil = IComAlarmBilStatGetRsltBO.FLG_OFF;
            if (!requestBO.isCustomerUser()) {
                // お客様端末以外の場合

                // 共有警報(B系)情報(自ビル)取得結果
                bSeriesInfoThisBilList = getComAlarmBSeriesInfo(conn, requestBO,
                                                new ComAlarmBSeriesInfoGetThisBilDAO(requestBO.getUserId()));
                // 共有警報(B系・自ビル)
                bSeriesThisBil = (bSeriesInfoThisBilList.isEmpty()) ? IComAlarmBilStatGetRsltBO.FLG_OFF
                                                                            : IComAlarmBilStatGetRsltBO.FLG_ON;

                // 共有警報(B系)情報(他ビル)取得結果
                bSeriesInfoOtherBilList = getComAlarmBSeriesInfo(conn, requestBO,
                                                new ComAlarmBSeriesInfoGetOtherBilDAO(requestBO.getUserId()));
                // 共有警報(B系・他ビル)
                bSeriesOtherBil = (bSeriesInfoOtherBilList.isEmpty()) ? IComAlarmBilStatGetRsltBO.FLG_OFF
                                                                            : IComAlarmBilStatGetRsltBO.FLG_ON;
            }
            //CWK2-0172SI4 修正終了

            // ビル状態(入局中)
            int bilStatEnter = getBilStatEnterExist(conn, requestBO);

            // ビル状態(特定作業)
            int bilStatWork = getBilStatSpecifyWorkExist(conn, requestBO);

            BilStatPowerfailMaskExistGetDAO bilStatSpecifyWorkExistGetDAO
                                        = new BilStatPowerfailMaskExistGetDAO(requestBO.getUserId());
            List bilStatList = (List)bilStatSpecifyWorkExistGetDAO.select(conn, requestBO);

            // ビル状態(停電マスク中)
            int bilStatPowerfailMask = getBilStatPowerfailMaskExist(bilStatList);

            // RE試験中情報取得
            RETestInfoGetDAO reTestGetDAO = new RETestInfoGetDAO(requestBO.getUserId());
            List reTestInfoList = (List)reTestGetDAO.select(conn, requestBO);

            // 返却パラメータ設定
            // 共有警報(通信異常)
            responseBO.setComAlarmCommTrbl(commTrbl);
            // 共有警報(停電・自ビル)
            responseBO.setComAlarmPowerfailExistThisBil(powerfailThisBil);
            // 共有警報(停電・他ビル)
            responseBO.setComAlarmPowerfailExistOtherBil(powerfailOtherBil);
            // 共有警報(ENG)
            responseBO.setComAlarmEng(eng);
            // 共有警報(B系・自ビル)
            responseBO.setComAlarmBSeriesInfoThisBil(bSeriesThisBil);
            // 共有警報(B系・他ビル)
            responseBO.setComAlarmBSeriesInfoOtherBil(bSeriesOtherBil);
            // ビル状態(入局中)
            responseBO.setBilStatEnterExist(bilStatEnter);
            // ビル状態(特定作業)
            responseBO.setBilStatSpecifyWorkExist(bilStatWork);
            // ビル状態(停電マスク中)
            responseBO.setBilStatPowerfailMaskExist(bilStatPowerfailMask);

            // 通信異常警報(M系)
            CommTrblAlarmMSeriesBO[] mSeriesBO = createCommTrblAlarmMSeriesBO(commTrblInfoList);
            responseBO.setCommTrblAlarmMSeriesBO(mSeriesBO);

            // 通信異常警報(B系)
            List bSeriesInfo = new ArrayList(bSeriesInfoThisBilList);
            bSeriesInfo.addAll(bSeriesInfoOtherBilList);
            CommTrblAlarmBSeriesBO[] bSeriesBO = createCommTrblAlarmBSeriesBO(bSeriesInfo);
            responseBO.setCommTrblAlarmBSeriesBO(bSeriesBO);

            // RE試験中情報
            responseBO.setReTestBO((ReTestBO[])reTestInfoList.toArray(new ReTestBO[reTestInfoList.size()]));

            // 処理結果
            ((AbstractCsMessage)responseBO).setProcessResult(ProcessResultConstants.NORMAL);

        } catch (SQLException e) {
            // データベース異常
            throw new BusinessComponentException(e.getMessage(), e);
        }

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + "終了");
        }
    }

    /**
     * <p>[概 要] お客様端末共有警報(通信異常)情報を取得し、取得結果から共有警報(通信異常)を判定して返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param requestBO 共有情報・ビル状態取得実行パラメータ
     * @return 共有警報(通信異常)
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private int getCustTermComAlarmCommTrblExist(DBConnection conn, IComAlarmBilStatGetBO requestBO)
                                                                                  throws SQLException {

        ISelectDataAccessObject getDAO = new CustTermComAlarmCommTrblInfoGetDAO(requestBO.getUserId());
        if (getDAO.select(conn, requestBO).isEmpty()) {
            // 該当データなしの場合
            return IComAlarmBilStatGetRsltBO.FLG_OFF;
        }

        return IComAlarmBilStatGetRsltBO.FLG_ON;

    }

    /**
     * <p>[概 要] 共有警報(停電)有無(自ビル)を取得し、取得結果から共有警報(停電・自ビル)を判定して返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param requestBO 共有情報・ビル状態取得実行パラメータ
     * @return 共有警報(停電・自ビル)
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private int getComAlarmPowerfailExistThisBill(DBConnection conn, IComAlarmBilStatGetBO requestBO)
                                                                                  throws SQLException {

        AbstractSelectDAO getDAO = new ComAlarmPowerfailExistGetThisBilDAO(requestBO.getUserId());
        if (getDAO.select(conn, requestBO).isEmpty()) {
            // 該当データなしの場合
            return IComAlarmBilStatGetRsltBO.FLG_OFF;
        }

        return IComAlarmBilStatGetRsltBO.FLG_ON;

    }


    /**
     * <p>[概 要] 共有警報(停電)有無(他ビル)を取得し、取得結果から共有警報(停電・他ビル)を判定して返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param requestBO 共有情報・ビル状態取得実行パラメータ
     * @return 共有警報(停電・他ビル)
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private int getComAlarmPowerfailExistOtherBill(DBConnection conn, IComAlarmBilStatGetBO requestBO)
                                                                                  throws SQLException {

        AbstractSelectDAO getDAO = new ComAlarmPowerfailExistGetOtherBilDAO(requestBO.getUserId());
        if (getDAO.select(conn, requestBO).isEmpty()) {
            // 該当データなしの場合
            return IComAlarmBilStatGetRsltBO.FLG_OFF;
        }

        return IComAlarmBilStatGetRsltBO.FLG_ON;

    }


    /**
     * <p>[概 要] 取得結果から共有警報(ENG)を判定して返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param result 共有警報(ENG)情報取得結果のリスト
     * @return 共有警報(ENG)
     */
    private int getComAlarmEngInfo(List result) {

        if (result.isEmpty()) {
            // 該当データなしの場合
            return IComAlarmBilStatGetRsltBO.FLG_OFF;
        }

        // 共有警報(ENG)
        int eng = NullValueConstants.INT_NULL;

        // 1件目の地気端子種別CDを取得
        int tikitansisbtCd = ((ComAlarmEngInfoGetRsltBO)result.get(0)).getTikitansisbtCd();
        if (tikitansisbtCd == TikiTansiSbtCdConstants.ENGINE_TROUBLE) {
            // 「エンジン故障」の場合
            return IComAlarmBilStatGetRsltBO.COM_ALARM_ENG_TROUBLE;

        } else if (tikitansisbtCd == TikiTansiSbtCdConstants.ENGINE_OPERATION) {
            // 「エンジン運転」の場合
            eng = IComAlarmBilStatGetRsltBO.COM_ALARM_ENG_OPERATION;
            // まだエンジン故障が存在するかもしれないので return しない。
        }

        return eng;
    }


    /**
     * <p>[概 要] 共有警報(B系)情報(自ビル・他ビル)を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param requestBO 共有情報・ビル状態取得実行パラメータ
     * @param getDAO 共有警報(B系)情報(自ビル)または共有警報(B系)情報(他ビル)取得オブジェクト
     * @return 共有警報(B系)情報(自ビル・他ビル)取得結果のリスト
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private List getComAlarmBSeriesInfo(DBConnection conn, IComAlarmBilStatGetBO requestBO,
                                                    AbstractSelectDAO getDAO) throws SQLException {

        return (List)getDAO.select(conn, requestBO);
    }


    /**
     * <p>[概 要] ビル状態(入局中)有無を取得し、取得結果からビル状態(入局中)を判定して返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param requestBO 共有情報・ビル状態取得実行パラメータ
     * @return ビル状態(入局中)
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private int getBilStatEnterExist(DBConnection conn, IComAlarmBilStatGetBO requestBO) throws SQLException {

        AbstractSelectDAO getDAO = new BilStatEnterExistGetDAO(requestBO.getUserId());
        if (getDAO.select(conn, requestBO).isEmpty()) {
            // 該当データなしの場合
            return IComAlarmBilStatGetRsltBO.FLG_OFF;
        }

        return IComAlarmBilStatGetRsltBO.FLG_ON;

    }


    /**
     * <p>[概 要] ビル状態（特定作業）有無を取得し、取得結果からビル状態(特定作業)を判定して返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnectionオブジェクト
     * @param requestBO 共有情報・ビル取得実行パラメータ
     * @return PowerfailMask
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private int getBilStatSpecifyWorkExist(DBConnection conn, IComAlarmBilStatGetBO requestBO)
                                                        throws SQLException {

        if (MHH.isDebug()) {
            MHH.debug("ビル情報検索処理 開始");
        }
        HintClause hintClauseSel = new HintClause();
        SelectClause selClause = new SelectClause();
        WhereClause where = new WhereClause();
        hintClauseSel.clear();
        where.clear();
        selClause.clear();

        hintClauseSel.setComment(HINT);

        // 検索条件
        where.stringColumn("A_BILL_ID").equal(requestBO.getBillId()); // ビルIDを設定
        where.intColumn("A_GENYOU_FLG").equal(GenyouFlgConstants.FLAG_ON);   // 現用フラグを設定
        // 取得項目
        selClause.column("A_TOKUTEI_ON_FLG");                       // 特定作業中フラグ
        Iterator it = SimpleSQLExecuter.select(conn, "E_KIKIBILL", selClause, where, hintClauseSel).iterator();

        int tokuteiOnFlg = NullValueConstants.INT_NULL;
        if (it.hasNext()) {
            HashMap row = (HashMap) it.next();
            tokuteiOnFlg = SimpleSQLExecuterUtil.getIntNull(row.get("A_TOKUTEI_ON_FLG"));
        }

        return tokuteiOnFlg == TokuteiOnFlgConstants.FLAG_ON
                        ? IComAlarmBilStatGetRsltBO.FLG_ON : IComAlarmBilStatGetRsltBO.FLG_OFF;

    }



    /**
     * <p>[概 要] ビル状態(停電マスク中)有無取得結果からビル状態(停電マスク中)を判定して返します。</p>
     * <p>[詳 細] ビル状態(停電マスク中)有無取得結果には検索結果が格納されている必要があります。</p>
     * <p>[備 考] 特にありません。</p>
     * @param result ビル状態(停電マスク中)有無取得結果のリスト
     * @return ビル状態(停電マスク中)
     */
    private int getBilStatPowerfailMaskExist(List result) {

        if (result.isEmpty()) {
            // 該当データなしの場合
            return IComAlarmBilStatGetRsltBO.FLG_OFF;
        }

        // 停電マスク中フラグを取得
        int tidenmskPosFlg = ((BilStatPowerfailMaskExistGetRsltBO)result.get(0)).getTidenmskPosFlg();
        if (tidenmskPosFlg == TidenMskcFlgConstants.FLG_MASK) {
            // 「マスク中」の場合
            return IComAlarmBilStatGetRsltBO.FLG_ON;
        } else {
            // 上記以外の場合
            return IComAlarmBilStatGetRsltBO.FLG_OFF;
        }

    }


    /**
     * <p>[概 要] 通信異常警報(M系)情報を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 指定されたリストの要素は共有警報(通信異常)情報取得結果オブジェクトである必要があります。</p>
     * @param commTrblInfoList 共有警報(通信異常)情報取得結果
     * @return 通信異常警報(M系)情報
     */
    private CommTrblAlarmMSeriesBO[] createCommTrblAlarmMSeriesBO(List commTrblInfoList) {

        CommTrblAlarmMSeriesBO[] mSeriesBO = new CommTrblAlarmMSeriesBO[commTrblInfoList.size()];

        for (int i = 0; i < mSeriesBO.length; i++) {

            // 共有警報(通信異常)情報取得結果取得
            ComAlarmCommTrblInfoGetRsltBO result = (ComAlarmCommTrblInfoGetRsltBO)commTrblInfoList.get(i);

            mSeriesBO[i] = new CommTrblAlarmMSeriesBO();

            // 監視装置ID
            mSeriesBO[i].setDivId(result.getSotiId());

            // 階層区分
            if (result.getKeihoSibtCd() == KeihoSibtCdConstants.COMM_TROUBLE) {
                // 警報識別CDが「通信異常警報」の場合
                if (result.getCodeProp2() != null && !result.getCodeProp2().equals("")) {
                    mSeriesBO[i].setClassType(Integer.parseInt(result.getCodeProp2()));
                } else {
                    // コード属性が「未設定」の場合
                    mSeriesBO[i].setClassType(HIERARCHY_DIV_NON_SETUP);
                }
            } else {
                // 上記以外の場合
                mSeriesBO[i].setClassType(CommTrblAlarmMSeriesBO.CLASS_TYPE_MONITOR_DIV);
            }

            // 業務規制フラグ
            if (result.getKeihoSistCd() == KeihoSistCdConstants.BIZ_RGLT) {
                // 警報識別詳細CDが「業務規制」の場合
                mSeriesBO[i].setRgltFlg(IComAlarmBilStatGetRsltBO.FLG_ON);
            } else {
                // 上記以外の場合
                mSeriesBO[i].setRgltFlg(IComAlarmBilStatGetRsltBO.FLG_OFF);
            }

            // M系異常フラグ
            //CWK2-0166PT2 修正開始
//            if ((result.getHeHuFlg() == HeHuFlgConstants.GENERATING)
//                    && (result.getKeihoSistCd() != KeihoSistCdConstants.BASE_ERROR)) {
//                // 発生・復旧フラグが「発生」 かつ 警報識別詳細CDが「基板異常」以外の場合
//                mSeriesBO[i].setMSeriesTrblFlg(IComAlarmBilStatGetRsltBO.FLG_ON);
//            } else {
//                // 上記以外の場合
//                mSeriesBO[i].setMSeriesTrblFlg(IComAlarmBilStatGetRsltBO.FLG_OFF);
//            }
            int mSeriesTrblFlg = NullValueConstants.INT_NULL;
            if (result.getHeHuFlg() == HeHuFlgConstants.GENERATING) {
                // 発生・復旧フラグが「発生」の場合
                if ((result.getKeihoSistCd() == KeihoSistCdConstants.BASE_ERROR)
                        || (result.getKeihoSibtCd() == KeihoSibtCdConstants.CHANGE_GROUND
                                && result.getKeihoSistCd() == KeihoSistCdConstants.MLU_COMM_ERROR)) {
                    // ①警報識別詳細CDが「基板異常」の場合 または
                    // ②警報識別CDが「地気変化通知」且つ 警報識別詳細CDが「Ｍ／Ｌ－Ｕ通信異常」の場合
                    mSeriesTrblFlg = IComAlarmBilStatGetRsltBO.FLG_OFF;
                } else {
                    // 上記以外の場合
                    mSeriesTrblFlg = IComAlarmBilStatGetRsltBO.FLG_ON;
                }
            } else {
                // 上記以外の場合
                mSeriesTrblFlg = IComAlarmBilStatGetRsltBO.FLG_OFF;
            }
            mSeriesBO[i].setMSeriesTrblFlg(mSeriesTrblFlg);

            if (MHH.isDebug()) {
                MHH.debug("発生・復旧フラグ：" + result.getHeHuFlg());
                MHH.debug("警報識別ＣＤ：" + result.getKeihoSibtCd());
                MHH.debug("警報識別詳細ＣＤ：" + result.getKeihoSistCd());
                MHH.debug("M系異常フラグ：" + mSeriesTrblFlg);
            }
            //CWK2-0166PT2 修正終了
        }

        return mSeriesBO;

    }

    /**
     * <p>[概 要] 通信異常警報(B系)情報を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 指定されたリストの要素は共有警報(B系)情報取得結果オブジェクト
     *            である必要があります。</p>
     * @param bSeriesList 共有警報(B系)情報取得結果(自ビル・他ビル)
     * @return 通信異常警報(B系)情報
     */
    private CommTrblAlarmBSeriesBO[] createCommTrblAlarmBSeriesBO(
        List bSeriesList) {

        // 通信異常の監視装置IDのリストを取得
        List trblSotiIdList = getCommTrblSotiIdList(bSeriesList);
        int size = trblSotiIdList.size();
        CommTrblAlarmBSeriesBO[] bSeriesBO = new CommTrblAlarmBSeriesBO[size];

        for (int i = 0; i < size; i++) {

            // 共有警報(通信異常)情報取得結果取得
            ComAlarmBSeriesInfoGetBO result = (ComAlarmBSeriesInfoGetBO) trblSotiIdList
                .get(i);
            // 警報種別CDが「通信異常」の簡易REID
            bSeriesBO[i] = new CommTrblAlarmBSeriesBO();
            bSeriesBO[i].setDivId(result.getSotiId());
        }
        return bSeriesBO;
    }


    /**
     * <p>[概 要] 共有警報(B系)情報取得結果(自ビル・他ビル)から警報種別CDが「通信異常」の
     *            監視装置IDのリストを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 指定されたリストの要素は共有警報(B系)情報取得結果オブジェクトである必要があります。</p>
     * @param bSeriesList 共有警報(B系)情報取得結果(自ビル・他ビル)
     * @return 監視装置IDのリスト
     */
    private List getCommTrblSotiIdList(List bSeriesList) {

        // 監視装置IDのリスト
        List trblSotiIdList = new ArrayList();

        Iterator it = bSeriesList.iterator();
        while (it.hasNext()) {
            ComAlarmBSeriesInfoGetBO bSeriesBO = (ComAlarmBSeriesInfoGetBO)it.next();
            if (bSeriesBO.getKeihousbtCd() == KeihouSbtCdConstants.COMM_TROUBLE) {
                // 警報種別CDが「通信異常」の場合
                trblSotiIdList.add(bSeriesBO);
            }
        }

        return trblSotiIdList;
    }


    /**
     * <p>[概 要] 機能名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 機能名
     */
    public String getFunctionName() {

        return FUNCTION_NAME;
    }
}

/*
 * $Log: ComAlarmBilStatGetBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */