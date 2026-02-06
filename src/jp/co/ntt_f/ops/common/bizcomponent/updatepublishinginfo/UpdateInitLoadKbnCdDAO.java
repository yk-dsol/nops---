package jp.co.ntt_f.ops.common.bizcomponent.updatepublishinginfo;

import java.sql.PreparedStatement;
import java.sql.SQLException;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;
import jp.co.ntt_f.ops.common.util.db.AbstractUpdateDAO;
import jp.co.ntt_f.ops.common.constants.KansiFlagConstants;
import jp.co.ntt_f.ops.common.constants.KTermSbtConstants;
import jp.co.ntt_f.ops.common.constants.InitLoadKbnCdConstants;

/**
 * <p>[概 要] 初期ロード区分CDを更新します。</p>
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
public final class UpdateInitLoadKbnCdDAO extends AbstractUpdateDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: UpdateInitLoadKbnCdDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "初期ロード区分CD更新処理";

    /**
     * メッセージ出力ハンドラーです。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
            .getMessageHandlingHelper(UpdateInitLoadKbnCdDAO.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFunctionName 実行機能名
     * @param newUserId ユーザID
     */
     public UpdateInitLoadKbnCdDAO(String newFunctionName, String newUserId) {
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
        sb.append(DBUtil.createUpdHint("", "UpdateInitLoadKbnCdDAO"));
        sb.append("E_TERM TERM ");

        sb.append("SET ");
        sb.append("TERM.A_INIT_LOAD_KBN_CD = ?, ");
        sb.append("TERM.A_REC_TIMESTAMP = SYSDATE, ");
        sb.append("TERM.A_REC_UPDATE_ID = ? ");

        sb.append("WHERE ");
        sb.append("((0 = (SELECT /*+ INDEX(KOAREA E_KTERM_KOAREA_N1) */ ");
        sb.append("COUNT(KOAREA.A_KTERM_KOAREA_ID) ");
        sb.append("FROM ");
        sb.append("E_KTERM_KOAREA KOAREA ");
        sb.append("WHERE ");
        sb.append("TERM.A_TERM_ID = KOAREA.A_TERM_ID ");
        sb.append(")) AND ");
        sb.append("TERM.A_KANSI_FLG = ? AND ");
        sb.append("(TERM.A_KTERM_SBT = ? OR ");
        sb.append("TERM.A_KTERM_SBT = ?) ");

        sb.append(") OR (0 <> (SELECT /*+ INDEX(KOAREA E_KTERM_KOAREA_N1) */ ");
        sb.append("COUNT(KOAREA.A_KTERM_KOAREA_ID) ");
        sb.append("FROM ");
        sb.append("E_KTERM_KOAREA KOAREA ");
        sb.append("WHERE ");
        sb.append("TERM.A_TERM_ID = KOAREA.A_TERM_ID AND ");
        sb.append("TERM.A_KANSI_FLG = ? AND ");
        sb.append("(TERM.A_KTERM_SBT = ? OR ");
        sb.append("TERM.A_KTERM_SBT = ?))) ");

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

        ps.setInt(index++, InitLoadKbnCdConstants.ALL);
        ps.setString(index++, param.getRecUpdateId());
        ps.setInt(index++, KansiFlagConstants.INDIVIDUAL);
        ps.setInt(index++, KTermSbtConstants.MONITORING);
        ps.setInt(index++, KTermSbtConstants.PINPOINT);
        ps.setInt(index++, KansiFlagConstants.BASIC);
        ps.setInt(index++, KTermSbtConstants.MONITORING);
        ps.setInt(index++, KTermSbtConstants.PINPOINT);

        return ps;
    }
}

/*
 * $Log: UpdateInitLoadKbnCdDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */