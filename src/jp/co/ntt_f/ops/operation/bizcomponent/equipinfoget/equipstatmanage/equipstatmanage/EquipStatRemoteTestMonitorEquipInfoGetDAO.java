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
 * <p>[概 要] 設備状態遠隔試験監視装置情報取得永続化クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 広瀬 直之
 */
class EquipStatRemoteTestMonitorEquipInfoGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EquipStatRemoteTestMonitorEquipInfoGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "EquipStatRemoteTestMonitorEquipInfoGetDAO");

    /**
     * 処理名です。
     */
    private static final String FUNCTION_NAME = "設備状態遠隔試験監視装置情報取得";

    /**
     * SQLです。
     */
    private static final String SQL = "SELECT "
                    + HINT
                    + " SOT.A_BILL_ID"
                    + ", SOT.A_SITEN_CD"
                    + ", SOT.A_EIGYO_CD"
                    + ", SOT.A_SC_CD"
                    + ", SOT.A_FLOOR_CD"
                    + ", SOT.A_SOTI_ID"
                    + ", SOT.A_SISNKAI_CD"
                    + ", SOT.A_KSOUCHI_RID"
                    + ", SOT.A_XFER_ID"
                    + ", NVL(SKA.A_SISNKAI_RID, 0) AS A_SISNKAI_RID"
                    + ", SC.A_SC_RID"
                    + ", SIT.A_SITEN_RID"
                    + ", BIL.A_BILL_RID"
                    + ", EIG.A_EIGYO_RID"
                    + ", SKM.A_SKNKOMOKU_NM"
                    + ", FR.A_FLOOR_NM"
                    + ", SKG.A_EXCL_FLG"

                    + " FROM "
                    + " E_SOTI SOT"
                    + ", E_SISNKAI SKA"
                    + ", E_SC SC"
                    + ", E_SITEN SIT"
                    + ", E_KIKIBILL BIL"
                    + ", E_EIGYO EIG"
                    + ", E_SIKENKOMOKU SKM"
                    + ", E_STFOOR FR"
                    + ", E_SIKENGROUP SKG"

                    + " WHERE SOT.A_SOTI_ID = ?"
                    + " AND SOT.A_GENYOU_FLG = ?"
                    + " AND SKA.A_SISNKAI_CD(+) = SOT.A_SISNKAI_CD"
                    + " AND SKA.A_GENYOU_FLG(+) = ?"
                    + " AND BIL.A_BILL_ID = SOT.A_BILL_ID"
                    + " AND BIL.A_GENYOU_FLG = ?"
                    + " AND SIT.A_SITEN_CD = SOT.A_SITEN_CD"
                    + " AND SIT.A_GENYOU_FLG = ?"
                    + " AND SC.A_SC_CD = SOT.A_SC_CD"
                    + " AND SC.A_GENYOU_FLG = ?"
                    + " AND EIG.A_EIGYO_CD = SOT.A_EIGYO_CD"
                    + " AND EIG.A_GENYOU_FLG = ?"
                    + " AND SKM.A_SIKENGRP_CD(+) = SOT.A_SIKENGRP_CD"
                    + " AND SKM.A_SHORI_NO(+) = ?"
                    + " AND SKM.A_US_KBN(+) <> ?"
                    + " AND FR.A_FLOOR_CD(+) = SOT.A_FLOOR_CD"
                    + " AND SKG.A_SIKENGRP_CD = SOT.A_SIKENGRP_CD";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public EquipStatRemoteTestMonitorEquipInfoGetDAO(String userId) {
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
            while (wrap.next()) {

                EquipStatRemoteTestMonitorEquipInfoGetBO rec = new EquipStatRemoteTestMonitorEquipInfoGetBO();

                rec.setBillId(wrap.getString("A_BILL_ID")); // ビルID
                rec.setSitenCd(wrap.getInt("A_SITEN_CD")); // ブロック支店CD
                rec.setEigyoCd(wrap.getInt("A_EIGYO_CD")); // 県域支店CD
                rec.setScCd(wrap.getInt("A_SC_CD")); // サービスセンタCD
                rec.setFloorCd(wrap.getInt("A_FLOOR_CD")); // 設置フロアCD
                rec.setSotiId(wrap.getString("A_SOTI_ID")); // 監視装置ID
                rec.setSisnkaiCd(wrap.getInt("A_SISNKAI_CD")); // 資産管理会社CD
                rec.setKsouchiRid(wrap.getLong("A_KSOUCHI_RID")); // 監視装置履歴ID
                rec.setXferId(wrap.getString("A_XFER_ID")); // 情報転送装置ID

                rec.setSisnkaiRid(wrap.getLong("A_SISNKAI_RID")); // 資産管理会社履歴ID
                rec.setScRid(wrap.getLong("A_SC_RID")); // サービスセンタ履歴ID
                rec.setSitenRid(wrap.getLong("A_SITEN_RID")); // ブロック支店履歴ID
                rec.setBillRid(wrap.getLong("A_BILL_RID")); // ビル履歴ID
                rec.setEigyoRid(wrap.getLong("A_EIGYO_RID")); // 県域支店履歴ID
                rec.setSknkomokuNm(wrap.getString("A_SKNKOMOKU_NM")); // 試験項目名称
                rec.setFloorNm(wrap.getString("A_FLOOR_NM")); // 設置フロア名称
                rec.setExclFlg(wrap.getInt("A_EXCL_FLG")); // 排他制御有無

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

        EquipStatRemoteTestMonitorEquipInfoGetBO paramBO = (EquipStatRemoteTestMonitorEquipInfoGetBO) bo;

        int index = 0;
        ps.setString(++index, paramBO.getSotiId());
        ps.setInt(++index, paramBO.getGenyouFlg());
        ps.setInt(++index, paramBO.getGenyouFlg());
        ps.setInt(++index, paramBO.getGenyouFlg());
        ps.setInt(++index, paramBO.getGenyouFlg());
        ps.setInt(++index, paramBO.getGenyouFlg());
        ps.setInt(++index, paramBO.getGenyouFlg());
        ps.setString(++index, paramBO.getShoriNo());
        ps.setInt(++index, paramBO.getUsKbn());

        return ps;
    }
}

/*
 * $Log: EquipStatRemoteTestMonitorEquipInfoGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */