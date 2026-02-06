package jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.termmanageupdate;

import java.sql.PreparedStatement;
import java.sql.SQLException;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractDeleteDAO;

/**
 * <p>[概 要] 削除ビルの監視端末用個別区域（監視端末）を削除します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] 2010/04/19 故障管理ID:0000550 新規</p>
 * <p>Copyright(c) 2010 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2010/04/19 方 頴慧 初版
 * @see AbstractDeleteDAO
 */
public final class DeleteKtermKoareaDAO extends AbstractDeleteDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: DeleteKtermKoareaDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "DELETE_KTERM_KOAREA";

    /**
     * クラス名です。
     */
    private static final String CLASS_NAME = "DeleteKtermKoareaDAO";

    /**
     * ヒント句です。
     */
    private static final String HINT
        = DBUtil.createDelHint("INDEX(E_KTERM_KOAREA E_KTERM_KOAREA_N3)", CLASS_NAME);
    /**
     * メッセージ出力ハンドラーです。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
            .getMessageHandlingHelper(DeleteKtermKoareaDAO.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFunctionName 実行機能名
     * @param newUserId ユーザID
     */
     public DeleteKtermKoareaDAO(String newFunctionName, String newUserId) {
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

        sb.append("DELETE ");
        sb.append(HINT);
        sb.append("FROM ");
        sb.append("    E_KTERM_KOAREA ");
        sb.append("WHERE ");
        sb.append("    A_BILL_ID = ? ");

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

        AddDelBillBO param = (AddDelBillBO)ibo;

        int index = 1;

        ps.setString(index++, param.getBillId());

        return ps;
    }
}

/*
 * $Log: DeleteKtermKoareaDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */