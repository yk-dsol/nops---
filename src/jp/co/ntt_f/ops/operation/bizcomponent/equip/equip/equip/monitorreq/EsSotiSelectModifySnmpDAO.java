package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.monitorreq;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Collection;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.ISelectDataAccessObject;
import jp.co.ntt_f.ops.common.bizcomponent.data.AbstractSchemaDAO;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 監視装置差分更新前の監視装置ID取得（SNMP）を行なうクラスです。</p>
 * <p>[詳 細] TW_KANSIテーブル検索クラスです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2005/12/01 CWK2-0195 対応。</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 坂田 一弘
 */
public final class EsSotiSelectModifySnmpDAO extends AbstractSchemaDAO implements ISelectDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EsSotiSelectModifySnmpDAO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "差分監視装置テーブル更新前検索機能";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "EsSotiSelectModifySnmpDAO");

    /**
     * 検索用の SQL 文です。
     */
    private String selectSQL;

    /**
     * 検索結果用のListです。
     */
    private List list;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param userId ユーザID
     * @param modifyList  追加分List
     */
    public EsSotiSelectModifySnmpDAO(BusinessComponentContext context, String userId, List modifyList) {
        super(context, FUNCTION_NAME, userId);
        this.list = modifyList;

        StringBuffer bf = new StringBuffer();
        bf.append("SELECT ");
        bf.append(HINT + " ");
        bf.append   ("RAWTOHEX(A.C_REC_ID) AS SOTI_ID ");        // 監視設備レコードID
        bf.append("FROM ");
        bf.append   (concatWkSchemaNm("TW_KANSI_KS A, "));          // 監視設備
        bf.append   (concatKanshiSchemaNm("E_SOTI B "));         // 設備監視・監視装置
        bf.append("WHERE ");
        bf.append   ("A.C_DATA_SAKUSEI_ID = ? AND ");             // データ作成要求管理ID
        bf.append   ("A.C_REC_ID = HEXTORAW(?) ");        // データ作成対象ID
        bf.append   ("AND ");
        bf.append   ("B.A_SOTI_ID = RAWTOHEX(A.C_REC_ID) ");
        bf.append   ("AND ");
        bf.append   ("B.A_GENYOU_FLG = ").append(GenyouFlgConstants.FLAG_ON).append(" ");
        bf.append   ("AND ");
        bf.append   ("( ");
        bf.append       ("(B.A_SITEN_CD <> A.C_SITEN_CD OR B.A_SITEN_CD IS NULL) ");
        bf.append       ("OR ");
        bf.append       ("(B.A_EIGYO_CD <> A.C_EIGYO_CD OR B.A_EIGYO_CD IS NULL) ");
        bf.append       ("OR ");
        bf.append       ("(B.A_SC_CD <> A.C_SC_CD OR B.A_SC_CD IS NULL) ");
        bf.append       ("OR ");
        bf.append       ("B.A_FLOOR_CD <> A.C_FLOOR_CD ");
        bf.append       ("OR ");
        bf.append       ("B.A_SOT_NM1 <> A.C_SOTI_NM1 ");
        bf.append       ("OR ");
        bf.append       ("B.A_SOT_NM2 IS NOT NULL AND A.C_SOTI_NM2 IS NULL ");
        bf.append       ("OR ");
        bf.append       ("B.A_SOT_NM2 IS NULL AND A.C_SOTI_NM2 IS NOT NULL ");
        bf.append       ("OR ");
        bf.append       ("(B.A_SOT_NM2 IS NOT NULL AND A.C_SOTI_NM2 IS NOT NULL AND ");
        bf.append           ("B.A_SOT_NM2 <> A.C_SOTI_NM2) ");
        bf.append       ("OR ");
        bf.append       ("B.A_GOKI <> A.C_GOKI ");
        bf.append       ("OR ");
        bf.append       ("(B.A_SOTI_IF_CD <> A.C_IF_SBT OR B.A_SOTI_IF_CD IS NULL)");
        bf.append       ("OR ");
        bf.append       ("B.A_XFER_ID IS NOT NULL AND RAWTOHEX(A.C_RE_ID) IS NULL ");
        bf.append       ("OR ");
        bf.append       ("B.A_XFER_ID IS NULL AND RAWTOHEX(A.C_RE_ID) IS NOT NULL ");
        bf.append       ("OR ");
        bf.append       ("(B.A_XFER_ID IS NOT NULL AND RAWTOHEX(A.C_RE_ID) IS NOT NULL AND ");
        bf.append           ("B.A_XFER_ID <> RAWTOHEX(A.C_RE_ID)) ");
        bf.append       ("OR ");
        bf.append       ("B.A_XFERUNIT_ID IS NOT NULL AND RAWTOHEX(A.C_IFUNIT_ID) IS NULL ");
        bf.append       ("OR ");
        bf.append       ("B.A_XFERUNIT_ID IS NULL AND RAWTOHEX(A.C_IFUNIT_ID) IS NOT NULL ");
        bf.append       ("OR ");
        bf.append       ("(B.A_XFERUNIT_ID IS NOT NULL AND RAWTOHEX(A.C_IFUNIT_ID) IS NOT NULL AND ");
        bf.append           ("B.A_XFERUNIT_ID <> RAWTOHEX(A.C_IFUNIT_ID)) ");
        bf.append       ("OR ");
        bf.append       ("(B.A_SOTIGN_CD <> A.C_SOTIGN_CD OR B.A_SOTIGN_CD IS NULL) ");
        bf.append       ("OR ");
        bf.append       ("(B.A_SOTISBT_CD <> A.C_SOTISBT_CD OR B.A_SOTISBT_CD IS NULL) ");
        bf.append       ("OR ");
        bf.append       ("B.A_SOTIKBN_CD IS NOT NULL AND A.C_SOTIKBN_CD IS NULL ");
        bf.append       ("OR ");
        bf.append       ("B.A_SOTIKBN_CD IS NULL AND A.C_SOTIKBN_CD IS NOT NULL ");
        bf.append       ("OR ");
        bf.append       ("(B.A_SOTIKBN_CD IS NOT NULL AND A.C_SOTIKBN_CD IS NOT NULL AND ");
        bf.append           ("B.A_SOTIKBN_CD <> A.C_SOTIKBN_CD) ");
        bf.append       ("OR ");
        bf.append       ("(B.A_KIKI_CD <> A.C_KIKI_CD OR B.A_KIKI_CD IS NULL) ");
        bf.append       ("OR ");
        bf.append       ("B.A_SIKENGRP_CD IS NOT NULL AND A.C_SIKENGRP_CD IS NULL ");
        bf.append       ("OR ");
        bf.append       ("B.A_SIKENGRP_CD IS NULL AND A.C_SIKENGRP_CD IS NOT NULL ");
        bf.append       ("OR ");
        bf.append       ("(B.A_SIKENGRP_CD IS NOT NULL AND A.C_SIKENGRP_CD IS NOT NULL AND ");
        bf.append           ("B.A_SIKENGRP_CD <> A.C_SIKENGRP_CD) ");
        bf.append       ("OR ");
        bf.append       ("B.A_SEIGYOGRP_CD IS NOT NULL AND A.C_SEIGYOGRP_CD IS NULL ");
        bf.append       ("OR ");
        bf.append       ("B.A_SEIGYOGRP_CD IS NULL AND A.C_SEIGYOGRP_CD IS NOT NULL ");
        bf.append       ("OR ");
        bf.append       ("(B.A_SEIGYOGRP_CD IS NOT NULL AND A.C_SEIGYOGRP_CD IS NOT NULL AND ");
        bf.append           ("B.A_SEIGYOGRP_CD <> A.C_SEIGYOGRP_CD) ");
        bf.append       ("OR ");
        bf.append       ("B.A_SINDANGRP_CD IS NOT NULL AND A.C_SINDANGRP_CD IS NULL ");
        bf.append       ("OR ");
        bf.append       ("B.A_SINDANGRP_CD IS NULL AND A.C_SINDANGRP_CD IS NOT NULL ");
        bf.append       ("OR ");
        bf.append       ("(B.A_SINDANGRP_CD IS NOT NULL AND A.C_SINDANGRP_CD IS NOT NULL AND ");
        bf.append           ("B.A_SINDANGRP_CD <> A.C_SINDANGRP_CD) ");
        bf.append       ("OR ");
        bf.append       ("B.A_SERIAL_CH_NO IS NOT NULL AND A.C_SERIAL_NO IS NULL ");
        bf.append       ("OR ");
        bf.append       ("B.A_SERIAL_CH_NO IS NULL AND A.C_SERIAL_NO IS NOT NULL ");
        bf.append       ("OR ");
        bf.append       ("(B.A_SERIAL_CH_NO IS NOT NULL AND A.C_SERIAL_NO IS NOT NULL AND ");
        bf.append           ("B.A_SERIAL_CH_NO <> A.C_SERIAL_NO) ");
        bf.append       ("OR ");
        bf.append       ("(B.A_RELAY_FLG <> A.C_RELAY_FLG OR B.A_RELAY_FLG IS NULL) ");
        bf.append       ("OR ");
        bf.append       ("B.A_IP_ADDRESS IS NOT NULL AND A.C_IP_ADDRESS IS NULL ");
        bf.append       ("OR ");
        bf.append       ("B.A_IP_ADDRESS IS NULL AND A.C_IP_ADDRESS IS NOT NULL ");
        bf.append       ("OR ");
        bf.append       ("(B.A_IP_ADDRESS IS NOT NULL AND A.C_IP_ADDRESS IS NOT NULL AND ");
        bf.append           ("B.A_IP_ADDRESS <> A.C_IP_ADDRESS) ");
        bf.append       ("OR ");
        bf.append       (" B.A_SISNKAI_CD <> ? ");
        bf.append       ("OR ");
        bf.append       (" B.A_SISNJGHB_CD <> ? ");
        bf.append       ("OR ");
        bf.append       (" B.A_SISNJGBU_CD <> ? ");
        bf.append       ("OR ");
        bf.append       (" B.A_SISNJGSH_CD <> ? ");
        bf.append       ("OR ");
        bf.append       ("(B.A_SINSETU_FLG <> DECODE(A.C_STATUS, 3, '0', '1') OR B.A_SINSETU_FLG IS NULL) ");
        bf.append   (") ");
        selectSQL = bf.toString();
    }

    /**
     * <p>[概 要] 検索処理を行なうメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param bo ビジネスオブジェクト
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーの場合
     */
    public Collection select(DBConnection conn, IBusinessObject bo)
            throws SQLException {
        PreparedStatement pstmt = null;

        EsSotiBO dbo = (EsSotiBO)bo;
        ResultSet rs = null;
        int index = 0;

        try {
            pstmt = conn.prepareStatement(selectSQL);
            pstmt.setLong(++index, dbo.getDataSakuseiId());   // データ作成要求管理ＩＤ
            pstmt.setString(++index, dbo.getDataSatblId());        // データ作成対象ID
            pstmt.setBigDecimal(++index, dbo.getSisnkaiCd());     //資産管理会社ＣＤ
            pstmt.setBigDecimal(++index, dbo.getSisnjghbCd());    //資産管理事業本部ＣＤ
            pstmt.setBigDecimal(++index, dbo.getSisnjgbuCd());    //資産管理事業部ＣＤ
            pstmt.setBigDecimal(++index, dbo.getSisnjgshCd());    //資産管理事業所ＣＤ
            // 処理実行
            rs = pstmt.executeQuery();

            while (rs.next()) {
                EsSotiBO row = new EsSotiBO(dbo.getUserId(), dbo.getDataSakuseiId());
                row.setSotiId(rs.getString("SOTI_ID"));
                this.list.add(row);
            }

        } finally {
            if (rs != null) {
                try {
                    rs.close();
                } catch (SQLException e) {
                    writeWarningLog(e);
                }
            }
            if (pstmt != null) {
                try {
                    pstmt.close();
                } catch (SQLException e) {
                    writeWarningLog(e);
                }
            }
        }
        return list;
    }

}

/*
 * $Log: EsSotiSelectModifySnmpDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
