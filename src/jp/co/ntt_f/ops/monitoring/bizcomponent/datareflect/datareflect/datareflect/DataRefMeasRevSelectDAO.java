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
//CW22-7010SI追加開始
import java.text.SimpleDateFormat;
import jp.co.ntt_f.ops.common.constants.OracleDataFormatConstants;
//CW22-7010SI追加終了

/**
 * <p>[概 要] 警報計測値履歴Enを更新する対象を求め検索します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE6, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/12/26 v2_2-28新規</p>
 * <p>[履 歴] 2007/02/08 CW22-7010SI バグ修正</p>
 * <p>[履 歴] 2007/03/02 CW22-0074SI バグ修正</p>
 * <p>[履 歴] 2012/08/29 故障管理ID:0001556 対応</p>
 * <p>[履 歴] 2012/09/28 CWII-1655 SIバグ修正</p>
 * <p>[履 歴] 2012/11/22 CWII-1765 SIバグ修正</p>
 * <p>Copyright(c) 2006, 2012 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 増子 涼介 v2_2-28初版
 * @author 増子 涼介 CW22-7010SI バグ修正
 * @author 増子 涼介 CW22-0074SI バグ修正
 * @author 中沢 悠人 故障管理ID:0001556 対応
 * @author 2012/09/28 水野 陽一 CWII-1655 SIバグ修正
 * @author 2012/11/22 水野 陽一 CWII-1765 SIバグ修正
 */
public class DataRefMeasRevSelectDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: DataRefMeasRevSelectDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "更新対象検索処理";

    /**
     * ヒント句です。
     */
    private static final String HINT =
                    // CWII-1765 SI 修正開始
                    // 故障管理ID:0001556 変更開始
                    //DBUtil.createSelHint("INDEX(E_KEIHOR_N1, E_KEIHOR_N4)", "DataReflectCtrlSelectDAO");
                    //DBUtil.createSelHint("ORDERED INDEX(E_KEIHOR E_KEIHOR_N1)"
                    //        + " INDEX(E_SOTI E_SOTI_P) INDEX(E_KIKEISOKUR E_KIKEISOKUR_N1)"
                    //        + " USE_NL(E_KIKEISOKUR E_SOTI)", "DataRefMeasRevSelectDAO");
                    // 故障管理ID:0001556 変更終了
                    DBUtil.createSelHint("", "DataRefMeasRevSelectDAO");
                    // CWII-1765 SI 修正終了

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(DataRefMeasRevSelectDAO.class);

    /**
     * 検索用の SQL 文です。
     */
    private static final String SQL = "SELECT"
        + HINT
        + "E_KEIHOR.A_KEIHO_SIST_CD, "                                      //警報履歴Enの警報識別詳細ＣＤ
        + "E_KIKEISOKUR.A_KEISOKU_RID, "                                    //警報計測値履歴Enの警報計測値履歴ＩＤ
        + "E_KEIHOR.A_SOTI_ID, "                                            //監視装置ＩＤ
        //CW22-0074SI追加開始
        //+ "E_KIKEISOKUR.A_KEISOKU_CD "                                      //計測内容ＣＤ
        + "E_KIKEISOKUR.A_KEISOKU_CD, "                                     //計測内容ＣＤ
        + "E_SOTI.A_BILL_ID "                                               //ビルＩＤ
        //CW22-0074SI追加終了
        + "FROM E_KEIHOR, "                                                 //警報履歴En
        + "E_KIKEISOKUR, "                                                  //警報計測値履歴En
        + "E_SOTI "                                                         //監視装置En
        + "WHERE E_KEIHOR.A_KEISOKU_GID = E_KIKEISOKUR.A_KEISOKU_GID "      //警報計測値グループＩＤ
        + "AND E_KEIHOR.A_KSOUCHI_RID = E_SOTI.A_KSOUCHI_RID "              //監視装置履歴ＩＤ
        + "AND E_SOTI.A_XFER_ID = ? "                                       //情報転送装置ＩＤ
        //CW22-7010SI修正開始
        //+ "AND E_KEIHOR.A_KHAFU_DT >= ? "                                 //警報発生日時
        + "AND E_KEIHOR.A_KHAFU_DT >= TO_DATE(? , '"
            + OracleDataFormatConstants.ORACLE_DATE_FORMAT_FOR_TIMESTAMP + "') "    //警報発生日時
        //CW22-7010SI修正終了
        + "AND E_KIKEISOKUR.A_SETTEI_JYOTAISBT_CD = '1' ";                  //設定値状態識別ＣＤ

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public DataRefMeasRevSelectDAO(String userId) {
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
        DataRefMeasRevSelectBO paramBo = (DataRefMeasRevSelectBO) bo;
        int index = 1;
        ps.setString(index++, paramBo.getXferId());         //情報転送装置ID
        //CW22-7010SI修正開始
        //ps.setTimestamp(index++, paramBo.getDataSaDt());    //データ作成要求日時
        ps.setString(index++, new SimpleDateFormat("yyyyMMddHHmmss")
                .format(paramBo.getDataSaDt()));    //データ作成要求日時
        //CW22-7010SI修正終了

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
                DataRefMeasRevResultBO row = new DataRefMeasRevResultBO();
                ResultSetWrap wrap = new ResultSetWrap(rs);

                row.setKeihoSistCd(rs.getInt("A_KEIHO_SIST_CD"));               //警報識別詳細ＣＤ
                // CWII-1655 SI 修正行
                // row.setKeisokuRid(rs.getInt("A_KEISOKU_RID"));                  //警報計測値履歴ＩＤ
                row.setKeisokuRid(rs.getLong("A_KEISOKU_RID"));                  //警報計測値履歴ＩＤ
                row.setSotiId(rs.getString("A_SOTI_ID"));                       //監視装置ＩＤ
                row.setKeisokuCd(rs.getInt("A_KEISOKU_CD"));                    //計測内容ＣＤ
                //CW22-0074SI追加行
                row.setBillId(rs.getString("A_BILL_ID"));                       //ビルＩＤ

                list.add(row);

                if (MHH.isDebug()) {
                    MHH.debug("【更新対象検索処理結果です】" + row.toString());
                }
            }
        }
        return list;
    }
}
/*
 * $Log: DataRefMeasRevSelectDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 * Revision 1.5  2007/03/04 06:39:10  r-masuko
 * SI修正(CW22-0074SI)
 *
 * Revision 1.4  2007/02/08 02:50:18  r-masuko
 * SI修正(CW22-7010SI)
 *
 */