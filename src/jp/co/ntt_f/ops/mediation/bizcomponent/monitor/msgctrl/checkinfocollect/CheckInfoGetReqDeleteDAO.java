package jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.checkinfocollect;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractDeleteDAO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 診断情報取得依頼削除クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry1.3.7</p>
 * <p>[履 歴] 2006/5/25 CWK2-0281 SI3 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 藤本 薫
 * @author 2006/5/25 野崎 啓史 CWK2-0281 SI3 性能改善
 */
final class CheckInfoGetReqDeleteDAO extends AbstractDeleteDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CheckInfoGetReqDeleteDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ヒント句です。
     */
    // CWK2-0281SI3 修正開始
    // private static final String HINT = DBUtil.createDelHint("", "CheckInfoGetReqDeleteDAO");
    private static final String HINT =
        DBUtil.createDelHint("INDEX(E_SINDAN_REQ E_SINDAN_REQ_P)", "CheckInfoGetReqDeleteDAO");
    // CWK2-0281SI3 修正終了

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(CheckInfoGetReqDeleteDAO.class);

    /**
     * 実行機能名（処理名）です。
     */
    private static final String FUNCTION_NAME = "診断情報取得依頼削除";

    /**
     * SQL です。
     */
    private static final String SQL =
                    "DELETE "
                    + HINT
                    + " FROM"
                    + " E_SINDAN_REQ"
                    + " WHERE"
                    + " A_SOTI_ID"
                    + " IN"
                    + " ("
                    + "SELECT"
                    // CWK2-0281SI3 追加開始
                    + " /*+ INDEX(C E_CENT_TUSIN_U1) INDEX(X E_XFER_N4) INDEX(S E_SOTI_N14) */"
                    // CWK2-0281SI3 追加終了
                    + " S.A_SOTI_ID"
                    + " FROM"
                    + " E_CENT_TUSIN C"
                    + ", E_XFER X"
                    + ", E_SOTI S"
                    + " WHERE"
                    + " C.A_IP_ADDRESS = ?"
                    + " AND"
                    + " X.A_CENTER_DIV_ID = C.A_CENTER_DIV_ID"
                    + " AND"
                    + " X.A_GENYOU_FLG = ?"
                    + " AND"
                    + " S.A_XFER_ID = X.A_XFER_ID"
                    + " AND"
                    + " S.A_GENYOU_FLG = ?"
                    + ")";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザ ID
     */
    public CheckInfoGetReqDeleteDAO(String userId) {
        super(FUNCTION_NAME, userId);
    }

    /**
     * <p>[概 要] 実行する SQL を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return SQL 実行する SQL
     */
    protected String createSql(IBusinessObject bo) {
        return SQL;
    }

    /**
     * <p>[概 要] SQL のパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ps パラメタを設定するプリペアドステートメント
     * @param bo ビジネスオブジェクト
     * @return パラメタが設定されたプリペアドステートメント
     * @throws SQLException データベースアクセスエラーが発生した場合
      */
    protected PreparedStatement setParameter(PreparedStatement ps,
                    IBusinessObject bo) throws SQLException {

        CheckInfoGetReqDeleteBO paramBO = (CheckInfoGetReqDeleteBO)bo;

        int i = 1;
        ps.setString(i++, paramBO.getIpAddress());
        ps.setInt(i++, paramBO.getGenyouFlg());
        ps.setInt(i++, paramBO.getGenyouFlg());

        return ps;
    }
}

/*
 * $Log: CheckInfoGetReqDeleteDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
