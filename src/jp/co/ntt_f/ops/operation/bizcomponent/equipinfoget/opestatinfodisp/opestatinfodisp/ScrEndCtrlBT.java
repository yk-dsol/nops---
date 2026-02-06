package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.opestatinfodisp.opestatinfodisp;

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
import jp.co.ntt_f.ops.common.bizcomponent.eventhistory.EventHistoryManageBO;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.common.util.db.EventHistoryUtil;
import jp.co.ntt_f.ops.message.cs.equipinfoget.opestatinfodisp.opestatinfodisp.OpeStatInfoGetEndReqCSMsgBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] 画面終了制御処理ビジネストランザクションです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/04/12 伊藤 正顕 CWK2-0009 SP 対応。</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鎌田 佳代子
 * @author 2006/04/12 伊藤 正顕 CWK2-0009 SP 故障対応
 */
public class ScrEndCtrlBT extends AbstractBusinessTransactionComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ScrEndCtrlBT.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(ScrEndCtrlBT.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "画面終了制御処理ビジネストランザクション";

    /**
     * 項番ID(3)です。
     */
    private static final String ITEMNUMID_3 = "3";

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
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext ビジネスコンポネントコンテキスト
     */
    public ScrEndCtrlBT(BusinessComponentContext componentContext) {

        super(componentContext);
    }


    /**
     * <p>[概 要] 画面終了制御処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
                    throws BusinessComponentException,
                    EscapeBusinessComponentException {

        MHH.debug("画面終了制御処理ビジネストランザクション開始");

        AbstractCsMessage requestBO = (AbstractCsMessage) context
                        .get(ICsMessage.REQUEST_MESSAGE_KEY);

        // データソースコントローラの取得
        DataSourceControllerProxy dscProxy = DataSourceControllerProxy
                        .getInstance();
        DBConnection conn = null;

        try {
            conn = dscProxy.getDBConnection(requestBO.getOpcSbtCd());
            if (conn == null) {
                writeFatalLog(context);
                // 電文にエラーメッセージをセット

                // エラー情報を結果電文へ格納
                AbstractCsMessage responseBO = (AbstractCsMessage) context
                                .get(ICsMessage.RESPONSE_MESSAGE_KEY);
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

            // 運転状態情報取得終了処理ビジネスコンポネント
            OpeStatInfoGetEndBC bc = new OpeStatInfoGetEndBC(context);
            bc.action();

            // コミット
            conn.commit();

            // 運転状態情報取得終了要求CS間電文へキャスト
            OpeStatInfoGetEndReqCSMsgBO opeStatInfoGetEndReqCSMsgBO = (OpeStatInfoGetEndReqCSMsgBO)requestBO;

            // 操作履歴登録電文の編集
            EventHistoryManageBO sendBo = new EventHistoryManageBO(requestBO);
            // 項番ID
            sendBo.setItemNumId(ITEMNUMID_3);
            // 送信元機能名
            sendBo.setSenderFunctionName(FUNCTION_NAME);
            // ユーザ区分名称
            sendBo.setUserkbnNm(opeStatInfoGetEndReqCSMsgBO.getUserkbnNm());
            // ブロック支店CD
            sendBo.setSitenCd(opeStatInfoGetEndReqCSMsgBO.getSitenCd());
            // 県域支店CD
            sendBo.setEigyoCd(opeStatInfoGetEndReqCSMsgBO.getEigyoCd());
            // サービスセンタCD
            sendBo.setScCd(opeStatInfoGetEndReqCSMsgBO.getScCd());
            // ビルID
            sendBo.setBillId(opeStatInfoGetEndReqCSMsgBO.getBillId());
            // ビル名称（混在）
            sendBo.setBillTaNm(opeStatInfoGetEndReqCSMsgBO.getBillTaNm());
            // 設置フロアCD
            sendBo.setFloorCd(opeStatInfoGetEndReqCSMsgBO.getFloorCd());
            // 設置フロア名称
            sendBo.setFloorNm(opeStatInfoGetEndReqCSMsgBO.getFloorNm());
            // 監視装置ID
            sendBo.setSotiId(opeStatInfoGetEndReqCSMsgBO.getSotiId());
            // 資産管理会社CD（ビル）
            sendBo.setSisnkaiBiCd(opeStatInfoGetEndReqCSMsgBO.getSisnkaiBiCd());
            // 資産管理会社CD（装置・混在）
            sendBo.setSisnkaiSotaCd(opeStatInfoGetEndReqCSMsgBO.getSisnkaiSotaCd());
            // 資産管理会社名称（混在）
            sendBo.setSisnkaiTaNm(opeStatInfoGetEndReqCSMsgBO.getSisnkaiTaNm());
            // 資産管理事業所CD
            sendBo.setSisnjgshCd(opeStatInfoGetEndReqCSMsgBO.getSisnjgshCd());

            if (MHH.isDebug()) {
                MHH.debug("操作履歴登録電文[ " + sendBo.toString() + "]");
            }

            // イベント履歴管理機能に電文を送信
            EventHistoryUtil.addEventHistory(sendBo);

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
        //CWK2-0009 SP 追加開始
        } catch (EscapeBusinessComponentException e) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException es) {
                    throw new EscapeBusinessComponentException();
                }
            }
            throw e;
        //CWK2-0009 SP 追加終了
        } finally {
            if (conn != null) {
                try {
                    conn.close();
                } catch (SQLException e) {
                    writeWarningLog(context, e);
                }
            }
        }
        MHH.debug("画面終了制御処理ビジネストランザクション終了");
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
 * $Log: ScrEndCtrlBT.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */