package jp.co.ntt_f.ops.measurement.bizcomponent.equipinfoget.fixtimemeasextr.fixtimemeasextr;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Iterator;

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
import jp.co.ntt_f.ops.common.constants.StatusFlgConstants;
// III-V1-5-1 追加行
import jp.co.ntt_f.ops.common.util.db.OperatingSiteStateManager;
import jp.co.ntt_f.ops.measurement.bizcomponent.base.AbstractMeasurementBusinessComponent;
import jp.co.ntt_f.ops.measurement.rmi.equipinfoget.ReqStopScdul;
import jp.co.ntt_f.ops.measurement.rmi.equipinfoget.ResStopScdul;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 定時計測採取スケジュール停止要求処理を実行するクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2006/04/05 CWK2-0010 SP 対応。<br>
 *            2006/08/16 CWK2-0012 FC2, CWK2-0013 FC2 対応。<br>
 *            2017/05/18 III-V1-5-1 変更。</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.2 $</p>
 * @author 藤本 薫
 * @author 2006/04/05 野崎 啓史 CWK2-0010 SP 機能改善
 * @author 2006/08/16 野崎 啓史 CWK2-0012 FC2, CWK2-0013 FC2 故障対応
 * @author 2017/05/18 李 恵真 III-V1-5-1 変更
 */
public final class FixtimeMeasExtrScdulStopReqBC extends AbstractMeasurementBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: FixtimeMeasExtrScdulStopReqBC.java,v 1.2 2017/05/18 08:16:01 h-lee Exp $";

    /**
     * 実行機能名(処理名)です。
     */
    private static final String FUNCTION_NAME = FixtimeMeasExtrConstants.FUNCTION_NAME_STOP;

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
            = MessageHandlerUtil.getMessageHandlingHelper(FixtimeMeasExtrScdulStopReqBC.class);

    /**
     * プログラム名です。
     */
    private static final String PG_NAME = "FixtimeMeasExtrScdulStopReqBC";

    /**
     * 定時計測スケジュールIDが存在しない時のメッセージIDです。
     */
    private static final String MSG_NO_SCDUL_ID = "LC04003";

    /**
     * 既に記録完了状態の時のメッセージIDです。
     */
    private static final String MSG_COMPLETED = "LC04004";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public FixtimeMeasExtrScdulStopReqBC() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] コンテキストを指定してインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    public FixtimeMeasExtrScdulStopReqBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] 定時計測採取スケジュール停止要求処理を実行します。</p>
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

            // 定時計測採取スケジュール停止要求を取得
            ReqStopScdul reqMsg = (ReqStopScdul)context.get(IRmiMessage.REQUEST_MESSAGE_KEY);

            // 定時計測採取スケジュール停止応答を取得
            ResStopScdul resMsg = (ResStopScdul)context.get(IRmiMessage.RESPONSE_MESSAGE_KEY);

            // III-V1-5-1 変更開始
            //// 激甚状態チェック
            //if (FixtimeMeasExtrUtil.isChangeGekijin(conn, Integer.parseInt(reqMsg.getOpcSbtCd()))) {
            //// 激甚切替／切戻中の場合
            if(!OperatingSiteStateManager.isOperatingSite(conn)) {
                // 自サーバが運用中サイトサーバではない場合
            // III-V1-5-1 変更終了    
                FixtimeMeasExtrLogUtil.writeErrorGekijin(FUNCTION_NAME, reqMsg.getUserId());
                resMsg.editAsFatalErrorMessage();
                throw new EscapeBusinessComponentException();
            }

            // 定時計測スケジュールID取得
            long teijiScheId = Long.parseLong(reqMsg.getTeijiScheId());

            // 定時計測スケジュール情報
            FixtimeMeasScdulBO scdulBO = new FixtimeMeasScdulBO();
            scdulBO.setTeijiScheId(teijiScheId);
            scdulBO.setUserId(reqMsg.getUserId());

            // 定時計測スケジュールチェック
            String[] errCd = checkFixtimeMeasScdul(conn, teijiScheId);
            if (errCd != null) {
                // エラーログ出力
                // CWK2-0012,0013FC2 修正開始
                //FixtimeMeasExtrLogUtil.writeErrorLog(FUNCTION_NAME, reqMsg.getUserId(), errCd[0]);
                FixtimeMeasExtrLogUtil.writeInfoLog(FUNCTION_NAME, reqMsg.getUserId(), errCd[0]);
                // CWK2-0012,0013FC2 修正終了
                // 定時計測採取スケジュール停止応答のステータスを設定
                resMsg.setStat(errCd[1]);
                throw new EscapeBusinessComponentException();
            }

            // 状態フラグ取得
            int status = getStatus(conn, teijiScheId);
            if (status == StatusFlgConstants.MID) {
                // 「記録中」の場合

                // 定時計測スケジュール変更履歴登録
                FixtimeMeasScdulHistoryInsDAO insDAO = new FixtimeMeasScdulHistoryInsDAO(reqMsg.getUserId());
                insDAO.insert(conn, scdulBO);

                // 定時計測採取終了依頼
                FixtimeMeasExtrEndBO endBO = new FixtimeMeasExtrEndBO();
                endBO.setOpcSbtCd(Integer.parseInt(reqMsg.getOpcSbtCd()));
                endBO.setUserId(reqMsg.getUserId());
                endBO.setTeijiScheId(Long.parseLong(reqMsg.getTeijiScheId()));
                endBO.setScheSetId(reqMsg.getUserId());
                endBO.setScheSetMdt(reqMsg.getUserName());
                context.put(FixtimeMeasExtrEndBO.PARAM_KEY, endBO);

                // CWK2-0010 SP 修正開始
                // 定時計測採取終了処理
                // IBusinessComponent bc = new FixtimeMeasExtrEndBC(context);
                // bc.action();
                try {
                    IBusinessComponent bc = new FixtimeMeasExtrEndBC(context);
                    bc.action();
                } catch (EscapeBusinessComponentException e) {
                    resMsg.setStat(ResStopScdul.STAT_NORMAL);
                    throw e;
                }
                // CWK2-0010 SP 修正終了

            } else if (status == StatusFlgConstants.YET) {
                // 「未記録」の場合

                // 定時計測スケジュール停止依頼
                FixtimeMeasScdulStopReqBO reqBO = new FixtimeMeasScdulStopReqBO(reqMsg);
                reqBO.setTeijiScheId(teijiScheId);
                context.put(AbstractFixtimeMeasExtrTimerReqBO.PARAM_KEY, reqBO);

                // CWK2-0010 SP 修正開始
                // 定時計測採取タイマ依頼処理
                // IBusinessComponent bc = new FixtimeMeasExtrTimerReqBC(context);
                // bc.action();
                try {
                    IBusinessComponent bc = new FixtimeMeasExtrTimerReqBC(context);
                    bc.action();
                } catch (EscapeBusinessComponentException e) {
                    resMsg.setStat(ResStopScdul.STAT_NORMAL);
                    throw e;
                }
                // CWK2-0010 SP 修正終了

                // 定時計測スケジュール更新
                updateFixtimeMeasScdul(conn, reqMsg);
            }

            // 応答電文編集
            resMsg.setStat(ResStopScdul.STAT_NORMAL);   // 「正常」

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
     * @param teijiScheId 定時計測採取スケジュールID
     * @return エラーログに出力するメッセージID、定時計測採取スケジュール停止応答
     *          のステータス
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private String[] checkFixtimeMeasScdul(DBConnection conn, long teijiScheId) throws SQLException {

        SelectClause selClause = new SelectClause();
        selClause.column("A_STATUS");           // 状態フラグ

        WhereClause where = new WhereClause();
        where.longColumn("A_TEIJI_SCHE_ID").equal(teijiScheId);

        HintClause hint = new HintClause();
        hint.setComment(DBUtil.createSelHintComment(PG_NAME));

        Iterator it = SimpleSQLExecuter.select(conn, "E_TEIIJ_TIME_LINE", selClause,
                                               where, new OrderByClause(), hint).iterator();

        if (!it.hasNext()) {
            // エラー「定時計測スケジュールIDが不正」
            return new String[]{MSG_NO_SCDUL_ID, ResStopScdul.STAT_ILLEGAL_SCHE_ID};
        }

        // 状態フラグ取得
        int status = ((BigDecimal)((HashMap)it.next()).get("A_STATUS")).intValue();
        if (status == StatusFlgConstants.FIN) {
            // エラー「既に記録完了状態」
            return new String[]{MSG_COMPLETED, ResStopScdul.STAT_COMPLETED};
        }

        return null;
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

        SelectClause selClause = new SelectClause();
        selClause.column("A_STATUS");           // 状態フラグ

        WhereClause where = new WhereClause();
        where.longColumn("A_TEIJI_SCHE_ID").equal(teijiScheId);

        HintClause hint = new HintClause();
        hint.setComment(DBUtil.createSelHintComment(PG_NAME));

        Iterator it = SimpleSQLExecuter.select(conn, "E_TEIIJ_TIME_LINE", selClause,
                                               where, new OrderByClause(), hint).iterator();

        return ((BigDecimal)((HashMap)it.next()).get("A_STATUS")).intValue();

    }

    /**
     * <p>[概 要] 定時計測スケジュールテーブルを「記録完了」に更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param reqMsg 定時計測採取スケジュール停止要求
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void updateFixtimeMeasScdul(DBConnection conn, ReqStopScdul reqMsg)
                                                throws SQLException {

        UpdateClause updClause = new UpdateClause();

        updClause.timestampColumn("A_SCHE_STOP_MDT").setSysdate();
        updClause.stringColumn("A_SCHE_SET_ID").setValue(reqMsg.getUserId());
        updClause.stringColumn("A_SCHE_SET_MDT").setValue(reqMsg.getUserName());
        // スケジュール設定日時に現在日時の設定を追加
        updClause.timestampColumn("A_SCHE_MDT").setSysdate();
        updClause.intColumn("A_STATUS").setValue(StatusFlgConstants.FIN);
        updClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();
        updClause.stringColumn("A_REC_UPDATE_ID").setValue(reqMsg.getUserId());

        WhereClause where = new WhereClause();
        where.longColumn("A_TEIJI_SCHE_ID").equal(Long.parseLong(reqMsg.getTeijiScheId()));

        HintClause hint = new HintClause();
        hint.setComment(DBUtil.createUpdHintComment(PG_NAME));

        SimpleSQLExecuter.update(conn, "E_TEIIJ_TIME_LINE", updClause, where, hint, true);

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
 * $Log: FixtimeMeasExtrScdulStopReqBC.java,v $
 * Revision 1.2  2017/05/18 08:16:01  h-lee
 * III-V1-5-1 変更 コーディング完了
 *
 */
