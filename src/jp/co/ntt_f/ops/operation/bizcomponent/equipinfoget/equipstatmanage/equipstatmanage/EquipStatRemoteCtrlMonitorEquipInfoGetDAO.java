package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.equipstatmanage.equipstatmanage;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 設備状態遠隔制御監視装置情報取得永続化クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 広瀬 直之
 */
class EquipStatRemoteCtrlMonitorEquipInfoGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EquipStatRemoteCtrlMonitorEquipInfoGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "EquipStatRemoteCtrlMonitorEquipInfoGetDAO");

    /**
     * 処理名です。
     */
    private static final String FUNCTION_NAME = "設備状態遠隔制御監視装置情報取得";

    /**
     * SQLです。
     */
    private static final String SQL = "SELECT "
                    + HINT
                    + " SOT.A_SITEN_CD"
                    + ", SOT.A_EIGYO_CD"
                    + ", SOT.A_SC_CD"
                    + ", SOT.A_BILL_ID"
                    + ", SOT.A_FLOOR_CD"
                    + ", SOT.A_SOTI_ID"
                    + ", SOT.A_SISNKAI_CD AS A_SISNKAI_SO_CD"
                    + ", SOT.A_SOTIGN_CD"
                    + ", SOT.A_SOTISBT_CD"
                    + ", SOT.A_GOKI"
                    + ", SOT.A_KSOUCHI_RID"
                    + ", SOT.A_XFER_ID"
                    + ", SIT.A_SITEN_RID"
                    + ", EIG.A_EIGYO_RID"
                    + ", NVL(SJG.A_SISNJGSH_RID, 0) AS A_SISNJGSH_RID"
                    + ", BIL.A_SISNKAI_CD AS A_SISNKAI_BI_CD"
                    + ", BIL.A_BILL_RID"
                    + ", NVL(SKB.A_SISNKAI_RID, 0) AS A_SISNKAI_BK_RID"
                    + ", NVL(SKS.A_SISNKAI_RID, 0) AS A_SISNKAI_SO_RID"
                    + ", STG.A_SOTIGN_NM"
                    + ", STS.A_SOTISBT_NM"
                    + ", FR.A_FLOOR_NM"
                    + ", SC.A_SC_RID"

                    + " FROM "
                    + " E_SOTI SOT"
                    + ", E_SISNKAI SKS"
                    + ", E_SISNKAI SKB"
                    + ", E_SITEN SIT"
                    + ", E_EIGYO EIG"
                    + ", E_SISNJGSH SJG"
                    + ", E_SC SC"
                    + ", E_SOTIGN STG"
                    + ", E_SOTISBT STS"
                    + ", E_KIKIBILL BIL"
                    + ", E_STFOOR FR"

                    + " WHERE SOT.A_SOTI_ID = ?"
                    + " AND SOT.A_GENYOU_FLG = ?"
                    + " AND SKS.A_SISNKAI_CD(+) = SOT.A_SISNKAI_CD"
                    + " AND SKS.A_GENYOU_FLG(+) = ?"
                    + " AND SIT.A_SITEN_CD = SOT.A_SITEN_CD"
                    + " AND SIT.A_GENYOU_FLG = ?"
                    + " AND EIG.A_EIGYO_CD = SOT.A_EIGYO_CD"
                    + " AND EIG.A_GENYOU_FLG = ?"
                    + " AND SJG.A_SISNJGSH_CD(+) = SOT.A_SISNJGSH_CD"
                    + " AND SJG.A_GENYOU_FLG(+) = ?"
                    + " AND SC.A_SC_CD = SOT.A_SC_CD"
                    + " AND SC.A_GENYOU_FLG = ?"
                    + " AND STG.A_SOTIGN_CD(+) = SOT.A_SOTIGN_CD"
                    + " AND STS.A_SOTISBT_CD(+) = SOT.A_SOTISBT_CD"
                    + " AND BIL.A_BILL_ID = SOT.A_BILL_ID"
                    + " AND BIL.A_GENYOU_FLG = ?"
                    + " AND SKB.A_SISNKAI_CD(+) = BIL.A_SISNKAI_CD"
                    + " AND SKB.A_GENYOU_FLG(+) = ?"
                    + " AND FR.A_FLOOR_CD(+) = SOT.A_FLOOR_CD";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public EquipStatRemoteCtrlMonitorEquipInfoGetDAO(String userId) {
        super(FUNCTION_NAME, userId);
    }

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject bo) {
        return SQL;
    }

    /**
     * <p>[概 要] SQL実行結果を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rs 実行結果
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected List getResult(ResultSet rs) throws SQLException {

        ArrayList list = new ArrayList();
        if (rs != null) {
            ResultSetWrap wrap = new ResultSetWrap(rs);
            while (rs.next()) {

                EquipStatRemoteCtrlMonitorEquipInfoGetBO rec = new EquipStatRemoteCtrlMonitorEquipInfoGetBO();

                rec.setSitenCd(wrap.getInt("A_SITEN_CD"));
                rec.setEigyoCd(wrap.getInt("A_EIGYO_CD"));
                rec.setScCd(wrap.getInt("A_SC_CD"));
                rec.setBillId(wrap.getString("A_BILL_ID"));
                rec.setFloorCd(wrap.getInt("A_FLOOR_CD"));
                rec.setSotiId(wrap.getString("A_SOTI_ID"));
                rec.setSisnkaiSoCd(wrap.getInt("A_SISNKAI_SO_CD"));
                rec.setSotignCd(wrap.getInt("A_SOTIGN_CD"));
                rec.setSotisbtCd(wrap.getInt("A_SOTISBT_CD"));
                rec.setGoki(wrap.getInt("A_GOKI"));
                rec.setKsouchiRid(wrap.getLong("A_KSOUCHI_RID"));
                rec.setXferId(wrap.getString("A_XFER_ID"));

                rec.setSitenRid(wrap.getLong("A_SITEN_RID"));
                rec.setEigyoRid(wrap.getLong("A_EIGYO_RID"));
                rec.setSisnjgshRid(wrap.getLong("A_SISNJGSH_RID"));
                rec.setSisnkaiBiCd(wrap.getInt("A_SISNKAI_BI_CD"));
                rec.setBillRid(wrap.getLong("A_BILL_RID"));
                rec.setSisnkaiBkRid(wrap.getLongNull("A_SISNKAI_BK_RID"));
                rec.setSisnkaiSoRid(wrap.getLongNull("A_SISNKAI_SO_RID"));
                rec.setSotignNm(wrap.getString("A_SOTIGN_NM"));
                rec.setSotisbtNm(wrap.getString("A_SOTISBT_NM"));
                rec.setFloorNm(wrap.getString("A_FLOOR_NM"));
                rec.setScRid(wrap.getLong("A_SC_RID"));

                list.add(rec);
            }
        }
        return list;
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
    protected PreparedStatement setParameter(PreparedStatement ps, IBusinessObject bo) throws SQLException {

        EquipStatRemoteCtrlMonitorEquipInfoGetBO paramBO = (EquipStatRemoteCtrlMonitorEquipInfoGetBO) bo;

        int index = 0;
        ps.setString(++index, paramBO.getSotiId());
        ps.setInt(++index, paramBO.getGenyouFlg());
        ps.setInt(++index, paramBO.getGenyouFlg());
        ps.setInt(++index, paramBO.getGenyouFlg());
        ps.setInt(++index, paramBO.getGenyouFlg());
        ps.setInt(++index, paramBO.getGenyouFlg());
        ps.setInt(++index, paramBO.getGenyouFlg());
        ps.setInt(++index, paramBO.getGenyouFlg());
        ps.setInt(++index, paramBO.getGenyouFlg());

        return ps;
    }

}

/*
 * $Log: EquipStatRemoteCtrlMonitorEquipInfoGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */