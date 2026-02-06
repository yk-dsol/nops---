package jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.datareflect;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
// v2_2-28追加行
import jp.co.ntt_f.ops.common.bizcomponent.data.DataSakuseiBO;
import jp.co.ntt_f.ops.common.constants.DataSasbtCdConstants;
import jp.co.ntt_f.ops.monitoring.bizcomponent.base.AbstractMonitoringBusinessComponent;
import jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.commonalarmnewest.CommonAlarmNewestBC;
// CWK2-0114PT2 追加開始
import jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.commonalarmnewest.MaskStatNewstCancelStopBC;
import jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.commonalarmnewest.MaskStatNewstRestartBC;
// CWK2-0114PT2 追加終了
import jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.initinfogetreqrequest.InitInfoGetReqRequestBC;
import jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.initloadrequest.InitLoadRequestBC;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] データ反映制御機能ビジネスコンポーネントです。</p>
 * <p>[詳 細] 警報再評価制御処理（マスタ更新前）を実施します。</p>
 * <p>        データ反映処理を実施します。<p>
 * <p>        警報再評価制御処理（マスタ更新後）を実施します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/08/28 CWK2-0114PT2 対応
 *            2006/12/27 v2_2-28変更
 * <p>Copyright(c) 2005, 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 中村 哲也
 * @author 2006/08/28 津崎 真一 CWK2-0114PT2 故障対応
 * @author 2006/12/27 増子 涼介 v2_2-28変更
 */
final class DataReflectCtrlBC extends AbstractMonitoringBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: DataReflectCtrlBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(DataReflectCtrlBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "データ反映制御処理";

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージ ID です。
     */
    private static final String RELEASE_ERROR = "LZ00110";

    /**
     * 接続の取得に失敗した場合に出力する異常ログのメッセージ ID です。
     */
    private static final String CONNECTION_TIMEOUT_ERROR = "LZ00112";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public DataReflectCtrlBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] コンポーネントのメイン処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException  業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException  業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context) throws BusinessComponentException,
                    EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("▲" + FUNCTION_NAME + " 開始▲");
        }

        // 初期ロード依頼処理BC
        InitLoadRequestBC initLoadRequestBC = null;

        // 初期情報取得要求依頼処理BC
        InitInfoGetReqRequestBC initInfoGetReqRequestBC = null;

        // データ作成BOを取得します。
        DataSakuseiBO dbo = null;
        dbo = (DataSakuseiBO)context.get(DataSakuseiBO.DATASAKUSEI_MESSAGE_KEY);
        // 警報再評価処理制御BO
        AlarmReevaluationCtrlBO alarmReevaluationCtrlBO = null;
        alarmReevaluationCtrlBO =
            new AlarmReevaluationCtrlBO(dbo);

        // 警報再評価依頼処理BC
        AlarmReevaluationCtrlBC alarmReevaluationCtrlBC = null;

        // データ反映処理BC
        DataReflectBC dataReflectBC = null;

        // 共有警報最新化処理BC
        CommonAlarmNewestBC commonAlarmNewestBC = null;

        //v2_2-28追加開始
        //データ作成中計測値補正処理BC
        DataRefMeasRevBC dataRefMeasRevBC = null;
        //v2_2-28追加終了

        // 警報再評価を実施します。（マスタ更新前）
        alarmReevaluationCtrlBO.setSyoriCd(2);
        context.put(AlarmReevaluationCtrlBO.PARAM_KEY, alarmReevaluationCtrlBO);
        alarmReevaluationCtrlBC = new AlarmReevaluationCtrlBC(context);
        alarmReevaluationCtrlBC.action();

        if (MHH.isDebug()) {
            MHH.debug("＜警報再評価処理実施（マスタ更新前）＞");
            MHH.debug("→取得件数：" + alarmReevaluationCtrlBO.getResJyoken2());
        }

        // データ反映処理を実施します。
        dataReflectBC = new DataReflectBC(context);
        dataReflectBC.action();

        if (MHH.isDebug()) {
            MHH.debug("＜データ反映処理実施＞");
        }

        // 警報再評価を実施します。（マスタ更新後）
        alarmReevaluationCtrlBO.setSyoriCd(3);
        context.put(AlarmReevaluationCtrlBO.PARAM_KEY, alarmReevaluationCtrlBO);
        alarmReevaluationCtrlBC = new AlarmReevaluationCtrlBC(context);
        alarmReevaluationCtrlBC.action();

        if (MHH.isDebug()) {
            MHH.debug("＜警報再評価処理実施（マスタ更新後）＞");
            MHH.debug("→取得件数：" + alarmReevaluationCtrlBO.getResJyoken3());
        }

        // 共有警報最新化処理を実施します。
        commonAlarmNewestBC = new CommonAlarmNewestBC(context);
        commonAlarmNewestBC.action();

        if (MHH.isDebug()) {
            MHH.debug("＜＜共有警報最新化処理実施＞＞");
        }

        //v2_2-28追加開始
        //データ作成中計測値補正処理機能実施
        if (!(dbo.getDataSasbtCd() == DataSasbtCdConstants.BILL_EN
                || dbo.getDataSasbtCd() == DataSasbtCdConstants.SNMP_EN)) {
            dataRefMeasRevBC = new DataRefMeasRevBC(context);
            dataRefMeasRevBC.action();
        }
        //v2_2-28追加終了

// CWK2-0114PT2 追加開始
        MaskStatNewstCancelStopBC maskStatNewstCancelStopBC = new MaskStatNewstCancelStopBC(context);
        maskStatNewstCancelStopBC.action();

        if (MHH.isDebug()) {
            MHH.debug("＜＜マスク状態最新化(警報マスク解除・中断)処理実施＞＞");
        }

        MaskStatNewstRestartBC maskStatNewstRestartBC = new MaskStatNewstRestartBC(context);
        maskStatNewstRestartBC.action();

        if (MHH.isDebug()) {
            MHH.debug("＜＜マスク状態最新化(警報マスク再開)処理実施＞＞");
        }
// CWK2-0114PT2 追加終了

        // 初期ロード依頼処理を実施します。
        initLoadRequestBC = new InitLoadRequestBC(context);
        initLoadRequestBC.action();

        if (MHH.isDebug()) {
            MHH.debug("＜＜初期ロード依頼処理実施＞＞");
        }

        // 初期情報取得要求依頼処理を実施します。
        initInfoGetReqRequestBC = new InitInfoGetReqRequestBC(context);
        initInfoGetReqRequestBC.action();

        if (MHH.isDebug()) {
            MHH.debug("＜＜初期情報取得要求依頼処理実施＞＞");
        }

        if (MHH.isDebug()) {
            MHH.debug("▼" + FUNCTION_NAME + " 終了▼");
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
 * $Log: DataReflectCtrlBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */