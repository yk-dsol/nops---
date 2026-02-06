package jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.serialctrl;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.ContlKbnCdConstants;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.IraiStsCdConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] シリアル制御結果更新対象の特定永続化クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 原口 雅則
 */
public class SerialCtrlResultUpdTargetSpecifyDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SerialCtrlResultUpdTargetSpecifyDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 処理名です。
     */
    private static final String FUNCTION_NAME = "シリアル制御結果更新対象の特定";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("",
                    "SerialCtrlResultUpdTargetSpecifyDAO");

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(SerialCtrlResultUpdTargetSpecifyDAO.class);

    /**
     * SQLです。
     */
    private static final String SQL = "SELECT "
                    + HINT
                    + " C.A_SEIGYO_GID"
                    + ", C.A_SEIGYO_MDT"
                    + ", C.A_CONTL_KBN"
                    + ", C.A_ENKSE_ID"
                    + ", C.A_MACS_SEIGYOS_ID"
                    + ", C.A_YOUKYUK_ID"
                    + ", C.A_ZONE_NO"
                    + ", C.A_UNIT_NO"
                    + " FROM"
                    + " E_XFER A,"
                    + " E_SOTI B,"
                    + " E_SEIGYO_REQ C,"
                    + " E_REQUEST D"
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
                    + " C.A_SHORI_NO = ?"
                    + " AND"
                    + " ( C.A_CONTL_KBN = ?"
                    + " OR"
                    + " C.A_CONTL_KBN = ? )"
                    + " AND"
                    + " C.A_IRAI_STS_CD = ?"
                    + " AND"
                    + " D.A_YOUKYUK_ID = C.A_YOUKYUK_ID";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public SerialCtrlResultUpdTargetSpecifyDAO(String userId) {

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

        SerialCtrlResultUpdTargetSpecifyBO paramBO = (SerialCtrlResultUpdTargetSpecifyBO) bo;
        int index = 0;

        ps.setString(++index, paramBO.getCenterDivId());        // センタ接続装置ＩＤ
        ps.setInt(++index, paramBO.getReUaNo());                // 情報転送装置ＵＡ
        ps.setInt(++index, GenyouFlgConstants.FLAG_ON);         // 現用フラグ（現用）
        ps.setInt(++index, GenyouFlgConstants.FLAG_ON);         // 現用フラグ（現用）
        ps.setInt(++index, paramBO.getReUaNo());                // RE・UA 番号
        ps.setInt(++index, paramBO.getSerialChNo());            // チャネル番号
        ps.setString(++index, paramBO.getShoriNo());            // 処理番号
        ps.setInt(++index, ContlKbnCdConstants.SERIAL);         // 制御区分（シリアル一般）
        ps.setInt(++index, ContlKbnCdConstants.SERIAL_MACS);    // 制御区分（シリアルMACS）
        ps.setInt(++index, IraiStsCdConstants.REQUEST);         // 依頼状態（依頼中）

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

            SerialCtrlResultUpdTargetSpecifyBO record = new SerialCtrlResultUpdTargetSpecifyBO();

            record.setSeigyoGid(rs.getLong("A_SEIGYO_GID"));
            record.setSeigyoMdt(rs.getString("A_SEIGYO_MDT"));
            record.setContlKbn(rs.getInt("A_CONTL_KBN"));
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
 * $Log: SerialCtrlResultUpdTargetSpecifyDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
