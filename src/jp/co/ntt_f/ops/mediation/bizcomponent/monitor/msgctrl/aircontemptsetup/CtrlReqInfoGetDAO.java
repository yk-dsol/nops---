package jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.aircontemptsetup;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.IraiStsCdConstants;
import jp.co.ntt_f.ops.common.constants.YoukyuSbtConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 制御依頼情報の取得永続化クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 原口 雅則
 */
public class CtrlReqInfoGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CtrlReqInfoGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 処理名です。
     */
    private static final String FUNCTION_NAME = "制御依頼情報の取得";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("",
                    "CtrlReqInfoGetDAO");

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(CtrlReqInfoGetDAO.class);

    /**
     * SQLです。
     */
    private static final String SQL = "SELECT "
                    + HINT
                    + " A.A_SEIGYO_GID"
                    + ", A.A_SEIGYO_MDT"
                    + ", A.A_SOTI_ID"
                    + ", B.A_ONDG_ID"
                    + " FROM"
                    + " E_SEIGYO_REQ A"
                    + ", E_REQUEST B"
                    + " WHERE"
                    + " A.A_RE_UA_NO = ?"
                    + " AND"
                    + " A.A_SERIAL_CH_NO = ?"
                    + " AND"
                    + " A.A_ZONE_NO = ?"
                    + " AND"
                    + " A.A_IRAI_STS_CD = ?"
                    + " AND"
                    + " B.A_YOUKYUK_ID = A.A_YOUKYUK_ID"
                    + " AND"
                    + " B.A_YOUKYU_SBT = ?";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public CtrlReqInfoGetDAO(String userId) {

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

        CtrlReqInfoGetBO paramBO = (CtrlReqInfoGetBO) bo;
        int index = 0;

        ps.setInt(++index, paramBO.getReUaNo());                // RE・UA 番号
        ps.setInt(++index, paramBO.getSerialChNo());            // シリアルチャネル番号
        ps.setString(++index, paramBO.getZoneNo());             // ゾーン番号
        ps.setInt(++index, IraiStsCdConstants.REQUEST);         // 依頼状態ＣＤ：依頼中
        ps.setInt(++index, YoukyuSbtConstants.REMOTE_CONTROL);  // 要求種別：遠隔制御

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
            CtrlReqInfoGetBO record = new CtrlReqInfoGetBO();

            record.setSeigyoGid(rs.getLong("A_SEIGYO_GID"));
            record.setSeigyoMdt(rs.getString("A_SEIGYO_MDT"));
            record.setSotiId(rs.getString("A_SOTI_ID"));
            record.setOndgId(rs.getLong("A_ONDG_ID"));

            lst.add(record);
        }
        return lst;
    }
}

/*
 * $Log: CtrlReqInfoGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
