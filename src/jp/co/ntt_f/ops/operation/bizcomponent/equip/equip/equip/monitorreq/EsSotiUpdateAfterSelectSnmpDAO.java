package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.monitorreq;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collection;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.ISelectDataAccessObject;
import jp.co.ntt_f.ops.common.bizcomponent.data.AbstractSchemaDAO;
import jp.co.ntt_f.ops.common.bizcomponent.data.DataSaFlgConstants;
import jp.co.ntt_f.ops.common.bizcomponent.data.EquipConstants;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.SinsetuFlgConstants;
import jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.common.CStatusConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 監視装置差分更新後のデータ取得（SNMP）のクラスです。</p>
 * <p>[詳 細] 監視装置差分情報検索クラスです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2005/12/01 CWK2-0195 対応。</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 坂田 一弘
 */
public final class EsSotiUpdateAfterSelectSnmpDAO extends AbstractSchemaDAO implements ISelectDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EsSotiUpdateAfterSelectSnmpDAO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "差分監視装置テーブル更新後機能";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "EsSotiUpdateAfterSelectSnmpDAO");

    /**
     * 検索用の SQL 文です。
     */
    private String selectSQL;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param userId ユーザID
     */
    public EsSotiUpdateAfterSelectSnmpDAO(BusinessComponentContext context, String userId) {
        super(context, FUNCTION_NAME, userId);

        StringBuffer bf = new StringBuffer();
        bf.append("SELECT ");
        bf.append(HINT + " ");
        bf.append   ("A_KSOUCHI_RID_SEQ.NEXTVAL A_KSOUCHI_RID, ");             // 監視装置・監視装置履歴ＩＤ
        bf.append   ("RAWTOHEX(A.C_RE_ID) A_XFER_ID, ");                       // 監視設備・REID
        bf.append   ("RAWTOHEX(A.C_IFUNIT_ID) A_XFERUNIT_ID, ");               // 監視設備・I/F変換ユニットID
        bf.append   ("RAWTOHEX(A.C_REC_ID) A_SOTI_ID, ");                      // 監視設備・レコードID
        bf.append   ("A.C_SITEN_CD A_SITEN_CD, ");                             // 監視設備・ブロック支店コード
        bf.append   ("A.C_EIGYO_CD A_EIGYO_CD, ");                             // 監視設備・県域支店コード
        bf.append   ("A.C_SC_CD A_SC_CD, ");                                   // 監視設備・サービスセンタコード
        bf.append   ("RAWTOHEX(A.C_BILL_ID) A_BILL_ID, ");                     // 監視設備・ビルID
        bf.append   ("A.C_FLOOR_CD A_FLOOR_CD, ");                             // 監視設備・フロアコード
        bf.append   ("A.C_SOTI_NM1 A_SOT_NM1, ");                              // 監視設備・監視設備名称（共有）
        bf.append   ("A.C_SOTI_NM2 A_SOT_NM2, ");                              // 監視設備・監視設備名称（個別）
        bf.append   ("A.C_GOKI A_GOKI, ");                                     // 監視設備・号器
        bf.append   ("A.C_SOTIGN_CD A_SOTIGN_CD, ");                           // 監視設備・装置群コード
        bf.append   ("A.C_SOTISBT_CD A_SOTISBT_CD, ");                         // 監視設備・装置種別群コード
        bf.append   ("A.C_SOTIKBN_CD A_SOTIKBN_CD, ");                         // 監視設備・装置区分コード
        bf.append   ("A.C_KIKI_CD A_KIKI_CD, ");                               // 監視設備・機器品名コード
        bf.append   ("A.C_SIKENGRP_CD A_SIKENGRP_CD, ");                       // 監視設備・試験設備グループコード
        bf.append   ("A.C_SEIGYOGRP_CD A_SEIGYOGRP_CD, ");                     // 監視設備・制御設備グループコード
        bf.append   ("A.C_SINDANGRP_CD A_SINDANGRP_CD, ");                     // 監視設備・診断設備グループコード
        bf.append   ("A.C_IF_SBT A_SOTI_IF_CD, ");                             // 監視設備・設備I/F種別
        bf.append   ("A.C_SERIAL_NO A_SERIAL_CH_NO, ");                        // 監視設備・シリアルチャネル番号
        bf.append   ("A.C_IP_ADDRESS A_IP_ADDRESS, ");                         // 監視設備・IPアドレス
        bf.append   ("C.A_UNIT_SU A_UNIT_SU, ");                               // 監視装置・ユニット数
        bf.append   ("C.A_UNIT_SYU_MDT A_UNIT_SYU_MDT, ");                     // 監視装置・ユニット数取得日時
        bf.append   ("DECODE(A.C_STATUS, ").append(CStatusConstants.MONITOR_APPROVAL).append(" , ");
        bf.append       (SinsetuFlgConstants.FLAG_OFF).append(" , ");
        bf.append       (SinsetuFlgConstants.FLAG_ON).append(" ) A_SINSETU_FLG, ");    // 監視装置・新設中試験モードフラグ
        bf.append   ("A.C_RELAY_FLG A_RELAY_FLG, ");                           // 監視設備・リレー制御有無フラグ
        bf.append   ("C.A_UNYO_FROM_DT A_UNYO_FROM_DT, ");                     // 監視装置・運用開始日時
        bf.append   ("C.A_GENYOU_FLG A_GENYOU_FLG, ");                         // 監視装置・現用フラグ
        bf.append   ("C.A_YUKO_FROM_DT A_YUKO_FROM_DT, ");                     // 監視装置・有効開始日時
        bf.append   ("C.A_YUKO_END_DT A_YUKO_END_DT, ");                       // 監視装置・有効終了日時
        bf.append   ("A.C_TIMESTAMP A_DATA_TIMESTANP, ");                      // 監視設備・タイムスタンプ
        bf.append   ("SYSDATE A_REC_TIMESTAMP, ");                             // 監視装置・レコード更新日時
        bf.append   ("'").append(EquipConstants.REC_UPDATE_ID).append("' A_REC_UPDATE_ID, ");    // 監視装置・レコード更新者
        bf.append   ("A.C_DATA_SA_ID A_DATA_SA_ID, ");                         // 監視設備・データ作成要求ＩＤ
        bf.append   ("A.C_KANSI_IRAI_ID A_KANSI_IRAI_ID, ");                   // 監視設備・監視依頼ＩＤ
        bf.append   (DataSaFlgConstants.AFTER_UPDATE).append(" A_DATA_SA_FLG ");    // データ作成フラグ
        bf.append("FROM ");
        bf.append   (concatWkSchemaNm("TW_KANSI_KS A, "));
        bf.append   (concatKanshiSchemaNm("E_SOTI C "));
        bf.append("WHERE ");
        bf.append   ("A.C_DATA_SAKUSEI_ID = ? AND ");             // データ作成要求管理ID
        bf.append   ("A.C_REC_ID = HEXTORAW(?) ");     // データ作成対象ＩＤ
        bf.append   ("AND ");
        bf.append   ("C.A_SOTI_ID = RAWTOHEX(A.C_REC_ID) ");
        bf.append   ("AND ");
        bf.append   ("C.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");                   // 現用フラグ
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
        selectSQL = bf.toString();
    }

    /**
     * <p>[概 要] 検索処理を行なうメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param bo ビジネスオブジェクト
     * @return 検索件数
     * @throws SQLException データベースアクセスエラーの場合
     */
    public Collection select(DBConnection conn, IBusinessObject bo)
            throws SQLException {
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        ArrayList lst = new ArrayList();
        int index = 0;

        EsSotiBO esSotiBO = (EsSotiBO)bo;

        try {
            pstmt = conn.prepareStatement(selectSQL);
            pstmt.setLong(++index, esSotiBO.getDataSakuseiId());   // データ作成要求管理ＩＤ
            pstmt.setString(++index, esSotiBO.getDataSatblId());      // データ作成対象ＩＤ
            pstmt.setBigDecimal(++index, esSotiBO.getSisnkaiCd());     //資産管理会社ＣＤ
            pstmt.setBigDecimal(++index, esSotiBO.getSisnjghbCd());    //資産管理事業本部ＣＤ
            pstmt.setBigDecimal(++index, esSotiBO.getSisnjgbuCd());    //資産管理事業部ＣＤ
            pstmt.setBigDecimal(++index, esSotiBO.getSisnjgshCd());    //資産管理事業所ＣＤ
            rs = pstmt.executeQuery();

            while (rs.next()) {
                EsSotiBO newEsSotiBo = new EsSotiBO(esSotiBO.getUserId(), esSotiBO.getDataSakuseiId());
                newEsSotiBo.setKsouchiRid(rs.getBigDecimal("A_KSOUCHI_RID"));
                newEsSotiBo.setXferId(rs.getString("A_XFER_ID"));                   // 情報転送装置ＩＤ
                newEsSotiBo.setXferunitId(rs.getString("A_XFERUNIT_ID"));           // 情報転送装置ユニットＩＤ
                newEsSotiBo.setSotiId(rs.getString("A_SOTI_ID"));                   // 監視装置ＩＤ
                newEsSotiBo.setSitenCd(rs.getBigDecimal("A_SITEN_CD"));             // ブロック支店ＣＤ
                newEsSotiBo.setEigyoCd(rs.getBigDecimal("A_EIGYO_CD"));             // 県域支店ＣＤ
                newEsSotiBo.setScCd(rs.getBigDecimal("A_SC_CD"));                   // サービスセンタＣＤ
                newEsSotiBo.setBillId(rs.getString("A_BILL_ID"));                   // ビルＩＤ
                newEsSotiBo.setFloorCd(rs.getBigDecimal("A_FLOOR_CD"));             // 設置フロアＣＤ
                newEsSotiBo.setSotNm1(rs.getString("A_SOT_NM1"));                   // 監視装置名称(共有）
                newEsSotiBo.setSotNm2(rs.getString("A_SOT_NM2"));                   // 監視装置名称(個別）
                newEsSotiBo.setGoki(rs.getBigDecimal("A_GOKI"));                    // 号器
                newEsSotiBo.setSotignCd(rs.getBigDecimal("A_SOTIGN_CD"));           // 装置群ＣＤ
                newEsSotiBo.setSotisbtCd(rs.getBigDecimal("A_SOTISBT_CD"));         // 装置種別群ＣＤ
                newEsSotiBo.setSotikbnCd(rs.getBigDecimal("A_SOTIKBN_CD"));         // 装置区分ＣＤ
                newEsSotiBo.setKikiCd(rs.getBigDecimal("A_KIKI_CD"));               // 機器品名ＣＤ
                newEsSotiBo.setSeigyogrpCd(rs.getBigDecimal("A_SEIGYOGRP_CD"));     // 制御設備グループＣＤ
                newEsSotiBo.setSikengrpCd(rs.getBigDecimal("A_SIKENGRP_CD"));       // 試験設備グループＣＤ
                newEsSotiBo.setSindangrpCd(rs.getBigDecimal("A_SINDANGRP_CD"));     // 診断設備グループＣＤ
                newEsSotiBo.setSotiIfCd(rs.getBigDecimal("A_SOTI_IF_CD"));          // 設備Ｉ／Ｆ種別
                newEsSotiBo.setSerialChNo(rs.getBigDecimal("A_SERIAL_CH_NO"));      // シリアルチャネル番号
                newEsSotiBo.setIpAddress(rs.getString("A_IP_ADDRESS"));             // ＩＰアドレス
                newEsSotiBo.setSisnkaiCd(esSotiBO.getSisnkaiCd());                  // 資産管理会社ＣＤ
                newEsSotiBo.setSisnjghbCd(esSotiBO.getSisnjghbCd());                // 資産管理事業本部ＣＤ
                newEsSotiBo.setSisnjgbuCd(esSotiBO.getSisnjgbuCd());                // 資産管理事業部ＣＤ
                newEsSotiBo.setSisnjgshCd(esSotiBO.getSisnjgshCd());                // 資産管理事業所ＣＤ
                newEsSotiBo.setUnitSu(rs.getBigDecimal("A_UNIT_SU"));               // ユニット数
                newEsSotiBo.setUnitSyuMdt(rs.getDate("A_UNIT_SYU_MDT"));            // ユニット数取得日時
                newEsSotiBo.setSinsetuFlg(rs.getBigDecimal("A_SINSETU_FLG"));       // 新設中試験モードフラグ
                newEsSotiBo.setRelayFlg(rs.getBigDecimal("A_RELAY_FLG"));           // リレー制御有無フラグ
                newEsSotiBo.setUnyoFromDt(rs.getDate("A_UNYO_FROM_DT"));            // 運用開始日時
                newEsSotiBo.setGenyouFlg(rs.getBigDecimal("A_GENYOU_FLG"));         // 現用フラグ
                newEsSotiBo.setYukoFromDt(esSotiBO.getKansiIraiDt());               // 有効終了日時
                newEsSotiBo.setYukoEndDt(rs.getTimestamp("A_YUKO_END_DT"));         // 有効終了日時
                newEsSotiBo.setDataTimestanp(rs.getTimestamp("A_DATA_TIMESTANP"));  // データ作成日時
                newEsSotiBo.setRecTimestamp(rs.getTimestamp("A_REC_TIMESTAMP"));    // レコード更新日時
                newEsSotiBo.setRecUpdateId(rs.getString("A_REC_UPDATE_ID"));        // レコード更新者
                newEsSotiBo.setDataSaId(rs.getLong("A_DATA_SA_ID"));          // データ作成要求ＩＤ
                newEsSotiBo.setKansiIraiId(rs.getLong("A_KANSI_IRAI_ID"));    // 監視依頼ＩＤ
                newEsSotiBo.setDataSaFlg(rs.getInt("A_DATA_SA_FLG"));        // データ作成フラグ
                newEsSotiBo.setDataSakuseiId(esSotiBO.getDataSakuseiId());
                lst.add(newEsSotiBo);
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
        return lst;
    }

}

/*
 * $Log: EsSotiUpdateAfterSelectSnmpDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
