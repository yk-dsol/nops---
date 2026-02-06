package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.maskmanage.maskmanage;

import java.util.ArrayList;
import java.util.HashSet;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.HeHuFlgConstants;
import jp.co.ntt_f.ops.message.eis.node.items.MsgKind;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.common.AbstractMonitorMonitoringBC;
import jp.co.ntt_f.ops.monitoring.common.constants.MaskManageMsgKeyConstants;
import jp.co.ntt_f.ops.monitoring.common.constants.MonitoringMsgKeyConstants;
import jp.co.ntt_f.ops.monitoring.common.message.EditMsgAlarmInfoBO;
import jp.co.ntt_f.ops.monitoring.common.message.common.AbstractEditAlarmInfoGroup;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 警報情報電文受信時マスク管理処理のビジネスコンポーネントです。</p>
 * <p>[詳 細] マスク管理機能内にて使用します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2006/10/25 CWK2-0116 MA 対応。</p>
 * <p>Copyright(c) 2005, 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大羽 秀樹
 * @author 2006/10/25 鈴木 加奈 CWK2-0116 MA 故障対応
 */
public final class MaskManageBC extends AbstractMonitorMonitoringBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MaskManageBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "警報情報電文マスク処理";

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(MaskManageBC.class);


    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] コンテキストを指定してインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    public MaskManageBC(BusinessComponentContext context) {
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

        MHH.debug(FUNCTION_NAME + " 開始");


        // 警報分析機能から警報電文を取得します。
        EditMsgAlarmInfoBO msg
            = (EditMsgAlarmInfoBO)context.get(MonitoringMsgKeyConstants.EDIT_ALARM_MSG_KEY);

        if (MHH.isDebug()) {
            MHH.debug("受信電文: " + msg.toString());
        }


        // 処理対象となるビルIDのリストを取得します。
        ArrayList bilIdList = setBilIdList(msg);

        // 処理対象ビルがない場合:
        if (bilIdList.isEmpty()) {
            // SNMPTrap警報編集処理を実行して、終了します。
            IBusinessComponent bc = new SNMPTrapAlarmEditBC(context);
            bc.action();

            if (MHH.isDebug()) {
                MHH.debug(FUNCTION_NAME + " 終了");
                MHH.debug("終了時電文: " + msg.toString());
            }

            return;
        }


        // ビルIDリストをコンテキストにセットします。
        //  -> 共有ビル情報取得処理、停電マスク状態取得処理で使います。
        context.put(MaskManageMsgKeyConstants.BIL_ID_LIST, bilIdList);

        // 電文から東西OPC識別CDを取得して、コンテキストにセットします。
        //  -> タイマ設定処理、フラグ状態変更通知処理で使います。
        int opcSbtCd = msg.getOpcSbtCd();
        context.put(MaskManageMsgKeyConstants.OPC_KEY, new Integer(opcSbtCd));

        // 空のワークエリアを作成して、コンテキストにセットします。
        MaskManageWorkAreaBO workArea = new MaskManageWorkAreaBO();
        context.put(MaskManageWorkAreaBO.MESSAGE_KEY, workArea);


        // CWK2-0116 MA 削除開始
        // 警報電文の最初の警報情報から、電文種別を取得します。
        //AbstractEditAlarmInfoGroup edit = msg.getEditAlarmInfoList().get(0);
        //MsgKind msgKind = edit.getAlarmInfoGroup().getMsgKind();

        //if (msgKind.isEquipCommEndNotice()
        //        || msgKind.isRECommEndNotice()
        //        || msgKind.isUnitCommEndNotice()) {
        //
        //    // 電文種別が装置/RE/UNIT通信異常マスク終了通知だった場合:
        //    doCommTrblEndNotice(context);
        //
        //} else {
        // CWK2-0116 MA 削除終了

            // その他の電文だった場合:
            doAlarmInfoMsg(context);
        // CWK2-0116 MA 削除行
        //}


        if (MHH.isDebug()) {
            MHH.debug("終了時電文: " + msg.toString());
        }
    }

    /**
     * <p>[概 要] 電文中のすべてのビルIDの、重複を省いたリストを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param msg 電文
     * @return 作成したビルIDリスト
     */
    private ArrayList setBilIdList(EditMsgAlarmInfoBO msg) {

        // 重複を省くためのセットです。
        HashSet bilIdSet = new HashSet();

        for (int i = 0; i < msg.getEditAlarmInfoList().size(); i++) {

            AbstractEditAlarmInfoGroup edit = msg.getEditAlarmInfoList().get(i);

            MsgKind msgKind = edit.getAlarmInfoGroup().getMsgKind();  // 電文種別
            int hehu = edit.getHanteiHeHuFlg();                       // 判定後発生・復旧フラグ
            String bilId = edit.getAlarmInfoGroup().getBillId().getValue();  // ビルID

            // SNMPTrap警報以外で
            if (!msgKind.isSnmpTrap()) {
                // 判定後発生・復旧フラグが"発生""復旧"の場合のみ
                if (hehu == HeHuFlgConstants.GENERATING
                        || hehu == HeHuFlgConstants.RESTORATION) {

                    bilIdSet.add(bilId);
                }
            }
        }

        if (MHH.isDebug()) {
            MHH.debug("マスク管理処理対象ビル: " + bilIdSet.toString());
        }

        return new ArrayList(bilIdSet);
    }

    /**
     * <p>[概 要] 通信異常マスク終了通知電文受信時の処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[備 考] 2006/10/25 CWK2-0116 MA 対応により削除。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
//    private void doCommTrblEndNotice(BusinessComponentContext context)
//        throws BusinessComponentException, EscapeBusinessComponentException {
//
//        // 実行する各ビジネスコンポーネントです。
//        IBusinessComponent bc = null;
//
//
//        // 1) 共有ビル情報取得処理を実行します。
//        bc = new ComBilInfoGetBC(context);
//        bc.action();
//
//
//        // コンテキストのビルIDリストを取り出します。
//        ArrayList bilIdList
//            = (ArrayList)context.get(MaskManageMsgKeyConstants.BIL_ID_LIST);
//        // これらすべてのビルが警報マスク中断復旧処理の処理対象ビルになります。
//        context.put(MaskManageMsgKeyConstants.SUSPEND_BIL, new HashSet(bilIdList));
//
//        // 2) 警報マスク中断復旧処理を実行します。
//        bc = new AlarmMaskSuspendRestBC(context);
//        bc.action();
//
//        // 3) フラグ状態変更通知処理を実行します。
//        //   *注意*
//        //      警報マスク中断復旧処理にて、状態変化電文用のワークは"警報マスク設定"しか
//        //      生成されないため、複合フラグ判定結果反映処理は実行しません。
//        bc = new FlagStatChgNoticeBC(context);
//        bc.action();
//
//
//        MHH.debug(FUNCTION_NAME + "(通信異常マスク終了通知電文受信時処理) 終了");
//    }

    /**
     * <p>[概 要] その他の警報情報電文受信時の処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    private void doAlarmInfoMsg(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        // ワークエリアからタイマ設定値のリストを取り出します。
        MaskManageWorkAreaBO workArea
            = (MaskManageWorkAreaBO)context.get(MaskManageWorkAreaBO.MESSAGE_KEY);
        ArrayList timerList = workArea.getTimerVal().getTimerValList();

        // コンテキストからビルIDリストを取り出します。
        ArrayList bilIdList
            = (ArrayList)context.get(MaskManageMsgKeyConstants.BIL_ID_LIST);

        // タイマ設定値ワークに電文中のすべてのビルIDをセットしておきます。
        //  -> 各判定処理内では、このビルIDごとにタイムアウト日時を判定します。
        for (int i = 0; i < bilIdList.size(); i++) {

            TimerValWorkGroupBO timer = new TimerValWorkGroupBO();
            timer.setBilId((String)bilIdList.get(i));
            timerList.add(timer);
        }

        if (MHH.isDebug()) {
            MHH.debug(workArea.getTimerVal().toString());
        }


        // 各処理を実行していきます。
        IBusinessComponent bc = null;

        // タイマ設定値取得処理
        bc = new TimerSetupValGetBC(context);
        bc.action();

        // 共有ビル情報取得処理
        bc = new ComBilInfoGetBC(context);
        bc.action();

        // ビルマスク状態取得処理
        bc = new BilMaskStatGetBC(context);
        bc.action();

        // 遠隔試験マスク判定処理
        bc = new RemoteTestMaskJudgeBC(context);
        bc.action();

        // 放電マスク判定処理
        bc = new DischargeMaskJudgeBC(context);
        bc.action();

        // 停電マスク判定処理
        bc = new PowerfailMaskJudgeBC(context);
        bc.action();

        // 警報マスク判定処理
        bc = new AlarmMaskJudgeBC(context);
        bc.action();

        // 抑止解除項目編集処理
        bc = new DeterCancelItemEditBC(context);
        bc.action();

        // タイマ設定処理
        bc = new TimerSetupBC(context);
        bc.action();

        // 複合フラグ判定結果反映処理
        bc = new MultiFlagJudgeResultRefrectBC(context);
        bc.action();

        // フラグ状態変更通知処理
        bc = new FlagStatChgNoticeBC(context);
        bc.action();

        MHH.debug(FUNCTION_NAME + "(警報情報電文受信時) 終了");
    }

}

/*
 * $Log: MaskManageBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
