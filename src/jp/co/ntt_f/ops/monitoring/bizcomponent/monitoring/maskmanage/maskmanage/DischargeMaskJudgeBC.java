package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.maskmanage.maskmanage;

import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashSet;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.EnsikenFlgConstants;
import jp.co.ntt_f.ops.common.constants.HeHuFlgConstants;
import jp.co.ntt_f.ops.common.constants.HoudenFlgConstants;
import jp.co.ntt_f.ops.common.constants.HoudenmatiFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihoMskcFlgConstants;
import jp.co.ntt_f.ops.common.constants.MessageKindConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.TidenMskcFlgConstants;
import jp.co.ntt_f.ops.common.constants.YokukaiSbtCdConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractDeleteDAO;
import jp.co.ntt_f.ops.common.util.db.AbstractInsertDAO;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.AbstractUpdateDAO;
import jp.co.ntt_f.ops.message.eis.node.common.AbstractAlarmInfoGroup;
import jp.co.ntt_f.ops.message.eis.node.items.SotiId;
import jp.co.ntt_f.ops.message.eis.node.items.TikitansiSbtCd;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.common.AbstractMonitorMonitoringBC;
import jp.co.ntt_f.ops.monitoring.common.constants.MonitoringMsgKeyConstants;
import jp.co.ntt_f.ops.monitoring.common.message.EditMsgAlarmInfoBO;
import jp.co.ntt_f.ops.monitoring.common.message.common.AbstractEditAlarmInfoGroup;
import jp.co.ntt_f.ops.monitoring.common.message.group.EditAlarmInfoList;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 放電マスクを判定するビジネスコンポーネントです。</p>
 * <p>[詳 細] マスク管理機能内において使用します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2006/08/15 CWK2-0099 MA 対応。</p>
 * <p>Copyright(c) 2005, 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 島田 文男
 * @author 2006/08/15 鈴木 加奈 CWK2-0099 MA 故障対応
 */
final class DischargeMaskJudgeBC extends AbstractMonitorMonitoringBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: DischargeMaskJudgeBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "放電マスク判定処理";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(DischargeMaskJudgeBC.class);


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public DischargeMaskJudgeBC(BusinessComponentContext context) {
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


        // 発生・復旧フラグの定数です。(よく使うわりに名前が長いので)
        final int gen = HeHuFlgConstants.GENERATING;     // "発生"
        final int rest = HeHuFlgConstants.RESTORATION;   // "復旧"


        // コンテキストから警報情報電文を取り出します。
        EditMsgAlarmInfoBO msg
            = (EditMsgAlarmInfoBO)context.get(MonitoringMsgKeyConstants.EDIT_ALARM_MSG_KEY);
        EditAlarmInfoList alarmList = msg.getEditAlarmInfoList();

        try {

            // 電文内のそれぞれの警報情報について、処理をしていきます。
            for (int alarmIndex = 0; alarmIndex < alarmList.size(); alarmIndex++) {

                AbstractEditAlarmInfoGroup edit = alarmList.get(alarmIndex);

                // 処理の振り分け判定に使用する項目を取り出します。
                int hehu = edit.getHanteiHeHuFlg();                                   // 判定後発生・復旧フラグ
                TikitansiSbtCd tiki = edit.getAlarmInfoGroup().getTikitansiSbtCd();   // 地気端子種別CD


                // (a) 放電マスク対象外
                //     発生または復旧 かつ 蓄電池放電ではない 場合
                if ((hehu == gen || hehu == rest) && !tiki.isDischarge()) {

                    edit.setHoudenmatiFlg(HoudenmatiFlgConstants.NOT_HOUDEN_MATI);  // "待ちなし"
                    edit.setHoudenFlg(HoudenFlgConstants.GENERAL);                  // "マスクなし"

                    MHH.debug("放電マスク判定 - 放電マスク対象外");
                }

                // (b) 蓄電池放電発生
                if (hehu == gen && tiki.isDischarge()) {
                    dischargeGen(edit, context);

                // (c) 蓄電池放電復旧
                } else if (hehu == rest && tiki.isDischarge()) {
                    dischargeRest(edit, context);

                // (d) 劣化判定試験発生
                } else if (hehu == gen && tiki.isLostJudge()) {
                    lostJudgeTestGen(edit, context);

                // (e) 劣化判定試験復旧
                } else if (hehu == rest && tiki.isLostJudge()) {
                    lostJudgeTestRest(edit, context);
                }


                if (MHH.isDebug()) {
                    if (edit.getHoudenmatiFlg() != NullValueConstants.INT_NULL) {
                        MHH.debug("放電待ち中フラグ  ：" + edit.getHoudenmatiFlg());
                    }
                    if (edit.getHoudenFlg() != NullValueConstants.INT_NULL) {
                        MHH.debug("放電マスク中フラグ：" + edit.getHoudenFlg());
                    }
                }
            }

        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        }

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

    /**
     * <p>[概 要] 蓄電池放電発生の処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param edit 処理対象の警報情報
     * @param context 共有オブジェクト格納オブジェクト
     * @throws SQLException DBエラーが発生した場合
     */
    private void dischargeGen(
            AbstractEditAlarmInfoGroup edit,
            BusinessComponentContext context) throws SQLException {

        MHH.debug("放電マスク判定 - 蓄電池放電発生処理");


        // この警報の監視装置IDです。
        SotiId soti = edit.getAlarmInfoGroup().getSotiId();

        // 電文中の、同一監視装置の劣化判定試験*発生*警報の件数を数えます。
        int thisMsgGenCnt
            = countLostJudgeTest(soti.getValue(), HeHuFlgConstants.GENERATING, context);

        if (thisMsgGenCnt > 0) {
            // 発生警報がある場合: 劣化試験中です
            edit.setHoudenmatiFlg(HoudenmatiFlgConstants.NOT_HOUDEN_MATI);  // "待ちなし"
            edit.setHoudenFlg(HoudenFlgConstants.MASK);                     // "マスク中"

            return;
        }


        // 電文中の、同一監視装置の劣化判定試験*復旧*警報の件数を数えます。
        int thisMsgRestCnt
            = countLostJudgeTest(soti.getValue(), HeHuFlgConstants.RESTORATION, context);

        // 発生中警報Eの、同一監視装置の劣化判定試験発生件数を数えます。
        DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);
        AbstractSelectDAO numGetDAO = new LostJudgeTestNumGetDAO();
        ArrayList ret = (ArrayList)numGetDAO.select(conn, soti);
        int udgenCnt = ((Integer)ret.get(0)).intValue();


        // (1) 電文中に同一監視装置の劣化判定試験復旧警報が存在する場合
        if (thisMsgRestCnt > 0) {
            if (udgenCnt > thisMsgRestCnt) {
                // 発生中件数のほうが多い: まだ劣化試験中
                edit.setHoudenmatiFlg(HoudenmatiFlgConstants.NOT_HOUDEN_MATI);  // "待ちなし"
                edit.setHoudenFlg(HoudenFlgConstants.MASK);                     // "マスク中"

            } else {
                // 復旧件数のほうが多い: 劣化試験中でない
                nolostJudgeTest(edit, context);
            }

        // (2) 電文中に同一監視装置の劣化判定試験復旧警報が存在しない場合
        } else {
            if (udgenCnt > 0) {
                // 発生中件数がある: 劣化試験中です
                edit.setHoudenmatiFlg(HoudenmatiFlgConstants.NOT_HOUDEN_MATI);  // "待ちなし"
                edit.setHoudenFlg(HoudenFlgConstants.MASK);                     // "マスク中"

            } else {
                // 発生中件数がない: 劣化試験中でない
                nolostJudgeTest(edit, context);
            }
        }
    }

    /**
     * <p>[概 要] 電文中の、同一監視装置の劣化判定試験警報の件数を数えます。</p>
     * <p>[詳 細] 発生警報・もしくは復旧警報を引数で指定します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param alarmSotiId 処理対象警報の監視装置ID
     * @param hehu 発生・復旧フラグ
     * @param context 共有オブジェクト格納オブジェクト
     * @return 劣化判定試験警報の件数
     */
    private int countLostJudgeTest(
            String alarmSotiId,
            int hehu,
            BusinessComponentContext context) {

        // 劣化判定試験警報の件数です。
        int cnt = 0;

        // コンテキストから警報情報電文を取り出します。
        EditMsgAlarmInfoBO msg
            = (EditMsgAlarmInfoBO)context.get(MonitoringMsgKeyConstants.EDIT_ALARM_MSG_KEY);
        EditAlarmInfoList alarmList = msg.getEditAlarmInfoList();

        for (int alarmIndex = 0; alarmIndex < alarmList.size(); alarmIndex++) {

            AbstractEditAlarmInfoGroup edit = alarmList.get(alarmIndex);
            String sotiId = edit.getAlarmInfoGroup().getSotiId().getValue();

            // 同一監視装置で、
            if (alarmSotiId.equals(sotiId)) {
                // 地気端子種別CD = "劣化判定中"の警報を数えます。
                if (edit.getHanteiHeHuFlg() == hehu
                        && edit.getAlarmInfoGroup().getTikitansiSbtCd().isLostJudge()) {
                    cnt++;
                }
            }
        }

        return cnt;
    }

    /**
     * <p>[概 要] 蓄電池放電発生時で劣化試験中でない場合の処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param edit 処理対象の警報情報
     * @param context 共有オブジェクト格納オブジェクト
     * @throws SQLException DBエラーが発生した場合
     */
    private void nolostJudgeTest(
            AbstractEditAlarmInfoGroup edit,
            BusinessComponentContext context) throws SQLException {

        // コンテキストからDB接続を取り出します。
        DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

        // 電文中のフラグを編集します。
        edit.setHoudenmatiFlg(HoudenmatiFlgConstants.HOUDEN_MATI);  // "待ち中"
        edit.setHoudenFlg(HoudenFlgConstants.BEFORE_JUDGE);         // "判断前"

        // 放電待ちタイムアウト日時を算出します。
        Timestamp timeoutDt = calcMatiTimeoutDt(context);

        // パラメータを設定して、待ちタイマ中警報管理Eに登録します。
        String bil = edit.getAlarmInfoGroup().getBillId().getValue();

        WaitingTimerInfoBO param = new WaitingTimerInfoBO();

        param.setGenId(edit.getKeihoId());   // 警報ID
        param.setBillId(bil);                // ビルID
        param.setMatiTimeoutDt(timeoutDt);   // 待ちタイムアウト日時

        AbstractInsertDAO entryDAO = new DischargeWaitingEntryDAO();
        entryDAO.insert(conn, param);

        // この警報のビルIDについて、最小のタイムアウト日時を判定してワークに保存します。
        saveTimeoutDt(bil, timeoutDt, context);
    }

    /**
     * <p>[概 要] 放電待ちタイムアウト日時を算出します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @return 算出された待ちタイムアウト日時
     */
    private Timestamp calcMatiTimeoutDt(
            BusinessComponentContext context) {

        // ワークエリアから放電待ちタイマ値を取り出します。
        MaskManageWorkAreaBO workArea
            = (MaskManageWorkAreaBO)context.get(MaskManageWorkAreaBO.MESSAGE_KEY);

        int timer = workArea.getTimerVal().getHoudenmatiTimerVal();


        // 放電待ちタイムアウト日時 = システム日時 + タイマ値
        Calendar cal = Calendar.getInstance();
        cal.add(Calendar.SECOND, timer);  // タイマ値の単位は秒です。

        return new Timestamp(cal.getTimeInMillis());
    }

    /**
     * <p>[概 要] タイムアウト日時保存判定処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param alarmBilId 処理対象警報のビルID
     * @param timeoutDt 待ちタイムアウト日時
     * @param context 共有オブジェクト格納オブジェクト
     */
    private void saveTimeoutDt(
            String alarmBilId,
            Timestamp timeoutDt,
            BusinessComponentContext context) {

        // ワークエリアからタイマ設定値のリストを取り出します。
        MaskManageWorkAreaBO workArea
            = (MaskManageWorkAreaBO)context.get(MaskManageWorkAreaBO.MESSAGE_KEY);
        ArrayList timerList = workArea.getTimerVal().getTimerValList();

        // リストから対象ビルのワークを取り出します。
        TimerValWorkGroupBO timer = null;

        for (int i = 0; i < timerList.size(); i++) {

            String bilId = ((TimerValWorkGroupBO)timerList.get(i)).getBilId();

            if (bilId.equals(alarmBilId)) {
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
     * <p>[概 要] 蓄電池放電復旧の処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param edit 処理対象の警報情報
     * @param context 共有オブジェクト格納オブジェクト
     * @throws SQLException DBエラーが発生した場合
     */
    private void dischargeRest(
            AbstractEditAlarmInfoGroup edit,
            BusinessComponentContext context) throws SQLException {

        MHH.debug("放電マスク判定 - 蓄電池放電復旧処理");


// CWK2-0099 MA 削除開始
//        // 電文中の、同一監視装置の劣化判定試験*発生*警報の件数を数えます。
//        String sotiId = edit.getAlarmInfoGroup().getSotiId().getValue();
//        int lostTestGenCnt
//            = countLostJudgeTest(sotiId, HeHuFlgConstants.GENERATING, context);
//
//        // 存在する場合: 劣化判定試験中あつかいとします。
//        if (lostTestGenCnt > 0) {
//            edit.setHoudenmatiFlg(HoudenmatiFlgConstants.HOUDEN_MATI);  // "待ち中"
//            edit.setHoudenFlg(HoudenFlgConstants.MASK);                 // "マスク中"
//
//            return;
//        }
// CWK2-0099 MA 削除終了


        // コンテキストからDB接続を取り出します。
        DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

        // 待ちタイマ中警報管理Eの復旧警報IDを、警報情報の警報IDに更新します。
        int waitingCnt = 0;   // 更新件数
        AbstractUpdateDAO updDAO = new DischargeWaitingRestUpdDAO();
        waitingCnt = updDAO.update(conn, edit);

        MHH.debug("待ちタイマ中警報管理E: " + waitingCnt + "件更新しました。");


        // 放電待ちタイマ中のレコードが存在した: 放電待ち中です。
        if (waitingCnt > 0) {
            edit.setHoudenmatiFlg(HoudenmatiFlgConstants.HOUDEN_MATI);  // "待ち中"
            edit.setHoudenFlg(HoudenFlgConstants.BEFORE_JUDGE);         // "判断前"

        // レコードが存在しない: 放電待ちではない
        } else {
            // 発生中警報Eより、放電マスク中フラグを取得します。
            AbstractSelectDAO flgGetDAO = new HoudenFlgGetDAO();
            ArrayList ret = (ArrayList)flgGetDAO.select(conn, edit);
            int houdenFlg = ((Integer)ret.get(0)).intValue();

            edit.setHoudenmatiFlg(HoudenmatiFlgConstants.NOT_HOUDEN_MATI);  // "待ちなし"
            edit.setHoudenFlg(houdenFlg);  // 取得した放電マスク中フラグ
        }
    }

    /**
     * <p>[概 要] 劣化判定試験発生の処理です。</p>
     * <p>[詳 細] 放電待ちを解除して、放電マスク中フラグを"マスク中"に更新します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param edit 処理対象の警報情報
     * @param context 共有オブジェクト格納オブジェクト
     * @throws SQLException DBエラーが発生した場合
     */
    private void lostJudgeTestGen(
            AbstractEditAlarmInfoGroup edit,
            BusinessComponentContext context) throws SQLException {

        MHH.debug("放電マスク判定 - 劣化判定試験発生処理");


        // コンテキストからDB接続を取り出します。
        DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

        // 対象監視装置の放電待ち警報を取得します。
        ArrayList ret = null;
        AbstractSelectDAO alarmGetDAO = new DischargeWaitingAlarmGetDAO();
        ret = (ArrayList)alarmGetDAO.select(conn, edit);

        // 検索結果がない場合: 何もしません。
        if (ret.isEmpty()) {
            return;
        }


        // 待ちタイマ中警報管理Eを削除する警報IDを格納します。
        ArrayList keihoIdList = new ArrayList();

        // これらの警報の放電マスク中フラグは"マスク中"となります。
        int houdenFlg = HoudenFlgConstants.MASK;
        // これらの警報の抑止解除種別CDは"未設定"となります。
        int yokukaiSbt = YokukaiSbtCdConstants.NON_SETUP;

        for (int i = 0; i < ret.size(); i++) {

            UdgenAlarmInfoBO udgen = (UdgenAlarmInfoBO)ret.get(i);

            // フラグ状態変更通知情報ワークを編集します。
            editFlagChgWork(houdenFlg, udgen, context);
            // 複合フラグ判定情報ワークを編集します。
            editMultiFlagWork(houdenFlg, yokukaiSbt, udgen, context);
            // システム確認警報情報ワークを編集します。
            editConfirmWork(udgen, context);

            // 発生の警報の場合、警報IDをリストに追加します。
            if (udgen.getHehuFlg() == HeHuFlgConstants.GENERATING) {
                keihoIdList.add(new Long(udgen.getGenId()));
            }
        }


        // 放電待ち解除: 待ちタイマ中警報管理Eから、これらの警報を削除します。
        // 警報IDリストをパラメータにセットして、削除処理を実行します。
        SrchKeyListBO param = new SrchKeyListBO();
        param.setKeyList(keihoIdList);

        AbstractDeleteDAO deleteDAO = new DischargeWaitingDeleteDAO();
        int delCnt = deleteDAO.delete(conn, param);

        MHH.debug("待ちタイマ中警報管理E: " + delCnt + "件削除しました。");
    }

    /**
     * <p>[概 要] 劣化判定試験復旧の処理です。</p>
     * <p>[詳 細] 蓄電池放電警報の放電マスク中フラグを"通常"に更新します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param edit 処理対象の警報情報
     * @param context 共有オブジェクト格納オブジェクト
     * @throws SQLException DBエラーが発生した場合
     */
    private void lostJudgeTestRest(
            AbstractEditAlarmInfoGroup edit,
            BusinessComponentContext context) throws SQLException {

        MHH.debug("放電マスク判定 - 劣化判定試験復旧処理");

        // 検索結果を格納します。
        ArrayList ret = null;


        // この警報の監視装置IDです。
        SotiId soti = edit.getAlarmInfoGroup().getSotiId();

        // 電文中の、同一監視装置の劣化判定試験*発生*警報の件数を数えます。
        int thisMsgGenCnt
            = countLostJudgeTest(soti.getValue(),
                    HeHuFlgConstants.GENERATING,    // "発生"
                    context);

        // 同一監視装置の劣化判定試験発生警報が存在する場合:
        if (thisMsgGenCnt > 0) {
            // 処理なし
            MHH.debug("電文中に同一監視装置の劣化判定試験発生警報あり: マスク解除しません。");
            return;
        }


        // コンテキストからDB接続を取り出します。
        DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

        // 発生中警報Eの、同一監視装置の劣化判定試験発生件数を数えます。
        AbstractSelectDAO numGetDAO = new LostJudgeTestNumGetDAO();
        ret = (ArrayList)numGetDAO.select(conn, soti);
        int udgenCnt = ((Integer)ret.get(0)).intValue();

        // 電文中の、同一監視装置の劣化判定試験*復旧*警報の件数を数えます。
        int thisMsgRestCnt
            = countLostJudgeTest(soti.getValue(),
                    HeHuFlgConstants.RESTORATION,   // "復旧"
                    context);

        // 2つの件数が一致しない場合:
        if (thisMsgRestCnt != udgenCnt) {
            MHH.debug("電文中の復旧件数が不足: マスク解除しません。");
            return;
        }


        // 電文中の、同一監視装置の蓄電池放電復旧警報を取得します。
        ArrayList dischargeRestList = getDischargeRestAlarm(soti.getValue(), context);

        // 発生中警報Eから、この監視装置の放電マスク中の蓄電池放電警報を取得します。
        AbstractSelectDAO alarmGetDAO = new DischargeMaskAlarmGetDAO();
        ret = (ArrayList)alarmGetDAO.select(conn, soti);


        // これらの警報の放電マスク中フラグは"通常"となります。
        int houdenFlg = HoudenFlgConstants.GENERAL;
        // これらの警報の抑止解除種別CDは"劣化試験"となります。
        int yokukaiSbt = YokukaiSbtCdConstants.LOST_TEST;

        // 発生中警報Eから取得した各放電マスク中蓄電池放電警報に対して、処理していきます。
        for (int udgenIndex = 0; udgenIndex < ret.size(); udgenIndex++) {

            UdgenAlarmInfoBO udgen = (UdgenAlarmInfoBO)ret.get(udgenIndex);

            // 電文中に同一監視装置の蓄電池放電復旧警報が存在する場合:
            if (!dischargeRestList.isEmpty()) {

                int skipFlg = 0;

                for (int restIndex = 0; restIndex < dischargeRestList.size(); restIndex++) {
                    AbstractAlarmInfoGroup dischargeRest
                        = (AbstractAlarmInfoGroup)dischargeRestList.get(restIndex);

                    int keihouSbtCd = dischargeRest.getKeihouSbtCd().getValue();  // 警報種別CD
                    int keihouCd = dischargeRest.getKeihouCd().getValue();        // 警報内容CD
                    int keihoSibtCd = dischargeRest.getKeihoSibtCd().getValue();  // 警報識別CD
                    int keihoSistCd = dischargeRest.getKeihoSistCd().getValue();  // 警報識別詳細CD

                    // これらの値がすべて一致する = 劣化判定試験復旧と同時に復旧する蓄電池放電が
                    //                          電文中に存在する
                    if (udgen.getKeihouSbtCd() == keihouSbtCd
                            && udgen.getKeihouCd() == keihouCd
                            && udgen.getKeihoSibtCd() == keihoSibtCd
                            && udgen.getKeihoSistCd() == keihoSistCd) {
                        // この蓄電池放電警報はマスク中のままになります = フラグ状態変更処理はしません。
                        if (MHH.isDebug()) {
                            MHH.debug("劣化判定試験と同時に復旧する蓄電池放電: マスク解除しません。"
                                    + dischargeRest.toString());
                        }
                        skipFlg++;
                    }
                }

                if (skipFlg > 0) {
                    continue;
                }
            }

            // ここではかならず"発生"になります。(SQLでは取ってきてません)
            udgen.setHehuFlg(HeHuFlgConstants.GENERATING);
            // フラグ状態変更通知情報ワークを編集します。
            editFlagChgWork(houdenFlg, udgen, context);
            // 複合フラグ判定情報ワークを編集します。
            editMultiFlagWork(houdenFlg, yokukaiSbt, udgen, context);
        }
    }

    /**
     * <p>[概 要] 電文中の、同一監視装置の蓄電池放電復旧警報を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param alarmSotiId 処理対象の監視装置ID
     * @param context 共有オブジェクト格納オブジェクト
     * @return 蓄電池放電復旧警報(AbstractAlarmInfoGroup)のリスト
     */
    private ArrayList getDischargeRestAlarm(
            String alarmSotiId,
            BusinessComponentContext context) {

        // 返値を格納します。
        ArrayList dischargeRest = new ArrayList();


        // コンテキストから警報情報電文を取り出します。
        EditMsgAlarmInfoBO msg
            = (EditMsgAlarmInfoBO)context.get(MonitoringMsgKeyConstants.EDIT_ALARM_MSG_KEY);
        EditAlarmInfoList alarmList = msg.getEditAlarmInfoList();

        for (int i = 0; i < alarmList.size(); i++) {
            AbstractEditAlarmInfoGroup edit = alarmList.get(i);
            String sotiId = edit.getAlarmInfoGroup().getSotiId().getValue();

            // 同一監視装置で、
            if (alarmSotiId.equals(sotiId)) {
                // 判定後発生・復旧フラグ = "復旧" かつ 地気端子種別CD = "蓄電池放電"の場合:
                if (edit.getHanteiHeHuFlg() == HeHuFlgConstants.RESTORATION
                        && edit.getAlarmInfoGroup().getTikitansiSbtCd().isDischarge()) {

                    // リストに追加します。
                    dischargeRest.add(edit.getAlarmInfoGroup());
                }
            }
        }

        return dischargeRest;
    }

    /**
     * <p>[概 要] フラグ状態変更通知情報編集処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param houdenFlg 放電マスク中フラグの更新値
     * @param udgen 処理対象警報情報
     * @param context 共有オブジェクト格納オブジェクト
     */
    private void editFlagChgWork(
            int houdenFlg,
            UdgenAlarmInfoBO udgen,
            BusinessComponentContext context) {

        // ワークエリアからフラグ状態変更通知情報のリストを取り出します。
        MaskManageWorkAreaBO workArea
            = (MaskManageWorkAreaBO)context.get(MaskManageWorkAreaBO.MESSAGE_KEY);
        ArrayList flgChgList
            = workArea.getFlgPosChgNoticeInfo().getFlgPosChgNoticeInfoList();

        // 検索結果からキーとする値を取り出します。
        long genId = udgen.getGenId();      // 発生警報ID
        long recvId = udgen.getRecvId();    // 復旧警報ID
        int hehuFlg = udgen.getHehuFlg();   // 発生・復旧フラグ

        // これらがフラグ状態変更通知情報に存在するかをチェックします。
        int existCnt = 0;    // 存在件数確認用
        for (int workIndex = 0; workIndex < flgChgList.size(); workIndex++) {

            FlagStatChgInfoGroupBO flgChg
                = (FlagStatChgInfoGroupBO)flgChgList.get(workIndex);
            if (genId == flgChg.getGenId()
                    && recvId == flgChg.getRecvId()
                    && hehuFlg == flgChg.getHehuFlg()) {
                // 存在する場合: 放電マスク中フラグを更新します。
                flgChg.setHoudenFlg(houdenFlg);
                existCnt++;
            }
        }
        // 存在しない場合: 取得値をもとに新しく作成します。
        if (existCnt == 0) {
            FlagStatChgInfoGroupBO newFlgChg = new FlagStatChgInfoGroupBO();
            newFlgChg.setGenId(genId);                               // 発生警報ID
            newFlgChg.setRecvId(recvId);                             // 復旧警報ID
            newFlgChg.setHehuFlg(hehuFlg);                           // 発生・復旧フラグ
            newFlgChg.setSotiId(udgen.getSotiId());                  // 監視装置ID
            newFlgChg.setSisnkaiCd(udgen.getSisnkaiCd());            // 設備資産管理会社CD
            newFlgChg.setKeihouCd(udgen.getKeihouCd());              // 警報内容CD
            newFlgChg.setKeihouSbtCd(udgen.getKeihouSbtCd());        // 警報種別CD
            newFlgChg.setKeihoSibtCd(udgen.getKeihoSibtCd());        // 警報識別CD
            newFlgChg.setKeihoSistCd(udgen.getKeihoSistCd());        // 警報識別詳細CD
            newFlgChg.setTikitansiSbtCd(udgen.getTikitansiSbtCd());  // 地気端子種別CD
            newFlgChg.setHoudenFlg(houdenFlg);                       // 放電マスク中フラグ
            newFlgChg.setSinsetuFlg(udgen.getSinsetuFlg());          // 新設試験中モードフラグ
            newFlgChg.setMsgKind(MessageKindConstants.STATUS_CHG);   // 電文種別 = "状態変化"
            newFlgChg.setSitenCd(udgen.getSitenCd());                // ブロック支店CD
            newFlgChg.setEigyoCd(udgen.getEigyoCd());                // 県域支店CD
            newFlgChg.setScCd(udgen.getScCd());                      // サービスセンタCD
            newFlgChg.setBilId(udgen.getBillId());                   // ビルID
            // ワークエリアのリストに追加します。
            flgChgList.add(newFlgChg);
        }
    }

    /**
     * <p>[概 要] 複合フラグ判定情報編集処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param houdenFlg 放電マスク中フラグの更新値
     * @param yokukaiSbt 抑止解除種別CDの更新値
     * @param udgen 処理対象警報情報
     * @param context 共有オブジェクト格納オブジェクト
     */
    private void editMultiFlagWork(
            int houdenFlg,
            int yokukaiSbt,
            UdgenAlarmInfoBO udgen,
            BusinessComponentContext context) {

        // ワークエリアから複合フラグ判定情報のリストを取り出します。
        MaskManageWorkAreaBO workArea
            = (MaskManageWorkAreaBO)context.get(MaskManageWorkAreaBO.MESSAGE_KEY);
        ArrayList multiFlgList
            = workArea.getMultiFlgJudgeInfo().getMultiFlgJudgeInfoList();

        // 検索結果からキーとする警報IDを取り出します。
        long keihoId = NullValueConstants.LONG_NULL;

        if (udgen.getHehuFlg() == HeHuFlgConstants.GENERATING) {
            keihoId = udgen.getGenId();     // 発生警報の場合、発生警報ID
        } else if (udgen.getHehuFlg() == HeHuFlgConstants.RESTORATION) {
            keihoId = udgen.getRecvId();    // 復旧警報の場合、復旧警報ID
        }
        // 上記のどちらかしかありえません

        // この発生警報IDが複合フラグ判定情報に存在するかをチェックします。
        int existCnt = 0;    // 存在件数確認用

        for (int i = 0; i < multiFlgList.size(); i++) {
            MultiFlagJudgeInfoGroupBO multiFlg
                = (MultiFlagJudgeInfoGroupBO)multiFlgList.get(i);
            // 存在する場合: 放電マスク中フラグを更新します。
            if (keihoId == multiFlg.getKeihoId()) {
                multiFlg.setHoudenFlg(houdenFlg);
                // このとき、ワーク中のすべてのマスク中フラグが"通常"であれば
                if (multiFlg.getEnsikenFlg() == EnsikenFlgConstants.FLG_NON_TEST
                        && multiFlg.getHoudenFlg() == HoudenFlgConstants.GENERAL
                        && multiFlg.getTidenMskcFlg() == TidenMskcFlgConstants.FLG_GENERAL
                        && multiFlg.getKeihoMskcFlg() == KeihoMskcFlgConstants.NOMAL) {
                    // 抑止解除種別CDを更新します。
                    multiFlg.setYokukaiSbtCd(yokukaiSbt);
                }
                existCnt++;
            }
        }
        // 存在しない場合：検索結果をもとに新しく作成します。
        if (existCnt == 0) {
            // 検索結果を格納しておきます。
            int ensikenFlg = udgen.getEnsikenFlg();        // 遠隔試験中フラグ
            int tidenMskcFlg = udgen.getTidenMskcFlg();    // 停電マスク中フラグ
            int keihoMskcFlg = udgen.getKeihoMskcFlg();    // 警報マスク中フラグ

            MultiFlagJudgeInfoGroupBO newMultiFlg = new MultiFlagJudgeInfoGroupBO();
            newMultiFlg.setKeihoId(keihoId);                               // (発生)警報ID
            newMultiFlg.setEnsikenFlg(ensikenFlg);                         // 遠隔試験中フラグ
            newMultiFlg.setHoudenFlg(houdenFlg);                           // 放電マスク中フラグ(引数)
            newMultiFlg.setTidenMskcFlg(tidenMskcFlg);                     // 停電マスク中フラグ
            newMultiFlg.setKeihoMskcFlg(keihoMskcFlg);                     // 警報マスク中フラグ
            newMultiFlg.setBeforeHoudenFlg(udgen.getHoudenFlg());          // 判定前放電マスク中フラグ(取得値)
            newMultiFlg.setYokukaiSbtCd(YokukaiSbtCdConstants.NON_SETUP);  // 抑止解除種別CD = "未設定"
            // これらすべてのマスク中フラグが"通常"であれば
            if (ensikenFlg == EnsikenFlgConstants.FLG_NON_TEST
                    && houdenFlg == HoudenFlgConstants.GENERAL
                    && tidenMskcFlg == TidenMskcFlgConstants.FLG_GENERAL
                    && keihoMskcFlg == KeihoMskcFlgConstants.NOMAL) {
                // 抑止解除種別CDを更新します。
                newMultiFlg.setYokukaiSbtCd(yokukaiSbt);
            }
            // ワークエリアのリストに追加します。
            multiFlgList.add(newMultiFlg);
        }
    }

    /**
     * <p>[概 要] システム確認警報情報ワーク編集処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param udgen 処理対象警報情報
     * @param context 共有オブジェクト格納オブジェクト
     */
    private void editConfirmWork(
            UdgenAlarmInfoBO udgen,
            BusinessComponentContext context) {

        // システム確認ワークから警報IDセットを取り出します。
        MaskManageWorkAreaBO workArea
            = (MaskManageWorkAreaBO)context.get(MaskManageWorkAreaBO.MESSAGE_KEY);
        HashSet keihoIdSet = workArea.getConfirmAlarm().getKeihoIdSet();


        long recvId = udgen.getRecvId();   // 復旧警報ID

        // 復旧警報IDがセットされている場合(待ち警報が復旧後・タイムアウト前):
        //  -> ワークに両方の警報IDを保存します。
        if (recvId != NullValueConstants.LONG_NULL) {
            keihoIdSet.add(new Long(recvId));            // 復旧警報ID
            keihoIdSet.add(new Long(udgen.getGenId()));  // 発生警報ID
        }
    }

}

/*
 * $Log: DischargeMaskJudgeBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
