package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.monitorreq;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collection;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.ISelectDataAccessObject;
import jp.co.ntt_f.ops.common.bizcomponent.data.AbstractSchemaDAO;
import jp.co.ntt_f.ops.common.bizcomponent.data.DataSakuseiBO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] サーバ管理テーブルからサーバ管理ＩＤを取得するクラスです。</p>
 * <p>[詳 細] 簡易ＲＥ・通信サーバ接続管理テーブルに追加する際のパラメータを取得します。</p>
 * <p>[備 考] 条件：接続装置識別＝2(簡易RE)</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2017/06/15 III-V1-4 対応。</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.2 $</p>
 * @author 坪井 誠
 * @author 2017/06/15 小池 弘幸 III-V1-4 変更
 */
public final class EServerSelectBilDAO extends AbstractSchemaDAO implements ISelectDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EServerSelectBilDAO.java,v 1.2 2017/06/20 04:33:10 h-koike Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "サーバー管理テーブル検索機能";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "EServerSelectBilDAO");

    /**
     * 検索用の SQL 文です。
     */
    private String selectSql;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param userId ユーザID
     */
    public EServerSelectBilDAO(BusinessComponentContext context, String userId) {
        super(context, FUNCTION_NAME, userId);

        StringBuffer bf = new StringBuffer();
        bf.append("SELECT ");
        bf.append(HINT + " ");
        bf.append   ("A.A_SERVERM_ID ");   // サーバ管理ＩＤ
        bf.append("FROM ");
        bf.append   ("E_SERVER A ");
        bf.append("WHERE ");
        bf.append   ("A.A_OPSSBT_CD = ? ");    // 東西ＯＰＣ識別ＣＤ
        bf.append   ("AND ");
        bf.append   ("A.A_SERVER_SBT = 1 ");   // サーバ種別 ⇒ 1：通信サーバ（固定）
        bf.append   ("AND ");
        bf.append   ("A.A_CONCT_FLG = 2 ");    // 接続装置識別 ⇒ 2：簡易ＲＥ（固定）
        bf.append   ("AND ");
        bf.append   ("A.A_SERVER_GRP_NO = ( ");
        bf.append       ("SELECT ");
        bf.append           ("MIN(B.A_SERVER_GRP_NO) ");
        bf.append       ("FROM ");
        bf.append           ("E_SERVER B ");
        bf.append       ("WHERE ");
        bf.append           ("B.A_OPSSBT_CD = ? ");    // 東西ＯＰＣ識別ＣＤ
        bf.append           ("AND ");
        bf.append           ("B.A_SERVER_SBT = 1 ");   // サーバ種別 ⇒ 1：通信サーバ（固定）
        bf.append           ("AND ");
        bf.append           ("B.A_CONCT_FLG = 2) ");   // 接続装置識別 ⇒ 2：簡易ＲＥ（固定）
        bf.append("ORDER BY A.A_SERVERM_ID ");
        selectSql = bf.toString();
    }

    /**
     * <p>[概 要] 検索処理を行なうメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/15 III-V1-4 変更</p>
     * @param conn DBConnection オブジェクト
     * @param bo ビジネスオブジェクト
     * @return 登録件数
     * @throws SQLException データベースアクセスエラーの場合
     */
    public Collection select(DBConnection conn, IBusinessObject bo)
            throws SQLException {

        PreparedStatement pstmt = null;
        ResultSet rs = null;
        ArrayList lst = new ArrayList();

        DataSakuseiBO dataSakuseiBO = (DataSakuseiBO)bo;

        try {
            pstmt = conn.prepareStatement(selectSql);
            pstmt.setInt(1, dataSakuseiBO.getOpcSbtCd());   // 東西ＯＰＣ識別ＣＤ
            pstmt.setInt(2, dataSakuseiBO.getOpcSbtCd());   // 東西ＯＰＣ識別ＣＤ

            rs = pstmt.executeQuery();

            if (rs.next()) {
                EServerBO eServerBO = new EServerBO();
                eServerBO.setServerManageId(rs.getBigDecimal("A_SERVERM_ID"));

                lst.add(eServerBO);
            }
        } finally {
            //III-V1-4 対応 追加開始
            if (rs != null) {
                try {
                    rs.close();
                } catch (SQLException e) {
                    writeWarningLog(e);
                }
            }
            //III-V1-4 対応 追加終了
            if (pstmt != null) {
                try {
                    pstmt.close();
                } catch (SQLException e) {
                    writeWarningLog(e);
                }
            }
        }
        return lst;
    }

}

/*
 * $Log: EServerSelectBilDAO.java,v $
 * Revision 1.2  2017/06/20 04:33:10  h-koike
 * III-V1-4 APポーティング：コーディング完了
 *
 */
