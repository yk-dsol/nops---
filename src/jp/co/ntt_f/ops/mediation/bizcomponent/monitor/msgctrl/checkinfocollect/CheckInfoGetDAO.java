package jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.checkinfocollect;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 診断情報取得クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry1.3.7</p>
 * <p>[履 歴] 2006/5/29 CWK2-0306 SI4 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 藤本 薫
 * @author 2006/5/29 野崎 啓史 CWK2-0306 SI4 バグ修正
 */
final class CheckInfoGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CheckInfoGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "診断情報取得";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "CheckInfoGetDAO");

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(CheckInfoGetDAO.class);

    /**
     * SELECT文のリストです。
     */
    private static final String SQL =
                    "SELECT "
                    + HINT
                    + " S.A_SOTI_ID"
                    + ", SI.A_ENSKN_ID"
                    + ", SI.A_SHINDAN_G"
                    + ", SI.A_SIKIBETU_FLG"
                    + ", SI.A_TIME"
                    // CWK2-0306SI4 追加開始
                    + ", SI.A_SOUCHI_NO"
                    + ", SI.A_KO_SOTI_ID"
                    + ", SI.A_KO_SOTI_RID"
                    // CWK2-0306SI4 追加終了
                    + " FROM"
                    + " E_SOTI S"
                    + ", E_SINDAN SI"
                    + " WHERE"
                    + " S.A_SOTI_ID = ?"
                    + " AND"
                    + " S.A_GENYOU_FLG = ?"
                    + " AND"
                    + " SI.A_SOTI_ID = S.A_SOTI_ID"
                    + " AND"
                    + " SI.A_SERIAL_CH_NO = S.A_SERIAL_CH_NO"
                    + " AND"
                    + " SI.A_TEXT_NO = 1"
                    + " AND"
                    + " SI.A_SINDAN2 IS NULL"
                    + " AND"
                    + " SI.A_TIME < SYSDATE"
                    + " AND"
                    + " SI.A_TIME >= SYSDATE - 10 / (24 * 60)";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public CheckInfoGetDAO(String userId) {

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

        CheckInfoGetBO condBO = (CheckInfoGetBO) bo;

        int i = 1;
        ps.setString(i++, condBO.getSotiId());
        ps.setInt(i++, GenyouFlgConstants.FLAG_ON);

        return ps;
    }

    /**
     * <p>[概 要] SQL実行結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rs 実行結果
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected List getResult(ResultSet rs) throws SQLException {

        ArrayList lst = new ArrayList();
        ResultSetWrap rsWrap = new ResultSetWrap(rs);

        if (rs.next()) {
            CheckInfoGetBO record = new CheckInfoGetBO();
            record.setSotiId(rs.getString("A_SOTI_ID"));
            record.setEnsknId(rsWrap.getLongNull("A_ENSKN_ID"));
            record.setShindanG(rs.getString("A_SHINDAN_G"));
            record.setSikibetuFlg(rs.getInt("A_SIKIBETU_FLG"));
            record.setTime(rs.getTimestamp("A_TIME"));
            // CWK2-0306SI4 追加開始
            record.setSouchiNo(rs.getString("A_SOUCHI_NO"));
            record.setKoSotiId(rs.getString("A_KO_SOTI_ID"));
            record.setKoSotiRid(rsWrap.getLongNull("A_KO_SOTI_RID"));
            // CWK2-0306SI4 追加終了
            lst.add(record);
        }

        return lst;
    }

}

/*
 * $Log: CheckInfoGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */