package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.maskmanage.maskmanage;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashSet;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.HeHuFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihoMskPosFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihoMskcFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.message.eis.node.items.KeihoMskFlg;
import jp.co.ntt_f.ops.message.eis.node.items.KeihouSbtCd;
import jp.co.ntt_f.ops.message.eis.node.items.TikitansiSbtCd;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.common.AbstractMonitorMonitoringBC;
import jp.co.ntt_f.ops.monitoring.common.constants.MaskManageMsgKeyConstants;
import jp.co.ntt_f.ops.monitoring.common.constants.MonitoringMsgKeyConstants;
import jp.co.ntt_f.ops.monitoring.common.message.EditMsgAlarmInfoBO;
import jp.co.ntt_f.ops.monitoring.common.message.common.AbstractEditAlarmInfoGroup;
import jp.co.ntt_f.ops.monitoring.common.message.group.EditAlarmInfoList;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 警報マスクを判定するビジネスコンポーネントです。</p>
 * <p>[詳 細] マスク管理機能内において使用します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2007/01/24 v2_2-08 変更</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 島田 文男
 * @author 2007/01/24 小分校光浩 v2_2-08変更
 */
final class AlarmMaskJudgeBC extends AbstractMonitorMonitoringBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AlarmMaskJudgeBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "警報マスク判定処理";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(AlarmMaskJudgeBC.class);


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public AlarmMaskJudgeBC(BusinessComponentContext context) {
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


        // 処理対象のビルIDを保存します。
        HashSet genBilSet = new HashSet();         // 中断警報発生のビル
        HashSet restBilSet = new HashSet();        // 中断警報復旧のビル


        // コンテキストからDB接続を取り出します。
        DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

        // 発生警報の警報マスク中フラグを取得するクラスです。
        AbstractSelectDAO stateGetDAO = new AlarmMaskGenStateGetDAO();


        // コンテキストから警報情報のリストを取り出します。
        EditMsgAlarmInfoBO msg
            = (EditMsgAlarmInfoBO)context.get(MonitoringMsgKeyConstants.EDIT_ALARM_MSG_KEY);
        EditAlarmInfoList alarmList = msg.getEditAlarmInfoList();

        try {

            for (int i = 0; i < alarmList.size(); i++) {

                // 判定に使用する項目を取得します。
                AbstractEditAlarmInfoGroup edit = alarmList.get(i);

                int hehu = edit.getHanteiHeHuFlg();       // 判定後発生・復旧フラグ
                KeihoMskFlg keihoMskFlg = edit.getAlarmInfoGroup().getKeihoMskFlg();  // 警報マスクフラグ
                String bilId = edit.getAlarmInfoGroup().getBillId().getValue();       // ビルID


                // 判定後発生・復旧フラグが"発生"、"復旧"以外の場合は以後の処理をしません。
                if (hehu != HeHuFlgConstants.GENERATING
                        && hehu != HeHuFlgConstants.RESTORATION) {
                    continue;
                }

                // (a) 警報マスク対象外: 警報マスクフラグが"対象外""中断"の場合
                if (keihoMskFlg.isNonTarget() || keihoMskFlg.isSuspend()) {
                    MHH.debug("警報マスク対象外");
                    if (hehu == HeHuFlgConstants.GENERATING) {

                        edit.setKeihoMskcFlg(KeihoMskcFlgConstants.NOMAL);      // "通常"

                    } else if (hehu == HeHuFlgConstants.RESTORATION) {

                        // 発生警報の警報マスク中フラグを取得します。
                        ArrayList resultList = (ArrayList)stateGetDAO.select(conn, edit);

                        int keihoMskcFlg = ((Integer)resultList.get(0)).intValue();

                        edit.setKeihoMskcFlg(keihoMskcFlg);

                    }
                }

                // (b) 抑止対象発生/復旧判定処理: 警報マスクフラグが"対象"の場合
                if (keihoMskFlg.isTarget()) {
                    // 電文の警報マスク中フラグを編集します。
                    editDeterAlarm(edit, context);
                    MHH.debug("抑止対象警報");
                }

                // (c) 中断警報発生処理: 警報マスクフラグが"中断"かつ"発生"の場合
                if (hehu == HeHuFlgConstants.GENERATING
                        && keihoMskFlg.isSuspend()) {

                    genBilSet.add(bilId);   // ビルIDを保存します。
                    // 処理対象となる子ビルの存在を確認し、存在する場合は処理対象に追加します。
                    genBilSet.addAll(getChildBilId(edit, context));
                }

                // (d) 中断警報復旧処理: 警報マスクフラグが"中断"かつ"復旧"の場合
                if (hehu == HeHuFlgConstants.RESTORATION
                        && keihoMskFlg.isSuspend()) {
                    restBilSet.add(bilId);   // ビルIDを保存します。
                }


                MHH.debug("警報マスク中フラグ：" + edit.getKeihoMskcFlg());

            } // 警報ループ おわり

        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        }

        // 子処理を実行するビジネスコンポーネントです。
        IBusinessComponent bc = null;

        // 処理対象となるビルIDが存在する場合: 子処理を実行します。
        if (!genBilSet.isEmpty()) {
            // (c) 中断警報発生処理
            context.put(MaskManageMsgKeyConstants.SUSPEND_BIL, genBilSet);
            bc = new AlarmMaskSuspendGenBC(context);
            bc.action();
        }

        if (!restBilSet.isEmpty()) {
            // (d) 中断警報復旧処理
            context.put(MaskManageMsgKeyConstants.SUSPEND_BIL, restBilSet);
            bc = new AlarmMaskSuspendRestBC(context);
            bc.action();
        }


        if (MHH.isDebug()) {
            MaskManageWorkAreaBO workArea
                = (MaskManageWorkAreaBO)context.get(MaskManageWorkAreaBO.MESSAGE_KEY);
            MHH.debug(workArea.getFlgPosChgNoticeInfo().toString());
            MHH.debug(workArea.getMultiFlgJudgeInfo().toString());
        }

        MHH.debug(FUNCTION_NAME + " 終了");
    }

    /**
     * <p>[概 要] 抑止対象警報の警報マスク中フラグを編集します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param edit 警報情報
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    private void editDeterAlarm(
            AbstractEditAlarmInfoGroup edit,
            BusinessComponentContext context)
        throws BusinessComponentException {

        // ワークエリアから警報マスク状態のリストを取り出します。
        MaskManageWorkAreaBO workArea
            = (MaskManageWorkAreaBO)context.get(MaskManageWorkAreaBO.MESSAGE_KEY);
        ArrayList maskStatList = workArea.getMskPos().getKeihouMskPosList();

        // リストからこの監視装置の警報マスク状態を取得します。
        String sotiId = edit.getAlarmInfoGroup().getSotiId().getValue();
        AlarmMaskStatGroupBO maskStat = null;

        for (int i = 0; i < maskStatList.size(); i++) {
            maskStat = (AlarmMaskStatGroupBO)maskStatList.get(i);
            if (sotiId.equals(maskStat.getSotiId())) {
                break;   // 見つかったらもう探さない
            }
        }


        // 警報マスク対象警報で監視装置状態管理Eにレコードがなかった場合、ここでエラーになります。

        int hehu = edit.getHanteiHeHuFlg();   // 判定後発生・復旧フラグ

        // "発生"の場合:
        if (hehu == HeHuFlgConstants.GENERATING) {

            if (maskStat.getKeihoMskPosFlg() == KeihoMskPosFlgConstants.FLG_MSK) {
                // 警報マスク状態フラグが"マスク中"の場合:
                edit.setKeihoMskcFlg(KeihoMskcFlgConstants.MASK);   // "マスク中"
            } else {
                // それ以外の場合:
                edit.setKeihoMskcFlg(KeihoMskcFlgConstants.NOMAL);  // "通常"
            }

        // "復旧"の場合:
        } else if (hehu == HeHuFlgConstants.RESTORATION) {

            // 発生中警報Eから警報マスク中フラグを取得します。
            DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);
            AbstractSelectDAO flgGetDAO = new KeihoMskcFlgGetDAO();
            ArrayList ret;
            try {
                ret = (ArrayList)flgGetDAO.select(conn, edit);

            } catch (SQLException sqlEx) {
                throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
            }


            int keihoMskcFlg = ((Integer)ret.get(0)).intValue();

            // 取得した警報マスク中フラグが"通常"だった場合:
            if (keihoMskcFlg == KeihoMskcFlgConstants.NOMAL) {
                edit.setKeihoMskcFlg(KeihoMskcFlgConstants.NOMAL);  // "通常"

            // "マスク中"だった場合:
            } else if (keihoMskcFlg == KeihoMskcFlgConstants.MASK) {

                if (maskStat.getKeihoMskPosFlg() == KeihoMskPosFlgConstants.FLG_MSK) {
                    // 警報マスク状態フラグが"マスク中"の場合:
                    edit.setKeihoMskcFlg(KeihoMskcFlgConstants.MASK);   // "マスク中"
                } else {
                    // それ以外の場合:
                    edit.setKeihoMskcFlg(KeihoMskcFlgConstants.NOMAL);  // "通常"
                }
            }
            // それ以外の場合はないはずです。
        }
    }

    /**
     * <p>[概 要] 中断警報発生処理の対象となる子ビルIDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param edit 警報情報
     * @param context 共有オブジェクト格納オブジェクト
     * @return 子ビルIDセット
     */
    private HashSet getChildBilId(
            AbstractEditAlarmInfoGroup edit,
            BusinessComponentContext context) {

        // 返値を格納します。
        HashSet childBilSet = new HashSet();


        // コンテキストからワークエリアを取り出します。
        MaskManageWorkAreaBO workArea
            = (MaskManageWorkAreaBO)context.get(MaskManageWorkAreaBO.MESSAGE_KEY);

        // v2_2-08 変更開始
        // 警報情報から判定に使う項目を取り出します。
        String alarmBilId = edit.getAlarmInfoGroup().getBillId().getValue();  // ビルID
//        KeihouSbtCd sbt = edit.getAlarmInfoGroup().getKeihouSbtCd();          // 警報種別CD
        TikitansiSbtCd tiki = edit.getAlarmInfoGroup().getTikitansiSbtCd();   // 地気端子種別CD

        if (MHH.isDebug()) {
            MHH.debug("v2_2-08 電力共有ビルを検索する処理をスキップします");   
        }
//        // 1) 警報種別CD = "停電"の場合、電力共有子ビルを追加します。
//        if (sbt.isPowerfail()) {
//            ArrayList comElecBilList
//                = workArea.getComElecBilInfo().getComElecBilInfoList();
//
//            for (int i = 0; i < comElecBilList.size(); i++) {
//                ComElecBilInfoGroupBO comElec = (ComElecBilInfoGroupBO)comElecBilList.get(i);
//                String bilId = comElec.getBilId();
//
//                // この警報情報のビルIDと一致すれば、その子ビル情報を取得します。
//                if (bilId.equals(alarmBilId)) {
//                    ArrayList comElecChildList = comElec.getChildBilInfoList();
//                    for (int childIndex = 0; childIndex < comElecChildList.size(); childIndex++) {
//                        // 子ビルIDをビルIDセットに追加します。
//                        ComElecChildBilInfoGroupBO elecChild
//                            = (ComElecChildBilInfoGroupBO)comElecChildList.get(childIndex);
//                        childBilSet.add(elecChild.getChildBilId());
//                    }
//                    break;    // 見つけたらもう探さない
//                }
//            }
//        }
        // v2_2-08 変更終了

        // 2) 地気端子種別CD = "エンジン故障""エンジン運転"の場合、エンジン共有子ビルを追加します。
        if (tiki.isEngTrbl() || tiki.isEngWork()) {
            ArrayList comEngBilList
                = workArea.getComEngBilInfo().getComEngBilInfoList();

            for (int i = 0; i < comEngBilList.size(); i++) {
                ComEngBilInfoGroupBO comEng = (ComEngBilInfoGroupBO)comEngBilList.get(i);
                String bilId = comEng.getBilId();

                // この警報情報のビルIDと一致すれば、その子ビル情報を取得します。
                if (bilId.equals(alarmBilId)) {
                    ArrayList comEngChildList = comEng.getChildBilInfoList();
                    for (int childIndex = 0; childIndex < comEngChildList.size(); childIndex++) {
                        // 子ビルIDをビルIDセットに追加します。
                        ComEngChildBilInfoGroupBO engChild
                            = (ComEngChildBilInfoGroupBO)comEngChildList.get(childIndex);
                        childBilSet.add(engChild.getChildBilId());
                    }
                    break;    // 見つけたらもう探さない
                }
            }
        }

        // 3) 装置共有子ビルを追加します。
        ArrayList comLowerList = workArea.getLowerSotiInfo().getLowerEquipInfoList();

        for (int i = 0; i < comLowerList.size(); i++) {
            LowerComEquipInfoGroupBO lower = (LowerComEquipInfoGroupBO)comLowerList.get(i);
            // 装置共有子ビルは、ワーク内のすべてのビルが対象になります。
            childBilSet.add(lower.getChildBilId());
        }


        // 子ビルが存在しない場合は、空のセットが返ります。
        return childBilSet;
    }
}

/*
 * $Log: AlarmMaskJudgeBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
