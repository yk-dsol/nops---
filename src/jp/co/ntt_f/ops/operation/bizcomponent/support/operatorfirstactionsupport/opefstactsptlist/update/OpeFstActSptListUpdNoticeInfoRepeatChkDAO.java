package jp.co.ntt_f.ops.operation.bizcomponent.support.operatorfirstactionsupport.opefstactsptlist.update;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] アラーム重複チェックDAOです。</p>
 * <p>[詳 細] DAO起動。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2007/12/21 v3_2-35 新規</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/12/21 富永　賢士 初版
 */

public class OpeFstActSptListUpdNoticeInfoRepeatChkDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: OpeFstActSptListUpdNoticeInfoRepeatChkDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "アラーム重複チェックDAO";

    /**
     * プログラム名です。
     */
    private static final String PROGRAM_NAME = "OpeFstActSptListUpdNoticeInfoRepeatChkDAO";

    /**
     * ヒント句です。
     */
    private static final String HINT_TMP =
        " LEADING(E_SYALM_SET_JO)"
        + " INDEX(E_SYALM E_SYALM_P)"
        + " INDEX(E_SYALM_SET_JO E_SYALM_SET_JO_N4)"
        + " USE_NL(E_SYALM)";

    /**
     * ヒント句の作成です。
     */
    private static final String HINT =
        DBUtil.createSelHint(HINT_TMP, PROGRAM_NAME);

    /**
     * アラーム重複チェック検索用のSQL文です。
     */
    private static final String SELECT_SQL =
        " SELECT "
        + HINT
        + " COUNT(E_SYALM.A_ALM_ID) AS CNT"
        + " FROM"
        + " E_SYALM,"
        + " E_SYALM_SET_JO"
        + " WHERE"
        + " E_SYALM.A_ALM_ID                  = E_SYALM_SET_JO.A_ALM_ID AND"
        + " E_SYALM.A_ALM_TUCHI_TIME          = ?  AND"
        + " E_SYALM.A_TUCHI_INTV              = ?  AND"
        + " E_SYALM.A_TUCHI_KAIJO             = ?  AND"
        + " E_SYALM.A_ALM_ID                  <> ? AND"
        + " E_SYALM_SET_JO.A_SISNKAI_BILL_CDW = ?  AND"
        + " E_SYALM_SET_JO.A_SISNKAI_SOT_CDW  = ?  AND"
        + " E_SYALM_SET_JO.A_SOTIGN_CDW       = ?  AND"
        + " E_SYALM_SET_JO.A_SOTISBT_CDW      = ?  AND"
        + " E_SYALM_SET_JO.A_BILL_IDW         = ?  AND"
        + " E_SYALM_SET_JO.A_SOTI_IDW         = ?  AND"
        + " E_SYALM_SET_JO.A_KEIHOUSBT_CDW    = ?  AND"
        + " E_SYALM_SET_JO.A_KEIHOU_CDW       = ?  AND"
        + " E_SYALM_SET_JO.A_KEIHO_SIBT_CDW   = ?  AND"
        + " E_SYALM_SET_JO.A_KEIHO_SIST_CDW   = ?  AND"
        + " E_SYALM_SET_JO.A_TAIOUBUNRUI_CDW  = ?";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public OpeFstActSptListUpdNoticeInfoRepeatChkDAO(String userId) {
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

        return SELECT_SQL;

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

        // オペレータ初動サポート一覧更新要求BO
        OpeFstActSptListUpdNoticeInfoRepeatChkReqBO paramBO = (OpeFstActSptListUpdNoticeInfoRepeatChkReqBO) bo;

        // アラーム・アラーム設定条件のデータ
        ps.setInt(1,     paramBO.getAlmTuchiTime());
        ps.setInt(2,     paramBO.getTuchiIntv());
        ps.setInt(3,     paramBO.getTuchiKaijo());
        ps.setLong(4,    paramBO.getAlmId());
        ps.setInt(5,     paramBO.getAlmChkEnWizSetData().getSisnkaiBillCdw());
        ps.setInt(6,     paramBO.getAlmChkEnWizSetData().getSisnkaiSotCdw());
        ps.setInt(7,     paramBO.getAlmChkEnWizSetData().getSotignCdw());
        ps.setInt(8,     paramBO.getAlmChkEnWizSetData().getSotisbtCdw());
        ps.setString(9,  paramBO.getAlmChkEnWizSetData().getBillIdw());
        ps.setString(10, paramBO.getAlmChkEnWizSetData().getSotiIdw());
        ps.setInt(11,    paramBO.getAlmChkEnWizSetData().getKeihousbtCdw());
        ps.setInt(12,    paramBO.getAlmChkEnWizSetData().getKeihouCdw());
        ps.setInt(13,    paramBO.getAlmChkEnWizSetData().getKeihoSibtCdw());
        ps.setInt(14,    paramBO.getAlmChkEnWizSetData().getKeihoSistCdw());
        ps.setInt(15,    paramBO.getAlmChkEnWizSetData().getTaioubunruiCdw());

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
            list.add(rs.getBigDecimal("CNT"));
        }
        return list;
    }
}

/*
 * $Log: OpeFstActSptListUpdNoticeInfoRepeatChkDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
