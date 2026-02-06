package jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.aircontemptsetup;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.ErrorCdConstants;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.IraiStsCdConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] MACS空調遠隔制御結果の取得永続化クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 原口 雅則
 */
public class MACSAirconRemoteCtrlResultGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MACSAirconRemoteCtrlResultGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 処理名です。
     */
    private static final String FUNCTION_NAME = "MACS空調遠隔制御結果の取得";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("",
                    "MACSAirconRemoteCtrlResultGetDAO");

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(MACSAirconRemoteCtrlResultGetDAO.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public MACSAirconRemoteCtrlResultGetDAO(String userId) {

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

        MACSAirconRemoteCtrlResultGetBO paramBO = (MACSAirconRemoteCtrlResultGetBO) bo;

        StringBuffer sb = new StringBuffer();
        sb.append("SELECT ");
        sb.append(HINT);
        sb.append(" C.A_SEIGYO_GID");
        sb.append(", C.A_SEIGYO_MDT");
        sb.append(", D.A_MACS_SEIGYOS_ID");
        sb.append(", E.A_MACS_SEIGYOK_ID");
        sb.append(", D.A_ONDO_SET");
        sb.append(" FROM");
        sb.append(" E_XFER A");
        sb.append(", E_SOTI B");
        sb.append(", E_SEIGYO_REQ C");
        sb.append(", E_MACS_REMCONTL_S D");
        sb.append(", E_MACS_REMCONTL_K E");
        sb.append(", E_REQUEST F");
        sb.append(" WHERE");
        sb.append(" A.A_CENTER_DIV_ID = ?");
        sb.append(" AND");
        sb.append(" A.A_XFERUA_NO = ?");
        sb.append(" AND");
        sb.append(" A.A_GENYOU_FLG = ?");
        sb.append(" AND");
        sb.append(" B.A_XFER_ID = A.A_XFER_ID");
        sb.append(" AND");
        sb.append(" B.A_GENYOU_FLG = ?");
        sb.append(" AND");
        sb.append(" C.A_SOTI_ID = B.A_SOTI_ID");
        sb.append(" AND");
        sb.append(" C.A_RE_UA_NO = ?");
        sb.append(" AND");
        sb.append(" C.A_SERIAL_CH_NO = ?");
        sb.append(" AND");
        sb.append(" C.A_ZONE_NO = ?");
        if (paramBO.getUnitNo() != null) {
            sb.append(" AND");
            sb.append(" C.A_UNIT_NO = ?");
        }
        sb.append(" AND");
        sb.append(" C.A_IRAI_STS_CD = ?");
        sb.append(" AND");
        sb.append(" D.A_MACS_SEIGYOS_ID = C.A_MACS_SEIGYOS_ID");
        sb.append(" AND");
        sb.append(" D.A_ZONE_NO = C.A_ZONE_NO");
        sb.append(" AND");
        sb.append(" D.A_UNIT_NO = C.A_UNIT_NO");
        sb.append(" AND");
        sb.append(" E.A_MACS_SEIGYOS_ID(+) = C.A_MACS_SEIGYOS_ID");
        sb.append(" AND");
        sb.append(" E.A_ERROR_CD(+) = ?");
        sb.append(" AND");
        sb.append(" F.A_YOUKYUK_ID = C.A_YOUKYUK_ID");
        return sb.toString();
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

        MACSAirconRemoteCtrlResultGetBO paramBO = (MACSAirconRemoteCtrlResultGetBO) bo;
        int index = 0;

        ps.setString(++index, paramBO.getCenterDivId());        // センタ接続装置ID
        ps.setInt(++index, paramBO.getReUaNo());                // RE・UA 番号
        ps.setInt(++index, GenyouFlgConstants.FLAG_ON);         // 現用フラグ：現用
        ps.setInt(++index, GenyouFlgConstants.FLAG_ON);         // 現用フラグ：現用
        ps.setInt(++index, paramBO.getReUaNo());                // RE・UA 番号
        ps.setInt(++index, paramBO.getSerialChNo());            // シリアルチャネル番号
        ps.setString(++index, paramBO.getZoneNo());             // ゾーン番号
        if (paramBO.getUnitNo() != null) {
            ps.setString(++index, paramBO.getUnitNo());         // MACS空調ユニット番号
        }
        ps.setInt(++index, IraiStsCdConstants.REQUEST);         // 依頼状態ＣＤ：依頼中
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

            MACSAirconRemoteCtrlResultGetBO record = new MACSAirconRemoteCtrlResultGetBO();
            ResultSetWrap wrap = new ResultSetWrap(rs);

            record.setSeigyoGid(rs.getLong("A_SEIGYO_GID"));
            record.setSeigyoMdt(rs.getString("A_SEIGYO_MDT"));
            record.setMacsSeigyosId(rs.getLong("A_MACS_SEIGYOS_ID"));
            record.setMacsSeigyokId(wrap.getLongNull("A_MACS_SEIGYOK_ID"));
            record.setOndoSet(rs.getString("A_ONDO_SET"));
            lst.add(record);
        }
        return lst;
    }
}

/*
 * $Log: MACSAirconRemoteCtrlResultGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
