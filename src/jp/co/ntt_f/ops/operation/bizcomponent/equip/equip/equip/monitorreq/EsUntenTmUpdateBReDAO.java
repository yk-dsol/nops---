package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.monitorreq;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.IUpdateDataAccessObject;
import jp.co.ntt_f.ops.common.bizcomponent.data.AbstractSchemaDAO;
import jp.co.ntt_f.ops.common.bizcomponent.data.EquipConstants;
// CWK2-0117FC 削除開始
//import jp.co.ntt_f.ops.common.constants.EngBatSbtCdConstants;
// CWK2-0117FC 削除終了
import jp.co.ntt_f.ops.common.util.db.PreparedStatementWrap;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 設備運転状態テーブルを更新するクラスBです。</p>
 * <p>[詳 細] ES_UNTEN_TMテーブル更新クラスです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 坂田 一弘
 * @author 2006/06/05 広瀬 直之 CWK2-0117FC
 */
public final class EsUntenTmUpdateBReDAO extends AbstractSchemaDAO implements IUpdateDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EsUntenTmUpdateBReDAO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "設備運転状態テーブル更新機能B";

    /**
     * ヒント句（LOCK）です。
     */
    private static final String HINT_LOCK = DBUtil.createSelHint("", "EsUntenTmUpdateBReDAO");

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createUpdHint("", "EsUntenTmUpdateBReDAO");

    /**
     * LOCK用のSQL文です。
     */
    private String lockSql;

    /**
     * 更新用の SQL 文です。
     */
    private String updateSql;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param userId ユーザID
     */
    public EsUntenTmUpdateBReDAO(BusinessComponentContext context, String userId) {
        super(context, FUNCTION_NAME, userId);

        StringBuffer lockBf = new StringBuffer();
        lockBf.append("SELECT ");
        lockBf.append(HINT_LOCK + " ");
        lockBf.append   ("A_SOTI_ID ");
        lockBf.append("FROM ");
        lockBf.append   (concatWkSchemaNm("ES_UNTEN_TM_KS "));
        lockBf.append("WHERE ");
        lockBf.append   ("A_DATA_SAKUSEI_ID = ? ");             // データ作成要求管理ＩＤ
        lockBf.append   ("AND ");
        lockBf.append   ("A_SOTI_ID = ? ");                     // 監視装置ＩＤ
        lockBf.append   ("AND ");
        // CWK2-0117FC 修正開始
        //lockBf.append   ("A_ENGBATSBT_CD <> '").append(EngBatSbtCdConstants.ENGINE).append("' ");    // エンジン・蓄電池ＣＤ
        lockBf.append   ("A_ENGBATSBT_CD = ? ");
        // CWK2-0117FC 修正終了
        lockBf.append("FOR UPDATE NOWAIT ");
        lockSql = lockBf.toString();

        StringBuffer upBf = new StringBuffer();
        upBf.append("UPDATE ");
        upBf.append(HINT + " ");
        upBf.append   (concatWkSchemaNm("ES_UNTEN_TM_KS "));    // 設備監視．ビル
        upBf.append("SET ");
        upBf.append   ("A_UNTEN_IM_TM = ?, ");                  // 運転可能初期時間（分）
        upBf.append   ("A_REC_TIMESTAMP = SYSDATE, ");          // レコード更新日時
        upBf.append   ("A_REC_UPDATE_ID = '").append(EquipConstants.REC_UPDATE_ID).append("' ");   // レコード更新者
        upBf.append("WHERE ");
        upBf.append   ("A_DATA_SAKUSEI_ID = ? ");               // データ作成要求管理ＩＤ
        upBf.append   ("AND ");
        upBf.append   ("A_SOTI_ID = ? ");                       // 監視装置ＩＤ
        upBf.append   ("AND ");
        // CWK2-0117FC 修正開始
        //upBf.append   ("A_ENGBATSBT_CD <> '").append(EngBatSbtCdConstants.ENGINE).append("' ");    // エンジン・蓄電池ＣＤ
        upBf.append   ("A_ENGBATSBT_CD = ? ");
        // CWK2-0117FC 修正終了
        updateSql = upBf.toString();
    }

    /**
     * <p>[概 要] 検索（LOCK）処理を行なうメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param bo ビジネスオブジェクト
     * @return 取得項目
     * @throws SQLException データベースアクセスエラーの場合
     */
    public ArrayList select(DBConnection conn, IBusinessObject bo)
            throws SQLException {
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        EsUntenTmBO esUntenTmBo = (EsUntenTmBO)bo;
        ArrayList list = new ArrayList();

        try {
            pstmt = conn.prepareStatement(lockSql);
            int index = 0;
            pstmt.setLong(++index, esUntenTmBo.getDataSakuseiId()); // データ作成要求管理ID
            pstmt.setString(++index, esUntenTmBo.getCKansiId());      // 監視装置ＩＤ
            // CWK2-0117FC 追加行
            pstmt.setString(++index, esUntenTmBo.getAEngbatsbtCd());

            rs = pstmt.executeQuery();
            while (rs.next()) {
                list.add(rs.getString("A_SOTI_ID"));
            }

        } finally {
            if (rs != null) {
                try {
                    rs.close();
                } catch (SQLException e) {
                    writeWarningLog(e);
                }
            }
            if (pstmt != null) {
                try {
                    pstmt.close();
                } catch (SQLException e) {
                    writeWarningLog(e);
                }
            }
        }
        return list;
    }

    /**
     * <p>[概 要] 更新処理を行なうメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param bo ビジネスオブジェクト
     * @return 更新件数
     * @throws SQLException データベースアクセスエラーの場合
     */
    public int update(DBConnection conn, IBusinessObject bo)
            throws SQLException {
        PreparedStatement pstmt = null;
        int count = 0;
        int index = 0;
        EsUntenTmBO esUntenTmBo = (EsUntenTmBO)bo;

        try {
            pstmt = conn.prepareStatement(updateSql);
            PreparedStatementWrap wrap = new PreparedStatementWrap(pstmt);

            wrap.setIntNull(++index, esUntenTmBo.getCRunTm());           // 運転可能初期時間（分）
            pstmt.setLong(++index, esUntenTmBo.getDataSakuseiId()); // データ作成要求管理ID
            pstmt.setString(++index, esUntenTmBo.getCKansiId());      // 監視装置ＩＤ
            // CWK2-0117FC 追加行
            pstmt.setString(++index, esUntenTmBo.getAEngbatsbtCd());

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
 * $Log: EsUntenTmUpdateBReDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
