package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.macroalarmmaking.macroalarmmaking;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

// CWK2-0043 PT2 追加行
import jp.co.ntt_f.ops.base.message.eis.items.common.CenterDivId;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.PreparedStatementWrap;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.ntt_f.ops.message.eis.node.group.GroundAlarmInfoBO;
import jp.co.ntt_f.ops.message.eis.node.items.AutoDevFlg;
//v3_2-35 削除行
//import jp.co.ntt_f.ops.message.eis.node.items.AutoTaioFlg;
import jp.co.ntt_f.ops.message.eis.node.items.BillId;
import jp.co.ntt_f.ops.message.eis.node.items.BillRid;
import jp.co.ntt_f.ops.message.eis.node.items.BlrankCd;
import jp.co.ntt_f.ops.message.eis.node.items.EigyoCd;
import jp.co.ntt_f.ops.message.eis.node.items.EigyoRid;
import jp.co.ntt_f.ops.message.eis.node.items.FloorCd;
import jp.co.ntt_f.ops.message.eis.node.items.FloorNm;
import jp.co.ntt_f.ops.message.eis.node.items.KeihoMskFlg;
import jp.co.ntt_f.ops.message.eis.node.items.KeihouCd;
import jp.co.ntt_f.ops.message.eis.node.items.KeihouNm;
import jp.co.ntt_f.ops.message.eis.node.items.KeihouSbtCd;
import jp.co.ntt_f.ops.message.eis.node.items.KeihouSbtNm;
import jp.co.ntt_f.ops.message.eis.node.items.KsouchiRid;
import jp.co.ntt_f.ops.message.eis.node.items.ScCd;
import jp.co.ntt_f.ops.message.eis.node.items.ScRid;
import jp.co.ntt_f.ops.message.eis.node.items.SinsetuFlg;
import jp.co.ntt_f.ops.message.eis.node.items.SisnjgbuCd;
import jp.co.ntt_f.ops.message.eis.node.items.SisnjghbCd;
import jp.co.ntt_f.ops.message.eis.node.items.SisnjgshCd;
import jp.co.ntt_f.ops.message.eis.node.items.SisnjgshRid;
import jp.co.ntt_f.ops.message.eis.node.items.SisnkaiCd;
import jp.co.ntt_f.ops.message.eis.node.items.SisnkaiRid;
import jp.co.ntt_f.ops.message.eis.node.items.SitenCd;
import jp.co.ntt_f.ops.message.eis.node.items.SitenRid;
import jp.co.ntt_f.ops.message.eis.node.items.SotiId;
//v3_2-35 削除開始
//import jp.co.ntt_f.ops.message.eis.node.items.TaioubunruiCd;
//import jp.co.ntt_f.ops.message.eis.node.items.TaioubunruiNm;
//v3_2-35 削除終了
import jp.co.ntt_f.ops.message.eis.node.items.TidenMskFlg;
import jp.co.ntt_f.ops.message.eis.node.items.UnitSu;
// CWK2-0043 PT2 追加行
import jp.co.ntt_f.ops.message.eis.node.items.XferId;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] マクロ警報情報取得処理クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/07/09 CWK2-0043 PT2 対応。</p>
 *            2008/01/10 v3_2-16,35 変更。</p>
 * <p>Copyright(c) 2005, 2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 榎本 只広
 * @author 2006/07/09 鈴木 加奈 CWK2-0043 PT2 バグ修正
 * @author 2008/01/09 李 哲換 v3_2-16,35 変更
 */
final class MacroKeihoGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MacroKeihoGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "マクロ警報情報取得処理";

    /**
     * ヒント句です。
     */
    //v3_2-35 修正開始
    //private static final String HINT = DBUtil.createSelHint("", "MacroKeihoGetDAO");
    private static final String HINT = DBUtil.createSelHint(
            "LEADING(E_MACRO_KEIHO) "
            + "INDEX(E_MACRO_KEIHO E_MACRO_KEIHO_P) "
            + "INDEX(E_KEIHOUSBT E_KEIHOUSBT_P) "
            + "INDEX(E_KEIHOU_NAIYO E_KEIHOU_NAIYO_P) "
            + "INDEX(E_XFER E_XFER_N2) "
            + "INDEX(E_SOTI E_SOTI_N1) "
            + "INDEX(E_SITEN E_SITEN_N1) "
            + "INDEX(E_EIGYO E_EIGYO_N1) "
            + "INDEX(E_SC E_SC_N1) "
            + "INDEX(E_KIKIBILL E_KIKIBILL_N1) "
            + "INDEX(BILL_SISNKAI E_SISNKAI_N1) "
            + "INDEX(SOTI_SISNKAI E_SISNKAI_N1) "
            + "INDEX(SOTI_SISNJGSH E_SISNJGSH_N1) "
            + "INDEX(E_STFOOR E_STFOOR_P) "
            + "USE_NL(E_KEIHOUSBT E_KEIHOU_NAIYO E_XFER E_SOTI E_SITEN E_EIGYO "
            + "E_SC E_KIKIBILL BILL_SISNKAI SOTI_SISNKAI SOTI_SISNJGSH E_STFOOR)", "MacroKeihoGetDAO");
    //v3_2-35 修正終了
    /**
     * 検索用の SQL 文です。
     */
    private static final String SELECT_SQL =

        " SELECT" + HINT
        // マクロ警報
        + "  E_MACRO_KEIHO.A_MACRO_KEIHO_ID,"
        + "  E_MACRO_KEIHO.A_BILL_ID,"
        + "  E_MACRO_KEIHO.A_SOTI_ID,"
        + "  E_MACRO_KEIHO.A_KEIHOU_CD,"
        + "  E_MACRO_KEIHO.A_KEIHOUSBT_CD,"
        //v3_2-35 削除行
        //+ "  E_MACRO_KEIHO.A_TAIOUBUNRUI_CD,"
        + "  E_MACRO_KEIHO.A_TIDENMSK_FLG,"
        + "  E_MACRO_KEIHO.A_KEIHO_MSK_FLG,"
        + "  E_MACRO_KEIHO.A_AUTO_DELIV_FLG,"
        //v3_2-16 削除行
        //+ "  E_MACRO_KEIHO.A_AUTO_TAIO_FLG,"
        // 警報種別
        + "  E_KEIHOUSBT.A_KEIHOUSBT_NM,"
        // 警報内容
        + "  E_KEIHOU_NAIYO.A_KEIHOU_NM,"
        //v3_2-35 削除行
        // 対応分類
        //+ "  E_TAIO_BUNRUI.A_TAIOUBUNRUI_NM,"
        // CWK2-0043 PT2 追加開始
        // 情報転送装置
        + "  E_XFER.A_CENTER_DIV_ID,"
        // CWK2-0043 PT2 追加終了
        // 監視装置
        // CWK2-0043 PT2 追加開始
        + "  E_SOTI.A_XFER_ID,"
        // CWK2-0043 PT2 追加終了
        + "  E_SOTI.A_KSOUCHI_RID,"
        + "  E_SOTI.A_SITEN_CD,"
        + "  E_SOTI.A_EIGYO_CD,"
        + "  E_SOTI.A_SC_CD,"
        + "  E_SOTI.A_FLOOR_CD,"
        + "  E_SOTI.A_SISNKAI_CD,"
        + "  E_SOTI.A_SISNJGHB_CD,"
        + "  E_SOTI.A_SISNJGBU_CD,"
        + "  E_SOTI.A_SISNJGSH_CD,"
        + "  E_SOTI.A_SINSETU_FLG,"

        // ユニット数取得日時＝ＮＵＬＬの場合、ユニット数＝ＮＵＬＬ
        // ユニット数取得日時≠ＮＵＬＬの場合、監視装置のユニット数
        + "  DECODE(E_SOTI.A_UNIT_SYU_MDT, NULL, NULL, E_SOTI.A_UNIT_SU) A_UNIT_SU,"    // ユニット数

        // ブロック支店
        + "     E_SITEN.A_SITEN_RID,"
        // 県域支店
        + "  E_EIGYO.A_EIGYO_RID,"
        // サービスセンタ
        + "  E_SC.A_SC_RID,"
        // ビル
        + "  E_KIKIBILL.A_BILL_RID,"
        + "  E_KIKIBILL.A_BLRANK_CD,"
        //v3_2-35 追加行
        + "  E_KIKIBILL.A_SISNKAI_CD AS BILL_SISNKAI_CD,"    // 資産管理会社ＣＤ（ビル）
        // 資産管理会社（ビル）
        + "  BILL_SISNKAI.A_SISNKAI_RID AS BILL_SISNKAI_RID,"
        // 資産管理会社（監視装置）
        + "  SOTI_SISNKAI.A_SISNKAI_RID AS SOTI_SISNKAI_RID,"
        // 資産管理事業所（監視装置
        + "  SOTI_SISNJGSH.A_SISNJGSH_RID,"
        // 設置フロア
        + "  E_STFOOR.A_FLOOR_NM"
        + " FROM"
        + "  E_MACRO_KEIHO"
        + " INNER JOIN E_KEIHOUSBT"                           // 警報種別
        + "  ON (E_KEIHOUSBT.A_KEIHOUSBT_CD = E_MACRO_KEIHO.A_KEIHOUSBT_CD)"
        + "  INNER JOIN E_KEIHOU_NAIYO"                       // 警報内容
        + "  ON (E_KEIHOU_NAIYO.A_KEIHOU_CD = E_MACRO_KEIHO.A_KEIHOU_CD)"
        //v3_2-35 削除開始
        //+ "  left join E_TAIO_BUNRUI"                         // 対応分類（外部結合）
        //+ "  on (E_TAIO_BUNRUI.A_TAIOUBUNRUI_CD = E_MACRO_KEIHO.A_TAIOUBUNRUI_CD)"
        //v3_2-35 削除終了
        + "  INNER JOIN E_SOTI"                               // 監視装置
        + "  ON (E_SOTI.A_SOTI_ID = E_MACRO_KEIHO.A_SOTI_ID AND"
        + "   E_SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + ")"
        + "   INNER JOIN E_SITEN"                             // ブロック支店
        + "   ON (E_SITEN.A_SITEN_CD = E_SOTI.A_SITEN_CD AND"
        + "   E_SITEN.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + ")"
        + "   INNER JOIN E_EIGYO"                             // 県域支店
        + "   ON (E_EIGYO.A_EIGYO_CD = E_SOTI.A_EIGYO_CD AND"
        + "   E_EIGYO.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + ")"
        + "   INNER JOIN E_SC"                                // サービスセンタ
        + "   ON (E_SC.A_SC_CD = E_SOTI.A_SC_CD AND"
        + "   E_SC.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + ")"
        + "   INNER JOIN E_SISNKAI SOTI_SISNKAI"              // 資産管理会社（監視装置）
        + "   ON (SOTI_SISNKAI.A_SISNKAI_CD = E_SOTI.A_SISNKAI_CD AND"
        + "   SOTI_SISNKAI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + ")"
        + "   INNER JOIN E_SISNJGSH SOTI_SISNJGSH"            // 資産管理事業所（監視装置）
        + "   ON (SOTI_SISNJGSH.A_SISNJGSH_CD = E_SOTI.A_SISNJGSH_CD AND"
        + "   SOTI_SISNJGSH.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + ")"
        + "   INNER JOIN E_STFOOR"                            // 設置フロア
        + "   ON (E_STFOOR.A_FLOOR_CD = E_SOTI.A_FLOOR_CD)"
        + "  INNER JOIN E_KIKIBILL"                           // ビル
        + "  ON (E_KIKIBILL.A_BILL_ID = E_MACRO_KEIHO.A_BILL_ID AND"
        + "   E_KIKIBILL.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + ")"
        + "   INNER JOIN E_SISNKAI BILL_SISNKAI"              // 資産管理会社（ビル）
        + "   ON (BILL_SISNKAI.A_SISNKAI_CD = E_KIKIBILL.A_SISNKAI_CD AND"
        + "   BILL_SISNKAI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + ")"
        // CWK2-0043 PT2 追加開始
        + "  LEFT JOIN E_XFER"                         // 情報転送装置（外部結合）
        + "  ON (E_XFER.A_XFER_ID = E_SOTI.A_XFER_ID AND"
        + "   E_XFER.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + ")"
        // CWK2-0043 PT2 追加終了
        + " WHERE"
        + "  E_MACRO_KEIHO.A_MACRO_KEIHO_ID = ?";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public MacroKeihoGetDAO(String newUserId) {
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
        MacroKeihjRecvBO selectBo = (MacroKeihjRecvBO)bo;

        psw.setString(1, selectBo.getMacroKeihoId());   // マクロ警報ＩＤ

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
            GroundAlarmInfoBO row = new GroundAlarmInfoBO();
            // マクロ警報
            row.setBillId(new BillId(rsW.getString("A_BILL_ID")));
            row.setSotiId(new SotiId(rsW.getString("A_SOTI_ID")));
            row.setKeihouCd(new KeihouCd(rsW.getIntNull("A_KEIHOU_CD")));
            row.setKeihouSbtCd(new KeihouSbtCd(rsW.getShortNull("A_KEIHOUSBT_CD")));
            //v3_2-35 削除行
            //row.setTaioubunruiCd(new TaioubunruiCd(rsW.getShortNull("A_TAIOUBUNRUI_CD")));
            row.setTidenMskFlg(new TidenMskFlg(rsW.getByteNull("A_TIDENMSK_FLG")));
            row.setKeihoMskFlg(new KeihoMskFlg(rsW.getByteNull("A_KEIHO_MSK_FLG")));
            row.setAutoDevFlg(new AutoDevFlg(rsW.getByteNull("A_AUTO_DELIV_FLG")));
            //v3_2-16 削除行
            //row.setAutoTaioFlg(new AutoTaioFlg(rsW.getByteNull("A_AUTO_TAIO_FLG")));
            // 警報種別
            row.setKeihouSbtNm(new KeihouSbtNm(rsW.getString("A_KEIHOUSBT_NM")));
            // 警報内容
            row.setKeihouNm(new KeihouNm(rsW.getString("A_KEIHOU_NM")));
            //v3_2-35 削除行
            // 対応分類
            //row.setTaioubunruiNm(new TaioubunruiNm(rsW.getString("A_TAIOUBUNRUI_NM")));
            // CWK2-0043 PT2 追加行
            // 情報転送装置
            row.setCenterDivId(new CenterDivId(rsW.getString("A_CENTER_DIV_ID")));
            // 監視装置
            // CWK2-0043 PT2 追加行
            row.setXferId(new XferId(rsW.getString("A_XFER_ID")));
            row.setKsouchiRid(new KsouchiRid(rsW.getLongNull("A_KSOUCHI_RID")));
            row.setSitenCd(new SitenCd(rsW.getShortNull("A_SITEN_CD")));
            row.setEigyoCd(new EigyoCd(rsW.getShortNull("A_EIGYO_CD")));
            row.setScCd(new ScCd(rsW.getShortNull("A_SC_CD")));
            row.setFloorCd(new FloorCd(rsW.getShortNull("A_FLOOR_CD")));
            row.setSisnkaiSoCd(new SisnkaiCd(rsW.getShortNull("A_SISNKAI_CD")));
            row.setSisnjghbCd(new SisnjghbCd(rsW.getShortNull("A_SISNJGHB_CD")));
            row.setSisnjgbuCd(new SisnjgbuCd(rsW.getShortNull("A_SISNJGBU_CD")));
            row.setSisnjgshCd(new SisnjgshCd(rsW.getIntNull("A_SISNJGSH_CD")));
            row.setSinsetuFlg(new SinsetuFlg(rsW.getByteNull("A_SINSETU_FLG")));
            row.setUnitSu(new UnitSu(rsW.getShortNull("A_UNIT_SU")));
            // ブロック支店
            row.setSitenRid(new SitenRid(rsW.getLongNull("A_SITEN_RID")));
            // 県域支店
            row.setEigyoRid(new EigyoRid(rsW.getLongNull("A_EIGYO_RID")));
            // サービスセンタ
            row.setScRid(new ScRid(rsW.getLongNull("A_SC_RID")));
            // ビル
            row.setBillRid(new BillRid(rsW.getLongNull("A_BILL_RID")));
            row.setBlrankCd(new BlrankCd(rsW.getByteNull("A_BLRANK_CD")));
            // 資産管理会社（ビル）
            row.setSisnkaiBkRid(new SisnkaiRid(rsW.getLongNull("BILL_SISNKAI_RID")));
            // 資産管理会社（監視装置）
            row.setSisnkaiSoRid(new SisnkaiRid(rsW.getLongNull("SOTI_SISNKAI_RID")));
            // 資産管理事業所（監視装置）
            row.setSisnjgshRid(new SisnjgshRid(rsW.getLongNull("A_SISNJGSH_RID")));
            // 設置フロア
            row.setFloorNm(new FloorNm(rsW.getString("A_FLOOR_NM")));
            //v3_2-35 追加開始
            MacroKeihoGetBO macroKeihoGetBO = new MacroKeihoGetBO();
            macroKeihoGetBO.setGroundAlarmInfoBO(row);
            macroKeihoGetBO.setSisnkaiBillCd(rsW.getShortNull("BILL_SISNKAI_CD"));        // 資産管理会社ＣＤ（ビル）
            lst.add(macroKeihoGetBO);
            //v3_2-35 追加終了
            //v3_2-35 削除行
            //lst.add(row);
        }

        return lst;
    }

}

/*
 * $Log: MacroKeihoGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
