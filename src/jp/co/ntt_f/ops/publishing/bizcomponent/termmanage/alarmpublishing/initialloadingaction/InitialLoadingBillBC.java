package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.initialloadingaction;

import java.util.ArrayList;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.KansiFlagConstants;
import jp.co.ntt_f.ops.common.constants.UserDivCdConstants;
import jp.co.ntt_f.ops.message.cs.termmanage.alarmpublishing.initialloadingaction.BkupREInfoBO;
import jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.termpublishing.InitLoadBilAlarmAccumulaterManager;
import jp.co.ntt_f.ops.publishing.common.services.bizobject.PublisherParameterBO;
import jp.co.ntt_f.ops.publishing.common.services.station.InitialLoadingManager;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 監視ビルの初期ロード処理コンポーネントクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] 2005/12/13 CWK2-0290PT 対応。
 *            2006/02/27 CWK2-0136SI3 対応。
 *            2007/01/31 v2_2-18 変更
 *            2007/03/26 CW22-0174 SIバグ修正
 *            2007/03/29 CW22-0140 SIバグ修正</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 戸谷 孝太郎
 * @author 2006/2/27 大藪 有理 CWK2-0136SI3 バグ修正
 * @author 2007/1/31 山田 直樹 v2_2-18 変更
 * @author 2007/3/26 山田 直樹 CW22-0174 SIバグ修正
 * @author 2007/3/29 山田 直樹 CW22-0140 SIバグ修正
 * @see AbstractInitialLoadingActionBC
 */
public final class InitialLoadingBillBC extends AbstractInitialLoadingActionBC {


    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: InitialLoadingBillBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(InitialLoadingBillBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "監視ビル初期ロード処理";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] コンテキストを指定してインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    protected InitialLoadingBillBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] 監視ビル初期ロード処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
            throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + " 開始<<<<<<<<");
        }

        // 初期ロードオブジェクトを取得
        InitialLoadingBO initLoadInfo = (InitialLoadingBO)context.get(InitialLoadingManager.LOAD_BO);

        // 端末管理IDを取得
        String termId = initLoadInfo.getTermId();

        // 処理対象ビル、処理対象OPC区分CDを取得
        PublisherParameterBO param = (PublisherParameterBO)context.get(PublisherParameterBO.PUBLISH_PARAM);
        String billId = param.getBillId();
        int opcSbtCd = param.getOpcSbtCd();
        
        //CW22-0174 SI追加開始
        // 削除ビルを取得
        InitialLoadingBillBO initLoadBill = (InitialLoadingBillBO)context.get(InitialLoadingBillBO.INIT_LOAD_BILL);
        ArrayList delBillList = initLoadBill.getDelBillList();
        // データ反映ビルリストを取得
        ArrayList refBillList = initLoadBill.getDataRefBillList();
        //CW22-0174 SI追加終了

        // 初期ロード中ビル警報蓄積管理機能を取得
        InitLoadBilAlarmAccumulaterManager accumulaterManager = InitLoadBilAlarmAccumulaterManager.getInstance();

        // 初期ロード対象ビルをロック
        accumulaterManager.startAccumulate(termId, billId);

        try {

            // ビル削除
            sendDeleteRequestUpdBill(initLoadInfo, billId);

            // エンジン・蓄電池
            sendEngStrgbatUpdBill(initLoadInfo, billId);

            // 簡易ＲＥ
            sendReUpdBill(initLoadInfo, billId);

            // 警報マスク設定
            sendAlarmMask(initLoadInfo, billId, opcSbtCd);

            // 通信異常中マスク警報
            sendAlarmTushin(initLoadInfo, billId, opcSbtCd);

            // ユーザ区分CDが「監視端末」、もしくは「統制端末」で
            // 且つ、個別監視フラグが「個別監視」の場合、履歴警報を送信
            if ((initLoadInfo.getUserkbnCd() == UserDivCdConstants.MONITORING_TERMINAL_USER
                    || initLoadInfo.getUserkbnCd() == UserDivCdConstants.REGULATION_TERMINAL_USER)
                    && initLoadInfo.getKansiFlg() == KansiFlagConstants.INDIVIDUAL) {
                sendAlarmConfirm(initLoadInfo, billId, opcSbtCd);
            }

            // 発生中・状態変化
            //CW22-0140 SI変更行
            //sendAlarmGenStatChg(initLoadInfo, billId, opcSbtCd);
            sendAlarmGenStatChg(initLoadInfo, billId, opcSbtCd, refBillList);

            //CWK2-0136SI3 修正開始
            // 共有警報
            sendAlarmKyoyu(initLoadInfo, billId, opcSbtCd);
            //CWK2-0136SI3 修正終了

            //v2_2-18 追加行
            // 停電警報
            sendAlarmPowerfail(initLoadInfo, billId, opcSbtCd);

            // ビル終了電文送信
            // CW22-0174 SI変更行
            //sendBuildingEndUpdBill(initLoadInfo, billId);
            sendBuildingEndUpdBill(initLoadInfo, billId, delBillList, refBillList);

        } finally {
            // 初期ロード対象ビルのロック解除
            accumulaterManager.endAccumulate(termId);
        }

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + " 終了>>>>>>>>");
        }
    }

    /**
     * <p>[概 要] 監視ビルの削除要求電文を送信します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param initLoadInfo 初期ロード情報
     * @param billId ビルID
     * @throws BusinessComponentException コンポーネント実行例外
     * @throws EscapeBusinessComponentException コンポーネント実行例外
     */
    private void sendDeleteRequestUpdBill(InitialLoadingBO initLoadInfo, String billId)
        throws BusinessComponentException, EscapeBusinessComponentException {

        ArrayList delBillAl = new ArrayList();
        delBillAl.add(billId);

        sendDeleteRequest(initLoadInfo, delBillAl);
    }

    /**
     * <p>[概 要] 監視ビルのビル終了電文を送信します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param initLoadInfo 初期ロード情報
     * @param billId ビルID
     * @param delList 削除ビルリスト
     * @param refList データ反映ビルリスト
     * @throws BusinessComponentException コンポーネント実行例外
     * @throws EscapeBusinessComponentException コンポーネント実行例外
     */
    //CW22-0174変更行
    //private void sendBuildingEndUpdBill(InitialLoadingBO initLoadInfo, String billId)
    private void sendBuildingEndUpdBill(InitialLoadingBO initLoadInfo, String billId, 
    		ArrayList delList, ArrayList refList)
        throws BusinessComponentException, EscapeBusinessComponentException {

        ArrayList endBillAl = new ArrayList();
        endBillAl.add(billId);
        //CW22-0174変更行
        //sendBuildingEnd(initLoadInfo, endBillAl);
        sendBuildingEnd(initLoadInfo, endBillAl, delList, refList);
    }

    /**
     * <p>[概 要] 監視ビルの設備運転状態情報電文を送信します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param initLoadInfo 初期ロード情報
     * @param billId ビルID
     * @throws BusinessComponentException コンポーネント実行例外
     * @throws EscapeBusinessComponentException コンポーネント実行例外
     */
    private void sendEngStrgbatUpdBill(InitialLoadingBO initLoadInfo, String billId)
            throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("<<<<設備運転状態情報電文送信処理>>>> " + initLoadInfo.getTermId());
        }

        EngStrgbatInfoCollectBO collect = getEngStrgbat(initLoadInfo, billId);

        ArrayList engStrgbatCollectAl = new ArrayList();
        engStrgbatCollectAl.add(collect);

        sendEngStrgbat(initLoadInfo, engStrgbatCollectAl);
    }

    /**
     * <p>[概 要] 監視ビルのRE情報電文を送信します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param initLoadInfo 初期ロード情報
     * @param billId ビルID
     * @throws BusinessComponentException コンポーネント実行例外
     * @throws EscapeBusinessComponentException コンポーネント実行例外
     */
    private void sendReUpdBill(InitialLoadingBO initLoadInfo, String billId)
            throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("<<<<RE情報電文送信処理>>>> " + initLoadInfo.getTermId());
        }

        // 更新監視ビルのRE情報を取得
        BkupREInfoBO reInfo = getRe(initLoadInfo, billId);

        ArrayList reInfoAl = new ArrayList();
        reInfoAl.add(reInfo);

        // RE情報電文送信
        sendRe(initLoadInfo, reInfoAl);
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
 * $Log: InitialLoadingBillBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
