package jp.co.ntt_f.ops.common.bizcomponent.updatepublishinginfo;

import java.sql.SQLException;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.ISelectDataAccessObject;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
// CWIII-0051SI 追加行
import jp.co.ntt_f.ops.common.constants.OpsSbtCdConstants;
import jp.co.ntt_f.ops.publishing.bizcomponent.base.AbstractPublishingBC;
import jp.co.ntt_f.ops.publishing.common.services.db.SelectTermNoWaitDAO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 端末管理をロック(NOWAIT)するＤＡＯを実行するコンポーネントクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>[履 歴] 2010/07/14 故障管理ID：0001193 新規<br>
 *            2017/06/13 III-V1-5-1 変更。<br>
 *            2017/09/22 CWIII-0051SI 修正</p>
 * <p>Copyright(c) 2010,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.2 $</p>
 * @author 2010/07/14 方 頴慧 初版
 * @author 2017/06/13 陳 ろ III-V1-5-1 変更
 * @author 2017/09/22 田頭 翼 CWIII-0051SI 修正
 * @see AbstractPublishingBC
 */
public final class TerminalNoWaitLockBC extends AbstractPublishingBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TerminalNoWaitLockBC.java,v 1.2 2017/06/13 06:17:04 chin Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(TerminalNoWaitLockBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "端末管理ロック(NOWAIT)処理";

    // III-V1-5-1 変更開始
    ///**
     //* コネクションです。
     //*/
    //private DBConnection conn = null;
    
    /**
     * 東のコネクションです。
     */
    private DBConnection eastConn = null;
    
    /**
     * 西のコネクションです。
     */
    private DBConnection westConn = null;
    // III-V1-5-1 変更終了

    // CWIII-0051SI 追加開始
    /**
     * コネクションです。
     */
    private DBConnection conn = null;
    // CWIII-0051SI 追加開始

    /**
     * 端末管理検索用パラメータコンテキスト格納用定義です。
     */
    public static final String SELECT_PARAM = "SELECT_PARAM";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext 共有オブジェクト格納オブジェクト
     */
    public TerminalNoWaitLockBC(BusinessComponentContext componentContext) {
        super(componentContext);
    }

    /**
     * <p>[概 要] コンポーネントのメイン処理。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/13 III-V1-5-1 変更。</p>
     * @param  context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug(getFunctionName() + "開始");
        }

        // III-V1-5-1 変更開始
        // コネクションの取得
        //conn = (DBConnection)context.get(DB_CONNECTION_KEY);
        eastConn = (DBConnection)context.get(EAST_DB_CONNECTION_KEY);
        westConn = (DBConnection)context.get(WEST_DB_CONNECTION_KEY);
        // III-V1-5-1 変更終了
        // CWIII-0051SI 追加行
        conn = (DBConnection)context.get(DB_CONNECTION_KEY);

        // 検索パラメータを取得
        TerminalBO selectParam = (TerminalBO)context.get(SELECT_PARAM);

        ISelectDataAccessObject dao = new SelectTermNoWaitDAO(FUNCTION_NAME, null);

        try {
            // CWIII-0051SI 修正開始
            // III-V1-5-1 変更開始
            //dao.select(conn, selectParam);
            //dao.select(eastConn, selectParam);
            //dao.select(westConn, selectParam);
            // III-V1-5-1 変更終了
            int opcSbtCd = ((Integer)context.get(OPC_SBT_CD_KEY)).intValue();
            if (opcSbtCd != OpsSbtCdConstants.OTHERS) {
                dao.select(conn, selectParam);
            } else {
            dao.select(eastConn, selectParam);
            dao.select(westConn, selectParam);
            }
            // CWIII-0051SI 修正終了
        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }

        if (MHH.isDebug()) {
            MHH.debug(getFunctionName() + "終了");
        }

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

}

/*
 * $Log: TerminalNoWaitLockBC.java,v $
 * Revision 1.2  2017/06/13 06:17:04  chin
 * III-V1-5-1 変更 コーディング完了
 *
 */