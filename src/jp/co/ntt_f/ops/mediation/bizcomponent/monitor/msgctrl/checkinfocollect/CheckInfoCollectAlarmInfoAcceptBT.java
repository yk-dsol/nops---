package jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.checkinfocollect;

import java.sql.SQLException;

import jp.co.ntt_f.ops.base.bizcomponent.AbstractBusinessTransactionComponent;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.eis.AbstractNodeMessage;
import jp.co.ntt_f.ops.base.message.eis.IEisMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] 診断情報収集警報情報受付処理ビジネストランザクションです。</p>
 * <p>[詳 細] 診断情報収集警報情報受付処理ビジネスコンポーネントを起動します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/6/14 CWK2-0168 PT2 対応。</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 田中 謙司
 * @author 2006/6/14 野崎 啓史 CWK2-0168 PT2 故障対応
 */
public final class CheckInfoCollectAlarmInfoAcceptBT extends AbstractBusinessTransactionComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CheckInfoCollectAlarmInfoAcceptBT.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "診断情報収集警報情報受付処理";

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージ ID です。
     */
    private static final String RELEASE_ERROR = "LZ00110";

    /**
     * 接続の取得に失敗した場合に出力する異常ログのメッセージ ID です。
     */
    private static final String CONNECTION_TIMEOUT_ERROR = "LZ00112";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(CheckInfoCollectAlarmInfoAcceptBT.class);

// CWK2-0168PT2 追加開始
    /**
     * 診断取得依頼取得繰り返し部のインデックスです。
     */
    private int groupIndex = -1;

    /**
     * インデックスをコンテキストに設定する時のキー名です。
     */
    static final String GROUPINDEXKEY = "CHECKINFOCOLLECT_GROUPINDEXKEY";

    /**
     * MURE送信済みフラグをコンテキストに設定する時のキー名です。
     */
    static final String MURESENDFLG = "CHECKINFOCOLLECT_MURESENDFLG";
// CWK2-0168PT2 追加終了

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public CheckInfoCollectAlarmInfoAcceptBT() {

        this(null);
    }


    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] コンテキストを指定してインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    public CheckInfoCollectAlarmInfoAcceptBT(BusinessComponentContext context) {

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
     * <p>[概 要] 業務処理を実行します。</p>
     * <p>[詳 細] ビジネスコンポーネントを起動します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     * @throws BusinessComponentException 診断情報収集警報情報受付処理に失敗した場合
     * @throws EscapeBusinessComponentException 診断情報収集警報情報受付処理に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {

        // データソースコントローラの取得
        DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();
        DBConnection conn = null;
        AbstractNodeMessage req = (AbstractNodeMessage) context
                        .get(IEisMessage.RECEIVED_MESSAGE_KEY);

        try {
            // 東西OPC識別CDからコネクションを取得
            conn = dscProxy.getDBConnection(req.getOpcSbtCd().getValue());
            if (conn == null) {
                FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
                logHelper.setExecutorName(FUNCTION_NAME);
                logHelper.setUserId(req.getUserId());
                logHelper.setMessageId(CONNECTION_TIMEOUT_ERROR);
                logHelper.writeLog();
                throw new EscapeBusinessComponentException();
            }
            // コネクションの格納
            context.put(DB_CONNECTION_KEY, conn);

// CWK2-0168PT2 修正開始
//            // 診断情報収集警報情報受付処理
//            new CheckInfoCollectAlarmInfoAcceptBC(context).action();
//
//            // 診断情報収集二重チェック処理
//            new CheckInfoCollectDoubleCheckBC(context).action();
//
//            // コミット
//            conn.commit();
//
//            // 診断情報収集要求電文送信処理
//            new CheckInfoCollectReqMessageSendBC(context).action();
//
//            // コミット
//            conn.commit();

            if (groupIndex == -1) {
                // 診断情報収集警報情報受付処理
                new CheckInfoCollectAlarmInfoAcceptBC(context).action();
                groupIndex = 0;
            }

            // 診断取得依頼取得
            CheckGetReqBO reqBO = (CheckGetReqBO)context.get(CheckGetReqBO.PARAM_KEY);

            while (groupIndex < reqBO.getGroupList().length) {

                context.put(GROUPINDEXKEY, new Integer(groupIndex));

                // 診断情報収集二重チェック処理
                new CheckInfoCollectDoubleCheckBC(context).action();

                // 診断情報収集要求電文送信処理
                new CheckInfoCollectReqMessageSendBC(context).action();

                // コミット
                conn.commit();

                groupIndex++;
                context.put(MURESENDFLG, new Boolean(false));
            }
// CWK2-0168PT2 修正終了

        } catch (SQLException e) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException es) {
                    throw new BusinessComponentException(es.getMessage(), es);
                }
            }
            throw new BusinessComponentException(e.getMessage(), e);
        } catch (BusinessComponentException e) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException es) {
                    throw new BusinessComponentException(es.getMessage(), es);
                }
            }
            throw e;
        } catch (EscapeBusinessComponentException e) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException es) {
                    throw new EscapeBusinessComponentException();
                }
            }
            throw e;
        } finally {
            if (conn != null) {
                try {
                    conn.close();
                } catch (SQLException e) {
                    writeWarningLog(context, e);
                }
            }
        }

    }


    /**
     * <p>[概 要] 警告ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     * @param e 警告ログの出力原因となった例外
     */
    private void writeWarningLog(BusinessComponentContext context, Exception e) {

        AbstractNodeMessage req = (AbstractNodeMessage) context
                        .get(IEisMessage.RECEIVED_MESSAGE_KEY);
        WarningLogHelper logHelper = new WarningLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId(req.getUserId());
        logHelper.setMessageId(RELEASE_ERROR);
        logHelper.setException(e);
        logHelper.writeLog();
    }

}

/*
 * $Log: CheckInfoCollectAlarmInfoAcceptBT.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
