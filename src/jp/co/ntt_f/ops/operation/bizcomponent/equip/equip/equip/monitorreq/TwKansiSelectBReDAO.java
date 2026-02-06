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
 * <p>[概 要] 監視設備テーブルの検索クラスBです。</p>
 * <p>[詳 細] TW_KANSI、TW_KSK_SETTEIテーブル検索クラスです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/12/21 CWK2-0029S後 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 坂田 一弘
 * @author 2006/12/21 広瀬 直之 CWK2-0029S後
 */
public final class TwKansiSelectBReDAO extends AbstractSchemaDAO implements ISelectDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TwKansiSelectBReDAO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "監視設備テーブル検索機能B";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(TwKansiSelectBReDAO.class);

    /**
     * ヒント句です。
     */
    private static final String HINT =
        DBUtil.createSelHint("", "TwKansiSelectBReDAO");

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
    public TwKansiSelectBReDAO(BusinessComponentContext context, String userId) {
        super(context, FUNCTION_NAME, userId);

        StringBuffer bf = new StringBuffer();
        // CWK2-0029S後 修正開始
        //bf.append("SELECT ");
        //bf.append(HINT + " ");
        //bf.append   ("DISTINCT RAWTOHEX(A.C_REC_ID) C_REC_ID, ");  // レコードＩＤ
        //bf.append   ("RAWTOHEX(A.C_BILL_ID) C_BILL_ID, ");         // ビルＩＤ
        //bf.append   ("DECODE(B.C_SYUKEI_KBN_CD, 4, 'B48', 'B00') A_ENGBATSBT_CD ");    // 集計区分コード（エンジン・蓄電池ＣＤ）
        //bf.append("FROM ");
        //bf.append   (concatWkSchemaNm("TW_KANSI_KS A, "));
        //bf.append   (concatWkSchemaNm("TW_KSK_SETTEI_KS B "));
        //bf.append("WHERE ");
        //bf.append   ("A.C_RE_ID = HEXTORAW(?) ");        // ＲＥＩＤ
        //bf.append   ("AND ");
        //bf.append   ("B.C_SOTI_ID = A.C_REC_ID ");   // 監視設備ＩＤ
        //bf.append   ("AND ");
        //bf.append   ("A.C_DATA_SAKUSEI_ID = ? ");    // データ作成要求管理ID
        //bf.append   ("AND ");
        //bf.append   ("B.C_DATA_SAKUSEI_ID = ? ");    // データ作成要求管理ID
        bf.append("SELECT ");
        bf.append(HINT + " ");
        bf.append   ("DISTINCT RAWTOHEX(A.C_REC_ID) C_REC_ID, ");
        bf.append   ("RAWTOHEX(A.C_BILL_ID) C_BILL_ID, ");
        bf.append   ("DECODE(B.C_SYUKEI_KBN_CD, 4, 'B48', 'B00') A_ENGBATSBT_CD ");
        bf.append("FROM ");
        bf.append   (concatWkSchemaNm("TW_KANSI_KS A, "));
        bf.append   (concatWkSchemaNm("TW_KSK_SETTEI_KS B, "));
        bf.append   (concatWkSchemaNm("TW_HOJI_KANRI_KS C "));
        bf.append("WHERE ");
        bf.append   ("A.C_RE_ID = HEXTORAW(?) ");
        bf.append   ("AND ");
        bf.append   ("B.C_SOTI_ID = A.C_REC_ID ");
        bf.append   ("AND ");
        bf.append   ("C.C_KSKREC_ID = B.C_REC_ID ");
        bf.append   ("AND ");
        bf.append   ("A.C_DATA_SAKUSEI_ID = ? ");
        bf.append   ("AND ");
        bf.append   ("B.C_DATA_SAKUSEI_ID = ? ");
        bf.append   ("AND ");
        bf.append   ("C.C_DATA_SAKUSEI_ID = ? ");
        // CWK2-0029S後 修正終了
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
            MHH.debug("Start   " + this.getClass().getName());
        }

        PreparedStatement pstmt = null;
        ResultSet rs = null;
        ArrayList lst = new ArrayList();
        DataSakuseiBO reqBo = (DataSakuseiBO)bo;

        try {

            pstmt = conn.prepareStatement(selectSql);

            pstmt.setString(1, reqBo.getDataSatblId());                 // データ作成対象ＩＤ
            pstmt.setLong(2, reqBo.getDataSakuseiId());                 // データ作成要求管理ID
            pstmt.setLong(3, reqBo.getDataSakuseiId());                 // データ作成要求管理ID
            // CWK2-0029S後 追加開始
            pstmt.setLong(4, reqBo.getDataSakuseiId());                 // データ作成要求管理ID
            // CWK2-0029S後 追加終了

            rs = pstmt.executeQuery();

            while (rs.next()) {
                EsUntenTmBO row = new EsUntenTmBO(reqBo);
                row.setCRecId(rs.getString("C_REC_ID"));                // レコードＩＤ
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
 * $Log: TwKansiSelectBReDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
