package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.alarmanalyze.equipstat;

import java.sql.SQLException;
import java.util.ArrayList;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.HeHuFlgConstants;
import jp.co.ntt_f.ops.common.constants.MainDuringTrblFlagConstants;
import jp.co.ntt_f.ops.common.constants.MbFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
//CW31-0454SI 追加開始
import jp.co.ntt_f.ops.message.eis.node.items.KeihouSbtCd;
//CW31-0454SI 追加終了
import jp.co.ntt_f.ops.message.eis.node.items.KeihoSistCd;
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
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.common.BkupEquipTrblStatChgInfoGetDAO;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.common.BkupMURETrblStatChgInfoGetDAO;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.common.BkupRETrblStatChgInfoGetDAO;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.common.BkupSNMPTrblStatChgInfoGetDAO;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.common.BkupUnitTrblStatChgInfoGetDAO;

/**
 * <p>[概 要] B系発生中警報に対する状態変化電文生成処理を実行します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2007/11/6 v3_1-43 新規
 *            2008/3/3  CW31-0319SI 修正
 *            2008/4/8  CW32-0454SI 修正</p>
 * <p>Copyright(c) 2007,2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/11/6 宮澤 宇寛 初版
 * @author 2008/3/3  宮澤 宇寛 CW31-0319SI 修正
 * @author 2008/4/8  宮澤 宇寛 CW32-0454SI 修正
 */
final class BkupStatChgBC extends AbstractMonitorMonitoringBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BkupStatChgBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(BkupStatChgBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "B系異常状態変化処理";


    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public BkupStatChgBC(BusinessComponentContext context) {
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

        // 検索処理を実行するDAOオブジェクトです。
        AbstractSelectDAO dao = null;
        // 状態変化対象の警報情報を格納します。
        ArrayList targetList = null;

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + " 開始");
        }

        // コンテキストから警報情報電文のリストを取り出します。
        EditMsgAlarmInfoBO msg
            = (EditMsgAlarmInfoBO)context.get(MonitoringMsgKeyConstants.EDIT_ALARM_MSG_KEY);
        EditAlarmInfoList alarmList = msg.getEditAlarmInfoList();

        //１．電文の警報件数分、処理２～６を行う。
        // 電文中の警報ごとに、処理対象をチェックしていきます。
        for (int i = 0; i < alarmList.size(); i++) {

            // 判定に使用する項目を取得します。
            AbstractEditAlarmInfoGroup edit = alarmList.get(i);

            // 判定後発生・復旧フラグ
            int hehu = edit.getHanteiHeHuFlg();

            // 電文種別
            MsgKind msgKind = edit.getAlarmInfoGroup().getMsgKind();

            // 警報識別詳細CD
            KeihoSistCd sist = edit.getAlarmInfoGroup().getKeihoSistCd();

            //CW31-0454SI 追加開始
            // 警報種別ＣＤ
            KeihouSbtCd sbt = edit.getAlarmInfoGroup().getKeihouSbtCd();
            //CW31-0454SI 追加終了

            // 判定後発生・復旧フラグが"発生"、"復旧"以外の場合は処理しません。
            //電文・判定後発生・復旧フラグ　＝　発生、復旧の場合
            if (hehu != HeHuFlgConstants.GENERATING
                    && hehu != HeHuFlgConstants.RESTORATION) {
                continue;
            }

            // 該当する電文種別の検索処理を実行し、状態変化通知を生成します。
            //CW31-0454SI 変更開始
            // 電文・電文種別＝ＭＵＲＥ通信異常の場合
            //if (msgKind.isMureComm()) {

                //if (MHH.isDebug()) {
                    //MHH.debug("処理対象警報: MURE通信異常");
                //}

            // 電文・電文種別＝ＭＵＲＥ通信異常または
            //基板異常かつ、電文・警報種別ＣＤ＝通信異常の場合
            if (msgKind.isMureComm()
                || (msgKind.isSubstrtTrbl() && sbt.isCommTrbl())) {

                if (MHH.isDebug()) {
                    MHH.debug("処理対象警報: MURE通信異常、基板異常");
                }
                //CW31-0454SI 変更終了

                //ＭＵＲＥ配下のＭ系異常状態変化対象警報検索（Ｂ系監視中）
                dao = new BkupMURETrblStatChgInfoGetDAO();

                //２．１　ＭＵＲＥ配下のＭ系異常状態変化対象Ｂ系警報を取得する
                targetList = getUdgenTargetInfo(dao, edit, context);

                //CW31-0454SI 削除開始
                //２．２．１　電文・判定後発生・復旧フラグが発生の場合
                //if (hehu == HeHuFlgConstants.GENERATING) {
                //
                //    //Ｍ系異常中フラグに“２：Ｂ系監視中”を設定する。
                //    edit.setMTroublecFlg(MainDuringTrblFlagConstants.BKUP_MONITORING);
                //
                //２．２．２　電文・判定後発生・復旧フラグが復旧の場合
                //} else if (hehu == HeHuFlgConstants.RESTORATION) {
                //
                //    //Ｍ系異常中フラグに“０：通常”を設定する。
                //    edit.setMTroublecFlg(MainDuringTrblFlagConstants.NORMAL);
                //}
                //CW31-0454SI 削除終了

                //状態変化通知の生成
                editStatChgMsg(targetList, hehu, context);


            //電文・電文種別＝RE通信異常、業務規制の場合
            //電文・判定後発生・復旧フラグ＝発生、復旧かつ業務規制の場合
            } else if (((msgKind.isREComm() && hehu == HeHuFlgConstants.GENERATING))
                       || msgKind.isRegulation()) {

                if (MHH.isDebug()) {
                    MHH.debug("処理対象警報: RE通信異常");
                }

                //ＲＥ配下のＭ系異常状態変化対象警報検索（Ｂ系監視中）
                dao = new BkupRETrblStatChgInfoGetDAO();

                //３．１　ＲＥ配下のＭ系異常状態変化対象Ｂ系警報を取得する。
                targetList = getUdgenTargetInfo(dao, edit, context);

                //CW31-0454SI 削除開始
                //３．２．１　電文・判定後発生・復旧フラグが発生の場合
                //if (hehu == HeHuFlgConstants.GENERATING) {
                //
                //    //Ｍ系異常中フラグに“２：Ｂ系監視中”を設定する。
                //    edit.setMTroublecFlg(MainDuringTrblFlagConstants.BKUP_MONITORING);
                //
                //３．２．２　電文・判定後発生・復旧フラグが復旧の場合
                //} else if (hehu == HeHuFlgConstants.RESTORATION) {
                //
                //    //Ｍ系異常中フラグに“０：通常”を設定する。
                //    edit.setMTroublecFlg(MainDuringTrblFlagConstants.NORMAL);
                //}
                //CW31-0454SI 削除終了

                //状態変化通知の生成
                editStatChgMsg(targetList, hehu, context);

            //電文・判定後発生・復旧フラグ＝発生、
            //電文・電文種別＝ユニット通信異常の場合
            } else if (hehu == HeHuFlgConstants.GENERATING && msgKind.isUnitComm()) {

                if (MHH.isDebug()) {
                    MHH.debug("処理対象警報: ユニット通信異常");
                }

                //ユニット配下のＭ系異常状態変化対象警報検索（Ｂ系監視中）
                dao = new BkupUnitTrblStatChgInfoGetDAO();

                //４．１　ユニット通信異常時のＭ系異常状態変化対象Ｂ系警報を取得する。
                targetList = getUdgenTargetInfo(dao, edit, context);

                //CW31-0454SI 削除開始
                //４．２．１　電文・判定後発生・復旧フラグが発生の場合
                //if (hehu == HeHuFlgConstants.GENERATING) {
                //
                //    //Ｍ系異常中フラグに“２：Ｂ系監視中”を設定する。
                //    edit.setMTroublecFlg(MainDuringTrblFlagConstants.BKUP_MONITORING);
                //
                //４．２．２　電文・判定後発生・復旧フラグが復旧の場合
                //} else if (hehu == HeHuFlgConstants.RESTORATION) {
                //
                //    //Ｍ系異常中フラグに“０：通常”を設定する。
                //    edit.setMTroublecFlg(MainDuringTrblFlagConstants.NORMAL);
                //}
                //CW31-0454SI 削除終了

                //状態変化通知の生成
                editStatChgMsg(targetList, hehu, context);

            //電文・判定後発生・復旧フラグ＝発生、
            //電文・電文種別＝地気初期、地気変化
            } else if (hehu == HeHuFlgConstants.GENERATING
                    && (msgKind.isGroundInit() || msgKind.isGroundChg())) {
                //電文・警報識別詳細ＣＤ　＝　装置通信異常、Ｍ／Ｌ－Ｕ通信異常
                if (sist.isEquipCommTrbll() || sist.isMluCommTrbl()) {

                    if (MHH.isDebug()) {
                        MHH.debug("処理対象警報: 装置通信異常、Ｍ／Ｌ－Ｕ通信異常");
                    }

                    //監視装置のＭ系異常状態変化対象Ｂ系警報検索（ＳＮＭＰ除く）（Ｂ系監視中）
                    dao = new BkupEquipTrblStatChgInfoGetDAO();

                    //５．１　監視装置のＭ系異常状態変化対象Ｂ系警報を取得する。
                    targetList = getUdgenTargetInfo(dao, edit, context);

                    //CW31-0454SI 削除開始
                    //５．２．１　電文・判定後発生・復旧フラグが発生の場合
                    //if (hehu == HeHuFlgConstants.GENERATING) {
                    //
                    //    Ｍ系異常中フラグに“２：Ｂ系監視中”を設定する。
                    //    edit.setMTroublecFlg(MainDuringTrblFlagConstants.BKUP_MONITORING);
                    //
                    //５．２．２　電文・判定後発生・復旧フラグが復旧の場合
                    //} else if (hehu == HeHuFlgConstants.RESTORATION) {
                    //
                    //    //Ｍ系異常中フラグに“０：通常”を設定する。
                    //    edit.setMTroublecFlg(MainDuringTrblFlagConstants.NORMAL);
                    //}
                    //CW31-0454SI 削除終了

                    //状態変化通知の生成
                    editStatChgMsg(targetList, hehu, context);
                }

            //電文・判定後発生・復旧フラグ＝発生、
            //電文・電文種別＝SNMP地気変化
            } else if (hehu == HeHuFlgConstants.GENERATING && msgKind.isSnmpGroundChg()) {
                //電文・警報識別詳細ＣＤ　＝　SNMP装置通信異常
                if (sist.isSnmpCommTrbl()) {

                    if (MHH.isDebug()) {
                        MHH.debug("処理対象警報: SNMP装置通信異常");
                    }

                    //監視装置のＭ系異常状態変化対象Ｂ系警報検索（ＳＮＭＰ）（Ｂ系監視中）
                    dao = new BkupSNMPTrblStatChgInfoGetDAO();

                    //６．１　監視装置のＭ系異常状態変化対象Ｂ系警報を取得する。
                    targetList = getUdgenTargetInfo(dao, edit, context);

                    //CW31-0454SI 削除開始
                    //６．２．１　電文・判定後発生・復旧フラグが発生の場合
                    //if (hehu == HeHuFlgConstants.GENERATING) {
                    //
                    //    //Ｍ系異常中フラグに“２：Ｂ系監視中”を設定する。
                    //    edit.setMTroublecFlg(MainDuringTrblFlagConstants.BKUP_MONITORING);
                    //
                    //６．２．２　電文・判定後発生・復旧フラグが復旧の場合
                    //} else if (hehu == HeHuFlgConstants.RESTORATION) {
                    //
                    //    //Ｍ系異常中フラグに“０：通常”を設定する。
                    //    edit.setMTroublecFlg(MainDuringTrblFlagConstants.NORMAL);
                    //}
                    //CW31-0454SI 削除終了

                    //状態変化通知の生成
                    editStatChgMsg(targetList, hehu, context);
                }
            }
            if (MHH.isDebug()) {
                MHH.debug("警報情報電文.Ｍ系異常中フラグ=" + edit.getMTroublecFlg());
            }
        } // 警報ループ おわり

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + " 終了");
        }
    }

    /**
     * <p>[概 要] 発生中の状態変化対象警報を検索します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param dao 検索処理を実行するDAOオブジェクト
     * @param edit 処理対象の警報情報
     * @param context 共有オブジェクト格納オブジェクト
     * @return 検索結果(状態変化グループのリスト)
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    private ArrayList getUdgenTargetInfo(
            AbstractSelectDAO dao,
            AbstractEditAlarmInfoGroup edit,
            BusinessComponentContext context)
        throws BusinessComponentException {

        // 検索結果を格納します。
        ArrayList targetList = null;


        // 検索処理を実行します。
        DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);
        try {
            targetList = (ArrayList)dao.select(conn, edit);

        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        }

        if (targetList.isEmpty()) {

            if (MHH.isDebug()) {
                MHH.debug("発生中の状態変化対象警報はありません。");
            }
        }

        return targetList;
    }

    /**
     * <p>[概 要] 状態変化通知を生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param targetList 状態変化対象(状態変化グループ)のリスト
     * @param hehu 発生・復旧フラグ
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    private void editStatChgMsg(
            ArrayList targetList,
            int hehu,
            BusinessComponentContext context)
        throws BusinessComponentException {

        // 対象がなければ何もしません。
        if (targetList.isEmpty()) {
            return;
        }

        // M系異常中フラグを判定します。
        int mTroublecFlg;
        int mbFlg;
        //発生・復旧フラグによってＭ系異常中フラグに設定する値を判定します。
        if (hehu == HeHuFlgConstants.GENERATING) {
            // 契機が発生警報の場合:"B系監視中"
            mTroublecFlg = MainDuringTrblFlagConstants.BKUP_MONITORING;

            //CW31-0319SI 削除開始
            //Ｍ系・簡易ＲＥ識別フラグ：1（簡易ＲＥ）
            //mbFlg = MbFlgConstants.BKUPRE;
            //CW31-0319SI 削除終了

        } else {
            // 復旧警報の場合: "正常"
            mTroublecFlg = MainDuringTrblFlagConstants.NORMAL;

            //CW31-0319SI 削除開始
            //Ｍ系・簡易ＲＥ識別フラグ：0（Ｍ系）
            //mbFlg = MbFlgConstants.M;
            //CW31-0319SI 削除終了
        }

        // コンテキストから設備状態変化通知のリストを取り出します。
        AlarmStatChgBO statChgMsg
            = (AlarmStatChgBO)context.get(EquipStatUpdBC.EQUIP_STAT_CHG_MSG_KEY);
        AlarmStatChgList statChgList = statChgMsg.getAlarmStatChgList();

        // 設備状態変化通知に対象警報の情報を追加していきます。
        for (int targetIdx = 0; targetIdx < targetList.size(); targetIdx++) {

            AlarmStatChgGroup target = (AlarmStatChgGroup)targetList.get(targetIdx);

            //M系異常中フラグを設定します。
            target.setMTroublecFlg(mTroublecFlg);

            //CW31-0319SI 修正開始
            //Ｍ系・簡易ＲＥ識別フラグを設定します。
            //target.setMbFlg(mbFlg);

            //Ｍ系・簡易ＲＥ識別フラグに１（簡易ＲＥ）を設定します。
            target.setMbFlg(MbFlgConstants.BKUPRE);
            //CW31-0319SI 修正終了

            //設備状態変化通知に状態変化グループを追加します。
            statChgList.add(target);
        }
        if (MHH.isDebug()) {
            MHH.debug("AlarmStatChgBO = " + statChgMsg.toString());
        }
    }
}
/*
 * $Log: BkupStatChgBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
