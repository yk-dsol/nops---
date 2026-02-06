package jp.co.ntt_f.ops.operation.bizcomponent.monitoring.manyalarmmasklist.manyalarmmasklist;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.misc.StringUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.PaddingCharConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;
import jp.co.ntt_f.ops.message.cs.monitoring.manyalarmmasklist.manyalarmmasklist.ManyAlarmMaskListBO;

/**
 * <p>[概 要] 警報履歴取得永続化クラスです。</p>
 * <p>[詳 細] 警報履歴取得に利用します。</p>
 * <p>[備 考] このクラスにてデータベースアクセスを行います。</p>
 * <p>[環 境] JavaSE6, Raspberry 1.3.7, WebLogic 10.3.5</p>
 * <p>[履 歴] 2006/03/28 CWK2-0228 SI3 対応。
 *            2006/07/04 CWK2-0205 PT2 対応。
 *            2006/09/29 CWK2-0177 MA  対応。
 *            2006/12/26 v2_2-15 変更。
 *            2017/01/10 故障票2505 対応。</p>
 * <p>Copyright(c) 2005, 2016 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 橋本 浩一
 * @author 2006/03/28 橋本 浩一 CWK2-0228 SI3 バグ修正
 * @author 2006/07/04 原口 雅則 CWK2-0205 PT2 バグ修正
 * @author 2006/09/27 梶村 健太 CWK2-0177 MA  バグ修正
 * @author 2006/12/26 鄭林琳 v2_2-15 変更
 * @author 2017/01/10 李 恵真 故障票2505 対応
 */
public class KeihorGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: KeihorGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "警報履歴取得処理";

    /**
     * ヒント句です。
     */
    private static final String HINT =
                    // CWK2-0177 MA 修正開始
                    //DBUtil.createSelHint("", "KeihorGetDAO");
                    DBUtil.createSelHint("INDEX(E_KEIHOR E_KEIHOR_N8) "
                            + "INDEX(E_SITEN E_SITEN_N1) "
                            + "INDEX(E_EIGYO E_EIGYO_N1) "
                            + "INDEX(E_SC E_SC_N1) "
                            + "INDEX(E_KIKIBILL E_KIKIBILL_N1) "
                            + "USE_NL(E_SITEN E_EIGYO E_SC E_KIKIBILL )", "KeihorGetDAO");
                    // CWK2-0177 MA 修正終了

    /**
     * 検索用の SQL 文です。
     */
    private static final String SELECT_SQL =
        // CWK2-0177 MA 修正開始
        //"SELECT "
        //+ HINT
        //+ " A_HE_HU_FLG " // 発生・復旧フラグ
        //+ " ,TO_CHAR_A_KHAFU_DT " // 警報発生・復旧日時
        //+ " ,A_KEIHOU_NM " // 警報内容名称
        //+ " ,A_KEIHOUSBT_NM " // 警報種別名称
        //+ " ,A_KEIHODT_SBT " // 警報日時識別
        //+ " ,A_TAIOUBUNRUI_NM " // 対応分類名称
        //+ " ,A_SITEN_NM " // ブロック支店名称
        //+ " ,A_EIGYO_NM " // 県域支店名称
        //+ " ,A_SC_NM " // サービスセンタ名称
        //+ " ,A_BILL_NM " // ビル名称
        //+ " ,A_BLRANK_CD " // ビルランクＣＤ
        //+ " ,A_SISNKAI_CD1 " // 資産管理会社ＣＤ
        //+ " ,A_FLOOR_NM " // 設置フロア名称
        //+ " ,RTRIM(A_BILL_ID) AS BILL_ID" // ビルＩＤ
        //+ " ,A_MB_FLG " // Ｍ系・簡易ＲＥ識別フラグ
        //+ " ,A_KHAFU_DT " // 警報発生・復旧日時
        //+ " FROM "
        //+ " (SELECT "
        //// CWK2-0228 SI3 追加開始
        //+ " /*+ INDEX(E_KEIHOR E_KEIHOR_N4) INDEX(E_SITEN E_SITEN_N1) INDEX(E_EIGYO E_EIGYO_N1)"
        //+ " INDEX(E_SC E_SC_N1) INDEX(E_KIKIBILL E_KIKIBILL_N1) USE_NL(E_SITEN E_EIGYO E_SC E_KIKIBILL ) */ "
        //// CWK2-0228 SI3 追加終了
        //+ " DISTINCT "
        //+ " E_KEIHOR.A_HE_HU_FLG AS A_HE_HU_FLG " // 発生・復旧フラグ
        //+ " ,TO_CHAR(E_KEIHOR.A_KHAFU_DT, 'MM/DD HH24:MI') AS TO_CHAR_A_KHAFU_DT " // 警報発生・復旧日時
        //+ " ,NVL(E_KEIHOR.A_KEIHOU_NM, '" // 警報内容名称
        //+ StringUtil.rightPadding(PaddingCharConstants.DOUBLE_QUEST, PaddingCharConstants.DOUBLE_QUEST, 30)
        //+ "') AS A_KEIHOU_NM "
        //+ " ,E_KEIHOR.A_KEIHOUSBT_NM AS A_KEIHOUSBT_NM " // 警報種別名称
        //+ " ,E_KEIHOR.A_KEIHODT_SBT AS A_KEIHODT_SBT " // 警報日時識別
        //// CWK2-0205 PT2 修正開始
        ////+ " ,NVL(E_KEIHOR.A_TAIOUBUNRUI_NM, '" // 対応分類名称
        ////+ PaddingCharConstants.DOUBLE_HYPHEN
        ////+ "') AS A_TAIOUBUNRUI_NM "
        //+ ", CASE WHEN E_KEIHOR.A_TAIOUBUNRUI_CD IS NULL THEN NVL(E_KEIHOR.A_TAIOUBUNRUI_NM, '"
        //+ PaddingCharConstants.DOUBLE_HYPHEN
        //+ "') ELSE NVL(E_KEIHOR.A_TAIOUBUNRUI_NM, '"
        //+ StringUtil.rightPadding("", PaddingCharConstants.DOUBLE_QUEST, 30)
        //+ "') END A_TAIOUBUNRUI_NM"
        //// CWK2-0205 PT2 修正終了
        //+ " ,NVL(E_SITEN.A_SITEN_NM, '" // ブロック支店名称
        //+ StringUtil.rightPadding(PaddingCharConstants.DOUBLE_QUEST, PaddingCharConstants.DOUBLE_QUEST, 10)
        //+ "')AS A_SITEN_NM "
        //+ " ,NVL(E_EIGYO.A_EIGYO_NM, '" // 県域支店名称
        //+ StringUtil.rightPadding(PaddingCharConstants.DOUBLE_QUEST, PaddingCharConstants.DOUBLE_QUEST, 10)
        //+ "') AS A_EIGYO_NM "
        //+ " ,NVL(E_SC.A_SC_NM, '" // サービスセンタ名称
        //+ StringUtil.rightPadding(PaddingCharConstants.DOUBLE_QUEST, PaddingCharConstants.DOUBLE_QUEST, 20)
        //+ "') AS A_SC_NM"
        //+ " ,NVL(E_KIKIBILL.A_BILL_NM, '" // ビル名称
        //+ StringUtil.rightPadding(PaddingCharConstants.DOUBLE_QUEST, PaddingCharConstants.DOUBLE_QUEST, 24)
        //+ "') AS A_BILL_NM "
        //+ " ,E_KIKIBILL.A_BLRANK_CD AS A_BLRANK_CD " // ビルランクＣＤ
        //+ " ,E_KIKIBILL.A_SISNKAI_CD AS A_SISNKAI_CD1 " // 資産管理会社ＣＤ
        //+ " ,NVL(E_KEIHOR.A_FLOOR_NM, '" // 設置フロア名称
        //+ StringUtil.rightPadding(PaddingCharConstants.DOUBLE_QUEST, PaddingCharConstants.DOUBLE_QUEST, 10)
        //+ "') AS A_FLOOR_NM "
        //+ " ,E_KEIHOR.A_BILL_ID AS A_BILL_ID " // ビルＩＤ
        //+ " ,E_KEIHOR.A_KHAFU_DT AS A_KHAFU_DT " // 警報発生・復旧日時
        //+ " ,E_KEIHOR.A_MB_FLG AS A_MB_FLG " // Ｍ系・簡易ＲＥ識別フラグ
        //+ " FROM ((((  " // FROM句
        //+ " E_KEIHOR LEFT OUTER JOIN E_SITEN  " // エンティティ名：警報履歴 En ,ブロック支店 En
        //+ " ON E_KEIHOR.A_SITEN_CD = E_SITEN.A_SITEN_CD  " // ブロック支店ＣＤ
        //+ " AND E_SITEN.A_GENYOU_FLG = " // 現用フラグ
        //+ GenyouFlgConstants.FLAG_ON
        //+ ") "
        //+ " LEFT OUTER JOIN E_EIGYO " // エンティティ名 県域支店
        //+ " ON E_KEIHOR.A_EIGYO_CD = E_EIGYO.A_EIGYO_CD " // 県域支店ＣＤ
        //+ " AND E_EIGYO.A_GENYOU_FLG = " // 現用フラグ
        //+ GenyouFlgConstants.FLAG_ON
        //+ ") "
        //+ " LEFT OUTER JOIN E_SC  " // エンティティ名 サービスセンタ
        //+ " ON E_KEIHOR.A_SC_CD = E_SC.A_SC_CD " // サービスセンタＣＤ
        //+ " AND E_SC.A_GENYOU_FLG = " // 現用フラグ
        //+ GenyouFlgConstants.FLAG_ON
        //+ ") "
        //+ " LEFT OUTER JOIN E_KIKIBILL " // エンティティ名 ビル
        //+ " ON E_KEIHOR.A_BILL_ID = E_KIKIBILL.A_BILL_ID " // ビルＩＤ
        //+ " AND E_KIKIBILL.A_GENYOU_FLG = " // 現用フラグ
        //+ GenyouFlgConstants.FLAG_ON
        //+ ") "
        //+ " WHERE E_KEIHOR.A_SOTI_ID = ? " // WHERE句 警報履歴 En 監視装置ＩＤ
        //+ " AND E_KEIHOR.A_KEIHOU_CD = ? " // 警報履歴 En 警報内容ＣＤ
        //+ " AND E_KEIHOR.A_KEIHOUSBT_CD = ? " // 警報履歴 En 警報種別ＣＤ
        //+ " AND E_KEIHOR.A_KEIHO_SIBT_CD = ? " // 警報履歴 En 警報識別ＣＤ
        //+ " AND E_KEIHOR.A_KEIHO_SIST_CD = ? " // 警報履歴 En 警報識別詳細ＣＤ
        //+ " ORDER BY E_KEIHOR.A_KHAFU_DT DESC" // 警報発生・復旧日時
        //+ " ) WHERE ROWNUM <= 1 "; // ROWNUM

        "SELECT "
        + HINT
        + " E_KEIHOR.A_HE_HU_FLG AS A_HE_HU_FLG  , " // 発生・復旧フラグ
        //v2_2-15変更行
        //+ " TO_CHAR(E_KEIHOR.A_KHAFU_DT,'MM/DD HH24:MI') AS TO_CHAR_A_KHAFU_DT  , " // 警報発生・復旧日時
        + " TO_CHAR(E_KEIHOR.A_KHAFU_DT,'MM/DD HH24:MI:SS') AS TO_CHAR_A_KHAFU_DT  , " // 警報発生・復旧日時
        + " NVL(E_KEIHOR.A_KEIHOU_NM,' "
        + StringUtil.rightPadding(PaddingCharConstants.DOUBLE_QUEST, PaddingCharConstants.DOUBLE_QUEST, 30)
        + " ') AS A_KEIHOU_NM  , " // 警報内容名称
        + " E_KEIHOR.A_KEIHOUSBT_NM AS A_KEIHOUSBT_NM  , " // 警報種別名称
        + " E_KEIHOR.A_KEIHODT_SBT AS A_KEIHODT_SBT , " // 警報日時識別
        + " CASE WHEN E_KEIHOR.A_TAIOUBUNRUI_CD IS NULL THEN "
        + "   NVL(E_KEIHOR.A_TAIOUBUNRUI_NM,' "
        + PaddingCharConstants.DOUBLE_HYPHEN
        + " ') "
        + " ELSE "
        + "   NVL(E_KEIHOR.A_TAIOUBUNRUI_NM,' "
        + StringUtil.rightPadding("", PaddingCharConstants.DOUBLE_QUEST, 30)
        + " ') "
        + "   END "
        + " A_TAIOUBUNRUI_NM , " // 対応分類名称
        + " NVL(E_SITEN.A_SITEN_NM,   ' "
        + StringUtil.rightPadding(PaddingCharConstants.DOUBLE_QUEST, PaddingCharConstants.DOUBLE_QUEST, 10)
        + " ')AS A_SITEN_NM  , " // ブロック支店名称
        + " NVL(E_EIGYO.A_EIGYO_NM,   ' "
        + StringUtil.rightPadding(PaddingCharConstants.DOUBLE_QUEST, PaddingCharConstants.DOUBLE_QUEST, 10)
        + " ') AS A_EIGYO_NM  , " // 県域支店名称
        + " NVL(E_SC.A_SC_NM,   ' "
        + StringUtil.rightPadding(PaddingCharConstants.DOUBLE_QUEST, PaddingCharConstants.DOUBLE_QUEST, 20)
        + " ') AS A_SC_NM , " //サービスセンタ名称
        + " NVL(E_KIKIBILL.A_BILL_NM,   ' "
        + StringUtil.rightPadding(PaddingCharConstants.DOUBLE_QUEST, PaddingCharConstants.DOUBLE_QUEST, 24)
        + " ') AS A_BILL_NM  , " // ビル名称
        + " E_KIKIBILL.A_BLRANK_CD AS A_BLRANK_CD  , " // ビルランクＣＤ
        + " E_KIKIBILL.A_SISNKAI_CD AS A_SISNKAI_CD1  , " // 資産管理会社ＣＤ
        + " NVL(E_KEIHOR.A_FLOOR_NM,   ' "
        + StringUtil.rightPadding(PaddingCharConstants.DOUBLE_QUEST, PaddingCharConstants.DOUBLE_QUEST, 10)
        + " ') AS A_FLOOR_NM  , " // 設置フロア名称
        + " RTRIM(E_KEIHOR.A_BILL_ID) AS BILL_ID  , " // ビルＩＤ
        + " E_KEIHOR.A_KHAFU_DT AS A_KHAFU_DT  , " // 警報発生・復旧日時
        + " E_KEIHOR.A_MB_FLG AS A_MB_FLG " // Ｍ系・簡易ＲＥ識別フラグ
        + " FROM "
        + " E_KEIHOR, " // 警報履歴 En
        + " E_SITEN, " // ブロック支店 En
        + " E_EIGYO, " // 県域支店 En
        + " E_SC, " // サービスセンタ En
        + " E_KIKIBILL " // ビル En
        + " WHERE E_KEIHOR.A_KHAFU_DT = "
        + "  ( SELECT /*+ INDEX(E_KEIHOR E_KEIHOR_N4) */ MAX(A_KHAFU_DT) "
        + "   FROM E_KEIHOR "
        + "   where E_KEIHOR.A_SOTI_ID = ? " // WHERE句 警報履歴 En 監視装置ＩＤ
        + "   AND E_KEIHOR.A_KEIHOU_CD = ? " // 警報履歴 En 警報内容ＣＤ
        + "   AND E_KEIHOR.A_KEIHOUSBT_CD = ? " // 警報履歴 En 警報種別ＣＤ
        + "   AND E_KEIHOR.A_KEIHO_SIBT_CD = ? " // 警報履歴 En 警報識別ＣＤ
        + "   AND E_KEIHOR.A_KEIHO_SIST_CD = ? " // 警報履歴 En 警報識別詳細ＣＤ
        // 故障票2505 追加行
        + "   AND E_KEIHOR.A_KHAFU_DT >= TO_DATE(?, 'YYYY/MM/DD HH24:MI:SS')" // 警報履歴 En 警報発生・復旧日時
        + " ) "
        + " AND E_KEIHOR.A_SITEN_CD = E_SITEN.A_SITEN_CD(+) "
        + " AND E_SITEN.A_GENYOU_FLG = " // 現用フラグ
        + GenyouFlgConstants.FLAG_ON
        + " AND E_KEIHOR.A_EIGYO_CD = E_EIGYO.A_EIGYO_CD(+) "
        + " AND E_EIGYO.A_GENYOU_FLG = " // 現用フラグ
        + GenyouFlgConstants.FLAG_ON
        + " AND E_KEIHOR.A_SC_CD = E_SC.A_SC_CD(+) "
        + " AND E_SC.A_GENYOU_FLG = " // 現用フラグ
        + GenyouFlgConstants.FLAG_ON
        + " AND E_KEIHOR.A_BILL_ID = E_KIKIBILL.A_BILL_ID(+) "
        + " AND E_KIKIBILL.A_GENYOU_FLG = " // 現用フラグ
        + GenyouFlgConstants.FLAG_ON
        + " AND E_KEIHOR.A_SOTI_ID = ? " // 警報履歴 En 監視装置ＩＤ
        + " AND E_KEIHOR.A_KEIHOU_CD = ? " // 警報履歴 En 警報内容ＣＤ
        + " AND E_KEIHOR.A_KEIHOUSBT_CD = ? " // 警報履歴 En 警報種別ＣＤ
        + " AND E_KEIHOR.A_KEIHO_SIBT_CD = ? " // 警報履歴 En 警報識別ＣＤ
        + " AND E_KEIHOR.A_KEIHO_SIST_CD = ? "; // 警報履歴 En 警報識別詳細ＣＤ
        // CWK2-0177 MA 修正終了

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public KeihorGetDAO(String userId) {
        super(FUNCTION_NAME, userId);
    }

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return SQL 実行するSQL
     */
    protected String createSql(IBusinessObject bo) {
        return SELECT_SQL;
    }

    /**
     * <p>[概 要] SQLのパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ps パラメタを設定するプリペアドステートメント
     * @param bo ビジネスオブジェクト
     * @return パラメタが設定されたプリペアドステートメント
     * @throws SQLException データベースアクセスエラーが発生した場合
      */
    protected PreparedStatement setParameter(PreparedStatement ps,
                    IBusinessObject bo) throws SQLException {

        ManyAlarmMaskIFBO paramBO = (ManyAlarmMaskIFBO) bo;
        int index = 0;

        // 監視装置ＩＤ
        ps.setString(++index, paramBO.getSotiId());
        // 警報内容ＣＤ
        ps.setInt(++index, paramBO.getKeihouCd());
        // 警報種別ＣＤ
        ps.setInt(++index, paramBO.getKeihousbtCd());
        // 警報識別ＣＤ
        ps.setInt(++index, paramBO.getKeihoSibtCd());
        // 警報識別詳細ＣＤ
        ps.setInt(++index, paramBO.getKeihoSistCd());
        // 故障票2505 追加行
        // 警報発生・復旧日時
        ps.setString(++index, paramBO.getKhafuDt());
        // CWK2-0177 MA 追加開始
        // 監視装置ＩＤ
        ps.setString(++index, paramBO.getSotiId());
        // 警報内容ＣＤ
        ps.setInt(++index, paramBO.getKeihouCd());
        // 警報種別ＣＤ
        ps.setInt(++index, paramBO.getKeihousbtCd());
        // 警報識別ＣＤ
        ps.setInt(++index, paramBO.getKeihoSibtCd());
        // 警報識別詳細ＣＤ
        ps.setInt(++index, paramBO.getKeihoSistCd());
        // CWK2-0177 MA 追加終了
        return ps;
    }

    /**
     * <p>[概 要] SQL実行結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rs 実行結果
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected List getResult(ResultSet rs) throws SQLException {
        // 結果格納(返信)用Collection
        List lst = new ArrayList();
        if (rs.next()) {
            ManyAlarmMaskListBO record = new ManyAlarmMaskListBO();
            ResultSetWrap wrap = new ResultSetWrap(rs);

            // 発生・復旧フラグ
            record.setHeHuFlg(rs.getBigDecimal("A_HE_HU_FLG").intValue());
            // 警報発生・復旧日時
            record.setKhafuDt(rs.getString("TO_CHAR_A_KHAFU_DT"));
            // 警報内容名称
            record.setKeihouNm(rs.getString("A_KEIHOU_NM"));
            // 警報種別名称
            record.setKeihousbtNm(rs.getString("A_KEIHOUSBT_NM"));
            // 警報日時識別
            record.setKeihodtSbt(rs.getBigDecimal("A_KEIHODT_SBT").intValue());
            // 対応分類名称
            record.setTaioubunruiNm(rs.getString("A_TAIOUBUNRUI_NM"));
            // ブロック支店名称
            record.setSitenNm(rs.getString("A_SITEN_NM"));
            // 県域支店名称
            record.setEigyoNm(rs.getString("A_EIGYO_NM"));
            // サービスセンタ名称
            record.setScNm(rs.getString("A_SC_NM"));
            // ビル名称
            record.setBillNm(rs.getString("A_BILL_NM"));
            // ビルランクＣＤ
            record.setBlrankCd(wrap.getIntNull("A_BLRANK_CD"));
            // 資産管理会社ＣＤ
            record.setBillSisnkaiCd(wrap.getIntNull("A_SISNKAI_CD1"));
            // 設置フロア名称
            record.setFloorNm(rs.getString("A_FLOOR_NM"));
            // ビルＩＤ
            record.setBilId(rs.getString("BILL_ID"));
            // Ｍ系・簡易ＲＥ識別フラグ
            record.setMbFlg(rs.getBigDecimal("A_MB_FLG").intValue());

            lst.add(record);
        }
        return lst;
    }
}

/*
 * $Log: KeihorGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
