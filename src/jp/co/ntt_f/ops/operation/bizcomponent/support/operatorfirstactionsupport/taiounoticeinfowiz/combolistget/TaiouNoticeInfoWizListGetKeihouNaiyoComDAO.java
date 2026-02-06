package jp.co.ntt_f.ops.operation.bizcomponent.support.operatorfirstactionsupport.taiounoticeinfowiz.combolistget;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.misc.StringUtil;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.PaddingCharConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.common.OpeFstActSptComKeihouNaiyoListBO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 警報内容（共通）一覧リスト取得DAOです。</p>
 * <p>[詳 細] DAO起動。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2008/01/19 v3_2-35 新規</p>
 * <p>Copyright(c) 2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2008/01/19 平山 剛士 初版
 * @author 2008/03/19 平山 剛士 CW32-0377SI修正
 */

public final class TaiouNoticeInfoWizListGetKeihouNaiyoComDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TaiouNoticeInfoWizListGetKeihouNaiyoComDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "警報内容（共通）一覧リスト取得DAO";

    /**
     * ヒント句1です。
     */
    private static final String HINT_TMP1 =
        "INDEX(KN E_KEIHOU_NAIYO_P) ";
    /**
     * ヒント句2です。
     */
    private static final String HINT_TMP2 =
        "INDEX(KS E_KEISOKUNAIYO_P) ";
    /**
     * ヒント句1の作成です。
     */
    private static final String HINT1
    = DBUtil.createSelHint(HINT_TMP1, "TaiouNoticeInfoWizListGetKeihouNaiyoComDAO");
    /**
     * ヒント句2の作成です。
     */
    private static final String HINT2
    = DBUtil.createSelHint(HINT_TMP2, "TaiouNoticeInfoWizListGetKeihouNaiyoComDAO");

    /**
     * 警報内容の取得用のSQL文です。
     */
    private static final String SELECT_SQL1 =
                    "SELECT "
                    + HINT1
                    + " KN.A_KEIHOU_CD AS KEIHOU_CD,"
                    + " KN.A_KEIHOU_NM AS KEIHOU_NM,"
                    + " TO_NUMBER(1) AS KEIHOU_KBN"
                    + " FROM E_KEIHOU_NAIYO KN";

    /**
     * 計測内容の取得用のSQL文です。
     */
    private static final String SELECT_SQL2 =
                    "SELECT "
                    + HINT2
                    + " KS.A_KEISOKU_CD AS KEIHOU_CD,"
                    + " KS.A_KEISOKU_NM AS KEIHOU_NM,"
                    + " TO_NUMBER(2) AS KEIHOU_KBN"
                    + " FROM E_KEISOKUNAIYO KS";

    /**
     * 警報内容と計測内容のUNION
     */
    private static final String SELECT_SQL =
                    SELECT_SQL1
                    + " UNION ALL "
                    + SELECT_SQL2
                    + " ORDER BY"
                    + " KEIHOU_CD,"
                    + " KEIHOU_KBN";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public TaiouNoticeInfoWizListGetKeihouNaiyoComDAO(String userId) {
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

        // 返却用リストを定義
        List list = new ArrayList();

        if (rs != null) {
            ResultSetWrap rsWrap = new ResultSetWrap(rs);
            while (rsWrap.next()) {
                // 警報内容コンボリストBO
                OpeFstActSptComKeihouNaiyoListBO row = null;

                int keihouCd = NullValueConstants.INT_NULL;
                int keihouKbn = NullValueConstants.INT_NULL;
                String keihouNm = null;

                // 警報内容CD
                keihouCd = rsWrap.getInt("KEIHOU_CD");
                // 警報内容名称
                keihouNm = StringUtil.toEmptyString(rsWrap.getString("KEIHOU_NM"));
                // 警報の区分
                keihouKbn = rsWrap.getInt("KEIHOU_KBN");

                // 警報内容名称の編集
                // 半角スペースを削除
                String keihouNmSerch = keihouNm;
                keihouNmSerch  = keihouNmSerch.replaceAll(PaddingCharConstants.PADDING_CHAR, "");
                // 全角スペースを削除
                keihouNmSerch  = keihouNmSerch.replaceAll(PaddingCharConstants.DOUBLE_PADDING_CHAR, "");
                //アルファベット小文字を大文字に、英数字半角を全角に変換
                keihouNmSerch  = StringUtil.toFullWidthChar(keihouNmSerch);

                // 警報の区分が1（警報内容）の場合、4レコード登録する
                if (keihouKbn == 1) {
                    row = new OpeFstActSptComKeihouNaiyoListBO();
                    row.setKeihousbtCd(0);                               // 1.警報種別CD
                    row.setKeihouCd(keihouCd);                           // 1.警報内容CD
                    row.setKeihouNm(keihouNm);                           // 1.警報内容名称
                    row.setKeihouSibtCd(1);                              // 1.警報識別CD
                    // CW32-0377 SI修正開始
                    // row.setKeihouSistCd(0);                           // 1.警報識別詳細CD
                    row.setKeihouSistCd(999);                            // 1.警報識別詳細CD
                    // CW32-0377 SI修正終了
                    row.setKeihouNmSearch(keihouNmSerch);                // 1.警報内容名称（検索用）
                    list.add(row);                                       // リストに結合

                    row = new OpeFstActSptComKeihouNaiyoListBO();
                    row.setKeihousbtCd(0);                               // 2.警報種別CD
                    row.setKeihouCd(keihouCd);                           // 2.警報内容CD
                    row.setKeihouNm(keihouNm + "（マクロ）");            // 2.警報内容名称
                    row.setKeihouSibtCd(4);                              // 2.警報識別CD
                    // CW32-0377 SI修正開始
                    // row.setKeihouSistCd(0);                           // 2.警報識別詳細CD
                    row.setKeihouSistCd(999);                            // 2.警報識別詳細CD
                    // CW32-0377 SI修正終了
                    row.setKeihouNmSearch(keihouNmSerch + "（マクロ）"); // 2.警報内容名称（検索用）
                    list.add(row);                                       // リストに結合

                    row = new OpeFstActSptComKeihouNaiyoListBO();
                    row.setKeihousbtCd(0);                               // 3.警報種別CD
                    row.setKeihouCd(keihouCd);                           // 3.警報内容CD
                    row.setKeihouNm(keihouNm + "　長時間１");            // 3.警報内容名称
                    row.setKeihouSibtCd(3);                              // 3.警報識別CD
                    row.setKeihouSistCd(5);                              // 3.警報識別詳細CD
                    row.setKeihouNmSearch(keihouNmSerch + "長時間１");   // 3.警報内容名称（検索用）
                    list.add(row);                                       // リストに結合

                    row = new OpeFstActSptComKeihouNaiyoListBO();
                    row.setKeihousbtCd(0);                               // 4.警報種別CD
                    row.setKeihouCd(keihouCd);                           // 4.警報内容CD
                    row.setKeihouNm(keihouNm + "　長時間２");            // 4.警報内容名称
                    row.setKeihouSibtCd(3);                              // 4.警報識別CD
                    row.setKeihouSistCd(6);                              // 4.警報識別詳細CD
                    row.setKeihouNmSearch(keihouNmSerch + "長時間２");   // 4.警報内容名称（検索用）
                    list.add(row);                                       // リストに結合
                // 警報の区分が2（計測内容）の場合
                } else {
                    row = new OpeFstActSptComKeihouNaiyoListBO();
                    row.setKeihousbtCd(0);                               // 5.警報種別CD
                    row.setKeihouCd(keihouCd);                           // 5.警報内容CD
                    row.setKeihouNm(keihouNm + "　上限");                // 5.警報内容名称
                    row.setKeihouSibtCd(2);                              // 5.警報識別CD
                    row.setKeihouSistCd(1);                              // 5.警報識別詳細CD
                    row.setKeihouNmSearch(keihouNmSerch + "上限");       // 5.警報内容名称（検索用）
                    list.add(row);                                       // リストに結合

                    row = new OpeFstActSptComKeihouNaiyoListBO();
                    row.setKeihousbtCd(0);                               // 6.警報種別CD
                    row.setKeihouCd(keihouCd);                           // 6.警報内容CD
                    row.setKeihouNm(keihouNm + "　下限");                // 6.警報内容名称
                    row.setKeihouSibtCd(2);                              // 6.警報識別CD
                    row.setKeihouSistCd(2);                              // 6.警報識別詳細CD
                    row.setKeihouNmSearch(keihouNmSerch + "下限");       // 6.警報内容名称（検索用）
                    list.add(row);                                       // リストに結合
                }
            }
        }
        return list;
    }
}

/*
 * $Log: TaiouNoticeInfoWizListGetKeihouNaiyoComDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
