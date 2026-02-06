package jp.co.ntt_f.ops.operation.bizcomponent.support.operatorfirstactionsupport.taiounoticeinfowiz.update;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractDeleteDAO;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.taiounoticeinfowiz.TaiouNoticeInfoWizReqBO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] アラーム条件削除DAOです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2007/12/20 v3_2-35 新規</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2008/01/11 富永　賢士 初版
 */
public class TaiouNoticeInfoWizUpdNoticeInfoDeleteDAO extends AbstractDeleteDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TaiouNoticeInfoWizUpdNoticeInfoDeleteDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "アラーム条件削除DAO";

    /**
     * ヒント句です。
     */
    private static final String HINT_TMP = " INDEX(J E_SYALM_SET_JO_N1)";

    /**
     * ヒント句の作成です。
     */
    private static final String HINT =
        DBUtil.createDelHint(HINT_TMP, "TaiouSysalmWizUpdSysalmDeleteDAO");

    /**
     * 削除用の SQL 文です。
     */
    private static final String DELETE_SQL =
       "DELETE "
        + HINT
        + " FROM E_SYALM_SET_JO"
        + " WHERE A_ALM_SET_JO_ID = ?";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public TaiouNoticeInfoWizUpdNoticeInfoDeleteDAO(String newUserId) {
        super (FUNCTION_NAME, newUserId);
    }

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 必ず実装して下さい。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject bo) {
        return DELETE_SQL;
    }

    /**
     * <p>[概 要] SQLのパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 必ず実装して下さい。</p>
     * @param ps パラメタを設定するプリペアドステートメント
     * @param bo ビジネスオブジェクト
     * @return パラメタが設定されたプリペアドステートメント
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected PreparedStatement setParameter(
                PreparedStatement ps, IBusinessObject bo) throws SQLException {

        // BOの作成
        TaiouNoticeInfoWizReqBO reqBO = (TaiouNoticeInfoWizReqBO)bo;

        // SQLのパラメータ
        ps.setLong(1, reqBO.getKeyData().getJokenId());

        return ps;
    }

}

/*
 * $Log: TaiouNoticeInfoWizUpdNoticeInfoDeleteDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
