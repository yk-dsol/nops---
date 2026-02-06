package jp.co.ntt_f.ops.operation.bizcomponent.support.alarm.systemalarmsetup;

import java.sql.SQLException;

import jp.co.ntt_f.ops.base.bizcomponent.AbstractBusinessTransactionComponent;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
// CWK2-0092FC2 削除行
//import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.common.bizcomponent.eventhistory.EventHistoryManageBO;
import jp.co.ntt_f.ops.common.constants.GekijinFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.common.util.db.EventHistoryUtil;
import jp.co.ntt_f.ops.common.util.db.OpcStateManager;
import jp.co.ntt_f.ops.message.cs.support.alarm.systemalarmsetup.SystemAlarmSetupReqBO;
import jp.co.ntt_f.ops.message.cs.support.alarm.systemalarmsetup.SystemAlarmSetupResBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] システムアラーム設定登録画面表示のトランザクション制御クラスです。</p>
 * <p>[詳 細] SystemAlarmSetupEntryBCを呼び出すBTです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/09/11 CWK2-0092FC2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 唐 俊輝 初版
 * @author 2006/09/11 山口 優 CWK2-0092FC2 対応
 */
public class SystemAlarmSetupEntryBT extends AbstractBusinessTransactionComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SystemAlarmSetupEntryBT.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * リトライポイントです。
     */
    private int retryPoint = 0;

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "システムアラーム設定登録画面表示トランザクション制御クラス";

    /**
     * クラス名です。
     */
    private static final String CLASS_NAME = "SystemAlarmSetupEntryBT";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
    = MessageHandlerUtil.getMessageHandlingHelper(SystemAlarmSetupEntryBT.class);

    /**
     * 開始ログのメッセージ ID です。
     */
    private static final String START_MESSAGE = "LZ00106";

    /**
     * 終了ログのメッセージ ID です。
     */
    private static final String END_MESSAGE = "LZ00107";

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
     * 機能のメッセージIDです。
     */
    private static final String MESSAGEID = "BF4100";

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
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SystemAlarmSetupEntryBT() {
        super();
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public SystemAlarmSetupEntryBT(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] トランザクションのメイン処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {

        // 開始ログを出力する
        writeLog(context, START_MESSAGE, new String[]{FUNCTION_NAME});

        if (MHH.isDebug()) {
            MHH.debug("Start [" + CLASS_NAME + "] " + FUNCTION_NAME);
            MHH.debug("req:" + context.get(ICsMessage.REQUEST_MESSAGE_KEY));
        }

        // データソースコントローラの取得
        DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();

        // データコネクション
        DBConnection conn = null;

        // 要求電文の取得
        SystemAlarmSetupReqBO req = (SystemAlarmSetupReqBO)context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        try {
            // コネクションの取得
            conn = dscProxy.getDBConnection(req.getOpcSbtCd());

            if (conn == null) {
                writeFatalLog(context, CONNECTION_TIMEOUT_ERROR, null);

                // エラー情報を結果電文へ格納
                req.setDialogMessageId(C_CONNECTION_TIMEOUT_ERROR);
                req.setDialogMessage(MessageHandlerUtil
                                .getMessage(C_CONNECTION_TIMEOUT_ERROR));
                req.setProcessResult(ProcessResultConstants.ERROR);
                // 結果電文をコンポーネントコンテキストに格納
                context.put(ICsMessage.RESPONSE_MESSAGE_KEY, req);
                throw new EscapeBusinessComponentException();

            } else if (OpcStateManager.getGekijinFlg(conn, req.getOpcSbtCd())
                    == GekijinFlgConstants.CHANGE_DELIVERY) {
                // 激甚エラー

                WarningLogHelper logHelper = new WarningLogHelper();
                logHelper.setExecutorName(FUNCTION_NAME);
                logHelper.setUserId(req.getUserId());
                logHelper.setMessageId("LZ00118");
                logHelper.writeLog();

                // エラー電文
                SystemAlarmSetupResBO res =
                    new SystemAlarmSetupResBO((AbstractCsMessage) context.get(ICsMessage.REQUEST_MESSAGE_KEY));
                // エラーメッセージの設定
                res.setDialogMessageId("CZ00116");
                res.setDialogMessage(MessageHandlerUtil.getMessage("CZ00116"));
                res.setProcessResult(ProcessResultConstants.ERROR);

                // レスポンスをコンテキストに登録
                context.put(ICsMessage.RESPONSE_MESSAGE_KEY, res);
                throw new EscapeBusinessComponentException();
            }
            // コネクションの格納
            context.put(DB_CONNECTION_KEY, conn);
            // 検索処理実行
            SystemAlarmSetupEntryBC bc = new SystemAlarmSetupEntryBC(context);
            bc.action();
            // コミット
            conn.commit();
            conn.close();
            conn = null;

            // イベント履歴登録
            EventHistoryManageBO bo = new EventHistoryManageBO(req);

            // 登録処理の場合
            if (req.getSysAlmRid() == NullValueConstants.LONG_NULL) {
                bo.setItemNumId(EventHistoryManageBO.ITEMNUMID_INSERT);     // 項番ＩＤ
            // 更新の場合
            } else {
                bo.setItemNumId(EventHistoryManageBO.ITEMNUMID_UPDATE);     // 項番ＩＤ
            }
            bo.setMessageId(MESSAGEID);                                     // 電文ＩＤ
            bo.setSitenCd(req.getSitenCd());                                // ブロック支店ＣＤ
            bo.setEigyoCd(req.getEigyoCd());                                // 県域支店ＣＤ
            bo.setScCd(req.getScCd());                                      // サービスセンタＣＤ
            bo.setBillId(req.getBillId());                                  // ビルＩＤ
            bo.setBillTaNm(req.getBillTaNm());                              // ビル名称（混在）
            bo.setFloorCd(req.getFloorCd());                                // 設置フロアＣＤ
            bo.setFloorNm(req.getFloorNm());                                // 設置フロア名称
            bo.setSisnkaiSotaCd(req.getSisnkaiCd());                        // 設備資産会社（資産管理会社ＣＤ（装置・混在））
            bo.setSisnkaiTaNm(req.getSisnkaiTaNm());                        // 設備資産会社（資産管理会社名称（混在））
            bo.setSotiId(req.getSotiId());                                  // 監視装置ＩＤ

            bo.setKeihousbtNm(req.getKeihousbtNm());                        // 警報種別名称
            bo.setKeihouNm(req.getKeihouNm());                              // 警報内容
            bo.setEventContentsValues(new String[]{req.getAlmNm()});        // イベント内容

            EventHistoryUtil.addEventHistory(bo);

        } catch (EscapeBusinessComponentException e) {
            throw e;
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
        } finally {
            if (conn != null) {
                try {
                    conn.close();
                } catch (SQLException e) {
                    writeWarningLog(context, RELEASE_ERROR, e);
                }
            }

            if (MHH.isDebug()) {
                MHH.debug("res:" + context.get(ICsMessage.RESPONSE_MESSAGE_KEY));
                MHH.debug("End [" + CLASS_NAME + "] " + FUNCTION_NAME);
            }

            // 終了ログを出力する
            writeLog(context, END_MESSAGE, new String[]{FUNCTION_NAME});
        }
    }

    // CWK2-0092FC2 削除開始
//    /**
//     * <p>[概 要] 例外発生時の処理を実行します。</p>
//     * <p>[詳 細] 例外発生時の処理を行います。</p>
//     * <p>[備 考] CWK2-0092FC2 対応により削除。</p>
//     * @param context 共有オブジェクト格納オブジェクト
//     * @param e Exceptionから派生した例外
//     * @throws BusinessComponentException 例外発生時処理の実行に失敗した場合
//     * @throws EscapeBusinessComponentException 例外発生時処理の実行に失敗した場合
//     */
//    protected void doCatch(BusinessComponentContext context, Exception e) throws BusinessComponentException,
//            EscapeBusinessComponentException {
//        AbstractCsMessage req = (AbstractCsMessage) context.get(ICsMessage.REQUEST_MESSAGE_KEY);
//        ErrorLogHelper logHelper = new ErrorLogHelper();
//        logHelper.setExecutorName(FUNCTION_NAME);
//        logHelper.setUserId(req.getUserId());
//        logHelper.setException(e);
//        logHelper.writeLog();
//    }
    // CWK2-0092FC2 削除終了

    /**
     * <p>[概 要] 異常ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param msgId ログ出力メッセージID
     * @param e 警告ログの出力原因となった例外
     */
    private void writeFatalLog(BusinessComponentContext context, String msgId, Exception e) {
        AbstractCsMessage req = (AbstractCsMessage) context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId(req.getUserId());
        logHelper.setMessageId(msgId);
        logHelper.setException(e);
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] 警告ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param msgId ログ出力メッセージID
     * @param e 警告ログの出力原因となった例外
     */
    private void writeWarningLog(BusinessComponentContext context, String msgId, Exception e) {
        AbstractCsMessage req = (AbstractCsMessage) context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        WarningLogHelper logHelper = new WarningLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId(req.getUserId());
        logHelper.setMessageId(msgId);
        logHelper.setException(e);
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] 情報ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param msgId ログ出力メッセージID
     * @param msgValues メッセージ編集パラメータ
     */
    public void writeLog(BusinessComponentContext context, String msgId, Object[] msgValues) {
        AbstractCsMessage req = (AbstractCsMessage) context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        InformationLogHelper logHelper = new InformationLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId(req.getUserId());
        logHelper.setMessageId(msgId);
        logHelper.setMessageValues(msgValues);
        logHelper.writeLog();
    }
}

/*
 * $Log: SystemAlarmSetupEntryBT.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */