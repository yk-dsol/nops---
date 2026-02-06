package jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.msgctrl.substrttrbl;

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
 * <p>[概 要] センタ接続装置情報検索クラスです。</p>
 * <p>[詳 細] 検索キー(検索キー(センタ接続装置ＩＤ:centerDivId)です。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2005/11/11 CWK2-0116 対応。
 *            2006/02/07 CWK2-0046 SI3 対応。
 *            2008/01/08 v3_2-35 変更</p>
 * <p>Copyright(c) 2005,2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鈴木 大介
 * @author 2008/01/08 李 哲換 v3_2-35 変更
 */
final class SubstrtTrblEquipSelectDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SubstrtTrblEquipSelectDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "センタ接続装置情報取得処理";

    /**
     * ヒント句です。
     */
    //v3_2-35  修正行
    //private static final String HINT = DBUtil.createSelHint("USE_NL(E_CENTER E_KIKIBILL)", "SubstrtTrblEquipSelectDAO");
    private static final String HINT = DBUtil.createSelHint("", "SubstrtTrblEquipSelectDAO");
    //v3_2-35 追加開始
    /**
     * ヒント句１です。
     */
    private static final String HINT1 = DBUtil.createSelHint("LEADING(E_CENTER_DIV) "
           + "INDEX(E_CENTER_DIV E_CENTER_DIV_N1) "
           + "INDEX(E_STFOOR E_STFOOR_P) "
           + "INDEX(E_SISNJGSH E_SISNJGSH_N1) "
           + "INDEX(E_SISNKAI E_SISNKAI_N2) "
           + "USE_NL(E_STFOOR E_SISNJGSH E_SISNKAI) ", "");
    //v3_2-35 追加開始
    /**
     * 検索用の SQL 文です。
     */
    private static final String SELECT_SQL =

        " SELECT " + HINT
        + "       E_CENTER.A_CENTER_DIV_RID,"                     // センタ接続装置履歴ＩＤ
        + "       E_CENTER.A_CENTER_DIV_ID,"                      // センタ接続装置ＩＤ
        + "       E_CENTER.A_FLOOR_CD,"                           // 設置フロアＣＤ
        + "       E_CENTER.A_FLOOR_NM,"                           // 設置フロア名称
        //v3_2-35 削除開始
        //+ "       E_CENTER.A_TAIOUBUNRUI_CD,"                     // 対応分類ＣＤ
        //+ "       E_CENTER.A_TAIOUBUNRUI_NM,"                     // 対応分類名称
        //v3_2-35 削除終了
        + "       E_CENTER.A_SISNKAI_CD,"                         // 資産管理会社ＣＤ（接続装置）
        + "       E_CENTER.A_SISNKAI_RID,"                        // 資産管理会社履歴ＩＤ（接続装置）
        + "       E_CENTER.A_SISNJGHB_CD,"                        // 資産管理事業本部ＣＤ
        + "       E_CENTER.A_SISNJGBU_CD,"                        // 資産管理事業部ＣＤ
        + "       E_CENTER.A_SISNJGSH_CD,"                        // 資産管理事業所ＣＤ
        + "       E_CENTER.A_SISNJGSH_RID,"                       // 資産管理事業所履歴ＩＤ
        + "       E_KIKIBILL.A_BILL_RID,"                         // ビル履歴ＩＤ
        + "       E_KIKIBILL.A_BILL_ID,"                          // ビルＩＤ
        //v3_2-35 追加行
        + "       E_KIKIBILL.A_SISNKAI_CD AS BILL_SISNKAI_CD,"    // 資産管理会社ＣＤ（ビル）
        + "       E_KIKIBILL.A_SITEN_CD,"                         // ブロック支店ＣＤ
        + "       E_KIKIBILL.A_SITEN_RID,"                        // ブロック支店履歴ＩＤ
        + "       E_KIKIBILL.A_EIGYO_CD,"                         // 県域支店ＣＤ
        + "       E_KIKIBILL.A_EIGYO_RID,"                        // 県域支店履歴ＩＤ
        + "       E_KIKIBILL.A_SC_CD,"                            // サービスセンタＣＤ
        + "       E_KIKIBILL.A_SC_RID,"                           // サービスセンタ履歴ＩＤ
        + "       E_KIKIBILL.A_SISNKAI_RID AS A_SISNKAI_BK_RID,"  // 資産管理会社履歴ＩＤ（ビル）
        + "       E_KIKIBILL.A_BLRANK_CD"                         // ビルランクＣＤ
        //v3_2-35 修正開始
        //+ "  FROM (SELECT /*+ INDEX(E_SISNKAI E_SISNKAI_N1) INDEX(E_SISNJGSH E_SISNJGSH_N1)"
        //+ "               INDEX(E_TAIO_BUNRUI E_TAIO_BUNRUI_P) INDEX(E_STFOOR E_STFOOR_P)"
        //+ "               INDEX(E_CENTER_DIV E_CENTER_DIV_N1)"
        //+ "               USE_NL(E_SISNKAI E_SISNJGSH E_TAIO_BUNRUI E_STFOOR E_CENTER_DIV) */"
        + "  FROM (SELECT " + HINT1
        //v3_2-35 修正終了
        + "               E_CENTER_DIV.A_CENTER_DIV_RID,"
        + "               E_CENTER_DIV.A_CENTER_DIV_ID,"
        + "               E_CENTER_DIV.A_BILL_ID,"
        + "               E_CENTER_DIV.A_FLOOR_CD,"
        + "               E_STFOOR.A_FLOOR_NM,"
        //v3_2-35 削除開始
        //+ "               E_CENTER_DIV.A_TAIOUBUNRUI_CD,"
        //+ "               E_TAIO_BUNRUI.A_TAIOUBUNRUI_NM,"
        //v3_2-35 削除終了
        + "               E_CENTER_DIV.A_SISNKAI_CD,"
        + "               E_SISNKAI.A_SISNKAI_RID,"
        + "               E_CENTER_DIV.A_SISNJGHB_CD,"
        + "               E_CENTER_DIV.A_SISNJGBU_CD,"
        + "               E_CENTER_DIV.A_SISNJGSH_CD,"
        + "               E_SISNJGSH.A_SISNJGSH_RID"
        + "          FROM E_CENTER_DIV,"
        + "               E_STFOOR,"
        //v3_2-35 削除行
        //+ "               E_TAIO_BUNRUI,"
        + "               E_SISNJGSH,"
        + "               E_SISNKAI"
        + "         WHERE E_CENTER_DIV.A_CENTER_DIV_ID = ?"
        + "           AND E_CENTER_DIV.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON
        + "           AND E_SISNJGSH.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON
        + "           AND E_SISNKAI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON
        + "           AND E_CENTER_DIV.A_FLOOR_CD = E_STFOOR.A_FLOOR_CD"
        //v3_2-35 削除行
        //+ "           AND E_CENTER_DIV.A_TAIOUBUNRUI_CD = E_TAIO_BUNRUI.A_TAIOUBUNRUI_CD(+)"
        + "           AND E_CENTER_DIV.A_SISNJGSH_CD = E_SISNJGSH.A_SISNJGSH_CD"
        + "           AND E_CENTER_DIV.A_SISNKAI_CD = E_SISNKAI.A_SISNKAI_CD) E_CENTER,"
        + "       (SELECT /*+ INDEX(E_SC E_SC_N1) INDEX(E_SISNKAI E_SISNKAI_N1) INDEX(E_EIGYO E_EIGYO_N1)"
        + "               INDEX(E_SITEN E_SITEN_N1) INDEX(E_CENTER_DIV E_CENTER_DIV_N4)"
        + "               INDEX(E_KIKIBILL E_KIKIBILL_N8)"
        + "               USE_NL(E_KIKIBILL E_CENTER_DIV E_SITEN E_EIGYO E_SC E_SISNKAI) */"
        + "               E_KIKIBILL.A_BILL_RID,"
        + "               E_KIKIBILL.A_BILL_ID,"
        + "               E_KIKIBILL.A_SITEN_CD,"
        + "               E_SITEN.A_SITEN_RID,"
        + "               E_KIKIBILL.A_EIGYO_CD,"
        + "               E_EIGYO.A_EIGYO_RID,"
        + "               E_KIKIBILL.A_SC_CD,"
        + "               E_SC.A_SC_RID,"
        + "               E_KIKIBILL.A_SISNKAI_CD,"
        + "               E_SISNKAI.A_SISNKAI_RID,"
        + "               E_KIKIBILL.A_BLRANK_CD"
        + "          FROM E_KIKIBILL,"
        + "               E_CENTER_DIV,"
        + "               E_SITEN,"
        + "               E_EIGYO,"
        + "               E_SC,"
        + "               E_SISNKAI"
        + "         WHERE E_CENTER_DIV.A_CENTER_DIV_ID = ?"
        + "           AND E_CENTER_DIV.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON
        + "           AND E_KIKIBILL.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON
        + "           AND E_SITEN.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON
        + "           AND E_EIGYO.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON
        + "           AND E_SC.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON
        + "           AND E_SISNKAI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON
        + "           AND E_CENTER_DIV.A_BILL_ID = E_KIKIBILL.A_BILL_ID"
        + "           AND E_KIKIBILL.A_SITEN_CD = E_SITEN.A_SITEN_CD"
        + "           AND E_KIKIBILL.A_EIGYO_CD = E_EIGYO.A_EIGYO_CD"
        + "           AND E_KIKIBILL.A_SC_CD = E_SC.A_SC_CD"
        + "           AND E_KIKIBILL.A_SISNKAI_CD = E_SISNKAI.A_SISNKAI_CD) E_KIKIBILL";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public SubstrtTrblEquipSelectDAO(String newUserId) {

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

        SubstrtTrblEquipSelectBO selectBO = (SubstrtTrblEquipSelectBO)bo;

        ps.setString(1, selectBO.getCenterDivId().getValue());
        ps.setString(2, selectBO.getCenterDivId().getValue());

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
            SubstrtTrblEquipSelectBO row = new SubstrtTrblEquipSelectBO();

            // センタ接続装置情報
            row.setCenterDivRid(rsW.getLong("A_CENTER_DIV_RID"));        // センタ接続装置履歴IDに[センタ接続装置・センタ接続装置履歴ID]を格納します。
            row.setFloorCd(rsW.getShortNull("A_FLOOR_CD"));              // 設置フロアCDに[センタ接続装置・設置フロアCD]を格納します。を格納します。
            row.setFloorNm(rsW.getString("A_FLOOR_NM"));                 // 設置フロア名称に[設置フロア・設置フロア名称]を格納します。
            //v3_2-35 削除開始
            //row.setTaioubunruiCd(rsW.getShortNull("A_TAIOUBUNRUI_CD"));  // 対応分類CDに[センタ接続装置・対応分類CD]を格納します。
            //row.setTaioubunruiNm(rsW.getString("A_TAIOUBUNRUI_NM"));     // 対応分類名称に[対応分類・対応分類名称]を格納します。
            //v3_2-35 削除終了
            row.setSisnkaiCd(rsW.getShortNull("A_SISNKAI_CD"));          // 資産管理会社CDに[センタ接続装置・資産管理会社CD]を格納します。
            row.setSisnkaiRid(rsW.getLongNull("A_SISNKAI_RID"));         // 資産管理会社履歴ID(センタ接続装置)に[センタ接続装置・資産管理会社CD]で
                                                                         //   結合した[資産管理会社・資産管理会社履歴ID]を格納します。
            row.setSisnjghbCd(rsW.getShortNull("A_SISNJGHB_CD"));        // 資産管理事業本部CDに[センタ接続装置・資産管理事業本部CD]を格納します。
            row.setSisnjgbuCd(rsW.getShortNull("A_SISNJGBU_CD"));        // 資産管理事業部CDに[センタ接続装置・資産管理事業部CD]を格納します。
            row.setSisnjgshCd(rsW.getIntNull("A_SISNJGSH_CD"));        // 資産管理事務所CDに[センタ接続装置・資産管理事務所CD]を格納します。
            row.setSisnjgshRid(rsW.getLongNull("A_SISNJGSH_RID"));       // 資産管理事務所履歴IDに[資産管理事務所・資産管理事務所履歴ID]を格納します。
            row.setBillRid(rsW.getLongNull("A_BILL_RID"));               // ビル履歴IDに[ビル・ビル履歴ID]を格納します。
            row.setBillId(rsW.getString("A_BILL_ID"));                   // ビルIDに[ビル・ビルID]を格納します。
            //v3_2-35 追加行
            row.setSisnkaiBillCd(rsW.getShortNull("BILL_SISNKAI_CD"));        // 資産管理会社ＣＤ（ビル）
            row.setSitenCd(rsW.getShortNull("A_SITEN_CD"));              // ブロック支店CDに[ビル・ブロック支店CD]を格納します。
            row.setSitenRid(rsW.getLongNull("A_SITEN_RID"));             // ブロック支店履歴IDに[ブロック支店・ブロック支店履歴ID]を格納します。
            row.setEigyoCd(rsW.getShortNull("A_EIGYO_CD"));              // 県域支店CDに[ビル・県域支店CD]を格納します。
            row.setEigyoRid(rsW.getLongNull("A_EIGYO_RID"));             // 県域支店履歴IDに[県域支店・県域支店履歴ID]を格納します。
            row.setScCd(rsW.getShortNull("A_SC_CD"));                    // サービスセンタCDに[ビル・サービスセンタCD]を格納します。
            row.setScRid(rsW.getLongNull("A_SC_RID"));                   // サービスセンタ履歴IDに[サービスセンタ・サービスセンタ履歴ID]を格納します。
            row.setSisnkaiBkRid(rsW.getLongNull("A_SISNKAI_BK_RID"));    // 資産管理会社履歴ID（ビル）に[ビル・資産管理会社CD]で
                                                                         //   結合した[資産管理会社・資産管理会社履歴ID]を格納します。
            row.setBlrankCd(rsW.getByteNull("A_BLRANK_CD"));             // ビルランクCDに[ビル・ビルランクCD]を格納します。

            row.setSotiId(rsW.getString("A_CENTER_DIV_ID"));             // 監視装置IDに[センタ接続装置・センタ接続装置ID]を格納します。
            row.setKsouchiRid(rsW.getLong("A_CENTER_DIV_RID"));          // 監視装置履歴IDに[センタ接続装置・センタ接続装置履歴ID]を格納します。

            // 格納したセンタ接続装置情報をリストに格納します。
            lst.add(row);
        }

        return lst;
    }

}

/*
 * $Log: SubstrtTrblEquipSelectDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
