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
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.bizcomponent.data.AbstractSchemaDAO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 通信異常テーブルを検索するクラスです。</p>
 * <p>[詳 細] E_TUSHINテーブル検索クラスです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 前田 淳子
 */
public final class ETushinSelectDAO extends AbstractSchemaDAO implements ISelectDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ETushinSelectDAO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "データ作成更新イベントテーブル追加機能";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(ETushinSelectDAO.class);

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createInsHint("", "ETushinSelectDAO");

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
    public ETushinSelectDAO(BusinessComponentContext context, String userId) {
        super(context, FUNCTION_NAME, userId);

        StringBuffer bf = new StringBuffer();
        bf.append("SELECT ");
        bf.append(HINT + " ");
        bf.append   ("A_TUSHIN_CD, ");
        bf.append   ("A_TUSHIN_NM, ");
        bf.append   ("A_KEIHOUSBT_CD, ");
        bf.append   ("A_KEIHO_SIBT_CD, ");
        bf.append   ("A_KEIHO_SIST_CD, ");
        bf.append   ("A_TIDENMSK_FLG, ");
        bf.append   ("A_KEIHO_MSK_FLG, ");
        bf.append   ("A_REC_TIMESTAMP, ");
        bf.append   ("A_REC_UPDATE_ID ");
        bf.append("FROM ");
        bf.append   ("E_TUSHIN ");
        bf.append("ORDER BY ");
        bf.append   ("A_TUSHIN_CD ");
        selectSql = bf.toString();
    }

    /**
     * <p>[概 要] 検索処理を行なうメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param bo ビジネスオブジェクト
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーの場合
     */
    public Collection select(DBConnection conn, IBusinessObject bo)
            throws SQLException {
        if (MHH.isDebug()) {
            MHH.debug("Start " + this.getClass().getName());
        }

        PreparedStatement pstmt = null;
        ResultSet rs = null;
        ArrayList lst = new ArrayList();

        try {
            pstmt = conn.prepareStatement(selectSql);
            rs = pstmt.executeQuery();
            if (rs != null) {
                while (rs.next()) {
                    ETushinBO row = new ETushinBO();
                    row.setTushinCd(rs.getInt("A_TUSHIN_CD"));
                    row.setTushinNm(rs.getString("A_TUSHIN_NM"));
                    row.setKeihousbtCd(rs.getInt("A_KEIHOUSBT_CD"));
                    row.setKeihoSibtCd(rs.getInt("A_KEIHO_SIBT_CD"));
                    row.setKeihoSistCd(rs.getInt("A_KEIHO_SIST_CD"));
                    row.setTidenmskFlg(rs.getInt("A_TIDENMSK_FLG"));
                    row.setKeihoMskFlg(rs.getInt("A_KEIHO_MSK_FLG"));
                    row.setRecTimestamp(rs.getTimestamp("A_REC_TIMESTAMP"));
                    row.setRecUpdateId(rs.getString("A_REC_UPDATE_ID"));
                    lst.add(row);
                }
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

        if (MHH.isDebug()) {
            MHH.debug("End " + this.getClass().getName());
        }

        return lst;
    }
}

/*
 * $Log: ETushinSelectDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
