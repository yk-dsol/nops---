package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.commtrblmanage.commtrblmanage;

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
 * <p>[概 要] ＭＵＲＥ通信異常処理クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>[履 歴] 2006/09/06 CWK2-0037PT3 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鈴木 貞祥
 * @author 2006/09/06 広瀬 直之 CWK2-0037PT3
 */
final class MURECommTrblBC extends AbstractMonitorMonitoringBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MURECommTrblBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "ＭＵＲＥ通信異常処理";

     /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(MURECommTrblBC.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public MURECommTrblBC(BusinessComponentContext context) {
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
        EditAlarmInfoList editAlarmInfoList = editMsgAlarmInfoBO.getEditAlarmInfoList();

        // 編集用警報情報を取得
        AbstractEditAlarmInfoGroup editAlarmInfoGroup = editAlarmInfoList.get(0);

        // 編集用警報情報をコンテキストに設定
        context.put(MonitoringMsgKeyConstants.EDIT_ALARM_GROUP_KEY, editAlarmInfoGroup);

        // 警報情報を取得
        AbstractAlarmInfoGroup alarmInfoGroup = editAlarmInfoGroup.getAlarmInfoGroup();

        // 共通通信異常管理情報取得処理を呼び出す
        bc = new CommonCommTrblGetBC(context);
        bc.action();
        // 通信異常管理情報取得
        CommTrblAlarmGetBO commTrblAlarmGetBO
            = (CommTrblAlarmGetBO)context.get(CommTrblAlarmGetBO.COMM_TRBL_ALARM_MSG_KEY);

        // 共通電文編集処理（変化）を呼び出す
        bc = new CommonMsgEditBC(context);
        bc.action();

        // 電文の発生復旧フラグが発生の場合
        if (alarmInfoGroup.getHeHuFlg().isGen()) {
            // テーブルの発生復旧フラグが復旧済みの場合
            if (commTrblAlarmGetBO.getHeHuFlg() == NullValueConstants.INT_NULL) {
                // 共通通信異常管理情報登録処理を呼び出す
                bc = new CommonCommTrblEntryBC(context);
                bc.action();

                // サーバ間通信機能送信処理（監視・対通信）
                bc = new ServerCommFuncSendCommBC(context);
                bc.action();
            // CWK2-0037PT3 修正開始
            //}
            // 警報識別詳細ＣＤがＭＵＲＥ・ＩＭＲＥ通信異常の場合
            } else if (alarmInfoGroup.getKeihoSistCd().isMureCommTrbl()) {
                // サーバ間通信機能送信処理（監視・対通信）
                bc = new ServerCommFuncSendCommBC(context);
                bc.action();
            }
            // CWK2-0037PT3 修正終了
        // 電文の発生復旧フラグが復旧の場合
        } else if (alarmInfoGroup.getHeHuFlg().isRest()) {
            // テーブルの発生復旧フラグが発生中の場合
            if (commTrblAlarmGetBO.getHeHuFlg() == HeHuFlgConstants.GENERATING) {
                // 共通通信異常管理情報削除処理を呼び出す
                bc = new CommonCommTrblDeleteBC(context);
                bc.action();

                // サーバ間通信機能送信処理（監視・対通信）
                bc = new ServerCommFuncSendCommBC(context);
                bc.action();
            // CWK2-0037PT3 修正開始
            //}
            // 警報識別詳細ＣＤがＭＵＲＥ・ＩＭＲＥ通信異常の場合
            } else if (alarmInfoGroup.getKeihoSistCd().isMureCommTrbl()) {
                // サーバ間通信機能送信処理（監視・対通信）
                bc = new ServerCommFuncSendCommBC(context);
                bc.action();
            }
            // CWK2-0037PT3 修正終了
        // それ以外の場合
        } else {
            // 不正な電文種別の場合は電文の妥当性エラー
            writeMsgValidLog();
            throw new EscapeBusinessComponentException();
        }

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
 * $Log: MURECommTrblBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
