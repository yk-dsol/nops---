package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.monitorreq;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.IInsertDataAccessObject;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.bizcomponent.data.AbstractSchemaDAO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 構成品情報テーブルにデータを追加する永続化クラスです。</p>
 * <p>[詳 細] TW_SOTI_Kテーブル登録クラスです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 坪井 誠
 */
public final class TwSotiKInsertReDAO extends AbstractSchemaDAO implements IInsertDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TwSotiKInsertReDAO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "構成品情報テーブルデータ追加機能";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(TwSotiKInsertReDAO.class);

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createInsHint("", "TwSotiKInsertReDAO");

    /**
     * 登録用の SQL 文です。
     */
    private String insertSql;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param userId ユーザID
     */
    public TwSotiKInsertReDAO(BusinessComponentContext context, String userId) {
        super(context, FUNCTION_NAME, userId);

        StringBuffer bf = new StringBuffer();
        bf.append("INSERT ");
        bf.append(HINT + " ");
        bf.append("INTO ");
        bf.append   (concatWkSchemaNm("TW_SOTI_K "));
        bf.append("( ");
        bf.append   ("C_REC_ID, ");          // レコードID
        bf.append   ("C_TIMESTAMP, ");       // タイムスタンプ
        bf.append   ("C_EIGYO_CD, ");        // 県域支店コード
        bf.append   ("C_HONKIKI_ID, ");      // 本体機器ID(レコードID)
        bf.append   ("C_UTIKIKI_ID, ");      // 内訳本体ID(レコードID)
        bf.append   ("C_KIKI_CD, ");         // 機器品名コード
        bf.append   ("C_KIKI_NM, ");         // 本体装置名称
        bf.append   ("C_UNIT_NO, ");         // ユニット番号
        bf.append   ("C_KADO_FLG, ");        // 稼働休止中フラグ
        bf.append   ("C_TEKYO_FLG, ");       // 撤去転出済フラグ
        bf.append   ("C_KANSI_ID, ");        // 監視設備ＩＤ
        bf.append   ("C_DATA_SA_ID, ");      // データ作成要求ＩＤ
        bf.append   ("C_KANSI_IRAI_ID, ");   // 監視依頼ＩＤ
        bf.append   ("C_DATA_SA_FLG, ");     // データ作成フラグ
        bf.append   ("C_DATA_SAKUSEI_ID) "); // データ作成要求管理ID
        bf.append("VALUES( ");
        bf.append   ("HEXTORAW(?), ");
        bf.append   ("SYSDATE, ");
        bf.append   ("0, ");
        bf.append   ("?, ");
        bf.append   ("'1', ");
        bf.append   ("0, ");
        bf.append   ("' ', ");
        bf.append   ("0, ");
        bf.append   ("0, ");
        bf.append   ("0, ");
        bf.append   ("HEXTORAW(?), ");
        bf.append   ("?, ");
        bf.append   ("?, ");
        bf.append   ("?, ");
        bf.append   ("? ");
        bf.append(") ");
        insertSql = bf.toString();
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

        TwSotiKBO sotikBo = (TwSotiKBO)bo;
        try {
            pstmt = conn.prepareStatement(insertSql);

            pstmt.setString(1 , sotikBo.getRecId());        // レコードID
            pstmt.setString(2 , sotikBo.getHonkikiId());    // 本体機器ID
            pstmt.setString(3 , sotikBo.getKansiId());      // 監視設備ID
            pstmt.setLong(4 , sotikBo.getDataSaId());     // データ作成要求ID
            pstmt.setLong(5 , sotikBo.getKansiIraiId());  // 監視依頼ID
            pstmt.setLong(6 , sotikBo.getDataSaFlg());    // データ作成フラグ
            pstmt.setLong(7 , sotikBo.getDataSakuseiId());  // データ作成要求管理ID

            // 追加処理実行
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
 * $Log: TwSotiKInsertReDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
