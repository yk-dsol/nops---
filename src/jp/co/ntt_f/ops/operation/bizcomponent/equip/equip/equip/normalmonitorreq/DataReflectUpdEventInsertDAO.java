package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.normalmonitorreq;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.IInsertDataAccessObject;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.bizcomponent.data.AbstractSchemaDAO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] データ反映更新イベントテーブル登録する永続化クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 野藤 香織
 */
public class DataReflectUpdEventInsertDAO extends AbstractSchemaDAO implements IInsertDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: DataReflectUpdEventInsertDAO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(DataReflectUpdEventInsertDAO.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "データ反映更新イベントテーブル登録機能";

    /**
     * ヒント句です。
     */
    private static final String HINT =
                    DBUtil.createInsHint("", "DataReflectUpdEventInsertDAO");

    /**
     * 登録用のSQL文です。
     */
    private String insertSQL;

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param userId ユーザID
     */
    public DataReflectUpdEventInsertDAO(BusinessComponentContext context, String userId) {
        super(context, FUNCTION_NAME, userId);

        StringBuffer inBf = new StringBuffer();
        inBf.append("INSERT ");
        inBf.append(HINT + " ");
        inBf.append("INTO ");
        inBf.append   (concatKanshiSchemaNm("E_DATA_SA_EVENT "));
        inBf.append("( ");
        inBf.append("A_DATA_SA_EVENT_ID, ");                  // シーケンス
        inBf.append("A_DATA_SAKUSEI_ID, ");                   // データ作成要求管理ＩＤ
        inBf.append("A_DATA_SA_ID, ");                        // データ作成要求ＩＤ
        inBf.append("A_KANSI_IRAI_ID, ");                     // 監視依頼ＩＤ
        inBf.append("A_DATA_SASBT_CD, ");                     // データ作成識別ＣＤ
        inBf.append("A_DATA_SATBL_ID, ");                     // データ作成対象ＩＤ
        inBf.append("A_BILL_ID, ");                           // ビルＩＤ
        inBf.append("A_REC_TIMESTAMP, ");                     // レコード更新日時
        inBf.append("A_REC_UPDATE_ID) ");                     // レコード更新者
        inBf.append("VALUES ( ");
        inBf.append("A_DATA_SA_EVENT_ID_SEQ.NEXTVAL, ");
        inBf.append("?, ");
        inBf.append("?, ");
        inBf.append("?, ");
        inBf.append("?, ");
        inBf.append("?, ");
        inBf.append("?, ");
        inBf.append("SYSDATE, ");
        inBf.append("?) ");
        insertSQL = inBf.toString();
    }

    /**
     * <p>[概 要] 登録処理を行なうメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param bo ビジネスオブジェクト
     * @return 登録件数
     * @throws SQLException データベースアクセスエラーの場合
     */
    public int insert(DBConnection conn, IBusinessObject bo) throws SQLException {
        if (MHH.isDebug()) {
            MHH.debug("Start " + this.getClass().getName());
        }

        PreparedStatement pstmt = null;
        DataSakuseiEventInsertBO dataSaEvtBO = (DataSakuseiEventInsertBO)bo;

        int count = 0;

        try {
            pstmt = conn.prepareStatement(insertSQL);
            // SQLのパラメータ
            int i = 1;
            pstmt.setLong(i++, dataSaEvtBO.getDataSakuseiId());
            pstmt.setLong(i++, dataSaEvtBO.getDataSaRequestId());
            pstmt.setLong(i++, dataSaEvtBO.getKansiRequestId());
            pstmt.setInt(i++, dataSaEvtBO.getDataSikibetuCd());
            pstmt.setString(i++, dataSaEvtBO.getDataTaisyoId());
            pstmt.setString(i++, dataSaEvtBO.getBillId());
            pstmt.setString(i++, dataSaEvtBO.getRecUpdateId());
            // 処理実行
            count = pstmt.executeUpdate();
        } finally {
            try {
                pstmt.close();
            } catch (SQLException e) {
                writeWarningLog(e);
            }
        }

        if (MHH.isDebug()) {
            MHH.debug("End   " + this.getClass().getName());
        }
        return count;
    }

}

/*
 * $Log: DataReflectUpdEventInsertDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
