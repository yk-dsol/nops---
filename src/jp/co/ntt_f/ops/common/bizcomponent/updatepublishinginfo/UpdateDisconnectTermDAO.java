package jp.co.ntt_f.ops.common.bizcomponent.updatepublishinginfo;

import java.sql.PreparedStatement;
import java.sql.SQLException;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;
import jp.co.ntt_f.ops.common.util.db.AbstractUpdateDAO;
import jp.co.ntt_f.ops.common.constants.KansipCdConstants;
import jp.co.ntt_f.ops.common.constants.UserDivCdConstants;
import jp.co.ntt_f.ops.common.constants.KansiFlagConstants;
import jp.co.ntt_f.ops.common.constants.TermPosCdConstants;
import jp.co.ntt_f.ops.common.constants.KeihoKakuninFlgConstants;

/**
 * <p>[概 要] 異常端末の予備端末情報を更新します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 戸谷 孝太郎
 * @see AbstractUpdateDAO
 */
public final class UpdateDisconnectTermDAO extends AbstractUpdateDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: UpdateDisconnectTermDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "異常端末予備端末情報更新処理";

    /**
     * メッセージ出力ハンドラーです。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
            .getMessageHandlingHelper(UpdateDisconnectTermDAO.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFunctionName 実行機能名
     * @param newUserId ユーザID
     */
     public UpdateDisconnectTermDAO(String newFunctionName, String newUserId) {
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

        sb.append("UPDATE  ");
        sb.append(DBUtil.createUpdHint("", "UpdateDisconnectTermDAO"));

        sb.append("E_TERM E_TRM ");
        sb.append("SET ");
        sb.append("A_YOBI_TERM_ID = ?, ");
        sb.append("A_KANSI_FLG = ?, ");
        sb.append("A_REC_TIMESTAMP = SYSDATE, ");
        sb.append("A_REC_UPDATE_ID = ? ");

        sb.append("WHERE 0 <> ");

        sb.append("(SELECT COUNT(E_KAR.A_TERM_ID) ");

        sb.append("FROM ");

        sb.append("(SELECT ");
        sb.append("DISTINCT A_TERM_ID ");
        sb.append("FROM E_KTERM_KOAREA) E_KAR,  ");

        sb.append("(SELECT ");
        sb.append("DISTINCT ");
        sb.append("A_TERM_ID, ");
        sb.append("A_KANSIP_CD, ");
        sb.append("A_KEIHO_KAKUNIN_FLG ");
        sb.append("FROM E_KNS_KEI_KBN) E_KBN  ");

        sb.append("WHERE ");
        sb.append("(E_TRM.A_USERKBN_CD = ? OR ");
        sb.append("E_TRM.A_USERKBN_CD = ?) AND ");
        sb.append("E_TRM.A_TERM_POS_CD = ? AND ");
        sb.append("E_KAR.A_TERM_ID = E_TRM.A_TERM_ID AND ");
        sb.append("E_KBN.A_TERM_ID = E_TRM.A_TERM_ID AND ");
        sb.append("E_KBN.A_KANSIP_CD = ? AND ");
        sb.append("E_KBN.A_KEIHO_KAKUNIN_FLG = ? ) ");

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

        TerminalBO param = (TerminalBO)ibo;

        int index = 1;

        ps.setString(index++, param.getTermId());
        ps.setInt(index++, KansiFlagConstants.BASIC);
        ps.setString(index++, param.getRecUpdateId());
        ps.setInt(index++, UserDivCdConstants.MONITORING_TERMINAL_USER);
        ps.setInt(index++, UserDivCdConstants.REGULATION_TERMINAL_USER);
        ps.setInt(index++, TermPosCdConstants.TROUBLE);
        ps.setString(index++, KansipCdConstants.USINGPATTERN);
        ps.setInt(index++, KeihoKakuninFlgConstants.FLAG_ON);

        return ps;
    }
}

/*
 * $Log: UpdateDisconnectTermDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */