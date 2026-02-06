package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.regintmeasdisp.regintmeasdisp;

import java.sql.SQLException;
import jp.co.ntt_f.ops.base.bizcomponent.AbstractBusinessTransactionComponent;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.IOptionDiv;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.RegIntMeasRedispReplyMsgBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.RegIntMeasRedispReqMsgBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] 定間隔計測再表示制御処理ビジネストランザクションです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/04/18 伊藤正顕 CWK2-0023SP対応。
 *            2006/04/24 伊藤正顕 CWK2-0075SP対応。
 *            2006/08/02 CWK2-0044PT3 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 * @author 2006/04/18 伊藤正顕 CWK2-0023SP 故障改修
 * @author 2006/04/24 伊藤正顕 CWK2-0075SP 故障改修
 * @author 2006/08/02 伊藤正顕 CWK2-0044PT3 故障改修
 */
public class RegIntMeasRedispCtrlBT extends
                AbstractBusinessTransactionComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RegIntMeasRedispCtrlBT.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "定間隔計測再表示制御処理ビジネストランザクション";

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージＩＤです。
     */
    private static final String RELEASE_ERROR = "LZ00110";

    /**
     * 接続の取得に失敗した場合に出力する異常ログのメッセージＩＤです。
     */
    private static final String CONNECTION_TIMEOUT_ERROR = "LZ00112";

    /**
     * 接続の取得に失敗した場合に出力する画面用のメッセージ ID です。
     */
    private static final String C_CONNECTION_TIMEOUT_ERROR = "CZ00108";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(RegIntMeasRedispCtrlBT.class);


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext ビジネスコンポネントコンテキスト
     */
    public RegIntMeasRedispCtrlBT(BusinessComponentContext componentContext) {

        super(componentContext);

    }


    /**
     * <p>[概 要] 定間隔計測再表示制御処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
                    throws BusinessComponentException,
                    EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + "開始");
        }

        // 要求電文取得
        RegIntMeasRedispReqMsgBO requestBO = (RegIntMeasRedispReqMsgBO) context
                        .get(ICsMessage.REQUEST_MESSAGE_KEY);
        // 応答電文取得
        RegIntMeasRedispReplyMsgBO responseBO = (RegIntMeasRedispReplyMsgBO) context
                        .get(ICsMessage.RESPONSE_MESSAGE_KEY);
        // ビジネストランザクション処理

        // データソースコントローラの取得
        DataSourceControllerProxy dscProxy = DataSourceControllerProxy
                        .getInstance();
        DBConnection conn = null;

        try {

            conn = dscProxy.getDBConnection(requestBO.getOpcSbtCd());
            if (conn == null) {
                // DBConnection が取得できない場合
                writeFatalLog(context);
                // 電文にエラーメッセージをセット


                responseBO.setDialogMessageId(C_CONNECTION_TIMEOUT_ERROR);
                responseBO.setDialogMessage(MessageHandlerUtil
                                .getMessage(C_CONNECTION_TIMEOUT_ERROR));
                responseBO.setProcessResult(ProcessResultConstants.ERROR);
                // 結果電文をコンポーネントコンテキストに格納
                context.put(ICsMessage.RESPONSE_MESSAGE_KEY, responseBO);
                throw new EscapeBusinessComponentException();

            }

            // コネクションの格納
            context.put(DB_CONNECTION_KEY, conn);

            //CWK2-0075SP 修正開始
            // 設備変更有無取得処理実行パラメータを設定
            context.put(EquipChangeGetBC.REQUEST_BO_KEY, requestBO);
            // 設備変更有無取得処理結果を設定
            context.put(EquipChangeGetBC.RESPONSE_BO_KEY, responseBO);
            // 設備変更有無取得処理ビジネスコンポネント
            EquipChangeGetBC equipChangeGetBC = new EquipChangeGetBC(context);
            equipChangeGetBC.action();

            //CWK2-0044PT3 削除開始
//            if (responseBO.isEquipChangeFlg()) {
//            //CWK2-0075SP 修正終了
            //CWK2-0044PT3 削除終了

            //CWK2-0044PT3 追加開始
            // 再表示制御処理フラグを設定
            requestBO.setEquipChangeFlg(responseBO.isEquipChangeFlg());
            requestBO.setRedispCtrlFlg(true);
            //CWK2-0044PT3 追加終了

                if (requestBO.getOptionDiv() == IOptionDiv.OPTION_BARCODE) {
                    // オプション区分がバーコード番号検索の場合
                    // バーコード番号検索処理実行パラメータを設定
                    context.put(BarcdNumSrchGetBC.REQUEST_BO_KEY, requestBO);
                    // バーコード番号検索処理結果を設定
                    context.put(BarcdNumSrchGetBC.RESPONSE_BO_KEY, responseBO);
                    // バーコード番号検索処理ビジネスコンポネント
                    BarcdNumSrchGetBC barcdNumSrchBC = new BarcdNumSrchGetBC(context);
                    barcdNumSrchBC.action();
                } else {
                    // オプション区分がバーコード番号検索以外の場合

                    // 収容設備情報取得処理実行パラメータを設定
                    context.put(ReceptEquipInfoGetBC.REQUEST_BO_KEY, requestBO);
                    // 収容設備情報取得処理結果を設定
                    context.put(ReceptEquipInfoGetBC.RESPONSE_BO_KEY, responseBO);
                    // 収容設備情報取得処理ビジネスコンポネント
                    ReceptEquipInfoGetBC receptEquipInfoGetBC = new ReceptEquipInfoGetBC(
                                    context);
                    receptEquipInfoGetBC.action();
                }
            //CWK2-0044PT3 削除開始
//            //CWK2-0075SP 修正開始
//            }
//            //CWK2-0075SP 修正終了
            //CWK2-0044PT3 削除終了

            // 共有情報・ビル状態取得処理実行パラメータを設定
            context.put(ComAlarmBilStatGetBC.REQUEST_BO_KEY, requestBO);
            // 共有情報・ビル状態取得処理結果を設定
            context.put(ComAlarmBilStatGetBC.RESPONSE_BO_KEY, responseBO);
            // 共有情報・ビル状態取得処理ビジネスコンポネント
            ComAlarmBilStatGetBC comAlarmBilStatGetBC = new ComAlarmBilStatGetBC(
                            context);
            comAlarmBilStatGetBC.action();

            // 設備情報取得処理実行パラメータを設定
            context.put(EquipInfoGetBC.REQUEST_BO_KEY, requestBO);
            // 設備情報取得処理結果を設定
            context.put(EquipInfoGetBC.RESPONSE_BO_KEY, responseBO);
            // 設備情報取得処理ビジネスコンポネント
            EquipInfoGetBC equipInfoGetBC = new EquipInfoGetBC(context);
            equipInfoGetBC.action();

            // 警報情報取得処理実行パラメータを設定
            context.put(AlarmInfoGetBC.REQUEST_BO_KEY, requestBO);
            // 警報情報取得処理結果を設定
            context.put(AlarmInfoGetBC.RESPONSE_BO_KEY, responseBO);
            // 警報情報取得処理ビジネスコンポネント
            AlarmInfoGetBC alarmInfoGetBC = new AlarmInfoGetBC(context);
            alarmInfoGetBC.action();

            //CWK2-0023SP 追加開始
            if (requestBO.isKeisokuValGetFlg()) {
            //CWK2-0023SP 追加終了
                // 計測情報取得処理実行パラメータを設定
                context.put(MeasInfoGetBC.REQUEST_BO_KEY, requestBO);
                // 計測情報取得処理結果を設定
                context.put(MeasInfoGetBC.RESPONSE_BO_KEY, responseBO);
                // 計測情報取得処理ビジネスコンポネント
                MeasInfoGetBC measInfoGetBC = new MeasInfoGetBC(context);
                measInfoGetBC.action();
            //CWK2-0023SP 追加開始
            }
            //CWK2-0023SP 追加終了

            // エンジン・蓄電池情報取得処理実行パラメータを設定
            context.put(EngStrgbatInfoGetBC.REQUEST_BO_KEY, requestBO);
            // エンジン・蓄電池情報取得処理結果を設定
            context.put(EngStrgbatInfoGetBC.RESPONSE_BO_KEY, responseBO);
            // エンジン・蓄電池情報取得処理ビジネスコンポネント
            EngStrgbatInfoGetBC engStrgbatInfoGetBC = new EngStrgbatInfoGetBC(
                            context);
            engStrgbatInfoGetBC.action();

            // コミット
            conn.commit();

        } catch (SQLException e) {
            if (conn != null) {
                try {
                    // ロールバック
                    conn.rollback();
                } catch (SQLException es) {
                    throw new BusinessComponentException(es.getMessage(), es);
                }
            }
            throw new BusinessComponentException(e.getMessage(), e);
        } catch (EscapeBusinessComponentException e) {
            if (conn != null) {
                try {
                    // ロールバック
                    conn.rollback();
                } catch (SQLException es) {
                    throw new BusinessComponentException(es.getMessage(), es);
                }
            }
            throw e;
        } catch (BusinessComponentException e) {
            if (conn != null) {
                try {
                    // ロールバック
                    conn.rollback();
                } catch (SQLException es) {
                    throw new BusinessComponentException(es.getMessage(), es);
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
        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + "終了");
        }
    }


    /**
     * <p>[概 要] 機能名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 機能名
     */
    public String getFunctionName() {

        return FUNCTION_NAME;
    }


    /**
     * <p>[概 要] 警告ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     * @param e 警告ログの出力原因となった例外
     */
    private void writeWarningLog(BusinessComponentContext context, Exception e) {

        AbstractCsMessage req = (AbstractCsMessage) context
                        .get(ICsMessage.REQUEST_MESSAGE_KEY);
        WarningLogHelper logHelper = new WarningLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId(req.getUserId());
        logHelper.setMessageId(RELEASE_ERROR);
        logHelper.setException(e);
        logHelper.writeLog();
    }


    /**
     * <p>[概 要] 異常ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    private void writeFatalLog(BusinessComponentContext context) {

        FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        AbstractCsMessage req = (AbstractCsMessage) context
                        .get(ICsMessage.REQUEST_MESSAGE_KEY);
        logHelper.setUserId(req.getUserId());
        logHelper.setMessageId(CONNECTION_TIMEOUT_ERROR);
        logHelper.writeLog();
    }

}

/*
 * $Log: RegIntMeasRedispCtrlBT.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */