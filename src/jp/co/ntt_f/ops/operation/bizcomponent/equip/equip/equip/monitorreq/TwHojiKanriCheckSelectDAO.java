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
 * <p>[概 要] 蓄電池耐用保持時間情報の検索クラスです。</p>
 * <p>[詳 細] TW_HOJI_KANRIテーブル検索クラスです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 野崎 啓史
 */
public final class TwHojiKanriCheckSelectDAO extends AbstractSchemaDAO implements ISelectDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TwHojiKanriCheckSelectDAO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "蓄電池耐用保持時間情報検索機能C";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH =
            MessageHandlerUtil.getMessageHandlingHelper(TwHojiKanriCheckSelectDAO.class);

    /**
     * ヒント句です。
     */
    private static final String HINT =
        DBUtil.createSelHint("", "TwHojiKanriCheckSelectDAO");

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
    public TwHojiKanriCheckSelectDAO(BusinessComponentContext context, String userId) {
        super(context, FUNCTION_NAME, userId);

        StringBuffer bf = new StringBuffer();
        bf.append("SELECT ");
        bf.append(HINT + " ");
        bf.append   ("C_REC_ID ");
        bf.append("FROM ");
        bf.append   (concatWkSchemaNm("TW_HOJI_KANRI_KS "));
        bf.append("WHERE ");
        bf.append   ("C_REC_ID = ? AND ");
        bf.append   ("C_DATA_SAKUSEI_ID = ? AND ");
        bf.append   ("C_DATA_SA_FLG = ?");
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
            MHH.debug("■■重複チェック" + this.getClass().getName());
        }

        PreparedStatement pstmt = null;
        ResultSet rs = null;
        ArrayList lst = new ArrayList();
        TwDataSakuseiBO dataBo = (TwDataSakuseiBO)bo;
        String[] row = dataBo.getCsvRowData();

        try {
            pstmt = conn.prepareStatement(selectSql);

            pstmt.setString(1, row[0]);                     // C_REC_ID
            pstmt.setLong(2, dataBo.getDataSakuseiId());    // C_DATA_SAKUSEI_ID
            pstmt.setString(3, row[1]);                     // C_DATA_SA_FLG

            rs = pstmt.executeQuery();

            while (rs.next()) {
                DataSakuseiBO dataSakuseiBo =
                    new DataSakuseiBO(dataBo.getUserId(), dataBo.getDataSakuseiId());
                EsUntenTmBO eut = new EsUntenTmBO(dataSakuseiBo);
                eut.setCRecId(rs.getString("C_REC_ID"));
                lst.add(eut);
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

        return lst;
    }

}

/*
 * $Log: TwHojiKanriCheckSelectDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
