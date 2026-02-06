package jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.wattmetermeas;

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
 * <p>[概 要] 電力量情報記録カウントクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 藤本 薫
 */
public class WattmeterInfoRecCountDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: WattmeterInfoRecCountDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 機能名です。
     */
    private static final String FUNCTION_NAME = "電力量情報記録カウント";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "WattmeterInfoRecCountDAO");

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
            = MessageHandlerUtil.getMessageHandlingHelper(WattmeterInfoRecCountDAO.class);

    /**
     * SQLです。
     */
    private static final String SQL =
                    "SELECT "
                    + HINT
                    + " COUNT(A_DENRYOKUKI_ID) CNT"
                    + " FROM"
                    + " E_DERYOKU"
                    + " WHERE"
                    + " TO_CHAR(A_DEN_KEI_MDT,'YYYYMMDDHH24MISS')"
                    + " = CONCAT(TO_CHAR(SYSDATE,'YYYYMMDD'), ?) "
                    + " AND A_DENRYOKU_SAKUIN_ID"
                    + " IN ("
                    + " SELECT"
                    + " A_DENRYOKU_SAKUIN_ID"
                    + " FROM E_DEN_IDX"
                    + " WHERE"
                    + " ("
                    + "A_SOTI_ID"
                    + ", A_SENSOR_CH_NO"
                    + ", A_REC_TIMESTAMP"
                    + ") IN ("
                    + " SELECT"
                    + " A_SOTI_ID"
                    + ", A_SENSOR_CH_NO"
                    + ", MAX(A_REC_TIMESTAMP)"
                    + " FROM E_DEN_IDX"
                    + " WHERE A_SOTI_ID = ?"
                    + " GROUP BY A_SOTI_ID, A_SENSOR_CH_NO"
                    + ") )"
                    + " AND A_KEISOKU_ERR_CD = ?";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public WattmeterInfoRecCountDAO(String userId) {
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
    protected PreparedStatement setParameter(PreparedStatement ps, IBusinessObject bo) throws SQLException {

        WattmeterInfoRecUpdBO condBO = (WattmeterInfoRecUpdBO) bo;

        int i = 1;
        ps.setString(i++, condBO.getDenKeiMdt());
        ps.setString(i++, condBO.getSotiId());
        ps.setInt(i++, condBO.getKeisokuErrCd());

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
        rs.next();
        list.add(rs.getBigDecimal("CNT"));
        return list;
    }

}

/*
 * $Log: WattmeterInfoRecCountDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
