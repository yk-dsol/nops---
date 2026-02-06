package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.maskmanage.maskmanage;

import java.sql.SQLException;
import java.sql.Timestamp;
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
import jp.co.ntt_f.ops.common.constants.YokusiSbtCdConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractDeleteDAO;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.common.AbstractMonitorMonitoringBC;
import jp.co.ntt_f.ops.monitoring.common.constants.MaskManageMsgKeyConstants;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 待ちタイムアウト処理(放電待ち・停電待ち)のビジネスコンポーネントです。</p>
 * <p>[詳 細] マスク管理機能内にて使用します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2010/09/21 故障管理ID:0001112 対応。</p>         
 * <p>Copyright(c) 2005,2010 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 島田 文男
 * @author 2010/09/21 方 頴慧 故障管理ID:0001112 対応
 */
final class WaitingTimeoutBC extends AbstractMonitorMonitoringBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: WaitingTimeoutBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "放電・停電待ちタイムアウト処理";

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(WaitingTimeoutBC.class);

    // 故障管理ID:0001112 追加開始
    /**
     * 待ち中警報解除コンテキスト格納用定義です。
     */
    private static final String WAITING_CANCEL = "WAITING_CANCEL";
    // 故障管理ID:0001112 追加終了

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] コンテキストを指定してインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    public WaitingTimeoutBC(BusinessComponentContext context) {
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


        // 放電・停電待ちタイムアウトの対象警報を取得します。
        AbstractSelectDAO alarmGetDAO = new WaitingTimeoutAlarmGetDAO();
        ArrayList ret = null;
        try {
            ret = (ArrayList)alarmGetDAO.select(conn, judgeInfo);

        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        }

        if (ret.isEmpty()) {
            MHH.debug(FUNCTION_NAME + " 終了: 処理対象警報なし");
            return;
        }


        // 取得された警報情報ごとに、処理をしていきます。
        for (int i = 0; i < ret.size(); i++) {

            WaitingTimeoutAlarmInfoBO row = (WaitingTimeoutAlarmInfoBO)ret.get(i);

            // フラグ状態変更通知情報編集処理を実行します。
            editFlagChgWork(row, context);
            // 複合フラグ判定情報編集処理を実行します。
            editMultiFlagWork(row, context);
        }

        // 待ちタイマ中警報管理Eから処理済み警報を削除します。
        AbstractDeleteDAO deleteDAO = new WaitingTimerDeleteDAO();
        try {
            int delCnt = deleteDAO.delete(conn, judgeInfo);
            MHH.debug("待ちタイマ中警報管理E: " + delCnt + "件削除しました。");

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
     * <p>[概 要] フラグ状態変更通知情報編集処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param waitingAlarm 処理対象警報情報
     * @param context 共有オブジェクト格納オブジェクト
     */
    private void editFlagChgWork(
            WaitingTimeoutAlarmInfoBO waitingAlarm,
            BusinessComponentContext context) {

        // ワークエリアからフラグ状態変更通知情報のリストを取り出します。
        MaskManageWorkAreaBO workArea
            = (MaskManageWorkAreaBO)context.get(MaskManageWorkAreaBO.MESSAGE_KEY);
        ArrayList flgChgList
            = workArea.getFlgPosChgNoticeInfo().getFlgPosChgNoticeInfoList();


        int yokusiSbtCd = waitingAlarm.getYokusiSbtCd();         // 待ち種別CD
        UdgenAlarmInfoBO udgen = waitingAlarm.getUdgenAlarm();   // 発生中警報検索情報

        // 更新するマスク中フラグを判定します。
        int houdenFlg = NullValueConstants.INT_NULL;     // 放電マスク中フラグ
        int tidenMskcFlg = NullValueConstants.INT_NULL;  // 停電マスク中フラグ

        if (yokusiSbtCd == YokusiSbtCdConstants.HOUDEN_MATI) {
            // 放電待ちの場合:
            houdenFlg = HoudenFlgConstants.GENERAL;   // "マスクなし"
        } else if (yokusiSbtCd == YokusiSbtCdConstants.TIDEN_MATI) {
            // 停電待ちの場合:
            tidenMskcFlg = TidenMskcFlgConstants.FLG_GENERAL;  // "マスクなし"
        }
        // 上記のどちらかしかありえません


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
                // 存在する場合: マスク中フラグを更新します。
                if (yokusiSbtCd == YokusiSbtCdConstants.HOUDEN_MATI) {
                    // 放電待ちの場合: 放電マスク中フラグだけ
                    flgChg.setHoudenFlg(houdenFlg);
                } else if (yokusiSbtCd == YokusiSbtCdConstants.TIDEN_MATI) {
                    // 停電待ちの場合: 停電マスク中フラグだけ
                    flgChg.setTidenMskcFlg(tidenMskcFlg);
                }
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
            newFlgChg.setTidenMskcFlg(tidenMskcFlg);                 // 停電マスク中フラグ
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
     * @param waitingAlarm 処理対象警報情報
     * @param context 共有オブジェクト格納オブジェクト
     */
    private void editMultiFlagWork(
            WaitingTimeoutAlarmInfoBO waitingAlarm,
            BusinessComponentContext context) {

        // ワークエリアから複合フラグ判定情報のリストを取り出します。
        MaskManageWorkAreaBO workArea
            = (MaskManageWorkAreaBO)context.get(MaskManageWorkAreaBO.MESSAGE_KEY);
        ArrayList multiFlgList
            = workArea.getMultiFlgJudgeInfo().getMultiFlgJudgeInfoList();


        int yokusiSbtCd = waitingAlarm.getYokusiSbtCd();         // 待ち種別CD
        Timestamp matiDt = waitingAlarm.getMatiTimeoutDt();      // 待ちタイムアウト日時
        UdgenAlarmInfoBO udgen = waitingAlarm.getUdgenAlarm();   // 発生中警報検索情報

        // 更新するマスク中フラグを判定します。
        int houdenFlg = NullValueConstants.INT_NULL;           // 放電マスク中フラグ
        int tidenMskcFlg = NullValueConstants.INT_NULL;        // 停電マスク中フラグ
        int beforeHoudenFlg = NullValueConstants.INT_NULL;     // 判定前放電マスク中フラグ
        int beforeTidenMskcFlg = NullValueConstants.INT_NULL;  // 判定前停電マスク中フラグ
        // 故障管理ID:0001112 追加開始
        int yokukaiSbtCd = NullValueConstants.INT_NULL;        // 抑止解除種別ＣＤ
        // 故障管理ID:0001112 追加終了
        if (yokusiSbtCd == YokusiSbtCdConstants.HOUDEN_MATI) {
            // 放電待ちの場合:
            houdenFlg = HoudenFlgConstants.GENERAL;   // 放電マスク中フラグ = "マスクなし"
            tidenMskcFlg = udgen.getTidenMskcFlg();   // 停電マスク中フラグ = 取得値
            beforeHoudenFlg = udgen.getHoudenFlg();   // 判定前放電マスク中フラグ = 取得値
            // 判定前停電マスク中フラグ = nullのまま
            // 故障管理ID:0001112 追加開始
            yokukaiSbtCd = YokukaiSbtCdConstants.LOST_TEST; //最後解除する場合、抑止解除CD=「劣化試験」
            // 故障管理ID:0001112 追加終了

        } else if (yokusiSbtCd == YokusiSbtCdConstants.TIDEN_MATI) {
            // 停電待ちの場合:
            houdenFlg = udgen.getHoudenFlg();                  // 取得値
            tidenMskcFlg = TidenMskcFlgConstants.FLG_GENERAL;  // "マスクなし"
            // 判定前放電マスク中フラグ = nullのまま
            beforeTidenMskcFlg = udgen.getTidenMskcFlg();      // 判定前停電マスク中フラグ = 取得値
            // 故障管理ID:0001112 追加開始
            yokukaiSbtCd = YokukaiSbtCdConstants.POWERFAIL_DETER; //最後解除する場合、抑止解除CD=「停電抑止」
            // 故障管理ID:0001112 追加終了
        }
        // 上記のどちらかしかありえません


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
            // 存在する場合: マスク中フラグを更新します。
            if (keihoId == multiFlg.getKeihoId()) {
                if (yokusiSbtCd == YokusiSbtCdConstants.HOUDEN_MATI) {
                    // 放電待ちの場合: 放電マスク中フラグだけ
                    multiFlg.setHoudenFlg(houdenFlg);
                    multiFlg.setBeforeHoudenFlg(beforeHoudenFlg);
                } else if (yokusiSbtCd == YokusiSbtCdConstants.TIDEN_MATI) {
                    // 停電待ちの場合: 停電マスク中フラグだけ
                    multiFlg.setTidenMskcFlg(tidenMskcFlg);
                    multiFlg.setBeforeTidenMskcFlg(beforeTidenMskcFlg);
                }

                // 確認決定日時が設定されていた場合: 今回取得日時と比べて遅いほうを採用します。
                Timestamp workDt = multiFlg.getYokukaiMdt();
                if (workDt == null || matiDt.after(workDt)) {
                    multiFlg.setYokukaiMdt(matiDt);
                }

                // このとき、ワーク中のすべてのマスク中フラグが"通常"であれば
                if (multiFlg.getEnsikenFlg() == EnsikenFlgConstants.FLG_NON_TEST
                        && multiFlg.getHoudenFlg() == HoudenFlgConstants.GENERAL
                        && multiFlg.getTidenMskcFlg() == TidenMskcFlgConstants.FLG_GENERAL
                        && multiFlg.getKeihoMskcFlg() == KeihoMskcFlgConstants.NOMAL) {
                    // 故障管理ID:0001112 修正開始
                    // 抑止解除種別CDを更新します。
                    //multiFlg.setYokukaiSbtCd(YokukaiSbtCdConstants.NON_SETUP);  // "未設定"
                      multiFlg.setYokukaiSbtCd(yokukaiSbtCd);  //抑止解除種別ＣＤ
                      // コンテキストに設定（状態変化電文編集処理で判定するため）
                      context.put(WAITING_CANCEL, FUNCTION_NAME);
                    // 故障管理ID:0001112 修正終了
                }
                existCnt++;
            }
        }
        // 存在しない場合：検索結果をもとに新しく作成します。
        if (existCnt == 0) {
            // 検索結果を格納しておきます。
            int ensikenFlg = udgen.getEnsikenFlg();        // 遠隔試験中フラグ
            int keihoMskcFlg = udgen.getKeihoMskcFlg();    // 警報マスク中フラグ

            MultiFlagJudgeInfoGroupBO newMultiFlg = new MultiFlagJudgeInfoGroupBO();
            newMultiFlg.setKeihoId(keihoId);                               // (発生)警報ID
            newMultiFlg.setEnsikenFlg(ensikenFlg);                         // 遠隔試験中フラグ
            newMultiFlg.setHoudenFlg(houdenFlg);                           // 放電マスク中フラグ
            newMultiFlg.setTidenMskcFlg(tidenMskcFlg);                     // 停電マスク中フラグ
            newMultiFlg.setKeihoMskcFlg(keihoMskcFlg);                     // 警報マスク中フラグ
            newMultiFlg.setBeforeHoudenFlg(beforeHoudenFlg);               // 判定前放電マスク中フラグ
            newMultiFlg.setBeforeTidenMskcFlg(beforeTidenMskcFlg);         // 判定前停電マスク中フラグ
            newMultiFlg.setYokukaiSbtCd(YokukaiSbtCdConstants.NON_SETUP);  // 抑止解除種別CD = "未設定"
            newMultiFlg.setYokukaiMdt(matiDt);                             // 確認決定日時
            // これらすべてのマスク中フラグが"通常"であれば
            if (ensikenFlg == EnsikenFlgConstants.FLG_NON_TEST
                    && houdenFlg == HoudenFlgConstants.GENERAL
                    && tidenMskcFlg == TidenMskcFlgConstants.FLG_GENERAL
                    && keihoMskcFlg == KeihoMskcFlgConstants.NOMAL) {
                // 故障管理ID:0001112 修正開始
                // 抑止解除種別CDを更新します。
                //newMultiFlg.setYokukaiSbtCd(YokukaiSbtCdConstants.NON_SETUP);  // "未設定"
                  newMultiFlg.setYokukaiSbtCd(yokukaiSbtCd);  // 抑止解除種別ＣＤ
                // コンテキストに設定（状態変化電文編集処理で判定するため）
                  context.put(WAITING_CANCEL, FUNCTION_NAME);
                // 故障管理ID:0001112 修正終了
            }
            // ワークエリアのリストに追加します。
            multiFlgList.add(newMultiFlg);
        }
    }

}

/*
 * $Log: WaitingTimeoutBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
