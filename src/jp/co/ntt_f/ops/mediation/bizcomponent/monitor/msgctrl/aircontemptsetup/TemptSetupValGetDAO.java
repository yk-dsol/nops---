package jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.aircontemptsetup;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.IraiStsCdConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 温度設定値情報の取得永続化クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/06/21 CWK2-0079 PT2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 原口 雅則
 * @author 2006/06/21 梅崎 聡 CWK2-0079 PT2 故障対応
 */
public class TemptSetupValGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TemptSetupValGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 処理名です。
     */
    private static final String FUNCTION_NAME = "温度設定値情報の取得";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("",
                    "TemptSetupValGetDAO");

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(TemptSetupValGetDAO.class);

    /**
     * SQLです。
     */
    private static final String SQL = "SELECT "
                    + HINT
                    + " B.A_SOTI_ID"
                    + ", C.A_SEIGYO_GID"
                    + ", C.A_SEIGYO_MDT"
                    + ", D.A_ONDG_ID"
                    + " FROM"
                    + " E_XFER A"
                    + ", E_SOTI B"
                    + ", E_SEIGYO_REQ C"
                    // CWK2-0079 PT2 修正開始
//                  + ", (SELECT"
//                  +     " RQ.A_YOUKYUK_ID AS A_YOUKYUK_ID,"
//                  +     " OG.A_ONDG_ID AS A_ONDG_ID"
//                  +     " FROM E_REQUEST RQ, E_ONDOGROUP OG"
//                  +    " WHERE RQ.A_ONDG_ID = OG.A_ONDG_ID"
//                  +    ") D"
//                  + ", E_REQUEST E"
                    + ", E_REQUEST D"
                    // CWK2-0079 PT2 修正終了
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
                    // CWK2-0079 PT2 修正開始
//                  + " D.A_YOUKYUK_ID(+) = C.A_YOUKYUK_ID"
//                  + " AND"
//                  + " E.A_YOUKYUK_ID = C.A_YOUKYUK_ID";
                    + " D.A_YOUKYUK_ID = C.A_YOUKYUK_ID";
                    // CWK2-0079 PT2 修正終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public TemptSetupValGetDAO(String userId) {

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

        TemptSetupValGetBO paramBO = (TemptSetupValGetBO) bo;
        int index = 0;

        ps.setString(++index, paramBO.getCenterDivId());        // センタ接続装置ID
        ps.setInt(++index, paramBO.getReUaNo());                // RE・UA 番号
        ps.setInt(++index, GenyouFlgConstants.FLAG_ON);         // 現用フラグ：現用
        ps.setInt(++index, GenyouFlgConstants.FLAG_ON);         // 現用フラグ：現用
        ps.setInt(++index, paramBO.getReUaNo());                // RE・UA 番号
        ps.setInt(++index, paramBO.getSerialChNo());            // シリアルチャネル番号
        ps.setInt(++index, IraiStsCdConstants.REQUEST);         // 依頼状態ＣＤ：依頼中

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
            ResultSetWrap wrap = new ResultSetWrap(rs);
            TemptSetupValGetBO record = new TemptSetupValGetBO();

            record.setSotiId(wrap.getString("A_SOTI_ID"));
            record.setSeigyoGid(wrap.getLong("A_SEIGYO_GID"));
            record.setSeigyoMdt(wrap.getString("A_SEIGYO_MDT"));
            record.setOndgId(wrap.getLongNull("A_ONDG_ID"));

            lst.add(record);
        }
        return lst;
    }
}

/*
 * $Log: TemptSetupValGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
