package jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.msgctrl.substrttrbl;

import java.sql.SQLException;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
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
import jp.co.ntt_f.ops.message.eis.mure.SubstrtTrblNoticeBO;
import jp.co.ntt_f.ops.message.eis.node.MsgAlarmInfoBO;
import jp.co.ntt_f.ops.message.eis.node.group.AlarmInfoList;
import jp.co.ntt_f.ops.message.eis.node.group.SubstrtTrblAlarmInfoBO;
import jp.co.ntt_f.ops.message.eis.node.items.MsgKind;
import jp.co.ntt_f.ops.message.eis.node.items.HeHuFlg;
import jp.co.ntt_f.ops.message.eis.node.items.KeihodtSbt;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 基板異常変化情報編集処理クラスです。</p>
 * <p>[詳 細] ＭＵＲＥ／ＩＭＲＥから基板異常変化電文を受信し、名称やコードに変換後、
 *            警報分析機能へ送信する。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鈴木 大介
 */
final class SubstrtTrblChgEditBC extends AbstractMonitorMediationBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SubstrtTrblChgEditBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(SubstrtTrblChgEditBC.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public SubstrtTrblChgEditBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "基板異常変化情報編集処理";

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

        // 基板異常通知電文のBOを作成します。
        SubstrtTrblNoticeBO receivedMessage = (SubstrtTrblNoticeBO)context.get(IEisMessage.RECEIVED_MESSAGE_KEY);

        // 2. センタ接続装置配下のREが「業務規制中」かをチェックする
        try {
            // 2.1 センタ接続装置配下のRE情報を取得する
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

        // センタ接続装置情報に初期情報を設定します。
        SubstrtTrblEquipSelectBO substrtTrblEquipSelectBO = new SubstrtTrblEquipSelectBO();
        substrtTrblEquipSelectBO.setMsgKind(MsgKind.SUBSTRT_TRBL_KIND);               // 電文種別「105：基板異常」固定で設定します。
        substrtTrblEquipSelectBO.setHeHuFlg(HeHuFlg.GEN);                             // 発生復旧フラグは「２：発生」固定で設定します。
        substrtTrblEquipSelectBO.setProcResult(receivedMessage.getProcResult());      // 処理結果に電文の処理結果を設定します。
        substrtTrblEquipSelectBO.setErrCd(receivedMessage.getErrCode());              // エラーコードに電文のエラーコードを設定します。
        substrtTrblEquipSelectBO.setCenterDivId(receivedMessage.getCenterDivId());    // センタ接続装置ＩＤに電文のセンタ接続装置ＩＤを設定します。
        substrtTrblEquipSelectBO.setKeihodtSbt(KeihodtSbt.CHG);                       // 警報日時識別は「１：変化電文」固定で設定します。

        context.put(SubstrtTrblEquipSelectBO.MESSAGE_KEY, substrtTrblEquipSelectBO);

        // 基板異常情報に初期情報を設定します。
        SubstrtTrblSelectBO substrtTrblSelectBO = new SubstrtTrblSelectBO();
        substrtTrblSelectBO.setKibanCd(receivedMessage.getTrblContents().getValue());

        context.put(SubstrtTrblSelectBO.MESSAGE_KEY, substrtTrblSelectBO);

        // 警報情報（基板異常）生成を行います。
        SubstrtTrblAlarmInfoBC selectBC = new SubstrtTrblAlarmInfoBC(context);
        selectBC.action();

        // 警報情報（基板異常）をリストに格納します。
        AlarmInfoList alarmInfoList = new AlarmInfoList();
        if ((SubstrtTrblAlarmInfoBO)context.get(SubstrtTrblAlarmInfoBC.SUBSTRT_MSG_KEY) != null) {
            alarmInfoList.add((SubstrtTrblAlarmInfoBO)context.get(SubstrtTrblAlarmInfoBC.SUBSTRT_MSG_KEY));
            context.put(SubstrtTrblAlarmInfoBC.SUBSTRT_MSG_KEY, null);
        }

        if ((alarmInfoList != null) && (alarmInfoList.size() > 0)) {
            // 警報電文生成
            MsgAlarmInfoBO msgAlarmInfo = new MsgAlarmInfoBO();

            msgAlarmInfo.setMsgKind(MsgKind.SUBSTRT_TRBL_KIND);         // 電文種別を設定します。
            msgAlarmInfo.setClockInfo(receivedMessage.getClockInfo());  // 時計情報を設定します。

            msgAlarmInfo.setAlarmInfoList(alarmInfoList); // 警報情報リスト
            // 電文共通ヘッダの設定
            msgAlarmInfo.setEisMessageId(new EisMessageId(MessageIdConstants.SUBSTRT));                // 電文ＩＤ
            msgAlarmInfo.setOpcSbtCd(receivedMessage.getOpcSbtCd());                                   // 東西ＯＰＣ識別ＣＤ
            msgAlarmInfo.setSenderFunctionName(new SenderFunctionName(FunctionConstants.SUBSTRT_NM));  // 送信元機能名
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
 * $Log: SubstrtTrblChgEditBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
