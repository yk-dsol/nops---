package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.commtrblmanage.commtrblmanage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.HeHuFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.message.eis.node.common.AbstractAlarmInfoGroup;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.common.AbstractMonitorMonitoringBC;
import jp.co.ntt_f.ops.monitoring.common.constants.MonitoringMsgKeyConstants;
import jp.co.ntt_f.ops.monitoring.common.message.EditMsgAlarmInfoBO;
import jp.co.ntt_f.ops.monitoring.common.message.common.AbstractEditAlarmInfoGroup;
import jp.co.ntt_f.ops.monitoring.common.message.group.EditAlarmInfoList;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] ＭＬＵ通信異常処理クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鈴木 貞祥
 */
final class MLUCommTrblBC extends AbstractMonitorMonitoringBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MLUCommTrblBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "ＭＬＵ通信異常処理";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(MLUCommTrblBC.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public MLUCommTrblBC(BusinessComponentContext context) {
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

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + "開始");
        }

        IBusinessComponent bc;

        // 編集用電文変換処理を呼び出す
        bc = new CommTrblEditMsgChgBC(context);
        bc.action();

        // 編集用警報情報電文の取得
        EditMsgAlarmInfoBO editMsgAlarmInfoBO
            = (EditMsgAlarmInfoBO)context.get(MonitoringMsgKeyConstants.EDIT_ALARM_MSG_KEY);

        // 警報一覧を取得
        EditAlarmInfoList editAlarmInfoList
            = editMsgAlarmInfoBO.getEditAlarmInfoList();

        // 警報数を取得
        int intEditAlarmCount = editAlarmInfoList.size();

        // ビルＩＤ保存用（処理可否の判定に使用）
        Map billIdMap = new HashMap();

        // 通信異常管理情報
        CommTrblAlarmGetListBO commTrblAlarmGetListBO = new CommTrblAlarmGetListBO();
        ArrayList list = new ArrayList();

        // 以下、警報数分だけ繰り返す
        for (int i = 0; i < intEditAlarmCount; i++) {

            // 編集用警報情報を取得
            AbstractEditAlarmInfoGroup editAlarmInfoGroup = editAlarmInfoList.get(i);

            // 編集用警報情報をコンテキストに設定
            context.put(MonitoringMsgKeyConstants.EDIT_ALARM_GROUP_KEY, editAlarmInfoGroup);

            // 警報情報を取得
            AbstractAlarmInfoGroup alarmInfoGroup = editAlarmInfoGroup.getAlarmInfoGroup();

            // 共通通信異常管理情報取得処理（状態変化あり）を呼び出す
            bc = new CommonCommTrblGetStatChgBC(context);
            bc.action();
            // 通信異常管理情報取得
            CommTrblAlarmGetBO commTrblAlarmGetBO
                = (CommTrblAlarmGetBO)context.get(CommTrblAlarmGetBO.COMM_TRBL_ALARM_MSG_KEY);
            list.add(commTrblAlarmGetBO);

            // 共通電文編集処理を呼び出す
            bc = new CommonMsgEditBC(context);
            bc.action();

            // データベース更新
            // 電文の発生復旧フラグが発生の場合
            if (alarmInfoGroup.getHeHuFlg().isGen()) {
                // テーブルの発生復旧フラグが復旧の場合（通信異常マスク中）
                if (commTrblAlarmGetBO.getHeHuFlg() == HeHuFlgConstants.RESTORATION) {
                    // 共通通信異常管理情報更新処理（発生）を呼び出す
                    bc = new CommonCommTrblUpdGenBC(context);
                    bc.action();

                // テーブルの発生復旧フラグの該当レコードが存在しない場合（復旧済み）
                } else if (commTrblAlarmGetBO.getHeHuFlg() == NullValueConstants.INT_NULL) {
                    // 共通通信異常管理情報登録処理を呼び出す
                    bc = new CommonCommTrblEntryBC(context);
                    bc.action();

                    // サーバ間通信機能送信処理（監視・対通信）
                    bc = new ServerCommFuncSendCommBC(context);
                    bc.action();
                }
            // 電文の発生復旧フラグが復旧または、なしの場合
            } else if (alarmInfoGroup.getHeHuFlg().isRest() || alarmInfoGroup.getHeHuFlg().isNull()) {

                // テーブルの発生復旧フラグが発生中の場合
                if (commTrblAlarmGetBO.getHeHuFlg() == HeHuFlgConstants.GENERATING) {
                    // ユニット通信異常 診断情報要求通知処理を呼び出す
                    bc = new UnitCheckInfoReqNoticeBC(context);
                    bc.action();

                    // 共通通信異常管理情報更新処理（復旧）を呼び出す
                    bc = new CommonCommTrblUpdRestBC(context);
                    bc.action();

                    // タイマ再設定情報をビルＩＤ毎に保存します。
                    billIdMap.put(alarmInfoGroup.getBillId(), editAlarmInfoGroup);
                }
            // それ以外の場合
            } else {
                // 不正な電文種別の場合は電文の妥当性エラー
                writeMsgValidLog();
                throw new EscapeBusinessComponentException();
            }
        }

        // 通信異常管理情報を設定
        commTrblAlarmGetListBO.setChildBilIdList(list);
        // 編集用警報情報をコンテキストに設定
        context.put(CommTrblAlarmGetListBO.COMM_TRBL_ALARM_MSG_LIST_KEY, commTrblAlarmGetListBO);

        // タイマの再設定対象情報が存在すれば再設定を行います。
        if (!billIdMap.isEmpty()) {

            // タイマ再設定処理
            bc = new TimerResetupBC(context);
            Iterator itr = billIdMap.values().iterator();

            while (itr.hasNext()) {

                context.put(MonitoringMsgKeyConstants.EDIT_ALARM_GROUP_KEY, itr.next());
                bc.action();
            }
        }

        // 共通状態変化電文作成処理（複数）を呼び出す
        bc = new CommonStatChgMagPluralBC(context);
        bc.action();


        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + "終了");
        }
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
 * $Log: MLUCommTrblBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
