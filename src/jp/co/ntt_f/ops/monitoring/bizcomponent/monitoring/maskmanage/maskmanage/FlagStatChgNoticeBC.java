package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.maskmanage.maskmanage;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.KeihouSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.MessageKindConstants;
import jp.co.ntt_f.ops.common.constants.YokukaiSbtCdConstants;
import jp.co.ntt_f.ops.message.cs.common.AlarmBO;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.alarmanalyze.publishcomm.MsgSendReqPublishingBC;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.alarmpublishing.changemonitoralarm.ChangeMonitorAlarmBC;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.common.AbstractMonitorMonitoringBC;
import jp.co.ntt_f.ops.monitoring.common.constants.FunctionConstants;
import jp.co.ntt_f.ops.monitoring.common.constants.MaskManageMsgKeyConstants;
import jp.co.ntt_f.ops.monitoring.common.constants.MonitoringMsgKeyConstants;
import jp.co.ntt_f.ops.monitoring.common.constants.SendMessageKeyConstants;
import jp.co.ntt_f.ops.monitoring.common.message.AlarmStatChgBO;
import jp.co.ntt_f.ops.monitoring.common.message.group.AlarmStatChgGroup;
import jp.co.ntt_f.ops.monitoring.common.message.group.AlarmStatChgList;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] フラグ状態変更通知処理を表現するビジネスコンポーネントです。</p>
 * <p>[詳 細] マスク管理機能内で使用します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2010/09/21 故障管理ID:0001112 対応。</p> 
 * <p>Copyright(c) 2005,2010 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 島田 文男
 * @author 2010/09/21 方 頴慧 故障管理ID:0001112 対応
 */
final class FlagStatChgNoticeBC extends AbstractMonitorMonitoringBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: FlagStatChgNoticeBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "フラグ状態変更通知処理";

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(FlagStatChgNoticeBC.class);

    // 故障管理ID:0001112 追加開始
    /**
     * 待ち中警報解除コンテキスト格納用定義です。
     */
    private static final String WAITING_CANCEL = "WAITING_CANCEL";
    // 故障管理ID:0001112 追加終了

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] コンテキストを指定してインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    public FlagStatChgNoticeBC(BusinessComponentContext context) {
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
     * <p>[概 要] フラグ状態変更通知処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        MHH.debug(FUNCTION_NAME + " 開始");


        // コンテキストからワークエリアを取り出します。
        MaskManageWorkAreaBO workArea
            = (MaskManageWorkAreaBO)context.get(MaskManageWorkAreaBO.MESSAGE_KEY);
        // ワークエリアからフラグ状態変更情報のリストを取り出します。
        ArrayList flgPosList
            = workArea.getFlgPosChgNoticeInfo().getFlgPosChgNoticeInfoList();


        // マスク状態変化通知電文です。
        AlarmStatChgBO statChgMsg = new AlarmStatChgBO();
        // 警報マスク設定通知電文です。
        AlarmStatChgBO maskSetupMsg = new AlarmStatChgBO();
        // マスク状態変化通知情報のリストです。
        AlarmStatChgList statChgList = statChgMsg.getAlarmStatChgList();
        // 警報マスク設定通知情報のリストです。
        AlarmStatChgList maskSetupList = maskSetupMsg.getAlarmStatChgList();


        // それぞれのフラグ状態変更情報について処理をしていきます。
        for (int i = 0; i < flgPosList.size(); i++) {

            FlagStatChgInfoGroupBO flgPos
                = (FlagStatChgInfoGroupBO)flgPosList.get(i);

            int msgKind = flgPos.getMsgKind();         // 電文種別
            int keihouSbt = flgPos.getKeihouSbtCd();   // 警報種別CD

            // 電文種別が"状態変化"かつ警報種別が以下の場合
            if (msgKind == MessageKindConstants.STATUS_CHG) {
                if (keihouSbt == KeihouSbtCdConstants.SMJ                      // SMJ
                        || keihouSbt == KeihouSbtCdConstants.MJ                // MJ
                        || keihouSbt == KeihouSbtCdConstants.MN                // MN
                        || keihouSbt == KeihouSbtCdConstants.ST                // ST
                        || keihouSbt == KeihouSbtCdConstants.POWER_FAILURE     // 停電
                        || keihouSbt == KeihouSbtCdConstants.COMM_TROUBLE) {   // 通信異常

                    // マスク状態変化通知情報を作成して、リストに追加します。
                    AlarmStatChgGroup statChg = setStatChgInfo(flgPos, context);
                    statChgList.add(statChg);
                }

            // 電文種別が"警報マスク設定"の場合
            } else if (msgKind == MessageKindConstants.ALARM_MASK) {

                // 警報マスク設定通知情報を作成して、リストに追加します。
                AlarmStatChgGroup maskSetup = setMaskSetupInfo(flgPos);
                maskSetupList.add(maskSetup);
            }
        }


        // コンテキストから(マスク管理機能の)東西OPC識別CDを取り出します。
        int opcSbt = ((Integer)context.get(MaskManageMsgKeyConstants.OPC_KEY)).intValue();

        // マスク状態変化通知情報が存在する場合:
        if (!statChgList.isEmpty()) {
            // 共通項目をセットして、配信SVに送信依頼します。
            statChgMsg.setOpcSbtCd(opcSbt);                              // 東西OPC識別CD
            statChgMsg.setMessageKind(MessageKindConstants.STATUS_CHG);  // 電文種別 = "状態変化"

            if (MHH.isDebug()) {
                MHH.debug("* マスク状態変化通知電文(変換前): " + statChgMsg.toString());
            }

            requestMsgSend(statChgMsg, context);
        }

        // 警報マスク設定通知情報が存在する場合:
        if (!maskSetupList.isEmpty()) {
            // 共通項目をセットして、配信SVに送信依頼します。
            maskSetupMsg.setOpcSbtCd(opcSbt);                              // 東西OPC識別CD
            maskSetupMsg.setMessageKind(MessageKindConstants.ALARM_MASK);  // 電文種別 = "警報マスク設定"

            if (MHH.isDebug()) {
                MHH.debug("* 警報マスク設定通知電文(変換前): " + maskSetupMsg.toString());
            }

            requestMsgSend(maskSetupMsg, context);
        }

        MHH.debug(FUNCTION_NAME + " 終了");
    }

    /**
     * <p>[概 要] マスク状態変化通知情報を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param flgPos フラグ状態変更情報
     * @param context 共有オブジェクト格納オブジェクト
     * @return マスク状態変化通知情報
     */
    private AlarmStatChgGroup setStatChgInfo(
            FlagStatChgInfoGroupBO flgPos,
            BusinessComponentContext context) {

        // コンテキストからワークエリアを取り出します。
        MaskManageWorkAreaBO workArea
            = (MaskManageWorkAreaBO)context.get(MaskManageWorkAreaBO.MESSAGE_KEY);
        // ワークエリアから複合フラグ判定情報のリストを取り出します。
        ArrayList multiFlgList
            = workArea.getMultiFlgJudgeInfo().getMultiFlgJudgeInfoList();


        // フラグ状態変更情報からマスク状態変化通知情報を作成します。
        AlarmStatChgGroup statChg = new AlarmStatChgGroup();

        statChg.setSitenCd(flgPos.getSitenCd());                //  3 ブロック支店ＣＤ
        statChg.setEigyoCd(flgPos.getEigyoCd());                //  4 県域支店ＣＤ
        statChg.setScCd(flgPos.getScCd());                      //  5 サービスセンタＣＤ
        statChg.setBillId(flgPos.getBilId());                   //  6 ビルＩＤ
        statChg.setGenId(flgPos.getGenId());                    //  7 発生警報ＩＤ
        statChg.setRecvId(flgPos.getRecvId());                  //  8 復旧警報ＩＤ
        statChg.setHeHuFlg(flgPos.getHehuFlg());                //  9 発生・復旧フラグ
        statChg.setSotiId(flgPos.getSotiId());                  // 10 監視装置ＩＤ
        statChg.setSSisnkaiCd(flgPos.getSisnkaiCd());           // 11 監視設備資産管理会社ＣＤ
        statChg.setSinsetuFlg(flgPos.getSinsetuFlg());          // 14 新設中試験モードフラグ
        statChg.setKeihoMskcFlg(flgPos.getKeihoMskcFlg());      // 15 警報マスク中フラグ
        statChg.setTidenmskcFlg(flgPos.getTidenMskcFlg());      // 17 停電マスク中フラグ
        statChg.setHoudenFlg(flgPos.getHoudenFlg());            // 18 放電マスク中フラグ
        statChg.setEnsikenFlg(flgPos.getEnsikenFlg());          // 19 遠隔試験中フラグ
        statChg.setKeihoSibtCd(flgPos.getKeihoSibtCd());        // 25 警報識別ＣＤ
        statChg.setKeihoSistCd(flgPos.getKeihoSistCd());        // 26 警報識別詳細ＣＤ
        statChg.setKeihousbtCd(flgPos.getKeihouSbtCd());        // 27 警報種別ＣＤ
        statChg.setKeihouCd(flgPos.getKeihouCd());              // 28 警報内容ＣＤ
        statChg.setTikitansisbtCd(flgPos.getTikitansiSbtCd());  // 29 地気端子種別ＣＤ

        // 抑止解除種別CDと確認決定日時は複合フラグ判定情報から取得
        //  -> 発生警報IDと同じ警報IDの情報を探します。
        for (int i = 0; i < multiFlgList.size(); i++) {

            MultiFlagJudgeInfoGroupBO multiFlg
                = (MultiFlagJudgeInfoGroupBO)multiFlgList.get(i);

            if (multiFlg.getKeihoId() == flgPos.getGenId()) {
                // 見つかった場合:
                int yokukaiSbt = multiFlg.getYokukaiSbtCd();
                Timestamp yokukaiMdt = multiFlg.getYokukaiMdt();
                // 故障管理ID:0001112 追加開始
                // コンテキスト待ち警報解除情報を取得
                String waitingCancel = (String)context.get(WAITING_CANCEL);
                //待ち中警報タイムアウト解除する以外場合、
                if (waitingCancel == null) {
                // 故障管理ID:0001112 追加終了
                    // 抑止解除種別CDは値が"未設定"ではない場合のみ、状態変化通知情報にセットします。
                    if (yokukaiSbt != YokukaiSbtCdConstants.NON_SETUP) {
                        statChg.setYokukaiSbtCd(yokukaiSbt);        // 23 抑止解除種別ＣＤ
                    }
                    // 確認決定日時は値が入っていた場合のみ、状態変化通知情報にセットします。
                    //  (抑止解除種別CD != "未設定" 時のシステム日時、もしくは待ちタイムアウト日時)
                    if (yokukaiMdt != null) {
                        statChg.setYokukaiMdt(yokukaiMdt);          // 24 確認決定日時
                    }
                // 故障管理ID:0001112 追加開始
                }
                // 故障管理ID:0001112 修正終了
                break;  // 見つかったらもう探さない
            }
        }

        return statChg;
    }

    /**
     * <p>[概 要] 警報マスク設定通知情報を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param flgPos フラグ状態変更情報
     * @return 警報マスク設定通知情報
     */
    private AlarmStatChgGroup setMaskSetupInfo(FlagStatChgInfoGroupBO flgPos) {

        AlarmStatChgGroup maskSetup = new AlarmStatChgGroup();

        maskSetup.setSitenCd(flgPos.getSitenCd());                    //  3 ブロック支店ＣＤ
        maskSetup.setEigyoCd(flgPos.getEigyoCd());                    //  4 県域支店ＣＤ
        maskSetup.setScCd(flgPos.getScCd());                          //  5 サービスセンタＣＤ
        maskSetup.setBillId(flgPos.getBilId());                       //  6 ビルＩＤ
        maskSetup.setSotiId(flgPos.getSotiId());                      // 10 監視装置ＩＤ
        maskSetup.setSSisnkaiCd(flgPos.getSisnkaiCd());               // 11 監視設備資産管理会社ＣＤ
        maskSetup.setSinsetuFlg(flgPos.getSinsetuFlg());              // 14 新設中試験モードフラグ
        maskSetup.setKeihoMskSetupFlg(flgPos.getKeihoMskSetupFlg());  // 16 警報マスク設定フラグ

        return maskSetup;
    }

    /**
     * <p>[概 要] 警報状態変化電文を生成して、配信SVへ送信依頼します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param statChgMsg 送信依頼する警報状態変化電文
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    private void requestMsgSend(
            AlarmStatChgBO statChgMsg,
            BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        // 処理を委譲するビジネスコンポーネントです。
        IBusinessComponent bc;

        // 電文をコンテキストにセットして、監視配信間電文変換機能を実行します。
        context.put(MonitoringMsgKeyConstants.STAT_CHG_MSG_KEY, statChgMsg);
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
            alarmMsg.setSenderFunctionId(FunctionConstants.MSK_MANAGE_ID);    // 機能ID
            alarmMsg.setSenderFunctionName(FunctionConstants.MSK_MANAGE_NM);  // 機能名称

            context.put(SendMessageKeyConstants.PUBLISHING_SEND_MSG_KEY, alarmMsg);
            bc.action();

            reqCnt++;
        }

        MHH.debug(reqCnt + "件の状態変化電文を送信依頼しました。");
    }

}

/*
 * $Log: FlagStatChgNoticeBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
