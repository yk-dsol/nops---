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
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 監視装置差分削除のデータ取得（SNMP）のクラスです。</p>
 * <p>[詳 細] 監視装置差分検索クラスです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 坂田 一弘
 */
public final class EsSotiDeleteSelectSnmpDAO extends AbstractSchemaDAO implements ISelectDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EsSotiDeleteSelectSnmpDAO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "差分監視装置テーブル削除分機能";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "EsSotiDeleteSelectSnmpDAO");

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
    public EsSotiDeleteSelectSnmpDAO(BusinessComponentContext context, String userId) {
        super(context, FUNCTION_NAME, userId);

        StringBuffer bf = new StringBuffer();
        bf.append("SELECT ");
        bf.append(HINT + " ");
        bf.append   ("A_KSOUCHI_RID, ");                   // 監視装置履歴ＩＤ
        bf.append   ("A_XFER_ID, ");                       // 情報転送装置ＩＤ
        bf.append   ("A_XFERUNIT_ID, ");                   // 情報転送装置ユニットＩＤ
        bf.append   ("A_SOTI_ID, ");                       // 監視装置ＩＤ
        bf.append   ("A_SITEN_CD, ");                      // ブロック支店ＣＤ
        bf.append   ("A_EIGYO_CD, ");                      // 県域支店ＣＤ
        bf.append   ("A_SC_CD, ");                         // サービスセンタＣＤ
        bf.append   ("A_BILL_ID, ");                       // ビルＩＤ
        bf.append   ("A_FLOOR_CD, ");                      // 設置フロアＣＤ
        bf.append   ("A_SOT_NM1, ");                       // 監視装置名称（共有）
        bf.append   ("A_SOT_NM2, ");                       // 監視装置名称（個別）
        bf.append   ("A_GOKI, ");                          // 号器
        bf.append   ("A_SOTIGN_CD, ");                     // 装置群ＣＤ
        bf.append   ("A_SOTISBT_CD, ");                    // 装置種別群ＣＤ
        bf.append   ("A_SOTIKBN_CD, ");                    // 装置区分ＣＤ
        bf.append   ("A_KIKI_CD, ");                       // 機器品名ＣＤ
        bf.append   ("A_SEIGYOGRP_CD, ");                  // 制御設備グループＣＤ
        bf.append   ("A_SIKENGRP_CD, ");                   // 試験設備グループＣＤ
        bf.append   ("A_SINDANGRP_CD, ");                  // 診断設備グループＣＤ
        bf.append   ("A_SOTI_IF_CD, ");                    // 設備Ｉ／Ｆ種別
        bf.append   ("A_SERIAL_CH_NO, ");                  // シリアルチャネル番号
        bf.append   ("A_IP_ADDRESS, ");                    // ＩＰアドレス
        bf.append   ("A_SISNKAI_CD, ");                    // 資産管理会社ＣＤ
        bf.append   ("A_SISNJGHB_CD, ");                   // 資産管理事業本部ＣＤ
        bf.append   ("A_SISNJGBU_CD, ");                   // 資産管理事業部ＣＤ
        bf.append   ("A_SISNJGSH_CD, ");                   // 資産管理事業所ＣＤ
        bf.append   ("A_UNIT_SU, ");                       // ユニット数
        bf.append   ("A_UNIT_SYU_MDT, ");                  // ユニット数取得日時
        bf.append   ("A_SINSETU_FLG, ");                   // 新設中試験モードフラグ
        bf.append   ("A_RELAY_FLG, ");                     // リレー制御有無フラグ
        bf.append   ("A_UNYO_FROM_DT, ");                  // 運用開始日時
        bf.append   ("A_GENYOU_FLG, ");                    // 現用フラグ
        bf.append   ("A_YUKO_FROM_DT, ");                  // 有効開始日時
        bf.append   ("SYSDATE A_YUKO_END_DT, ");           // 有効終了日時
        bf.append   ("A_DATA_TIMESTANP, ");                // データ作成日時
        bf.append   ("A_REC_TIMESTAMP, ");                 // レコード更新日時
        bf.append   ("A_REC_UPDATE_ID, ");                 // レコード更新者
        bf.append   ("? A_DATA_SA_ID, ");                  // データ作成要求ＩＤ
        bf.append   ("? A_KANSI_IRAI_ID, ");               // 監視依頼ＩＤ
        bf.append   (DataSaFlgConstants.BEFORE_UPDATE).append(" A_DATA_SA_FLG ");                  // データ作成フラグ
        bf.append("FROM ");
        bf.append   (concatKanshiSchemaNm("E_SOTI "));
        bf.append("WHERE ");
        bf.append   ("A_GENYOU_FLG = ").append(GenyouFlgConstants.FLAG_ON).append(" ");
        bf.append   ("AND ");
        bf.append   ("A_SOTI_ID IN ( ");
        bf.append        ("SELECT ");
        bf.append           ("A_SOTI_ID ");
        bf.append        ("FROM ");
        bf.append           (concatKanshiSchemaNm("E_SOTI "));
        bf.append        ("WHERE ");
        bf.append           ("A_SOTI_ID = ? ");  // データ作成対象ＩＤ
        bf.append           ("AND ");
        bf.append           ("A_GENYOU_FLG = ").append(GenyouFlgConstants.FLAG_ON).append(" ");
        bf.append        ("MINUS ");
        bf.append        ("SELECT ");
        bf.append           ("RAWTOHEX(C_REC_ID) ");
        bf.append        ("FROM ");
        bf.append           (concatWkSchemaNm("TW_KANSI_KS "));
        bf.append        ("WHERE ");
        bf.append           ("C_DATA_SAKUSEI_ID = ? AND ");             // データ作成要求管理ID
        bf.append           ("C_REC_ID = HEXTORAW(?)) ");  // データ作成対象ＩＤ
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
        DataSakuseiBO dbo = (DataSakuseiBO)bo;

        try {
            pstmt = conn.prepareStatement(selectSQL);
            pstmt.setLong(++index, dbo.getDataSaId());      // データ作成要求ＩＤ
            pstmt.setLong(++index, dbo.getKansiIraiId());   // 監視依頼ＩＤ
            pstmt.setString(++index, dbo.getDataSatblId());       // データ作成対象ＩＤ
            pstmt.setLong(++index, dbo.getDataSakuseiId());       // データ作成要求管理ＩＤ
            pstmt.setString(++index, dbo.getDataSatblId());       // データ作成対象ＩＤ
            rs = pstmt.executeQuery();

            while (rs.next()) {
                EsSotiBO esSotiBo = new EsSotiBO(dbo);
                esSotiBo.setKsouchiRid(rs.getBigDecimal("A_KSOUCHI_RID"));              // 監視装置履歴ＩＤ
                esSotiBo.setXferId(rs.getString("A_XFER_ID"));                          // 情報転送装置ＩＤ
                esSotiBo.setXferunitId(rs.getString("A_XFERUNIT_ID"));                  // 情報転送装置ユニットＩＤ
                esSotiBo.setSotiId(rs.getString("A_SOTI_ID"));                          // 監視装置ＩＤ
                esSotiBo.setSitenCd(rs.getBigDecimal("A_SITEN_CD"));                    // ブロック支店ＣＤ
                esSotiBo.setEigyoCd(rs.getBigDecimal("A_EIGYO_CD"));                    // 県域支店ＣＤ
                esSotiBo.setScCd(rs.getBigDecimal("A_SC_CD"));                          // サービスセンタＣＤ
                esSotiBo.setBillId(rs.getString("A_BILL_ID"));                          // ビルＩＤ
                esSotiBo.setFloorCd(rs.getBigDecimal("A_FLOOR_CD"));                    // 設置フロアＣＤ
                esSotiBo.setSotNm1(rs.getString("A_SOT_NM1"));                          // 監視装置名称(共有）
                esSotiBo.setSotNm2(rs.getString("A_SOT_NM2"));                          // 監視装置名称(個別）
                esSotiBo.setGoki(rs.getBigDecimal("A_GOKI"));                           // 号器
                esSotiBo.setSotignCd(rs.getBigDecimal("A_SOTIGN_CD"));                  // 装置群ＣＤ
                esSotiBo.setSotisbtCd(rs.getBigDecimal("A_SOTISBT_CD"));                // 装置種別群ＣＤ
                esSotiBo.setSotikbnCd(rs.getBigDecimal("A_SOTIKBN_CD"));                // 装置区分ＣＤ
                esSotiBo.setKikiCd(rs.getBigDecimal("A_KIKI_CD"));                      // 機器品名ＣＤ
                esSotiBo.setSeigyogrpCd(rs.getBigDecimal("A_SEIGYOGRP_CD"));            // 制御設備グループＣＤ
                esSotiBo.setSikengrpCd(rs.getBigDecimal("A_SIKENGRP_CD"));              // 試験設備グループＣＤ
                esSotiBo.setSindangrpCd(rs.getBigDecimal("A_SINDANGRP_CD"));            // 診断設備グループＣＤ
                esSotiBo.setSotiIfCd(rs.getBigDecimal("A_SOTI_IF_CD"));                 // 設備Ｉ／Ｆ種別
                esSotiBo.setSerialChNo(rs.getBigDecimal("A_SERIAL_CH_NO"));             // シリアルチャネル番号
                esSotiBo.setIpAddress(rs.getString("A_IP_ADDRESS"));                    // ＩＰアドレス
                esSotiBo.setSisnkaiCd(rs.getBigDecimal("A_SISNKAI_CD"));                // 資産管理会社ＣＤ
                esSotiBo.setSisnjghbCd(rs.getBigDecimal("A_SISNJGHB_CD"));              // 資産管理事業本部ＣＤ
                esSotiBo.setSisnjgbuCd(rs.getBigDecimal("A_SISNJGBU_CD"));              // 資産管理事業部ＣＤ
                esSotiBo.setSisnjgshCd(rs.getBigDecimal("A_SISNJGSH_CD"));              // 資産管理事業所ＣＤ
                esSotiBo.setUnitSu(rs.getBigDecimal("A_UNIT_SU"));                      // ユニット数
                esSotiBo.setUnitSyuMdt(rs.getDate("A_UNIT_SYU_MDT"));                   // ユニット数取得日時
                esSotiBo.setSinsetuFlg(rs.getBigDecimal("A_SINSETU_FLG"));              // 新設中試験モードフラグ
                esSotiBo.setRelayFlg(rs.getBigDecimal("A_RELAY_FLG"));                  // リレー制御有無フラグ
                esSotiBo.setUnyoFromDt(rs.getDate("A_UNYO_FROM_DT"));                   // 運用開始日時
                esSotiBo.setGenyouFlg(rs.getBigDecimal("A_GENYOU_FLG"));                // 現用フラグ
                esSotiBo.setYukoFromDt(rs.getTimestamp("A_YUKO_FROM_DT"));              // 有効開始日時
                esSotiBo.setYukoEndDt(rs.getTimestamp("A_YUKO_END_DT"));                // 有効終了日時
                esSotiBo.setDataTimestanp(rs.getTimestamp("A_DATA_TIMESTANP"));         // データ作成日時
                esSotiBo.setRecTimestamp(rs.getTimestamp("A_REC_TIMESTAMP"));           // レコード更新日時
                esSotiBo.setRecUpdateId(rs.getString("A_REC_UPDATE_ID"));               // レコード更新者
                esSotiBo.setDataSaFlg(rs.getInt("A_DATA_SA_FLG"));
                esSotiBo.setDataSaId(rs.getLong("A_DATA_SA_ID"));                 // データ作成要求ＩＤ
                esSotiBo.setKansiIraiId(rs.getLong("A_KANSI_IRAI_ID"));           // 監視依頼ＩＤ
                esSotiBo.setDataSakuseiId(dbo.getDataSakuseiId());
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
 * $Log: EsSotiDeleteSelectSnmpDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
