package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.alarmanalyze.equipstat;

import java.util.Iterator;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.MessageKindConstants;
import jp.co.ntt_f.ops.message.cs.common.AlarmBO;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.alarmanalyze.publishcomm.MsgSendReqPublishingBC;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.alarmpublishing.changemonitoralarm.ChangeMonitorAlarmBC;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.common.AbstractMonitorMonitoringBC;
import jp.co.ntt_f.ops.monitoring.common.constants.FunctionConstants;
import jp.co.ntt_f.ops.monitoring.common.constants.MonitoringMsgKeyConstants;
import jp.co.ntt_f.ops.monitoring.common.constants.SendMessageKeyConstants;
import jp.co.ntt_f.ops.monitoring.common.message.AlarmStatChgBO;
import jp.co.ntt_f.ops.monitoring.common.message.EditMsgAlarmInfoBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 設備状態更新処理を実行します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2007/11/22 v3_1-43 変更</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 島田 文男
 * @author 2007/11/22 宮澤 宇寛 v3_1-43 変更
 */
public final class EquipStatUpdBC extends AbstractMonitorMonitoringBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EquipStatUpdBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 設備状態変化通知電文を受け渡すためのキーです。
     */
    static final String EQUIP_STAT_CHG_MSG_KEY = "EQUIP_STAT_CHG_MSG_KEY";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(EquipStatUpdBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "設備状態管理機能";


    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public EquipStatUpdBC(BusinessComponentContext context) {
        super(context);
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
     * <p>[概 要] コンポーネントのメイン処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
            throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + " 開始");
        }


        // コンテキストから警報情報電文を取り出します。
        EditMsgAlarmInfoBO msg
            = (EditMsgAlarmInfoBO)context.get(MonitoringMsgKeyConstants.EDIT_ALARM_MSG_KEY);

        if (MHH.isDebug()) {
            MHH.debug("設備状態管理機能受信電文: " + msg.toString());
        }

        // 空の設備状態変化通知電文をコンテキストにセットします。
        AlarmStatChgBO statChgMsg = new AlarmStatChgBO();
        context.put(EQUIP_STAT_CHG_MSG_KEY, statChgMsg);


        // 子処理を実行していきます。
        IBusinessComponent bc = null;

        // RE試験判定処理
        bc = new RETestJudgeBC(context);
        bc.action();

        // 装置試験判定処理
        bc = new EquipTestJudgeBC(context);
        bc.action();

        // 運転状態更新処理
        bc = new EquipOpeStatUpdBC(context);
        bc.action();

        // M系異常状態変化処理
        bc = new MainTrblStatChgBC(context);
        bc.action();

        //v3_1-43 追加開始
        //B系異常状態変化処理
        bc = new BkupStatChgBC(context);
        bc.action();
        //v3_1-43 追加終了

        // 子処理にて状態変化電文がつくられていた場合: 配信SVに送信依頼します。
        if (!statChgMsg.getAlarmStatChgList().isEmpty()) {
            requestMsgSend(context);
        }


        if (MHH.isDebug()) {
            MHH.debug("設備状態管理機能終了時電文: " + msg.toString());
            MHH.debug(FUNCTION_NAME + " 終了");
        }
    }

    /**
     * <p>[概 要] 設備状態変化通知電文を生成して、配信SVへ送信依頼します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    private void requestMsgSend(
            BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        // 処理を委譲するビジネスコンポーネントです。
        IBusinessComponent bc;
        // コンテキストから設備状態変化通知電文を取り出します。
        AlarmStatChgBO statChgMsg = (AlarmStatChgBO)context.get(EQUIP_STAT_CHG_MSG_KEY);


        // 電文の共通項目をセットします。
        EditMsgAlarmInfoBO msg
            = (EditMsgAlarmInfoBO)context.get(MonitoringMsgKeyConstants.EDIT_ALARM_MSG_KEY);
        statChgMsg.setOpcSbtCd(msg.getOpcSbtCd());      // 東西OPC識別CD(警報情報電文より取得)
        statChgMsg.setMessageKind(MessageKindConstants.STATUS_CHG);  // 電文種別 = "状態変化"

        // 状態変化電文をセットしているキーを付け替えて、監視配信間電文変換機能を実行します。
        context.put(MonitoringMsgKeyConstants.STAT_CHG_MSG_KEY, statChgMsg);
        context.put(EQUIP_STAT_CHG_MSG_KEY, null);   // いちおうnullクリア

        bc = new ChangeMonitorAlarmBC(context);
        bc.action();

        // 誤作動を防ぐため、パラメータをnullクリアします。
        context.put(MonitoringMsgKeyConstants.STAT_CHG_MSG_KEY, null);

        // 変換された電文のリストをコンテキストから取り出します。
        List alarmList = (List)context.get(ChangeMonitorAlarmBC.CHANGE_ALARM_LIST_KEY);

        // サーバ間通信機能の電文送信依頼処理です。
        bc = new MsgSendReqPublishingBC(context);
        // リスト内のすべての電文について、送信依頼を実行します。
        Iterator it = alarmList.iterator();
        int reqCnt = 0;
        while (it.hasNext()) {
            AlarmBO alarmMsg = (AlarmBO)it.next();
            alarmMsg.setSenderFunctionId(FunctionConstants.EQUIP_STAT_MANAGE_ID);    // 機能ID
            alarmMsg.setSenderFunctionName(FunctionConstants.EQUIP_STAT_MANAGE_NM);  // 機能名称

            context.put(SendMessageKeyConstants.PUBLISHING_SEND_MSG_KEY, alarmMsg);
            bc.action();

            reqCnt++;
        }

        MHH.debug(reqCnt + "件の状態変化電文を送信依頼しました。");
    }

}

/*
 * $Log: EquipStatUpdBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
