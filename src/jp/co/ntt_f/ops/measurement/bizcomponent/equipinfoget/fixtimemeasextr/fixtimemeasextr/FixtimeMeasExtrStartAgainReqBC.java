package jp.co.ntt_f.ops.measurement.bizcomponent.equipinfoget.fixtimemeasextr.fixtimemeasextr;

import java.sql.SQLException;
import java.util.Date;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.eis.IEisMessage;
// CWK2-0031MA 削除開始
//import jp.co.ntt_f.ops.base.services.timer.ITimeSpan;
//import jp.co.ntt_f.ops.base.services.timer.SimpleTimeSpan;
// CWK2-0031MA 削除終了
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.UpdateClause;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.common.constants.JyotaiSbtFlgConstants;
import jp.co.ntt_f.ops.measurement.bizcomponent.base.AbstractMeasurementBusinessComponent;
import jp.co.ntt_f.ops.message.eis.node.FixtimeMeasExtrStartAgainReqBO;

/**
 * <p>[概 要] 定時計測採取開始再要求処理を実行するクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2005/11/28 CWK2-0130 PT 対応。
 *            2006/08/08 CWK2-0031 MA 対応。
 *            2006/09/29 CWK2-0036 PT3 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 藤本 薫
 * @author 2006/08/08 野崎 啓史 CWK2-0031 MA 故障対応
 * @author 2006/09/29 野崎 啓史 CWK2-0036 PT3 故障対応
 */
public final class FixtimeMeasExtrStartAgainReqBC extends AbstractMeasurementBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: FixtimeMeasExtrStartAgainReqBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = FixtimeMeasExtrConstants.FUNCTION_NAME_AGAIN;

    /**
     * プログラム名です。
     */
    private static final String PG_NAME = "FixtimeMeasExtrStartAgainReqBC";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public FixtimeMeasExtrStartAgainReqBC() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] コンテキストを指定してインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    public FixtimeMeasExtrStartAgainReqBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] 定時計測採取開始再要求処理を実行します。</p>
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

            // 定時計測採取開始再要求電文取得
            FixtimeMeasExtrStartAgainReqBO recvBO = (FixtimeMeasExtrStartAgainReqBO)
                                                     context.get(IEisMessage.RECEIVED_MESSAGE_KEY);

            // 起動開始時間を取得
            Date startTime = FixtimeMeasExtrUtil.calcStartTime(conn, recvBO.getScheStrtMdt().getValue());

            // タイマ再開始要求作成
            TimerStartReqBO reqBO = new TimerStartReqBO();
            reqBO.setOpcSbtCd(recvBO.getOpcSbtCd().getValue());
            reqBO.setUserId(recvBO.getUserId());
            reqBO.setReqDiv(TimerStartReqBO.REQDIV_CHG);
            reqBO.setTeijiScheId(recvBO.getTeijiScheId().getValue());
            reqBO.setStartTime(startTime);

            // タイマ管理機能へ開始再要求を登録
            // CWK2-0031MA 修正開始
            // ITimeSpan timeSpan = new SimpleTimeSpan(0, 0, 0, (int)recvBO.getScheExe().getValue());
            // String scheTaskId = FixtimeMeasExtrUtil.schedule(conn, new FixtimeMeasExtrTimeoutBT(), reqBO, timeSpan);
            String scheTaskId = FixtimeMeasExtrUtil.schedule(conn, new FixtimeMeasExtrTimeoutBT(),
                    reqBO, (int)recvBO.getScheExe().getValue());
            // CWK2-0031MA 修正終了

            // タスクIDを定時計測スケジュールに設定
            FixtimeMeasScdulBO scdulBO = new FixtimeMeasScdulBO();
            scdulBO.setScheTaskId(scheTaskId);
            scdulBO.setUserId(FixtimeMeasExtrUtil.getRecUpdateId(recvBO.getPersonalUserId().getValue()));
            scdulBO.setTeijiScheId(recvBO.getTeijiScheId().getValue());
            FixtimeMeasScdulUpdDAO updDAO = new FixtimeMeasScdulUpdDAO(recvBO.getUserId());
            updDAO.update(conn, scdulBO, true);

            // CWK2-0036PT3 削除開始
            //// 定時計測要求管理更新
            //updateFixtimeMeasReqManage(conn, recvBO);
            // CWK2-0036PT3 削除終了

        } catch (SQLException e) {
            // データベースアクセスエラー
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }

    /**
     * <p>[概 要] 定時計測要求管理テーブルを更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param recvBO 定時計測採取開始再要求電文
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void updateFixtimeMeasReqManage(DBConnection conn, FixtimeMeasExtrStartAgainReqBO recvBO)
                                                                        throws SQLException {

        UpdateClause updClause = new UpdateClause();

        updClause.intColumn("A_JYOTAISBT_FLG").setValue(JyotaiSbtFlgConstants.FIN);
        updClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();
        updClause.stringColumn("A_REC_UPDATE_ID").setValue(FixtimeMeasExtrUtil.getRecUpdateId(recvBO.getUserId()));

        WhereClause where = new WhereClause();
        where.longColumn("A_TEIJI_SCHE_ID").equal(recvBO.getTeijiScheId().getValue());

        HintClause hint = new HintClause();
        hint.setComment(DBUtil.createUpdHintComment(PG_NAME));

        SimpleSQLExecuter.update(conn, "E_TEIIJ_REQ", updClause, where, hint, true);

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
 * $Log: FixtimeMeasExtrStartAgainReqBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
