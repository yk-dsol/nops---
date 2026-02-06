package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.severedestruction;

import java.sql.PreparedStatement;
import java.sql.SQLException;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.InitLoadKbnCdConstants;
import jp.co.ntt_f.ops.common.constants.UserDivCdConstants;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;
//CWK2-0139MA 削除行
//import jp.co.ntt_f.ops.publishing.common.constants.PublishingConstants;
import jp.co.ntt_f.ops.publishing.common.services.db.AbstractDblinkInsertDAO;

/**
 * <p>[概 要] 端末管理登録処理を行います。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] 2006/09/13 CWK2-0139MA 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 後藤 正樹
 * @author 2006/09/13 広瀬 直之 CWK2-0139MA
 * @see AbstractDblinkInsertDAO
 */
public final class InsertSevereDestructionTermDAO extends AbstractDblinkInsertDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: InsertSevereDestructionTermDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "端末管理登録処理";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createInsHint("", "InsertSevereDestructionTermDAO");

    /**
     * 更新用ユーザIDです。
     */
    private String insertUserId = null;

    /**
     * メッセージ出力ハンドラーです。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
            .getMessageHandlingHelper(InsertSevereDestructionTermDAO.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
     public InsertSevereDestructionTermDAO(String newUserId) {
         super(FUNCTION_NAME, newUserId);
         insertUserId = newUserId;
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

        // CWK2-0139MA 修正開始
        //sb.append(" INSERT INTO ");
        //sb.append(HINT + " ");
        //sb.append("   E_TERM" + getDblinkName());
        //sb.append(" SELECT ");
        //sb.append("   A_TERM_SBT_ID_SEQ.NEXTVAL" + getDblinkName() + ", ");
        //sb.append("   T.A_TERM_ID, ");
        //sb.append("   T.A_TERM_NM, ");
        //sb.append("   T.A_USERKBN_CD, ");
        //sb.append("   T.A_KTERM_SBT, ");
        //sb.append("   T.A_IP_ADDRESS, ");
        //sb.append("   T.A_YOBI_TERM_ID, ");
        //sb.append("   T.A_YOBI_TERM_SW_CD, ");
        //sb.append("   ?, ");
        //sb.append("   T.A_KANSI_FLG, ");
        //sb.append("   T.A_TERM_POS_CD, ");
        //sb.append("   T.A_USER_ID, ");
        //sb.append("   SYSDATE, ");
        //sb.append("   ? ");
        //sb.append(" FROM  ");
        //sb.append("   E_TERM T, ");
        //sb.append("   E_USER U ");
        //sb.append(" WHERE ");
        //sb.append("       (   T.A_USERKBN_CD = ?  ");
        //sb.append("        OR T.A_USERKBN_CD = ?  ");
        //sb.append("        OR T.A_USERKBN_CD = ?  ");
        //sb.append("        OR T.A_USERKBN_CD = ?  ");
        //sb.append("       )  ");
        //sb.append("   AND T.A_USERKBN_CD = U.A_USERKBN_CD ");
        //sb.append("   AND T.A_TERM_ID    = U.A_TERM_ID ");
        //sb.append("   AND U.A_SITEN_CD = ? ");

        sb.append(" INSERT ");
        sb.append(HINT + " ");
        sb.append(" INTO ");
        sb.append("   E_TERM" + getDblinkName());
        sb.append(" SELECT ");
        sb.append("   A_TERM_SBT_ID_SEQ.NEXTVAL" + getDblinkName() + ", ");
        sb.append("   T.A_TERM_ID, ");
        sb.append("   T.A_TERM_NM, ");
        sb.append("   T.A_USERKBN_CD, ");
        sb.append("   T.A_KTERM_SBT, ");
        sb.append("   T.A_IP_ADDRESS, ");
        sb.append("   T.A_YOBI_TERM_ID, ");
        sb.append("   T.A_YOBI_TERM_SW_CD, ");
        sb.append("   ?, ");
        sb.append("   T.A_KANSI_FLG, ");
        sb.append("   T.A_TERM_POS_CD, ");
        sb.append("   T.A_USER_ID, ");
        sb.append("   SYSDATE, ");
        sb.append("   ? ");
        sb.append(" FROM  ");
        sb.append("   E_TERM T ");
        sb.append(" WHERE ");
        sb.append("   (   T.A_USERKBN_CD = ?  ");
        sb.append("    OR T.A_USERKBN_CD = ?  ");
        sb.append("    OR T.A_USERKBN_CD = ?  ");
        sb.append("    OR T.A_USERKBN_CD = ?  ");
        sb.append("    )  ");
        // CWK2-0139MA 修正終了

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

        int index = 1;
        ps.setInt(index++, InitLoadKbnCdConstants.DIFFERENCE);
        ps.setString(index++, insertUserId);
        ps.setInt(index++, UserDivCdConstants.RESCUE_TERMINAL_USER);
        ps.setInt(index++, UserDivCdConstants.INFO_TERMINAL_USER);
        ps.setInt(index++, UserDivCdConstants.CUSTOMER_MONITORING_TERMINAL_USER);
        ps.setInt(index++, UserDivCdConstants.CUSTOMER_USER);
        // CWK2-0139MA 削除開始
        //ps.setInt(index++, PublishingConstants.DB_INT_NULL);
        // CWK2-0139MA 削除終了

        return ps;
    }

}

/*
 * $Log: InsertSevereDestructionTermDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */