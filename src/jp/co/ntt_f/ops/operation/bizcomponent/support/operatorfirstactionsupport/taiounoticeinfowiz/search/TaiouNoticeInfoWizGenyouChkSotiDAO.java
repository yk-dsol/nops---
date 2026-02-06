package jp.co.ntt_f.ops.operation.bizcomponent.support.operatorfirstactionsupport.taiounoticeinfowiz.search;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.PaddingCharConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.taiounoticeinfowiz.TaiouNoticeInfoWizReqBO;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.taiounoticeinfowiz.TaiouNoticeInfoWizResBO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 装置現用チェックDAOです。</p>
 * <p>[詳 細] DAO起動。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2008/01/16 v3_2-35 新規</p>
 * <p>[履 歴] 2008/04/11 CW32-0465SI 修正</p>
 * <p>Copyright(c) 2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2008/01/16 平山 剛士 初版
 * @author 2008/04/11 平山 剛士 CW32-0465SI修正
 */
public final class TaiouNoticeInfoWizGenyouChkSotiDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TaiouNoticeInfoWizGenyouChkSotiDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "装置現用チェックDAO";

    /**
     * ヒント句（監視装置用）です。
     */
    private static final String HINT_TMP_SOTI =
        " LEADING(ES) "
        + " INDEX(ES E_SOTI_N1) "
        + " INDEX(E_SISNKAI E_SISNKAI_N2) "
        + " INDEX(E_STFOOR  E_STFOOR_P) "
        + " USE_NL(E_SISNKAI E_STFOOR) ";

    /**
     * ヒント句（センタ接続装置）です。
     */
    private static final String HINT_TMP_CENTER_DIV =
        " LEADING(EC) "
        + " INDEX(EC E_CENTER_DIV_N1) "
        + " INDEX(E_SISNKAI E_SISNKAI_N2) "
        + " INDEX(E_STFOOR E_STFOOR_P) "
        + " USE_NL(E_SISNKAI E_STFOOR) ";

    /**
     * ヒント句（情報転送装置）です。
     */
    private static final String HINT_TMP_XFER =
        " LEADING(EX) "
        + " INDEX(EX E_XFER_N7) "
        + " INDEX(E_SISNKAI E_SISNKAI_N2) "
        + " INDEX(E_STFOOR E_STFOOR_P) "
        + " USE_NL(E_SISNKAI E_STFOOR) ";

    /**
     * ヒント句（情報転送装置ユニット）です。
     */
    private static final String HINT_TMP_XFERUNIT =
        " LEADING(EU) "
        + " INDEX(EU E_XFERUNIT_N1) "
        + " INDEX(E_SISNKAI E_SISNKAI_N2) "
        + " INDEX(E_STFOOR E_STFOOR_P) "
        + " USE_NL(E_SISNKAI E_STFOOR) ";

    /**
     * ヒント句（監視装置）の作成です。
     */
    private static final String HINT_SOTI
    = DBUtil.createSelHint(HINT_TMP_SOTI, "TaiouSysalmWizGenyouChkSotiDAO");
    /**
     * ヒント句（センタ接続装置）の作成です。
     */
    private static final String HINT_CENTER_DIV
    = DBUtil.createSelHint(HINT_TMP_CENTER_DIV, "TaiouSysalmWizGenyouChkSotiDAO");
    /**
     * ヒント句（情報転送装置）の作成です。
     */
    private static final String HINT_XFER
    = DBUtil.createSelHint(HINT_TMP_XFER, "TaiouSysalmWizGenyouChkSotiDAO");
    /**
     * ヒント句（情報転送装置ユニット）の作成です。
     */
    private static final String HINT_XFERUNIT
    = DBUtil.createSelHint(HINT_TMP_XFERUNIT, "TaiouSysalmWizGenyouChkSotiDAO");

    /**
     * 監視装置を取得するSQL文です。
     */
    private static final String SELECT_SQL_SOTI =
        "SELECT "
        + HINT_SOTI
        + " ES.A_SOTI_ID AS SOTI_ID ,"
        + " ES.A_FLOOR_CD AS FLOOR_CD ,"
        + " ES.A_SOT_NM1 AS SOTI_NM1 ,"
        + " ES.A_SOT_NM2 AS SOTI_NM2 ,"
        + " ES.A_GOKI AS GOKI ,"
        + " ES.A_SOTIGN_CD AS SOTIGN_CD ,"
        + " ES.A_SOTISBT_CD AS SOTISBT_CD ,"
        + " E_SISNKAI.A_GYK_FLG AS GYK_FLG ,"
        + " ES.A_GENYOU_FLG AS GENYOU_FLG ,"
        + " E_STFOOR.A_FLOOR_NM ,"
        + " TO_CHAR(ES.A_GENYOU_FLG) ||"
        + " TO_CHAR(ES.A_YUKO_FROM_DT,'YYYYMMDDHH24MISS') ||"
        + " TO_CHAR(ES.A_KSOUCHI_RID,'0000000000000000') AS SOTI_RID"
        + " FROM"
        + " E_STFOOR ,"
        + " E_SISNKAI ,"
        + " E_SOTI ES"
        + " WHERE"
        + " ES.A_SOTI_ID = ?"
        + " AND E_SISNKAI.A_GENYOU_FLG(+) = 1"
        + " AND ES.A_FLOOR_CD = E_STFOOR.A_FLOOR_CD(+)"
        + " AND ES.A_SISNKAI_CD = E_SISNKAI.A_SISNKAI_CD(+)"
        + " ORDER BY SOTI_RID DESC";

    /**
     * センタ接続装置を取得するSQL文です。
     */
    private static final String SELECT_SQL_CENTER_DIV =
        "SELECT "
        + HINT_CENTER_DIV
        + " EC.A_CENTER_DIV_ID AS SOTI_ID ,"
        + " EC.A_FLOOR_CD AS FLOOR_CD ,"
        + " EC.A_CENTER_DIV_C_NM AS SOTI_NM1 ,"
        + " EC.A_CENTER_DIV_K_NM AS SOTI_NM2 ,"
        + " EC.A_GOKI AS GOKI ,"
        + " TRUNC(EC.A_KIKI_CD/100000000) AS SOTIGN_CD ,"
        + " TRUNC(MOD(EC.A_KIKI_CD,100000000)/100000) AS SOTISBT_CD ,"
        + " E_SISNKAI.A_GYK_FLG AS GYK_FLG ,"
        + " EC.A_GENYOU_FLG AS GENYOU_FLG ,"
        + " E_STFOOR.A_FLOOR_NM ,"
        + " TO_CHAR(EC.A_GENYOU_FLG) ||"
        + " TO_CHAR(EC.A_YUKO_FROM_DT,'YYYYMMDDHH24MISS') ||"
        + " TO_CHAR(EC.A_CENTER_DIV_RID,'0000000000000000') AS SOTI_RID"
        + " FROM"
        + " E_STFOOR ,"
        + " E_SISNKAI ,"
        + " E_CENTER_DIV EC"
        + " WHERE"
        + " EC.A_CENTER_DIV_ID = ?"
        + " AND E_SISNKAI.A_GENYOU_FLG(+) = 1"
        + " AND EC.A_FLOOR_CD = E_STFOOR.A_FLOOR_CD(+)"
        + " AND EC.A_SISNKAI_CD = E_SISNKAI.A_SISNKAI_CD(+)"
        + " ORDER BY SOTI_RID DESC";

    /**
     * 情報転送装置を取得するSQL文です。
     */
    private static final String SELECT_SQL_XFER =
        "SELECT "
        + HINT_XFER
        + " EX.A_XFER_ID AS SOTI_ID ,"
        + " EX.A_FLOOR_CD AS FLOOR_CD ,"
        + " EX.A_XFER_CNM AS SOTI_NM1 ,"
        + " EX.A_XFER_KNM AS SOTI_NM2 ,"
        + " EX.A_GOKI AS GOKI ,"
        + " TRUNC(EX.A_KIKI_CD/100000000) AS SOTIGN_CD ,"
        + " TRUNC(MOD(EX.A_KIKI_CD,100000000)/100000) AS SOTISBT_CD ,"
        + " E_SISNKAI.A_GYK_FLG AS GYK_FLG ,"
        + " EX.A_GENYOU_FLG AS GENYOU_FLG ,"
        + " E_STFOOR.A_FLOOR_NM ,"
        + " TO_CHAR(EX.A_GENYOU_FLG) ||"
        + " TO_CHAR(EX.A_YUKO_FROM_DT,'YYYYMMDDHH24MISS') ||"
        + " TO_CHAR(EX.A_XFER_RID,'0000000000000000') AS SOTI_RID"
        + " FROM"
        + " E_STFOOR ,"
        + " E_SISNKAI ,"
        + " E_XFER EX"
        + " WHERE"
        + " EX.A_XFER_ID = ?"
        + " AND E_SISNKAI.A_GENYOU_FLG(+) = 1"
        + " AND EX.A_FLOOR_CD = E_STFOOR.A_FLOOR_CD(+)"
        + " AND EX.A_SISNKAI_CD = E_SISNKAI.A_SISNKAI_CD(+)"
        + " ORDER BY SOTI_RID DESC";

    /**
     * 情報転送装置ユニットを取得するSQL文です。
     */
    private static final String SELECT_SQL_XFERUNIT =
        "SELECT "
        + HINT_XFERUNIT
        + " EU.A_XFERUNIT_ID AS SOTI_ID ,"
        + " EU.A_FLOOR_CD AS FLOOR_CD ,"
        + " EU.A_XFERUNIT_CNM AS SOTI_NM1 ,"
        + " EU.A_XFERUNIT_KNM AS SOTI_NM2 ,"
        + " EU.A_GOKI AS GOKI ,"
        + " TRUNC(EU.A_KIKI_CD/100000000) AS SOTIGN_CD ,"
        + " TRUNC(MOD(EU.A_KIKI_CD,100000000)/100000) AS SOTISBT_CD ,"
        + " E_SISNKAI.A_GYK_FLG AS GYK_FLG ,"
        + " EU.A_GENYOU_FLG AS GENYOU_FLG ,"
        + " E_STFOOR.A_FLOOR_NM ,"
        + " TO_CHAR(EU.A_GENYOU_FLG) ||"
        + " TO_CHAR(EU.A_YUKO_FROM_DT,'YYYYMMDDHH24MISS') ||"
        + " TO_CHAR(EU.A_XFERUNIT_RID,'0000000000000000') AS SOTI_RID"
        + " FROM"
        + " E_STFOOR ,"
        + " E_SISNKAI ,"
        + " E_XFERUNIT EU"
        + " WHERE"
        + " EU.A_XFERUNIT_ID = ?"
        + " AND E_SISNKAI.A_GENYOU_FLG(+) = 1"
        + " AND EU.A_FLOOR_CD = E_STFOOR.A_FLOOR_CD(+)"
        + " AND EU.A_SISNKAI_CD = E_SISNKAI.A_SISNKAI_CD(+)"
        + " ORDER BY SOTI_RID DESC";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public TaiouNoticeInfoWizGenyouChkSotiDAO(String userId) {
        super(FUNCTION_NAME, userId);
    }

    /**
     * <p>[概 要] SQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return SQL文
     */
    protected String createSql(IBusinessObject bo) {

        // リクエストBO
        TaiouNoticeInfoWizReqBO paramBO = (TaiouNoticeInfoWizReqBO) bo;
        String sql = null;

        // 呼出し元からの処理振分け
        // 監視装置
        if (paramBO.getSotiCd() == 1) {
            sql = SELECT_SQL_SOTI;
        // センタ接続装置
        } else if (paramBO.getSotiCd() == 2) {
            sql = SELECT_SQL_CENTER_DIV;
        // 情報転送装置
        } else if (paramBO.getSotiCd() == 3) {
            sql = SELECT_SQL_XFER;
        // 情報転送装置ユニット
        } else if (paramBO.getSotiCd() == 4) {
            sql = SELECT_SQL_XFERUNIT;
        }
        return sql;
    }

    /**
     * <p>[概 要] SQLのパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ps PreparedStatementオブジェクト
     * @param bo ビジネスオブジェクト
     * @return PreparedStatementオブジェクト
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected PreparedStatement setParameter(PreparedStatement ps, IBusinessObject bo)
                    throws SQLException {

        // 対応分類条件・アラーム作成ウィザード要求BOを使用
        TaiouNoticeInfoWizReqBO paramBO = (TaiouNoticeInfoWizReqBO) bo;

        // 監視装置ID
         ps.setString(1, paramBO.getKeyData().getSotiIdw());

        return ps;
    }

    /**
     * <p>[概 要] SQL実行結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rs ResultSetオブジェクト
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected List getResult(ResultSet rs) throws SQLException {

        List list = new ArrayList();

        if (rs != null) {
            ResultSetWrap rsWrap = new ResultSetWrap(rs);
            while (rsWrap.next()) {
                // 対応分類・アラーム作成ウィザード結果BO
                TaiouNoticeInfoWizResBO row = new TaiouNoticeInfoWizResBO();

                // 装置ID
                row.getResEnData().setSotiIdw(rsWrap.getString("SOTI_ID"));
                // フロアCD
                row.setFloorCd(rsWrap.getInt("FLOOR_CD"));
                // 装置名称(共有) + 半角スペース + (個別)
                // CW32-0465 SI修正開始
                //row.setSotNm(rsWrap.getString("SOTI_NM2")
                //        + PaddingCharConstants.PADDING_CHAR
                //        + rsWrap.getString("SOTI_NM1"));
                // 装置名称（個別）の編集→NULLの場合、空文字に変換する
                String sotiKobetu = rsWrap.getString("SOTI_NM2");
                if (sotiKobetu == null || sotiKobetu.length() == 0) {
                    row.setSotNm(rsWrap.getString("SOTI_NM1"));
                } else {
                    row.setSotNm(rsWrap.getString("SOTI_NM1")
                            + PaddingCharConstants.PADDING_CHAR
                            + sotiKobetu);
                }
                // CW32-0465 SI修正終了

                // 号器
                row.setGoki(rsWrap.getInt("GOKI"));
                // 装置群CD
                row.getResEnData().setSotignCdw(rsWrap.getInt("SOTIGN_CD"));
                // 装置種別群CD
                row.getResEnData().setSotisbtCdw(rsWrap.getInt("SOTISBT_CD"));
                // 業拡フラグ
                row.setGykFlg(rsWrap.getInt("GYK_FLG"));
                // 現用フラグ
                row.setGenyouFlg(rsWrap.getInt("GENYOU_FLG"));
                // 設置フロア名称
                row.setFloorNm(rsWrap.getString("A_FLOOR_NM"));

                // リストにSQL取得結果を結合する
                list.add(row);
            }
        }
        return list;
    }
}

/*
 * $Log: TaiouNoticeInfoWizGenyouChkSotiDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
