package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.initialloadingaction;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;
import jp.co.ntt_f.ops.common.bizcomponent.updatepublishinginfo.TerminalBO;
import jp.co.ntt_f.ops.common.constants.TermPosCdConstants;
import jp.co.ntt_f.ops.common.constants.UserDivCdConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractUpdateDAO;

/**
 * <p>[概 要] 予備端末切替状況CDを更新します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] 2006/12/13 CWK2-0025 S後 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 戸谷 孝太郎
 * @author 2006/12/13 野崎 啓史 CWK2-0025 S後故障対応
 * @see AbstractUpdateDAO
 */
public final class UpdateYobiTermSwCdDAO extends AbstractUpdateDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: UpdateYobiTermSwCdDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "予備端末切替状況CD更新処理";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createUpdHint("", "UpdateYobiTermSwCdDAO");

    /**
     * メッセージ出力ハンドラーです。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
            .getMessageHandlingHelper(UpdateYobiTermSwCdDAO.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
     public UpdateYobiTermSwCdDAO(String newUserId) {
         super(FUNCTION_NAME, newUserId);
     }

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject bo) {

        TerminalBO param = (TerminalBO)bo;

        StringBuffer sb = new StringBuffer();

        sb.append("UPDATE ");
        sb.append(HINT + " ");

        sb.append("E_TERM ");

        sb.append("SET ");
        sb.append("A_YOBI_TERM_SW_CD = ?, ");
        sb.append("A_REC_TIMESTAMP = SYSDATE, ");
        sb.append("A_REC_UPDATE_ID = ? ");

        sb.append("WHERE ");
        sb.append("A_TERM_ID = ? AND ");
        // 監視端末、もしくは統制端末の場合
        if (param.getTermSbt() == UserDivCdConstants.MONITORING_TERMINAL_USER
                || param.getTermSbt() == UserDivCdConstants.REGULATION_TERMINAL_USER) {
            sb.append("(A_USERKBN_CD = " + UserDivCdConstants.MONITORING_TERMINAL_USER + " OR ");
            sb.append("A_USERKBN_CD = " + UserDivCdConstants.REGULATION_TERMINAL_USER + ") ");

        } else {
            sb.append("A_USERKBN_CD = " + param.getTermSbt());
        }

        // CWK2-0025S後 追加行
        sb.append(" AND A_TERM_POS_CD = " + TermPosCdConstants.TROUBLE);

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

        ps.setInt(index++, param.getYobiTermSwId());
        ps.setString(index++, param.getRecUpdateId());

        ps.setString(index++, param.getTermId());

        return ps;
    }
}

/*
 * $Log: UpdateYobiTermSwCdDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */