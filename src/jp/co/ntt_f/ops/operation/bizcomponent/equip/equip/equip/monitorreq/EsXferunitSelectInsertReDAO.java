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
 * <p>[概 要] 差分情報転送装置ユニットテーブルより追加データを検索する永続化クラスです。</p>
 * <p>[詳 細] ES_XFERUNITテーブル検索(キー:A_XFERUNIT_ID)クラスです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <P>[履 歴] 2006/08/07 CWK2-0048 MA 対応。</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 前田 淳子
 * @author 2006/08/07 津崎 真一 CWK2-0048 MA 故障対応
 */
public final class EsXferunitSelectInsertReDAO extends AbstractSchemaDAO implements ISelectDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EsXferunitSelectInsertReDAO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "差分情報転送装置ユニットテーブル追加データ検索機能";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(EsXferunitSelectInsertReDAO.class);

    /**
     * ヒント句です。
     */
    private static final String HINT =
                    DBUtil.createSelHint("", "EsXferunitSelectInsertReDAO");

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
    public EsXferunitSelectInsertReDAO(BusinessComponentContext context, String userId) {
        super(context, FUNCTION_NAME, userId);

        StringBuffer bf = new StringBuffer();
        bf.append("SELECT ");
        bf.append(HINT + " ");
        bf.append   ("A_XFERUNIT_RID, ");
        bf.append   ("A_CENTER_DIV_ID, ");
        bf.append   ("A_XFER_ID, ");
        bf.append   ("A_XFERUNIT_ID, ");
        bf.append   ("A_BILL_ID, ");
        bf.append   ("A_FLOOR_CD, ");
        bf.append   ("A_XFERUNIT_CNM, ");
        bf.append   ("A_XFERUNIT_KNM, ");
        bf.append   ("A_GOKI, ");
        bf.append   ("A_XFERUNIT_SBT, ");
        bf.append   ("A_TAIOUBUNRUI_CD, ");
        bf.append   ("A_HOST_NM, ");
        bf.append   ("A_KIKI_CD, ");
        bf.append   ("A_SISNKAI_CD, ");
        bf.append   ("A_SISNJGHB_CD, ");
        bf.append   ("A_SISNJGBU_CD, ");
        bf.append   ("A_SISNJGSH_CD, ");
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
        bf.append   (concatWkSchemaNm("ES_XFERUNIT "));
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
                    EsXferunitBO row = new EsXferunitBO(dataSakuseiBO);
                    row.setXferunitRid(rsw.getLong("A_XFERUNIT_RID"));
                    row.setCenterDivId(rsw.getString("A_CENTER_DIV_ID"));
                    row.setXferId(rsw.getString("A_XFER_ID"));
                    row.setXferunitId(rsw.getString("A_XFERUNIT_ID"));
                    row.setBillId(rsw.getString("A_BILL_ID"));
                    row.setFloorCd(rsw.getInt("A_FLOOR_CD"));
                    row.setXferunitCnm(rsw.getString("A_XFERUNIT_CNM"));
                    row.setXferunitKnm(rsw.getString("A_XFERUNIT_KNM"));
                    row.setGoki(rsw.getInt("A_GOKI"));
                    row.setXferunitSbt(rsw.getInt("A_XFERUNIT_SBT"));
                    row.setTaioubunruiCd(rsw.getIntNull("A_TAIOUBUNRUI_CD"));
                    row.setHostNm(rsw.getString("A_HOST_NM"));
                    row.setKikiCd(rsw.getLong("A_KIKI_CD"));
                    row.setSisnkaiCd(rsw.getInt("A_SISNKAI_CD"));
                    row.setSisnjghbCd(rsw.getInt("A_SISNJGHB_CD"));
                    row.setSisnjgbuCd(rsw.getInt("A_SISNJGBU_CD"));
                    row.setSisnjgshCd(rsw.getInt("A_SISNJGSH_CD"));
                    row.setSetubiId(rsw.getString("A_SETUBI_ID"));
                    row.setGenyouFlg(rsw.getInt("A_GENYOU_FLG"));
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
 * $Log: EsXferunitSelectInsertReDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
