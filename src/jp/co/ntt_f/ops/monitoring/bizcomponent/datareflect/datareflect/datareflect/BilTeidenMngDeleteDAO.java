package jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.datareflect;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
//CW22-0170SI追加行
import jp.co.ntt_f.ops.common.bizcomponent.data.DataSaFlgConstants;
import jp.co.ntt_f.ops.common.bizcomponent.data.DataSakuseiBO;
import jp.co.ntt_f.ops.common.util.db.AbstractDeleteDAO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] データ作成識別がビルの場合に、
 *            ビル停電管理Enから対象ビルを削除するクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/01/23 v2_2-18新規</p>
 * <p>[履 歴] 2007/03/14 CW22-0170SI バグ修正</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * @author 2007/01/23 増子 涼介 v2_2-18初版
 * @author 2007/03/14 増子 涼介 CW22-0170SI バグ修正
 */
public final class BilTeidenMngDeleteDAO extends AbstractDeleteDAO {

    /**
     * 履歴情報格納変数。
     */
    private static final String rcsid = "$Id: BilTeidenMngDeleteDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(BilTeidenMngDeleteDAO.class);

    /**
     * 実行機能名（処理名）です。
     */
    private static final String FUNCTION_NAME = "ビル停電管理En対象ビル削除処理";

    /**
     * ヒント句です。
     */
    //CW22-0170SI変更開始
    //private static final String HINT = DBUtil.createDelHint("", "BilTeidenMngDeleteDAO");
    private static final String HINT =
        DBUtil.createDelHint("PUSH_SUBQ INDEX(E_BILTEIDEN_MNG E_BILTEIDEN_MNG_U1)",
                "BilTeidenMngDeleteDAO");

    /**
     * ヒント句２です。
     */
    private static final String HINT2 =
        DBUtil.createDelHint("INDEX(ES_KIKIBILL_KS PK_ES_KIKIBILL_KS)",
                "INDEX(E_KIKIBILL E_KIKIBILL_P");
    //CW22-0170SI変更終了

    /**
     * SQLです。
     */
    //CW22-0170SI変更開始
    //private static final String DELETE_SQL =
    //                  "DELETE "
    //                + HINT
    //                + " FROM"
    //                + " E_BILTEIDEN_MNG"    //ビル停電管理Ｅｎ
    //                + " WHERE"
    //                + " E_BILTEIDEN_MNG.A_BILL_ID = ( " //ビルＩＤ
    //                    + " SELECT"
    //                    + " A_BILL_ID"  //ビルＩＤ
    //                    + " FROM"
    //                    + " E_KIKIBILL" //ビルＥｎ
    //                    + " WHERE"
    //                    + " E_KIKIBILL.A_BILL_RID = ( " //ビル履歴ＩＤ
    //                        + " SELECT"
    //                        + " A_BILL_RID"     //ビル履歴ＩＤ
    //                        + " FROM"
    //                        + " ES_KIKIBILL_KS" //ビルＥｎ
    //                        + " WHERE"
    //                        + " ES_KIKIBILL_KS.A_DATA_SAKUSEI_ID = ?"  //データ作成ＩＤ
    //                        + " AND"
    //                        + " ES_KIKIBILL_KS.A_DATA_SA_FLG = 5 ))";     //データ作成フラグ
    private static final String DELETE_SQL =
        "DELETE "
        + HINT
        + " FROM"
        + " E_BILTEIDEN_MNG"    //ビル停電管理En
        + " WHERE"
        + " E_BILTEIDEN_MNG.A_BILL_ID IN ("
        + " SELECT "
        + " E_KIKIBILL.A_BILL_ID"
        + HINT2
        + " FROM"
        + " E_KIKIBILL, ES_KIKIBILL_KS"
        + " WHERE E_KIKIBILL.A_BILL_RID = ES_KIKIBILL_KS.A_BILL_RID"
        + " AND A_DATA_SAKUSEI_ID = ?"  //データ作成ＩＤ
        + " AND A_DATA_SA_FLG = '" + DataSaFlgConstants.BEFORE_UPDATE + "'"   //データ作成フラグ（更新前）
        + " MINUS"
        + " SELECT "
        + " E_KIKIBILL.A_BILL_ID"
        + HINT2
        + " FROM"
        + " E_KIKIBILL, ES_KIKIBILL_KS"
        + " WHERE E_KIKIBILL.A_BILL_RID = ES_KIKIBILL_KS.A_BILL_RID"
        + " AND A_DATA_SAKUSEI_ID = ?"
        + " AND A_DATA_SA_FLG IN ("
        + "'" + DataSaFlgConstants.AFTER_UPDATE + "',"  //データ作成フラグ（更新後）
        + "'" + DataSaFlgConstants.INSERT + "'))";   //データ作成フラグ（追加）
    //CW22-0170SI変更終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public BilTeidenMngDeleteDAO(String userId) {
        super(FUNCTION_NAME, userId);
    }

    /**
     * <p>[概 要] SQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return SQL文
     */
    protected String createSql(IBusinessObject bo) {
        return DELETE_SQL;
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
     public BilTeidenMngDeleteDAO() {
         this(null);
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

        DataSakuseiBO dbo = (DataSakuseiBO)bo;
        // データ作成ＩＤ
        ps.setLong(1, dbo.getDataSakuseiId());
        //CW22-0170SI追加行
        ps.setLong(2, dbo.getDataSakuseiId());

        return ps;
    }
}

/*
 * $Log: BilTeidenMngDeleteDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 * Revision 1.2  2007/03/22 05:06:23  r-masuko
 * SI修正(CW22-0170SI)
 *
 * Revision 1.1  2007/02/23 01:56:19  r-masuko
 * UT Complete(停電)
 *
 */