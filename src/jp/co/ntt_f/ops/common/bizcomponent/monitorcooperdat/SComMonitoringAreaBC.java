package jp.co.ntt_f.ops.common.bizcomponent.monitorcooperdat;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import jp.co.ntt_f.ops.base.bizcomponent.AbstractBusinessComponent;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
// CWK2-0092FC2 削除行
//import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
// CWK2-0092FC2 削除行
//import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.bizcomponent.supportbasic.SComDBAccessBO;
import jp.co.ntt_f.ops.common.bizcomponent.supportbasic.SComDBAccessDAO;
import jp.co.ntt_f.ops.common.constants.GekijinFlgConstants;
import jp.co.ntt_f.ops.common.constants.KansiFlagConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.common.constants.UserDivCdConstants;
import jp.co.ntt_f.ops.message.cs.general.bilsrch.bilsrch.BilDataReqBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 監視区域情報を取得するビジネスコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2006/09/11 CWK2-0092FC2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 宋 万発 初版
 * @author 2006/09/11 山口 優 CWK2-0092FC2 対応
 */
public class SComMonitoringAreaBC extends AbstractBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SComMonitoringAreaBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "監視区域情報取得";

    /**
     * クラス名です。
     */
    private static final String CLASS_NAME = "SComMonitoringAreaBC";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "SComMonitoringAreaBC");

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
            .getMessageHandlingHelper(SComMonitoringAreaBC.class);


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext リクエストオブジェクト
     */
    public SComMonitoringAreaBC(BusinessComponentContext componentContext) {
        super(componentContext);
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

        // 電文からリクエストBOを取得します。
        SComMonitoringAreaBO req = (SComMonitoringAreaBO) context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        // レスポンスBOです。
        SComMonitoringAreaBO res = null;

        try {
            //コネクションの取得
            DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

            int kansiFlg = req.getKansiFlg();
            String termId = req.getTermId();
            int userKbnCd = req.getUserKbnCd();
            int gekijinFlg = req.getGekijinFlg();
            int sitenFlg = req.getSitenFlg();

            // 個別監視フラグ未設定の場合、自動取得
            if (kansiFlg == NullValueConstants.INT_NULL) {



                SComDBAccessDAO dao = new SComDBAccessDAO();
                SComDBAccessBO bo = new SComDBAccessBO();

                // 個別監視フラグ検索用SQL文
                String sql = "SELECT " + HINT
                    + " A_KANSI_FLG "
                    + "FROM "
                    + " E_TERM "
                    + "WHERE "
                    + " A_TERM_ID = '" + termId + "' "
                    + " AND A_USERKBN_CD = " + userKbnCd;

                bo.setSql(sql);

                // 検索処理実行
                dao.select(conn, bo);
                List result = bo.getResultList();
                if (result != null && !result.isEmpty()) {
                    kansiFlg = Integer.parseInt(((Map)result.get(0)).get("A_KANSI_FLG").toString());
                }
            }

            int srchPattern = NullValueConstants.INT_NULL;
            if ((userKbnCd == UserDivCdConstants.MONITORING_TERMINAL_USER
                    || userKbnCd == UserDivCdConstants.REGULATION_TERMINAL_USER)
                    && gekijinFlg == GekijinFlgConstants.USUALLY_OPERATION
                    && kansiFlg == KansiFlagConstants.BASIC) {
                // 【パターン１】
                srchPattern = BilDataReqBO.PATTERN_BASIC_MONITORING_REGULATION;

            } else if ((userKbnCd == UserDivCdConstants.MONITORING_TERMINAL_USER
                    || userKbnCd == UserDivCdConstants.REGULATION_TERMINAL_USER)
                    && gekijinFlg == GekijinFlgConstants.SEVERE_OPERATION
                    && kansiFlg == KansiFlagConstants.BASIC) {
                // 【パターン２】
                srchPattern = BilDataReqBO.PATTERN_BASIC_MONITORING_REGULATION_ALL;

            } else if ((userKbnCd  == UserDivCdConstants.RESCUE_TERMINAL_USER
                    || userKbnCd  == UserDivCdConstants.INFO_TERMINAL_USER
                    || userKbnCd  == UserDivCdConstants.CUSTOMER_MONITORING_TERMINAL_USER)
                    && sitenFlg == BilDataReqBO.SITEN_FLG_EXIST
                    && kansiFlg == KansiFlagConstants.BASIC) {
                // 【パターン３】
                srchPattern = BilDataReqBO.PATTERN_BASIC_RESCUE_INFO_CUSTOMER_MONITORING;

            } else if ((userKbnCd == UserDivCdConstants.RESCUE_TERMINAL_USER
                    || userKbnCd == UserDivCdConstants.INFO_TERMINAL_USER
                    || userKbnCd == UserDivCdConstants.CUSTOMER_MONITORING_TERMINAL_USER)
                    && sitenFlg == BilDataReqBO.SITEN_FLG_NO
                    && kansiFlg == KansiFlagConstants.BASIC) {
                // 【パターン４】
                srchPattern = BilDataReqBO.PATTERN_BASIC_RESCUE_INFO_CUSTOMER_MONITORING_ALL;

            } else if ((userKbnCd == UserDivCdConstants.MONITORING_TERMINAL_USER
                    || userKbnCd == UserDivCdConstants.REGULATION_TERMINAL_USER)
                    && gekijinFlg == GekijinFlgConstants.USUALLY_OPERATION
                    && kansiFlg == KansiFlagConstants.INDIVIDUAL) {
                // 【パターン５】
                srchPattern = BilDataReqBO.PATTERN_INDIVIDUAL_MONITORING_REGULATION;

            } else if ((userKbnCd == UserDivCdConstants.MONITORING_TERMINAL_USER
                    || userKbnCd == UserDivCdConstants.REGULATION_TERMINAL_USER)
                    && gekijinFlg == GekijinFlgConstants.SEVERE_OPERATION
                    && kansiFlg == KansiFlagConstants.INDIVIDUAL) {
                // 【パターン６】
                srchPattern = BilDataReqBO.PATTERN_INDIVIDUAL_MONITORING_REGULATION_ALL;

            } else if ((userKbnCd == UserDivCdConstants.RESCUE_TERMINAL_USER
                    || userKbnCd == UserDivCdConstants.INFO_TERMINAL_USER
                    || userKbnCd == UserDivCdConstants.CUSTOMER_MONITORING_TERMINAL_USER)
                    && kansiFlg == KansiFlagConstants.INDIVIDUAL) {
                // 【パターン７】
                srchPattern = BilDataReqBO.PATTERN_INDIVIDUAL_RESCUE_INFO_CUSTOMER_MONITORING;

            } else if (userKbnCd == UserDivCdConstants.CUSTOMER_USER
                    && kansiFlg == KansiFlagConstants.INDIVIDUAL) {
                // 【パターン８】
                srchPattern = BilDataReqBO.PATTERN_INDIVIDUAL_CUSTOMER;
            }
            req.setSrchPattern(srchPattern);

            String userId = req.getUserId();
            int sitenCd = req.getSitenCd();
            int eigyoCd = req.getEigyoCd();

            // レスポンスBOを生成します。
            res = new SComMonitoringAreaBO(req);

            // 検索処理実行
            SComMonitoringAreaDAO dao = new SComMonitoringAreaDAO(userId);
            List result = (List)dao.select(conn, req);
            int size = result.size();
            if (size > 0) {

                Set sitenSet = new HashSet();
                Set eigyoSet = new HashSet();
                Set scSet = new HashSet();

                List sitenList = new ArrayList();
                List eigyoList = new ArrayList();
                List scList = new ArrayList();

                for (int i = 0; i < size; i++) {

                    Map row = (Map)result.get(i);

                    if (!sitenSet.contains(row.get(SComMonitoringAreaBO.SITEN_CD))) {
                        Map map = new HashMap();
                        map.put(SComMonitoringAreaBO.SITEN_CD, row.get(SComMonitoringAreaBO.SITEN_CD));
                        map.put(SComMonitoringAreaBO.SITEN_NM, row.get(SComMonitoringAreaBO.SITEN_NM));
                        map.put(SComMonitoringAreaBO.OPSSBT_CD, row.get(SComMonitoringAreaBO.OPSSBT_CD));
                        sitenList.add(map);
                        sitenSet.add(row.get(SComMonitoringAreaBO.SITEN_CD));
                    }

                    if (!eigyoSet.contains(row.get(SComMonitoringAreaBO.EIGYO_CD))) {
                        Map map = new HashMap();
                        map.put(SComMonitoringAreaBO.SITEN_CD, row.get(SComMonitoringAreaBO.SITEN_CD));
                        map.put(SComMonitoringAreaBO.EIGYO_CD, row.get(SComMonitoringAreaBO.EIGYO_CD));
                        map.put(SComMonitoringAreaBO.EIGYO_NM, row.get(SComMonitoringAreaBO.EIGYO_NM));
                        map.put(SComMonitoringAreaBO.OPSSBT_CD, row.get(SComMonitoringAreaBO.OPSSBT_CD));
                        if (sitenCd == NullValueConstants.INT_NULL
                            || sitenCd == Integer.parseInt(row.get(SComMonitoringAreaBO.SITEN_CD).toString())) {

                            eigyoList.add(map);
                        }
                        eigyoSet.add(row.get(SComMonitoringAreaBO.EIGYO_CD));
                    }

                    if (!scSet.contains(row.get(SComMonitoringAreaBO.SC_CD))) {
                        Map map = new HashMap();
                        map.put(SComMonitoringAreaBO.SITEN_CD, row.get(SComMonitoringAreaBO.SITEN_CD));
                        map.put(SComMonitoringAreaBO.EIGYO_CD, row.get(SComMonitoringAreaBO.EIGYO_CD));
                        map.put(SComMonitoringAreaBO.SC_CD, row.get(SComMonitoringAreaBO.SC_CD));
                        map.put(SComMonitoringAreaBO.SC_NM, row.get(SComMonitoringAreaBO.SC_NM));
                        map.put(SComMonitoringAreaBO.OPSSBT_CD, row.get(SComMonitoringAreaBO.OPSSBT_CD));
                        map.put(SComMonitoringAreaBO.GYKKNS_FLG, row.get(SComMonitoringAreaBO.GYKKNS_FLG));
                        if (eigyoCd == NullValueConstants.INT_NULL
                            || eigyoCd == Integer.parseInt(row.get(SComMonitoringAreaBO.EIGYO_CD).toString())) {

                            scList.add(map);
                        }
                        scSet.add(row.get(SComMonitoringAreaBO.SC_CD));
                    }
                }

                res.setSitenList(sitenList);
                res.setEigyoList(eigyoList);
                res.setScList(scList);
            }

            // 結果正常
            res.setProcessResult(ProcessResultConstants.NORMAL);

        } catch (Exception e) {
            throw new BusinessComponentException(e.getMessage(), e);
        } finally {
            context.put(ICsMessage.REQUEST_MESSAGE_KEY, req);
            context.put(ICsMessage.RESPONSE_MESSAGE_KEY, res);
        }
    }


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
            MHH.debug("req:" + ((SComMonitoringAreaBO)context.get(ICsMessage.REQUEST_MESSAGE_KEY)).toString());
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
            MHH.debug("res:" + ((SComMonitoringAreaBO)context.get(ICsMessage.RESPONSE_MESSAGE_KEY)).toString());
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
 * $Log: SComMonitoringAreaBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
