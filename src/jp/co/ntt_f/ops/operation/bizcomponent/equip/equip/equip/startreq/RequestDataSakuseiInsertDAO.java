package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.startreq;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.IInsertDataAccessObject;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.bizcomponent.data.AbstractSchemaDAO;
import jp.co.ntt_f.ops.common.constants.DataSaStsConstants;
import jp.co.ntt_f.ops.common.util.db.PreparedStatementWrap;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] データ作成要求管理テーブルに追加する永続化クラスです。</p>
 * <p>[詳 細] E_DATA_SAKUSEIテーブル登録クラスです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 松村 康右
 */
public final class RequestDataSakuseiInsertDAO extends AbstractSchemaDAO implements IInsertDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RequestDataSakuseiInsertDAO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "データ作成要求管理テーブル追加機能";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH =
            MessageHandlerUtil.getMessageHandlingHelper(RequestDataSakuseiInsertDAO.class);

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createInsHint("", "RequestDataSakuseiInsertDAO");

    /**
     * 登録用の SQL 文です。
     */
    private String insertSql;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param userId ユーザID
     */
    public RequestDataSakuseiInsertDAO(BusinessComponentContext context, String userId) {
        super(context, FUNCTION_NAME, userId);

        StringBuffer bf = new StringBuffer();
        bf.append("INSERT ");
        bf.append(HINT + " ");
        bf.append("INTO ");
        bf.append   (concatKanshiSchemaNm("E_DATA_SAKUSEI "));
        bf.append("( ");
        bf.append   ("A_DATA_SAKUSEI_ID, ");
        bf.append   ("A_DATA_SA_ID, ");
        bf.append   ("A_DATA_SA_DT, ");
        bf.append   ("A_DATA_YOUKYU_ID, ");
        bf.append   ("A_DATA_SA_NM, ");
        bf.append   ("A_OPSSBT_CD, ");
        bf.append   ("A_DATA_SASBT_CD, ");
        bf.append   ("A_DATA_SATBL_ID, ");
        bf.append   ("A_DATA_SA_FLG, ");
        bf.append   ("A_DATA_SA_STS, ");
        bf.append   ("A_GYO_KISEI_STS, ");
        bf.append   ("A_REC_TIMESTAMP, ");
        bf.append   ("A_REC_UPDATE_ID) ");
        bf.append("VALUES ( ");
        bf.append   ("A_DATA_SAKUSEI_ID_SEQ.NEXTVAL, ");
        bf.append   ("?, ");
        bf.append   ("SYSDATE, ");
        bf.append   ("?, ");
        bf.append   ("?, ");
        bf.append   ("?, ");
        bf.append   ("?, ");
        bf.append   ("?, ");
        bf.append   ("?, ");
        bf.append   (DataSaStsConstants.DATA_MAKE_ACCEPT).append(", ");
        bf.append   ("?, ");
        bf.append   ("SYSDATE, ");
        bf.append   ("'DATA-SAKUSEI') ");
        insertSql = bf.toString();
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
        int count = 0;

        DataSakuseiBO dataSakusei = (DataSakuseiBO)bo;
        try {
            pstmt = conn.prepareStatement(insertSql);
            PreparedStatementWrap psWrap = new PreparedStatementWrap(pstmt);
            // SQLのパラメータ
            psWrap.setLongNull(1, dataSakusei.getDataSaId());
            psWrap.setString(2, dataSakusei.getDataYoukyuId());
            psWrap.setString(3, dataSakusei.getDataSaNm());
            psWrap.setIntNull(4, dataSakusei.getOpssbtCd());
            psWrap.setIntNull(5, dataSakusei.getDataSasbtCd());
            psWrap.setString(6, dataSakusei.getDataSatblId());
            psWrap.setIntNull(7, dataSakusei.getDataSaFlg());
            psWrap.setIntNull(8, dataSakusei.getGyoKiseiSts());
            // 処理実行
            count = pstmt.executeUpdate();
        } finally {
            if (pstmt != null) {
                try {
                    pstmt.close();
                } catch (SQLException e) {
                    writeWarningLog(e);
                }
            }
        }

        if (MHH.isDebug()) {
            MHH.debug("End   " + this.getClass().getName());
        }
        return count;
    }

}

/*
 * $Log: RequestDataSakuseiInsertDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
