package jp.co.ntt_f.ops.operation.bizcomponent.support.operatorfirstactionsupport.taiounoticeinfowiz.search;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.TaioBunruiNoticeInfoCondFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.taiounoticeinfowiz.TaiouNoticeInfoWizReqBO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 警報現用チェックDAOです。</p>
 * <p>[詳 細] DAO起動。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2008/01/16 v3_2-35 新規</p>
 * <p>[履 歴] 2008/03/27 CW32-0395SI 修正</p>
 * <p>[履 歴] 2008/04/15 CW32-0476SI 修正</p>
 * <p>Copyright(c) 2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2008/01/16 平山 剛士 初版
 * @author 2008/03/27 平山 剛士 CW32-0395SI修正
 * @author 2008/04/15 平山 剛士 CW32-0476SI修正
 */
public final class TaiouNoticeInfoWizGenyouChkKeihoBillDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TaiouNoticeInfoWizGenyouChkKeihoBillDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "警報現用チェックDAO";
    /**
     * ヒント句（監視装置ID用）です。
     */
    private static final String HINT_TMP_SOTI_ID =
        "LEADING(ES)"
        + " INDEX(ES E_SOTI_N2)"
        + " INDEX(EK E_SISNKAI_N2)"
        + " USE_NL(EK)";
    /**
     * ヒント句（地気／時間しきい値1／時間しきい値2用）です。
     */
    private static final String HINT_TMP_CHIKI =
        "LEADING(ESW)"
        + " INDEX(EC E_CHIKI_N2)"
        + " USE_NL(EC)";
    /**
     * ヒント句（監視上限／下限用）です。
     */
    private static final String HINT_TMP_KEISOKU =
        "LEADING(ESW)"
        + " INDEX(EC E_KEISOKU_N3)"
        + " USE_NL(EC)";
    /**
     * ヒント句（マクロ警報用）です。
     */
    private static final String HINT_TMP_KEIHO =
    // CW32-0395 SI修正開始
    //  " INDEX(EC E_MACRO_KEIHO_P) ";
        " LEADING(ESW)"
        + " INDEX(EC E_MACRO_KEIHO_N1"
        + " USE_NL(EC)";
    // CW32-0395 SI修正終了

    /**
     * ヒント句（監視装置ID用）の作成です。
     */
    private static final String HINT_SOTI_ID
    = DBUtil.createSelHint(HINT_TMP_SOTI_ID, "TaiouNoticeInfoWizGenyouChkKeihoBillDAO");
    /**
     * ヒント句（地気／時間しきい値1／時間しきい値2用）の作成です。
     */
    private static final String HINT_CHIKI
    = DBUtil.createSelHint(HINT_TMP_CHIKI, "TaiouNoticeInfoWizGenyouChkKeihoBillDAO");
    /**
     * ヒント句（監視上限／下限用）の作成です。
     */
    private static final String HINT_KEISOKU
    = DBUtil.createSelHint(HINT_TMP_KEISOKU, "TaiouNoticeInfoWizGenyouChkKeihoBillDAO");
    /**
     * ヒント句（マクロ警報用）の作成です。
     */
    private static final String HINT_KEIHO
    = DBUtil.createSelHint(HINT_TMP_KEIHO, "TaiouNoticeInfoWizGenyouChkKeihoBillDAO");

    /**
     * 監視装置IDを求めるSQL文です（共通部品）
     * 以下の条件時に使用
     * ・地気変化通知
     * ・時間しきい値1／2
     * ・監視上限／下限
     */
    private static final String SELECT_SQL_COM =
                    "SELECT"
                    + HINT_SOTI_ID
                    + " ES.A_SOTI_ID"
                    + " FROM"
                    + " E_SOTI ES ,"
                    + " E_SISNKAI EK"
                    + " WHERE"
                    + " ES.A_GENYOU_FLG = 1"
                    + " AND ES.A_SISNKAI_CD = EK.A_SISNKAI_CD"
                    + " AND EK.A_GENYOU_FLG = 1"
                    + " AND EK.A_GYK_FLG = 0"
                    + " AND ES.A_BILL_ID = ?";
    /**
     * 警報識別CDが地気変化通知の場合のSQL文です。
     */
    private static final String SELECT_SQL_CHIKI =
                    "SELECT "
                    + HINT_CHIKI
                    + " EC.A_SOTI_ID"
                    + " FROM"
                    + " E_CHIKI EC, ("
                    + SELECT_SQL_COM
                    + " ) ESW"
                    + " WHERE"
                    + " EC.A_SOTI_ID = ESW.A_SOTI_ID";
    /**
     * 警報識別CDが時間しきい値1の場合のSQL文です。
     */
    private static final String SELECT_SQL_TM1 =
                    "SELECT "
                    + HINT_CHIKI
                    + " EC.A_SOTI_ID"
                    + " FROM"
                    + " E_CHIKI EC,("
                    + SELECT_SQL_COM
                    + " ) ESW"
                    + " WHERE"
                    + " EC.A_SOTI_ID = ESW.A_SOTI_ID"
                    + " AND EC.A_TM1_FLG = 1";
    /**
     * 警報識別CDが時間しきい値2の場合のSQL文です。
     */
    private static final String SELECT_SQL_TM2 =
                    "SELECT "
                    + HINT_CHIKI
                    + " EC.A_SOTI_ID"
                    + " FROM "
                    + " E_CHIKI EC, ("
                    + SELECT_SQL_COM
                    + " ) ESW"
                    + " WHERE"
                    + " EC.A_SOTI_ID = ESW.A_SOTI_ID"
                    + " AND EC.A_TM2_FLG = 1";
    /**
     * 警報識別詳細CDが監視上限のSQL文です。
     */
    private static final String SELECT_SQL_KN_UP =
                    "SELECT "
                    + HINT_KEISOKU
                    + " EC.A_SOTI_ID"
                    + " FROM "
                    + " E_KEISOKU EC, ("
                    + SELECT_SQL_COM
                    + " ) ESW"
                    + " WHERE"
                    + " EC.A_SOTI_ID = ESW.A_SOTI_ID"
                    + " AND EC.A_KN_UP_FLG = 1";
    /**
     * 警報識別詳細CDが監視下限のSQL文です。
     */
    private static final String SELECT_SQL_KN_DN =
                    "SELECT "
                    + HINT_KEISOKU
                    + " EC.A_SOTI_ID"
                    + " FROM "
                    + " E_KEISOKU EC, ("
                    + SELECT_SQL_COM
                    + " ) ESW"
                    + " WHERE"
                    + " EC.A_SOTI_ID = ESW.A_SOTI_ID"
                    + " AND EC.A_KN_DN_FLG = 1";
    /**
     * 警報識別CDがマクロ警報のSQL文です。
     */
    private static final String SELECT_SQL_KEIHO =
                    // CW32-0395 SI修正開始
                    // "SELECT "
                    // + HINT_KEIHO
                    // + " EC.A_MACRO_KEIHO_ID"
                    // + " FROM"
                    // + " E_MACRO_KEIHO EC"
                    // + " WHERE";
                    "SELECT "
                    + HINT_KEIHO
                    + " EC.A_MACRO_KEIHO_ID"
                    + " FROM"
                    + " E_MACRO_KEIHO EC, ("
                    + SELECT_SQL_COM
                    + " ) ESW"
                    + " WHERE"
                    + " EC.A_SOTI_ID = ESW.A_SOTI_ID";
                    // CW32-0395 SI修正終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public TaiouNoticeInfoWizGenyouChkKeihoBillDAO(String userId) {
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
        StringBuffer sb = null;

        // 呼出し元からの処理振分け
        // 地気変化通知
        if (paramBO.getKeihoCd() == 1) {
            sb = new StringBuffer(SELECT_SQL_CHIKI);
            // 警報内容CDが999999（デフォルト値）以外の場合
            if (paramBO.getKeyData().getKeihouCdw()
                    != TaioBunruiNoticeInfoCondFlgConstants.WIZ_KEIHOU_CDW) {
                sb.append(" AND EC.A_KEIHOU_CD = ?");
            }
            // 警報種別CDが9999（デフォルト値）以外の場合
            if (paramBO.getKeyData().getKeihousbtCdw()
                    != TaioBunruiNoticeInfoCondFlgConstants.WIZ_KEIHOUSBT_CDW) {
                sb.append(" AND EC.A_KEIHOUSBT_CD = ?");
            // CW32-0476 SI修正開始
            // 警報種別CDが9999（デフォルト値）の場合
            } else {
                sb.append(" AND EC.A_KEIHOUSBT_CD <= 6");
            // CW32-0476 SI修正終了
            }
        //時間しきい値1
        } else if (paramBO.getKeihoCd() == 2) {
            sb = new StringBuffer(SELECT_SQL_TM1);
            // 警報内容CDが999999（デフォルト値）以外の場合
            if (paramBO.getKeyData().getKeihouCdw()
                    != TaioBunruiNoticeInfoCondFlgConstants.WIZ_KEIHOU_CDW) {
                sb.append(" AND EC.A_KEIHOU_CD = ?");
            }
            // 警報種別CDが9999（デフォルト値）以外の場合
            if (paramBO.getKeyData().getKeihousbtCdw()
                    != TaioBunruiNoticeInfoCondFlgConstants.WIZ_KEIHOUSBT_CDW) {
                sb.append(" AND EC.A_TM1_KHSBT_CD = ?");
            // CW32-0476 SI修正開始
            // 警報種別CDが9999（デフォルト値）の場合
            } else {
                sb.append(" AND EC.A_TM1_KHSBT_CD <= 6");
            // CW32-0476 SI修正終了
            }
        // 時間しきい値2
        } else if (paramBO.getKeihoCd() == 3) {
            sb = new StringBuffer(SELECT_SQL_TM2);
            // 警報内容CDが999999（デフォルト値）以外の場合
            if (paramBO.getKeyData().getKeihouCdw()
                    != TaioBunruiNoticeInfoCondFlgConstants.WIZ_KEIHOU_CDW) {
                sb.append(" AND EC.A_KEIHOU_CD = ?");
            }
            // 警報種別CDが9999（デフォルト値）以外の場合
            if (paramBO.getKeyData().getKeihousbtCdw()
                    != TaioBunruiNoticeInfoCondFlgConstants.WIZ_KEIHOUSBT_CDW) {
                sb.append(" AND EC.A_TM2_KHSBT_CD = ?");
            // CW32-0476 SI修正開始
            // 警報種別CDが9999（デフォルト値）の場合
            } else {
                sb.append(" AND EC.A_TM2_KHSBT_CD <= 6");
            // CW32-0476 SI修正終了
            }
        // 監視上限
        } else if (paramBO.getKeihoCd() == 4) {
            sb = new StringBuffer(SELECT_SQL_KN_UP);
            // 警報内容CDが999999（デフォルト値）以外の場合
            if (paramBO.getKeyData().getKeihouCdw()
                    != TaioBunruiNoticeInfoCondFlgConstants.WIZ_KEIHOU_CDW) {
                sb.append(" AND EC.A_KEISOKU_CD = ?");
            }
            // 警報種別CDが9999（デフォルト値）以外の場合
            if (paramBO.getKeyData().getKeihousbtCdw()
                    != TaioBunruiNoticeInfoCondFlgConstants.WIZ_KEIHOUSBT_CDW) {
                sb.append(" AND EC.A_KN_UP_KHSBT_CD = ?");
            // CW32-0476 SI修正開始
            // 警報種別CDが9999（デフォルト値）の場合
            } else {
                sb.append(" AND EC.A_KN_UP_KHSBT_CD <= 6");
            // CW32-0476 SI修正終了
            }
        // 監視下限
        } else if (paramBO.getKeihoCd() == 5) {
            sb = new StringBuffer(SELECT_SQL_KN_DN);
            // 警報内容CDが999999（デフォルト値）以外の場合
            if (paramBO.getKeyData().getKeihouCdw()
                    != TaioBunruiNoticeInfoCondFlgConstants.WIZ_KEIHOU_CDW) {
                sb.append(" AND EC.A_KEISOKU_CD = ?");
            }
            // 警報種別CDが9999（デフォルト値）以外の場合
            if (paramBO.getKeyData().getKeihousbtCdw()
                    != TaioBunruiNoticeInfoCondFlgConstants.WIZ_KEIHOUSBT_CDW) {
                sb.append(" AND EC.A_KN_DN_KHSBT_CD = ?");
            // CW32-0476 SI修正開始
            // 警報種別CDが9999（デフォルト値）の場合
            } else {
                sb.append(" AND EC.A_KN_DN_KHSBT_CD <= 6");
            // CW32-0476 SI修正終了
            }
        // マクロ警報
        } else if (paramBO.getKeihoCd() == 6) {
            sb = new StringBuffer(SELECT_SQL_KEIHO);
            // CW32-0395 SI修正開始
            // 条件区分が1（ビル別）の場合
            // if (paramBO.getKeyData().getJokenKbn() == TaioBunruiNoticeInfoCondFlgConstants.JOKEN_KBN_BILL) {
            //      sb.append(" EC.A_BILL_ID = ?");
            // 条件区分が2（装置別）の場合
            // } else {
            //     sb.append(" EC.A_SOTI_ID = ?");
            // }
            // CW32-0395 SI修正終了
            // 警報内容CDが999999（デフォルト値）以外の場合
            if (paramBO.getKeyData().getKeihouCdw()
                    != TaioBunruiNoticeInfoCondFlgConstants.WIZ_KEIHOU_CDW) {
                sb.append(" AND EC.A_KEIHOU_CD = ?");
            }
            // 警報種別CDが9999（デフォルト値）以外の場合
            if (paramBO.getKeyData().getKeihousbtCdw()
                    != TaioBunruiNoticeInfoCondFlgConstants.WIZ_KEIHOUSBT_CDW) {
                sb.append(" AND EC.A_KEIHOUSBT_CD = ?");
            // CW32-0476 SI修正開始
            // 警報種別CDが9999（デフォルト値）の場合
            } else {
                sb.append(" AND EC.A_KEIHOUSBT_CD <= 6");
            // CW32-0476 SI修正終了
            }
        }

        return sb.toString();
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
        // CW32-0395 SI修正開始
//        // 呼出し元からの処理振分け
//        // マクロ警報以外の場合
//        if (paramBO.getKeihoCd() != 6) {
//            // 電文中のビルID
//            ps.setString(1, paramBO.getKeyData().getBillIdw());
//            // 警報内容CDが999999（デフォルト値）以外の場合
//            if (paramBO.getKeyData().getKeihouCdw()
//                    != TaioBunruiNoticeInfoCondFlgConstants.WIZ_KEIHOU_CDW) {
//                // 電文中の警報内容CD
//                ps.setInt(2, paramBO.getKeyData().getKeihouCdw());
//                // 警報種別CDが9999（デフォルト値）以外の場合
//                if (paramBO.getKeyData().getKeihousbtCdw()
//                        != TaioBunruiNoticeInfoCondFlgConstants.WIZ_KEIHOUSBT_CDW) {
//                    // 電文中の警報種別CD
//                    ps.setInt(3, paramBO.getKeyData().getKeihousbtCdw());
//                }
//            } else {
//                // 警報種別CDが9999（デフォルト値）以外の場合
//                if (paramBO.getKeyData().getKeihousbtCdw()
//                        != TaioBunruiNoticeInfoCondFlgConstants.WIZ_KEIHOUSBT_CDW) {
//                    // 電文中の警報種別CD
//                    ps.setInt(2, paramBO.getKeyData().getKeihousbtCdw());
//                }
//            }
//        // マクロ警報の場合
//        } else {
//            // 条件区分が1（ビル別）の場合
//            if (paramBO.getKeyData().getJokenKbn() == TaioBunruiNoticeInfoCondFlgConstants.JOKEN_KBN_BILL) {
//                // 電文中のビルID
//                ps.setString(1, paramBO.getKeyData().getBillIdw());
//            // 条件区分が2（装置別）の場合
//            } else {
//                // 電文中の監視装置ID
//                ps.setString(1, paramBO.getKeyData().getSotiIdw());
//            }
//            // 警報内容CDが999999（デフォルト値）以外の場合
//            if (paramBO.getKeyData().getKeihouCdw()
//                    != TaioBunruiNoticeInfoCondFlgConstants.WIZ_KEIHOU_CDW) {
//                // 電文中の警報内容CD
//                ps.setInt(2, paramBO.getKeyData().getKeihouCdw());
//                // 警報種別CDが9999（デフォルト値）以外の場合
//                if (paramBO.getKeyData().getKeihousbtCdw()
//                        != TaioBunruiNoticeInfoCondFlgConstants.WIZ_KEIHOUSBT_CDW) {
//                    // 電文中の警報種別CD
//                    ps.setInt(3, paramBO.getKeyData().getKeihousbtCdw());
//                }
//            } else {
//                // 警報種別CDが9999（デフォルト値）以外の場合
//                if (paramBO.getKeyData().getKeihousbtCdw()
//                        != TaioBunruiNoticeInfoCondFlgConstants.WIZ_KEIHOUSBT_CDW) {
//                    // 電文中の警報種別CD
//                    ps.setInt(2, paramBO.getKeyData().getKeihousbtCdw());
//                }
//            }
//        }

      // 電文中のビルID
      ps.setString(1, paramBO.getKeyData().getBillIdw());
      // 警報内容CDが999999（デフォルト値）以外の場合
      if (paramBO.getKeyData().getKeihouCdw()
              != TaioBunruiNoticeInfoCondFlgConstants.WIZ_KEIHOU_CDW) {
          // 電文中の警報内容CD
          ps.setInt(2, paramBO.getKeyData().getKeihouCdw());
          // 警報種別CDが9999（デフォルト値）以外の場合
          if (paramBO.getKeyData().getKeihousbtCdw()
                  != TaioBunruiNoticeInfoCondFlgConstants.WIZ_KEIHOUSBT_CDW) {
              // 電文中の警報種別CD
              ps.setInt(3, paramBO.getKeyData().getKeihousbtCdw());
          }
      } else {
          // 警報種別CDが9999（デフォルト値）以外の場合
          if (paramBO.getKeyData().getKeihousbtCdw()
                  != TaioBunruiNoticeInfoCondFlgConstants.WIZ_KEIHOUSBT_CDW) {
              // 電文中の警報種別CD
              ps.setInt(2, paramBO.getKeyData().getKeihousbtCdw());
          }
      }
      // CW32-0395 SI修正終了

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
                // CW32-0395 SI修正開始
//              // 対応分類・アラーム作成ウィザード結果BO
//              TaiouNoticeInfoWizResBO row = new TaiouNoticeInfoWizResBO();
//              // 監視装置ID
//              row.getResEnData().setSotiIdw(rsWrap.getString("A_SOTI_ID"));
//              // リストにSQL取得結果を結合する
//              list.add(row);
                list.add("true");
                // CW32-0395 SI修正終了
            }
        }
        return list;
    }
}

/*
 * $Log: TaiouNoticeInfoWizGenyouChkKeihoBillDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
