package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.termmanage.setupmonitorareamonitorterm;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Iterator;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
//CWK2-0176MA 削除行
//import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.message.cs.termmanage.termmanage.setupmonitorareamonitorterm.SetupMonitorAreaMonitorTermBO;
import jp.co.ntt_f.ops.publishing.bizcomponent.base.AbstractPublishingBC;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 監視区域設定機能設定情報取得処理のビジネスコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] CWK2-0176MA 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 上田 直樹
 * @author 2006/09/26 重井 真 CWK2-0176MA 故障対応
 * @see AbstractPublishingBC
 */
public final class SetupMonitorAreaMonitorTermTkeBC
extends AbstractPublishingBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SetupMonitorAreaMonitorTermTkeBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "SETUP_MONITOR_AREA_MONITOR_TERM_TKE_BC";

    /**
     * 1件も取得できなかった場合のダイアログメッセージIDです。
     */
    private static final String NOTHING_DATA = "CB06001";

    /**
     * 接続の取得に失敗した場合に出力する異常ログのメッセージ ID です。
     */
    private static final String CONNECTION_TIMEOUT_ERROR = "LZ00112";

    /**
     * 接続の取得に失敗した場合に出力する画面用のメッセージ ID です。
     */
    private static final String C_CONNECTION_TIMEOUT_ERROR = "CZ00108";

    /**
     * リトライポイントです。
     */
    private int retryPoint = 0;

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージ ID です。
     */
    private static final String RELEASE_ERROR = "LZ00110";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(SetupMonitorAreaMonitorTermTkeBC.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public SetupMonitorAreaMonitorTermTkeBC(BusinessComponentContext context) {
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

        try {
            if (MHH.isDebug()) {
                MHH.debug("Start:" + FUNCTION_NAME);
            }

            int count = 0;

            //コネクションの取得
            DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);
            //リクエストメッセージを取得
            AbstractCsMessage req = (AbstractCsMessage)context.get(ICsMessage.REQUEST_MESSAGE_KEY);
            //BOを作成
            SetupMonitorAreaMonitorTermBO resMessage = new SetupMonitorAreaMonitorTermBO();
            resMessage = (SetupMonitorAreaMonitorTermBO)req;

            //詳細行格納ワークコレクションを作成
            ArrayList workDetail = new ArrayList();

            if (req != null) {
                resMessage.setUserId(req.getUserId());
            }

            /*
             * 左監視区域一覧取得DAO
             */
            SelectSetupMonitorAreaMonitorTermAreaInfoDAO leftMonitorAreaDao =
                new SelectSetupMonitorAreaMonitorTermAreaInfoDAO(req.getPersonalUserId());
            //結果一覧取得
            Iterator result = leftMonitorAreaDao.select(conn, resMessage).iterator();
            while (result.hasNext()) {
                workDetail.add(result.next());
                count++;
            }

            //全監視区域に区域が１つもない場合
            if (resMessage.getTermGroupId() == 0 && count == 0) {
                resMessage = new SetupMonitorAreaMonitorTermBO();
                resMessage = (SetupMonitorAreaMonitorTermBO)req;
                resMessage.setDialogMessageId(NOTHING_DATA);
                resMessage.
                     setDialogMessage(MessageHandlerUtil.getMessage(NOTHING_DATA));
                resMessage.setProcessResult(ProcessResultConstants.ERROR);
                context.put(ICsMessage.RESPONSE_MESSAGE_KEY, resMessage);
                //CWK2-0176MA 削除行
                //writeFatalLog(resMessage);
                throw new EscapeBusinessComponentException();
            }

            //テーブル詳細に結果を設定
            resMessage.setDetailTree(workDetail);

            //詳細行格納ワークコレクションを作成
            workDetail = new ArrayList();

            //右監視区域のグループIDを設定
            resMessage.setTermGroupId(resMessage.getTermGroupIdSub());

            /*
             * 右監視区域一覧取得DAO
             */
            SelectSetupMonitorAreaMonitorTermAreaInfoDAO rightMonitorAreaDao =
                new SelectSetupMonitorAreaMonitorTermAreaInfoDAO(req.getPersonalUserId());
            //結果一覧取得
            result = rightMonitorAreaDao.select(conn, resMessage).iterator();
            while (result.hasNext()) {
                workDetail.add(result.next());
                count++;
            }

            //テーブル詳細に結果を設定
            resMessage.setDetailTreeSub(workDetail);

            //コンテキストに結果をセット
            context.put(ICsMessage.RESPONSE_MESSAGE_KEY, resMessage);

            if (MHH.isDebug()) {
                MHH.debug("End  :" + FUNCTION_NAME);
            }

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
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
     * <p>[履 歴] CWK2-0176MA 対応により削除。</p>
     * @param bo 共有オブジェクト格納オブジェクト
     */
//    private void writeFatalLog(SetupMonitorAreaMonitorTermBO bo) {
//        FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
//        logHelper.setExecutorName(FUNCTION_NAME);
//        logHelper.setUserId(bo.getPersonalUserId());
//        logHelper.setMessageId(bo.getDialogMessageId());
//        logHelper.writeLog();
//    }
}

/*
 * $Log: SetupMonitorAreaMonitorTermTkeBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */