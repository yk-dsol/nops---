package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.alarmanalyze.equipstat;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.HeHuFlgConstants;
import jp.co.ntt_f.ops.common.constants.SikenFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.message.eis.node.items.KeihouSbtCd;
import jp.co.ntt_f.ops.message.eis.node.items.MsgKind;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.common.AbstractMonitorMonitoringBC;
import jp.co.ntt_f.ops.monitoring.common.constants.MonitoringMsgKeyConstants;
import jp.co.ntt_f.ops.monitoring.common.message.AlarmStatChgBO;
import jp.co.ntt_f.ops.monitoring.common.message.EditMsgAlarmInfoBO;
import jp.co.ntt_f.ops.monitoring.common.message.common.AbstractEditAlarmInfoGroup;
import jp.co.ntt_f.ops.monitoring.common.message.group.AlarmStatChgGroup;
import jp.co.ntt_f.ops.monitoring.common.message.group.AlarmStatChgList;
import jp.co.ntt_f.ops.monitoring.common.message.group.EditAlarmInfoList;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 装置試験判定処理実行クラスです。</p>
 * <p>[詳 細] 電文中の監視装置IDごとに装置試験の有無を判定します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 島田 文男
 */
final class EquipTestJudgeBC extends AbstractMonitorMonitoringBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EquipTestJudgeBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(EquipTestJudgeBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "装置試験判定処理";


    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public EquipTestJudgeBC(BusinessComponentContext context) {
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

        // 処理対象を格納するHashSetです。
        HashSet genSotiSet = new HashSet();    // 装置試験発生警報の監視装置ID
        HashSet allSotiSet = new HashSet();    // SNMPTrap除くすべての警報の監視装置ID
        // 装置試験復旧警報の監視装置IDと電文中の件数を格納します。
        HashMap restSotiMap = new HashMap();


        MHH.debug(FUNCTION_NAME + " 開始");

        // コンテキストから警報情報電文を取り出します。
        EditMsgAlarmInfoBO msg
            = (EditMsgAlarmInfoBO)context.get(MonitoringMsgKeyConstants.EDIT_ALARM_MSG_KEY);

        // 電文中の監視装置IDを、それぞれ振り分けます。
        setSotiSet(msg, genSotiSet, allSotiSet, restSotiMap);


        // 装置試験警報の発生中件数を検索します。
        ArrayList udgenNumList = null;

        if (!allSotiSet.isEmpty()) {
            udgenNumList = selectUdgenDTNum(allSotiSet, context);
            // (発生中件数が0件の装置は選択されません)
        }


        // この電文で装置試験が発生となる、監視装置IDを格納します。
        HashSet genChgSotiSet = new HashSet();
        // この電文で装置試験が復旧となる、監視装置IDを格納します。
        HashSet restChgSotiSet = new HashSet();

        // 電文中の各警報について、装置試験中フラグを編集していきます。
        EditAlarmInfoList alarmList = msg.getEditAlarmInfoList();

        for (int alarmIdx = 0; alarmIdx < alarmList.size(); alarmIdx++) {

            // 判定に使用する項目を取得します。
            AbstractEditAlarmInfoGroup edit = alarmList.get(alarmIdx);
            int hehu = edit.getHanteiHeHuFlg();       // 判定後発生・復旧フラグ
            MsgKind msgKind = edit.getAlarmInfoGroup().getMsgKind();          // 電文種別
            String sotiId = edit.getAlarmInfoGroup().getSotiId().getValue();  // 監視装置ID

            // 判定後発生・復旧フラグが"発生"、"復旧"以外の場合は処理しません。
            if (hehu != HeHuFlgConstants.GENERATING
                    && hehu != HeHuFlgConstants.RESTORATION) {
                continue;
            }


            // SNMPTrap警報の場合:
            if (msgKind.isSnmpTrap()) {
                // 装置試験中フラグ = "未試験"
                edit.setSikenFlg(SikenFlgConstants.FLAG_OFF);

            // 電文中に同一監視装置の装置試験発生警報がある場合:
            } else if (genSotiSet.contains(sotiId)) {
                // 装置試験中フラグ = "試験中"
                edit.setSikenFlg(SikenFlgConstants.FLAG_ON);

                // この装置の発生中警報がない = この電文で発生になった:
                if (getUdgenNum(sotiId, udgenNumList) == 0) {
                    // 状態変化処理のために、監視装置IDを保存します。
                    genChgSotiSet.add(sotiId);
                }

            // ない場合: 電文中の復旧件数と発生中件数を比較します。
            } else {

                int restNum = 0;    // 電文中の装置試験復旧件数
                int udgenNum = 0;   // 装置試験発生中件数

                // 電文中の復旧件数を取り出します。なければ0のままです。
                if (restSotiMap.containsKey(sotiId)) {
                    restNum = ((Integer)restSotiMap.get(sotiId)).intValue();
                }
                // 発生中件数を取り出します。なければ0のままです。
                udgenNum = getUdgenNum(sotiId, udgenNumList);

                // 復旧件数と発生中件数が(0も含めて)等しい場合:
                if (restNum == udgenNum) {
                    // 装置試験中フラグ = "未試験"
                    edit.setSikenFlg(SikenFlgConstants.FLAG_OFF);

                    // 復旧警報がある = この電文で復旧になった:
                    if (restNum > 0) {
                        // 状態変化処理のために、監視装置IDを保存します。
                        restChgSotiSet.add(sotiId);
                    }

                } else {
                    // 等しくない場合: 装置試験中フラグ = "試験中"
                    edit.setSikenFlg(SikenFlgConstants.FLAG_ON);
                }
            }

            MHH.debug("装置試験中フラグ[" + sotiId + "]: " + edit.getSikenFlg());
        }


        // 装置試験状態変化処理を実行します。

        if (MHH.isDebug()) {
            MHH.debug("genChgSotiSet = " + genChgSotiSet.toString());
            MHH.debug("restChgSotiSet = " + restChgSotiSet.toString());
        }

        // この電文で発生となる監視装置が存在する場合:
        if (!genChgSotiSet.isEmpty()) {
            editStatChgMsg(SikenFlgConstants.FLAG_ON, genChgSotiSet, context);
        }
        // この電文で復旧となる監視装置が存在する場合:
        if (!restChgSotiSet.isEmpty()) {
            editStatChgMsg(SikenFlgConstants.FLAG_OFF, restChgSotiSet, context);
        }


        MHH.debug(FUNCTION_NAME + " 終了");
    }

    /**
     * <p>[概 要] 電文中の監視装置IDを、それぞれのHashSetに振り分けます。</p>
     * <p>[詳 細] 装置試験復旧警報の場合は、その件数も数えます。</p>
     * <p>[備 考] 特にありません。</p>
     * @param msg 警報情報電文
     * @param genSotiSet 装置試験発生警報の監視装置IDセット
     * @param allSotiSet SNMPTrap除くすべての警報の監視装置IDセット
     * @param restSotiMap 装置試験復旧警報の監視装置IDとその件数マップ
     */
    private void setSotiSet(
            EditMsgAlarmInfoBO msg,
            HashSet genSotiSet,
            HashSet allSotiSet,
            HashMap restSotiMap) {

        // 警報情報のリストです。
        EditAlarmInfoList alarmList = msg.getEditAlarmInfoList();

        for (int i = 0; i < alarmList.size(); i++) {

            // 判定に使用する項目を取得します。
            AbstractEditAlarmInfoGroup edit = alarmList.get(i);
            int hehu = edit.getHanteiHeHuFlg();       // 判定後発生・復旧フラグ
            MsgKind msgKind = edit.getAlarmInfoGroup().getMsgKind();          // 電文種別
            KeihouSbtCd sbt = edit.getAlarmInfoGroup().getKeihouSbtCd();      // 警報種別CD
            String sotiId = edit.getAlarmInfoGroup().getSotiId().getValue();  // 監視装置ID

            // SNMPTrapではなく、発生または復旧
            if (!msgKind.isSnmpTrap()
                    && (hehu == HeHuFlgConstants.GENERATING
                            || hehu == HeHuFlgConstants.RESTORATION)) {

                allSotiSet.add(sotiId);   // すべての警報の監視装置ID

                // DT警報の場合:
                if (sbt.isDT()) {
                    // 発生: 監視装置IDを保存します。
                    if (hehu == HeHuFlgConstants.GENERATING) {
                        genSotiSet.add(sotiId);

                    // 復旧: 件数をカウントしつつ、監視装置IDを保存します。
                    } else {
                        // この監視装置IDがすでに保存されていた場合:
                        if (restSotiMap.containsKey(sotiId)) {
                            // 件数をインクリメントして保存しなおします。
                            int cnt = ((Integer)restSotiMap.get(sotiId)).intValue();
                            cnt++;
                            restSotiMap.put(sotiId, new Integer(cnt));
                        } else {
                            // なければ1件で新規に保存します。
                            restSotiMap.put(sotiId, new Integer(1));
                        }
                    }
                }
            }
        }

        if (MHH.isDebug()) {
            MHH.debug("genSotiSet = " + genSotiSet.toString());
            MHH.debug("allSotiSet = " + allSotiSet.toString());
            MHH.debug("restSotiMap = " + restSotiMap.toString());
        }
    }

    /**
     * <p>[概 要] 発生中警報Eを検索して、装置試験警報が発生している監視装置IDとその発生中件数を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param allSotiSet SNMPTrap除くすべての警報の監視装置IDセット
     * @param context 共有オブジェクト格納オブジェクト
     * @return 装置試験警報発生中の監視装置ID＆件数リスト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    private ArrayList selectUdgenDTNum(
            HashSet allSotiSet,
            BusinessComponentContext context)
        throws BusinessComponentException {

        // 監視装置IDをパラメータにセットします。
        EquipStatSrchKeyBO param = new EquipStatSrchKeyBO();
        param.setSotiIdSet(allSotiSet);

        // 検索処理を実行して返します。
        DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);
        AbstractSelectDAO dao = new EquipTestUdgenNumGetDAO();
        ArrayList ret = null;

        try {
            ret = (ArrayList)dao.select(conn, param);

        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        }


        if (MHH.isDebug()) {
            MHH.debug("udgenNumList = " + ret.toString());
        }

        return ret;
    }

    /**
     * <p>[概 要] 対象監視装置の、装置試験発生中件数を取り出します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param sotiId 対象監視装置ID
     * @param udgenNumList 発生中警報Eの検索結果リスト
     * @return 装置試験発生中件数(ない場合は0)
     */
    private int getUdgenNum(
            String sotiId,
            ArrayList udgenNumList) {

        int udgenNum = 0;   // 返値です。

        for (int i = 0; i < udgenNumList.size(); i++) {

            EquipTestUdgenNumInfoBO numInfo
                = (EquipTestUdgenNumInfoBO)udgenNumList.get(i);

            // 該当監視装置が検索結果にある場合:
            if (sotiId.equals(numInfo.getSotiId())) {
                // 件数を取得します。
                udgenNum = numInfo.getAlarmNum();
                break;   // 見つけたらもう探さない
            }
        }

        return udgenNum;
    }

    /**
     * <p>[概 要] 装置試験状態変化処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param sikenFlg 装置試験中フラグ(発生の場合"試験中"、復旧の場合"未試験")
     * @param sotiIdSet 装置試験警報の監視装置IDセット
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    private void editStatChgMsg(
            int sikenFlg,
            HashSet sotiIdSet,
            BusinessComponentContext context)
        throws BusinessComponentException {

        // 状態変化の対象となる警報を取得します。
        ArrayList targetList = getTargetAlarmInfo(sotiIdSet, context);

        if (targetList.isEmpty()) {
            MHH.debug("状態変化の対象警報はありません。");
            return;
        }


        // コンテキストから設備状態変化通知のリストを取り出します。
        AlarmStatChgBO statChgMsg
            = (AlarmStatChgBO)context.get(EquipStatUpdBC.EQUIP_STAT_CHG_MSG_KEY);
        AlarmStatChgList statChgList = statChgMsg.getAlarmStatChgList();

        // 取得結果をもとに、設備状態変化通知を編集します。
        for (int targetIdx = 0; targetIdx < targetList.size(); targetIdx++) {

            AlarmStatChgGroup target = (AlarmStatChgGroup)targetList.get(targetIdx);
            long targetGenId = target.getGenId();   // 発生警報ID

            // リスト中に、今回取得した警報と同じ発生警報IDのものがすでにあるかどうかしらべます。
            AlarmStatChgGroup statChg = null;
            for (int statChgIdx = 0; statChgIdx < statChgList.size(); statChgIdx++) {
                if (targetGenId == statChgList.get(statChgIdx).getGenId()) {
                    statChg = statChgList.get(statChgIdx);
                    break;
                }
            }

            // リスト中にはなかった場合:
            if (statChg == null) {
                // 取得結果の装置試験中フラグを編集して、新しくリストに追加します。
                target.setSikenFlg(sikenFlg);
                statChgList.add(target);

            // リストにすでにある場合:
            } else {
                // 装置試験中フラグを上書き編集します。
                statChg.setSikenFlg(sikenFlg);
            }
        }

        if (MHH.isDebug()) {
            MHH.debug("AlarmStatChgBO = " + statChgMsg.toString());
        }
    }

    /**
     * <p>[概 要] 発生中の装置試験対象警報の情報を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param sotiIdSet 装置試験警報の監視装置IDセット
     * @param context 共有オブジェクト格納オブジェクト
     * @return sotiIdSet 発生中のRE試験対象警報
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    private ArrayList getTargetAlarmInfo(
            HashSet sotiIdSet,
            BusinessComponentContext context)
        throws BusinessComponentException {

        // 監視装置IDをパラメータにセットします。
        EquipStatSrchKeyBO param = new EquipStatSrchKeyBO();
        param.setSotiIdSet(sotiIdSet);


        // 検索処理を実行して返します。
        DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);
        AbstractSelectDAO dao = new EquipTestStatChgInfoGetDAO();
        ArrayList ret = null;

        try {
            ret = (ArrayList)dao.select(conn, param);

        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        }


        if (MHH.isDebug()) {
            MHH.debug("targetList = " + ret.toString());
        }

        return ret;
    }

}

/*
 * $Log: EquipTestJudgeBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
