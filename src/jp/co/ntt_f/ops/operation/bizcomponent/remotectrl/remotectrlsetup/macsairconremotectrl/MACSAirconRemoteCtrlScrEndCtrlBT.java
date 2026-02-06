package jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.macsairconremotectrl;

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
//CWK2-0228PT2 追加開始
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.macsairconremotectrl.IOpeStatGetInfo;
//CWK2-0228PT2 追加終了
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.macsairconremotectrl.MACSAirconRemoteCtrlScrEndReplyMsgBO;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.macsairconremotectrl.MACSAirconRemoteCtrlScrEndReqMsgBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] ＭＡＣＳ空調遠隔制御画面終了制御クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/04/12 梅崎 聡 CWK2-0011 SP 対応。
              2006/05/02 梅崎 聡 CWK2-0142 SI4 対応。
              2006/06/21 梅崎 聡 CWK2-0079 PT2 対応。
              2006/08/22 瀧宮 善正 CWK2-0228 PT2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 中嶋 崇明
 * @author 2006/04/12 梅崎 聡 CWK2-0011 SP 故障対応
 * @author 2006/05/02 梅崎 聡 CWK2-0142 SI4 故障対応
 * @author 2006/06/21 梅崎 聡 CWK2-0079 PT2 故障対応
 * @author 2006/08/22 瀧宮 善正 CWK2-0228 PT2 故障対応
 */
public class MACSAirconRemoteCtrlScrEndCtrlBT
        extends AbstractBusinessTransactionComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MACSAirconRemoteCtrlScrEndCtrlBT.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(MACSAirconRemoteCtrlScrEndCtrlBT.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "ＭＡＣＳ空調遠隔制御";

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


    //--------------------------------------------------------------------------
    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public MACSAirconRemoteCtrlScrEndCtrlBT() {

        super();
    }


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext ビジネスコンポネントコンテキスト
     */
    public MACSAirconRemoteCtrlScrEndCtrlBT(BusinessComponentContext componentContext) {

        super(componentContext);
    }


    //--------------------------------------------------------------------------
    /**
     * <p>[概 要] 画面終了処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
            throws BusinessComponentException, EscapeBusinessComponentException {

        // データソースコントローラ
        DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();
        DBConnection conn = null;
        // クライアント要求電文
        MACSAirconRemoteCtrlScrEndReqMsgBO req
                = (MACSAirconRemoteCtrlScrEndReqMsgBO) context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        // クライアント応答電文
        MACSAirconRemoteCtrlScrEndReplyMsgBO reply
                = (MACSAirconRemoteCtrlScrEndReplyMsgBO) context.get(ICsMessage.RESPONSE_MESSAGE_KEY);

        if (MHH.isDebug()) {
            MHH.debug("画面終了処理（開始）");
        }

        try {
            // ＤＢコネクション
            conn = dscProxy.getDBConnection(req.getOpcSbtCd());
            if (conn == null) {
                // システム異常ログ
                writeFatalLog(context);

                // 応答電文
                reply.setDialogMessageId(C_CONNECTION_TIMEOUT_ERROR);
                reply.setDialogMessage(MessageHandlerUtil.getMessage(C_CONNECTION_TIMEOUT_ERROR));
                // 処理ステータス「異常」
                reply.setProcessResult(ProcessResultConstants.ERROR);
                context.put(ICsMessage.RESPONSE_MESSAGE_KEY, reply);

                throw new EscapeBusinessComponentException();
            }
            context.put(DB_CONNECTION_KEY, conn);

            /*
             * 制御依頼残削除処理
             */
            // 要求パラメータ
            ReqMACSAirconCtrlReqRemainderInfoDeleteParamBO
                    reqMACSAirconCtrlReqRemainderInfoDeleteParamBO
                    = new ReqMACSAirconCtrlReqRemainderInfoDeleteParamBO(req);
            context.put(ReqMACSAirconCtrlReqRemainderInfoDeleteParamBO.PARAM_KEY,
                    reqMACSAirconCtrlReqRemainderInfoDeleteParamBO);
            // 応答パラメータ
            ReplyMACSAirconCtrlReqRemainderInfoDeleteParamBO
                    replyMACSAirconCtrlReqRemainderInfoDeleteParamBO
                    = new ReplyMACSAirconCtrlReqRemainderInfoDeleteParamBO();
            context.put(ReplyMACSAirconCtrlReqRemainderInfoDeleteParamBO.PARAM_KEY,
                    replyMACSAirconCtrlReqRemainderInfoDeleteParamBO);
            // コンポーネント実行
            doMACSAirconCtrlReqRemainderInfoDelete(reqMACSAirconCtrlReqRemainderInfoDeleteParamBO,
                    replyMACSAirconCtrlReqRemainderInfoDeleteParamBO, context);

            // CWK2-0142 SI4 削除開始
//          // コミット
//          conn.commit();
            // CWK2-0142 SI4 削除終了

            // CWK2-0079 PT2 削除開始
//          /*
//           * 要求管理の温度グループIDクリア処理
//           */
//          // 要求パラメータ
//          ReqMACSAirconTemptSetupValGetEndParamBO reqMACSAirconOndGroupClearBO
//                  = new ReqMACSAirconTemptSetupValGetEndParamBO(req);
//          context.put(ReqMACSAirconTemptSetupValGetEndParamBO.PARAM_KEY, reqMACSAirconOndGroupClearBO);
//          // 応答パラメータ
//          ReplyMACSAirconTemptSetupValGetEndParamBO replyMACSAirconOndGroupClearBO
//                  = new ReplyMACSAirconTemptSetupValGetEndParamBO();
//          context.put(ReplyMACSAirconTemptSetupValGetEndParamBO.PARAM_KEY, replyMACSAirconOndGroupClearBO);
//          // コンポーネント実行
//          doMACSAirconOndoGroupClearReq(reqMACSAirconOndGroupClearBO, replyMACSAirconOndGroupClearBO, context);
//
//          // コミット
//          conn.commit();
            // CWK2-0079 PT2 削除終了

            /*
             * ＭＡＣＳ空調温度設定値取得終了要求処理
             */
            // 要求パラメータ
            ReqMACSAirconTemptSetupValGetEndParamBO
                    reqMACSAirconTemptSetupValGetEndParamBO
                    = new ReqMACSAirconTemptSetupValGetEndParamBO(req);
            context.put(ReqMACSAirconTemptSetupValGetEndParamBO.PARAM_KEY,
                    reqMACSAirconTemptSetupValGetEndParamBO);
            // 応答パラメータ
            ReplyMACSAirconTemptSetupValGetEndParamBO
                    replyMACSAirconTemptSetupValGetEndParamBO
                    = new ReplyMACSAirconTemptSetupValGetEndParamBO();
            context.put(ReplyMACSAirconTemptSetupValGetEndParamBO.PARAM_KEY,
                    replyMACSAirconTemptSetupValGetEndParamBO);
            // コンポーネント実行
            doMACSAirconTemptSetupValGetEndReq(
                    reqMACSAirconTemptSetupValGetEndParamBO,
                    replyMACSAirconTemptSetupValGetEndParamBO, context);

            // CWK2-0142 SI4 削除開始
//          // コミット
//          conn.commit();
            // CWK2-0142 SI4 削除終了

            // CWK2-0011SP 修正開始
//          /*
//           * 運転状態取得終了要求処理
//           */
//          // 要求パラメータ
//          ReqMACSAirconOpeStatGetEndReqParamBO
//                  reqMACSAirconOpeStatGetEndReqParamBO
//                  = new ReqMACSAirconOpeStatGetEndReqParamBO(req);
//          context.put(ReqMACSAirconOpeStatGetEndReqParamBO.PARAM_KEY,
//                  reqMACSAirconOpeStatGetEndReqParamBO);
//          // 応答パラメータ
//          ReplyMACSAirconOpeStatGetEndReqParamBO
//                  replyMACSAirconOpeStatGetEndReqParamBO
//                  = new ReplyMACSAirconOpeStatGetEndReqParamBO();
//          context.put(ReplyMACSAirconOpeStatGetEndReqParamBO.PARAM_KEY,
//                  replyMACSAirconOpeStatGetEndReqParamBO);
//          // コンポーネント実行
//          doMACSAirconOpeStatGetEndReq(reqMACSAirconOpeStatGetEndReqParamBO,
//                  replyMACSAirconOpeStatGetEndReqParamBO, context);
//
//          // コミット
//          conn.commit();
            if (!req.isRequestLimitFlg()) {
                // 装置要求数制限オーバーでない場合

                /*
                 * 運転状態取得終了要求処理
                 */
                // 要求パラメータ
                ReqMACSAirconOpeStatGetEndReqParamBO
                        reqMACSAirconOpeStatGetEndReqParamBO
                        = new ReqMACSAirconOpeStatGetEndReqParamBO(req);
                context.put(ReqMACSAirconOpeStatGetEndReqParamBO.PARAM_KEY,
                        reqMACSAirconOpeStatGetEndReqParamBO);
                // 応答パラメータ
                ReplyMACSAirconOpeStatGetEndReqParamBO
                        replyMACSAirconOpeStatGetEndReqParamBO
                        = new ReplyMACSAirconOpeStatGetEndReqParamBO();
                context.put(ReplyMACSAirconOpeStatGetEndReqParamBO.PARAM_KEY,
                        replyMACSAirconOpeStatGetEndReqParamBO);
                // コンポーネント実行
                doMACSAirconOpeStatGetEndReq(reqMACSAirconOpeStatGetEndReqParamBO,
                        replyMACSAirconOpeStatGetEndReqParamBO, context);

                // CWK2-0142 SI4 削除開始
//              // コミット
//              conn.commit();
                // CWK2-0142 SI4 削除終了
            }
            // CWK2-0011SP 修正終了

            /*
             * 遠隔制御終了処理
             */
            // 要求パラメータ
            ReqMACSAirconRemoteCtrlEndParamBO reqMACSAirconRemoteCtrlEndParamBO
                    = new ReqMACSAirconRemoteCtrlEndParamBO(req);
            context.put(ReqMACSAirconRemoteCtrlEndParamBO.PARAM_KEY,
                    reqMACSAirconRemoteCtrlEndParamBO);
            // 応答パラメータ
            ReplyMACSAirconRemoteCtrlEndParamBO replyMACSAirconRemoteCtrlEndParamBO
                    = new ReplyMACSAirconRemoteCtrlEndParamBO();
            context.put(ReplyMACSAirconRemoteCtrlEndParamBO.PARAM_KEY,
                    replyMACSAirconRemoteCtrlEndParamBO);
            // コンポーネント実行
            doMACSAirconRemoteCtrlEnd(reqMACSAirconRemoteCtrlEndParamBO,
                    replyMACSAirconRemoteCtrlEndParamBO, context);

            // コミット
            conn.commit();
        } catch (SQLException e) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException es) {
                    throw new BusinessComponentException(es.getMessage(), es);
                }
            }
            throw new BusinessComponentException(e.getMessage(), e);
        } catch (EscapeBusinessComponentException e) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException es) {
                    throw new BusinessComponentException(es.getMessage(), es);
                }
            }
            if (MHH.isDebug()) {
                reply.toString();
            }
            throw e;
        } catch (BusinessComponentException e) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException es) {
                    throw new BusinessComponentException(es.getMessage(), es);
                }
            }
            if (MHH.isDebug()) {
                reply.toString();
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

            if (MHH.isDebug()) {
                MHH.debug("画面終了処理（終了）");
            }
        }

        // 結果を設定
        setResult(reply, context);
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
     * <p>[概 要] システム異常ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    private void writeFatalLog(BusinessComponentContext context) {

        AbstractCsMessage req
                = (AbstractCsMessage) context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId(req.getUserId());
        logHelper.setMessageId(CONNECTION_TIMEOUT_ERROR);
        logHelper.writeLog();
    }


    /**
     * <p>[概 要] 警告ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     * @param e 警告ログの出力原因となった例外
     */
    private void writeWarningLog(BusinessComponentContext context, Exception e) {

        AbstractCsMessage req
                = (AbstractCsMessage) context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        WarningLogHelper logHelper = new WarningLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId(req.getUserId());
        logHelper.setMessageId(RELEASE_ERROR);
        logHelper.setException(e);
        logHelper.writeLog();
    }


    // CWK2-0079 PT2 削除開始
//  /**
//   * <p>[概 要] 要求管理の温度グループIDクリア処理を呼び出します。</p>
//   * <p>[詳 細] 特にありません。</p>
//   * <p>[備 考] 特にありません。</p>
//   * @param reqParamBO 要求管理の温度グループIDクリア処理（要求）パラメータ
//   * @param replyParamBO 要求管理の温度グループIDクリア処理（応答）パラメータ
//   * @param context ビジネスコンポネントコンテキスト
//   * @throws BusinessComponentException 業務ロジック実行に失敗した場合
//   * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
//   * @throws SQLException データベースアクセスエラーが発生した場合
//   */
//  private void doMACSAirconOndoGroupClearReq(
//          ReqMACSAirconTemptSetupValGetEndParamBO reqParamBO,
//          ReplyMACSAirconTemptSetupValGetEndParamBO replyParamBO,
//          BusinessComponentContext context)
//          throws BusinessComponentException, EscapeBusinessComponentException, SQLException {
//
//      // クライアント要求電文
//      MACSAirconRemoteCtrlScrEndReqMsgBO reqMsg
//              = (MACSAirconRemoteCtrlScrEndReqMsgBO) context.get(ICsMessage.REQUEST_MESSAGE_KEY);
//      // クライアント応答電文
//      MACSAirconRemoteCtrlScrEndReplyMsgBO replyMsg
//              = (MACSAirconRemoteCtrlScrEndReplyMsgBO) context.get(ICsMessage.RESPONSE_MESSAGE_KEY);
//
//      // 要求パラメータ
//      // 画面ID
//      reqParamBO.setGamenId(reqMsg.getGamenId());
//      // 要求管理ID
//      reqParamBO.setYoukyukId(reqMsg.getYoukyukId());
//      // 温度情報グループID
//      reqParamBO.setOndgId(reqMsg.getOndgId());
//      // 保守Web識別フラグ
//      reqParamBO.setHwebFlg(reqMsg.getHwebFlg());
//
//      try {
//          // コンポーネント
//          MACSAirconOndoGroupClearBC bc = new MACSAirconOndoGroupClearBC(context);
//          bc.action();
//      } catch (EscapeBusinessComponentException e) {
//          // 処理結果
//          replyMsg.setProcessResult(replyParamBO.getProcessResult());
//          // ダイアログメッセージID
//          replyMsg.setDialogMessageId(replyParamBO.getDialogMessageId());
//          // メッセージ
//          replyMsg.setDialogMessage(replyParamBO.getDialogMessage());
//
//          throw e;
//      }
//  }
    // CWK2-0079 PT2 削除終了

    /**
     * <p>[概 要] 遠制御依頼残情報削除処理を呼び出します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param reqParamBO 遠制御依頼残情報削除処理（要求）パラメータ
     * @param replyParamBO 遠制御依頼残情報削除処理（応答）パラメータ
     * @param context ビジネスコンポネントコンテキスト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void doMACSAirconCtrlReqRemainderInfoDelete(
            ReqMACSAirconCtrlReqRemainderInfoDeleteParamBO reqParamBO,
            ReplyMACSAirconCtrlReqRemainderInfoDeleteParamBO replyParamBO,
            BusinessComponentContext context)
            throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        // クライアント要求電文
        MACSAirconRemoteCtrlScrEndReqMsgBO reqMsg
                = (MACSAirconRemoteCtrlScrEndReqMsgBO) context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        // クライアント応答電文
        MACSAirconRemoteCtrlScrEndReplyMsgBO replyMsg
                = (MACSAirconRemoteCtrlScrEndReplyMsgBO) context.get(ICsMessage.RESPONSE_MESSAGE_KEY);

        // 要求パラメータ
        // 起動元区分
        reqParamBO.setStartKbn(reqMsg.getStartKbn());
        // 画面ID
        reqParamBO.setGamenId(reqMsg.getGamenId());
        // セッションID
        reqParamBO.setSessId(reqParamBO.getSessId());
        // 要求管理ID
        reqParamBO.setYoukyukId(reqMsg.getYoukyukId());
        // 制御依頼グループID
        reqParamBO.setSeigyoGid(reqMsg.getSeigyogId());
        // 保守Web識別
        reqParamBO.setHwebFlg(reqMsg.getHwebFlg());
        // 再処理フラグ
        reqParamBO.setReProcFlg(reqMsg.getReprocFlg());

        try {
            // コンポーネント
            MACSAirconCtrlReqRemainderInfoDeleteBC bc
                    = new MACSAirconCtrlReqRemainderInfoDeleteBC(context);
            bc.action();
        } catch (EscapeBusinessComponentException e) {
            // 処理結果
            replyMsg.setProcessResult(replyParamBO.getProcessResult());
            // ダイアログメッセージID
            replyMsg.setDialogMessageId(replyParamBO.getDialogMessageId());
            // メッセージ
            replyMsg.setDialogMessage(replyParamBO.getDialogMessage());

            // 制御依頼グループID
            replyMsg.setSeigyogId(replyParamBO.getSeigyogId());

            throw e;
        }
    }


    /**
     * <p>[概 要] 遠隔制御終了処理を呼び出します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param reqParamBO 遠隔制御終了処理（要求）パラメータ
     * @param replyParamBO 遠隔制御終了処理（応答）パラメータ
     * @param context ビジネスコンポネントコンテキスト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void doMACSAirconRemoteCtrlEnd(ReqMACSAirconRemoteCtrlEndParamBO reqParamBO,
            ReplyMACSAirconRemoteCtrlEndParamBO replyParamBO,
            BusinessComponentContext context)
            throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        // クライアント要求電文
        MACSAirconRemoteCtrlScrEndReqMsgBO reqMsg
                = (MACSAirconRemoteCtrlScrEndReqMsgBO) context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        // クライアント応答電文
        MACSAirconRemoteCtrlScrEndReplyMsgBO replyMsg
                = (MACSAirconRemoteCtrlScrEndReplyMsgBO) context.get(ICsMessage.RESPONSE_MESSAGE_KEY);

        // 要求パラメータ
        // 起動元区分
        reqParamBO.setStartKbn(reqMsg.getStartKbn());
        // 画面ID
        reqParamBO.setGamenId(reqMsg.getGamenId());
        // セッションID
        reqParamBO.setSessId(reqParamBO.getSessId());
        // 要求管理ID
        reqParamBO.setYoukyukId(reqMsg.getYoukyukId());
        // 遠隔制御設定ID
        reqParamBO.setEnkseId(reqMsg.getEnkseId());
        // 保守Web識別
        reqParamBO.setHwebFlg(reqMsg.getHwebFlg());
        // 再処理フラグ
        reqParamBO.setReProcFlg(reqMsg.getReprocFlg());

        try {
            // コンポーネント
            MACSAirconRemoteCtrlEndBC bc = new MACSAirconRemoteCtrlEndBC(context);
            bc.action();
        } catch (EscapeBusinessComponentException e) {
            // 処理結果
            replyMsg.setProcessResult(replyParamBO.getProcessResult());
            // ダイアログメッセージID
            replyMsg.setDialogMessageId(replyParamBO.getDialogMessageId());
            // メッセージ
            replyMsg.setDialogMessage(replyParamBO.getDialogMessage());

            throw e;
        }
    }


    /**
     * <p>[概 要] 運転状態取得終了要求処理を呼び出します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param reqParamBO 運転状態取得終了要求処理（要求）パラメータ
     * @param replyParamBO 運転状態取得終了要求処理（応答）パラメータ
     * @param context ビジネスコンポネントコンテキスト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void doMACSAirconOpeStatGetEndReq(ReqMACSAirconOpeStatGetEndReqParamBO reqParamBO,
            ReplyMACSAirconOpeStatGetEndReqParamBO replyParamBO,
            BusinessComponentContext context)
            throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        // クライアント要求電文
        MACSAirconRemoteCtrlScrEndReqMsgBO reqMsg
                = (MACSAirconRemoteCtrlScrEndReqMsgBO) context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        // クライアント応答電文
        MACSAirconRemoteCtrlScrEndReplyMsgBO replyMsg
                = (MACSAirconRemoteCtrlScrEndReplyMsgBO) context.get(ICsMessage.RESPONSE_MESSAGE_KEY);

        //CWK2-0228PT2 修正開始
//        // 要求パラメータ
//        // 画面ID
//        reqParamBO.setGamenId(reqMsg.getGamenId());
//        // 要求管理ID（運転状態情報収集）
//        reqParamBO.setYoukyukId(reqMsg.getOpeYoukyukId());
//        // 運転状態グループID
//        reqParamBO.setUntngId(reqMsg.getUntngId());
//        // 保守Web識別フラグ
//        reqParamBO.setHwebFlg(reqMsg.getHwebFlg());
//
//        try {
//            // コンポーネント
//            MACSAirconOpeStatGetEndReqBC bc = new MACSAirconOpeStatGetEndReqBC(context);
//            bc.action();
//        } catch (EscapeBusinessComponentException e) {
//            // 処理結果
//            replyMsg.setProcessResult(replyParamBO.getProcessResult());
//            // ダイアログメッセージID
//            replyMsg.setDialogMessageId(replyParamBO.getDialogMessageId());
//            // メッセージ
//            replyMsg.setDialogMessage(replyParamBO.getDialogMessage());
//
//            throw e;
//        }

        if (!reqMsg.isRequestLimitFlg()
                && reqMsg.getOpeStatKomokuKekka() == IOpeStatGetInfo.OPESTATKOMOKU_KEKKA_ARI) {

            // 要求パラメータ
            // 画面ID
            reqParamBO.setGamenId(reqMsg.getGamenId());
            // 要求管理ID（運転状態情報収集）
            reqParamBO.setYoukyukId(reqMsg.getOpeYoukyukId());
            // 運転状態グループID
            reqParamBO.setUntngId(reqMsg.getUntngId());
            // 保守Web識別フラグ
            reqParamBO.setHwebFlg(reqMsg.getHwebFlg());

            try {
                // コンポーネント
                MACSAirconOpeStatGetEndReqBC bc = new MACSAirconOpeStatGetEndReqBC(context);
                bc.action();
            } catch (EscapeBusinessComponentException e) {
                // 処理結果
                replyMsg.setProcessResult(replyParamBO.getProcessResult());
                // ダイアログメッセージID
                replyMsg.setDialogMessageId(replyParamBO.getDialogMessageId());
                // メッセージ
                replyMsg.setDialogMessage(replyParamBO.getDialogMessage());

                throw e;
            }
        }
        //CWK2-0228PT2 修正終了
    }


    /**
     * <p>[概 要] ＭＡＣＳ空調温度設定値取得終了要求処理を呼び出します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param reqParamBO ＭＡＣＳ空調温度設定値取得終了要求処理（要求）パラメータ
     * @param replyParamBO ＭＡＣＳ空調温度設定値取得終了要求処理（応答）パラメータ
     * @param context ビジネスコンポネントコンテキスト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void doMACSAirconTemptSetupValGetEndReq(
            ReqMACSAirconTemptSetupValGetEndParamBO reqParamBO,
            ReplyMACSAirconTemptSetupValGetEndParamBO replyParamBO,
            BusinessComponentContext context)
            throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        // クライアント要求電文
        MACSAirconRemoteCtrlScrEndReqMsgBO reqMsg
                = (MACSAirconRemoteCtrlScrEndReqMsgBO) context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        // クライアント応答電文
        MACSAirconRemoteCtrlScrEndReplyMsgBO replyMsg
                = (MACSAirconRemoteCtrlScrEndReplyMsgBO) context.get(ICsMessage.RESPONSE_MESSAGE_KEY);

        // 要求パラメータ
        // 画面ID
        reqParamBO.setGamenId(reqMsg.getGamenId());
        // 要求管理ID
        reqParamBO.setYoukyukId(reqMsg.getYoukyukId());
        // 温度情報グループID
        reqParamBO.setOndgId(reqMsg.getOndgId());
        // 保守Web識別フラグ
        reqParamBO.setHwebFlg(reqMsg.getHwebFlg());

        try {
            // コンポーネント
            MACSAirconTemptSetupValGetEndReqBC bc = new MACSAirconTemptSetupValGetEndReqBC(context);
            bc.action();
        } catch (EscapeBusinessComponentException e) {
            // 処理結果
            replyMsg.setProcessResult(replyParamBO.getProcessResult());
            // ダイアログメッセージID
            replyMsg.setDialogMessageId(replyParamBO.getDialogMessageId());
            // メッセージ
            replyMsg.setDialogMessage(replyParamBO.getDialogMessage());

            throw e;
        }
    }


    /**
     * <p>[概 要] 結果を設定を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param replyMsg クライアント応答電文
     * @param context コンテキスト
     */
    private void setResult(MACSAirconRemoteCtrlScrEndReplyMsgBO replyMsg,
            BusinessComponentContext context) {

        // 処理結果（正常）
        replyMsg.setProcessResult(ProcessResultConstants.NORMAL);
        // メッセージID
        replyMsg.setDialogMessageId(null);
        // メッセージ
        replyMsg.setDialogMessageId(null);
    }
}
/*
 * $Log: MACSAirconRemoteCtrlScrEndCtrlBT.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
