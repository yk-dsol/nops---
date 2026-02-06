package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.termmanage.dispmonitorsetupsttncustterm;

import java.sql.SQLException;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.message.cs.termmanage.termmanage.dispmonitorsetupsttncustterm.DispMonitorSetupSttnCustTermBO;
import jp.co.ntt_f.ops.publishing.bizcomponent.base.AbstractPublishingBC;
import jp.co.ntt_f.ops.publishing.common.services.util.PublishingUtil;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 監視設定状況表示画面 初期表示情報取得ビジネスコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 八木橋 学
 * @see AbstractPublishingBC
 */
public final class DispMonitorSetupSttnCustTermInitBC extends AbstractPublishingBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: DispMonitorSetupSttnCustTermInitBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "DISP_MONITOR_SETUP_STTN_CUST_TERM_INIT_BC";

    /**
     * 初期情報取得に失敗した場合に出力する画面用のメッセージIDです。
     */
    private static final String GET_INIT_INFO_ERROR = "CB01001";

    /**
     * 更新用配列です。
     */
    private List dimUpd = null;

    /**
     * 東DB追加用配列です。
     */
    private List dimEastInsert = null;

    /**
     * 西DB追加用配列です。
     */
    private List dimWestInsert = null;

    /**
     * コネクションです。
     */
    private DBConnection conn = null;

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(DispMonitorSetupSttnCustTermInitBC.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public DispMonitorSetupSttnCustTermInitBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] コンポーネントのメイン処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("Start:" + FUNCTION_NAME);
        }

        try {
            // コネクションの取得
            conn = (DBConnection)context.get(DB_CONNECTION_KEY);
            AbstractCsMessage req = (AbstractCsMessage)context.get(ICsMessage.REQUEST_MESSAGE_KEY);

            // 電文返信用BOの作成
            DispMonitorSetupSttnCustTermBO dmssct = new DispMonitorSetupSttnCustTermBO();
            dmssct = (DispMonitorSetupSttnCustTermBO)req;

            if (req != null) {
                dmssct.setUserId(req.getUserId());
            }

            // 通常運用中の場合、ＤＢリンクフラグを true にする
            if (!PublishingUtil.isSvreOpretion()) {
                dblinkFlg = new Boolean(true);
            }

            // 自センタの初期表示情報取得処理
            SelectDispMonitorSetupSttnCustTermInitInfoDAO termMonitorDao
                = new SelectDispMonitorSetupSttnCustTermInitInfoDAO(req.getPersonalUserId());

            //画面テーブル初期表示情報のセット
            dmssct.setDetail((List)termMonitorDao.select(conn, dmssct));

            //情報のセット
            context.put(ICsMessage.RESPONSE_MESSAGE_KEY, dmssct);

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }

        if (MHH.isDebug()) {
            MHH.debug("End:" + FUNCTION_NAME);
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

    /**
     * <p>[概 要] 異常ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo 共有オブジェクト格納オブジェクト
     */
    private void writeFatalLog(DispMonitorSetupSttnCustTermBO bo) {
        FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId(bo.getPersonalUserId());
        logHelper.setMessageId(bo.getDialogMessageId());
        logHelper.writeLog();
    }
}

/*
 * $Log: DispMonitorSetupSttnCustTermInitBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */