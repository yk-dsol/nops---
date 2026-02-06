package jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.relayctrl;

import java.sql.SQLException;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.eis.AbstractMureMessage;
import jp.co.ntt_f.ops.base.message.eis.IEisMessage;
import jp.co.ntt_f.ops.base.message.eis.IValidatable;
import jp.co.ntt_f.ops.base.message.eis.items.node.SenderFunctionId;
import jp.co.ntt_f.ops.base.message.eis.items.node.SenderFunctionName;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.OracleSequenceGenerator;
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
// CWK2-0125 FC2 追加行
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.mediation.bizcomponent.base.AbstractMediationBusinessComponent;
import jp.co.ntt_f.ops.mediation.common.bizcomponent.util.MessageSendBO;
import jp.co.ntt_f.ops.message.eis.common.items.ProcResult;
import jp.co.ntt_f.ops.message.eis.mure.RelayCtrlReplyMsgBO;
import jp.co.ntt_f.ops.message.eis.node.RelayCtrlReplyInfoMsgBO;
import jp.co.ntt_f.ops.message.eis.node.items.SeigyoGid;
import jp.co.ntt_f.ops.message.eis.node.items.XferuaNo;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] リレー制御応答処理ビジネスコンポーネントです。</p>
 * <p>[詳 細] リレー制御応答処理を実行します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/09/13 CWK2-0125 FC2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 原口 雅則
 * @author 2006/09/13 山口 優 CWK2-0125 FC2 ログ改善
 */
final class RelayCtrlReplyBC extends AbstractMediationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RelayCtrlReplyBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 機能IDです。
     */
    private static final String FUNCTION_ID = "A1860";

    /**
     * 実行機能名（処理名）：リレー制御応答処理
     */
    private static final String FUNCTION_NAME = "リレー制御応答処理";

    /**
     * 各処理の開始時に出力するログのメッセージIDです。
     */
    private static final String INFO_START = "LZ00106";

    /**
     * 各処理の終了時に出力するログのメッセージIDです。
     */
    private static final String INFO_END = "LZ00107";

    /**
     * 不正電文受信のメッセージIDです。
     */
    private static final String ERR_ABNORMAL_MSG_RECEIPT = "LZ00105";

    /**
     * 通信異常（接続異常）のメッセージＩＤです。
     */
    private static final String ERR_COMMUNICATION = "LZ00102";

    /**
     * 該当データなしのメッセージIDです。
     */
    private static final String ERR_NOTFOUND = "LZ00108";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
    .getMessageHandlingHelper(RelayCtrlReplyBC.class);

    /**
     * プログラム名です。
     */
    private static final String PG_NAME = "RelayCtrlReplyBC";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public RelayCtrlReplyBC() {

        this(null);
    }


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext 共有オブジェクト格納オブジェクト
     */
    public RelayCtrlReplyBC(BusinessComponentContext componentContext) {

        super(componentContext);
    }


    /**
     * <p>[概 要] 初期処理を行います。</p>
     * <p>[詳 細] 開始ログを出力します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 初期処理実行に失敗した場合
     * @throws EscapeBusinessComponentException 初期処理実行に失敗した場合
     */
    protected void init(BusinessComponentContext context)
    throws BusinessComponentException, EscapeBusinessComponentException {

        AbstractMureMessage req = (AbstractMureMessage) context
        .get(IEisMessage.RECEIVED_MESSAGE_KEY);

        // 開始ログ
        InformationLogHelper infoLogHelper = new InformationLogHelper();
        infoLogHelper.setExecutorName(FUNCTION_NAME);
        infoLogHelper.setUserId(req.getUserId());
        infoLogHelper.setMessageId(INFO_START);
        infoLogHelper.setMessageValues(new Object[]{FUNCTION_NAME});
        infoLogHelper.writeLog();
    }


    /**
     * <p>[概 要] 入力チェックを行います。</p>
     * <p>[詳 細] リレー制御応答電文の項目チェックを行います。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 入力チェック実行に失敗した場合
     * @throws EscapeBusinessComponentException 入力チェック実行に失敗した場合
     */
    protected void validate(BusinessComponentContext context)
    throws BusinessComponentException, EscapeBusinessComponentException {

        IValidatable receivedMessage = (IValidatable) context
                        .get(IEisMessage.RECEIVED_MESSAGE_KEY);

        if (!receivedMessage.isValid()) {
            // 不正電文の場合は処理異常ログを出力し処理終了
            writeErrorLogMsg(FUNCTION_NAME, ((RelayCtrlReplyMsgBO) receivedMessage).getUserId(),
                ERR_ABNORMAL_MSG_RECEIPT, null);
            throw new EscapeBusinessComponentException();
        }
    }


    /**
     * <p>[概 要] リレー制御依頼処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException リレー制御依頼処理に失敗した場合
     * @throws EscapeBusinessComponentException リレー制御依頼処理に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
    throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + "開始");
        }

        // リレー制御応答電文取得
        RelayCtrlReplyMsgBO recvBO = (RelayCtrlReplyMsgBO) context
                        .get(IEisMessage.RECEIVED_MESSAGE_KEY);
        if (MHH.isDebug()) {
            MHH.debug("リレー制御応答電文：" + recvBO.toString());
        }

        // リレー制御応答情報電文作成
        RelayCtrlReplyInfoMsgBO msgBO = new RelayCtrlReplyInfoMsgBO();

        try {

            // ＤＢコネクションの取得
            DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

            // リレー制御結果更新対象の特定
            List targetSpecify = selectRelayCtrlResultUpdTargetSpecify(conn, recvBO);

            // 該当データなしの場合
            if (targetSpecify.isEmpty()) {

                String centerDivId = recvBO.getCenterDivId().getValue();    // センタ接続装置IDを取得
                int reUaNo = recvBO.getReUaNo().getValue();                 // RE・UA 番号を取得

                // エラーログ出力
                String table = "E_XFER, E_SOTI, E_SEIGYO_REQ";
                StringBuffer key = new StringBuffer();
                key.append("A_CENTER_DIV_ID = ");
                key.append(centerDivId);
                key.append(", A_XFERUA_NO = ");
                key.append(reUaNo);
                key.append(", A_GENYOU_FLG = 1, A_CONTL_KBN = 1, A_IRAI_STS_CD = 1");
                // CWK2-0125 FC2 修正開始
//              writeErrorLogMsg(FUNCTION_NAME, recvBO.getUserId(), ERR_NOTFOUND, new Object[] {table, key.toString()});
                writeWarningLogMsg(
                        FUNCTION_NAME,
                        recvBO.getUserId(),
                        ERR_NOTFOUND,
                        new Object[] {table, key.toString()}
                        );
                // CWK2-0125 FC2 修正終了
                throw new EscapeBusinessComponentException();
            }

            // 一般設備遠隔制御結果の存在チェック
            List resultExist = selectGeneralEquipRemoteCtrlResult(conn, recvBO, targetSpecify);

            // 処理結果が存在ありの場合
            if (!resultExist.isEmpty()) {

                // 一般設備遠隔制御結果を更新する
                updateGeneralEquipRemoteCtrlResult(conn, recvBO, targetSpecify, resultExist);

            // 処理結果が存在なしの場合
            } else {

                // 一般設備遠隔制御結果を登録する
                insertGeneralEquipRemoteCtrlResult(conn, recvBO, targetSpecify);
            }

            // 制御依頼情報を完了更新する
            updateCtrlReqInfoComp(conn, recvBO, targetSpecify);

            // 返却電文の編集
            long seigyoGid =
                ((RelayCtrlResultUpdTargetSpecifyBO)targetSpecify.get(0)).getSeigyoGid();

            msgBO.setXferuaNo(new XferuaNo(recvBO.getReUaNo().getValue()));
            msgBO.setClockInfo(recvBO.getClockInfo());
            msgBO.setProcResult(ProcResult.NORMAL);
            msgBO.setErrCd(recvBO.getErrCd());
            msgBO.setRelayNo(recvBO.getRelayNo());
            msgBO.setSeigyoGid(new SeigyoGid(seigyoGid));

            // 東西 OPC 識別 CD は MURE/IMRE から受信した電文から (ヘルパーメソッド経由で)
            // 取得します。
            msgBO.setOpcSbtCd(recvBO.getOpcSbtCd());

            // 送信元機能 ID、送信元機能名には定数化した電文項目オブジェクトを設定します。
            msgBO.setSenderFunctionId(new SenderFunctionId(FUNCTION_ID));
            msgBO.setSenderFunctionName(new SenderFunctionName(FUNCTION_NAME));

            if (MHH.isDebug()) {
                MHH.debug("リレー制御応答情報電文：" + msgBO.toString());
            }

            // 業務サーバ返信処理用電文の編集
            MessageSendBO sendBO = new MessageSendBO();
            sendBO.setUserId(recvBO.getUserId());
            sendBO.setMessage(msgBO);

            // 業務サーバ返信処理用電文をコンテキストに設定する。
            context.put(MessageSendBO.PARAM_KEY, sendBO);

        } catch (SQLException e) {
            // データベース異常
            // ※ログは基盤で出力
            throw new BusinessComponentException(e.getMessage(), e);
        }

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + "終了");
        }
    }


    /**
     * <p>[概 要] 終了処理を行います。</p>
     * <p>[詳 細] 終了ログを出力します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 終了処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 終了処理の実行に失敗した場合
     */
    protected void fin(BusinessComponentContext context)
    throws BusinessComponentException, EscapeBusinessComponentException {

        AbstractMureMessage req = (AbstractMureMessage) context
                        .get(IEisMessage.RECEIVED_MESSAGE_KEY);

        // 終了ログ
        InformationLogHelper infoLogHelper = new InformationLogHelper();
        infoLogHelper.setExecutorName(FUNCTION_NAME);
        infoLogHelper.setUserId(req.getUserId());
        infoLogHelper.setMessageId(INFO_END);
        infoLogHelper.setMessageValues(new Object[] {FUNCTION_NAME});
        infoLogHelper.writeLog();
    }


    /**
     * <p>[概 要] リレー制御結果更新対象の特定を行います。</p>
     * <p>[詳 細] センタ接続装置IDとRE・UA番号から制御依頼を検索し装置を特定します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn ＤＢコネクション
     * @param recvBO リレー制御応答電文
     * @return リレー制御結果更新対象
     * @throws SQLException 終了処理の実行に失敗した場合
     */
    private List selectRelayCtrlResultUpdTargetSpecify(
            DBConnection conn,
            RelayCtrlReplyMsgBO recvBO)
    throws SQLException {

        // センタ接続装置ＩＤとRE・UA 番号から制御依頼を検索し装置を特定する。
        RelayCtrlResultUpdTargetSpecifyBO targetSpecifyBO = new RelayCtrlResultUpdTargetSpecifyBO();

        String centerDivId = recvBO.getCenterDivId().getValue();    // センタ接続装置IDを取得
        int reUaNo = recvBO.getReUaNo().getValue();                 // RE・UA 番号を取得

        targetSpecifyBO.setCenterDivId(centerDivId);
        targetSpecifyBO.setReUaNo(reUaNo);

        RelayCtrlResultUpdTargetSpecifyDAO targetSpecifyDAO =
                    new RelayCtrlResultUpdTargetSpecifyDAO(recvBO.getUserId());

        return (List) targetSpecifyDAO.select(conn, targetSpecifyBO);
    }


    /**
     * <p>[概 要] 一般設備遠隔制御結果の存在チェックを行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn ＤＢコネクション
     * @param recvBO リレー制御応答電文
     * @param targetSpecify リレー制御更新対象
     * @return 一般設備制御結果
     * @throws SQLException 終了処理の実行に失敗した場合
     */
    private List selectGeneralEquipRemoteCtrlResult(
            DBConnection conn,
            RelayCtrlReplyMsgBO recvBO,
            List targetSpecify)
    throws SQLException {

        // 一般設備遠隔制御結果の存在チェック
        GeneralEquipRemoteCtrlResultExistBO resultExistBO = new GeneralEquipRemoteCtrlResultExistBO();

        long enkseId =                                              // 遠隔制御設定ＩＤを取得
            ((RelayCtrlResultUpdTargetSpecifyBO)targetSpecify.get(0)).getEnkseId();

        resultExistBO.setEnkseId(enkseId);

        GeneralEquipRemoteCtrlResultExistDAO resultExistDAO =
                    new GeneralEquipRemoteCtrlResultExistDAO(recvBO.getUserId());

        return (List) resultExistDAO.select(conn, resultExistBO);
    }


    /**
     * <p>[概 要] 一般設備遠隔制御結果の更新を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn ＤＢコネクション
     * @param recvBO リレー制御応答電文
     * @param targetSpecify リレー制御更新対象
     * @param resultExist 一般設備遠隔制御結果
     * @return 更新件数
     * @throws SQLException 終了処理の実行に失敗した場合
     */
    private int updateGeneralEquipRemoteCtrlResult(
            DBConnection conn,
            RelayCtrlReplyMsgBO recvBO,
            List targetSpecify,
            List resultExist)
    throws SQLException {

        GeneralEquipRemoteCtrlResultUpdBO resultUpdBO = new GeneralEquipRemoteCtrlResultUpdBO();

        long enkseId =
            ((RelayCtrlResultUpdTargetSpecifyBO)targetSpecify.get(0)).getEnkseId();
        long ipanRemcontlId =                               // 一般設備遠隔制御結果ID
            ((GeneralEquipRemoteCtrlResultExistBO)resultExist.get(0)).getIpanRemcontlId();

        resultUpdBO.setIpanRemcontlId(ipanRemcontlId);
        resultUpdBO.setEnkseId(enkseId);
        resultUpdBO.setTime((recvBO.getClockInfo().toDBValue()));
        resultUpdBO.setErrorCd(recvBO.getErrCd().toDBValue());
        resultUpdBO.setRecUpdateId(FUNCTION_ID);

        GeneralEquipRemoteCtrlResultUpdDAO resultUpdDAO =
                new GeneralEquipRemoteCtrlResultUpdDAO(recvBO.getUserId());

        return resultUpdDAO.update(conn, resultUpdBO, true);

    }


    /**
     * <p>[概 要] 一般設備遠隔制御結果の登録を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn ＤＢコネクション
     * @param recvBO リレー制御応答電文
     * @param targetSpecify リレー制御更新対象
     * @return 登録件数
     * @throws SQLException 終了処理の実行に失敗した場合
     */
    private int insertGeneralEquipRemoteCtrlResult(
            DBConnection conn,
            RelayCtrlReplyMsgBO recvBO,
            List targetSpecify)
    throws SQLException {

        // 一般設備遠隔制御結果を登録する
        GeneralEquipRemoteCtrlResultEntryBO resultEntryBO = new GeneralEquipRemoteCtrlResultEntryBO();

        long enkseId =
            ((RelayCtrlResultUpdTargetSpecifyBO)targetSpecify.get(0)).getEnkseId();
        long ipanRemcontlId =
            OracleSequenceGenerator.nextLongValue(conn, "A_IPAN_REMCONTL_ID_SEQ");

        resultEntryBO.setIpanRemcontlId(ipanRemcontlId);
        resultEntryBO.setTime(recvBO.getClockInfo().toDBValue());
        resultEntryBO.setErrorCd(recvBO.getErrCd().toDBValue());
        resultEntryBO.setEnkseId(enkseId);
        resultEntryBO.setRecUpdateId(FUNCTION_ID);

        GeneralEquipRemoteCtrlResultEntryDAO resultEntryDAO =
                new GeneralEquipRemoteCtrlResultEntryDAO(recvBO.getUserId());

        return resultEntryDAO.insert(conn, resultEntryBO);
    }


    /**
     * <p>[概 要] 制御依頼情報へ結果の更新を行います。</p>
     * <p>[詳 細] 制御依頼情報の状態種別フラグを完了へ更新します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn ＤＢコネクション
     * @param recvBO リレー制御応答電文
     * @param targetSpecify リレー制御更新対象
     * @return 更新件数
     * @throws SQLException 終了処理の実行に失敗した場合
     */
    private int updateCtrlReqInfoComp(
            DBConnection conn,
            RelayCtrlReplyMsgBO recvBO,
            List targetSpecify)
    throws SQLException {

        CtrlReqInfoCompUpdBO ctrlUpdBO = new CtrlReqInfoCompUpdBO();

        RelayCtrlResultUpdTargetSpecifyBO targetBO =
            (RelayCtrlResultUpdTargetSpecifyBO)targetSpecify.get(0);
        String seigyoMdt = targetBO.getSeigyoMdt();
        long seigyoGid = targetBO.getSeigyoGid();

        ctrlUpdBO.setSeigyoMdt(seigyoMdt);
        ctrlUpdBO.setSeigyoGid(seigyoGid);
        ctrlUpdBO.setRecUpdateId(FUNCTION_ID);

        CtrlReqInfoCompUpdDAO ctrlUpdDAO =
                new CtrlReqInfoCompUpdDAO(recvBO.getUserId());

        return ctrlUpdDAO.update(conn, ctrlUpdBO, true);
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
     * <p>[概 要] エラーログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param functionName 実行機能名
     * @param userId ユーザID
     * @param msgCode メッセージコード
     * @param msgValue メッセージ
     */
    private static void writeErrorLogMsg(String functionName, String userId, String msgCode, Object[] msgValue) {

        ErrorLogHelper logHelper = new ErrorLogHelper();
        logHelper.setExecutorName(functionName);
        logHelper.setUserId(userId);
        logHelper.setMessageId(msgCode);
        logHelper.setMessageValues(msgValue);
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] エラーログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] CWK2-0125 FC2 対応により追加。</p>
     * @param functionName 実行機能名
     * @param userId ユーザID
     * @param msgCode メッセージコード
     * @param msgValue メッセージ
     */
    private static void writeWarningLogMsg(String functionName, String userId, String msgCode, Object[] msgValue) {

        WarningLogHelper logHelper = new WarningLogHelper();
        logHelper.setExecutorName(functionName);
        logHelper.setUserId(userId);
        logHelper.setMessageId(msgCode);
        logHelper.setMessageValues(msgValue);
        logHelper.writeLog();
    }
}

/*
 * $Log: RelayCtrlReplyBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
