package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.maskmanage.maskmanage;

import java.sql.SQLException;
import java.util.ArrayList;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.EnsikenFlgConstants;
import jp.co.ntt_f.ops.common.constants.HeHuFlgConstants;
import jp.co.ntt_f.ops.common.constants.HoudenFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihoMskcFlgConstants;
import jp.co.ntt_f.ops.common.constants.MessageKindConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.TidenMskcFlgConstants;
import jp.co.ntt_f.ops.common.constants.YokukaiSbtCdConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.message.eis.node.common.AbstractAlarmInfoGroup;
import jp.co.ntt_f.ops.message.eis.node.items.KeihoSibtCd;
import jp.co.ntt_f.ops.message.eis.node.items.KeihouSbtCd;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.common.AbstractMonitorMonitoringBC;
import jp.co.ntt_f.ops.monitoring.common.constants.MonitoringMsgKeyConstants;
import jp.co.ntt_f.ops.monitoring.common.message.EditMsgAlarmInfoBO;
import jp.co.ntt_f.ops.monitoring.common.message.common.AbstractEditAlarmInfoGroup;
import jp.co.ntt_f.ops.monitoring.common.message.group.EditAlarmInfoList;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 遠隔試験マスクを判定するビジネスコンポーネントです。</p>
 * <p>[詳 細] マスク管理機能内において使用します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大羽 秀樹
 */
final class RemoteTestMaskJudgeBC extends AbstractMonitorMonitoringBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RemoteTestMaskJudgeBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "遠隔試験マスク判定処理";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(RemoteTestMaskJudgeBC.class);


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public RemoteTestMaskJudgeBC(BusinessComponentContext context) {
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


        // コンテキストから電文の警報情報リストを取得します。
        EditMsgAlarmInfoBO msg
            = (EditMsgAlarmInfoBO)context.get(MonitoringMsgKeyConstants.EDIT_ALARM_MSG_KEY);
        EditAlarmInfoList alarmInfoList = msg.getEditAlarmInfoList();

        try {

            // 電文中の各警報ごとに、処理していきます。
            for (int i = 0; i < alarmInfoList.size(); i++) {

                AbstractEditAlarmInfoGroup edit = alarmInfoList.get(i);

                // 判定に使用する項目を取り出します。
                int hanteiHeHuFlg = edit.getHanteiHeHuFlg();  // 判定後発生・復旧フラグ
                KeihouSbtCd keihouSbtCd = edit.getAlarmInfoGroup().getKeihouSbtCd();  // 警報種別CD
                KeihoSibtCd keihoSibtCd = edit.getAlarmInfoGroup().getKeihoSibtCd();  // 警報識別CD

                // (1) 遠隔試験対象外
                // 判定後発生・復旧フラグ = 発生または復旧 かつ
                if (hanteiHeHuFlg == HeHuFlgConstants.GENERATING
                        || hanteiHeHuFlg == HeHuFlgConstants.RESTORATION) {
                    if (!keihoSibtCd.isGround()             // 警報識別CD != 地気変化通知 または
                            || keihouSbtCd.isCommTrbl()     // 警報種別CD = 通信異常 または
                            || keihouSbtCd.isDT()) {        // 警報種別CD = DT の場合:

                        // 遠隔試験中フラグ = 未試験(通常) とする
                        edit.setEnSikenFlg(EnsikenFlgConstants.FLG_NON_TEST);
                        MHH.debug("遠隔試験対象外: 遠隔試験中フラグ = 未試験");
                    }
                }

                // (2) 地気発生
                // 判定後発生・復旧フラグ = 発生 かつ
                if (hanteiHeHuFlg == HeHuFlgConstants.GENERATING
                        && (keihoSibtCd.isGround()             // 警報識別CD = 地気変化通知 かつ
                                && !keihouSbtCd.isCommTrbl()   // 警報種別CD != 通信異常 かつ
                                && !keihouSbtCd.isDT())) {     // 警報種別CD != DT の場合:

                    MHH.debug("遠隔試験マスク判定 - 地気発生処理");
                    groundGen(edit, context);

                // (3) 地気復旧
                // 判定後発生・復旧フラグ = 復旧 かつ
                } else if (hanteiHeHuFlg == HeHuFlgConstants.RESTORATION
                        && (keihoSibtCd.isGround()             // 警報識別CD = 地気変化通知 かつ
                                && !keihouSbtCd.isCommTrbl()   // 警報種別CD != 通信異常 かつ
                                && !keihouSbtCd.isDT())) {     // 警報種別CD != DT の場合:

                    MHH.debug("遠隔試験マスク判定 - 地気復旧処理");
                    groundRest(edit, context);

                // (4) DT復旧
                // 判定後発生・復旧フラグ = 復旧 かつ 警報種別CD = DT の場合
                } else if (hanteiHeHuFlg == HeHuFlgConstants.RESTORATION
                        && keihouSbtCd.isDT()) {

                    MHH.debug("遠隔試験マスク判定 - DT復旧処理");
                    dtRest(edit, context);
                }


                if (MHH.isDebug()) {
                    if (edit.getEnSikenFlg() != NullValueConstants.INT_NULL) {
                        MHH.debug("遠隔試験中フラグ：" + edit.getEnSikenFlg());
                    }
                }

            } // 警報ループおわり

        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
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
     * <p>[概 要] 地気発生の処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param edit 処理対象の警報情報
     * @param context 共有オブジェクト格納オブジェクト
     * @throws SQLException DBエラーが発生した場合
     */
    private void groundGen(
            AbstractEditAlarmInfoGroup edit,
            BusinessComponentContext context
    ) throws SQLException {

        // 処理対象の監視装置IDを取り出します。
        String alarmSotiId = edit.getAlarmInfoGroup().getSotiId().getValue();

        // 検索結果を格納します。
        ArrayList ret;
        // 件数取得用DAOです。
        AbstractSelectDAO numGetDAO;
        // DB接続を取り出します。
        DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);


        // 電文中の、同一監視装置のDT*発生*警報の件数を数えます。
        int dtGenCnt
            = countDTTestAlarm(alarmSotiId,
                    HeHuFlgConstants.GENERATING,   // "発生"
                    context);

        // 1) 電文中に同一監視装置のDT発生がある場合
        if (dtGenCnt > 0) {

            MHH.debug("同一監視装置のDT発生あり: " + alarmSotiId);

            // 同一監視装置の遠隔試験要求の有無(件数)を確認します。
            numGetDAO = new RemoteTestReqGetDAO();
            ret = (ArrayList)numGetDAO.select(conn, edit);

            if (((Integer)ret.get(0)).intValue() > 0) {
                // 遠隔試験情報が存在する場合: 遠隔中試験フラグ = "試験中"
                edit.setEnSikenFlg(EnsikenFlgConstants.FLG_TEST);

            } else {
                // 存在しない場合: 遠隔中試験フラグ = "未試験(通常)"
                edit.setEnSikenFlg(EnsikenFlgConstants.FLG_NON_TEST);
            }

            // 同一監視装置で復旧警報が混在する場合でも、発生の処理しかしません。
            return;
        }


        // 電文中の、同一監視装置のDT*復旧*警報の件数を数えます。
        int dtRestCnt
            = countDTTestAlarm(alarmSotiId,
                    HeHuFlgConstants.RESTORATION,   // "復旧"
                    context);

        // 同一監視装置の、要求管理中の発生中DT警報の件数を取得します。
        numGetDAO = new UdgenRemoteTestAlarmGetDAO();
        ret = (ArrayList)numGetDAO.select(conn, edit);
        int udgenDtCnt = ((Integer)ret.get(0)).intValue();


        // 2) 電文中に同一監視装置のDT復旧だけがある場合
        if (dtRestCnt > 0) {

            MHH.debug("同一監視装置のDT復旧あり: " + alarmSotiId);

            if (dtRestCnt == udgenDtCnt
                    || udgenDtCnt == 0) {
                // 電文中の復旧件数と発生中件数が同じ: この電文ですべて復旧となります。
                // もしくは要求管理にないDTの復旧だった場合:
                edit.setEnSikenFlg(EnsikenFlgConstants.FLG_NON_TEST);   // "未試験(通常)"
            } else {
                // そうでない(= 発生中のほうが多い): まだ試験中になります。
                edit.setEnSikenFlg(EnsikenFlgConstants.FLG_TEST);    // "試験中"
            }

            return;
        }


        // 3) 電文中に同一監視装置のDT警報がない場合
        //      もしくはDT警報が発生でも復旧でもない場合
        MHH.debug("同一監視装置のDT警報なし: " + alarmSotiId);

        if (udgenDtCnt > 0) {
            // 要求管理中DT警報が発生中の場合: 遠隔中試験フラグ = "試験中"
            edit.setEnSikenFlg(EnsikenFlgConstants.FLG_TEST);

        } else {
            // 発生していない場合: 遠隔中試験フラグ = "未試験(通常)"
            edit.setEnSikenFlg(EnsikenFlgConstants.FLG_NON_TEST);
        }
    }

    /**
     * <p>[概 要] 電文中の、同一監視装置のDT警報の件数を数えます。</p>
     * <p>[詳 細] 発生警報・もしくは復旧警報を引数で指定します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param alarmSotiId 処理対象警報の監視装置ID
     * @param hehu 発生・復旧フラグ
     * @param context 共有オブジェクト格納オブジェクト
     * @return DT警報の件数
     */
    private int countDTTestAlarm(
            String alarmSotiId,
            int hehu,
            BusinessComponentContext context) {

        // DT警報の件数です。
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
                // 警報種別CD = "DT"の警報を数えます。
                if (edit.getHanteiHeHuFlg() == hehu
                        && edit.getAlarmInfoGroup().getKeihouSbtCd().isDT()) {
                    cnt++;
                }
            }
        }

        return cnt;
    }

    /**
     * <p>[概 要] 地気復旧の処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param edit 処理対象の警報情報
     * @param context 共有オブジェクト格納オブジェクト
     * @throws SQLException DBエラーが発生した場合
     */
    private void groundRest(
            AbstractEditAlarmInfoGroup edit,
            BusinessComponentContext context
    ) throws SQLException {

        DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

        // 発生中警報の遠隔試験中フラグを取得します。
        AbstractSelectDAO flgGetDAO = new EnsikenFlgGetDAO();
        ArrayList ret = (ArrayList)flgGetDAO.select(conn, edit);

        // 発生中警報Eに該当レコードが存在しないということはないという前提です。
        int ensikenFlg = ((Integer)ret.get(0)).intValue();

        // 取得した遠隔試験中フラグをそのまま電文項目にセットします。
        edit.setEnSikenFlg(ensikenFlg);
    }

    /**
     * <p>[概 要] DT復旧の処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param edit 処理対象の警報情報
     * @param context 共有オブジェクト格納オブジェクト
     * @throws SQLException DBエラーが発生した場合
     */
    private void dtRest(
            AbstractEditAlarmInfoGroup edit,
            BusinessComponentContext context
    ) throws SQLException {

        // 検索用DAOです。
        AbstractSelectDAO getDAO;
        // 検索結果を格納します。
        ArrayList ret;


        // 処理対象の監視装置IDを取り出します。
        String alarmSotiId = edit.getAlarmInfoGroup().getSotiId().getValue();

        // 電文中の、同一監視装置のDT*発生*警報の件数を数えます。
        int dtGenCnt
            = countDTTestAlarm(alarmSotiId,
                    HeHuFlgConstants.GENERATING,        // "発生"
                    context);

        // 同一監視装置のDT発生警報が存在する場合:
        if (dtGenCnt > 0) {
            // 処理なし
            MHH.debug("電文中に同一監視装置のDT発生警報あり: マスク解除しません。");
            return;
        }


        // DB接続を取り出します。
        DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

        // 電文中の、同一監視装置のDT*復旧*警報の件数を数えます。
        int dtRestCnt
            = countDTTestAlarm(alarmSotiId,
                    HeHuFlgConstants.RESTORATION,       // "復旧"
                    context);

        // 同一監視装置の、発生中DT警報の件数を取得します。
        getDAO = new UdgenDTAlarmGetDAO();
        ret = (ArrayList)getDAO.select(conn, edit);
        int udgenDtCnt = ((Integer)ret.get(0)).intValue();


        // 電文中の復旧件数と発生中件数が一致しない:
        if (dtRestCnt != udgenDtCnt) {
            // 同一監視装置で発生中のDT警報がまだあるとみなし、処理しません。
            MHH.debug("電文中の復旧件数が不足: マスク解除しません。");
            return;
        }


        // 電文中の、同一監視装置の地気復旧警報を取得しておきます。
        ArrayList groundRestList = getGroundRestAlarm(alarmSotiId, context);

        // 発生中警報Eから、復旧対象遠隔試験中の発生中地気警報の情報を取得します。
        getDAO = new RemoteTestMaskAlarmGetDAO();
        ret = (ArrayList)getDAO.select(conn, edit);

        // 取得された場合:
        for (int udgenIndex = 0; udgenIndex < ret.size(); udgenIndex++) {

            UdgenAlarmInfoBO udgen = (UdgenAlarmInfoBO)ret.get(udgenIndex);

            // 電文中に同一監視装置の地気復旧警報が存在する場合:
            if (!groundRestList.isEmpty()) {

                int skipFlg = 0;

                for (int groundRestIdx = 0; groundRestIdx < groundRestList.size(); groundRestIdx++) {
                    AbstractAlarmInfoGroup groundRest
                        = (AbstractAlarmInfoGroup)groundRestList.get(groundRestIdx);

                    int keihouSbtCd = groundRest.getKeihouSbtCd().getValue();  // 警報種別CD
                    int keihouCd = groundRest.getKeihouCd().getValue();        // 警報内容CD
                    int keihoSibtCd = groundRest.getKeihoSibtCd().getValue();  // 警報識別CD
                    int keihoSistCd = groundRest.getKeihoSistCd().getValue();  // 警報識別詳細CD

                    // これらの値がすべて一致する = DT復旧と同時に復旧する地気警報が
                    //                          電文中に存在する
                    if (udgen.getKeihouSbtCd() == keihouSbtCd
                            && udgen.getKeihouCd() == keihouCd
                            && udgen.getKeihoSibtCd() == keihoSibtCd
                            && udgen.getKeihoSistCd() == keihoSistCd) {
                        // この地気復旧警報はマスク中のままになります = フラグ状態変更処理はしません。
                        if (MHH.isDebug()) {
                            MHH.debug("DT復旧と同時に復旧する地気: マスク解除しません。"
                                    + groundRest.toString());
                        }
                        skipFlg++;
                    }
                }
                if (skipFlg > 0) {
                    continue;
                }
            }

            // フラグ状態変更通知情報ワークを編集します。
            editFlagChgWork(udgen, context);
            // 複合フラグ判定情報ワークを編集します。
            editMultiFlagWork(udgen, context);
        }
    }

    /**
     * <p>[概 要] 電文中の、同一監視装置の地気復旧警報を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param alarmSotiId 処理対象の監視装置ID
     * @param context 共有オブジェクト格納オブジェクト
     * @return 地気復旧警報(AbstractAlarmInfoGroup)のリスト
     */
    private ArrayList getGroundRestAlarm(
            String alarmSotiId,
            BusinessComponentContext context) {

        // 返値を格納します。
        ArrayList groundRest = new ArrayList();


        // コンテキストから警報情報電文を取り出します。
        EditMsgAlarmInfoBO msg
            = (EditMsgAlarmInfoBO)context.get(MonitoringMsgKeyConstants.EDIT_ALARM_MSG_KEY);
        EditAlarmInfoList alarmList = msg.getEditAlarmInfoList();

        for (int i = 0; i < alarmList.size(); i++) {
            AbstractEditAlarmInfoGroup edit = alarmList.get(i);
            String sotiId = edit.getAlarmInfoGroup().getSotiId().getValue();

            // 同一監視装置で、
            if (alarmSotiId.equals(sotiId)) {
                // 以下の条件を満たす警報:
                if (edit.getAlarmInfoGroup().getKeihoSibtCd().isGround()             // 地気変化通知
                        || edit.getAlarmInfoGroup().getKeihoSibtCd().isMeasThrhld()  // or 計測しきい値
                        || edit.getAlarmInfoGroup().getKeihoSibtCd().isTimeThrhld()  // or 時間しきい値
                        || edit.getAlarmInfoGroup().getKeihoSibtCd().isMacro()) {    // or マクロ警報
                    if (!edit.getAlarmInfoGroup().getKeihouSbtCd().isDT()                 // かつDTでない
                            && edit.getHanteiHeHuFlg() == HeHuFlgConstants.RESTORATION) { // かつ復旧

                        // リストに追加します。
                        groundRest.add(edit.getAlarmInfoGroup());
                    }
                }
            }
        }

        return groundRest;
    }

    /**
     * <p>[概 要] フラグ状態変更通知情報編集処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param udgen 発生中警報E検索結果(1レコード)
     * @param context 共有オブジェクト格納オブジェクト
     */
    private void editFlagChgWork(
            UdgenAlarmInfoBO udgen,
            BusinessComponentContext context) {

        // ワークエリアからフラグ状態変更通知情報のリストを取り出します。
        MaskManageWorkAreaBO workArea
            = (MaskManageWorkAreaBO)context.get(MaskManageWorkAreaBO.MESSAGE_KEY);
        ArrayList flgChgList
            = workArea.getFlgPosChgNoticeInfo().getFlgPosChgNoticeInfoList();

        // 検索結果からキーとする値を取り出します。
        long genId = udgen.getGenId();               // 発生警報ID
        long recvId = NullValueConstants.LONG_NULL;  // 復旧警報ID = NULL
        int hehuFlg = HeHuFlgConstants.GENERATING;   // 発生・復旧フラグ = "発生"

        // これらがフラグ状態変更通知情報に存在するかをチェックします。
        int existCnt = 0;    // 存在件数確認用
        for (int workIndex = 0; workIndex < flgChgList.size(); workIndex++) {

            FlagStatChgInfoGroupBO flgChg
                = (FlagStatChgInfoGroupBO)flgChgList.get(workIndex);
            if (genId == flgChg.getGenId()
                    && recvId == flgChg.getRecvId()
                    && hehuFlg == flgChg.getHehuFlg()) {
                // 存在する場合：遠隔試験中フラグを"未試験(通常)"に更新します。
                flgChg.setEnsikenFlg(EnsikenFlgConstants.FLG_NON_TEST);
                existCnt++;
            }
        }
        // 存在しない場合: 取得値をもとに新しく作成します。
        if (existCnt == 0) {
            FlagStatChgInfoGroupBO newFlgChg = new FlagStatChgInfoGroupBO();
            newFlgChg.setGenId(genId);                               // 発生警報ID
            newFlgChg.setHehuFlg(HeHuFlgConstants.GENERATING);       // 発生・復旧フラグ
            newFlgChg.setSotiId(udgen.getSotiId());                  // 監視装置ID
            newFlgChg.setSisnkaiCd(udgen.getSisnkaiCd());            // 設備資産管理会社CD
            newFlgChg.setKeihouCd(udgen.getKeihouCd());              // 警報内容CD
            newFlgChg.setKeihouSbtCd(udgen.getKeihouSbtCd());        // 警報種別CD
            newFlgChg.setKeihoSibtCd(udgen.getKeihoSibtCd());        // 警報識別CD
            newFlgChg.setKeihoSistCd(udgen.getKeihoSistCd());        // 警報識別詳細CD
            newFlgChg.setTikitansiSbtCd(udgen.getTikitansiSbtCd());  // 地気端子種別CD
            newFlgChg.setEnsikenFlg(EnsikenFlgConstants.FLG_NON_TEST);  // 遠隔試験中フラグ = "未試験(通常)"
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
     * @param udgen 発生中警報E検索結果(1レコード)
     * @param context 共有オブジェクト格納オブジェクト
     */
    private void editMultiFlagWork(
            UdgenAlarmInfoBO udgen,
            BusinessComponentContext context) {

        // ワークエリアから複合フラグ判定情報のリストを取り出します。
        MaskManageWorkAreaBO workArea
            = (MaskManageWorkAreaBO)context.get(MaskManageWorkAreaBO.MESSAGE_KEY);
        ArrayList multiFlgList
            = workArea.getMultiFlgJudgeInfo().getMultiFlgJudgeInfoList();

        // 検索結果からキーとする値を取り出します。
        long genId = udgen.getGenId();     // 発生警報ID

        // この発生警報IDが複合フラグ判定情報に存在するかをチェックします。
        int existCnt = 0;    // 存在件数確認用

        for (int i = 0; i < multiFlgList.size(); i++) {
            MultiFlagJudgeInfoGroupBO multiFlg
                = (MultiFlagJudgeInfoGroupBO)multiFlgList.get(i);
            // 存在する場合：遠隔試験中フラグを"未試験(通常)"に更新します。
            if (genId == multiFlg.getKeihoId()) {
                multiFlg.setEnsikenFlg(EnsikenFlgConstants.FLG_NON_TEST);
                // このとき、ワーク中のすべてのマスク中フラグが"通常"であれば(遠隔試験中は省略)
                if (multiFlg.getHoudenFlg() == HoudenFlgConstants.GENERAL
                        && multiFlg.getTidenMskcFlg() == TidenMskcFlgConstants.FLG_GENERAL
                        && multiFlg.getKeihoMskcFlg() == KeihoMskcFlgConstants.NOMAL) {
                    // 抑止解除種別CDを"遠隔試験"とします。
                    multiFlg.setYokukaiSbtCd(YokukaiSbtCdConstants.REMOTE_TEST);
                }
                existCnt++;
            }
        }
        // 存在しない場合：検索結果をもとに新しく作成します。
        if (existCnt == 0) {
            // 検索結果を格納しておきます。
            int houdenFlg = udgen.getHoudenFlg();          // 放電マスク中フラグ
            int tidenMskcFlg = udgen.getTidenMskcFlg();    // 停電マスク中フラグ
            int keihoMskcFlg = udgen.getKeihoMskcFlg();    // 警報マスク中フラグ

            MultiFlagJudgeInfoGroupBO newMultiFlg = new MultiFlagJudgeInfoGroupBO();
            newMultiFlg.setKeihoId(genId);                                   // (発生)警報ID
            newMultiFlg.setEnsikenFlg(EnsikenFlgConstants.FLG_NON_TEST);     // 遠隔試験中フラグ = "未試験(通常)"
            newMultiFlg.setHoudenFlg(houdenFlg);                             // 放電マスク中フラグ
            newMultiFlg.setTidenMskcFlg(tidenMskcFlg);                       // 停電マスク中フラグ
            newMultiFlg.setKeihoMskcFlg(keihoMskcFlg);                       // 警報マスク中フラグ
            newMultiFlg.setYokukaiSbtCd(YokukaiSbtCdConstants.NON_SETUP);    // 抑止解除種別CD = "未設定"
            // これらすべてのマスク中フラグが"通常"であれば(遠隔試験中は省略)
            if (houdenFlg == HoudenFlgConstants.GENERAL
                    && tidenMskcFlg == TidenMskcFlgConstants.FLG_GENERAL
                    && keihoMskcFlg == KeihoMskcFlgConstants.NOMAL) {
                // 抑止解除種別CDを"遠隔試験"とします。
                newMultiFlg.setYokukaiSbtCd(YokukaiSbtCdConstants.REMOTE_TEST);
            }
            // ワークエリアのリストに追加します。
            multiFlgList.add(newMultiFlg);
        }
    }

}

/*
 * $Log: RemoteTestMaskJudgeBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
