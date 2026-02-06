package jp.co.ntt_f.ops.operation.bizcomponent.support.operatorfirstactionsupport.kannithrhldwiz.combolistget;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.misc.StringUtil;
import jp.co.ntt_f.ops.common.constants.PaddingCharConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.common.OpeFstActSptComComboListGetReqBO;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.common.OpeFstActSptComSetubiGokiListBO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 設備・号機一覧リスト取得DAOです。</p>
 * <p>[詳 細] DAO起動。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2007/12/21 v3_2-35 新規</p>
 * <p>[履 歴] 2008/04/11 CW32-0465SI 修正</p>
 * <p>Copyright(c) 2007,2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/12/21 平山 剛士 初版
 * @author 2008/04/11 平山 剛士 CW32-0465SI修正
 */

public final class KanniThrhldWizListGetSotiDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: KanniThrhldWizListGetSotiDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "設備・号機一覧リスト取得DAO";

    /**
     * ヒント句です。
     */
    private static final String HINT_TMP =
        "LEADING(K) USE_NL(E_SOTI E_STFOOR) "
        + "INDEX(E_SOTI E_SOTI_N1)"
        + "INDEX(E_STFOOR_P)";

    /**
     * ヒント句2です。
     */
    private static final String HINT_TMP2 =
        "LEADING(E_SOTI) USE_NL(E_KEISOKU E_SISNKAI) "
        + "INDEX(E_SOTI E_SOTI_N2) "
        + "INDEX(E_KEISOKU E_KEISOKU_N3) "
        + "INDEX(E_SISNKAI E_SISNKAI_N2) ";

    /**
     * ヒント句の作成です。
     */
    private static final String HINT
    = DBUtil.createSelHint(HINT_TMP, "KanniThrhldWizListGetSotiDAO");

    /**
     * ヒント句2の作成です。
     */
    private static final String HINT2
    = DBUtil.createSelHint(HINT_TMP2, "KanniThrhldWizListGetSotiDAO");

    /**
     * 設備・号機一覧リストの検索用のSQL文です。
     */
    private static final String SELECT_SQL =
        "SELECT "
        + HINT
        + " E_SOTI.A_SOTI_ID,"
        + " E_SOTI.A_FLOOR_CD,"
        + " E_SOTI.A_SOT_NM1,"
        + " E_SOTI.A_SOT_NM2,"
        + " E_SOTI.A_GOKI,"
        + " E_SOTI.A_SOTIGN_CD,"
        + " E_SOTI.A_SOTISBT_CD,"
        + " E_STFOOR.A_FLOOR_NM"
        + " FROM"
        + " E_SOTI,"
        + " E_STFOOR,"
        + " (SELECT "
        + HINT2
        + " DISTINCT"
        + " E_KEISOKU.A_SOTI_ID AS SOTI_ID"
        + " FROM"
        + " E_SOTI,"
        + " E_KEISOKU,"
        + " E_SISNKAI"
        + " WHERE"
        + " E_SOTI.A_BILL_ID = ?"
        + " AND E_SOTI.A_GENYOU_FLG = 1"
        + " AND E_SOTI.A_SOTI_ID = E_KEISOKU.A_SOTI_ID"
        + " AND E_SOTI.A_SISNKAI_CD = E_SISNKAI.A_SISNKAI_CD"
        + " AND E_SISNKAI.A_GYK_FLG = 0"
        + " AND E_SISNKAI.A_GENYOU_FLG  = 1) K"
        + " WHERE"
        + " E_SOTI.A_SOTI_ID = K.SOTI_ID"
        + " AND E_SOTI.A_FLOOR_CD = E_STFOOR.A_FLOOR_CD"
        + " AND E_SOTI.A_GENYOU_FLG = 1"
        + " ORDER BY"
        + " E_SOTI.A_KIKI_CD,"
        + " E_SOTI.A_SOT_NM2,"
        + " E_SOTI.A_GOKI";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public KanniThrhldWizListGetSotiDAO(String userId) {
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
        // コンボ・一覧リスト取得要求BOを使用
        OpeFstActSptComComboListGetReqBO paramBO = (OpeFstActSptComComboListGetReqBO) bo;

        // 電文中のビルID
        ps.setString(1, paramBO.getBillId());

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
                // 設備・号器一覧リストBO
                OpeFstActSptComSetubiGokiListBO row = new OpeFstActSptComSetubiGokiListBO();

                // 監視装置・監視装置ID
                row.setSotiID(rsWrap.getString("A_SOTI_ID"));
                // 監視装置・設置フロアCD
                row.setFloorCd(rsWrap.getInt("A_FLOOR_CD"));
                // 監視装置名称（共有＋個別）※（共有）+"半角スペース"+（個別）
                // CW32-0465 SI修正開始
                // row.setSotNm(rsWrap.getString("A_SOT_NM1")
                //         + PaddingCharConstants.PADDING_CHAR + rsWrap.getString("A_SOT_NM2"));
                // 装置名称（個別）の編集→NULLの場合、空文字に変換する
                String sotiKobetu = rsWrap.getString("A_SOT_NM2");
                if (sotiKobetu == null || sotiKobetu.length() == 0) {
                    row.setSotNm(rsWrap.getString("A_SOT_NM1"));
                } else {
                    row.setSotNm(rsWrap.getString("A_SOT_NM1")
                            + PaddingCharConstants.PADDING_CHAR + sotiKobetu);
                }
                // CW32-0465 SI修正終了

                // 監視装置・号器
                row.setGoki(rsWrap.getInt("A_GOKI"));
                // 監視装置・装置群CD
                row.setSotignCd(rsWrap.getInt("A_SOTIGN_CD"));
                // 監視装置・装置種別群CD
                row.setSotisbtCd(rsWrap.getInt("A_SOTISBT_CD"));
                // 設置フロア・フロア名称
                row.setFloorNm(rsWrap.getString("A_FLOOR_NM"));

                /**
                 * 設備・号器（絞込み用）の編集
                 */
                // 装置名称（共有＋個別）から、半角・全角スペースを削除する
                String filterSetubiGoki = StringUtil.toEmptyString(row.getSotNm());
                // 半角スペースを削除
                filterSetubiGoki = filterSetubiGoki.replaceAll(PaddingCharConstants.PADDING_CHAR, "");
                // 全角スペースを削除
                filterSetubiGoki = filterSetubiGoki.replaceAll(PaddingCharConstants.DOUBLE_PADDING_CHAR, "");
                //アルファベット小文字を大文字に、英数字半角を全角に変換
                filterSetubiGoki  = StringUtil.toFullWidthChar(filterSetubiGoki);
                // ビル一覧リストBOのビル名称（絞込み用）に編集結果を設定する
                row.setFilterSetubiGoki(filterSetubiGoki);

                // 設備・号器（表示用）の編集
                // 監視装置名称（共有）MAX30 ＋ " " + 監視装置名称（個別）MAX30 ＋ " " + 号器 4（66Byte固定）
                String dispSetubi = row.getSotNm();
                dispSetubi = StringUtil.rightPadding(dispSetubi, PaddingCharConstants.PADDING_CHAR, 62);

                int goki = row.getGoki();
                String dispGoki = null;
                if (goki < 10) {
                    dispGoki = PaddingCharConstants.PADDING_CHAR
                               + PaddingCharConstants.PADDING_CHAR
                               + PaddingCharConstants.PADDING_CHAR
                               + String.valueOf(goki);
                } else if (goki < 100) {
                    dispGoki = PaddingCharConstants.PADDING_CHAR
                               + PaddingCharConstants.PADDING_CHAR
                               + String.valueOf(goki);
                } else if (goki < 1000) {
                    dispGoki = PaddingCharConstants.PADDING_CHAR
                               + String.valueOf(goki);
                } else {
                    dispGoki = String.valueOf(goki);
                }
                row.setDispSetubiGoki(dispSetubi + dispGoki);

                // リストにSQL取得結果を結合する
                list.add(row);
            }
        }
        return list;
    }
}

/*
 * $Log: KanniThrhldWizListGetSotiDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
