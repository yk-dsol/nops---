package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.alarmanalyze.timethrhld;

import java.sql.SQLException;
import java.sql.Timestamp;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.OracleSequenceGenerator;
//CW32-0386SI 追加開始
import jp.co.ntt_f.ops.base.util.db.SelectClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
//CW32-0386SI 追加終了
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
// CW32-0386SI 追加開始
import jp.co.ntt_f.ops.common.bizcomponent.supportautoissue.SupportAutoIssueSelectDAO;
import jp.co.ntt_f.ops.common.bizcomponent.supportautoissue.SupportAutoIssueSelectInputBO;
import jp.co.ntt_f.ops.common.bizcomponent.supportclassification.SupportInfoMonitorSelectDAO;
import jp.co.ntt_f.ops.common.bizcomponent.supportclassification.SupportInfoSelectInputBO;
import jp.co.ntt_f.ops.common.bizcomponent.supportclassification.SupportInfoSelectResultBO;
// CW32-0386SI 追加終了
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.HeHuFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
// CW32-0386SI 追加行
import jp.co.ntt_f.ops.message.eis.node.group.CommonAlarmInfoGroup;
import jp.co.ntt_f.ops.message.eis.node.group.GroundAlarmInfoBO;
import jp.co.ntt_f.ops.message.eis.node.items.AutoTaioFlg;
import jp.co.ntt_f.ops.message.eis.node.items.HeHuFlg;
import jp.co.ntt_f.ops.message.eis.node.items.KeihoSistCd;
import jp.co.ntt_f.ops.message.eis.node.items.MsgKind;
import jp.co.ntt_f.ops.message.eis.node.items.SetteisbtCd;
import jp.co.ntt_f.ops.message.eis.node.items.TaioubunruiCd;
import jp.co.ntt_f.ops.message.eis.node.items.TaioubunruiNm;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.common.AbstractMonitorMonitoringBC;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.monitortimermanage.monitortimermanage.MonitorTimerSetupBC;
import jp.co.ntt_f.ops.monitoring.common.constants.MonitoringMsgKeyConstants;
import jp.co.ntt_f.ops.monitoring.common.message.EditMsgAlarmInfoBO;
import jp.co.ntt_f.ops.monitoring.common.message.TimerSetupInfoBO;
import jp.co.ntt_f.ops.monitoring.common.message.group.EditGroundAlarmInfoBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 発生・復旧チェック処理クラスです。</p>
 * <p>[詳 細] 電文の発生・復旧フラグ、発生中警報テーブルの存在有無、
 *            時間しきい値警報タイマ管理テーブルの存在有無を比較して
 *            時間しきい値警報タイマ管理テーブルへの追加又は削除、警報情報の編集を行います。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>[履 歴] 2008/03/28　CW32-0386SI 修正</p>
 * <p>Copyright(c) 2005,2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鈴木 大介
 * @author 2008/03/28 米谷 幸城 CW32-0386SI 修正
 */
final class GenRestConfirmBC extends AbstractMonitorMonitoringBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: GenRestConfirmBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "発生・復旧チェック処理";

    // CW32-0386SI 追加開始
    /**
     * ヒント句 (SELECT) です。
     */
    private static final String HINT3 = "INDEX(E_KIKIBILL E_KIKIBILL_N1) <ks:GenRestConfirmBC.java:sel>";
    // CW32-0386SI 追加終了

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(GenRestConfirmBC.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public GenRestConfirmBC(BusinessComponentContext context) {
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

        int tmValue = NullValueConstants.INT_NULL;
        byte setteiSbtCd = SetteisbtCd.NULL.getValue();
        boolean genReqFlg = false;
        // CW32-0386SI 追加行
        boolean taioubunruiFlg = false;  // 対応分類CD、対応分類名称取得を行うかどうかのフラグ
        Date timeOut;

        try {

            // 警報情報（地気）電文の取得します。
            EditGroundAlarmInfoBO groundAlarmBO
                = (EditGroundAlarmInfoBO)context.get(MonitoringMsgKeyConstants.EDIT_ALARM_GROUP_KEY);
            // 警報情報（地気）電文より警報情報を取得します。
            GroundAlarmInfoBO alarmInfoBO = (GroundAlarmInfoBO)groundAlarmBO.getAlarmInfoGroup();
            // 電文種別の取得です。
            MsgKind msgKing = alarmInfoBO.getMsgKind();
            // 発生・復旧フラグを取得
            HeHuFlg heHuFlg = alarmInfoBO.getHeHuFlg();

            // コネクションの取得を行います。
            DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

            // 電文の警報識別詳細ＣＤを取得します。
            KeihoSistCd keihoSistCd = alarmInfoBO.getKeihoSistCd();

            // CW32-0386SI 追加行
            CommonAlarmInfoGroup commonAlarmInfo = alarmInfoBO.getCommonAlarmInfo();

            if (keihoSistCd.isTimeThrhld1()) {
                // 電文の警報識別詳細ＣＤが「5：しきい値１」の場合、
                // 設定値識別には「1：しきい値１」に変換して格納、時間しきい値には時間しきい値１を格納します。
                tmValue = alarmInfoBO.getTmValue1().getValue();
                setteiSbtCd = SetteisbtCd.SETUP_VAL_1.getValue();
            } else if (keihoSistCd.isTimeThrhld2()) {
                // 電文の警報識別詳細ＣＤが「6：しきい値２」の場合、
                // 設定値識別には「2：しきい値２」に変換して格納、時間しきい値には時間しきい値２を格納します。
                tmValue = alarmInfoBO.getTmValue2().getValue();
                setteiSbtCd = SetteisbtCd.SETUP_VAL_2.getValue();
            }

            /*
             * 発生中警報テーブルの検索処理です。
             */
            // 発生中警報テーブルを検索する条件を検索用ＢＯに格納します。
            UdgenAlarmBO udgenAlarmBO = new UdgenAlarmBO();
            udgenAlarmBO.setSotiId(alarmInfoBO.getSotiId().getValue());           // 電文・監視装置ＩＤを格納します。
            udgenAlarmBO.setKeihouCd(alarmInfoBO.getKeihouCd().getValue());       // 電文・警報内容ＣＤを格納します。
            udgenAlarmBO.setKeihouSbtCd(alarmInfoBO.getKeihouSbtCd().getValue()); // 電文・警報種別ＣＤを格納します。
            udgenAlarmBO.setKeihoSibtCd(alarmInfoBO.getKeihoSibtCd().getValue()); // 電文・警報識別ＣＤを格納します。
            udgenAlarmBO.setKeihoSistCd(alarmInfoBO.getKeihoSistCd().getValue()); // 電文・警報識別詳細ＣＤを格納します。

            // 発生中警報テーブルの検索処理を実行します。
            UdgenAlarmSelectDAO udgenAlarmSelectDAO = new UdgenAlarmSelectDAO(null);
            MHH.debug("UdgenAlarmSelectDAO 起動：");
            List udgenAlarmLst = (List)udgenAlarmSelectDAO.select(conn, udgenAlarmBO);

            if (udgenAlarmLst.size() < 1) {
            // 発生中警報テーブルにレコードが存在しない場合の処理です。
                MHH.debug("|" + FUNCTION_NAME
                          + "|UdgenAlarmSelectDAO 取得レコード数（" + udgenAlarmLst.size() + "） ＞＞＞ ");

                /*
                 * 時間しきい値警報タイマ管理テーブルの検索処理です。
                 */
                TimeThrhldAlarmTimerBO alarmTimerBO = new TimeThrhldAlarmTimerBO();

                // 時間しきい値警報タイマ管理テーブルを検索する条件を検索用ＢＯに格納します。
                alarmTimerBO.setChikiId(alarmInfoBO.getChikiId().getValue()); // 電文の地気ＩＤを格納します。
                alarmTimerBO.setSetteisbtCd(setteiSbtCd);                     // 設定値識別を格納します。

                // 時間しきい値警報タイマ管理テーブルの検索処理を実行します。
                TimeThrhldAlarmTimerSelectDAO timerSelectDAO = new TimeThrhldAlarmTimerSelectDAO(null);
                MHH.debug("TimeThrhldAlarmTimerSelectDAO 起動：");
                List timerSelectLst = (List)timerSelectDAO.select(conn, alarmTimerBO);

                if (timerSelectLst.size() < 1) {
                // 時間しきい値警報タイマ管理にレコードが存在しない場合の処理です。
                    MHH.debug("|" + FUNCTION_NAME
                              + "|TimeThrhldAlarmTimerSelectDAO 取得レコード数（" + timerSelectLst.size() + "） ＞＞＞ ");

                    if (heHuFlg.isGen()) {
                    // 発生・復旧フラグが発生の場合の処理です。

                        if (msgKing.isGroundInit()) {
                        // 電文種別が地気初期の場合の処理です。

                            groundAlarmBO.setHanteiHeHuFlg(HeHuFlgConstants.GENERATING); // 判定後発生復旧フラグを発生で編集します。
                            genReqFlg = true;  // 即発行フラグをtrue：即発行（時間しきい値履歴追加処理実行）
                        } else {
                        // 電文種別が地気初期以外(地気変化・SNMP変化)の場合の処理です。

                            /*
                             * タイムアウト日時の算出を行います。
                             */
                            try {
                                SimpleDateFormat format = new SimpleDateFormat("yyyyMMddHHmmss");
                                format.parse(format.format(groundAlarmBO.getTourokuMdt()));
                                Calendar calendar = format.getCalendar();
                                calendar.add(Calendar.MINUTE, tmValue);
                                MHH.debug(calendar.getTime().toString());
                                Timestamp sikiTimout = new Timestamp(calendar.getTimeInMillis());
                                timeOut = calendar.getTime();

                                // 現在時刻を取得します。
                                Date nowDate = new Date();
                                if (timeOut.after(nowDate)) {
                                // タイムアウト日時がシステム日付以降の場合のみ追加処理を行います。

                                    TimeThrhldAlarmTimerBO timerInsertBO = new TimeThrhldAlarmTimerBO();

                                    // 時間しきい値警報タイマ管理ＩＤを採番します。
                                    timerInsertBO.setTimeSikiTimerId(
                                            OracleSequenceGenerator.nextLongValue(conn, "A_TIME_SIKI_TIMER_ID_SEQ"));

                                    // 登録データを格納します。
                                    timerInsertBO.setChikiId(alarmInfoBO.getChikiId().getValue()); // 地気ＩＤを格納します。
                                    timerInsertBO.setBillId(alarmInfoBO.getBillId().getValue());   // ビルＩＤを格納します。
                                    timerInsertBO.setSetteisbtCd(setteiSbtCd);                     // 設定値識別ＣＤを格納します。
                                    timerInsertBO.setSikiTimoutDt(sikiTimout);       // タイムアウト日時を格納します。

                                    // 時間しきい値警報タイマ管理テーブルへの追加処理を実行します。
                                    TimeThrhldAlarmTimerInsertDAO timerInsertDAO
                                        = new TimeThrhldAlarmTimerInsertDAO(null);
                                    MHH.debug("TimeThrhldAlarmTimerInsertDAO 起動：");
                                    timerInsertDAO.insert(conn, timerInsertBO);

                                    //タイマアウト電文の生成
                                    TimeThrhldTimeoutBO timeoutBO = new TimeThrhldTimeoutBO();

                                    // 電文共通ヘッダより東西OPC識別CDを取得します。
                                    EditMsgAlarmInfoBO msgAlarmInfoBO =
                                       (EditMsgAlarmInfoBO)context.get(MonitoringMsgKeyConstants.EDIT_ALARM_MSG_KEY);
                                    timeoutBO.setOpcSbtCd(msgAlarmInfoBO.getOpcSbtCd());
                                    // ビルＩＤの格納します。
                                    timeoutBO.setBillId(alarmInfoBO.getBillId().getValue());

                                    context.put(TimeThrhldTimeoutBO.MESSAGE_KEY, timeoutBO);

                                    // タイマ再設定処理を実行します。
                                    context.put(MonitoringMsgKeyConstants.MONITOR_TIMER_SETUP_KEY,
                                                new TimerSetupInfoBO());

                                    TimerResetupEditBC timerResetupEditBC = new TimerResetupEditBC(context);
                                    MHH.debug("TimerResetupEditBC 起動：");
                                    timerResetupEditBC.action();

                                    MonitorTimerSetupBC monitorTimerSetupBC = new MonitorTimerSetupBC(context);
                                    monitorTimerSetupBC.action();

                                } else {
                                // タイムアウト日時がシステム日付と同一又は、以前の場合の処理です。
                                    groundAlarmBO.setHanteiHeHuFlg(HeHuFlgConstants.GENERATING); // 判定後発生復旧フラグを発生で編集します。
                                    genReqFlg = true; // 即発行フラグをtrue：即発行（時間しきい値履歴追加処理実行）
                                }
                            } catch (ParseException e) {
                                throw new BusinessComponentException(e.getMessage(), e);
                            }
                        }
                    // CW32-0386SI 修正開始
                    // }
                    } else {
                    // 発生・復旧フラグが発生以外の場合の処理です。

                        //  自動対応管理フラグ０（自動発行対象外）を設定
                        commonAlarmInfo.setAutoTaioFlg(AutoTaioFlg.NON_CORRESPOND);

                        // 対応分類情報取得のフラグを設定する。
                        taioubunruiFlg = true;
                    }
                    // CW32-0386SI 修正終了
                } else {
                // 時間しきい値警報タイマ管理にレコードが存在する場合の処理です。
                    if (!heHuFlg.isGen()) {
                    // 発生・復旧フラグが発生以外の場合の処理です。
                        TimeThrhldAlarmTimerBO rowTimerSelect = (TimeThrhldAlarmTimerBO)timerSelectLst.get(0);
                        MHH.debug("|" + FUNCTION_NAME
                                  + "|TimeThrhldAlarmTimerSelectDAO 取得レコード数（" + timerSelectLst.size() + "） ＞＞＞ "
                                  + rowTimerSelect.toString());

                        /*
                         * 時間しきい値警報タイマ管理テーブルの削除処理です。
                         */
                        TimeThrhldAlarmTimerBO deleteBO = new TimeThrhldAlarmTimerBO();
                        deleteBO.setTimeSikiTimerId(rowTimerSelect.getTimeSikiTimerId());

                        TimeThrhldAlarmTimerDeleteDAO timerDeleteDAO = new TimeThrhldAlarmTimerDeleteDAO(null);
                        MHH.debug("TimeThrhldAlarmTimerDeleteDAO 起動：");
                        timerDeleteDAO.delete(conn, deleteBO);
                    }
                }
            } else {
            // 発生中警報テーブルにレコードが存在する場合の処理です。
                UdgenAlarmBO rowUdgenAlarm = (UdgenAlarmBO)udgenAlarmLst.get(0);
                MHH.debug("|" + FUNCTION_NAME
                          + "|UdgenAlarmSelectDAO 取得レコード数（" + udgenAlarmLst.size() + "） ＞＞＞ "
                          + rowUdgenAlarm.toString());

                if (!heHuFlg.isGen()) {
                // 発生・復旧フラグが発生以外の場合、判定後発生復旧フラグを復旧で編集します。
                    groundAlarmBO.setHanteiHeHuFlg(HeHuFlgConstants.RESTORATION);
                    groundAlarmBO.setHAKeihoId(rowUdgenAlarm.getKeihoId());
                    groundAlarmBO.setKeihoId(OracleSequenceGenerator.nextLongValue(conn, "A_KEIHO_ID_SEQ"));

                    // CW32-0386SI 追加開始
                    //  自動対応管理フラグ０（自動発行対象外）を設定
                    commonAlarmInfo.setAutoTaioFlg(AutoTaioFlg.NON_CORRESPOND);

                    // 対応分類情報取得のフラグを設定する。
                    taioubunruiFlg = true;
                    // CW32-0386SI 追加終了
                }
            }

            if (genReqFlg) {
                /*
                 * 時間しきい値１・２の設定値を取得します。
                 */
                // 検索条件に地気ＩＤを格納します。
                TimeThrhldAlarmSelectBO selectBO = new TimeThrhldAlarmSelectBO();
                selectBO.setChikiId(alarmInfoBO.getChikiId().getValue());
                // 時間しきい値警報情報検索クラスを実行して時間しきい値設定値を取得します。
                TimeThrhldAlarmSelectDAO selectDAO = new TimeThrhldAlarmSelectDAO(null);
                MHH.debug("TimeThrhldAlarmSelectDAO 起動：");
                List selectLst = (List)selectDAO.select(conn, selectBO);

                if (selectLst.size() > 0) {
                    TimeThrhldAlarmSelectBO rowSelect = (TimeThrhldAlarmSelectBO)selectLst.get(0);

                    /*
                     * 時間しきい値履歴へ追加します。
                     */
                    TimeThrhldHistoryBO historyBO = new TimeThrhldHistoryBO();
                    // 時間しきい値警報タイマ管理ＩＤを採番
                    historyBO.setKeihoId(OracleSequenceGenerator.nextLongValue(conn, "A_KEIHO_ID_SEQ"));
                    groundAlarmBO.setKeihoId(historyBO.getKeihoId());
                    // 取得した時間しきい値１設定値に登録データを格納します。
                    if (rowSelect.getTm1Value() != NullValueConstants.INT_NULL) {
                        historyBO.setTm1Value(rowSelect.getTm1Value());
                    }
                    historyBO.setSetteisbtCd1(SetteisbtCd.SETUP_VAL_1.getValue());
                    // 取得した時間しきい値２設定値に登録データを格納します。
                    if (rowSelect.getTm2Value() != NullValueConstants.INT_NULL) {
                        historyBO.setTm2Value(rowSelect.getTm2Value());
                    }
                    historyBO.setSetteisbtCd2(SetteisbtCd.SETUP_VAL_2.getValue());
                    // 時間しきい値警報履歴への追加処理を実行します。
                    TimeThrhldHistoryInsertDAO historyInsertDAO = new TimeThrhldHistoryInsertDAO(null);
                    MHH.debug("TimeThrhldHistoryInsertDAO 起動：");
                    historyInsertDAO.insert(conn, historyBO);
                }
                // CW32-0386SI 追加開始
                // 対応自動発行条件要否検索のパラメータ用BO
                SupportAutoIssueSelectInputBO supportAutoIssueSelectInputBO = new SupportAutoIssueSelectInputBO();

                //警報種別CD
                supportAutoIssueSelectInputBO.setKeihousbtCdw(alarmInfoBO.getKeihouSbtCd().getValue());
                //警報識別CD
                supportAutoIssueSelectInputBO.setKeihoSibtCdw(alarmInfoBO.getKeihoSibtCd().getValue());
                //警報識別詳細CD
                supportAutoIssueSelectInputBO.setKeihoSistCdw(alarmInfoBO.getKeihoSistCd().getValue());

                // 対応自動発行条件要否検索処理
                SupportAutoIssueSelectDAO supportAutoIssueSelectDAO = new SupportAutoIssueSelectDAO(null);

                List dbSupportAutoIssueSelectList;

                // 対応自動発行条件要否検索クラスの実行
                dbSupportAutoIssueSelectList = (List)supportAutoIssueSelectDAO.select(
                        conn, supportAutoIssueSelectInputBO);

                if (((Integer)dbSupportAutoIssueSelectList.get(0)).intValue() > 0) {
                    // 自動対応管理フラグ１（自動発行対象）を設定
                    commonAlarmInfo.setAutoTaioFlg(AutoTaioFlg.AUTO_CORRESPOND);
                } else {
                    // 自動対応管理フラグ０（自動発行対象外）を設定
                    commonAlarmInfo.setAutoTaioFlg(AutoTaioFlg.NON_CORRESPOND);
                }

                // 対応分類情報取得のフラグを設定する。
                taioubunruiFlg = true;
                // CW32-0386SI 追加終了
            }

            // CW32-0386SI 追加開始
            // 対応分類CD、対応分類名称を取得する場合
            if (taioubunruiFlg) {

                // SimpleSQLExecuterを使用し時間しきい値警報に対応するビル資産管理会社CDを取得する。
                HintClause hint = new HintClause();
                hint.clear();
                hint.setComment(HINT3);

                SelectClause select = new SelectClause();
                select.clear();
                select.column("A_SISNKAI_CD");

                WhereClause where = new WhereClause();
                where.clear();
                where.stringColumn("A_BILL_ID").equal(alarmInfoBO.getBillId().getValue());
                where.intColumn("A_GENYOU_FLG").equal(GenyouFlgConstants.FLAG_ON);
                Iterator it = SimpleSQLExecuter.select(conn, "E_KIKIBILL", select, where, hint).iterator();

                short sisnkaiCd = NullValueConstants.SHORT_NULL;
                if (it.hasNext()) {
                    HashMap data = (HashMap)it.next();
                    sisnkaiCd = Short.parseShort(String.valueOf(data.get("A_SISNKAI_CD")));
                }

                /*
                 *対応分類ＣＤ、対応分類名称を取得し、警報電文に設定する。
                 */
                // 対応分類情報検索のパラメータ用BO
                SupportInfoSelectInputBO supportInfoSelectInputBO = new SupportInfoSelectInputBO();
                //監視装置ID
                supportInfoSelectInputBO.setSotiId(alarmInfoBO.getSotiId().getValue());
                //資産管理会社CD(装置)
                supportInfoSelectInputBO.setSisnkaiSotCdw(alarmInfoBO.getSisnkaiSoCd().getValue());
                //資産管理会社CD(ビル)
                supportInfoSelectInputBO.setSisnkaiBillCd(sisnkaiCd);
                //ビルID
                supportInfoSelectInputBO.setBillIdw(alarmInfoBO.getBillId().getValue());
                //警報種別CD
                supportInfoSelectInputBO.setKeihousbtCdw(alarmInfoBO.getKeihouSbtCd().getValue());
                //警報内容CD
                supportInfoSelectInputBO.setKeihouCdw(alarmInfoBO.getKeihouCd().getValue());
                //警報識別CD
                supportInfoSelectInputBO.setKeihoSibtCdw(alarmInfoBO.getKeihoSibtCd().getValue());
                //警報識別詳細CD
                supportInfoSelectInputBO.setKeihoSistCdw(alarmInfoBO.getKeihoSistCd().getValue());

                // 対応分類情報検索処理
                SupportInfoMonitorSelectDAO supportInfoMonitorSelectDAO = new SupportInfoMonitorSelectDAO(null);

                List dbSupportInfoMonitorSelectList;

                // 対応分類情報検索クラスの実行
                dbSupportInfoMonitorSelectList = (List)supportInfoMonitorSelectDAO.select(
                        conn, supportInfoSelectInputBO);

                 SupportInfoSelectResultBO supportInfoSelectResultBO = (SupportInfoSelectResultBO)
                      dbSupportInfoMonitorSelectList.get(0);

                //対応分類ＣＤ
                 alarmInfoBO.setTaioubunruiCd(new TaioubunruiCd(supportInfoSelectResultBO.getTaioubunruiCd()));
                //対応分類名称
                 alarmInfoBO.setTaioubunruiNm(new TaioubunruiNm(supportInfoSelectResultBO.getTaioubunruiNm()));
            }
            // CW32-0386SI 追加終了
        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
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
 * $Log: GenRestConfirmBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
