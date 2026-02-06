package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.opestatinfodisp.opestatinfodisp;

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
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.common.bizcomponent.eventhistory.EventHistoryManageBO;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.common.util.db.EventHistoryUtil;
import jp.co.ntt_f.ops.message.cs.equipinfoget.opestatinfodisp.opestatinfodisp.AbstractOpeStatInfoDispRequestMsgBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.opestatinfodisp.opestatinfodisp.InitInfoGetReqMsgBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.opestatinfodisp.opestatinfodisp.OpeStatInfoItemGetReqMsgBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.opestatinfodisp.opestatinfodisp.OpeStatGroupIdGetReqCSMsgBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.opestatinfodisp.opestatinfodisp.OpeStatInfoGetStartReqCSMsgBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] 画面初期表示制御処理ビジネストランザクションです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/3/29 CWK2-0077 SI4 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鎌田 佳代子
 * @author 2006/3/29 藤本 薫 CWK2-0077 SI4 バグ修正
 */
public class ScrInitCtrlBT extends AbstractBusinessTransactionComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ScrInitCtrlBT.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(ScrInitCtrlBT.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "画面初期表示制御処理ビジネストランザクション";

    /**
     * 項番ID(1)です。
     */
    private static final String ITEMNUMID_1 = "1";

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
    public ScrInitCtrlBT(BusinessComponentContext componentContext) {

        super(componentContext);
    }


    /**
     * <p>[概 要] 画面初期表示制御処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
                    throws BusinessComponentException,
                    EscapeBusinessComponentException {

        MHH.debug("画面初期表示制御処理ビジネストランザクション開始");
        AbstractOpeStatInfoDispRequestMsgBO requestBO
            = (AbstractOpeStatInfoDispRequestMsgBO) context.get(ICsMessage.REQUEST_MESSAGE_KEY);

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

            if (requestBO instanceof InitInfoGetReqMsgBO) {
                // 初期情報取得要求電文の場合

                // 初期情報取得処理ビジネスコンポネント
                IBusinessComponent bc = new InitInfoGetBC(context);
                bc.action();
            } else if (requestBO instanceof OpeStatInfoItemGetReqMsgBO) {
                // 運転状態情報項目取得要求電文の場合

                // 運転状態情報項目取得処理ビジネスコンポネント
                OpeStatInfoItemGetBC bc = new OpeStatInfoItemGetBC(context);
                bc.action();
            } else if (requestBO instanceof OpeStatGroupIdGetReqCSMsgBO) {
                // 運転状態グループＩＤ取得要求CS間電文の場合

                // 運転状態グループＩＤ取得処理ビジネスコンポネント
                OpeStatGroupIdGetBC bc = new OpeStatGroupIdGetBC(context);
                bc.action();
            } else if (requestBO instanceof OpeStatInfoGetStartReqCSMsgBO) {
                // 運転状態情報取得開始要求CS間電文の場合

                // 運転状態情報取得開始処理ビジネスコンポネント
                OpeStatInfoGetStartBC bc = new OpeStatInfoGetStartBC(context);
                bc.action();
            } else {
                // 処理対象外電文のとき

                throw new BusinessComponentException(
                                "not support message. class of["
                                                + requestBO.getClass() + "]");
            }

            // コミット
            conn.commit();

            if (requestBO instanceof OpeStatInfoGetStartReqCSMsgBO) {
                // 運転状態情報取得開始要求CS間電文の場合

                // 運転状態情報取得開始要求CS間電文へキャスト
                OpeStatInfoGetStartReqCSMsgBO opeStatInfoGetStartReqCSMsgBO = (OpeStatInfoGetStartReqCSMsgBO)requestBO;

                // 操作履歴登録電文の編集
                EventHistoryManageBO sendBo = new EventHistoryManageBO(requestBO);
                // 項番ID
                sendBo.setItemNumId(ITEMNUMID_1);
                // 送信元機能名
                sendBo.setSenderFunctionName(FUNCTION_NAME);
                // ユーザ区分名称
                sendBo.setUserkbnNm(opeStatInfoGetStartReqCSMsgBO.getUserkbnNm());
                // ブロック支店CD
                sendBo.setSitenCd(opeStatInfoGetStartReqCSMsgBO.getSitenCd());
                // 県域支店CD
                sendBo.setEigyoCd(opeStatInfoGetStartReqCSMsgBO.getEigyoCd());
                // サービスセンタCD
                sendBo.setScCd(opeStatInfoGetStartReqCSMsgBO.getScCd());
                // ビルID
                sendBo.setBillId(opeStatInfoGetStartReqCSMsgBO.getBillId());
                // ビル名称（混在）
                sendBo.setBillTaNm(opeStatInfoGetStartReqCSMsgBO.getBillTaNm());
                // 設置フロアCD
                sendBo.setFloorCd(opeStatInfoGetStartReqCSMsgBO.getFloorCd());
                // 設置フロア名称
                sendBo.setFloorNm(opeStatInfoGetStartReqCSMsgBO.getFloorNm());
                // 監視装置ID
                sendBo.setSotiId(opeStatInfoGetStartReqCSMsgBO.getSotiId());
                // 資産管理会社CD（ビル）
                sendBo.setSisnkaiBiCd(opeStatInfoGetStartReqCSMsgBO.getSisnkaiBiCd());
                // 資産管理会社CD（装置・混在）
                sendBo.setSisnkaiSotaCd(opeStatInfoGetStartReqCSMsgBO.getSisnkaiSotaCd());
                // 資産管理会社名称（混在）
                sendBo.setSisnkaiTaNm(opeStatInfoGetStartReqCSMsgBO.getSisnkaiTaNm());
                // 資産管理事業所CD
                sendBo.setSisnjgshCd(opeStatInfoGetStartReqCSMsgBO.getSisnjgshCd());

                if (MHH.isDebug()) {
                    MHH.debug("操作履歴登録電文[ " + sendBo.toString() + "]");
                }

                // イベント履歴管理機能に電文を送信
                EventHistoryUtil.addEventHistory(sendBo);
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
        } catch (BusinessComponentException e) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException es) {
                    throw new BusinessComponentException(es.getMessage(), es);
                }
            }
            throw e;
        // CWK2-0077 SI4 追加開始
        } catch (EscapeBusinessComponentException e) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException es) {
                    throw new EscapeBusinessComponentException();
                }
            }
            throw e;
        // CWK2-0077 SI4 追加終了
        } finally {
            if (conn != null) {
                try {
                    conn.close();
                } catch (SQLException e) {
                    writeWarningLog(context, e);
                }
            }
        }
        MHH.debug("画面初期表示制御処理ビジネストランザクション終了");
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
 * $Log: ScrInitCtrlBT.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */