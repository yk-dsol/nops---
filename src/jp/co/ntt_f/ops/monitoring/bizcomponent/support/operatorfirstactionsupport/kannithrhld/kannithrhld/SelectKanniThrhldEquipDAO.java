package jp.co.ntt_f.ops.monitoring.bizcomponent.support.operatorfirstactionsupport.kannithrhld.kannithrhld;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.KanninStsCdConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 簡易しきい値監視設備検索クラスです。</p>
 * <p>[詳 細] 簡易しきい値監視設備の簡易しきい値情報をＤＢから取得します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/12/18 v3_2-35 新規</p>
 * <p>[履 歴] 2008/03/29　CW32-0405SI 修正
 *            2008/04/23 CW32-0489 SIバグ修正。</p>
 * <p>Copyright(c) 2007,2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/12/18 米谷 幸城 初版
 * @author 2008/03/29 米谷 幸城 CW32-0405SI 修正
 * @author 2008/04/23 山田 直樹 CW32-0489SI 修正
 */
final class SelectKanniThrhldEquipDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SelectKanniThrhldEquipDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "簡易しきい値監視設備取得処理";

    /**
     * ヒント句です。
     */
    private static final String HINT
    // CW32-0405SI 修正開始
    //    = DBUtil.createSelHint("INDEX(KANNI E_KANNI_THRHLD_TEST1)", "SelectKanniThrhldEquipDAO");
        = DBUtil.createSelHint("INDEX(KANNI E_KANNI_THRHLD_N3)", "SelectKanniThrhldEquipDAO");
    // CW32-0405SI 修正終了
    /**
     * 検索用の SQL 文です。
     */
    private static final String SELECT_SQL =
        " SELECT " + HINT
        + "   KANNI.A_KANNI_SHIKII_ID, "    // 簡易しきい値管理ＩＤ
        + "   KANNI.A_KANNI_SHIKII_NM, "    // 簡易しきい値管理名称
        + "   KANNI.A_RENRAKU_NM, "         // 連絡先
        + "   KANNI.A_TUCHI_NM, "           // 通知内容
        + "   KANNI.A_END_YTI_TIME, "       // 終了予定日時
        + "   KANNI.A_TERM_TUCHI, "         // 通知端末種別ＣＤ
        + "   KANNI.A_BILL_ID, "            // ビルＩＤ
        + "   KANNI.A_SOTI_ID, "            // 監視装置ＩＤ
        + "   KANNI.A_KEISOKU_CD, "         // 計測内容ＣＤ
        + "   KANNI.A_KANNI_KUBUN, "        // 簡易しきい値指定区分
        + "   KANNI.A_KANNI_UP_VALUE, "     // 簡易しきい値上限値
        + "   KANNI.A_KANNI_DOWN_VALUE, "   // 簡易しきい値下限値
        + "   KANNI.A_KANNIN_UP_TIME, "     // 上限逸脱開始日時
        + "   KANNI.A_KANNIN_UP_KEIZOKU, "  // 上限逸脱継続時間
        + "   KANNI.A_KANNIN_DOWN_TIME, "   // 下限逸脱開始日時
        + "   KANNI.A_KANNIN_DOWN_KEIZOKU, "    // 下限逸脱継続時間
        + "   KANNI.A_KANNI_ITSUDATSU_VALUE, "  // 簡易しきい値逸脱値
        + "   KANNI.A_ITSUDATSU_FLG, "      // 逸脱フラグ
        + "   KANNI.A_KANNIN_STS_CD "       // 簡易しきい値ステータスコード
        + " FROM "
        + "   E_KANNI_THRHLD KANNI "        // 簡易しきい値En
        + " WHERE "
        // 簡易しきい値ステータスコードが0(正常) or 1(逸脱) or 3(終了済み) or 4(終了通知済み)
        // or 5(タイムアウト時対象装置なし)のいずれか
        + "   KANNI.A_KANNIN_STS_CD IN(" + KanninStsCdConstants.NORMAL + ","
                + KanninStsCdConstants.DEVIATED + ","
                + KanninStsCdConstants.END + ","
                + KanninStsCdConstants.END_NOTICE_ALARM_CONFIRM + ","
                // CW32-0489SI変更開始
                //+ KanninStsCdConstants.TIMEOUT_NO_TARGET_EQUIP + ") ";
                + KanninStsCdConstants.TIMEOUT_NO_TARGET_EQUIP + ","
                + KanninStsCdConstants.END_NO_TARGET_EQUIP + ") ";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SelectKanniThrhldEquipDAO() {
        super (FUNCTION_NAME, null);
    }

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 必ず実装して下さい。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject bo) {
        return SELECT_SQL;
    }

    /**
     * <p>[概 要] SQLのパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 必ず実装して下さい。</p>
     * @param ps パラメタを設定するプリペアドステートメント
     * @param bo ビジネスオブジェクト
     * @return パラメタが設定されたプリペアドステートメント
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected PreparedStatement setParameter(PreparedStatement ps,
            IBusinessObject bo) throws SQLException {
        return ps;
    }

    /**
     * <p>[概 要] SQL実行結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 必ず実装して下さい。</p>
     * @param rs 実行結果
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected List getResult(ResultSet rs) throws SQLException {

        ArrayList lst = new ArrayList();
        ResultSetWrap rsW =  new ResultSetWrap(rs);

        while (rsW.next()) {

            // 検索結果を格納する
            KanniThrhldEquipResultInfoBO detailInfo = new KanniThrhldEquipResultInfoBO();
            detailInfo.setKanniShikiiId(rsW.getLongNull("A_KANNI_SHIKII_ID")); // 簡易しきい値管理ＩＤ
            detailInfo.setKanniShikiiNm(rsW.getString("A_KANNI_SHIKII_NM")); // 簡易しきい値名称
            detailInfo.setRenrakuNm(rsW.getString("A_RENRAKU_NM")); // 連絡先
            detailInfo.setTuchiNm(rsW.getString("A_TUCHI_NM")); // 通知内容
            detailInfo.setEndYtiTime(rsW.getTimestamp("A_END_YTI_TIME")); // 終了予定日時
            detailInfo.setTermTuchi(rsW.getIntNull("A_TERM_TUCHI")); // 通知端末種別ＣＤ
            detailInfo.setBillId(rsW.getString("A_BILL_ID")); // ビルＩＤ
            detailInfo.setSotiId(rsW.getString("A_SOTI_ID")); // 監視装置ＩＤ
            detailInfo.setKeisokuCd(rsW.getIntNull("A_KEISOKU_CD")); // 計測内容ＣＤ
            detailInfo.setKanniKubun(rsW.getIntNull("A_KANNI_KUBUN")); //簡易しきい値指定区分
            detailInfo.setKanniUpValue(rsW.getBigDecimal("A_KANNI_UP_VALUE")); // 簡易しきい値上限時
            detailInfo.setKanniDownValue(rsW.getBigDecimal("A_KANNI_DOWN_VALUE")); // 簡易しきい値下限値
            detailInfo.setKanninUpTime(rsW.getTimestamp("A_KANNIN_UP_TIME")); // 上限逸脱開始日時
            detailInfo.setKanninUpKeizoku(rsW.getIntNull("A_KANNIN_UP_KEIZOKU")); // 上限逸脱継続時間
            detailInfo.setKanninDownTime(rsW.getTimestamp("A_KANNIN_DOWN_TIME")); // 下限逸脱開始日時
            detailInfo.setKanninDownKeizoku(rsW.getIntNull("A_KANNIN_DOWN_KEIZOKU")); // 下限逸脱継続時間
            detailInfo.setKanniItsudatsuValue(rsW.getBigDecimal("A_KANNI_ITSUDATSU_VALUE")); // 簡易しきい値逸脱値
            detailInfo.setItsudatsuJudgeBeforeFlg(rsW.getString("A_ITSUDATSU_FLG")); // 逸脱フラグ
            detailInfo.setKanninStsCd(rsW.getIntNull("A_KANNIN_STS_CD")); // 簡易しきい値ステータスコード

            lst.add(detailInfo);

        }

        return lst;
    }

}

/*
 * $Log: SelectKanniThrhldEquipDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
