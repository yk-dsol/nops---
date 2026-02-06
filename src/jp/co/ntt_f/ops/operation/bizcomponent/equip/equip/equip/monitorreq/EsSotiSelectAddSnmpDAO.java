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
import jp.co.ntt_f.ops.common.bizcomponent.data.DataSaFlgConstants;
import jp.co.ntt_f.ops.common.bizcomponent.data.DataSakuseiBO;
import jp.co.ntt_f.ops.common.bizcomponent.data.EquipConstants;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.OracleDataFormatConstants;
import jp.co.ntt_f.ops.common.constants.SinsetuFlgConstants;
import jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.common.CStatusConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 監視装置差分追加のデータ取得（SNMP）のクラスです。</p>
 * <p>[詳 細] 監視装置差分検索クラスです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 坂田 一弘
 */
public final class EsSotiSelectAddSnmpDAO extends AbstractSchemaDAO implements ISelectDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EsSotiSelectAddSnmpDAO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "差分監視装置テーブル検索機能";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "EsSotiSelectAddSnmpDAO");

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
     * @param list List
     */
    public EsSotiSelectAddSnmpDAO(BusinessComponentContext context, String userId, List list) {
        super(context, FUNCTION_NAME, userId);
        this.list = list;

        StringBuffer bf = new StringBuffer();
        bf.append("SELECT ");
        bf.append(HINT + " ");
        bf.append   ("A_KSOUCHI_RID_SEQ.NEXTVAL  A_KSOUCHI_RID, ");      // 監視装置履歴ＩＤ
        bf.append   ("RAWTOHEX(A.C_RE_ID) C_RE_ID, ");                   // 監視設備・REID
        bf.append   ("RAWTOHEX(A.C_IFUNIT_ID) C_IFUNIT_ID, ");           // 監視設備・I/F変換ユニットID
        bf.append   ("RAWTOHEX(A.C_REC_ID) C_REC_ID, ");                 // 監視設備・レコードID
        bf.append   ("A.C_SITEN_CD, ");                                  // 監視設備・ブロック支店コード
        bf.append   ("A.C_EIGYO_CD, ");                                  // 監視設備・県域支店コード
        bf.append   ("A.C_SC_CD, ");                                     // 監視設備・サービスセンタコード
        bf.append   ("RAWTOHEX(A.C_BILL_ID) C_BILL_ID, ");               // 監視設備・ビルID
        bf.append   ("A.C_FLOOR_CD, ");                                  // 監視設備・フロアコード
        bf.append   ("A.C_SOTI_NM1, ");                                  // 監視設備・監視設備名称（共有）
        bf.append   ("A.C_SOTI_NM2, ");                                  // 監視設備・監視設備名称（個別）
        bf.append   ("A.C_GOKI, ");                                      // 監視設備・号器
        bf.append   ("A.C_SOTIGN_CD, ");                                 // 監視設備・装置群コード
        bf.append   ("A.C_SOTISBT_CD, ");                                // 監視設備・装置種別群コード
        bf.append   ("A.C_SOTIKBN_CD, ");                                // 監視設備・装置区分コード
        bf.append   ("A.C_KIKI_CD, ");                                   // 監視設備・機器品名コード
        bf.append   ("A.C_SIKENGRP_CD, ");                               // 監視設備・試験設備グループコード
        bf.append   ("A.C_SEIGYOGRP_CD, ");                              // 監視設備・制御設備グループコード
        bf.append   ("A.C_SINDANGRP_CD, ");                              // 監視設備・診断設備グループコード
        bf.append   ("A.C_IF_SBT, ");                                    // 監視設備・設備I/F種別
        bf.append   ("A.C_SERIAL_NO, ");                                 // 監視設備・シリアルチャネル番号
        bf.append   ("A.C_IP_ADDRESS, ");                                // 監視設備・IPアドレス
        bf.append   (EquipConstants.DEFAULT.UNIT_SU).append(" AS A_UNIT_SU, ");     // 監視装置・ユニット数
        bf.append   ("NULL AS A_UNIT_SYU_MDT, ");                        // 監視装置・ユニット数取得日時
        bf.append   ("DECODE(A.C_STATUS, ").append(CStatusConstants.MONITOR_APPROVAL).append(", ");
        bf.append       (SinsetuFlgConstants.FLAG_OFF).append(", ");
        bf.append       (SinsetuFlgConstants.FLAG_ON).append(") A_SINSETU_FLG, ");  // 監視装置・新設中試験モードフラグ
        bf.append   ("A.C_RELAY_FLG, ");                                 // リレー制御有無フラグ
        bf.append   ("NULL AS A_UNYO_FROM_DT, ");                        // 監視装置・運用開始日時
        bf.append   (GenyouFlgConstants.FLAG_ON).append(" AS A_GENYOU_FLG, ");      // 監視装置・現用フラグ
        bf.append   ("SYSDATE AS A_YUKO_FROM_DT, ");                     // 監視装置・有効開始日時
        bf.append   ("TO_DATE('").append(EquipConstants.END_BASIC_DATE).append("' ,'");
        bf.append       (OracleDataFormatConstants.ORACLE_DATE_FORMAT_FOR_TIMESTAMP);
        bf.append       ("') AS A_YUKO_END_DT, ");                       // 監視装置・有効終了日時
        bf.append   ("A.C_TIMESTAMP, ");                                 // タイムスタンプ
        bf.append   ("SYSDATE AS A_REC_TIMESTAMP, ");                    // 監視装置・レコード更新日時
        bf.append   ("'").append(EquipConstants.REC_UPDATE_ID).append("' AS A_REC_UPDATE_ID ");    // 監視装置・レコード更新者
        bf.append("FROM ");
        bf.append   (concatWkSchemaNm("TW_KANSI_KS A "));
        bf.append("WHERE ");
        bf.append   ("C_DATA_SAKUSEI_ID = ? AND "); // データ作成要求管理ＩＤ
        bf.append   ("A.C_REC_ID = ( ");
        bf.append       ("SELECT ");
        bf.append           ("C_REC_ID ");
        bf.append       ("FROM ");
        bf.append           (concatWkSchemaNm("TW_KANSI_KS "));
        bf.append       ("WHERE ");
        bf.append           ("C_DATA_SAKUSEI_ID = ? AND "); // データ作成要求管理ＩＤ
        bf.append           ("C_REC_ID = HEXTORAW(?) ");    // データ作成対象ＩＤ
        bf.append       ("MINUS ");
        bf.append       ("SELECT ");
        bf.append           ("HEXTORAW(A_SOTI_ID) ");
        bf.append       ("FROM ");
        bf.append           (concatKanshiSchemaNm("E_SOTI "));
        bf.append       ("WHERE ");
        bf.append           ("A_SOTI_ID = ? ");    // データ作成対象ＩＤ
        bf.append           ("AND ");
        bf.append           ("A_GENYOU_FLG = ").append(GenyouFlgConstants.FLAG_ON).append(" ) ");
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
        EsSotiBO esSotiBo = (EsSotiBO)bo;
        DataSakuseiBO dbo = new DataSakuseiBO(esSotiBo.getUserId(), esSotiBo.getDataSakuseiId());
        ResultSet rs = null;
        int index = 0;

        try {
            pstmt = conn.prepareStatement(selectSQL);
            pstmt.setLong(++index, esSotiBo.getDataSakuseiId());   // データ作成要求管理ＩＤ
            pstmt.setLong(++index, esSotiBo.getDataSakuseiId());   // データ作成要求管理ＩＤ
            pstmt.setString(++index, esSotiBo.getDataSatblId());          // データ作成対象ＩＤ
            pstmt.setString(++index, esSotiBo.getDataSatblId());          // データ作成対象ＩＤ
            rs = pstmt.executeQuery();

            while (rs.next()) {

                EsSotiBO row = new EsSotiBO(dbo);

                row.setKsouchiRid(rs.getBigDecimal("A_KSOUCHI_RID"));            // 監視装置履歴ＩＤ
                row.setXferId(rs.getString("C_RE_ID"));                          // 情報転送装置ＩＤ
                row.setXferunitId(rs.getString("C_IFUNIT_ID"));                  // 情報転送装置ユニットＩＤ
                row.setSotiId(rs.getString("C_REC_ID"));                         // 監視装置ＩＤ
                row.setSitenCd(rs.getBigDecimal("C_SITEN_CD"));                  // ブロック支店ＣＤ
                row.setEigyoCd(rs.getBigDecimal("C_EIGYO_CD"));                  // 県域支店ＣＤ
                row.setScCd(rs.getBigDecimal("C_SC_CD"));                        // サービスセンタＣＤ
                row.setBillId(rs.getString("C_BILL_ID"));                        // ビルＩＤ
                row.setFloorCd(rs.getBigDecimal("C_FLOOR_CD"));                  // 設置フロアＣＤ
                row.setSotNm1(rs.getString("C_SOTI_NM1"));                       // 監視装置名称(共有）
                row.setSotNm2(rs.getString("C_SOTI_NM2"));                       // 監視装置名称(個別）
                row.setGoki(rs.getBigDecimal("C_GOKI"));                         // 号器
                row.setSotignCd(rs.getBigDecimal("C_SOTIGN_CD"));                // 装置群ＣＤ
                row.setSotisbtCd(rs.getBigDecimal("C_SOTISBT_CD"));              // 装置種別群ＣＤ
                row.setSotikbnCd(rs.getBigDecimal("C_SOTIKBN_CD"));              // 装置区分ＣＤ
                row.setKikiCd(rs.getBigDecimal("C_KIKI_CD"));                    // 機器品名ＣＤ
                row.setSikengrpCd(rs.getBigDecimal("C_SIKENGRP_CD"));            // 試験設備グループＣＤ
                row.setSeigyogrpCd(rs.getBigDecimal("C_SEIGYOGRP_CD"));          // 制御設備グループＣＤ
                row.setSindangrpCd(rs.getBigDecimal("C_SINDANGRP_CD"));          // 診断設備グループＣＤ
                row.setSotiIfCd(rs.getBigDecimal("C_IF_SBT"));                   // 設備Ｉ／Ｆ種別
                row.setSerialChNo(rs.getBigDecimal("C_SERIAL_NO"));              // シリアルチャネル番号
                row.setIpAddress(rs.getString("C_IP_ADDRESS"));                  // ＩＰアドレス
                row.setSisnkaiCd(esSotiBo.getSisnkaiCd());                       // 資産管理会社ＣＤ
                row.setSisnjghbCd(esSotiBo.getSisnjghbCd());                     // 資産管理事業本部ＣＤ
                row.setSisnjgbuCd(esSotiBo.getSisnjgbuCd());                     // 資産管理事業部ＣＤ
                row.setSisnjgshCd(esSotiBo.getSisnjgshCd());                     // 資産管理事業所ＣＤ
                row.setUnitSu(rs.getBigDecimal("A_UNIT_SU"));                    // ユニット数
                row.setUnitSyuMdt(rs.getDate("A_UNIT_SYU_MDT"));                 // ユニット数取得日時
                row.setSinsetuFlg(rs.getBigDecimal("A_SINSETU_FLG"));            // 新設中試験モードフラグ
                row.setRelayFlg(rs.getBigDecimal("C_RELAY_FLG"));                // リレー制御有無フラグ
                row.setUnyoFromDt(rs.getDate("A_UNYO_FROM_DT"));                 // 運用開始日時
                row.setGenyouFlg(rs.getBigDecimal("A_GENYOU_FLG"));              // 現用フラグ
                row.setYukoFromDt(esSotiBo.getKansiIraiDt());                    // 有効開始日時
                row.setYukoEndDt(rs.getTimestamp("A_YUKO_END_DT"));              // 有効終了日時
                row.setDataTimestanp(rs.getTimestamp("C_TIMESTAMP"));            // データ作成日時
                row.setRecTimestamp(rs.getTimestamp("A_REC_TIMESTAMP"));         // レコード更新日時
                row.setRecUpdateId(rs.getString("A_REC_UPDATE_ID"));             // レコード更新者
                row.setDataSaId(esSotiBo.getDataSaId());                         // データ作成要求ＩＤ
                row.setKansiIraiId(esSotiBo.getKansiIraiId());                   // 監視依頼ＩＤ
                row.setDataSaFlg(DataSaFlgConstants.INSERT); // データ作成フラグ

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
 * $Log: EsSotiSelectAddSnmpDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
