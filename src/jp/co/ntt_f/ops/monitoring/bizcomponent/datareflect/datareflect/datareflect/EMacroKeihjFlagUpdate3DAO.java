package jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.datareflect;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.IUpdateDataAccessObject;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.bizcomponent.data.AbstractSchemaDAO;
import jp.co.ntt_f.ops.common.bizcomponent.data.DataSakuseiBO;
import jp.co.ntt_f.ops.common.constants.KnUpMacroFlgConstants;
import jp.co.ntt_f.ops.common.constants.SikikhKbnConstants;
import jp.co.ntt_f.ops.monitoring.common.constants.FunctionConstants;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] マクロ警報対象フラグの更新3クラスです。</p>
 * <p>[詳 細] E_KEISOKUテーブル更新クラスです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 坂田 一弘
 */
public final class EMacroKeihjFlagUpdate3DAO extends AbstractSchemaDAO implements IUpdateDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EMacroKeihjFlagUpdate3DAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(EMacroKeihjFlagUpdate3DAO.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "マクロ警報対象フラグの更新3機能";

    /**
     * ヒント句（LOCK）です。
     */
    private static final String HINT_LOCK = DBUtil.createSelHint("", "EMacroKeihjFlagUpdate3DAO");

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createUpdHint("", "EMacroKeihjFlagUpdate3DAO");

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
    public EMacroKeihjFlagUpdate3DAO(BusinessComponentContext context, String userId) {
        super(context, FUNCTION_NAME, userId);

        StringBuffer lockBf = new StringBuffer();
        lockBf.append("SELECT ");
        lockBf.append(HINT_LOCK + " ");
        lockBf.append   ("A_KEISOKU_ID ");
        lockBf.append("FROM ");
        lockBf.append   (concatKanshiSchemaNm("E_KEISOKU "));
        lockBf.append("WHERE ");
        lockBf.append   ("A_KEISOKU_ID IN ( ");                 // 計測.計測ＩＤ
        lockBf.append       ("SELECT ");
        lockBf.append           ("DISTINCT A_KEISOKU_ID ");     // マクロ警報条件.計測ＩＤ
        lockBf.append       ("FROM ");
        lockBf.append           (concatWkSchemaNm("ES_MACRO_KEIHJ "));
        lockBf.append       ("WHERE ");
        lockBf.append           ("A_SIKIKH_KBN = " + SikikhKbnConstants.MONITOR_MAX + " ");    // マクロ警報条件.しきい値警報区分
        lockBf.append       ("AND ");
        lockBf.append           ("A_DATA_SAKUSEI_ID = ?) ");    // データ作成要求管理ID
        lockBf.append("FOR UPDATE NOWAIT ");
        lockSql = lockBf.toString();

        StringBuffer upBf = new StringBuffer();
        upBf.append("UPDATE ");
        upBf.append(HINT + " ");
        upBf.append   (concatKanshiSchemaNm("E_KEISOKU KEISOKU "));
        upBf.append("SET ");
        upBf.append   ("A_KN_UP_MACRO_FLG = DECODE((SELECT COUNT(A_MACRO_KEIHC_ID) ");                    // マクロ警報対象フラグ
        upBf.append                         ("FROM ");
        upBf.append                             (concatKanshiSchemaNm("E_MACRO_KEIHJ "));
        upBf.append                         ("WHERE ");
        upBf.append                             ("A_KEISOKU_ID = KEISOKU.A_KEISOKU_ID ");
        upBf.append                         ("AND ");
        upBf.append                             ("A_SIKIKH_KBN = " + SikikhKbnConstants.MONITOR_MAX + "), ");
        upBf.append                   ("0, ");
        upBf.append                   (KnUpMacroFlgConstants.FLAG_OFF + ", ");
        upBf.append                   (KnUpMacroFlgConstants.FLAG_ON + "), ");
        upBf.append   ("A_REC_TIMESTAMP = SYSDATE, ");
        upBf.append   ("A_REC_UPDATE_ID = '" + FunctionConstants.DATA_REFLECT_ID + "' ");  // レコード更新者
        upBf.append("WHERE ");
        upBf.append   ("KEISOKU.A_KEISOKU_ID IN ( ");                   // 計測.計測ＩＤ
        upBf.append       ("SELECT ");
        upBf.append           ("DISTINCT A_KEISOKU_ID ");               // マクロ警報条件.計測ＩＤ
        upBf.append       ("FROM ");
        upBf.append           (concatWkSchemaNm("ES_MACRO_KEIHJ "));
        upBf.append       ("WHERE ");
        upBf.append           ("A_SIKIKH_KBN = " + SikikhKbnConstants.MONITOR_MAX + " ");    // マクロ警報条件.しきい値警報区分
        upBf.append       ("AND ");
        upBf.append           ("A_DATA_SAKUSEI_ID = ?)");               // データ作成要求管理ID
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
        int i = 0;
        ArrayList list = new ArrayList();

        try {
            pstmt = conn.prepareStatement(lockSql);
            pstmt.setLong(++i, ((DataSakuseiBO)bo).getDataSakuseiId());
            rs = pstmt.executeQuery();

            while (rs.next()) {
                list.add(rs.getString("A_KEISOKU_ID"));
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
        int i = 0;

        try {
            pstmt = conn.prepareStatement(updateSql);
            pstmt.setLong(++i, ((DataSakuseiBO)bo).getDataSakuseiId());
            // 更新処理実行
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

        if (MHH.isDebug()) {
            MHH.debug("マクロ警報対象フラグ更新3機能の更新数 [" + count + "]");
        }

        return count;
    }

    /**
     * <p>[概 要] 実行機能名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 実行機能名
     */
    public String getFunctionName() {
        return FUNCTION_NAME;
    }

}

/*
 * $Log: EMacroKeihjFlagUpdate3DAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
