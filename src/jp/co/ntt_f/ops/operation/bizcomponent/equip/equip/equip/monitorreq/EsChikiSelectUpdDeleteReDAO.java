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
 * <p>[概 要] 差分地気テーブルより更新後・削除データを検索する永続化クラスです。</p>
 * <p>[詳 細] ES_CHIKIテーブル検索(キー:A_CHIKI_ID)クラスです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/04/11 CWK2-0139 SI4 対応。
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 前田 淳子
 * @author 2006/04/11 鈴木 加奈 CWK2-0139 SI4 故障対応
 */
public final class EsChikiSelectUpdDeleteReDAO extends AbstractSchemaDAO implements ISelectDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EsChikiSelectUpdDeleteReDAO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "差分地気テーブル更新後・削除データ検索機能";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(EsChikiSelectUpdDeleteReDAO.class);

    /**
     * ヒント句です。
     */
    private static final String HINT =
                    DBUtil.createSelHint("", "EsChikiSelectUpdDeleteReDAO");

    /**
     * 検索用の SQL 文です。
     */
    private String selectSql;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2006/04/11 CWK2-0139 SI4 対応。
     * @param context 共有オブジェクト格納オブジェクト
     * @param userId ユーザID
     */
    public EsChikiSelectUpdDeleteReDAO(BusinessComponentContext context, String userId) {
        super(context, FUNCTION_NAME, userId);

        StringBuffer bf = new StringBuffer();
        // 旧新情報をまとめて取得
        bf.append("SELECT ");
        bf.append(HINT + " ");
        bf.append   ("A.A_CHIKI_ID A_CHIKI_ID_DELETE, ");
        bf.append   ("A.A_XFER_ID A_XFER_ID_DELETE, ");
        bf.append   ("A.A_SOTI_ID A_SOTI_ID_DELETE, ");
        bf.append   ("A.A_CHIKI_TERM_NO A_CHIKI_TERM_NO_DELETE, ");
        bf.append   ("A.A_KEIHOU_CD A_KEIHOU_CD_DELETE, ");
        bf.append   ("A.A_KEIHOUSBT_CD A_KEIHOUSBT_CD_DELETE, ");
        bf.append   ("A.A_TIKITANSISBT_CD A_TIKITANSISBT_CD_DELETE, ");
        bf.append   ("A.A_TAIOUBUNRUI_CD A_TAIOUBUNRUI_CD_DELETE, ");
        bf.append   ("A.A_TIDENMSK_FLG A_TIDENMSK_FLG_DELETE, ");
        bf.append   ("A.A_KEIHO_MSK_FLG A_KEIHO_MSK_FLG_DELETE, ");
        bf.append   ("A.A_AUTO_DELIV_FLG A_AUTO_DELIV_FLG_DELETE, ");
        bf.append   ("A.A_AUTO_TAIO_FLG A_AUTO_TAIO_FLG_DELETE, ");
        bf.append   ("A.A_TM1_FLG A_TM1_FLG_DELETE, ");
        bf.append   ("A.A_TM1_VALUE A_TM1_VALUE_DELETE, ");
        bf.append   ("A.A_TM1_KHSBT_CD A_TM1_KHSBT_CD_DELETE, ");
        bf.append   ("A.A_TM1_THBRI_CD A_TM1_THBRI_CD_DELETE, ");
        bf.append   ("A.A_TM1_TMASK_FLG A_TM1_TMASK_FLG_DELETE, ");
        bf.append   ("A.A_TM1_MASK_FLG A_TM1_MASK_FLG_DELETE, ");
        bf.append   ("A.A_TM1_DELIV_FLG A_TM1_DELIV_FLG_DELETE, ");
        bf.append   ("A.A_TM1_TAIO_FLG A_TM1_TAIO_FLG_DELETE, ");
        bf.append   ("A.A_TM1_MACRO_FLG A_TM1_MACRO_FLG_DELETE, ");
        bf.append   ("A.A_TM2_FLG A_TM2_FLG_DELETE, ");
        bf.append   ("A.A_TM2_VALUE A_TM2_VALUE_DELETE, ");
        bf.append   ("A.A_TM2_KHSBT_CD A_TM2_KHSBT_CD_DELETE, ");
        bf.append   ("A.A_TM2_THBRI_CD A_TM2_THBRI_CD_DELETE, ");
        bf.append   ("A.A_TM2_TMASK_FLG A_TM2_TMASK_FLG_DELETE, ");
        bf.append   ("A.A_TM2_MASK_FLG A_TM2_MASK_FLG_DELETE, ");
        bf.append   ("A.A_TM2_DELIV_FLG A_TM2_DELIV_FLG_DELETE, ");
        bf.append   ("A.A_TM2_TAIO_FLG A_TM2_TAIO_FLG_DELETE, ");
        bf.append   ("A.A_TM2_MACRO_FLG A_TM2_MACRO_FLG_DELETE, ");
        bf.append   ("A.A_MACRO_FLG A_MACRO_FLG_DELETE, ");
        bf.append   ("A.A_OID A_OID_DELETE, ");
        bf.append   ("A.A_MIB_TYPE A_MIB_TYPE_DELETE, ");
        bf.append   ("A.A_HASSEI_ID A_HASSEI_ID_DELETE, ");
        bf.append   ("A.A_HA_FU_KBN A_HA_FU_KBN_DELETE, ");
        bf.append   ("A.A_DATA_TIMESTANP A_DATA_TIMESTANP_DELETE, ");
        bf.append   ("A.A_REC_TIMESTAMP A_REC_TIMESTAMP_DELETE, ");
        bf.append   ("A.A_REC_UPDATE_ID A_REC_UPDATE_ID_DELETE, ");
        bf.append   ("A.A_DATA_SA_ID A_DATA_SA_ID_DELETE, ");
        bf.append   ("A.A_KANSI_IRAI_ID A_KANSI_IRAI_ID_DELETE, ");
        bf.append   ("A.A_DATA_SA_FLG A_DATA_SA_FLG_DELETE, ");
        bf.append   ("B.A_CHIKI_ID A_CHIKI_ID_UPDATE, ");
        bf.append   ("B.A_XFER_ID A_XFER_ID_UPDATE, ");
        bf.append   ("B.A_SOTI_ID A_SOTI_ID_UPDATE, ");
        bf.append   ("B.A_CHIKI_TERM_NO A_CHIKI_TERM_NO_UPDATE, ");
        bf.append   ("B.A_KEIHOU_CD A_KEIHOU_CD_UPDATE, ");
        bf.append   ("B.A_KEIHOUSBT_CD A_KEIHOUSBT_CD_UPDATE, ");
        bf.append   ("B.A_TIKITANSISBT_CD A_TIKITANSISBT_CD_UPDATE, ");
        bf.append   ("B.A_TAIOUBUNRUI_CD A_TAIOUBUNRUI_CD_UPDATE, ");
        bf.append   ("B.A_TIDENMSK_FLG A_TIDENMSK_FLG_UPDATE, ");
        bf.append   ("B.A_KEIHO_MSK_FLG A_KEIHO_MSK_FLG_UPDATE, ");
        bf.append   ("B.A_AUTO_DELIV_FLG A_AUTO_DELIV_FLG_UPDATE, ");
        bf.append   ("B.A_AUTO_TAIO_FLG A_AUTO_TAIO_FLG_UPDATE, ");
        bf.append   ("B.A_TM1_FLG A_TM1_FLG_UPDATE, ");
        bf.append   ("B.A_TM1_VALUE A_TM1_VALUE_UPDATE, ");
        bf.append   ("B.A_TM1_KHSBT_CD A_TM1_KHSBT_CD_UPDATE, ");
        bf.append   ("B.A_TM1_THBRI_CD A_TM1_THBRI_CD_UPDATE, ");
        bf.append   ("B.A_TM1_TMASK_FLG A_TM1_TMASK_FLG_UPDATE, ");
        bf.append   ("B.A_TM1_MASK_FLG A_TM1_MASK_FLG_UPDATE, ");
        bf.append   ("B.A_TM1_DELIV_FLG A_TM1_DELIV_FLG_UPDATE, ");
        bf.append   ("B.A_TM1_TAIO_FLG A_TM1_TAIO_FLG_UPDATE, ");
        bf.append   ("B.A_TM1_MACRO_FLG A_TM1_MACRO_FLG_UPDATE, ");
        bf.append   ("B.A_TM2_FLG A_TM2_FLG_UPDATE, ");
        bf.append   ("B.A_TM2_VALUE A_TM2_VALUE_UPDATE, ");
        bf.append   ("B.A_TM2_KHSBT_CD A_TM2_KHSBT_CD_UPDATE, ");
        bf.append   ("B.A_TM2_THBRI_CD A_TM2_THBRI_CD_UPDATE, ");
        bf.append   ("B.A_TM2_TMASK_FLG A_TM2_TMASK_FLG_UPDATE, ");
        bf.append   ("B.A_TM2_MASK_FLG A_TM2_MASK_FLG_UPDATE, ");
        bf.append   ("B.A_TM2_DELIV_FLG A_TM2_DELIV_FLG_UPDATE, ");
        bf.append   ("B.A_TM2_TAIO_FLG A_TM2_TAIO_FLG_UPDATE, ");
        bf.append   ("B.A_TM2_MACRO_FLG A_TM2_MACRO_FLG_UPDATE, ");
        bf.append   ("B.A_MACRO_FLG A_MACRO_FLG_UPDATE, ");
        bf.append   ("B.A_OID A_OID_UPDATE, ");
        bf.append   ("B.A_MIB_TYPE A_MIB_TYPE_UPDATE, ");
        bf.append   ("B.A_HASSEI_ID A_HASSEI_ID_UPDATE, ");
        bf.append   ("B.A_HA_FU_KBN A_HA_FU_KBN_UPDATE, ");
        bf.append   ("B.A_DATA_TIMESTANP A_DATA_TIMESTANP_UPDATE, ");
        bf.append   ("B.A_REC_TIMESTAMP A_REC_TIMESTAMP_UPDATE, ");
        bf.append   ("B.A_REC_UPDATE_ID A_REC_UPDATE_ID_UPDATE, ");
        bf.append   ("B.A_DATA_SA_ID A_DATA_SA_ID_UPDATE, ");
        bf.append   ("B.A_KANSI_IRAI_ID A_KANSI_IRAI_ID_UPDATE, ");
        bf.append   ("B.A_DATA_SA_FLG A_DATA_SA_FLG_UPDATE ");
        bf.append("FROM ");
        bf.append   (concatWkSchemaNm("ES_CHIKI") + " A, ");
        bf.append   ("(SELECT ");
        bf.append       ("A_CHIKI_ID, ");
        bf.append       ("A_XFER_ID, ");
        bf.append       ("A_SOTI_ID, ");
        bf.append       ("A_CHIKI_TERM_NO, ");
        bf.append       ("A_KEIHOU_CD, ");
        bf.append       ("A_KEIHOUSBT_CD, ");
        bf.append       ("A_TIKITANSISBT_CD, ");
        bf.append       ("A_TAIOUBUNRUI_CD, ");
        bf.append       ("A_TIDENMSK_FLG, ");
        bf.append       ("A_KEIHO_MSK_FLG, ");
        bf.append       ("A_AUTO_DELIV_FLG, ");
        bf.append       ("A_AUTO_TAIO_FLG, ");
        bf.append       ("A_TM1_FLG, ");
        bf.append       ("A_TM1_VALUE, ");
        bf.append       ("A_TM1_KHSBT_CD, ");
        bf.append       ("A_TM1_THBRI_CD, ");
        bf.append       ("A_TM1_TMASK_FLG, ");
        bf.append       ("A_TM1_MASK_FLG, ");
        bf.append       ("A_TM1_DELIV_FLG, ");
        bf.append       ("A_TM1_TAIO_FLG, ");
        bf.append       ("A_TM1_MACRO_FLG, ");
        bf.append       ("A_TM2_FLG, ");
        bf.append       ("A_TM2_VALUE, ");
        bf.append       ("A_TM2_KHSBT_CD, ");
        bf.append       ("A_TM2_THBRI_CD, ");
        bf.append       ("A_TM2_TMASK_FLG, ");
        bf.append       ("A_TM2_MASK_FLG, ");
        bf.append       ("A_TM2_DELIV_FLG, ");
        bf.append       ("A_TM2_TAIO_FLG, ");
        bf.append       ("A_TM2_MACRO_FLG, ");
        bf.append       ("A_MACRO_FLG, ");
        bf.append       ("A_OID, ");
        bf.append       ("A_MIB_TYPE, ");
        bf.append       ("A_HASSEI_ID, ");
        bf.append       ("A_HA_FU_KBN, ");
        bf.append       ("A_DATA_TIMESTANP, ");
        bf.append       ("A_REC_TIMESTAMP, ");
        bf.append       ("A_REC_UPDATE_ID, ");
        bf.append       ("A_DATA_SAKUSEI_ID, ");
        bf.append       ("A_DATA_SA_ID, ");
        bf.append       ("A_KANSI_IRAI_ID, ");
        bf.append       ("A_DATA_SA_FLG ");
        bf.append   ("FROM ");
        bf.append       (concatWkSchemaNm("ES_CHIKI "));
        bf.append   ("WHERE ");
        bf.append       ("A_DATA_SAKUSEI_ID = ? AND ");
        // CWK2-0139 SI4 削除行
//        bf.append       ("A_XFER_ID = ? AND ");
        bf.append       ("A_DATA_SA_FLG = '" + DataSaFlgConstants.AFTER_UPDATE + "') B ");
        bf.append("WHERE ");
        bf.append   ("A.A_DATA_SAKUSEI_ID = ? AND ");
        // CWK2-0139 SI4 削除行
//        bf.append   ("A.A_XFER_ID = ? AND ");
        bf.append   ("A.A_DATA_SA_FLG = '" + DataSaFlgConstants.DELETE + "' AND ");
        bf.append   ("A.A_DATA_SAKUSEI_ID = B.A_DATA_SAKUSEI_ID(+) AND ");
        // CWK2-0139 SI4 削除行
//        bf.append   ("A.A_XFER_ID = B.A_XFER_ID(+) AND ");
        bf.append   ("A.A_CHIKI_ID = B.A_CHIKI_ID(+) ");
        selectSql = bf.toString();
    }

    /**
     * <p>[概 要] 検索処理を行なうメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2006/04/11 CWK2-0139 SI4 対応。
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
            // CWK2-0139 SI4 修正開始
//            pstmt.setString(2, dataSakuseiBO.getDataSatblId());
//            pstmt.setLong(3, dataSakuseiBO.getDataSakuseiId());
//            pstmt.setString(4, dataSakuseiBO.getDataSatblId());
            pstmt.setLong(2, dataSakuseiBO.getDataSakuseiId());
            // CWK2-0139 SI4 修正終了
            rs = pstmt.executeQuery();
            if (rs != null) {
                ResultSetWrap rsw = new ResultSetWrap(rs);
                while (rs.next()) {
                    MonitorDataSelectOldNewEsChikiBO row = new MonitorDataSelectOldNewEsChikiBO();
                    EsChikiBO rowOld = new EsChikiBO(dataSakuseiBO);    // 旧データ
                    EsChikiBO rowNew = new EsChikiBO(dataSakuseiBO);    // 新データ
                    // 削除データを取得します。
                    rowOld.setChikiId(rsw.getString("A_CHIKI_ID_DELETE"));
                    rowOld.setXferId(rsw.getString("A_XFER_ID_DELETE"));
                    rowOld.setSotiId(rsw.getString("A_SOTI_ID_DELETE"));
                    rowOld.setChikiTermNo(rsw.getIntNull("A_CHIKI_TERM_NO_DELETE"));
                    rowOld.setKeihouCd(rsw.getInt("A_KEIHOU_CD_DELETE"));
                    rowOld.setKeihousbtCd(rsw.getInt("A_KEIHOUSBT_CD_DELETE"));
                    rowOld.setTikitansisbtCd(rsw.getInt("A_TIKITANSISBT_CD_DELETE"));
                    rowOld.setTaioubunruiCd(rsw.getIntNull("A_TAIOUBUNRUI_CD_DELETE"));
                    rowOld.setTidenmskFlg(rsw.getInt("A_TIDENMSK_FLG_DELETE"));
                    rowOld.setKeihoMskFlg(rsw.getInt("A_KEIHO_MSK_FLG_DELETE"));
                    rowOld.setAutoDelivFlg(rsw.getInt("A_AUTO_DELIV_FLG_DELETE"));
                    rowOld.setAutoTaioFlg(rsw.getInt("A_AUTO_TAIO_FLG_DELETE"));
                    rowOld.setTm1Flg(rsw.getInt("A_TM1_FLG_DELETE"));
                    rowOld.setTm1Value(rsw.getIntNull("A_TM1_VALUE_DELETE"));
                    rowOld.setTm1KhsbtCd(rsw.getIntNull("A_TM1_KHSBT_CD_DELETE"));
                    rowOld.setTm1ThbriCd(rsw.getIntNull("A_TM1_THBRI_CD_DELETE"));
                    rowOld.setTm1TmaskFlg(rsw.getIntNull("A_TM1_TMASK_FLG_DELETE"));
                    rowOld.setTm1MaskFlg(rsw.getIntNull("A_TM1_MASK_FLG_DELETE"));
                    rowOld.setTm1DelivFlg(rsw.getIntNull("A_TM1_DELIV_FLG_DELETE"));
                    rowOld.setTm1TaioFlg(rsw.getIntNull("A_TM1_TAIO_FLG_DELETE"));
                    rowOld.setTm1MacroFlg(rsw.getInt("A_TM1_MACRO_FLG_DELETE"));
                    rowOld.setTm2Flg(rsw.getInt("A_TM2_FLG_DELETE"));
                    rowOld.setTm2Value(rsw.getIntNull("A_TM2_VALUE_DELETE"));
                    rowOld.setTm2KhsbtCd(rsw.getIntNull("A_TM2_KHSBT_CD_DELETE"));
                    rowOld.setTm2ThbriCd(rsw.getIntNull("A_TM2_THBRI_CD_DELETE"));
                    rowOld.setTm2TmaskFlg(rsw.getIntNull("A_TM2_TMASK_FLG_DELETE"));
                    rowOld.setTm2MaskFlg(rsw.getIntNull("A_TM2_MASK_FLG_DELETE"));
                    rowOld.setTm2DelivFlg(rsw.getIntNull("A_TM2_DELIV_FLG_DELETE"));
                    rowOld.setTm2TaioFlg(rsw.getIntNull("A_TM2_TAIO_FLG_DELETE"));
                    rowOld.setTm2MacroFlg(rsw.getInt("A_TM2_MACRO_FLG_DELETE"));
                    rowOld.setMacroFlg(rsw.getInt("A_MACRO_FLG_DELETE"));
                    rowOld.setOid(rsw.getString("A_OID_DELETE"));
                    rowOld.setMibType(rsw.getIntNull("A_MIB_TYPE_DELETE"));
                    rowOld.setHasseiId(rsw.getString("A_HASSEI_ID_DELETE"));
                    rowOld.setHaFuKbn(rsw.getIntNull("A_HA_FU_KBN_DELETE"));
                    rowOld.setDataTimestanp(rsw.getTimestamp("A_DATA_TIMESTANP_DELETE"));
                    rowOld.setRecTimestamp(rsw.getTimestamp("A_REC_TIMESTAMP_DELETE"));
                    rowOld.setRecUpdateId(rsw.getString("A_REC_UPDATE_ID_DELETE"));
                    rowOld.setDataSaId(rsw.getLong("A_DATA_SA_ID_DELETE"));
                    rowOld.setKansiIraiId(rsw.getLong("A_KANSI_IRAI_ID_DELETE"));
                    rowOld.setDataSaFlg(rsw.getInt("A_DATA_SA_FLG_DELETE"));
                    // 更新後データを取得します。(外部結合により取得)
                    rowNew.setChikiId(rsw.getString("A_CHIKI_ID_UPDATE"));
                    rowNew.setXferId(rsw.getString("A_XFER_ID_UPDATE"));
                    rowNew.setSotiId(rsw.getString("A_SOTI_ID_UPDATE"));
                    rowNew.setChikiTermNo(rsw.getIntNull("A_CHIKI_TERM_NO_UPDATE"));
                    rowNew.setKeihouCd(rsw.getIntNull("A_KEIHOU_CD_UPDATE"));
                    rowNew.setKeihousbtCd(rsw.getIntNull("A_KEIHOUSBT_CD_UPDATE"));
                    rowNew.setTikitansisbtCd(rsw.getIntNull("A_TIKITANSISBT_CD_UPDATE"));
                    rowNew.setTaioubunruiCd(rsw.getIntNull("A_TAIOUBUNRUI_CD_UPDATE"));
                    rowNew.setTidenmskFlg(rsw.getIntNull("A_TIDENMSK_FLG_UPDATE"));
                    rowNew.setKeihoMskFlg(rsw.getIntNull("A_KEIHO_MSK_FLG_UPDATE"));
                    rowNew.setAutoDelivFlg(rsw.getIntNull("A_AUTO_DELIV_FLG_UPDATE"));
                    rowNew.setAutoTaioFlg(rsw.getIntNull("A_AUTO_TAIO_FLG_UPDATE"));
                    rowNew.setTm1Flg(rsw.getIntNull("A_TM1_FLG_UPDATE"));
                    rowNew.setTm1Value(rsw.getIntNull("A_TM1_VALUE_UPDATE"));
                    rowNew.setTm1KhsbtCd(rsw.getIntNull("A_TM1_KHSBT_CD_UPDATE"));
                    rowNew.setTm1ThbriCd(rsw.getIntNull("A_TM1_THBRI_CD_UPDATE"));
                    rowNew.setTm1TmaskFlg(rsw.getIntNull("A_TM1_TMASK_FLG_UPDATE"));
                    rowNew.setTm1MaskFlg(rsw.getIntNull("A_TM1_MASK_FLG_UPDATE"));
                    rowNew.setTm1DelivFlg(rsw.getIntNull("A_TM1_DELIV_FLG_UPDATE"));
                    rowNew.setTm1TaioFlg(rsw.getIntNull("A_TM1_TAIO_FLG_UPDATE"));
                    rowNew.setTm1MacroFlg(rsw.getIntNull("A_TM1_MACRO_FLG_UPDATE"));
                    rowNew.setTm2Flg(rsw.getIntNull("A_TM2_FLG_UPDATE"));
                    rowNew.setTm2Value(rsw.getIntNull("A_TM2_VALUE_UPDATE"));
                    rowNew.setTm2KhsbtCd(rsw.getIntNull("A_TM2_KHSBT_CD_UPDATE"));
                    rowNew.setTm2ThbriCd(rsw.getIntNull("A_TM2_THBRI_CD_UPDATE"));
                    rowNew.setTm2TmaskFlg(rsw.getIntNull("A_TM2_TMASK_FLG_UPDATE"));
                    rowNew.setTm2MaskFlg(rsw.getIntNull("A_TM2_MASK_FLG_UPDATE"));
                    rowNew.setTm2DelivFlg(rsw.getIntNull("A_TM2_DELIV_FLG_UPDATE"));
                    rowNew.setTm2TaioFlg(rsw.getIntNull("A_TM2_TAIO_FLG_UPDATE"));
                    rowNew.setTm2MacroFlg(rsw.getIntNull("A_TM2_MACRO_FLG_UPDATE"));
                    rowNew.setMacroFlg(rsw.getIntNull("A_MACRO_FLG_UPDATE"));
                    rowNew.setOid(rsw.getString("A_OID_UPDATE"));
                    rowNew.setMibType(rsw.getIntNull("A_MIB_TYPE_UPDATE"));
                    rowNew.setHasseiId(rsw.getString("A_HASSEI_ID_UPDATE"));
                    rowNew.setHaFuKbn(rsw.getIntNull("A_HA_FU_KBN_UPDATE"));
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
 * $Log: EsChikiSelectUpdDeleteReDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
