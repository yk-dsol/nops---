package jp.co.ntt_f.ops.common.bizcomponent.updatepublishinginfo;

import java.sql.PreparedStatement;
import java.sql.SQLException;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;
import jp.co.ntt_f.ops.common.util.db.AbstractUpdateDAO;
import jp.co.ntt_f.ops.common.constants.KTermSbtConstants;
import jp.co.ntt_f.ops.common.constants.KansiFlagConstants;
import jp.co.ntt_f.ops.common.constants.TermPosCdConstants;

/**
 * <p>[概 要] 端末状態CDを更新します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 笹本 雅也
 * @see AbstractUpdateDAO
 */
public final class UpdateTermPosDAO extends AbstractUpdateDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: UpdateTermPosDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "端末状態CD更新処理";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "UpdateTermPosDAO");

    /**
     * メッセージ出力ハンドラーです。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
            .getMessageHandlingHelper(UpdateTermPosDAO.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFunctionName 実行機能名
     * @param newUserId ユーザID
     */
     public UpdateTermPosDAO(String newFunctionName, String newUserId) {
         super(newFunctionName, newUserId);
     }

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject bo) {

        StringBuffer sb = new StringBuffer();

        sb.append("UPDATE ");
        sb.append(HINT + " ");
        sb.append("E_TERM TERM ");

        sb.append("SET ");
        sb.append("TERM.A_TERM_POS_CD = ");

        sb.append("(CASE ");
        sb.append("WHEN ");
        sb.append("A_KANSI_FLG = " + KansiFlagConstants.INDIVIDUAL + " AND ");
        sb.append("(A_TERM_POS_CD = " + TermPosCdConstants.INDIVIDUAL + " OR ");
        sb.append("A_TERM_POS_CD = " + TermPosCdConstants.BASIC + ") ");
        sb.append("THEN " + TermPosCdConstants.INDIVIDUAL + " ");

        sb.append("WHEN ");
        sb.append("A_KANSI_FLG = " + KansiFlagConstants.INDIVIDUAL + " AND ");
        sb.append("(A_TERM_POS_CD = " + TermPosCdConstants.SUSPENSION + " OR ");
        sb.append("A_TERM_POS_CD = " + TermPosCdConstants.TROUBLE + ") ");
        sb.append("THEN " + TermPosCdConstants.TROUBLE + " ");

        sb.append("WHEN ");
        sb.append("A_KANSI_FLG = " + KansiFlagConstants.BASIC + " AND ");
        sb.append("(A_TERM_POS_CD = " + TermPosCdConstants.INDIVIDUAL + " OR ");
        sb.append("A_TERM_POS_CD = " + TermPosCdConstants.BASIC + ") ");
        sb.append("THEN " + TermPosCdConstants.BASIC + " ");

        sb.append("WHEN ");
        sb.append("A_KANSI_FLG = " + KansiFlagConstants.BASIC + " AND ");
        sb.append("A_TERM_POS_CD = " + TermPosCdConstants.SUSPENSION + " ");
        sb.append("THEN " + TermPosCdConstants.SUSPENSION + " ");

        sb.append("WHEN ");
        sb.append("A_KANSI_FLG = " + KansiFlagConstants.BASIC + " AND ");
        sb.append("A_TERM_POS_CD = " + TermPosCdConstants.TROUBLE + " ");
        sb.append("THEN " + TermPosCdConstants.TROUBLE + " ");
        sb.append("END ), ");

        sb.append("A_REC_TIMESTAMP = SYSDATE, ");
        sb.append("A_REC_UPDATE_ID = ? ");

        sb.append("WHERE ");
        sb.append("TERM.A_KTERM_SBT = " + KTermSbtConstants.MONITORING + " OR ");
        sb.append("TERM.A_KTERM_SBT = " + KTermSbtConstants.PINPOINT + " ");

        return sb.toString();
    }

    /**
     * <p>[概 要] SQLのパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ps パラメタを設定するプリペアドステートメント
     * @param ibo ビジネスオブジェクト
     * @return パラメタが設定されたプリペアドステートメント
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected PreparedStatement setParameter(PreparedStatement ps,
            IBusinessObject ibo) throws SQLException {

        UpdatePublishingParameterBO param = (UpdatePublishingParameterBO)ibo;

        int index = 1;
        ps.setString(index++, param.getRecUpdateId());

        return ps;
    }
}

/*
 * $Log: UpdateTermPosDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */