package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.severedestruction;

import java.sql.PreparedStatement;
import java.sql.SQLException;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;
import jp.co.ntt_f.ops.publishing.common.services.db.AbstractDblinkInsertDAO;

/**
 * <p>[概 要] 対象設定用新設中設備監視設定登録処理を行います。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] 2007/02/02 v2_2-20 変更 
 *            2007/06/18 故障管理ID:0000356 対応。</P>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 後藤 正樹
 * @author 2007/02/02 山田 直樹 v2_2-20 変更
 * @author 2007/06/18 山田 直樹 故障管理ID:0000356 対応
 * @see AbstractDblinkInsertDAO
 */
public final class InsertSevereDestructionTsSinSetKanDAO extends AbstractDblinkInsertDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: InsertSevereDestructionTsSinSetKanDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "対象設定用新設中設備監視設定登録処理";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createInsHint("", "InsertSevereDestructionTsSinSetKanDAO");

    /**
     * 更新用ユーザIDです。
     */
    private String insertUserId = null;

    /**
     * メッセージ出力ハンドラーです。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
            .getMessageHandlingHelper(InsertSevereDestructionTsSinSetKanDAO.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
     public InsertSevereDestructionTsSinSetKanDAO(String newUserId) {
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

        sb.append(" INSERT INTO ");
        sb.append(HINT + " ");
        // 故障管理ID:0000356 変更行
        //sb.append("   E_TS_SIN_SET_KAN" + getDblinkName());
        sb.append("   E_TS_SIN_SET_KANS22" + getDblinkName());
        sb.append(" SELECT ");
        sb.append("   A_TS_SIN_SET_KAN_ID_SEQ.NEXTVAL" + getDblinkName() + ", ");
        sb.append("   A_TERM_ID, ");
        sb.append("   A_USERKBN_CD, ");
        sb.append("   A_SITEN_CD, ");
        sb.append("   A_EIGYO_CD, ");
        sb.append("   A_SC_CD, ");
        sb.append("   A_BILL_ID, ");
        sb.append("   A_SOTI_ID, ");
        sb.append("   A_SETTEI_CD, ");
        sb.append("   SYSDATE, ");
        sb.append("   ? ");
        sb.append(" FROM ");
        // v2_2-20 変更行
        //sb.append("   E_TS_SIN_SET_KAN ");
        sb.append("   E_TS_SIN_SET_KANS22 ");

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
        ps.setString(index++, insertUserId);

        return ps;
    }

}

/*
 * $Log: InsertSevereDestructionTsSinSetKanDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */