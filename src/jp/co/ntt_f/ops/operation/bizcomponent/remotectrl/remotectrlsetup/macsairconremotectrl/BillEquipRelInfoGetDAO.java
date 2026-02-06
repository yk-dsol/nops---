package jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.macsairconremotectrl;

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
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] ビル・設備関連情報の取得永続化クラスです。</p>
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
    private static final String FUNCTION_NAME = "ビル・設備関連情報の取得";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "BillEquipRelInfoGetDAO");

    /**
     * SQLです。
     */
    private static final String SQL
                    = "SELECT "
                    + HINT
                    + " b.A_SITEN_CD AS COLUMN1"
                    + ",b.A_EIGYO_CD AS COLUMN2"
                    + ",b.A_SC_CD AS COLUMN3"
                    + ",b.A_BILL_ID AS COLUMN4"
                    + ",b.A_BILL_NM AS COLUMN5"
                    + ",b.A_BILL_KNM AS COLUMN6"
                    + ",b.A_BLRANK_CD AS COLUMN7"
                    + ",b.A_SISNKAI_CD AS COLUMN8"
                    + ",NVL(c.A_SITEN_NM, '？？？？？') AS COLUMN9"
                    + ",NVL(d.A_EIGYO_NM, '？？？？？') AS COLUMN10"
                    + ",NVL(e.A_SC_NM, '？？？？？？？？？？') AS COLUMN11"
                    + ",NVL(f.A_SISNKAI_NM, '？？？？？？？？？？？？？？？？？？？？') AS COLUMN12"
                    + ",g.A_CODE_PROP_NM AS COLUMN13"
                    + ",a.A_SOTI_ID AS COLUMN14"
                    + ",a.A_SOT_NM1 AS COLUMN15"
                    + ",a.A_SOT_NM2 AS COLUMN16"
                    + ",a.A_GOKI AS COLUMN17"
                    + ",a.A_KIKI_CD AS COLUMN18"
                    + ",a.A_SOTIKBN_CD AS COLUMN19"
                    + ",a.A_FLOOR_CD AS COLUMN20"
                    + ",a.A_SOTIGN_CD AS COLUMN21"
                    + ",a.A_SISNKAI_CD AS COLUMN22"
                    + ",a.A_SISNJGSH_CD AS COLUMN23"
                    + ",NVL(h.A_FLOOR_NM, '？？？？？') AS COLUMN24"
                    + ",NVL(i.A_SOTIGN_NM, '？？？？？？？？？？？？') AS COLUMN25"
                    + ",NVL(j.A_SISNKAI_NM, '？？？？？？？？？？？？？？？？？？？？') AS COLUMN26"
                    + ",NVL(k.A_SISNJGSH_NM, '？？？？？？？？？？？？？？？？？？？？') AS COLUMN27"
                    + " FROM"
                    + " E_SOTI a"
                    + ",E_KIKIBILL b"
                    + ",E_SITEN c"
                    + ",E_EIGYO d"
                    + ",E_SC e"
                    + ",E_SISNKAI f"
                    + ",E_MULTIPURP_CODE g"
                    + ",E_STFOOR h"
                    + ",E_SOTIGN i"
                    + ",E_SISNKAI j"
                    + ",E_SISNJGSH k"
                    + " WHERE"
                    + " a.A_SOTI_ID = ?"
                    + " AND a.A_GENYOU_FLG = ?"
                    + " AND b.A_BILL_ID = a.A_BILL_ID"
                    + " AND b.A_GENYOU_FLG = ?"
                    + " AND c.A_SITEN_CD (+) = b.A_SITEN_CD"
                    + " AND c.A_GENYOU_FLG (+) = ?"
                    + " AND d.A_EIGYO_CD (+) = b.A_EIGYO_CD"
                    + " AND d.A_GENYOU_FLG (+) = ?"
                    + " AND e.A_SC_CD (+) = b.A_SC_CD"
                    + " AND e.A_GENYOU_FLG (+) = ?"
                    + " AND f.A_SISNKAI_CD (+) = b.A_SISNKAI_CD"
                    + " AND f.A_GENYOU_FLG (+) = ?"
                    + " AND g.A_CODE_PROP (+) = b.A_BLRANK_CD"
                    + " AND g.A_MULTCODE_ID (+) = ?"
                    + " AND g.A_YUKO_FROM_DT (+) <= SYSDATE"
                    + " AND g.A_YUKO_END_DT (+) > SYSDATE"
                    + " AND h.A_FLOOR_CD (+) = a.A_FLOOR_CD"
                    + " AND i.A_SOTIGN_CD (+) = a.A_SOTIGN_CD"
                    + " AND j.A_SISNKAI_CD (+) = a.A_SISNKAI_CD"
                    + " AND j.A_GENYOU_FLG (+) = ?"
                    + " AND k.A_SISNJGSH_CD (+) = a.A_SISNJGSH_CD"
                    + " AND k.A_GENYOU_FLG (+) = ?";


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

        // SQL
        StringBuffer sql = new StringBuffer(SQL);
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

        // パラメータインデックス
        int index = 0;
        ps.setString(++index, paramBO.getSotiId()); // 監視装置ID
        ps.setInt(++index, GenyouFlgConstants.FLAG_ON); // 現用データ
        ps.setInt(++index, GenyouFlgConstants.FLAG_ON); // 現用データ
        ps.setInt(++index, GenyouFlgConstants.FLAG_ON); // 現用データ
        ps.setInt(++index, GenyouFlgConstants.FLAG_ON); // 現用データ
        ps.setInt(++index, GenyouFlgConstants.FLAG_ON); // 現用データ
        ps.setInt(++index, GenyouFlgConstants.FLAG_ON); // 現用データ
        ps.setString(++index, MultipurpCodeManager.BILL_RANK); // コードID(ビルランク)
        ps.setInt(++index, GenyouFlgConstants.FLAG_ON); // 現用データ
        ps.setInt(++index, GenyouFlgConstants.FLAG_ON); // 現用データ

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
                BillEquipRelInfoGetBO resultBO = new BillEquipRelInfoGetBO();

                // ブロック支店CD
                resultBO.setSitenCd(rsWrap.getIntNull("COLUMN1"));
                // 県域支店CD
                resultBO.setEigyoCd(rsWrap.getIntNull("COLUMN2"));
                // サービスセンタCD
                resultBO.setScCd(rsWrap.getIntNull("COLUMN3"));
                // ビルID
                resultBO.setBillId(rsWrap.getString("COLUMN4"));
                // ビル名称
                resultBO.setBillNm(rsWrap.getString("COLUMN5"));
                // ビル読み仮名称
                resultBO.setBillKnm(rsWrap.getString("COLUMN6"));
                // ビルランクCD
                resultBO.setBlrankCd(rsWrap.getIntNull("COLUMN7"));
                // 資産管理会社CD(ビル)
                resultBO.setSisnkaiBiCd(rsWrap.getIntNull("COLUMN8"));
                // ブロック支店名称
                resultBO.setSitenNm(rsWrap.getString("COLUMN9"));
                // 県域支店名称
                resultBO.setEigyoNm(rsWrap.getString("COLUMN10"));
                // サービスセンタ名称
                resultBO.setScNm(rsWrap.getString("COLUMN11"));
                // 資産管理会社名称(ビル)
                resultBO.setSisnkaiBiNm(rsWrap.getString("COLUMN12"));
                // ビルランク
                resultBO.setBlrank(rsWrap.getString("COLUMN13"));
                // 監視装置ID
                resultBO.setSotiId(rsWrap.getString("COLUMN14"));
                // 監視装置名称(共有)
                resultBO.setSotNm1(rsWrap.getString("COLUMN15"));
                // 監視装置名称(個別)
                resultBO.setSotNm2(rsWrap.getString("COLUMN16"));
                // 号器
                resultBO.setGoki((rsWrap.getBigDecimal("COLUMN17")).intValue());
                // 機器品名CD
                resultBO.setKikiCd(rsWrap.getLongNull("COLUMN18"));
                // 装置区分CD
                resultBO.setSotikbnCd(rsWrap.getIntNull("COLUMN19"));
                // 設置フロアCD
                resultBO.setFloorCd((rsWrap.getBigDecimal("COLUMN20")).intValue());
                // 装置群CD
                resultBO.setSotignCd(rsWrap.getIntNull("COLUMN21"));
                // 資産管理会社CD(設備)
                resultBO.setSisnkaiSoCd((rsWrap.getBigDecimal("COLUMN22")).intValue());
                // 資産管理事業所CD
                resultBO.setSisnjgshCd((rsWrap.getBigDecimal("COLUMN23")).intValue());
                // 設置フロア名称
                resultBO.setFloorNm(rsWrap.getString("COLUMN24"));
                // 装置群名称
                resultBO.setSotignNm(rsWrap.getString("COLUMN25"));
                // 資産管理会社名称(設備)
                resultBO.setSisnkaiSoNm(rsWrap.getString("COLUMN26"));
                // 資産管理事業所名称
                resultBO.setSisnjgshNm(rsWrap.getString("COLUMN27"));

                list.add(resultBO);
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
