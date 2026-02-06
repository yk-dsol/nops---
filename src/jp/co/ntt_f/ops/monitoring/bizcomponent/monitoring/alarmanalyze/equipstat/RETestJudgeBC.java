package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.alarmanalyze.equipstat;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashSet;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.HeHuFlgConstants;
import jp.co.ntt_f.ops.common.constants.ReSikenFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.message.eis.node.items.KeihouSbtCd;
// CWK2-0267 SI2 追加行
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
 * <p>[概 要] RE試験判定処理を実行します。</p>
 * <p>[詳 細] 電文中の情報転送装置IDごとにRE試験の有無を判定します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2006/04/14 CWK2-0267 SI2 対応。</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 島田 文男
 * @author 2006/04/14 伴 宏瑛 CWK2-0267 SI2 バグ修正
 */
final class RETestJudgeBC extends AbstractMonitorMonitoringBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RETestJudgeBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(RETestJudgeBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "RE試験判定処理";


    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public RETestJudgeBC(BusinessComponentContext context) {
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
        HashSet genSotiSet = new HashSet();     // RE試験発生警報の監視装置ID
        HashSet restSotiSet = new HashSet();    // RE試験復旧警報の監視装置ID
        HashSet otherXferSet = new HashSet();   // RE試験警報ではない警報の情報転送装置ID

        // *注意*
        // 1) RE試験警報には、"情報転送装置ID"はセットされておらず、
        //    "監視装置ID"に他の警報の情報転送装置IDにあたるものがセットされている。
        // 2) SNMPTrap警報でRE試験はありえない。
        // 3) SNMPTrap警報には"情報転送装置ID"はセットされていない。


        MHH.debug(FUNCTION_NAME + " 開始");

        // コンテキストから警報情報電文を取り出します。
        EditMsgAlarmInfoBO msg
            = (EditMsgAlarmInfoBO)context.get(MonitoringMsgKeyConstants.EDIT_ALARM_MSG_KEY);

        // 電文中の処理対象のIDを、それぞれのHashSetに振り分けます。
        setTargetIdSet(msg, genSotiSet, restSotiSet, otherXferSet);


        // 電文中にRE試験警報がない情報転送装置について、RE試験警報が発生中かどうか調べます。
        ArrayList udgenXferList = new ArrayList();

        if (!otherXferSet.isEmpty()) {
            udgenXferList = getUdgenRETestXfer(otherXferSet, context);
        }


        // 電文中の各警報について、RE試験中フラグを編集していきます。
        EditAlarmInfoList alarmList = msg.getEditAlarmInfoList();

        for (int i = 0; i < alarmList.size(); i++) {

            // 判定に使用する項目を取得します。
            AbstractEditAlarmInfoGroup edit = alarmList.get(i);
            int hehu = edit.getHanteiHeHuFlg();       // 判定後発生・復旧フラグ
            KeihouSbtCd sbt = edit.getAlarmInfoGroup().getKeihouSbtCd();      // 警報種別CD
            String xferId = edit.getAlarmInfoGroup().getXferId().getValue();  // 情報転送装置ID

            // CWK2-0267 SI2 追加開始
            String sotiId = edit.getAlarmInfoGroup().getSotiId().getValue();  // 監視装置ID
            MsgKind msgKind = edit.getAlarmInfoGroup().getMsgKind();          // 電文種別
            // CWK2-0267 SI2 追加終了

            // 判定後発生・復旧フラグが"発生"、"復旧"以外の場合は処理しません。
            if (hehu != HeHuFlgConstants.GENERATING
                    && hehu != HeHuFlgConstants.RESTORATION) {
                continue;
            }

            // CWK2-0267 SI2 修正開始
            //// 1) RE試験発生警報である場合
            //// 2) 電文中に該当情報転送装置のRE試験発生警報が存在する場合
            //// 3) 電文中には存在しないが、該当情報転送装置のRE試験警報が発生中である場合
            //if ((sbt.isRETest() && hehu == HeHuFlgConstants.GENERATING)
            //        || genSotiSet.contains(xferId)
            //        || udgenXferList.contains(xferId)) {
            // 1) RE試験発生警報である場合
            // 2) 情報転送装置IDがnullでない
            //  2-1) 電文中に該当情報転送装置のRE試験発生警報が存在する場合
            //  2-2) 電文中には存在しないが、該当情報転送装置のRE試験警報が発生中である場合
            // 3) 情報転送装置IDがnull
            //  3-1) 該当情報転送装置のRE試験警報が発生中である場合
            //  3-2) 電文種別が、ＭＵＲＥ通信異常か基板異常の場合
            if ((sbt.isRETest() && hehu == HeHuFlgConstants.GENERATING)
                    || (xferId != null
                            && (genSotiSet.contains(xferId) || udgenXferList.contains(xferId))
                            )
                    || (xferId == null
                            && udgenXferList.contains(sotiId)
                            && (msgKind.isMureComm() || msgKind.isSubstrtTrbl())
                            )) {
            // CWK2-0267 SI2 修正終了

                // RE試験中フラグ = "試験中"
                edit.setReSikenFlg(ReSikenFlgConstants.FLAG_ON);
            } else {

                // それ以外の場合: RE試験中フラグ = "未試験"
                edit.setReSikenFlg(ReSikenFlgConstants.FLAG_OFF);
            }

            // CWK2-0267 SI2 修正開始
            //MHH.debug("RE試験中フラグ[" + xferId + "]: " + edit.getReSikenFlg());
            MHH.debug("RE試験中フラグ[" + xferId + ":" + sotiId + "]: " + edit.getReSikenFlg());
            // CWK2-0267 SI2 修正終了
        }


        // RE試験状態変化処理を実行します。

        // 電文中にRE試験発生警報が存在する場合:
        if (!genSotiSet.isEmpty()) {
            editStatChgMsg(ReSikenFlgConstants.FLAG_ON, genSotiSet, context);
        }
        // 電文中にRE試験復旧警報が存在する場合:
        if (!restSotiSet.isEmpty()) {
            editStatChgMsg(ReSikenFlgConstants.FLAG_OFF, restSotiSet, context);
        }


        MHH.debug(FUNCTION_NAME + " 終了");
    }

    /**
     * <p>[概 要] 電文中の情報転送装置ID・監視装置IDを、それぞれのHashSetに振り分けます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param msg 警報情報電文
     * @param genSotiSet RE試験警報発生の監視装置IDセット
     * @param restSotiSet RE試験警報発生の監視装置IDセット
     * @param otherXferSet RE試験警報ではない警報の情報転送装置IDセット
     */
    private void setTargetIdSet(
            EditMsgAlarmInfoBO msg,
            HashSet genSotiSet,
            HashSet restSotiSet,
            HashSet otherXferSet) {

        // 警報情報のリストです。
        EditAlarmInfoList alarmList = msg.getEditAlarmInfoList();

        for (int i = 0; i < alarmList.size(); i++) {

            // 判定に使用する項目を取得します。
            AbstractEditAlarmInfoGroup edit = alarmList.get(i);
            int hehu = edit.getHanteiHeHuFlg();       // 判定後発生・復旧フラグ
            KeihouSbtCd sbt = edit.getAlarmInfoGroup().getKeihouSbtCd();      // 警報種別CD
            String xferId = edit.getAlarmInfoGroup().getXferId().getValue();  // 情報転送装置ID
            String sotiId = edit.getAlarmInfoGroup().getSotiId().getValue();  // 監視装置ID
            // CWK2-0267 SI2 追加行
            MsgKind msgKind = edit.getAlarmInfoGroup().getMsgKind();          // 電文種別

            if (sbt.isRETest()) {
                if (hehu == HeHuFlgConstants.GENERATING) {
                    genSotiSet.add(sotiId);   // RE試験発生警報の監視装置ID(=情報転送装置ID)

                } else if (hehu == HeHuFlgConstants.RESTORATION) {
                    restSotiSet.add(sotiId);  // RE試験復旧警報の監視装置ID(=情報転送装置ID)
                }

            } else {
                if (hehu == HeHuFlgConstants.GENERATING
                        || hehu == HeHuFlgConstants.RESTORATION) {
                    // CWK2-0267 SI2 修正開始
                    //otherXferSet.add(xferId);   // RE試験警報ではない警報の情報転送装置ID
                    if (msgKind.isMureComm() || msgKind.isSubstrtTrbl()) {
                        otherXferSet.add(sotiId);   // RE試験警報ではない警報の情報転送装置ID
                    } else {
                        otherXferSet.add(xferId);   // RE試験警報ではない警報の情報転送装置ID
                    }
                    // CWK2-0267 SI2 修正終了
                }
            }
            // "発生"でも"復旧"でもない警報は処理対象外: どこにも振り分けません。
        }


        // 情報転送装置IDが設定されていない警報を省きます。(発生中警報Eを検索させないため)
        // (SNMPTrap警報はここではじかれます)
        otherXferSet.remove(null);
        // RE試験が発生/復旧している情報転送装置IDは、発生中警報Eを検索する必要がないため、省きます。
        otherXferSet.removeAll(genSotiSet);
        otherXferSet.removeAll(restSotiSet);

        if (MHH.isDebug()) {
            MHH.debug("genSotiSet = " + genSotiSet.toString());
            MHH.debug("restSotiSet = " + restSotiSet.toString());
            MHH.debug("otherXferSet = " + otherXferSet.toString());
        }
    }

    /**
     * <p>[概 要] 発生中警報Eを検索して、RE試験警報が発生している情報転送装置IDを取得します。</p>
     * <p>[詳 細] 電文中にRE試験警報がない情報転送装置が対象です。</p>
     * <p>[備 考] 特にありません。</p>
     * @param otherXferSet RE試験警報ではない警報の情報転送装置IDセット
     * @param context 共有オブジェクト格納オブジェクト
     * @return RE試験警報発生中の情報転送装置IDリスト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    private ArrayList getUdgenRETestXfer(
            HashSet otherXferSet,
            BusinessComponentContext context)
        throws BusinessComponentException {

        // 情報転送装置IDをパラメータにセットします。
        EquipStatSrchKeyBO param = new EquipStatSrchKeyBO();
        param.setXferIdSet(otherXferSet);

        // 検索処理を実行して返します。
        DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);
        AbstractSelectDAO dao = new RETestUdgenXferIdGetDAO();
        ArrayList ret = null;

        try {
            ret = (ArrayList)dao.select(conn, param);

        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        }


        if (MHH.isDebug()) {
            MHH.debug("udgenXferList = " + ret.toString());
        }

        return ret;
    }

    /**
     * <p>[概 要] RE試験状態変化処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param reSikenFlg RE試験中フラグ(発生の場合"試験中"、復旧の場合"未試験")
     * @param sotiIdSet RE試験警報の監視装置IDセット
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    private void editStatChgMsg(
            int reSikenFlg,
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
                // 取得結果のRE試験中フラグを編集して、新しくリストに追加します。
                target.setResikenFlg(reSikenFlg);
                statChgList.add(target);

            // リストにすでにある場合:
            } else {
                // RE試験中フラグを上書き編集します。
                statChg.setResikenFlg(reSikenFlg);
            }
        }

        if (MHH.isDebug()) {
            MHH.debug("AlarmStatChgBO = " + statChgMsg.toString());
        }
    }

    /**
     * <p>[概 要] 発生中のRE試験対象警報の情報を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param sotiIdSet RE試験警報の監視装置IDセット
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
        AbstractSelectDAO dao = new RETestStatChgInfoGetDAO();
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
 * $Log: RETestJudgeBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
