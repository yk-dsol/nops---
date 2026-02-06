package jp.co.ntt_f.ops.operation.bizcomponent.monitoring.confirmalarm.confirmalarmdetail;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.OracleSequenceGenerator;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.SelectClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.GekijinFlgConstants;
import jp.co.ntt_f.ops.common.constants.KansiFlagConstants;
import jp.co.ntt_f.ops.common.constants.MikakuFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.OracleErrCdConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.common.constants.UserDivCdConstants;
import jp.co.ntt_f.ops.common.util.db.OpcStateManager;
import jp.co.ntt_f.ops.message.cs.monitoring.confirmalarm.confirmalarmdetail.ConfirmAlarmBO;
import jp.co.ntt_f.ops.message.cs.monitoring.confirmalarm.confirmalarmdetail.ConfirmAlarmDetailBO;
import jp.co.ntt_f.ops.message.cs.monitoring.confirmalarm.confirmalarmdetail.ConfirmAlarmEntryOrUpdInfoGetBO;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 警報確認、及び警報履歴に登録・更新コンポーネントです。</p>
 * <p>[詳 細] 警報確認、及び警報履歴に登録・更新を担うクラスです。
 *            各DAOクラスを呼び出し、登録・更新処理を行います。</p>
 * <p>[備 考] 警報確認、及び警報履歴に挿入・更新トランザクションクラスから呼び出されます。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2005/12/19 CWK2-0337 PT 対応。
 *            2006/08/23 CWK2-0084 FC2 対応。
 *            2007/05/18 CW22-0180 バグ修正。</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 橋本 浩一
 * @author 2006/08/23 鈴木 加奈 CWK2-0084 FC2 メッセージ変更
 * @author 2007/05/18 山田 直樹 CW22-0180 バグ修正。
 */
public class ConfirmAlarmBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ConfirmAlarmBC.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "警報確認、警報履歴登録・更新非同期BC処理";

    /**
     * ログ用のエラーメッセージＩＤ（激甚状態取得できず）です。
     */
    // CWK2-0084 FC2 修正行
    //private static final String NO_OPC_SVRE_FLAG_LOG = "CA01008";
    private static final String NO_OPC_SVRE_FLAG_LOG = "LA01008";

    /**
     * ログ用のエラーメッセージＩＤ（激甚状態）です。
     */
    // CWK2-0084 FC2 修正行
    //private static final String OPC_SVRE_FLAG_LOG = "CA01009";
    private static final String OPC_SVRE_FLAG_LOG = "LA01009";

    /**
     * システムエラーの場合に出力する異常ログのメッセージＩＤです。
     */
    private static final String SYSTEM_ERROR_LOG = "LZ00104";

    /**
     * DB 障害オラクルエラーコード(リソース・ビジー)時のリトライ回数です。
     */
    private static final int RE_TRY_NUMBER_OF_TIMES = 10;

    /**
     * DB 障害オラクルエラーコード(リソース・ビジー)時のリトライまでの待機時間(ミリ秒)です。
     */
    private static final int RE_TRY_WAIT_TIME = 200;

    /**
     * 警報確認に登録・更新処理フラグです。
     */
    boolean bConfirmAlarmInsOrUpdFlag = false;

    /**
     * 個別監視フラグ取得フラグです。
     */
    boolean bKansiFlagGetFlag = false;

    /**
     * 個別監視フラグです。
     */
    int kansiFlag = NullValueConstants.INT_NULL;

    /**
     * ヒント句（検索）です。
     */
    private static final String HINT_SEL = DBUtil.createSelHintComment("ConfirmAlarmBC");

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(ConfirmAlarmBC.class);

    /**
     * 警報確認IDを採番するための順序疑似列名です。
     */
    private static final String SEQ_NAME = "A_KAKUNIN_ID_SEQ";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public ConfirmAlarmBC(BusinessComponentContext context) {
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

        try {
            if (MHH.isDebug()) {
                MHH.debug("警報確認、及び警報履歴の登録・更新非同期処理実行:start");
            }

            // 画面からの要求
            ConfirmAlarmBO req = (ConfirmAlarmBO) context.get(ICsMessage.REQUEST_MESSAGE_KEY);

            // コネクションの取得
            DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

            //  激甚状態取得と判定を行います。
            getGekijinFlg(context,
                    req,
                    conn,
                    req.getOpcSbtCd());

            // 詳細情報リストの取得
            List keihoList = req.getDetailList();

            // 画面から取得した詳細情報リストの件数分だけ更新処理を行います。
            for (int i = 0; i < keihoList.size(); i++) {
                ConfirmAlarmDetailBO detailBO = (ConfirmAlarmDetailBO)keihoList.get(i);
                req.setTempAlarmID(detailBO.getAlarmID());

                // 確認フラグの取得処理実行
                ConfirmAlarmFlgGetDAO confirmAlarmFlgGetDAO = new ConfirmAlarmFlgGetDAO(req.getUserId());
                List confirmAlarmFlgGetList = (List) confirmAlarmFlgGetDAO.select(conn, req);

                // 警報確認ＩＤ
                long kakuninId = NullValueConstants.LONG_NULL;
                // 確認フラグ
                int kakuninFlg = NullValueConstants.INT_NULL;

                if (confirmAlarmFlgGetList.size() > 0) {
                    // 警報確認ＩＤの取得処理実行結果受け取り
                    kakuninId = ((Long)confirmAlarmFlgGetList.get(0)).longValue();

                    // 確認フラグの取得処理実行結果受け取り
                    kakuninFlg = ((Integer)confirmAlarmFlgGetList.get(1)).intValue();
                }

                // 配信対象区分取得処理実行
                ConfirmAlarmHistoryGetDAO confirmAlarmHistoryGetDAO
                    = new ConfirmAlarmHistoryGetDAO(req.getUserId());
                List confirmAlarmRInfoGetList = (List) confirmAlarmHistoryGetDAO.select(conn, req);

                // 配信対象区分取得処理実行結果受け取り
                int mikakuFlg = Integer.parseInt(confirmAlarmRInfoGetList.get(0).toString());

                // 警報確認への登録･更新情報
                ConfirmAlarmEntryOrUpdInfoGetBO entryOrUpdInfoGetBO = new ConfirmAlarmEntryOrUpdInfoGetBO();

                // 個人氏名がセットされていない場合ユーザ名称取得します。
                if (req.getPersonalUserName() == null
                    && i == 0) {

                    // ユーザ名称取得処理実行
                    ConfirmAlarmUserNameGetDAO confirmAlarmUserNameGetDAO
                        = new ConfirmAlarmUserNameGetDAO(req.getUserId());
                    List confirmAlarmUserNameGetList = (List) confirmAlarmUserNameGetDAO.select(conn, req);
                    entryOrUpdInfoGetBO = (ConfirmAlarmEntryOrUpdInfoGetBO) confirmAlarmUserNameGetList.get(0);

                    // ユーザ名称取得処理実行結果受け取り
                    req.setPersonalUserName(entryOrUpdInfoGetBO.getPersonalUserName());

                // 個人氏名がセットされている場合はユーザＩＤに個人ユーザＩＤをセットします。
                } else if (req.getPersonalUserName() != null
                            && i == 0) {
                    req.setUserId(req.getPersonalUserId());
                }

                // IPアドレスの取得
                ConfirmAlarmIpAddressGetDAO confirmAlarmIpAddressGetDAO
                    = new ConfirmAlarmIpAddressGetDAO(req.getUserId());
                List confirmAlarmIpAddressGetList = (List) confirmAlarmIpAddressGetDAO.select(conn, req);
                entryOrUpdInfoGetBO = (ConfirmAlarmEntryOrUpdInfoGetBO) confirmAlarmIpAddressGetList.get(0);

                //画面から受け取った情報を更新･登録情報に追加します。
                entryOrUpdInfoGetBO.setConfirmAlarmId(kakuninId);                      // 警報確認ID
                entryOrUpdInfoGetBO.setAlarmId(detailBO.getAlarmID());                 // 警報ID
                entryOrUpdInfoGetBO.setAlarmKindName(detailBO.getAlarmKindNM());       // 警報種別名称
                entryOrUpdInfoGetBO.setTermId(req.getTermId());                        // 端末管理ID
                entryOrUpdInfoGetBO.setUserKbnCd(req.getUserKbnCd());                  // ユーザ区分コード
                entryOrUpdInfoGetBO.setCompanyNm(req.getCompanyNm());                  // 会社
                entryOrUpdInfoGetBO.setBusyoNm(req.getBusyoNm());                      // 部署
                entryOrUpdInfoGetBO.setPersonalUserName(req.getPersonalUserName());    // 個人氏名
                entryOrUpdInfoGetBO.setUserId(req.getUserId());                        // レコード更新者
                entryOrUpdInfoGetBO.setRecTimeStamp(req.getSysDate());                 // レコード更新日時

                // 警報確認に登録・更新処理フラグ
                bConfirmAlarmInsOrUpdFlag = false;
                // 個別監視フラグ取得フラグ
                bKansiFlagGetFlag = false;
                for (int j = 0; j < RE_TRY_NUMBER_OF_TIMES; j++) {
                    try {
                        // 警報確認登録・更新処理と警報履歴更新処理を行なう
                        executeDBInsOrUpd(
                                req,
                                conn,
                                entryOrUpdInfoGetBO,
                                kakuninFlg,
                                mikakuFlg);
                        // 処理成功の場合は次処理へ
                        break;
                    } catch (SQLException se) {
                        if (!isCauseDbLock(se)) {
                            // リソース・ビジー以外は例外スローを行なう
                            throw se;
                        } else {
                            // リトライ回数の最後までリソース・ビジーの場合はその例外をスローする
                            if (j == (RE_TRY_NUMBER_OF_TIMES - 1)) {
                                throw se;
                            }
                            // リソース・ビジーの場合に指定ミリ秒待機させる
                            Thread.sleep(RE_TRY_WAIT_TIME);
                        }
                    }
                }
            }

            // 処理ステータスを結果電文へ格納
            req.setProcessResult(ProcessResultConstants.NORMAL);

            // 結果電文をコンポーネントコンテキストに格納
            context.put(ICsMessage.RESPONSE_MESSAGE_KEY, req);

            if (MHH.isDebug()) {
                MHH.debug("警報確認、及び警報履歴の登録・更新非同期処理実行:end");
            }
        } catch (ClassCastException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        } catch (SQLException sqlex) {
            writeErrorLog(context, sqlex);
            throw new BusinessComponentException(sqlex.getMessage(), sqlex);
        } catch (EscapeBusinessComponentException esce) {
            throw esce;
        } catch (BusinessComponentException bcex) {
            throw bcex;
        } catch (Exception e) {
            throw new BusinessComponentException(e.getMessage(), e);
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
     * <p>[概 要] 激甚状態を取得して返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param req 要求電文オブジェクト格納オブジェクト
     * @param conn DBコネクション
     * @param opcSbtCd 東西OPC識別CD
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException ＳＱＬ実行に失敗した場合
     */
    public void getGekijinFlg(
            BusinessComponentContext context,
            ConfirmAlarmBO req,
            DBConnection conn,
            int opcSbtCd)
        throws BusinessComponentException, EscapeBusinessComponentException, SQLException {
        // 激甚状態を取得
        int gekijinFlg = OpcStateManager.getGekijinFlg(conn, opcSbtCd);
        if (gekijinFlg == NullValueConstants.INT_NULL) {
            // 激甚状態が取得できなかった
            if (MHH.isDebug()) {
                MHH.debug(MessageHandlerUtil.getMessage(NO_OPC_SVRE_FLAG_LOG));
            }
            // ログ出力
            // CW22-0180変更開始
            //FatalErrorLogHelper fatallogHelper = new FatalErrorLogHelper();
            //fatallogHelper.setExecutorName(FUNCTION_NAME);
            //fatallogHelper.setUserId(req.getUserId());
            //fatallogHelper.setMessageId(NO_OPC_SVRE_FLAG_LOG);
            //fatallogHelper.writeLog();
            
            ErrorLogHelper logHelper = new ErrorLogHelper();
            logHelper.setExecutorName(FUNCTION_NAME);
            logHelper.setUserId(req.getUserId());
            logHelper.setMessageId(NO_OPC_SVRE_FLAG_LOG);
            logHelper.writeLog();
            // CW22-0180変更終了
            
            // コンポーネント実行例外処理で終了
            throw new BusinessComponentException(MessageHandlerUtil.getMessage(NO_OPC_SVRE_FLAG_LOG));
        } else {
            if (!(gekijinFlg == GekijinFlgConstants.USUALLY_OPERATION
                    || gekijinFlg == GekijinFlgConstants.SEVERE_OPERATION)) {
                // 切り替え・引き取り中か、ないしは切り替え・引き渡し中か、ないしは
                // 切り戻し・引き渡し中か、ないしは切り戻し・引き取り中である
                if (MHH.isDebug()) {
                    MHH.debug("激甚状態・切替・切戻 = " + gekijinFlg);
                }
                // ログ出力
                InformationLogHelper logHelper = new InformationLogHelper();
                logHelper.setExecutorName(FUNCTION_NAME);
                logHelper.setUserId(req.getUserId());
                logHelper.setMessageId(OPC_SVRE_FLAG_LOG);
                logHelper.writeLog();
                // 激甚切り替え、ないしは切り戻し
                // 処理ステータスを結果電文へ格納
                req.setProcessResult(ProcessResultConstants.NORMAL);
                // 結果電文をコンポーネントコンテキストに格納
                context.put(ICsMessage.RESPONSE_MESSAGE_KEY, req);
                // コンポーネント実行例外処理で終了
                throw new EscapeBusinessComponentException();
            }
        }
    }

    /**
     * <p>[概 要] 警報確認登録・更新処理と警報履歴更新処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param req 要求電文オブジェクト格納オブジェクト
     * @param conn DBコネクション
     * @param entryOrUpdInfoGetBO 警報確認への登録･更新情報
     * @param kakuninFlg 確認フラグ
     * @param mikakuFlg 配信対象区分
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    public void executeDBInsOrUpd(ConfirmAlarmBO req,
            DBConnection conn,
            ConfirmAlarmEntryOrUpdInfoGetBO entryOrUpdInfoGetBO,
            int kakuninFlg,
            int mikakuFlg) throws SQLException {
        // 警報確認に登録・更新処理されていないならば、警報確認に登録・更新処理を行なう
        if (!bConfirmAlarmInsOrUpdFlag) {
            // 確認フラグ取得処理でレコードが存在した場合は警報確認に更新処理を行います。
            if (kakuninFlg == 1) {
                // 警報確認更新処理実行
                ConfirmAlarmUpdDAO confirmAlarmUpdDAO = new ConfirmAlarmUpdDAO(req.getUserId());
                confirmAlarmUpdDAO.update(conn, entryOrUpdInfoGetBO, true);
            // 確認フラグ取得処理でレコードが存在しない場合は警報確認に登録処理を行います。
            } else {
                // 警報確認IDを採番します。
                long confirmAlarmId = OracleSequenceGenerator.nextLongValue(conn, SEQ_NAME);
                entryOrUpdInfoGetBO.setConfirmAlarmId(confirmAlarmId);    // 警報確認ID

                // 警報確認登録処理実行
                ConfirmAlarmEntryDAO confirmAlarmEntryDAO = new ConfirmAlarmEntryDAO(req.getUserId());
                confirmAlarmEntryDAO.insert(conn, entryOrUpdInfoGetBO);
            }
        }
        // 警報確認に登録・更新処理フラグ
        bConfirmAlarmInsOrUpdFlag = true;

        // ユーザ区分が12(統制措置端末ユーザ)でかつ個別監視フラグが1(個別)でかつ、配信対象区分が0(確認していない)
        // の場合警報履歴に更新処理を行なうので、まず個別監視フラグの取得を行なう
        if (req.getUserKbnCd() == UserDivCdConstants.REGULATION_TERMINAL_USER) {
            if (MHH.isDebug()) {
                MHH.debug("端末管理情報取得処理実行");
            }
            // 端末管理情報取得処理 呼び出し
            if (kansiFlag == NullValueConstants.INT_NULL
                    && !bKansiFlagGetFlag) {
                kansiFlagGet(req, conn);
                bKansiFlagGetFlag = true;
            }
        }

        // ユーザ区分が11(監視端末ユーザ)でかつ、配信対象区分が0(確認していない)の場合
        // ユーザ区分が12(統制措置端末ユーザ)でかつ個別監視フラグが1(個別)でかつ、配信対象区分が0(確認していない)の場合
        // ユーザ区分が15(お客様監視端末ユーザ)でかつ、配信対象区分が0(確認していない)の場合
        // 警報履歴に更新処理を行います。
        if (MHH.isDebug()) {
            MHH.debug("警報履歴更新処理 req.getUserKbnCd() = " + req.getUserKbnCd()
                    + ", kansiFlag = " + kansiFlag
                    + ", mikakuFlg = " + mikakuFlg);
        }
        if ((req.getUserKbnCd() == UserDivCdConstants.MONITORING_TERMINAL_USER
            || (req.getUserKbnCd() == UserDivCdConstants.REGULATION_TERMINAL_USER
                    && kansiFlag == KansiFlagConstants.INDIVIDUAL)
            || req.getUserKbnCd() == UserDivCdConstants.CUSTOMER_MONITORING_TERMINAL_USER)
            && mikakuFlg == MikakuFlgConstants.NOT_CONFIRMED) {
            if (MHH.isDebug()) {
                MHH.debug("警報履歴更新処理実行");
            }
            ConfirmAlarmHistoryUpdDAO confirmAlarmHistoryUpdDAO = new ConfirmAlarmHistoryUpdDAO(req.getUserId());
                    confirmAlarmHistoryUpdDAO.update(conn, req, true);
        }
    }
   /**
     * <p>[概 要] 端末管理情報取得処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param req 警報確認の要求電文
     * @param conn ＤＢコネクション
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void kansiFlagGet(
            ConfirmAlarmBO req,
            DBConnection conn)
    throws SQLException {

        SelectClause select = new SelectClause();
        WhereClause where = new WhereClause();
        HintClause hint = new HintClause();
        hint.setComment(HINT_SEL);

        select.column("A_KANSI_FLG");

        // 端末管理ID
        where.stringColumn("A_TERM_ID").equal(req.getTermId());
        // ユーザ区分CD
        where.intColumn("A_USERKBN_CD").equal(req.getUserKbnCd());
        // 端末管理En
        Iterator it = SimpleSQLExecuter.select(conn, "E_TERM", select, where, hint).iterator();

        if (it.hasNext()) {
            HashMap map = (HashMap) it.next();
            kansiFlag = ((BigDecimal) map.get("A_KANSI_FLG")).intValue();
        }
    }

    /**
     * <p>[概 要] 例外の原因がデータベース障害(リソース・ビジー)ならTrueを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param se 調査するSQL例外
     * @return 例外の原因がデータベース障害(リソース・ビジー)かどうか
     */
    private boolean isCauseDbLock(SQLException se) {
        if (isDbLockSQLException(se)) {
            return true;
        }
        se = se.getNextException();
        while (se != null) {
            if (isDbLockSQLException(se)) {
                return true;
            }
            se = se.getNextException();
        }
        return false;

    }

    /**
     * <p>[概 要] SQLException がデータベース障害(リソース・ビジー)ならTrueを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e 調査する SQLException
     * @return SQLException がデータベース障害(リソース・ビジー)かどうか
     */
    private boolean isDbLockSQLException(SQLException e) {

        if (e.getErrorCode() == OracleErrCdConstants.ORA_00054) {
            return true;
        }
        return false;

    }

    /**
     * <p>[概 要] 異常ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     * @param ex 異常ログの出力原因となった例外
     */
    private void writeErrorLog(BusinessComponentContext context,
            Exception ex) {
        ErrorLogHelper logHelper = new ErrorLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setMessageId(SYSTEM_ERROR_LOG);
        AbstractCsMessage req = (AbstractCsMessage) context
                        .get(ICsMessage.REQUEST_MESSAGE_KEY);
        logHelper.setUserId(req.getUserId());
        logHelper.setException(ex);
        logHelper.writeLog();
    }

}

/*
 * $Log: ConfirmAlarmBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */