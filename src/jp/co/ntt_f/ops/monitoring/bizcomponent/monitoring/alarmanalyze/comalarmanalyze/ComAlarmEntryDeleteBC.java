package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.alarmanalyze.comalarmanalyze;

import java.util.Iterator;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.HeHuFlgConstants;
import jp.co.ntt_f.ops.common.constants.KyoyuFlgConstants;
import jp.co.ntt_f.ops.common.constants.MessageKindConstants;
import jp.co.ntt_f.ops.message.cs.common.AlarmBO;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.alarmanalyze.publishcomm.MsgSendReqPublishingBC;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.alarmpublishing.changemonitoralarm.ChangeMonitorAlarmBC;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.common.AbstractMonitorMonitoringBC;
import jp.co.ntt_f.ops.monitoring.common.constants.MonitoringMsgKeyConstants;
import jp.co.ntt_f.ops.monitoring.common.constants.SendMessageKeyConstants;
import jp.co.ntt_f.ops.monitoring.common.message.ComAlarmNoticeBO;
import jp.co.ntt_f.ops.monitoring.common.message.EditMsgAlarmInfoBO;
import jp.co.ntt_f.ops.monitoring.common.message.common.AbstractEditAlarmInfoGroup;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] 共有警報登録・削除処理クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <P>[履 歴] 2007/01/26 v2_2-08 変更</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2005/XX/XX 山中 泉   初版
 * @author 2007/01/26 田中 壮一 v2_2-08 変更
 */
public final class ComAlarmEntryDeleteBC extends AbstractMonitorMonitoringBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ComAlarmEntryDeleteBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "共有警報登録・削除処理";

    /**
     * 機能ＩＤです。
     */
    private static final String FUNCTION_ID = "A1009";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(ComAlarmEntryDeleteBC.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public ComAlarmEntryDeleteBC(BusinessComponentContext context) {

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

        if (MHH.isDebug()) {
            MHH.debug("共有警報登録・削除処理を開始します。");
        }

        // 編集用警報情報電文の取得
        EditMsgAlarmInfoBO recvBo =
            (EditMsgAlarmInfoBO) context.get(MonitoringMsgKeyConstants.EDIT_ALARM_MSG_KEY);

        if (MHH.isDebug()) {
            MHH.debug("編集用警報情報電文受信 : " + recvBo.toString());
        }


        // 共有警報通知電文のインスタンス生成
        ComAlarmNoticeBO comAlarmNoticeBO = new ComAlarmNoticeBO();
        comAlarmNoticeBO.setOpcSbtCd(recvBo.getOpcSbtCd());
        comAlarmNoticeBO.setMessageKind(MessageKindConstants.COM_ALARM);
        context.put(MonitoringMsgKeyConstants.COM_ALARM_NOTICE_KEY, comAlarmNoticeBO);

        // 警報情報の数分、以下の処理を繰り返す
        for (int i = 0; i < recvBo.getEditAlarmInfoList().size(); i++) {

            // 警報情報繰返し部取得
            AbstractEditAlarmInfoGroup group = recvBo.getEditAlarmInfoList().get(i);

            //v2_2-08削除開始
            // 停電警報の発生・復旧の場合
            //if ((!group.getAlarmInfoGroup().getMsgKind().isSnmpTrap())
            //    && group.getAlarmInfoGroup().getKeihouSbtCd().isPowerfail()
            //    && (group.getHanteiHeHuFlg() == HeHuFlgConstants.GENERATING
            //    || group.getHanteiHeHuFlg() == HeHuFlgConstants.RESTORATION)) {
            //
            //    // contextに警報情報をセット
            //    context.put(MonitoringMsgKeyConstants.EDIT_ALARM_GROUP_KEY, group);
            //
            //    // 停電共有警報処理を実行
            //    PowerfailComAlarmBC bc = new PowerfailComAlarmBC(context);
            //    bc.action();
            //v2_2-08削除終了

            //v2_2-08変更開始
            // エンジン運転警報の発生・復旧の場合
            //} else if ((!group.getAlarmInfoGroup().getMsgKind().isSnmpTrap())
            //    && (group.getAlarmInfoGroup().getTikitansiSbtCd().isEngWork()
            //    || group.getAlarmInfoGroup().getTikitansiSbtCd().isEngTrbl())
            //    && (group.getHanteiHeHuFlg() == HeHuFlgConstants.GENERATING
            //    || group.getHanteiHeHuFlg() == HeHuFlgConstants.RESTORATION)) {
            if ((!group.getAlarmInfoGroup().getMsgKind().isSnmpTrap())
                && (group.getAlarmInfoGroup().getTikitansiSbtCd().isEngWork()
                || group.getAlarmInfoGroup().getTikitansiSbtCd().isEngTrbl())
                && (group.getHanteiHeHuFlg() == HeHuFlgConstants.GENERATING
                || group.getHanteiHeHuFlg() == HeHuFlgConstants.RESTORATION)) {
            //v2_2-08変更終了

                // contextに警報情報をセット
                context.put(MonitoringMsgKeyConstants.EDIT_ALARM_GROUP_KEY, group);

                // エンジン運転・故障共有警報処理を実行
                EngOpeTrblComAlarmBC bc = new EngOpeTrblComAlarmBC(context);
                bc.action();

            // 通信異常警報の発生・復旧の場合
            } else if ((!group.getAlarmInfoGroup().getMsgKind().isSnmpTrap())
                    && group.getAlarmInfoGroup().getKeihouSbtCd().isCommTrbl()
                    && group.getAlarmInfoGroup().getKeihoSibtCd().isCommTrbl()
                    && (group.getAlarmInfoGroup().getKeihoSistCd().isMureCommTrbl()
                    || group.getAlarmInfoGroup().getKeihoSistCd().isSubstrtTrbl()
                    || group.getAlarmInfoGroup().getKeihoSistCd().isReCommTrbl()
                    || group.getAlarmInfoGroup().getKeihoSistCd().isFuCommTrbl()
                    || group.getAlarmInfoGroup().getKeihoSistCd().isMluCommTrbl()
                    || group.getAlarmInfoGroup().getKeihoSistCd().isSluCommTrbl()
                    || group.getAlarmInfoGroup().getKeihoSistCd().isRglt())
                    && (group.getHanteiHeHuFlg() == HeHuFlgConstants.GENERATING
                    || group.getHanteiHeHuFlg() == HeHuFlgConstants.RESTORATION)) {

                // contextに警報情報をセット
                context.put(MonitoringMsgKeyConstants.EDIT_ALARM_GROUP_KEY, group);

                // 通信異常共有警報処理を実行
                CommTrblComAlarmBC bc = new CommTrblComAlarmBC(context);
                bc.action();

            // 一般警報の場合
            } else if (group.getHanteiHeHuFlg() == HeHuFlgConstants.GENERATING
                            || group.getHanteiHeHuFlg() == HeHuFlgConstants.RESTORATION) {

                // 編集用警報情報の編集
                // 共有フラグに共有なし"0"をセット
                group.setKyoyuFlg(KyoyuFlgConstants.NONE);

            }
        }

        // 共有警報の発生・復旧が１件以上ある場合
        if (comAlarmNoticeBO.getComAlarmNoticeList().size() > 0) {

            // 共有警報通知電文を監視配信間電文変換機能に送信する
            ChangeMonitorAlarmBC changeMonitorAlarmBC = new ChangeMonitorAlarmBC(context);
            changeMonitorAlarmBC.action();

            // 監視配信間電文変換機能から共有警報詳細電文のリストを受信する
            List comAlarmDetailBoList = (List) context.get(ChangeMonitorAlarmBC.CHANGE_ALARM_LIST_KEY);
            Iterator it = comAlarmDetailBoList.iterator();

            while (it.hasNext()) {

                AlarmBO bo = (AlarmBO) it.next();
                bo.setSenderFunctionId(FUNCTION_ID);
                bo.setSenderFunctionName(FUNCTION_NAME);

                if (MHH.isDebug()) {
                    MHH.debug("警報電文送信：" + bo);
                }

                // サーバ間通信機能（監視 対配信）に共有警報詳細電文を送信
                context.put(SendMessageKeyConstants.PUBLISHING_SEND_MSG_KEY, bo);
                // 電文送信依頼処理実行
                IBusinessComponent msgSendReqPublishingBC = new MsgSendReqPublishingBC(context);
                msgSendReqPublishingBC.action();
            }
        }

        // 誤作動を防ぐ為、パラメータを削除します
        context.put(MonitoringMsgKeyConstants.COM_ALARM_NOTICE_KEY, null);

        if (MHH.isDebug()) {
            MHH.debug("共有警報登録・削除処理を終了します。");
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
 * $Log: ComAlarmEntryDeleteBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
