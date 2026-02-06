package jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.macsairconremotectrl;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.MultipurpCodeManager;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 温度設定値情報の取得永続化クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 中嶋 崇明
 */
public final class TemptSetupValInfoGetDAO
        extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TemptSetupValInfoGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "温度設定値情報の取得";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "TemptSetupValInfoGetDAO");

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
            = MessageHandlerUtil.getMessageHandlingHelper(TemptSetupValInfoGetDAO.class);

    /**
     * SQLです。
     */
    private static final String SQL
            = "SELECT"
            + HINT
            + " a.A_TIME AS COLUMN1"
            + ",a.A_ERROR_CD AS COLUMN2"
            + ",a.A_ZONE_NO AS COLUMN3"
            + ",a.A_UNIT_NO AS COLUMN4"
            + ",a.A_ONDO AS COLUMN5"
            + ",a.A_UKETUKE_CD AS COLUMN6"
            + ",a.A_UNTN_CD AS COLUMN7"
            + ",a.A_JYOTAI_CD AS COLUMN8"
            + ",a.A_ONDO_SET_S AS COLUMN9"
            + ",a.A_ONDO_SET_H AS COLUMN10"
            + ",c.A_CODE_PROP1 AS COLUMN11"
            + ",DECODE(d.A_MESSAGE_NYU , NULL , '？' , d.A_MESSAGE_NYU) AS COLUMN12"
            + " FROM"
            + " E_ONDO a"
            + ",("
            + "SELECT"
            + " b.A_ZONE_NO AS A_ZONE_NO"
            + ",MAX(b.A_TIME) AS A_TIME"
            + " FROM"
            + " E_ONDO b"
            + " WHERE"
            + " b.A_ONDG_ID = ?"
            + " GROUP BY"
            + " b.A_ZONE_NO"
            + ") b"
            + ",E_MULTIPURP_CODE c"
            + ",E_ERROR d"
            + " WHERE"
            + " a.A_ONDG_ID = ?"
            + " AND a.A_TIME = b.A_TIME"
            + " AND a.A_ZONE_NO = b.A_ZONE_NO"
            + " AND c.A_CODE_PROP = a.A_JYOTAI_CD"
            + " AND c.A_MULTCODE_ID = ?"
            + " AND c.A_YUKO_FROM_DT (+) <= SYSDATE"
            + " AND c.A_YUKO_END_DT (+) > SYSDATE"
            + " AND d.A_ERROR_CD(+) = a.A_ERROR_CD"
            + " ORDER BY"
            + " COLUMN3"
            + ",COLUMN4";


    //--------------------------------------------------------------------------
    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public TemptSetupValInfoGetDAO(String newUserId) {

        super(FUNCTION_NAME, newUserId);
    }


    //--------------------------------------------------------------------------
    /**
     * <p>[概 要] SQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return SQL文
     */
    protected String createSql(IBusinessObject bo) {

        // SQLの作成
        StringBuffer sql = new StringBuffer(SQL);

        return sql.toString();
    }


    /**
     * <p>[概 要] SQLのパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ps PreparedStatementオブジェクト
     * @param bo ビジネスオブジェクト
     * @return PreparedStatementオブジェクト
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected PreparedStatement setParameter(PreparedStatement ps, IBusinessObject bo)
            throws SQLException {

        TemptSetupValInfoGetBO paramBO = (TemptSetupValInfoGetBO) bo;

        // パラメータインデックス
        int index = 0;
        // 温度情報グループID
        ps.setLong(++index, paramBO.getOndgId());
        // 温度情報グループID
        ps.setLong(++index, paramBO.getOndgId());
        // 汎用コードＩＤ（状態情報）
        ps.setString(++index, MultipurpCodeManager.STATUS_INFO);

        return ps;
    }


    /**
     * <p>[概 要] SQL実行結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rs ResultSetオブジェクト
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected List getResult(ResultSet rs)
            throws SQLException {

        List list = new ArrayList();

        // 検索結果
        if (rs != null) {
            ResultSetWrap rsWrap = new ResultSetWrap(rs);
            while (rsWrap.next()) {
                TemptSetupValInfoGetBO resultBO = new TemptSetupValInfoGetBO();

                // 時計情報
                resultBO.setTime(rsWrap.getTimestamp("COLUMN1"));
                // エラーCD
                resultBO.setErrorCd(rsWrap.getString("COLUMN2"));
                // ゾーン番号
                resultBO.setZoneNo(rsWrap.getString("COLUMN3"));
                // MACS空調ユニット番号
                resultBO.setUnitNo(rsWrap.getString("COLUMN4"));
                // 室内温度
                resultBO.setOndo(rsWrap.getString("COLUMN5"));
                // 受付結果CD
                resultBO.setUketukeCd(rsWrap.getInt("COLUMN6"));
                // 運転モードCD
                resultBO.setUntnCd(rsWrap.getInt("COLUMN7"));
                // 状態情報CD
                resultBO.setJyotaiCd(rsWrap.getInt("COLUMN8"));
                // 吸込み温度設定値
                resultBO.setOndoSetS(rsWrap.getString("COLUMN9"));
                // 吹出し温度設定値
                resultBO.setOndoSetH(rsWrap.getString("COLUMN10"));
                // 状態情報
                resultBO.setJyotai(rsWrap.getString("COLUMN11"));
                // メッセージ内容
                resultBO.setMessageNyu(rsWrap.getString("COLUMN12"));

                list.add(resultBO);
            }
        }

        return list;
    }
}
/*
 * $Log: TemptSetupValInfoGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
