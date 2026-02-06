package jp.co.ntt_f.ops.measurement.bizcomponent.equipinfoget.fixtimemeasextr.fixtimemeasextr;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.message.rmi.IRmiMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.InsertClause;
import jp.co.ntt_f.ops.base.util.db.OracleSequenceGenerator;
import jp.co.ntt_f.ops.base.util.db.OrderByClause;
import jp.co.ntt_f.ops.base.util.db.SelectClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.misc.StringUtil;
// III-V1-5-1 削除行
//import jp.co.ntt_f.ops.common.constants.GekijinFlgConstants;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.StatusFlgConstants;
import jp.co.ntt_f.ops.common.constants.YokyuPosFlgConstants;
import jp.co.ntt_f.ops.common.constants.YoukyuSbtConstants;
import jp.co.ntt_f.ops.common.util.db.MultipurpCodeManager;
// III-V1-5-1 削除行
//import jp.co.ntt_f.ops.common.util.db.OpcStateManager;
// III-V1-5-1 追加行
import jp.co.ntt_f.ops.common.util.db.OperatingSiteStateManager;
import jp.co.ntt_f.ops.measurement.bizcomponent.base.AbstractMeasurementBusinessComponent;
import jp.co.ntt_f.ops.measurement.rmi.equipinfoget.ReqEntryScdul;
import jp.co.ntt_f.ops.measurement.rmi.equipinfoget.ResEntryScdul;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 定時計測採取スケジュール登録要求処理を実行するクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2006/03/22 CWK2-0083 SI4 対応。<br>
 *            2006/04/04 CWK2-0010 SP  対応。<br>
 *            2006/08/16 CCWK2-0010 FC2, CWK2-0011 FC2, CWK2-0022 FC2 対応。<br>
 *            2017/05/18 III-V1-5-1 変更。</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.3 $</p>
 * @author 藤本 薫
 * @author 2006/03/22 藤本 薫 CWK2-0083 SI4 バグ修正
 * @author 2006/04/04 野崎 啓史 CWK2-0010 SP 機能改善
 * @author 2006/08/16 野崎 啓史 CWK2-0010 FC2, CWK2-0011 FC2, CWK2-0022 FC2 故障対応
 * @author 2017/05/18 李 恵真 III-V1-5-1 変更
 */
public final class FixtimeMeasExtrScdulEntryReqBC extends AbstractMeasurementBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: FixtimeMeasExtrScdulEntryReqBC.java,v 1.3 2017/05/25 04:16:12 h-lee Exp $";

    /**
     * 実行機能名(処理名)です。
     */
    private static final String FUNCTION_NAME = FixtimeMeasExtrConstants.FUNCTION_NAME_ENTRY;

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
            = MessageHandlerUtil.getMessageHandlingHelper(FixtimeMeasExtrScdulEntryReqBC.class);

    /**
     * プログラム名です。
     */
    private static final String PG_NAME = "FixtimeMeasExtrScdulEntryReqBC";

    /**
     * 不正な電文を受信した時のメッセージIDです。
     */
    private static final String MSG_ABNORMAL_MSG = "LZ00105";

    /**
     * データが存在しない時のメッセージIDです。
     */
    private static final String MSG_NO_DATA = "LZ00108";

    /**
     * スケジュール重複時のメッセージIDです。
     */
    private static final String MSG_DUPLICATED = "LC04001";

    /**
     * 設定スケジュール上限値エラー時のメッセージIDです。
     */
    private static final String MSG_OVERFLOWED = "LC04002";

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
    public FixtimeMeasExtrScdulEntryReqBC() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] コンテキストを指定してインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    public FixtimeMeasExtrScdulEntryReqBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] 定時計測採取スケジュール登録要求処理を実行します。</p>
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

            // 定時計測採取スケジュール登録要求を取得
            ReqEntryScdul reqMsg = (ReqEntryScdul)context.get(IRmiMessage.REQUEST_MESSAGE_KEY);
            // 定時計測採取スケジュール登録応答を取得
            ResEntryScdul resMsg = (ResEntryScdul)context.get(IRmiMessage.RESPONSE_MESSAGE_KEY);

            // III-V1-5-1 変更開始
            //// 激甚状態チェック
            //// CWK2-0010 SP 修正開始
            //// if (FixtimeMeasExtrUtil.isChangeGekijin(conn, Integer.parseInt(reqMsg.getOpcSbtCd()))) {
            //int gekijinFlg = OpcStateManager.getGekijinFlg(conn, Integer.parseInt(reqMsg.getOpcSbtCd()));
            //if (MHH.isDebug()) {
            // MHH.debug("激甚状態：" + gekijinFlg);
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

            // 登録済みスケジュールとの重複チェック
            if (isScdulDuplicated(conn, reqMsg)) {
                // エラーログ出力
                // CWK2-0010FC2 修正開始
                //FixtimeMeasExtrLogUtil.writeErrorLog(FUNCTION_NAME, reqMsg.getUserId(), MSG_DUPLICATED);
                FixtimeMeasExtrLogUtil.writeInfoLog(FUNCTION_NAME, reqMsg.getUserId(), MSG_DUPLICATED);
                // CWK2-0010FC2 修正終了
                // スケジュール重複時のステータスを設定
                resMsg.setStat(ResEntryScdul.STAT_DUPLICATED);
                throw new EscapeBusinessComponentException();
            }

            // 登録スケジュールの上限チェック
            if (isScdulOverFlowed(conn)) {
                // エラーログ出力
                // CWK2-0011FC2 修正開始
                //FixtimeMeasExtrLogUtil.writeErrorLog(FUNCTION_NAME, reqMsg.getUserId(), MSG_OVERFLOWED);
                FixtimeMeasExtrLogUtil.writeInfoLog(FUNCTION_NAME, reqMsg.getUserId(), MSG_OVERFLOWED);
                // CWK2-0011FC2 修正終了
                // 設定スケジュール上限値エラー時のステータスを設定
                resMsg.setStat(ResEntryScdul.STAT_OVERFLOWED);
                throw new EscapeBusinessComponentException();
            }

            // CWK2-0010 SP 追加開始
            // 同時実行数のチェック
            // III-V1-5-1 変更開始
            //if (isExeOverFlowed(conn, reqMsg, gekijinFlg)) {
            if(isExeOverFlowed(conn, reqMsg)) {
            // III-V1-5-1 変更終了    
                // エラーログ出力
                // CWK2-0022FC2 修正開始
                //FixtimeMeasExtrLogUtil.writeErrorLog(FUNCTION_NAME, reqMsg.getUserId(), MSG_SIMOVERFLOWED);
                FixtimeMeasExtrLogUtil.writeInfoLog(FUNCTION_NAME, reqMsg.getUserId(), MSG_SIMOVERFLOWED);
                // CWK2-0022FC2 修正終了
                // 同時実行数オーバー時のステータスを設定
                resMsg.setStat(ResEntryScdul.STAT_EXEOVER);
                throw new EscapeBusinessComponentException();
            }
            // CWK2-0010 SP 追加終了

            // 定時計測スケジュール情報
            FixtimeMeasScdulBO scdulBO = new FixtimeMeasScdulBO();

            // スケジュール終了日時が未来日かどうか
            boolean isFutureScheEnd = FixtimeMeasExtrUtil.convertToTimestamp
                                        (reqMsg.getScheEndMdt()).after(new Date());

            // 定時計測スケジュール登録
            long teijiScheId = insertFixtimeMeasScdul
                                (conn, reqMsg, getBillRid(conn, reqMsg.getBillId()), isFutureScheEnd);

            // 定時計測スケジュールIDを設定
            scdulBO.setTeijiScheId(teijiScheId);

            // 要求設備数ごとに処理
            for (int i = 0, max = Integer.parseInt(reqMsg.getReqEquipNum()); i < max; i++) {

                // 監視装置
                String sotiId = reqMsg.getSotiId()[i];

                // 監視装置履歴ID取得
                scdulBO.setSotiId(sotiId);
                long ksouchiRid = getKsouchiRid(conn, sotiId);
                scdulBO.setKsouchiRid(ksouchiRid);

                // 定時計測スケジュール詳細登録
                insertFixtimeMeasScdulDetail(conn, reqMsg, scdulBO);

            }

            if (isFutureScheEnd) {
                // スケジュール終了日時が未来日の場合
                // 定時計測スケジュール登録依頼
                FixtimeMeasScdulEntryReqBO reqBO = new FixtimeMeasScdulEntryReqBO(reqMsg);
                reqBO.setTeijiScheId(teijiScheId);
                reqBO.setScheStrtMdt(FixtimeMeasExtrUtil.convertToTimestamp(reqMsg.getScheStrtMdt()));
                reqBO.setScheExe(Integer.parseInt(reqMsg.getScheExe()));
                if (MHH.isDebug()) {
                    MHH.debug("定時計測スケジュール登録依頼：" + reqBO.toString());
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
                    resMsg.setStat(ResEntryScdul.STAT_NORMAL);
                    throw e;
                }
                // CWK2-0010 SP 修正終了
            }

            // 応答電文編集
            resMsg.setStat(ResEntryScdul.STAT_NORMAL);          // 「正常」
            // 定時計測スケジュールＩＤを前"0"の16桁で返却
            resMsg.setTeijiScheId(StringUtil.leftPadding(String.valueOf(teijiScheId), "0", 16));

        } catch (SQLException e) {
            // データベース異常
            throw new BusinessComponentException(e.getMessage(), e);

        }
    }

    /**
     * <p>[概 要] 登録済みスケジュールとの重複チェックを行います。</p>
     * <p>[詳 細] 検索対象外とする定時計測スケジュールIDは存在しないため、
     *            検索条件の定時計測スケジュールIDは論理的NULL値とします。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param reqMsg 定時計測採取スケジュール登録要求
     * @return スケジュール重複がある場合はtrue、ない場合はfalse
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private boolean isScdulDuplicated(DBConnection conn, ReqEntryScdul reqMsg) throws SQLException {

        return FixtimeMeasExtrUtil.isScdulDuplicated(conn, reqMsg.getBillId(),
                         FixtimeMeasExtrUtil.convertToTimestamp(reqMsg.getScheStrtMdt()),
                         FixtimeMeasExtrUtil.convertToTimestamp(reqMsg.getScheEndMdt()),
                         NullValueConstants.LONG_NULL, reqMsg.getUserId());

    }

    /**
     * <p>[概 要] 登録スケジュールの上限チェックを行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @return スケジュール数が規定値以上の場合はtrue、そうでない場合はfalse
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private boolean isScdulOverFlowed(DBConnection conn) throws SQLException {

        // ヒント句
        HintClause hint = new HintClause();
        hint.setComment(DBUtil.createSelHintComment(PG_NAME));
        // 定時計測スケジュール全件数を取得
        int count = SimpleSQLExecuter.selectCount(conn, "E_TEIIJ_TIME_LINE", hint);

        if (MHH.isDebug()) {
            MHH.debug("登録スケジュール数：" + count);
        }

        return (count >= FixtimeMeasExtrConstants.MAX_FIXTIME_SCDUL);
    }

    /**
     * <p>[概 要] ビル履歴IDを取得して返します。</p>
     * <p>[詳 細] ビルテーブルを検索します。結果がなかった場合はLONG型の論理的NULL値を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param billId ビルID
     * @return ビル履歴ID
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private long getBillRid(DBConnection conn, String billId) throws SQLException {

        SelectClause selClause = new SelectClause();
        selClause.column("A_BILL_RID");

        WhereClause where = new WhereClause();
        where.stringColumn("A_BILL_ID").equal(billId);
        where.intColumn("A_GENYOU_FLG").equal(GenyouFlgConstants.FLAG_ON);

        HintClause hint = new HintClause();
        hint.setComment(DBUtil.createSelHintComment(PG_NAME));

        Iterator it = SimpleSQLExecuter.select(conn, "E_KIKIBILL", selClause,
                                               where, new OrderByClause(), hint).iterator();

        long billRid = NullValueConstants.LONG_NULL;
        if (it.hasNext()) {
            // 結果は一件のみ
            billRid = ((BigDecimal)((HashMap)it.next()).get("A_BILL_RID")).longValue();
        }

        if (MHH.isDebug()) {
            MHH.debug("ビル履歴ID取得 ビル履歴ID：" + billRid);
        }

        return billRid;

    }

    /**
     * <p>[概 要] 監視装置履歴IDを取得して返します。</p>
     * <p>[詳 細] 監視装置テーブルを検索します。結果がなかった場合はLONG型の論理的NULL値を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param sotiId 監視装置ID
     * @return 監視装置履歴ID
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private long getKsouchiRid(DBConnection conn, String sotiId) throws SQLException {

        SelectClause selClause = new SelectClause();
        selClause.column("A_KSOUCHI_RID");

        WhereClause where = new WhereClause();
        where.stringColumn("A_SOTI_ID").equal(sotiId);
        where.intColumn("A_GENYOU_FLG").equal(GenyouFlgConstants.FLAG_ON);

        HintClause hint = new HintClause();
        hint.setComment(DBUtil.createSelHintComment(PG_NAME));

        Iterator it = SimpleSQLExecuter.select(conn, "E_SOTI", selClause,
                                               where, new OrderByClause(), hint).iterator();

        long ksouchiRid = NullValueConstants.LONG_NULL;
        if (it.hasNext()) {
            // 結果は一件のみ
            ksouchiRid = ((BigDecimal)((HashMap)it.next()).get("A_KSOUCHI_RID")).longValue();
        }

        if (MHH.isDebug()) {
            MHH.debug("監視装置履歴ID取得 監視装置履歴ID：" + ksouchiRid);
        }

        return ksouchiRid;

    }

    /**
     * <p>[概 要] 定時計測スケジュールテーブルに登録します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param reqMsg 定時計測採取スケジュール登録要求
     * @param billRid ビル履歴ID
     * @param isFutureScheEnd スケジュール終了日時が未来日かどうか
     * @return 定時計測スケジュールID
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private long insertFixtimeMeasScdul(DBConnection conn, ReqEntryScdul reqMsg, long billRid,
                                          boolean isFutureScheEnd) throws SQLException {

        InsertClause insClause = new InsertClause();

        // 定時計測スケジュールIDをシーケンスから取得
        long teijiScheId = OracleSequenceGenerator.nextLongValue(conn, "A_TEIJI_SCHE_ID_SEQ");

        insClause.longColumn("A_TEIJI_SCHE_ID").setValue(teijiScheId);
        insClause.stringColumn("A_BILL_ID").setValue(reqMsg.getBillId());
        insClause.longColumn("A_BILL_RID").setValue(billRid);
        insClause.timestampColumn("A_SCHE_STRT_MDT").setValue
                      (FixtimeMeasExtrUtil.convertToTimestamp(reqMsg.getScheStrtMdt()));
        insClause.timestampColumn("A_SCHE_END_MDT").setValue
                      (FixtimeMeasExtrUtil.convertToTimestamp(reqMsg.getScheEndMdt()));
        insClause.timestampColumn("A_SCHE_STOP_MDT").setNull();
        insClause.intColumn("A_SCHE_EXE").setValue(Integer.parseInt(reqMsg.getScheExe()));
        insClause.stringColumn("A_SCHE_SET_ID").setValue(reqMsg.getUserId());
        insClause.stringColumn("A_SCHE_SET_MDT").setValue(reqMsg.getUserName());
        // スケジュール設定日時に現在日時の設定を追加
        insClause.timestampColumn("A_SCHE_MDT").setSysdate();
        insClause.stringColumn("A_SCHE_TASK_ID").setNull();
        int statusFlg;
        if (isFutureScheEnd) {
            // スケジュール終了日時が未来日の場合
            statusFlg = StatusFlgConstants.YET;
        } else {
            statusFlg = StatusFlgConstants.FIN;
        }
        insClause.intColumn("A_STATUS").setValue(statusFlg);
        insClause.stringColumn("A_KIJI").setValue(reqMsg.getKiji());
        insClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();
        insClause.stringColumn("A_REC_UPDATE_ID").setValue(reqMsg.getUserId());

        HintClause hint = new HintClause();
        hint.setComment(DBUtil.createInsHintComment(PG_NAME));

        SimpleSQLExecuter.insert(conn, "E_TEIIJ_TIME_LINE", insClause, hint);

        return teijiScheId;

    }

    /**
     * <p>[概 要] 定時計測スケジュール詳細テーブルに登録します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param reqMsg 定時計測採取スケジュール登録要求
     * @param scdulBO 定時計測スケジュール情報
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void insertFixtimeMeasScdulDetail(DBConnection conn, ReqEntryScdul reqMsg,
                                                FixtimeMeasScdulBO scdulBO) throws SQLException {

        InsertClause insClause = new InsertClause();

        // 定時計測スケジュール詳細IDをシーケンスから取得
        long teijiSchesyId = OracleSequenceGenerator.nextLongValue(conn, "A_TEIJI_SCHESY_ID_SEQ");

        insClause.longColumn("A_TEIJI_SCHESY_ID").setValue(teijiSchesyId);
        insClause.longColumn("A_TEIJI_SCHE_ID").setValue(scdulBO.getTeijiScheId());
        insClause.stringColumn("A_SOTI_ID").setValue(scdulBO.getSotiId());
        insClause.longColumn("A_KSOUCHI_RID").setValue(scdulBO.getKsouchiRid());
        insClause.intColumn("A_YOKYU_POS_FLG").setValue(YokyuPosFlgConstants.ADD);
        insClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();
        insClause.stringColumn("A_REC_UPDATE_ID").setValue(reqMsg.getUserId());

        HintClause hint = new HintClause();
        hint.setComment(DBUtil.createInsHintComment(PG_NAME));

        SimpleSQLExecuter.insert(conn, "E_TEIIJ_TIME_LINE_S", insClause, hint);

    }

    /**
     * <p>[概 要] 定時計測スケジュール同時実行数のチェックを行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2006/4/4  CWK2-0010 SP 対応により追加</p>
     * @param conn DBコネクション
     * @param reqMsg 定時計測採取スケジュール登録要求
     * @return スケジュール同時実行数が規定値以上に達した場合はtrue、そうでない場合はfalse
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    // III-V1-5-1 変更行
    //private boolean isExeOverFlowed(DBConnection conn, ReqEntryScdul reqMsg, int gekijinFlg) throws SQLException {
    private boolean isExeOverFlowed(DBConnection conn, ReqEntryScdul reqMsg) throws SQLException {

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
        // 定時計測スケジュールID＝NULL（登録）
        bo.setTeijiScheId(null);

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
 * $Log: FixtimeMeasExtrScdulEntryReqBC.java,v $
 * Revision 1.3  2017/05/25 04:16:12  h-lee
 * III-V1-5-1 変更CDレビュー反映（1.不要コメント削除)
 *
 */
