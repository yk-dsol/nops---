package jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.dayreptmeasinfo;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 計測情報の取得永続化クラススです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2005/12/05 CWK2-0265PT 対応。</p>
 *  * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 長野 初美
 */
final class MeasInfoGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MeasInfoGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("USE_NL(K,T) INDEX(K E_KEISOKU_N2)",
                    "MeasInfoGetDAO");

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(MeasInfoGetDAO.class);

    /**
     * 計測端子種別NULLの場合の値です。
     */
    private static final int INIT_KEISOKUTANSISBT_CD = 1;

    /**
     * 極性NULLの場合の値です。
     */
    private static final String INIT_KYOKUSEI = "0";

    /**
     * 補正値NULLの場合の値です。
     */
    private static final int INIT_HOSEI = 0;

    /**
     * 実行機能名（処理名）です。
     */
    private static final String FUNCTION_NAME = "計測情報の取得";

    /**
     * SQL です。
     */
    private static final String SQL = "SELECT "
                    + HINT
                    + " K.A_SOTI_ID"                      // 監視装置 ID
                    + ", K.A_KEISOKU_NO"                  // 計測端子番号
                    + ", NVL(K.A_KEISOKUTANSISBT_CD, ?) A_KEISOKUTANSISBT_CD" // 計測端子種別 CD
                    + ", NVL(K.A_HOSEI, ?) A_HOSEI"       // 補正値
                    + ", K.A_BAIRITU"                     // 倍率
                    + ", NVL(T.A_KYOKUSEI, ?) A_KYOKUSEI" // 極性
                    + " FROM"
                    + " E_KEISOKU K"                      // 計測
                    + ", E_KEISOKU_TANI T"                // 計測単位
                    + " WHERE"
                    + " K.A_XFER_ID = ?"                  // 情報転送装置 ID が合致
                    + " AND"
                    // 計測単位と計測を結合
                    + " T.A_KEISOKUTANI_CD (+) = K.A_KEISOKUTANI_CD"
                    + " ORDER BY"
                    + " K.A_KEISOKU_NO"
                    + ", K.A_SOTI_ID";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザ ID
     */
    public MeasInfoGetDAO(String userId) {
        super(FUNCTION_NAME, userId);
    }

    /**
     * <p>[概 要] 実行する SQL を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return SQL 実行する SQL
     */
    protected String createSql(IBusinessObject bo) {
        return SQL;
    }

    /**
     * <p>[概 要] SQL のパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ps パラメタを設定するプリペアドステートメント
     * @param bo ビジネスオブジェクト
     * @return パラメタが設定されたプリペアドステートメント
     * @throws SQLException データベースアクセスエラーが発生した場合
      */
    protected PreparedStatement setParameter(PreparedStatement ps,
                    IBusinessObject bo) throws SQLException {

        MeasInfoGetBO paramBO = (MeasInfoGetBO) bo;

        int i = 0;
        ps.setInt(++i, INIT_KEISOKUTANSISBT_CD);     // 計測端子種別ＣＤ
        ps.setInt(++i, INIT_HOSEI);                  // 補正値
        ps.setString(++i, INIT_KYOKUSEI);            // 極性
        ps.setString(++i, paramBO.getXferId());      // 情報転送装置ＩＤ

        return ps;
    }



    /**
     * <p>[概 要] SQL 実行結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rs 実行結果
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected List getResult(ResultSet rs) throws SQLException {

        List lst = new ArrayList();

        if (rs != null) {
            ResultSetWrap wrap = new ResultSetWrap(rs);

            while (rs.next()) {
                MeasInfoGetBO record = new MeasInfoGetBO();
                record.setSotiId(rs.getString("A_SOTI_ID"));
                record.setKeisokuno(wrap.getIntNull("A_KEISOKU_NO"));
                record.setKeisokutansisbtCd(rs.getInt("A_KEISOKUTANSISBT_CD"));
                record.setHosei(rs.getBigDecimal("A_HOSEI"));
                record.setBairitu(rs.getBigDecimal("A_BAIRITU"));
                record.setKyokusei(rs.getString("A_KYOKUSEI"));
                lst.add(record);
            }
        }
        return lst;
    }
}

/*
 * $Log: MeasInfoGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */