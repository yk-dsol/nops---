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
import jp.co.ntt_f.ops.common.util.db.AbstractUpdateDAO;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.common.AbstractMonitorMonitoringBC;
import jp.co.ntt_f.ops.monitoring.common.constants.MaskManageMsgKeyConstants;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 復電マスクタイムアウト処理のビジネスコンポーネントです。</p>
 * <p>[詳 細] マスク管理機能内にて使用します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2007/03/06 CW22-0075SI 修正 </p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大羽 秀樹
 * @author 2007/03/06 小西仁志 CW22-0075SI修正
 */
final class PowerfailRestTimeoutBC extends AbstractMonitorMonitoringBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: PowerfailRestTimeoutBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "復電マスクタイムアウト処理";

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(PowerfailRestTimeoutBC.class);


    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] コンテキストを指定してインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    public PowerfailRestTimeoutBC(BusinessComponentContext context) {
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


        // 復電マスクのタイムアウトをビル状態管理Eに反映します。

        int updCnt = 0;
        try {
            //CW22-0075SI追加開始
            AbstractSelectDAO getDAO = new PowerfailMaskCancelGetDAO();
            ArrayList ret;
            //停電マスク解除警報の発生警報を取得する
            // パラメータBOを設定します。
            PowerfailStatBO param = new PowerfailStatBO();
            param.setBillId(judgeInfo.getBillId());                   // ビルID

            ret = (ArrayList)getDAO.select(conn, param);

            if (MHH.isDebug()) {
                MHH.debug("停電マスク解除警報の発生警報件数：" + ret.size());
            }
            if (ret.size() > 0) {
            //発生警報を取得できた場合、処理を終了する
                if (MHH.isDebug()) {
                    MHH.debug("ビルＩＤ:" + judgeInfo.getBillId()
                            + " 停電マスク解除警報の発生警報があるため処理を終了します。");
                }
                return;
            }
            //CW22-0075SI追加終了

            AbstractUpdateDAO reflectDAO = new PowerfailRestTimeoutReflectDAO();
            updCnt = reflectDAO.update(conn, judgeInfo);

        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        }

        // 更新レコードがなかった場合: 処理終了します。
        if (updCnt == 0) {
            MHH.debug("処理対象はありません。");
            return;
        }


        // タイムアウト対象が存在した場合:

        MHH.debug("ビル状態管理E: " + updCnt + "件更新しました。");

        ArrayList ret = null;
        try {
            // 停電マスク(復電マスク)中の抑止対象警報を取得します。
            AbstractSelectDAO alarmGetDAO = new PowerfailDeterAlarmGetDAO();
            ret = (ArrayList)alarmGetDAO.select(conn, judgeInfo);

        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        }

        // 取得された警報情報ごとに、処理をしていきます。
        for (int i = 0; i < ret.size(); i++) {

            UdgenAlarmInfoBO row = (UdgenAlarmInfoBO)ret.get(i);

            // フラグ状態変更通知情報編集処理を実行します。
            editFlagChgWork(row, context);
            // 複合フラグ判定情報編集処理を実行します。
            editMultiFlagWork(row, context);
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
                // 存在する場合: 停電マスク中フラグを"マスクなし"に更新します。
                flgChg.setTidenMskcFlg(TidenMskcFlgConstants.FLG_GENERAL);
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
            newFlgChg.setTidenMskcFlg(TidenMskcFlgConstants.FLG_GENERAL);  // 停電マスク中フラグ = "マスクなし"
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
            // 存在する場合: 停電マスク中フラグを"マスクなし"に更新します。
            if (genId == multiFlg.getKeihoId()) {
                multiFlg.setTidenMskcFlg(TidenMskcFlgConstants.FLG_GENERAL);
                // このとき、ワーク中のすべてのマスク中フラグが"通常"であれば(停電マスク中は省略)
                if (multiFlg.getEnsikenFlg() == EnsikenFlgConstants.FLG_NON_TEST
                        && multiFlg.getHoudenFlg() == HoudenFlgConstants.GENERAL
                        && multiFlg.getKeihoMskcFlg() == KeihoMskcFlgConstants.NOMAL) {
                    // 抑止解除種別CDを更新します。
                    multiFlg.setYokukaiSbtCd(YokukaiSbtCdConstants.POWERFAIL_DETER);  // "停電抑止"
                }
                existCnt++;
            }
        }
        // 存在しない場合：検索結果をもとに新しく作成します。
        if (existCnt == 0) {
            // 検索結果を格納しておきます。
            int ensikenFlg = udgen.getEnsikenFlg();        // 遠隔試験中フラグ
            int houdenFlg = udgen.getHoudenFlg();          // 放電マスク中フラグ
            int keihoMskcFlg = udgen.getKeihoMskcFlg();    // 警報マスク中フラグ

            MultiFlagJudgeInfoGroupBO newMultiFlg = new MultiFlagJudgeInfoGroupBO();
            newMultiFlg.setKeihoId(genId);                                   // (発生)警報ID
            newMultiFlg.setEnsikenFlg(ensikenFlg);                           // 遠隔試験中フラグ
            newMultiFlg.setHoudenFlg(houdenFlg);                             // 放電マスク中フラグ
            newMultiFlg.setTidenMskcFlg(TidenMskcFlgConstants.FLG_GENERAL);  // 停電マスク中フラグ = "マスクなし"
            newMultiFlg.setKeihoMskcFlg(keihoMskcFlg);                       // 警報マスク中フラグ
            newMultiFlg.setYokukaiSbtCd(YokukaiSbtCdConstants.NON_SETUP);    // 抑止解除種別CD = "未設定"
            // これらすべてのマスク中フラグが"通常"であれば(停電マスク中は省略)
            if (ensikenFlg == EnsikenFlgConstants.FLG_NON_TEST
                    && houdenFlg == HoudenFlgConstants.GENERAL
                    && keihoMskcFlg == KeihoMskcFlgConstants.NOMAL) {
                // 抑止解除種別CDを更新します。
                newMultiFlg.setYokukaiSbtCd(YokukaiSbtCdConstants.POWERFAIL_DETER);  // "停電抑止"
            }
            // ワークエリアのリストに追加します。
            multiFlgList.add(newMultiFlg);
        }
    }

}

/*
 * $Log: PowerfailRestTimeoutBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
