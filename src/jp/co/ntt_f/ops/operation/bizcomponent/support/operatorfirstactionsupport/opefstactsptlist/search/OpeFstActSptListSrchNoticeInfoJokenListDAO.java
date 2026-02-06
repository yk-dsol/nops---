package jp.co.ntt_f.ops.operation.bizcomponent.support.operatorfirstactionsupport.opefstactsptlist.search;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.misc.StringUtil;
import jp.co.ntt_f.ops.common.constants.KeihoSibtCdConstants;
import jp.co.ntt_f.ops.common.constants.KeihoSistCdConstants;
import jp.co.ntt_f.ops.common.constants.KeihouSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.PaddingCharConstants;
import jp.co.ntt_f.ops.common.constants.TaioBunruiNoticeInfoCondFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.opefstactsptlist.OpeFstActSptListSrchReqBO;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.opefstactsptlist.OpeFstActSptListNoticeInfoJokenListBO;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.common.OpeFstActSptComKeihouNaiyoListBO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] アラーム条件一覧検索DAOです。</p>
 * <p>[詳 細] DAO起動。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2007/12/21 v3_2-35 新規</p>
 * <p>[履 歴] 2008/03/22 CW32-0377SIバグ修正</p>
 * <p>[履 歴] 2008/03/29 CW32-0404SIバグ修正</p>
 * <p>[履 歴] 2008/04/01 CW32-0417SIバグ修正</p>
 * <p>[履 歴] 2008/04/01 CW32-0411SIバグ修正</p>
 * <p>[履 歴] 2008/04/01 CW32-0465SIバグ修正</p>
 * <p>Copyright(c) 2007,2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/12/21 富永　賢士 初版
 * @author 2008/03/22 富永　賢士 CW32-0377SI修正
 * @author 2008/03/29 平山　剛士 CW32-0404SI修正
 * @author 2008/04/01 富永　賢士 CW32-0417SI修正
 * @author 2008/04/03 富永　賢士 CW32-0411SI修正
 * @author 2008/04/03 富永　賢士 CW32-0465SI修正
 **/

public class OpeFstActSptListSrchNoticeInfoJokenListDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: OpeFstActSptListSrchNoticeInfoJokenListDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "アラーム条件一覧検索DAO";

    /**
     * プログラム名です。
     */
    private static final String PROGRAM_NAME = "OpeFstActSptListSrchNoticeInfoJokenListDAO";

    /**
     * ヒント句です。
     */
    private static final String HINT_TMP =
          " LEADING(E_SYALM_SET_JO)"
          // CW32-0404 SI修正開始
          // + " INDEX(E_SYALM_SET_JO E_SYALM_SET_JO_P)"
          + " INDEX(E_SYALM_SET_JO E_SYALM_SET_JO_U2)"
          // CW32-0404 SI修正終了
          + " INDEX(E_TAIOUBUNRUI_MEI E_TAIOUBUNRUI_MEI_P)"
          + " INDEX(E_KIKIBILL E_KIKIBILL_N1)"
          + " INDEX(BILL_SIS E_SISNKAI_N1)"
          + " INDEX(SOTI_SIS E_SISNKAI_N1)"
          + " INDEX(E_SOTIGN E_SOTIGN_P)"
          + " INDEX(E_SOTISBT E_SOTISBT_P)"
          + " INDEX(E_EIGYO E_EIGYO_N1)"
          + " INDEX(E_SC E_SC_N1)"
          + " INDEX(E_STFOOR E_STFOOR_P)"
          + " INDEX(E_KEIHOU_NAIYO E_KEIHOU_NAIYO_P)"
          + " INDEX(E_KEIHOUSBT E_KEIHOUSBT_P)"
          + " INDEX(E_KEISOKUNAIYO E_KEISOKUNAIYO_P)"
          + " USE_NL(BILL_SIS"
          + "       SOTI_SIS"
          + "       E_TAIOUBUNRUI_MEI"
          + "       E_EIGYO"
          + "       E_SC"
          + "       BILLRANK"
          + "       E_KIKIBILL"
          + "       E_STFOOR"
          + "       SOUTIFULL"
          + "       E_SOTIGN"
          + "       E_SOTISBT"
          + "       E_KEIHOU_NAIYO"
          + "       E_KEIHOUSBT"
          + "       E_KEISOKUNAIYO)";

    /**
     * ヒント句の作成です。
     */
    private static final String HINT =
        DBUtil.createSelHint(HINT_TMP, PROGRAM_NAME);

    /**
     * ヒント句です。
     */
    private static final String HINT_TMP_1 =
        " INDEX(E_MULTIPURP_CODE E_MULTIPURP_CODE_N1)";

    /**
     * ヒント句の作成です。
     */
    private static final String HINT_1 =
        DBUtil.createSelHint(HINT_TMP_1, PROGRAM_NAME);

    /**
     * ヒント句です。
     */
    private static final String HINT_TMP_2 =
        " LEADING(E_SYALM_SET_JO) USE_NL(E_SOTI)"
        + " INDEX(E_SOTI E_SOTI_N1)"
        + " INDEX_SS(E_SYALM_SET_JO E_SYALM_SET_JO_U2)";

    /**
     * ヒント句の作成です。
     */
    private static final String HINT_2 =
        DBUtil.createSelHint(HINT_TMP_2, PROGRAM_NAME);

    /**
     * ヒント句です。
     */
    private static final String HINT_TMP_3 =
        " LEADING(E_SYALM_SET_JO) USE_NL(E_XFER)"
        + " INDEX(E_XFER E_XFER_N7)"
        + " INDEX_SS(E_SYALM_SET_JO E_SYALM_SET_JO_U2)";

    /**
     * ヒント句の作成です。
     */
    private static final String HINT_3 =
        DBUtil.createSelHint(HINT_TMP_3, PROGRAM_NAME);

    /**
     * ヒント句です。
     */
    private static final String HINT_TMP_4 =
        " LEADING(E_SYALM_SET_JO) USE_NL(E_XFERUNIT)"
        + " INDEX(E_XFERUNIT E_XFERUNIT_N1)"
        + " INDEX_SS(E_SYALM_SET_JO E_SYALM_SET_JO_U2)";

    /**
     * ヒント句の作成です。
     */
    private static final String HINT_4 =
        DBUtil.createSelHint(HINT_TMP_4, PROGRAM_NAME);

    /**
     * ヒント句です。
     */
    private static final String HINT_TMP_MINUS_1 =
        " LEADING(E_SYALM_SET_JO) USE_NL(E_XFER E_SOTI)"
        + " INDEX(E_XFER E_XFER_N7)"
        + " INDEX(E_SOTI E_SOTI_N1)"
        + " INDEX_SS(E_SYALM_SET_JO E_SYALM_SET_JO_U2)";

    /**
     * ヒント句の作成です。
     */
    private static final String HINT_MINUS_1 =
        DBUtil.createSelHint(HINT_TMP_MINUS_1, PROGRAM_NAME);

    /**
     * ヒント句です。
     */
    private static final String HINT_TMP_MINUS_2 =
        " LEADING(E_SYALM_SET_JO) USE_NL(E_XFERUNIT E_SOTI)"
        + " INDEX(E_XFERUNIT E_XFERUNIT_N1)"
        + " INDEX(E_SOTI E_SOTI_N1)"
        + " INDEX_SS(E_SYALM_SET_JO E_SYALM_SET_JO_U2)";

    /**
     * ヒント句の作成です。
     */
    private static final String HINT_MINUS_2 =
        DBUtil.createSelHint(HINT_TMP_MINUS_2, PROGRAM_NAME);

    /**
     * アラーム条件一覧検索用のSQL文です。
     */
    private static final String SELECT_SQL =
        " SELECT "
        + HINT
        + " E_SYALM_SET_JO.A_ALM_SET_REC_ID,"
        + " E_SYALM_SET_JO.A_ALM_SET_JO_ID,"
        + " E_SYALM_SET_JO.A_ALM_SET_JO_NM,"
        + " NVL(E_TAIOUBUNRUI_MEI.A_TAIOUBUNRUI_NM, '？？？？？？？？？？？？？？？') AS A_TAIOUBUNRUI_NM,"
        + " E_SYALM_SET_JO.A_BILL_IDW,"
        + " E_SYALM_SET_JO.A_SOTI_IDW,"
        + " E_SYALM_SET_JO.A_JOKEN_KBN,"
        + " E_SYALM_SET_JO.A_SOTIGN_CDW,"
        + " E_SYALM_SET_JO.A_SOTISBT_CDW,"
        + " E_SYALM_SET_JO.A_ALM_ID,"
        + " E_SYALM_SET_JO.A_TAIOUBUNRUI_CDW,"
        + " E_SYALM_SET_JO.A_SISNKAI_SOT_CDW,"
        + " E_SYALM_SET_JO.A_SISNKAI_BILL_CDW,"
        + " E_KIKIBILL.A_BILL_ID,"
        + " SOUTIFULL.A_SOTI_ID AS A_SOTI_ID,"
        + " BILL_SIS.A_SISNKAI_CD AS A_SISNKAI_BILL_CD,"
        + " SOTI_SIS.A_SISNKAI_CD AS A_SISNKAI_SOT_CD,"
        + " E_SOTIGN.A_SOTIGN_CD,"
        + " E_SOTISBT.A_SOTISBT_CD,"
        + " E_TAIOUBUNRUI_MEI.A_TAIOUBUNRUI_CD,"
        + " NVL(BILL_SIS.A_SISNKAI_NM, '？？？？？？？？？？？？？？？？？？？？') AS A_SISNKAI_BILL_NM,"
        + " NVL(SOTI_SIS.A_SISNKAI_NM, '？？？？？？？？？？？？？？？？？？？？') AS A_SISNKAI_SOT_NM,"
        + " NVL(E_SOTIGN.A_SOTIGN_NM, '？？？？？？？？？？？？') AS A_SOTIGN_NM,"
        + " NVL(E_SOTISBT.A_SOTISBT_NM, '？？？？？？？？？？？？？？？？？？？？？？？？') AS A_SOTISBT_NM,"
        + " NVL(E_EIGYO.A_EIGYO_NM, '？？？？？') AS A_EIGYO_NM,"
        + " NVL(E_SC.A_SC_NM, '？？？？？？？？？？') AS A_SC_NM,"
        + " NVL(BILLRANK.A_CODE_PROP_NM,'？') AS A_CODE_PROP_NM,"
        + " NVL(E_KIKIBILL.A_BILL_NM, '？？？？？？？？？？？？') AS A_BILL_NM,"
        + " NVL(E_STFOOR.A_FLOOR_NM, '？？？？？') AS A_FLOOR_NM,"
        + " NVL(SOUTIFULL.A_SOT_NM1, '？？？？？？？？？？？？？？？') AS A_SOT_NM1,"
        // CW32-0465 SI修正開始
        //+ " NVL(SOUTIFULL.A_SOT_NM2, '？？？？？？？？？？？？？？？') AS A_SOT_NM2,"
        + " SOUTIFULL.A_SOT_NM2 AS A_SOT_NM2,"
        // CW32-0465 SI修正終了
        + " SOUTIFULL.A_GOKI,"
        + " E_SYALM_SET_JO.A_KEIHOUSBT_CDW,"
        + " E_SYALM_SET_JO.A_KEIHOU_CDW,"
        + " E_SYALM_SET_JO.A_KEIHO_SIBT_CDW,"
        + " E_SYALM_SET_JO.A_KEIHO_SIST_CDW,"
        + " E_KEIHOUSBT.A_KEIHOUSBT_NM,"
        + " E_KEIHOU_NAIYO.A_KEIHOU_NM,"
        + " NVL(E_KEISOKUNAIYO.A_KEISOKU_NM, '？？？？？？？？') AS A_KEISOKU_NM"
        + " FROM"
        + " E_SYALM_SET_JO,"
        + " E_SISNKAI BILL_SIS,"
        + " E_SISNKAI SOTI_SIS,"
        + " E_TAIOUBUNRUI_MEI,"
        + " E_SOTIGN,"
        + " E_SOTISBT,"
        + " E_KIKIBILL,"
        + " E_EIGYO,"
        + " E_SC,"
        + " (SELECT"
        +       HINT_1
        + "     A_CODE_PROP,"
        + "     A_CODE_PROP_NM"
        + "     FROM"
        + "     E_MULTIPURP_CODE"
        + "     WHERE"
        + "     A_MULTCODE_ID = 002013) BILLRANK,"
                /*    E_SOTI, */
                /* 監視装置En,情報転送装置En,情報転送装置ユニットEnの結合 */
        + " (SELECT"
        +       HINT_2
                /* 監視装置En */
        + "     E_SOTI.A_SOTI_ID    AS A_SOTI_ID,"
        + "     E_SOTI.A_SOT_NM1    AS A_SOT_NM1,"
        + "     E_SOTI.A_SOT_NM2    AS A_SOT_NM2,"
        + "     E_SOTI.A_GOKI       AS A_GOKI,"
        + "     E_SOTI.A_FLOOR_CD   AS A_FLOOR_CD,"
        + "     E_SOTI.A_GENYOU_FLG AS A_GENYOU_FLG"
        + "  FROM"
        + "     E_SOTI,"
        + "     E_SYALM_SET_JO"
        + "  WHERE"
        + "     E_SYALM_SET_JO.A_ALM_ID = ? AND"
        + "    (E_SYALM_SET_JO.A_SOTI_IDW < '999999999999999999999999999999999' OR"
        + "     E_SYALM_SET_JO.A_SOTI_IDW > '999999999999999999999999999999999') AND"
        + "     E_SYALM_SET_JO.A_SOTI_IDW = E_SOTI.A_SOTI_ID AND"
        + "     E_SOTI.A_GENYOU_FLG       = 1"
        + "  UNION"
        // CW32-0404 SI修正開始
        + " ("
        // CW32-0404 SI修正終了
        + "  SELECT"
        +       HINT_3
                /* 情報転送装置En */
        + "     E_XFER.A_XFER_ID    AS A_SOTI_ID,"
        + "     E_XFER.A_XFER_CNM   AS A_SOT_NM1,"
        + "     E_XFER.A_XFER_KNM   AS A_SOT_NM2,"
        + "     E_XFER.A_GOKI       AS A_GOKI,"
        + "     E_XFER.A_FLOOR_CD   AS A_FLOOR_CD,"
        + "     E_XFER.A_GENYOU_FLG AS A_GENYOU_FLG"
        + "  FROM"
        + "     E_XFER,"
        + "     E_SYALM_SET_JO"
        + "  WHERE"
        + "     E_SYALM_SET_JO.A_ALM_ID = ? AND"
        + "    (E_SYALM_SET_JO.A_SOTI_IDW < '999999999999999999999999999999999' OR"
        + "     E_SYALM_SET_JO.A_SOTI_IDW > '999999999999999999999999999999999') AND"
        + "     E_SYALM_SET_JO.A_SOTI_IDW      = E_XFER.A_XFER_ID AND"
        + "     E_XFER.A_GENYOU_FLG            = 1"
        + "  MINUS"
        /* 情報転送装置Enと監視装置En両方に存在するSOTI_IDを排除する。 */
        + "  SELECT"
        +    HINT_MINUS_1
                /* 情報転送装置En */
        + "     E_XFER.A_XFER_ID               AS A_SOTI_ID,"
        + "     E_XFER.A_XFER_CNM              AS A_SOT_NM1,"
        + "     E_XFER.A_XFER_KNM              AS A_SOT_NM2,"
        + "     E_XFER.A_GOKI                  AS A_GOKI,"
        + "     E_XFER.A_FLOOR_CD              AS A_FLOOR_CD,"
        + "     E_XFER.A_GENYOU_FLG            AS A_GENYOU_FLG"
        + "  FROM"
        + "     E_XFER,"
        + "     E_SOTI,"
        + "     E_SYALM_SET_JO"
        + "  WHERE"
        + "     E_SYALM_SET_JO.A_ALM_ID = ? AND"
        + "    (E_SYALM_SET_JO.A_SOTI_IDW < '999999999999999999999999999999999' OR"
        + "     E_SYALM_SET_JO.A_SOTI_IDW > '999999999999999999999999999999999') AND"
        + "     E_SYALM_SET_JO.A_SOTI_IDW      = E_XFER.A_XFER_ID AND"
        + "     E_XFER.A_GENYOU_FLG            = 1 AND"
        + "     E_XFER.A_XFER_ID               = E_SOTI.A_SOTI_ID AND"
        + "     E_SOTI.A_GENYOU_FLG            = 1"
        // CW32-0404 SI修正開始
        + " )"
        // CW32-0404 SI修正終了
        + " UNION"
        // CW32-0404 SI修正開始
        + " ("
        // CW32-0404 SI修正終了
        + "  SELECT"
        +       HINT_4
               /* 情報転送装置ユニットEn */
        + "    E_XFERUNIT.A_XFERUNIT_ID       AS A_SOTI_ID,"
        + "    E_XFERUNIT.A_XFERUNIT_CNM      AS A_SOT_NM1,"
        + "    E_XFERUNIT.A_XFERUNIT_KNM      AS A_SOT_NM2,"
        + "    E_XFERUNIT.A_GOKI              AS A_GOKI,"
        + "    E_XFERUNIT.A_FLOOR_CD          AS A_FLOOR_CD,"
        + "    E_XFERUNIT.A_GENYOU_FLG        AS A_GENYOU_FLG"
        + "  FROM"
        + "    E_XFERUNIT,"
        + "    E_SYALM_SET_JO"
        + "  WHERE"
        + "     E_SYALM_SET_JO.A_ALM_ID = ? AND"
        + "    (E_SYALM_SET_JO.A_SOTI_IDW < '999999999999999999999999999999999' OR"
        + "     E_SYALM_SET_JO.A_SOTI_IDW > '999999999999999999999999999999999') AND"
        + "     E_SYALM_SET_JO.A_SOTI_IDW = E_XFERUNIT.A_XFERUNIT_ID AND"
        + "     E_XFERUNIT.A_GENYOU_FLG   = 1"
        + "  MINUS"
        /* 情報転送装置ユニットEnと監視装置En両方に存在するSOTI_IDを排除する。 */
        + "  SELECT"
        + HINT_MINUS_2
           /* 情報転送装置ユニットEn */
        + "     E_XFERUNIT.A_XFERUNIT_ID       AS A_SOTI_ID,"
        + "     E_XFERUNIT.A_XFERUNIT_CNM      AS A_SOT_NM1,"
        + "     E_XFERUNIT.A_XFERUNIT_KNM      AS A_SOT_NM2,"
        + "     E_XFERUNIT.A_GOKI              AS A_GOKI,"
        + "     E_XFERUNIT.A_FLOOR_CD          AS A_FLOOR_CD,"
        + "     E_XFERUNIT.A_GENYOU_FLG        AS A_GENYOU_FLG"
        + "  FROM"
        + "     E_XFERUNIT,"
        + "     E_SOTI,"
        + "     E_SYALM_SET_JO"
        + "  WHERE"
        + "     E_SYALM_SET_JO.A_ALM_ID = ? AND"
        + "    (E_SYALM_SET_JO.A_SOTI_IDW < '999999999999999999999999999999999' OR"
        + "     E_SYALM_SET_JO.A_SOTI_IDW > '999999999999999999999999999999999') AND"
        + "     E_SYALM_SET_JO.A_SOTI_IDW      = E_XFERUNIT.A_XFERUNIT_ID AND"
        + "     E_XFERUNIT.A_GENYOU_FLG        = 1 AND"
        + "     E_XFERUNIT.A_XFERUNIT_ID       = E_SOTI.A_SOTI_ID AND"
        + "     E_SOTI.A_GENYOU_FLG            = 1"
        // CW32-0404 SI修正開始
        + " )"
        // CW32-0404 SI修正終了
        + " ) SOUTIFULL,"
        + " E_STFOOR,"
        + " E_KEIHOU_NAIYO,"
        + " E_KEIHOUSBT,"
        + " E_KEISOKUNAIYO"
        + " WHERE"
        + " E_SYALM_SET_JO.A_ALM_ID           = ? AND"
        + " E_SYALM_SET_JO.A_TAIOUBUNRUI_CDW  = E_TAIOUBUNRUI_MEI.A_TAIOUBUNRUI_CD(+) AND"
        + " E_SYALM_SET_JO.A_SISNKAI_BILL_CDW = BILL_SIS.A_SISNKAI_CD(+) AND"
        + " BILL_SIS.A_GENYOU_FLG(+)          = 1 AND"
        + " E_SYALM_SET_JO.A_SISNKAI_SOT_CDW  = SOTI_SIS.A_SISNKAI_CD(+) AND"
        + " SOTI_SIS.A_GENYOU_FLG(+)          = 1 AND"
        + " E_SYALM_SET_JO.A_SOTIGN_CDW       = E_SOTIGN.A_SOTIGN_CD(+) AND"
        + " E_SYALM_SET_JO.A_SOTISBT_CDW      = E_SOTISBT.A_SOTISBT_CD(+) AND"
        + " E_SYALM_SET_JO.A_BILL_IDW         = E_KIKIBILL.A_BILL_ID(+) AND"
        + " E_KIKIBILL.A_GENYOU_FLG(+)        = 1 AND"
        + " E_KIKIBILL.A_EIGYO_CD             = E_EIGYO.A_EIGYO_CD(+) AND"
        + " E_EIGYO.A_GENYOU_FLG(+)           = 1 AND"
        + " E_KIKIBILL.A_SC_CD                = E_SC.A_SC_CD(+) AND"
        + " E_SC.A_GENYOU_FLG(+)              = 1 AND"
        + " TO_CHAR(E_KIKIBILL.A_BLRANK_CD)   = BILLRANK.A_CODE_PROP(+) AND"
        + " E_SYALM_SET_JO.A_SOTI_IDW         = SOUTIFULL.A_SOTI_ID(+) AND"
        + " SOUTIFULL.A_FLOOR_CD              = E_STFOOR.A_FLOOR_CD(+) AND"
        + " SOUTIFULL.A_GENYOU_FLG(+)         = 1 AND"
        + " E_SYALM_SET_JO.A_KEIHOU_CDW       = E_KEIHOU_NAIYO.A_KEIHOU_CD(+) AND"
        + " E_SYALM_SET_JO.A_KEIHOUSBT_CDW    = E_KEIHOUSBT.A_KEIHOUSBT_CD(+) AND"
        + " E_SYALM_SET_JO.A_KEIHOU_CDW       = E_KEISOKUNAIYO.A_KEISOKU_CD(+)"
        + " ORDER BY A_ALM_SET_JO_ID ASC,A_ALM_SET_REC_ID ASC";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public OpeFstActSptListSrchNoticeInfoJokenListDAO(String userId) {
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

        // オペレータ初動サポート一覧要求BO
        OpeFstActSptListSrchReqBO paramBO = (OpeFstActSptListSrchReqBO) bo;

        // 電文中のアラームID
        ps.setLong(1, paramBO.getSrchId());
        ps.setLong(2, paramBO.getSrchId());
        ps.setLong(3, paramBO.getSrchId());
        ps.setLong(4, paramBO.getSrchId());
        ps.setLong(5, paramBO.getSrchId());
        ps.setLong(6, paramBO.getSrchId());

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

            // アラーム条件一覧リストBO
            OpeFstActSptListNoticeInfoJokenListBO row = new OpeFstActSptListNoticeInfoJokenListBO();
            // 警報リスト
            List keihouList = new ArrayList();
            OpeFstActSptComKeihouNaiyoListBO keihouListBO = null;
            // アラーム条件IDワーク
            long tempJokenId = 0;
            // アラーム条件管理IDワーク
            long tempRecId = 0;
            // 初回フラグ
            boolean firstFlg = true;
            while (rsWrap.next()) {
                if (tempRecId == rsWrap.getLong("A_ALM_SET_REC_ID") && !firstFlg) {
                    continue;
                } else {
                    tempRecId = rsWrap.getLong("A_ALM_SET_REC_ID");
                }
                // アラーム条件IDワークとアラーム条件IDとが異なる場合、または初回の場合
                if (tempJokenId != rsWrap.getLong("A_ALM_SET_JO_ID")
                    || firstFlg) {

                    // 初回でない場合、リストにSQL取得結果を追加する
                    if (!firstFlg) {
                        row.setKeihouList(keihouList);
                        list.add(row);
                        keihouList = new ArrayList();
                        row = new OpeFstActSptListNoticeInfoJokenListBO();
                    // 初回の場合、フラグOFFする
                    } else {
                        firstFlg = false;
                    }

                    // DB取得結果を設定
                    row.setAlmSetJoId(rsWrap.getLong("A_ALM_SET_JO_ID"));
                    row.setAlmSetJoNm(rsWrap.getString("A_ALM_SET_JO_NM"));
                    row.setAlmId(rsWrap.getLong("A_ALM_ID"));
                    // 対応分類名称を設定
                    row.getResEnData().setTaioubunruiCdw(rsWrap.getInt("A_TAIOUBUNRUI_CDW"));
                    if (rsWrap.getInt("A_TAIOUBUNRUI_CDW")
                            != TaioBunruiNoticeInfoCondFlgConstants.WIZ_TAIOUBUNRUI_CDW) {
                        row.setTaioubunruiNmDisp("対応分類：" + rsWrap.getString("A_TAIOUBUNRUI_NM"));
                    }
                    // 設備資産管理会社を設定
                    row.getResEnData().setSisnkaiSotCdw(rsWrap.getInt("A_SISNKAI_SOT_CDW"));
                    if (rsWrap.getInt("A_SISNKAI_SOT_CDW")
                            != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SISNKAI_SOT_CDW) {
                        row.setSisnkaiSotNmDisp("設備資産管理会社：" + rsWrap.getString("A_SISNKAI_SOT_NM"));
                    }
                    // ビル資産管理会社を設定
                    row.getResEnData().setSisnkaiBillCdw(rsWrap.getInt("A_SISNKAI_BILL_CDW"));
                    if (rsWrap.getInt("A_SISNKAI_BILL_CDW")
                            != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SISNKAI_BILL_CDW) {
                        row.setSisnkaiBillNmDisp("ビル資産管理会社：" + rsWrap.getString("A_SISNKAI_BILL_NM"));
                    }
                    // 設備群を設定
                    row.getResEnData().setSotignCdw(rsWrap.getInt("A_SOTIGN_CDW"));
                    if (rsWrap.getInt("A_SOTIGN_CDW") != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTIGN_CDW_INT) {
                        row.setSotignNmDisp("設備群：" + rsWrap.getString("A_SOTIGN_NM"));
                    }
                    // 設備種別群を設定
                    row.getResEnData().setSotisbtCdw(rsWrap.getInt("A_SOTISBT_CDW"));
                    if (rsWrap.getInt("A_SOTISBT_CDW") != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTISBT_CDW_INT) {
                        row.setSotisbtNmDisp("設備種別群：" + rsWrap.getString("A_SOTISBT_NM"));
                    }
                    // ビル名を設定
                    row.getResEnData().setBillIdw(rsWrap.getString("A_BILL_IDW"));
                    if (!rsWrap.getString("A_BILL_IDW").equals(
                            TaioBunruiNoticeInfoCondFlgConstants.WIZ_BILL_IDW)) {
                        String blrank = rsWrap.getString("A_CODE_PROP_NM");
                        // ビルランク一般（全角スペース）の場合、左詰め""する
                        if (blrank.equals(PaddingCharConstants.DOUBLE_PADDING_CHAR)) {
                            blrank = "";
                        }
                        row.setBillNmDisp(rsWrap.getString("A_EIGYO_NM") + PaddingCharConstants.DOUBLE_SLASH_CHAR
                            + rsWrap.getString("A_SC_NM") + PaddingCharConstants.DOUBLE_SLASH_CHAR
                            + blrank + rsWrap.getString("A_BILL_NM"));
                    }
                    // 装置名を設定
                    String goki = rsWrap.getString("A_GOKI");
                    if (goki == null) {
                        goki = "????";
                    }
                    row.getResEnData().setSotiIdw(rsWrap.getString("A_SOTI_IDW"));
                    if (!rsWrap.getString("A_SOTI_IDW").equals(TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTI_IDW)) {
                        // CW32-0465 SI修正開始
                        // if (!rsWrap.getString("A_SOT_NM2").equals("？？？？？？？？？？？？？？？")) {
                        if (rsWrap.getString("A_SOT_NM2") != null && rsWrap.getString("A_SOT_NM2").length() > 0) {
                        // CW32-0465 SI修正終了
                            row.setSotNmDisp(rsWrap.getString("A_FLOOR_NM") + PaddingCharConstants.DOUBLE_SLASH_CHAR
                                    + rsWrap.getString("A_SOT_NM1") + PaddingCharConstants.PADDING_CHAR
                                    + rsWrap.getString("A_SOT_NM2") + PaddingCharConstants.PADDING_CHAR
                                    + goki);
                        } else {
                            row.setSotNmDisp(rsWrap.getString("A_FLOOR_NM") + PaddingCharConstants.DOUBLE_SLASH_CHAR
                                    + rsWrap.getString("A_SOT_NM1") + PaddingCharConstants.PADDING_CHAR
                                    + goki);
                        }
                    }

                    // ビルが指定されている場合
                    if (!rsWrap.getString("A_BILL_IDW").equals(
                            TaioBunruiNoticeInfoCondFlgConstants.WIZ_BILL_IDW)) {
                        // 対応分類CD、資産ビルCD、資産設備CD、装置群CD、装置種別群CD、ビルID、装置IDが取得できない(NULL)の場合
                        //　対応分類CD
                        if ((rsWrap.getInt("A_TAIOUBUNRUI_CDW")
                                        != TaioBunruiNoticeInfoCondFlgConstants.WIZ_TAIOUBUNRUI_CDW
                                        && rsWrap.getString("A_TAIOUBUNRUI_CD") == null)
                                // 資産ビルCD
                                || (rsWrap.getInt("A_SISNKAI_BILL_CDW")
                                        != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SISNKAI_BILL_CDW
                                        && rsWrap.getString("A_SISNKAI_BILL_CD") == null)
                                // 資産設備CD
                                || (rsWrap.getInt("A_SISNKAI_SOT_CDW")
                                        != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SISNKAI_SOT_CDW
                                        && rsWrap.getString("A_SISNKAI_SOT_CD") == null)
                                // 装置群CD
                                || (rsWrap.getInt("A_SOTIGN_CDW")
                                        != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTIGN_CDW_INT
                                        &&  rsWrap.getString("A_SOTIGN_CD") == null)
                                // 装置種別群CD
                                || (rsWrap.getInt("A_SOTISBT_CDW")
                                        != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTISBT_CDW_INT
                                        && rsWrap.getString("A_SOTISBT_CD") == null)
                                // ビルID
                                || (!rsWrap.getString("A_BILL_IDW")
                                        .equals(TaioBunruiNoticeInfoCondFlgConstants.WIZ_BILL_IDW)
                                        && rsWrap.getString("A_BILL_ID") == null)
                                // 装置ID
                                || (!rsWrap.getString("A_SOTI_IDW")
                                .equals(TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTI_IDW)
                                        && rsWrap.getString("A_SOTI_ID") == null)) {
                            // 無効(false)を設定
                            row.setSetJoYukoFlg(false);
                        } else {
                            // 有効(true)を設定
                            row.setSetJoYukoFlg(true);
                        }
                    } else {
                        // 有効(true)を設定
                        row.setSetJoYukoFlg(true);
                    }
                    // 警報リストを設定
                    keihouListBO = setKeihouList(rsWrap, true);
                    if (keihouListBO != null) {
                        keihouList.add(keihouListBO);
                    }
                    // アラーム条件IDワークにアラーム条件IDを設定
                    tempJokenId = rsWrap.getLong("A_ALM_SET_JO_ID");
                    continue;
                // アラーム条件IDとアラーム条件IDワークが同じ場合
                } else {
                    // 警報リストを設定
                    keihouListBO = setKeihouList(rsWrap, false);
                    if (keihouListBO != null) {
                        keihouList.add(keihouListBO);
                    }
                    continue;
                }
            }
            // LOOP最後のデータをlistに入れる。
            if (!firstFlg) {
                row.setKeihouList(keihouList);
                list.add(row);
            }
        }
        return list;
    }
    /**
     * <p>[概 要] 警報リストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rsWrap ResultSetWrapオブジェクト
     * @param hedaEditFlg ヘッダ編集フラグ
     * @return 警報リストBO
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected OpeFstActSptComKeihouNaiyoListBO setKeihouList(
            ResultSetWrap rsWrap, boolean hedaEditFlg) throws SQLException {

        // 警報リストのBO
        OpeFstActSptComKeihouNaiyoListBO keihouListBO = new OpeFstActSptComKeihouNaiyoListBO();
        // CW32-0417 SI削除開始
        // 警報設定フラグ
        //boolean keihouSetFlg = false;
        // 警報識別CD編集フラグ
        // boolean keihoSibtCdEditFlg = false;
        // CW32-0417 SI削除終了

        // 警報名称バッファ
        StringBuffer sbKeihou = new StringBuffer();

        // 警報種別、警報識別、警報識別詳細、警報内容、有効性判定パターン
        int keihousbtCdw = rsWrap.getInt("A_KEIHOUSBT_CDW");
        int keihoSibtCdw = rsWrap.getInt("A_KEIHO_SIBT_CDW");
        int keihoSistCdw = rsWrap.getInt("A_KEIHO_SIST_CDW");
        int keihouCdw    = rsWrap.getInt("A_KEIHOU_CDW");
        int yukoChkPtn   = 0;

        // CW32-0417 SI追加開始
        // 対応分類CDが未設定(ALL9)の場合
        if (rsWrap.getInt("A_TAIOUBUNRUI_CDW")
                == TaioBunruiNoticeInfoCondFlgConstants.WIZ_TAIOUBUNRUI_CDW) {
        // CW32-0417 SI追加終了
            // 警報名称の設定
            if (hedaEditFlg) {
                sbKeihou = new StringBuffer("警報：");
            } else {
                sbKeihou = new StringBuffer("　　　");
            }
        // CW32-0417 SI追加開始
        }
        // CW32-0417 SI追加終了

        // 警報種別名を全角５文字にパディング
        String keihousbtNm = StringUtil.rightPadding(rsWrap.getString("A_KEIHOUSBT_NM"),
                PaddingCharConstants.DOUBLE_PADDING_CHAR, 10);

        // CW32-0377 SI修正開始
        //// 警報種別、警報識別、警報識別詳細、警報内容が設定されている場合
        //if (keihousbtCdw != TaioBunruiNoticeInfoCondFlgConstants.WIZ_KEIHOUSBT_CDW
        //    && keihoSibtCdw != TaioBunruiNoticeInfoCondFlgConstants.WIZ_KEIHO_SIBT_CDW
        //    && keihoSistCdw != TaioBunruiNoticeInfoCondFlgConstants.WIZ_KEIHO_SIST_CDW
        //    && keihouCdw    != TaioBunruiNoticeInfoCondFlgConstants.WIZ_KEIHOU_CDW) {
        // 警報種別、警報内容が設定されている場合
        if (keihousbtCdw != TaioBunruiNoticeInfoCondFlgConstants.WIZ_KEIHOUSBT_CDW
                && keihouCdw != TaioBunruiNoticeInfoCondFlgConstants.WIZ_KEIHOU_CDW) {
        // CW32-0377 SI修正終了

            // 警報名称を設定
            sbKeihou.append(keihousbtNm);

            // 警報識別CDが2:計測しきい値の場合
            if (keihoSibtCdw == KeihoSibtCdConstants.MEAS_THRESHOLD) {
                sbKeihou.append(rsWrap.getString("A_KEISOKU_NM"));
            } else {
                sbKeihou.append(rsWrap.getString("A_KEIHOU_NM"));
            }
            // 有効性判定パターン４を設定
            yukoChkPtn = OpeFstActSptComKeihouNaiyoListBO.YUKOCHKPTN_PTN4;
            // CW32-0417 SI削除開始
            //keihoSibtCdEditFlg = true;
            //keihouSetFlg = true;
            // CW32-0417 SI削除開始

        // CW32-0377 SI修正開始
        //// 警報種別(設定なし)、警報識別、警報識別詳細、警報内容が設定されている場合
        //} else if (keihousbtCdw == TaioBunruiNoticeInfoCondFlgConstants.WIZ_KEIHOUSBT_CDW
        //        && keihoSibtCdw != TaioBunruiNoticeInfoCondFlgConstants.WIZ_KEIHO_SIBT_CDW
        //        && keihoSistCdw != TaioBunruiNoticeInfoCondFlgConstants.WIZ_KEIHO_SIST_CDW
        //        && keihouCdw    != TaioBunruiNoticeInfoCondFlgConstants.WIZ_KEIHOU_CDW) {
        // 警報種別（設定なし）、警報内容が設定されている場合
        } else if (keihousbtCdw == TaioBunruiNoticeInfoCondFlgConstants.WIZ_KEIHOUSBT_CDW
                && keihouCdw != TaioBunruiNoticeInfoCondFlgConstants.WIZ_KEIHOU_CDW) {
        // CW32-0377 SI修正終了

            // 警報名称を設定(全角スペース５文字分)
            sbKeihou.append("　　　　　");

            // 警報識別CDが2:計測しきい値の場合
            if (keihoSibtCdw == KeihoSibtCdConstants.MEAS_THRESHOLD) {
                sbKeihou.append(rsWrap.getString("A_KEISOKU_NM"));
            } else {
                sbKeihou.append(rsWrap.getString("A_KEIHOU_NM"));
            }
            // 有効性判定パターン３を設定
            yukoChkPtn = OpeFstActSptComKeihouNaiyoListBO.YUKOCHKPTN_PTN3;
            // CW32-0417 SI削除開始
            //keihoSibtCdEditFlg = true;
            //keihouSetFlg = true;
            // CW32-0417 SI削除終了

        // CW32-0377 SI修正開始
        //// 警報種別、警報識別(設定なし)、警報識別詳細(設定なし)、警報内容(設定なし)が設定されている場合
        //} else if (keihousbtCdw != TaioBunruiNoticeInfoCondFlgConstants.WIZ_KEIHOUSBT_CDW
        //        && keihoSibtCdw == TaioBunruiNoticeInfoCondFlgConstants.WIZ_KEIHO_SIBT_CDW
        //        && keihoSistCdw == TaioBunruiNoticeInfoCondFlgConstants.WIZ_KEIHO_SIST_CDW
        //        && keihouCdw    == TaioBunruiNoticeInfoCondFlgConstants.WIZ_KEIHOU_CDW) {
        // 警報種別、警報内容(設定なし)が設定されている場合
        } else if (keihousbtCdw != TaioBunruiNoticeInfoCondFlgConstants.WIZ_KEIHOUSBT_CDW
                && keihouCdw == TaioBunruiNoticeInfoCondFlgConstants.WIZ_KEIHOU_CDW) {
        // CW32-0377 SI修正終了

            // 警報名称を設定
            sbKeihou.append(keihousbtNm);

            // 警報種別CDが3:通信異常の場合
            if (keihousbtCdw == KeihouSbtCdConstants.COMM_TROUBLE) {
                // 有効性判定パターン１を設定
                yukoChkPtn = OpeFstActSptComKeihouNaiyoListBO.YUKOCHKPTN_PTN1;
            } else {
                // 有効性判定パターン２を設定
                yukoChkPtn = OpeFstActSptComKeihouNaiyoListBO.YUKOCHKPTN_PTN2;
            }

            // CW32-0417 SI削除開始
            //keihoSibtCdEditFlg = false;
            //keihouSetFlg = true;
            // CW32-0417 SI削除終了
        }
        // CW32-0417 SI削除開始
        //// 警報設定フラグON、警報識別CD編集フラグONの場合
        //if (keihouSetFlg && keihoSibtCdEditFlg) {
        // CW32-0417 SI削除終了
            // 警報識別CDを警報名称に設定
            switch (keihoSibtCdw) {
            case KeihoSibtCdConstants.MEAS_THRESHOLD:
                if (keihoSistCdw == KeihoSistCdConstants.MONITOR_MAX) {
                    sbKeihou.append("　上限");
                } else if (keihoSistCdw == KeihoSistCdConstants.MONITOR_MIN) {
                    sbKeihou.append("　下限");
                }
                break;
            case KeihoSibtCdConstants.TIME_THRESHOLD:
                if (keihoSistCdw == KeihoSistCdConstants.TIME_THRHID1) {
                    sbKeihou.append("　長時間１");
                } else if (keihoSistCdw == KeihoSistCdConstants.TIME_THRHID2) {
                    sbKeihou.append("　長時間２");
                }
                break;
            case KeihoSibtCdConstants.MACRO:
                // CW32-0411 SI削除開始
                //sbKeihou.append("　（マクロ）");
                sbKeihou.append("（マクロ）");
                // CW32-0411 SI削除開始
                break;
            default:
                break;
            }
        // CW32-0417 SI削除開始
        //}
        // 警報設定フラグONの場合
        //if (keihouSetFlg) {
        // CW32-0417 SI削除開始
            // 警報リストのBOを設定し返却する
            // 警報リストのBOを設定し返却する
            keihouListBO.setKeihousbtCd(keihousbtCdw);
            keihouListBO.setKeihouCd(keihouCdw);
            keihouListBO.setKeihouSibtCd(keihoSibtCdw);
            keihouListBO.setKeihouSistCd(keihoSistCdw);
            keihouListBO.setKeihouNm(sbKeihou.toString());
            keihouListBO.setYukoChkPtn(yukoChkPtn);
            return keihouListBO;
        // CW32-0417 SI削除開始
        //} else {
        //    // 警報リストのBOを返却しない
        //    return null;
        //}
        //CW32-0417 SI削除開始
    }
}

/*
 * $Log: OpeFstActSptListSrchNoticeInfoJokenListDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
