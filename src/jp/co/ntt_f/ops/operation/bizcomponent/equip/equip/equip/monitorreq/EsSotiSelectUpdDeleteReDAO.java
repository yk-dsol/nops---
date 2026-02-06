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
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.bizcomponent.data.AbstractSchemaDAO;
import jp.co.ntt_f.ops.common.bizcomponent.data.DataSaFlgConstants;
import jp.co.ntt_f.ops.common.bizcomponent.data.DataSakuseiBO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 差分監視装置テーブルより更新後・更新前データを検索する永続化クラスです。</p>
 * <p>[詳 細] ES_SOTIテーブル検索(キー:A_SOTI_ID)クラスです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <P>[履 歴] 2006/08/07 CWK2-0048 MA 対応。</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 前田 淳子
 * @author 2006/08/07 津崎 真一 CWK2-0048 MA 故障対応
 */
public final class EsSotiSelectUpdDeleteReDAO extends AbstractSchemaDAO implements ISelectDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EsSotiSelectUpdDeleteReDAO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "差分監視装置テーブル更新後・更新前データ検索機能";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(EsSotiSelectUpdDeleteReDAO.class);

    /**
     * ヒント句です。
     */
    private static final String HINT =
                    DBUtil.createSelHint("", "EsSotiSelectUpdDeleteReDAO");

    /**
     * 検索用の SQL 文です。
     */
    private String selectSql;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param userId ユーザID
     */
    public EsSotiSelectUpdDeleteReDAO(BusinessComponentContext context, String userId) {
        super(context, FUNCTION_NAME, userId);

        StringBuffer bf = new StringBuffer();
        // 旧新情報をまとめて取得
        bf.append("SELECT ");
        bf.append(HINT + " ");
        bf.append   ("A.A_KSOUCHI_RID A_KSOUCHI_RID_DELETE, ");
        bf.append   ("A.A_XFER_ID A_XFER_ID_DELETE, ");
        bf.append   ("A.A_XFERUNIT_ID A_XFERUNIT_ID_DELETE, ");
        bf.append   ("A.A_SOTI_ID A_SOTI_ID_DELETE, ");
        bf.append   ("A.A_SITEN_CD A_SITEN_CD_DELETE, ");
        bf.append   ("A.A_EIGYO_CD A_EIGYO_CD_DELETE, ");
        bf.append   ("A.A_SC_CD A_SC_CD_DELETE, ");
        bf.append   ("A.A_BILL_ID A_BILL_ID_DELETE, ");
        bf.append   ("A.A_FLOOR_CD A_FLOOR_CD_DELETE, ");
        bf.append   ("A.A_SOT_NM1 A_SOT_NM1_DELETE, ");
        bf.append   ("A.A_SOT_NM2 A_SOT_NM2_DELETE, ");
        bf.append   ("A.A_GOKI A_GOKI_DELETE, ");
        bf.append   ("A.A_SOTIGN_CD A_SOTIGN_CD_DELETE, ");
        bf.append   ("A.A_SOTISBT_CD A_SOTISBT_CD_DELETE, ");
        bf.append   ("A.A_SOTIKBN_CD A_SOTIKBN_CD_DELETE, ");
        bf.append   ("A.A_KIKI_CD A_KIKI_CD_DELETE, ");
        bf.append   ("A.A_SEIGYOGRP_CD A_SEIGYOGRP_CD_DELETE, ");
        bf.append   ("A.A_SIKENGRP_CD A_SIKENGRP_CD_DELETE, ");
        bf.append   ("A.A_SINDANGRP_CD A_SINDANGRP_CD_DELETE, ");
        bf.append   ("A.A_SOTI_IF_CD A_SOTI_IF_CD_DELETE, ");
        bf.append   ("A.A_SERIAL_CH_NO A_SERIAL_CH_NO_DELETE, ");
        bf.append   ("A.A_IP_ADDRESS A_IP_ADDRESS_DELETE, ");
        bf.append   ("A.A_SISNKAI_CD A_SISNKAI_CD_DELETE, ");
        bf.append   ("A.A_SISNJGHB_CD A_SISNJGHB_CD_DELETE, ");
        bf.append   ("A.A_SISNJGBU_CD A_SISNJGBU_CD_DELETE, ");
        bf.append   ("A.A_SISNJGSH_CD A_SISNJGSH_CD_DELETE, ");
        bf.append   ("A.A_UNIT_SU A_UNIT_SU_DELETE, ");
        bf.append   ("A.A_UNIT_SYU_MDT A_UNIT_SYU_MDT_DELETE, ");
        bf.append   ("A.A_SINSETU_FLG A_SINSETU_FLG_DELETE, ");
        bf.append   ("A.A_RELAY_FLG A_RELAY_FLG_DELETE, ");
        bf.append   ("A.A_UNYO_FROM_DT A_UNYO_FROM_DT_DELETE, ");
        bf.append   ("A.A_GENYOU_FLG A_GENYOU_FLG_DELETE, ");
        bf.append   ("A.A_YUKO_FROM_DT A_YUKO_FROM_DT_DELETE, ");
        bf.append   ("A.A_YUKO_END_DT A_YUKO_END_DT_DELETE, ");
        bf.append   ("A.A_DATA_TIMESTANP A_DATA_TIMESTANP_DELETE,  ");
        bf.append   ("A.A_REC_TIMESTAMP A_REC_TIMESTAMP_DELETE, ");
        bf.append   ("A.A_REC_UPDATE_ID A_REC_UPDATE_ID_DELETE, ");
        bf.append   ("A.A_DATA_SA_ID A_DATA_SA_ID_DELETE, ");
        bf.append   ("A.A_KANSI_IRAI_ID A_KANSI_IRAI_ID_DELETE, ");
        bf.append   ("A.A_DATA_SA_FLG A_DATA_SA_FLG_DELETE, ");
        bf.append   ("B.A_KSOUCHI_RID A_KSOUCHI_RID_UPDATE, ");
        bf.append   ("B.A_XFER_ID A_XFER_ID_UPDATE, ");
        bf.append   ("B.A_XFERUNIT_ID A_XFERUNIT_ID_UPDATE, ");
        bf.append   ("B.A_SOTI_ID A_SOTI_ID_UPDATE, ");
        bf.append   ("B.A_SITEN_CD A_SITEN_CD_UPDATE, ");
        bf.append   ("B.A_EIGYO_CD A_EIGYO_CD_UPDATE, ");
        bf.append   ("B.A_SC_CD A_SC_CD_UPDATE, ");
        bf.append   ("B.A_BILL_ID A_BILL_ID_UPDATE, ");
        bf.append   ("B.A_FLOOR_CD A_FLOOR_CD_UPDATE, ");
        bf.append   ("B.A_SOT_NM1 A_SOT_NM1_UPDATE, ");
        bf.append   ("B.A_SOT_NM2 A_SOT_NM2_UPDATE, ");
        bf.append   ("B.A_GOKI A_GOKI_UPDATE, ");
        bf.append   ("B.A_SOTIGN_CD A_SOTIGN_CD_UPDATE, ");
        bf.append   ("B.A_SOTISBT_CD A_SOTISBT_CD_UPDATE, ");
        bf.append   ("B.A_SOTIKBN_CD A_SOTIKBN_CD_UPDATE, ");
        bf.append   ("B.A_KIKI_CD A_KIKI_CD_UPDATE, ");
        bf.append   ("B.A_SEIGYOGRP_CD A_SEIGYOGRP_CD_UPDATE, ");
        bf.append   ("B.A_SIKENGRP_CD A_SIKENGRP_CD_UPDATE, ");
        bf.append   ("B.A_SINDANGRP_CD A_SINDANGRP_CD_UPDATE, ");
        bf.append   ("B.A_SOTI_IF_CD A_SOTI_IF_CD_UPDATE, ");
        bf.append   ("B.A_SERIAL_CH_NO A_SERIAL_CH_NO_UPDATE, ");
        bf.append   ("B.A_IP_ADDRESS A_IP_ADDRESS_UPDATE, ");
        bf.append   ("B.A_SISNKAI_CD A_SISNKAI_CD_UPDATE, ");
        bf.append   ("B.A_SISNJGHB_CD A_SISNJGHB_CD_UPDATE, ");
        bf.append   ("B.A_SISNJGBU_CD A_SISNJGBU_CD_UPDATE, ");
        bf.append   ("B.A_SISNJGSH_CD A_SISNJGSH_CD_UPDATE, ");
        bf.append   ("B.A_UNIT_SU A_UNIT_SU_UPDATE, ");
        bf.append   ("B.A_UNIT_SYU_MDT A_UNIT_SYU_MDT_UPDATE, ");
        bf.append   ("B.A_SINSETU_FLG A_SINSETU_FLG_UPDATE, ");
        bf.append   ("B.A_RELAY_FLG A_RELAY_FLG_UPDATE, ");
        bf.append   ("B.A_UNYO_FROM_DT A_UNYO_FROM_DT_UPDATE, ");
        bf.append   ("B.A_GENYOU_FLG A_GENYOU_FLG_UPDATE, ");
        bf.append   ("B.A_YUKO_FROM_DT A_YUKO_FROM_DT_UPDATE, ");
        bf.append   ("B.A_YUKO_END_DT A_YUKO_END_DT_UPDATE, ");
        bf.append   ("B.A_DATA_TIMESTANP A_DATA_TIMESTANP_UPDATE,  ");
        bf.append   ("B.A_REC_TIMESTAMP A_REC_TIMESTAMP_UPDATE, ");
        bf.append   ("B.A_REC_UPDATE_ID A_REC_UPDATE_ID_UPDATE, ");
        bf.append   ("B.A_DATA_SA_ID A_DATA_SA_ID_UPDATE, ");
        bf.append   ("B.A_KANSI_IRAI_ID A_KANSI_IRAI_ID_UPDATE, ");
        bf.append   ("B.A_DATA_SA_FLG A_DATA_SA_FLG_UPDATE ");
        bf.append("FROM ");
        bf.append   (concatWkSchemaNm("ES_SOTI") + " A, ");
        bf.append   ("(SELECT ");
        bf.append       ("A_KSOUCHI_RID, ");
        bf.append       ("A_XFER_ID, ");
        bf.append       ("A_XFERUNIT_ID, ");
        bf.append       ("A_SOTI_ID, ");
        bf.append       ("A_SITEN_CD, ");
        bf.append       ("A_EIGYO_CD, ");
        bf.append       ("A_SC_CD, ");
        bf.append       ("A_BILL_ID, ");
        bf.append       ("A_FLOOR_CD, ");
        bf.append       ("A_SOT_NM1, ");
        bf.append       ("A_SOT_NM2, ");
        bf.append       ("A_GOKI, ");
        bf.append       ("A_SOTIGN_CD, ");
        bf.append       ("A_SOTISBT_CD, ");
        bf.append       ("A_SOTIKBN_CD, ");
        bf.append       ("A_KIKI_CD, ");
        bf.append       ("A_SEIGYOGRP_CD, ");
        bf.append       ("A_SIKENGRP_CD, ");
        bf.append       ("A_SINDANGRP_CD, ");
        bf.append       ("A_SOTI_IF_CD, ");
        bf.append       ("A_SERIAL_CH_NO, ");
        bf.append       ("A_IP_ADDRESS, ");
        bf.append       ("A_SISNKAI_CD, ");
        bf.append       ("A_SISNJGHB_CD, ");
        bf.append       ("A_SISNJGBU_CD, ");
        bf.append       ("A_SISNJGSH_CD, ");
        bf.append       ("A_UNIT_SU, ");
        bf.append       ("A_UNIT_SYU_MDT, ");
        bf.append       ("A_SINSETU_FLG, ");
        bf.append       ("A_RELAY_FLG, ");
        bf.append       ("A_UNYO_FROM_DT, ");
        bf.append       ("A_GENYOU_FLG, ");
        bf.append       ("A_YUKO_FROM_DT, ");
        bf.append       ("A_YUKO_END_DT, ");
        bf.append       ("A_DATA_TIMESTANP, ");
        bf.append       ("A_REC_TIMESTAMP, ");
        bf.append       ("A_REC_UPDATE_ID, ");
        bf.append       ("A_DATA_SAKUSEI_ID, ");
        bf.append       ("A_DATA_SA_ID, ");
        bf.append       ("A_KANSI_IRAI_ID, ");
        bf.append       ("A_DATA_SA_FLG ");
        bf.append   ("FROM ");
        bf.append       (concatWkSchemaNm("ES_SOTI "));
        bf.append   ("WHERE ");
        bf.append       ("A_DATA_SAKUSEI_ID = ? ");
// CWK2-0048 MA 削除開始
        //bf.append       ("AND ");
        //bf.append       ("A_XFER_ID = ? ");
// CWK2-0048 MA 削除終了
        bf.append       ("AND ");
        bf.append       ("A_DATA_SA_FLG = '" + DataSaFlgConstants.AFTER_UPDATE + "') B ");
        bf.append("WHERE ");
        bf.append   ("A.A_DATA_SAKUSEI_ID = ? ");
// CWK2-0048 MA 削除開始
        //bf.append   ("AND ");
        //bf.append   ("A.A_XFER_ID = ? ");
// CWK2-0048 MA 削除終了
        bf.append   ("AND ");
        bf.append   ("A.A_DATA_SA_FLG = '" + DataSaFlgConstants.BEFORE_UPDATE + "' ");
        bf.append   ("AND ");
        bf.append   ("A.A_DATA_SAKUSEI_ID = B.A_DATA_SAKUSEI_ID(+) ");
// CWK2-0048 MA 削除開始
        //bf.append   ("AND ");
        //bf.append   ("A.A_XFER_ID = B.A_XFER_ID(+) ");
// CWK2-0048 MA 削除終了
        bf.append   ("AND ");
        bf.append   ("A.A_SOTI_ID = B.A_SOTI_ID(+) ");
        selectSql = bf.toString();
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
        if (MHH.isDebug()) {
            MHH.debug("Start " + this.getClass().getName());
        }

        PreparedStatement pstmt = null;
        ResultSet rs = null;
        ArrayList lst = new ArrayList();

        DataSakuseiBO dataSakuseiBO = (DataSakuseiBO)bo;
        try {
            pstmt = conn.prepareStatement(selectSql);
            pstmt.setLong(1, dataSakuseiBO.getDataSakuseiId());
// CWK2-0048 MA 削除行
            //pstmt.setString(2, dataSakuseiBO.getDataSatblId());
// CWK2-0048 MA 修正開始
            //pstmt.setLong(3, dataSakuseiBO.getDataSakuseiId());
            pstmt.setLong(2, dataSakuseiBO.getDataSakuseiId());
// CWK2-0048 MA 修正終了
// CWK2-0048 MA 削除行
            //pstmt.setString(4, dataSakuseiBO.getDataSatblId());
            rs = pstmt.executeQuery();
            if (rs != null) {
                ResultSetWrap rsw = new ResultSetWrap(rs);
                while (rs.next()) {
                    MonitorDataSelectOldNewEsSotiBO row = new MonitorDataSelectOldNewEsSotiBO();
                    EsSotiBO rowOld = new EsSotiBO(dataSakuseiBO);    // 旧データ
                    EsSotiBO rowNew = new EsSotiBO(dataSakuseiBO);    // 新データ
                    // 更新前データを取得します。
                    rowOld.setKsouchiRid(rsw.getBigDecimal("A_KSOUCHI_RID_DELETE"));
                    rowOld.setXferId(rsw.getString("A_XFER_ID_DELETE"));
                    rowOld.setXferunitId(rsw.getString("A_XFERUNIT_ID_DELETE"));
                    rowOld.setSotiId(rsw.getString("A_SOTI_ID_DELETE"));
                    rowOld.setSitenCd(rsw.getBigDecimal("A_SITEN_CD_DELETE"));
                    rowOld.setEigyoCd(rsw.getBigDecimal("A_EIGYO_CD_DELETE"));
                    rowOld.setScCd(rsw.getBigDecimal("A_SC_CD_DELETE"));
                    rowOld.setBillId(rsw.getString("A_BILL_ID_DELETE"));
                    rowOld.setFloorCd(rsw.getBigDecimal("A_FLOOR_CD_DELETE"));
                    rowOld.setSotNm1(rsw.getString("A_SOT_NM1_DELETE"));
                    rowOld.setSotNm2(rsw.getString("A_SOT_NM2_DELETE"));
                    rowOld.setGoki(rsw.getBigDecimal("A_GOKI_DELETE"));
                    rowOld.setSotignCd(rsw.getBigDecimal("A_SOTIGN_CD_DELETE"));
                    rowOld.setSotisbtCd(rsw.getBigDecimal("A_SOTISBT_CD_DELETE"));
                    rowOld.setSotikbnCd(rsw.getBigDecimal("A_SOTIKBN_CD_DELETE"));
                    rowOld.setKikiCd(rsw.getBigDecimal("A_KIKI_CD_DELETE"));
                    rowOld.setSeigyogrpCd(rsw.getBigDecimal("A_SEIGYOGRP_CD_DELETE"));
                    rowOld.setSikengrpCd(rsw.getBigDecimal("A_SIKENGRP_CD_DELETE"));
                    rowOld.setSindangrpCd(rsw.getBigDecimal("A_SINDANGRP_CD_DELETE"));
                    rowOld.setSotiIfCd(rsw.getBigDecimal("A_SOTI_IF_CD_DELETE"));
                    rowOld.setSerialChNo(rsw.getBigDecimal("A_SERIAL_CH_NO_DELETE"));
                    rowOld.setIpAddress(rsw.getString("A_IP_ADDRESS_DELETE"));
                    rowOld.setSisnkaiCd(rsw.getBigDecimal("A_SISNKAI_CD_DELETE"));
                    rowOld.setSisnjghbCd(rsw.getBigDecimal("A_SISNJGHB_CD_DELETE"));
                    rowOld.setSisnjgbuCd(rsw.getBigDecimal("A_SISNJGBU_CD_DELETE"));
                    rowOld.setSisnjgshCd(rsw.getBigDecimal("A_SISNJGSH_CD_DELETE"));
                    rowOld.setUnitSu(rsw.getBigDecimal("A_UNIT_SU_DELETE"));
                    rowOld.setUnitSyuMdt(rsw.getTimestamp("A_UNIT_SYU_MDT_DELETE"));
                    rowOld.setSinsetuFlg(rsw.getBigDecimal("A_SINSETU_FLG_DELETE"));
                    rowOld.setRelayFlg(rsw.getBigDecimal("A_RELAY_FLG_DELETE"));
                    rowOld.setUnyoFromDt(rsw.getTimestamp("A_UNYO_FROM_DT_DELETE"));
                    rowOld.setGenyouFlg(rsw.getBigDecimal("A_GENYOU_FLG_DELETE"));
                    rowOld.setYukoFromDt(rsw.getTimestamp("A_YUKO_FROM_DT_DELETE"));
                    rowOld.setYukoEndDt(rsw.getTimestamp("A_YUKO_END_DT_DELETE"));
                    rowOld.setDataTimestanp(rsw.getTimestamp("A_DATA_TIMESTANP_DELETE"));
                    rowOld.setRecTimestamp(rsw.getTimestamp("A_REC_TIMESTAMP_DELETE"));
                    rowOld.setRecUpdateId(rsw.getString("A_REC_UPDATE_ID_DELETE"));
                    rowOld.setDataSaId(rsw.getLongNull("A_DATA_SA_ID_DELETE"));
                    rowOld.setKansiIraiId(rsw.getLongNull("A_KANSI_IRAI_ID_DELETE"));
                    rowOld.setDataSaFlg(rsw.getIntNull("A_DATA_SA_FLG_DELETE"));
                    // 更新後データを取得します。
                    rowNew.setKsouchiRid(rsw.getBigDecimal("A_KSOUCHI_RID_UPDATE"));
                    rowNew.setXferId(rsw.getString("A_XFER_ID_UPDATE"));
                    rowNew.setXferunitId(rsw.getString("A_XFERUNIT_ID_UPDATE"));
                    rowNew.setSotiId(rsw.getString("A_SOTI_ID_UPDATE"));
                    rowNew.setSitenCd(rsw.getBigDecimal("A_SITEN_CD_UPDATE"));
                    rowNew.setEigyoCd(rsw.getBigDecimal("A_EIGYO_CD_UPDATE"));
                    rowNew.setScCd(rsw.getBigDecimal("A_SC_CD_UPDATE"));
                    rowNew.setBillId(rsw.getString("A_BILL_ID_UPDATE"));
                    rowNew.setFloorCd(rsw.getBigDecimal("A_FLOOR_CD_UPDATE"));
                    rowNew.setSotNm1(rsw.getString("A_SOT_NM1_UPDATE"));
                    rowNew.setSotNm2(rsw.getString("A_SOT_NM2_UPDATE"));
                    rowNew.setGoki(rsw.getBigDecimal("A_GOKI_UPDATE"));
                    rowNew.setSotignCd(rsw.getBigDecimal("A_SOTIGN_CD_UPDATE"));
                    rowNew.setSotisbtCd(rsw.getBigDecimal("A_SOTISBT_CD_UPDATE"));
                    rowNew.setSotikbnCd(rsw.getBigDecimal("A_SOTIKBN_CD_UPDATE"));
                    rowNew.setKikiCd(rsw.getBigDecimal("A_KIKI_CD_UPDATE"));
                    rowNew.setSeigyogrpCd(rsw.getBigDecimal("A_SEIGYOGRP_CD_UPDATE"));
                    rowNew.setSikengrpCd(rsw.getBigDecimal("A_SIKENGRP_CD_UPDATE"));
                    rowNew.setSindangrpCd(rsw.getBigDecimal("A_SINDANGRP_CD_UPDATE"));
                    rowNew.setSotiIfCd(rsw.getBigDecimal("A_SOTI_IF_CD_UPDATE"));
                    rowNew.setSerialChNo(rsw.getBigDecimal("A_SERIAL_CH_NO_UPDATE"));
                    rowNew.setIpAddress(rsw.getString("A_IP_ADDRESS_UPDATE"));
                    rowNew.setSisnkaiCd(rsw.getBigDecimal("A_SISNKAI_CD_UPDATE"));
                    rowNew.setSisnjghbCd(rsw.getBigDecimal("A_SISNJGHB_CD_UPDATE"));
                    rowNew.setSisnjgbuCd(rsw.getBigDecimal("A_SISNJGBU_CD_UPDATE"));
                    rowNew.setSisnjgshCd(rsw.getBigDecimal("A_SISNJGSH_CD_UPDATE"));
                    rowNew.setUnitSu(rsw.getBigDecimal("A_UNIT_SU_UPDATE"));
                    rowNew.setUnitSyuMdt(rsw.getTimestamp("A_UNIT_SYU_MDT_UPDATE"));
                    rowNew.setSinsetuFlg(rsw.getBigDecimal("A_SINSETU_FLG_UPDATE"));
                    rowNew.setRelayFlg(rsw.getBigDecimal("A_RELAY_FLG_UPDATE"));
                    rowNew.setUnyoFromDt(rsw.getTimestamp("A_UNYO_FROM_DT_UPDATE"));
                    rowNew.setGenyouFlg(rsw.getBigDecimal("A_GENYOU_FLG_UPDATE"));
                    rowNew.setYukoFromDt(rsw.getTimestamp("A_YUKO_FROM_DT_UPDATE"));
                    rowNew.setYukoEndDt(rsw.getTimestamp("A_YUKO_END_DT_UPDATE"));
                    rowNew.setDataTimestanp(rsw.getTimestamp("A_DATA_TIMESTANP_UPDATE"));
                    rowNew.setRecTimestamp(rsw.getTimestamp("A_REC_TIMESTAMP_UPDATE"));
                    rowNew.setRecUpdateId(rsw.getString("A_REC_UPDATE_ID_UPDATE"));
                    rowNew.setDataSaId(rsw.getLongNull("A_DATA_SA_ID_UPDATE"));
                    rowNew.setKansiIraiId(rsw.getLongNull("A_KANSI_IRAI_ID_UPDATE"));
                    rowNew.setDataSaFlg(rsw.getIntNull("A_DATA_SA_FLG_UPDATE"));
                    row.setOldDataList(rowOld);
                    row.setNewDataList(rowNew);
                    lst.add(row);
                }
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

        if (MHH.isDebug()) {
            MHH.debug("End " + this.getClass().getName());
        }

        return lst;
    }
}

/*
 * $Log: EsSotiSelectUpdDeleteReDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
