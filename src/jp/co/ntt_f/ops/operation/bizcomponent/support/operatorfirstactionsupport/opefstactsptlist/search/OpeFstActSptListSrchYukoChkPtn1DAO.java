package jp.co.ntt_f.ops.operation.bizcomponent.support.operatorfirstactionsupport.opefstactsptlist.search;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.TaioBunruiNoticeInfoCondFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 対応分類・アラーム・有効性判定パターン1検索DAOです。</p>
 * <p>[詳 細] DAO起動。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2007/12/21 v3_2-35 新規</p>
 * <p>[履 歴] 2008/04/01 CW32-0421SI 修正</p>
 * <p>Copyright(c) 2007,2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2008/01/28 平山　剛士 初版
 * @author 2008/04/01 平山  剛士 CW32-0421SI修正
 */

public class OpeFstActSptListSrchYukoChkPtn1DAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: OpeFstActSptListSrchYukoChkPtn1DAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";
    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "対応分類・有効性判定パターン1検索DAO";

    /**
     * プログラム名です。
     */
    private static final String PROGRAM_NAME = "OpeFstActSptListSrchYukoChkPtn1DAO";

    /**
     * ヒント句（監視装置用1）です。
     */
    private static final String HINT_TMP_SOTIEN1 =
        "LEADING(E_KIKIBILL)"
        + " INDEX(E_KIKIBILL E_KIKIBILL_N1)"
        + " INDEX(E_SOTI E_SOTI_N2)"
        + " INDEX(E_CHIKI E_CHIKI_N2)"
        + " INDEX(E_SISNKAI E_SISNKAI_N1)"
        + " USE_NL(E_SOTI E_CHIKI E_SISNKAI)";

    /**
     * ヒント句（情報転送装置用1）です。
     */
    private static final String HINT_TMP_XFER1 =
        "LEADING(E_KIKIBILL)"
        + " INDEX(E_KIKIBILL E_KIKIBILL_N1)"
        + " INDEX(E_XFER E_XFER_N3)"
        + " INDEX(E_SISNKAI E_SISNKAI_N1)"
        + " USE_NL(E_XFER E_SISNKAI)";

    /**
     * ヒント句（情報転送装置用2）です。
     */
    private static final String HINT_TMP_XFER2 =
        "LEADING(E_KIKIBILL)"
        + " INDEX(E_KIKIBILL E_KIKIBILL_N1)"
        + " INDEX(E_XFERUNIT E_XFERUNIT_N2)"
        + " INDEX(E_SISNKAI E_SISNKAI_N1)"
        + " USE_NL(E_XFERUNIT E_SISNKAI)";

    /**
     * ヒント句（情報転送装置ユニット用1）です。
     */
    private static final String HINT_TMP_XFERUNIT1 =
        "LEADING(E_KIKIBILL)"
        + " INDEX(E_KIKIBILL E_KIKIBILL_N1)"
        + " INDEX(E_XFERUNIT E_XFERUNIT_N2)"
        + " INDEX(E_SISNKAI E_SISNKAI_N1)"
        + " USE_NL(E_XFERUNIT E_SISNKAI)";

    /**
     * ヒント句（情報転送装置ユニット用2）です。
     */
    private static final String HINT_TMP_XFERUNIT2 =
        "LEADING(E_KIKIBILL)"
        + " INDEX(E_KIKIBILL E_KIKIBILL_N1)"
        + " INDEX(E_XFERUNIT E_XFERUNIT_N2)"
        + " INDEX(E_SISNKAI E_SISNKAI_N1)"
        + " USE_NL(E_XFER E_SISNKAI)";

    /**
     * ヒント句（監視装置用2）です。
     */
    private static final String HINT_TMP_SOTIEN2 =
        "LEADING(E_KIKIBILL)"
        + " INDEX(E_KIKIBILL E_KIKIBILL_N1)"
        + " INDEX(E_SOTI E_SOTI_N2)"
        + " INDEX(E_SISNKAI E_SISNKAI_N1)"
        + " USE_NL(E_SOTI E_SISNKAI)";

    /**
     * ヒント句（監視装置用1）の作成です。
     */
    private static final String HINT_SOTIEN1 =
        DBUtil.createSelHint(HINT_TMP_SOTIEN1, PROGRAM_NAME);

    /**
     * ヒント句（情報転送装置用1）の作成です。
     */
    private static final String HINT_XFER1 =
        DBUtil.createSelHint(HINT_TMP_XFER1, PROGRAM_NAME);

    /**
     * ヒント句（情報転送装置用2）の作成です。
     */
    private static final String HINT_XFER2 =
        DBUtil.createSelHint(HINT_TMP_XFER2, PROGRAM_NAME);

    /**
     * ヒント句（情報転送装置ユニット用1）の作成です。
     */
    private static final String HINT_XFERUNIT1 =
        DBUtil.createSelHint(HINT_TMP_XFERUNIT1, PROGRAM_NAME);

    /**
     * ヒント句（情報転送装置ユニット用2）の作成です。
     */
    private static final String HINT_XFERUNIT2 =
        DBUtil.createSelHint(HINT_TMP_XFERUNIT2, PROGRAM_NAME);

    /**
     * ヒント句（監視装置用2）の作成です。
     */
    private static final String HINT_SOTIEN2 =
        DBUtil.createSelHint(HINT_TMP_SOTIEN2, PROGRAM_NAME);

    // CW32-0421 SI修正開始
    /**
     * ヒント句の作成です。
     */
    private static final String HINT_PGNAME =
        DBUtil.createSelHint("", PROGRAM_NAME);
    // CW32-0421 SI修正終了

    /**
     * 監視装置用1のSQL文です。
     */
    private static final String SELECT_SQL_SOTIEN1 =
        " SELECT "
        + HINT_SOTIEN1
        // CW32-0421 SI修正開始
        // + " COUNT(E_KIKIBILL.A_BILL_ID) AS COUNT"
        + " E_KIKIBILL.A_BILL_ID"
        // CW32-0421 SI修正終了
        + " FROM"
        + " E_SOTI,"
        + " E_KIKIBILL,"
        + " E_CHIKI,"
        + " E_SISNKAI"
        + " WHERE"
        + " E_KIKIBILL.A_BILL_ID = ?"
        + " AND E_KIKIBILL.A_GENYOU_FLG = 1"
        + " AND E_SOTI.A_BILL_ID = E_KIKIBILL.A_BILL_ID"
        + " AND E_SOTI.A_GENYOU_FLG = 1"
        + " AND E_CHIKI.A_SOTI_ID = E_SOTI.A_SOTI_ID"
        + " AND E_CHIKI.A_KEIHOUSBT_CD = 3"
        + " AND E_CHIKI.A_TIKITANSISBT_CD <> 7";

    /**
     * 情報転送装置用のSQL文です。（ヒント句で条件分岐するのでこれだけ）
     */
    private static final String SELECT_SQL_XFER =
        " SELECT ";

    /**
     * 情報転送装置ユニット用のSQL文です。（ヒント句で条件分岐するのでこれだけ）
     */
    private static final String SELECT_SQL_XFERUNIT =
        " SELECT ";

    /**
     * 監視装置用2のSQL文です。
     */
    private static final String SELECT_SQL_SOTIEN2 =
        " SELECT "
        + HINT_SOTIEN2
        // CW32-0421 SI修正開始
        // + " COUNT(E_KIKIBILL.A_BILL_ID) AS COUNT"
        + " E_KIKIBILL.A_BILL_ID"
        // CW32-0421 SI修正終了
        + " FROM"
        + " E_SOTI,"
        + " E_KIKIBILL,"
        + " E_SISNKAI"
        + " WHERE"
        + " E_KIKIBILL.A_BILL_ID = ?"
        + " AND E_KIKIBILL.A_GENYOU_FLG = 1"
        + " AND E_SOTI.A_BILL_ID = E_KIKIBILL.A_BILL_ID"
        + " AND E_SOTI.A_GENYOU_FLG = 1"
        + " AND E_SOTI.A_SOTI_IF_CD = 4";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public OpeFstActSptListSrchYukoChkPtn1DAO(String userId) {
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

        // 有効性判定チェック要求BO
        OpeFstActSptListSrchYukoChkReqBO paramBO = (OpeFstActSptListSrchYukoChkReqBO) bo;
        // 初期重複部分をバッファに格納する
        StringBuffer sbSoti1    = new StringBuffer(SELECT_SQL_SOTIEN1);  // 監視装置1編集用
        StringBuffer sbXfer     = new StringBuffer(SELECT_SQL_XFER);     // 情報転送装置編集用
        StringBuffer sbXferUnit = new StringBuffer(SELECT_SQL_XFERUNIT); // 情報転送装置ユニット編集用
        StringBuffer sbSoti2    = new StringBuffer(SELECT_SQL_SOTIEN2);  // 監視装置2編集用
        StringBuffer sbAll      = new StringBuffer();                    // 全てをUNIONするSQL編集用

        // ================================
        // 監視装置1のSQL組立て
        // ================================
        // 監視装置IDが指定されている場合
        if (!paramBO.getSotiIdw().equals(TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTI_IDW)) {
            sbSoti1.append(" AND E_SOTI.A_SOTI_ID = ?");
        }
        // 装置群が指定されている場合
        if (paramBO.getSotignCdw() != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTIGN_CDW_INT) {
            sbSoti1.append(" AND E_SOTI.A_SOTIGN_CD = ?");
        }
        // 装置種別群が指定されている場合
        if (paramBO.getSotisbtCdw() != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTISBT_CDW_INT) {
            sbSoti1.append(" AND E_SOTI.A_SOTISBT_CD = ?");
        }
        // 装置資産管理会社が指定されている場合
        if (paramBO.getSisnkaiSotCdw() != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SISNKAI_SOT_CDW) {
            sbSoti1.append(" AND E_SOTI.A_SISNKAI_CD = ?");
        }
        sbSoti1.append(" AND E_SISNKAI.A_SISNKAI_CD = E_SOTI.A_SISNKAI_CD ");
        sbSoti1.append(" AND E_SISNKAI.A_GENYOU_FLG = 1");
        sbSoti1.append(" AND E_SISNKAI.A_GYK_FLG = 0");

        // ================================
        // 情報転送装置のSQL組立て
        // ================================
        // ヒント句
        // 装置群が指定されている場合
        if (paramBO.getSotignCdw() != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTIGN_CDW_INT) {
            sbXfer.append(HINT_XFER2);
        // 上記指定以外
        } else {
            sbXfer.append(HINT_XFER1);
        }
        // CW32-0421 SI修正開始
        // sbXfer.append(" COUNT(E_KIKIBILL.A_BILL_ID) AS COUNT");
        sbXfer.append(" E_KIKIBILL.A_BILL_ID");
        // CW32-0421 SI修正終了
        sbXfer.append(" FROM");
        sbXfer.append(" E_KIKIBILL,");
        sbXfer.append(" E_XFER,");
        sbXfer.append(" E_SISNKAI");
        sbXfer.append(" WHERE");
        sbXfer.append(" E_KIKIBILL.A_BILL_ID = ?");
        sbXfer.append(" AND E_KIKIBILL.A_GENYOU_FLG = 1");
        sbXfer.append(" AND E_XFER.A_BILL_ID = E_KIKIBILL.A_BILL_ID");
        sbXfer.append(" AND E_XFER.A_GENYOU_FLG = 1");
        sbXfer.append(" AND E_XFER.A_RESBT_CD <> 18");

        // 監視装置IDが指定されている場合
        if (!paramBO.getSotiIdw().equals(TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTI_IDW)) {
            sbXfer.append(" AND E_XFER.A_XFER_ID = ?");
        }
        // 装置群が指定されている場合
        if (paramBO.getSotignCdw() != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTIGN_CDW_INT) {
            sbXfer.append(" AND TRUNC(E_XFER.A_KIKI_CD/100000000) = ?");
        }
        // 装置種別群が指定されている場合
        if (paramBO.getSotisbtCdw() != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTISBT_CDW_INT) {
            sbXfer.append(" AND TRUNC(MOD(E_XFER.A_KIKI_CD,100000000)/100000) = ?");
        }
        // 装置資産管理会社が指定されている場合
        if (paramBO.getSisnkaiSotCdw() != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SISNKAI_SOT_CDW) {
            sbXfer.append(" AND E_XFER.A_SISNKAI_CD = ?");
        }
        sbXfer.append(" AND E_SISNKAI.A_SISNKAI_CD = E_XFER.A_SISNKAI_CD");
        sbXfer.append(" AND E_SISNKAI.A_GENYOU_FLG = 1");
        sbXfer.append(" AND E_SISNKAI.A_GYK_FLG = 0");

        // ================================
        // 情報転送装置ユニットのSQL組立て
        // ================================
        // ヒント句
        // 監視装置IDが指定されている場合
        if (!paramBO.getSotiIdw().equals(TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTI_IDW)) {
            sbXferUnit.append(HINT_XFERUNIT2);
        } else {
            sbXferUnit.append(HINT_XFERUNIT1);
        }
        // CW32-0421 SI修正開始
        // sbXferUnit.append(" COUNT(E_KIKIBILL.A_BILL_ID) AS COUNT");
        sbXferUnit.append(" E_KIKIBILL.A_BILL_ID");
        // CW32-0421 SI修正終了
        sbXferUnit.append(" FROM");
        sbXferUnit.append(" E_KIKIBILL,");
        sbXferUnit.append(" E_XFERUNIT,");
        sbXferUnit.append(" E_SISNKAI");
        sbXferUnit.append(" WHERE");
        sbXferUnit.append(" E_KIKIBILL.A_BILL_ID = ?");
        sbXferUnit.append(" AND E_KIKIBILL.A_GENYOU_FLG = 1");
        sbXferUnit.append(" AND E_XFERUNIT.A_BILL_ID = E_KIKIBILL.A_BILL_ID");
        sbXferUnit.append(" AND E_XFERUNIT.A_GENYOU_FLG = 1");

        // 監視装置IDが指定されている場合
        if (!paramBO.getSotiIdw().equals(TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTI_IDW)) {
            sbXferUnit.append(" AND E_XFERUNIT.A_XFERUNIT_ID = ?");
        }
        // 装置群が指定されている場合
        if (paramBO.getSotignCdw() != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTIGN_CDW_INT) {
            sbXferUnit.append(" AND TRUNC(E_XFERUNIT.A_KIKI_CD/100000000) = ?");
        }
        // 装置種別群が指定されている場合
        if (paramBO.getSotisbtCdw() != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTISBT_CDW_INT) {
            sbXferUnit.append(" AND TRUNC(MOD(E_XFERUNIT.A_KIKI_CD,100000000)/100000) = ?");
        }
        // 装置資産管理会社が指定されている場合
        if (paramBO.getSisnkaiSotCdw() != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SISNKAI_SOT_CDW) {
            sbXferUnit.append(" AND E_XFERUNIT.A_SISNKAI_CD = ?");
        }
        sbXferUnit.append(" AND E_SISNKAI.A_SISNKAI_CD = E_XFERUNIT.A_SISNKAI_CD");
        sbXferUnit.append(" AND E_SISNKAI.A_GENYOU_FLG = 1");
        sbXferUnit.append(" AND E_SISNKAI.A_GYK_FLG = 0");

        // ================================
        // 監視装置2のSQL組立て
        // ================================
        // 監視装置IDが指定されている場合
        if (!paramBO.getSotiIdw().equals(TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTI_IDW)) {
            sbSoti2.append(" AND E_SOTI.A_SOTI_ID = ?");
        }
        // 装置群が指定されている場合
        if (paramBO.getSotignCdw() != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTIGN_CDW_INT) {
            sbSoti2.append(" AND E_SOTI.A_SOTIGN_CD = ?");
        }
        // 装置種別群が指定されている場合
        if (paramBO.getSotisbtCdw() != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTISBT_CDW_INT) {
            sbSoti2.append(" AND E_SOTI.A_SOTISBT_CD = ?");
        }
        // 装置資産管理会社が指定されている場合
        if (paramBO.getSisnkaiSotCdw() != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SISNKAI_SOT_CDW) {
            sbSoti2.append(" AND E_SOTI.A_SISNKAI_CD = ?");
        }
        sbSoti2.append(" AND E_SISNKAI.A_SISNKAI_CD = E_SOTI.A_SISNKAI_CD");
        sbSoti2.append(" AND E_SISNKAI.A_GENYOU_FLG = 1");
        sbSoti2.append(" AND E_SISNKAI.A_GYK_FLG = 0");

        // ================================
        // 全体のSQL組立て
        // ================================
        // CW32-0421 SI修正開始
        sbAll.append(" SELECT ");
        sbAll.append(HINT_PGNAME);
        sbAll.append(" COUNT(A_BILL_ID) AS COUNT");
        sbAll.append(" FROM");
        sbAll.append(" ( ");
        // CW32-0421 SI修正終了
        sbAll.append(sbSoti1);
        sbAll.append(" UNION ALL ");
        sbAll.append(sbXfer);
        sbAll.append(" UNION ALL ");
        sbAll.append(sbXferUnit);
        sbAll.append(" UNION ALL ");
        sbAll.append(sbSoti2);
        // CW32-0421 SI修正開始
        sbAll.append(" ) ");
        // CW32-0421 SI修正終了
        return sbAll.toString();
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

        // 有効性判定チェック要求BO
        OpeFstActSptListSrchYukoChkReqBO paramBO = (OpeFstActSptListSrchYukoChkReqBO) bo;

        // バインドパラメータのカウント用
        int paramIndex = 1;
        // ================================
        // 監視装置
        // ================================
        ps.setString(paramIndex++, paramBO.getBillIdw());           // ビルID
        // 監視装置IDが指定されている場合
        if (!paramBO.getSotiIdw().equals(TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTI_IDW)) {
            ps.setString(paramIndex++, paramBO.getSotiIdw());       // 監視装置ID
        }
        // 装置群が指定されている場合
        if (paramBO.getSotignCdw() != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTIGN_CDW_INT) {
            ps.setInt(paramIndex++, paramBO.getSotignCdw());        // 装置群CD
        }
        // 装置種別群が指定されている場合
        if (paramBO.getSotisbtCdw() != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTISBT_CDW_INT) {
            ps.setInt(paramIndex++, paramBO.getSotisbtCdw());       // 装置種別群CD
        }
        // 装置資産管理会社が指定されている場合
        if (paramBO.getSisnkaiSotCdw() != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SISNKAI_SOT_CDW) {
            ps.setInt(paramIndex++, paramBO.getSisnkaiSotCdw());    // 装置資産管理会社CD
        }
        // ================================
        // 情報転送装置
        // ================================
        ps.setString(paramIndex++, paramBO.getBillIdw());           // ビルID
        // 監視装置IDが指定されている場合
        if (!paramBO.getSotiIdw().equals(TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTI_IDW)) {
            ps.setString(paramIndex++, paramBO.getSotiIdw());       // 監視装置ID
        }
        // 装置群が指定されている場合
        if (paramBO.getSotignCdw() != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTIGN_CDW_INT) {
            ps.setInt(paramIndex++, paramBO.getSotignCdw());        // 装置群CD
        }
        // 装置種別群が指定されている場合
        if (paramBO.getSotisbtCdw() != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTISBT_CDW_INT) {
            ps.setInt(paramIndex++, paramBO.getSotisbtCdw());       // 装置種別群CD
        }
        // 装置資産管理会社が指定されている場合
        if (paramBO.getSisnkaiSotCdw() != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SISNKAI_SOT_CDW) {
            ps.setInt(paramIndex++, paramBO.getSisnkaiSotCdw());    // 装置資産管理会社CD
        }
        // ================================
        // 情報転送装置ユニット
        // ================================
        ps.setString(paramIndex++, paramBO.getBillIdw());           // ビルID
        // 監視装置IDが指定されている場合
        if (!paramBO.getSotiIdw().equals(TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTI_IDW)) {
            ps.setString(paramIndex++, paramBO.getSotiIdw());       // 監視装置ID
        }
        // 装置群が指定されている場合
        if (paramBO.getSotignCdw() != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTIGN_CDW_INT) {
            ps.setInt(paramIndex++, paramBO.getSotignCdw());        // 装置群CD
        }
        // 装置種別群が指定されている場合
        if (paramBO.getSotisbtCdw() != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTISBT_CDW_INT) {
            ps.setInt(paramIndex++, paramBO.getSotisbtCdw());       // 装置種別群CD
        }
        // 装置資産管理会社が指定されている場合
        if (paramBO.getSisnkaiSotCdw() != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SISNKAI_SOT_CDW) {
            ps.setInt(paramIndex++, paramBO.getSisnkaiSotCdw());    // 装置資産管理会社CD
        }
        // ================================
        // 監視装置2
        // ================================
        ps.setString(paramIndex++, paramBO.getBillIdw());           // ビルID
        // 監視装置IDが指定されている場合
        if (!paramBO.getSotiIdw().equals(TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTI_IDW)) {
            ps.setString(paramIndex++, paramBO.getSotiIdw());       // 監視装置ID
        }
        // 装置群が指定されている場合
        if (paramBO.getSotignCdw() != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTIGN_CDW_INT) {
            ps.setInt(paramIndex++, paramBO.getSotignCdw());        // 装置群CD
        }
        // 装置種別群が指定されている場合
        if (paramBO.getSotisbtCdw() != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTISBT_CDW_INT) {
            ps.setInt(paramIndex++, paramBO.getSotisbtCdw());       // 装置種別群CD
        }
        // 装置資産管理会社が指定されている場合
        if (paramBO.getSisnkaiSotCdw() != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SISNKAI_SOT_CDW) {
            ps.setInt(paramIndex++, paramBO.getSisnkaiSotCdw());    // 装置資産管理会社CD
        }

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

        if (rs.next()) {
            list.add(rs.getBigDecimal("COUNT"));
        }
        return list;
    }
}

/*
 * $Log: OpeFstActSptListSrchYukoChkPtn1DAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
