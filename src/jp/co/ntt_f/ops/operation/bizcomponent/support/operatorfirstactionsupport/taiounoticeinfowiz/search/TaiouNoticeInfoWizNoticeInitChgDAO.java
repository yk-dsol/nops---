package jp.co.ntt_f.ops.operation.bizcomponent.support.operatorfirstactionsupport.taiounoticeinfowiz.search;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.misc.StringUtil;
import jp.co.ntt_f.ops.common.constants.KeihoSibtCdConstants;
import jp.co.ntt_f.ops.common.constants.KeihoSistCdConstants;
import jp.co.ntt_f.ops.common.constants.PaddingCharConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.common.OpeFstActSptComKeihouNaiyoListBO;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.taiounoticeinfowiz.TaiouNoticeInfoWizReqBO;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.taiounoticeinfowiz.TaiouNoticeInfoWizResBO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] アラーム初期表示変更DAOです。</p>
 * <p>[詳 細] DAO起動。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2008/01/16 v3_2-35 新規</p>
 * <p>Copyright(c) 2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2008/01/16 平山 剛士 初版
 */
public final class TaiouNoticeInfoWizNoticeInitChgDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TaiouNoticeInfoWizNoticeInitChgDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "アラーム初期表示変更DAO";

    /**
     * ヒント句です。
     */
    private static final String HINT_TMP =
        " LEADING(J)"
        + " INDEX(J E_SYALM_SET_JO_N1)"
        + " INDEX(M E_SYALM_P)"
        + " INDEX(K E_KEIHOUSBT_P)"
        + " INDEX(N E_KEIHOU_NAIYO_P)"
        + " INDEX(S1 E_SISNKAI_N1)"
        + " INDEX(S2 E_SISNKAI_N1)"
        + " USE_NL(M K N S1 S2)";

    /**
     * ヒント句2です。
     */
    private static final String HINT_TMP2 =
        " LEADING(J)"
        + " INDEX(J E_SYALM_SET_JO_N1)"
        + " INDEX(M E_SYALM_P)"
        + " INDEX(K E_KEIHOUSBT_P)"
        + " INDEX(N E_KEISOKUNAIYO_P)"
        + " INDEX(S1 E_SISNKAI_N1)"
        + " INDEX(S2 E_SISNKAI_N1)"
        + " USE_NL(M K N S1 S2)";

    /**
     * ヒント句の作成です。
     */
    private static final String HINT
    = DBUtil.createSelHint(HINT_TMP, "TaiouNoticeInfoWizSysalmInitChgDAO");

    /**
     * ヒント句2の作成です。
     */
    private static final String HINT2
    = DBUtil.createSelHint(HINT_TMP2, "TaiouNoticeInfoWizSysalmInitChgDAO");

    /**
     * 計測しきい値以外の条件を求めるSQL文です。
     */
    private static final String SELECT_SQL1 =
        "SELECT"
        + HINT
        + " M.A_ALM_NM AS ALM_NM ,"
        + " J.A_ALM_SET_REC_ID AS REC_ID ,"
        + " J.A_ALM_SET_JO_ID AS JOKEN_ID ,"
        + " J.A_ALM_SET_JO_NM AS JOKEN_NM ,"
        + " J.A_ALM_ID AS ALM_ID ,"
        + " J.A_JOKEN_KBN AS JOKEN_KBN ,"
        + " J.A_SISNKAI_BILL_CDW AS SISNKAI_BILL_CDW,"
        + " S1.A_SISNKAI_NM AS SISNKAI_NM_BILL,"
        + " J.A_SISNKAI_SOT_CDW AS A_SISNKAI_SOT_CDW ,"
        + " S2.A_SISNKAI_NM AS SISNKAI_NM_SOT ,"
        + " J.A_SOTIGN_CDW AS SOTIGN_CDW ,"
        + " J.A_SOTISBT_CDW AS SOTISBT_CDW ,"
        + " J.A_BILL_IDW AS BILL_IDW ,"
        + " J.A_SOTI_IDW AS SOTI_IDW ,"
        + " J.A_TAIOUBUNRUI_CDW AS TAIOUBUNRUI_CDW ,"
        + " J.A_KEIHOUSBT_CDW AS KEIHOUSBT_CDW ,"
        + " J.A_KEIHOU_CDW AS KEIHOU_CDW ,"
        + " J.A_KEIHO_SIBT_CDW AS KEIHO_SIBT_CDW ,"
        + " J.A_KEIHO_SIST_CDW AS KEIHO_SIST_CDW ,"
        + " K.A_KEIHOUSBT_NM AS KEIHOUSBT_NM ,"
        + " N.A_KEIHOU_NM AS KEIHOU_NM"
        + " FROM"
        + " E_SYALM_SET_JO J ,"
        + " E_SYALM M ,"
        + " E_KEIHOU_NAIYO N ,"
        + " E_KEIHOUSBT K ,"
        + " E_SISNKAI S1 ,"
        + " E_SISNKAI S2"
        + " WHERE"
        + " J.A_ALM_SET_JO_ID = ?"
        + " AND J.A_ALM_ID = M.A_ALM_ID"
        + " AND J.A_KEIHOUSBT_CDW = K.A_KEIHOUSBT_CD(+)"
        + " AND J.A_KEIHOU_CDW = N.A_KEIHOU_CD(+)"
        + " AND (J.A_KEIHO_SIBT_CDW < 2"
        + " OR J.A_KEIHO_SIBT_CDW > 2 )"
        + " AND J.A_SISNKAI_BILL_CDW = S1.A_SISNKAI_CD(+)"
        + " AND S1.A_GENYOU_FLG(+) = 1"
        + " AND J.A_SISNKAI_SOT_CDW = S2.A_SISNKAI_CD(+)"
        + " AND S2.A_GENYOU_FLG(+) = 1";

    /**
     * 計測しきい値の条件を求めるSQL文です。
     */
    private static final String SELECT_SQL2 =
        "SELECT"
        + HINT2
        + " M.A_ALM_NM AS ALM_NM ,"
        + " J.A_ALM_SET_REC_ID AS REC_ID ,"
        + " J.A_ALM_SET_JO_ID AS JOKEN_ID ,"
        + " J.A_ALM_SET_JO_NM AS JOKEN_NM ,"
        + " J.A_ALM_ID AS ALM_ID ,"
        + " J.A_JOKEN_KBN AS JOKEN_KBN ,"
        + " J.A_SISNKAI_BILL_CDW AS SISNKAI_BILL_CDW ,"
        + " S1.A_SISNKAI_NM AS SISNKAI_NM_BILL ,"
        + " J.A_SISNKAI_SOT_CDW AS A_SISNKAI_SOT_CDW ,"
        + " S2.A_SISNKAI_NM AS SISNKAI_NM_SOT ,"
        + " J.A_SOTIGN_CDW AS SOTIGN_CDW ,"
        + " J.A_SOTISBT_CDW AS SOTISBT_CDW ,"
        + " J.A_BILL_IDW AS BILL_IDW ,"
        + " J.A_SOTI_IDW AS SOTI_IDW ,"
        + " J.A_TAIOUBUNRUI_CDW AS TAIOUBUNRUI_CDW ,"
        + " J.A_KEIHOUSBT_CDW AS KEIHOUSBT_CDW ,"
        + " J.A_KEIHOU_CDW AS KEIHOU_CDW ,"
        + " J.A_KEIHO_SIBT_CDW AS KEIHO_SIBT_CDW ,"
        + " J.A_KEIHO_SIST_CDW AS KEIHO_SIST_CDW ,"
        + " K.A_KEIHOUSBT_NM AS KEIHOUSBT_NM ,"
        + " N.A_KEISOKU_NM AS KEIHOU_NM"
        + " FROM"
        + " E_SYALM_SET_JO J ,"
        + " E_SYALM M ,"
        + " E_KEISOKUNAIYO N ,"
        + " E_KEIHOUSBT K ,"
        + " E_SISNKAI S1 ,"
        + " E_SISNKAI S2"
        + " WHERE"
        + " J.A_ALM_SET_JO_ID = ?"
        + " AND J.A_ALM_ID = M.A_ALM_ID"
        + " AND J.A_KEIHOUSBT_CDW = K.A_KEIHOUSBT_CD(+)"
        + " AND J.A_KEIHOU_CDW = N.A_KEISOKU_CD(+)"
        + " AND J.A_KEIHO_SIBT_CDW = 2"
        + " AND J.A_SISNKAI_BILL_CDW = S1.A_SISNKAI_CD(+)"
        + " AND S1.A_GENYOU_FLG(+) = 1"
        + " AND J.A_SISNKAI_SOT_CDW = S2.A_SISNKAI_CD(+)"
        + " AND S2.A_GENYOU_FLG(+) = 1";

    /**
     * 計測しきい値の条件1+2を求めるSQL文です。
     */
     private static final String SELECT_SQL =
                    SELECT_SQL1
                    + " UNION ALL "
                    + SELECT_SQL2
                    + " ORDER BY REC_ID";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public TaiouNoticeInfoWizNoticeInitChgDAO(String userId) {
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

        // アラーム設定条件・アラーム作成ウィザード要求BOを使用
        TaiouNoticeInfoWizReqBO paramBO = (TaiouNoticeInfoWizReqBO) bo;

        // アラーム設定条件・電文中のアラーム設定条件ID
         ps.setLong(1, paramBO.getKeyData().getJokenId());
         ps.setLong(2, paramBO.getKeyData().getJokenId());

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

        // 返却電文用リスト
        List list = new ArrayList();

        if (rs != null) {
            ResultSetWrap rsWrap = new ResultSetWrap(rs);

            // 対応分類・アラーム作成ウィザード結果BO
            TaiouNoticeInfoWizResBO row = new TaiouNoticeInfoWizResBO();
            // 警報リスト
            List keihouList = new ArrayList();
            OpeFstActSptComKeihouNaiyoListBO keihouListBO = null;
            // 初回フラグ
            boolean firstFlg = true;

            while (rsWrap.next()) {

                String keihouNm = null;
                StringBuffer sbKeihou = new StringBuffer();

                // 前回のアラーム設定条件IDと異なる場合、または初回の場合
                if (row.getResEnData().getJokenId() != rsWrap.getLong("JOKEN_ID") || firstFlg) {
                    // 初回でない場合、リストにSQL取得結果を追加する
                    if (!firstFlg) {
                        // リストにSQL取得結果を結合する
                        list.add(row);
                        // 警報リストを初期化する
                        keihouList = new ArrayList();
                        // 対応分類・アラーム作成ウィザード結果BOを初期化する
                        row = new TaiouNoticeInfoWizResBO();
                    // 初回の場合、フラグOFFする
                    } else {
                        firstFlg = false;
                    }
                    keihouListBO = new OpeFstActSptComKeihouNaiyoListBO();
                    // 対応分類名称／アラーム名称
                    row.setTaioubunruiAlmNm(rsWrap.getString("ALM_NM"));
                    // アラーム設定条件・アラーム設定条件管理ID
                    row.getResEnData().setRecId(rsWrap.getLong("REC_ID"));
                    // アラーム設定条件・アラーム設定条件ID
                    row.getResEnData().setJokenId(rsWrap.getLong("JOKEN_ID"));
                    // アラーム設定条件・アラーム設定条件名称
                    row.getResEnData().setJokenNm(rsWrap.getString("JOKEN_NM"));
                    // アラーム設定条件・アラームＩＤ
                    row.getResEnData().setTaioubunruiCdAlmId(rsWrap.getLong("ALM_ID"));
                    // アラーム設定条件・条件区分
                    row.getResEnData().setJokenKbn(rsWrap.getInt("JOKEN_KBN"));
                    // アラーム設定条件・ビル資産管理会社CD（ウィザード条件設定）
                    row.getResEnData().setSisnkaiBillCdw(rsWrap.getInt("SISNKAI_BILL_CDW"));
                    // 資産管理会社・ビル資産管理会社名称
                    row.setSisnkaiBillNm(rsWrap.getString("SISNKAI_NM_BILL"));
                    // アラーム設定条件・装置資産管理会社CD（ウィザード条件設定）
                    row.getResEnData().setSisnkaiSotCdw(rsWrap.getInt("A_SISNKAI_SOT_CDW"));
                    // 資産管理会社・装置資産管理会社名称
                    row.setSisnkaiSotNm(rsWrap.getString("SISNKAI_NM_BILL"));
                    // アラーム設定条件・装置群CD（ウィザード条件設定）
                    row.getResEnData().setSotignCdw(rsWrap.getInt("SOTIGN_CDW"));
                    // アラーム設定条件・装置種別群CD（ウィザード条件設定）
                    row.getResEnData().setSotisbtCdw(rsWrap.getInt("SOTISBT_CDW"));
                    // アラーム設定条件・ビルID（ウィザード条件設定）
                    row.getResEnData().setBillIdw(rsWrap.getString("BILL_IDW"));
                    // アラーム設定条件・監視装置ID（ウィザード条件設定）
                    row.getResEnData().setSotiIdw(rsWrap.getString("SOTI_IDW"));
                    //アラーム設定条件・対応分類ＣＤ（ウィザード条件設定）
                    row.getResEnData().setTaioubunruiCdw(rsWrap.getInt("TAIOUBUNRUI_CDW"));
                    // 警報種別CD
                    keihouListBO.setKeihousbtCd(rsWrap.getInt("KEIHOUSBT_CDW"));
                    // 警報内容CD
                    keihouListBO.setKeihouCd(rsWrap.getInt("KEIHOU_CDW"));
                    // 警報識別CD
                    keihouListBO.setKeihouSibtCd(rsWrap.getInt("KEIHO_SIBT_CDW"));
                    // 警報識別詳細CD
                    keihouListBO.setKeihouSistCd(rsWrap.getInt("KEIHO_SIST_CDW"));
                    // 警報種別名称
                    keihouNm = StringUtil.toEmptyString(rsWrap.getString("KEIHOU_NM"));

                    // 警報リストバッファに警報種別名称を追加（5文字固定）
                    if (rsWrap.getString("KEIHOUSBT_NM") == null) {
                        sbKeihou.append("　　　　　");
                    } else if (rsWrap.getString("KEIHOUSBT_NM").length() < 5) {
                        sbKeihou.append(rsWrap.getString("KEIHOUSBT_NM"));
                        for ( ; sbKeihou.length() < 5;) {
                            sbKeihou.append(PaddingCharConstants.DOUBLE_PADDING_CHAR);
                        }
                    } else {
                        sbKeihou.append(rsWrap.getString("KEIHOUSBT_NM"));
                    }
                    // 警報リストバッファに警報内容名称を追加
                    sbKeihou.append(keihouNm);

                    // 警報内容名称の編集
                    // 警報識別CDが4（マクロ）の場合、警報内容名称に"　（マクロ）"を設定
                    if (rsWrap.getInt("KEIHO_SIBT_CDW") == KeihoSibtCdConstants.MACRO) {
                        sbKeihou.append("（マクロ）");
                    } else {
                        // 警報識別詳細CDが1（監視上限）の場合、警報内容名称に"　（上限）"を設定
                        if (rsWrap.getInt("KEIHO_SIST_CDW") == KeihoSistCdConstants.MONITOR_MAX) {
                            sbKeihou.append("　上限");
                        // 警報識別詳細CDが2（監視下限）の場合、警報内容名称に"　（下限）"を設定
                        } else if (rsWrap.getInt("KEIHO_SIST_CDW") == KeihoSistCdConstants.MONITOR_MIN) {
                            sbKeihou.append("　下限");
                        // 警報識別詳細CDが5（時間しきい値1）の場合、警報内容名称に"　（長時間１）"を設定
                        } else if (rsWrap.getInt("KEIHO_SIST_CDW") == KeihoSistCdConstants.TIME_THRHID1) {
                            sbKeihou.append("　長時間１");
                        // 警報識別詳細CDが6（時間しきい値2）の場合、警報内容名称に"　（長時間２）"を設定
                        } else if (rsWrap.getInt("KEIHO_SIST_CDW") == KeihoSistCdConstants.TIME_THRHID2) {
                            sbKeihou.append("　長時間２");
                        }
                    }
                    // 警報名称（警報種別名称 + 警報内容名称）
                    keihouListBO.setKeihouNm(sbKeihou.toString());
                    // 警報内容リストをrowに設定
                    keihouList.add(keihouListBO);
                    row.setSetupKeihouList(keihouList);
                // 同じIDの場合
                } else {
                    keihouListBO = new OpeFstActSptComKeihouNaiyoListBO();
                    // 設定警報内容リストのBOに追加
                    // 報種別CD
                    keihouListBO.setKeihousbtCd(rsWrap.getInt("KEIHOUSBT_CDW"));
                    // 警報内容CD
                    keihouListBO.setKeihouCd(rsWrap.getInt("KEIHOU_CDW"));
                    // 警報識別CD
                    keihouListBO.setKeihouSibtCd(rsWrap.getInt("KEIHO_SIBT_CDW"));
                    // 警報識別詳細CD
                    keihouListBO.setKeihouSistCd(rsWrap.getInt("KEIHO_SIST_CDW"));
                    // 警報種別名称
                    keihouNm = StringUtil.toEmptyString(rsWrap.getString("KEIHOU_NM"));

                    // 警報リストバッファに警報種別名称を追加（5文字固定）
                    if (rsWrap.getString("KEIHOUSBT_NM") == null) {
                        sbKeihou.append("　　　　　");
                    } else if (rsWrap.getString("KEIHOUSBT_NM").length() < 5) {
                        sbKeihou.append(rsWrap.getString("KEIHOUSBT_NM"));
                        for ( ; sbKeihou.length() < 5;) {
                            sbKeihou.append(PaddingCharConstants.DOUBLE_PADDING_CHAR);
                        }
                    } else {
                        sbKeihou.append(rsWrap.getString("KEIHOUSBT_NM"));
                    }
                    // 警報リストバッファに警報内容名称を追加
                    sbKeihou.append(keihouNm);

                    // 警報内容名称の編集
                    // 警報識別CDが4（マクロ）の場合、警報内容名称に"　（マクロ）"を設定
                    if (rsWrap.getInt("KEIHO_SIBT_CDW") == KeihoSibtCdConstants.MACRO) {
                        sbKeihou.append("（マクロ）");
                    } else {
                        // 警報識別詳細CDが1（監視上限）の場合、警報内容名称に"　（上限）"を設定
                        if (rsWrap.getInt("KEIHO_SIST_CDW") == KeihoSistCdConstants.MONITOR_MAX) {
                            sbKeihou.append("　上限");
                        // 警報識別詳細CDが2（監視下限）の場合、警報内容名称に"　（下限）"を設定
                        } else if (rsWrap.getInt("KEIHO_SIST_CDW") == KeihoSistCdConstants.MONITOR_MIN) {
                            sbKeihou.append("　下限");
                        // 警報識別詳細CDが5（時間しきい値1）の場合、警報内容名称に"　（長時間１）"を設定
                        } else if (rsWrap.getInt("KEIHO_SIST_CDW") == KeihoSistCdConstants.TIME_THRHID1) {
                            sbKeihou.append("　長時間１");
                        // 警報識別詳細CDが6（時間しきい値2）の場合、警報内容名称に"　（長時間２）"を設定
                        } else if (rsWrap.getInt("KEIHO_SIST_CDW") == KeihoSistCdConstants.TIME_THRHID2) {
                            sbKeihou.append("　長時間２");
                        }
                    }
                    // 警報名称（警報種別名称 + 警報内容名称）
                    keihouListBO.setKeihouNm(sbKeihou.toString());
                    // 警報内容リストをrowに設定
                    keihouList.add(keihouListBO);
                    row.setSetupKeihouList(keihouList);
                }
            }
            // LOOP最後のデータをlistに入れる。
            if (!firstFlg) {
                list.add(row);
            }
        }
        return list;
    }
}

/*
 * $Log: TaiouNoticeInfoWizNoticeInitChgDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
