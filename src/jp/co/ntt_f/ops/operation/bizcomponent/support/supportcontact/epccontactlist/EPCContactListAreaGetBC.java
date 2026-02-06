package jp.co.ntt_f.ops.operation.bizcomponent.support.supportcontact.epccontactlist;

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
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.ISelectDataAccessObject;
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.bizcomponent.supportbasic.SComDBAccessBO;
import jp.co.ntt_f.ops.common.bizcomponent.supportbasic.SComDBAccessDAO;
import jp.co.ntt_f.ops.common.constants.GekijinFlgConstants;
import jp.co.ntt_f.ops.common.constants.KansiFlagConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.common.constants.UserDivCdConstants;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 監視区域情報を取得するビジネスコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2006/08/10 CWK2-007 MA 対応。</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 宋 万発 初版
 * @author 2006/08/10 武正 貴嗣 CWK2-007 MA 対応
 */
public class EPCContactListAreaGetBC extends AbstractBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EPCContactListAreaGetBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "監視区域情報取得";

    /**
     * クラス名です。
     */
    private static final String CLASS_NAME = "EPCContactListAreaGetBC";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "EPCContactListAreaGetBC");

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
            .getMessageHandlingHelper(EPCContactListAreaGetBC.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext リクエストオブジェクト
     */
    public EPCContactListAreaGetBC(BusinessComponentContext componentContext) {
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

        // 電文からリクエストBOを取得します
        // CWK2-0077 MA 修正開始
//        EPCContactListAreaGetBO req = (EPCContactListAreaGetBO) context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        EPCContactListAreaGetBO req =
            (EPCContactListAreaGetBO) context.get(EPCContactListAreaGetBO.PARAM_REQUEST_KEY);
        // CWK2-0077 MA 修正終了

        // レスポンスBO生成します
        EPCContactListAreaGetBO res = new EPCContactListAreaGetBO(req);

        try {

            // 個別監視フラグ未設定の場合、自動取得
            if (req.getKansiFlg() == NullValueConstants.INT_NULL) {
                //コネクションの取得
                DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

                SComDBAccessDAO dao = new SComDBAccessDAO();
                SComDBAccessBO bo = new SComDBAccessBO();

                // 個別監視フラグ検索用SQL文
                String sql = "SELECT " + HINT
                    + " A_KANSI_FLG "
                    + "FROM "
                    + "E_TERM "
                    + "WHERE "
                    + "A_TERM_ID = '" + req.getTermId() + "' AND "
                    + "A_USERKBN_CD = " + req.getUserKbnCd();

                bo.setSql(sql);

                // 検索処理実行
                dao.select(conn, bo);
                List tempResult = bo.getResultList();
                if (tempResult != null && !tempResult.isEmpty()) {
                    req.setKansiFlg(Integer.parseInt(((Map)tempResult.get(0)).get("A_KANSI_FLG").toString()));
                }

            }

            // 個別監視エリアの場合、ビルマスタとの結合の関係で、東西分けて検索します。
            if (req.getKansiFlg() == KansiFlagConstants.INDIVIDUAL) {
                req.setAllOpcFlg(false);
            }

            if ((req.getUserKbnCd() == UserDivCdConstants.MONITORING_TERMINAL_USER
                    || req.getUserKbnCd() == UserDivCdConstants.REGULATION_TERMINAL_USER)
                    && req.getGekijinFlg() == GekijinFlgConstants.USUALLY_OPERATION
                    && req.getKansiFlg() == KansiFlagConstants.BASIC) {
                req.setSrchPattern(1);
            } else if ((req.getUserKbnCd() == UserDivCdConstants.MONITORING_TERMINAL_USER
                    || req.getUserKbnCd() == UserDivCdConstants.REGULATION_TERMINAL_USER)
                    && req.getGekijinFlg() == GekijinFlgConstants.SEVERE_OPERATION
                    && req.getKansiFlg() == KansiFlagConstants.BASIC) {
                req.setSrchPattern(2);
            } else if ((req.getUserKbnCd() == UserDivCdConstants.RESCUE_TERMINAL_USER
                    || req.getUserKbnCd() == UserDivCdConstants.INFO_TERMINAL_USER
                    || req.getUserKbnCd() == UserDivCdConstants.CUSTOMER_MONITORING_TERMINAL_USER)
                    && req.getSitenFlg() == 1
                    && req.getKansiFlg() == KansiFlagConstants.BASIC) {
                req.setSrchPattern(3);
            } else if ((req.getUserKbnCd() == UserDivCdConstants.RESCUE_TERMINAL_USER
                    || req.getUserKbnCd() == UserDivCdConstants.INFO_TERMINAL_USER
                    || req.getUserKbnCd() == UserDivCdConstants.CUSTOMER_MONITORING_TERMINAL_USER)
                    && req.getSitenFlg() == 0
                    && req.getKansiFlg() == KansiFlagConstants.BASIC) {
                req.setSrchPattern(4);
            } else if ((req.getUserKbnCd() == UserDivCdConstants.MONITORING_TERMINAL_USER
                    || req.getUserKbnCd() == UserDivCdConstants.REGULATION_TERMINAL_USER)
                    && req.getGekijinFlg() == GekijinFlgConstants.USUALLY_OPERATION
                    && req.getKansiFlg() == KansiFlagConstants.INDIVIDUAL) {
                req.setSrchPattern(5);
            } else if ((req.getUserKbnCd() == UserDivCdConstants.MONITORING_TERMINAL_USER
                    || req.getUserKbnCd() == UserDivCdConstants.REGULATION_TERMINAL_USER)
                    && req.getGekijinFlg() == GekijinFlgConstants.SEVERE_OPERATION
                    && req.getKansiFlg() == KansiFlagConstants.INDIVIDUAL) {
                req.setSrchPattern(6);
            } else if ((req.getUserKbnCd() == UserDivCdConstants.RESCUE_TERMINAL_USER
                    || req.getUserKbnCd() == UserDivCdConstants.INFO_TERMINAL_USER
                    || req.getUserKbnCd() == UserDivCdConstants.CUSTOMER_MONITORING_TERMINAL_USER)
                    && req.getKansiFlg() == KansiFlagConstants.INDIVIDUAL) {
                req.setSrchPattern(7);
            } else if (req.getUserKbnCd() == UserDivCdConstants.CUSTOMER_USER
                    && req.getKansiFlg() == KansiFlagConstants.INDIVIDUAL) {
                req.setSrchPattern(8);
            }

            res.setSrchPattern(req.getSrchPattern());
            res.setAllOpcFlg(req.isAllOpcFlg());
            res.setKansiFlg(req.getKansiFlg());

            // コネクションの取得をします。
            DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

            // 検索
            ISelectDataAccessObject dao = new EPCContactListAreaGetDAO();
            List list = (List)dao.select(conn, req);
            if (list != null && !list.isEmpty()) {

                Set sitenSet = new HashSet();
                Set eigyoSet = new HashSet();
                Set scSet = new HashSet();

                List sitenList = new ArrayList();
                List eigyoList = new ArrayList();
                List scList = new ArrayList();
                List billList = new ArrayList();

                for (int i = 0; i < list.size(); i++) {
                    Map row = (Map)list.get(i);

                    if (!sitenSet.contains(row.get(EPCContactListAreaGetBO.SITEN_CD))) {
                        Map map = new HashMap();
                        map.put(EPCContactListAreaGetBO.SITEN_CD, row.get(EPCContactListAreaGetBO.SITEN_CD));
                        map.put(EPCContactListAreaGetBO.SITEN_NM, row.get(EPCContactListAreaGetBO.SITEN_NM));
                        map.put(EPCContactListAreaGetBO.OPSSBT_CD, row.get(EPCContactListAreaGetBO.OPSSBT_CD));
                        sitenList.add(map);
                        sitenSet.add(row.get(EPCContactListAreaGetBO.SITEN_CD));
                    }

                    if (!eigyoSet.contains(row.get(EPCContactListAreaGetBO.EIGYO_CD))) {
                        Map map = new HashMap();
                        map.put(EPCContactListAreaGetBO.SITEN_CD, row.get(EPCContactListAreaGetBO.SITEN_CD));
                        map.put(EPCContactListAreaGetBO.EIGYO_CD, row.get(EPCContactListAreaGetBO.EIGYO_CD));
                        map.put(EPCContactListAreaGetBO.EIGYO_NM, row.get(EPCContactListAreaGetBO.EIGYO_NM));
                        map.put(EPCContactListAreaGetBO.OPSSBT_CD, row.get(EPCContactListAreaGetBO.OPSSBT_CD));
                        if (req.getSitenCd() == NullValueConstants.INT_NULL
                            || req.getSitenCd() == Integer.parseInt(
                                    row.get(EPCContactListAreaGetBO.SITEN_CD).toString())) {
                            eigyoList.add(map);
                        }
                        eigyoSet.add(row.get(EPCContactListAreaGetBO.EIGYO_CD));
                    }

                    if (!scSet.contains(row.get(EPCContactListAreaGetBO.SC_CD))) {
                        Map map = new HashMap();
                        map.put(EPCContactListAreaGetBO.SITEN_CD, row.get(EPCContactListAreaGetBO.SITEN_CD));
                        map.put(EPCContactListAreaGetBO.EIGYO_CD, row.get(EPCContactListAreaGetBO.EIGYO_CD));
                        map.put(EPCContactListAreaGetBO.SC_CD, row.get(EPCContactListAreaGetBO.SC_CD));
                        map.put(EPCContactListAreaGetBO.SC_NM, row.get(EPCContactListAreaGetBO.SC_NM));
                        map.put(EPCContactListAreaGetBO.OPSSBT_CD, row.get(EPCContactListAreaGetBO.OPSSBT_CD));
                        map.put(EPCContactListAreaGetBO.GYKKNS_FLG, row.get(EPCContactListAreaGetBO.GYKKNS_FLG));
                        if (req.getEigyoCd() == NullValueConstants.INT_NULL
                                || req.getEigyoCd() == Integer.parseInt(
                                        row.get(EPCContactListAreaGetBO.EIGYO_CD).toString())) {
                            scList.add(map);
                        }
                        scSet.add(row.get(EPCContactListAreaGetBO.SC_CD));
                    }

                    if (req.getKansiFlg() == KansiFlagConstants.INDIVIDUAL) {
                        Map map = new HashMap();
                        map.put(EPCContactListAreaGetBO.SITEN_CD, row.get(EPCContactListAreaGetBO.SITEN_CD));
                        map.put(EPCContactListAreaGetBO.EIGYO_CD, row.get(EPCContactListAreaGetBO.EIGYO_CD));
                        map.put(EPCContactListAreaGetBO.SC_CD, row.get(EPCContactListAreaGetBO.SC_CD));
                        map.put(EPCContactListAreaGetBO.BILL_ID, row.get(EPCContactListAreaGetBO.BILL_ID));
                        map.put(EPCContactListAreaGetBO.BILL_NM, row.get(EPCContactListAreaGetBO.BILL_NM));
                        map.put(EPCContactListAreaGetBO.OPSSBT_CD, row.get(EPCContactListAreaGetBO.OPSSBT_CD));
                        map.put(EPCContactListAreaGetBO.GYKKNS_FLG, row.get(EPCContactListAreaGetBO.GYKKNS_FLG));
                        if (req.getScCd() == NullValueConstants.INT_NULL
                                || req.getScCd() == Integer.parseInt(
                                        row.get(EPCContactListAreaGetBO.SC_CD).toString())) {
                            billList.add(map);
                        }
                    }
                }
                res.setSitenList(sitenList);
                res.setEigyoList(eigyoList);
                res.setScList(scList);
                res.setBillList(billList);

            }

            // 結果正常
            res.setProcessResult(ProcessResultConstants.NORMAL);

        } catch (Exception e) {
            throw new BusinessComponentException(e.getMessage(), e);
        } finally {
            // CWK2-0077 MA 修正開始
//            context.put(ICsMessage.REQUEST_MESSAGE_KEY, req);
//            context.put(ICsMessage.RESPONSE_MESSAGE_KEY, res);
            context.put(EPCContactListAreaGetBO.PARAM_REQUEST_KEY, req);
            context.put(EPCContactListAreaGetBO.PARAM_RESPONSE_KEY, res);
            // CWK2-0077 MA 修正終了
        }
    }

    /**
     * <p>[概 要] 初期処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 必要に応じて実装して下さい。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 初期処理実行に失敗した場合
     * @throws EscapeBusinessComponentException 初期処理実行に失敗した場合
     */
    protected void init(BusinessComponentContext context) throws BusinessComponentException,
            EscapeBusinessComponentException {
        if (MHH.isDebug()) {
            MHH.debug("Start [" + CLASS_NAME + "] " + FUNCTION_NAME);
            // CWK2-0077 MA 修正開始
//            MHH.debug("req:" + context.get(ICsMessage.REQUEST_MESSAGE_KEY));
            MHH.debug("req:" + context.get(EPCContactListAreaGetBO.PARAM_REQUEST_KEY));
            // CWK2-0077 MA 修正終了
        }
    }

    // CWK2-0077 MA 削除開始
//    /**
//     * <p>[概 要] 例外発生時の処理を実行します。</p>
//     * <p>[詳 細] 例外発生時の処理を行います。</p>
//     * <p>[備 考] 必要に応じて実装して下さい。</p>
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
    // CWK2-0077 MA 削除終了

    /**
     * <p>[概 要] 終了処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 必要に応じて実装して下さい。 <br>
     * 例外出力を行う場合は、原因が特定できるログ出力を行って下さい。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 終了処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 終了処理の実行に失敗した場合
     */
    protected void fin(BusinessComponentContext context) throws BusinessComponentException,
            EscapeBusinessComponentException {
        if (MHH.isDebug()) {
            // CWK2-0077 MA 修正開始
//            MHH.debug("res:" + context.get(ICsMessage.RESPONSE_MESSAGE_KEY));
            MHH.debug("res:" + context.get(EPCContactListAreaGetBO.PARAM_RESPONSE_KEY));
            // CWK2-0077 MA 修正終了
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
 * $Log: EPCContactListAreaGetBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
