package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.alarmanalyze.timethrhld;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 時間しきい値警報情報検索クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <P>[履 歴] 2008/01/11 v3_2-16,35 変更。</p>
 * <p>Copyright(c) 2005,2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鈴木 大介
 * @author 2008/01/11 李 哲換 v3_2-16,35 変更
 */
final class TimeThrhldAlarmSelectDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TimeThrhldAlarmSelectDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 時間しきい値対象を表すフラグです。
     */
    private static final byte TM_FLG_TAISHO = 1;

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "時間しきい値警報情報取得処理";

    /**
     * ヒント句です。
     */
    //v3_2-35 修正開始
    //private static final String HINT = DBUtil.createSelHint("", "TimeThrhldAlarmSelectDAO");
    private static final String HINT = DBUtil.createSelHint("LEADING(E_CHIKI) "
            + "USE_NL(E_SOTI) ", "TimeThrhldAlarmSelectDAO");
    //v3_2-35 修正終了
    //v3_2-35 追加開始
    /**
     * ヒント句1です。
     */
    private static final String HINT1 = DBUtil.createSelHint(" LEADING(E_CHIKI) "
            + "INDEX(E_CHIKI E_CHIKI_P) "
            + "INDEX(E_XFER E_XFER_N7) "
            + "INDEX(E_KEIHOU_NAIYO E_KEIHOU_NAIYO_P) "
            + "USE_NL(E_XFER E_KEIHOU_NAIYO) ", "");
    /**
     * ヒント句2です。
     */
    private static final String HINT2 = DBUtil.createSelHint(" INDEX(E_KEIHOUSBT E_KEIHOUSBT_P) ", "");
    /**
     * ヒント句3です。
     */
    private static final String HINT3 = DBUtil.createSelHint(" LEADING(E_KIKIBILL) "
            + "INDEX(E_SOTI E_SOTI_N2) "
            + "INDEX(E_CHIKI E_CHIKI_P) "
            + "INDEX(E_SITEN E_SITEN_N1) "
            + "INDEX(E_EIGYO E_EIGYO_N1) "
            + "INDEX(E_SC E_SC_N1) "
            + "INDEX(E_STFOOR E_STFOOR_P) "
            + "INDEX(E_SISNKAI E_SISNKAI_N1) "
            + "INDEX(E_SISNJGSH E_SISNJGSH_N2) "
            + "USE_NL(E_SOTI E_CHIKI E_SITEN E_EIGYO E_SC E_STFOOR E_SISNKAI E_SISNJGSH) ", "");
    /**
     * ヒント句4です。
     */
    private static final String HINT4 = DBUtil.createSelHint(" LEADING(E_CHIKI) "
            + "INDEX(E_KIKIBILL E_KIKIBILL_N1) "
            + "INDEX(E_SOTI E_SOTI_N1) "
            + "INDEX(E_CHIKI E_CHIKI_P) "
            + "INDEX(E_SISNKAI E_SISNKAI_N1) "
            + "USE_NL(E_KIKIBILL E_SOTI E_CHIKI E_SISNKAI) ", "");
    //v3_2-35 追加終了
    /**
     * 検索用の SQL 文です。
     */
    private static final String SELECT_SQL =

        " SELECT " + HINT
        + "       E_CHIKI.A_CHIKI_ID,"            // 地気ＩＤ
        + "       E_CHIKI.A_XFER_ID,"             // 情報転送装置ＩＤ
        + "       E_CHIKI.A_SOTI_ID,"             // 監視装置ＩＤ
        + "       E_CHIKI.A_KEIHOU_CD,"           // 警報内容ＣＤ
        + "       E_CHIKI.A_TM1_FLG,"             // 時間しきい値１対象フラグ
        + "       E_CHIKI.A_TM1_VALUE,"           // 時間しきい値１設定値
        + "       E_CHIKI.A_TM1_KHSBT_CD,"        // 時間しきい値１警報種別ＣＤ
        //v3_2-35 削除行
        //+ "       E_CHIKI.A_TM1_THBRI_CD,"        // 時間しきい値１対応分類ＣＤ
        + "       E_CHIKI.A_TM1_TMASK_FLG,"       // 時間しきい値１停電マスクフラグ
        + "       E_CHIKI.A_TM1_MASK_FLG,"        // 時間しきい値１作業警報マスクフラグ
        + "       E_CHIKI.A_TM1_DELIV_FLG,"       // 時間しきい値１自動配信対象フラグ
        //v3_2-16 削除行
        //+ "       E_CHIKI.A_TM1_TAIO_FLG,"        // 時間しきい値１自動対応管理フラグ
        + "       E_CHIKI.A_TM1_MACRO_FLG,"       // 時間しきい値１マクロ警報対象フラグ
        + "       E_CHIKI.A_TM2_FLG,"             // 時間しきい値２対象フラグ
        + "       E_CHIKI.A_TM2_VALUE,"           // 時間しきい値２設定値
        + "       E_CHIKI.A_TM2_KHSBT_CD,"        // 時間しきい値２警報種別ＣＤ
        //v3_2-35 削除行
        //+ "       E_CHIKI.A_TM2_THBRI_CD,"        // 時間しきい値２対応分類ＣＤ
        + "       E_CHIKI.A_TM2_TMASK_FLG,"       // 時間しきい値２停電マスクフラグ
        + "       E_CHIKI.A_TM2_MASK_FLG,"        // 時間しきい値２作業警報マスクフラグ
        + "       E_CHIKI.A_TM2_DELIV_FLG,"       // 時間しきい値２自動配信対象フラグ
        //v3_2-16 削除行
        //+ "       E_CHIKI.A_TM2_TAIO_FLG,"        // 時間しきい値２自動対応管理フラグ
        + "       E_CHIKI.A_TM2_MACRO_FLG,"       // 時間しきい値２マクロ警報対象フラグ
        + "       E_CHIKI.A_CENTER_DIV_ID,"       // センタ接続装置ＩＤ
        + "       E_CHIKI.A_KEIHOU_NM,"           // 警報内容名称
        + "       E_CHIKI.A_TM1_KEIHOUSBT_NM,"    // 警報種別名称(時間しきい値１)
        + "       E_CHIKI.A_TM2_KEIHOUSBT_NM,"    // 警報種別名称(時間しきい値２)
        //v3_2-35 削除開始
        //+ "       E_CHIKI.A_TM1_TAIOUBUNRUI_NM,"  // 対応分類名称(時間しきい値１)
        //+ "       E_CHIKI.A_TM2_TAIOUBUNRUI_NM,"  // 対応分類名称(時間しきい値２)
        //v3_2-35 削除終了
        + "       E_SOTI.A_KSOUCHI_RID,"          // 監視装置履歴ＩＤ
        + "       E_SOTI.A_SITEN_CD,"             // ブロック支店ＣＤ
        + "       E_SOTI.A_EIGYO_CD,"             // 県域支店ＣＤ
        + "       E_SOTI.A_SC_CD,"                // サービスセンタＣＤ
        + "       E_SOTI.A_BILL_ID,"              // ビルＩＤ
        + "       E_SOTI.A_FLOOR_CD,"             // 設置フロアＣＤ
        + "       E_SOTI.A_SISNKAI_CD,"           // 資産管理会社ＣＤ
        + "       E_SOTI.A_SISNJGHB_CD,"          // 資産管理事業本部ＣＤ
        + "       E_SOTI.A_SISNJGBU_CD,"          // 資産管理事業部ＣＤ
        + "       E_SOTI.A_SISNJGSH_CD,"          // 資産管理事業所ＣＤ
        + "       E_SOTI.A_UNIT_SU,"              // ユニット数
        + "       E_SOTI.A_SINSETU_FLG,"          // 新設中モードフラグ
        + "       E_SOTI.A_SITEN_RID,"            // ブロック支店履歴ＩＤ
        + "       E_SOTI.A_EIGYO_RID,"            // 県域支店履歴ＩＤ
        + "       E_SOTI.A_SC_RID,"               // サービスセンタ履歴ＩＤ
        + "       E_SOTI.A_FLOOR_NM,"             // 設置フロア名称
        + "       E_SOTI.A_SISNKAI_RID,"          // 資産管理会社履歴ＩＤ(監視装置)
        + "       E_SOTI.A_SISNJGSH_RID,"         // 資産管理事業所履歴ＩＤ
        + "       E_SOTI.A_BILL_RID,"             // ビル履歴ＩＤ
        + "       E_SOTI.A_BLRANK_CD,"            // ビルランクＣＤ
        //v3_2-35 追加行
        + "       E_SOTI.BILL_SISNKAI_CD,"        // 資産管理会社ＣＤ（ビル）
        + "       E_SOTI.A_SISNKAI_BK_RID"        // 資産管理会社履歴ＩＤ(ビル)
        //v3_2-35 修正行
        //+ "   FROM (SELECT"
        + "   FROM (SELECT " + HINT1
        + "                E_CHIKI.A_CHIKI_ID,"
        + "                E_CHIKI.A_XFER_ID,"
        + "                E_CHIKI.A_SOTI_ID,"
        + "                E_CHIKI.A_KEIHOU_CD,"
        + "                E_CHIKI.A_TM1_FLG,"
        + "                E_CHIKI.A_TM1_VALUE,"
        + "                E_CHIKI.A_TM1_KHSBT_CD,"
        //v3_2-35 削除行
        //+ "                E_CHIKI.A_TM1_THBRI_CD,"
        + "                E_CHIKI.A_TM1_TMASK_FLG,"
        + "                E_CHIKI.A_TM1_MASK_FLG,"
        + "                E_CHIKI.A_TM1_DELIV_FLG,"
        //v3_2-16 削除行
        //+ "                E_CHIKI.A_TM1_TAIO_FLG,"
        + "                E_CHIKI.A_TM1_MACRO_FLG,"
        + "                E_CHIKI.A_TM2_FLG,"
        + "                E_CHIKI.A_TM2_VALUE,"
        + "                E_CHIKI.A_TM2_KHSBT_CD,"
        //v3_2-35 削除行
        //+ "                E_CHIKI.A_TM2_THBRI_CD,"
        + "                E_CHIKI.A_TM2_TMASK_FLG,"
        + "                E_CHIKI.A_TM2_MASK_FLG,"
        + "                E_CHIKI.A_TM2_DELIV_FLG,"
        //v3_2-16 削除行
        //+ "                E_CHIKI.A_TM2_TAIO_FLG,"
        + "                E_CHIKI.A_TM2_MACRO_FLG,"
        + "                E_XFER.A_CENTER_DIV_ID,"
        + "                E_KEIHOU_NAIYO.A_KEIHOU_NM,"
        //v3_2-35 修正行
        //+ "                (SELECT E_KEIHOUSBT.A_KEIHOUSBT_NM"
        + "                (SELECT " + HINT2 + " E_KEIHOUSBT.A_KEIHOUSBT_NM"
        + "                   FROM E_KEIHOUSBT"
        + "                  WHERE E_CHIKI.A_TM1_KHSBT_CD = E_KEIHOUSBT.A_KEIHOUSBT_CD) AS A_TM1_KEIHOUSBT_NM,"
        //v3_2-35 修正行
        //+ "                (SELECT E_KEIHOUSBT.A_KEIHOUSBT_NM"
        + "                (SELECT " + HINT2 + " E_KEIHOUSBT.A_KEIHOUSBT_NM"
        + "                   FROM E_KEIHOUSBT"
        //v3_2-35 変更行
        //+ "                  WHERE E_CHIKI.A_TM2_KHSBT_CD = E_KEIHOUSBT.A_KEIHOUSBT_CD) AS A_TM2_KEIHOUSBT_NM,"
        + "                  WHERE E_CHIKI.A_TM2_KHSBT_CD = E_KEIHOUSBT.A_KEIHOUSBT_CD) AS A_TM2_KEIHOUSBT_NM"
        //v3_2-35 削除開始
        //+ "                (SELECT E_TAIO_BUNRUI.A_TAIOUBUNRUI_NM"
        //+ "                   FROM E_TAIO_BUNRUI"
        //+ "                  WHERE E_CHIKI.A_TM1_THBRI_CD = E_TAIO_BUNRUI.A_TAIOUBUNRUI_CD) AS A_TM1_TAIOUBUNRUI_NM,"
        //+ "                (SELECT E_TAIO_BUNRUI.A_TAIOUBUNRUI_NM"
        //+ "                   FROM E_TAIO_BUNRUI"
        //+ "                  WHERE E_CHIKI.A_TM2_THBRI_CD = E_TAIO_BUNRUI.A_TAIOUBUNRUI_CD) AS A_TM2_TAIOUBUNRUI_NM"
        //v3_2-35 削除終了
        + "           FROM E_CHIKI,"
        + "                E_XFER,"
        + "                E_KEIHOU_NAIYO"
        + "          WHERE E_CHIKI.A_CHIKI_ID = ?"
        + "            AND E_CHIKI.A_XFER_ID = E_XFER.A_XFER_ID (+)"
        + "            AND E_XFER.A_GENYOU_FLG (+) = " + GenyouFlgConstants.FLAG_ON
        + "            AND E_CHIKI.A_KEIHOU_CD = E_KEIHOU_NAIYO.A_KEIHOU_CD) E_CHIKI,"
        //v3_2-35 修正行
        //+ "        (SELECT"
        + "        (SELECT " + HINT3
        + "                E_SOTI.A_SOTI_ID,"
        + "                E_SOTI.A_KSOUCHI_RID,"
        + "                E_SOTI.A_SITEN_CD,"
        + "                E_SOTI.A_EIGYO_CD,"
        + "                E_SOTI.A_SC_CD,"
        + "                E_SOTI.A_BILL_ID,"
        + "                E_SOTI.A_FLOOR_CD,"
        + "                E_SOTI.A_SISNKAI_CD,"
        + "                E_SOTI.A_SISNJGHB_CD,"
        + "                E_SOTI.A_SISNJGBU_CD,"
        + "                E_SOTI.A_SISNJGSH_CD,"

        // ユニット数取得日時＝ＮＵＬＬの場合、ユニット数＝ＮＵＬＬ
        // ユニット数取得日時≠ＮＵＬＬの場合、監視装置のユニット数
        + "                DECODE(E_SOTI.A_UNIT_SYU_MDT, NULL, NULL, E_SOTI.A_UNIT_SU) A_UNIT_SU,"    // ユニット数

        + "                E_SOTI.A_SINSETU_FLG,"
        + "                E_SITEN.A_SITEN_RID,"
        + "                E_EIGYO.A_EIGYO_RID,"
        + "                E_SC.A_SC_RID,"
        + "                E_STFOOR.A_FLOOR_NM,"
        + "                E_SISNKAI.A_SISNKAI_RID,"
        + "                E_SISNJGSH.A_SISNJGSH_RID,"
        + "                E_KIKIBILL.A_BILL_RID,"
        + "                E_KIKIBILL.A_BLRANK_CD,"
        //v3_2-35 追加行
        + "                E_KIKIBILL.BILL_SISNKAI_CD,"    // 資産管理会社ＣＤ（ビル）
        + "                E_KIKIBILL.A_SISNKAI_BK_RID"
        + "           FROM E_SOTI,"
        + "                E_CHIKI,"
        + "                E_SITEN,"
        + "                E_EIGYO,"
        + "                E_SC,"
        + "                E_STFOOR,"
        + "                E_SISNKAI,"
        + "                E_SISNJGSH,"
        //v3_2-35 修正行
        //+ "                (SELECT"
        + "                (SELECT " + HINT4
        + "                        E_SOTI.A_SOTI_ID,"
        + "                        E_KIKIBILL.A_BILL_ID,"
        + "                        E_KIKIBILL.A_BILL_RID,"
        + "                        E_KIKIBILL.A_BLRANK_CD,"
        //v3_2-35 追加行
        + "                        E_KIKIBILL.A_SISNKAI_CD AS BILL_SISNKAI_CD,"    // 資産管理会社ＣＤ（ビル）
        + "                        E_SISNKAI.A_SISNKAI_RID AS A_SISNKAI_BK_RID"
        + "                   FROM E_KIKIBILL,"
        + "                        E_SOTI,"
        + "                        E_CHIKI,"
        + "                        E_SISNKAI"
        + "                  WHERE E_CHIKI.A_CHIKI_ID = ?"
        + "                    AND E_SOTI.A_SOTI_ID = E_CHIKI.A_SOTI_ID"
        + "                    AND E_SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON
        + "                    AND E_KIKIBILL.A_BILL_ID = E_SOTI.A_BILL_ID"
        + "                    AND E_KIKIBILL.A_SISNKAI_CD = E_SISNKAI.A_SISNKAI_CD"
        + "                    AND E_KIKIBILL.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON
        + "                    AND E_SISNKAI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + ") E_KIKIBILL"
        + "          WHERE E_SOTI.A_SOTI_ID = E_CHIKI.A_SOTI_ID"
        + "            AND E_SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON
        + "            AND E_CHIKI.A_CHIKI_ID = ?"
        + "            AND E_SOTI.A_SITEN_CD = E_SITEN.A_SITEN_CD"
        + "            AND E_SITEN.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON
        + "            AND E_SOTI.A_EIGYO_CD = E_EIGYO.A_EIGYO_CD"
        + "            AND E_EIGYO.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON
        + "            AND E_SOTI.A_SC_CD = E_SC.A_SC_CD"
        + "            AND E_SC.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON
        + "            AND E_SOTI.A_FLOOR_CD = E_STFOOR.A_FLOOR_CD"
        + "            AND E_SOTI.A_SISNKAI_CD = E_SISNKAI.A_SISNKAI_CD"
        + "            AND E_SISNKAI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON
        + "            AND E_SOTI.A_SISNKAI_CD = E_SISNJGSH.A_SISNKAI_CD"
        + "            AND E_SOTI.A_SISNJGSH_CD = E_SISNJGSH.A_SISNJGSH_CD"
        + "            AND E_SISNJGSH.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON
        + "            AND E_SOTI.A_SOTI_ID = E_KIKIBILL.A_SOTI_ID"
        + "            AND E_SOTI.A_BILL_ID = E_KIKIBILL.A_BILL_ID) E_SOTI"
        + "  WHERE E_CHIKI.A_SOTI_ID = E_SOTI.A_SOTI_ID";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public TimeThrhldAlarmSelectDAO(String newUserId) {

        super (FUNCTION_NAME, newUserId);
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
    protected PreparedStatement setParameter
                    (PreparedStatement ps, IBusinessObject bo) throws SQLException {

        TimeThrhldAlarmSelectBO timeThrhldAlarmSelectBO = (TimeThrhldAlarmSelectBO)bo;

        ps.setString(1, timeThrhldAlarmSelectBO.getChikiId());
        ps.setString(2, timeThrhldAlarmSelectBO.getChikiId());
        ps.setString(3, timeThrhldAlarmSelectBO.getChikiId());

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
    protected List getResult(ResultSet rs)
                                            throws SQLException {

        // 検索結果格納リストを作成します。
        ArrayList lst = new ArrayList();
        // SQL実行結果を取得します。
        ResultSetWrap rsW = new ResultSetWrap(rs);

        // 取得件数 処理を繰り返します。
        while (rsW.next()) {
            TimeThrhldAlarmSelectBO row = new TimeThrhldAlarmSelectBO();

            // 時間しきい値警報タイマ管理を格納します。
            row.setChikiId(rsW.getString("A_CHIKI_ID"));                     // 【地気】.[地気ＩＤ]を格納します。
            row.setXferId(rsW.getString("A_XFER_ID"));                       // 【地気】.[情報転送装置ＩＤ]を格納します。
            row.setSotiId(rsW.getString("A_SOTI_ID"));                       // 【地気】.[監視装置ＩＤ]を格納します。
            row.setKeihouCd(rsW.getIntNull("A_KEIHOU_CD"));                  // 【地気】.[警報内容ＣＤ]を格納します。

            row.setTm1Flg(rsW.getByteNull("A_TM1_FLG"));                      // 【地気】.[時間しきい値１対象フラグ]を格納します。
            if (row.getTm1Flg() == TM_FLG_TAISHO) {
                row.setTm1Value(rsW.getIntNull("A_TM1_VALUE"));               // 【地気】.[時間しきい値１設定値]を格納します。
            }
            row.setTm1KhsbtCd(rsW.getShortNull("A_TM1_KHSBT_CD"));            // 【地気】.[時間しきい値１警報種別ＣＤ]を格納します。
            //v3_2-35 削除行
            //row.setTm1ThbriCd(rsW.getShortNull("A_TM1_THBRI_CD"));            // 【地気】.[時間しきい値１対応分類ＣＤ]を格納します。
            row.setTm1TmaskFlg(rsW.getByteNull("A_TM1_TMASK_FLG"));           // 【地気】.[時間しきい値１停電マスクフラグ]を格納します。
            row.setTm1MaskFlg(rsW.getByteNull("A_TM1_MASK_FLG"));             // 【地気】.[時間しきい値１作業警報マスクフラグ]を格納します。
            row.setTm1DelivFlg(rsW.getByteNull("A_TM1_DELIV_FLG"));           // 【地気】.[時間しきい値１自動配信対象フラグ]を格納します。
            //v3_2-16 削除行
            //row.setTm1TaioFlg(rsW.getByteNull("A_TM1_TAIO_FLG"));             // 【地気】.[時間しきい値１自動対応管理フラグ]を格納します。
            row.setTm1MacroFlg(rsW.getByteNull("A_TM1_MACRO_FLG"));           // 【地気】.[時間しきい値１マクロ警報対象フラグ]を格納します。

            row.setTm2Flg(rsW.getByteNull("A_TM2_FLG"));                      // 【地気】.[時間しきい値２対象フラグ]を格納します。
            if (row.getTm2Flg() == TM_FLG_TAISHO) {
                row.setTm2Value(rsW.getIntNull("A_TM2_VALUE"));               // 【地気】.[時間しきい値２設定値]を格納します。
            }
            row.setTm2KhsbtCd(rsW.getShortNull("A_TM2_KHSBT_CD"));            // 【地気】.[時間しきい値２警報種別ＣＤ]を格納します。
            //v3_2-35 削除行
            //row.setTm2ThbriCd(rsW.getShortNull("A_TM2_THBRI_CD"));            // 【地気】.[時間しきい値２対応分類ＣＤ]を格納します。
            row.setTm2TmaskFlg(rsW.getByteNull("A_TM2_TMASK_FLG"));           // 【地気】.[時間しきい値２停電マスクフラグ]を格納します。
            row.setTm2MaskFlg(rsW.getByteNull("A_TM2_MASK_FLG"));             // 【地気】.[時間しきい値２作業警報マスクフラグ]を格納します。
            row.setTm2DelivFlg(rsW.getByteNull("A_TM2_DELIV_FLG"));           // 【地気】.[時間しきい値２自動配信対象フラグ]を格納します。
            //v3_2-16 削除行
            //row.setTm2TaioFlg(rsW.getByteNull("A_TM2_TAIO_FLG"));             // 【地気】.[時間しきい値２自動対応管理フラグ]を格納します。
            row.setTm2MacroFlg(rsW.getByteNull("A_TM2_MACRO_FLG"));           // 【地気】.[時間しきい値２マクロ警報対象フラグ]を格納します。

            row.setCenterDivId(rsW.getString("A_CENTER_DIV_ID"));          // 【情報転送装置】.[センタ接続装置ＩＤ]を格納します。
            row.setKeihouNm(rsW.getString("A_KEIHOU_NM"));                   // 【警報内容】.[警報内容名称]を格納します。

            row.setTm1KeihousbtNm(rsW.getString("A_TM1_KEIHOUSBT_NM"));      // 【警報種別】.[警報種別名称(時間しきい値１)]を格納します。
            //v3_2-35 削除行
            //row.setTm1TaioubunruiNm(rsW.getString("A_TM1_TAIOUBUNRUI_NM"));  // 【対応分類】.[対応分類名称(時間しきい値１)]を格納します。

            row.setTm2KeihousbtNm(rsW.getString("A_TM2_KEIHOUSBT_NM"));      // 【警報種別】.[警報種別名称(時間しきい値２)]を格納します。
            //v3_2-35 削除行
            //row.setTm2TaioubunruiNm(rsW.getString("A_TM2_TAIOUBUNRUI_NM"));  // 【対応分類】.[対応分類名称(時間しきい値２)]を格納します。

            row.setKsouchiRid(rsW.getLongNull("A_KSOUCHI_RID"));             // 【監視装置】.[監視装置履歴ＩＤ]を格納します。
            row.setSitenCd(rsW.getShortNull("A_SITEN_CD"));                  // 【監視装置】.[ブロック支店ＣＤ]を格納します。
            row.setEigyoCd(rsW.getShortNull("A_EIGYO_CD"));                  // 【監視装置】.[県域支店ＣＤ]を格納します。
            row.setScCd(rsW.getShortNull("A_SC_CD"));                        // 【監視装置】.[サービスセンタＣＤ]を格納します。
            row.setBillId(rsW.getString("A_BILL_ID"));                       // 【監視装置】.[ビルＩＤ]を格納します。
            row.setFloorCd(rsW.getShortNull("A_FLOOR_CD"));                  // 【監視装置】.[設置フロアＣＤ]を格納します。
            row.setSisnkaiCd(rsW.getShortNull("A_SISNKAI_CD"));              // 【監視装置】.[資産管理会社ＣＤ]を格納します。
            row.setSisnjghbCd(rsW.getShortNull("A_SISNJGHB_CD"));            // 【監視装置】.[資産管理事業本部ＣＤ]を格納します。
            row.setSisnjgbuCd(rsW.getShortNull("A_SISNJGBU_CD"));            // 【監視装置】.[資産管理事業部ＣＤ]を格納します。
            row.setSisnjgshCd(rsW.getIntNull("A_SISNJGSH_CD"));            // 【監視装置】.[資産管理事業所ＣＤ]を格納します。
            row.setUnitSu(rsW.getShortNull("A_UNIT_SU"));                    // 【監視装置】.[ユニット数]を格納します。
            row.setSinsetuFlg(rsW.getByteNull("A_SINSETU_FLG"));             // 【監視装置】.[新設中モードフラグ]を格納します。
            row.setSitenRid(rsW.getLongNull("A_SITEN_RID"));                 // 【ブロック支店】.[ブロック支店履歴ＩＤ]を格納します。
            row.setEigyoRid(rsW.getLongNull("A_EIGYO_RID"));                 // 【県域支店】.[県域支店履歴ＩＤ]を格納します。
            row.setScRid(rsW.getLongNull("A_SC_RID"));                       // 【サービスセンタ】.[サービスセンタ履歴ＩＤ]を格納します。
            row.setFloorNm(rsW.getString("A_FLOOR_NM"));                     // 【設置フロア】.[設置フロア名称]を格納します。
            row.setSisnkaiRid(rsW.getLongNull("A_SISNKAI_RID"));             // 【資産管理会社】.[資産管理会社履歴ＩＤ(監視装置)]を格納します。
            row.setSisnjgshRid(rsW.getLongNull("A_SISNJGSH_RID"));           // 【資産管理事業所】.[資産管理事業所履歴ＩＤ]を格納します。
            row.setBillRid(rsW.getLongNull("A_BILL_RID"));                   // 【ビル】.[ビル履歴ＩＤ]を格納します。
            row.setBlrankCd(rsW.getByteNull("A_BLRANK_CD"));                 // 【ビル】.[ビルランクＣＤ]を格納します。
            row.setSisnkaiBkRid(rsW.getLongNull("A_SISNKAI_BK_RID"));        // 【資産管理会社】.[資産管理会社履歴ＩＤ(ビル)]を格納します。
            //v3_2-35 追加行
            row.setSisnkaiBillCd(rsW.getShortNull("BILL_SISNKAI_CD"));            // 資産管理会社ＣＤ（ビル）
            // 格納した時間しきい値警報タイマ情報をリストに格納します。
            lst.add(row);
        }

        return lst;
    }
}

/*
 * $Log: TimeThrhldAlarmSelectDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
