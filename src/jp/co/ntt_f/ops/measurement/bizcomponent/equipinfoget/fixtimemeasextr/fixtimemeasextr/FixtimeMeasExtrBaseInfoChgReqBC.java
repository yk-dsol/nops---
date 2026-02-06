package jp.co.ntt_f.ops.measurement.bizcomponent.equipinfoget.fixtimemeasextr.fixtimemeasextr;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.message.rmi.IRmiMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.OrderByClause;
import jp.co.ntt_f.ops.base.util.db.SelectClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.UpdateClause;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
// III-V1-5-1 削除行 
//import jp.co.ntt_f.ops.common.constants.GekijinFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.StatusFlgConstants;
import jp.co.ntt_f.ops.common.constants.YoukyuSbtConstants;
import jp.co.ntt_f.ops.common.util.db.MultipurpCodeManager;
// III-V1-5-1 削除行
//import jp.co.ntt_f.ops.common.util.db.OpcStateManager;
// III-V1-5-1 追加行
import jp.co.ntt_f.ops.common.util.db.OperatingSiteStateManager;
import jp.co.ntt_f.ops.measurement.bizcomponent.base.AbstractMeasurementBusinessComponent;
import jp.co.ntt_f.ops.measurement.rmi.equipinfoget.ReqChgBaseInfo;
import jp.co.ntt_f.ops.measurement.rmi.equipinfoget.ResChgBaseInfo;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 定時計測採取基本情報変更要求処理を実行するクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2005/11/14 CWK2-0105 PT 対応。<br>
 *            2006/03/22 CWK2-0083 SI4 対応。<br>
 *            2006/04/06 CWK2-0010 SP  対応。<br>
 *            2006/08/17 CWK2-0010 FC2, CWK2-0012 FC2, CWK2-0013 FC2,<br>
 *                       CWK2-0014 FC2, CWK2-0015 FC2, CWK2-0022 FC2 対応。<br>
 *            2017/05/18 III-V1-5-1 変更。</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.2 $</p>
 * @author 藤本 薫
 * @author 2006/03/22 藤本 薫 CWK2-0083 SI4 バグ修正
 * @author 2006/04/06 野崎 啓史 CWK2-0010 SP 機能改善
 * @author 2006/08/17 野崎 啓史 CWK2-0010 FC2, CWK2-0012 FC2, CWK2-0013 FC2,
 *                               CWK2-0014 FC2, CWK2-0015 FC2, CWK2-0022 FC2  対応
 * @author 2017/05/18 李 恵真 III-V1-5-1 変更
 */
public final class FixtimeMeasExtrBaseInfoChgReqBC extends AbstractMeasurementBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: FixtimeMeasExtrBaseInfoChgReqBC.java,v 1.2 2017/05/18 08:13:46 h-lee Exp $";

    /**
     * 実行機能名(処理名)です。
     */
    private static final String FUNCTION_NAME = FixtimeMeasExtrConstants.FUNCTION_NAME_INFO_CHG;

    /**
     * プログラム名です。
     */
    private static final String PG_NAME = "FixtimeMeasExtrBaseInfoChgReqBC";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
            = MessageHandlerUtil.getMessageHandlingHelper(FixtimeMeasExtrBaseInfoChgReqBC.class);

    /**
     * 不正な電文を受信した時のメッセージIDです。
     */
    private static final String MSG_ABNORMAL_MSG = "LZ00105";

    /**
     * スケジュール重複時のメッセージIDです。
     */
    private static final String MSG_DUPLICATED = "LC04001";

    /**
     * 定時計測スケジュールIDが存在しない時のメッセージIDです。
     */
    private static final String MSG_NO_SCDUL_ID = "LC04003";

    /**
     * 既に記録完了状態の時のメッセージIDです。
     */
    private static final String MSG_COMPLETED = "LC04004";

    /**
     * 既に記録中のスケジュールに対して開始日付を変更したの時のメッセージIDです。
     */
    private static final String MSG_CHG_START = "LC04005";

    /**
     * 未記録・記録中のスケジュールに対して終了日付に過去日を指定した時のメッセージIDです。
     */
    private static final String MSG_CHG_END = "LC04006";

    // CWK2-0010 SP 追加開始
    /**
     * 同時実行要求数オーバー時のメッセージIDです。
     */
    private static final String MSG_SIMOVERFLOWED = "LC04010";

    /**
     * 定時計測同時実行数の汎用コードマスタ検索用のコード値です。
     */
    private static final String SIM_SCDUL_CODE = "5";
    // CWK2-0010 SP 追加終了

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public FixtimeMeasExtrBaseInfoChgReqBC() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] コンテキストを指定してインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    public FixtimeMeasExtrBaseInfoChgReqBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] 定時計測採取基本情報変更要求処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     * @throws BusinessComponentException 業務処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務処理の実行を中途終了する場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        try {

            DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

            // 定時計測採取基本情報変更要求を取得
            ReqChgBaseInfo reqMsg = (ReqChgBaseInfo)context.get(IRmiMessage.REQUEST_MESSAGE_KEY);

            // 定時計測採取基本情報変更応答を取得
            ResChgBaseInfo resMsg = (ResChgBaseInfo)context.get(IRmiMessage.RESPONSE_MESSAGE_KEY);

            // III-V1-5-1 変更開始
            //// 激甚状態チェック
            //// CWK2-0010 SP 修正開始
            //// if (FixtimeMeasExtrUtil.isChangeGekijin(conn, Integer.parseInt(reqMsg.getOpcSbtCd()))) {
            //int gekijinFlg = OpcStateManager.getGekijinFlg(conn, Integer.parseInt(reqMsg.getOpcSbtCd()));
            //if (MHH.isDebug()) {
            //    MHH.debug("激甚状態：" + gekijinFlg);
            //}
            //if (gekijinFlg == GekijinFlgConstants.CHANGE_DELIVERY
            //        || gekijinFlg == GekijinFlgConstants.RETURN_RECEIPT) {
            //// CWK2-0010 SP 修正終了
                //// 激甚切替／切戻中の場合
            if(!OperatingSiteStateManager.isOperatingSite(conn)) {
                // 自サーバが運用中サイトサーバではない場合
            // III-V1-5-1 変更終了    
                FixtimeMeasExtrLogUtil.writeErrorGekijin(FUNCTION_NAME, reqMsg.getUserId());
                resMsg.editAsFatalErrorMessage();
                throw new EscapeBusinessComponentException();
            }

            // CWK2-0083 SI4 追加開始
            // 汎用コードマスタ排他取得
            FixtimeMeasMultipurpCodeExclusGetBO paramBO = new FixtimeMeasMultipurpCodeExclusGetBO();
            paramBO.setOpcSbtCd(Integer.parseInt(reqMsg.getOpcSbtCd()));
            paramBO.setYoukyuSbt(YoukyuSbtConstants.FIXED_TIME_MEAS_SCHEDULE);
            new FixtimeMeasMultipurpCodeExclusGetDAO(reqMsg.getUserId()).select(conn, paramBO);
            // CWK2-0083 SI4 追加終了

            // 定時計測スケジュールID取得
            long teijiScheId = Long.parseLong(reqMsg.getTeijiScheId());

            // 定時計測スケジュール情報
            FixtimeMeasScdulBO scdulBO = new FixtimeMeasScdulBO();
            // 定時計測スケジュールID設定
            scdulBO.setTeijiScheId(teijiScheId);
            // ユーザID設定
            scdulBO.setUserId(reqMsg.getUserId());

            // 定時計測スケジュールチェック
            String[] errCd = checkFixtimeMeasScdul(conn, reqMsg);
            if (errCd != null) {
                // エラーログ出力
                // CWK2-0012,0013,0014,0015FC2 修正開始
                //FixtimeMeasExtrLogUtil.writeErrorLog(FUNCTION_NAME, reqMsg.getUserId(), errCd[0]);
                FixtimeMeasExtrLogUtil.writeInfoLog(FUNCTION_NAME, reqMsg.getUserId(), errCd[0]);
                // CWK2-0012,0013,0014,0015FC2 修正終了
                // 定時計測採取基本情報変更応答のステータスを設定
                resMsg.setStat(errCd[1]);
                throw new EscapeBusinessComponentException();
            }

            // 登録済みスケジュールとの重複チェック
            if (isScdulDuplicated(conn, reqMsg)) {
                // エラーログ出力
                // CWK2-0010FC2 修正開始
                //FixtimeMeasExtrLogUtil.writeErrorLog(FUNCTION_NAME, reqMsg.getUserId(), MSG_DUPLICATED);
                FixtimeMeasExtrLogUtil.writeInfoLog(FUNCTION_NAME, reqMsg.getUserId(), MSG_DUPLICATED);
                // CWK2-0010FC2 修正終了
                // スケジュール重複時のステータスを設定
                resMsg.setStat(ResChgBaseInfo.STAT_DUPLICATED);
                throw new EscapeBusinessComponentException();
            }

            // 状態フラグ取得
            int status = getStatus(conn, teijiScheId);
            if (status == StatusFlgConstants.MID) {
                // 状態フラグが「記録中」の場合
                // 定時計測スケジュール変更履歴登録
                FixtimeMeasScdulHistoryInsDAO insDAO = new FixtimeMeasScdulHistoryInsDAO(reqMsg.getUserId());
                insDAO.insert(conn, scdulBO);
            }

            // 変更区分を取得
            // CWK2-0010 SP 修正開始
            //int chgDiv = getChgDiv(conn, reqMsg);
            int[] ia = getChgDiv(conn, reqMsg);
            int chgDiv = ia[0];
            if (MHH.isDebug()) {
                //MHH.debug("変更区分：" + chgDiv);
                MHH.debug("変更区分：" + ia[0] + " 同時実行チェックフラグ：" + ia[1]);
            }
            // CWK2-0010 SP 修正終了

            // CWK2-0010 SP 追加開始
            // 同時実行数のチェック
            // III-V1-5-1 変更開始
            //if (ia[1] == 1 && isExeOverFlowed(conn, reqMsg, gekijinFlg)) {
            if(ia[1] == 1 && isExeOverFlowed(conn, reqMsg)) {
            // III-V1-5-1 変更終了
                // エラーログ出力
                // CWK2-0022FC2 修正開始
                //FixtimeMeasExtrLogUtil.writeErrorLog(FUNCTION_NAME, reqMsg.getUserId(), MSG_SIMOVERFLOWED);
                FixtimeMeasExtrLogUtil.writeInfoLog(FUNCTION_NAME, reqMsg.getUserId(), MSG_SIMOVERFLOWED);
                // CWK2-0022FC2 修正終了
                // 同時実行数オーバー時のステータスを設定
                resMsg.setStat(ResChgBaseInfo.STAT_EXEOVER);
                throw new EscapeBusinessComponentException();
            }
            // CWK2-0010 SP 追加終了

            // 定時計測スケジュール更新
            updateFixtimeMeasScdul(conn, reqMsg);

            if (chgDiv != NullValueConstants.INT_NULL) {
                // 変更項目がある場合

                // 定時計測スケジュール変更依頼
                FixtimeMeasScdulChgReqBO reqBO = new FixtimeMeasScdulChgReqBO(reqMsg);
                reqBO.setTeijiScheId(teijiScheId);
                reqBO.setScheStrtMdt(FixtimeMeasExtrUtil.convertToTimestamp(reqMsg.getScheStrtMdt()));
                reqBO.setScheEndMdt(FixtimeMeasExtrUtil.convertToTimestamp(reqMsg.getScheEndMdt()));
                reqBO.setChgDiv(chgDiv);
                reqBO.setStatus(status);
                reqBO.setScheExe(Integer.parseInt(reqMsg.getScheExe()));
                if (MHH.isDebug()) {
                    MHH.debug("定時計測スケジュール変更依頼：" + reqBO);
                }
                context.put(AbstractFixtimeMeasExtrTimerReqBO.PARAM_KEY, reqBO);

                // CWK2-0010 SP 修正開始
                // 定時計測採取タイマ依頼処理
                // IBusinessComponent bc = new FixtimeMeasExtrTimerReqBC(context);
                // bc.action();
                try {
                    IBusinessComponent bc = new FixtimeMeasExtrTimerReqBC(context);
                    bc.action();
                } catch (EscapeBusinessComponentException e) {
                    resMsg.setStat(ResChgBaseInfo.STAT_NORMAL);
                    throw e;
                }
                // CWK2-0010 SP 修正終了
            }

            // 応答電文編集
            resMsg.setStat(ResChgBaseInfo.STAT_NORMAL);      // 「正常」

        } catch (SQLException e) {
            // データベース異常
            throw new BusinessComponentException(e.getMessage(), e);

        }
    }

    /**
     * <p>[概 要] 定時計測スケジュールチェックを行います。</p>
     * <p>[詳 細] チェックでエラーがなかった場合は、nullを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param reqMsg 定時計測採取基本情報変更要求
     * @return エラーログに出力するメッセージID、定時計測採取基本情報変更応答のステータス
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private String[] checkFixtimeMeasScdul(DBConnection conn, ReqChgBaseInfo reqMsg) throws SQLException {

        // 検索列
        SelectClause selClause = new SelectClause();
        selClause.column("A_STATUS");           // 状態フラグ
        selClause.column("A_SCHE_STRT_MDT");    // スケジュール開始日時
        // 検索条件
        WhereClause where = new WhereClause();
        where.longColumn("A_TEIJI_SCHE_ID").equal(Long.parseLong(reqMsg.getTeijiScheId()));
        // ヒント句
        HintClause hint = new HintClause();
        hint.setComment(DBUtil.createSelHintComment(PG_NAME));
        // SQL発行
        Iterator it = SimpleSQLExecuter.select(conn, "E_TEIIJ_TIME_LINE", selClause,
                                               where, new OrderByClause(), hint).iterator();

        if (!it.hasNext()) {
            // エラー「定時計測スケジュールIDが不正」
            return new String[]{MSG_NO_SCDUL_ID, ResChgBaseInfo.STAT_ILLEGAL_SCHE_ID};
        }

        Map record = (HashMap)it.next();
        // 状態フラグ取得
        int status = ((BigDecimal)record.get("A_STATUS")).intValue();
        if (status == StatusFlgConstants.FIN) {
            // エラー「既に記録完了状態」
            return new String[]{MSG_COMPLETED, ResChgBaseInfo.STAT_COMPLETED};
        }

        if (status == StatusFlgConstants.MID) {
            // 記録中の場合
            Timestamp scheStrtMdt = (Timestamp)record.get("A_SCHE_STRT_MDT");
            if (!scheStrtMdt.equals(FixtimeMeasExtrUtil.convertToTimestamp(reqMsg.getScheStrtMdt()))) {
                // エラー「記録中で開始日付を変更」
                return new String[]{MSG_CHG_START, ResChgBaseInfo.STAT_START_CHANGED};
            }
        }

        if (status == StatusFlgConstants.YET || status == StatusFlgConstants.MID) {
            // 未記録または記録中の場合
            if (FixtimeMeasExtrUtil.convertToTimestamp(reqMsg.getScheEndMdt()).before(new Date())) {
                // 定時計測採取基本情報変更要求・終了日時がシステム日時より過去の場合
                // エラー「未記録、記録中で終了日付に過去を指定」
                return new String[]{MSG_CHG_END, ResChgBaseInfo.STAT_START_PAST};
            }
        }

        return null;
    }

    /**
     * <p>[概 要] 登録済みスケジュールとの重複チェックを行います。</p>
     * <p>[詳 細] 定時計測採取基本情報変更要求の定時計測スケジュールIDは
     *            検索対象外とします。</p>
     * <p>[備 考] 定時計測スケジュールIDが不正でないことは既にチェック済みです。</p>
     * @param conn DBコネクション
     * @param reqMsg 定時計測採取基本情報変更要求
     * @return スケジュール重複がある場合はtrue、ない場合はfalse
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private boolean isScdulDuplicated(DBConnection conn, ReqChgBaseInfo reqMsg) throws SQLException {

        // 検索列
        SelectClause selClause = new SelectClause();
        selClause.column("A_BILL_ID");                // ビルID
        // 検索条件
        WhereClause where = new WhereClause();
        where.longColumn("A_TEIJI_SCHE_ID").equal(Long.parseLong(reqMsg.getTeijiScheId()));
        // ヒント句
        HintClause hint = new HintClause();
        hint.setComment(DBUtil.createSelHintComment(PG_NAME));
        // SQL発行
        Iterator it = SimpleSQLExecuter.select(conn, "E_TEIIJ_TIME_LINE", selClause,
                                               where, new OrderByClause(), hint).iterator();

        return FixtimeMeasExtrUtil.isScdulDuplicated
                          (conn, (String)((HashMap)it.next()).get("A_BILL_ID"),
                          FixtimeMeasExtrUtil.convertToTimestamp(reqMsg.getScheStrtMdt()),
                          FixtimeMeasExtrUtil.convertToTimestamp(reqMsg.getScheEndMdt()),
                          Long.parseLong(reqMsg.getTeijiScheId()), reqMsg.getUserId());
    }

    /**
     * <p>[概 要] 定時計測スケジュールテーブルを更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param reqMsg 定時計測採取基本情報変更要求
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void updateFixtimeMeasScdul(DBConnection conn, ReqChgBaseInfo reqMsg) throws SQLException {

        UpdateClause updClause = new UpdateClause();

        updClause.timestampColumn("A_SCHE_STRT_MDT").setValue
                        (FixtimeMeasExtrUtil.convertToTimestamp(reqMsg.getScheStrtMdt()));
        updClause.timestampColumn("A_SCHE_END_MDT").setValue
                        (FixtimeMeasExtrUtil.convertToTimestamp(reqMsg.getScheEndMdt()));
        updClause.intColumn("A_SCHE_EXE").setValue(Integer.parseInt(reqMsg.getScheExe()));
        updClause.stringColumn("A_SCHE_SET_ID").setValue(reqMsg.getUserId());
        updClause.stringColumn("A_SCHE_SET_MDT").setValue(reqMsg.getUserName());
        // スケジュール設定日時に現在日時の設定を追加
        updClause.timestampColumn("A_SCHE_MDT").setSysdate();
        updClause.stringColumn("A_KIJI").setValue(reqMsg.getKiji());
        updClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();
        updClause.stringColumn("A_REC_UPDATE_ID").setValue(reqMsg.getUserId());

        WhereClause where = new WhereClause();
        where.longColumn("A_TEIJI_SCHE_ID").equal(Long.parseLong(reqMsg.getTeijiScheId()));

        HintClause hint = new HintClause();
        hint.setComment(DBUtil.createUpdHintComment(PG_NAME));

        SimpleSQLExecuter.update(conn, "E_TEIIJ_TIME_LINE", updClause, where, hint, true);

    }

    /**
     * <p>[概 要] 状態フラグを取得して返します。</p>
     * <p>[詳 細] 定時計測スケジュールテーブルから状態フラグを検索します。
     *            定時計測スケジュールIDが不正でないことは既にチェック済みとします。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param teijiScheId 定時計測スケジュールID
     * @return 状態フラグ
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private int getStatus(DBConnection conn, long teijiScheId) throws SQLException {

        // 検索列
        SelectClause selClause = new SelectClause();
        selClause.column("A_STATUS");           // 状態フラグ
        // 検索条件
        WhereClause where = new WhereClause();
        where.longColumn("A_TEIJI_SCHE_ID").equal(teijiScheId);
        // ヒント句
        HintClause hint = new HintClause();
        hint.setComment(DBUtil.createSelHintComment(PG_NAME));
        // SQL発行
        Iterator it = SimpleSQLExecuter.select(conn, "E_TEIIJ_TIME_LINE", selClause,
                                               where, new OrderByClause(), hint).iterator();

        // 結果は一件のみ
        int status = ((BigDecimal)((HashMap)it.next()).get("A_STATUS")).intValue();
        if (MHH.isDebug()) {
            MHH.debug("状態フラグ取得 状態フラグ：" + status);
        }

        return status;

    }

    /**
     * <p>[概 要] 変更区分を取得して返します。</p>
     * <p>[詳 細] 定時計測スケジュールテーブルの内容と定時計測採取基本情報変更要求
     *            の内容を比較して、変更されている項目に応じた区分を返します。
     *            変更項目が複数ある場合の優先順位は、スケジュール開始日時、
     *            スケジュール実行間隔、スケジュール終了日時の順になります。
     *            変更項目がない場合は、論理的NULL値を返します。</p>
     * <p>[備 考] 定時計測スケジュールテーブル更新前に行います。</p>
     * @param conn DBコネクション
     * @param reqMsg 定時計測採取基本情報変更要求
     * @return 変更区分, 同時実行数チェックフラグ
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private int[] getChgDiv(DBConnection conn, ReqChgBaseInfo reqMsg) throws SQLException {

        int scdulCheckFlg = 0;    // スケジュール同時実行数チェックフラグ
        int compareStrt = 0;      // スケジュール開始日時比較値
        int compareEnd = 0;       // スケジュール終了日時比較値

        // 検索列
        SelectClause selClause = new SelectClause();
        selClause.column("A_SCHE_STRT_MDT");      // スケジュール開始日時
        selClause.column("A_SCHE_END_MDT");       // スケジュール終了日時
        selClause.column("A_SCHE_EXE");           // スケジュール実行間隔
        // 検索条件
        WhereClause where = new WhereClause();
        where.longColumn("A_TEIJI_SCHE_ID").equal(Long.parseLong(reqMsg.getTeijiScheId()));
        // ヒント句
        HintClause hint = new HintClause();
        hint.setComment(DBUtil.createSelHintComment(PG_NAME));
        // SQL発行
        Iterator it = SimpleSQLExecuter.select(conn, "E_TEIIJ_TIME_LINE", selClause,
                                               where, new OrderByClause(), hint).iterator();

        // 結果は一件のみ
        Map record = (HashMap)it.next();

        // CWK2-0010 SP 修正開始
        // // 優先順に変更区分を決定
        // Timestamp scheStrtMdt = (Timestamp)record.get("A_SCHE_STRT_MDT");
        // if (!scheStrtMdt.equals(FixtimeMeasExtrUtil.convertToTimestamp(reqMsg.getScheStrtMdt()))) {
        //    // スケジュール開始日時の変更(記録中でないことはチェック済み)
        //    return FixtimeMeasScdulChgReqBO.CHGDIV_START;
        // }

        // int scheExe = ((BigDecimal)record.get("A_SCHE_EXE")).intValue();
        // if (scheExe != Integer.parseInt(reqMsg.getScheExe())) {
        //    // スケジュール実行間隔の変更
        //    return FixtimeMeasScdulChgReqBO.CHGDIV_INTERVAL;
        // }

        // Timestamp scheEndMdt = (Timestamp)record.get("A_SCHE_END_MDT");
        // if (!scheEndMdt.equals(FixtimeMeasExtrUtil.convertToTimestamp(reqMsg.getScheEndMdt()))) {
        //    // スケジュール終了日時の変更
        //    return FixtimeMeasScdulChgReqBO.CHGDIV_END;
        // }

        // 変更項目なし
        // return NullValueConstants.INT_NULL;


        // スケジュール開始日時が過去に変更されている場合
        Timestamp scheStrtMdt = (Timestamp)record.get("A_SCHE_STRT_MDT");
        compareStrt = scheStrtMdt.compareTo(FixtimeMeasExtrUtil.convertToTimestamp(reqMsg.getScheStrtMdt()));
        if (MHH.isDebug()) {
            MHH.debug("＊スケジュール開始日時比較結果：" + compareStrt);
        }
        if (compareStrt > 0) {
            scdulCheckFlg = 1;
            // スケジュール開始日時の変更
            return new int[]{FixtimeMeasScdulChgReqBO.CHGDIV_START, scdulCheckFlg};
        }

        // スケジュール終了日時が未来に変更されている場合
        Timestamp scheEndMdt = (Timestamp)record.get("A_SCHE_END_MDT");
        compareEnd = scheEndMdt.compareTo(FixtimeMeasExtrUtil.convertToTimestamp(reqMsg.getScheEndMdt()));
        if (MHH.isDebug()) {
            MHH.debug("＊スケジュール終了日時比較結果：" + compareEnd);
        }
        if (compareEnd < 0) {
            scdulCheckFlg = 1;
        }

        // 優先順に変更区分を決定
        if (compareStrt != 0) {
            // スケジュール開始日時の変更(記録中でないことはチェック済み)
            return new int[]{FixtimeMeasScdulChgReqBO.CHGDIV_START, scdulCheckFlg};
        }

        int scheExe = ((BigDecimal)record.get("A_SCHE_EXE")).intValue();
        if (scheExe != Integer.parseInt(reqMsg.getScheExe())) {
            // スケジュール実行間隔の変更
            return new int[]{FixtimeMeasScdulChgReqBO.CHGDIV_INTERVAL, scdulCheckFlg};
        }

        if (compareEnd != 0) {
            // スケジュール終了日時の変更
            return new int[]{FixtimeMeasScdulChgReqBO.CHGDIV_END, scdulCheckFlg};
        }

        // 変更項目なし
        return new int[]{NullValueConstants.INT_NULL, scdulCheckFlg};
        // CWK2-0010 SP 修正終了
    }

    /**
     * <p>[概 要] 定時計測スケジュール同時実行数のチェックを行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2006/4/6  CWK2-0010 SP 対応により追加</p>
     * @param conn DBコネクション
     * @param reqMsg 定時計測採取スケジュール登録要求
     * @return スケジュール同時実行数が規定値以上に達した場合はture、そうでない場合はralse
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    // III-V1-5-1 変更開始
    //private boolean isExeOverFlowed(DBConnection conn, ReqChgBaseInfo reqMsg, int gekijinFlg) throws SQLException {
    private boolean isExeOverFlowed(DBConnection conn, ReqChgBaseInfo reqMsg) throws SQLException {
    // III-V1-5-1 変更終了

        int exeCount = 0;     // 実行数
        int maxCount = 0;     // スケジュールの重複上限

        // 上限を取得する
        Iterator multiIt =
            MultipurpCodeManager.getMultipurpCodeIt(conn, MultipurpCodeManager.MAX_SIM_SCDUL, SIM_SCDUL_CODE);
        if (multiIt.hasNext()) {
            HashMap data = (HashMap) multiIt.next();
            maxCount = Integer.parseInt((String) data.get(MultipurpCodeManager.CODE_PROP1));
        }
        if (MHH.isDebug()) {
            MHH.debug("＊スケジュール同時実行数上限：" + maxCount);
        }

        // 該当するスケジュールのオブジェクトリストの取得
        SimultaneousScdulGetBO bo = new SimultaneousScdulGetBO();
        bo.setScheStrtMdt(FixtimeMeasExtrUtil.convertToTimestamp(reqMsg.getScheStrtMdt()));
        bo.setScheEndMdt(FixtimeMeasExtrUtil.convertToTimestamp(reqMsg.getScheEndMdt()));
        // III-V1-5-1 削除行
        //bo.setGekijinFlg(gekijinFlg);
        // 定時計測スケジュールID≠NULL（変更）
        bo.setTeijiScheId(reqMsg.getTeijiScheId());

        SimultaneousScdulGetDAO dao = new SimultaneousScdulGetDAO(reqMsg.getUserId());
        List list = (List)dao.select(conn, bo);

        if (MHH.isDebug()) {
            MHH.debug("＊判定対象スケジュール登録数：" + list.size() / 2);
        }
        if (maxCount > list.size() / 2) {
            // 同時実行数オーバー無し
            if (MHH.isDebug()) {
                MHH.debug("[正常]同時実行数チェック正常終了");
            }
            return false;
        }

        // 開始・終了時間でソート
        Object[] sortArr = list.toArray();
        Arrays.sort(sortArr, new Comparator() {
            public int compare(Object o1, Object o2) {
                return ((SimultaneousScdulGetBO)o1).getStrtEndMdt()
                            .compareTo(((SimultaneousScdulGetBO)o2).getStrtEndMdt());
            }
        });

        // ソートした順番に全件を処理
        for (int i = 0; i < sortArr.length; i++) {
            int kbn = ((SimultaneousScdulGetBO)sortArr[i]).getStrtEndKbn();
            if (kbn == 2) {    // 開始・終了区分が「終了」の場合
                // 実行数を減産する
                exeCount--;
                if (MHH.isDebug()) {
                    MHH.debug("[終了]同時実行数：" + exeCount);
                }
            } else if (kbn == 1) {    // 開始・終了区分が「開始」の場合
                // 実行数を加算する
                exeCount++;
                if (MHH.isDebug()) {
                    MHH.debug("[開始]同時実行数：" + exeCount);
                }
                if (exeCount >= maxCount) {
                    if (MHH.isDebug()) {
                        MHH.debug("[異常]同時実行数オーバー");
                    }
                    return true;
                }
            }
        }

        // 同時実行数オーバー無し
        if (MHH.isDebug()) {
            MHH.debug("[正常]同時実行数チェック正常終了");
        }
        return false;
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
 * $Log: FixtimeMeasExtrBaseInfoChgReqBC.java,v $
 * Revision 1.2  2017/05/18 08:13:46  h-lee
 * III-V1-5-1 変更 コーディング完了
 *
 */
