package jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.regintmeasinfo;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.YoukyuSbtConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 削除された定間隔計測中情報転送装置ＩＤ取得永続化クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/09/12 CWK2-0037PT3 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 長野 初美
 * @author 2006/09/12 広瀬 直之 CWK2-0037PT3
 */
final class RegIntMeasDelInfoTransEquipIdGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RegIntMeasDelInfoTransEquipIdGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("",
                    "RegIntMeasDelInfoTransEquipIdGetDAO");

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(RegIntMeasDelInfoTransEquipIdGetDAO.class);

    /**
     * 実行機能名（処理名）です。
     */
    private static final String FUNCTION_NAME = "削除された定間隔計測中情報転送装置 ID 取得";

    /**
     * SQLです。
     */
    private static final String SQL = "SELECT "
                    + HINT
                    + " DISTINCT A_XFER_ID"
                    + " FROM E_REQUEST"
                    + " WHERE A_YOUKYU_SBT = ?"
                    + " AND A_YOUKYU_ID is not null"
                    + " AND A_XFER_ID IN ("
                    + " SELECT AA.A_XFER_ID"
                    + " FROM ("
                    + " SELECT DISTINCT A_XFER_ID"
                    + " FROM E_XFER E_XFER"
                    + " WHERE A_CENTER_DIV_ID = ?"
                    + " AND A_GENYOU_FLG = ?"
                    + " ) AA"
                    + " WHERE A_XFER_ID NOT IN"
                    + " (SELECT DISTINCT A_XFER_ID"
                    + " FROM E_XFER E_XFER"
                    + " WHERE A_CENTER_DIV_ID = ?"
                    // CWK2-0037PT3 修正開始
                    //+ " AND A_GENYOU_FLG = ?))";
                    + " AND A_GENYOU_FLG = ?) "
                    + "MINUS "
                    + "SELECT "
                    +     "A_XFER_ID "
                    + "FROM "
                    +     "E_XFER "
                    + "WHERE "
                    +     "A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " "
                    + ")";
                    // CWK2-0037PT3 修正終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザ ID
     */
    public RegIntMeasDelInfoTransEquipIdGetDAO(String userId) {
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

        RegIntMeasDelInfoTransEquipIdGetBO paramBO = (RegIntMeasDelInfoTransEquipIdGetBO) bo;
        int index = 0;
        ps.setInt(++index, YoukyuSbtConstants.REG_INT_MEASUREMENT);
        ps.setString(++index, paramBO.getCenterDivId());
        ps.setInt(++index, GenyouFlgConstants.FLAG_OFF);
        ps.setString(++index, paramBO.getCenterDivId());
        ps.setInt(++index, GenyouFlgConstants.FLAG_ON);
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
        while (rs.next()) {
            RegIntMeasDelInfoTransEquipIdGetBO record = new RegIntMeasDelInfoTransEquipIdGetBO();
            record.setXferId(rs.getString("A_XFER_ID"));
            lst.add(record);
        }
        return lst;
    }
}

/*
 * $Log: RegIntMeasDelInfoTransEquipIdGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
