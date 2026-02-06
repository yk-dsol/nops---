package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.commtrblmanage.commtrblmanage;

import java.util.ArrayList;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.message.eis.IEisMessage;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.HeHuFlgConstants;
import jp.co.ntt_f.ops.common.constants.MessageKindConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.TushinCFlgConstants;
import jp.co.ntt_f.ops.message.eis.node.MsgAlarmInfoBO;
import jp.co.ntt_f.ops.message.eis.node.common.AbstractAlarmInfoGroup;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.alarmpublishing.changemonitoralarm.ChangeMonitorAlarmBC;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.common.AbstractMonitorMonitoringBC;
import jp.co.ntt_f.ops.monitoring.common.constants.MonitoringMsgKeyConstants;
import jp.co.ntt_f.ops.monitoring.common.message.AlarmStatChgBO;
import jp.co.ntt_f.ops.monitoring.common.message.EditMsgAlarmInfoBO;
import jp.co.ntt_f.ops.monitoring.common.message.common.AbstractEditAlarmInfoGroup;
import jp.co.ntt_f.ops.monitoring.common.message.group.AlarmStatChgGroup;
import jp.co.ntt_f.ops.monitoring.common.message.group.EditAlarmInfoList;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 共通状態変化電文作成処理（複数）クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鈴木 貞祥
 */
public final class CommonStatChgMagPluralBC extends AbstractMonitorMonitoringBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CommonStatChgMagPluralBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "共通状態変化電文作成処理（複数）";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(CommonStatChgMagPluralBC.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public CommonStatChgMagPluralBC(BusinessComponentContext context) {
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
            MHH.debug(FUNCTION_NAME + "開始");
        }

        // 警報情報電文の取得
        MsgAlarmInfoBO msgAlarmInfoBO = (MsgAlarmInfoBO)context.get(IEisMessage.RECEIVED_MESSAGE_KEY);

        // 編集用警報情報電文の取得
        EditMsgAlarmInfoBO editMsgAlarmInfoBO
            = (EditMsgAlarmInfoBO)context.get(MonitoringMsgKeyConstants.EDIT_ALARM_MSG_KEY);

        // 警報一覧を取得
        EditAlarmInfoList editAlarmInfoList = editMsgAlarmInfoBO.getEditAlarmInfoList();

        // 状態変化通知電文の作成
        AlarmStatChgBO alarmStatChgBO = new AlarmStatChgBO();
        AlarmStatChgGroup alarmStatChgGroup = new AlarmStatChgGroup();
        // ヘッダー項目設定
        alarmStatChgBO.setOpcSbtCd(msgAlarmInfoBO.getOpcSbtCd().getValue());    // 東西ＯＰＣ識別ＣＤ
        alarmStatChgBO.setMessageKind(MessageKindConstants.STATUS_CHG);         // 電文種別

        // 警報数を取得
        int intEditAlarmCount = editAlarmInfoList.size();

        IBusinessComponent bc;

        // 通信異常管理情報取得
        CommTrblAlarmGetListBO commTrblAlarmGetListBO
            = (CommTrblAlarmGetListBO)context.get(CommTrblAlarmGetListBO.COMM_TRBL_ALARM_MSG_LIST_KEY);
        ArrayList commTrblAlarmGetList = new ArrayList();
        commTrblAlarmGetList = commTrblAlarmGetListBO.getStatChgMagList();

        // 以下、警報数分だけ繰り返す
        for (int i = 0; i < intEditAlarmCount; i++) {

            // 編集用警報情報を取得
            AbstractEditAlarmInfoGroup editAlarmInfoGroup = editAlarmInfoList.get(i);

            // 警報情報を取得
            AbstractAlarmInfoGroup alarmInfoGroup = editAlarmInfoGroup.getAlarmInfoGroup();

            // 通信異常管理情報取得
            CommTrblAlarmGetBO commTrblAlarmGetBO = (CommTrblAlarmGetBO)commTrblAlarmGetList.get(i);

            // 電文の発生復旧フラグが発生の場合
            if (alarmInfoGroup.getHeHuFlg().isGen()) {
                // テーブルの発生復旧フラグが復旧の場合（通信異常マスク中）
                if (commTrblAlarmGetBO.getHeHuFlg() == HeHuFlgConstants.RESTORATION) {
                    // 明細項目
                    alarmStatChgGroup = getAlarmStatChgGroup(alarmInfoGroup, commTrblAlarmGetBO);
                    // 状態変化通知情報を状態変化通知情報電文に設定
                    alarmStatChgBO.getAlarmStatChgList().add(alarmStatChgGroup);
                }
            }
        }

        if (alarmStatChgBO.getAlarmStatChgList().size() > 0) {
            // コンテキストに設定
            context.put(MonitoringMsgKeyConstants.STAT_CHG_MSG_KEY, alarmStatChgBO);

            // 監視SV警報変換機能を呼び出す
            bc = new ChangeMonitorAlarmBC(context);
            bc.action();

            // サーバ間通信機能送信処理（監視・対配信）を呼び出す
            bc = new ServerCommFuncSendPublishBC(context);
            bc.action();
        }

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + "終了");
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

    /**
     * <p>[概 要] 状態変化通知電文を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param alarmInfoGroup 電文送信情報
     * @param commTrblAlarmGetBO テーブル情報
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @return 状態変化通知電文
     */
    public AlarmStatChgGroup getAlarmStatChgGroup(
            AbstractAlarmInfoGroup alarmInfoGroup,
            CommTrblAlarmGetBO commTrblAlarmGetBO)
        throws BusinessComponentException {

        // 状態変化通知電文の作成
        AlarmStatChgGroup alarmStatChgGroup = new AlarmStatChgGroup();

        // 明細項目
        alarmStatChgGroup.setSitenCd(alarmInfoGroup.getSitenCd().getValue());           //ブロック支店ＣＤ
        alarmStatChgGroup.setEigyoCd(alarmInfoGroup.getEigyoCd().getValue());           //県域支店ＣＤ
        alarmStatChgGroup.setScCd(alarmInfoGroup.getScCd().getValue());                 //サービスセンタＣＤ
        alarmStatChgGroup.setBillId(alarmInfoGroup.getBillId().getValue());             //ビルＩＤ
        alarmStatChgGroup.setGenId(NullValueConstants.LONG_NULL);                       //発生警報ＩＤ
        alarmStatChgGroup.setRecvId(commTrblAlarmGetBO.getKeihorRecvId());              //復旧警報ＩＤ
        alarmStatChgGroup.setHeHuFlg(HeHuFlgConstants.RESTORATION);                     //発生・復旧フラグ
        alarmStatChgGroup.setSotiId(commTrblAlarmGetBO.getSotiId());                    //監視装置ＩＤ
        alarmStatChgGroup.setSSisnkaiCd(commTrblAlarmGetBO.getSisnkaiCd());             //監視設備資産管理会社ＣＤ
        alarmStatChgGroup.setResikenFlg(NullValueConstants.INT_NULL);                   //ＲＥ試験中フラグ
        alarmStatChgGroup.setSikenFlg(NullValueConstants.INT_NULL);                     //装置試験中フラグ
        alarmStatChgGroup.setSinsetuFlg(commTrblAlarmGetBO.getSinsetuFlg());            //新設中試験モードフラグ
        alarmStatChgGroup.setKeihoMskcFlg(NullValueConstants.INT_NULL);                 //警報マスク中フラグ
        alarmStatChgGroup.setKeihoMskSetupFlg(NullValueConstants.INT_NULL);             //警報マスク設定フラグ
        alarmStatChgGroup.setTidenmskcFlg(NullValueConstants.INT_NULL);                 //停電マスク中フラグ
        alarmStatChgGroup.setHoudenFlg(NullValueConstants.INT_NULL);                    //放電マスク中フラグ
        alarmStatChgGroup.setEnsikenFlg(NullValueConstants.INT_NULL);                   //遠隔試験中フラグ
        alarmStatChgGroup.setMTroublecFlg(NullValueConstants.INT_NULL);                 //Ｍ系異常中フラグ
        alarmStatChgGroup.setTushincFlg(TushinCFlgConstants.MASK);                      //通信異常マスク中フラグ
        alarmStatChgGroup.setShindanG(null);                                            //診断グループ識別
        alarmStatChgGroup.setYokukaiSbtCd(NullValueConstants.INT_NULL);                 //抑止解除種別ＣＤ
        alarmStatChgGroup.setYokukaiMdt(null);                                          //確認決定日時
        alarmStatChgGroup.setKeihoSibtCd(commTrblAlarmGetBO.getKeihoSibtCd());          //警報識別ＣＤ
        alarmStatChgGroup.setKeihoSistCd(commTrblAlarmGetBO.getKeihoSistCd());          //警報識別詳細ＣＤ
        alarmStatChgGroup.setKeihousbtCd(commTrblAlarmGetBO.getKeihouSbtCd());          //警報種別ＣＤ
        alarmStatChgGroup.setKeihouCd(commTrblAlarmGetBO.getKeihouCd());                //警報内容ＣＤ
        alarmStatChgGroup.setTikitansisbtCd(commTrblAlarmGetBO.getTikitansiSbtCd());    //地気端子種別ＣＤ

        return alarmStatChgGroup;
    }
}

/*
 * $Log: CommonStatChgMagPluralBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
