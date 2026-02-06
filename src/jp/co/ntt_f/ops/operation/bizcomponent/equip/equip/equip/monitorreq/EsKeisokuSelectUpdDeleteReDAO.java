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
 * <p>[概 要] 差分計測テーブルより更新後・削除データを検索する永続化クラスです。</p>
 * <p>[詳 細] ES_KEISOKUテーブル検索(キー:A_KEISOKU_ID)クラスです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/04/11 CWK2-0139 SI4 対応。
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 前田 淳子
 * @author 2006/04/11 鈴木 加奈 CWK2-0139 SI4 故障対応
 */
public final class EsKeisokuSelectUpdDeleteReDAO extends AbstractSchemaDAO implements ISelectDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EsKeisokuSelectUpdDeleteReDAO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "差分計測テーブル更新後・削除データ検索機能";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(EsKeisokuSelectUpdDeleteReDAO.class);

    /**
     * ヒント句です。
     */
    private static final String HINT =
                    DBUtil.createSelHint("", "EsKeisokuSelectUpdDeleteReDAO");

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
    public EsKeisokuSelectUpdDeleteReDAO(BusinessComponentContext context, String userId) {
        super(context, FUNCTION_NAME, userId);

        StringBuffer bf = new StringBuffer();
        // 旧新情報をまとめて取得
        bf.append("SELECT ");
        bf.append(HINT + " ");
        bf.append   ("A.A_KEISOKU_ID A_KEISOKU_ID_DELETE, ");
        bf.append   ("A.A_XFER_ID A_XFER_ID_DELETE, ");
        bf.append   ("A.A_SOTI_ID A_SOTI_ID_DELETE, ");
        bf.append   ("A.A_KEISOKU_NO A_KEISOKU_NO_DELETE, ");
        bf.append   ("A.A_KEISOKU_CD A_KEISOKU_CD_DELETE, ");
        bf.append   ("A.A_KEISOKUTANSISBT_CD A_KEISOKUTANSISBT_CD_DELETE, ");
        bf.append   ("A.A_KEISOKUTANI_CD A_KEISOKUTANI_CD_DELETE, ");
        bf.append   ("A.A_BAIRITU A_BAIRITU_DELETE, ");
        bf.append   ("A.A_HOSEI A_HOSEI_DELETE, ");
        bf.append   ("A.A_TEIKAKU A_TEIKAKU_DELETE, ");
        bf.append   ("A.A_KN_UP_FLG A_KN_UP_FLG_DELETE, ");
        bf.append   ("A.A_KN_UP_VALUE A_KN_UP_VALUE_DELETE, ");
        bf.append   ("A.A_KN_UP_KHSBT_CD A_KN_UP_KHSBT_CD_DELETE, ");
        bf.append   ("A.A_KN_UP_THBRI_CD A_KN_UP_THBRI_CD_DELETE, ");
        bf.append   ("A.A_KN_UP_TMASK_FLG A_KN_UP_TMASK_FLG_DELETE, ");
        bf.append   ("A.A_KN_UP_MASK_FLG A_KN_UP_MASK_FLG_DELETE, ");
        bf.append   ("A.A_KN_UP_DELIV_FLG A_KN_UP_DELIV_FLG_DELETE, ");
        bf.append   ("A.A_KN_UP_TAIO_FLG A_KN_UP_TAIO_FLG_DELETE, ");
        bf.append   ("A.A_KN_UP_MACRO_FLG A_KN_UP_MACRO_FLG_DELETE, ");
        bf.append   ("A.A_KN_DN_FLG A_KN_DN_FLG_DELETE, ");
        bf.append   ("A.A_KN_DN_VALUE A_KN_DN_VALUE_DELETE, ");
        bf.append   ("A.A_KN_DN_KHSBT_CD A_KN_DN_KHSBT_CD_DELETE, ");
        bf.append   ("A.A_KN_DN_THBRI_CD A_KN_DN_THBRI_CD_DELETE, ");
        bf.append   ("A.A_KN_DN_TMASK_FLG A_KN_DN_TMASK_FLG_DELETE, ");
        bf.append   ("A.A_KN_DN_MASK_FLG A_KN_DN_MASK_FLG_DELETE, ");
        bf.append   ("A.A_KN_DN_DELIV_FLG A_KN_DN_DELIV_FLG_DELETE, ");
        bf.append   ("A.A_KN_DN_TAIO_FLG A_KN_DN_TAIO_FLG_DELETE, ");
        bf.append   ("A.A_KN_DN_MACRO_FLG A_KN_DN_MACRO_FLG_DELETE, ");
        bf.append   ("A.A_HZ_UP_FLG A_HZ_UP_FLG_DELETE, ");
        bf.append   ("A.A_HZ_UP_VALUE A_HZ_UP_VALUE_DELETE, ");
        bf.append   ("A.A_HZ_UP_KHSBT_CD A_HZ_UP_KHSBT_CD_DELETE, ");
        bf.append   ("A.A_HZ_UP_THBRI_CD A_HZ_UP_THBRI_CD_DELETE, ");
        bf.append   ("A.A_HZ_UP_TMASK_FLG A_HZ_UP_TMASK_FLG_DELETE, ");
        bf.append   ("A.A_HZ_UP_MASK_FLG A_HZ_UP_MASK_FLG_DELETE, ");
        bf.append   ("A.A_HZ_UP_DELIV_FLG A_HZ_UP_DELIV_FLG_DELETE, ");
        bf.append   ("A.A_HZ_UP_TAIO_FLG A_HZ_UP_TAIO_FLG_DELETE, ");
        bf.append   ("A.A_HZ_UP_MACRO_FLG A_HZ_UP_MACRO_FLG_DELETE, ");
        bf.append   ("A.A_HZ_DN_FLG A_HZ_DN_FLG_DELETE, ");
        bf.append   ("A.A_HZ_DN_VALUE A_HZ_DN_VALUE_DELETE, ");
        bf.append   ("A.A_HZ_DN_KHSBT_CD A_HZ_DN_KHSBT_CD_DELETE, ");
        bf.append   ("A.A_HZ_DN_THBRI_CD A_HZ_DN_THBRI_CD_DELETE, ");
        bf.append   ("A.A_HZ_DN_TMASK_FLG A_HZ_DN_TMASK_FLG_DELETE, ");
        bf.append   ("A.A_HZ_DN_MASK_FLG A_HZ_DN_MASK_FLG_DELETE, ");
        bf.append   ("A.A_HZ_DN_DELIV_FLG A_HZ_DN_DELIV_FLG_DELETE, ");
        bf.append   ("A.A_HZ_DN_TAIO_FLG A_HZ_DN_TAIO_FLG_DELETE, ");
        bf.append   ("A.A_HZ_DN_MACRO_FLG A_HZ_DN_MACRO_FLG_DELETE, ");
        bf.append   ("A.A_OID A_OID_DELETE, ");
        bf.append   ("A.A_DATA_TIMESTANP A_DATA_TIMESTANP_DELETE, ");
        bf.append   ("A.A_REC_TIMESTAMP A_REC_TIMESTAMP_DELETE, ");
        bf.append   ("A.A_REC_UPDATE_ID A_REC_UPDATE_ID_DELETE, ");
        bf.append   ("A.A_DATA_SA_ID A_DATA_SA_ID_DELETE, ");
        bf.append   ("A.A_KANSI_IRAI_ID A_KANSI_IRAI_ID_DELETE, ");
        bf.append   ("A.A_DATA_SA_FLG A_DATA_SA_FLG_DELETE, ");
        bf.append   ("B.A_KEISOKU_ID A_KEISOKU_ID_UPDATE, ");
        bf.append   ("B.A_XFER_ID A_XFER_ID_UPDATE, ");
        bf.append   ("B.A_SOTI_ID A_SOTI_ID_UPDATE, ");
        bf.append   ("B.A_KEISOKU_NO A_KEISOKU_NO_UPDATE, ");
        bf.append   ("B.A_KEISOKU_CD A_KEISOKU_CD_UPDATE, ");
        bf.append   ("B.A_KEISOKUTANSISBT_CD A_KEISOKUTANSISBT_CD_UPDATE, ");
        bf.append   ("B.A_KEISOKUTANI_CD A_KEISOKUTANI_CD_UPDATE, ");
        bf.append   ("B.A_BAIRITU A_BAIRITU_UPDATE, ");
        bf.append   ("B.A_HOSEI A_HOSEI_UPDATE, ");
        bf.append   ("B.A_TEIKAKU A_TEIKAKU_UPDATE, ");
        bf.append   ("B.A_KN_UP_FLG A_KN_UP_FLG_UPDATE, ");
        bf.append   ("B.A_KN_UP_VALUE A_KN_UP_VALUE_UPDATE, ");
        bf.append   ("B.A_KN_UP_KHSBT_CD A_KN_UP_KHSBT_CD_UPDATE, ");
        bf.append   ("B.A_KN_UP_THBRI_CD A_KN_UP_THBRI_CD_UPDATE, ");
        bf.append   ("B.A_KN_UP_TMASK_FLG A_KN_UP_TMASK_FLG_UPDATE, ");
        bf.append   ("B.A_KN_UP_MASK_FLG A_KN_UP_MASK_FLG_UPDATE, ");
        bf.append   ("B.A_KN_UP_DELIV_FLG A_KN_UP_DELIV_FLG_UPDATE, ");
        bf.append   ("B.A_KN_UP_TAIO_FLG A_KN_UP_TAIO_FLG_UPDATE, ");
        bf.append   ("B.A_KN_UP_MACRO_FLG A_KN_UP_MACRO_FLG_UPDATE, ");
        bf.append   ("B.A_KN_DN_FLG A_KN_DN_FLG_UPDATE, ");
        bf.append   ("B.A_KN_DN_VALUE A_KN_DN_VALUE_UPDATE, ");
        bf.append   ("B.A_KN_DN_KHSBT_CD A_KN_DN_KHSBT_CD_UPDATE, ");
        bf.append   ("B.A_KN_DN_THBRI_CD A_KN_DN_THBRI_CD_UPDATE, ");
        bf.append   ("B.A_KN_DN_TMASK_FLG A_KN_DN_TMASK_FLG_UPDATE, ");
        bf.append   ("B.A_KN_DN_MASK_FLG A_KN_DN_MASK_FLG_UPDATE, ");
        bf.append   ("B.A_KN_DN_DELIV_FLG A_KN_DN_DELIV_FLG_UPDATE, ");
        bf.append   ("B.A_KN_DN_TAIO_FLG A_KN_DN_TAIO_FLG_UPDATE, ");
        bf.append   ("B.A_KN_DN_MACRO_FLG A_KN_DN_MACRO_FLG_UPDATE, ");
        bf.append   ("B.A_HZ_UP_FLG A_HZ_UP_FLG_UPDATE, ");
        bf.append   ("B.A_HZ_UP_VALUE A_HZ_UP_VALUE_UPDATE, ");
        bf.append   ("B.A_HZ_UP_KHSBT_CD A_HZ_UP_KHSBT_CD_UPDATE, ");
        bf.append   ("B.A_HZ_UP_THBRI_CD A_HZ_UP_THBRI_CD_UPDATE, ");
        bf.append   ("B.A_HZ_UP_TMASK_FLG A_HZ_UP_TMASK_FLG_UPDATE, ");
        bf.append   ("B.A_HZ_UP_MASK_FLG A_HZ_UP_MASK_FLG_UPDATE, ");
        bf.append   ("B.A_HZ_UP_DELIV_FLG A_HZ_UP_DELIV_FLG_UPDATE, ");
        bf.append   ("B.A_HZ_UP_TAIO_FLG A_HZ_UP_TAIO_FLG_UPDATE, ");
        bf.append   ("B.A_HZ_UP_MACRO_FLG A_HZ_UP_MACRO_FLG_UPDATE, ");
        bf.append   ("B.A_HZ_DN_FLG A_HZ_DN_FLG_UPDATE, ");
        bf.append   ("B.A_HZ_DN_VALUE A_HZ_DN_VALUE_UPDATE, ");
        bf.append   ("B.A_HZ_DN_KHSBT_CD A_HZ_DN_KHSBT_CD_UPDATE, ");
        bf.append   ("B.A_HZ_DN_THBRI_CD A_HZ_DN_THBRI_CD_UPDATE, ");
        bf.append   ("B.A_HZ_DN_TMASK_FLG A_HZ_DN_TMASK_FLG_UPDATE, ");
        bf.append   ("B.A_HZ_DN_MASK_FLG A_HZ_DN_MASK_FLG_UPDATE, ");
        bf.append   ("B.A_HZ_DN_DELIV_FLG A_HZ_DN_DELIV_FLG_UPDATE, ");
        bf.append   ("B.A_HZ_DN_TAIO_FLG A_HZ_DN_TAIO_FLG_UPDATE, ");
        bf.append   ("B.A_HZ_DN_MACRO_FLG A_HZ_DN_MACRO_FLG_UPDATE, ");
        bf.append   ("B.A_OID A_OID_UPDATE, ");
        bf.append   ("B.A_DATA_TIMESTANP A_DATA_TIMESTANP_UPDATE, ");
        bf.append   ("B.A_REC_TIMESTAMP A_REC_TIMESTAMP_UPDATE, ");
        bf.append   ("B.A_REC_UPDATE_ID A_REC_UPDATE_ID_UPDATE, ");
        bf.append   ("B.A_DATA_SA_ID A_DATA_SA_ID_UPDATE, ");
        bf.append   ("B.A_KANSI_IRAI_ID A_KANSI_IRAI_ID_UPDATE, ");
        bf.append   ("B.A_DATA_SA_FLG A_DATA_SA_FLG_UPDATE ");
        bf.append("FROM ");
        bf.append   (concatWkSchemaNm("ES_KEISOKU") + " A, ");
        bf.append   ("(SELECT ");
        bf.append       ("A_KEISOKU_ID, ");
        bf.append       ("A_XFER_ID, ");
        bf.append       ("A_SOTI_ID, ");
        bf.append       ("A_KEISOKU_NO, ");
        bf.append       ("A_KEISOKU_CD, ");
        bf.append       ("A_KEISOKUTANSISBT_CD, ");
        bf.append       ("A_KEISOKUTANI_CD, ");
        bf.append       ("A_BAIRITU, ");
        bf.append       ("A_HOSEI, ");
        bf.append       ("A_TEIKAKU, ");
        bf.append       ("A_KN_UP_FLG, ");
        bf.append       ("A_KN_UP_VALUE, ");
        bf.append       ("A_KN_UP_KHSBT_CD, ");
        bf.append       ("A_KN_UP_THBRI_CD, ");
        bf.append       ("A_KN_UP_TMASK_FLG, ");
        bf.append       ("A_KN_UP_MASK_FLG, ");
        bf.append       ("A_KN_UP_DELIV_FLG, ");
        bf.append       ("A_KN_UP_TAIO_FLG, ");
        bf.append       ("A_KN_UP_MACRO_FLG, ");
        bf.append       ("A_KN_DN_FLG, ");
        bf.append       ("A_KN_DN_VALUE, ");
        bf.append       ("A_KN_DN_KHSBT_CD, ");
        bf.append       ("A_KN_DN_THBRI_CD, ");
        bf.append       ("A_KN_DN_TMASK_FLG, ");
        bf.append       ("A_KN_DN_MASK_FLG, ");
        bf.append       ("A_KN_DN_DELIV_FLG, ");
        bf.append       ("A_KN_DN_TAIO_FLG, ");
        bf.append       ("A_KN_DN_MACRO_FLG, ");
        bf.append       ("A_HZ_UP_FLG, ");
        bf.append       ("A_HZ_UP_VALUE, ");
        bf.append       ("A_HZ_UP_KHSBT_CD, ");
        bf.append       ("A_HZ_UP_THBRI_CD, ");
        bf.append       ("A_HZ_UP_TMASK_FLG, ");
        bf.append       ("A_HZ_UP_MASK_FLG, ");
        bf.append       ("A_HZ_UP_DELIV_FLG, ");
        bf.append       ("A_HZ_UP_TAIO_FLG, ");
        bf.append       ("A_HZ_UP_MACRO_FLG, ");
        bf.append       ("A_HZ_DN_FLG, ");
        bf.append       ("A_HZ_DN_VALUE, ");
        bf.append       ("A_HZ_DN_KHSBT_CD, ");
        bf.append       ("A_HZ_DN_THBRI_CD, ");
        bf.append       ("A_HZ_DN_TMASK_FLG, ");
        bf.append       ("A_HZ_DN_MASK_FLG, ");
        bf.append       ("A_HZ_DN_DELIV_FLG, ");
        bf.append       ("A_HZ_DN_TAIO_FLG, ");
        bf.append       ("A_HZ_DN_MACRO_FLG, ");
        bf.append       ("A_OID, ");
        bf.append       ("A_DATA_TIMESTANP, ");
        bf.append       ("A_REC_TIMESTAMP, ");
        bf.append       ("A_REC_UPDATE_ID, ");
        bf.append       ("A_DATA_SAKUSEI_ID, ");
        bf.append       ("A_DATA_SA_ID, ");
        bf.append       ("A_KANSI_IRAI_ID, ");
        bf.append       ("A_DATA_SA_FLG ");
        bf.append   ("FROM ");
        bf.append       (concatWkSchemaNm("ES_KEISOKU "));
        bf.append   ("WHERE ");
        bf.append       ("A_DATA_SAKUSEI_ID = ? ");
        // CWK2-0139 SI4 削除開始
//        bf.append       ("AND ");
//        bf.append       ("A_XFER_ID = ? ");
        // CWK2-0139 SI4 削除終了
        bf.append       ("AND ");
        bf.append       ("A_DATA_SA_FLG = '" + DataSaFlgConstants.AFTER_UPDATE + "') B ");
        bf.append("WHERE ");
        bf.append   ("A.A_DATA_SAKUSEI_ID = ? ");
        // CWK2-0139 SI4 削除開始
//        bf.append   ("AND ");
//        bf.append   ("A.A_XFER_ID = ? ");
        // CWK2-0139 SI4 削除終了
        bf.append   ("AND ");
        bf.append   ("A.A_DATA_SA_FLG = '" + DataSaFlgConstants.DELETE + "' ");
        bf.append   ("AND ");
        bf.append   ("A.A_DATA_SAKUSEI_ID = B.A_DATA_SAKUSEI_ID(+) ");
        // CWK2-0139 SI4 削除開始
//        bf.append   ("AND ");
//        bf.append   ("A.A_XFER_ID = B.A_XFER_ID(+) ");
        // CWK2-0139 SI4 削除終了
        bf.append   ("AND ");
        bf.append   ("A.A_KEISOKU_ID = B.A_KEISOKU_ID(+) ");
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
            // CWK2-0139 SI4 削除開始
//            pstmt.setString(2, dataSakuseiBO.getDataSatblId());
//            pstmt.setLong(3, dataSakuseiBO.getDataSakuseiId());
//            pstmt.setString(4, dataSakuseiBO.getDataSatblId());
            pstmt.setLong(2, dataSakuseiBO.getDataSakuseiId());
            // CWK2-0139 SI4 削除終了
            rs = pstmt.executeQuery();
            if (rs != null) {
                ResultSetWrap rsw = new ResultSetWrap(rs);
                while (rs.next()) {
                    MonitorDataSelectOldNewEsKeisokuBO row = new MonitorDataSelectOldNewEsKeisokuBO();
                    EsKeisokuBO rowOld = new EsKeisokuBO(dataSakuseiBO);    // 旧データ
                    EsKeisokuBO rowNew = new EsKeisokuBO(dataSakuseiBO);    // 新データ
                    // 削除データを取得します。
                    rowOld.setKeisokuId(rsw.getString("A_KEISOKU_ID_DELETE"));
                    rowOld.setXferId(rsw.getString("A_XFER_ID_DELETE"));
                    rowOld.setSotiId(rsw.getString("A_SOTI_ID_DELETE"));
                    rowOld.setKeisokuNo(rsw.getIntNull("A_KEISOKU_NO_DELETE"));
                    rowOld.setKeisokuCd(rsw.getInt("A_KEISOKU_CD_DELETE"));
                    rowOld.setKeisokutansisbtCd(rsw.getInt("A_KEISOKUTANSISBT_CD_DELETE"));
                    rowOld.setKeisokutaniCd(rsw.getInt("A_KEISOKUTANI_CD_DELETE"));
                    rowOld.setBairitu(rsw.getBigDecimal("A_BAIRITU_DELETE"));
                    rowOld.setHosei(rsw.getBigDecimal("A_HOSEI_DELETE"));
                    rowOld.setTeikaku(rsw.getBigDecimal("A_TEIKAKU_DELETE"));
                    rowOld.setKnUpFlg(rsw.getInt("A_KN_UP_FLG_DELETE"));
                    rowOld.setKnUpValue(rsw.getBigDecimal("A_KN_UP_VALUE_DELETE"));
                    rowOld.setKnUpKhsbtCd(rsw.getIntNull("A_KN_UP_KHSBT_CD_DELETE"));
                    rowOld.setKnUpThbriCd(rsw.getIntNull("A_KN_UP_THBRI_CD_DELETE"));
                    rowOld.setKnUpTmaskFlg(rsw.getIntNull("A_KN_UP_TMASK_FLG_DELETE"));
                    rowOld.setKnUpMaskFlg(rsw.getIntNull("A_KN_UP_MASK_FLG_DELETE"));
                    rowOld.setKnUpDelivFlg(rsw.getIntNull("A_KN_UP_DELIV_FLG_DELETE"));
                    rowOld.setKnUpTaioFlg(rsw.getIntNull("A_KN_UP_TAIO_FLG_DELETE"));
                    rowOld.setKnUpMacroFlg(rsw.getInt("A_KN_UP_MACRO_FLG_DELETE"));
                    rowOld.setKnDnFlg(rsw.getInt("A_KN_DN_FLG_DELETE"));
                    rowOld.setKnDnValue(rsw.getBigDecimal("A_KN_DN_VALUE_DELETE"));
                    rowOld.setKnDnKhsbtCd(rsw.getIntNull("A_KN_DN_KHSBT_CD_DELETE"));
                    rowOld.setKnDnThbriCd(rsw.getIntNull("A_KN_DN_THBRI_CD_DELETE"));
                    rowOld.setKnDnTmaskFlg(rsw.getIntNull("A_KN_DN_TMASK_FLG_DELETE"));
                    rowOld.setKnDnMaskFlg(rsw.getIntNull("A_KN_DN_MASK_FLG_DELETE"));
                    rowOld.setKnDnDelivFlg(rsw.getIntNull("A_KN_DN_DELIV_FLG_DELETE"));
                    rowOld.setKnDnTaioFlg(rsw.getIntNull("A_KN_DN_TAIO_FLG_DELETE"));
                    rowOld.setKnDnMacroFlg(rsw.getInt("A_KN_DN_MACRO_FLG_DELETE"));
                    rowOld.setHzUpFlg(rsw.getInt("A_HZ_UP_FLG_DELETE"));
                    rowOld.setHzUpValue(rsw.getBigDecimal("A_HZ_UP_VALUE_DELETE"));
                    rowOld.setHzUpKhsbtCd(rsw.getIntNull("A_HZ_UP_KHSBT_CD_DELETE"));
                    rowOld.setHzUpThbriCd(rsw.getIntNull("A_HZ_UP_THBRI_CD_DELETE"));
                    rowOld.setHzUpTmaskFlg(rsw.getIntNull("A_HZ_UP_TMASK_FLG_DELETE"));
                    rowOld.setHzUpMaskFlg(rsw.getIntNull("A_HZ_UP_MASK_FLG_DELETE"));
                    rowOld.setHzUpDelivFlg(rsw.getIntNull("A_HZ_UP_DELIV_FLG_DELETE"));
                    rowOld.setHzUpTaioFlg(rsw.getIntNull("A_HZ_UP_TAIO_FLG_DELETE"));
                    rowOld.setHzUpMacroFlg(rsw.getInt("A_HZ_UP_MACRO_FLG_DELETE"));
                    rowOld.setHzDnFlg(rsw.getInt("A_HZ_DN_FLG_DELETE"));
                    rowOld.setHzDnValue(rsw.getBigDecimal("A_HZ_DN_VALUE_DELETE"));
                    rowOld.setHzDnKhsbtCd(rsw.getIntNull("A_HZ_DN_KHSBT_CD_DELETE"));
                    rowOld.setHzDnThbriCd(rsw.getIntNull("A_HZ_DN_THBRI_CD_DELETE"));
                    rowOld.setHzDnTmaskFlg(rsw.getIntNull("A_HZ_DN_TMASK_FLG_DELETE"));
                    rowOld.setHzDnMaskFlg(rsw.getIntNull("A_HZ_DN_MASK_FLG_DELETE"));
                    rowOld.setHzDnDelivFlg(rsw.getIntNull("A_HZ_DN_DELIV_FLG_DELETE"));
                    rowOld.setHzDnTaioFlg(rsw.getIntNull("A_HZ_DN_TAIO_FLG_DELETE"));
                    rowOld.setHzDnMacroFlg(rsw.getInt("A_HZ_DN_MACRO_FLG_DELETE"));
                    rowOld.setOid(rsw.getString("A_OID_DELETE"));
                    rowOld.setDataTimestanp(rsw.getTimestamp("A_DATA_TIMESTANP_DELETE"));
                    rowOld.setRecTimestamp(rsw.getTimestamp("A_REC_TIMESTAMP_DELETE"));
                    rowOld.setRecUpdateId(rsw.getString("A_REC_UPDATE_ID_DELETE"));
                    rowOld.setDataSaId(rsw.getLong("A_DATA_SA_ID_DELETE"));
                    rowOld.setKansiIraiId(rsw.getLong("A_KANSI_IRAI_ID_DELETE"));
                    rowOld.setDataSaFlg(rsw.getInt("A_DATA_SA_FLG_DELETE"));
                    // 更新後データを取得します。(外部結合により取得)
                    rowNew.setKeisokuId(rsw.getString("A_KEISOKU_ID_UPDATE"));
                    rowNew.setXferId(rsw.getString("A_XFER_ID_UPDATE"));
                    rowNew.setSotiId(rsw.getString("A_SOTI_ID_UPDATE"));
                    rowNew.setKeisokuNo(rsw.getIntNull("A_KEISOKU_NO_UPDATE"));
                    rowNew.setKeisokuCd(rsw.getIntNull("A_KEISOKU_CD_UPDATE"));
                    rowNew.setKeisokutansisbtCd(rsw.getIntNull("A_KEISOKUTANSISBT_CD_UPDATE"));
                    rowNew.setKeisokutaniCd(rsw.getIntNull("A_KEISOKUTANI_CD_UPDATE"));
                    rowNew.setBairitu(rsw.getBigDecimal("A_BAIRITU_UPDATE"));
                    rowNew.setHosei(rsw.getBigDecimal("A_HOSEI_UPDATE"));
                    rowNew.setTeikaku(rsw.getBigDecimal("A_TEIKAKU_UPDATE"));
                    rowNew.setKnUpFlg(rsw.getIntNull("A_KN_UP_FLG_UPDATE"));
                    rowNew.setKnUpValue(rsw.getBigDecimal("A_KN_UP_VALUE_UPDATE"));
                    rowNew.setKnUpKhsbtCd(rsw.getIntNull("A_KN_UP_KHSBT_CD_UPDATE"));
                    rowNew.setKnUpThbriCd(rsw.getIntNull("A_KN_UP_THBRI_CD_UPDATE"));
                    rowNew.setKnUpTmaskFlg(rsw.getIntNull("A_KN_UP_TMASK_FLG_UPDATE"));
                    rowNew.setKnUpMaskFlg(rsw.getIntNull("A_KN_UP_MASK_FLG_UPDATE"));
                    rowNew.setKnUpDelivFlg(rsw.getIntNull("A_KN_UP_DELIV_FLG_UPDATE"));
                    rowNew.setKnUpTaioFlg(rsw.getIntNull("A_KN_UP_TAIO_FLG_UPDATE"));
                    rowNew.setKnUpMacroFlg(rsw.getIntNull("A_KN_UP_MACRO_FLG_UPDATE"));
                    rowNew.setKnDnFlg(rsw.getIntNull("A_KN_DN_FLG_UPDATE"));
                    rowNew.setKnDnValue(rsw.getBigDecimal("A_KN_DN_VALUE_UPDATE"));
                    rowNew.setKnDnKhsbtCd(rsw.getIntNull("A_KN_DN_KHSBT_CD_UPDATE"));
                    rowNew.setKnDnThbriCd(rsw.getIntNull("A_KN_DN_THBRI_CD_UPDATE"));
                    rowNew.setKnDnTmaskFlg(rsw.getIntNull("A_KN_DN_TMASK_FLG_UPDATE"));
                    rowNew.setKnDnMaskFlg(rsw.getIntNull("A_KN_DN_MASK_FLG_UPDATE"));
                    rowNew.setKnDnDelivFlg(rsw.getIntNull("A_KN_DN_DELIV_FLG_UPDATE"));
                    rowNew.setKnDnTaioFlg(rsw.getIntNull("A_KN_DN_TAIO_FLG_UPDATE"));
                    rowNew.setKnDnMacroFlg(rsw.getIntNull("A_KN_DN_MACRO_FLG_UPDATE"));
                    rowNew.setHzUpFlg(rsw.getIntNull("A_HZ_UP_FLG_UPDATE"));
                    rowNew.setHzUpValue(rsw.getBigDecimal("A_HZ_UP_VALUE_UPDATE"));
                    rowNew.setHzUpKhsbtCd(rsw.getIntNull("A_HZ_UP_KHSBT_CD_UPDATE"));
                    rowNew.setHzUpThbriCd(rsw.getIntNull("A_HZ_UP_THBRI_CD_UPDATE"));
                    rowNew.setHzUpTmaskFlg(rsw.getIntNull("A_HZ_UP_TMASK_FLG_UPDATE"));
                    rowNew.setHzUpMaskFlg(rsw.getIntNull("A_HZ_UP_MASK_FLG_UPDATE"));
                    rowNew.setHzUpDelivFlg(rsw.getIntNull("A_HZ_UP_DELIV_FLG_UPDATE"));
                    rowNew.setHzUpTaioFlg(rsw.getIntNull("A_HZ_UP_TAIO_FLG_UPDATE"));
                    rowNew.setHzUpMacroFlg(rsw.getIntNull("A_HZ_UP_MACRO_FLG_UPDATE"));
                    rowNew.setHzDnFlg(rsw.getIntNull("A_HZ_DN_FLG_UPDATE"));
                    rowNew.setHzDnValue(rsw.getBigDecimal("A_HZ_DN_VALUE_UPDATE"));
                    rowNew.setHzDnKhsbtCd(rsw.getIntNull("A_HZ_DN_KHSBT_CD_UPDATE"));
                    rowNew.setHzDnThbriCd(rsw.getIntNull("A_HZ_DN_THBRI_CD_UPDATE"));
                    rowNew.setHzDnTmaskFlg(rsw.getIntNull("A_HZ_DN_TMASK_FLG_UPDATE"));
                    rowNew.setHzDnMaskFlg(rsw.getIntNull("A_HZ_DN_MASK_FLG_UPDATE"));
                    rowNew.setHzDnDelivFlg(rsw.getIntNull("A_HZ_DN_DELIV_FLG_UPDATE"));
                    rowNew.setHzDnTaioFlg(rsw.getIntNull("A_HZ_DN_TAIO_FLG_UPDATE"));
                    rowNew.setHzDnMacroFlg(rsw.getIntNull("A_HZ_DN_MACRO_FLG_UPDATE"));
                    rowNew.setOid(rsw.getString("A_OID_UPDATE"));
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
 * $Log: EsKeisokuSelectUpdDeleteReDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
