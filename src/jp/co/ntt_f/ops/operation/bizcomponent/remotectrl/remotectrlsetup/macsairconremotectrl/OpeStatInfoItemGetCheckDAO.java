package jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.macsairconremotectrl;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.UsKbnConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.message.eis.common.items.ShoriNo;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 運転状態情報項目の取得チェッククラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] CWK2-0228PT2対応により追加。</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/08/23 瀧宮 善正 初版
 */
public final class OpeStatInfoItemGetCheckDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: OpeStatInfoItemGetCheckDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "運転状態情報項目の取得チェック";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "OpeStatInfoItemGetCheckDAO");

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil.getMessageHandlingHelper(OpeStatInfoItemGetDAO.class);

    /**
     * SQLです。
     */
    private static final String SQL
                    = "SELECT"
                    + HINT
                    + "COUNT(b.A_SHORI_NO) CNT"
                    + " FROM"
                    + " E_SOTI a"
                    + ",E_SIKENKOMOKU b"
                    + " WHERE"
                    + " a.A_SOTI_ID = ?"
                    + " AND a.A_GENYOU_FLG = ?"
                    + " AND b.A_SIKENGRP_CD = a.A_SIKENGRP_CD"
                    + " AND b.A_US_KBN = ?"
                    + " AND b.A_SHORI_NO = ?";

    //--------------------------------------------------------------------------
    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public OpeStatInfoItemGetCheckDAO(String newUserId) {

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

        ReqMACSAirconOpeStatGroupIdGetParamBO paramBO = (ReqMACSAirconOpeStatGroupIdGetParamBO) bo;

        // パラメータインデックス
        int index = 0;
        // 監視装置ID
        ps.setString(++index, paramBO.getSotiId());
        // 現用フラグ「現用データ」
        ps.setInt(++index, GenyouFlgConstants.FLAG_ON);
        // 運転・試験区分「運転状態」
        ps.setInt(++index, UsKbnConstants.STATE_INFO);
        // 処理番号 「全ゾーン」
        ps.setString(++index, new ShoriNo((byte) 0xB3).toDBValue());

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
    protected List getResult(ResultSet rs) throws SQLException {

        List list = new ArrayList();

        // 検索結果
        while (rs.next()) {
            list.add(new Integer(rs.getInt("CNT")));

        }

        return list;

    }
}
/*
 * $Log: OpeStatInfoItemGetCheckDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

