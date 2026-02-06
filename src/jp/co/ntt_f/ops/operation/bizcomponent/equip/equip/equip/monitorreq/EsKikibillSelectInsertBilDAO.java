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
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 差分ビルテーブルより追加データを検索する永続化クラスです。</p>
 * <p>[詳 細] ES_KIKIBILLテーブル検索(キー:A_BILL_ID)クラスです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 前田 淳子
 */
public final class EsKikibillSelectInsertBilDAO extends AbstractSchemaDAO implements ISelectDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EsKikibillSelectInsertBilDAO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "差分ビルテーブル追加データ検索機能";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(EsKikibillSelectInsertBilDAO.class);

    /**
     * ヒント句です。
     */
    private static final String HINT =
                    DBUtil.createSelHint("", "EsKikibillSelectInsertBilDAO");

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
    public EsKikibillSelectInsertBilDAO(BusinessComponentContext context, String userId) {
        super(context, FUNCTION_NAME, userId);

        StringBuffer bf = new StringBuffer();
        bf.append("SELECT ");
        bf.append(HINT + " ");
        bf.append   ("A_BILL_RID, ");
        bf.append   ("A_BILL_ID, ");
        bf.append   ("A_SITEN_CD, ");
        bf.append   ("A_EIGYO_CD, ");
        bf.append   ("A_SC_CD, ");
        bf.append   ("A_BILL_NM, ");
        bf.append   ("A_BILL_KNM, ");
        bf.append   ("A_SYOZAI_NM, ");
        bf.append   ("A_SYOZAI_KNM, ");
        bf.append   ("A_SISNKAI_CD, ");
        bf.append   ("A_SISNJGSH_CD, ");
        bf.append   ("A_BLRANK_CD, ");
        bf.append   ("A_LAT, ");
        bf.append   ("A_LNG, ");
        bf.append   ("A_GYOUKAKU_FLG, ");
        bf.append   ("A_TOKUTEI_ON_FLG, ");
        bf.append   ("A_ENGINE_FLG, ");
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
        bf.append   (concatWkSchemaNm("ES_KIKIBILL_KS "));
        bf.append("WHERE ");
        bf.append   ("A_DATA_SAKUSEI_ID = ? ");
        bf.append   ("AND ");
        bf.append   ("A_BILL_ID = ? ");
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
            while (rs.next()) {
                EsKikibillBO row = new EsKikibillBO(dataSakuseiBO);
                row.setBillRid(rs.getBigDecimal("A_BILL_RID"));
                row.setBillId(rs.getString("A_BILL_ID"));
                row.setSitenCd(rs.getBigDecimal("A_SITEN_CD"));
                row.setEigyoCd(rs.getBigDecimal("A_EIGYO_CD"));
                row.setScCd(rs.getBigDecimal("A_SC_CD"));
                row.setBillNm(rs.getString("A_BILL_NM"));
                row.setBillKnm(rs.getString("A_BILL_KNM"));
                row.setSyozaiNm(rs.getString("A_SYOZAI_NM"));
                row.setSyozaiKnm(rs.getString("A_SYOZAI_KNM"));
                row.setSisnkaiCd(rs.getBigDecimal("A_SISNKAI_CD"));
                row.setSisnjgshCd(rs.getBigDecimal("A_SISNJGSH_CD"));
                row.setBlrankCd(rs.getBigDecimal("A_BLRANK_CD"));
                row.setLat(rs.getBigDecimal("A_LAT"));
                row.setLng(rs.getBigDecimal("A_LNG"));
                row.setGyoukakuFlg(rs.getBigDecimal("A_GYOUKAKU_FLG"));
                row.setTokuteiOnFlg(rs.getBigDecimal("A_TOKUTEI_ON_FLG"));
                row.setEngineFlg(rs.getBigDecimal("A_ENGINE_FLG"));
                row.setGenyouFlg(rs.getBigDecimal("A_GENYOU_FLG"));
                row.setYukoFromDt(rs.getTimestamp("A_YUKO_FROM_DT"));
                row.setYukoEndDt(rs.getTimestamp("A_YUKO_END_DT"));
                row.setDataTimestanp(rs.getTimestamp("A_DATA_TIMESTANP"));
                row.setRecTimestamp(rs.getTimestamp("A_REC_TIMESTAMP"));
                row.setRecUpdateId(rs.getString("A_REC_UPDATE_ID"));
                row.setDataSaId(rs.getLong("A_DATA_SA_ID"));
                row.setKansiIraiId(rs.getLong("A_KANSI_IRAI_ID"));
                row.setDataSaFlg(rs.getInt("A_DATA_SA_FLG"));
                lst.add(row);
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
 * $Log: EsKikibillSelectInsertBilDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
