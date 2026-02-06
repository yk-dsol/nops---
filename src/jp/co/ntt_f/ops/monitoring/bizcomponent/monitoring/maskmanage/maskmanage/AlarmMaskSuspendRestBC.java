package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.maskmanage.maskmanage;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashSet;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.HeHuFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihoMskSetupFlgConstants;
import jp.co.ntt_f.ops.common.constants.MessageKindConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractInsertDAO;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.AbstractUpdateDAO;
import jp.co.ntt_f.ops.message.eis.node.items.KeihoMskFlg;
// CWK2-0116 MA 修正開始
import jp.co.ntt_f.ops.message.eis.node.items.KeihouSbtCd;
//import jp.co.ntt_f.ops.message.eis.node.items.KeihoSistCd;
//import jp.co.ntt_f.ops.message.eis.node.items.MsgKind;
//CWK2-0116 MA 修正終了
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.common.AbstractMonitorMonitoringBC;
import jp.co.ntt_f.ops.monitoring.common.constants.MaskManageMsgKeyConstants;
import jp.co.ntt_f.ops.monitoring.common.constants.MonitoringMsgKeyConstants;
import jp.co.ntt_f.ops.monitoring.common.message.EditMsgAlarmInfoBO;
import jp.co.ntt_f.ops.monitoring.common.message.common.AbstractEditAlarmInfoGroup;
import jp.co.ntt_f.ops.monitoring.common.message.group.EditAlarmInfoList;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 警報マスク中断警報が復旧した場合の処理を行います。</p>
 * <p>[詳 細] マスク管理機能内において使用します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2006/08/31 CWK2-0128 MA 対応。
 *            2006/10/25 CWK2-0116 MA 対応。</p>
 * <p>[履 歴] 2007/01/24 v2_2-08 変更</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 島田 文男
 * @author 2006/08/31 鈴木 加奈 CWK2-0128 MA 故障対応
 * @author 2006/10/25 鈴木 加奈 CWK2-0116 MA 故障対応
 * @author 2007/01/24 小分校光浩 v2_2-08変更
 */
final class AlarmMaskSuspendRestBC extends AbstractMonitorMonitoringBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AlarmMaskSuspendRestBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "警報マスク中断警報復旧処理";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(AlarmMaskSuspendRestBC.class);


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public AlarmMaskSuspendRestBC(BusinessComponentContext context) {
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


        // コンテキストから処理対象のビルIDセットを取り出します。
        HashSet bilIdSet = (HashSet)context.get(MaskManageMsgKeyConstants.SUSPEND_BIL);

        if (MHH.isDebug()) {
            MHH.debug("受信ビル: " + bilIdSet.toString());
        }


        // 子ビルが存在する場合、処理対象に追加します。
        ArrayList recvBilList = new ArrayList(bilIdSet);

        for (int i = 0; i < recvBilList.size(); i++) {
            String bilId = (String)recvBilList.get(i);
            bilIdSet.addAll(getChildBilId(bilId, context));
        }

        if (MHH.isDebug()) {
            MHH.debug("子ビルを追加後: " + bilIdSet.toString());
        }


        // 同一電文中に警報マスク中断発生警報が存在するビルは処理しません。
        HashSet suspendGenBilSet = getSuspendGenBil(context);
        bilIdSet.removeAll(suspendGenBilSet);

        // 処理対象ビルがなくなってしまった場合:
        if (bilIdSet.isEmpty()) {
            MHH.debug("処理対象はありません。(対象ビルはすべて電文中に中断警報発生)");
            return;
        }


        // コンテキストからDB接続を取り出します。
        DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);
        // 検索対象となるビルIDを格納するパラメータBOです。
        SrchKeyListBO param = new SrchKeyListBO();


        // 親ビルが中断中かどうか、発生中関連警報Eを検索します。
        AbstractSelectDAO bilGetDAO = new ParentSuspendBilGetDAO();
        param.setKeyList(new ArrayList(bilIdSet));
        ArrayList parentSuspendBilList;

        try {
            parentSuspendBilList = (ArrayList)bilGetDAO.select(conn, param);

        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        }

        if (MHH.isDebug()) {
            MHH.debug("親ビルが中断中のビル: " + parentSuspendBilList.toString());
        }

        // 取得された親ビルが中断中のビルを、処理対象から取り除きます。
        bilIdSet.removeAll(parentSuspendBilList);

        // 処理対象ビルがなくなってしまった場合:
        if (bilIdSet.isEmpty()) {
            MHH.debug("処理対象はありません。(対象ビルはすべて親ビルが中断警報発生中)");
            return;
        }


        // 処理対象のビルについて、発生中の警報マスク中断警報を数えます。
        AbstractSelectDAO numGetDAO = new AlarmMaskSuspendNumGetDAO();
        param.setKeyList(new ArrayList(bilIdSet));
        ArrayList suspendNumList;

        try {
            suspendNumList = (ArrayList)numGetDAO.select(conn, param);

        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        }

        // CWK2-0116 MA 削除開始
        // 検索結果がなかった場合: (ありえないはず)
        //if (suspendNumList.isEmpty()) {
        //    MHH.debug("処理対象はありません。(発生中中断警報なし)");
        //    return;
        //}
        // CWK2-0116 MA 削除終了


        // 発生中の中断警報が、この電文の警報ですべて復旧となるかどうかチェックします。
        ArrayList checkedBilList = new ArrayList(bilIdSet);

        for (int restIndex = 0; restIndex < checkedBilList.size(); restIndex++) {

            String bilId = (String)checkedBilList.get(restIndex);   // 処理対象ビルID
            int genAlarmNum = 0;       // 発生中件数、検索結果に存在しない場合は0

            // 検索結果から、対象ビルの発生中件数を取得します。
            for (int genIndex = 0; genIndex < suspendNumList.size(); genIndex++) {
                UdgenAlarmBilNumInfoBO row
                    = (UdgenAlarmBilNumInfoBO)suspendNumList.get(genIndex);
                // ビルIDが一致する: 件数を取得
                if (bilId.equals(row.getBillId())) {
                    genAlarmNum = row.getAlarmNum();
                    break;  // 見つけたらもう探さない
                }
            }

            // 発生中件数と電文中の復旧件数が一致しないビル: 処理対象から取り除きます。
            // 発生復旧件数ともに0のビルは影響をうけるだけの子ビルとして、処理対象のままになります。
            // CWK2-0116 MA 修正行
            //if (genAlarmNum != countRestAlarm(bilId, context)) {
            if (genAlarmNum > countRestAlarm(bilId, context)) {

                MHH.debug("発生復旧件数が不一致: 処理対象外 [" + bilId + "]");
                bilIdSet.remove(bilId);
            }
        }

        // 処理対象ビルがなくなってしまった場合:
        if (bilIdSet.isEmpty()) {
            MHH.debug("処理対象はありません。(対象ビルはすべて発生復旧件数が不一致)");
            return;
        }


        // 最終的に残ったビルに対して、DBを更新していきます。
        if (MHH.isDebug()) {
            MHH.debug("判定後処理対象ビル: " + bilIdSet.toString());
        }

        param.setKeyList(new ArrayList(bilIdSet));

        try {
            // 警報マスクを再開する監視装置の情報を取得します。
            AbstractSelectDAO flagGetDAO = new AlarmMaskResumeChgInfoGetDAO();
            ArrayList resumeTarget = (ArrayList)flagGetDAO.select(conn, param);

            if (resumeTarget.isEmpty()) {
                MHH.debug("処理対象はありません。(対象ビルはすべて監視装置状態管理Eに対象なし)");
                return;
            }

            // 警報マスク再開情報を警報マスク履歴Eに登録します。
            AbstractInsertDAO entryDAO = new AlarmMaskResumeEntryDAO();
            int insCnt = entryDAO.insert(conn, param);
            MHH.debug("警報マスク履歴E: " + insCnt + "件登録しました。");

            // 警報マスクの再開を監視装置状態管理Eに反映します。
            AbstractUpdateDAO reflectDAO = new AlarmMaskResumeReflectDAO();
            int updCnt = reflectDAO.update(conn, param);
            MHH.debug("監視装置状態管理E: " + updCnt + "件更新しました。");

            // 警報マスクを再開した装置について、フラグ状態変更通知情報編集処理(警報マスク設定)を実行します。
            for (int i = 0; i < resumeTarget.size(); i++) {

                FlagStatChgEquipInfoBO row
                    = (FlagStatChgEquipInfoBO)resumeTarget.get(i);
                editAlarmMaskFlagChgWork(row, context);
            }

        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        }


        MHH.debug(FUNCTION_NAME + " 終了");
    }

    /**
     * <p>[概 要] 対象ビルの子ビルIDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bilId 対象ビル(親ビル)
     * @param context 共有オブジェクト格納オブジェクト
     * @return 子ビルIDセット
     */
    private HashSet getChildBilId(
            String bilId,
            BusinessComponentContext context) {

        // 返値を格納します。
        HashSet childBilSet = new HashSet();


        // コンテキストからワークエリアを取り出します。
        MaskManageWorkAreaBO workArea
            = (MaskManageWorkAreaBO)context.get(MaskManageWorkAreaBO.MESSAGE_KEY);

        // v2_2-08 変更開始
        if (MHH.isDebug()) {
            MHH.debug("v2_2-08 電力共有ビルの検索処理をスキップします");   
        }
//        // 1) 電力共有子ビルを追加します。
//        ArrayList comElecBilList
//            = workArea.getComElecBilInfo().getComElecBilInfoList();
//
//        for (int i = 0; i < comElecBilList.size(); i++) {
//            ComElecBilInfoGroupBO comElec = (ComElecBilInfoGroupBO)comElecBilList.get(i);
//            String workBilId = comElec.getBilId();
//
//            // 対象ビルIDと一致すれば、その子ビル情報を取得します。
//            if (bilId.equals(workBilId)) {
//                ArrayList comElecChildList = comElec.getChildBilInfoList();
//                for (int childIndex = 0; childIndex < comElecChildList.size(); childIndex++) {
//                    // 子ビルIDをビルIDセットに追加します。
//                    ComElecChildBilInfoGroupBO elecChild
//                        = (ComElecChildBilInfoGroupBO)comElecChildList.get(childIndex);
//                    childBilSet.add(elecChild.getChildBilId());
//                }
//                break;    // 見つけたらもう探さない
//            }
//        }
        // v2_2-08 変更終了

        // 2) エンジン共有子ビルを追加します。
        ArrayList comEngBilList
            = workArea.getComEngBilInfo().getComEngBilInfoList();

        for (int i = 0; i < comEngBilList.size(); i++) {
            ComEngBilInfoGroupBO comEng = (ComEngBilInfoGroupBO)comEngBilList.get(i);
            String workBilId = comEng.getBilId();

            // 対象ビルIDと一致すれば、その子ビル情報を取得します。
            if (bilId.equals(workBilId)) {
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

    /**
     * <p>[概 要] 電文中の警報マスク中断発生ビルを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @return 警報マスク中断発生ビル
     */
    private HashSet getSuspendGenBil(BusinessComponentContext context) {

        HashSet ret = new HashSet();    // 返値です。


        // コンテキストから警報情報のリストを取り出します。
        EditMsgAlarmInfoBO msg
            = (EditMsgAlarmInfoBO)context.get(MonitoringMsgKeyConstants.EDIT_ALARM_MSG_KEY);
        EditAlarmInfoList alarmList = msg.getEditAlarmInfoList();

        for (int i = 0; i < alarmList.size(); i++) {

            // 判定に使用する項目を取得します。
            AbstractEditAlarmInfoGroup edit = alarmList.get(i);

            int hehu = edit.getHanteiHeHuFlg();       // 判定後発生・復旧フラグ
            KeihoMskFlg keihoMskFlg = edit.getAlarmInfoGroup().getKeihoMskFlg();  // 警報マスクフラグ
            String bilId = edit.getAlarmInfoGroup().getBillId().getValue();       // ビルID

            if (hehu == HeHuFlgConstants.GENERATING   // "発生"
                    && keihoMskFlg.isSuspend()) {      // かつ"中断する"の場合

                ret.add(bilId);
            }
        }

        if (MHH.isDebug()) {
            MHH.debug("同一電文中の中断警報発生ビル(復旧処理対象外): " + ret.toString());
        }

        // 存在しない場合は空のHashSetを返します。
        return ret;
    }

    /**
     * <p>[概 要] 電文にある、対象ビルの警報マスク中断警報復旧件数を数えます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param targetBilId 対象ビルID
     * @param context 共有オブジェクト格納オブジェクト
     * @return 警報マスク中断警報復旧件数
     */
    private int countRestAlarm(
            String targetBilId,
            BusinessComponentContext context) {

        int cnt = 0;    // 返値です。


        // コンテキストから警報情報のリストを取り出します。
        EditMsgAlarmInfoBO msg
            = (EditMsgAlarmInfoBO)context.get(MonitoringMsgKeyConstants.EDIT_ALARM_MSG_KEY);
        EditAlarmInfoList alarmList = msg.getEditAlarmInfoList();

        for (int i = 0; i < alarmList.size(); i++) {

            // 判定に使用する項目を取得します。
            AbstractEditAlarmInfoGroup edit = alarmList.get(i);

            String bilId = edit.getAlarmInfoGroup().getBillId().getValue();  // ビルID
            // CWK2-0116 MA 削除行
            //MsgKind msgKind = alarmList.get(0).getAlarmInfoGroup().getMsgKind();  // 電文種別
            int hehu = edit.getHanteiHeHuFlg();                              // 判定後発生・復旧フラグ
            KeihoMskFlg mskFlg = edit.getAlarmInfoGroup().getKeihoMskFlg();  // 警報マスクフラグ
            // CWK2-0116 MA 修正開始
            //KeihoSistCd sistCd = edit.getAlarmInfoGroup().getKeihoSistCd();  // 警報識別詳細CD
            // 警報種別
            KeihouSbtCd sbtCd = edit.getAlarmInfoGroup().getKeihouSbtCd();
            // CWK2-0116 MA 修正終了

            // 以下の条件を満たす場合のみ、復旧件数としてカウントします。

            if (targetBilId.equals(bilId)) {    // 同一ビルIDで

                // CWK2-0116 MA 修正開始
                //// 電文種別が、装置/RE/UNIT通信異常マスク終了通知だった場合:
                //if (msgKind.isEquipCommEndNotice()
                //        || msgKind.isRECommEndNotice()
                //        || msgKind.isUnitCommEndNotice()) {
                //    // CWK2-0128 MA 修正開始
                //    //cnt++;
                //    if (hehu == HeHuFlgConstants.RESTORATION  // "復旧"
                //            && mskFlg.isSuspend()) {          // "中断"
                //        cnt++;
                //    }
                //    // CWK2-0128 MA 修正終了
                //
                //// その他の警報の場合:
                //} else if (hehu == HeHuFlgConstants.RESTORATION  // "復旧"
                //        && mskFlg.isSuspend()                     // "中断"
                //        && !sistCd.isReCommTrbl()                 // "RE通信異常"ではない
                //        && !sistCd.isSluCommTrbl()                // "S/L-U通信異常"ではない
                //        && !sistCd.isMluCommTrbl()                // "M/L-U通信異常"ではない
                //        && !sistCd.isFuCommTrbl()                 // "FU通信異常"ではない
                //        && !sistCd.isEquipCommTrbll()             // "装置通信異常"ではない
                //        && !sistCd.isSnmpCommTrbl()) {            // "SNMP装置通信異常"ではない
                //    cnt++;
                //}
                // 通信異常の復旧は通信異常管理機能で通信異常管理Enが復旧に更新されているので、
                // 発生中件数には含まれないので、通信異常の電文はカウントしません。
                if (hehu == HeHuFlgConstants.RESTORATION  // "復旧"
                        && mskFlg.isSuspend()             // "中断"
                        && !sbtCd.isCommTrbl()) {         // 通信異常でない
                    cnt++;
                }
                // CWK2-0116 MA 修正終了
            }
        }

        return cnt;
    }

    /**
     * <p>[概 要] "警報マスク設定"時のフラグ状態変更通知情報編集処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param equip 発生中警報E検索結果(1レコード)
     * @param context 共有オブジェクト格納オブジェクト
     */
    private void editAlarmMaskFlagChgWork(
            FlagStatChgEquipInfoBO equip,
            BusinessComponentContext context) {

        // ワークエリアからフラグ状態変更通知情報のリストを取り出します。
        MaskManageWorkAreaBO workArea
            = (MaskManageWorkAreaBO)context.get(MaskManageWorkAreaBO.MESSAGE_KEY);
        ArrayList flgChgList
            = workArea.getFlgPosChgNoticeInfo().getFlgPosChgNoticeInfoList();

        // 検索結果からキーとする値を取り出します。
        String sotiId = equip.getSotiId();     // 監視装置ID

        // これがフラグ状態変更通知情報に存在するかをチェックします。
        int existCnt = 0;    // 存在件数確認用
        for (int workIndex = 0; workIndex < flgChgList.size(); workIndex++) {

            FlagStatChgInfoGroupBO flgChg
                = (FlagStatChgInfoGroupBO)flgChgList.get(workIndex);
            if (sotiId.equals(flgChg.getSotiId())) {
                // 存在する場合: 警報マスク設定フラグを"開始"に更新します。
                flgChg.setKeihoMskSetupFlg(KeihoMskSetupFlgConstants.START);
                existCnt++;
            }
        }
        // 存在しない場合: 取得値をもとに新しく作成します。
        if (existCnt == 0) {
            FlagStatChgInfoGroupBO newFlgChg = new FlagStatChgInfoGroupBO();
            newFlgChg.setSotiId(sotiId);                      // 監視装置ID
            newFlgChg.setSisnkaiCd(equip.getSisnkaiCd());     // 設備資産管理会社CD
            newFlgChg.setKeihoMskSetupFlg(KeihoMskSetupFlgConstants.START);  // 警報マスク設定フラグ = "開始"
            newFlgChg.setMsgKind(MessageKindConstants.ALARM_MASK);           // 電文種別 = "警報マスク設定"
            newFlgChg.setSinsetuFlg(equip.getSinsetuFlg());   // 新設中試験モードフラグ
            newFlgChg.setSitenCd(equip.getSitenCd());         // ブロック支店CD
            newFlgChg.setEigyoCd(equip.getEigyoCd());         // 県域支店CD
            newFlgChg.setScCd(equip.getScCd());               // サービスセンタCD
            newFlgChg.setBilId(equip.getBillId());            // ビルID
            // ワークエリアのリストに追加します。
            flgChgList.add(newFlgChg);
        }
    }

}

/*
 * $Log: AlarmMaskSuspendRestBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
