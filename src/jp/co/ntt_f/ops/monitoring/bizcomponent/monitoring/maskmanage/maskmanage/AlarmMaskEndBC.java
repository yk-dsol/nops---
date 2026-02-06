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
import jp.co.ntt_f.ops.common.constants.KeihoMskSetupFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihoMskcFlgConstants;
import jp.co.ntt_f.ops.common.constants.MessageKindConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.TidenMskcFlgConstants;
import jp.co.ntt_f.ops.common.constants.YokukaiSbtCdConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractDeleteDAO;
import jp.co.ntt_f.ops.common.util.db.AbstractInsertDAO;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.AbstractUpdateDAO;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.common.AbstractMonitorMonitoringBC;
import jp.co.ntt_f.ops.monitoring.common.constants.MaskManageMsgKeyConstants;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 警報マスク終了時の処理を行うビジネスコンポーネントです。</p>
 * <p>[詳 細] マスク管理機能内において使用します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2006/02/07 CWK2-0037 SI3 対応。</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 島田 文男
 */
final class AlarmMaskEndBC extends AbstractMonitorMonitoringBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AlarmMaskEndBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "警報マスク終了処理";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(AlarmMaskEndBC.class);


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public AlarmMaskEndBC(BusinessComponentContext context) {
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

        // コンテキストからタイムアウト判定情報を取り出します。
        TimeoutJudgeInfoBO judgeInfo
            = (TimeoutJudgeInfoBO)context.get(MaskManageMsgKeyConstants.TIMEOUT_KEY);
        // コンテキストからDB接続を取り出します。
        DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

        // DB検索結果を格納します。
        ArrayList ret = null;

        try {
            // 警報マスク終了となる監視装置の情報を取得します。
            AbstractSelectDAO chgGetDAO = new AlarmMaskEndChgInfoGetDAO();
            ret = (ArrayList)chgGetDAO.select(conn, judgeInfo);

            // 対象の監視装置が存在する場合:
            if (ret.size() > 0) {

                // 警報マスクの終了を警報マスク履歴Eに登録します。
                AbstractInsertDAO entryDAO = new AlarmMaskEndEntryDAO();
                int insCnt = entryDAO.insert(conn, judgeInfo);
                MHH.debug("警報マスク履歴E: " + insCnt + "件登録しました。");

                // ワークエリアからフラグ状態変更通知情報のリストを取り出します。
                MaskManageWorkAreaBO workArea
                    = (MaskManageWorkAreaBO)context.get(MaskManageWorkAreaBO.MESSAGE_KEY);

                // 対象監視装置について、フラグ状態変更通知情報編集(警報マスク設定)処理を実行します。
                for (int i = 0; i < ret.size(); i++) {
                    FlagStatChgEquipInfoBO row = (FlagStatChgEquipInfoBO)ret.get(i);
                    editAlarmMaskFlagChgWork(row, workArea);
                }

                // この監視装置の、警報マスク中の発生中警報を取得します。
                AbstractSelectDAO alarmGetDAO = new AlarmMaskUdgenAlarmGetDAO();
                ret = (ArrayList)alarmGetDAO.select(conn, judgeInfo);

                // データが存在する場合:
                for (int i = 0; i < ret.size(); i++) {

                    UdgenAlarmInfoBO row = (UdgenAlarmInfoBO)ret.get(i);
                    // フラグ状態変更通知情報編集処理(状態変化)を実行します。
                    editFlagChgWork(row, workArea);
                    // 複合フラグ判定情報編集処理を実行します。
                    editMultiFlagWork(row, workArea);
                }

            } else {
                MHH.debug("警報マスク終了対象のマスク中監視装置はありません。");
            }


            // 監視装置状態管理Eの警報マスク中フラグが"中断"もしくは"マスク中"の
            // レコードを、"マスクなし"に更新します。
            AbstractUpdateDAO reflectDAO = new AlarmMaskEndReflectDAO();
            int updCnt = reflectDAO.update(conn, judgeInfo);
            MHH.debug("監視装置状態管理E(マスク中・中断): " + updCnt + "件更新しました。");

            // 警報マスク管理Eから、処理対象となっていたレコードを削除します。
            //  * 実際に終了処理をされてなくても *
            AbstractDeleteDAO deleteDAO = new AlarmMaskEndDeleteDAO();
            int delCnt = deleteDAO.delete(conn, judgeInfo);
            MHH.debug("警報マスク管理E: " + delCnt + "件削除しました。");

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
     * <p>[概 要] "警報マスク設定"時のフラグ状態変更通知情報編集処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param equip 監視装置情報(1レコード)
     * @param workArea マスク管理機能ワークエリア
     */
    private void editAlarmMaskFlagChgWork(
            FlagStatChgEquipInfoBO equip,
            MaskManageWorkAreaBO workArea) {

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
                // 存在する場合: 警報マスク設定フラグを"解除"に更新します。
                flgChg.setKeihoMskSetupFlg(KeihoMskSetupFlgConstants.CANCEL);
                existCnt++;
            }
        }
        // 存在しない場合: 取得値をもとに新しく作成します。
        if (existCnt == 0) {
            FlagStatChgInfoGroupBO newFlgChg = new FlagStatChgInfoGroupBO();
            newFlgChg.setSotiId(sotiId);                      // 監視装置ID
            newFlgChg.setSisnkaiCd(equip.getSisnkaiCd());     // 設備資産管理会社CD
            newFlgChg.setKeihoMskSetupFlg(KeihoMskSetupFlgConstants.CANCEL);  // 警報マスク設定フラグ = "解除"
            newFlgChg.setMsgKind(MessageKindConstants.ALARM_MASK);            // 電文種別 = "警報マスク設定"
            newFlgChg.setSinsetuFlg(equip.getSinsetuFlg());   // 新設中試験モードフラグ
            newFlgChg.setSitenCd(equip.getSitenCd());         // ブロック支店CD
            newFlgChg.setEigyoCd(equip.getEigyoCd());         // 県域支店CD
            newFlgChg.setScCd(equip.getScCd());               // サービスセンタCD
            newFlgChg.setBilId(equip.getBillId());            // ビルID
            // ワークエリアのリストに追加します。
            flgChgList.add(newFlgChg);
        }
    }

    /**
     * <p>[概 要] "状態変化"時のフラグ状態変更通知情報編集処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param udgen 発生中警報E検索結果(1レコード)
     * @param workArea マスク管理機能ワークエリア
     */
    private void editFlagChgWork(
            UdgenAlarmInfoBO udgen,
            MaskManageWorkAreaBO workArea) {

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
                // 存在する場合: 警報マスク中フラグを"通常"に更新します。
                flgChg.setKeihoMskcFlg(KeihoMskcFlgConstants.NOMAL);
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
            newFlgChg.setKeihoMskcFlg(KeihoMskcFlgConstants.NOMAL);  // 警報マスク中フラグ = "通常"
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
     * @param workArea マスク管理機能ワークエリア
     */
    private void editMultiFlagWork(
            UdgenAlarmInfoBO udgen,
            MaskManageWorkAreaBO workArea) {

        ArrayList multiFlgList
            = workArea.getMultiFlgJudgeInfo().getMultiFlgJudgeInfoList();

        // 検索結果からキーとする値を取り出します。
        long genId = udgen.getGenId();     // 発生警報ID

        // この発生警報IDが複合フラグ判定情報に存在するかをチェックします。
        int existCnt = 0;    // 存在件数確認用

        for (int i = 0; i < multiFlgList.size(); i++) {
            MultiFlagJudgeInfoGroupBO multiFlg
                = (MultiFlagJudgeInfoGroupBO)multiFlgList.get(i);
            // 存在する場合：警報マスク中フラグを"通常"に更新します。
            if (genId == multiFlg.getKeihoId()) {
                multiFlg.setKeihoMskcFlg(KeihoMskcFlgConstants.NOMAL);
                // このとき、ワーク中のすべてのマスク中フラグが"通常"であれば(警報マスク中は省略)
                if (multiFlg.getEnsikenFlg() == EnsikenFlgConstants.FLG_NON_TEST
                        && multiFlg.getHoudenFlg() == HoudenFlgConstants.GENERAL
                        && multiFlg.getTidenMskcFlg() == TidenMskcFlgConstants.FLG_GENERAL) {
                    // 抑止解除種別CDを"警報抑止"とします。
                    multiFlg.setYokukaiSbtCd(YokukaiSbtCdConstants.ALARM_DETER);
                }
                existCnt++;
            }
        }
        // 存在しない場合：検索結果をもとに新しく作成します。
        if (existCnt == 0) {
            // 検索結果を格納しておきます。
            int ensikenFlg = udgen.getEnsikenFlg();        // 遠隔試験中フラグ
            int houdenFlg = udgen.getHoudenFlg();          // 放電マスク中フラグ
            int tidenMskcFlg = udgen.getTidenMskcFlg();    // 停電マスク中フラグ

            MultiFlagJudgeInfoGroupBO newMultiFlgJudge = new MultiFlagJudgeInfoGroupBO();
            newMultiFlgJudge.setKeihoId(genId);                                 // (発生)警報ID
            newMultiFlgJudge.setEnsikenFlg(ensikenFlg);                         // 遠隔試験中フラグ
            newMultiFlgJudge.setHoudenFlg(houdenFlg);                           // 放電マスク中フラグ
            newMultiFlgJudge.setTidenMskcFlg(tidenMskcFlg);                     // 停電マスク中フラグ
            newMultiFlgJudge.setKeihoMskcFlg(KeihoMskcFlgConstants.NOMAL);      // 警報マスク中フラグ("通常")
            newMultiFlgJudge.setYokukaiSbtCd(YokukaiSbtCdConstants.NON_SETUP);  // 抑止解除種別CD("未設定")
            // これらすべてのマスク中フラグが"通常"であれば(警報マスク中は省略)
            if (ensikenFlg == EnsikenFlgConstants.FLG_NON_TEST
                    && houdenFlg == HoudenFlgConstants.GENERAL
                    && tidenMskcFlg == TidenMskcFlgConstants.FLG_GENERAL) {
                // 抑止解除種別CDを"警報抑止"とします。
                newMultiFlgJudge.setYokukaiSbtCd(YokukaiSbtCdConstants.ALARM_DETER);
            }
            // ワークエリアのリストに追加します。
            multiFlgList.add(newMultiFlgJudge);
        }
    }

}

/*
 * $Log: AlarmMaskEndBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
