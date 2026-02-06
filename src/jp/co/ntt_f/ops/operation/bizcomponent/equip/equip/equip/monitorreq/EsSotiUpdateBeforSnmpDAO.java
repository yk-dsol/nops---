package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.monitorreq;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.IInsertDataAccessObject;
import jp.co.ntt_f.ops.common.bizcomponent.data.AbstractSchemaDAO;
import jp.co.ntt_f.ops.common.bizcomponent.data.DataSaFlgConstants;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 差分の監視装置テーブルに更新前分（SNMP）を登録するクラスです。</p>
 * <p>[詳 細] ES_SOTIテーブル登録クラスです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2005/12/01 CWK2-0195 対応。</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 坂田 一弘
 */
public final class EsSotiUpdateBeforSnmpDAO extends AbstractSchemaDAO implements IInsertDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EsSotiUpdateBeforSnmpDAO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "差分監視装置テーブル更新前機能";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createInsHint("", "EsSotiUpdateBeforSnmpDAO");

    /**
     * 登録用の SQL 文です。
     */
    private String insertSQL;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param userId ユーザID
     */
    public EsSotiUpdateBeforSnmpDAO(BusinessComponentContext context, String userId) {
        super(context, FUNCTION_NAME, userId);

        StringBuffer bf = new StringBuffer();
        bf.append("INSERT ");
        bf.append(HINT + " ");
        bf.append("INTO ");
        bf.append   (concatWkSchemaNm("ES_SOTI "));
        bf.append("( ");
        bf.append   ("A_KSOUCHI_RID, ");    // 監視装置履歴ＩＤ
        bf.append   ("A_XFER_ID, ");         // 情報転送装置ＩＤ
        bf.append   ("A_XFERUNIT_ID, ");     // 情報転送装置ユニットＩＤ
        bf.append   ("A_SOTI_ID, ");         // 監視装置ＩＤ
        bf.append   ("A_SITEN_CD, ");        // ブロック支店ＣＤ
        bf.append   ("A_EIGYO_CD, ");        // 県域支店ＣＤ
        bf.append   ("A_SC_CD, ");           // サービスセンタＣＤ
        bf.append   ("A_BILL_ID, ");         // ビルＩＤ
        bf.append   ("A_FLOOR_CD, ");        // 設置フロアＣＤ
        bf.append   ("A_SOT_NM1, ");         // 監視装置名称（共有）
        bf.append   ("A_SOT_NM2, ");         // 監視装置名称（個別）
        bf.append   ("A_GOKI, ");            // 号器
        bf.append   ("A_SOTIGN_CD, ");       // 装置群ＣＤ
        bf.append   ("A_SOTISBT_CD, ");      // 装置種別群ＣＤ
        bf.append   ("A_SOTIKBN_CD, ");      // 装置区分ＣＤ
        bf.append   ("A_KIKI_CD, ");         // 機器品名ＣＤ
        bf.append   ("A_SEIGYOGRP_CD, ");    // 制御設備グループＣＤ
        bf.append   ("A_SIKENGRP_CD, ");     // 試験設備グループＣＤ
        bf.append   ("A_SINDANGRP_CD, ");    // 診断設備グループＣＤ
        bf.append   ("A_SOTI_IF_CD, ");      // 設備Ｉ／Ｆ種別
        bf.append   ("A_SERIAL_CH_NO, ");    // シリアルチャネル番号
        bf.append   ("A_IP_ADDRESS, ");      // ＩＰアドレス
        bf.append   ("A_SISNKAI_CD, ");      // 資産管理会社ＣＤ
        bf.append   ("A_SISNJGHB_CD, ");     // 資産管理事業本部ＣＤ
        bf.append   ("A_SISNJGBU_CD, ");     // 資産管理事業部ＣＤ
        bf.append   ("A_SISNJGSH_CD, ");     // 資産管理事業所ＣＤ
        bf.append   ("A_UNIT_SU, ");         // ユニット数
        bf.append   ("A_UNIT_SYU_MDT, ");    // ユニット数取得日時
        bf.append   ("A_SINSETU_FLG, ");     // 新設中試験モードフラグ
        bf.append   ("A_RELAY_FLG, ");       // リレー制御有無フラグ
        bf.append   ("A_UNYO_FROM_DT, ");    // 運用開始日時
        bf.append   ("A_GENYOU_FLG, ");      // 現用フラグ
        bf.append   ("A_YUKO_FROM_DT, ");    // 有効開始日時
        bf.append   ("A_YUKO_END_DT, ");     // 有効終了日時
        bf.append   ("A_DATA_TIMESTANP, ");  // データ作成日時
        bf.append   ("A_REC_TIMESTAMP, ");   // レコード更新日時
        bf.append   ("A_REC_UPDATE_ID, ");   // レコード更新者
        bf.append   ("A_DATA_SA_ID, ");      // データ作成要求ＩＤ
        bf.append   ("A_KANSI_IRAI_ID, ");   // 監視依頼ＩＤ
        bf.append   ("A_DATA_SA_FLG, ");                        // データ作成フラグ
        bf.append   ("A_DATA_SAKUSEI_ID) ");                    // データ作成要求管理ＩＤ
        bf.append("SELECT ");
        bf.append   ("C.A_KSOUCHI_RID, ");     // 監視装置履歴ＩＤ
        bf.append   ("C.A_XFER_ID, ");         // 情報転送装置ＩＤ
        bf.append   ("C.A_XFERUNIT_ID, ");     // 情報転送装置ユニットＩＤ
        bf.append   ("C.A_SOTI_ID, ");         // 監視装置ＩＤ
        bf.append   ("C.A_SITEN_CD, ");        // ブロック支店ＣＤ
        bf.append   ("C.A_EIGYO_CD, ");        // 県域支店ＣＤ
        bf.append   ("C.A_SC_CD, ");           // サービスセンタＣＤ
        bf.append   ("C.A_BILL_ID, ");         // ビルＩＤ
        bf.append   ("C.A_FLOOR_CD, ");        // 設置フロアＣＤ
        bf.append   ("C.A_SOT_NM1, ");         // 監視装置名称（共有）
        bf.append   ("C.A_SOT_NM2, ");         // 監視装置名称（個別）
        bf.append   ("C.A_GOKI, ");            // 号器
        bf.append   ("C.A_SOTIGN_CD, ");       // 装置群ＣＤ
        bf.append   ("C.A_SOTISBT_CD, ");      // 装置種別群ＣＤ
        bf.append   ("C.A_SOTIKBN_CD, ");      // 装置区分ＣＤ
        bf.append   ("C.A_KIKI_CD, ");         // 機器品名ＣＤ
        bf.append   ("C.A_SEIGYOGRP_CD, ");    // 制御設備グループＣＤ
        bf.append   ("C.A_SIKENGRP_CD, ");     // 試験設備グループＣＤ
        bf.append   ("C.A_SINDANGRP_CD, ");    // 診断設備グループＣＤ
        bf.append   ("C.A_SOTI_IF_CD, ");      // 設備Ｉ／Ｆ種別
        bf.append   ("C.A_SERIAL_CH_NO, ");    // シリアルチャネル番号
        bf.append   ("C.A_IP_ADDRESS, ");      // ＩＰアドレス
        bf.append   ("C.A_SISNKAI_CD, ");      // 資産管理会社ＣＤ
        bf.append   ("C.A_SISNJGHB_CD, ");     // 資産管理事業本部ＣＤ
        bf.append   ("C.A_SISNJGBU_CD, ");     // 資産管理事業部ＣＤ
        bf.append   ("C.A_SISNJGSH_CD, ");     // 資産管理事業所ＣＤ
        bf.append   ("C.A_UNIT_SU, ");         // ユニット数
        bf.append   ("C.A_UNIT_SYU_MDT, ");    // ユニット数取得日時
        bf.append   ("C.A_SINSETU_FLG, ");     // 新設中試験モードフラグ
        bf.append   ("C.A_RELAY_FLG, ");       // リレー制御有無フラグ
        bf.append   ("C.A_UNYO_FROM_DT, ");    // 運用開始日時
        bf.append   ("C.A_GENYOU_FLG, ");      // 現用フラグ
        bf.append   ("C.A_YUKO_FROM_DT, ");    // 有効開始日時
        bf.append   ("C.A_YUKO_END_DT, ");     // 有効終了日時
        bf.append   ("C.A_DATA_TIMESTANP, ");  // データ作成日時
        bf.append   ("C.A_REC_TIMESTAMP, ");   // レコード更新日時
        bf.append   ("C.A_REC_UPDATE_ID, ");   // レコード更新者
        bf.append   ("?, ");                   // データ作成要求ＩＤ
        bf.append   ("?, ");                   // 監視依頼ＩＤ
        bf.append   (DataSaFlgConstants.BEFORE_UPDATE).append(", ");    // データ作成フラグ
        bf.append   ("? ");                  // データ作成要求管理ＩＤ
        bf.append("FROM ");
        bf.append   (concatWkSchemaNm("TW_KANSI_KS A, "));        // 監視設備
        bf.append   (concatKanshiSchemaNm("E_SOTI C "));       // 設備監視・監視装置
        bf.append("WHERE ");
        bf.append   ("A.C_DATA_SAKUSEI_ID = ? AND ");             // データ作成要求管理ID
        bf.append   ("A.C_REC_ID = HEXTORAW(?) ");      // データ作成対象ＩＤ
        bf.append   ("AND ");
        bf.append   ("C.A_SOTI_ID = RAWTOHEX(A.C_REC_ID) ");
        bf.append   ("AND ");
        bf.append   ("C.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");    // 現用フラグ
        bf.append   ("AND ");
        bf.append   ("( ");
        bf.append       ("(C.A_SITEN_CD <> A.C_SITEN_CD OR C.A_SITEN_CD IS NULL) ");
        bf.append       ("OR ");
        bf.append       ("(C.A_EIGYO_CD <> A.C_EIGYO_CD OR C.A_EIGYO_CD IS NULL) ");
        bf.append       ("OR ");
        bf.append       ("(C.A_SC_CD <> A.C_SC_CD OR C.A_SC_CD IS NULL) ");
        bf.append       ("OR ");
        bf.append       ("C.A_FLOOR_CD <> A.C_FLOOR_CD ");
        bf.append       ("OR ");
        bf.append       ("C.A_SOT_NM1 <> A.C_SOTI_NM1 ");
        bf.append       ("OR ");
        bf.append       ("C.A_SOT_NM2 IS NOT NULL AND A.C_SOTI_NM2 IS NULL ");
        bf.append       ("OR ");
        bf.append       ("C.A_SOT_NM2 IS NULL AND A.C_SOTI_NM2 IS NOT NULL ");
        bf.append       ("OR ");
        bf.append       ("(C.A_SOT_NM2 IS NOT NULL AND A.C_SOTI_NM2 IS NOT NULL AND ");
        bf.append           ("C.A_SOT_NM2 <> A.C_SOTI_NM2) ");
        bf.append       ("OR ");
        bf.append       ("C.A_GOKI <> A.C_GOKI ");
        bf.append       ("OR ");
        bf.append       ("(C.A_SOTI_IF_CD <> A.C_IF_SBT OR C.A_SOTI_IF_CD IS NULL)");
        bf.append       ("OR ");
        bf.append       ("C.A_XFER_ID IS NOT NULL AND RAWTOHEX(A.C_RE_ID) IS NULL ");
        bf.append       ("OR ");
        bf.append       ("C.A_XFER_ID IS NULL AND RAWTOHEX(A.C_RE_ID) IS NOT NULL ");
        bf.append       ("OR ");
        bf.append       ("(C.A_XFER_ID IS NOT NULL AND RAWTOHEX(A.C_RE_ID) IS NOT NULL AND ");
        bf.append           ("C.A_XFER_ID <> RAWTOHEX(A.C_RE_ID)) ");
        bf.append       ("OR ");
        bf.append       ("C.A_XFERUNIT_ID IS NOT NULL AND RAWTOHEX(A.C_IFUNIT_ID) IS NULL ");
        bf.append       ("OR ");
        bf.append       ("C.A_XFERUNIT_ID IS NULL AND RAWTOHEX(A.C_IFUNIT_ID) IS NOT NULL ");
        bf.append       ("OR ");
        bf.append       ("(C.A_XFERUNIT_ID IS NOT NULL AND RAWTOHEX(A.C_IFUNIT_ID) IS NOT NULL AND ");
        bf.append           ("C.A_XFERUNIT_ID <> RAWTOHEX(A.C_IFUNIT_ID)) ");
        bf.append       ("OR ");
        bf.append       ("(C.A_SOTIGN_CD <> A.C_SOTIGN_CD OR C.A_SOTIGN_CD IS NULL) ");
        bf.append       ("OR ");
        bf.append       ("(C.A_SOTISBT_CD <> A.C_SOTISBT_CD OR C.A_SOTISBT_CD IS NULL) ");
        bf.append       ("OR ");
        bf.append       ("C.A_SOTIKBN_CD IS NOT NULL AND A.C_SOTIKBN_CD IS NULL ");
        bf.append       ("OR ");
        bf.append       ("C.A_SOTIKBN_CD IS NULL AND A.C_SOTIKBN_CD IS NOT NULL ");
        bf.append       ("OR ");
        bf.append       ("(C.A_SOTIKBN_CD IS NOT NULL AND A.C_SOTIKBN_CD IS NOT NULL AND ");
        bf.append           ("C.A_SOTIKBN_CD <> A.C_SOTIKBN_CD) ");
        bf.append       ("OR ");
        bf.append       ("(C.A_KIKI_CD <> A.C_KIKI_CD OR C.A_KIKI_CD IS NULL) ");
        bf.append       ("OR ");
        bf.append       ("C.A_SIKENGRP_CD IS NOT NULL AND A.C_SIKENGRP_CD IS NULL ");
        bf.append       ("OR ");
        bf.append       ("C.A_SIKENGRP_CD IS NULL AND A.C_SIKENGRP_CD IS NOT NULL ");
        bf.append       ("OR ");
        bf.append       ("(C.A_SIKENGRP_CD IS NOT NULL AND A.C_SIKENGRP_CD IS NOT NULL AND ");
        bf.append           ("C.A_SIKENGRP_CD <> A.C_SIKENGRP_CD) ");
        bf.append       ("OR ");
        bf.append       ("C.A_SEIGYOGRP_CD IS NOT NULL AND A.C_SEIGYOGRP_CD IS NULL ");
        bf.append       ("OR ");
        bf.append       ("C.A_SEIGYOGRP_CD IS NULL AND A.C_SEIGYOGRP_CD IS NOT NULL ");
        bf.append       ("OR ");
        bf.append       ("(C.A_SEIGYOGRP_CD IS NOT NULL AND A.C_SEIGYOGRP_CD IS NOT NULL AND ");
        bf.append           ("C.A_SEIGYOGRP_CD <> A.C_SEIGYOGRP_CD) ");
        bf.append       ("OR ");
        bf.append       ("C.A_SINDANGRP_CD IS NOT NULL AND A.C_SINDANGRP_CD IS NULL ");
        bf.append       ("OR ");
        bf.append       ("C.A_SINDANGRP_CD IS NULL AND A.C_SINDANGRP_CD IS NOT NULL ");
        bf.append       ("OR ");
        bf.append       ("(C.A_SINDANGRP_CD IS NOT NULL AND A.C_SINDANGRP_CD IS NOT NULL AND ");
        bf.append           ("C.A_SINDANGRP_CD <> A.C_SINDANGRP_CD) ");
        bf.append       ("OR ");
        bf.append       ("C.A_SERIAL_CH_NO IS NOT NULL AND A.C_SERIAL_NO IS NULL ");
        bf.append       ("OR ");
        bf.append       ("C.A_SERIAL_CH_NO IS NULL AND A.C_SERIAL_NO IS NOT NULL ");
        bf.append       ("OR ");
        bf.append       ("(C.A_SERIAL_CH_NO IS NOT NULL AND A.C_SERIAL_NO IS NOT NULL AND ");
        bf.append           ("C.A_SERIAL_CH_NO <> A.C_SERIAL_NO) ");
        bf.append       ("OR ");
        bf.append       ("(C.A_RELAY_FLG <> A.C_RELAY_FLG OR C.A_RELAY_FLG IS NULL) ");
        bf.append       ("OR ");
        bf.append       ("C.A_IP_ADDRESS IS NOT NULL AND A.C_IP_ADDRESS IS NULL ");
        bf.append       ("OR ");
        bf.append       ("C.A_IP_ADDRESS IS NULL AND A.C_IP_ADDRESS IS NOT NULL ");
        bf.append       ("OR ");
        bf.append       ("(C.A_IP_ADDRESS IS NOT NULL AND A.C_IP_ADDRESS IS NOT NULL AND ");
        bf.append           ("C.A_IP_ADDRESS <> A.C_IP_ADDRESS) ");
        bf.append       ("OR ");
        bf.append       (" C.A_SISNKAI_CD <> ? ");
        bf.append       ("OR ");
        bf.append       (" C.A_SISNJGHB_CD <> ? ");
        bf.append       ("OR ");
        bf.append       (" C.A_SISNJGBU_CD <> ? ");
        bf.append       ("OR ");
        bf.append       (" C.A_SISNJGSH_CD <> ? ");
        bf.append       ("OR ");
        bf.append       ("(C.A_SINSETU_FLG <> DECODE(A.C_STATUS, 3, '0', '1') OR C.A_SINSETU_FLG IS NULL) ");
        bf.append   (") ");
        insertSQL = bf.toString();
    }

    /**
     * <p>[概 要] 登録処理を行なうメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param bo ビジネスオブジェクト
     * @return 登録件数
     * @throws SQLException データベースアクセスエラーの場合
     */
    public int insert(DBConnection conn, IBusinessObject bo)
            throws SQLException {
        PreparedStatement pstmt = null;
        int count = 0;
        int index = 0;
        EsSotiBO dbo = (EsSotiBO)bo;

        try {
            pstmt = conn.prepareStatement(insertSQL);
            pstmt.setLong(++index, dbo.getDataSaId());      // データ作成要求ＩＤ
            pstmt.setLong(++index, dbo.getKansiIraiId());   // 監視依頼ＩＤ
            pstmt.setLong(++index, dbo.getDataSakuseiId());   // データ作成要求管理ＩＤ
            pstmt.setLong(++index, dbo.getDataSakuseiId());   // データ作成要求管理ＩＤ
            pstmt.setString(++index, dbo.getDataSatblId());       // データ作成対象ＩＤ
            pstmt.setBigDecimal(++index, dbo.getSisnkaiCd());     //資産管理会社ＣＤ
            pstmt.setBigDecimal(++index, dbo.getSisnjghbCd());    //資産管理事業本部ＣＤ
            pstmt.setBigDecimal(++index, dbo.getSisnjgbuCd());    //資産管理事業部ＣＤ
            pstmt.setBigDecimal(++index, dbo.getSisnjgshCd());    //資産管理事業所ＣＤ
            count = pstmt.executeUpdate();
        } finally {
            if (pstmt != null) {
                try {
                    pstmt.close();
                } catch (SQLException e) {
                    writeWarningLog(e);
                }
            }
        }
        return count;
    }

}

/*
 * $Log: EsSotiUpdateBeforSnmpDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
