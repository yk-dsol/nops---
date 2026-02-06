package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.maskmanage.maskmanage;

import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Calendar;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.PowerfailWaitingJudgeFlagConstants;
import jp.co.ntt_f.ops.common.constants.TidenMskPosFlgConstants;
import jp.co.ntt_f.ops.common.constants.TidenMskcFlgConstants;
import jp.co.ntt_f.ops.common.constants.TidenmatiFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractInsertDAO;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.common.AbstractMonitorMonitoringBC;
import jp.co.ntt_f.ops.monitoring.common.message.common.AbstractEditAlarmInfoGroup;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 停電マスク抑止対象発生警報受信時の処理を行います。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 島田 文男
 */
final class PowerfailMaskDeterGenBC extends AbstractMonitorMonitoringBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: PowerfailMaskDeterGenBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "停電マスク抑止対象警報発生処理";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(PowerfailMaskDeterGenBC.class);

    /**
     * 停電待ちタイムアウト日時です。
     */
    private Timestamp timeoutDt;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public PowerfailMaskDeterGenBC(BusinessComponentContext context) {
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


        // コンテキストから処理対象の警報情報を取り出します。
        AbstractEditAlarmInfoGroup edit
            = (AbstractEditAlarmInfoGroup)context.get(PowerfailMaskJudgeBC.ALARM_KEY);

        // ワークエリアから停電マスク情報のリストを取り出します。
        MaskManageWorkAreaBO workArea
            = (MaskManageWorkAreaBO)context.get(MaskManageWorkAreaBO.MESSAGE_KEY);
        ArrayList maskWorkList = workArea.getMskPos().getTidenMskPosList();

        // コンテキストからDB接続を取り出します。
        DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);


        // 停電マスク情報のリストからこのビルIDの停電マスク情報を取り出します。
        String bilId = edit.getAlarmInfoGroup().getBillId().getValue();
        PowerfailMaskStatGroupBO maskWork = null;

        for (int i = 0; i < maskWorkList.size(); i++) {
            maskWork = (PowerfailMaskStatGroupBO)maskWorkList.get(i);  // 停電マスク情報
            String workBilId = maskWork.getBilId();

            if (workBilId.equals(bilId)) {
                break;    // 見つけたらもう探さない
            }
        }


        // 1) このビルの停電待ち判定フラグ = "あり"の場合:
        if (maskWork.getTidenmachiFlg() == PowerfailWaitingJudgeFlagConstants.EXEC) {

            // 待ちタイマ中警報管理Eに停電待ち情報を登録します。

            // 停電待ちタイムアウト日時を算出します。
            calcMatiTimeoutDt(context);

            // パラメータを設定します。
            WaitingTimerInfoBO param = new WaitingTimerInfoBO();
            param.setGenId(edit.getKeihoId());   // 警報ID
            param.setBillId(bilId);              // ビルID
            param.setMatiTimeoutDt(timeoutDt);   // 待ちタイムアウト日時

            AbstractInsertDAO entryDAO = new PowerfailWaitingEntryDAO();
            try {
                entryDAO.insert(conn, param);

            } catch (SQLException sqlEx) {
                throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
            }

            // 電文の警報情報のフラグを編集します。
            edit.setTidenmatiFlg(TidenmatiFlgConstants.FLG_WAITING);   // "待ち中"
            edit.setTidenMskcFlg(TidenMskcFlgConstants.BEFORE_JUDGE);  // "判断前"

            // 最小のタイムアウト日時を判定してワークに保存します。
            saveTimeoutDt(bilId, context);


        // 2) "なし"の場合:
        } else {

            // 電文の警報情報のフラグを編集します。

            if (maskWork.getTidenMskPosFlg() == TidenMskPosFlgConstants.FLAG_ON) {
                // このビルの停電マスク状態フラグ = "マスク中"の場合:
                edit.setTidenmatiFlg(TidenmatiFlgConstants.FLG_NOT_WAIT);   // "待ちなし"
                edit.setTidenMskcFlg(TidenMskcFlgConstants.FLG_MASK);       // "マスク中"

            } else {
                // "マスクなし"の場合:
                edit.setTidenmatiFlg(TidenmatiFlgConstants.FLG_NOT_WAIT);   // "待ちなし"
                edit.setTidenMskcFlg(TidenMskcFlgConstants.FLG_GENERAL);    // "マスクなし"
            }
        }

        MHH.debug(FUNCTION_NAME + " 終了");
    }

    /**
     * <p>[概 要] 停電待ちタイムアウト日時を算出します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    private void calcMatiTimeoutDt(BusinessComponentContext context) {

        // ワークエリアから停電待ちタイマ値を取り出します。
        MaskManageWorkAreaBO workArea
            = (MaskManageWorkAreaBO)context.get(MaskManageWorkAreaBO.MESSAGE_KEY);

        int timer = workArea.getTimerVal().getTidenmatiTimerVal();


        // 停電待ちタイムアウト日時 = システム日時 + タイマ値
        Calendar cal = Calendar.getInstance();
        cal.add(Calendar.SECOND, timer);         // タイマ値の単位は秒です。


        this.timeoutDt = new Timestamp(cal.getTimeInMillis());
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

}

/*
 * $Log: PowerfailMaskDeterGenBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
