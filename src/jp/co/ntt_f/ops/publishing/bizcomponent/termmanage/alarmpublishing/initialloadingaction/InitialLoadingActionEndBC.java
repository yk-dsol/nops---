package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.initialloadingaction;

import java.sql.SQLException;
import java.util.ArrayList;

import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMap;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMapKeys;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
import jp.co.ntt_f.ops.base.util.db.IUpdateDataAccessObject;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.bizcomponent.updatepublishinginfo.TerminalBO;
import jp.co.ntt_f.ops.common.constants.YobiTermSwCdConstants;
import jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.messagenotice.MessageNoticeBO;
import jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.messagenotice.MessageNoticeRequestBC;
import jp.co.ntt_f.ops.publishing.common.constants.PublishingFunctionIdConstants;
import jp.co.ntt_f.ops.publishing.common.constants.PublishingFunctionNameConstants;
// CWIII-0066SI 追加行
import jp.co.ntt_f.ops.publishing.common.services.station.AlarmPublisherManager;
import jp.co.ntt_f.ops.publishing.common.services.station.InitialLoadingManager;
import jp.co.ntt_f.ops.message.cs.termmanage.alarmpublishing.initialloadingaction.InitialLoadingEndBO;

/**
 * <p>[概 要] 初期ロード終了処理のコンポーネントクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>[履 歴] 2007/03/20 CW22-0154 SIバグ修正。
 *           2017/09/13 CWIII-0066SI 修正</p>
 * <p>Copyright(c) 2007,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision$</p>
 * @author 戸谷 孝太郎
 * @author 2007/03/20 山田 直樹 CW22-0154 SIバグ修正
 * @author 2017/09/13 田頭 翼 CWIII-0066SI 修正
 * @see AbstractInitialLoadingActionBC
 */
public final class InitialLoadingActionEndBC extends AbstractInitialLoadingActionBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: InitialLoadingActionEndBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(InitialLoadingActionEndBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "初期ロード終了処理";

    /**
     * DBコネクションです。
     */
    private final DBConnection conn;

    /**
     * プライマリ東西OPC識別CDです。
     */
    private final int primeOpcSbtCd;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] コンテキストを指定してインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    protected InitialLoadingActionEndBC(BusinessComponentContext context) {
        super(context);
        conn = (DBConnection)context.get(DB_CONNECTION_KEY);
        DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();
        primeOpcSbtCd = dscProxy.getPrimaryOpcSbtCd();
    }

    /**
     * <p>[概 要] 初期ロード実行処理を実行します。</p>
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

        // 初期ロード情報を取得
        InitialLoadingBO initLoadInfo = (InitialLoadingBO)context.get(InitialLoadingManager.LOAD_BO);

        // 初期ロード対象ビルを取得
        InitialLoadingBillBO initLoadBill = (InitialLoadingBillBO)context.get(InitialLoadingBillBO.INIT_LOAD_BILL);

        ArrayList delBillList = initLoadBill.getDelBillList();

        // 削除監視ビルが存在する場合
        if (delBillList.size() > 0) {

            // 削除要求電文を送信
            sendDeleteRequest(initLoadInfo, delBillList);

            // 初期ロードビル終了電文を送信
            // CW22-0154 変更行
            //sendBuildingEnd(initLoadInfo, delBillList);
            sendBuildingAllEnd(initLoadInfo, delBillList);
        }

        // 初期ロードモードが「予備端末切替」の場合
        int spareSize = initLoadInfo.getSpareInfoList().size();
        if (spareSize > 0) {

            InitialLoadingBO spareInfoBO = null;
            for (int i = 0; i < spareSize; i++) {

                spareInfoBO = (InitialLoadingBO)initLoadInfo.getSpareInfoList().get(i);
                // 予備端末切替状況CDを更新
                updateYobiTermSwCd(spareInfoBO);

                // 予備端末切替終了通知を送信
                sendSpareTermChangeEnd(spareInfoBO);
            }
        }

        // 初期ロード終了通知を送信
        sendInitLoadEnd(initLoadInfo);

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + " 終了>>>>>>>>");
        }
    }

    /**
     * <p>[概 要] 予備端末切替終了を通知します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param initLoadInfo 初期ロード情報
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    private void sendSpareTermChangeEnd(InitialLoadingBO initLoadInfo)
            throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("<<予備端末切替終了通知処理>> " + initLoadInfo.getTermId());
        }

        MessageNoticeBO messageInfo = new MessageNoticeBO();

        messageInfo.setNoticeMessageId("CB23004");
        messageInfo.setNoticeMessageValues(new String[]{
                initLoadInfo.getTroubleTermNm(),
                initLoadInfo.getTroubleIpAddress()
        });

        getBusinessComponentContext().put(MessageNoticeBO.NOTICE_MESSAGE_KEY, messageInfo);

        // CWIII-0066SI 追加開始
        // 端末配信機能格納クラスから東西OPC識別コードを取得
        AlarmPublisherManager publishManager = AlarmPublisherManager.getInstance();
        Integer opcSbtCd = new Integer(publishManager.getOpcSbtCd(initLoadInfo.getTermId()));

        getBusinessComponentContext().put(OPC_SBT_CD_KEY, opcSbtCd);
        // CWIII-0066SI 追加終了

        if (MHH.isDebug()) {
            MHH.debug("予備端末切替終了通知情報 = " + messageInfo.toString());
        }

        // 予備端末切替終了通知を送信
        MessageNoticeRequestBC messageNoticeReq = new MessageNoticeRequestBC(getBusinessComponentContext());
        messageNoticeReq.action();
    }

    /**
     * <p>[概 要] 初期ロード終了通知電文を送信します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param initLoadInfo 初期ロード情報
     * @throws BusinessComponentException コンポーネント実行例外
     * @throws EscapeBusinessComponentException コンポーネント実行例外
     */
    private void sendInitLoadEnd(InitialLoadingBO initLoadInfo)
            throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("<<初期ロード終了通知送信処理>> " + initLoadInfo.getTermId());
        }

        InitialLoadingEndBO endMessage = new InitialLoadingEndBO();

        endMessage.setClientId(initLoadInfo.getTermId());
        endMessage.setOpcSbtCd(primeOpcSbtCd);
        endMessage.setSenderFunctionId(PublishingFunctionIdConstants.LOADER_ACTION);
        endMessage.setSenderFunctionName(PublishingFunctionNameConstants.LOADER_ACTION);
        endMessage.setSenderIpAddress(AdhocConfigMap.get(AdhocConfigMapKeys.HOST_ADDRESS));

        try {
            sendSpecificTerminal(initLoadInfo.getTermId(), endMessage);

        } catch (EscapeBusinessComponentException e) {
            throw e;
        }
    }

    /**
     * <p>[概 要] 予備端末切替状況CDを更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param initLoadInfo 初期ロード情報
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    private void updateYobiTermSwCd(InitialLoadingBO initLoadInfo)
            throws BusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("<<予備端末切替状況CD更新処理>> " + initLoadInfo.getTermId());
        }

        TerminalBO termInfo = new TerminalBO();

        termInfo.setTermId(initLoadInfo.getTroubleTermId());
        termInfo.setTermSbt(initLoadInfo.getTroubleUserkbnCd());
        termInfo.setYobiTermSwId(YobiTermSwCdConstants.CHANGE_COMP);
        termInfo.setRecUpdateId(PublishingFunctionIdConstants.LOADER_ACTION);

        IUpdateDataAccessObject updYobiTermSw = new UpdateYobiTermSwCdDAO(null);

        try {
            updYobiTermSw.update(conn, termInfo);

        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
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
 * $Log: InitialLoadingActionEndBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */