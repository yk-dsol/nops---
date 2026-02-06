package jp.co.ntt_f.ops.operation.bizcomponent.support.supportbasic.common;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.ISelectDataAccessObject;
import jp.co.ntt_f.ops.base.util.db.SelectClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.AbstractLogHelper;
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.common.bizcomponent.supportbasic.SComDBAccessBO;
import jp.co.ntt_f.ops.common.bizcomponent.supportbasic.SComDBAccessDAO;
import jp.co.ntt_f.ops.common.bizcomponent.supportbasic.SComGetCLRefreshTimeDAO;
import jp.co.ntt_f.ops.common.bizcomponent.supportbasic.SComSupportFdcCardListDAO;
import jp.co.ntt_f.ops.common.bizcomponent.supportbasic.SComSupportInfoIdGetDAO;
import jp.co.ntt_f.ops.common.bizcomponent.supportbasic.SComSupportMakerOpenListDAO;
import jp.co.ntt_f.ops.common.bizcomponent.supportbasic.SComSupportMeasureListDAO;
import jp.co.ntt_f.ops.common.bizcomponent.supportbasic.SComSupportRunStatusInfoDAO;
import jp.co.ntt_f.ops.common.constants.KeihouSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.common.constants.SotiIfCdConstants;
import jp.co.ntt_f.ops.common.constants.TaiouSotiSbtCdConstants;
// CWK2-0180 PT2 追加行
import jp.co.ntt_f.ops.common.util.db.MultipurpCodeManager;
import jp.co.ntt_f.ops.common.util.db.SimpleSQLExecuterUtil;
import jp.co.ntt_f.ops.message.cs.support.supportbasic.common.SupportBasicOutputBO;
import jp.co.ntt_f.ops.message.cs.support.supportbasic.common.SupportFdcCardBO;
import jp.co.ntt_f.ops.message.cs.support.supportbasic.common.SupportHistoryOutputBO;
import jp.co.ntt_f.ops.message.cs.support.supportbasic.common.SupportInfoListComboBO;
import jp.co.ntt_f.ops.message.cs.support.supportbasic.common.SupportInfoReqBO;
import jp.co.ntt_f.ops.message.cs.support.supportbasic.common.SupportInfoResBO;
import jp.co.ntt_f.ops.message.cs.support.supportbasic.common.SupportInfoSearchBO;
import jp.co.ntt_f.ops.message.cs.support.supportbasic.common.SupportMakerOpenBO;
import jp.co.ntt_f.ops.message.cs.support.supportbasic.common.SupportMeasureBO;
import jp.co.ntt_f.ops.message.cs.support.supportbasic.common.SupportRunStatusBO;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.nttcom.parts.io.MessageHandler;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] 対応情報検索の業務ロジッククラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/04/20 CWK2-0053 SI4 対応。
 *            2006/05/15 CWK2-0105 SP, CWK2-0107 SP, CWK2-0108 SP 対応。
 *            2006/06/21 CWK2-0164 SP, CWK2-0165 SP 対応。
 *            2006/06/29 CWK2-0180 PT2 対応。
 *            2006/09/11 CWK2-0092 FC2 対応。
 *            2007/01/10 v2_2-32 変更。
 *            2007/02/05 v2_2-23 変更。</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 宋 万発
 * @author 2006/04/20 山中 泉 CWK2-0053 SI4 バグ修正
 * @author 2006/05/15 山中 泉 CWK2-0105 SP, CWK2-0107 SP, CWK2-0108 SP 対応
 * @author 2006/06/21 山口 優 CWK2-0164 SP, CWK2-0165 SP 印刷、ファイル出力画面閾値対応
 * @author 2006/06/29 山口 優 CWK2-0180 PT2 ＤＢタイムアウト値
 * @author 2006/09/11 山口 優 CWK2-0092 FC2 対応
 * @author 2007/01/10 田中 正晃 v2_2-32 変更。
 * @author 2007/02/05 小西仁志 v2_2-23変更
 */
public class SupportListBC
        extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SupportListBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 検索結果がゼロ件だった場合のメッセージIDです。
     */
    private static final String SEARCH_RESULT_ZERO = "CZ00013";

    /**
     * データが削除されました場合のメッセージIDです。
     */
    private static final String SEARCH_RESULT_DELETED = "CZ00121";

    /**
     * タイマー値が不正又は存在しない場合のログメッセージIDです。
     */
    private static final String INVALID_TIMER_MSG = "CZ00114";

    /**
     * タイマー値が不正又は存在しない場合のログメッセージIDです。
     */
    private static final String INVALID_TIMER_LOG = "LZ00113";

    //v2_2-23追加開始
    /**
     * 警報IDが設定されていない場合のメッセージIDです。
     */
    private static final String KEIHO_ID_NULL = "CZ00102";
    //v2_2-23追加終了

    // CWK2-0180 PT2 追加開始
    /**
     * コード値です。
     */
    private static final String CODE_PROP = "1";

    /**
     * 汎用コードマスタの取得失敗や不正値の場合のログメッセージIDです。
     */
    private static final String MULTI_ERROR = "LZ00120";

    /**
     * クエリタイムアウト取得キーです。
     */
    private static final String QUERY_TIMEOUT_KEY = "QUERY_TIMEOUT";
    // CWK2-0180 PT2 追加終了

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "対応情報一覧取得業務ロジック";

    /**
     * クラス名です。
     */
    private static final String CLASS_NAME = "SupportListBC";

    // CWK2-0052 SI4 修正開始
//    /**
//     * ヒント句です。
//     */
//    private static final String HINT = DBUtil.createSelHint("",
//            "SupportListBC");
    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHintComment(CLASS_NAME);
    // CWK2-0052 SI4 修正終了

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(SupportListBC.class);

    /**
     * ヒント句です。
     */
    private static final String HINT_SEL = DBUtil.createSelHint("", "SupportListBC");

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public SupportListBC(BusinessComponentContext context) {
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

        // 電文からリクエストBOを取得します
        SupportInfoReqBO req = (SupportInfoReqBO) context.get(ICsMessage.REQUEST_MESSAGE_KEY);

        // レスポンスBO生成します
        SupportInfoResBO res = new SupportInfoResBO(req);


        try {
            //コネクションの取得をします。
            DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

            String srchType = req.getSrchType();
            long timerValue = NullValueConstants.LONG_NULL;
            long[] idList = req.getTaiouIdList();

            // コンボボックスデータです。
            SupportInfoListComboBO comboData = new SupportInfoListComboBO();

            String timerFlag = "0";         // タイマー値取得フラグ
            String taiouJyoutaiFlag = "0";  // 対応状態リスト取得フラグ
            String scHikituguFlag = "0";    // ＳＣ引継リスト取得フラグ
            String teidengenyinFlag = "0";  // 停電原因リスト取得フラグ
            String taiouListFlag = "0";     // 対応基本リスト取得フラグ
            String rirekeInfoFlag = "0";    // 履歴情報取得フラグ
            String makerInfoFlag = "0";     // メーカ公開情報取得フラグ
            String fdcInfoFlag = "0";       // 故障カード情報取得フラグ
            String keisokuInfoFlag = "0";   // 計測値情報取得フラグ
            String untenInfoFlag = "0";     // 運転状態情報取得フラグ
            // v2_2-32 追加開始
            String opcHyojiFlag = "0";      // OPC表示取得フラグ

            if (srchType != null && srchType.length() > 0) {
                timerFlag = srchType.substring(0, 1);
            }
            if (srchType != null && srchType.length() > 1) {
                taiouJyoutaiFlag = srchType.substring(1, 2);
            }
            if (srchType != null && srchType.length() > 2) {
                scHikituguFlag = srchType.substring(2, 3);
            }
            if (srchType != null && srchType.length() > 3) {
                teidengenyinFlag = srchType.substring(3, 4);
            }
            if (srchType != null && srchType.length() > 4) {
                taiouListFlag = srchType.substring(4, 5);
            }
            if (srchType != null && srchType.length() > 5) {
                rirekeInfoFlag = srchType.substring(5, 6);
            }
            if (srchType != null && srchType.length() > 6) {
                makerInfoFlag = srchType.substring(6, 7);
            }
            if (srchType != null && srchType.length() > 7) {
                fdcInfoFlag = srchType.substring(7, 8);
            }
            if (srchType != null && srchType.length() > 8) {
                keisokuInfoFlag = srchType.substring(8, 9);
            }
            if (srchType != null && srchType.length() > 9) {
                untenInfoFlag = srchType.substring(9, 10);
            }
            // v2_2-32 追加開始
            if (srchType != null && srchType.length() > 10) {
                opcHyojiFlag = srchType.substring(10, 11);
            }
            // v2_2-32 追加終了

            // CWK2-0180 PT2 追加開始
            // DBタイムアウト値取得
            int queryTimeOut = NullValueConstants.INT_NULL;
            try {
                queryTimeOut = Integer.parseInt(MultipurpCodeManager.getMultipurpCode(
                        conn, MultipurpCodeManager.QUERY_TIMEOUT, CODE_PROP, MultipurpCodeManager.CODE_PROP1));
                // 汎用コードマスタから取得した値がマイナス値ならばエラーログを出力し、デフォルト値を代入
                if (queryTimeOut < 0) {
                    // エラーログ出力
                    WarningLogHelper logHelper = new WarningLogHelper();
                    logHelper.setExecutorName(FUNCTION_NAME);
                    logHelper.setUserId(req.getUserId());
                    logHelper.setMessageId(MULTI_ERROR);
                    logHelper.setMessageValues(new Object[]{MultipurpCodeManager.QUERY_TIMEOUT});
                    logHelper.writeLog();
                    // デフォルトで0を入れる
                    queryTimeOut = 0;
                }
            } catch (NumberFormatException e) {
                // エラーログ出力
                WarningLogHelper logHelper = new WarningLogHelper();
                logHelper.setExecutorName(FUNCTION_NAME);
                logHelper.setUserId(req.getUserId());
                logHelper.setMessageId(MULTI_ERROR);
                logHelper.setMessageValues(new Object[]{MultipurpCodeManager.QUERY_TIMEOUT});
                logHelper.writeLog();
                // デフォルトで0を入れる
                queryTimeOut = 0;
            }
            if (MHH.isDebug()) {
                MHH.debug("ＤＢタイムアウト値：" + queryTimeOut);
            }
            // CWK2-0180 PT2 追加終了

            // タイマー情報
            if ("1".equals(timerFlag)) {
                SComGetCLRefreshTimeDAO dao = new SComGetCLRefreshTimeDAO();
                timerValue = dao.getRefreshTime(conn, false);
                if (timerValue <= 0) {
                    // エラー電文
                    res.setDialogMessageId(INVALID_TIMER_MSG);
                    res.setDialogMessage(MessageHandlerUtil.getMessage(INVALID_TIMER_MSG));
                    res.setProcessResult(ProcessResultConstants.ERROR);

                    // エラーログ出力
                    writeLog(context, MessageHandler.ERROR, INVALID_TIMER_LOG);

                    throw new EscapeBusinessComponentException();

                }
                res.setTimerVal(timerValue);
            }

            // 対応基本
            if ("1".equals(taiouListFlag)) {
                // 対応情報詳細検索要求
                if (req.getSearchMode() == SupportInfoReqBO.SEARCH_MODE_DETAIL) {
                    long taiouId = NullValueConstants.LONG_NULL;
                    if (idList == null || idList.length <= 0
                            || idList[0] == NullValueConstants.LONG_NULL) {

                        // CWK2-0053 SI4 追加開始
                        // 管理単位CD
                        int mngunitCd = NullValueConstants.INT_NULL;
                        // 初期情報取得パラメータに警報IDが設定されている場合
                        SupportInfoSearchBO param = req.getSearchBO();
                        long keihoId = param.getKeihoId();
                        if (keihoId != NullValueConstants.LONG_NULL) {
                            // 警報情報取得
                            SelectClause selClause = new SelectClause();
                            WhereClause where = new WhereClause();
                            HintClause hintClauseSel = new HintClause();
                            hintClauseSel.setComment(HINT);
                            selClause.column("A_KEIHOUSBT_CD");
                            where.longColumn("A_KEIHO_ID").equal(keihoId);
                            Iterator itl =
                                SimpleSQLExecuter.select(conn, "E_KEIHOR", selClause, where, hintClauseSel).iterator();
                            // 警報種別CD
                            int  keihousbtCd = NullValueConstants.INT_NULL;
                            while (itl.hasNext()) {
                                Map record = (Map)itl.next();
                                // 警報種別CD設定
                                keihousbtCd = SimpleSQLExecuterUtil.getIntNull(record.get("A_KEIHOUSBT_CD"));
                            }
                            // 警報種別CDが「停電」の場合、対応種別に３を設定
                            if (keihousbtCd == KeihouSbtCdConstants.POWER_FAILURE) {
                                // 停電の場合は管理単位CDに3を設定
                                mngunitCd = 3;
                            } else {
                                // 停電以外の場合は簡易単位CDに4を設定
                                mngunitCd = 4;
                            }
                        //v2_2-23変更開始
                        //}
                        } else {
                        //警報IDが設定されていない場合
                            // エラー電文
                            res.setDialogMessageId(KEIHO_ID_NULL);
                            res.setDialogMessage(MessageHandlerUtil.getMessage(KEIHO_ID_NULL));
                            res.setProcessResult(ProcessResultConstants.ERROR);
                            // 終了
                            return;
                        }
                        //v2_2-23変更終了
                        // 管理単位CDを設定する
                        req.setMngunitCd(mngunitCd);

                        // CWK2-0053 SI4 追加終了
                        SComSupportInfoIdGetDAO dao = new SComSupportInfoIdGetDAO();
                        taiouId = dao.getTaiouId(conn, req);
                        if (taiouId == NullValueConstants.LONG_NULL) {
                            // エラー電文
                            res.setDialogMessageId(SEARCH_RESULT_ZERO);
                            res.setDialogMessage(MessageHandlerUtil.getMessage(SEARCH_RESULT_ZERO));
                            res.setProcessResult(ProcessResultConstants.ERROR);
                            // 終了
                            return;
                        }
                    } else {
                        taiouId = idList[0];
                    }
                    req.setTaiouIdList(new long[]{taiouId});
                }

                // 対応一覧系の検索要求
                // 検索条件BOです。
                context.put(ICsMessage.REQUEST_MESSAGE_KEY, req);
                // CWK2-0180 PT2 追加開始
                // DBタイムアウト値
                context.put(QUERY_TIMEOUT_KEY, new Integer(queryTimeOut));
                // CWK2-0180 PT2 追加終了
                SupportInfoSearchBC searchBC = new SupportInfoSearchBC(context);
                try {
                    searchBC.action();
                } catch (EscapeBusinessComponentException e) {
                    // レスポンスBOです。
                    SupportInfoResBO resultBO = (SupportInfoResBO)
                        context.get(ICsMessage.RESPONSE_MESSAGE_KEY);

                    res.setDialogMessageId(resultBO.getDialogMessageId());
                    res.setDialogMessage(resultBO.getDialogMessage());
                    res.setProcessResult(resultBO.getProcessResult());
                    throw e;
                }

                // レスポンスBOです。
                SupportInfoResBO resultBO = (SupportInfoResBO)
                    context.get(ICsMessage.RESPONSE_MESSAGE_KEY);
                // CWK2-0105 SP, CWK2-0107 SP, CWK2-0108 SP 追加開始
                res.setInfoListCount(resultBO.getInfoListCount());
                res.setLimitCount(resultBO.getLimitCount());
                res.setSitenCd(resultBO.getSitenCd());
                res.setEigyoCd(resultBO.getEigyoCd());
                res.setScCd(resultBO.getScCd());
                // CWK2-0105 SP, CWK2-0107 SP, CWK2-0108 SP 追加終了
                res.setBasicResultList(resultBO.getBasicResultList());

                if (req.getSearchMode() == SupportInfoReqBO.SEARCH_MODE_DETAIL) {

                    if (resultBO.getBasicResultList() == null || resultBO.getBasicResultList().isEmpty()) {
                        // エラー電文
                        res.setDialogMessageId(SEARCH_RESULT_DELETED);
                        res.setDialogMessage(MessageHandlerUtil.getMessage(SEARCH_RESULT_DELETED));
                        res.setProcessResult(ProcessResultConstants.ERROR);
                        // 終了
                        return;
                    }
                }
            }

            // 対応状態情報
            if ("1".equals(taiouJyoutaiFlag)) {
                // 対応状態
                comboData.setTaiouJyoutaiList(getMasterInfoByKey(conn, SupportInfoListComboBO.TAIOU_JYOUTAI,
                        SupportInfoListComboBO.TAIOU_JYOUTAI_NM, "E_TAIO_JTI"));
            }

            // SC引継ぎ情報
            if ("1".equals(scHikituguFlag)) {
                setScHikitugi(conn, comboData);
            }

            //v2_2-32 追加開始
            if ("1".equals(opcHyojiFlag)) {
                setOpcHyoji(conn, comboData);
            }
            //v2_2-32 追加終了

            // 停電原因情報
            if ("1".equals(teidengenyinFlag)) {
                // 停電原因
                comboData.setTeidenResultList(getMasterInfoByKey(conn, SupportInfoListComboBO.TIDEN_GEIN_CD,
                        SupportInfoListComboBO.TIDEN_GEIN, "E_TIDEN_GAIN"));
            }

            // コンボリストをセット
            res.setComboData(comboData);

            // 対応履歴のデータを検索する場合
            ISelectDataAccessObject dao;
            if ("1".equals(rirekeInfoFlag)) {
                // CWK2-0164 SP,CWK2-0165 SP 修正開始
//                Map wkMap = new HashMap();
//                dao = new SupportHistoryListDAO();
//                List historyList = (List) dao.select(conn, req);
//                if (historyList != null) {
//                    long taiouId = NullValueConstants.LONG_NULL;
//                    List list = null;
//                    for (int i = 0; i < historyList.size(); i++) {
//                        SupportHistoryOutputBO historyBO = (SupportHistoryOutputBO) historyList.get(i);
//                        if (historyBO.getTaiouId() != taiouId) {
//                            if (list != null) {
//                                wkMap.put(new Long(taiouId), list);
//                            }
//
//                            taiouId = historyBO.getTaiouId();
//                            list = new ArrayList();
//                        }
//                        list.add(historyBO);
//                    }
//                    if (list != null) {
//                        wkMap.put(new Long(taiouId), list);
//                    }
//                    res.setTaiouRirekiMap(wkMap);
//                }
                // 検索条件BOです。
                context.put(ICsMessage.REQUEST_MESSAGE_KEY, req);
                // CWK2-0180 PT2 追加開始
                // DBタイムアウト値
                context.put(QUERY_TIMEOUT_KEY, new Integer(queryTimeOut));
                // CWK2-0180 PT2 追加終了
                SupportHistorySearchBC searchBC = new SupportHistorySearchBC(context);
                try {
                    searchBC.action();

                } catch (EscapeBusinessComponentException e) {

                    // レスポンスBOです。
                    SupportInfoResBO resultBO = (SupportInfoResBO) context.get(ICsMessage.RESPONSE_MESSAGE_KEY);
                    res.setDialogMessageId(resultBO.getDialogMessageId());
                    res.setDialogMessage(resultBO.getDialogMessage());
                    res.setProcessResult(resultBO.getProcessResult());
                    throw e;
                }

                // レスポンスBOです。
                SupportInfoResBO resultBO = (SupportInfoResBO) context.get(ICsMessage.RESPONSE_MESSAGE_KEY);
                res.setInfoListCount(resultBO.getInfoListCount());
                res.setLimitCount(resultBO.getLimitCount());
                res.setTaiouRirekiMap(resultBO.getTaiouRirekiMap());
                // CWK2-0164 SP,CWK2-0165 SP 修正終了
            }

            // メーカ公開検索
            if ("1".equals(makerInfoFlag)) {
                dao = new SComSupportMakerOpenListDAO();
                List makerList = (List) dao.select(conn, req);
                Map wkMap = new HashMap();
                if (makerList != null) {
                    long taiouId = NullValueConstants.LONG_NULL;
                    List list = null;
                    for (int i = 0; i < makerList.size(); i++) {
                        SupportMakerOpenBO makerOpenBo = (SupportMakerOpenBO) makerList.get(i);
                        if (makerOpenBo.getTaiouId() != taiouId) {
                            if (list != null) {
                                wkMap.put(new Long(taiouId), list);
                            }
                            taiouId = makerOpenBo.getTaiouId();
                            list = new ArrayList();
                        }
                        list.add(makerOpenBo);
                    }
                    if (list != null) {
                        wkMap.put(new Long(taiouId), list);
                    }
                    res.setMakerKoukaiMap(wkMap);
                }
            }

            // FDC検索
            if ("1".equals(fdcInfoFlag)) {
                dao = new SComSupportFdcCardListDAO();
                List fdcList = (List) dao.select(conn, req);
                Map wkMap = new HashMap();
                if (fdcList != null) {
                    long taiouId = NullValueConstants.LONG_NULL;
                    List list = null;
                    for (int i = 0; i < fdcList.size(); i++) {
                        SupportFdcCardBO fdcCardBo = (SupportFdcCardBO) fdcList.get(i);
                        if (fdcCardBo.getTaiouId() != taiouId) {
                            if (list != null) {
                                wkMap.put(new Long(taiouId), list);
                            }
                            taiouId = fdcCardBo.getTaiouId();
                            list = new ArrayList();
                        }
                        list.add(fdcCardBo);
                    }
                    if (list != null) {
                        wkMap.put(new Long(taiouId), list);
                    }
                    res.setKosyoMap(wkMap);
                }
            }

            // 計測値情報検索
            if ("1".equals(keisokuInfoFlag)) {
                dao = new SComSupportMeasureListDAO();
                List keisokuList = (List) dao.select(conn, req);
                Map wkMap = new HashMap();
                if (keisokuList != null) {
                    long taiouRid = NullValueConstants.LONG_NULL;
                    List list = null;
                    for (int i = 0; i < keisokuList.size(); i++) {
                        SupportMeasureBO measureBO = (SupportMeasureBO) keisokuList.get(i);
                        if (measureBO.getTaiouRid() != taiouRid) {
                            if (list != null) {
                                wkMap.put(new Long(taiouRid), list);
                            }
                            taiouRid = measureBO.getTaiouRid();
                            list = new ArrayList();
                        }
                        list.add(measureBO);
                    }
                    if (list != null) {
                        wkMap.put(new Long(taiouRid), list);
                    }
                    res.setKeisokuMap(wkMap);
                }
            }

            // 運転状態情報の検索
            if ("1".equals(untenInfoFlag)) {
                setRunStatusInfo(res, req, conn);
            }

            // 結果正常
            res.setProcessResult(ProcessResultConstants.NORMAL);

        } catch (EscapeBusinessComponentException e) {
            throw e;
        } catch (BusinessComponentException e) {
            throw e;
        } catch (Exception e) {
            throw new BusinessComponentException(e.getMessage(), e);
        } finally {
            context.put(ICsMessage.REQUEST_MESSAGE_KEY, req);
            context.put(ICsMessage.RESPONSE_MESSAGE_KEY, res);
        }
    }

    /**
     * <p>[概 要] マスタ情報取得メソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn コネクションオブジェクト
     * @param selectCd セレクトコード情報
     * @param selectNm セレクト名称情報
     * @param selectTble セレクトテーブル情報
     * @return 検索結果
     * @throws SQLException DB操作失敗時
     */
    private List getMasterInfoByKey(DBConnection conn, String selectCd,
            String selectNm, String selectTble) throws SQLException {

        String sql = "SELECT "  + HINT_SEL
        +  selectCd + ", "
        +  selectNm
        + " FROM " +  selectTble + " ";

        if ("E_TIDEN_GAIN".equals(selectTble)) {
            // 停電原因が「0：（初期値）」のものは検索対象に含めない
            sql = sql + " WHERE A_TIDEN_GEIN_CD <> 0 ";
        }

        sql = sql + " ORDER BY " +  selectCd;

        SComDBAccessDAO dao = new SComDBAccessDAO();
        SComDBAccessBO bo = new SComDBAccessBO();
        bo.setSql(sql);

        // 検索処理実行
        dao.select(conn, bo);
        return bo.getResultList();
    }

    /**
     * <p>[概 要] SC引継ぎ情報を返却用メッセージにセットします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn コネクションオブジェクト
     * @param res 返却用メッセージオブジェクト
     * @throws SQLException DB操作失敗時
     */
    private void setScHikitugi(DBConnection conn, SupportInfoListComboBO res) throws SQLException {

        String sql = "SELECT "  + HINT_SEL
        + " A_CODE_PROP As A_SC_HIKITUGI_CD, "
        + " A_CODE_PROP_NM As A_SC_HIKITUGI_NM "
        + " FROM E_MULTIPURP_CODE "
        + " WHERE A_MULTCODE_ID = '003005' "
        + " ORDER BY A_SC_HIKITUGI_CD ";

        SComDBAccessDAO dao = new SComDBAccessDAO();
        SComDBAccessBO bo = new SComDBAccessBO();
        bo.setSql(sql);

        // 検索処理実行
        dao.select(conn, bo);
        res.setScHikitugiList(bo.getResultList());
    }

    /**
     * <p>[概 要] OPC表示情報を返却用メッセージにセットします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v2_2-32追加。</p>
     * @param conn コネクションオブジェクト
     * @param res 返却用メッセージオブジェクト
     * @throws SQLException DB操作失敗時
     */
    private void setOpcHyoji(DBConnection conn, SupportInfoListComboBO res) throws SQLException {

        String sql = "SELECT "  + HINT_SEL
        + " A_CODE_PROP As A_OPC_CD, "
        + " A_CODE_PROP_NM As A_OPC_NM "
        + " FROM E_MULTIPURP_CODE "
        + " WHERE A_MULTCODE_ID = '003023' "
        + " ORDER BY A_OPC_CD ";

        SComDBAccessDAO dao = new SComDBAccessDAO();
        SComDBAccessBO bo = new SComDBAccessBO();
        bo.setSql(sql);

        // 検索処理実行
        dao.select(conn, bo);
        res.setOpcList(bo.getResultList());
    }
    /**
     * <p>[概 要] 初期処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn コネクションオブジェクト
     * @param resBO レスポンス情報ＢＯ
     * @param reqBO リクエスト情報ＢＯ
     * @throws SQLException DB操作失敗時
     */
    private void setRunStatusInfo(SupportInfoResBO resBO, SupportInfoReqBO reqBO,
            DBConnection conn) throws SQLException {
        // 対応基本ＩＤを取得する
        long[] taiouIdList = reqBO.getTaiouIdList();
        if (taiouIdList == null || taiouIdList.length <= 0
                || resBO.getTaiouRirekiMap() == null) {
            return;
        }

        // 運転情報マップ
        Map runStatsuMap = null;
        long taiouId = taiouIdList[0];

        // 対応履歴マップを取得する。
        Map taiouRirekeMap = resBO.getTaiouRirekiMap();
        List rirekiList = (List) taiouRirekeMap.get(new Long(taiouId));

        // 対応履歴情報の装置ＩＤ
        List sotiList = new ArrayList();
        Set sotiSet = new HashSet();
        if (rirekiList != null && rirekiList.size() > 0) {
            for (int i = 0; i < rirekiList.size(); i++) {
                SupportHistoryOutputBO dataBO = (SupportHistoryOutputBO) rirekiList.get(i);
                String sotiId = dataBO.getSotiId();
                int taiouSotiCd = dataBO.getTaiouSotisbtCd();
                if (sotiId != null && sotiId.trim().length() > 0 && !sotiSet.contains(sotiId)
                        && taiouSotiCd == TaiouSotiSbtCdConstants.E_SOTI) {
                    sotiList.add(sotiId);
                    sotiSet.add(sotiId);
                }
            }
        }

        // 対応基本情報の装置ＩＤも追加します。
        List taiouList = resBO.getBasicResultList();
        if (taiouList != null && taiouList.size() > 0) {
            SupportBasicOutputBO basicBO = (SupportBasicOutputBO) taiouList.get(0);
            String sotiId = basicBO.getSotiId();
            int taiouSotiCd = basicBO.getTaiouSotisbtCd();
            if (sotiId != null && sotiId.trim().length() > 0  && !sotiSet.contains(sotiId)
                    && taiouSotiCd == TaiouSotiSbtCdConstants.E_SOTI) {
                sotiList.add(sotiId);
            }
        }

        // 監視装置のリストがあれば
        if (sotiList.size() > 0) {
            String[] sotiIdList = new String[sotiList.size()];
            for (int i = 0; i < sotiList.size(); i++) {
                sotiIdList[i] = (String) sotiList.get(i);
            }
            // 運転情報を取得します
            SComSupportRunStatusInfoDAO runDao = new SComSupportRunStatusInfoDAO();
            List rslt = (List) runDao.select(conn, sotiIdList);
            List step2List = new ArrayList();
            if (rslt != null && rslt.size() > 0) {
                // 運転情報マップ
                runStatsuMap = new HashMap();
                // Step1：親装置である場合、SNMP装置かどうか
                for (int j = 0; j < sotiList.size(); j++) {
                    String sotiId = (String)sotiList.get(j);
                    for (int i = 0; i < rslt.size(); i++) {
                        SupportRunStatusBO runStatusBO = (SupportRunStatusBO) rslt.get(i);
                        int sotiIfCd = runStatusBO.getSotiIfCd();
                        String dbSotiId = runStatusBO.getSotiId();
                        if (dbSotiId != null && dbSotiId.equals(sotiId)) {
                            if (sotiIfCd == SotiIfCdConstants.SNMP) {
                                List runStatusList = new ArrayList();
                                runStatusList.add(runStatusBO);
                                runStatsuMap.put(sotiId, runStatusList);
                            } else {
                                step2List.add(sotiId);
                            }
                            break;
                        }
                    }
                }

                // Step2：子装置かどうか、親装置の運転状態情報があるか
                List step3List = new ArrayList();
                if (step2List.size() > 0) {
                    for (int j = 0; j < step2List.size(); j++) {
                        String sotiId = (String)step2List.get(j);
                        // 運転情報の件数
                        boolean isKoSoti = false;
                        List runStatusList = new ArrayList();
                        for (int i = 0; i < rslt.size(); i++) {
                            SupportRunStatusBO runStatusBO = (SupportRunStatusBO) rslt.get(i);
                            // 子装置ID取得
                            String koSotiId = runStatusBO.getKoSotiId();
                            String shoriNo = runStatusBO.getShoriNo();
                            if (koSotiId != null && koSotiId.equals(sotiId)) {
                                isKoSoti = true;
                                if (shoriNo != null && shoriNo.trim().length() > 0) {
                                    runStatusList.add(runStatusBO);
                                }
                            }
                        }
                        // 子装置ではない場合、 step3へ
                        if (!isKoSoti) {
                            step3List.add(sotiId);
                        } else {
                            // 運転情報の追加
                            runStatsuMap.put(sotiId, runStatusList);
                        }
                    }
                }

                // Step3：単独装置の場合
                if (step3List.size() > 0) {
                    for (int j = 0; j < step3List.size(); j++) {
                        String sotiId = (String)step3List.get(j);
                        // 運転情報の件数
                        List runStatusList = new ArrayList();
                        for (int i = 0; i < rslt.size(); i++) {
                            SupportRunStatusBO runStatusBO = (SupportRunStatusBO) rslt.get(i);
                            // 親装置ID取得
                            String oyaSotiId = runStatusBO.getSotiId();
                            String shoriNo = runStatusBO.getShoriNo();
                            if (oyaSotiId != null && oyaSotiId.equals(sotiId)
                                    && shoriNo != null && shoriNo.trim().length() > 0) {
                                runStatusList.add(runStatusBO);
                            }
                        }
                        // 情報がある場合
                        if (runStatusList.size() > 0) {
                            // 運転情報の追加
                            runStatsuMap.put(sotiId, runStatusList);
                        }
                    }
                }
            }
        }
        resBO.setRunStatusMap(runStatsuMap);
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
//        // CWK2-0180 PT2 追加開始
//        if (e != null && e instanceof EscapeBusinessComponentException) {
//            return;
//        }
//        // CWK2-0180 PT2 追加終了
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
     * <p>[概 要] ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param logLevel ログレベル
     * @param msgId ログ出力メッセージID
     * @param msgValues ログ出力編集パラメータ
     */
    private void writeLog(BusinessComponentContext context, int logLevel, String msgId, Object[] msgValues) {
        AbstractCsMessage req = (AbstractCsMessage) context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        AbstractLogHelper logHelper = null;
        if (logLevel == MessageHandler.FATAL) {
            logHelper = new FatalErrorLogHelper();
        } else if (logLevel == MessageHandler.ERROR) {
            logHelper = new ErrorLogHelper();
        } else if (logLevel == MessageHandler.WARNING) {
            logHelper = new WarningLogHelper();
        } else if (logLevel == MessageHandler.INFO) {
            logHelper = new InformationLogHelper();
        } else {
            return;
        }
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId(req.getUserId());
        logHelper.setMessageId(msgId);
        if (msgValues != null) {
            logHelper.setMessageValues(msgValues);
        }
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param logLevel ログレベル
     * @param msgId ログ出力メッセージID
     */
    private void writeLog(BusinessComponentContext context, int logLevel, String msgId) {
        writeLog(context, logLevel, msgId, null);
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
 * $Log: SupportListBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */