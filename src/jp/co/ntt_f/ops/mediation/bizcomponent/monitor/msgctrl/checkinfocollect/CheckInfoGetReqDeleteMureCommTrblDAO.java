package jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.checkinfocollect;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractDeleteDAO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 診断情報取得依頼削除(MURE通信異常時)クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 藤本 薫
 */
final class CheckInfoGetReqDeleteMureCommTrblDAO extends AbstractDeleteDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CheckInfoGetReqDeleteMureCommTrblDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "診断情報取得依頼削除(MURE通信異常時)";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createDelHint("", "CheckInfoGetReqDeleteMureCommTrblDAO");

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(CheckInfoGetReqDeleteDAO.class);

    /**
     * DELETE文です。
     */
    private static final String DELETE =
                    "DELETE "
                    + HINT
                    + " FROM"
                    + " E_SINDAN_REQ";

    /**
     * WHERE句(センタ接続装置IDによる条件)です。
     */
    private static final String WHERE_CENTER_DIV_ID =
                    " WHERE"
                    + " A_SOTI_ID"
                    + " IN"
                    + " ("
                    + "SELECT"
                    + " S.A_SOTI_ID"
                    + " FROM"
                    + " E_XFER X"
                    + ", E_SOTI S"
                    + " WHERE"
                    + " X.A_CENTER_DIV_ID = ?"
                    + " AND"
                    + " X.A_GENYOU_FLG = ?"
                    + " AND"
                    + " S.A_XFER_ID = X.A_XFER_ID"
                    + " AND"
                    + " S.A_GENYOU_FLG = ?"
                    + ")";

    /**
     * WHERE句(情報転送装置IDによる条件)です。
     */
    private static final String WHERE_XFER_ID =
                    " WHERE"
                    + " A_SOTI_ID"
                    + " IN"
                    + " ("
                    + "SELECT"
                    + " S.A_SOTI_ID"
                    + " FROM"
                    + " E_XFER X"
                    + ", E_SOTI S"
                    + " WHERE"
                    + " X.A_XFER_ID = ?"
                    + " AND"
                    + " X.A_GENYOU_FLG = ?"
                    + " AND"
                    + " S.A_XFER_ID = X.A_XFER_ID"
                    + " AND"
                    + " S.A_GENYOU_FLG = ?"
                    + ")";

    /**
     * WHERE句(情報転送装置ユニットIDによる条件)です。
     */
    private static final String WHERE_XFERUNIT_ID =
                    " WHERE"
                    + " A_SOTI_ID"
                    + " IN"
                    + " ("
                    + "SELECT"
                    + " S.A_SOTI_ID"
                    + " FROM"
                    + " E_SOTI S"
                    + " WHERE"
                    + " S.A_XFERUNIT_ID = ?"
                    + " AND"
                    + " S.A_GENYOU_FLG = ?"
                    + ")";

    /**
     * WHERE句(監視装置IDによる条件)です。
     */
    private static final String WHERE_SOTI_ID =
                    " WHERE"
                    + " A_SOTI_ID"
                    + " IN"
                    + " ("
                    + "SELECT"
                    + " S.A_SOTI_ID"
                    + " FROM"
                    + " E_SOTI S"
                    + " WHERE"
                    + " S.A_SOTI_ID = ?"
                    + " AND"
                    + " S.A_GENYOU_FLG = ?"
                    + ")";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public CheckInfoGetReqDeleteMureCommTrblDAO(String userId) {
        super(FUNCTION_NAME, userId);

    }


    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return SQL 実行するSQL
     */
    protected String createSql(IBusinessObject bo) {
        return DELETE + getWhere((CheckInfoGetReqDeleteBO)bo);
    }


    /**
     * <p>[概 要] SQLのパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ps パラメタを設定するプリペアドステートメント
     * @param bo ビジネスオブジェクト
     * @return パラメタが設定されたプリペアドステートメント
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected PreparedStatement setParameter(PreparedStatement ps, IBusinessObject bo)
                    throws SQLException {

        CheckInfoGetReqDeleteBO condBO = (CheckInfoGetReqDeleteBO) bo;

        int i = 1;
        String where = getWhere(condBO);
        if (where.equals(WHERE_CENTER_DIV_ID)) {
            // センタ接続装置IDによる条件の場合
            ps.setString(i++, condBO.getCenterDivId());
            ps.setInt(i++, condBO.getGenyouFlg());

        } else if (where.equals(WHERE_XFER_ID)) {
            // 情報転送装置IDによる条件の場合
            ps.setString(i++, condBO.getXferId());
            ps.setInt(i++, condBO.getGenyouFlg());

        } else if (where.equals(WHERE_XFERUNIT_ID)) {
            // 情報転送装置ユニットIDによる条件の場合
            ps.setString(i++, condBO.getXferunitId());

        } else if (where.equals(WHERE_SOTI_ID)) {
            // 監視装置IDによる条件の場合
            ps.setString(i++, condBO.getSotiId());
        }

        ps.setInt(i++, condBO.getGenyouFlg());

        return ps;
    }

    /**
     * <p>[概 要] WHERE句を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param condBO 診断情報取得条件
     * @return WHERE句
     */
    private String getWhere(CheckInfoGetReqDeleteBO condBO) {

        if (condBO.getCenterDivId() != null) {
            // センタ接続装置IDによる条件の場合
            return WHERE_CENTER_DIV_ID;
        }
        if (condBO.getXferId() != null) {
            // 情報転送装置IDによる条件の場合
            return WHERE_XFER_ID;
        }
        if (condBO.getXferunitId() != null) {
            // 情報転送装置ユニットIDによる条件の場合
            return WHERE_XFERUNIT_ID;
        }
        if (condBO.getSotiId() != null) {
            // 監視装置IDによる条件の場合
            return WHERE_SOTI_ID;
        }

        return null;
    }
}

/*
 * $Log: CheckInfoGetReqDeleteMureCommTrblDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */