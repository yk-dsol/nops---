package jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.relayctrl;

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
 * <p>[概 要] リレー制御結果更新対象の特定永続化クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 原口 雅則
 */
public class RelayCtrlResultUpdTargetSpecifyDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RelayCtrlResultUpdTargetSpecifyDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 処理名です。
     */
    private static final String FUNCTION_NAME = "リレー制御結果更新対象の特定";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("",
                    "RelayCtrlResultUpdTargetSpecifyDAO");

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(RelayCtrlResultUpdTargetSpecifyDAO.class);

    /**
     * SQLです。
     */
    private static final String SQL = "SELECT "
                    + HINT
                    + " C.A_SEIGYO_MDT"
                    + ", C.A_SEIGYO_GID"
                    + ", C.A_ENKSE_ID"
                    + ", C.A_YOUKYUK_ID"
                    + " FROM"
                    + " E_XFER A"
                    + ", E_SOTI B"
                    + ", E_SEIGYO_REQ C"
                    + ", E_REQUEST D"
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
                    + " C.A_CONTL_KBN = ?"
                    + " AND"
                    + " C.A_IRAI_STS_CD = ?"
                    + " AND"
                    + " D.A_YOUKYUK_ID = C.A_YOUKYUK_ID"
                    + " ORDER BY"
                    + " A_SEIGYO_MDT";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public RelayCtrlResultUpdTargetSpecifyDAO(String userId) {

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

        RelayCtrlResultUpdTargetSpecifyBO paramBO = (RelayCtrlResultUpdTargetSpecifyBO) bo;

        ps.setString(1, paramBO.getCenterDivId());      // センタ接続ＩＤ
        ps.setInt(2, paramBO.getReUaNo());              // 情報転送装置ＵＡ
        ps.setInt(3, GenyouFlgConstants.FLAG_ON);       // 現用フラグ：現用
        ps.setInt(4, GenyouFlgConstants.FLAG_ON);       // 現用フラグ：現用
        ps.setInt(5, paramBO.getReUaNo());              // 情報転送装置ＵＡ
        ps.setInt(6, ContlKbnCdConstants.RELAY);        // 制御区分：リレー制御
        ps.setInt(7, IraiStsCdConstants.REQUEST);       // 依頼状態ＣＤ：依頼中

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
            RelayCtrlResultUpdTargetSpecifyBO record = new RelayCtrlResultUpdTargetSpecifyBO();

            record.setSeigyoMdt(rs.getString("A_SEIGYO_MDT"));
            record.setSeigyoGid(rs.getLong("A_SEIGYO_GID"));
            record.setEnkseId(rs.getLong("A_ENKSE_ID"));
            record.setYoukyukId(rs.getLong("A_YOUKYUK_ID"));

            lst.add(record);
        }
        return lst;
    }
}

/*
 * $Log: RelayCtrlResultUpdTargetSpecifyDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
