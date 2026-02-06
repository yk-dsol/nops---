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
import jp.co.ntt_f.ops.common.bizcomponent.data.DataSakuseiBO;
import jp.co.ntt_f.ops.common.bizcomponent.data.EquipConstants;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.OracleDataFormatConstants;
import jp.co.ntt_f.ops.common.constants.SinsetuFlgConstants;
import jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.common.CStatusConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 監視装置差分追加のデータ取得（RE）のクラスです。</p>
 * <p>[詳 細] 監視装置差分検索クラスです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 坂田 一弘
 */
public final class EsSotiInsertSelectReDAO extends AbstractSchemaDAO implements ISelectDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EsSotiInsertSelectReDAO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "監視装置テーブル更新追加分機能";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "EsSotiInsertSelectReDAO");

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
    public EsSotiInsertSelectReDAO(BusinessComponentContext context, String userId) {
        super(context, FUNCTION_NAME, userId);

        StringBuffer bf = new StringBuffer();
        bf.append("SELECT ");
        bf.append(HINT + " ");
        bf.append   ("A_KSOUCHI_RID_SEQ.NEXTVAL A_KSOUCHI_RID, ");   // 監視装置履歴ＩＤ
        bf.append   ("RAWTOHEX(C_RE_ID) A_XFER_ID, ");               // 情報転送装置ＩＤ
        bf.append   ("RAWTOHEX(C_IFUNIT_ID) A_XFERUNIT_ID, ");       // 情報転送装置ユニットＩＤ
        bf.append   ("RAWTOHEX(C_REC_ID) A_SOTI_ID, ");              // 監視装置ＩＤ
        bf.append   ("C_SITEN_CD A_SITEN_CD, ");                     // ブロック支店ＣＤ
        bf.append   ("C_EIGYO_CD A_EIGYO_CD, ");                     // 県域支店ＣＤ
        bf.append   ("C_SC_CD A_SC_CD, ");                           // サービスセンタＣＤ
        bf.append   ("RAWTOHEX(C_BILL_ID) A_BILL_ID, ");             // ビルＩＤ
        bf.append   ("C_FLOOR_CD A_FLOOR_CD, ");                     // 設置フロアＣＤ
        bf.append   ("C_SOTI_NM1 A_SOT_NM1, ");                      // 監視装置名称(共有）
        bf.append   ("C_SOTI_NM2 A_SOT_NM2, ");                      // 監視装置名称(個別）
        bf.append   ("C_GOKI A_GOKI, ");                             // 号器
        bf.append   ("C_SOTIGN_CD A_SOTIGN_CD, ");                   // 装置群ＣＤ
        bf.append   ("C_SOTISBT_CD A_SOTISBT_CD, ");                 // 装置種別群ＣＤ
        bf.append   ("C_SOTIKBN_CD A_SOTIKBN_CD, ");                 // 装置区分ＣＤ
        bf.append   ("C_KIKI_CD A_KIKI_CD, ");                       // 機器品名ＣＤ
        bf.append   ("C_SIKENGRP_CD A_SIKENGRP_CD, ");               // 試験設備グループＣＤ
        bf.append   ("C_SEIGYOGRP_CD A_SEIGYOGRP_CD, ");             // 制御設備グループＣＤ
        bf.append   ("C_SINDANGRP_CD A_SINDANGRP_CD, ");             // 診断設備グループＣＤ
        bf.append   ("C_IF_SBT A_SOTI_IF_CD, ");                     // 設備Ｉ／Ｆ種別
        bf.append   ("C_SERIAL_NO A_SERIAL_CH_NO, ");                // シリアルチャネル番号
        bf.append   ("C_IP_ADDRESS A_IP_ADDRESS, ");                 // ＩＰアドレス
        bf.append   (EquipConstants.DEFAULT.UNIT_SU).append(" A_UNIT_SU, ");    // ユニット数
        bf.append   ("'' A_UNIT_SYU_MDT, ");                         // ユニット数取得日時
        bf.append   ("DECODE(C_STATUS, ").append(CStatusConstants.MONITOR_APPROVAL).append(", ");
        bf.append       (SinsetuFlgConstants.FLAG_OFF).append(", ");
        bf.append       (SinsetuFlgConstants.FLAG_ON).append(") A_SINSETU_FLG, ");  // 新設中試験モードフラグ
        bf.append   ("C_RELAY_FLG A_RELAY_FLG, ");                   // リレー制御有無フラグ
        bf.append   ("'' A_UNYO_FROM_DT, ");                         // 運用開始日時
        bf.append   (GenyouFlgConstants.FLAG_ON).append(" A_GENYOU_FLG, ");    // 現用フラグ
        bf.append   ("SYSDATE A_YUKO_FROM_DT, ");                    // 有効開始日時
        bf.append   ("TO_DATE('").append(EquipConstants.END_BASIC_DATE).append("' ,'");
        bf.append       (OracleDataFormatConstants.ORACLE_DATE_FORMAT_FOR_TIMESTAMP);
        bf.append       ("') A_YUKO_END_DT, ");                      // 有効終了日時
        bf.append   ("C_TIMESTAMP A_DATA_TIMESTANP, ");              // データ作成日時
        bf.append   ("SYSDATE A_REC_TIMESTAMP, ");                   // レコード更新日時
        bf.append   ("'").append(EquipConstants.REC_UPDATE_ID).append("' A_REC_UPDATE_ID, ");    // レコード更新者
        bf.append   ("C_DATA_SA_ID A_DATA_SA_ID, ");
        bf.append   ("C_KANSI_IRAI_ID A_KANSI_IRAI_ID, ");
        bf.append   (DataSaFlgConstants.INSERT).append(" A_DATA_SA_FLG ");
        bf.append("FROM ");
        bf.append   (concatWkSchemaNm("TW_KANSI_KS "));
        bf.append("WHERE ");
        bf.append   ("C_REC_ID IN ( ");
        bf.append       ("SELECT ");
        bf.append           ("C_REC_ID ");
        bf.append       ("FROM ");
        bf.append           (concatWkSchemaNm("TW_KANSI_KS "));
        bf.append       ("WHERE ");
        bf.append           ("C_REC_ID = HEXTORAW(?) ");  // 監視装置ID
        bf.append           ("AND ");
        bf.append           ("C_DATA_SAKUSEI_ID = ? ");    // データ作成要求管理ID
        bf.append       ("MINUS ");
        bf.append       ("SELECT ");
        bf.append           ("HEXTORAW(A_SOTI_ID) ");
        bf.append       ("FROM ");
        bf.append            (concatKanshiSchemaNm("E_SOTI "));
        bf.append       ("WHERE ");
        bf.append           ("A_SOTI_ID = ? ");   // 監視装置ID
        bf.append           ("AND ");
        bf.append           ("A_GENYOU_FLG = ").append(GenyouFlgConstants.FLAG_ON).append(") ");
        bf.append   ("AND ");
        bf.append   ("C_DATA_SAKUSEI_ID = ? ");    // データ作成要求管理ID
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
        ResultSet rs = null;
        ArrayList lst = new ArrayList();
        int index = 0;
        EsSotiBO esSotiUniqueBo = (EsSotiBO)bo;

        try {
            pstmt = conn.prepareStatement(selectSQL);
            pstmt.setString(++index, esSotiUniqueBo.getSotiId());
            pstmt.setLong(++index, esSotiUniqueBo.getDataSakuseiId()); // データ作成要求管理ID
            pstmt.setString(++index, esSotiUniqueBo.getSotiId());
            pstmt.setLong(++index, esSotiUniqueBo.getDataSakuseiId()); // データ作成要求管理ID
            rs = pstmt.executeQuery();

            while (rs.next()) {
                DataSakuseiBO dataSakuseiBo
                        = new DataSakuseiBO(esSotiUniqueBo.getUserId(), esSotiUniqueBo.getDataSakuseiId());
                EsSotiBO esSotiBo = new EsSotiBO(dataSakuseiBo);
                esSotiBo.setKsouchiRid(rs.getBigDecimal("A_KSOUCHI_RID"));
                esSotiBo.setXferId(rs.getString("A_XFER_ID"));                     // 情報転送装置ＩＤ
                esSotiBo.setXferunitId(rs.getString("A_XFERUNIT_ID"));             // 情報転送装置ユニットＩＤ
                esSotiBo.setSotiId(rs.getString("A_SOTI_ID"));                     // 監視装置ＩＤ
                esSotiBo.setSitenCd(rs.getBigDecimal("A_SITEN_CD"));               // ブロック支店ＣＤ
                esSotiBo.setEigyoCd(rs.getBigDecimal("A_EIGYO_CD"));               // 県域支店ＣＤ
                esSotiBo.setScCd(rs.getBigDecimal("A_SC_CD"));                     // サービスセンタＣＤ
                esSotiBo.setBillId(rs.getString("A_BILL_ID"));                     // ビルＩＤ
                esSotiBo.setFloorCd(rs.getBigDecimal("A_FLOOR_CD"));               // 設置フロアＣＤ
                esSotiBo.setSotNm1(rs.getString("A_SOT_NM1"));                     // 監視装置名称(共有）
                esSotiBo.setSotNm2(rs.getString("A_SOT_NM2"));                     // 監視装置名称(個別）
                esSotiBo.setGoki(rs.getBigDecimal("A_GOKI"));                      // 号器
                esSotiBo.setSotignCd(rs.getBigDecimal("A_SOTIGN_CD"));             // 装置群ＣＤ
                esSotiBo.setSotisbtCd(rs.getBigDecimal("A_SOTISBT_CD"));           // 装置種別群ＣＤ
                esSotiBo.setSotikbnCd(rs.getBigDecimal("A_SOTIKBN_CD"));           // 装置区分ＣＤ
                esSotiBo.setKikiCd(rs.getBigDecimal("A_KIKI_CD"));                 // 機器品名ＣＤ
                esSotiBo.setSeigyogrpCd(rs.getBigDecimal("A_SEIGYOGRP_CD"));       // 制御設備グループＣＤ
                esSotiBo.setSikengrpCd(rs.getBigDecimal("A_SIKENGRP_CD"));         // 試験設備グループＣＤ
                esSotiBo.setSindangrpCd(rs.getBigDecimal("A_SINDANGRP_CD"));       // 診断設備グループＣＤ
                esSotiBo.setSotiIfCd(rs.getBigDecimal("A_SOTI_IF_CD"));            // 設備Ｉ／Ｆ種別
                esSotiBo.setSerialChNo(rs.getBigDecimal("A_SERIAL_CH_NO"));        // シリアルチャネル番号
                esSotiBo.setIpAddress(rs.getString("A_IP_ADDRESS"));               // ＩＰアドレス
                esSotiBo.setSisnkaiCd(esSotiUniqueBo.getSisnkaiCd());              // 資産管理会社ＣＤ
                esSotiBo.setSisnjghbCd(esSotiUniqueBo.getSisnjghbCd());            // 資産管理事業本部ＣＤ
                esSotiBo.setSisnjgbuCd(esSotiUniqueBo.getSisnjgbuCd());            // 資産管理事業部ＣＤ
                esSotiBo.setSisnjgshCd(esSotiUniqueBo.getSisnjgshCd());            // 資産管理事業所ＣＤ
                esSotiBo.setUnitSu(rs.getBigDecimal("A_UNIT_SU"));                 // ユニット数
                esSotiBo.setUnitSyuMdt(rs.getDate("A_UNIT_SYU_MDT"));              // ユニット数取得日時
                esSotiBo.setSinsetuFlg(rs.getBigDecimal("A_SINSETU_FLG"));         // 新設中試験モードフラグ
                esSotiBo.setRelayFlg(rs.getBigDecimal("A_RELAY_FLG"));             // リレー制御有無フラグ
                esSotiBo.setUnyoFromDt(rs.getDate("A_UNYO_FROM_DT"));              // 運用開始日時
                esSotiBo.setGenyouFlg(rs.getBigDecimal("A_GENYOU_FLG"));           // 現用フラグ
                esSotiBo.setYukoFromDt(esSotiUniqueBo.getKansiIraiDt());           // 有効開始日時
                esSotiBo.setYukoEndDt(rs.getTimestamp("A_YUKO_END_DT"));           // 有効終了日時
                esSotiBo.setDataTimestanp(rs.getTimestamp("A_DATA_TIMESTANP"));    // データ作成日時
                esSotiBo.setRecTimestamp(rs.getTimestamp("A_REC_TIMESTAMP"));      // レコード更新日時
                esSotiBo.setRecUpdateId(rs.getString("A_REC_UPDATE_ID"));          // レコード更新者
                esSotiBo.setDataSaId(rs.getLong("A_DATA_SA_ID"));            // データ作成要求ＩＤ
                esSotiBo.setKansiIraiId(rs.getLong("A_KANSI_IRAI_ID"));      // 監視依頼ＩＤ
                esSotiBo.setDataSaFlg(rs.getInt("A_DATA_SA_FLG"));          // データ作成フラグ

                lst.add(esSotiBo);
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
 * $Log: EsSotiInsertSelectReDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
