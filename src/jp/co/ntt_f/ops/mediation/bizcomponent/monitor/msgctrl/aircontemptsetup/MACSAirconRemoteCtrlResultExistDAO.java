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
 * <p>[概 要] ＭＡＣＳ空調遠隔制御結果存在チェック永続化クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 原口 雅則
 */
public class MACSAirconRemoteCtrlResultExistDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MACSAirconRemoteCtrlResultExistDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 処理名です。
     */
    private static final String FUNCTION_NAME = "ＭＡＣＳ空調遠隔制御結果存在チェック";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("",
                    "MACSAirconRemoteCtrlResultExistDAO");

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(MACSAirconRemoteCtrlResultExistDAO.class);

    /**
     * SQLです。
     */
    private static final String SQL = "SELECT "
                    + HINT
                    + " C.A_SEIGYO_GID"
                    + ", C.A_SEIGYO_MDT"
                    + ", D.A_MACS_SEIGYOS_ID"
                    + ", E.A_MACS_SEIGYOK_ID"
                    + " FROM"
                    + " E_XFER A"
                    + ", E_SOTI B"
                    + ", E_SEIGYO_REQ C"
                    + ", E_MACS_REMCONTL_S D"
                    + ", E_MACS_REMCONTL_K E"
                    + ", E_REQUEST F"
                    + " WHERE"
                    + " A.A_CENTER_DIV_ID = ?"
                    + " AND"
                    + " A.A_XFERUA_NO = ?"
                    + " AND"
                    + " A.A_GENYOU_FLG = ?"
                    + " AND"
                    + " B.A_XFER_ID = A.A_XFER_ID"
                    + " AND"
                    + " B.A_GENYOU_FLG = ?"
                    + " AND"
                    + " C.A_SOTI_ID = B.A_SOTI_ID"
                    + " AND"
                    + " C.A_RE_UA_NO = ?"
                    + " AND"
                    + " C.A_SERIAL_CH_NO = ?"
                    + " AND"
                    + " C.A_IRAI_STS_CD = ?"
                    + " AND"
                    + " C.A_ZONE_NO = ?"
                    + " AND"
                    + " C.A_UNIT_NO = ?"
                    + " AND"
                    + " D.A_MACS_SEIGYOS_ID = C.A_MACS_SEIGYOS_ID"
                    + " AND"
                    + " D.A_ZONE_NO = C.A_ZONE_NO"
                    + " AND"
                    + " D.A_UNIT_NO = C.A_UNIT_NO"
                    + " AND"
                    + " E.A_MACS_SEIGYOS_ID(+) = C.A_MACS_SEIGYOS_ID"
                    + " AND"
                    + " E.A_ERROR_CD(+) = ?"
                    + " AND"
                    + " F.A_YOUKYUK_ID = C.A_YOUKYUK_ID";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public MACSAirconRemoteCtrlResultExistDAO(String userId) {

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

        MACSAirconRemoteCtrlResultExistBO paramBO = (MACSAirconRemoteCtrlResultExistBO) bo;
        int index = 0;

        ps.setString(++index, paramBO.getCenterDivId());        // センタ接続装置ID
        ps.setInt(++index, paramBO.getReUaNo());                // 情報転送装置UA
        ps.setInt(++index, GenyouFlgConstants.FLAG_ON);         // 現用フラグ：現用
        ps.setInt(++index, GenyouFlgConstants.FLAG_ON);         // 現用フラグ：現用
        ps.setInt(++index, paramBO.getReUaNo());                // RE・UA 番号
        ps.setInt(++index, paramBO.getSerialChNo());            // シリアルチャネル番号
        ps.setInt(++index, IraiStsCdConstants.REQUEST);         // 依頼状態ＣＤ：依頼中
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

            MACSAirconRemoteCtrlResultExistBO record = new MACSAirconRemoteCtrlResultExistBO();
            ResultSetWrap wrap = new ResultSetWrap(rs);

            record.setSeigyoGid(rs.getLong("A_SEIGYO_GID"));
            record.setSeigyoMdt(rs.getString("A_SEIGYO_MDT"));
            record.setMacsSeigyosId(rs.getLong("A_MACS_SEIGYOS_ID"));
            record.setMacsSeigyokId(wrap.getLongNull("A_MACS_SEIGYOK_ID"));

            lst.add(record);
        }
        return lst;
    }
}

/*
 * $Log: MACSAirconRemoteCtrlResultExistDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
