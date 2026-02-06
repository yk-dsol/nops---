package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.alarmanalyze.alarmanalyzeentry;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
//v2_2-22削除開始
//import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
//v2_2-22削除終了
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.PreparedStatementWrap;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
//v2_2-22削除開始
//import jp.co.ntt_f.ops.message.eis.node.CheckInfoExtrEndNoticeBO;
//v2_2-22削除終了
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

//v2_2-22変更開始
import jp.co.ntt_f.ops.common.constants.HeHuFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihoSibtCdConstants;
import jp.co.ntt_f.ops.common.constants.KeihouSbtCdConstants;
//v2_2-22変更終了
//CW22-7010SI追加開始
import java.text.SimpleDateFormat;
import jp.co.ntt_f.ops.common.constants.OracleDataFormatConstants;
//CW22-7010SI追加終了

/**
 * <p>[概 要] 診断情報発生中警報取得処理クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/12/26 v2_2-22 変更</p>
 * <p>[履 歴] 2007/02/06 CW22-7010SI バグ修正</p>
 * <p>[履 歴] 2007/02/08 CW22-7011SI バグ修正</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伴 宏瑛
 * @author 2006/12/26 田中 壮一 v2_2-22 変更
 * @author 2007/02/06 田中 壮一 CW22-7010SI バグ修正
 * @author 2007/02/08 田中 壮一 CW22-7011SI バグ修正
 */
public final class CheckInfoUdgenAlarmGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CheckInfoUdgenAlarmGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "診断情報発生中警報取得処理";

    /**
     * ヒント句です。
     */
    //v2_2-22変更開始
    //private static final String HINT = DBUtil.createSelHint("", "CheckInfoUdgenAlarmGetDAO");
    private static final String HINT = DBUtil.createSelHint("INDEX(KH E_KEIHOR_N8)", "CheckInfoUdgenAlarmGetDAO");
    //v2_2-22変更終了

    /**
     * 検索用の SQL 文です。
     */
    private static final String SELECT_SQL =
    //v2_2-22変更開始
    //SQL修正
    // "select " + HINT
    //     + " KH.A_SITEN_CD"              // ブロック支店ＣＤ
    //     + ", KH.A_EIGYO_CD"             // 県域支店ＣＤ
    //     + ", KH.A_SC_CD"                // サービスセンタＣＤ
    //     + ", KH.A_KEIHO_ID"             // 警報ＩＤ
    //     + ", SO.A_SISNKAI_CD"           // 資産管理会社ＣＤ（装置）
    //     + ", KH.A_SINSETU_FLG"          // 新設中試験モードフラグ
    //     + ", KH.A_KEIHO_SIBT_CD"        // 警報識別ＣＤ
    //     + ", KH.A_KEIHO_SIST_CD"        // 警報識別詳細ＣＤ
    //     + ", KH.A_KEIHOUSBT_CD"         // 警報種別ＣＤ
    //     + ", KH.A_KEIHOU_CD"            // 警報内容ＣＤ
    //     + ", KH.A_TIKITANSISBT_CD"      // 地気端子種別ＣＤ
    // + " from"
    //     + " E_KEIHO KH"                 // 発生中警報Ｅ
    // + " inner join E_SOTI SO"           // 監視装置Ｅ
    // + " on"
    //     + " KH.A_SOTI_ID = SO.A_SOTI_ID"
    // + " where"
    //     + " KH.A_BILL_ID = ? and"       // ビルＩＤ
    //     + " KH.A_SOTI_ID = ? and"       // 監視装置ＩＤ
    //     + " KH.A_SHINDAN_G = ? and"     // 診断グループ識別
    //     + " SO.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON;
        "select " + HINT
        + " KH.A_SITEN_CD"              // ブロック支店ＣＤ
        + ", KH.A_EIGYO_CD"             // 県域支店ＣＤ
        + ", KH.A_SC_CD"                // サービスセンタＣＤ
        + ", KH.A_KEIHO_ID"             // 警報ＩＤ
        + ", KH.A_SISNKAI_SO_CD"        // 資産管理会社ＣＤ（装置）
        + ", KH.A_SINSETU_FLG"          // 新設中試験モードフラグ
        + ", KH.A_KEIHO_SIBT_CD"        // 警報識別ＣＤ
        + ", KH.A_KEIHO_SIST_CD"        // 警報識別詳細ＣＤ
        + ", KH.A_KEIHOUSBT_CD"         // 警報種別ＣＤ
        + ", KH.A_KEIHOU_CD"            // 警報内容ＣＤ
        + ", KH.A_TIKITANSISBT_CD"      // 地気端子種別ＣＤ
        + ", KH.A_BILL_ID"              // *ビルＩＤ
        + ", KH.A_SOTI_ID"              // *監視装置ＩＤ
        + ", KH.A_SHINDAN_G"            // *診断グループ識別
    + " from"
        + " E_KEIHOR KH"                // 警報履歴Ｅ
    + " where "
        + "KH.A_SOTI_ID = ?"            // 監視装置ＩＤ
        + " AND "
        + "(KH.A_SHINDAN_G = ?"         // 診断グループ識別
        + " OR "
        + " KH.A_SHINDAN_G IS NULL)"
        + " AND "
        + "KH.A_HE_HU_FLG = " + HeHuFlgConstants.GENERATING  // 発生・復旧フラグ
        + " AND "
        + "KH.A_KEIHOUSBT_CD <= " + KeihouSbtCdConstants.ST  // 警報種別ＣＤ
        + " AND "
        + "KH.A_KEIHOUSBT_CD <> " + KeihouSbtCdConstants.COMM_TROUBLE // 警報種別ＣＤ
        + " AND "
        + "KH.A_KEIHO_SIBT_CD = " + KeihoSibtCdConstants.CHANGE_GROUND // 警報識別ＣＤ
        + " AND "
        //CW22-7010SI修正開始
        //+ "KH.A_KHAFU_DT >= ? ";        // 警報発生・復旧日時
        + "KH.A_KHAFU_DT >= TO_DATE(? , '"
              + OracleDataFormatConstants.ORACLE_DATE_FORMAT_FOR_TIMESTAMP + "') ";
                                          //  警報発生・復旧日時
        //CW22-7010SI修正終了
    //v2_2-22変更終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public CheckInfoUdgenAlarmGetDAO(String newUserId) {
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
    protected PreparedStatement setParameter(
                PreparedStatement ps, IBusinessObject bo) throws SQLException {

        PreparedStatementWrap psw = new PreparedStatementWrap(ps);

        //v2_2-22変更開始
        //CheckInfoExtrEndNoticeBO checkInfoExtrEndNoticeBO = (CheckInfoExtrEndNoticeBO)bo;
        //psw.setString(1, checkInfoExtrEndNoticeBO.getBillId().getValue());
        //psw.setString(2, checkInfoExtrEndNoticeBO.getSotiId().getValue());
        //psw.setString(3, checkInfoExtrEndNoticeBO.getShindanG().getValue());
        //パラメータを受取用ＢＯを変更
        CheckInfoUdgenAlarmSelectBO checkInfoUdgenAlarmSelectBO = (CheckInfoUdgenAlarmSelectBO)bo;
        // 1:監視装置ＩＤ
        psw.setString(1, checkInfoUdgenAlarmSelectBO.getSotiId().getValue());
        // 2:診断グループ識別
        psw.setString(2, checkInfoUdgenAlarmSelectBO.getShindanG().getValue());
        // 3:警報発生・復旧日時
        //CW22-7010SI修正開始
        //psw.setTimestamp(3, checkInfoUdgenAlarmSelectBO.getKhatuDt());
        //CW22-7011SI修正開始
        //psw.setString(3, new SimpleDateFormat("yyyyMMddhhmmss")
        //                      .format(checkInfoUdgenAlarmSelectBO.getKhatuDt()));
        psw.setString(3, new SimpleDateFormat("yyyyMMddHHmmss")
                .format(checkInfoUdgenAlarmSelectBO.getKhatuDt()));
        //CW22-7011SI修正終了
        //CW22-7010SI修正終了
        //v2_2-22変更終了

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
            CheckInfoUdgenAlarmGetBO row = new CheckInfoUdgenAlarmGetBO();

            row.setSitenCd(rsW.getInt("A_SITEN_CD"));
            row.setEigyoCd(rsW.getInt("A_EIGYO_CD"));
            row.setScCd(rsW.getInt("A_SC_CD"));
            row.setKeihoId(rsW.getLong("A_KEIHO_ID"));
            //v2_2-22変更開始
            //row.setSSisnkaiCd(rsW.getInt("A_SISNKAI_CD"));
            row.setSSisnkaiCd(rsW.getInt("A_SISNKAI_SO_CD"));
            //v2_2-22変更終了
            row.setSinsetuFlg(rsW.getInt("A_SINSETU_FLG"));
            row.setKeihoSibtCd(rsW.getInt("A_KEIHO_SIBT_CD"));
            row.setKeihoSistCd(rsW.getInt("A_KEIHO_SIST_CD"));
            row.setKeihousbtCd(rsW.getInt("A_KEIHOUSBT_CD"));
            row.setKeihouCd(rsW.getInt("A_KEIHOU_CD"));
            row.setTikitansisbtCd(rsW.getInt("A_TIKITANSISBT_CD"));

            //v2_2-22追加開始
            row.setBillId(rsW.getString("A_BILL_ID"));     // ビルID
            row.setSotiId(rsW.getString("A_SOTI_ID"));     // 装置ID
            row.setShindanG(rsW.getString("A_SHINDAN_G")); // 診断グループ識別
            //v2_2-22追加終了

            lst.add(row);
        }

        return lst;
    }

}

/*
 * $Log: CheckInfoUdgenAlarmGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
