package jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.msgctrl.groundchg;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.KyokuseiConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.ntt_f.ops.message.eis.node.group.MeasValAlarmInfoBO;
import jp.co.ntt_f.ops.message.eis.node.items.KeisokuCd;
import jp.co.ntt_f.ops.message.eis.node.items.KeisokuNm;
import jp.co.ntt_f.ops.message.eis.node.items.KeisokutaniCd;
import jp.co.ntt_f.ops.message.eis.node.items.KeisokutaniNm;
import jp.co.ntt_f.ops.message.eis.node.items.KeisokutansisbtCd;
import jp.co.ntt_f.ops.message.eis.node.items.Kyokusei;
import jp.co.ntt_f.ops.message.eis.node.items.SotiId;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 計測情報検索クラスです。</p>
 * <p>[詳 細] 検索キー(センタ接続装置ＩＤ:centerDivId,ＲＥ・ＵＡ番号:reuaNo,計測端子番号:measTermNo)です。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2005/12/27 CWK2-0309 対応。</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 榎本 只広
 */
final class MeasInfoSelectDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MeasInfoSelectDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "計測情報取得処理";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint(
            "USE_NL(E_KEISOKU,E_XFER,E_KEISOKUNAIYO,E_KEISOKU_TANI) INDEX(E_KEISOKU_TANI E_KEISOKU_TANI_P)"
            + " INDEX(E_KEISOKU E_KEISOKU_N2) INDEX(E_KEISOKUNAIYO E_KEISOKUNAIYO_P)"
            + " INDEX(E_XFER E_XFER_N1)", "MeasInfoSelectDAO");

    /**
     * 検索用の SQL 文です。
     */
    private static final String SELECT_SQL =

        " SELECT " + HINT

        + "  E_KEISOKU.A_KEISOKU_NO"                        //計測端子番号

        + " ,E_KEISOKU.A_KEISOKU_ID"                        //計測ＩＤ
        + " ,E_KEISOKU.A_KEISOKU_CD"                        //計測内容ＣＤ
        + " ,E_KEISOKU.A_KEISOKUTANSISBT_CD"                //計測端子種別ＣＤ
        + " ,E_KEISOKU.A_KEISOKUTANI_CD"                    //計測単位ＣＤ
        + " ,E_KEISOKU.A_BAIRITU"                           //倍率
        + " ,E_KEISOKU.A_HOSEI"                             //補正値
        + " ,E_KEISOKU.A_SOTI_ID"                           //監視装置ＩＤ

        + " ,E_KEISOKUNAIYO.A_KEISOKU_NM"                   //計測名称

        + " ,E_KEISOKU_TANI.A_KEISOKUTANI_NM"               //計測単位名称
        + " ,E_KEISOKU_TANI.A_KYOKUSEI"                     //極性

        + " FROM E_KEISOKU"

        + " INNER JOIN E_XFER on"
        + "  (E_XFER.A_XFER_ID = E_KEISOKU.A_XFER_ID and"
        + "  E_XFER.A_CENTER_DIV_ID = ? and"
        + "  E_XFER.A_XFERUA_NO = ? and"
        + "  E_XFER.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + ")"
        + " INNER JOIN E_KEISOKUNAIYO ON"
        + "  (E_KEISOKUNAIYO.A_KEISOKU_CD = E_KEISOKU.A_KEISOKU_CD)"
        + " INNER JOIN E_KEISOKU_TANI ON"
        + "  (E_KEISOKU_TANI.A_KEISOKUTANI_CD = E_KEISOKU.A_KEISOKUTANI_CD)"
        + " ORDER BY"
        + "  E_KEISOKU.A_KEISOKU_NO";




    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public MeasInfoSelectDAO(String newUserId) {

        super (FUNCTION_NAME, newUserId);
    }

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 必ず実装して下さい。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject bo) {

        return SELECT_SQL;
    }

    /**
     * <p>[概 要] SQLのパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 必ず実装して下さい。</p>
     * @param ps パラメタを設定するプリペアドステートメント
     * @param bo ビジネスオブジェクト
     * @return パラメタが設定されたプリペアドステートメント
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected PreparedStatement setParameter
                    (PreparedStatement ps, IBusinessObject bo) throws SQLException {

        MeasInfoSelectBO selectBO = (MeasInfoSelectBO)bo;

        ps.setString(1, selectBO.getCenterDivId().getValue());
        ps.setShort(2, selectBO.getReuaNo().getValue());

        return ps;
    }

    /**
     * <p>[概 要] SQL実行結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 必ず実装して下さい。</p>
     * @param rs 実行結果
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected List getResult(ResultSet rs)
                                                            throws SQLException {
        ArrayList lst = new ArrayList();
        ResultSetWrap rsW = new ResultSetWrap(rs);

        while (rsW.next()) {
            MeasWorkInfoBO measWorkInfoBO = new MeasWorkInfoBO();
            MeasValAlarmInfoBO measValAlarmInfoBO = new MeasValAlarmInfoBO();

            // 計測端子番号
            measWorkInfoBO.setKeisokuNo(rsW.getShortNull("A_KEISOKU_NO"));

            // 計測情報
            measValAlarmInfoBO.setKeisokuCd(new KeisokuCd(rsW.getIntNull("A_KEISOKU_CD")));
            measValAlarmInfoBO.setKeisokuNm(new KeisokuNm(rsW.getString("A_KEISOKU_NM")));
            measValAlarmInfoBO.setKeisokutansisbtCd(new KeisokutansisbtCd(rsW.getByteNull("A_KEISOKUTANSISBT_CD")));
            measValAlarmInfoBO.setKeisokutaniCd(new KeisokutaniCd(rsW.getShortNull("A_KEISOKUTANI_CD")));
            measValAlarmInfoBO.setKeisokutaniNm(new KeisokutaniNm(rsW.getString("A_KEISOKUTANI_NM")));
            measValAlarmInfoBO.setSotiIdKeisoku(new SotiId(rsW.getString("A_SOTI_ID")));

            String kyokusei = rsW.getString("A_KYOKUSEI");

            measWorkInfoBO.setKyokusei(kyokusei);

            // 極性
            if (kyokusei.equals(KyokuseiConstants.PLUS)) {
                measValAlarmInfoBO.setKyokusei(Kyokusei.PLUS);
            } else if (kyokusei.equals(KyokuseiConstants.MINUS)) {
                measValAlarmInfoBO.setKyokusei(Kyokusei.MINUS);
            }

            measWorkInfoBO.setKyokusei(rsW.getString("A_KYOKUSEI"));
            measWorkInfoBO.setBairitu(rsW.getString("A_BAIRITU"));
            measWorkInfoBO.setHosei(rsW.getString("A_HOSEI"));

            measWorkInfoBO.setMeasValAlarmInfoBO(measValAlarmInfoBO);

            lst.add(measWorkInfoBO);
        }

        return lst;
    }
}

/*
 * $Log: MeasInfoSelectDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
