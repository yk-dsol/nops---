package jp.co.ntt_f.ops.operation.bizcomponent.monitoring.confirmalarm.confirmalarmdetail;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.OracleSequenceGenerator;
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.MikakuFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.OracleErrCdConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.message.cs.monitoring.confirmalarm.confirmalarmdetail.ConfirmAlarmBO;
import jp.co.ntt_f.ops.message.cs.monitoring.confirmalarm.confirmalarmdetail.ConfirmAlarmDetailBO;
import jp.co.ntt_f.ops.message.cs.monitoring.confirmalarm.confirmalarmdetail.ConfirmAlarmEntryOrUpdInfoGetBO;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

import java.sql.SQLException;
import java.util.List;

/**
 * <p>[概 要] WJシステムからの警報確認、及び警報履歴に登録・更新コンポーネントです。</p>
 * <p>[詳 細] WJシステムからの警報確認、及び警報履歴に登録・更新を担うクラスです。
 *            各DAOクラスを呼び出し、登録・更新処理を行います。</p>
 * <p>[備 考] 警報確認、及び警報履歴に挿入・更新トランザクションクラスから呼び出されます。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2021/03/01 CWIII-1761 対応。</p>
 * <p>Copyright(c) 2021 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision$</p>
 * @author 陳 ろ
 * @author 2021/03/01 陳 ろ CWIII-1761 修正
 */
public class ConfirmAlarmByWJBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id$";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "WJシステムからの警報確認、警報履歴登録・更新非同期BC処理";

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
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH =
            MessageHandlerUtil.getMessageHandlingHelper(ConfirmAlarmByWJBC.class);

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
    public ConfirmAlarmByWJBC(BusinessComponentContext context) {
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
                MHH.debug("WJシステムからの警報確認、及び警報履歴の登録・更新非同期処理実行:start");
            }

            // WJシステムからの要求
            ConfirmAlarmBO req =
                    (ConfirmAlarmBO) context.get(ICsMessage.REQUEST_MESSAGE_KEY);

            // コネクションの取得
            DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

            // 詳細情報リストの取得
            List keihoList = req.getDetailList();

            // 画面から取得した詳細情報リストの件数分だけ更新処理を行います。
            for (int i = 0; i < keihoList.size(); i++) {
                ConfirmAlarmDetailBO detailBO = (ConfirmAlarmDetailBO) keihoList.get(i);
                req.setTempAlarmID(detailBO.getAlarmID());

                // 確認フラグの取得処理実行
                ConfirmAlarmFlgGetDAO confirmAlarmFlgGetDAO =
                        new ConfirmAlarmFlgGetDAO(req.getUserId());
                List confirmAlarmFlgGetList =
                        (List) confirmAlarmFlgGetDAO.select(conn, req);

                // 警報確認ＩＤ
                long kakuninId = NullValueConstants.LONG_NULL;
                // 確認フラグ
                int kakuninFlg = NullValueConstants.INT_NULL;

                if (confirmAlarmFlgGetList.size() > 0) {
                    // 警報確認ＩＤの取得処理実行結果受け取り
                    kakuninId = ((Long) confirmAlarmFlgGetList.get(0)).longValue();

                    // 確認フラグの取得処理実行結果受け取り
                    kakuninFlg = ((Integer) confirmAlarmFlgGetList.get(1)).intValue();
                }

                // 配信対象区分取得処理実行
                ConfirmAlarmHistoryGetDAO confirmAlarmHistoryGetDAO =
                        new ConfirmAlarmHistoryGetDAO(req.getUserId());
                List confirmAlarmRInfoGetList =
                        (List) confirmAlarmHistoryGetDAO.select(conn, req);

                // 配信対象区分取得処理実行結果受け取り
                int mikakuFlg =
                        Integer.parseInt(confirmAlarmRInfoGetList.get(0).toString());

                // 警報確認への登録･更新情報
                ConfirmAlarmEntryOrUpdInfoGetBO entryOrUpdInfoGetBO =
                        new ConfirmAlarmEntryOrUpdInfoGetBO();

                // WJシステムからの警報確認要求を更新･登録情報に追加します。
                entryOrUpdInfoGetBO.setConfirmAlarmId(kakuninId); // 警報確認ID
                entryOrUpdInfoGetBO.setAlarmId(detailBO.getAlarmID()); // 警報ID
                entryOrUpdInfoGetBO.setAlarmKindName(detailBO.getAlarmKindNM()); // 警報種別名称
                entryOrUpdInfoGetBO.setTermId(req.getTermId()); // 端末管理ID
                entryOrUpdInfoGetBO.setIpAddress(req.getSenderIpAddress()); // IPアドレス
                entryOrUpdInfoGetBO.setUserKbnCd(req.getUserKbnCd()); // ユーザ区分コード
                entryOrUpdInfoGetBO.setCompanyNm(req.getCompanyNm()); // 会社
                entryOrUpdInfoGetBO.setBusyoNm(req.getBusyoNm()); // 部署
                entryOrUpdInfoGetBO.setPersonalUserName(req.getPersonalUserName()); // 個人氏名
                entryOrUpdInfoGetBO.setUserId(req.getUserId()); // レコード更新者
                entryOrUpdInfoGetBO.setRecTimeStamp(req.getSysDate()); // レコード更新日時

                // 警報確認に登録・更新処理フラグ
                bConfirmAlarmInsOrUpdFlag = false;
                for (int j = 0; j < RE_TRY_NUMBER_OF_TIMES; j++) {
                    try {
                        // 警報確認登録・更新処理と警報履歴更新処理を行なう
                        executeDBInsOrUpd(req, conn, entryOrUpdInfoGetBO, kakuninFlg,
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
                MHH.debug("WJシステムからの警報確認、及び警報履歴の登録・更新非同期処理実行:end");
            }
        } catch (ClassCastException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        } catch (SQLException sqlex) {
            writeErrorLog(context, sqlex);
            throw new BusinessComponentException(sqlex.getMessage(), sqlex);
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
     * <p>[概 要] 警報確認登録・更新処理と警報履歴更新処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2021/03/01 CWIII-1761 対応。</p>
     * @param req 要求電文オブジェクト格納オブジェクト
     * @param conn DBコネクション
     * @param entryOrUpdInfoGetBO 警報確認への登録･更新情報
     * @param kakuninFlg 確認フラグ
     * @param mikakuFlg 配信対象区分
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    public void executeDBInsOrUpd(ConfirmAlarmBO req, DBConnection conn,
            ConfirmAlarmEntryOrUpdInfoGetBO entryOrUpdInfoGetBO, int kakuninFlg,
            int mikakuFlg) throws SQLException {
        // 警報確認に登録・更新処理されていないならば、警報確認に登録・更新処理を行なう
        if (!bConfirmAlarmInsOrUpdFlag) {
            // 確認フラグ取得処理でレコードが存在した場合は警報確認に更新処理を行います。
            if (kakuninFlg == 1) {
                // 2021/03/01 CWIII-1761 修正開始
                // // 警報確認更新処理実行
                // ConfirmAlarmUpdDAO confirmAlarmUpdDAO =
                //         new ConfirmAlarmUpdDAO(req.getUserId());
                // confirmAlarmUpdDAO.update(conn, entryOrUpdInfoGetBO, true);
                if (MHH.isDebug()) {
                    MHH.debug("該当警報の警報確認レコードが存在している。警報ID：" + entryOrUpdInfoGetBO.getAlarmId());
                }
                // 2021/03/01 CWIII-1761 修正終了
                // 確認フラグ取得処理でレコードが存在しない場合は警報確認に登録処理を行います。
            } else {
                // 警報確認IDを採番します。
                long confirmAlarmId =
                        OracleSequenceGenerator.nextLongValue(conn, SEQ_NAME);
                entryOrUpdInfoGetBO.setConfirmAlarmId(confirmAlarmId); // 警報確認ID

                // 警報確認登録処理実行
                ConfirmAlarmEntryDAO confirmAlarmEntryDAO =
                        new ConfirmAlarmEntryDAO(req.getUserId());
                confirmAlarmEntryDAO.insert(conn, entryOrUpdInfoGetBO);
            }
        }

        // 警報履歴リソース・ビジーによるリトライ時、
        // 警報確認が複数回の登録・更新を防ぐ
        bConfirmAlarmInsOrUpdFlag = true;

        // 配信対象区分が0(確認していない)の場合
        // 警報履歴に更新処理を行います。
        if (MHH.isDebug()) {
            MHH.debug("警報履歴更新処理 mikakuFlg = " + mikakuFlg);
        }
        if (mikakuFlg == MikakuFlgConstants.NOT_CONFIRMED) {
            if (MHH.isDebug()) {
                MHH.debug("警報履歴更新処理実行");
            }
            ConfirmAlarmHistoryUpdDAO confirmAlarmHistoryUpdDAO =
                    new ConfirmAlarmHistoryUpdDAO(req.getUserId());
            confirmAlarmHistoryUpdDAO.update(conn, req, true);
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
    private void writeErrorLog(BusinessComponentContext context, Exception ex) {
        ErrorLogHelper logHelper = new ErrorLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setMessageId(SYSTEM_ERROR_LOG);
        AbstractCsMessage req =
                (AbstractCsMessage) context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        logHelper.setUserId(req.getUserId());
        logHelper.setException(ex);
        logHelper.writeLog();
    }
}

/*
 * $Log$
 */
