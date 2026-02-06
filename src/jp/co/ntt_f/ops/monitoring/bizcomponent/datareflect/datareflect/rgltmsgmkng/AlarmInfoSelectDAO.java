package jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.rgltmsgmkng;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.message.eis.items.common.CenterDivId;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.ntt_f.ops.common.bizcomponent.data.DataSakuseiBO;
import jp.co.ntt_f.ops.message.eis.node.group.RECommAlarmInfoBO;
import jp.co.ntt_f.ops.message.eis.node.items.BillId;
import jp.co.ntt_f.ops.message.eis.node.items.BillRid;
import jp.co.ntt_f.ops.message.eis.node.items.BlrankCd;
import jp.co.ntt_f.ops.message.eis.node.items.EigyoCd;
import jp.co.ntt_f.ops.message.eis.node.items.EigyoRid;
import jp.co.ntt_f.ops.message.eis.node.items.FloorCd;
import jp.co.ntt_f.ops.message.eis.node.items.FloorNm;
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
import jp.co.ntt_f.ops.message.eis.node.items.TaioubunruiCd;
import jp.co.ntt_f.ops.message.eis.node.items.TaioubunruiNm;
import jp.co.ntt_f.ops.message.eis.node.items.XferId;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 警報情報の取得処理です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, Weblogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 野崎 啓史
 */

public class AlarmInfoSelectDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AlarmInfoSelectDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "警報情報取得機能";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "AlarmInfoSelectDAO");

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public AlarmInfoSelectDAO(String newUserId) {
        super(FUNCTION_NAME, newUserId);
    }

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return 作成されたSQL
     */
    protected String createSql(IBusinessObject bo) {
        StringBuffer bf = new StringBuffer();
        bf.append ("SELECT ");
        bf.append (HINT);
        bf.append     ("XFER.A_CENTER_DIV_ID, ");
        bf.append     ("XFER.A_XFER_ID, ");
        bf.append     ("XFER.A_XFER_RID, ");
        bf.append     ("XFER.A_TAIOUBUNRUI_CD, ");
        bf.append     ("XFER.A_BILL_ID, ");
        bf.append     ("XFER.A_FLOOR_CD, ");
        bf.append     ("XFER.A_SISNKAI_CD, ");
        bf.append     ("XFER.A_SISNJGHB_CD, ");
        bf.append     ("XFER.A_SISNJGBU_CD, ");
        bf.append     ("XFER.A_SISNJGSH_CD, ");
        bf.append     ("TAIO.A_TAIOUBUNRUI_NM, ");
        bf.append     ("FOOR.A_FLOOR_NM, ");
        bf.append     ("BILL.A_BILL_RID, ");
        bf.append     ("BILL.A_BLRANK_CD, ");
        bf.append     ("BILL.A_SITEN_CD, ");
        bf.append     ("BILL.A_EIGYO_CD, ");
        bf.append     ("BILL.A_SC_CD, ");
        bf.append     ("STEN.A_SITEN_RID, ");
        bf.append     ("KNIK.A_EIGYO_RID, ");
        bf.append     ("SC.A_SC_RID, ");
        bf.append     ("SISS.A_SISNKAI_RID A_SISNKAI_RID_SOTI, ");
        bf.append     ("SISB.A_SISNKAI_RID A_SISNKAI_RID_BILL, ");
        bf.append     ("SISJ.A_SISNJGSH_RID ");
        bf.append ("FROM ");
        bf.append     ("E_XFER XFER, ");
        bf.append     ("E_TAIO_BUNRUI TAIO, ");
        bf.append     ("E_STFOOR FOOR, ");
        bf.append     ("E_KIKIBILL BILL, ");
        bf.append     ("E_SITEN STEN, ");
        bf.append     ("E_EIGYO KNIK, ");
        bf.append     ("E_SC SC, ");
        bf.append     ("E_SISNKAI SISS, ");
        bf.append     ("E_SISNKAI SISB, ");
        bf.append     ("E_SISNJGSH SISJ ");
        bf.append ("WHERE ");
        bf.append     ("XFER.A_XFER_ID = ? ");    // 情報転送装置ID
        bf.append     ("AND ");
        bf.append     ("XFER.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        bf.append     ("AND ");
        bf.append     ("TAIO.A_TAIOUBUNRUI_CD(+) = XFER.A_TAIOUBUNRUI_CD ");
        bf.append     ("AND ");
        bf.append     ("FOOR.A_FLOOR_CD = XFER.A_FLOOR_CD ");
        bf.append     ("AND ");
        bf.append     ("BILL.A_BILL_ID = XFER.A_BILL_ID ");
        bf.append     ("AND ");
        bf.append     ("BILL.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        bf.append     ("AND ");
        bf.append     ("STEN.A_SITEN_CD = BILL.A_SITEN_CD ");
        bf.append     ("AND ");
        bf.append     ("STEN.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        bf.append     ("AND ");
        bf.append     ("KNIK.A_EIGYO_CD = BILL.A_EIGYO_CD ");
        bf.append     ("AND ");
        bf.append     ("KNIK.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        bf.append     ("AND ");
        bf.append     ("SC.A_SC_CD = BILL.A_SC_CD ");
        bf.append     ("AND ");
        bf.append     ("SC.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        bf.append     ("AND ");
        bf.append     ("SISS.A_SISNKAI_CD = XFER.A_SISNKAI_CD ");
        bf.append     ("AND ");
        bf.append     ("SISS.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        bf.append     ("AND ");
        bf.append     ("SISB.A_SISNKAI_CD = BILL.A_SISNKAI_CD ");
        bf.append     ("AND ");
        bf.append     ("SISB.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        bf.append     ("AND ");
        bf.append     ("SISJ.A_SISNJGSH_CD = XFER.A_SISNJGSH_CD ");
        bf.append     ("AND ");
        bf.append     ("SISJ.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        return bf.toString();
    }

    /**
     * <p>[概 要] SQLのパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ps パラメータを設定するプリペアドステートメント
     * @param bo 設定する値が入っているビジネスオブジェクト
     * @return パラメータが設定されたプリペアドステートメント
     * @throws SQLException SQL例外
     */
    protected PreparedStatement setParameter(PreparedStatement ps,
            IBusinessObject bo) throws SQLException {
        DataSakuseiBO reqBo = (DataSakuseiBO)bo;

        ps.setString(1, reqBo.getDataSatblId());    // 情報転送装置ID＝データ作成対象ID
        return ps;
    }

    /**
     * <p>[概 要] SQL実行結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rs SQL実行結果のResultSet
     * @return 検索結果
     * @throws SQLException SQL例外
     */
    protected List getResult(ResultSet rs) throws SQLException {
        ResultSetWrap rsw = new ResultSetWrap(rs);
        List lst = new ArrayList();
        while (rsw.next()) {
            RECommAlarmInfoBO row = new RECommAlarmInfoBO();

            row.setCenterDivId(new CenterDivId(rsw.getString("A_CENTER_DIV_ID")));            // センタ接続装置ＩＤ
            row.setXferId(new XferId(rsw.getString("A_XFER_ID")));                            // 情報転送装置ＩＤ
            row.setSotiId(new SotiId(rsw.getString("A_XFER_ID")));                            // 情報転送装置ＩＤ（監視装置）
            row.setKsouchiRid(new KsouchiRid(rsw.getLong("A_XFER_RID")));                     // 情報転送装置履歴ＩＤ（監視装置履歴ID）
            row.setTaioubunruiCd(new TaioubunruiCd(rsw.getShortNull("A_TAIOUBUNRUI_CD")));    // 対応分類ＣＤ
            row.setBillId(new BillId(rsw.getString("A_BILL_ID")));                            // ビルＩＤ
            row.setFloorCd(new FloorCd(rsw.getShort("A_FLOOR_CD")));                          // 設置フロアＣＤ
            row.setSisnkaiSoCd(new SisnkaiCd(rsw.getShort("A_SISNKAI_CD")));                  // 資産管理会社ＣＤ
            row.setSisnjghbCd(new SisnjghbCd(rsw.getShort("A_SISNJGHB_CD")));                 // 資産管理事業本部ＣＤ
            row.setSisnjgbuCd(new SisnjgbuCd(rsw.getShort("A_SISNJGBU_CD")));                 // 資産管理事業部ＣＤ
            row.setSisnjgshCd(new SisnjgshCd(rsw.getShort("A_SISNJGSH_CD")));                 // 資産管理事業所ＣＤ
            row.setTaioubunruiNm(new TaioubunruiNm(rsw.getString("A_TAIOUBUNRUI_NM")));       // 対応分類名称
            row.setFloorNm(new FloorNm(rsw.getString("A_FLOOR_NM")));                         // 設置フロア名称
            row.setBillRid(new BillRid(rsw.getLong("A_BILL_RID")));                           // ビル履歴ＩＤ
            row.setBlrankCd(new BlrankCd(rsw.getByteNull("A_BLRANK_CD")));                    // ビルランクＣＤ
            row.setSitenCd(new SitenCd(rsw.getByte("A_SITEN_CD")));                           // ブロック支店ＣＤ
            row.setEigyoCd(new EigyoCd(rsw.getShort("A_EIGYO_CD")));                          // 県域支店ＣＤ
            row.setScCd(new ScCd(rsw.getShort("A_SC_CD")));                                   // サービスセンタＣＤ
            row.setSitenRid(new SitenRid(rsw.getLong("A_SITEN_RID")));                        // ブロック支店履歴ＩＤ
            row.setEigyoRid(new EigyoRid(rsw.getLong("A_EIGYO_RID")));                        // 県域支店履歴ＩＤ
            row.setScRid(new ScRid(rsw.getLong("A_SC_RID")));                                 // サービスセンタ履歴ＩＤ
            row.setSisnkaiSoRid(new SisnkaiRid(rsw.getLong("A_SISNKAI_RID_SOTI")));           // 資産管理会社履歴ＩＤ：装置
            row.setSisnkaiBkRid(new SisnkaiRid(rsw.getLong("A_SISNKAI_RID_BILL")));           // 資産管理会社履歴ＩＤ：ビル
            row.setSisnjgshRid(new SisnjgshRid(rsw.getLong("A_SISNJGSH_RID")));               // 資産管理事業所履歴ＩＤ
            lst.add(row);
        }
        return lst;
    }

}

/*
 * $Log: AlarmInfoSelectDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
