package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.termmanage.setupppntterm;

import java.sql.SQLException;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.ISelectDataAccessObject;
import jp.co.ntt_f.ops.message.cs.termmanage.termmanage.setupppntterm.SetupPpntTermBO;
import jp.co.ntt_f.ops.publishing.bizcomponent.base.AbstractPublishingBC;

/**
 * <p>[概 要] ピンポイント端末設定スナップショット取得ビジネスコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] CWK2-0134MA 対応により追加。</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/09/01 重井 真 初版
 */
public final class SetupPpntTermSnapGetBC extends AbstractPublishingBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SetupPpntTermSnapGetBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * コンテキストからこのコンポーネントで取得したピンポイント設定テーブルの
     * スナップショットを取得するためのキーです。
     */
    public static final String SNAPSHOT_KEY = "SetupPpntTermSnapGetBC.SNAPSHOT";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "SETUP_PPNT_TERM_SNAP_GET_BC";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public SetupPpntTermSnapGetBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] 実行機能名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 実行機能名
     */
    public String getFunctionName() {
        return FUNCTION_NAME;
    }

    /**
     * <p>[概 要] コンポーネントのメイン処理です。</p>
     * <p>[詳 細] ピンポイント設定テーブルから現時点での登録内容を取得します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException
    {

        DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);
        SetupPpntTermBO bo = (SetupPpntTermBO)context.get(ICsMessage.REQUEST_MESSAGE_KEY);

        ISelectDataAccessObject dao
            = new SelectSetUpPpntTermSnapGetDAO(bo.getPersonalUserId());

        try {
            List list = (List)dao.select(conn, bo);
            context.put(SNAPSHOT_KEY, list);
        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        }

    }

}

/*
 * $Log: SetupPpntTermSnapGetBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
