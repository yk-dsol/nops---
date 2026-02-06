package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.monitornodetrbl.monitornodetrbl;

import java.sql.SQLException;

import jp.co.ntt_f.ops.base.bizcomponent.AbstractBusinessTransactionComponent;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
// III-V1-5-1 追加行
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
// III-V1-5-1 追加行
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
// III-V1-5-1 追加行
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
// III-V1-5-1 削除行
//import jp.co.ntt_f.ops.common.constants.GekijinFlgConstants;
//CWK2-0202 SI4 追加開始
import jp.co.ntt_f.ops.common.constants.TrblSupportDivConstants;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.synchroctrl.synchroctrl.TrblSupportSynchroCtrlBC;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.synchroctrl.synchroctrl.TrblSupportSynchroCtrlBO;
//CWK2-0202 SI4 追加終了
import jp.co.ntt_f.ops.monitoring.common.constants.FunctionConstants;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 監視SV引継イベントにおける監視タイマ再構築処理のトランザクションを制御します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1</p>
 * <p>[履 歴] 2006/05/26 CWK2-0202 SI4 対応により追加。<br>
 *            2017/06/21 III-V1-5-1 変更。</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.7 $</p>
 * @author 島田 文男
 * @author 2006/05/26 津崎 真一 CWK2-0202 SI4 対応により追加。
 * @author 2017/06/21 陳 ろ III-V1-5-1 変更。
 */
public final class MonitorTimerSwitchoverBT extends AbstractBusinessTransactionComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MonitorTimerSwitchoverBT.java,v 1.7 2017/06/22 04:31:03 chin Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = FunctionConstants.MONITOR_NODE_TRBL_NM;

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(MonitorTimerSwitchoverBT.class);

    // III-V1-5-1 追加開始
    /**
     * 東のコミット済みフラグ
     */
    private boolean eBlnCommitted = false;

    /**
     * 西のコミット済みフラグ
     */
    private boolean wBlnCommitted = false;
    // III-V1-5-1 追加終了

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public MonitorTimerSwitchoverBT() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] コンテキストを指定してインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    public MonitorTimerSwitchoverBT(BusinessComponentContext context) {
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
     * <p>[概 要] 業務処理を実行します。</p>
     * <p>[詳 細] データベース接続の取得とビジネスコンポーネントの実行を行います。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/21 III-V1-5-1 変更。</p>
     * @param context コンテキスト
     * @throws BusinessComponentException 業務処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務処理の実行を中途終了する場合
     */
    protected void doMain(BusinessComponentContext context)
            throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + " 開始");
        }

        // III-V1-5-1 追加開始
        // DB障害によるリトライ時の場合
        if (dbProblemRetryFlg) {
            // リトライ不可の場合
            if (eBlnCommitted && wBlnCommitted) {
                ErrorLogHelper logHelper = new ErrorLogHelper();
                logHelper.setExecutorName(FUNCTION_NAME);
                logHelper.setMessageId("LA00014");
                logHelper.writeLog();
                throw new EscapeBusinessComponentException();
            }
            InformationLogHelper logHelper = new InformationLogHelper();
            logHelper.setExecutorName(FUNCTION_NAME);
            logHelper.setMessageId("LA00013");
            logHelper.writeLog();
        }
        // III-V1-5-1 追加終了

        // データソースコントローラを取得します。
        DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();

        // DB接続です。
        DBConnection conn = null;
        // 実行するビジネスコンポーネントです。
        IBusinessComponent bc;
        // III-V1-5-1 追加開始
        int opcSbtCd = NullValueConstants.INT_NULL;
        TrblNodeInfoBO bo;
        TrblSupportSynchroCtrlBO trblBo;
        // III-V1-5-1 追加終了

        // III-V1-5-1 削除開始
        //// コンテキストから激甚状態を取得します。
        //int gekijinFlg
            //= ((Integer)context.get(IBusinessComponent.GEKIJIN_FLG_KEY)).intValue();

        //if (MHH.isDebug()) {
            //MHH.debug("gekijinFlg = " + gekijinFlg);
        //}
        // III-V1-5-1 削除終了

        try {

            // III-V1-5-1 削除開始
            //// 激甚状態が以下の場合、プライマリ側に処理を実行します。
            //if (gekijinFlg == GekijinFlgConstants.USUALLY_OPERATION          // "通常運用中"
                    //|| gekijinFlg == GekijinFlgConstants.SEVERE_OPERATION    // "激甚運用中"
                    //|| gekijinFlg == GekijinFlgConstants.CHANGE_RECEIPT      // "切替・引取中"
                    //|| gekijinFlg == GekijinFlgConstants.RETURN_DELIVERY) {  // "切戻・引渡中"
            // III-V1-5-1 削除終了    

            // III-V1-5-1 追加行
            if(!eBlnCommitted) {
                if (MHH.isDebug()) {
                    // III-V1-5-1 変更行
                    //MHH.debug("プライマリ側の処理を実行します。");
                    MHH.debug("東側の処理を実行します。");
                }

                // 東側の東西OPC識別CDを取得します。
                // III-V1-5-1 変更行
                //int opcSbtCd = dscProxy.getPrimaryOpcSbtCd();
                opcSbtCd = dscProxy.getPrimaryOpcSbtCd();
                // 東側のDB接続を取得します。
                conn = dscProxy.getPrimaryDBConnection();

                // データベース接続の取得できなかった場合: ログ出力の上、処理終了します。
                if (conn == null) {
                    FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
                    logHelper.setExecutorName(FUNCTION_NAME);
                    logHelper.setMessageId("LZ00112");
                    logHelper.writeLog();
                    throw new EscapeBusinessComponentException();
                }

                // DB接続をコンテキストにセットします。
                context.put(DB_CONNECTION_KEY, conn);

                // 障害ノード情報を生成して、コンテキストにセットします。
                // III-V1-5-1 変更行
                //TrblNodeInfoBO bo = new TrblNodeInfoBO();
                bo = new TrblNodeInfoBO();
                // イベントから受け取る、障害が発生した監視サーバのIPアドレス・サーバ種別をセットします。
                bo.setIpAddress((String)context.get(IBusinessComponent.HOST_ADDRESS_KEY));
                bo.setServerSbt((String)context.get(IBusinessComponent.SERVER_SBT_KEY));
                bo.setOpcSbtCd(opcSbtCd);    // 東西OPC識別CD

                context.put(TrblNodeInfoBO.NODE_BO_KEY, bo);

    //CWK2-0202 SI4 追加開始
                // 障害対応区分情報を生成して、コンテキストにセットします。
                // III-V1-5-1 変更行
                //TrblSupportSynchroCtrlBO trblBo = new TrblSupportSynchroCtrlBO();
                trblBo = new TrblSupportSynchroCtrlBO();
                // 障害対応区分、障害が発生した監視サーバのIPアドレス・サーバ種別をセットします。
                trblBo.setTrblSupportCD(TrblSupportDivConstants.TRANSFER);
                trblBo.setIpAddress((String)context.get(IBusinessComponent.HOST_ADDRESS_KEY));
                trblBo.setServerSbt((String)context.get(IBusinessComponent.SERVER_SBT_KEY));
                
                context.put(TrblSupportSynchroCtrlBO.TRBL_SUPPORT_BO_KEY, trblBo);
                
                // 監視サーバ障害対応処理同期制御処理を実行します。
                bc = new TrblSupportSynchroCtrlBC(context);
                bc.action();
    // CWK2-0202 SI4 追加終了

                // 引継通信サーバ取得処理を実行します。
                bc = new SwitchoverMediationGetBC(context);
                bc.action();
                // 監視タイマ再構築処理を実行します。
                bc = new MonitorTimerRebuildBC(context);
                bc.action();
                // データ作成要求管理異常更新処理を実行します。
                bc = new DataSakuseiErrorUpdateBC(context);
                bc.action();

                // トランザクションをコミット
                conn.commit();
                // III-V1-5-1 追加開始
                // コミット済みフラグを設定
                eBlnCommitted = true;
                conn.close();
                conn = null;
                // III-V1-5-1 追加終了
            }

            // III-V1-5-1 削除行
            //// 激甚状態が"激甚運用中"の場合は、セカンダリ側にも処理を実行します。
            //if (gekijinFlg == GekijinFlgConstants.SEVERE_OPERATION) {

            // III-V1-5-1 追加行
            if(!wBlnCommitted) {
                if (MHH.isDebug()) {
                    // III-V1-5-1 変更行
                    //MHH.debug("セカンダリ側の処理を実行します。");
                    MHH.debug("西側の処理を実行します。");
                }

                // 西側の東西OPC識別CDを取得します。
                // III-V1-5-1 変更行
                //int opcSbtCd = dscProxy.getSecondaryOpcSbtCd();
                opcSbtCd = dscProxy.getSecondaryOpcSbtCd();
                // 西側のDB接続を取得します。
                // III-V1-5-1 削除開始
                //conn.close();
                //conn = null;
                // III-V1-5-1 削除終了
                conn = dscProxy.getSecondaryDBConnection();

                // データベース接続の取得できなかった場合: ログ出力の上、処理終了します。
                if (conn == null) {
                    FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
                    logHelper.setExecutorName(FUNCTION_NAME);
                    logHelper.setMessageId("LZ00112");
                    logHelper.writeLog();
                    throw new EscapeBusinessComponentException();
                }

                // DB接続をコンテキストにセットします。
                context.put(DB_CONNECTION_KEY, conn);

                // 障害ノード情報を生成して、コンテキストにセットします。
                // III-V1-5-1 変更行
                //TrblNodeInfoBO bo = new TrblNodeInfoBO();
                bo = new TrblNodeInfoBO();
                // イベントから受け取る、障害が発生した監視サーバのIPアドレス・サーバ種別をセットします。
                bo.setIpAddress((String)context.get(IBusinessComponent.HOST_ADDRESS_KEY));
                bo.setServerSbt((String)context.get(IBusinessComponent.SERVER_SBT_KEY));
                bo.setOpcSbtCd(opcSbtCd);    // 東西OPC識別CD

                context.put(TrblNodeInfoBO.NODE_BO_KEY, bo);

    //CWK2-0202 SI4 追加開始
                // 障害対応区分情報を生成して、コンテキストにセットします。
                // III-V1-5-1 変更行
                //TrblSupportSynchroCtrlBO trblBo = new TrblSupportSynchroCtrlBO();
                trblBo = new TrblSupportSynchroCtrlBO();
                // 障害対応区分、障害が発生した監視サーバのIPアドレス・サーバ種別をセットします。
                trblBo.setTrblSupportCD(TrblSupportDivConstants.TRANSFER);
                trblBo.setIpAddress((String)context.get(IBusinessComponent.HOST_ADDRESS_KEY));
                trblBo.setServerSbt((String)context.get(IBusinessComponent.SERVER_SBT_KEY));
                
                context.put(TrblSupportSynchroCtrlBO.TRBL_SUPPORT_BO_KEY, trblBo);
                
                // 監視サーバ障害対応処理同期制御処理を実行します。
                bc = new TrblSupportSynchroCtrlBC(context);
                bc.action();
    // CWK2-0202 SI4 追加終了

                // 引継通信サーバ取得処理を実行します。
                bc = new SwitchoverMediationGetBC(context);
                bc.action();
                // 監視タイマ再構築処理を実行します。
                bc = new MonitorTimerRebuildBC(context);
                bc.action();
                // データ作成要求管理異常更新処理を実行します。
                bc = new DataSakuseiErrorUpdateBC(context);
                bc.action();


                // トランザクションをコミット
                conn.commit();
                // III-V1-5-1 追加開始
                // コミット済みフラグを設定
                wBlnCommitted = true;
                conn.close();
                conn = null;
                // III-V1-5-1 追加終了
            }

        } catch (SQLException sqlEx) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException rbEx) {
                    throw new BusinessComponentException(rbEx.getMessage(), rbEx);
                }
            }
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        } catch (BusinessComponentException bcEx) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException rbEx) {
                    throw new BusinessComponentException(rbEx.getMessage(), rbEx);
                }
            }
            throw bcEx;
        } catch (EscapeBusinessComponentException escEx) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException rbEx) {
                    throw new EscapeBusinessComponentException();
                }
            }
            throw escEx;
        } finally {
            if (conn != null) {
                try {
                    conn.close();
                } catch (SQLException closeEx) {
                    WarningLogHelper logHelper = new WarningLogHelper();
                    logHelper.setExecutorName(FUNCTION_NAME);
                    logHelper.setMessageId("LZ00110");
                    logHelper.setException(closeEx);
                    logHelper.writeLog();
                }
            }

            if (MHH.isDebug()) {
                MHH.debug(FUNCTION_NAME + " 終了");
            }
        }
    }

}

/*
 * $Log: MonitorTimerSwitchoverBT.java,v $
 * Revision 1.7  2017/06/22 04:31:03  chin
 * III-V1-5-1 変更 CDレビュー反映（リトライポイントのif文簡略化）
 *
 */
