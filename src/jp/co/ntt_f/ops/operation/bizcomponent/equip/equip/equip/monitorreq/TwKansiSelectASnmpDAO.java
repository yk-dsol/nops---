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
//CWK2-0038PT3 追加行
import jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.common.CTikisbtCdConstants;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] エンジン運転時間情報の検索クラスAです。</p>
 * <p>[詳 細] TW_KANSI、TW_TIKIINFOテーブル検索クラスです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/07/27 CWK2-0038PT3 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 坂田 一弘
 * @author 2006/07/27 広瀬 直之 CWK2-0038PT3
 */
public final class TwKansiSelectASnmpDAO extends AbstractSchemaDAO implements ISelectDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TwKansiSelectASnmpDAO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "エンジン運転時間情報検索機能A";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(TwKansiSelectASnmpDAO.class);

    /**
     * ヒント句です。
     */
    private static final String HINT =
        DBUtil.createSelHint("", "TwKansiSelectASnmpDAO");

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
    public TwKansiSelectASnmpDAO(BusinessComponentContext context, String userId) {
        super(context, FUNCTION_NAME, userId);

        StringBuffer bf = new StringBuffer();
        bf.append("SELECT ");
        bf.append(HINT + " ");
        bf.append   ("DISTINCT RAWTOHEX(A.C_REC_ID) C_REC_ID, ");   // レコードＩＤ
        bf.append   ("RAWTOHEX(A.C_BILL_ID) C_BILL_ID ");           // ビルＩＤ
        bf.append("FROM ");
        bf.append   (concatWkSchemaNm("TW_KANSI_KS A, "));
        bf.append   (concatWkSchemaNm("TW_TIKIINFO_KS B "));
        bf.append("WHERE ");
        bf.append   ("A.C_DATA_SAKUSEI_ID = ? AND ");               // データ作成要求管理ID
        bf.append   ("B.C_DATA_SAKUSEI_ID = ? AND ");               // データ作成要求管理ID
        bf.append   ("A.C_REC_ID = HEXTORAW(?) ");                  // レコードＩＤ
        bf.append   ("AND ");
        bf.append   ("B.C_KANSI_ID = A.C_REC_ID ");                 // 監視設備ＩＤ
        bf.append   ("AND ");
        // CWK2-0038PT3 修正開始
        //bf.append   ("B.C_TIKISBT_CD IN (4, 5) ");         // 地気端子種別ＣＤ
        bf.append   ("B.C_TIKISBT_CD = " + CTikisbtCdConstants.ENGINE_OPERATION + " "); // 地気端子種別ＣＤ
        // CWK2-0038PT3 修正終了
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
            pstmt.setLong(++index, reqBo.getDataSakuseiId());   // データ作成要求管理ＩＤ
            pstmt.setString(++index, reqBo.getDataSatblId());   // データ作成対象ＩＤ

            rs = pstmt.executeQuery();

            while (rs.next()) {
                DataSakuseiBO dataSakuseiBo =
                     new DataSakuseiBO(reqBo.getUserId(), reqBo.getDataSakuseiId());
                EsUntenTmBO row = new EsUntenTmBO(dataSakuseiBo);
                row.setCRecId(rs.getString("C_REC_ID"));        // レコードＩＤ
                row.setCBillId(rs.getString("C_BILL_ID"));      // ビルＩＤ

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
 * $Log: TwKansiSelectASnmpDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
