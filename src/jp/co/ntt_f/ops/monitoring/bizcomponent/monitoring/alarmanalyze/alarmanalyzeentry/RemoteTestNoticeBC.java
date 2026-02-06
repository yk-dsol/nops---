package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.alarmanalyze.alarmanalyzeentry;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.message.eis.IEisMessage;
import jp.co.ntt_f.ops.base.message.eis.items.common.OpcSbtCd;
import jp.co.ntt_f.ops.base.message.eis.items.node.SenderFunctionId;
import jp.co.ntt_f.ops.base.message.eis.items.node.SenderFunctionName;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.message.eis.node.DtDiAlarmNoticeBO;
import jp.co.ntt_f.ops.message.eis.node.MsgAlarmInfoBO;
import jp.co.ntt_f.ops.message.eis.node.common.AbstractAlarmInfoGroup;
import jp.co.ntt_f.ops.message.eis.node.group.DtDiAlarmNoticeGroup;
import jp.co.ntt_f.ops.message.eis.node.group.DtDiAlarmNoticeGroupList;
import jp.co.ntt_f.ops.message.eis.node.items.HeHuFlg;
import jp.co.ntt_f.ops.message.eis.node.items.KeihouSbtCd;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.alarmanalyze.mediationcomm.MsgSendReqMediationBC;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.common.AbstractMonitorMonitoringBC;
import jp.co.ntt_f.ops.monitoring.common.constants.FunctionConstants;
import jp.co.ntt_f.ops.monitoring.common.constants.MonitoringMsgKeyConstants;
import jp.co.ntt_f.ops.monitoring.common.constants.SendMessageKeyConstants;
import jp.co.ntt_f.ops.monitoring.common.message.EditMsgAlarmInfoBO;
import jp.co.ntt_f.ops.monitoring.common.message.common.AbstractEditAlarmInfoGroup;
import jp.co.ntt_f.ops.monitoring.common.message.group.EditAlarmInfoList;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 遠隔試験通知処理クラスです。</p>
 * <p>[詳 細] 地気警報に、警報種別がＤＩまたはＤＴである警報が含まれている場合、
 *            通信サーバにＤＴ／ＤＩ警報通知電文を送信します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伴 宏瑛
 */
public final class RemoteTestNoticeBC extends AbstractMonitorMonitoringBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RemoteTestNoticeBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "遠隔試験通知処理";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(RemoteTestNoticeBC.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public RemoteTestNoticeBC(BusinessComponentContext context) {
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

        // 編集用警報情報電文の取得
        EditMsgAlarmInfoBO editMsgAlarmInfoBO
            = (EditMsgAlarmInfoBO)context.get(MonitoringMsgKeyConstants.EDIT_ALARM_MSG_KEY);

        // 警報一覧を取得
        EditAlarmInfoList editAlarmInfoList = editMsgAlarmInfoBO.getEditAlarmInfoList();

        // 警報情報電文の取得
        MsgAlarmInfoBO msgAlarmInfoBO = (MsgAlarmInfoBO)context.get(IEisMessage.RECEIVED_MESSAGE_KEY);

        // 電文の電文種別により、初期情報電文かを判定し、結果を保持する。
        boolean blnInitMsg = msgAlarmInfoBO.getMsgKind().isGroundInit();

        // 送信予定の警報をキャッシュするためのマップを作成
        Map hshMsgCache = new HashMap();

        // 警報数を取得
        int intEditAlarmCount = editAlarmInfoList.size();

        // 以下、警報数分だけ繰り返す
        for (int i = 0; i < intEditAlarmCount; i++) {

            // 編集用警報情報を取得
            AbstractEditAlarmInfoGroup editAlarmInfoGroup = editAlarmInfoList.get(i);

            // 警報情報を取得
            AbstractAlarmInfoGroup alarmInfoGroup = editAlarmInfoGroup.getAlarmInfoGroup();

            // 地気以外の警報であれば処理しない
            if (!alarmInfoGroup.getKeihoSibtCd().isGround()) {
                continue;
            }

            // 警報種別ＣＤを取得
            KeihouSbtCd keihouSbtCd = alarmInfoGroup.getKeihouSbtCd();

            // 発生・復旧フラグを取得
            HeHuFlg heHuFlg = alarmInfoGroup.getHeHuFlg();

            // 以下の条件の警報のみを処理し、それ以外の警報は処理しない
            // （警報種別＝ＤＩ、発生・復旧フラグ＝発生）
            // （警報種別＝ＤＴ、発生・復旧フラグ＝発生）
            // （警報種別＝ＤＴ、発生・復旧フラグ＝復旧）
            if (!((keihouSbtCd.isDI() && heHuFlg.isGen())
                    || (keihouSbtCd.isDT() && heHuFlg.isGen())
                    || (keihouSbtCd.isDT() && heHuFlg.isRest()))) {
                continue;
            }

            // 初期情報電文の時、ＤＴ警報は処理しない
            if (blnInitMsg && keihouSbtCd.isDT()) {
                continue;
            }

            // 既に同じ種類の警報通知電文を作成している場合、次の警報の処理に移る
            if (hshMsgCache.containsKey(getMapKey(alarmInfoGroup))) {
                continue;
            }

            // ＤＴ・ＤＩ警報情報電文繰り返し部を作成
            DtDiAlarmNoticeGroup dtDiAlarmNoticeGroup = new DtDiAlarmNoticeGroup();
            dtDiAlarmNoticeGroup.setSotiId(alarmInfoGroup.getSotiId());
            dtDiAlarmNoticeGroup.setKeihouSbtCd(alarmInfoGroup.getKeihouSbtCd());
            dtDiAlarmNoticeGroup.setHeHuFlg(alarmInfoGroup.getHeHuFlg());
            dtDiAlarmNoticeGroup.setClockInfo(msgAlarmInfoBO.getClockInfo());

            // 作成したＤＴ・ＤＩ警報情報電文繰り返し部をキャッシュに登録
            hshMsgCache.put(getMapKey(alarmInfoGroup), dtDiAlarmNoticeGroup);

        }

        // キャッシュに１件でも登録がある場合
        if (!hshMsgCache.isEmpty()) {
            Iterator iter = hshMsgCache.values().iterator();

            // ＤＴ／ＤＩ警報通知電文を作成
            DtDiAlarmNoticeBO dtDiAlarmNoticeBO = new DtDiAlarmNoticeBO();
            DtDiAlarmNoticeGroupList dtDiAlarmNoticeGroupList = dtDiAlarmNoticeBO.getGroupList();

            // ＤＴ／ＤＩ警報通知電文の電文共通ヘッダを設定
            dtDiAlarmNoticeBO.setOpcSbtCd(new OpcSbtCd(editMsgAlarmInfoBO.getOpcSbtCd()));
            dtDiAlarmNoticeBO.setSenderFunctionId(
                    new SenderFunctionId(FunctionConstants.ALARM_ANALYZE_ENTRY_ID));
            dtDiAlarmNoticeBO.setSenderFunctionName(
                    new SenderFunctionName(FunctionConstants.ALARM_ANALYZE_ENTRY_NM));

            // ＤＴ・ＤＩ警報情報電文繰り返し部を電文に追加
            while (iter.hasNext()) {
                dtDiAlarmNoticeGroupList.add((DtDiAlarmNoticeGroup)iter.next());
            }

            // サーバ間通信機能（監視・対通信）に電文送信を依頼
            context.put(SendMessageKeyConstants.MEDIATION_SEND_MSG_KEY, dtDiAlarmNoticeBO);
            IBusinessComponent bc = new MsgSendReqMediationBC(context);
            bc.action();

        }

    }

    /**
     * <p>[概 要] ハッシュマップに保存するためのキー文字列を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param alarmInfoGroup 警報情報
     * @return キー文字列
     */
    private String getMapKey(AbstractAlarmInfoGroup alarmInfoGroup) {
        // 装置ＩＤ＋警報種別ＣＤ＋発生復旧フラグの文字列表現をキーとする
        return alarmInfoGroup.getSotiId().toString() + ","
            + alarmInfoGroup.getKeihouSbtCd().toString() + ","
            + alarmInfoGroup.getHeHuFlg().toString();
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
 * $Log: RemoteTestNoticeBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
