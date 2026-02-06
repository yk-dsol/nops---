package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.monitorreq;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.IDeleteDataAccessObject;
import jp.co.ntt_f.ops.common.bizcomponent.data.AbstractSchemaDAO;
import jp.co.ntt_f.ops.common.bizcomponent.data.DataSakuseiBO;
import jp.co.ntt_f.ops.common.constants.EngBatSbtCdConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 差分の設備運転状態（蓄電池）を削除するクラスです。</p>
 * <p>[詳 細] 監視装置に対して蓄電池（－４８Ｖ）、蓄電池（その他）
 *            両方ある場合は 蓄電池（その他）を削除します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/07/27 CWK2-0015MA 対応。</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/07/27 広瀬 直之 初版
 */
public final class EsUntenTmDblBattDeleteDAO extends AbstractSchemaDAO implements IDeleteDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EsUntenTmDblBattDeleteDAO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "設備運転状態（蓄電池）重複分削除処理";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createDelHint("", "EsUntenTmDblBattDeleteDAO");

    /**
     * SQL 文です。
     */
    private static final String SQL =
        "DELETE "
        + HINT + " "
        + "FROM "
        +     "ES_UNTEN_TM_KS "
        + "WHERE "
        +     "A_SOTI_ID IN ( "
        +         "SELECT "
        +             "A_SOTI_ID "
        +         "FROM "
        +             "ES_UNTEN_TM_KS "
        +         "WHERE "
        +             "A_DATA_SAKUSEI_ID = ? "
        +             "AND "
        +             "A_ENGBATSBT_CD = '" + EngBatSbtCdConstants.BAT_48V + "') "
        +     "AND "
        +     "A_ENGBATSBT_CD = '" + EngBatSbtCdConstants.BAT_OTHER + "' "
        +     "AND "
        +     "A_DATA_SAKUSEI_ID = ? ";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param userId ユーザID
     */
    public EsUntenTmDblBattDeleteDAO(BusinessComponentContext context, String userId) {
        super(context, FUNCTION_NAME, userId);
    }

    /**
     * <p>[概 要] 削除処理を行なうメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param bo ビジネスオブジェクト
     * @return 削除件数
     * @throws SQLException データベースアクセスエラーの場合
     */
    public int delete(DBConnection conn, IBusinessObject bo)
            throws SQLException {
        PreparedStatement pstmt = null;
        int count = 0;

        DataSakuseiBO reqBo = (DataSakuseiBO)bo;

        try {
            pstmt = conn.prepareStatement(SQL);
            int index = 0;
            pstmt.setLong(++index, reqBo.getDataSakuseiId());
            pstmt.setLong(++index, reqBo.getDataSakuseiId());

            count = pstmt.executeUpdate();
        } finally {
            if (pstmt != null) {
                try {
                    pstmt.close();
                } catch (SQLException e) {
                    writeWarningLog(e);
                }
            }
        }
        return count;
    }
}

/*
 * $Log: EsUntenTmDblBattDeleteDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
