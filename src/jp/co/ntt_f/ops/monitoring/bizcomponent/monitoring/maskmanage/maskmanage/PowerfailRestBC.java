package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.maskmanage.maskmanage;

import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.PowerfailWaitingJudgeFlagConstants;
import jp.co.ntt_f.ops.common.constants.TidenMskPosFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.AbstractUpdateDAO;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.common.AbstractMonitorMonitoringBC;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.monitortimermanage.monitortimermanage.MonitorTimerSetupBC;
import jp.co.ntt_f.ops.monitoring.common.constants.FunctionConstants;
import jp.co.ntt_f.ops.monitoring.common.constants.MaskManageMsgKeyConstants;
import jp.co.ntt_f.ops.monitoring.common.constants.MonitoringMsgKeyConstants;
import jp.co.ntt_f.ops.monitoring.common.message.EditMsgAlarmInfoBO;
import jp.co.ntt_f.ops.monitoring.common.message.TimerSetupInfoBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 停電復旧警報受信時の処理を行います。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2007/01/24 v2_2-08 変更。</p>
 * <p>[履 歴] 2007/03/06 CW22-0075SI 修正。</p>
 * <p>[履 歴] 2007/04/03 CW22-0210SI 対応。</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 島田 文男
 * @author 2007/01/24 小分校光浩 v2_2-08変更
 * @author 2007/03/06 小西仁志 CW22-0075SI修正
 * @author 2007/04/03 松島 寿  CW222-0210SI 対応
 */
final class PowerfailRestBC extends AbstractMonitorMonitoringBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: PowerfailRestBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "停電警報復旧処理";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(PowerfailRestBC.class);

    /**
     * 復電待ちタイムアウト日時です。
     */
    private Timestamp timeoutDt;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public PowerfailRestBC(BusinessComponentContext context) {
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


        // コンテキストから処理対象のビル情報を取り出します。
        HashMap restBilMap = (HashMap)context.get(PowerfailMaskJudgeBC.REST_BIL_KEY);

        if (MHH.isDebug()) {
            MHH.debug("電文中の復旧件数: " + restBilMap.toString());
        }

        // 電文中の停電発生ビルを取り出します。
        HashSet genBilSet = (HashSet)context.get(PowerfailMaskJudgeBC.GEN_BIL_KEY);


        // ワークエリアから停電マスク情報のリストを取り出します。
        MaskManageWorkAreaBO workArea
            = (MaskManageWorkAreaBO)context.get(MaskManageWorkAreaBO.MESSAGE_KEY);
        ArrayList maskWorkList = workArea.getMskPos().getTidenMskPosList();
        // ワークエリアから電力共有ビル情報のリストを取り出します。
        // v2_2-08 変更行
//        ArrayList comElecBilList = workArea.getComElecBilInfo().getComElecBilInfoList();

        // コンテキストからDB接続を取り出します。
        DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);


        // 復電待ちタイムアウト日時を算出します。
        calcMatiTimeoutDt(context);

        try {

            // 処理対象となるビルIDセットです。子ビルは含まれていません。
            Set bilSet = restBilMap.keySet();

            // これらのビルの、停電警報の発生中件数を取得します。
            SrchKeyListBO param = new SrchKeyListBO();
            param.getKeyList().addAll(bilSet);

            AbstractSelectDAO numGetDAO = new PowerfailUdgenNumGetDAO();
            ArrayList udgenNumList = (ArrayList)numGetDAO.select(conn, param);


            int updCnt = 0;   // レコード更新件数です。

            // セットのビルIDごとにそれぞれ処理をしていきます。
            Iterator it = bilSet.iterator();
            while (it.hasNext()) {

                String bilId = (String)it.next();

                // 検索結果から、このビルの停電警報の発生中件数を取り出します。
                int udgenNum = 0;
                for (int i = 0; i < udgenNumList.size(); i++) {
                    UdgenAlarmBilNumInfoBO bo = (UdgenAlarmBilNumInfoBO)udgenNumList.get(i);
                    if (bilId.equals(bo.getBillId())) {
                        udgenNum = bo.getAlarmNum();
                        break;   // 見つけたらもう探さない
                    }
                }

                // 処理対象のビル情報マップから、このビルの停電復旧警報の件数を取得します。
                //  -> これは絶対あるはず。なので万一発生中がなくてもそれは0件になるので一致しない。
                int restNum = ((Integer)restBilMap.get(bilId)).intValue();

                if (udgenNum != restNum) {
                    MHH.debug("発生復旧件数が不一致: 処理対象外[" + bilId + "]");
                    continue;
                }


                // 停電マスク情報のリストからこのビルIDの停電マスク情報を取り出します。
                PowerfailMaskStatGroupBO maskWork = null;

                for (int i = 0; i < maskWorkList.size(); i++) {
                    maskWork = (PowerfailMaskStatGroupBO)maskWorkList.get(i);  // 停電マスク情報
                    String workBilId = maskWork.getBilId();

                    if (workBilId.equals(bilId)) {
                        break;    // 見つけたらもう探さない
                    }
                }
                // このビルの停電復旧をビル状態管理Eに反映します。
                //  -> ただし、発生中関連警報Eに停電警報が存在する場合は更新しません。
                //     (=親ビルに停電が発生している場合)

                AbstractUpdateDAO reflectDAO = new PowerfailRestReflectDAO();
                updCnt = reflectDAO.update(conn, setReflectParam(bilId, maskWork));

                MHH.debug("ビル状態管理E(電文ビル): " + updCnt + "件更新しました。");

                // CW22-0210SI 削除開始
                ////CW22-0075SI追加開始
                //if (updCnt > 0) {
                //    //ワークファイルの更新を行います。
                //    maskWork.setTidenmachiFlg(PowerfailWaitingJudgeFlagConstants.NOT_EXEC); //待ちなし
                //}
                ////CW22-0075SI追加終了
                // CW22-0210SI 削除終了

                if (maskWork.getTidenMskPosFlg() == TidenMskPosFlgConstants.FLAG_ON
                        && updCnt > 0) {
                    // 反映レコードがあり、"マスク中"の場合: 最小のタイムアウト日時を判定してワークに保存します。
                    saveTimeoutDt(bilId, context);
                }

                // v2_2-08 変更開始
                if (MHH.isDebug()) {
                    MHH.debug("v2_2-08 電力共有ビルの検索処理をスキップします");
                }
//                // このビルの電力共有子ビル情報リストを取得します。ない場合は空です。
//                ArrayList childBilList = new ArrayList();
//
//                for (int i = 0; i < comElecBilList.size(); i++) {
//                    ComElecBilInfoGroupBO elecBil = (ComElecBilInfoGroupBO)comElecBilList.get(i);
//                    String workBilId = elecBil.getBilId();
//
//                    if (workBilId.equals(bilId)) {
//                        childBilList = elecBil.getChildBilInfoList();  // 子ビル情報リスト
//                        break;
//                    }
//                }
//
//                // 子ビルが存在する場合、子ビルはすべて停電復旧になる -> ビル状態管理Eに反映します。
//                //  -> ただし、発生中警報Eに停電警報が存在する場合は更新しません。
//                //     (=子ビルだけ別に停電が発生している場合)
//                for (int i = 0; i < childBilList.size(); i++) {
//                    String childBilId
//                        = ((ComElecChildBilInfoGroupBO)childBilList.get(i)).getChildBilId();
//
//                    // 電文中に停電復旧/発生警報が存在するビル: ここで子ビルとしてのは処理しません。
//                    if (bilSet.contains(childBilId)
//                            || genBilSet.contains(childBilId)) {
//                        continue;
//                    }
//
//                    // 子ビル状態の反映: マスク状態ワークは親ビルと同じものになります。
//                    AbstractUpdateDAO childReflectDAO = new PowerfailRestChildReflectDAO();
//                    updCnt = childReflectDAO.update(conn, setReflectParam(childBilId, maskWork));
//
//                    MHH.debug("ビル状態管理E(子ビル): " + updCnt + "件更新しました。");
//
//                    if (maskWork.getTidenMskPosFlg() == TidenMskPosFlgConstants.FLAG_ON
//                            && updCnt > 0) {
//                        // 反映レコードがあり、"マスク中"の場合: 監視タイマ管理機能を実行します。
//                        setUpTimer(childBilId, context);
//                    }
//                }
                // v2_2-08 変更終了

            } // ビルIDループ おわり

        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        }


        MHH.debug(FUNCTION_NAME + " 終了");
    }

    /**
     * <p>[概 要] 復電マスクタイムアウト日時を算出します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    private void calcMatiTimeoutDt(BusinessComponentContext context) {

        // コンテキストから警報電文を取得します。
        EditMsgAlarmInfoBO msg
            = (EditMsgAlarmInfoBO)context.get(MonitoringMsgKeyConstants.EDIT_ALARM_MSG_KEY);
        // 最初の警報情報から、登録日時を取得します。
        Timestamp tourokuMdt = msg.getEditAlarmInfoList().get(0).getTourokuMdt();

        // ワークエリアから復電マスクタイマ値を取り出します。
        MaskManageWorkAreaBO workArea
            = (MaskManageWorkAreaBO)context.get(MaskManageWorkAreaBO.MESSAGE_KEY);

        int timer = workArea.getTimerVal().getHudenMskTimerVal();


        Calendar cal = Calendar.getInstance();
        cal.setTime(tourokuMdt);
        cal.add(Calendar.SECOND, timer);  // タイマ値の単位は秒です。


        this.timeoutDt = new Timestamp(cal.getTimeInMillis());
    }

    /**
     * <p>[概 要] ビル状態管理Eの更新情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bilId 処理対象警報のビルID
     * @param maskWork このビルIDの停電マスク情報ワーク
     * @return 設定された更新情報
     */
    private PowerfailStatBO setReflectParam(
            String bilId,
            PowerfailMaskStatGroupBO maskWork) {

        int tidenmskPosFlg = maskWork.getTidenMskPosFlg();   // 停電マスク状態フラグ

        PowerfailStatBO param = new PowerfailStatBO();

        param.setBillId(bilId);                    // ビルID(親もしくは子)
        param.setTidenmskPosFlg(tidenmskPosFlg);   // 停電マスク状態フラグ

        // "マスク中"の場合のみ、復電タイマ日時を設定します。
        if (tidenmskPosFlg == TidenMskPosFlgConstants.FLAG_ON) {
            param.setTimerDt(timeoutDt);    // タイマ設定日時 -> 復電タイマ日時
        }

        // 停電待ち判定フラグを設定します。
        if (tidenmskPosFlg == TidenMskPosFlgConstants.FLAG_ON) {
            // "マスク中"の場合: "なし"
            param.setTidenmachiFlg(PowerfailWaitingJudgeFlagConstants.NOT_EXEC);
        } else {
            // それ以外の場合: "あり"
            param.setTidenmachiFlg(PowerfailWaitingJudgeFlagConstants.EXEC);
        }

        return param;
    }

    /**
     * <p>[概 要] タイムアウト日時保存判定処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param alarmBilId 処理対象警報のビルID
     * @param context 共有オブジェクト格納オブジェクト
     */
    private void saveTimeoutDt(
            String alarmBilId,
            BusinessComponentContext context) {

        // ワークエリアからタイマ設定値のリストを取り出します。
        MaskManageWorkAreaBO workArea
            = (MaskManageWorkAreaBO)context.get(MaskManageWorkAreaBO.MESSAGE_KEY);
        ArrayList timerList = workArea.getTimerVal().getTimerValList();

        // リストから対象ビルのワークを取り出します。
        TimerValWorkGroupBO timer = null;

        for (int i = 0; i < timerList.size(); i++) {

            String workBilId = ((TimerValWorkGroupBO)timerList.get(i)).getBilId();

            if (workBilId.equals(alarmBilId)) {
                timer = (TimerValWorkGroupBO)timerList.get(i);
                break;   // 見つけたらもう探さない
            }
        }

        // このワークの設定日時より、今回のタイムアウト日時のほうが小さい(早い)場合、
        // 今回のタイムアウト日時をワークにセットします。
        Timestamp workDt = timer.getTimerSetupDate();

        if (workDt == null || workDt.after(timeoutDt)) {
            timer.setTimerSetupDate(timeoutDt);
        }
    }

    /**
     * <p>[概 要] 監視タイマ管理機能を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bilId ビルID
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    private void setUpTimer(
            String bilId,
            BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        // コンテキストから東西OPC識別CDを取得します。
        Integer opcSbtCd = (Integer)context.get(MaskManageMsgKeyConstants.OPC_KEY);


        // タイマ設定電文を生成します。
        TimerSetupInfoBO timer = new TimerSetupInfoBO();

        timer.setFuncId(FunctionConstants.MSK_MANAGE_ID);  // 機能ID
        timer.setBillId(bilId);                            // ビルID
        timer.setTimeoutDt(timeoutDt);                     // タイマ設定日時
        timer.setStartBC(new MaskManageTimeoutBT());       // 起動用BT
        timer.setOpcSbtCd(opcSbtCd.intValue());            // 東西OPC識別CD

        // コンテキストにタイマ設定電文をセットして、監視タイマ管理機能の処理を実行します。
        context.put(MonitoringMsgKeyConstants.MONITOR_TIMER_SETUP_KEY, timer);
        IBusinessComponent bc = new MonitorTimerSetupBC(context);
        bc.action();
    }

}

/*
 * $Log: PowerfailRestBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
