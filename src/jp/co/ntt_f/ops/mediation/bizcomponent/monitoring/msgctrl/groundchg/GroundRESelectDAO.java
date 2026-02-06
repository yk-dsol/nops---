package jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.msgctrl.groundchg;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.ntt_f.ops.message.eis.node.group.GroundAlarmInfoBO;
import jp.co.ntt_f.ops.message.eis.node.items.BillId;
import jp.co.ntt_f.ops.message.eis.node.items.BillRid;
import jp.co.ntt_f.ops.message.eis.node.items.BlrankCd;
import jp.co.ntt_f.ops.message.eis.node.items.EigyoCd;
import jp.co.ntt_f.ops.message.eis.node.items.EigyoRid;
import jp.co.ntt_f.ops.message.eis.node.items.FloorCd;
import jp.co.ntt_f.ops.message.eis.node.items.FloorNm;
import jp.co.ntt_f.ops.message.eis.node.items.KeihoSibtCd;
import jp.co.ntt_f.ops.message.eis.node.items.KeihoSistCd;
import jp.co.ntt_f.ops.message.eis.node.items.KsouchiRid;
import jp.co.ntt_f.ops.message.eis.node.items.ScCd;
import jp.co.ntt_f.ops.message.eis.node.items.ScRid;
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
import jp.co.ntt_f.ops.message.eis.node.items.TikitansiSbtCd;
import jp.co.ntt_f.ops.message.eis.node.items.XferId;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] ＲＥ試験中情報検索クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2008/01/11 v3_2-35 変更。</p>
 * <p>Copyright(c) 2005,2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 榎本 只広
 * @author 2008/01/11 李 哲換 v3_2-35 変更
 */
final class GroundRESelectDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: GroundRESelectDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "ＲＥ試験中情報取得処理";

    /**
     * ヒント句です。
     */
    //v3_2-35 修正開始
    //private static final String HINT = DBUtil.createSelHint("", "GroundRESelectDAO");
    private static final String HINT = DBUtil.createSelHint(
            "LEADING(E_XFER) "
            + "INDEX(E_XFER E_XFER_N1) "
            + "INDEX(E_KIKIBILL E_KIKIBILL_N1) "
            + "INDEX(E_SITEN E_SITEN_N1) "
            + "INDEX(E_EIGYO E_EIGYO_N1) "
            + "INDEX(E_SC E_SC_N1) "
            + "INDEX(BILL_SISNKAI E_SISNKAI_N1) "
            + "INDEX(E_STFOOR E_STFOOR_P) "
            + "INDEX(SOTI_SISNKAI E_SISNKAI_N1) "
            + "INDEX(E_SISNJGSH E_SISNJGSH_N1) "
            + "USE_NL(E_KIKIBILL E_SITEN E_EIGYO E_SC BILL_SISNKAI E_STFOOR SOTI_SISNKAI E_SISNJGSH)",
            "GroundRESelectDAO");
    //v3_2-35 修正終了
    /**
     * 検索用の SQL 文です。
     */
    private static final String SELECT_SQL =

        " SELECT " + HINT
                //情報転送装置Ｅ
         + "   E_XFER.A_XFER_ID,"                                          //情報転送装置ＩＤ
         + "   E_XFER.A_XFER_RID,"                                         //情報転送装置履歴ＩＤ
         + "   E_XFER.A_BILL_ID,"                                          //ビルＩＤ
         //v3_2-35 削除行
         //+ "   E_XFER.A_TAIOUBUNRUI_CD,"                                   //対応分類ＣＤ
         + "   E_XFER.A_FLOOR_CD,"                                         //設置フロアＣＤ
         + "   E_XFER.A_SISNKAI_CD AS SOTI_SISNKAI_CD,"                    //資産管理会社ＣＤ
         + "   E_XFER.A_SISNJGHB_CD,"                                      //資産管理事業本部ＣＤ
         + "   E_XFER.A_SISNJGBU_CD,"                                      //資産管理事業部ＣＤ
         + "   E_XFER.A_SISNJGSH_CD,"                                      //資産管理事業所ＣＤ
         //v3_2-35 削除行
                //対応分類Ｅ
         //+ "   E_TAIO_BUNRUI.A_TAIOUBUNRUI_NM,"                            //対応分類名称
                //ビルＥ
         + "   E_KIKIBILL.A_BILL_RID,"                                      //ビル履歴ＩＤ
         + "   E_KIKIBILL.A_BLRANK_CD,"                                     //ビルランクＣＤ
         + "   E_KIKIBILL.A_SITEN_CD,"                                      //ブロック支店ＣＤ
         + "   E_KIKIBILL.A_EIGYO_CD,"                                      //県域支店ＣＤ
         + "   E_KIKIBILL.A_SC_CD,"                                         //サービスセンタＣＤ
                //ブロック支店
         + "   E_SITEN.A_SITEN_RID,"                                        //ブロック支店履歴ＩＤ
                //県域支店
         + "   E_EIGYO.A_EIGYO_RID,"                                        //県域支店履歴ＩＤ
                //サービスセンタ
         + "   E_SC.A_SC_RID,"                                              //サービスセンタ履歴ＩＤ
                //資産管理会社Ｅ（ビル）
         + "   BILL_SISNKAI.A_SISNKAI_RID AS BILL_SISNKAI_RID,"             //資産管理会社履歴ＩＤ（ビル）
                //設置フロアＥ
         + "   E_STFOOR.A_FLOOR_NM,"                                        //設置フロア名称Ｄ
                //資産管理会社Ｅ
         + "   SOTI_SISNKAI.A_SISNKAI_RID AS SOTI_SISNKAI_RID,"             //資産管理会社履歴ＩＤ（ビル）
               //資産管理事業所Ｅ
         + "   E_SISNJGSH.A_SISNJGSH_RID"                                   //資産管理事業所履歴ＩＤ（装置）
         + " FROM"
         + "   E_XFER"
         + "     INNER JOIN "
         + "        E_KIKIBILL"
         + "        INNER JOIN E_SITEN ON"                                      //ブロック支店
         + "            E_SITEN.A_SITEN_CD = E_KIKIBILL.A_SITEN_CD AND"
         + "            E_SITEN.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON
         + "        INNER JOIN E_EIGYO ON"                                      //県域支店
         + "            E_EIGYO.A_EIGYO_CD = E_KIKIBILL.A_EIGYO_CD AND"
         + "            E_EIGYO.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON
         + "        INNER JOIN E_SC ON"                                         //サービスセンタ
         + "            E_SC.A_SC_CD = E_KIKIBILL.A_SC_CD AND"
         + "            E_SC.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON
         + "        INNER JOIN E_SISNKAI BILL_SISNKAI ON"                       //資産管理会社
         + "            BILL_SISNKAI.A_SISNKAI_CD = E_KIKIBILL.A_SISNKAI_CD AND"
         + "            BILL_SISNKAI.A_GENYOU_FLG =" + GenyouFlgConstants.FLAG_ON
         + "    on"
         + "        E_KIKIBILL.A_BILL_ID = E_XFER.A_BILL_ID AND"
         + "        E_KIKIBILL.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON
         + "     INNER JOIN E_SISNJGSH ON"                                      //資産管理事業所
         + "        E_SISNJGSH.A_SISNJGSH_CD = E_XFER.A_SISNJGSH_CD AND"
         + "        E_SISNJGSH.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON
         + "     INNER JOIN E_SISNKAI SOTI_SISNKAI ON"                          //資産管理会社
         + "        SOTI_SISNKAI.A_SISNKAI_CD = E_XFER.A_SISNKAI_CD AND"
         + "        SOTI_SISNKAI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON
         + "     INNER JOIN E_STFOOR ON"                                        //設置フロア
         + "        E_STFOOR.A_FLOOR_CD = E_XFER.A_FLOOR_CD"
         //v3_2-35 削除開始
         //+ "     LEFT JOIN E_TAIO_BUNRUI ON"                                    //対応分類
         //+ "        E_TAIO_BUNRUI.A_TAIOUBUNRUI_CD = E_XFER.A_TAIOUBUNRUI_CD"
         //v3_2-35 削除終了
         + " WHERE"
         + "    E_XFER.A_CENTER_DIV_ID = ? AND"
         + "    E_XFER.A_XFERUA_NO = ? AND"
         + "    E_XFER.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public GroundRESelectDAO(String newUserId) {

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

        GroundRecvInfoBO groundRecvInfoBO = (GroundRecvInfoBO)bo;

        ps.setString(1, groundRecvInfoBO.getCenterDivId().getValue());
        ps.setShort(2, groundRecvInfoBO.getReuaNo().getValue());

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
        ArrayList lst = new ArrayList();
        ResultSetWrap rsW =  new ResultSetWrap(rs);

        while (rsW.next()) {

            //RE 監視装置情報
            XferId xferId = new XferId(rsW.getString("A_XFER_ID"));
            SotiId sotiId = new SotiId(rsW.getString("A_XFER_ID"));
            //v3_2-35 削除開始
            //TaioubunruiCd taioubunruiCd = new TaioubunruiCd(rsW.getShortNull("A_TAIOUBUNRUI_CD"));
            //TaioubunruiNm taioubunruiNm = new TaioubunruiNm(rsW.getString("A_TAIOUBUNRUI_NM"));
            //v3_2-35 削除終了

            KsouchiRid ksouchiRid = new KsouchiRid(rsW.getLongNull("A_XFER_RID"));
            SitenCd sitenCd = new SitenCd(rsW.getShortNull("A_SITEN_CD"));
            EigyoCd eigyoCd = new EigyoCd(rsW.getShortNull("A_EIGYO_CD"));
            ScCd scCd = new ScCd(rsW.getShortNull("A_SC_CD"));
            BillId billId = new BillId(rsW.getString("A_BILL_ID"));
            FloorCd floorCd = new FloorCd(rsW.getShortNull("A_FLOOR_CD"));
            SisnkaiCd sisnkaiSoCd = new SisnkaiCd(rsW.getShortNull("SOTI_SISNKAI_CD"));
            SisnjghbCd sisnjghbCd = new SisnjghbCd(rsW.getShortNull("A_SISNJGHB_CD"));
            SisnjgbuCd sisnjgbuCd = new SisnjgbuCd(rsW.getShortNull("A_SISNJGBU_CD"));
            SisnjgshCd sisnjgshCd = new SisnjgshCd(rsW.getIntNull("A_SISNJGSH_CD"));
            BillRid billRid = new BillRid(rsW.getLongNull("A_BILL_RID"));
            BlrankCd blrankCd = new BlrankCd(rsW.getByteNull("A_BLRANK_CD"));
            SisnkaiRid sisnkaiBkRid = new SisnkaiRid(rsW.getLongNull("BILL_SISNKAI_RID"));
            SitenRid sitenRid = new SitenRid(rsW.getLongNull("A_SITEN_RID"));
            EigyoRid eigyoRid = new EigyoRid(rsW.getLongNull("A_EIGYO_RID"));
            ScRid scRid = new ScRid(rsW.getLongNull("A_SC_RID"));
            FloorNm floorNm = new FloorNm(rsW.getString("A_FLOOR_NM"));
            SisnkaiRid sisnkaiSoRid = new SisnkaiRid(rsW.getLongNull("SOTI_SISNKAI_RID"));
            SisnjgshRid sisnjgshRid = new SisnjgshRid(rsW.getLongNull("A_SISNJGSH_RID"));


            // 警報情報（地気）
            GroundAlarmInfoBO groundAlarmInfoBO = new GroundAlarmInfoBO();

            // 警報識別ＣＤ＝地気の設定
            groundAlarmInfoBO.setKeihoSibtCd(KeihoSibtCd.GROUND);
            // 警報識別詳細ＣＤ＝未設定
            groundAlarmInfoBO.setKeihoSistCd(KeihoSistCd.NON_SETUP);
            // 地気端子種別ＣＤ＝一般
            groundAlarmInfoBO.setTikitansiSbtCd(TikitansiSbtCd.GENERAL);

            groundAlarmInfoBO.setXferId(xferId);
            groundAlarmInfoBO.setSotiId(sotiId);
            //v3_2-35 削除開始
            //groundAlarmInfoBO.setTaioubunruiCd(taioubunruiCd);
            //groundAlarmInfoBO.setTaioubunruiNm(taioubunruiNm);
            //v3_2-35 削除終了

            groundAlarmInfoBO.setKsouchiRid(ksouchiRid);
            groundAlarmInfoBO.setSitenCd(sitenCd);
            groundAlarmInfoBO.setEigyoCd(eigyoCd);
            groundAlarmInfoBO.setScCd(scCd);
            groundAlarmInfoBO.setBillId(billId);
            groundAlarmInfoBO.setFloorCd(floorCd);
            groundAlarmInfoBO.setSisnkaiSoCd(sisnkaiSoCd);
            groundAlarmInfoBO.setSisnjghbCd(sisnjghbCd);
            groundAlarmInfoBO.setSisnjgbuCd(sisnjgbuCd);
            groundAlarmInfoBO.setSisnjgshCd(sisnjgshCd);
            groundAlarmInfoBO.setBillRid(billRid);
            groundAlarmInfoBO.setBlrankCd(blrankCd);
            groundAlarmInfoBO.setSisnkaiBkRid(sisnkaiBkRid);
            groundAlarmInfoBO.setSitenRid(sitenRid);
            groundAlarmInfoBO.setEigyoRid(eigyoRid);
            groundAlarmInfoBO.setScRid(scRid);
            groundAlarmInfoBO.setFloorNm(floorNm);
            groundAlarmInfoBO.setSisnkaiSoRid(sisnkaiSoRid);
            groundAlarmInfoBO.setSisnjgshRid(sisnjgshRid);

            lst.add(groundAlarmInfoBO);
        }

        return lst;
    }
}

/*
 * $Log: GroundRESelectDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
