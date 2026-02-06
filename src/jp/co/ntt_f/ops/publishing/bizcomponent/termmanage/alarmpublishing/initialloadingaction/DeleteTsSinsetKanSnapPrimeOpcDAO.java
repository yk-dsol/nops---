package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.initialloadingaction;

import java.sql.PreparedStatement;
import java.sql.SQLException;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;
import jp.co.ntt_f.ops.common.util.db.AbstractDeleteDAO;
import jp.co.ntt_f.ops.publishing.common.constants.PublishingFunctionIdConstants;

/**
 * <p>[概 要] 自OPC対象設定用新設中設備監視設定スナップ削除処理を行います。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] 2005/12/13 CWK2-0290PT 対応。
 *            2006/12/20 v2_2-20 変更</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 笹本 雅也
 * @author 2006/12/20 山田 直樹 v2_2-20変更
 * @see AbstractDeleteDAO
 */
public final class DeleteTsSinsetKanSnapPrimeOpcDAO extends AbstractDeleteDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: DeleteTsSinsetKanSnapPrimeOpcDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "自OPC対象設定用新設中設備監視設定スナップ削除処理";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createDelHint("", "DeleteTsSinsetKanSnapPrimeOpcDAO");

    /**
     * 更新用ユーザIDです。
     */
    private String insertUserId = PublishingFunctionIdConstants.LOADER_ACTION;

    /**
     * メッセージ出力ハンドラーです。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
            .getMessageHandlingHelper(DeleteTsSinsetKanSnapPrimeOpcDAO.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
     public DeleteTsSinsetKanSnapPrimeOpcDAO(String newUserId) {
         super(FUNCTION_NAME, newUserId);
     }

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ibo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject ibo) {

        InitialLoadingBO bo = (InitialLoadingBO)ibo;

        StringBuffer sb = new StringBuffer();

        sb.append("DELETE ");
        sb.append(HINT + " ");
        //v2_2-20変更行
        //sb.append("E_TS_SIN_SET_KAN_SNAP SNAP ");
        sb.append("E_TS_SIN_SET_KAN_SNAPS22 SNAP ");
        sb.append("WHERE ");
        sb.append("SNAP.A_TERM_ID = ? AND ");
        sb.append("0 <> ( ");
        sb.append("SELECT COUNT(SNAP.A_BILL_ID) ");
        sb.append("FROM ");
        sb.append(bo.getUseSchemaName());
        sb.append("E_KIKIBILL BILL ");
        sb.append("WHERE ");
        sb.append("SNAP.A_BILL_ID = BILL.A_BILL_ID ) ");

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

        InitialLoadingBO param = (InitialLoadingBO)ibo;

        int index = 1;
        ps.setString(index++, param.getTermId());

        return ps;
    }

}

/*
 * $Log: DeleteTsSinsetKanSnapPrimeOpcDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */