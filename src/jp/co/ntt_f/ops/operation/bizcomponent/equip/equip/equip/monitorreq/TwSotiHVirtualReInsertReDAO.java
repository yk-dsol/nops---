package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.monitorreq;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.IInsertDataAccessObject;
import jp.co.ntt_f.ops.common.bizcomponent.data.AbstractSchemaDAO;
import jp.co.ntt_f.ops.common.bizcomponent.data.DataSakuseiBO;
import jp.co.ntt_f.ops.common.constants.DeleteFlgConstants;
import jp.co.ntt_f.ops.common.constants.ReSbtCdConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 装置情報のダミーデータをＷＫに登録するビジネスコンポーネントです。</p>
 * <p>[詳 細] 装置情報テーブル登録クラスです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 坂田 一弘
 */
public final class TwSotiHVirtualReInsertReDAO extends AbstractSchemaDAO implements IInsertDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TwSotiHVirtualReInsertReDAO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "装置情報ＷＫダミーデータ登録機能";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createInsHint("", "TwSotiHVirtualReInsertReDAO");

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
    public TwSotiHVirtualReInsertReDAO(BusinessComponentContext context, String userId) {
        super(context, FUNCTION_NAME, userId);

        StringBuffer bf = new StringBuffer();
        bf.append("INSERT ");
        bf.append(HINT + " ");
        bf.append("INTO ").append(concatWkSchemaNm("TW_SOTI_H_KS"));
        bf.append(" (C_REC_ID,");
        bf.append(" C_TIMESTAMP,");
        bf.append(" C_SITEN_CD,");
        bf.append(" C_EIGYO_CD,");
        bf.append(" C_SC_CD,");
        bf.append(" C_BILL_ID,");
        bf.append(" C_FLOOR_CD,");
        bf.append(" C_DENSAI_KBN,");
        bf.append(" C_SOTIGN_CD,");
        bf.append(" C_SOTISBT_CD,");
        bf.append(" C_KIKI_CD,");
        bf.append(" C_KIKI_NM,");
        bf.append(" C_GOKI,");
        bf.append(" C_SISNKAI_CD,");
        bf.append(" C_SISNJGHB_CD,");
        bf.append(" C_SISNJGBU_CD,");
        bf.append(" C_SISNJGSH_CD,");
        bf.append(" C_KADO_FLG,");
        bf.append(" C_TEKYO_FLG,");
        bf.append(" C_DATA_SA_ID,");
        bf.append(" C_KANSI_IRAI_ID,");
        bf.append(" C_DATA_SA_FLG, ");
        bf.append(" C_DATA_SAKUSEI_ID) ");
        bf.append(" SELECT HEXTORAW('00000000000000000000000000000000'),");
        bf.append(" NVL(MAX(SH.C_TIMESTAMP), SYSDATE),");
        bf.append(" NVL(MAX(SH.C_SITEN_CD), 0),");
        bf.append(" NVL(MAX(SH.C_EIGYO_CD), 0),");
        bf.append(" NVL(MAX(SH.C_SC_CD), 0),");
        bf.append(" NVL(MAX(SH.C_BILL_ID), HEXTORAW('00000000000000000000000000000000')),");
        bf.append(" NVL(MAX(SH.C_FLOOR_CD), 0),");
        bf.append(" NVL(MAX(SH.C_DENSAI_KBN), 0),");
        bf.append(" NVL(MAX(SH.C_SOTIGN_CD), 0),");
        bf.append(" NVL(MAX(SH.C_SOTISBT_CD), 0),");
        bf.append(" NVL(MAX(SH.C_KIKI_CD), 0),");
        bf.append(" NVL(MAX(SH.C_KIKI_NM), 0),");
        bf.append(" NVL(MAX(SH.C_GOKI), 0),");
        bf.append(" NVL(MAX(SH.C_SISNKAI_CD), 0),");
        bf.append(" NVL(MAX(SH.C_SISNJGHB_CD), 0),");
        bf.append(" NVL(MAX(SH.C_SISNJGBU_CD), 0),");
        bf.append(" NVL(MAX(SH.C_SISNJGSH_CD), 0),");
        bf.append(" NVL(MAX(SH.C_KADO_FLG), 0),");
        bf.append(" NVL(MAX(SH.C_TEKYO_FLG), 0),");
        bf.append(" ?,");
        bf.append(" ?,");
        bf.append(" ?,");
        bf.append(" ?");    // データ作成要求管理ID
        bf.append(" FROM ").append(concatWkSchemaNm("TW_SOTI_H_KS SH,"));
        bf.append(concatWkSchemaNm("TW_REKOUSEI KO,"));
        bf.append(concatWkSchemaNm("TW_RE CN,"));
        bf.append(concatWkSchemaNm("TW_RE RE"));
        bf.append(" WHERE RE.C_REC_ID = HEXTORAW(RTRIM(?))");
        bf.append(" AND SH.C_DATA_SAKUSEI_ID = ? ");
        bf.append(" AND KO.C_DATA_SAKUSEI_ID = ? ");
        bf.append(" AND CN.C_DATA_SAKUSEI_ID = ? ");
        bf.append(" AND RE.C_DATA_SAKUSEI_ID = ? ");
        bf.append(" AND RE.C_RESBT_CD = ").append(ReSbtCdConstants.TEMP_RE);
        bf.append(" AND RE.C_DELETE_FLG = ").append(DeleteFlgConstants.FLAG_OFF);
        bf.append(" AND RE.C_REC_ID = KO.C_RE_ID");
        bf.append(" AND CN.C_REC_ID = KO.C_CENTER_SOTI_ID");
        bf.append(" AND KO.C_DELETE_FLG = ").append(DeleteFlgConstants.FLAG_OFF);
        bf.append(" AND (");
        bf.append(" SH.C_REC_ID = CN.C_SETUBI_ID");
        bf.append(" OR");
        bf.append(" SH.C_REC_ID = (SELECT C_HONKIKI_ID");
        bf.append               (" FROM TW_SOTI_U");
        bf.append               (" WHERE C_REC_ID = CN.C_SETUBI_ID");
        bf.append               (" AND C_DATA_SAKUSEI_ID = ? ");
        bf.append               (" UNION");
        bf.append               (" SELECT C_HONKIKI_ID");
        bf.append               (" FROM TW_SOTI_K");
        bf.append               (" WHERE C_REC_ID = CN.C_SETUBI_ID");
        bf.append               (" AND C_DATA_SAKUSEI_ID = ? ");
        bf.append               (" )");
        bf.append(" )");
        bf.append(" AND CN.C_DELETE_FLG = ").append(DeleteFlgConstants.FLAG_OFF);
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
        int index = 0;
        DataSakuseiBO dataBo = (DataSakuseiBO)bo;

        try {
            pstmt = conn.prepareStatement(insertSql);

            pstmt.setLong(++index , dataBo.getDataSaId());       // データ作成要求ＩＤ
            pstmt.setLong(++index , dataBo.getKansiIraiId());    // 監視依頼ＩＤ
            pstmt.setLong(++index , dataBo.getDataSaFlg());      // データ作成フラグ
            pstmt.setLong(++index , dataBo.getDataSakuseiId());  // データ作成要求管理ID
            pstmt.setString(++index , dataBo.getDataSatblId());  // データ作成対象ＩＤ
            pstmt.setLong(++index , dataBo.getDataSakuseiId());  // データ作成要求管理ID
            pstmt.setLong(++index , dataBo.getDataSakuseiId());  // データ作成要求管理ID
            pstmt.setLong(++index , dataBo.getDataSakuseiId());  // データ作成要求管理ID
            pstmt.setLong(++index , dataBo.getDataSakuseiId());  // データ作成要求管理ID
            pstmt.setLong(++index , dataBo.getDataSakuseiId());  // データ作成要求管理ID
            pstmt.setLong(++index , dataBo.getDataSakuseiId());  // データ作成要求管理ID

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
 * $Log: TwSotiHVirtualReInsertReDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
