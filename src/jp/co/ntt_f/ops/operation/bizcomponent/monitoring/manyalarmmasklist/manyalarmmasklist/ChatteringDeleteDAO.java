package jp.co.ntt_f.ops.operation.bizcomponent.monitoring.manyalarmmasklist.manyalarmmasklist;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractDeleteDAO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 多発警報マスク解除永続化クラスです。</p>
 * <p>[詳 細] 多発警報マスク解除に利用します。</p>
 * <p>[備 考] このクラスにてデータベースアクセスを行います。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 橋本 浩一
 */
public class ChatteringDeleteDAO extends AbstractDeleteDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ChatteringDeleteDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createDelHint("",
                    "ChatteringDeleteDAO");

    /**
     * 削除用のSQLです。
     */
    private static final String SQL = "DELETE "
                    + HINT
                    + " FROM"
                    + " E_CHATTERING "   // 多発警報設定
                    + " WHERE"
                    + " to_char(A_CHATT_SET_MDT, 'YYYY/MM/DD HH24:MI:SS') = ?"     // 設定日時
                    + " AND A_KEIHOU_CD = ?"                                  // 警報内容ＣＤ
                    + " AND A_KEIHOUSBT_CD = ?"                               // 警報種別ＣＤ
                    + " AND A_KEIHO_SIBT_CD = ?"                              // 警報識別ＣＤ
                    + " AND A_KEIHO_SIST_CD = ?"                              // 警報識別詳細ＣＤ
                    + " AND A_SOTI_ID = ?"                                    // 監視装置ＩＤ
                    + " AND A_TERM_ID = ?";                                   // 端末管理ＩＤ

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param functionName 実行機能名
     * @param userId ユーザID
     */
    public ChatteringDeleteDAO(String functionName, String userId) {
        super(functionName, userId);
    }

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行するSQL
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
        // 多発警報マスク値削除
        ManyAlarmMaskIFBO delBO = (ManyAlarmMaskIFBO) bo;
        ps.setString(1, delBO.getChattSetMdt());  // 設定日時
        ps.setInt(2, delBO.getKeihouCd());        // 警報内容ＣＤ
        ps.setInt(3, delBO.getKeihousbtCd());     // 警報種別ＣＤ
        ps.setInt(4, delBO.getKeihoSibtCd());     // 警報識別ＣＤ
        ps.setInt(5, delBO.getKeihoSistCd());     // 警報識別詳細ＣＤ
        ps.setString(6, delBO.getSotiId());       // 監視装置ＩＤ
        ps.setString(7, delBO.getTermId());       // 端末管理ＩＤ
        return ps;
    }
}

/*
 * $Log: ChatteringDeleteDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
