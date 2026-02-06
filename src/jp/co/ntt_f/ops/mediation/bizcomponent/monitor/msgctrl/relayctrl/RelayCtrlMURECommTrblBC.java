package jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.relayctrl;

import java.sql.SQLException;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.eis.AbstractNodeMessage;
import jp.co.ntt_f.ops.base.message.eis.IEisMessage;
import jp.co.ntt_f.ops.base.message.eis.items.node.SenderFunctionId;
import jp.co.ntt_f.ops.base.message.eis.items.node.SenderFunctionName;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.OracleSequenceGenerator;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.SotiIfCdConstants;
import jp.co.ntt_f.ops.mediation.bizcomponent.base.AbstractMediationBusinessComponent;
import jp.co.ntt_f.ops.mediation.common.bizcomponent.util.MessageSendBO;
import jp.co.ntt_f.ops.message.eis.common.items.ClockInfo;
import jp.co.ntt_f.ops.message.eis.common.items.ErrCd;
import jp.co.ntt_f.ops.message.eis.common.items.ProcResult;
import jp.co.ntt_f.ops.message.eis.common.items.RelayNo;
import jp.co.ntt_f.ops.message.eis.common.items.ShoriNo;
import jp.co.ntt_f.ops.message.eis.node.MureCommTrblNoticeBO;
import jp.co.ntt_f.ops.message.eis.node.RelayCtrlReplyInfoMsgBO;
import jp.co.ntt_f.ops.message.eis.node.items.HeHuFlg;
import jp.co.ntt_f.ops.message.eis.node.items.SeigyoGid;
import jp.co.ntt_f.ops.message.eis.node.items.XferuaNo;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] ＭＵＲＥ通信異常処理ビジネスコンポーネントです。</p>
 * <p>[詳 細] ＭＵＲＥ通信異常処理を実行します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 原口 雅則
 */
public final class RelayCtrlMURECommTrblBC extends AbstractMediationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RelayCtrlMURECommTrblBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 機能IDです。
     */
    private static final String FUNCTION_ID = "A1860";

    /**
     * 実行機能名（処理名）：ＭＵＲＥ通信異常処理
     */
    private static final String FUNCTION_NAME = "ＭＵＲＥ通信異常処理";

    /**
     * 各処理の開始時に出力するログのメッセージIDです。
     */
    private static final String INFO_START = "LZ00106";

    /**
     * 各処理の終了時に出力するログのメッセージIDです。
     */
    private static final String INFO_END = "LZ00107";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
    .getMessageHandlingHelper(RelayCtrlMURECommTrblBC.class);

    /**
     * プログラム名です。
     */
    private static final String PG_NAME = "MURECommTrblBC";


    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public RelayCtrlMURECommTrblBC() {

        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext 共有オブジェクト格納オブジェクト
     */
    public RelayCtrlMURECommTrblBC(BusinessComponentContext componentContext) {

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

        AbstractNodeMessage req = (AbstractNodeMessage) context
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
     * <p>[概 要] ＭＵＲＥ通信異常処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException ＭＵＲＥ通信異常処理に失敗した場合
     * @throws EscapeBusinessComponentException ＭＵＲＥ通信異常処理に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
    throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + "開始");
        }

        // ＭＵＲＥ通信異常通知電文
        MureCommTrblNoticeBO recvBO = (MureCommTrblNoticeBO) context
                        .get(IEisMessage.RECEIVED_MESSAGE_KEY);
        if (MHH.isDebug()) {
            MHH.debug("ＭＵＲＥ通信異常通知電文：" + recvBO.toString());
        }

        try {

            // 発生・復旧フラグを取得する。
            HeHuFlg heHuFlg = null;
            if ((recvBO.getMessageId()).equals((MureCommTrblNoticeBO.MESSAGE_ID).getValue())) {

                heHuFlg = recvBO.getHeHuFlg();

                // 発生・復旧フラグが"復旧"の場合
                if (heHuFlg.isRest()) {

                    // MURE通信異常回復のときは何もしない。
                    if (MHH.isDebug()) {
                        MHH.debug(FUNCTION_NAME + "終了");
                    }
                    return;
                }
            } else {
                // SNMP通信異常のときは何もしない。
                if (MHH.isDebug()) {
                    MHH.debug(FUNCTION_NAME + "終了");
                }
                return;
            }

            // ＤＢコネクションの取得
            DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

            // 受信結果から更新対象情報を特定する
            List targetInfo = selectCommTrblSetupTargetInfo(conn, recvBO);

            int sotiIfCd;
            CommTrblSetupTargetInfoGetBO target = null;

            // 取得した更新対象分処理をする。
            // 更新対象情報がデータなしの場合、処理を終了する。
            for (int i = 0; i < targetInfo.size(); i++) {

                target = (CommTrblSetupTargetInfoGetBO)targetInfo.get(i);

                // 監視装置・設備I/F種別が "SNMP装置" の場合、処理を終了する。
                sotiIfCd = target.getSotiIfCd();
                if (sotiIfCd == SotiIfCdConstants.SNMP) {
                    continue;
                }

                // 一般設備遠隔制御結果に「通信異常」を格納する。
                insertGeneralEquipRemoteCtrlResultCommTrbl(conn, recvBO, target);

                // 取得情報を制御依頼情報から削除（完了）する
                updateCtrlReqInfoComp(conn, recvBO, target);
            }

            // 監視装置・設備I/F種別が "SNMP装置" の場合、応答電文を編集する。
            if (target != null && target.getSotiIfCd() != SotiIfCdConstants.SNMP) {
                // 応答電文を編集する
                RelayCtrlReplyInfoMsgBO msgBO = new RelayCtrlReplyInfoMsgBO();

                msgBO.setXferuaNo(new XferuaNo((short)target.getReUaNo()));
                msgBO.setClockInfo(new ClockInfo());
                msgBO.setProcResult(ProcResult.NORMAL);
                msgBO.setErrCd(ErrCd.NORMAL);
                msgBO.setRelayNo(new RelayNo(new ShoriNo(target.getShoriNo()).getValue()));
                msgBO.setSeigyoGid(new SeigyoGid(target.getSeigyoGid()));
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
            }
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

        AbstractNodeMessage req = (AbstractNodeMessage) context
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
     * <p>[概 要] 通信異常設定対象の特定を行います。</p>
     * <p>[詳 細] センタ接続装置IDから制御依頼を検索し装置を特定します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn ＤＢコネクション
     * @param recvBO ＭＵＲＥ通信異常通知電文
     * @return 通信異常設定対象
     * @throws SQLException 終了処理の実行に失敗した場合
     */
    private List selectCommTrblSetupTargetInfo(
            DBConnection conn,
            MureCommTrblNoticeBO recvBO)
    throws SQLException {

        // センタ接続装置ＩＤから制御依頼を検索し装置を特定する。
        CommTrblSetupTargetInfoGetBO targetInfoBO = new CommTrblSetupTargetInfoGetBO();

        String centerDivId = recvBO.getCenterDivId().getValue();    // センタ接続装置IDを取得

        targetInfoBO.setCenterDivId(centerDivId);

        CommTrblSetupTargetInfoGetDAO targetInfoDAO =
                    new CommTrblSetupTargetInfoGetDAO(recvBO.getUserId());

        return (List) targetInfoDAO.select(conn, targetInfoBO);
    }


    /**
     * <p>[概 要] 一般設備遠隔制御結果に通信異常を登録します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn ＤＢコネクション
     * @param recvBO ＭＵＲＥ通信異常通知電文
     * @param targetInfo 通信異常設定対象
     * @return 登録件数
     * @throws SQLException 終了処理の実行に失敗した場合
     */
    private int insertGeneralEquipRemoteCtrlResultCommTrbl(
            DBConnection conn,
            MureCommTrblNoticeBO recvBO,
            CommTrblSetupTargetInfoGetBO targetInfo)
    throws SQLException {

        GeneralEquipRemoteCtrlResultCommTrblEntryBO commTrblBO = new GeneralEquipRemoteCtrlResultCommTrblEntryBO();

        long enkseId = targetInfo.getEnkseId();
        long ipanRemcontlId =
            OracleSequenceGenerator.nextLongValue(conn, "A_IPAN_REMCONTL_ID_SEQ");

        commTrblBO.setIpanRemcontlId(ipanRemcontlId);
        commTrblBO.setEnkseId(enkseId);
        commTrblBO.setRecUpdateId(FUNCTION_ID);

        GeneralEquipRemoteCtrlResultCommTrblEntryDAO commTrblDAO =
                new GeneralEquipRemoteCtrlResultCommTrblEntryDAO(recvBO.getUserId());

        return commTrblDAO.insert(conn, commTrblBO);
    }

    /**
     * <p>[概 要] 制御依頼情報へ結果の更新を行います。</p>
     * <p>[詳 細] 制御依頼情報の状態種別フラグを完了へ更新します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn ＤＢコネクション
     * @param recvBO ＭＵＲＥ通信異常通知電文
     * @param  targetInfo 通信異常設定対象
     * @return 更新件数
     * @throws SQLException 終了処理の実行に失敗した場合
     */
    private int updateCtrlReqInfoComp(
            DBConnection conn,
            MureCommTrblNoticeBO recvBO,
            CommTrblSetupTargetInfoGetBO targetInfo)
    throws SQLException {

        CtrlReqInfoCompUpdBO ctrlUpdBO = new CtrlReqInfoCompUpdBO();
        ctrlUpdBO.setSeigyoGid(targetInfo.getSeigyoGid());
        ctrlUpdBO.setSeigyoMdt(targetInfo.getSeigyoMdt());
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
}

/*
 * $Log: RelayCtrlMURECommTrblBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
