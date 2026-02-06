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
import jp.co.ntt_f.ops.common.constants.TushinCFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.message.eis.node.common.AbstractAlarmInfoGroup;
import jp.co.ntt_f.ops.message.eis.node.items.KeihoSistCd;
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
 * <p>[概 要] M系異常状態変化処理を実行します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2006/7/14 CWK2-0066 PT3 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 島田 文男
 * @author 2006/07/14 野崎 啓史 CWK2-0066 PT3 故障対応
 */
final class MainTrblStatChgBC extends AbstractMonitorMonitoringBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MainTrblStatChgBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(MainTrblStatChgBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "M系異常状態変化処理";


    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public MainTrblStatChgBC(BusinessComponentContext context) {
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

        MHH.debug(FUNCTION_NAME + " 開始");

        // コンテキストから警報情報電文のリストを取り出します。
        EditMsgAlarmInfoBO msg
            = (EditMsgAlarmInfoBO)context.get(MonitoringMsgKeyConstants.EDIT_ALARM_MSG_KEY);
        EditAlarmInfoList alarmList = msg.getEditAlarmInfoList();


        // 電文中の警報ごとに、処理対象をチェックしていきます。
        //  -> 通信異常警報は、同一電文中に同じ装置で複数の警報は存在しないという前提です。
        for (int i = 0; i < alarmList.size(); i++) {

            // 判定に使用する項目を取得します。
            AbstractEditAlarmInfoGroup edit = alarmList.get(i);

            int hehu = edit.getHanteiHeHuFlg();       // 判定後発生・復旧フラグ
            MsgKind msgKind = edit.getAlarmInfoGroup().getMsgKind();       // 電文種別
            KeihoSistCd sist = edit.getAlarmInfoGroup().getKeihoSistCd();  // 警報識別詳細CD

            // 判定後発生・復旧フラグが"発生"、"復旧"以外の場合は処理しません。
            if (hehu != HeHuFlgConstants.GENERATING
                    && hehu != HeHuFlgConstants.RESTORATION) {
                continue;
            }


            // 該当する電文種別の検索処理を実行し、状態変化通知を生成します。

            // (1) MURE通信異常の場合
            if (msgKind.isMureComm()) {

                MHH.debug("処理対象警報: MURE通信異常");
                dao = new MURETrblStatChgInfoGetDAO();
                targetList = getUdgenTargetInfo(dao, edit, context);

                // 通信異常発生の場合は、
                // 自身の警報のＭ系異常中フラグを異常中(1)に更新します。
                if (hehu == HeHuFlgConstants.GENERATING) {
                    edit.setMTroublecFlg(MainDuringTrblFlagConstants.TROUBLE);
                }

                editStatChgMsg(targetList, hehu, context);

            // (2) RE通信異常の場合
            } else if (msgKind.isREComm()) {

                MHH.debug("処理対象警報: RE通信異常");
                dao = new RETrblStatChgInfoGetDAO();
                targetList = getUdgenTargetInfo(dao, edit, context);

                if (hehu == HeHuFlgConstants.GENERATING) {

                    if (edit.getTushincFlg() == TushinCFlgConstants.MASK) {
                        // 通信異常発生かつ、通信異常マスク中の場合は、
                        // 自身の警報を一度Ｍ系異常中とするため、状態変化対象とします。
                        targetList.addAll(getFirstCommTrblTargetInfo(edit, context));
                    } else {
                        // 通信異常発生かつ、通信異常マスク中でない場合は、
                        // 自身の警報のＭ系異常中フラグを異常中(1)に更新します。
                        edit.setMTroublecFlg(MainDuringTrblFlagConstants.TROUBLE);
                    }

                }

                editStatChgMsg(targetList, hehu, context);

            // (3) 業務規制の場合
            // CWK2-0066PT2 修正開始
            // //     -> 業務規制復旧はRE通信異常復旧と同じ電文で来るため、発生の時のみ処理する
            // } else if (msgKind.isRegulation() && (hehu == HeHuFlgConstants.GENERATING)) {
            } else if (msgKind.isRegulation()) {
            // CWK2-0066PT2 修正終了

                MHH.debug("処理対象警報: 業務規制");
                dao = new RETrblStatChgInfoGetDAO();
                targetList = getUdgenTargetInfo(dao, edit, context);

                // 通信異常発生の場合は、
                // 自身の警報のＭ系異常中フラグを異常中(1)に更新します。
                if (hehu == HeHuFlgConstants.GENERATING) {
                    edit.setMTroublecFlg(MainDuringTrblFlagConstants.TROUBLE);
                }

                editStatChgMsg(targetList, hehu, context);

            // (4) ユニット通信異常の場合
            } else if (msgKind.isUnitComm()) {

                MHH.debug("処理対象警報: ユニット通信異常");
                dao = new UnitTrblStatChgInfoGetDAO();
                targetList = getUdgenTargetInfo(dao, edit, context);

                if (hehu == HeHuFlgConstants.GENERATING) {

                    if (edit.getTushincFlg() == TushinCFlgConstants.MASK) {
                        // 通信異常発生かつ、通信異常マスク中の場合は、
                        // 自身の警報を一度Ｍ系異常中とするため、状態変化対象とします。
                        targetList.addAll(getFirstCommTrblTargetInfo(edit, context));
                    } else {
                        // 通信異常発生かつ、通信異常マスク中でない場合は、
                        // 自身の警報のＭ系異常中フラグを異常中(1)に更新します。
                        edit.setMTroublecFlg(MainDuringTrblFlagConstants.TROUBLE);
                    }

                }

                editStatChgMsg(targetList, hehu, context);

            // (5) 装置通信異常の場合
            } else if (msgKind.isGroundInit() || msgKind.isGroundChg()) {
                if (sist.isEquipCommTrbll() || sist.isMluCommTrbl()) {

                    MHH.debug("処理対象警報: 装置通信異常");
                    dao = new EquipTrblStatChgInfoGetDAO();
                    targetList = getUdgenTargetInfo(dao, edit, context);

                    if (hehu == HeHuFlgConstants.GENERATING) {

                        // 装置通信異常発生の場合は、電文中にある同一監視装置の警報も状態変化対象になります。
                        String sotiId = edit.getAlarmInfoGroup().getSotiId().getValue();
                        editThisMsgTarget(sotiId, msg);

                        if (edit.getTushincFlg() == TushinCFlgConstants.MASK) {
                            // 通信異常発生かつ、通信異常マスク中の場合は、
                            // 自身の警報を一度Ｍ系異常中とするため、状態変化対象とします。
                            targetList.addAll(getFirstCommTrblTargetInfo(edit, context));
                        } else {
                            // 通信異常発生かつ、通信異常マスク中でない場合は、
                            // 自身の警報のＭ系異常中フラグを異常中(1)に更新します。
                            edit.setMTroublecFlg(MainDuringTrblFlagConstants.TROUBLE);
                        }

                    }

                    editStatChgMsg(targetList, hehu, context);
                }

            // (6) SNMP装置通信異常の場合
            } else if (msgKind.isSnmpGroundChg()) {
                if (sist.isSnmpCommTrbl()) {

                    MHH.debug("処理対象警報: SNMP装置通信異常");
                    dao = new EquipTrblStatChgInfoGetDAO();
                    targetList = getUdgenTargetInfo(dao, edit, context);

                    if (hehu == HeHuFlgConstants.GENERATING) {

                        if (edit.getTushincFlg() == TushinCFlgConstants.MASK) {
                            // 通信異常発生かつ、通信異常マスク中の場合は、
                            // 自身の警報を一度Ｍ系異常中とするため、状態変化対象とします。
                            targetList.addAll(getFirstCommTrblTargetInfo(edit, context));
                        } else {
                            // 通信異常発生かつ、通信異常マスク中でない場合は、
                            // 自身の警報のＭ系異常中フラグを異常中(1)に更新します。
                            edit.setMTroublecFlg(MainDuringTrblFlagConstants.TROUBLE);
                        }

                    }

                    editStatChgMsg(targetList, hehu, context);
                }

            // (7) 時間しきい値警報か、マクロ警報の場合
            } else if (msgKind.isTimeThrhld() || msgKind.isMacroKeiho()) {

                MHH.debug("処理対象警報: 時間しきい値、マクロ");

                // 通信異常中でも発生する事のある、時間しきい値警報とマクロ警報は、
                // 発生元装置の上位で通信異常が発生していないかを確認し、
                // 警報のＭ系異常中フラグを編集します。
                if (hehu == HeHuFlgConstants.GENERATING) {
                    editMsgMTrblFlg(edit, context);
                }

            }
            // どれにも該当しない警報: 処理対象外です。

        } // 警報ループ おわり

        MHH.debug(FUNCTION_NAME + " 終了");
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
            MHH.debug("発生中の状態変化対象警報はありません。");
        }


        return targetList;
    }

    /**
     * <p>[概 要] 電文中の状態変化対象警報を編集します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param sotiId 当該通信異常警報の監視装置ID
     * @param msg 警報情報電文
     */
    private void editThisMsgTarget(
            String sotiId,
            EditMsgAlarmInfoBO msg) {

        // 電文中の警報ごとに確認していきます。
        EditAlarmInfoList alarmList = msg.getEditAlarmInfoList();

        for (int i = 0; i < alarmList.size(); i++) {

            // 判定に使用する項目を取得します。
            AbstractEditAlarmInfoGroup edit = alarmList.get(i);

            int targetHehu = edit.getHanteiHeHuFlg();       // 判定後発生・復旧フラグ
            KeihouSbtCd targetSbt = edit.getAlarmInfoGroup().getKeihouSbtCd();      // 警報種別CD
            String targetSotiId = edit.getAlarmInfoGroup().getSotiId().getValue();  // 監視装置ID

            // 次の条件に当てはまる警報が対象になります。
            if (targetHehu == HeHuFlgConstants.GENERATING) {   // "発生"
                if (targetSotiId.equals(sotiId)) {             //  かつ 同じ監視装置ID
                    if (targetSbt.isSMJ()                      //  かつ 警報種別CDが"SMJ"
                            || targetSbt.isMJ()                //          もしくは"MJ"
                            || targetSbt.isMN()                //          もしくは"MN"
                            || targetSbt.isPowerfail()) {      //          もしくは"停電"

                        // 対象警報のＭ系異常中フラグを異常中(1)に編集します。
                        edit.setMTroublecFlg(MainDuringTrblFlagConstants.TROUBLE);
                    }
                }
            }
        }

    }

    /**
     * <p>[概 要] 警報情報から状態変化グループを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param edit 警報情報
     * @return 状態変化グループ
     */
    private AlarmStatChgGroup createStatChgGroup(AbstractEditAlarmInfoGroup edit) {

        AlarmStatChgGroup group = new AlarmStatChgGroup();

        // ここでセットしていない項目はnullのままです。
        AbstractAlarmInfoGroup alarm = edit.getAlarmInfoGroup();
        group.setSitenCd(alarm.getSitenCd().getValue());                //  3 ブロック支店CD
        group.setEigyoCd(alarm.getEigyoCd().getValue());                //  4 県域支店CD
        group.setScCd(alarm.getScCd().getValue());                      //  5 サービスセンタCD
        group.setBillId(alarm.getBillId().getValue());                  //  6 ビルID
        group.setGenId(edit.getKeihoId());                              //  7 発生警報ID
        group.setHeHuFlg(HeHuFlgConstants.GENERATING);                  //  9 発生・復旧フラグ = "発生"
        group.setSotiId(alarm.getSotiId().getValue());                  // 10 監視装置ID
        group.setSSisnkaiCd(alarm.getSisnkaiSoCd().getValue());         // 11 監視設備資産管理会社CD <- (装置)
        group.setSinsetuFlg(alarm.getSinsetuFlg().getValue());          // 14 新設試験中モードフラグ
        group.setKeihoSibtCd(alarm.getKeihoSibtCd().getValue());        // 25 警報識別CD
        group.setKeihoSistCd(alarm.getKeihoSistCd().getValue());        // 26 警報識別詳細CD
        group.setKeihousbtCd(alarm.getKeihouSbtCd().getValue());        // 27 警報種別CD
        group.setKeihouCd(alarm.getKeihouCd().getValue());              // 28 警報内容CD
        group.setTikitansisbtCd(alarm.getTikitansiSbtCd().getValue());  // 29 地気端子種別CD

        return group;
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

        if (hehu == HeHuFlgConstants.GENERATING) {
            // 契機が発生警報の場合: "異常中"
            mTroublecFlg = MainDuringTrblFlagConstants.TROUBLE;
        } else {
            // 復旧警報の場合: "正常"
            mTroublecFlg = MainDuringTrblFlagConstants.NORMAL;
        }


        // コンテキストから設備状態変化通知のリストを取り出します。
        AlarmStatChgBO statChgMsg
            = (AlarmStatChgBO)context.get(EquipStatUpdBC.EQUIP_STAT_CHG_MSG_KEY);
        AlarmStatChgList statChgList = statChgMsg.getAlarmStatChgList();

        // 設備状態変化通知に対象警報の情報を追加していきます。
        for (int targetIdx = 0; targetIdx < targetList.size(); targetIdx++) {

            AlarmStatChgGroup target = (AlarmStatChgGroup)targetList.get(targetIdx);
            long targetGenId = target.getGenId();   // 発生警報ID

            // リスト中に、同じ発生警報IDのものがすでにあるかどうかしらべます。
            AlarmStatChgGroup statChg = null;
            for (int statChgIdx = 0; statChgIdx < statChgList.size(); statChgIdx++) {
                if (targetGenId == statChgList.get(statChgIdx).getGenId()) {
                    statChg = statChgList.get(statChgIdx);
                    break;
                }
            }

            // リスト中にはなかった場合:
            if (statChg == null) {
                // M系異常中フラグを編集して、新しくリストに追加します。
                target.setMTroublecFlg(mTroublecFlg);
                statChgList.add(target);

            // リストにすでにある場合:
            } else {
                // M系異常中フラグを上書き編集します。
                statChg.setMTroublecFlg(mTroublecFlg);
            }
        }

        if (MHH.isDebug()) {
            MHH.debug("AlarmStatChgBO = " + statChgMsg.toString());
        }
    }

    /**
     * <p>[概 要] 発生中の初回通信異常警報の状態変化グループを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param edit 処理対象の警報情報
     * @param context 共有オブジェクト格納オブジェクト
     * @return 検索結果(状態変化グループのリスト)
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    private ArrayList getFirstCommTrblTargetInfo(
            AbstractEditAlarmInfoGroup edit,
            BusinessComponentContext context)
        throws BusinessComponentException {

        // 検索結果を格納します。
        ArrayList targetList = new ArrayList();
        ArrayList selectRet = null;

        AlarmStatChgGroup group = createStatChgGroup(edit);

        FirstCommTrblAlarmIdGetDAO dao = new FirstCommTrblAlarmIdGetDAO();

        // 検索処理を実行します。
        DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);
        try {
            selectRet = (ArrayList)dao.select(conn, group);

        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        }

        if (selectRet.isEmpty()) {
            if (MHH.isDebug()) {
                MHH.debug("警報(" + group.getGenId() + ")の初回通信異常警報ＩＤが取得できませんでした。");
            }
        } else {
            group.setGenId(((Long)selectRet.get(0)).longValue());
            targetList.add(group);
        }

        return targetList;
    }

    /**
     * <p>[概 要] 警報のＭ系異常フラグを、最新の状態に更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param edit 処理対象の警報情報
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    private void editMsgMTrblFlg(
            AbstractEditAlarmInfoGroup edit,
            BusinessComponentContext context)
        throws BusinessComponentException {

        // 検索結果を格納します。
        ArrayList targetList = null;

        UpperEquipCommTrblGetDAO dao = new UpperEquipCommTrblGetDAO();

        // 検索処理を実行します。
        DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);
        try {
            targetList = (ArrayList)dao.select(conn, edit);

        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        }

        if (((Integer)targetList.get(0)).intValue() > 0) {
            edit.setMTroublecFlg(MainDuringTrblFlagConstants.TROUBLE);
            if (MHH.isDebug()) {
                MHH.debug("警報(" + edit.getKeihoId() + ")は、通信異常中に発生したので、Ｍ系異常フラグを更新しました。");
            }
        }

    }

}

/*
 * $Log: MainTrblStatChgBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
