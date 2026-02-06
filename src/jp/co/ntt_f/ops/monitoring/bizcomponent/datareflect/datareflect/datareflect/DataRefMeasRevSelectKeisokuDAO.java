package jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.datareflect;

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
 * <p>[概 要] 計測Enより最新のしきい値設定値を求めます。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/01/17 v2_2-28新規</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 増子 涼介 v2_2-28初版
 */
public class DataRefMeasRevSelectKeisokuDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: DataRefMeasRevSelectKeisokuDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "計測En検索処理";

    /**
     * ヒント句です。
     */
    private static final String HINT =
                    DBUtil.createSelHint("", "DataReflectCtrlSelectKeisokuDAO");

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(DataRefMeasRevSelectKeisokuDAO.class);

    /**
     * 検索用の SQL 文です。
     */
    private static final String SQL = "SELECT"
        + HINT
        + "E_KEISOKU.A_KN_UP_VALUE, "                                       //計測Enの監視上限しきい値設定値
        + "E_KEISOKU.A_KN_DN_VALUE, "                                       //計測Enの監視下限しきい値設定値
        + "E_KEISOKU.A_HZ_UP_VALUE, "                                       //計測Enの保全上限しきい値設定値
        + "E_KEISOKU.A_HZ_DN_VALUE, "                                       //計測Enの保全下限しきい値設定値
        + "E_KEISOKU.A_KN_UP_FLG, "                                         //計測Enの監視上限しきい値対象フラグ
        + "E_KEISOKU.A_KN_DN_FLG, "                                         //計測Enの監視下限しきい値対象フラグ
        + "E_KEISOKU.A_HZ_UP_FLG, "                                         //計測Enの保全上限しきい値対象フラグ
        + "E_KEISOKU.A_HZ_DN_FLG "                                          //計測Enの保全下限しきい値対象フラグ
        + "FROM E_KEISOKU "                                                 //計測En
        + "WHERE E_KEISOKU.A_SOTI_ID = ? "                                  //監視装置ＩＤ
        + "AND E_KEISOKU.A_KEISOKU_CD = ? ";                                //計測内容ＣＤ

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public DataRefMeasRevSelectKeisokuDAO(String userId) {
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
        DataRefMeasRevSelectKeisokuBO skBo = (DataRefMeasRevSelectKeisokuBO) bo;
        int index = 1;
        ps.setString(index++, skBo.getSotiId());       //情報転送装置ID
        ps.setInt(index++, skBo.getKeisokuCd());    //データ作成要求日時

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
                DataRefMeasRevResultKeisokuBO row = new DataRefMeasRevResultKeisokuBO();
                ResultSetWrap wrap = new ResultSetWrap(rs);

                row.setKnUpValue(rs.getBigDecimal("A_KN_UP_VALUE"));            //監視上限しきい値設定値
                row.setKnDnValue(rs.getBigDecimal("A_KN_DN_VALUE"));            //監視下限しきい値設定値
                row.setHzUpValue(rs.getBigDecimal("A_HZ_UP_VALUE"));            //保全上限しきい値設定値
                row.setHzDnValue(rs.getBigDecimal("A_HZ_DN_VALUE"));            //保全下限しきい値設定値
                row.setKnUpFlg(rs.getInt("A_KN_UP_FLG"));                       //監視上限しきい値対象フラグ
                row.setKnDnFlg(rs.getInt("A_KN_DN_FLG"));                       //監視上限しきい値対象フラグ
                row.setHzUpFlg(rs.getInt("A_HZ_UP_FLG"));                       //監視上限しきい値対象フラグ
                row.setHzDnFlg(rs.getInt("A_HZ_DN_FLG"));                       //監視上限しきい値対象フラグ

                list.add(row);

                if (MHH.isDebug()) {
                    MHH.debug("【計測En検索処理結果です】" + row.toString());
                }
            }
        }
        return list;
    }
}
/*
 * $Log: DataRefMeasRevSelectKeisokuDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 * Revision 1.1  2007/01/22 06:57:33  r-masuko
 * CD Complete
 *
 */