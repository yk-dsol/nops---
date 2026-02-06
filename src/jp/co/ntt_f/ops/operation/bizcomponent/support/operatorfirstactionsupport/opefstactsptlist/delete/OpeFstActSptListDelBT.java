package jp.co.ntt_f.ops.operation.bizcomponent.support.operatorfirstactionsupport.opefstactsptlist.delete;

import java.util.List;
import java.sql.SQLException;
import jp.co.ntt_f.ops.base.bizcomponent.AbstractBusinessTransactionComponent;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.common.bizcomponent.eventhistory.EventHistoryManageBO;
// III-V1-5-1 削除行
//import jp.co.ntt_f.ops.common.constants.GekijinFlgConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.common.util.db.EventHistoryUtil;
//III-V1-5-1 削除行
//import jp.co.ntt_f.ops.common.util.db.OpcStateManager;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.opefstactsptlist.OpeFstActSptListDelReqBO;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.opefstactsptlist.OpeFstActSptListDelResBO;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.opefstactsptlist.OpeFstActSptListTaioubunruiJokenListBO;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.opefstactsptlist.OpeFstActSptListNoticeInfoJokenListBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] オペレータ初動サポート一覧削除のビジネストランザクションクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1</p>
 * <p>[履 歴] 2008/01/11 v3_2-35 新規<br>
 *            2017/06/01 III-V1-5-1 変更。</p>
 * <p>Copyright(c) 2007,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.2 $</p>
 * @author 2008/01/11 富永　賢士 初版
 * @author 2017/06/01 陳 ろ III-V1-5-1 変更。
 */
public class OpeFstActSptListDelBT extends AbstractBusinessTransactionComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: OpeFstActSptListDelBT.java,v 1.2 2017/06/01 00:25:05 chin Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "オペレータ初動サポート一覧削除BT";

    /**
     * 対応分類削除用機能のメッセージ ID です。
     */
    private static final String DEL_TAIOU_MESSAGEID        = "BM01031";
    /**
     * アラーム削除用機能のメッセージ ID です。
     */
    private static final String DEL_NOTICE_MESSAGEID       = "BM01032";
    /**
     * 簡易しきい値削除用機能のメッセージ ID です。
     */
    private static final String DEL_KANNITHRHLD_MESSAGEID  = "BM01033";
    /**
     * 対応分類条件削除用機能のメッセージ ID です。
     */
    private static final String DEL_TAIOU_JOKEN_MESSAGEID  = "BM01034";
    /**
     * アラーム条件削除用機能のメッセージ ID です。
     */
    private static final String DEL_NOTICE_JOKEN_MESSAGEID = "BM01035";

    /**
     * 開始ログのメッセージ ID です。
     */
    private static final String START_MESSAGE = "LZ00106";

    /**
     * 終了ログのメッセージ ID です。
     */
    private static final String END_MESSAGE = "LZ00107";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(OpeFstActSptListDelBT.class);

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージ ID です。
     */
    private static final String RELEASE_ERROR = "LZ00110";

    /**
     * 接続の取得に失敗した場合に出力する異常ログのメッセージ ID です。
     */
    private static final String CONNECTION_TIMEOUT_ERROR = "LZ00112";

    /**
     * 接続の取得に失敗した場合に出力する画面用のメッセージ ID です。
     */
    private static final String C_CONNECTION_TIMEOUT_ERROR = "CZ00120";

    /**
     * 通常運用時に選択OPCと業務サーバOPCが異なる場合に出力する画面用のメッセージ ID です。
     */
    private static final String C_CONNECTION_USUALLY_OPERATION_OPC_ERROR = "CM01006";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public OpeFstActSptListDelBT(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] コンポーネントのメイン処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/01 III-V1-5-1 変更。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
    */
    protected void doMain(BusinessComponentContext context)
            throws BusinessComponentException, EscapeBusinessComponentException {

        // 開始ログを出力する
        writeLog(START_MESSAGE);
        if (MHH.isDebug()) {
            MHH.debug("req:" + context.get(ICsMessage.REQUEST_MESSAGE_KEY));
        }

        // データソースコントローラの取得
        DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();
        // データコネクション
        DBConnection conn = null;

        // リクエストオブジェクトを取得
        OpeFstActSptListDelReqBO req = (OpeFstActSptListDelReqBO) context
                .get(ICsMessage.REQUEST_MESSAGE_KEY);

        try {
            // コネクションの取得
            conn = dscProxy.getDBConnection(req.getSelectOpcSbtCd());
            if (conn == null) {
                writeFatalLog(context);
                //エラー電文
                OpeFstActSptListDelResBO res = new OpeFstActSptListDelResBO(req);

                // エラーメッセージの設定
                res.setReqSbt(req.getReqSbt());
                res.setDelDataTaioubunrui(req.getDelDataTaioubunrui());
                res.setDelDataSysalm(req.getDelDataSysalm());
                res.setDelDataKanniThrhld(req.getDelDataKanniThrhld());
                res.setDelListTaioubunruiJoken(req.getDelListTaioubunruiJoken());
                res.setDelListSysalmJoken(req.getDelListSysalmJoken());
                res.setDelDataKanniThrhldJoken(req.getDelDataKanniThrhldJoken());
                res.setDialogMessageId(C_CONNECTION_TIMEOUT_ERROR);
                res.setDialogMessage(MessageHandlerUtil.getMessage(C_CONNECTION_TIMEOUT_ERROR));
                res.setProcessResult(ProcessResultConstants.ERROR);
                res.setProcResult(OpeFstActSptListDelResBO.PROCRESULT_ERR);

                // レスポンスをコンテキストに登録
                context.put(ICsMessage.RESPONSE_MESSAGE_KEY, res);
                throw new EscapeBusinessComponentException();

            // III-V1-5-1 削除開始
            //} else if ((OpcStateManager.getGekijinFlg(conn, req.getSelectOpcSbtCd())
                    //== GekijinFlgConstants.USUALLY_OPERATION)
                    //&& (req.getSelectOpcSbtCd() != dscProxy.getPrimaryOpcSbtCd())) {
                //// 通常運用時、かつ選択OPCと業務SVのOPCが異なる場合

                //// エラー電文
                //OpeFstActSptListDelResBO res = new OpeFstActSptListDelResBO(req);

                //// エラーメッセージの設定
                //res.setReqSbt(req.getReqSbt());
                //res.setDelDataTaioubunrui(req.getDelDataTaioubunrui());
                //res.setDelDataSysalm(req.getDelDataSysalm());
                //res.setDelDataKanniThrhld(req.getDelDataKanniThrhld());
                //res.setDelListTaioubunruiJoken(req.getDelListTaioubunruiJoken());
                //res.setDelListSysalmJoken(req.getDelListSysalmJoken());
                //res.setDelDataKanniThrhldJoken(req.getDelDataKanniThrhldJoken());
                //res.setDialogMessageId(C_CONNECTION_USUALLY_OPERATION_OPC_ERROR);
                //res.setDialogMessage(MessageHandlerUtil.getMessage(C_CONNECTION_USUALLY_OPERATION_OPC_ERROR));
                //res.setProcessResult(ProcessResultConstants.ERROR);
                //res.setProcResult(OpeFstActSptListDelResBO.PROCRESULT_ERR);

                //// レスポンスをコンテキストに登録
                //context.put(ICsMessage.RESPONSE_MESSAGE_KEY, res);
                //throw new EscapeBusinessComponentException();
            // III-V1-5-1 削除終了

            }
            // コネクションの格納
            context.put(DB_CONNECTION_KEY, conn);

            // オペレータ初動サポート一覧検索を行う
            IBusinessComponent bc = new OpeFstActSptListDelBC(context);
            bc.action();

            // 処理結果を取得
            OpeFstActSptListDelResBO resResult =
                (OpeFstActSptListDelResBO) context.get(ICsMessage.RESPONSE_MESSAGE_KEY);

            // 処理結果正常の場合
            if (resResult.getProcResult() == OpeFstActSptListDelResBO.PROCRESULT_OK) {
                conn.commit();
            // 処理結果正常以外の場合
            } else {
                conn.rollback();
            }

            // 処理結果正常の場合
            if (resResult.getProcResult() == OpeFstActSptListDelResBO.PROCRESULT_OK) {

                 // 操作履歴を登録
                EventHistoryManageBO bo = new EventHistoryManageBO(req);
                // OPCに選択OPCを設定
                bo.setOpcSbtCd(req.getSelectOpcSbtCd());
                bo.setItemNumId(EventHistoryManageBO.ITEMNUMID_DELETE);

                switch (req.getReqSbt()) {
                case OpeFstActSptListDelReqBO.REQSBT_TAIOUBUNRUI:
                    // 対応分類削除
                    bo.setMessageId(DEL_TAIOU_MESSAGEID);
                    bo.setEventContentsValues(new String[] {req.getDelDataTaioubunrui().getTaioubunruiNm()});
                    EventHistoryUtil.addEventHistory(bo);
                    break;
                case OpeFstActSptListDelReqBO.REQSBT_SYSALM:
                    // アラーム削除
                    bo.setMessageId(DEL_NOTICE_MESSAGEID);
                    bo.setEventContentsValues(new String[] {req.getDelDataSysalm().getAlmNm()});
                    EventHistoryUtil.addEventHistory(bo);
                    break;
                case OpeFstActSptListDelReqBO.REQSBT_KANNITHRHLD:
                    // 簡易しきい値削除
                    bo.setMessageId(DEL_KANNITHRHLD_MESSAGEID);
                    bo.setEventContentsValues(new String[] {req.getDelDataKanniThrhld().getKanniShikiiNm()});
                    EventHistoryUtil.addEventHistory(bo);
                    break;
                case OpeFstActSptListDelReqBO.REQSBT_TAIOUBUNRUI_JOKEN:
                    // 対応分類条件削除
                    bo.setMessageId(DEL_TAIOU_JOKEN_MESSAGEID);
                    List delListTaiouJoken = resResult.getDelListTaioubunruiJoken();
                    OpeFstActSptListTaioubunruiJokenListBO delDataTaiouJoken = null;
                    for (int i = 0; i < delListTaiouJoken.size(); i++) {
                        delDataTaiouJoken = (OpeFstActSptListTaioubunruiJokenListBO) delListTaiouJoken.get(i);
                        // 削除したもののみ履歴出力
                        if (delDataTaiouJoken.getDelFlg()) {
                            bo.setEventContentsValues(new String[] {req.getDelDataTaioubunrui().getTaioubunruiNm(),
                                delDataTaiouJoken.getTaioubunruiJokenNm()});
                            EventHistoryUtil.addEventHistory(bo);
                        }
                    }
                    break;
                case OpeFstActSptListDelReqBO.REQSBT_SYSALM_JOKEN:
                    // アラーム条件削除
                    bo.setMessageId(DEL_NOTICE_JOKEN_MESSAGEID);
                    List delListSysalmJoken = resResult.getDelListSysalmJoken();
                    OpeFstActSptListNoticeInfoJokenListBO delDataSysalmJoken = null;
                    for (int i = 0; i < delListSysalmJoken.size(); i++) {
                        delDataSysalmJoken = (OpeFstActSptListNoticeInfoJokenListBO) delListSysalmJoken.get(i);
                        // 削除したもののみ履歴出力
                        if (delDataSysalmJoken.getDelFlg()) {
                            bo.setEventContentsValues(new String[] {req.getDelDataSysalm().getAlmNm(),
                                delDataSysalmJoken.getAlmSetJoNm()});
                            EventHistoryUtil.addEventHistory(bo);
                        }
                    }
                    break;
                case OpeFstActSptListDelReqBO.REQSBT_KANNITHRHLD_JOKEN:
                    // 簡易しきい値条件削除BC
                    bo.setMessageId(DEL_KANNITHRHLD_MESSAGEID);
                    bo.setEventContentsValues(new String[] {req.getDelDataKanniThrhldJoken().getKanniShikiiNm()});
                    EventHistoryUtil.addEventHistory(bo);
                    break;
                default:
                    break;
                }
            }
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
            throw e;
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
                    writeWarningLog(context, e);
                }
            }
            // 終了ログを出力する
            if (MHH.isDebug()) {
                MHH.debug("res:" + context.get(ICsMessage.RESPONSE_MESSAGE_KEY));
            }
            writeLog(END_MESSAGE);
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
     * @param context 共有オブジェクト格納オブジェクト
     */
    private void writeFatalLog(BusinessComponentContext context) {
        AbstractCsMessage req = (AbstractCsMessage) context
                .get(ICsMessage.REQUEST_MESSAGE_KEY);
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
     * @param context 共有オブジェクト格納オブジェクト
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
     * <p>[概 要] 情報ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param messageId メッセージID
     */
    private void writeLog(String messageId) {

        InformationLogHelper logHelper = new InformationLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setMessageValues(new String[]{FUNCTION_NAME});
        logHelper.setMessageId(messageId);
        logHelper.writeLog();
    }
}

/*
 * $Log: OpeFstActSptListDelBT.java,v $
 * Revision 1.2  2017/06/01 00:25:05  chin
 * III-V1-5-1 変更 コーディング完了
 *
 */
