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
import jp.co.ntt_f.ops.common.constants.TikiTansiSbtCdConstants;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 差分地気テーブルより追加データを検索する永続化クラスです。</p>
 * <p>[詳 細] ES_CHIKIテーブル検索(キー:A_CHIKI_ID)クラスです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/05/24 CWK2-0109 FC 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 前田 淳子
 * @author 2006/05/24 西田 淳 CWK2-0109 FC 対応
 */
public final class EsChikiSelectInsertReDAO extends AbstractSchemaDAO implements ISelectDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EsChikiSelectInsertReDAO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "差分地気テーブル追加データ検索機能";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(EsChikiSelectInsertReDAO.class);

    /**
     * ヒント句です。
     */
    private static final String HINT =
                    DBUtil.createSelHint("", "EsChikiSelectInsertReDAO");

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
    public EsChikiSelectInsertReDAO(BusinessComponentContext context, String userId) {
        super(context, FUNCTION_NAME, userId);

        StringBuffer bf = new StringBuffer();
        bf.append("SELECT ");
        bf.append(HINT + " ");
        bf.append   ("A_CHIKI_ID, ");
        bf.append   ("A_XFER_ID, ");
        bf.append   ("A_SOTI_ID, ");
        bf.append   ("A_CHIKI_TERM_NO, ");
        bf.append   ("A_KEIHOU_CD, ");
        bf.append   ("A_KEIHOUSBT_CD, ");
        bf.append   ("A_TIKITANSISBT_CD, ");
        bf.append   ("A_TAIOUBUNRUI_CD, ");
        bf.append   ("A_TIDENMSK_FLG, ");
        bf.append   ("A_KEIHO_MSK_FLG, ");
        bf.append   ("A_AUTO_DELIV_FLG, ");
        bf.append   ("A_AUTO_TAIO_FLG, ");
        bf.append   ("A_TM1_FLG, ");
        bf.append   ("A_TM1_VALUE, ");
        bf.append   ("A_TM1_KHSBT_CD, ");
        bf.append   ("A_TM1_THBRI_CD, ");
        bf.append   ("A_TM1_TMASK_FLG, ");
        bf.append   ("A_TM1_MASK_FLG, ");
        bf.append   ("A_TM1_DELIV_FLG, ");
        bf.append   ("A_TM1_TAIO_FLG, ");
        bf.append   ("A_TM1_MACRO_FLG, ");
        bf.append   ("A_TM2_FLG, ");
        bf.append   ("A_TM2_VALUE, ");
        bf.append   ("A_TM2_KHSBT_CD, ");
        bf.append   ("A_TM2_THBRI_CD, ");
        bf.append   ("A_TM2_TMASK_FLG, ");
        bf.append   ("A_TM2_MASK_FLG, ");
        bf.append   ("A_TM2_DELIV_FLG, ");
        bf.append   ("A_TM2_TAIO_FLG, ");
        bf.append   ("A_TM2_MACRO_FLG, ");
        bf.append   ("A_MACRO_FLG, ");
        bf.append   ("A_OID, ");
        bf.append   ("A_MIB_TYPE, ");
        bf.append   ("A_HASSEI_ID, ");
        bf.append   ("A_HA_FU_KBN, ");
        bf.append   ("A_DATA_TIMESTANP, ");
        bf.append   ("A_REC_TIMESTAMP, ");
        bf.append   ("A_REC_UPDATE_ID, ");
        bf.append   ("A_DATA_SA_ID, ");
        bf.append   ("A_KANSI_IRAI_ID, ");
        bf.append   ("A_DATA_SA_FLG ");
        bf.append("FROM ");
        bf.append   (concatWkSchemaNm("ES_CHIKI "));
        bf.append("WHERE ");
        bf.append   ("A_DATA_SAKUSEI_ID = ? ");
        bf.append   ("AND ");
        bf.append   ("A_XFER_ID = ? ");
        bf.append   ("AND ");
        bf.append   ("A_TIKITANSISBT_CD IN ('" + TikiTansiSbtCdConstants.BATTERY_DISCHARGE + "', ");
        bf.append                           ("'" + TikiTansiSbtCdConstants.BATTERY_CHARGE + "', ");
// CWK2-0109 修正開始
//        bf.append                           ("'" + TikiTansiSbtCdConstants.ENGINE_OPERATION + "', ");
//        bf.append                           ("'" + TikiTansiSbtCdConstants.ENGINE_TROUBLE + "') ");
        bf.append                           ("'" + TikiTansiSbtCdConstants.ENGINE_OPERATION + "') ");
// CWK2-0109 修正終了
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
                    EsChikiBO row = new EsChikiBO(dataSakuseiBO);
                    row.setChikiId(rsw.getString("A_CHIKI_ID"));
                    row.setXferId(rsw.getString("A_XFER_ID"));
                    row.setSotiId(rsw.getString("A_SOTI_ID"));
                    row.setChikiTermNo(rsw.getIntNull("A_CHIKI_TERM_NO"));
                    row.setKeihouCd(rsw.getInt("A_KEIHOU_CD"));
                    row.setKeihousbtCd(rsw.getInt("A_KEIHOUSBT_CD"));
                    row.setTikitansisbtCd(rsw.getInt("A_TIKITANSISBT_CD"));
                    row.setTaioubunruiCd(rsw.getIntNull("A_TAIOUBUNRUI_CD"));
                    row.setTidenmskFlg(rsw.getInt("A_TIDENMSK_FLG"));
                    row.setKeihoMskFlg(rsw.getInt("A_KEIHO_MSK_FLG"));
                    row.setAutoDelivFlg(rsw.getInt("A_AUTO_DELIV_FLG"));
                    row.setAutoTaioFlg(rsw.getInt("A_AUTO_TAIO_FLG"));
                    row.setTm1Flg(rsw.getInt("A_TM1_FLG"));
                    row.setTm1Value(rsw.getIntNull("A_TM1_VALUE"));
                    row.setTm1KhsbtCd(rsw.getIntNull("A_TM1_KHSBT_CD"));
                    row.setTm1ThbriCd(rsw.getIntNull("A_TM1_THBRI_CD"));
                    row.setTm1TmaskFlg(rsw.getIntNull("A_TM1_TMASK_FLG"));
                    row.setTm1MaskFlg(rsw.getIntNull("A_TM1_MASK_FLG"));
                    row.setTm1DelivFlg(rsw.getIntNull("A_TM1_DELIV_FLG"));
                    row.setTm1TaioFlg(rsw.getIntNull("A_TM1_TAIO_FLG"));
                    row.setTm1MacroFlg(rsw.getInt("A_TM1_MACRO_FLG"));
                    row.setTm2Flg(rsw.getInt("A_TM2_FLG"));
                    row.setTm2Value(rsw.getIntNull("A_TM2_VALUE"));
                    row.setTm2KhsbtCd(rsw.getIntNull("A_TM2_KHSBT_CD"));
                    row.setTm2ThbriCd(rsw.getIntNull("A_TM2_THBRI_CD"));
                    row.setTm2TmaskFlg(rsw.getIntNull("A_TM2_TMASK_FLG"));
                    row.setTm2MaskFlg(rsw.getIntNull("A_TM2_MASK_FLG"));
                    row.setTm2DelivFlg(rsw.getIntNull("A_TM2_DELIV_FLG"));
                    row.setTm2TaioFlg(rsw.getIntNull("A_TM2_TAIO_FLG"));
                    row.setTm2MacroFlg(rsw.getInt("A_TM2_MACRO_FLG"));
                    row.setMacroFlg(rsw.getInt("A_MACRO_FLG"));
                    row.setOid(rsw.getString("A_OID"));
                    row.setMibType(rsw.getIntNull("A_MIB_TYPE"));
                    row.setHasseiId(rsw.getString("A_HASSEI_ID"));
                    row.setHaFuKbn(rsw.getIntNull("A_HA_FU_KBN"));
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
 * $Log: EsChikiSelectInsertReDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
