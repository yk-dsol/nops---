package jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.generalequipremotectrl;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.MultipurpCodeManager;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.generalequipremotectrl.BillEquipRelInfo;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] ビル・設備関連情報取得クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伊藤 正顕
 */
public final class BillEquipRelInfoGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BillEquipRelInfoGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "ビル・設備関連情報取得処理";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "BillEquipRelInfoGetDAO");


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public BillEquipRelInfoGetDAO(String userId) {

        super(FUNCTION_NAME, userId);
    }


    /**
     * <p>[概 要] SQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return SQL文
     */
    protected String createSql(IBusinessObject bo) {

        // SQLの作成
        StringBuffer sql = new StringBuffer();
        sql.append("SELECT ");
        sql.append(HINT);
        sql.append(" b.A_SITEN_CD AS COLUMN1 ");
        sql.append(",b.A_EIGYO_CD AS COLUMN2 ");
        sql.append(",b.A_SC_CD AS COLUMN3 ");
        sql.append(",b.A_BILL_ID AS COLUMN4 ");
        sql.append(",b.A_BILL_NM AS COLUMN5 ");
        sql.append(",b.A_BILL_KNM AS COLUMN6 ");
        sql.append(",b.A_BLRANK_CD AS COLUMN7 ");
        sql.append(",b.A_SISNKAI_CD AS COLUMN8 ");
        sql.append(",NVL(c.A_SITEN_NM, '？？？？？') AS COLUMN9 ");
        sql.append(",NVL(d.A_EIGYO_NM, '？？？？？') AS COLUMN10 ");
        sql.append(",NVL(e.A_SC_NM, '？？？？？？？？？？') AS COLUMN11 ");
        sql.append(",NVL(f.A_SISNKAI_NM, '？？？？？？？？？？？？？？？？？？？？') AS COLUMN12 ");
        sql.append(",NVL(g.A_SISNKAI_NM, '？？？？？？？？？？？？？？？？？？？？') AS COLUMN13 ");
        sql.append(",h.A_CODE_PROP_NM AS COLUMN14 ");
        sql.append(",a.A_SOTI_ID AS COLUMN15 ");
        sql.append(",a.A_SOT_NM1 AS COLUMN16 ");
        sql.append(",a.A_SOT_NM2 AS COLUMN17 ");
        sql.append(",a.A_GOKI AS COLUMN18 ");
        sql.append(",a.A_KIKI_CD AS COLUMN19 ");
        sql.append(",a.A_SOTIKBN_CD AS COLUMN20 ");
        sql.append(",a.A_FLOOR_CD AS COLUMN21 ");
        sql.append(",a.A_SOTIGN_CD AS COLUMN22 ");
        sql.append(",a.A_SISNKAI_CD AS COLUMN23 ");
        sql.append(",a.A_SISNJGSH_CD AS COLUMN24 ");
        sql.append(",a.A_SOTI_IF_CD AS COLUMN25 ");
        sql.append(",NVL(i.A_FLOOR_NM, '？？？？？') AS COLUMN26 ");
        sql.append(",NVL(j.A_SOTIGN_NM, '？？？？？？？？？？？？') AS COLUMN27 ");
        sql.append(",NVL(k.A_SISNJGSH_NM, '？？？？？？？？？？？？？？？？？？？？') AS COLUMN28 ");
        sql.append(",a.A_SEIGYOGRP_CD AS COLUMN29 ");
        sql.append(",a.A_RELAY_FLG AS COLUMN30 ");

        sql.append("FROM ");
        sql.append(" E_SOTI a ");
        sql.append(",E_KIKIBILL b ");
        sql.append(",E_SITEN c ");
        sql.append(",E_EIGYO d ");
        sql.append(",E_SC e ");
        sql.append(",E_SISNKAI f ");
        sql.append(",E_SISNKAI g ");
        sql.append(",E_MULTIPURP_CODE h ");
        sql.append(",E_STFOOR i ");
        sql.append(",E_SOTIGN j ");
        sql.append(",E_SISNJGSH k ");

        sql.append("WHERE ");
        sql.append("     a.A_SOTI_ID = ? ");
        sql.append(" AND a.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND b.A_BILL_ID = a.A_BILL_ID ");
        sql.append(" AND b.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND c.A_SITEN_CD (+) = b.A_SITEN_CD ");
        sql.append(" AND c.A_GENYOU_FLG (+) = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND d.A_EIGYO_CD (+) = b.A_EIGYO_CD ");
        sql.append(" AND d.A_GENYOU_FLG (+) = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND e.A_SC_CD (+) = b.A_SC_CD ");
        sql.append(" AND e.A_GENYOU_FLG (+) = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND f.A_SISNKAI_CD (+) = b.A_SISNKAI_CD ");
        sql.append(" AND f.A_GENYOU_FLG (+) = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND g.A_SISNKAI_CD (+) = a.A_SISNKAI_CD ");
        sql.append(" AND g.A_GENYOU_FLG (+) = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND h.A_MULTCODE_ID (+) = " + MultipurpCodeManager.BILL_RANK);
        sql.append(" AND h.A_CODE_PROP (+) = b.A_BLRANK_CD ");
        sql.append(" AND h.A_YUKO_FROM_DT (+) <= SYSDATE ");
        sql.append(" AND h.A_YUKO_END_DT (+) > SYSDATE ");
        sql.append(" AND i.A_FLOOR_CD (+) = a.A_FLOOR_CD ");
        sql.append(" AND j.A_SOTIGN_CD (+) = a.A_SOTIGN_CD ");
        sql.append(" AND k.A_SISNJGSH_CD (+) = a.A_SISNJGSH_CD ");
        sql.append(" AND k.A_GENYOU_FLG (+) = " + GenyouFlgConstants.FLAG_ON);

        return sql.toString();
    }


    /**
     * <p>[概 要] SQLのパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ps PreparedStatementオブジェクト
     * @param bo ビジネスオブジェクト
     * @return PreparedStatementオブジェクト
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected PreparedStatement setParameter(PreparedStatement ps, IBusinessObject bo)
                    throws SQLException {

        BillEquipRelInfoGetBO paramBO = (BillEquipRelInfoGetBO) bo;

        int index = 0;
        ps.setString(++index, paramBO.getSotiId());

        return ps;
    }


    /**
     * <p>[概 要] SQL実行結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rs ResultSetオブジェクト
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected List getResult(ResultSet rs) throws SQLException {

        List list = new ArrayList();
        if (rs != null) {
            ResultSetWrap rsWrap = new ResultSetWrap(rs);
            while (rs.next()) {
                // ビル・設備関連情報
                BillEquipRelInfo rec = new BillEquipRelInfo();
                rec.setSitenCdKikiBill(rsWrap.getIntNull("COLUMN1"));
                rec.setEigyoCdKikiBill(rsWrap.getIntNull("COLUMN2"));
                rec.setScCdKikiBill(rsWrap.getIntNull("COLUMN3"));
                rec.setBillIdKikiBill(rsWrap.getString("COLUMN4"));
                rec.setBillNmKikiBill(rsWrap.getString("COLUMN5"));
                rec.setBillKnmKikiBill(rsWrap.getString("COLUMN6"));
                rec.setBlrankCdKikiBill(rsWrap.getIntNull("COLUMN7"));
                rec.setSisnkaiCdKikiBill(rsWrap.getIntNull("COLUMN8"));
                rec.setSitenNmSiten(rsWrap.getString("COLUMN9"));
                rec.setEigyoNmEigyo(rsWrap.getString("COLUMN10"));
                rec.setScNmSc(rsWrap.getString("COLUMN11"));
                rec.setSisnkaiNmSisnKaiA(rsWrap.getString("COLUMN12"));
                rec.setSisnkaiNmSisnKaiB(rsWrap.getString("COLUMN13"));
                rec.setBlrankNmMultipurpCode(rsWrap.getString("COLUMN14"));
                rec.setSotiIdSoti(rsWrap.getString("COLUMN15"));
                rec.setSotNm1Soti(rsWrap.getString("COLUMN16"));
                rec.setSotNm2Soti(rsWrap.getString("COLUMN17"));
                rec.setGokiSoti((rsWrap.getBigDecimal("COLUMN18")).intValue());
                rec.setKikiCdSoti(rsWrap.getLongNull("COLUMN19"));
                rec.setSotikbnCdSoti(rsWrap.getIntNull("COLUMN20"));
                rec.setFloorCdSoti((rsWrap.getBigDecimal("COLUMN21")).intValue());
                rec.setSotignCdSoti(rsWrap.getIntNull("COLUMN22"));
                rec.setSisnkaiCdSoti((rsWrap.getBigDecimal("COLUMN23")).intValue());
                rec.setSisnjgshCdSoti((rsWrap.getBigDecimal("COLUMN24")).intValue());
                rec.setSotiIfCdSoti(rsWrap.getIntNull("COLUMN25"));
                rec.setFloorNmStFoor(rsWrap.getString("COLUMN26"));
                rec.setSotignNmSotign(rsWrap.getString("COLUMN27"));
                rec.setSisnjgshNmSisnJgsh(rsWrap.getString("COLUMN28"));
                rec.setSeigyoGrpCd(rsWrap.getIntNull("COLUMN29"));
                rec.setRelayFlg(rsWrap.getIntNull("COLUMN30"));
                list.add(rec);
            }
        }
        return list;
    }

}

/*
 * $Log: BillEquipRelInfoGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
