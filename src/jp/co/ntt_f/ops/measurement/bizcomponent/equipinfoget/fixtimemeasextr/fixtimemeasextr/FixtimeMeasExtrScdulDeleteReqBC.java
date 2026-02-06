package jp.co.ntt_f.ops.measurement.bizcomponent.equipinfoget.fixtimemeasextr.fixtimemeasextr;

import java.math.BigDecimal;
import java.sql.SQLException;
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
import jp.co.ntt_f.ops.base.util.db.OrderByClause;
import jp.co.ntt_f.ops.base.util.db.SelectClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.StatusFlgConstants;
// III-V1-5-1 追加行
import jp.co.ntt_f.ops.common.util.db.OperatingSiteStateManager;
import jp.co.ntt_f.ops.measurement.bizcomponent.base.AbstractMeasurementBusinessComponent;
import jp.co.ntt_f.ops.measurement.rmi.equipinfoget.ReqDeleteScdul;
import jp.co.ntt_f.ops.measurement.rmi.equipinfoget.ResDeleteScdul;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 定時計測採取スケジュール削除要求処理を実行するクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2006/04/05 CWK2-0010 SP 対応。<br>
 *            2006/08/16 CWK2-0012 FC2, CWK2-0017 FC2 対応。<br>
 *            2012/04/19 故障管理ID:0001408 対応。<br>
 *            2012/06/27 故障管理ID:0001408-2 対応。<br>
 *            2017/05/18 III-V1-5-1 変更。</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.3 $</p>
 * @author 藤本 薫
 * @author 2006/04/05 野崎 啓史 CWK2-0010 SP 機能改善
 * @author 2006/08/16 野崎 啓史 CWK2-0012 FC2, CWK2-0017 FC2 故障対応
 * @author 2012/04/19 舘洞 道雄 故障管理ID:0001408 対応
 * @author 2012/06/27 舘洞 道雄 故障管理ID:0001408-2 対応
 * @author 2017/05/18 李 恵真 III-V1-5-1 変更
 */
public final class FixtimeMeasExtrScdulDeleteReqBC extends AbstractMeasurementBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: FixtimeMeasExtrScdulDeleteReqBC.java,v 1.3 2017/06/13 08:34:54 h-lee Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = FixtimeMeasExtrConstants.FUNCTION_NAME_DELETE;

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
            = MessageHandlerUtil.getMessageHandlingHelper(FixtimeMeasExtrScdulDeleteReqBC.class);

    /**
     * プログラム名です。
     */
    private static final String PG_NAME = "FixtimeMeasExtrScdulDeleteReqBC";

    /**
     * 定時計測スケジュールIDが存在しない時のメッセージIDです。
     */
    private static final String MSG_NO_SCDUL_ID = "LC04003";

    /**
     * 現在記録中の時のメッセージIDです。
     */
    private static final String MSG_RECORDING = "LC04008";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public FixtimeMeasExtrScdulDeleteReqBC() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] コンテキストを指定してインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    public FixtimeMeasExtrScdulDeleteReqBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] 定時計測採取スケジュール削除要求処理を実行します。</p>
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

            // 定時計測採取スケジュール削除要求を取得
            ReqDeleteScdul reqMsg = (ReqDeleteScdul)context.get(IRmiMessage.REQUEST_MESSAGE_KEY);

            // 定時計測採取スケジュール削除応答を取得
            ResDeleteScdul resMsg = (ResDeleteScdul)context.get(IRmiMessage.RESPONSE_MESSAGE_KEY);

            // III-V1-5-1 変更開始
            //// 激甚状態チェック
            //if (FixtimeMeasExtrUtil.isChangeGekijin(conn, Integer.parseInt(reqMsg.getOpcSbtCd()))) {
            //// 激甚切替／切戻中の場合
            // 自サーバが運用中サイトサーバであるかをチェック
            if (!OperatingSiteStateManager.isOperatingSite(conn)) {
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
                // CWK2-0012,0017FC2 修正開始
                //FixtimeMeasExtrLogUtil.writeErrorLog(FUNCTION_NAME, reqMsg.getUserId(), errCd[0]);
                FixtimeMeasExtrLogUtil.writeInfoLog(FUNCTION_NAME, reqMsg.getUserId(), errCd[0]);
                // CWK2-0012,0017FC2 修正終了
                // 定時計測採取スケジュール削除応答のステータスを設定
                resMsg.setStat(errCd[1]);
                throw new EscapeBusinessComponentException();
            }

            // 状態フラグ取得
            int status = getStatus(conn, teijiScheId);
            if (status == StatusFlgConstants.YET) {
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
                    // 故障管理ID:0001408-2 修正開始
                    //resMsg.setStat(ResDeleteScdul.STAT_NORMAL);
                    resMsg.setStat(ResDeleteScdul.STAT_ABORTED);
                    // 故障管理ID:0001408-2 修正終了
                    throw e;
                }
                // CWK2-0010 SP 修正終了

            }

            // 定時計測スケジュール関連のテーブルから削除
            deleteFixtimeMeas(conn, teijiScheId);

            // 応答電文編集
            resMsg.setStat(ResDeleteScdul.STAT_NORMAL);  // 「正常」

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
     * @return エラーログに出力するメッセージID、定時計測採取スケジュール削除応答
     *          のステータス
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private String[] checkFixtimeMeasScdul(DBConnection conn, long teijiScheId) throws SQLException {

        SelectClause selClause = new SelectClause();
        selClause.column("A_STATUS");           // 状態フラグ

        WhereClause where = new WhereClause();
        where.longColumn("A_TEIJI_SCHE_ID").equal(teijiScheId);

        HintClause hint = new HintClause();
        // 故障管理ID:0001408 追加行
        hint.setAccessPath("INDEX(E_TEIIJ_TIME_LINE E_TEIIJ_TIME_LINE_P)");
        hint.setComment(DBUtil.createSelHintComment(PG_NAME));

        Iterator it = SimpleSQLExecuter.select(conn, "E_TEIIJ_TIME_LINE", selClause,
                                               where, new OrderByClause(), hint).iterator();

        if (!it.hasNext()) {
            // 故障管理ID:0001408-2 修正開始
            // エラー「定時計測スケジュールIDが存在しない」 ※応答は「正常」
            //return new String[]{MSG_NO_SCDUL_ID, ResDeleteScdul.STAT_NORMAL};
            // エラー「定時計測スケジュールIDが存在しない」
            return new String[]{MSG_NO_SCDUL_ID, ResDeleteScdul.STAT_ILLEGAL_SCHE_ID};
            // 故障管理ID:0001408-2 修正終了
        }

        // 状態フラグ取得
        int status = ((BigDecimal)((HashMap)it.next()).get("A_STATUS")).intValue();
        if (status == StatusFlgConstants.MID) {
            // エラー「既に記録完了状態」
            return new String[]{MSG_RECORDING, ResDeleteScdul.STAT_RECORDING};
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
        // 故障管理ID:0001408 追加行
        hint.setAccessPath("INDEX(E_TEIIJ_TIME_LINE E_TEIIJ_TIME_LINE_P)");
        hint.setComment(DBUtil.createSelHintComment(PG_NAME));

        Iterator it = SimpleSQLExecuter.select(conn, "E_TEIIJ_TIME_LINE", selClause,
                                               where, new OrderByClause(), hint).iterator();

        return ((BigDecimal)((HashMap)it.next()).get("A_STATUS")).intValue();

    }

    /**
     * <p>[概 要] 定時計測スケジュール関連のテーブルを削除します。</p>
     * <p>[詳 細] 定時計測値、定時計測端子、定時計測スケジュール変更履歴、定時計測スケジュール詳細、
     *            定時計測要求管理、定時計測スケジュールの順で削除します。</p>
     * <p>[備 考] 定時計測値テーブルのみ、定時計測端子IDを条件に削除します。</p>
     * @param conn DBコネクション
     * @param teijiScheId 定時計測スケジュールID
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void deleteFixtimeMeas(DBConnection conn, long teijiScheId) throws SQLException {

        // 削除条件
        WhereClause where = new WhereClause();
        where.longColumn("A_TEIJI_SCHE_ID").equal(teijiScheId);

        // 定時計測端子テーブルから定時計測端子IDを取得
        SelectClause selClause = new SelectClause();
        selClause.column("A_TEIJI_KEISOKU_TERM_ID");
        HintClause selHint = new HintClause();
        // 故障管理ID:0001408 追加行
        selHint.setAccessPath("INDEX(E_TEIJI_TANSI E_TEIJI_TANSI_N1)");
        selHint.setComment(DBUtil.createSelHintComment(PG_NAME));
        List list = (List)SimpleSQLExecuter.select(conn, "E_TEIJI_TANSI", selClause, where, selHint);

        HintClause hint = new HintClause();
        hint.setComment(DBUtil.createDelHintComment(PG_NAME));

        if (!list.isEmpty()) {
            // 定時計測端子IDのリスト
            long[] teijiKeisokuTermId = new long[list.size()];
            for (int i = 0; i < list.size(); i++) {
                teijiKeisokuTermId[i] = ((BigDecimal)
                                    ((HashMap)list.get(i)).get("A_TEIJI_KEISOKU_TERM_ID")).longValue();
            }

            WhereClause whereTermId = new WhereClause();
            whereTermId.longColumn("A_TEIJI_KEISOKU_TERM_ID").in(teijiKeisokuTermId);

            // 故障管理ID:0001408 追加行
            hint.setAccessPath("INDEX(E_TEIJI_VAL E_TEIJI_VAL_N1)");
            // 定時計測値
            SimpleSQLExecuter.delete(conn, "E_TEIJI_VAL", whereTermId, hint);

            // 故障管理ID:0001408 追加行
            hint.setAccessPath("INDEX(E_TEIJI_TANSI E_TEIJI_TANSI_N1)");
            // 定時計測端子
            SimpleSQLExecuter.delete(conn, "E_TEIJI_TANSI", where, hint);
        }

        // 故障管理ID:0001408 追加行
        hint.setAccessPath("INDEX(E_TEIIJ_TIME_LINE_R E_TEIIJ_TIME_LINE_R_N1)");
        // 定時計測スケジュール変更履歴
        SimpleSQLExecuter.delete(conn, "E_TEIIJ_TIME_LINE_R", where, hint);
        // 故障管理ID:0001408 追加行
        hint.setAccessPath("INDEX(E_TEIIJ_TIME_LINE_S E_TEIIJ_TIME_LINE_S_N1)");
        // 定時計測スケジュール詳細
        SimpleSQLExecuter.delete(conn, "E_TEIIJ_TIME_LINE_S", where, hint);
        // 故障管理ID:0001408 追加行
        hint.setAccessPath("INDEX(E_TEIIJ_REQ E_TEIIJ_REQ_N1)");
        // 定時計測要求管理
        SimpleSQLExecuter.delete(conn, "E_TEIIJ_REQ", where, hint);
        // 故障管理ID:0001408 追加行
        hint.setAccessPath("INDEX(E_TEIIJ_TIME_LINE E_TEIIJ_TIME_LINE_P)");
        // 定時計測スケジュール
        SimpleSQLExecuter.delete(conn, "E_TEIIJ_TIME_LINE", where, hint);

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
 * $Log: FixtimeMeasExtrScdulDeleteReqBC.java,v $
 * Revision 1.3  2017/06/13 08:34:54  h-lee
 * III-V1-5-1 変更CDレビュー反映（1. if文スペース追加)
 *
 */
