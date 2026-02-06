package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.maskmanage.maskmanage;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.HeHuFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.TidenMskcFlgConstants;
import jp.co.ntt_f.ops.common.constants.TidenmatiFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.message.eis.node.items.KeihouSbtCd;
import jp.co.ntt_f.ops.message.eis.node.items.TidenMskFlg;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.common.AbstractMonitorMonitoringBC;
import jp.co.ntt_f.ops.monitoring.common.constants.MonitoringMsgKeyConstants;
import jp.co.ntt_f.ops.monitoring.common.message.EditMsgAlarmInfoBO;
import jp.co.ntt_f.ops.monitoring.common.message.common.AbstractEditAlarmInfoGroup;
import jp.co.ntt_f.ops.monitoring.common.message.group.EditAlarmInfoList;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 停電マスクを判定するビジネスコンポーネントです。</p>
 * <p>[詳 細] マスク管理機能内において使用します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2007/03/06 CW22-0075SI 修正。
 *            2007/04/11 CW22-0304SI 対応。</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 島田 文男
 * @author 2007/03/06 小西仁志 CW22-0075SI修正
 * @author 2007/04/11 松島　寿 CW22-0304SI 対応
 */
final class PowerfailMaskJudgeBC extends AbstractMonitorMonitoringBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: PowerfailMaskJudgeBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 子処理に警報情報を渡す際のキーです。
     */
    static final String ALARM_KEY = "POWERFAIL_MASK_ALARM_KEY";

    /**
     * 子処理に停電発生のビルIDを渡す際のキーです。
     */
    static final String GEN_BIL_KEY = "POWERFAIL_MASK_GEN_BIL_KEY";

    /**
     * 子処理に停電復旧のビルIDを渡す際のキーです。
     */
    static final String REST_BIL_KEY = "POWERFAIL_MASK_REST_BIL_KEY";

    /**
     * 子処理に停電マスク解除のビルIDを渡す際のキーです。
     */
    static final String CANCEL_BIL_KEY = "POWERFAIL_MASK_CANCEL_BIL_KEY";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "停電マスク判定処理";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(PowerfailMaskJudgeBC.class);


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public PowerfailMaskJudgeBC(BusinessComponentContext context) {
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


        // 発生・復旧フラグの定数です。
        final int gen = HeHuFlgConstants.GENERATING;     // "発生"
        final int rest = HeHuFlgConstants.RESTORATION;   // "復旧"

        // 処理ごとにビルIDを格納します。
        HashSet genBilSet = new HashSet();         // 停電警報発生の場合
        HashMap restBilMap = new HashMap();        // 停電警報復旧の場合
        HashSet cancelBilSet = new HashSet();      // 解除警報発生の場合
        //CW22-0075SI追加行
        HashSet cancelRestBilSet = new HashSet();      // 解除警報復旧の場合

        // 子処理を実行するビジネスコンポーネントです。
        IBusinessComponent bc = null;


        // コンテキストからDB接続を取り出します。
        DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

        // 発生警報の停電マスク中フラグを取得するクラスです。
        AbstractSelectDAO stateGetDAO = new PowerfailMaskGenStateGetDAO();


        // コンテキストから警報電文を取得します。
        EditMsgAlarmInfoBO msg
            = (EditMsgAlarmInfoBO)context.get(MonitoringMsgKeyConstants.EDIT_ALARM_MSG_KEY);
        // 警報情報リストを取得します。
        EditAlarmInfoList alarmList = msg.getEditAlarmInfoList();

        try {

            for (int alarmIndex = 0; alarmIndex < alarmList.size(); alarmIndex++) {

                AbstractEditAlarmInfoGroup edit = alarmList.get(alarmIndex);
                String bilId = edit.getAlarmInfoGroup().getBillId().getValue();  // 自ビルID

                // 判定に使用する項目を取り出します。
                int hanteiHeHuFlg = edit.getHanteiHeHuFlg();  // 判定後発生・復旧フラグ
                TidenMskFlg tidenMskFlg = edit.getAlarmInfoGroup().getTidenMskFlg();  // 停電マスクフラグ
                KeihouSbtCd keihouSbtCd = edit.getAlarmInfoGroup().getKeihouSbtCd();  // 警報種別CD


                // (a) 停電マスク対象外
                if (tidenMskFlg.isNonTarget() || tidenMskFlg.isRelease()) {
                    MHH.debug("停電マスク対象外");
                    if (hanteiHeHuFlg == gen) {

                        edit.setTidenmatiFlg(TidenmatiFlgConstants.FLG_NOT_WAIT);   // "停電待ちでない"
                        edit.setTidenMskcFlg(TidenMskcFlgConstants.FLG_GENERAL);    // "通常"

                    } else if (hanteiHeHuFlg == rest) {

                        // 発生警報の停電マスク中フラグを取得します。
                        ArrayList resultList = (ArrayList)stateGetDAO.select(conn, edit);

                        int tidenMskcFlg = ((Integer)resultList.get(0)).intValue();

                        // 発生中警報の停電マスク中フラグが、「判断前」の場合
                        if (tidenMskcFlg == TidenMskcFlgConstants.BEFORE_JUDGE) {
                            edit.setTidenmatiFlg(TidenmatiFlgConstants.FLG_NOT_WAIT);   // "停電待ちでない"
                            edit.setTidenMskcFlg(TidenMskcFlgConstants.FLG_MASK);       // "マスク中"
                        } else {
                            edit.setTidenmatiFlg(TidenmatiFlgConstants.FLG_NOT_WAIT);   // "停電待ちでない"
                            edit.setTidenMskcFlg(tidenMskcFlg);
                        }

                    }
                }

                // 電文中のビルIDを、重複を省いて処理ごとにふりわけます。
                if (keihouSbtCd.isPowerfail()) {
                    if (hanteiHeHuFlg == gen) {
                        // (b) 停電警報発生
                        genBilSet.add(bilId);

                    } else if (hanteiHeHuFlg == rest) {
                        // (c) 停電警報復旧
                        //     ビルIDごとに警報の件数をかぞえていっしょにセットします。
                        if (restBilMap.containsKey(bilId)) {
                            // すでにセットされているビル: 件数をインクリメントして再セットします。
                            int cnt = ((Integer)restBilMap.get(bilId)).intValue();
                            restBilMap.put(bilId, new Integer(++cnt));
                        } else {
                            // ないビル: 1件で新規にセットします。
                            restBilMap.put(bilId, new Integer(1));
                        }
                    }
                }

                // 抑止対象警報は警報ごとに処理します。
                if (tidenMskFlg.isTarget()) {
                    if (hanteiHeHuFlg == gen) {
                        // (d) 抑止対象発生
                        context.put(ALARM_KEY, edit);
                        bc = new PowerfailMaskDeterGenBC(context);
                        bc.action();

                    } else if (hanteiHeHuFlg == rest) {
                        // (e) 抑止対象復旧
                        context.put(ALARM_KEY, edit);
                        bc = new PowerfailMaskDeterRestBC(context);
                        bc.action();
                    }
                }

                if (hanteiHeHuFlg == gen && tidenMskFlg.isRelease()) {
                    // (f) 解除警報発生
                    cancelBilSet.add(bilId);
                //CW22-0075SI変更開始
                //}
                } else if (hanteiHeHuFlg == rest && tidenMskFlg.isRelease()) {
                    // 解除警報復旧
                    cancelRestBilSet.add(bilId);
                }
                //CW22-0075SI変更終了

                if (MHH.isDebug()) {
                    if (edit.getTidenmatiFlg() != NullValueConstants.INT_NULL) {
                        MHH.debug("停電待ちフラグ    ：" + edit.getTidenmatiFlg());
                    }
                    if (edit.getTidenMskcFlg() != NullValueConstants.INT_NULL) {
                        MHH.debug("停電マスク中フラグ：" + edit.getTidenMskcFlg());
                    }
                }

            } // 警報ループ おわり

        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        }

        // 同一ビルで発生・復旧が同時に起こった場合、復旧の処理はしません。
        //  -> 復旧処理の対象ビルから発生処理の対象ビルを除きます。
        Iterator it = genBilSet.iterator();
        while (it.hasNext()) {
            String genBilId = (String)it.next();
            restBilMap.remove(genBilId);
        }


        // 対象となるビルIDが存在する場合、ビルIDごとに実行する処理を呼びます。

        // CW22-0304SI 追加開始
        if (!cancelBilSet.isEmpty()) {
            // (f) 解除警報発生処理
            context.put(CANCEL_BIL_KEY, cancelBilSet);
            bc = new PowerfailMaskCancelBC(context);
            bc.action();
        }
        // CW22-0304SI 追加終了

        if (!genBilSet.isEmpty()) {
            // (b) 停電警報発生処理
            context.put(GEN_BIL_KEY, genBilSet);
            bc = new PowerfailGenBC(context);
            bc.action();
        }

        if (!restBilMap.isEmpty()) {
            // (c) 停電警報復旧処理
            context.put(GEN_BIL_KEY, genBilSet);  // 子ビルの停電発生チェックに使用します。
            context.put(REST_BIL_KEY, restBilMap);
            bc = new PowerfailRestBC(context);
            bc.action();
        }

        // CW22-0304SI 削除開始
        //if (!cancelBilSet.isEmpty()) {
        //    // (f) 解除警報発生処理
        //    context.put(CANCEL_BIL_KEY, cancelBilSet);
        //    bc = new PowerfailMaskCancelBC(context);
        //    bc.action();
        //}
        // CW22-0304SI 削除終了

        //CW22-0075SI追加開始
        if (!cancelRestBilSet.isEmpty()) {
            // 解除警報復旧処理
            context.put(CANCEL_BIL_KEY, cancelRestBilSet);
            bc = new PowerfailMaskCancelRestBC(context);
            bc.action();
        }
        //CW22-0075SI追加終了

        if (MHH.isDebug()) {
            MaskManageWorkAreaBO workArea
                = (MaskManageWorkAreaBO)context.get(MaskManageWorkAreaBO.MESSAGE_KEY);
            MHH.debug(workArea.getFlgPosChgNoticeInfo().toString());
            MHH.debug(workArea.getMultiFlgJudgeInfo().toString());
            MHH.debug(workArea.getTimerVal().toString());
            MHH.debug(workArea.getConfirmAlarm().toString());
        }

        MHH.debug(FUNCTION_NAME + " 終了");
    }

}

/*
 * $Log: PowerfailMaskJudgeBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
