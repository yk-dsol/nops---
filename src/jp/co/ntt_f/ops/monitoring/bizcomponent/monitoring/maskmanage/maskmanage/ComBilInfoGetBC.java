package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.maskmanage.maskmanage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.HeHuFlgConstants;
import jp.co.ntt_f.ops.message.eis.node.items.MsgKind;
import jp.co.ntt_f.ops.message.eis.node.items.SotiId;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.common.AbstractMonitorMonitoringBC;
import jp.co.ntt_f.ops.monitoring.common.constants.MonitoringMsgKeyConstants;
import jp.co.ntt_f.ops.monitoring.common.constants.MaskManageMsgKeyConstants;
import jp.co.ntt_f.ops.monitoring.common.message.EditMsgAlarmInfoBO;
import jp.co.ntt_f.ops.monitoring.common.message.common.AbstractEditAlarmInfoGroup;
import jp.co.ntt_f.ops.monitoring.common.message.group.EditAlarmInfoList;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 共有ビル情報を取得するビジネスコンポーネントです。</p>
 * <p>[詳 細] マスク管理機能において、電力共有、エンジン共有、装置共有の各情報を取得します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大羽 秀樹
 */
final class ComBilInfoGetBC extends AbstractMonitorMonitoringBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ComBilInfoGetBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "共有ビル情報取得処理";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(ComBilInfoGetBC.class);

    /**
     * MURE通信異常/基盤異常の監視装置IDリスト名です。
     */
    static final String MURE_SUBSTRT = "MURE_SUBSTRT";

    /**
     * RE通信異常の監視装置IDリスト名です。
     */
    static final String RE_COMM = "RE_COMM";

    /**
     * ユニット通信異常の監視装置IDリスト名です。
     */
    static final String UNIT_COMM = "UNIT_COMM";


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public ComBilInfoGetBC(BusinessComponentContext context) {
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


        // 子処理を実行するビジネスコンポーネントです。
        IBusinessComponent bc = null;


        // 電力共有/エンジン共有ビル情報を取得します。
        bc = new ComElecComEngBilInfoGetBC(context);
        bc.action();


        // 電文種別ごとに、監視装置IDリストを作成します。
        setSotiIdList(context);

        // 下位方向装置共有情報を取得します。
        bc = new LowerComEquipInfoGetBC(context);
        bc.action();


        MHH.debug(FUNCTION_NAME + " 終了");
    }

    /**
     * <p>[概 要] 電文種別ごとに重複のない監視装置IDリストを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    private void setSotiIdList(BusinessComponentContext context) {

        // リストをひとまとめにするためのHashMapです。
        HashMap sotiListMap = new HashMap();
        // MURE通信異常/基盤異常の監視装置IDリストを作成するためのセットです。
        HashSet mureSubstrtSet = new HashSet();
        // RE通信異常/業務規制の監視装置IDリストを作成するためのセットです。
        HashSet reCommSet = new HashSet();
        // ユニット通信異常の監視装置IDリストを作成するためのセットです。
        HashSet unitCommSet = new HashSet();


        // コンテキストから警報情報電文を取得します。
        EditMsgAlarmInfoBO msg =
            (EditMsgAlarmInfoBO)context.get(MonitoringMsgKeyConstants.EDIT_ALARM_MSG_KEY);
        EditAlarmInfoList alarmList = msg.getEditAlarmInfoList();

        // 電文中の監視装置IDをすべて取り出して、リストに追加していきます。
        for (int i = 0; i < alarmList.size(); i++) {

            // 警報情報から必要な情報を取り出します。
            AbstractEditAlarmInfoGroup alarm = alarmList.get(i);
            int hanteiHeHuFlg = alarm.getHanteiHeHuFlg();             // 判定後発生・復旧フラグ
            MsgKind msgKind = alarm.getAlarmInfoGroup().getMsgKind(); // 電文種別
            SotiId sotiId = alarm.getAlarmInfoGroup().getSotiId();    // 監視装置ID

            // "発生"でも"復旧"でもない警報情報はスキップします。
            if (hanteiHeHuFlg != HeHuFlgConstants.GENERATING
                    && hanteiHeHuFlg != HeHuFlgConstants.RESTORATION) {
                continue;
            }

            // 電文種別により格納するセットを振り分けます。
            if (msgKind.isMureComm() || msgKind.isSubstrtTrbl()) {
                // MURE通信異常/基盤異常の場合
                mureSubstrtSet.add(sotiId.getValue());

            } else if (msgKind.isREComm()
                    || msgKind.isRECommEndNotice()
                    || msgKind.isRegulation()) {
                // RE通信異常/業務規制の場合
                reCommSet.add(sotiId.getValue());

            } else if (msgKind.isUnitComm() || msgKind.isUnitCommEndNotice()) {
                // ユニット通信異常の場合
                unitCommSet.add(sotiId.getValue());
            }
            // 通信異常以外の監視装置は使いません。
        }

        // 念のため
        mureSubstrtSet.remove(null);
        reCommSet.remove(null);
        unitCommSet.remove(null);

        // 監視装置IDを格納したセットをリストにします。
        ArrayList mureSubstrtList = new ArrayList(mureSubstrtSet);
        ArrayList reCommList = new ArrayList(reCommSet);
        ArrayList unitCommList = new ArrayList(unitCommSet);

        if (MHH.isDebug()) {
            MHH.debug("mureSubstrtList = " + mureSubstrtList.toString());
            MHH.debug("reCommList = " + reCommList.toString());
            MHH.debug("unitCommList = " + unitCommList.toString());
        }

        // リストをひとまとめにして、コンテキストにセットします。
        sotiListMap.put(MURE_SUBSTRT, mureSubstrtList);
        sotiListMap.put(RE_COMM, reCommList);
        sotiListMap.put(UNIT_COMM, unitCommList);

        context.put(MaskManageMsgKeyConstants.SOTI_ID_LIST, sotiListMap);
    }

}

/*
 * $Log: ComBilInfoGetBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
