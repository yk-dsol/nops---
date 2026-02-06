package jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.msgctrl.bizrglt;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.message.eis.items.common.CenterDivId;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.TushinCdConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.PreparedStatementWrap;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.ntt_f.ops.message.eis.node.group.RECommAlarmInfoBO;
import jp.co.ntt_f.ops.message.eis.node.items.BillId;
import jp.co.ntt_f.ops.message.eis.node.items.BillRid;
import jp.co.ntt_f.ops.message.eis.node.items.BlrankCd;
import jp.co.ntt_f.ops.message.eis.node.items.EigyoCd;
import jp.co.ntt_f.ops.message.eis.node.items.EigyoRid;
import jp.co.ntt_f.ops.message.eis.node.items.FloorCd;
import jp.co.ntt_f.ops.message.eis.node.items.FloorNm;
import jp.co.ntt_f.ops.message.eis.node.items.HeHuFlg;
import jp.co.ntt_f.ops.message.eis.node.items.KeihoMskFlg;
import jp.co.ntt_f.ops.message.eis.node.items.KeihoSibtCd;
import jp.co.ntt_f.ops.message.eis.node.items.KeihoSistCd;
import jp.co.ntt_f.ops.message.eis.node.items.KeihodtSbt;
import jp.co.ntt_f.ops.message.eis.node.items.KeihouCd;
import jp.co.ntt_f.ops.message.eis.node.items.KeihouNm;
import jp.co.ntt_f.ops.message.eis.node.items.KeihouSbtCd;
import jp.co.ntt_f.ops.message.eis.node.items.KeihouSbtNm;
import jp.co.ntt_f.ops.message.eis.node.items.KsouchiRid;
import jp.co.ntt_f.ops.message.eis.node.items.MbFlg;
import jp.co.ntt_f.ops.message.eis.node.items.MsgKind;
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
import jp.co.ntt_f.ops.message.eis.node.items.TaioubunruiCd;
import jp.co.ntt_f.ops.message.eis.node.items.TaioubunruiNm;
import jp.co.ntt_f.ops.message.eis.node.items.TidenMskFlg;
import jp.co.ntt_f.ops.message.eis.node.items.TikitansiSbtCd;
import jp.co.ntt_f.ops.message.eis.node.items.XferId;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 業務規制警報に設定する項目値を取得します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] 2006/12/27 v2_2-13 変更</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 島田 文男
 * @author 2006/12/27 田中 壮一 v2_2-13 変更
 */
final class RgltAlarmInfoGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RgltAlarmInfoGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "業務規制警報情報取得クラス";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "RgltAlarmInfoGetDAO");

    /**
     * 検索用のSQL文です。
     */
    private StringBuffer selectSQL;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public RgltAlarmInfoGetDAO() {
        super(FUNCTION_NAME, null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public RgltAlarmInfoGetDAO(String newUserId) {
        super(FUNCTION_NAME, newUserId);
    }


    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject bo) {

        selectSQL = new StringBuffer();
        selectSQL.append("SELECT ").append(HINT);
        selectSQL.append(      " E_XFER.       A_XFERUA_NO       AS XFERUA_NO,");        //  1 情報転送装置UA
        selectSQL.append(      " ?                               AS HE_HU_FLG,");        //  2 パラメータ1: 発生・復旧フラグ
        selectSQL.append(      " E_TUSHIN.     A_TUSHIN_CD       AS KEIHOU_CD,");        //  3 警報内容CD
        selectSQL.append(      " E_TUSHIN.     A_TUSHIN_NM       AS KEIHOU_NM,");        //  4 警報内容名称
        selectSQL.append(      " E_TUSHIN.     A_KEIHOUSBT_CD    AS KEIHOUSBT_CD,");     //  5 警報種別CD
        selectSQL.append(      " E_KEIHOUSBT.  A_KEIHOUSBT_NM    AS KEIHOUSBT_NM,");     //  6 警報種別名称
        selectSQL.append(      " ?                               AS KEIHODT_SBT,");      //  7 パラメータ2: 警報日時識別
        selectSQL.append(      " E_TUSHIN.     A_KEIHO_SIBT_CD   AS KEIHO_SIBT_CD,");    //  8 警報識別CD
        selectSQL.append(      " E_TUSHIN.     A_KEIHO_SIST_CD   AS KEIHO_SIST_CD,");    //  9 警報識別詳細CD
        selectSQL.append(      " E_XFER.       A_TAIOUBUNRUI_CD  AS TAIOUBUNRUI_CD,");   // 10 対応分類CD *NULL可項目*
        selectSQL.append(      " E_TAIO_BUNRUI.A_TAIOUBUNRUI_NM  AS TAIOUBUNRUI_NM,");   // 11 対応分類名称
        selectSQL.append(      " E_TUSHIN.     A_TIDENMSK_FLG    AS TIDENMSK_FLG,");     // 12 停電マスクフラグ
        selectSQL.append(      " E_TUSHIN.     A_KEIHO_MSK_FLG   AS KEIHO_MSK_FLG,");    // 13 警報マスクフラグ
        selectSQL.append(      " E_XFER.       A_CENTER_DIV_ID   AS CENTER_DIV_ID,");    // 14 センタ接続装置ID
        selectSQL.append(      " E_XFER.       A_XFER_ID         AS XFER_ID,");          // 15 情報転送装置ID
        selectSQL.append(      " E_KIKIBILL.   A_BILL_ID         AS BILL_ID,");          // 16 ビルID
        selectSQL.append(      " E_KIKIBILL.   A_BILL_RID        AS BILL_RID,");         // 17 ビル履歴ID
        selectSQL.append(      " E_KIKIBILL.   A_BLRANK_CD       AS BLRANK_CD,");        // 18 ビルランクCD
        selectSQL.append(      " BILL_SISNKAI. A_SISNKAI_RID     AS SISNKAI_BK_RID,");   // 19 資産管理会社履歴ID(ビル)
        selectSQL.append(      " E_XFER.       A_XFER_ID         AS SOTI_ID,");          // 20 監視装置ID
        selectSQL.append(      " E_XFER.       A_XFER_RID        AS KSOUCHI_RID,");      // 21 監視装置履歴ID
        selectSQL.append(      " E_KIKIBILL.   A_SITEN_CD        AS SITEN_CD,");         // 22 ブロック支店CD
        selectSQL.append(      " E_SITEN.      A_SITEN_RID       AS SITEN_RID,");        // 23 ブロック支店履歴ID
        selectSQL.append(      " E_KIKIBILL.   A_EIGYO_CD        AS EIGYO_CD,");         // 24 県域支店CD
        selectSQL.append(      " E_EIGYO.      A_EIGYO_RID       AS EIGYO_RID,");        // 25 県域支店履歴ID
        selectSQL.append(      " E_KIKIBILL.   A_SC_CD           AS SC_CD,");            // 26 サービスセンタCD
        selectSQL.append(      " E_SC.         A_SC_RID          AS SC_RID,");           // 27 サービスセンタ履歴ID
        selectSQL.append(      " E_XFER.       A_FLOOR_CD        AS FLOOR_CD,");         // 28 設置フロアCD
        selectSQL.append(      " E_STFOOR.     A_FLOOR_NM        AS FLOOR_NM,");         // 29 設置フロア名称
        selectSQL.append(      " E_XFER.       A_SISNKAI_CD      AS SISNKAI_SO_CD,");    // 30 資産管理会社CD(装置)
        selectSQL.append(      " XFER_SISNKAI. A_SISNKAI_RID     AS SISNKAI_SO_RID,");   // 31 資産管理会社履歴ID(装置)
        selectSQL.append(      " E_XFER.       A_SISNJGHB_CD     AS SISNJGHB_CD,");      // 32 資産管理事業本部CD
        selectSQL.append(      " E_XFER.       A_SISNJGBU_CD     AS SISNJGBU_CD,");      // 33 資産管理事業部CD
        selectSQL.append(      " E_XFER.       A_SISNJGSH_CD     AS SISNJGSH_CD,");      // 34 資産管理事業所CD
        selectSQL.append(      " E_SISNJGSH.   A_SISNJGSH_RID    AS SISNJGSH_RID");      // 35 資産管理事業所履歴ID
        selectSQL.append( " FROM E_XFER,");                   // 情報転送装置E
        selectSQL.append(      " E_TAIO_BUNRUI,");            // 対応分類E
        selectSQL.append(      " E_KIKIBILL,");               // ビルE
        selectSQL.append(      " E_SISNKAI BILL_SISNKAI,");   // 資産管理会社E(ビル)
        selectSQL.append(      " E_SITEN,");                  // ブロック支店E
        selectSQL.append(      " E_EIGYO,");                  // 県域支店E
        selectSQL.append(      " E_SC,");                     // サービスセンタE
        selectSQL.append(      " E_STFOOR,");                 // 設置フロアE
        selectSQL.append(      " E_SISNKAI XFER_SISNKAI,");   // 資産管理会社E(情報転送装置)
        selectSQL.append(      " E_SISNJGSH,");               // 資産管理事業所E
        selectSQL.append(      " E_TUSHIN,");                 // 通信異常E
        selectSQL.append(      " E_KEIHOUSBT");               // 警報種別E
        selectSQL.append(" WHERE E_XFER.A_TAIOUBUNRUI_CD = E_TAIO_BUNRUI.A_TAIOUBUNRUI_CD(+)");
        selectSQL.append(  " AND E_XFER.A_BILL_ID        = E_KIKIBILL.A_BILL_ID");
        selectSQL.append(  " AND E_XFER.A_FLOOR_CD       = E_STFOOR.A_FLOOR_CD");
        selectSQL.append(  " AND E_XFER.A_SISNKAI_CD     = XFER_SISNKAI.A_SISNKAI_CD");
        selectSQL.append(  " AND E_XFER.A_SISNJGSH_CD    = E_SISNJGSH.A_SISNJGSH_CD");
        selectSQL.append(  " AND E_KIKIBILL.A_SITEN_CD   = E_SITEN.A_SITEN_CD");
        selectSQL.append(  " AND E_KIKIBILL.A_EIGYO_CD   = E_EIGYO.A_EIGYO_CD");
        selectSQL.append(  " AND E_KIKIBILL.A_SC_CD      = E_SC.A_SC_CD");
        selectSQL.append(  " AND E_KIKIBILL.A_SISNKAI_CD = BILL_SISNKAI.A_SISNKAI_CD");
        selectSQL.append(  " AND E_TUSHIN.A_KEIHOUSBT_CD = E_KEIHOUSBT.A_KEIHOUSBT_CD");
        selectSQL.append(  " AND E_TUSHIN.A_TUSHIN_CD    = ?");    // パラメータ3: 通信異常CD
        selectSQL.append(  " AND E_XFER.A_GENYOU_FLG       = ?");  // パラメータ4: 現用フラグ
        selectSQL.append(  " AND E_KIKIBILL.A_GENYOU_FLG   = ?");  // パラメータ5: 現用フラグ
        selectSQL.append(  " AND BILL_SISNKAI.A_GENYOU_FLG = ?");  // パラメータ6: 現用フラグ
        selectSQL.append(  " AND E_SITEN.A_GENYOU_FLG      = ?");  // パラメータ7: 現用フラグ
        selectSQL.append(  " AND E_EIGYO.A_GENYOU_FLG      = ?");  // パラメータ8: 現用フラグ
        selectSQL.append(  " AND E_SC.A_GENYOU_FLG         = ?");  // パラメータ9: 現用フラグ
        selectSQL.append(  " AND XFER_SISNKAI.A_GENYOU_FLG = ?");  // パラメータ10: 現用フラグ
        selectSQL.append(  " AND E_SISNJGSH.A_GENYOU_FLG   = ?");  // パラメータ11: 現用フラグ
        selectSQL.append(  " AND E_XFER.A_CENTER_DIV_ID = ?");     // パラメータ12: センタ接続装置ID
        selectSQL.append(  " AND (");                              // パラメータ13～: 情報転送装置UA

        // BOから取得対象となるREの数を取得します。
        int xferNum = ((RgltREInfoBO)bo).getXferuaNoArray().length;

        for (int i = 0; i < xferNum; i++) {
            if (i == 0) {
                selectSQL.append("E_XFER.A_XFERUA_NO = ?");      // 1件目
            } else {
                selectSQL.append(" OR E_XFER.A_XFERUA_NO = ?");  // 2件目以降
            }
        }
        selectSQL.append(       ")");


        return selectSQL.toString();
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
    protected PreparedStatement setParameter(
            PreparedStatement ps,
            IBusinessObject bo
    ) throws SQLException {

        // 通信異常CDの定数です。
        final short rglt = TushinCdConstants.RGLT;      // "業務規制"
        // 現用フラグの定数です。
        final int genyou = GenyouFlgConstants.FLAG_ON;  // "現用データ"


        // 受け取るのは業務規制対象装置情報です。
        RgltREInfoBO param = (RgltREInfoBO)bo;
        PreparedStatementWrap psWrap = new PreparedStatementWrap(ps);

        // パラメータを設定するためのインデックスです。
        int paramIndex = 0;

        psWrap.setInt(++paramIndex, param.getHehuFlg());     //  1 発生・復旧フラグ
        psWrap.setInt(++paramIndex, param.getKeihodtSbt());  //  2 警報日時識別
        psWrap.setShort(++paramIndex, rglt);    //  3 通信異常CD = "業務規制"
        psWrap.setInt(++paramIndex, genyou);    //  4 現用フラグ = "現用データ"
        psWrap.setInt(++paramIndex, genyou);    //  5 現用フラグ = "現用データ"
        psWrap.setInt(++paramIndex, genyou);    //  6 現用フラグ = "現用データ"
        psWrap.setInt(++paramIndex, genyou);    //  7 現用フラグ = "現用データ"
        psWrap.setInt(++paramIndex, genyou);    //  8 現用フラグ = "現用データ"
        psWrap.setInt(++paramIndex, genyou);    //  9 現用フラグ = "現用データ"
        psWrap.setInt(++paramIndex, genyou);    // 10 現用フラグ = "現用データ"
        psWrap.setInt(++paramIndex, genyou);    // 11 現用フラグ = "現用データ"
        psWrap.setString(++paramIndex, param.getCenterDivId());  // 12 センタ接続装置ID

        short[] xferuaNoArray = param.getXferuaNoArray();
        for (int i = 0; i < xferuaNoArray.length; i++) {
            psWrap.setShortNull(++paramIndex, xferuaNoArray[i]);  // 13～ 情報転送装置UA
        }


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

        ResultSetWrap rsWrap = new ResultSetWrap(rs);
        List ret = new ArrayList();

        while (rsWrap.next()) {

            RgltAlarmInfoBO row = new RgltAlarmInfoBO();

            row.setXferuaNo(rsWrap.getShort("XFERUA_NO"));   //  1 情報転送装置UA


            // 業務規制警報を生成します。
            //  -> 業務規制警報は、RE通信異常警報を流用します。
            RECommAlarmInfoBO bo = new RECommAlarmInfoBO();

            bo.setMsgKind(MsgKind.REGULATION_KIND);                               //    電文種別 = "業務規制電文"
            bo.setHeHuFlg(new HeHuFlg(rsWrap.getByte("HE_HU_FLG")));              //  2 発生・復旧フラグ
            bo.setKeihouCd(new KeihouCd(rsWrap.getInt("KEIHOU_CD")));             //  3 警報内容CD
            bo.setKeihouNm(new KeihouNm(rsWrap.getString("KEIHOU_NM")));          //  4 警報内容名称
            bo.setKeihouSbtCd(new KeihouSbtCd(rsWrap.getShort("KEIHOUSBT_CD")));  //  5 警報種別CD
            bo.setKeihouSbtNm(new KeihouSbtNm(rsWrap.getString("KEIHOUSBT_NM"))); //  6 警報種別名称
            bo.setKeihodtSbt(new KeihodtSbt(rsWrap.getByte("KEIHODT_SBT")));      //  7 警報日時識別
            bo.setKeihoSibtCd(new KeihoSibtCd(rsWrap.getByte("KEIHO_SIBT_CD")));  //  8 警報識別CD
            bo.setKeihoSistCd(new KeihoSistCd(rsWrap.getByte("KEIHO_SIST_CD")));  //  9 警報識別詳細CD
            bo.setTikitansiSbtCd(TikitansiSbtCd.GENERAL);                         //    地気端子種別CD = "一般"
            //v2_2-13変更開始
            //bo.setTaioubunruiCd(new TaioubunruiCd(rsWrap.getShortNull("TAIOUBUNRUI_CD")));  // 10 対応分類CD *NULL可項目*
            //bo.setTaioubunruiNm(new TaioubunruiNm(rsWrap.getString("TAIOUBUNRUI_NM")));     // 11 対応分類名称
            bo.setTaioubunruiCd(new TaioubunruiCd());                           // 10 対応分類CD *NULL可項目*
            bo.setTaioubunruiNm(new TaioubunruiNm());                           // 11 対応分類名称
            //v2_2-13変更終了
            bo.setTidenMskFlg(new TidenMskFlg(rsWrap.getByte("TIDENMSK_FLG")));   // 12 停電マスクフラグ
            bo.setKeihoMskFlg(new KeihoMskFlg(rsWrap.getByte("KEIHO_MSK_FLG")));  // 13 警報マスクフラグ
            // 自動配信対象フラグは設定しません(デフォルト: "対象外")
            // 自動対応管理フラグは設定しません(デフォルト: "対応外")
            bo.setMbFlg(MbFlg.MKEI);                                              //    M系・簡易RE識別フラグ = "M系"
            // 処理結果は設定しません(デフォルト: NULL)
            // エラーコードは設定しません(デフォルト: NULL)
            bo.setCenterDivId(new CenterDivId(rsWrap.getString("CENTER_DIV_ID"))); // 14 センタ接続装置ID
            bo.setXferId(new XferId(rsWrap.getString("XFER_ID")));                // 15 情報転送装置ID
            bo.setBillId(new BillId(rsWrap.getString("BILL_ID")));                // 16 ビルID
            bo.setBillRid(new BillRid(rsWrap.getLong("BILL_RID")));               // 17 ビル履歴ID
            bo.setBlrankCd(new BlrankCd(rsWrap.getByteNull("BLRANK_CD")));        // 18 ビルランクCD
            bo.setSisnkaiBkRid(new SisnkaiRid(rsWrap.getLong("SISNKAI_BK_RID"))); // 19 資産管理会社履歴ID(ビル)
            bo.setSotiId(new SotiId(rsWrap.getString("SOTI_ID")));                // 20 監視装置ID
            bo.setKsouchiRid(new KsouchiRid(rsWrap.getLong("KSOUCHI_RID")));      // 21 監視装置履歴ID
            bo.setSitenCd(new SitenCd(rsWrap.getShortNull("SITEN_CD")));          // 22 ブロック支店CD
            bo.setSitenRid(new SitenRid(rsWrap.getLong("SITEN_RID")));            // 23 ブロック支店履歴ID
            bo.setEigyoCd(new EigyoCd(rsWrap.getShortNull("EIGYO_CD")));          // 24 県域支店CD
            bo.setEigyoRid(new EigyoRid(rsWrap.getLong("EIGYO_RID")));            // 25 県域支店履歴ID
            bo.setScCd(new ScCd(rsWrap.getShortNull("SC_CD")));                   // 26 サービスセンタCD
            bo.setScRid(new ScRid(rsWrap.getLong("SC_RID")));                     // 27 サービスセンタ履歴ID
            bo.setFloorCd(new FloorCd(rsWrap.getShort("FLOOR_CD")));              // 28 設置フロアCD
            bo.setFloorNm(new FloorNm(rsWrap.getString("FLOOR_NM")));             // 29 設置フロア名称
            bo.setSisnkaiSoCd(new SisnkaiCd(rsWrap.getShort("SISNKAI_SO_CD")));   // 30 資産管理会社CD(装置)
            bo.setSisnkaiSoRid(new SisnkaiRid(rsWrap.getLong("SISNKAI_SO_RID"))); // 31 資産管理会社履歴ID(装置)
            bo.setSisnjghbCd(new SisnjghbCd(rsWrap.getShort("SISNJGHB_CD")));     // 32 資産管理事業本部CD
            bo.setSisnjgbuCd(new SisnjgbuCd(rsWrap.getShort("SISNJGBU_CD")));     // 33 資産管理事業部CD
            bo.setSisnjgshCd(new SisnjgshCd(rsWrap.getInt("SISNJGSH_CD")));       // 34 資産管理事業所CD
            bo.setSisnjgshRid(new SisnjgshRid(rsWrap.getLong("SISNJGSH_RID")));   // 35 資産管理事業所履歴ID
            bo.setSinsetuFlg(SinsetuFlg.NOT_EXIST);                               //    新設中試験モードフラグ = "なし"
            // ユニット数は設定しません(デフォルト: NULL)

            row.setRgltAlarm(bo);


            ret.add(row);
        }


        return ret;
    }

}

/*
 * $Log: RgltAlarmInfoGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
