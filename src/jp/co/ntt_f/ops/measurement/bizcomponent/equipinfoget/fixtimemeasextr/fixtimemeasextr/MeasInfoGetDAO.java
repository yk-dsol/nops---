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
 * <p>[概 要] 計測情報取得クラスです。</p>
 * <p>[詳 細] 計測情報を取得するSQLを発行します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 藤本 薫
 */
final class MeasInfoGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MeasInfoGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
            = MessageHandlerUtil.getMessageHandlingHelper(MeasInfoGetDAO.class);

    /**
     * 実行機能名（処理名）です。
     */
    private static final String FUNCTION_NAME = "計測情報取得";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("INDEX(K E_KEISOKU_N2)", "MeasInfoGetDAO");

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public MeasInfoGetDAO(String userId) {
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

        MeasInfoGetBO condBO = (MeasInfoGetBO)bo;

        StringBuffer sql = new StringBuffer();
        sql.append("SELECT ");
        sql.append(HINT);
        sql.append(" K.A_TEIKAKU");                         // 定格容量値
        sql.append(", K.A_KEISOKU_NO");                     // 計測端子番号
        sql.append(", K.A_HOSEI");                          // 補正値
        sql.append(", K.A_BAIRITU");                        // 倍率
        sql.append(", KN.A_KEISOKU_NM");                    // 計測内容名称
        sql.append(", KT.A_KEISOKUTANI_NM");                // 計測単位名称
        sql.append(" FROM");
        sql.append(" E_KEISOKU K");                         // 計測
        sql.append(", E_KEISOKUNAIYO KN");                  // 計測内容
        sql.append(", E_KEISOKU_TANI KT");                  // 計測単位
        sql.append(" WHERE");
        if (condBO.getXferId() != null) {
            sql.append(" K.A_XFER_ID = ?");
            sql.append(" AND");
        }
        sql.append(" K.A_SOTI_ID = ?");
        sql.append(" AND");
        sql.append(" K.A_KEISOKU_CD = ?");
        sql.append(" AND");
        sql.append(" K.A_KEISOKUTANI_CD = ?");
        sql.append(" AND");
        sql.append(" KN.A_KEISOKU_CD(+) = K.A_KEISOKU_CD");
        sql.append(" AND");
        sql.append(" KT.A_KEISOKUTANI_CD(+) = K.A_KEISOKUTANI_CD");

        return sql.toString();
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

        // 計測情報
        MeasInfoGetBO condBO = (MeasInfoGetBO)bo;

        int index = 1;
        if (condBO.getXferId() != null) {
            ps.setString(index++, condBO.getXferId());
        }
        ps.setString(index++, condBO.getSotiId());
        ps.setLong(index++, condBO.getKeisokuCd());
        ps.setLong(index++, condBO.getKeisokutaniCd());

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

        // 取得件数は１件のみ
        if (rs.next()) {
            MeasInfoGetBO record = new MeasInfoGetBO();
            record.setTeikaku(rs.getBigDecimal("A_TEIKAKU"));
            record.setKeisokuNo(rs.getInt("A_KEISOKU_NO"));
            record.setHosei(rs.getBigDecimal("A_HOSEI"));
            record.setBairitu(rs.getBigDecimal("A_BAIRITU"));
            record.setKeisokuNm(rs.getString("A_KEISOKU_NM"));
            record.setKeisokutaniNm(rs.getString("A_KEISOKUTANI_NM"));
            list.add(record);
        }

        return list;
    }

}

/*
 * $Log: MeasInfoGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
