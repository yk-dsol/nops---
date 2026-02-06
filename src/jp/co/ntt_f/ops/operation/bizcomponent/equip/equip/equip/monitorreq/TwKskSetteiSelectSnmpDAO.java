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
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 計測対象収容管理テーブルの検索クラスです。</p>
 * <p>[詳 細] TW_KANSI、TW_KSK_SETTEIテーブル検索クラスです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/12/21 CWK2-0029S後 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 坂田 一弘
 * @author 2006/12/21 広瀬 直之 CWK2-0029S後
 */
public final class TwKskSetteiSelectSnmpDAO extends AbstractSchemaDAO implements ISelectDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TwKskSetteiSelectSnmpDAO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "計測対象収容管理テーブル検索機能A";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(TwKskSetteiSelectSnmpDAO.class);

    /**
     * ヒント句です。
     */
    private static final String HINT =
        DBUtil.createSelHint("", "TwKskSetteiSelectSnmpDAO");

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
    public TwKskSetteiSelectSnmpDAO(BusinessComponentContext context, String userId) {
        super(context, FUNCTION_NAME, userId);

        StringBuffer bf = new StringBuffer();
        // CWK2-0029S後 修正開始
        //bf.append("SELECT ");
        //bf.append(HINT + " ");
        //bf.append   ("A.C_SOTI_ID, ");
        //bf.append   ("A.C_BILL_ID, ");
        //bf.append   ("A.A_ENGBATSBT_CD ");
        //bf.append("FROM ( ");
        //bf.append   ("SELECT ");
        //bf.append       ("RAWTOHEX(C_SOTI_ID) C_SOTI_ID, ");         // レコードＩＤ
        //bf.append       ("RAWTOHEX(C_BILL_ID) C_BILL_ID, ");         // ビルＩＤ
        //bf.append       ("DECODE(C_SYUKEI_KBN_CD, 4, 'B48', 'B00') A_ENGBATSBT_CD ");     // 集計区分コード（エンジン・蓄電池ＣＤ）
        //bf.append   ("FROM ");
        //bf.append       (concatWkSchemaNm("TW_KSK_SETTEI_KS "));
        //bf.append   ("WHERE ");
        //bf.append       ("C_DATA_SAKUSEI_ID = ? AND ");             // データ作成要求管理ID
        //bf.append       ("C_SOTI_ID = HEXTORAW(?) ");         // 監視設備ＩＤ
        //bf.append(") A ");
        //bf.append("GROUP BY ");
        //bf.append   ("A.C_SOTI_ID, ");
        //bf.append   ("A.C_BILL_ID, ");
        //bf.append   ("A.A_ENGBATSBT_CD ");
        bf.append("SELECT ");
        bf.append(HINT + " ");
        bf.append   ("A.C_SOTI_ID, ");
        bf.append   ("A.C_BILL_ID, ");
        bf.append   ("A.A_ENGBATSBT_CD ");
        bf.append("FROM ( ");
        bf.append   ("SELECT ");
        bf.append       ("RAWTOHEX(KSK.C_SOTI_ID) C_SOTI_ID, ");
        bf.append       ("RAWTOHEX(KSK.C_BILL_ID) C_BILL_ID, ");
        bf.append       ("DECODE(KSK.C_SYUKEI_KBN_CD, 4, 'B48', 'B00') A_ENGBATSBT_CD ");
        bf.append   ("FROM ");
        bf.append       (concatWkSchemaNm("TW_KSK_SETTEI_KS KSK, "));
        bf.append       (concatWkSchemaNm("TW_HOJI_KANRI_KS HOJ "));
        bf.append   ("WHERE ");
        bf.append       ("KSK.C_DATA_SAKUSEI_ID = ? ");
        bf.append       ("AND ");
        bf.append       ("HOJ.C_DATA_SAKUSEI_ID = ? ");
        bf.append       ("AND ");
        bf.append       ("KSK.C_SOTI_ID = HEXTORAW(?) ");
        bf.append       ("AND ");
        bf.append       ("HOJ.C_KSKREC_ID = KSK.C_REC_ID ");
        bf.append(") A ");
        bf.append("GROUP BY ");
        bf.append   ("A.C_SOTI_ID, ");
        bf.append   ("A.C_BILL_ID, ");
        bf.append   ("A.A_ENGBATSBT_CD ");
        // CWK2-0029S後 修正終了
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

        if (MHH.isDebug()) {
            MHH.debug("Start   " + this.getClass().getName());
        }

        PreparedStatement pstmt = null;
        ResultSet rs = null;
        ArrayList lst = new ArrayList();
        DataSakuseiBO reqBo = (DataSakuseiBO)bo;
        int index = 0;
        try {

            pstmt = conn.prepareStatement(selectSQL);
            pstmt.setLong(++index, reqBo.getDataSakuseiId());   // データ作成要求管理ＩＤ
            // CWK2-0029S後 追加開始
            pstmt.setLong(++index, reqBo.getDataSakuseiId());   // データ作成要求管理ＩＤ
            // CWK2-0029S後 追加終了
            pstmt.setString(++index, reqBo.getDataSatblId());                 // データ作成対象ＩＤ

            rs = pstmt.executeQuery();

            while (rs.next()) {
                DataSakuseiBO dataSakuseiBo = new DataSakuseiBO(reqBo.getUserId(), reqBo.getDataSakuseiId());
                EsUntenTmBO row = new EsUntenTmBO(dataSakuseiBo);
                row.setCRecId(rs.getString("C_SOTI_ID"));               // 監視装置ＩＤ
                row.setCBillId(rs.getString("C_BILL_ID"));              // ビルＩＤ
                row.setAEngbatsbtCd(rs.getString("A_ENGBATSBT_CD"));    // エンジン・蓄電池ＣＤ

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
 * $Log: TwKskSetteiSelectSnmpDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
