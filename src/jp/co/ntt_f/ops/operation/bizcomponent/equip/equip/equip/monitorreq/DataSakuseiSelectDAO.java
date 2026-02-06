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
 * <p>[概 要] データ作成要求管理テーブルにデータを検索する永続化クラスです。</p>
 * <p>[詳 細] E_DATA_SAKUSEIテーブル検索(キー:A_DATA_SAKUSEI_ID)クラスです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 坂田 一弘
 */
public final class DataSakuseiSelectDAO extends AbstractSchemaDAO implements ISelectDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: DataSakuseiSelectDAO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "データ作成要求管理テーブルデータ検索機能";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(DataSakuseiSelectDAO.class);

    /**
     * ヒント句です。
     */
    private static final String HINT =
                    DBUtil.createSelHint("", "DataSakuseiSelectDAO");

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
    public DataSakuseiSelectDAO(BusinessComponentContext context, String userId) {
        super(context, FUNCTION_NAME, userId);

        StringBuffer bf = new StringBuffer();
        bf.append("SELECT ");
        bf.append(HINT + " ");
        bf.append   ("A_DATA_SAKUSEI_ID, ");      // データ作成要求管理ID
        bf.append   ("A_DATA_SA_ID, ");
        bf.append   ("A_DATA_YOUKYU_ID, ");
        bf.append   ("A_DATA_SA_NM, ");
        bf.append   ("A_OPSSBT_CD, ");
        bf.append   ("A_KANSI_IRAI_ID, ");
        bf.append   ("A_DATA_SASBT_CD, ");
        bf.append   ("A_DATA_SATBL_ID, ");
        bf.append   ("A_DATA_SA_FLG, ");
        bf.append   ("A_REC_TIMESTAMP, ");
        bf.append   ("A_KANSI_IRAI_DT ");
        bf.append("FROM ");
        bf.append   (concatKanshiSchemaNm("E_DATA_SAKUSEI "));
        bf.append("WHERE ");
        bf.append   ("A_DATA_SA_ID = ? AND ");
        bf.append   ("A_KANSI_IRAI_ID = ? ");
        bf.append("ORDER BY ");
        bf.append   ("A_DATA_SAKUSEI_ID");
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
        ArrayList lstBil = new ArrayList();     // ビルのデータ
        ArrayList lstRe = new ArrayList();      // ＲＥのデータ
        ArrayList lstSnmp = new ArrayList();    // ＳＮＭＰのデータ

        DataSakuseiBO dataSakuseiBO = (DataSakuseiBO)bo;
        try {
            pstmt = conn.prepareStatement(selectSql);
            pstmt.setLong(1, dataSakuseiBO.getDataSaId());
            pstmt.setLong(2, dataSakuseiBO.getKansiIraiId());
            rs = pstmt.executeQuery();
            ResultSetWrap wrap = new ResultSetWrap(rs);
            while (rs.next()) {
                DataSakuseiBO row = new DataSakuseiBO();
                row.setDataSakuseiId(rs.getLong("A_DATA_SAKUSEI_ID"));  // データ作成要求管理ＩＤ
                row.setDataSaId(rs.getLong("A_DATA_SA_ID"));            // データ作成要求ＩＤ
                row.setDataYoukyuId(rs.getString("A_DATA_YOUKYU_ID"));  // データ作成要求者ＩＤ
                row.setDataSaNm(rs.getString("A_DATA_SA_NM"));          // データ作成スキーマ名
                row.setOpcSbtCd(rs.getInt("A_OPSSBT_CD"));              // 東西ＯＰＣ識別ＣＤ
                row.setKansiIraiId(wrap.getLongNull("A_KANSI_IRAI_ID"));      // 監視依頼ＩＤ
                row.setDataSaFlg(rs.getInt("A_DATA_SA_FLG"));           // データ作成フラグ
                row.setDataSatblId(rs.getString("A_DATA_SATBL_ID"));    // データ作成対象ＩＤ
                row.setRecTimestamp(rs.getTimestamp("A_REC_TIMESTAMP"));     // レコード更新日時
                int dataSasbtCd = rs.getInt("A_DATA_SASBT_CD");         // データ作成識別ＣＤ
                row.setDataSasbtCd(dataSasbtCd);
                row.setKansiIraiDt(rs.getTimestamp("A_KANSI_IRAI_DT"));  // 監視依頼日時
                // データ作成識別ＣＤがビル（１）の場合
                if (dataSasbtCd == 1) {
                    lstBil.add(row);
                } else if (dataSasbtCd == 2) { // データ作成識別ＣＤがＲＥ（２）の場合
                    lstRe.add(row);
                } else if (dataSasbtCd == 3) { // データ作成識別ＣＤがＳＮＭＰ（３）の場合
                    lstSnmp.add(row);
                }
                lst.add(lstBil);
                lst.add(lstRe);
                lst.add(lstSnmp);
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
 * $Log: DataSakuseiSelectDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
