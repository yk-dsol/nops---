package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.initialloadingaction;

import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
// CWIII-0561 追加行
import jp.co.ntt_f.ops.common.constants.OpsSbtCdConstants;
import jp.co.ntt_f.ops.publishing.common.services.station.InitialLoadingManager;

/**
 * <p>[概 要] 多発警報マスク中警報の初期ロード処理コンポーネントクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>[履 歴] 2005/12/13 CWK2-0290PT 対応。
 *            2018/01/09 CWIII-0561SI 修正。</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 戸谷 孝太郎
 * @author 2018/01/09 陳 ろ CWIII-0561SI 修正
 * @see AbstractInitialLoadingActionBC
 */
public final class InitialLoadingAlarmChatBC extends AbstractInitialLoadingActionBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: InitialLoadingAlarmChatBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(InitialLoadingAlarmChatBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "多発警報マスク中警報初期ロード処理";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] コンテキストを指定してインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    protected InitialLoadingAlarmChatBC(BusinessComponentContext context) {
        super(context);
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

        // 初期ロードオブジェクトを取得
        InitialLoadingBO initLoadInfo = (InitialLoadingBO)context.get(InitialLoadingManager.LOAD_BO);

        // 初期ロード対象ビルを取得
        InitialLoadingBillBO initLoadBillInfo
                = (InitialLoadingBillBO)context.get(InitialLoadingBillBO.INIT_LOAD_BILL);

        DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();

        if (MHH.isDebug()) {
            MHH.debug("<<<<自OPC多発警報マスク中警報初期ロード処理>>>> " + initLoadInfo.getTermId());
        }

        if (initLoadBillInfo.getAddPrimeBillList().size() > 0
                || initLoadBillInfo.getUpdPrimeBillList().size() > 0) {
            // 自OPCの多発警報マスク中警報を送信
            setDataAccessObject(
                    (InitialLoadingPrimeDaoUtil)context.get(InitialLoadingPrimeDaoUtil.INIT_LOAD_PRIME_DAO));
            // CWIII-0561 修正開始
            // 参照スキーマ名を設定
            //initLoadInfo.setUseSchemaName(dscProxy.getPrimarySchema() + ".");
            //sendAlarmChat(initLoadInfo, primeOpcSbtCd);
            if (OpsSbtCdConstants.EAST == initLoadInfo.getNextOpcSbt()
                    || OpsSbtCdConstants.OTHERS == initLoadInfo.getNextOpcSbt()) {
                initLoadInfo.setUseSchemaName(dscProxy.getPrimarySchema() + ".");
                sendAlarmChat(initLoadInfo, primeOpcSbtCd);
            } else {
                initLoadInfo.setUseSchemaName(dscProxy.getSecondarySchema() + ".");
                sendAlarmChat(initLoadInfo, secondOpcSbtCd);
            }
            // CWIII-0561 修正終了
        }


        if (MHH.isDebug()) {
            MHH.debug("<<<<他OPC多発警報マスク中警報初期ロード処理>>>> " + initLoadInfo.getTermId());
        }

        if (initLoadBillInfo.getAddSecondBillList().size() > 0
                || initLoadBillInfo.getUpdSecondBillList().size() > 0) {
            // 他OPCの多発警報マスク中警報を送信
            setDataAccessObject(
                    (InitialLoadingPrimeDaoUtil)context.get(InitialLoadingPrimeDaoUtil.INIT_LOAD_PRIME_DAO));
            // CWIII-0561 修正開始
            // 参照スキーマ名を設定
            //initLoadInfo.setUseSchemaName(dscProxy.getSecondarySchema() + ".");
            //sendAlarmChat(initLoadInfo, secondOpcSbtCd);
            if (OpsSbtCdConstants.EAST == initLoadInfo.getNextOpcSbt()
                    || OpsSbtCdConstants.OTHERS == initLoadInfo.getNextOpcSbt()) {
                initLoadInfo.setUseSchemaName(dscProxy.getSecondarySchema() + ".");
                sendAlarmChat(initLoadInfo, secondOpcSbtCd);
            } else {
                initLoadInfo.setUseSchemaName(dscProxy.getPrimarySchema() + ".");
                sendAlarmChat(initLoadInfo, primeOpcSbtCd);
            }
            // CWIII-0561 修正終了
        }


        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + " 終了>>>>>>>>");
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
 * $Log: InitialLoadingAlarmChatBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */