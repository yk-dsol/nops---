package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.monitorreq;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.IInsertDataAccessObject;
import jp.co.ntt_f.ops.common.bizcomponent.data.AbstractSchemaDAO;
import jp.co.ntt_f.ops.common.bizcomponent.data.DataSaFlgConstants;
import jp.co.ntt_f.ops.common.bizcomponent.data.EquipConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 差分のマクロ警報テーブルに追加分（SNMP）を登録するクラスです。</p>
 * <p>[詳 細] ES_MACRO_KEIHOテーブル登録クラスです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/08/07 CWK2-0046 MA 対応。</p>
 * <p>Copyright(c) 2005, 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 坂田 一弘
 * @author 2006/08/07 鈴木 加奈 CWK2-0046 MA 故障対応
 */
public final class EsMacroKeihoInsertSnmpDAO extends AbstractSchemaDAO implements IInsertDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EsMacroKeihoInsertSnmpDAO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "差分マクロ警報テーブル追加分機能";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createInsHint("", "EsMacroKeihoInsertSnmpDAO");

    /**
     * 登録用の SQL 文です。
     */
    private String insertSQL;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param userId ユーザID
     */
    public EsMacroKeihoInsertSnmpDAO(BusinessComponentContext context, String userId) {
        super(context, FUNCTION_NAME, userId);

        StringBuffer bf = new StringBuffer();
        bf.append("INSERT ");
        bf.append(HINT + " ");
        bf.append("INTO ");
        bf.append   (concatWkSchemaNm("ES_MACRO_KEIHO "));
        bf.append("( ");
        bf.append   ("A_MACRO_KEIHO_ID, ");     // マクロ警報ＩＤ
        bf.append   ("A_BILL_ID, ");            // ビルＩＤ
        bf.append   ("A_SOTI_ID, ");            // 監視装置ＩＤ
        bf.append   ("A_KEIHOU_CD, ");          // 警報内容ＣＤ
        bf.append   ("A_KEIHOUSBT_CD, ");       // 警報種別ＣＤ
        bf.append   ("A_TAIOUBUNRUI_CD, ");     // 対応分類ＣＤ
        bf.append   ("A_TIDENMSK_FLG, ");       // 停電マスクフラグ
        bf.append   ("A_KEIHO_MSK_FLG, ");      // 警報マスクフラグ
        bf.append   ("A_AUTO_DELIV_FLG, ");     // 自動配信対象フラグ
        bf.append   ("A_AUTO_TAIO_FLG, ");      // 自動対応管理フラグ
        bf.append   ("A_DATA_TIMESTANP, ");     // データ作成日時
        bf.append   ("A_REC_TIMESTAMP, ");      // レコード更新日時
        bf.append   ("A_REC_UPDATE_ID, ");      // レコード更新者
        bf.append   ("A_DATA_SA_ID, ");         // データ作成要求ＩＤ
        bf.append   ("A_KANSI_IRAI_ID, ");      // 監視依頼ＩＤ
        bf.append   ("A_DATA_SA_FLG, ");                        // データ作成フラグ
        bf.append   ("A_DATA_SAKUSEI_ID) ");                    // データ作成要求管理ＩＤ
        bf.append("SELECT ");
        bf.append   ("RAWTOHEX(C_REC_ID), ");        // レコードID
        bf.append   ("RAWTOHEX(C_BILL_ID), ");       // ビルID
        bf.append   ("RAWTOHEX(C_KANSI_ID), ");      // 監視設備ID
        bf.append   ("C_KEIHO_CD, ");                // 警報内容コード
        bf.append   ("C_KEIHOSBT_CD, ");             // 警報種別コード
        bf.append   ("C_TAIOBUNRUI_CD, ");           // 対応分類コード
        bf.append   ("C_YOKUSI_FLG, ");              // 停電時警報抑止フラグ
        bf.append   ("C_MASK_FLG, ");                // 警報マスクフラグ
        bf.append   ("C_HAISIN_FLG, ");              // 自動配信対象フラグ
        bf.append   ("C_KANRI_FLG, ");               // 自動対応管理フラグ
        bf.append   ("C_TIMESTAMP, ");               // タイムスタンプ
        bf.append   ("SYSDATE, ");                   // レコード更新日時
        bf.append   ("'").append(EquipConstants.REC_UPDATE_ID).append("', ");    // レコード更新者
        bf.append   ("C_DATA_SA_ID, ");              // データ作成要求ＩＤ
        bf.append   ("C_KANSI_IRAI_ID, ");           // 監視依頼ＩＤ
        bf.append   (DataSaFlgConstants.INSERT).append(", ");    // データ作成フラグ
        bf.append   ("C_DATA_SAKUSEI_ID ");                  // データ作成要求管理ＩＤ
        bf.append("FROM ");
        bf.append   (concatWkSchemaNm("TW_MACRO "));        // マクロ警報
        bf.append("WHERE ");
        bf.append   ("C_DATA_SAKUSEI_ID = ? AND ");             // データ作成要求管理ID
        bf.append   ("C_REC_ID IN ( ");
        bf.append        ("SELECT ");
        bf.append           ("C_REC_ID ");
        bf.append        ("FROM ");
        bf.append           (concatWkSchemaNm("TW_MACRO "));
        bf.append        ("WHERE ");
        bf.append           ("C_DATA_SAKUSEI_ID = ? AND ");             // データ作成要求管理ID
        bf.append           ("C_KANSI_ID = HEXTORAW(?) "); // 監視設備ID
        bf.append        ("MINUS ");
        bf.append        ("SELECT ");
        bf.append           ("HEXTORAW(A_MACRO_KEIHO_ID) ");
        bf.append        ("FROM ");
        // CWK2-0046 MA 修正開始
        //bf.append           (concatKanshiSchemaNm("E_MACRO_KEIHO "));
        //bf.append        ("WHERE ");
        //bf.append           ("A_SOTI_ID = ? ) ");                  // 監視装置ＩＤ
        bf.append           (concatKanshiSchemaNm("E_MACRO_KEIHO) "));
        // CWK2-0046 MA 修正終了
        insertSQL = bf.toString();
    }

    /**
     * <p>[概 要] 登録処理を行なうメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param bo ビジネスオブジェクト
     * @return 登録件数
     * @throws SQLException データベースアクセスエラーの場合
     */
    public int insert(DBConnection conn, IBusinessObject bo)
            throws SQLException {
        PreparedStatement pstmt = null;
        int count = 0;
        int index = 0;
        EsSotiBO esSotiBO = (EsSotiBO)bo;

        try {
            pstmt = conn.prepareStatement(insertSQL);
            pstmt.setLong(++index, esSotiBO.getDataSakuseiId());   // データ作成要求管理ＩＤ
            pstmt.setLong(++index, esSotiBO.getDataSakuseiId());   // データ作成要求管理ＩＤ
            pstmt.setString(++index, esSotiBO.getSotiId());    // 監視設備ID
            // CWK2-0046 MA 削除行
            //pstmt.setString(++index, esSotiBO.getSotiId());    // 監視設備ID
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
 * $Log: EsMacroKeihoInsertSnmpDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
