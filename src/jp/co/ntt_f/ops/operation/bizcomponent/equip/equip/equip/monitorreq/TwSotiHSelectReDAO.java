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
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 装置情報テーブルの検索クラスです。</p>
 * <p>[詳 細] TW_KANSIKOSEI、TW_SOTI_ENGINEテーブル検索クラスです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 坂田 一弘
 */
public final class TwSotiHSelectReDAO extends AbstractSchemaDAO implements ISelectDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TwSotiHSelectReDAO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "装置情報テーブル検索機能";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(TwSotiHSelectReDAO.class);

    /**
     * ヒント句です。
     */
    private static final String HINT =
        DBUtil.createSelHint("", "TwSotiHSelectReDAO");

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
    public TwSotiHSelectReDAO(BusinessComponentContext context, String userId) {
        super(context, FUNCTION_NAME, userId);

        StringBuffer bf = new StringBuffer();
        bf.append("SELECT ");
        bf.append(HINT + " ");
        bf.append   ("RAWTOHEX(A.C_KANSI_ID) C_KANSI_ID, ");                           // 監視設備ＩＤ
        bf.append   ("MIN(TO_NUMBER(SUBSTR(LPAD(RTRIM(B.C_RUN_TM), 6, ' '), 1, 3)) * 60 + ");
        bf.append   ("TO_NUMBER(SUBSTR(RTRIM(B.C_RUN_TM), -2, 2))) A_UNTEN_IM_TM ");   // 運転可能時間
        bf.append("FROM ");
        bf.append   (concatWkSchemaNm("TW_KANSIKOSEI_KS A, "));
        bf.append   (concatWkSchemaNm("TW_SOTI_ENGINE_KS B "));
        bf.append("WHERE ");
        bf.append   ("A.C_KANSI_ID = HEXTORAW(?) ");
        bf.append   ("AND ");
        bf.append   ("B.C_HONKIKI_ID = A.C_HONKIKI_ID ");
        bf.append   ("AND ");
        bf.append   ("A.C_DATA_SAKUSEI_ID = ? ");    // データ作成要求管理ID
        bf.append   ("AND ");
        bf.append   ("B.C_DATA_SAKUSEI_ID = ? ");    // データ作成要求管理ID
        bf.append("GROUP BY ");
        bf.append   ("A.C_KANSI_ID ");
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
        EsUntenTmBO esUntenTmBo = (EsUntenTmBO)bo;

        try {

            pstmt = conn.prepareStatement(selectSql);

            pstmt.setString(1, esUntenTmBo.getCRecId());            // 監視設備ＩＤ
            pstmt.setLong(2, esUntenTmBo.getDataSakuseiId());             // データ作成要求管理ID
            pstmt.setLong(3, esUntenTmBo.getDataSakuseiId());             // データ作成要求管理ID

            rs = pstmt.executeQuery();
            ResultSetWrap wrap = new ResultSetWrap(rs);

            while (rs.next()) {
                DataSakuseiBO dataSakuseiBo
                        = new DataSakuseiBO(esUntenTmBo.getUserId(), esUntenTmBo.getDataSakuseiId());
                EsUntenTmBO row = new EsUntenTmBO(dataSakuseiBo);
                row.setCKansiId(rs.getString("C_KANSI_ID"));        // 監視設備ＩＤ
                row.setCRunTm(wrap.getIntNull("A_UNTEN_IM_TM"));          // 運転可能時間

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
 * $Log: TwSotiHSelectReDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
