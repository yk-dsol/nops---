package jp.co.ntt_f.ops.common.bizcomponent.updatepublishinginfo;

import java.sql.PreparedStatement;
import java.sql.SQLException;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;
import jp.co.ntt_f.ops.common.constants.UserDivCdConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractInsertDAO;

/**
 * <p>[概 要] 配信先を登録します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 戸谷 孝太郎
 * @see AbstractInsertDAO
 */
public final class InsertHaisinsakiDAO extends AbstractInsertDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: InsertHaisinsakiDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "配信先登録処理";

    /**
     * メッセージ出力ハンドラーです。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
            .getMessageHandlingHelper(InsertHaisinsakiDAO.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFunctionName 実行機能名
     * @param newUserId ユーザID
     */
     public InsertHaisinsakiDAO(String newFunctionName, String newUserId) {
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

        sb.append("INSERT ");
        sb.append(DBUtil.createInsHint("", "InsertHaisinsakiDAO"));

        sb.append("INTO ");
        sb.append("E_HAISINSAKI ");

        sb.append("SELECT ");
        sb.append("(A_HAISINSAKI_ID_SEQ.NEXTVAL), ");
        sb.append("KOAREA.A_SITEN_CD, ");
        sb.append("KOAREA.A_EIGYO_CD, ");
        sb.append("KOAREA.A_SC_CD, ");
        sb.append("KOAREA.A_TERM_ID, ");
        sb.append("TERM.A_USERKBN_CD, ");
        sb.append("SYSDATE, ");
        sb.append("? ");

        sb.append("FROM ");
        sb.append("(SELECT DISTINCT ");
        sb.append("A_SITEN_CD, ");
        sb.append("A_EIGYO_CD, ");
        sb.append("A_SC_CD, ");
        sb.append("A_TERM_ID ");

        sb.append("FROM E_KTERM_KOAREA) KOAREA, ");
        sb.append("E_TERM TERM ");

        sb.append("WHERE ");
        sb.append("KOAREA.A_TERM_ID = TERM.A_TERM_ID AND ");
        sb.append("(TERM.A_USERKBN_CD = ? OR ");
        sb.append("TERM.A_USERKBN_CD = ?) ");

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
        ps.setInt(index++, UserDivCdConstants.MONITORING_TERMINAL_USER);
        ps.setInt(index++, UserDivCdConstants.REGULATION_TERMINAL_USER);

        return ps;
    }
}

/*
 * $Log: InsertHaisinsakiDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */