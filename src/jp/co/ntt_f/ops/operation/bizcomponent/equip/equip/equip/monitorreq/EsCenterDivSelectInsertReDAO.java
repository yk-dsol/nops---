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
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.ntt_f.ops.common.bizcomponent.data.AbstractSchemaDAO;
import jp.co.ntt_f.ops.common.bizcomponent.data.DataSaFlgConstants;
import jp.co.ntt_f.ops.common.bizcomponent.data.DataSakuseiBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 差分センタ接続装置テーブルより追加データを検索する永続化クラスです。</p>
 * <p>[詳 細] ES_CENTER_DIVテーブル検索(キー:A_CENTER_DIV_ID)クラスです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 前田 淳子
 */
public final class EsCenterDivSelectInsertReDAO extends AbstractSchemaDAO implements ISelectDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EsCenterDivSelectInsertReDAO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "差分センタ接続装置テーブル追加データ検索機能";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(EsCenterDivSelectInsertReDAO.class);

    /**
     * ヒント句です。
     */
    private static final String HINT =
                    DBUtil.createSelHint("", "EsCenterDivSelectInsertReDAO");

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
    public EsCenterDivSelectInsertReDAO(BusinessComponentContext context, String userId) {
        super(context, FUNCTION_NAME, userId);

        StringBuffer bf = new StringBuffer();
        bf.append("SELECT ");
        bf.append(HINT + " ");
        bf.append   ("A_CENTER_DIV_RID, ");
        bf.append   ("A_CENTER_DIV_ID, ");
        bf.append   ("A_RESBT_CD, ");
        bf.append   ("A_BILL_ID, ");
        bf.append   ("A_FLOOR_CD, ");
        bf.append   ("A_CENTER_DIV_C_NM, ");
        bf.append   ("A_CENTER_DIV_K_NM, ");
        bf.append   ("A_GOKI, ");
        bf.append   ("A_TAIOUBUNRUI_CD, ");
        bf.append   ("A_KIKI_CD, ");
        bf.append   ("A_SISNKAI_CD, ");
        bf.append   ("A_SISNJGHB_CD, ");
        bf.append   ("A_SISNJGBU_CD, ");
        bf.append   ("A_SISNJGSH_CD, ");
        bf.append   ("A_IP_ADDRESS, ");
        bf.append   ("A_SETUBI_ID, ");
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
        bf.append   (concatWkSchemaNm("ES_CENTER_DIV "));
        bf.append("WHERE ");
        bf.append   ("A_DATA_SAKUSEI_ID = ? ");
        bf.append   ("AND ");
        bf.append   ("A_CENTER_DIV_ID = ? ");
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
            pstmt.setString(2, dataSakuseiBO.getDataSatblId());
            rs = pstmt.executeQuery();
            if (rs != null) {
                ResultSetWrap rsw = new ResultSetWrap(rs);
                while (rs.next()) {
                    EsCenterDivBO row = new EsCenterDivBO(dataSakuseiBO);
                    row.setCenterDivRid(rsw.getBigDecimal("A_CENTER_DIV_RID"));
                    row.setCenterDivId(rsw.getString("A_CENTER_DIV_ID"));
                    row.setResbtCd(rsw.getBigDecimal("A_RESBT_CD"));
                    row.setBillId(rsw.getString("A_BILL_ID"));
                    row.setFloorCd(rsw.getBigDecimal("A_FLOOR_CD"));
                    row.setCenterDivCNm(rsw.getString("A_CENTER_DIV_C_NM"));
                    row.setCenterDivKNm(rsw.getString("A_CENTER_DIV_K_NM"));
                    row.setGoki(rsw.getBigDecimal("A_GOKI"));
                    row.setTaioubunruiCd(rsw.getBigDecimal("A_TAIOUBUNRUI_CD"));
                    row.setKikiCd(rsw.getBigDecimal("A_KIKI_CD"));
                    row.setSisnkaiCd(rsw.getBigDecimal("A_SISNKAI_CD"));
                    row.setSisnjghbCd(rsw.getBigDecimal("A_SISNJGHB_CD"));
                    row.setSisnjgbuCd(rsw.getBigDecimal("A_SISNJGBU_CD"));
                    row.setSisnjgshCd(rsw.getBigDecimal("A_SISNJGSH_CD"));
                    row.setIpAddress(rsw.getString("A_IP_ADDRESS"));
                    row.setSetubiId(rsw.getString("A_SETUBI_ID"));
                    row.setGenyouFlg(rsw.getBigDecimal("A_GENYOU_FLG"));
                    row.setYukoFromDt(rsw.getTimestamp("A_YUKO_FROM_DT"));
                    row.setYukoEndDt(rsw.getTimestamp("A_YUKO_END_DT"));
                    row.setDataTimestanp(rsw.getTimestamp("A_DATA_TIMESTANP"));
                    row.setRecTimestamp(rsw.getTimestamp("A_REC_TIMESTAMP"));
                    row.setRecUpdateId(rsw.getString("A_REC_UPDATE_ID"));
                    row.setDataSaId(rsw.getLong("A_DATA_SA_ID"));
                    row.setKansiIraiId(rsw.getLong("A_KANSI_IRAI_ID"));
                    row.setDataSaFlg(rsw.getInt("A_DATA_SA_FLG"));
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
 * $Log: EsCenterDivSelectInsertReDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
