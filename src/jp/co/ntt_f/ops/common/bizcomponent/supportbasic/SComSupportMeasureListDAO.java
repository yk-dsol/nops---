package jp.co.ntt_f.ops.common.bizcomponent.supportbasic;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.ISelectDataAccessObject;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.ntt_f.ops.message.cs.support.supportbasic.common.SupportInfoReqBO;
import jp.co.ntt_f.ops.message.cs.support.supportbasic.common.SupportMeasureBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 対応履歴計測情報検索のDAOクラスです。</p>
 * <p>[詳 細] 指定対応基本IDの計測値情報を検索します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/02/07 v2_2-28 変更</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 宋 万発
 * @author 2007/02/07 小西仁志 v2_2-28 変更
 */

public class SComSupportMeasureListDAO
        implements ISelectDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SComSupportMeasureListDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "対応履歴計測情報検索DAO";

    /**
     * クラス名です。
     */
    private static final String CLASS_NAME = "SComSupportMeasureListDAO";

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージ ID です。
     */
    private static final String RELEASE_ERROR = "LZ00110";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil.
            getMessageHandlingHelper(SComSupportMeasureListDAO.class);

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("",
            "SComSupportMeasureListDAO");

    /**
     * 検索用の SQL 文です。
     */
    private static final String SELECT_SQL = "SELECT "
            + HINT
            + "A.A_TAIOU_RID, "
            + "A.A_KEIHO_SIBT_CD, "
            + "B.A_KEISOKU_RID, "
            + "B.A_KEISOKU_GID, "
            + "B.A_KEISOKU_CD, "
            + "B.A_KEISOKU_NM, "
            + "B.A_KEISOKUTANSISBT_CD, "
            + "B.A_KEISOKUTANI_CD, "
            + "B.A_KEISOKUTANI_NM, "
            + "B.A_KYOKUSEI, "
            + "B.A_KEISOKU, "
            + "B.A_KEISOKU_ERR_CD, "
            + "B.A_SETTEISBT_CD, "
            + "B.A_SIKI_VALUE, "
            + "B.A_SETTEI_JYOTAISBT_CD, "
            + "C.A_SOTI_IF_CD, "
            + "D.A_SETTEISBT_NM "
            //v2_2-28追加行
            + ",  E.A_CODE_PROP1 "         // 設定状態識別名称
            //v2_2-28変更行
            //+ "FROM E_TAIOUR A, E_KIKEISOKUR B,E_SOTI C,E_SETTEI_SBT D"
            + "FROM E_TAIOUR A, E_KIKEISOKUR B,E_SOTI C,E_SETTEI_SBT D, E_MULTIPURP_CODE E "
            + "WHERE "
            + "A.A_KEISOKU_GID = B.A_KEISOKU_GID "
            + "AND A.A_KSOUCHI_RID = C.A_KSOUCHI_RID(+) "
            + "AND B.A_SETTEISBT_CD = D.A_SETTEISBT_CD(+) "
            //v2_2-28追加開始
            + "AND E.A_MULTCODE_ID(+) = '004006' "                 // 汎用コードＩＤ
            + "AND TO_CHAR(B.A_SETTEI_JYOTAISBT_CD) = E.A_CODE_PROP(+) "     // 設定値状態識別ＣＤ
            //v2_2-28変更終了
            + "AND A.A_TAIOU_ID = ? "
            + "ORDER BY A.A_TAIOU_RID,B.A_KEISOKU_RID ";

    /**
     * <p>[概 要] 検索処理を行うメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param bo ビジネスオブジェクト
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーの場合
     */
    public Collection select(DBConnection conn, IBusinessObject bo) throws SQLException {

        if (MHH.isDebug()) {
            MHH.debug("Start [" + CLASS_NAME + "] " + FUNCTION_NAME);
            MHH.debug("bo:" + bo);
        }

        PreparedStatement pstmt = null;
        ResultSet rsBase = null;
        ResultSetWrap rs = null;
        List result = null;

        try {
            SupportInfoReqBO req = (SupportInfoReqBO) bo;

            String sql = SELECT_SQL;

            long[] taiouId = req.getTaiouIdList();

            pstmt = conn.prepareStatement(sql);
            pstmt.setLong(1, taiouId[0]);

            rsBase = pstmt.executeQuery();
            rs = new ResultSetWrap(rsBase);

            result = new ArrayList();

            while (rs.next()) {
                SupportMeasureBO measureBO = new SupportMeasureBO();

                measureBO.setTaiouRid(rs.getLongNull("A_TAIOU_RID"));
                measureBO.setKeihoSibtCd(rs.getIntNull("A_KEIHO_SIBT_CD"));
                measureBO.setSotiIfCd(rs.getIntNull("A_SOTI_IF_CD"));
                measureBO.setKeisokuRid(rs.getLongNull("A_KEISOKU_RID"));
                measureBO.setKeisokuGid(rs.getLongNull("A_KEISOKU_GID"));
                measureBO.setKeisokuCd(rs.getIntNull("A_KEISOKU_CD"));
                measureBO.setKeisokuNm(rs.getString("A_KEISOKU_NM"));
                measureBO.setKeisokutansisbtCd(rs.getIntNull("A_KEISOKUTANSISBT_CD"));
                measureBO.setKeisokutaniCd(rs.getIntNull("A_KEISOKUTANI_CD"));
                measureBO.setKeisokutaniNm(rs.getString("A_KEISOKUTANI_NM"));
                measureBO.setKyokusei(rs.getString("A_KYOKUSEI"));
                measureBO.setKeisoku(rs.getBigDecimal("A_KEISOKU"));
                measureBO.setKeisokuErrCd(rs.getIntNull("A_KEISOKU_ERR_CD"));
                measureBO.setSetteisbtCd(rs.getIntNull("A_SETTEISBT_CD"));
                measureBO.setSetteisbtNm(rs.getString("A_SETTEISBT_NM"));
                measureBO.setSikiValue(rs.getBigDecimal("A_SIKI_VALUE"));
                measureBO.setSetteiJyotaisbtCd(rs.getIntNull("A_SETTEI_JYOTAISBT_CD"));
                //v2_2-28追加行
                measureBO.setSetteiJyotaiSbtNm(rs.getString("A_CODE_PROP1"));

                result.add(measureBO);

            }
        } finally {
            if (rs != null) {
                try {
                    rsBase.close();
                } catch (SQLException e) {
                    writeWarningLog(e.toString(), e);
                }
            }
            if (pstmt != null) {
                try {
                    pstmt.close();
                } catch (SQLException e) {
                    writeWarningLog(e.toString(), e);
                }
            }
            if (MHH.isDebug()) {
                MHH.debug("result:" + result);
                MHH.debug("End [" + CLASS_NAME + "] " + FUNCTION_NAME);
            }
        }

        return result;
    }

    /**
     * <p>[概 要] 警告ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザーＩＤ
     * @param e 警告ログの出力原因となった例外
     */
    private void writeWarningLog(String userId, Exception e) {
        WarningLogHelper logHelper = new WarningLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId(userId);
        logHelper.setMessageId(RELEASE_ERROR);
        logHelper.setException(e);
        logHelper.writeLog();
    }
}

/*
 * $Log: SComSupportMeasureListDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */