package jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.msgctrl.substrttrbl;

import java.sql.SQLException;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.message.eis.IEisListItem;
import jp.co.ntt_f.ops.base.message.eis.IEisMessage;
import jp.co.ntt_f.ops.base.message.eis.IValidatable;
import jp.co.ntt_f.ops.base.message.eis.items.node.EisMessageId;
import jp.co.ntt_f.ops.base.message.eis.items.node.SenderFunctionId;
import jp.co.ntt_f.ops.base.message.eis.items.node.SenderFunctionName;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.bizcomponent.data.RgltStateConstants;
import jp.co.ntt_f.ops.common.constants.RgltStateProcessDivConstants;
import jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.common.AbstractMonitorMediationBC;
import jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.common.util.RgltStateCheckBC;
import jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.common.util.RgltStateCheckBO;
import jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.monitorcomm.MsgSendReqBC;
import jp.co.ntt_f.ops.mediation.common.constants.FunctionConstants;
import jp.co.ntt_f.ops.mediation.common.constants.MessageIdConstants;
import jp.co.ntt_f.ops.mediation.common.constants.SendMessageKeyConstants;
import jp.co.ntt_f.ops.message.eis.mure.SubstrtTrblInitInfoBO;
import jp.co.ntt_f.ops.message.eis.node.MsgAlarmInfoBO;
import jp.co.ntt_f.ops.message.eis.node.group.AlarmInfoList;
import jp.co.ntt_f.ops.message.eis.node.group.SubstrtTrblAlarmInfoBO;
import jp.co.ntt_f.ops.message.eis.node.items.HeHuFlg;
import jp.co.ntt_f.ops.message.eis.node.items.KeihodtSbt;
import jp.co.ntt_f.ops.message.eis.node.items.MsgKind;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.ntt_f.ops.message.eis.mure.items.TrblContents;

/**
 * <p>[概 要] 基板異常初期情報編集処理クラスです。</p>
 * <p>[詳 細] ＭＵＲＥ／ＩＭＲＥから基板異常初期電文を受信し、名称やコードに変換後、
 *            警報分析機能へ送信する。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鈴木 大介
 */
final class SubstrtTrblInitEditBC extends AbstractMonitorMediationBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SubstrtTrblInitEditBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(SubstrtTrblInitEditBC.class);

    /**
     * 異常内容種別数です。
     */
    private static final short MAX_TRBL_CNT = 17;

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public SubstrtTrblInitEditBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "基板異常初期情報編集処理";

    /**
     * <p>[概 要] 入力チェックを行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 必要に応じて実装して下さい。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 入力チェック実行に失敗した場合
     * @throws EscapeBusinessComponentException 入力チェック実行に失敗した場合
     */
    protected void validate(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {
        // BOの作成
        IValidatable receivedMessage = (IValidatable)context.get(IEisMessage.RECEIVED_MESSAGE_KEY);

        // 電文の妥当性チェックを行う。
        if (!receivedMessage.isValid()) {

            writeMsgValidLog();
            throw new EscapeBusinessComponentException();
        }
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

        int i;  // ループカウンタです。
        int j;  // ループカウンタです。
        boolean[] makeMsgFlg;     // 電文作成フラグ配列です。

        /**
         * 初期設定
         */
        // 電文作成フラグの初期化
        makeMsgFlg = new boolean[MAX_TRBL_CNT];
        for (i = 0; i < MAX_TRBL_CNT; i++) {
            makeMsgFlg[i] = false;
        }
        // 異常内容の初期設定
        TrblContents[] trbl = new TrblContents[MAX_TRBL_CNT];

        trbl[0] = TrblContents.DATA_MEMORY_BASE_ERROR;
        trbl[1] = TrblContents.I_O_BASE_ERROR;
        trbl[2] = TrblContents.LAN_EQUIP_BASE_ERROR;
        trbl[3] = TrblContents.INFO_TRANS_CTRL_BASE_ERROR;
        trbl[4] = TrblContents.RS422_CTRL_BASE_ERROR;
        trbl[5] = TrblContents.COMM_CTRL_BASE_ERROR;
        trbl[6] = TrblContents.COMM_CONNECT_BASE_ERROR;
        trbl[7] = TrblContents.GRAND_MEAS_PROC_BASE_ERROR;
        trbl[8] = TrblContents.GRAND_INPUT_BASE_ERROR;
        trbl[9] = TrblContents.MEAS_INPUT_BASE_ERROR;
        trbl[10] = TrblContents.TIME_SETUP_RANGE_ERROR;
        trbl[11] = TrblContents.TIME_SETUP_RANGE_GET_ERROR;
        trbl[12] = TrblContents.TIME_IC_WRITE_ERROR;
        trbl[13] = TrblContents.OLD_MANAGE_AREA;
        trbl[14] = TrblContents.MANAGE_AREA_UPD_ERROR;
        trbl[15] = TrblContents.INIT_DATA_GET_TIMEOUT;
        trbl[16] = TrblContents.PROGRUM_ERROR;

        // 基板異常通知電文のBOを作成します。
        SubstrtTrblInitInfoBO receivedMessage = (SubstrtTrblInitInfoBO)context.get(IEisMessage.RECEIVED_MESSAGE_KEY);

        // ＮＧ応答電文受信時はログを出力し処理終了
        if (receivedMessage.getProcResult().isAbnormal()) {
            if (MHH.isDebug()) {
                MHH.debug("ＮＧ応答電文を受信しました(エラーコード：" + receivedMessage.getErrCode().getValue() + ")");
                MHH.debug(FunctionConstants.SUBSTRT_NM + "を終了します。");
            }
            throw new EscapeBusinessComponentException();
        }

        // 2. センタ接続装置配下のREが「業務規制中」かをチェックする
        try {
            // 2.1 センタ接続装置配下のRE情報を取得する
            if (MHH.isDebug()) {
                MHH.debug("■センタ接続装置配下RE情報取得");
            }
            DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);
            FlwREInfoSelectDAO flwDao = new FlwREInfoSelectDAO(receivedMessage.getUserId());
            List flwLst = (List)flwDao.select(conn, receivedMessage);
            // 2.2 取得したRE情報数分処理を繰り返す
            for (int k = 0; flwLst.size() > k; k++) {
                // 2.2.1 業務規制状態チェック処理を呼び出す
                // 業務規制状態チェック処理パラメータ編集
                if (MHH.isDebug()) {
                    MHH.debug("■業務規制状態チェック処理パラメータ編集");
                }
                RgltStateCheckBO rgltBo = new RgltStateCheckBO();
                rgltBo.setProcessDiv(RgltStateProcessDivConstants.RE);                 // RE
                rgltBo.setCenterDivId(receivedMessage.getCenterDivId().getValue());    // センタ接続装置ID
                rgltBo.setXferuaNo(((Short)flwLst.get(k)).shortValue());               // RE・UA番号
                rgltBo.setTushinHostNm(null);                                          // ホスト名称
                context.put(RgltStateCheckBO.RGLTSTATE_MESSAGE_KEY, rgltBo);
                if (MHH.isDebug()) {
                    MHH.debug("□業務規制状態チェック条件BO：" + rgltBo.toString());
                    MHH.debug("■業務規制状態チェック処理呼び出し");
                }
                new RgltStateCheckBC(context).action();
                rgltBo = (RgltStateCheckBO)context.get(RgltStateCheckBO.RGLTSTATE_MESSAGE_KEY);
                if (MHH.isDebug()) {
                    MHH.debug("□業務規制状態チェック結果BO：" + rgltBo.toString());
                }
                // 2.2.2 チェック結果が「電文破棄対象」の場合
                if (rgltBo.getRgltState() == RgltStateConstants.REGULATION) {
                    // 2.2.2.1 処理を終了する
                    if (MHH.isDebug()) {
                        MHH.debug("◆業務規制中のREが存在する為、処理終了");
                    }
                    return;
                }
            }
        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }

        // センタ接続情報検索用BOの作成
        SubstrtTrblEquipSelectBO substrtTrblEquipSelectBO = new SubstrtTrblEquipSelectBO();
        // 基板異常情報検索用BOの作成
        SubstrtTrblSelectBO substrtTrblSelectBO = new SubstrtTrblSelectBO();

        // センタ接続装置情報に共通情報を設定します。
        substrtTrblEquipSelectBO.setMsgKind(MsgKind.SUBSTRT_TRBL_KIND);            // 電文種別「105：基板異常」固定で設定します。
        substrtTrblEquipSelectBO.setProcResult(receivedMessage.getProcResult());   // 処理結果に電文の処理結果を設定します。
        substrtTrblEquipSelectBO.setErrCd(receivedMessage.getErrCode());           // エラーコードに電文のエラーコードを設定します。
        substrtTrblEquipSelectBO.setCenterDivId(receivedMessage.getCenterDivId()); // センタ接続装置ＩＤに電文のセンタ接続装置ＩＤを設定します。
        substrtTrblEquipSelectBO.setKeihodtSbt(KeihodtSbt.INIT);                   // 警報日時識別は「０：初期電文」固定で設定します。
        substrtTrblEquipSelectBO.setHeHuFlg(HeHuFlg.GEN);                          // 受信電文処理時、発生復旧フラグは「２：発生」固定で設定します。

        context.put(SubstrtTrblEquipSelectBO.MESSAGE_KEY, substrtTrblEquipSelectBO);
        context.put(SubstrtTrblSelectBO.MESSAGE_KEY, substrtTrblSelectBO);

        // 異常内容のリストを取得
        IEisListItem substrtInfoList = receivedMessage.getTrblContentsList();

        // 警報情報（基板異常）の格納リストを作成します。
        AlarmInfoList alarmInfoList = new AlarmInfoList();

        /**
         * 受信したの異常内容電文作成
         */
        // 受信した電文の異常内容数 繰り返す
        for (i = 0; i < substrtInfoList.size(); i++) {
            // 電文より異常内容を取得します。
            TrblContents item = (TrblContents)substrtInfoList.get(i);
            // 取得した異常内容を基板異常情報に格納します。
            substrtTrblSelectBO.setKibanCd(item.getValue());

            // 警報情報（基板異常）生成を行います。
            SubstrtTrblAlarmInfoBC selectBC = new SubstrtTrblAlarmInfoBC(context);
            selectBC.action();

            // 警報情報（基板異常）をリストに格納します。
            if ((SubstrtTrblAlarmInfoBO)context.get(SubstrtTrblAlarmInfoBC.SUBSTRT_MSG_KEY) != null) {
                alarmInfoList.add((SubstrtTrblAlarmInfoBO)context.get(SubstrtTrblAlarmInfoBC.SUBSTRT_MSG_KEY));
                context.put(SubstrtTrblAlarmInfoBC.SUBSTRT_MSG_KEY, null);
            }

            // 電文作成フラグに作成済(true)を格納
            for (j = 0; j < MAX_TRBL_CNT; j++) {
                if (trbl[j].getValue() == item.getValue()) {
                    makeMsgFlg[j] = true;
                    break;
                }
            }
        }

        /**
         * 未受信の異常内容電文作成
         */
        substrtTrblEquipSelectBO.setHeHuFlg(HeHuFlg.NULL);  // 未受信の異常内容電文作成時、発生復旧フラグは「NULL：初期値」固定で設定します。

        // 異常内容種別数 繰り返す
        for (i = 0; i < MAX_TRBL_CNT; i++) {
            // 電文作成フラグが「False：未作成」の異常内容のみ処理を行います。
            if (!makeMsgFlg[i]) {
                // 対象の異常内容を基板異常情報に格納します。
                substrtTrblSelectBO.setKibanCd(trbl[i].getValue());

                // 警報情報（基板異常）生成を行います。
                SubstrtTrblAlarmInfoBC selectBC = new SubstrtTrblAlarmInfoBC(context);
                selectBC.action();

                // 警報情報（基板異常）をリストに格納します。
                if ((SubstrtTrblAlarmInfoBO)context.get(SubstrtTrblAlarmInfoBC.SUBSTRT_MSG_KEY) != null) {
                    alarmInfoList.add((SubstrtTrblAlarmInfoBO)context.get(SubstrtTrblAlarmInfoBC.SUBSTRT_MSG_KEY));
                    context.put(SubstrtTrblAlarmInfoBC.SUBSTRT_MSG_KEY, null);
                }
            }
        }

        // 警報電文生成を行います
        MsgAlarmInfoBO msgAlarmInfo = new MsgAlarmInfoBO();

        msgAlarmInfo.setMsgKind(MsgKind.SUBSTRT_TRBL_KIND);         // 電文種別を設定します。
        msgAlarmInfo.setClockInfo(receivedMessage.getClockInfo());  // 時計情報を設定します。

        if ((alarmInfoList != null) && (alarmInfoList.size() > 0)) {
            msgAlarmInfo.setAlarmInfoList(alarmInfoList); // 警報情報リストを警報電文に格納します。

            // 電文共通ヘッダの設定です。
            msgAlarmInfo.setEisMessageId(new EisMessageId(MessageIdConstants.SUBSTRT));   // 電文IDを設定します。
            msgAlarmInfo.setOpcSbtCd(receivedMessage.getOpcSbtCd());                      // 東西OPC識別CDを設定します。
            msgAlarmInfo.setSenderFunctionName(new SenderFunctionName(FunctionConstants.SUBSTRT_NM));  // 送信元機能名を設定します。
            msgAlarmInfo.setSenderFunctionId(new SenderFunctionId(FunctionConstants.SUBSTRT_ID));      // 送信元機能ＩＤ

            // 電文送信依頼を行います。
            context.put(SendMessageKeyConstants.SEND_MSG_KEY, msgAlarmInfo);
            IBusinessComponent msgSendReqBC = new MsgSendReqBC(context);
            msgSendReqBC.action();

            if (MHH.isDebug()) {
                MHH.debug(msgAlarmInfo.toString());
            }
        } else {
            writeNoAlarmInfoLog();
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

}

/*
 * $Log: SubstrtTrblInitEditBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
