package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.alarmanalyze.comalarmanalyze;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] MURE通信異常・基板異常警報の共有判定永続化クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2005/11/17 CWK2-0345 対応。</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 山中 泉
 */
final class MureCommTrblBaseTrblAlarmComJudgeDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MureCommTrblBaseTrblAlarmComJudgeDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 処理名です。
     */
    private static final String FUNCTION_NAME = "MURE通信異常・基板異常警報の共有判定処理";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("INDEX(E_KIKIBILL E_KIKIBILL_N1)",
                    "MureCommTrblBaseTrblAlarmComJudgeDAO");

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(MureCommTrblBaseTrblAlarmComJudgeDAO.class);

    /**
     * SQLです。
     */
    private static final String SQL = "SELECT "

        + HINT
        + "        A_BILL_ID,"
        + "        A_SITEN_CD,"
        + "        A_EIGYO_CD,"
        + "        A_SC_CD"
        + "   FROM E_KIKIBILL"
        + "  WHERE A_BILL_ID IN (SELECT /*+ INDEX(CENTER E_CENTER_DIV_N4) INDEX(XFER E_XFER_N4) */"
        + "                             XFER.A_BILL_ID"
        + "                        FROM E_CENTER_DIV CENTER,"
        + "                             E_XFER XFER"
        + "                       WHERE CENTER.A_CENTER_DIV_ID = ?"
        + "                         AND CENTER.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON
        + "                         AND XFER.A_CENTER_DIV_ID = CENTER.A_CENTER_DIV_ID"
        + "                         AND XFER.A_BILL_ID != CENTER.A_BILL_ID"
        + "                         AND XFER.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON

        + "                       UNION"
        + "                      SELECT /*+ INDEX(CENTER E_CENTER_DIV_N4) INDEX(UNIT E_XFERUNIT_N4) */"
        + "                             UNIT.A_BILL_ID"
        + "                        FROM E_CENTER_DIV CENTER,"
        + "                             E_XFERUNIT UNIT"
        + "                       WHERE CENTER.A_CENTER_DIV_ID = ?"
        + "                         AND CENTER.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON
        + "                         AND UNIT.A_CENTER_DIV_ID = CENTER.A_CENTER_DIV_ID"
        + "                         AND UNIT.A_BILL_ID != CENTER.A_BILL_ID"
        + "                         AND UNIT.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON

        + "                       UNION"
        + "                      SELECT /*+ INDEX(CENTER E_CENTER_DIV_N4) INDEX(XFER E_XFER_N1)"
        + "                                 INDEX(SOTI E_SOTI_N14) */"
        + "                             SOTI.A_BILL_ID"
        + "                        FROM E_CENTER_DIV CENTER,"
        + "                             E_XFER XFER,"
        + "                             E_SOTI SOTI"
        + "                       WHERE CENTER.A_CENTER_DIV_ID = ?"
        + "                         AND CENTER.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON
        + "                         AND XFER.A_CENTER_DIV_ID = CENTER.A_CENTER_DIV_ID"
        + "                         AND XFER.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON
        + "                         AND SOTI.A_XFER_ID = XFER.A_XFER_ID"
        + "                         AND SOTI.A_BILL_ID != CENTER.A_BILL_ID"
        + "                         AND SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + ")"
        + "    AND A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public MureCommTrblBaseTrblAlarmComJudgeDAO(String userId) {

        super(FUNCTION_NAME, userId);
    }

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return SQL 実行するSQL
     */
    protected String createSql(IBusinessObject bo) {

        return SQL;
    }

    /**
     * <p>[概 要] SQLのパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ps パラメタを設定するプリペアドステートメント
     * @param bo ビジネスオブジェクト
     * @return パラメタが設定されたプリペアドステートメント
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected PreparedStatement setParameter(PreparedStatement ps, IBusinessObject bo)
                    throws SQLException {

        MureCommTrblBaseTrblAlarmComJudgeBO paramBo = (MureCommTrblBaseTrblAlarmComJudgeBO) bo;
        int index = 0;

        // パターン１
        ps.setString(++index, paramBo.getCenterDivId()); //センタ接続装置ID
        // パターン２
        ps.setString(++index, paramBo.getCenterDivId()); //センタ接続装置ID
        // パターン３
        ps.setString(++index, paramBo.getCenterDivId()); //センタ接続装置ID

        return ps;
    }

    /**
     * <p>[概 要] SQL実行結果を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rs 実行結果
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected List getResult(ResultSet rs) throws SQLException {

        ArrayList list = new ArrayList();
        if (rs != null) {
            while (rs.next()) {
                MureCommTrblBaseTrblAlarmComJudgeBO row = new MureCommTrblBaseTrblAlarmComJudgeBO();
                row.setBillId(rs.getString("A_BILL_ID")); //ビルID
                row.setSitenCd(rs.getInt("A_SITEN_CD")); //ブロック支店CD
                row.setEigyoCd(rs.getInt("A_EIGYO_CD")); //県域支店CD
                row.setScCd(rs.getInt("A_SC_CD")); //サービスセンタCD
                list.add(row);
            }
        }
        return list;
    }
}

/*
 * $Log: MureCommTrblBaseTrblAlarmComJudgeDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */