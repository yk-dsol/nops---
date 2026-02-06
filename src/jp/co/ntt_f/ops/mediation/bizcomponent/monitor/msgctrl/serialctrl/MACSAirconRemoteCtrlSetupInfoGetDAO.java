package jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.serialctrl;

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
 * <p>[概 要] MACS空調遠隔制御設定情報の取得永続化クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/05/30 CWK2-0039 PT2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 原口 雅則
 * @author 2006/05/30 梅崎 聡 CWK2-0039 PT2 故障対応
 */
public class MACSAirconRemoteCtrlSetupInfoGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MACSAirconRemoteCtrlSetupInfoGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 処理名です。
     */
    private static final String FUNCTION_NAME = "MACS空調遠隔制御設定情報の取得";

    // CWK2-0039 PT2 修正開始
//  /**
//   * ヒント句です。
//   */
//  private static final String HINT = DBUtil.createSelHint("",
//                  "MACSAirconRemoteCtrlSetupInfoGetDAO");
    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint(
                    "INDEX(C E_REMCONTL_N1) INDEX(D E_MACS_REMCONTL_S_N2) USE_NL(D)",
                    "MACSAirconRemoteCtrlSetupInfoGetDAO");
    // CWK2-0039 PT2 修正終了

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(MACSAirconRemoteCtrlSetupInfoGetDAO.class);

    /**
     * SQLです。
     */
    private static final String SQL = "SELECT "
                    + HINT
                    + " C.A_ENKSE_ID"
                    + ", D.A_MACS_SEIGYOS_ID"
                    + ", D.A_ZONE_NO"
                    + ", D.A_UNIT_NO"
                    + " FROM"
                    + " E_REMCONTL C"
                    + ", E_MACS_REMCONTL_S D"
                    + " WHERE"
                    + " C.A_SOTI_ID = ?"
                    + " AND"
                    + " C.A_JIKKOU_DT <= SYSDATE"
                    + " AND"
                    + " D.A_ENKSE_ID = C.A_ENKSE_ID"
                    + " AND"
                    + " D.A_SEIGYO_NO = ?"
                    + " ORDER BY"
                    + " A_ENKSE_ID DESC, A_MACS_SEIGYOS_ID DESC";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public MACSAirconRemoteCtrlSetupInfoGetDAO(String userId) {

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
    protected PreparedStatement setParameter(PreparedStatement ps,
                    IBusinessObject bo) throws SQLException {

        SerialCtrlUnableUpdInfoGetBO paramBO = (SerialCtrlUnableUpdInfoGetBO) bo;
        int index = 0;

        ps.setString(++index, paramBO.getSotiId());         // 監視装置ID
        ps.setInt(++index, paramBO.getSeigyoNo());          // 制御番号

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
        while (rs.next()) {
            SerialCtrlUnableUpdInfoGetBO record = new SerialCtrlUnableUpdInfoGetBO();

            record.setEnkseId(rs.getLong("A_ENKSE_ID"));
            record.setMacsSeigyosId(rs.getLong("A_MACS_SEIGYOS_ID"));
            record.setZoneNo(rs.getString("A_ZONE_NO"));
            record.setUnitNo(rs.getString("A_UNIT_NO"));

            lst.add(record);
        }
        return lst;
    }
}

/*
 * $Log: MACSAirconRemoteCtrlSetupInfoGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
