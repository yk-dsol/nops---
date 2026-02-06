package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.alarmanalyze.alarmanalyzeentry;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.message.eis.IEisMessage;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.message.eis.node.MsgAlarmInfoBO;
import jp.co.ntt_f.ops.message.eis.node.common.AbstractAlarmInfoGroup;
import jp.co.ntt_f.ops.message.eis.node.items.MsgKind;
//v2_2-08削除開始
//import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.alarmanalyze.powerfaillatestinfoentry.AlarmInfoAcceptBC;
//v2_2-08削除終了
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.alarmanalyze.timethrhld.TimeThrhldManageBC;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.common.AbstractMonitorMonitoringBC;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.commtrblmanage.commtrblmanage.EquipCommTrblBC;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.commtrblmanage.commtrblmanage.MeasThrhldInitInfoMsgBC;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.commtrblmanage.commtrblmanage.RgltProcBC;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.commtrblmanage.commtrblmanage.SNMPEquipCommTrblBC;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.commtrblmanage.commtrblmanage.SubstrtTrblBC;
import jp.co.ntt_f.ops.monitoring.common.constants.MonitoringMsgKeyConstants;
import jp.co.ntt_f.ops.monitoring.common.message.EditMsgAlarmInfoBO;
import jp.co.ntt_f.ops.monitoring.common.message.common.AbstractEditAlarmInfoGroup;
import jp.co.ntt_f.ops.monitoring.common.message.group.EditAlarmInfoList;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 警報分析登録処理クラスです。</p>
 * <p>[詳 細] 通信サーバから警報情報電文を受信し、
 *            受信した警報情報電文の電文種別により、処理の制御を行います。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>[履 歴] 2006/06/02 CWK2-0065 PT2 対応。</p>
 * <P>[履 歴] 2007/01/26 v2_2-08 変更</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伴 宏瑛
 * @author 2006/06/02 津崎 真一 CWK2-0065 PT2 対応により追加。
 * @author 2007/01/26 田中 壮一 v2_2-08 変更
 */
public final class AlarmAnalyzeEntryBC extends AbstractMonitorMonitoringBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AlarmAnalyzeEntryBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "警報分析登録処理";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(AlarmAnalyzeEntryBC.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public AlarmAnalyzeEntryBC(BusinessComponentContext context) {
        super(context);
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

        // 警報情報電文の取得
        MsgAlarmInfoBO receivedMessage = (MsgAlarmInfoBO)context.get(IEisMessage.RECEIVED_MESSAGE_KEY);

        IBusinessComponent bc;

        // 編集用電文変換処理を呼び出す
        bc = new EditMsgChgBC(context);
        bc.action();

        // 警報発生／復旧チェック処理を呼び出す
        bc = new AlarmGenRestChkBC(context);
        bc.action();

        // 警報情報電文より電文種別を取得
        MsgKind msgKind = receivedMessage.getMsgKind();

        // 警報情報電文の電文種類によって処理を分岐
        if (msgKind.isGroundChg() || msgKind.isGroundInit()) {

            // 地気変化の場合

            //v2_2-08削除開始
            //※呼出し場所を警報分析通知機能へ移動する
            // 停電直前情報登録機能を呼び出す
            //bc = new AlarmInfoAcceptBC(context);
            //bc.action();
            //v2_2-08削除終了

            // 地気計測値登録処理を呼び出す
            bc = new GroundMeasValEntryBC(context);
            bc.action();

            // 編集用警報情報電文の取得
            EditMsgAlarmInfoBO editMsgAlarmInfoBO
                = (EditMsgAlarmInfoBO)context.get(MonitoringMsgKeyConstants.EDIT_ALARM_MSG_KEY);

            // 警報一覧を取得
            EditAlarmInfoList editAlarmInfoList
                = editMsgAlarmInfoBO.getEditAlarmInfoList();

            // 警報数を取得
            int intEditAlarmCount = editAlarmInfoList.size();

            // 以下、警報数分だけ繰り返す
            for (int i = 0; i < intEditAlarmCount; i++) {

                // 編集用警報情報を取得
                AbstractEditAlarmInfoGroup editAlarmInfoGroup
                    = editAlarmInfoList.get(i);

                // 警報情報を取得
                AbstractAlarmInfoGroup alarmInfoGroup
                    = editAlarmInfoGroup.getAlarmInfoGroup();

                // 時間しきい値の警報の場合
                if (alarmInfoGroup.getKeihoSibtCd().isTimeThrhld()) {

                    // 編集用警報情報をコンテキストに設定
                    context.put(MonitoringMsgKeyConstants.EDIT_ALARM_GROUP_KEY, editAlarmInfoGroup);

                    // 時間しきい値管理機能を呼び出す
                    bc = new TimeThrhldManageBC(context);
                    bc.action();

                    continue;
                }

                // 装置通信異常または、ＲＥ・Ｕ通信異常の警報の場合
                if (alarmInfoGroup.getKeihoSistCd().isEquipCommTrbll()
                        || alarmInfoGroup.getTikitansiSbtCd().isREUTrbl()) {

                    // 編集用警報情報をコンテキストに設定
                    context.put(MonitoringMsgKeyConstants.EDIT_ALARM_GROUP_KEY, editAlarmInfoGroup);

                    // 通信異常管理機能(装置通信異常)を呼び出す
                    bc = new EquipCommTrblBC(context);
                    bc.action();

                    continue;
                }

            }

            // 診断情報要求通知処理を呼び出す
            bc = new CheckInfoReqNoticeBC(context);
            bc.action();

            // 遠隔試験通知処理を呼び出す
            bc = new RemoteTestNoticeBC(context);
            bc.action();

        } else if (msgKind.isMeasChg() || msgKind.isMeasInit()) {

            // 計測しきい値の場合

            // 計測しきい値計測値登録処理を呼び出す
            bc = new MeasThrhldMeasValEntryBC(context);
            bc.action();

            // 編集用警報情報電文の取得
            EditMsgAlarmInfoBO editMsgAlarmInfoBO
                = (EditMsgAlarmInfoBO)context.get(MonitoringMsgKeyConstants.EDIT_ALARM_MSG_KEY);

            // 警報一覧を取得
            EditAlarmInfoList editAlarmInfoList
                = editMsgAlarmInfoBO.getEditAlarmInfoList();

            // 警報一覧の最初の警報情報を取得
            AbstractEditAlarmInfoGroup editAlarmInfoGroup
                = editAlarmInfoList.get(0);

            int intAlarmPos = 0;

            // 最初の警報情報が通信異常警報の場合
            if (editAlarmInfoGroup.getAlarmInfoGroup().getKeihoSistCd().isReCommTrbl()) {

                // 編集用警報情報をコンテキストに設定
                context.put(MonitoringMsgKeyConstants.EDIT_ALARM_GROUP_KEY, editAlarmInfoGroup);

                // 通信異常管理機能(ＲＥ通信異常[初期])を呼び出す
                bc = new MeasThrhldInitInfoMsgBC(context);
                bc.action();

                intAlarmPos++;

            }

            // 次の警報が存在している場合
            if (editAlarmInfoList.size() > intAlarmPos) {

                // 警報一覧から警報情報を取得
                editAlarmInfoGroup = editAlarmInfoList.get(intAlarmPos);

                // 警報一覧の最初か、通信異常警報の次の警報が業務規制警報の場合
                if (editAlarmInfoGroup.getAlarmInfoGroup().getKeihoSistCd().isRglt()) {

                    // 編集用警報情報をコンテキストに設定
                    context.put(MonitoringMsgKeyConstants.EDIT_ALARM_GROUP_KEY, editAlarmInfoGroup);

// CWK2-0065 PT2 追加開始
                    // 業務規制処理を呼び出す
                    bc = new RgltProcBC(context);
                    bc.action();
// CWK2-0065 PT2 追加終了
                    // 業務規制通知処理を呼び出す
                    bc = new RgltNoticeBC(context);
                    bc.action();

                }

            }

        } else if (msgKind.isSubstrtTrbl()) {

            // 基板異常の場合

            // 編集用警報情報電文の取得
            EditMsgAlarmInfoBO editMsgAlarmInfoBO
                = (EditMsgAlarmInfoBO)context.get(MonitoringMsgKeyConstants.EDIT_ALARM_MSG_KEY);

            // 警報一覧を取得
            EditAlarmInfoList editAlarmInfoList
                = editMsgAlarmInfoBO.getEditAlarmInfoList();

            // 警報数を取得
            int intEditAlarmCount = editAlarmInfoList.size();

            // 以下、警報数分だけ繰り返す
            for (int i = 0; i < intEditAlarmCount; i++) {

                // 編集用警報情報を取得
                AbstractEditAlarmInfoGroup editAlarmInfoGroup
                    = editAlarmInfoList.get(i);

                // 警報情報を取得
                AbstractAlarmInfoGroup alarmInfoGroup
                    = editAlarmInfoGroup.getAlarmInfoGroup();

                // 通信異常を伴う基板異常警報の場合
                if (alarmInfoGroup.getKeihouSbtCd().isCommTrbl()) {

                    // 編集用警報情報をコンテキストに設定
                    context.put(MonitoringMsgKeyConstants.EDIT_ALARM_GROUP_KEY, editAlarmInfoGroup);

                    // 通信異常管理機能(基板異常)を呼び出す
                    bc = new SubstrtTrblBC(context);
                    bc.action();

                    continue;
                }

            }

        } else if (msgKind.isSnmpGroundChg()) {

            // ＳＮＭＰの場合

            // ＳＮＭＰ接続通信サーバ判定処理を呼び出す
            bc = new SNMPTargetServerIPJudgeBC(context);
            bc.action();

            // Ｔｒａｐ警報チェック処理を呼び出す
            bc = new TrapAlarmCheckBC(context);
            bc.action();

            //v2_2-08削除開始
            //※呼出し場所を警報分析通知機能へ移動する
            // 停電直前情報登録機能を呼び出す
            //bc = new AlarmInfoAcceptBC(context);
            //bc.action();
            //v2_2-08削除終了

            // ＳＮＭＰ計測値登録処理を呼び出す
            bc = new SNMPMeasValEntryBC(context);
            bc.action();

            // 編集用警報情報電文の取得
            EditMsgAlarmInfoBO editMsgAlarmInfoBO
                = (EditMsgAlarmInfoBO)context.get(MonitoringMsgKeyConstants.EDIT_ALARM_MSG_KEY);

            // 警報一覧を取得
            EditAlarmInfoList editAlarmInfoList
                = editMsgAlarmInfoBO.getEditAlarmInfoList();

            // 警報数を取得
            int intEditAlarmCount = editAlarmInfoList.size();

            // 以下、警報数分だけ繰り返す
            for (int i = 0; i < intEditAlarmCount; i++) {

                // 編集用警報情報を取得
                AbstractEditAlarmInfoGroup editAlarmInfoGroup
                    = editAlarmInfoList.get(i);

                // 警報情報を取得
                AbstractAlarmInfoGroup alarmInfoGroup
                    = editAlarmInfoGroup.getAlarmInfoGroup();

                // 時間しきい値の警報の場合
                if (alarmInfoGroup.getKeihoSibtCd().isTimeThrhld()) {

                    // 編集用警報情報をコンテキストに設定
                    context.put(MonitoringMsgKeyConstants.EDIT_ALARM_GROUP_KEY, editAlarmInfoGroup);

                    // 時間しきい値管理機能を呼び出す
                    bc = new TimeThrhldManageBC(context);
                    bc.action();

                    continue;
                }

                // ＳＮＭＰ装置通信異常の警報の場合
                if (alarmInfoGroup.getKeihoSistCd().isSnmpCommTrbl()) {

                    // 編集用警報情報をコンテキストに設定
                    context.put(MonitoringMsgKeyConstants.EDIT_ALARM_GROUP_KEY, editAlarmInfoGroup);

                    // 通信異常管理機能(ＳＮＭＰ装置通信異常)を呼び出す
                    bc = new SNMPEquipCommTrblBC(context);
                    bc.action();

                    continue;
                }

            }

            // 遠隔試験通知処理を呼び出す
            bc = new RemoteTestNoticeBC(context);
            bc.action();

        } else if (msgKind.isRegulation()) {

            // 業務規制の場合

            // 編集用警報情報電文の取得
            EditMsgAlarmInfoBO editMsgAlarmInfoBO
                = (EditMsgAlarmInfoBO)context.get(MonitoringMsgKeyConstants.EDIT_ALARM_MSG_KEY);

            // 警報一覧を取得
            EditAlarmInfoList editAlarmInfoList
                = editMsgAlarmInfoBO.getEditAlarmInfoList();

            // 警報数を取得
            int intEditAlarmCount = editAlarmInfoList.size();

            // 以下、警報数分だけ繰り返す
            for (int i = 0; i < intEditAlarmCount; i++) {

                // 編集用警報情報を取得
                AbstractEditAlarmInfoGroup editAlarmInfoGroup
                    = editAlarmInfoList.get(i);

                // 編集用警報情報をコンテキストに設定
                context.put(MonitoringMsgKeyConstants.EDIT_ALARM_GROUP_KEY, editAlarmInfoGroup);

// CWK2-0065 PT2 追加開始
                // 業務規制処理を呼び出す
                bc = new RgltProcBC(context);
                bc.action();
// CWK2-0065 PT2 追加終了
                // 業務規制通知処理を呼び出す
                bc = new RgltNoticeBC(context);
                bc.action();
            }

        }

        // 警報ＩＤ採番処理を呼び出す
        bc = new AlarmIdNumGetBC(context);
        bc.action();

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
 * $Log: AlarmAnalyzeEntryBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
