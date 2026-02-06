package jp.co.ntt_f.ops.measurement.bizcomponent.equipinfoget.fixtimemeasextr.fixtimemeasextr;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 定時計測要求ID情報取得クラスです。</p>
 * <p>[詳 細] 計測情報を取得するSQLを発行します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/3/9 CWK2-0305PT 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 藤本 薫
 * @author 2006/3/9 藤本 薫 CWK2-0305PT バグ修正
 */
final class FixtimeMeasReqIdGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: FixtimeMeasReqIdGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
          = MessageHandlerUtil.getMessageHandlingHelper(FixtimeMeasReqIdGetDAO.class);

    /**
     * 実行機能名（処理名）です。
     */
    private static final String FUNCTION_NAME = "定時計測要求ID情報取得";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "FixtimeMeasReqIdGetDAO");

    /**
     * SQLです。
     */
    private static final String SQL =
                    "SELECT "
                    + HINT
                    + " DISTINCT"
                    // CWK2-0305PT 修正開始
                    // +   " TR.A_TEIJI_YOUKYU_ID"          // 定時計測要求ID
                    // +   ", X.A_CENTER_DIV_ID"            // センタ接続装置ID
                    // + " FROM"
                    // +   " E_TEIIJ_REQ TR"                // 定時計測要求管理
                    // +   ", E_TEIIJ_TIME_LINE_S TS"       // 定時計測スケジュール詳細
                    // +   ", E_SOTI S"                     // 監視装置
                    // +   ", E_XFER X"                     // 情報転送装置
                    // + " WHERE"
                    // +   " TR.A_TEIJI_SCHE_ID = ?"
                    // +   " AND"
                    // +   " TR.A_JYOTAISBT_FLG = ?"
                    // +   " AND"
                    // +   " TS.A_TEIJI_SCHE_ID = TR.A_TEIJI_SCHE_ID"
                    // +   " AND"
                    // +   " TS.A_YOKYU_POS_FLG = ?"
                    // +   " AND"
                    // +   " S.A_SOTI_ID = TS.A_SOTI_ID"
                    // +   " AND"
                    // +   " S.A_GENYOU_FLG = ?"
                    // +   " AND"
                    // +   " S.A_SOTI_IF_CD <> ?"
                    // +   " AND"
                    // +   " X.A_XFER_ID = S.A_XFER_ID"
                    // +   " AND"
                    // +   " X.A_GENYOU_FLG = ?";

                    +   " A_TEIJI_YOUKYU_ID"          // 定時計測要求ID
                    +   ", A_CENTER_DIV_ID"            // センタ接続装置ID
                    + " FROM"
                    +   " E_TEIIJ_REQ"                // 定時計測要求管理
                    + " WHERE"
                    +   " A_TEIJI_SCHE_ID = ?"
                    +   " AND"
                    +   " A_JYOTAISBT_FLG = ?";
                    // CWK2-0305PT 修正終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public FixtimeMeasReqIdGetDAO(String userId) {
        super(FUNCTION_NAME, userId);
    }

    /**
     * <p>[概 要] SQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 電文送信処理で、センタ接続装置、情報転送装置ごとに処理を行うため、
     *            センタ接続装置、情報転送装置の順でソートします。</p>
     * @param bo ビジネスオブジェクト
     * @return SQL文
     */
    protected String createSql(IBusinessObject bo) {
        return SQL;
    }

    /**
     * <p>[概 要] SQLのパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ps PreparedStatementオブジェクト
     * @param bo ビジネスオブジェクト
     * @return PreparedStatementオブジェクト
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected PreparedStatement setParameter(PreparedStatement ps, IBusinessObject bo) throws SQLException {

        // 定時計測要求ID情報
        FixtimeMeasReqIdGetBO condBO = (FixtimeMeasReqIdGetBO)bo;

        int index = 1;
        ps.setLong(index++, condBO.getTeijiScheId());
        ps.setInt(index++, condBO.getJyotaisbtFlg());
        // CWK2-0305PT 削除開始
        // ps.setInt(index++, condBO.getYokyuPosFlg());
        // ps.setInt(index++, condBO.getGenyouFlg());
        // ps.setInt(index++, condBO.getSotiIfCd());
        // ps.setInt(index++, condBO.getGenyouFlg());
        // CWK2-0305PT 削除終了

        return ps;
    }

    /**
     * <p>[概 要] SQL実行結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rs ResultSetオブジェクト
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected List getResult(ResultSet rs) throws SQLException {

        List list = new ArrayList();

        while (rs.next()) {
            FixtimeMeasReqIdGetBO record = new FixtimeMeasReqIdGetBO();
            record.setTeijiYoukyuId(rs.getLong("A_TEIJI_YOUKYU_ID"));
            record.setCenterDivId(rs.getString("A_CENTER_DIV_ID"));
            list.add(record);
        }

        return list;
    }

}

/*
 * $Log: FixtimeMeasReqIdGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
