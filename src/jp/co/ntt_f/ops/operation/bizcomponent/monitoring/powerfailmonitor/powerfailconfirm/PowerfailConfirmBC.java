package jp.co.ntt_f.ops.operation.bizcomponent.monitoring.powerfailmonitor.powerfailconfirm;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.InsertClause;
import jp.co.ntt_f.ops.base.util.db.OracleSequenceGenerator;
import jp.co.ntt_f.ops.base.util.db.SelectClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.UpdateClause;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.GekijinFlgConstants;
import jp.co.ntt_f.ops.common.constants.KansiFlagConstants;
import jp.co.ntt_f.ops.common.constants.KeihoKakuninFlgConstants;
import jp.co.ntt_f.ops.common.constants.MikakuFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.UserDivCdConstants;
import jp.co.ntt_f.ops.common.util.db.OpcStateManager;
import jp.co.ntt_f.ops.message.cs.monitoring.powerfailmonitor.powerfailconfirm.PowerfailConfirmBO;
import jp.co.ntt_f.ops.message.cs.monitoring.powerfailmonitor.powerfailconfirm.PowerfailConfirmDetailBO;
import jp.co.ntt_f.ops.message.cs.monitoring.powerfailmonitor.powerfailconfirm.PowerfailConfirmReqMsgBO;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.ntt_f.ops.operation.bizcomponent.monitoring.powerfailmonitor.common.PowerfailMonitorDBUtil;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 停電確認非同期処理ビジネスコンポーネントです。</p>
 * <p>[詳 細] 停電確認非同期処理を実行します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE6, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/01/16 v2_2-18 新規</p>
 * <p>[履 歴] 2012/04/02 II-V1-5-3 変更</p>
 * <p>Copyright(c) 2007,2012 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/01/16 松宮 亜希 初版
 * @author 2012/04/02 京谷 和浩 II-V1-5-3 変更
 */
public final class PowerfailConfirmBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: PowerfailConfirmBC.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名（処理名）：停電確認非同期処理
     */
    private static final String FUNCTION_NAME = "停電確認非同期処理";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
        .getMessageHandlingHelper(PowerfailConfirmBC.class);

    /**
     * ログ用のエラーメッセージＩＤ（激甚状態取得できず）です。
     */
    private static final String NO_OPC_SVRE_FLAG_LOG = "LA01008";

    /**
     * ログ用のエラーメッセージＩＤ（激甚切替・切戻中）です。
     */
    private static final String OPC_SVRE_FLAG_LOG = "LA01009";

    /**
     * DB 障害オラクルエラーコード(リソース・ビジー)時のリトライ回数です。
     */
    private static final int RETRY_NUMBER_OF_TIMES = 10;

    /**
     * DB 障害オラクルエラーコード(リソース・ビジー)時のリトライまでの待機時間(ミリ秒)です。
     */
    private static final int RETRY_WAIT_TIME = 200;

    /**
     * 警報種別名称（停電）です。
     */
    private static final String KEIHOUSBT_NM = "停電";

    /**
     * プログラム名です。
     */
    private static final String PG_NAME = "PowerfailConfirmBC";

    /**
     * ヒント句 (SELECT) です。
     */
    private static final String HINT_SEL = DBUtil.createSelHintComment(PG_NAME);

    /**
     * ヒント句 (UPDATE) です。
     */
    private static final String HINT_UPD = DBUtil.createUpdHintComment(PG_NAME);

    /**
     * ヒント句 (INSERT) です。
     */
    private static final String HINT_INS = DBUtil.createInsHintComment(PG_NAME);

    /**
     * 警報確認IDを採番するための順序疑似列名です。
     */
    private static final String SEQ_NAME = "A_KAKUNIN_ID_SEQ";

    /**
     * 警報確認に登録・更新処理フラグです。
     */
    private boolean keikakuInsOrUpdFlag = false;

    /**
     * 警報履歴更新フラグです。
     */
    private boolean keihorUpdFlg = false;

    /**
     * ビル停電管理更新フラグです。
     */
    private boolean bilTeidenUpdFlg = false;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext 共有オブジェクト格納オブジェクト
     */
    public PowerfailConfirmBC(BusinessComponentContext componentContext) {

        super(componentContext);
    }

    /**
     * <p>[概 要] 停電確認非同期処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 停電確認非同期処理に失敗した場合
     * @throws EscapeBusinessComponentException 停電確認非同期処理に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
    throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + "開始");
        }

        // 停電確認要求電文取得
        PowerfailConfirmReqMsgBO request = (PowerfailConfirmReqMsgBO) context
                        .get(ICsMessage.REQUEST_MESSAGE_KEY);

        try {

            // ＤＢコネクションの取得
            DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

            // 激甚状態の取得
            getGekijinFlg(context, conn, request);

            // 個人氏名が設定されていない場合
            if (request.getPersonalUserName() == null) {
                // ユーザ名称を取得
                request.setPersonalUserName(getUserNm(conn, request));
                // ユーザーＩＤはログインユーザーで対応する
                request.setPersonalUserId(request.getUserId());
            }

            int kansiFlg = NullValueConstants.INT_NULL;

            // ユーザ区分が"12(統制措置端末)"の場合
            if (request.getUserKbnCd() == UserDivCdConstants.REGULATION_TERMINAL_USER) {
                // 個別監視フラグの取得
                kansiFlg = getKansiFlg(conn, request);
            }

            // 停電確認要求電文・停電確認情報数分以下の処理を繰り返す
            List bilList = request.getPowerfailConfirmList();
            int bilListCount = bilList.size();
            for (int i = 0; i < bilListCount; i++) {

                PowerfailConfirmBO powerfailConfirmBo = (PowerfailConfirmBO) bilList.get(i);

                // ビル停電管理更新フラグ
                bilTeidenUpdFlg = false;

                // 停電確認詳細情報数分以下の処理を繰り返す
                List alarmList = powerfailConfirmBo.getPowerfailConfirmDetailList();
                int alarmListCount = alarmList.size();
                for (int j = 0; j < alarmListCount; j++) {

                    PowerfailConfirmDetailBO detailBo = (PowerfailConfirmDetailBO) alarmList.get(j);

                    // 警報確認への登録･更新情報
                    PowerfailConfirmInfoBO infoBO = new PowerfailConfirmInfoBO();

                    // 警報確認コレクションの取得
                    Collection col = getKeikaku(conn, request, detailBo);
                    Iterator it   = col.iterator();

                    long kakuninId = NullValueConstants.LONG_NULL;    // 警報確認ＩＤ
                    int kakuninFlg = NullValueConstants.INT_NULL;     // 確認フラグ

                    if (it.hasNext()) {
                        Map map = (Map)it.next();
                        // 警報確認ＩＤ
                        kakuninId  = ((BigDecimal) map.get("A_KAKUNIN_ID")).longValue();
                        // 確認フラグ
                        kakuninFlg = ((BigDecimal) map.get("A_KAKUNIN_FLG")).intValue();
                    }

                    // 配信対象区分の取得
                    int mikakuFlg = getMikakuFlg(conn, detailBo);

                    //画面から受け取った情報を登録･更新情報に追加
                    infoBO.setKakuninId(kakuninId);                         // 警報確認ＩＤ
                    infoBO.setKeihoId(detailBo.getAlarmID());               // 警報ＩＤ
                    infoBO.setKakuninMdt(request.getSysdate());             // 警報確認日時
                    infoBO.setKakuCompNm(request.getCompanyNm());           // 確認者所属会社名称
                    infoBO.setKakuBumnNm(request.getBusyoNm());             // 確認者所属部署名称
                    infoBO.setKakuninNm(request.getPersonalUserName());     // 警報確認者名
                    infoBO.setTermId(request.getTermId());                  // 端末管理ＩＤ
                    infoBO.setUserKbnCd(request.getUserKbnCd());            // ユーザ区分ＣＤ
                    infoBO.setIpAddress(request.getSenderIpAddress());      // ＩＰアドレス
                    infoBO.setRecUpdateId(request.getPersonalUserId());     // レコード更新者

                    // 警報確認に登録・更新処理フラグ
                    keikakuInsOrUpdFlag = false;
                    // 警報履歴更新フラグ
                    keihorUpdFlg = false;

                    for (int k = 0; k < RETRY_NUMBER_OF_TIMES; k++) {

                        try {

                            // 警報確認の登録・更新処理がされていない場合
                            if (!keikakuInsOrUpdFlag) {
                                // 警報確認の登録・更新処理
                                executeKeikakuInsOrUpd(conn, infoBO, kakuninFlg);
                            }

                            // 警報履歴・ビル停電管理更新処理
                            updateDB(conn, request, detailBo, powerfailConfirmBo, kansiFlg, mikakuFlg);
                            // 処理成功の場合は次処理へ
                            break;

                        } catch (SQLException e) {
                            if (!PowerfailMonitorDBUtil.isCauseDbLock(e)) {
                                // リソース・ビジー以外は例外スローを行なう
                                throw e;
                            }
                            // リトライ回数の最後までリソース・ビジーの場合はその例外をスローする
                            if (k == (RETRY_NUMBER_OF_TIMES - 1)) {
                                throw e;
                            }
                            try {
                                // リソース・ビジーの場合に指定ミリ秒待機させる
                                Thread.sleep(RETRY_WAIT_TIME);
                            } catch (InterruptedException ie) {
                                // falls through
                            }
                        }
                    }
                }
            }

        } catch (SQLException e) {
            // データベース異常
            throw new BusinessComponentException(e.getMessage(), e);
        }

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + "終了");
        }
    }

    /**
     * <p>[概 要] 激甚状態を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param conn ＤＢコネクション
     * @param request 停電確認要求電文
     * @throws BusinessComponentException 激甚状態が取得できなかった場合
     * @throws EscapeBusinessComponentException 激甚状態が想定外の場合
     * @throws SQLException ＳＱＬ実行に失敗した場合
     */
    private void getGekijinFlg(
            BusinessComponentContext context,
            DBConnection conn,
            PowerfailConfirmReqMsgBO request)
    throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        // 激甚状態を取得
        int gekijinFlg = OpcStateManager.getGekijinFlg(conn, request.getOpcSbtCd());

        // 激甚状態が取得できなかった場合
        if (gekijinFlg == NullValueConstants.INT_NULL) {
            // ログ出力
            ErrorLogHelper logHelper = new ErrorLogHelper();
            logHelper.setExecutorName(FUNCTION_NAME);
            logHelper.setUserId(request.getUserId());
            logHelper.setMessageId(NO_OPC_SVRE_FLAG_LOG);
            logHelper.writeLog();

            // コンポーネント実行例外処理で終了
            throw new BusinessComponentException(MessageHandlerUtil.getMessage(NO_OPC_SVRE_FLAG_LOG));
        }

        // 激甚状態が想定外（「通常運用中」「激甚運用中」以外）の場合
        if ((gekijinFlg != GekijinFlgConstants.USUALLY_OPERATION)
                && (gekijinFlg != GekijinFlgConstants.SEVERE_OPERATION)) {
            if (MHH.isDebug()) {
                MHH.debug("激甚状態 = " + gekijinFlg);
            }
            // ログ出力
            InformationLogHelper logHelper = new InformationLogHelper();
            logHelper.setExecutorName(FUNCTION_NAME);
            logHelper.setUserId(request.getUserId());
            logHelper.setMessageId(OPC_SVRE_FLAG_LOG);
            logHelper.writeLog();
            // コンポーネント実行例外処理で終了
            throw new EscapeBusinessComponentException();
        }
    }

    /**
     * <p>[概 要] ユーザ名を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn ＤＢコネクション
     * @param request 停電確認要求電文
     * @return ユーザ名称
     * @throws SQLException ＳＱＬ実行に失敗した場合
     */
    private String getUserNm(DBConnection conn,
            PowerfailConfirmReqMsgBO request)
    throws SQLException {

        String userNm = null;

        SelectClause select = new SelectClause();
        WhereClause where = new WhereClause();
        HintClause hint = new HintClause();
        hint.setComment(HINT_SEL);
        hint.setAccessPath("INDEX(E_USER E_USER_N1)");

        select.column("A_USER_NM");

        // ユーザＩＤ
        where.stringColumn("A_USER_ID").equal(request.getUserId());
        // 端末管理ＩＤ
        where.stringColumn("A_TERM_ID").equal(request.getTermId());
        // ユーザＥｎ
        Iterator it = SimpleSQLExecuter.select(conn, "E_USER", select, where, hint).iterator();

        if (it.hasNext()) {
            userNm = (String) ((Map)it.next()).get("A_USER_NM");
        }

        if (MHH.isDebug()) {
            MHH.debug("ユーザ名称：" + userNm);
        }

        return userNm;
    }

    /**
     * <p>[概 要] 個別監視フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn ＤＢコネクション
     * @param request 停電確認要求電文
     * @return 個別監視フラグ
     * @throws SQLException ＳＱＬ実行に失敗した場合
     */
    private int getKansiFlg(DBConnection conn,
            PowerfailConfirmReqMsgBO request)
    throws SQLException {

        int kansiFlg = NullValueConstants.INT_NULL;

        SelectClause select = new SelectClause();
        WhereClause where = new WhereClause();
        HintClause hint = new HintClause();
        hint.setComment(HINT_SEL);
        hint.setAccessPath("INDEX(E_TERM E_TERM_U1)");

        select.column("A_KANSI_FLG");

        // 端末管理ＩＤ
        where.stringColumn("A_TERM_ID").equal(request.getTermId());
        // ユーザ区分ＣＤ
        where.intColumn("A_USERKBN_CD").equal(request.getUserKbnCd());
        // 端末管理Ｅｎ
        Iterator it = SimpleSQLExecuter.select(conn, "E_TERM", select, where, hint).iterator();

        if (it.hasNext()) {
            kansiFlg = ((BigDecimal) ((Map)it.next()).get("A_KANSI_FLG")).intValue();
        }

        if (MHH.isDebug()) {
            MHH.debug("個別監視フラグ：" + kansiFlg);
        }

        return kansiFlg;
    }

    /**
     * <p>[概 要] 警報確認コレクションを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn ＤＢコネクション
     * @param request 停電確認要求電文
     * @param detailBo 停電確認詳細情報
     * @return 警報確認コレクション
     * @throws SQLException ＳＱＬ実行に失敗した場合
     */
    private Collection getKeikaku(DBConnection conn,
            PowerfailConfirmReqMsgBO request,
            PowerfailConfirmDetailBO detailBo)
    throws SQLException {

        SelectClause select = new SelectClause();
        WhereClause where = new WhereClause();
        HintClause hint = new HintClause();
        hint.setComment(HINT_SEL);
        hint.setAccessPath("INDEX(E_KIKAKU E_KIKAKU_N1)");

        select.column("A_KAKUNIN_ID");
        select.column("A_KAKUNIN_FLG");

        // 警報ＩＤ
        where.longColumn("A_KEIHO_ID").equal(detailBo.getAlarmID());
        // 端末管理ＩＤ
        where.stringColumn("A_TERM_ID").equal(request.getTermId());
        // ユーザ区分ＣＤ
        where.intColumn("A_USERKBN_CD").equal(request.getUserKbnCd());

        // 警報確認Ｅｎ
        return SimpleSQLExecuter.select(conn, "E_KIKAKU", select, where, hint);
    }

    /**
     * <p>[概 要] 配信対象区分を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn ＤＢコネクション
     * @param detailBo 停電確認詳細情報
     * @return 配信対象区分
     * @throws SQLException ＳＱＬ実行に失敗した場合
     */
    private int getMikakuFlg(DBConnection conn,
            PowerfailConfirmDetailBO detailBo)
    throws SQLException {

        int mikakuFlg = NullValueConstants.INT_NULL;

        SelectClause select = new SelectClause();
        WhereClause where = new WhereClause();
        HintClause hint = new HintClause();
        hint.setComment(HINT_SEL);
        hint.setAccessPath("INDEX(E_KEIHOR E_KEIHOR_P)");

        select.column("A_MIKAKU_FLG");

        // 警報ＩＤ
        where.longColumn("A_KEIHO_ID").equal(detailBo.getAlarmID());
        // 警報履歴Ｅｎ
        Iterator it = SimpleSQLExecuter.select(conn, "E_KEIHOR", select, where, hint).iterator();

        if (it.hasNext()) {
            mikakuFlg = ((BigDecimal) ((Map)it.next()).get("A_MIKAKU_FLG")).intValue();
        }

        if (MHH.isDebug()) {
            MHH.debug("配信対象区分：" + mikakuFlg);
        }

        return mikakuFlg;
    }

    /**
     * <p>[概 要] 警報確認登録・更新処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn ＤＢコネクション
     * @param infoBO 警報確認への登録･更新情報
     * @param kakuninFlg 確認フラグ
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void executeKeikakuInsOrUpd(DBConnection conn,
            PowerfailConfirmInfoBO infoBO,
            int kakuninFlg)
    throws SQLException {

        // 確認フラグが取得できた場合
        if (kakuninFlg != NullValueConstants.INT_NULL) {
            // 警報確認の更新
            updateKeikaku(conn, infoBO);
        // 確認フラグが取得できなかった場合
        } else {
            // 警報確認の登録
            insertKeikaku(conn, infoBO);
        }
        // 警報確認に登録・更新処理フラグ
        keikakuInsOrUpdFlag = true;
    }

    /**
     * <p>[概 要] 警報履歴・ビル停電管理の更新処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn ＤＢコネクション
     * @param request 停電確認要求電文
     * @param detailBo 停電確認詳細情報
     * @param powerfailConfirmBo 停電確認情報
     * @param kansiFlg 個別監視フラグ
     * @param mikakuFlg 配信対象区分
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void updateDB(DBConnection conn,
            PowerfailConfirmReqMsgBO request,
            PowerfailConfirmDetailBO detailBo,
            PowerfailConfirmBO powerfailConfirmBo,
            int kansiFlg,
            int mikakuFlg)
    throws SQLException {

        // (ユーザ区分が"11(監視端末ユーザ)"または
        //  ユーザ区分が"12(統制措置端末ユーザ)"でかつ個別監視フラグが"1(個別)")
        // かつ配信対象区分が"0(未確認)"の場合
        if ((request.getUserKbnCd() == UserDivCdConstants.MONITORING_TERMINAL_USER)
            || ((request.getUserKbnCd() == UserDivCdConstants.REGULATION_TERMINAL_USER)
                && (kansiFlg == KansiFlagConstants.INDIVIDUAL))
            && (mikakuFlg == MikakuFlgConstants.NOT_CONFIRMED)) {

            // 警報履歴の更新がされていない場合
            if (!keihorUpdFlg) {
                // 警報履歴の更新
                updateKeihor(conn, request, detailBo);
                // 警報履歴更新フラグ
                keihorUpdFlg = true;
            }

            // ビル停電管理の更新がされていない場合
            if (!bilTeidenUpdFlg) {
                // ビル停電管理確認情報の排他取得
                BilTeidenMngConfirmBO confirmBO = getBilTeidenMngNowait(conn, request.getUserId(), powerfailConfirmBo);

                // II-V1-5-3 追加開始
                if (confirmBO == null) {
                    // ビル停電管理確認情報がない場合は更新せずに終了します。
                    return;
                }
                // II-V1-5-3 追加終了

                // ビル停電管理の更新
                updateBilTeidenMng(conn, request, powerfailConfirmBo, confirmBO);
                // ビル停電管理更新フラグ
                bilTeidenUpdFlg = true;
            }
        }
    }

    /**
     * <p>[概 要] 警報確認を更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn ＤＢコネクション
     * @param infoBO 警報確認への登録･更新情報
     * @throws SQLException ＳＱＬ実行に失敗した場合
     */
    private void updateKeikaku(DBConnection conn,
            PowerfailConfirmInfoBO infoBO)
    throws SQLException {

        UpdateClause update = new UpdateClause();
        WhereClause where = new WhereClause();
        HintClause hint = new HintClause();
        hint.setComment(HINT_UPD);
        hint.setAccessPath("INDEX(E_KIKAKU E_KIKAKU_P)");

        // 警報確認日時
        update.timestampColumn("A_KAKUNIN_MDT").setValue(infoBO.getKakuninMdt());
        // 確認者所属会社名称
        update.stringColumn("A_KAKU_COMP_NM").setValue(infoBO.getKakuCompNm());
        // 確認者所属部署名称
        update.stringColumn("A_KAKU_BUMN_NM").setValue(infoBO.getKakuBumnNm());
        // 警報確認者名
        update.stringColumn("A_KAKUNIN_NM").setValue(infoBO.getKakuninNm());
        // 警報種別名称
        update.stringColumn("A_KEIHOUSBT_NM").setValue(KEIHOUSBT_NM);
        // 端末ＩＤ
        update.stringColumn("A_TERM_ID").setValue(infoBO.getTermId());
        // ユーザ区分
        update.intColumn("A_USERKBN_CD").setValue(infoBO.getUserKbnCd());
        // ＩＰアドレス
        update.stringColumn("A_IP_ADDRESS").setValue(infoBO.getIpAddress());
        // レコード更新日時
        update.timestampColumn("A_REC_TIMESTAMP").setSysdate();
        // レコード更新者
        update.stringColumn("A_REC_UPDATE_ID").setValue(infoBO.getRecUpdateId());

        // 警報確認ＩＤ
        where.longColumn("A_KAKUNIN_ID").equal(infoBO.getKakuninId());
        // 警報確認Ｅｎ
        SimpleSQLExecuter.update(conn, "E_KIKAKU", update, where, hint, false);
    }

    /**
     * <p>[概 要] 警報確認を登録します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn ＤＢコネクション
     * @param infoBO 警報確認への登録･更新情報
     * @throws SQLException ＳＱＬ実行に失敗した場合
     */
    private void insertKeikaku(DBConnection conn,
            PowerfailConfirmInfoBO infoBO)
    throws SQLException {

        // 警報確認ＩＤの採番
        long kakuninId = OracleSequenceGenerator.nextLongValue(conn, SEQ_NAME);

        InsertClause insert = new InsertClause();
        HintClause hint = new HintClause();
        hint.setComment(HINT_INS);

        // 警報確認ＩＤ
        insert.longColumn("A_KAKUNIN_ID").setValue(kakuninId);
        // 警報ＩＤ
        insert.longColumn("A_KEIHO_ID").setValue(infoBO.getKeihoId());
        // 確認フラグ
        insert.intColumn("A_KAKUNIN_FLG").setValue(KeihoKakuninFlgConstants.FLAG_ON);
        // 警報確認日時
        insert.timestampColumn("A_KAKUNIN_MDT").setValue(infoBO.getKakuninMdt());
        // 確認者所属会社名称
        insert.stringColumn("A_KAKU_COMP_NM").setValue(infoBO.getKakuCompNm());
        // 確認者所属部署名称
        insert.stringColumn("A_KAKU_BUMN_NM").setValue(infoBO.getKakuBumnNm());
        // 警報確認者名
        insert.stringColumn("A_KAKUNIN_NM").setValue(infoBO.getKakuninNm());
        // 警報種別名称
        insert.stringColumn("A_KEIHOUSBT_NM").setValue(KEIHOUSBT_NM);
        // 端末ＩＤ
        insert.stringColumn("A_TERM_ID").setValue(infoBO.getTermId());
        // ユーザ区分
        insert.intColumn("A_USERKBN_CD").setValue(infoBO.getUserKbnCd());
        // ＩＰアドレス
        insert.stringColumn("A_IP_ADDRESS").setValue(infoBO.getIpAddress());
        // レコード更新日時
        insert.timestampColumn("A_REC_TIMESTAMP").setSysdate();
        // レコード更新者
        insert.stringColumn("A_REC_UPDATE_ID").setValue(infoBO.getRecUpdateId());

        // 警報確認Ｅｎ
        SimpleSQLExecuter.insert(conn, "E_KIKAKU", insert, hint);
    }

    /**
     * <p>[概 要] 警報履歴を更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn ＤＢコネクション
     * @param request 停電確認要求電文
     * @param detailBo 停電確認詳細情報
     * @throws SQLException ＳＱＬ実行に失敗した場合
     */
    private void updateKeihor(DBConnection conn,
            PowerfailConfirmReqMsgBO request,
            PowerfailConfirmDetailBO detailBo)
    throws SQLException {

        UpdateClause update = new UpdateClause();
        WhereClause where = new WhereClause();
        HintClause hint = new HintClause();
        hint.setComment(HINT_UPD);
        hint.setAccessPath("INDEX(E_KEIHOR E_KEIHOR_P)");

        // 配信対象区分
        update.intColumn("A_MIKAKU_FLG").setValue(MikakuFlgConstants.CONFIRMED);
        // レコード更新日時
        update.timestampColumn("A_REC_TIMESTAMP").setSysdate();
        // レコード更新者
        update.stringColumn("A_REC_UPDATE_ID").setValue(request.getUserId());

        // 警報ＩＤ
        where.longColumn("A_KEIHO_ID").equal(detailBo.getAlarmID());
        // 警報履歴Ｅｎ
        SimpleSQLExecuter.update(conn, "E_KEIHOR", update, where, hint, false);
    }

    /**
     * <p>[概 要] ビル停電管理確認情報を排他取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn ＤＢコネクション
     * @param userId ユーザＩＤ
     * @param powerfailConfirmBo 停電確認情報
     * @return ビル停電管理確認情報
     * @throws SQLException ＳＱＬ実行に失敗した場合
     */
    private BilTeidenMngConfirmBO getBilTeidenMngNowait(DBConnection conn,
            String userId,
            PowerfailConfirmBO powerfailConfirmBo)
    throws SQLException {

        List bilTeidenLst = null;

        // ビル停電管理確認情報取得条件格納クラス
        BilTeidenMngConfirmBO confirmBO = new BilTeidenMngConfirmBO();

        confirmBO.setBillId(powerfailConfirmBo.getBillId());    // ビルＩＤ
        confirmBO.setSotiId(powerfailConfirmBo.getSotiId());    // 監視装置ＩＤ

        BilTeidenMngConfirmInfoGetDAO dao = new BilTeidenMngConfirmInfoGetDAO(userId);
        bilTeidenLst = (List) dao.select(conn, confirmBO);

        // II-V1-5-3 変更開始
        // confirmBO = (BilTeidenMngConfirmBO) bilTeidenLst.get(0);
        if (bilTeidenLst.isEmpty()) {
            confirmBO = null;
        } else {
            confirmBO = (BilTeidenMngConfirmBO) bilTeidenLst.get(0);
        }
        // II-V1-5-3 変更終了

        return confirmBO;
    }

    /**
     * <p>[概 要] ビル停電管理を更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn ＤＢコネクション
     * @param request 停電確認要求電文
     * @param powerfailConfirmBo 停電確認情報
     * @param confirmBO ビル停電管理確認情報
     * @throws SQLException ＳＱＬ実行に失敗した場合
     */
    private void updateBilTeidenMng(DBConnection conn,
            PowerfailConfirmReqMsgBO request,
            PowerfailConfirmBO powerfailConfirmBo,
            BilTeidenMngConfirmBO confirmBO)
    throws SQLException {

        long syoTkeihoHatId = confirmBO.getSyoTkeihoHatId();     // 初回発生警報ＩＤ
        long syoTkeihoFukId = confirmBO.getSyoTkeihoFukId();     // 初回復旧警報ＩＤ
        long saiTkeihoHatId = confirmBO.getSaiTkeihoHatId();     // 最新発生警報ＩＤ
        long saiTkeihoFukId = confirmBO.getSaiTkeihoFukId();     // 最新復旧警報ＩＤ

        UpdateClause update = new UpdateClause();
        WhereClause where = new WhereClause();
        HintClause hint = new HintClause();
        hint.setComment(HINT_UPD);
        hint.setAccessPath("INDEX(E_BILTEIDEN_MNG E_BILTEIDEN_MNG_U1)");

        // 取得した初回発生警報ＩＤが停電確認情報の初回発生警報ＩＤと一致した場合
        if ((syoTkeihoHatId != NullValueConstants.LONG_NULL)
             && (syoTkeihoHatId == powerfailConfirmBo.getSyoTkeihoHatId())) {
            // 初回発生確認日時
            update.timestampColumn("A_SYO_TKEIHO_HAT_KAKU_DT").setValue(request.getSysdate());
        }
        // 取得した初回復旧警報ＩＤが停電確認情報の初回復旧警報ＩＤと一致した場合
        if ((syoTkeihoFukId != NullValueConstants.LONG_NULL)
             && (syoTkeihoFukId == powerfailConfirmBo.getSyoTkeihoFukId())) {
            // 初回復旧確認日時
            update.timestampColumn("A_SYO_TKEIHO_FUK_KAKU_DT").setValue(request.getSysdate());
        }
        // 取得した最新発生警報ＩＤが停電確認情報の最新発生警報ＩＤと一致した場合
        if ((saiTkeihoHatId != NullValueConstants.LONG_NULL)
             && (saiTkeihoHatId == powerfailConfirmBo.getSaiTkeihoHatId())) {
            // 最新発生確認日時
            update.timestampColumn("A_SAI_TKEIHO_HAT_KAKU_DT").setValue(request.getSysdate());
        }
        // 取得した最新復旧警報ＩＤが停電確認情報の最新復旧警報ＩＤと一致した場合
        if ((saiTkeihoFukId != NullValueConstants.LONG_NULL)
             && (saiTkeihoFukId == powerfailConfirmBo.getSaiTkeihoFukId())) {
            // 最新復旧確認日時
            update.timestampColumn("A_SAI_TKEIHO_FUK_KAKU_DT").setValue(request.getSysdate());
        }
        // レコード更新日時
        update.timestampColumn("A_REC_TIMESTAMP").setSysdate();
        // レコード更新者
        update.stringColumn("A_REC_UPDATE_ID").setValue(request.getPersonalUserId());

        // ビルＩＤ
        where.stringColumn("A_BILL_ID").equal(powerfailConfirmBo.getBillId());
        // 監視装置ＩＤ
        where.stringColumn("A_SOTI_ID").equal(powerfailConfirmBo.getSotiId());

        // ビル停電管理Ｅｎ
        SimpleSQLExecuter.update(conn, "E_BILTEIDEN_MNG", update, where, hint, false);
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
 * $Log: PowerfailConfirmBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
