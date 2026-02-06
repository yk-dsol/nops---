package jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.aircontemptsetup;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.ErrorCdConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] MACS空調遠隔制御情報の取得永続化クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 平田 幸士
 */
public class MACSAirconRemoteCtrlInfoGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MACSAirconRemoteCtrlInfoGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 処理名です。
     */
    private static final String FUNCTION_NAME = "MACS空調遠隔制御情報の取得";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("",
                    "MACSAirconRemoteCtrlInfoGetDAO");

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(MACSAirconRemoteCtrlInfoGetDAO.class);

    /**
     * SQLです。
     */
    private static final String SQL = "SELECT "
                    + HINT
                    + " A.A_MACS_SEIGYOS_ID"
                    + ", B.A_MACS_SEIGYOK_ID"
                    + ", A.A_ONDO_SET"
                    + " FROM"
                    + " E_MACS_REMCONTL_S A"
                    + ", E_MACS_REMCONTL_K B"
                    + " WHERE"
                    + " A.A_MACS_SEIGYOS_ID = ?"
                    + " AND"
                    + " A.A_ZONE_NO = ?"
                    + " AND"
                    + " A.A_UNIT_NO = ?"
                    + " AND"
                    + " B.A_MACS_SEIGYOS_ID(+) = A.A_MACS_SEIGYOS_ID"
                    + " AND"
                    + " B.A_ERROR_CD(+) = ?";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public MACSAirconRemoteCtrlInfoGetDAO(String userId) {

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

        MACSAirconRemoteCtrlInfoGetBO paramBO = (MACSAirconRemoteCtrlInfoGetBO) bo;
        int index = 0;

        ps.setLong(++index, paramBO.getMacsSeigyosId());        // MACS空調遠隔制御設定ID
        ps.setString(++index, paramBO.getZoneNo());             // ゾーン番号
        ps.setString(++index, paramBO.getUnitNo());             // MACS空調ユニット番号
        ps.setString(++index, ErrorCdConstants.ERROR_CD_UNSET); // エラーCD（未取得）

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
            MACSAirconRemoteCtrlInfoGetBO record = new MACSAirconRemoteCtrlInfoGetBO();
            ResultSetWrap wrap = new ResultSetWrap(rs);
            record.setMacsSeigyosId(rs.getLong("A_MACS_SEIGYOS_ID"));
            record.setMacsSeigyokId(wrap.getLongNull("A_MACS_SEIGYOK_ID"));
            record.setOndoSet(rs.getString("A_ONDO_SET"));
            lst.add(record);
        }
        return lst;
    }
}

/*
 * $Log: MACSAirconRemoteCtrlInfoGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
