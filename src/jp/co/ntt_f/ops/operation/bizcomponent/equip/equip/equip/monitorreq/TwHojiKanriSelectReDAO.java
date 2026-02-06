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
import jp.co.ntt_f.ops.common.bizcomponent.data.DataSakuseiBO;
import jp.co.ntt_f.ops.common.constants.EngBatSbtCdConstants;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 蓄電池耐用保持時間情報のＲＥ検索クラスです。</p>
 * <p>[詳 細] TW_HOJI_KANRIテーブル検索クラスです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 坂田 一弘
 * @author 2006/05/03 広瀬 直之 CWK2-0196SI4 故障対応
 * @author 2006/06/05 広瀬 直之 CWK2-0117FC
 */
public final class TwHojiKanriSelectReDAO extends AbstractSchemaDAO implements ISelectDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TwHojiKanriSelectReDAO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "蓄電池耐用保持時間情報検索機能B";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH =
            MessageHandlerUtil.getMessageHandlingHelper(TwHojiKanriSelectReDAO.class);

    /**
     * ヒント句です。
     */
    private static final String HINT =
        DBUtil.createSelHint("", "TwHojiKanriSelectReDAO");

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
    public TwHojiKanriSelectReDAO(BusinessComponentContext context, String userId) {
        super(context, FUNCTION_NAME, userId);

        // CWK2-0117FC 修正開始
        //StringBuffer bf = new StringBuffer();
        //bf.append("SELECT ");
        //bf.append(HINT + " ");
        //bf.append   ("RAWTOHEX(C_SOTI_ID) C_SOTI_ID, ");                // 監視設備ＩＤ
        //// CWK2-0196 SI4 修正開始
        ////bf.append   ("MIN(DECODE(C_HAN_HOJI_TM, 0, C_NORMAL_HOJI_TM, ");
        //bf.append   ("MIN(DECODE(C_HAN_HOJI_TM, NULL, C_NORMAL_HOJI_TM, ");
        //// CWK2-0196 SI4 修正終了
        //bf.append   ("C_HAN_HOJI_TM)) A_UNTEN_IM_TM ");                  // 耐用保持時間/最繁電流継続耐用保持時間
        //bf.append("FROM ");
        //bf.append   (concatWkSchemaNm("TW_HOJI_KANRI_KS "));
        //bf.append("WHERE ");
        //bf.append   ("C_SOTI_ID = HEXTORAW(?) ");
        //bf.append   ("AND ");
        //bf.append   ("C_DATA_SAKUSEI_ID = ? ");    // データ作成要求管理ID
        //bf.append("GROUP BY ");
        //bf.append   ("C_SOTI_ID ");
        //selectSql = bf.toString();

        final String engbatsbtCdSql = "DECODE(KK.C_SYUKEI_KBN_CD, 4, '"
            + EngBatSbtCdConstants.BAT_48V + "', '"
            + EngBatSbtCdConstants.BAT_OTHER + "')";

        StringBuffer bf = new StringBuffer();
        bf.append("SELECT ");
        bf.append(HINT + " ");
        bf.append   ("RAWTOHEX(KA.C_REC_ID) C_SOTI_ID, ");
        bf.append   ("MIN(DECODE(HJ.C_HAN_HOJI_TM, NULL, HJ.C_NORMAL_HOJI_TM, ");
        bf.append   ("HJ.C_HAN_HOJI_TM)) A_UNTEN_IM_TM, ");
        bf.append   (engbatsbtCdSql + " A_ENGBATSBT_CD ");
        bf.append("FROM ");
        bf.append   (concatWkSchemaNm("TW_KANSI_KS KA, "));
        bf.append   (concatWkSchemaNm("TW_HOJI_KANRI_KS HJ, "));
        bf.append   (concatWkSchemaNm("TW_KSK_SETTEI_KS KK "));
        bf.append("WHERE ");
        bf.append   ("KA.C_RE_ID = HEXTORAW(?) ");
        bf.append   ("AND ");
        bf.append   ("KA.C_DATA_SAKUSEI_ID = ? ");
        bf.append   ("AND ");
        bf.append   ("HJ.C_SOTI_ID = KA.C_REC_ID ");
        bf.append   ("AND ");
        bf.append   ("HJ.C_DATA_SAKUSEI_ID = ? ");
        bf.append   ("AND ");
        bf.append   ("KK.C_REC_ID = HJ.C_KSKREC_ID ");
        bf.append   ("AND ");
        bf.append   ("KK.C_DATA_SAKUSEI_ID = ? ");
        bf.append("GROUP BY ");
        bf.append   ("KA.C_REC_ID, ");
        bf.append   (engbatsbtCdSql);
        selectSql = bf.toString();
        // CWK2-0117FC 修正終了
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
            MHH.debug("Start   " + this.getClass().getName());
        }

        PreparedStatement pstmt = null;
        ResultSet rs = null;
        ArrayList lst = new ArrayList();
        EsUntenTmBO esUntenTmBo = (EsUntenTmBO)bo;

        try {

            pstmt = conn.prepareStatement(selectSql);

            // CWK2-0117FC 修正開始
            //pstmt.setString(1, esUntenTmBo.getCRecId());            // 監視設備ＩＤ
            //pstmt.setLong(2, esUntenTmBo.getDataSakuseiId());       // データ作成要求管理ID
            //
            //rs = pstmt.executeQuery();
            //ResultSetWrap wrap = new ResultSetWrap(rs);
            //
            //while (rs.next()) {
            //    DataSakuseiBO dataSakuseiBo
            //            = new DataSakuseiBO(esUntenTmBo.getUserId(), esUntenTmBo.getDataSakuseiId());
            //    EsUntenTmBO row = new EsUntenTmBO(dataSakuseiBo);
            //    row.setCKansiId(rs.getString("C_SOTI_ID"));         // 監視設備ＩＤ
            //    row.setCRunTm(wrap.getIntNull("A_UNTEN_IM_TM"));          // 運転可能時間
            //
            //    lst.add(row);
            //}
            int index = 0;
            String userId = esUntenTmBo.getUserId();
            long dataSakuseiId = esUntenTmBo.getDataSakuseiId();
            pstmt.setString(++index, esUntenTmBo.getDataSatblId()); // データ作成対象ID
            pstmt.setLong(++index, dataSakuseiId);                  // データ作成要求管理ID
            pstmt.setLong(++index, dataSakuseiId);                  // データ作成要求管理ID
            pstmt.setLong(++index, dataSakuseiId);                  // データ作成要求管理ID

            rs = pstmt.executeQuery();
            ResultSetWrap wrap = new ResultSetWrap(rs);
            while (rs.next()) {
                DataSakuseiBO dataSakuseiBo = new DataSakuseiBO(userId, dataSakuseiId);
                EsUntenTmBO row = new EsUntenTmBO(dataSakuseiBo);
                row.setCKansiId(rs.getString("C_SOTI_ID"));             // 監視設備ID
                row.setCRunTm(wrap.getIntNull("A_UNTEN_IM_TM"));        // 運転可能時間
                row.setAEngbatsbtCd(wrap.getString("A_ENGBATSBT_CD"));  // エンジン・蓄電池CD

                lst.add(row);
            }
            // CWK2-0117FC 修正終了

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
 * $Log: TwHojiKanriSelectReDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
