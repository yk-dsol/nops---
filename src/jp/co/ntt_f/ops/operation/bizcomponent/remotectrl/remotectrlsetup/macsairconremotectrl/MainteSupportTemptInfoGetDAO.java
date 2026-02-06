package jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.macsairconremotectrl;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 保守支援Ｗｅｂ温度情報の取得永続化クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 中嶋 崇明
 */
public final class MainteSupportTemptInfoGetDAO
        extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MainteSupportTemptInfoGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "保守支援Ｗｅｂ温度情報の取得";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "MainteSupportTemptInfoGetDAO");

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
            = MessageHandlerUtil.getMessageHandlingHelper(MainteSupportTemptInfoGetDAO.class);

    /**
     * SQLです。
     */
    private static final String SQL
            = "SELECT"
                + HINT
                + " A.A_ERROR_CD AS COLUMN1"
                + ",A.A_ZONE_NO AS COLUMN2"
                + ",A.A_UNIT_NO AS COLUMN3"
                + ",A.A_UNTN_CD AS COLUMN4"
                + ",A.A_JYOTAI_CD AS COLUMN5"
                + ",A.A_ONDO_SET_S AS COLUMN6"
                + ",A.A_ONDO_SET_H AS COLUMN7"
                + ",A.A_UKETUKE_CD AS COLUMN8"
                + " FROM"
                + " E_ONDO A"
                + " WHERE"
                + " A.A_ONDG_ID = ?"
                + " AND A.A_SOTI_ID = ?"
                + " AND A.A_ZONE_NO = ?"
                + " AND A.A_TIME = ("
                + "SELECT"
                + " MAX(B.A_TIME)"
                + " FROM"
                + " E_ONDO B"
                + " WHERE"
                + " B.A_ONDG_ID = A.A_ONDG_ID"
                + " AND B.A_TIME = A.A_TIME"
                + " AND B.A_ZONE_NO = A.A_ZONE_NO)"
                + " ORDER BY"
                + " COLUMN2"
                + ",COLUMN3";


    //--------------------------------------------------------------------------
    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public MainteSupportTemptInfoGetDAO(String newUserId) {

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

        // SQL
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

        MainteSupportTemptInfoGetBO paramBO = (MainteSupportTemptInfoGetBO) bo;

        // パラメータインデックス
        int index = 0;
        // 温度グループID
        ps.setLong(++index, paramBO.getOndgId());
        // 監視装置ID
        ps.setString(++index, paramBO.getSotiId());
        // ゾーン番号
        ps.setString(++index, paramBO.getCondZoneNo());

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
                MainteSupportTemptInfoGetBO resultBO = new MainteSupportTemptInfoGetBO();

                // エラーCD
                resultBO.setErrorCd(rsWrap.getString("COLUMN1"));
                // ゾーン番号
                resultBO.setZoneNo(rsWrap.getString("COLUMN2"));
                // MACS空調ユニット番号
                resultBO.setUnitNo(rsWrap.getString("COLUMN3"));
                // 運転モードCD
                resultBO.setUntnCd(rsWrap.getIntNull("COLUMN4"));
                // 状態情報CD
                resultBO.setJyotaiCd(rsWrap.getIntNull("COLUMN5"));
                // 吸込み温度設定値
                resultBO.setOndoSetS(rsWrap.getString("COLUMN6"));
                // 吹出し温度設定値
                resultBO.setOndoSetH(rsWrap.getString("COLUMN7"));
                // 受付コード
                resultBO.setUketukeCd(rsWrap.getIntNull("COLUMN8"));
                list.add(resultBO);
            }
        }

        return list;
    }
}
/*
 * $Log: MainteSupportTemptInfoGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
