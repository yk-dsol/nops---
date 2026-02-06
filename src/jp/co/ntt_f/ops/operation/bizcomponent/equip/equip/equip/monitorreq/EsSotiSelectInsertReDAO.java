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
 * <p>[概 要] 差分監視装置テーブルより追加データを検索する永続化クラスです。</p>
 * <p>[詳 細] ES_SOTIテーブル検索(キー:A_SOTI_ID)クラスです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <P>[履 歴] 2006/08/07 CWK2-0048 MA 対応。</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 前田 淳子
 * @author 2006/08/07 津崎 真一 CWK2-0048 MA 故障対応
 */
public final class EsSotiSelectInsertReDAO extends AbstractSchemaDAO implements ISelectDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EsSotiSelectInsertReDAO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "差分監視装置テーブル追加データ検索機能";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(EsSotiSelectInsertReDAO.class);

    /**
     * ヒント句です。
     */
    private static final String HINT =
                    DBUtil.createSelHint("", "EsSotiSelectInsertReDAO");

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
    public EsSotiSelectInsertReDAO(BusinessComponentContext context, String userId) {
        super(context, FUNCTION_NAME, userId);

        StringBuffer bf = new StringBuffer();
        bf.append("SELECT ");
        bf.append(HINT + " ");
        bf.append   ("A_KSOUCHI_RID, ");
        bf.append   ("A_XFER_ID, ");
        bf.append   ("A_XFERUNIT_ID, ");
        bf.append   ("A_SOTI_ID, ");
        bf.append   ("A_SITEN_CD, ");
        bf.append   ("A_EIGYO_CD, ");
        bf.append   ("A_SC_CD, ");
        bf.append   ("A_BILL_ID, ");
        bf.append   ("A_FLOOR_CD, ");
        bf.append   ("A_SOT_NM1, ");
        bf.append   ("A_SOT_NM2, ");
        bf.append   ("A_GOKI, ");
        bf.append   ("A_SOTIGN_CD, ");
        bf.append   ("A_SOTISBT_CD, ");
        bf.append   ("A_SOTIKBN_CD, ");
        bf.append   ("A_KIKI_CD, ");
        bf.append   ("A_SEIGYOGRP_CD, ");
        bf.append   ("A_SIKENGRP_CD, ");
        bf.append   ("A_SINDANGRP_CD, ");
        bf.append   ("A_SOTI_IF_CD, ");
        bf.append   ("A_SERIAL_CH_NO, ");
        bf.append   ("A_IP_ADDRESS, ");
        bf.append   ("A_SISNKAI_CD, ");
        bf.append   ("A_SISNJGHB_CD, ");
        bf.append   ("A_SISNJGBU_CD, ");
        bf.append   ("A_SISNJGSH_CD, ");
        bf.append   ("A_UNIT_SU, ");
        bf.append   ("A_UNIT_SYU_MDT, ");
        bf.append   ("A_SINSETU_FLG, ");
        bf.append   ("A_RELAY_FLG, ");
        bf.append   ("A_UNYO_FROM_DT, ");
        bf.append   ("A_GENYOU_FLG, ");
        bf.append   ("A_YUKO_FROM_DT, ");
        bf.append   ("A_YUKO_END_DT, ");
        bf.append   ("A_DATA_TIMESTANP, ");
        bf.append   ("A_REC_TIMESTAMP, ");
        bf.append   ("A_REC_UPDATE_ID, ");
        bf.append   ("A_DATA_SA_ID, ");
        bf.append   ("A_KANSI_IRAI_ID, ");
        bf.append   ("A_DATA_SA_FLG ");
        bf.append("FROM ");
        bf.append   (concatWkSchemaNm("ES_SOTI "));
        bf.append("WHERE ");
        bf.append   ("A_DATA_SAKUSEI_ID = ? ");
// CWK2-0048 MA 削除開始
        //bf.append   ("AND ");
        //bf.append   ("A_XFER_ID = ? ");
// CWK2-0048 MA 削除終了
        bf.append   ("AND ");
        bf.append   ("A_DATA_SA_FLG = '" + DataSaFlgConstants.INSERT + "' ");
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
            rs = pstmt.executeQuery();
            if (rs != null) {
                ResultSetWrap rsw = new ResultSetWrap(rs);
                while (rs.next()) {
                    EsSotiBO row = new EsSotiBO(dataSakuseiBO);
                    row.setKsouchiRid(rsw.getBigDecimal("A_KSOUCHI_RID"));
                    row.setXferId(rsw.getString("A_XFER_ID"));
                    row.setXferunitId(rsw.getString("A_XFERUNIT_ID"));
                    row.setSotiId(rsw.getString("A_SOTI_ID"));
                    row.setSitenCd(rsw.getBigDecimal("A_SITEN_CD"));
                    row.setEigyoCd(rsw.getBigDecimal("A_EIGYO_CD"));
                    row.setScCd(rsw.getBigDecimal("A_SC_CD"));
                    row.setBillId(rsw.getString("A_BILL_ID"));
                    row.setFloorCd(rsw.getBigDecimal("A_FLOOR_CD"));
                    row.setSotNm1(rsw.getString("A_SOT_NM1"));
                    row.setSotNm2(rsw.getString("A_SOT_NM2"));
                    row.setGoki(rsw.getBigDecimal("A_GOKI"));
                    row.setSotignCd(rsw.getBigDecimal("A_SOTIGN_CD"));
                    row.setSotisbtCd(rsw.getBigDecimal("A_SOTISBT_CD"));
                    row.setSotikbnCd(rsw.getBigDecimal("A_SOTIKBN_CD"));
                    row.setKikiCd(rsw.getBigDecimal("A_KIKI_CD"));
                    row.setSeigyogrpCd(rsw.getBigDecimal("A_SEIGYOGRP_CD"));
                    row.setSikengrpCd(rsw.getBigDecimal("A_SIKENGRP_CD"));
                    row.setSindangrpCd(rsw.getBigDecimal("A_SINDANGRP_CD"));
                    row.setSotiIfCd(rsw.getBigDecimal("A_SOTI_IF_CD"));
                    row.setSerialChNo(rsw.getBigDecimal("A_SERIAL_CH_NO"));
                    row.setIpAddress(rsw.getString("A_IP_ADDRESS"));
                    row.setSisnkaiCd(rsw.getBigDecimal("A_SISNKAI_CD"));
                    row.setSisnjghbCd(rsw.getBigDecimal("A_SISNJGHB_CD"));
                    row.setSisnjgbuCd(rsw.getBigDecimal("A_SISNJGBU_CD"));
                    row.setSisnjgshCd(rsw.getBigDecimal("A_SISNJGSH_CD"));
                    row.setUnitSu(rsw.getBigDecimal("A_UNIT_SU"));
                    row.setUnitSyuMdt(rsw.getTimestamp("A_UNIT_SYU_MDT"));
                    row.setSinsetuFlg(rsw.getBigDecimal("A_SINSETU_FLG"));
                    row.setRelayFlg(rsw.getBigDecimal("A_RELAY_FLG"));
                    row.setUnyoFromDt(rsw.getTimestamp("A_UNYO_FROM_DT"));
                    row.setGenyouFlg(rsw.getBigDecimal("A_GENYOU_FLG"));
                    row.setYukoFromDt(rsw.getTimestamp("A_YUKO_FROM_DT"));
                    row.setYukoEndDt(rsw.getTimestamp("A_YUKO_END_DT"));
                    row.setDataTimestanp(rsw.getTimestamp("A_DATA_TIMESTANP"));
                    row.setRecTimestamp(rsw.getTimestamp("A_REC_TIMESTAMP"));
                    row.setRecUpdateId(rsw.getString("A_REC_UPDATE_ID"));
                    row.setDataSaId(rsw.getLongNull("A_DATA_SA_ID"));
                    row.setKansiIraiId(rsw.getLongNull("A_KANSI_IRAI_ID"));
                    row.setDataSaFlg(rsw.getIntNull("A_DATA_SA_FLG"));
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
 * $Log: EsSotiSelectInsertReDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
