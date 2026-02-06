package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.alarmanalyze.timethrhld;

import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.eis.items.common.CenterDivId;
import jp.co.ntt_f.ops.base.message.timer.ITimeoutMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.OracleSequenceGenerator;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
//v3_2-16,35 追加開始
import jp.co.ntt_f.ops.common.bizcomponent.supportautoissue.SupportAutoIssueSelectDAO;
import jp.co.ntt_f.ops.common.bizcomponent.supportautoissue.SupportAutoIssueSelectInputBO;
import jp.co.ntt_f.ops.common.bizcomponent.supportclassification.SupportInfoMonitorSelectDAO;
import jp.co.ntt_f.ops.common.bizcomponent.supportclassification.SupportInfoSelectInputBO;
import jp.co.ntt_f.ops.common.bizcomponent.supportclassification.SupportInfoSelectResultBO;
//v3_2-16,35 追加終了
import jp.co.ntt_f.ops.common.constants.BkeiFlgConstants;
import jp.co.ntt_f.ops.common.constants.MikakuFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.TaiocyuFlgConstants;
import jp.co.ntt_f.ops.common.constants.TushinCFlgConstants;
import jp.co.ntt_f.ops.message.eis.node.group.GroundAlarmInfoBO;
import jp.co.ntt_f.ops.message.eis.node.items.AutoDevFlg;
import jp.co.ntt_f.ops.message.eis.node.items.AutoTaioFlg;
import jp.co.ntt_f.ops.message.eis.node.items.BillId;
import jp.co.ntt_f.ops.message.eis.node.items.BillRid;
import jp.co.ntt_f.ops.message.eis.node.items.BlrankCd;
import jp.co.ntt_f.ops.message.eis.node.items.ChikiId;
import jp.co.ntt_f.ops.message.eis.node.items.EigyoCd;
import jp.co.ntt_f.ops.message.eis.node.items.EigyoRid;
import jp.co.ntt_f.ops.message.eis.node.items.FloorCd;
import jp.co.ntt_f.ops.message.eis.node.items.FloorNm;
import jp.co.ntt_f.ops.message.eis.node.items.HeHuFlg;
import jp.co.ntt_f.ops.message.eis.node.items.KeihoMskFlg;
import jp.co.ntt_f.ops.message.eis.node.items.KeihoSibtCd;
import jp.co.ntt_f.ops.message.eis.node.items.KeihoSistCd;
import jp.co.ntt_f.ops.message.eis.node.items.KeihodtSbt;
import jp.co.ntt_f.ops.message.eis.node.items.KeihouCd;
import jp.co.ntt_f.ops.message.eis.node.items.KeihouNm;
import jp.co.ntt_f.ops.message.eis.node.items.KeihouSbtCd;
import jp.co.ntt_f.ops.message.eis.node.items.KeihouSbtNm;
import jp.co.ntt_f.ops.message.eis.node.items.KsouchiRid;
import jp.co.ntt_f.ops.message.eis.node.items.MacroFlg;
import jp.co.ntt_f.ops.message.eis.node.items.MbFlg;
import jp.co.ntt_f.ops.message.eis.node.items.MsgKind;
import jp.co.ntt_f.ops.message.eis.node.items.ScCd;
import jp.co.ntt_f.ops.message.eis.node.items.ScRid;
import jp.co.ntt_f.ops.message.eis.node.items.SetteisbtCd;
import jp.co.ntt_f.ops.message.eis.node.items.SinsetuFlg;
import jp.co.ntt_f.ops.message.eis.node.items.SisnjgbuCd;
import jp.co.ntt_f.ops.message.eis.node.items.SisnjghbCd;
import jp.co.ntt_f.ops.message.eis.node.items.SisnjgshCd;
import jp.co.ntt_f.ops.message.eis.node.items.SisnjgshRid;
import jp.co.ntt_f.ops.message.eis.node.items.SisnkaiCd;
import jp.co.ntt_f.ops.message.eis.node.items.SisnkaiRid;
import jp.co.ntt_f.ops.message.eis.node.items.SitenCd;
import jp.co.ntt_f.ops.message.eis.node.items.SitenRid;
import jp.co.ntt_f.ops.message.eis.node.items.SotiId;
import jp.co.ntt_f.ops.message.eis.node.items.TaioubunruiCd;
import jp.co.ntt_f.ops.message.eis.node.items.TaioubunruiNm;
import jp.co.ntt_f.ops.message.eis.node.items.TidenMskFlg;
import jp.co.ntt_f.ops.message.eis.node.items.TikitansiSbtCd;
import jp.co.ntt_f.ops.message.eis.node.items.TmValue;
import jp.co.ntt_f.ops.message.eis.node.items.UnitSu;
import jp.co.ntt_f.ops.message.eis.node.items.XferId;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.alarmanalyze.alarmanalyzenotice.AlarmAnalyzeNoticeBC;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.common.AbstractMonitorMonitoringBC;
import jp.co.ntt_f.ops.monitoring.common.constants.FunctionConstants;
import jp.co.ntt_f.ops.monitoring.common.constants.MonitoringMsgKeyConstants;
import jp.co.ntt_f.ops.monitoring.common.message.EditMsgAlarmInfoBO;
import jp.co.ntt_f.ops.monitoring.common.message.TimeoutInfoBO;
import jp.co.ntt_f.ops.monitoring.common.message.group.EditAlarmInfoList;
import jp.co.ntt_f.ops.monitoring.common.message.group.EditGroundAlarmInfoBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 時間しきい値タイムアウト処理クラスです。</p>
 * <p>[詳 細] 電文の発生・復旧フラグ、発生中警報テーブルの存在有無、
 *            時間しきい値警報タイマ管理テーブルの存在有無を比較して
 *            時間しきい値警報タイマ管理テーブルへの追加又は削除、警報情報の編集を行います。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>[履 歴] 2006/09/21 CWK2-0140 FC2 対応。
 *            2007/05/28 故障管理ID:0000313 対応。
 *            2008/01/11 v3_2-16,35 変更。</p>
 * <p>Copyright(c) 2005, 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鈴木 大介
 * @author 2006/09/21 鈴木 加奈 CWK2-0140 FC2 メッセージ変更
 * @author 2007/05/28 方 頴慧 故障管理ID:0000313 対応
 * @author 2008/01/11 李 哲換 v3_2-16,35 変更
 */
public class TimeThrhldTimeoutBC extends AbstractMonitorMonitoringBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TimeThrhldTimeoutBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "時間しきい値タイムアウト処理";

    /**
     * 警報情報をコンテキストにマッピングする際のキーです。
     */
    public static final String TIME_THRHLD_ALARM_MSG_KEY = "TIME_THRHLD_ALARM_MSG_KEY";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(TimeThrhldTimeoutBC.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public TimeThrhldTimeoutBC(BusinessComponentContext context) {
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

        String thrhldNo;

        try {
            /*
             * 初期処理を行います。
             */
            // コンテキストからタイムアウト電文を取得します。
            TimeoutInfoBO timeOutMsg
                = (TimeoutInfoBO)context.get(ITimeoutMessage.TIMEOUT_MESSAGE_KEY);
            // コネクションの取得を行います。
            DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

            // タイムアウト処理にて使用するシステム日付を取得します。
            Timestamp sysDate = new Timestamp(System.currentTimeMillis());

            /*
             * タイムアウト情報(時間しきい値警報タイマ管理)を取得します。
             */
            // 検索条件としてビルＩＤを格納します。
            TimeThrhldAlarmTimerBO timeOutInfoBO = new TimeThrhldAlarmTimerBO();
            timeOutInfoBO.setBillId(timeOutMsg.getBillId());
            timeOutInfoBO.setSysDate(sysDate);

            // タイムアウト情報検索処理を実行します。
            TimeoutInfoSelectDAO timeOutDAO = new TimeoutInfoSelectDAO(null);
            List timeOutLst = (List)timeOutDAO.select(conn, timeOutInfoBO);

            // タイムアウト情報削除処理を実行します。
            TimeoutInfoDeleteDAO timeoutInfoDeleteDAO = new TimeoutInfoDeleteDAO(null);
            timeoutInfoDeleteDAO.delete(conn, timeOutInfoBO);

            /*
             * タイマアウト電文の生成とビルＩＤの格納です。
             */
            TimeThrhldTimeoutBO timeoutBO = new TimeThrhldTimeoutBO();
            timeoutBO.setOpcSbtCd(timeOutMsg.getOpcSbtCd());
            timeoutBO.setBillId(timeOutInfoBO.getBillId());
            context.put(TimeThrhldTimeoutBO.MESSAGE_KEY, timeoutBO);

            /*
             * タイマの再設定を行います。
             */
            TimerResetupEditBC timerResetupBC = new TimerResetupEditBC(context);
            timerResetupBC.action();

            EditMsgAlarmInfoBO msgAlsrmInfo = new EditMsgAlarmInfoBO();
            EditAlarmInfoList list = msgAlsrmInfo.getEditAlarmInfoList();

            // 東西ＯＰＣ識別ＣＤを設定します。
            msgAlsrmInfo.setOpcSbtCd(timeOutMsg.getOpcSbtCd());

            MHH.debug("|" + FUNCTION_NAME
                    + "|TimeoutInfoSelectDAO 取得レコード数(" + timeOutLst.size() + ") \n");

            // 取得した情報件数分 処理を繰返します。
            for (int i = 0; i < timeOutLst.size(); i++) {
                // 処理対象の取得データを格納します。
                TimeThrhldAlarmTimerBO rowTimeOutInfo = (TimeThrhldAlarmTimerBO)timeOutLst.get(i);
                MHH.debug("|" + FUNCTION_NAME
                        + "|TimeoutInfoSelectDAO 取得データ >>> \n" + rowTimeOutInfo.toString());

                TimeThrhldAlarmSelectBO selectBO = new TimeThrhldAlarmSelectBO();
                selectBO.setChikiId(rowTimeOutInfo.getChikiId());

                // 時間しきい値警報情報検索処理を実行します。
                TimeThrhldAlarmSelectDAO selectDAO = new TimeThrhldAlarmSelectDAO(null);
                List selectLst = (List)selectDAO.select(conn, selectBO);

                if (selectLst.size() < 1) {
                    // 時間しきい値警報情報が存在しない場合はログを出力します。
                    if (rowTimeOutInfo.getSetteisbtCd() == SetteisbtCd.SETUP_VAL_1.getValue()) {
                        // 取得したタイムアウト情報の設定値識別ＣＤが「1：設定値１」の場合、
                        thrhldNo = "１";     // 時間しきい値の添え字を'１'で設定します。
                    } else {
                        // 取得したタイムアウト情報の設定値識別ＣＤが「2：設定値２」の場合、
                        thrhldNo = "２";     // 時間しきい値の添え字を'２'で設定します。
                    }

                    String[] messageValue = new String[]{
                            "地気E,情報転送装置E,警報内容E,警報種別E,対応分類E"
                          + ",監視装置E,ビルE,設置フロアE,ブロック支店E,県域支店E,サービスセンタE,資産管理会社E,資産管理事務所E"
                          , "地気.地気ID = " + rowTimeOutInfo.getChikiId()
                          + ",地気.情報転送装置ID = 情報転送装置.情報転送装置ID"
                          + ",地気.警報内容CD = 警報内容.警報内容CD"
                          + ",地気.時間しきい値" + thrhldNo + "警報種別CD = 警報種別.警報種別CD"
                          + ",地気.時間しきい値" + thrhldNo + "対応分類CD = 対応分類.対応分類CD"
                          + ",地気.監視装置ID = 監視装置.監視装置ID"
                          + ",監視装置.設置フロアCD = 設置フロア.設置フロアCD"
                          + ",監視装置.ブロック支店CD = ブロック支店.ブロック支店CD"
                          + ",監視装置.県域支店CD = 県域支店.県域支店CD"
                          + ",監視装置.サービスセンタCD = サービスセンタ.サービスセンタCD"
                          + ",監視装置.資産管理会社CD = 資産管理会社.資産管理会社CD"
                          + ",監視装置.資産管理事業所CD = 資産管理事業所.資産管理事業所CD"
                          + ",監視装置.ビルID = ビル.ビルID"
                          + ",ビル.資産管理会社CD = 資産管理会社.資産管理会社CD"};
                    // CWK2-0140 FC2 修正行
                    //writeWarningLog("LZ00108", messageValue);
                    writeErrorLog("LZ00108", messageValue);

                    continue;
                }

                // 時間しきい値警報情報を格納します。
                TimeThrhldAlarmSelectBO rowSelect = (TimeThrhldAlarmSelectBO)selectLst.get(0);
                MHH.debug("|" + FUNCTION_NAME
                        + "|TimeThrhldAlarmSelectDAO 取得データ >>> \n" + rowSelect.toString());

                /*
                 * 時間しきい値履歴へ追加します。
                 */
                TimeThrhldHistoryBO historyBO = new TimeThrhldHistoryBO();
                // 時間しきい値警報タイマ管理ＩＤを採番します。
                historyBO.setKeihoId(OracleSequenceGenerator.nextLongValue(conn, "A_KEIHO_ID_SEQ"));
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
                historyInsertDAO.insert(conn, historyBO);

                // 警報情報を作成し、編集用警報情報の警報情報に格納します。
                EditGroundAlarmInfoBO editGAlarmInfoBO = new EditGroundAlarmInfoBO();
                // v3_2-16,35 修正行
                //editGAlarmInfoBO.setAlarmInfoGroup(setAlarmInfo(rowSelect, rowTimeOutInfo));
                editGAlarmInfoBO.setAlarmInfoGroup(setAlarmInfo(rowSelect, rowTimeOutInfo, conn));

                // 編集用警報情報の項目を設定します。
                editGAlarmInfoBO.setKeihoId(historyBO.getKeihoId());
                editGAlarmInfoBO.setHanteiHeHuFlg(HeHuFlg.GEN.getValue());
                editGAlarmInfoBO.setTourokuMdt(rowTimeOutInfo.getSikiTimoutDt());
                editGAlarmInfoBO.setTushincFlg(TushinCFlgConstants.NORMAL);
                editGAlarmInfoBO.setTaiocyuFlg(TaiocyuFlgConstants.FLG_BEFORE);
                editGAlarmInfoBO.setMikakuFlg(MikakuFlgConstants.NOT_CONFIRMED);
                editGAlarmInfoBO.setRecUpdateId(FunctionConstants.TIMER_THRHLD_MANAGE_ID);
                editGAlarmInfoBO.setBkeiFlg(BkeiFlgConstants.FLG_GENERAL);

                list.add(editGAlarmInfoBO);
            }

            if (MHH.isDebug()) {
                MHH.debug("|" + FUNCTION_NAME + "|警報電文 >>>" + msgAlsrmInfo.toString());
            }

            if (timeOutLst.size() < 1) {
                throw new EscapeBusinessComponentException();
            }

            context.put(MonitoringMsgKeyConstants.EDIT_ALARM_MSG_KEY, msgAlsrmInfo);

            // 警報分析通知機能を実行します。
            AlarmAnalyzeNoticeBC alarmAnalyzeNoticeBC = new AlarmAnalyzeNoticeBC(context);
            alarmAnalyzeNoticeBC.action();

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);

        } catch (EscapeBusinessComponentException escEx) {
            throw escEx;

        }
    }

    /**
     * <p>[概 要] 警報情報（地気）を返します。</p>
     * <p>[詳 細] 時間しきい値警報発生情報を基に警報情報（地気）を設定します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2008/01/11 李 哲換 v3_2-16,35 変更。</p>
     * @param rowSelect       時間しきい値警報発生情報
     * @param rowTimeOutInfo  タイムアウト情報
     * @param conn コネクション
     * @return 警報情報（地気）
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    //private GroundAlarmInfoBO setAlarmInfo(TimeThrhldAlarmSelectBO rowSelect,
    //                                            TimeThrhldAlarmTimerBO rowTimeOutInfo) {
    private GroundAlarmInfoBO setAlarmInfo(TimeThrhldAlarmSelectBO rowSelect,
            TimeThrhldAlarmTimerBO rowTimeOutInfo,
            DBConnection conn
    ) throws BusinessComponentException {
    GroundAlarmInfoBO alarmMsgBO = new GroundAlarmInfoBO();

        alarmMsgBO.setMsgKind(MsgKind.TIME_THRHLD_KIND);
        alarmMsgBO.setHeHuFlg(HeHuFlg.GEN);
        alarmMsgBO.setChikiId(new ChikiId(rowSelect.getChikiId()));
        alarmMsgBO.setKeihouCd(new KeihouCd(rowSelect.getKeihouCd()));
        alarmMsgBO.setKeihouNm(new KeihouNm(rowSelect.getKeihouNm()));
        alarmMsgBO.setKeihodtSbt(KeihodtSbt.CHG);
        alarmMsgBO.setKeihoSibtCd(KeihoSibtCd.TIME_THRHLD);
        alarmMsgBO.setTikitansiSbtCd(TikitansiSbtCd.GENERAL);

        if (rowTimeOutInfo.getSetteisbtCd() == SetteisbtCd.SETUP_VAL_1.getValue()) {
            alarmMsgBO.setKeihouSbtCd(new KeihouSbtCd(rowSelect.getTm1KhsbtCd()));
            alarmMsgBO.setKeihouSbtNm(new KeihouSbtNm(rowSelect.getTm1KeihousbtNm()));
            alarmMsgBO.setKeihoSistCd(KeihoSistCd.TIME_THRHLD_1);
            //v3_2-35 削除開始
            //alarmMsgBO.setTaioubunruiCd(new TaioubunruiCd(rowSelect.getTm1ThbriCd()));
            //alarmMsgBO.setTaioubunruiNm(new TaioubunruiNm(rowSelect.getTm1TaioubunruiNm()));
            //v3_2-35 削除終了
            alarmMsgBO.setTidenMskFlg(new TidenMskFlg(rowSelect.getTm1TmaskFlg()));
            alarmMsgBO.setKeihoMskFlg(new KeihoMskFlg(rowSelect.getTm1MaskFlg()));
            alarmMsgBO.setAutoDevFlg(new AutoDevFlg(rowSelect.getTm1DelivFlg()));
            //v3_2-16 削除行
            //alarmMsgBO.setAutoTaioFlg(new AutoTaioFlg(rowSelect.getTm1TaioFlg()));
            alarmMsgBO.setMacroFlg(new MacroFlg(rowSelect.getTm1MacroFlg()));
        } else {
            alarmMsgBO.setKeihouSbtCd(new KeihouSbtCd(rowSelect.getTm2KhsbtCd()));
            alarmMsgBO.setKeihouSbtNm(new KeihouSbtNm(rowSelect.getTm2KeihousbtNm()));
            alarmMsgBO.setKeihoSistCd(KeihoSistCd.TIME_THRHLD_2);
            //v3_2-35 削除開始
            //alarmMsgBO.setTaioubunruiCd(new TaioubunruiCd(rowSelect.getTm2ThbriCd()));
            //alarmMsgBO.setTaioubunruiNm(new TaioubunruiNm(rowSelect.getTm2TaioubunruiNm()));
            //v3_2-35 削除終了
            alarmMsgBO.setTidenMskFlg(new TidenMskFlg(rowSelect.getTm2TmaskFlg()));
            alarmMsgBO.setKeihoMskFlg(new KeihoMskFlg(rowSelect.getTm2MaskFlg()));
            alarmMsgBO.setAutoDevFlg(new AutoDevFlg(rowSelect.getTm2DelivFlg()));
            //v3_2-16 削除行
            //alarmMsgBO.setAutoTaioFlg(new AutoTaioFlg(rowSelect.getTm2TaioFlg()));
            alarmMsgBO.setMacroFlg(new MacroFlg(rowSelect.getTm2MacroFlg()));
        }

        alarmMsgBO.setMbFlg(MbFlg.MKEI);
        alarmMsgBO.setCenterDivId(new CenterDivId(rowSelect.getCenterDivId()));
        alarmMsgBO.setXferId(new XferId(rowSelect.getXferId()));
        alarmMsgBO.setBillId(new BillId(rowSelect.getBillId()));
        alarmMsgBO.setBillRid(new BillRid(rowSelect.getBillRid()));
        alarmMsgBO.setBlrankCd(new BlrankCd(rowSelect.getBlrankCd()));
        alarmMsgBO.setSisnkaiBkRid(new SisnkaiRid(rowSelect.getSisnkaiBkRid()));
        alarmMsgBO.setSotiId(new SotiId(rowSelect.getSotiId()));
        alarmMsgBO.setKsouchiRid(new KsouchiRid(rowSelect.getKsouchiRid()));
        alarmMsgBO.setSitenCd(new SitenCd(rowSelect.getSitenCd()));
        alarmMsgBO.setSitenRid(new SitenRid(rowSelect.getSitenRid()));
        alarmMsgBO.setEigyoCd(new EigyoCd(rowSelect.getEigyoCd()));
        alarmMsgBO.setEigyoRid(new EigyoRid(rowSelect.getEigyoRid()));
        alarmMsgBO.setScCd(new ScCd(rowSelect.getScCd()));
        alarmMsgBO.setScRid(new ScRid(rowSelect.getScRid()));
        alarmMsgBO.setFloorCd(new FloorCd(rowSelect.getFloorCd()));
        alarmMsgBO.setFloorNm(new FloorNm(rowSelect.getFloorNm()));
        alarmMsgBO.setSisnkaiSoCd(new SisnkaiCd(rowSelect.getSisnkaiCd()));
        alarmMsgBO.setSisnkaiSoRid(new SisnkaiRid(rowSelect.getSisnkaiRid()));
        alarmMsgBO.setSisnjghbCd(new SisnjghbCd(rowSelect.getSisnjghbCd()));
        alarmMsgBO.setSisnjgbuCd(new SisnjgbuCd(rowSelect.getSisnjgbuCd()));
        alarmMsgBO.setSisnjgshCd(new SisnjgshCd(rowSelect.getSisnjgshCd()));
        alarmMsgBO.setSisnjgshRid(new SisnjgshRid(rowSelect.getSisnjgshRid()));
        alarmMsgBO.setSinsetuFlg(new SinsetuFlg(rowSelect.getSinsetuFlg()));
        alarmMsgBO.setUnitSu(new UnitSu(rowSelect.getUnitSu()));
        //故障管理ID:0000313 修正開始
        alarmMsgBO.setTmValue1(new TmValue(rowSelect.getTm1Value()));
        alarmMsgBO.setTmValue2(new TmValue(rowSelect.getTm2Value()));
        //故障管理ID:0000313 修正終了

        // v3_2-16 追加開始
        //自動対応管理フラグを設定する。（v3_2-16）

        if (alarmMsgBO.getHeHuFlg().isRest()) {
            //  自動対応管理フラグ０（自動発行対象外）を設定
            alarmMsgBO.setAutoTaioFlg(AutoTaioFlg.NON_CORRESPOND);
        } else {

            // 対応自動発行条件要否検索のパラメータ用BO
            SupportAutoIssueSelectInputBO supportAutoIssueSelectInputBO = new SupportAutoIssueSelectInputBO();

            //警報種別CD
            supportAutoIssueSelectInputBO.setKeihousbtCdw(alarmMsgBO.getKeihouSbtCd().getValue());
            //警報識別CD
            supportAutoIssueSelectInputBO.setKeihoSibtCdw(KeihoSibtCd.TIME_THRHLD.getValue());
            //警報識別詳細CD
            supportAutoIssueSelectInputBO.setKeihoSistCdw(alarmMsgBO.getKeihoSistCd().getValue());

            // 対応自動発行条件要否検索処理
            SupportAutoIssueSelectDAO supportAutoIssueSelectDAO = new SupportAutoIssueSelectDAO(null);

            List dbSupportAutoIssueSelectList;

            try {
                // 対応自動発行条件要否検索クラスの実行
                dbSupportAutoIssueSelectList = (List)supportAutoIssueSelectDAO
                    .select(conn, supportAutoIssueSelectInputBO);
            } catch (SQLException e) {
                throw new BusinessComponentException(e.getMessage(), e);
            }

            if (((Integer)dbSupportAutoIssueSelectList.get(0)).intValue() > 0) {
                // 自動対応管理フラグ１（自動発行対象）を設定
                alarmMsgBO.setAutoTaioFlg(AutoTaioFlg.AUTO_CORRESPOND);
            } else {
                // 自動対応管理フラグ０（自動発行対象外）を設定
                alarmMsgBO.setAutoTaioFlg(AutoTaioFlg.NON_CORRESPOND);
            }
        }

        // v3_2-16 追加終了

        // v3_2-35 追加開始
        /*
         *対応分類ＣＤ、対応分類名称を取得し、警報電文に設定する。（v3_2-35）
         */
        // 対応分類情報検索のパラメータ用BO
        SupportInfoSelectInputBO supportInfoSelectInputBO = new SupportInfoSelectInputBO();
        //監視装置ID
        supportInfoSelectInputBO.setSotiId(rowSelect.getSotiId());
        //資産管理会社CD(ビル)
        supportInfoSelectInputBO.setSisnkaiBillCd(rowSelect.getSisnkaiBillCd());
        //資産管理会社CD(装置)
        supportInfoSelectInputBO.setSisnkaiSotCdw(rowSelect.getSisnkaiCd());
        //ビルID
        supportInfoSelectInputBO.setBillIdw(rowSelect.getBillId());
        //警報種別CD
        supportInfoSelectInputBO.setKeihousbtCdw(alarmMsgBO.getKeihouSbtCd().getValue());
        //警報内容CD
        supportInfoSelectInputBO.setKeihouCdw(alarmMsgBO.getKeihouCd().getValue());
        //警報識別CD
        supportInfoSelectInputBO.setKeihoSibtCdw(KeihoSibtCd.TIME_THRHLD.getValue());
        //警報識別詳細CD
        supportInfoSelectInputBO.setKeihoSistCdw(alarmMsgBO.getKeihoSistCd().getValue());

        // 対応分類情報検索処理
        SupportInfoMonitorSelectDAO supportInfoMonitorSelectDAO = new SupportInfoMonitorSelectDAO(null);

        List dbSupportInfoMonitorSelectList;

        try {
            // 対応分類情報検索クラスの実行
            dbSupportInfoMonitorSelectList = (List)supportInfoMonitorSelectDAO.select(conn, supportInfoSelectInputBO);
        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }

         SupportInfoSelectResultBO supportInfoSelectResultBO = (SupportInfoSelectResultBO)
              dbSupportInfoMonitorSelectList.get(0);

        //対応分類ＣＤ
         alarmMsgBO.setTaioubunruiCd(new TaioubunruiCd(supportInfoSelectResultBO.getTaioubunruiCd()));
        //対応分類名称
         alarmMsgBO.setTaioubunruiNm(new TaioubunruiNm(supportInfoSelectResultBO.getTaioubunruiNm()));

        // v3_2-35 追加終了

        return alarmMsgBO;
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
 * $Log: TimeThrhldTimeoutBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
