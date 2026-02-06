package jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.macsairconremotectrl;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.JotaiCdConstants;
import jp.co.ntt_f.ops.common.constants.YoukyuSbtConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 運転状態変更可否のチェック永続化クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 平田 幸士
 */
public final class AirconTemptSetupChgConfirmDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AirconTemptSetupChgConfirmDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "運転状態変更可否のチェック";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "AirconTemptSetupChgConfirmDAO");

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper
            MHH = MessageHandlerUtil.getMessageHandlingHelper(AirconTemptSetupChgConfirmDAO.class);

    /**
     * SQLです。
     */
    private static final String SQL
            = "SELECT"
            + HINT
            + " b.A_OND_ID AS COLUMN1"
            + " FROM"
            + " E_REQUEST a"
            + ",E_ONDO b"
            + " WHERE"
            + " a.A_SOTI_ID = ?"
            + " AND a.A_YOUKYU_SBT = ?"
            + " AND b.A_ONDG_ID = a.A_ONDG_ID"
            + " AND b.A_ZONE_NO = ?"
            + " AND b.A_UNIT_NO = ?"
            + " AND b.A_JYOTAI_CD = ?";


    //--------------------------------------------------------------------------
    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public AirconTemptSetupChgConfirmDAO(String newUserId) {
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

        AirconTemptSetupChgConfirmBO paramBO = (AirconTemptSetupChgConfirmBO) bo;

        // パラメータインデックス
        int index = 0;
        // 監視装置ID
        ps.setString(++index, paramBO.getSotiId());
        // 要求種別CD（遠隔制御）
        ps.setInt(++index, YoukyuSbtConstants.REMOTE_CONTROL);
        // ゾーン番号
        ps.setString(++index, paramBO.getZoneNo());
        // ユニット番号
        ps.setString(++index, paramBO.getUnitNo());
        // 状態情報CD（遠方）
        ps.setInt(++index, JotaiCdConstants.REMOTE);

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
        if (rs != null) {
            ResultSetWrap rsWrap = new ResultSetWrap(rs);
            while (rsWrap.next()) {
                AirconTemptSetupChgConfirmBO resultBO = new AirconTemptSetupChgConfirmBO();

                // 温度情報
                resultBO.setOndId(rsWrap.getLongNull("COLUMN1"));

                list.add(resultBO);
            }
        }

        return list;
    }
}
/*
 * $Log: AirconTemptSetupChgConfirmDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
