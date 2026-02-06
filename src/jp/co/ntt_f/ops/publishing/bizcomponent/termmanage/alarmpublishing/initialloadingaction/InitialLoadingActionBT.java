package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.initialloadingaction;

import java.sql.SQLException;
import java.util.ArrayList;

import jp.co.nttcom.parts.concurrent.ThreadWork;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
//CWK2-0054FC2 削除開始
//import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
//CWK2-0054FC2 削除終了
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.LogUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
// III-V1-5-1 追加行
import jp.co.ntt_f.ops.common.constants.OpsSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.UserDivCdConstants;
import jp.co.ntt_f.ops.publishing.bizcomponent.base.AbstractPublishingBT;
import jp.co.ntt_f.ops.publishing.common.constants.PublishingFunctionNameConstants;
//III-V1-5-1 追加行
import jp.co.ntt_f.ops.publishing.common.services.station.AlarmPublisherManager;
import jp.co.ntt_f.ops.publishing.common.services.station.InitialLoadingManager;
//CWK2-0136SI3 修正開始
import jp.co.ntt_f.ops.publishing.common.services.station.InitialLoadingTermInfo;
//CWK2-0136SI3 修正終了
import jp.co.ntt_f.ops.publishing.common.services.bizobject.PublisherParameterBO;

/**
 * <p>[概 要] 初期ロード実行機能のビジネストランザクションクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>[履 歴] 2005/12/13 CWK2-0290 PT 対応。
 *            2006/02/27 CWK2-0136 SI3 対応。
 *            2006/04/06 CWK2-0046 SP 対応。
 *            2006/05/15 CWK2-0184 SI4 対応。
 *            2006/08/07 CWK2-0054 FC2 対応。
 *            2006/12/14 CWK2-0025 S後 対応。
 *            2007/04/02 CW22-0307 SIバグ修正
 *            2012/02/16 II－V1－5(mantis598) 
 *            2017/05/23 III-V1-5-1 変更</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision$</p>
 * @author 大藪 有理
 * @author 2006/02/27 大藪 有理 CWK2-0136 SI3 バグ修正
 * @author 2006/04/06 西田 淳 CWK2-0046 SP 性能改善
 * @author 2006/05/15 戸谷 孝太郎 CWK2-0184 SI4 バグ修正
 * @author 2006/08/07 上間 祐芳 CWK2-0054 FC2 メッセージ種別修正
 * @author 2006/12/14 野崎 啓史 CWK2-0025 S後 故障対応
 * @author 2007/04/02 山田 直樹 CW22-0307 SIバグ修正
 * @author 2012/02/16 山田 直樹 II－V1－5(mantis598)変更
 * @author 2017/05/23 田頭 翼 III-V1-5-1 変更
 * @see AbstractPublishingBT
 */
public final class InitialLoadingActionBT extends AbstractPublishingBT implements ThreadWork {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id$";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(InitialLoadingActionBT.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = PublishingFunctionNameConstants.LOADER_ACTION;

    /**
     * 接続の取得に失敗した場合に出力する異常ログのメッセージ ID です。
     */
    private static final String CONNECTION_TIMEOUT_ERROR = "LZ00112";

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージ ID です。
     */
    private static final String RELEASE_ERROR = "LZ00110";

    /**
     * 初期ロード中に異常が発生した場合のメッセージ ID です。
     */
    private static final String INIT_LOAD_ERROR = "LB03004";

    /**
     * プライマリ東西OPC識別CDです。
     */
    protected final int primeOpcSbtCd;

    /**
     * セカンダリ東西OPC識別CDです。
     */
    protected final int secondOpcSbtCd;

    /**
     * プライマリスキーマ名です。
     */
    protected final String primeSchemaName;

    /**
     * セカンダリスキーマ名です。
     */
    protected final String secondSchemaName;

    /**
     * リトライポイントです。
     */
    private int retryPoint = 0;

    //CWK2-0184SI4 修正開始
//    //CWK2-0136SI3 修正開始
//    /**
//     * ビル情報オブジェクトです。
//     */
//    private InitialLoadingBillBO initLoadBillInfo = new InitialLoadingBillBO();
//    //CWK2-0136SI3 修正終了
    //CWK2-0184SI4 修正終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public InitialLoadingActionBT() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public InitialLoadingActionBT(BusinessComponentContext context) {

        super(context);

        DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();
        primeOpcSbtCd = dscProxy.getPrimaryOpcSbtCd();
        secondOpcSbtCd = dscProxy.getSecondaryOpcSbtCd();
        primeSchemaName = dscProxy.getPrimarySchema() + ".";
        secondSchemaName = dscProxy.getSecondarySchema() + ".";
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
     * <p>[概 要] 当クラスを実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void execute() {

        try {
            action();
        } catch (EscapeBusinessComponentException escEx) {

        } catch (BusinessComponentException bcEx) {
            //CWK2-0054FC2 修正開始
//            writeErrorLog(bcEx);
            writeInformationLog(bcEx);
            //CWK2-0054FC2 修正終了
        } finally {

            try {

                IBusinessComponent bt = new InitialLoadingNextBT(getBusinessComponentContext());
                bt.action();

            } catch (EscapeBusinessComponentException escEx) {

            } catch (BusinessComponentException bizEx) {
                FatalErrorLogHelper logHelper = LogUtil.createFatalErrorLogHelper(getFunctionName(), null, bizEx);
                logHelper.writeLog();

            } catch (Exception ex) {
                FatalErrorLogHelper logHelper = new FatalErrorLogHelper();

                logHelper.setExecutorName(getFunctionName());
                logHelper.setMessageId("LZ00104");
                logHelper.setException(ex);

                logHelper.writeLog();
            }

        }


    }

            /**
             * <p>[概 要] 初期ロード実行機能を実行します。</p>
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

                DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();
                DBConnection conn = null;

                //CWK2-0184SI4 修正開始
                // 初期ロード対象ビル
                InitialLoadingBillBO initLoadBillInfo = new InitialLoadingBillBO();
                //CWK2-0184SI4 修正終了

                try {
                    // III-V1-5-1 修正開始
                    // conn = dscProxy.getPrimaryDBConnection();

                    // 初期ロード情報を取得
                    InitialLoadingBO initLoadInfo = (InitialLoadingBO)context.get(InitialLoadingManager.LOAD_BO);
                    // 端末IDを取得
                    String strTermID = initLoadInfo.getTermId();
                    // 端末配信機能を取得する。
                    AlarmPublisherManager publisherManager = AlarmPublisherManager.getInstance();
                    int opcSbtCd = publisherManager.getOpcSbtCd(strTermID);
                    initLoadInfo.setNextOpcSbt(opcSbtCd);

                    // 端末配信機能に格納された東西OPC識別コードをもとにDBを設定する。
                    if ( opcSbtCd == OpsSbtCdConstants.OTHERS) {
                        conn = dscProxy.getDBConnection(OpsSbtCdConstants.EAST);
                    } else {
                        conn = dscProxy.getDBConnection(opcSbtCd);
                    }
                    // III-V1-5-1 修正終了

                    if (conn == null) {
                        writeFatalLog(context);
                        return;
                    }

                    context.put(DB_CONNECTION_KEY, conn);

                    // III-V1-5-1 削除開始
                    // //CWK2-0136SI3 修正開始
                    // // 初期ロード情報を取得
                    // InitialLoadingBO initLoadInfo = (InitialLoadingBO)context.get(InitialLoadingManager.LOAD_BO);
                    // //CWK2-0136SI3 修正終了
                    // III-V1-5-1 削除終了

                    if (retryPoint <= 0) {
                        // 初期ロード初期処理
                        IBusinessComponent initBc = new InitialLoadingActionInitBC(context);
                        initBc.action();

                        //CWK2-0136SI3 修正開始
                        //conn.commit();
                        //CWK2-0136SI3 修正終了

                        if (!dbProblemRetryFlg) {
                            // 初期ロード対象端末情報を退避
                            businessComponentContextStock = (BusinessComponentContext) context.clone();
                            //CWK2-0136SI3 修正開始
                            //retryPoint = 1;
                            //CWK2-0136SI3 修正終了
                        }
                    }


                    //CWK2-0184SI4 修正開始
        //            if (retryPoint <= 1) {
        //
        //                // 初期ロード対象ビル取得処理
        //                //CWK2-0136SI3 修正開始
        //                //IBusinessComponent getBillBc = new GetInitialLoadingBillBC(context);
        //                //getBillBc.action();
        //                if (!initLoadInfo.isRestLoadRank()) {
        //
        //                    IBusinessComponent getBillBc = new GetInitialLoadingBillBC(context);
        //                    getBillBc.action();
        //
        //                }
        //                //CWK2-0136SI3 修正終了
        //
        //                conn.commit();
        //
        //                if (!dbProblemRetryFlg) {
        //                    // 初期ロード対象ビルを退避
        //                    businessComponentContextStock = (BusinessComponentContext) context.clone();
        //                    retryPoint = 2;
        //                }
        //            }

                    if (retryPoint <= 1) {
                        // 最優先の後の初期ロードである場合
                        if (initLoadInfo.isRestLoadRank()) {
                            context.put(InitialLoadingBillBO.INIT_LOAD_BILL, initLoadInfo.getStoredBillBO());

                        } else {
                            // 初期ロード対象ビル取得処理
                            IBusinessComponent getBillBc = new GetInitialLoadingBillBC(context);
                            getBillBc.action();

                            //CW22-0307 SI削除行
                            //conn.commit();
                        }

                        //CW22-0307 SI追加行
                        conn.commit();

                        if (!dbProblemRetryFlg) {
                            // 初期ロード対象ビルを退避
                            businessComponentContextStock = (BusinessComponentContext) context.clone();
                            retryPoint = 2;
                        }
                    }
                    //CWK2-0184SI4 修正終了


                    //CWK2-0136SI3 修正開始
                    // 初期ロード情報を取得
                    //InitialLoadingBO initLoadInfo = (InitialLoadingBO)context.get(InitialLoadingManager.LOAD_BO);
                    //CWK2-0136SI3 修正終了

                    // 監視設定チェック機能を取得
                    if (initLoadInfo.getUserkbnCd() == UserDivCdConstants.MONITORING_TERMINAL_USER
                            || initLoadInfo.getUserkbnCd() == UserDivCdConstants.REGULATION_TERMINAL_USER) {
                        // 監視端末監視設定チェック処理
                        context.put(AbstractCheckMonitorSetupUtil.CHECK_UTIL, new CheckMonitorSetupMonitorUtil(context));

                    } else if (initLoadInfo.getUserkbnCd() == UserDivCdConstants.CUSTOMER_USER) {
                        // お客様端末監視設定チェック処理
                        context.put(AbstractCheckMonitorSetupUtil.CHECK_UTIL, new CheckMonitorSetupCustomerUtil(context));

                    } else {
                        // 災対・情報表示・お客様監視端末監視設定チェック処理
                        context.put(AbstractCheckMonitorSetupUtil.CHECK_UTIL, new CheckMonitorSetupMesrInfoUtil(context));
                    }


                    // 検索処理格納オブジェクトを取得
                    IInitialLoadingDaoUtil initPrimeLoadDao = new InitialLoadingPrimeDaoUtil();

                    context.put(InitialLoadingPrimeDaoUtil.INIT_LOAD_PRIME_DAO, initPrimeLoadDao);


                    //CWK2-0136SI3 修正開始
                    //if (retryPoint <= 2) {
                        // 初期ロード処理（警報以外）
                    //    IBusinessComponent exceptAlarmBc = new InitialLoadingExceptAlarmBC(context);
                    //    exceptAlarmBc.action();

                    //    conn.commit();

                    //    if (!dbProblemRetryFlg) {
                    //        retryPoint = 3;
                    //    }
                    //}
                    if (!initLoadInfo.isRestLoadRank()) {

                        if (retryPoint <= 2) {
                            // 初期ロード処理（警報以外）
                            IBusinessComponent exceptAlarmBc = new InitialLoadingExceptAlarmBC(context);
                            exceptAlarmBc.action();

                            conn.commit();

                            if (!dbProblemRetryFlg) {
                                retryPoint = 3;
                            }
                        }
                    }
                    //CWK2-0136SI3 修正終了


                    //CWK2-0184SI4 修正開始
        //            // 初期ロード対象ビルを取得
        //            //CWK2-0136SI3 修正開始
        //            //InitialLoadingBillBO initLoadBillInfo
        //            //        = (InitialLoadingBillBO)context.get(InitialLoadingBillBO.INIT_LOAD_BILL);
        //
        //            if (!initLoadInfo.isRestLoadRank()) {
        //
        //                // DBから取得したビル情報を設定
        //                initLoadBillInfo = (InitialLoadingBillBO)context.get(InitialLoadingBillBO.INIT_LOAD_BILL);
        //
        //            } else {
        //
        //                // 前回初期ロードから引き継いだビル情報を設定
        //                initLoadBillInfo = initLoadInfo.getStoredBillBO();
        //
        //            }
        //            //CWK2-0136SI3 修正終了

                    // 初期ロード対象ビルを取得
                    initLoadBillInfo = (InitialLoadingBillBO)context.get(InitialLoadingBillBO.INIT_LOAD_BILL);
                    //CWK2-0184SI4 修正終了

                    ArrayList smjAlarmPrimeBillList = initLoadBillInfo.getSmjAlarmPrimeBillList();
                    ArrayList smjAlarmSecondBillList = initLoadBillInfo.getSmjAlarmSecondBillList();
                    ArrayList otherAlarmPrimeBillList = initLoadBillInfo.getOtherAlarmPrimeBillList();
                    ArrayList otherAlarmSecondBillList = initLoadBillInfo.getOtherAlarmSecondBillList();


                    PublisherParameterBO param = new PublisherParameterBO();

                    //CWK2-0136SI3 修正開始
        //            IBusinessComponent smjAlarmBillBc;
        //
        //            if (MHH.isDebug()) {
        //                MHH.debug("<<<<自OPCSMJ発生中ビル初期ロード処理>>>> " + initLoadInfo.getTermId());
        //            }
        //            if (retryPoint <= 3) {
        //                // 自OPCSMJ発生中ビル初期ロード処理
        //                param.setOpcSbtCd(primeOpcSbtCd);
        //                initLoadInfo.setUseSchemaName(primeSchemaName);
        //
        //                context.put(IInitialLoadingDaoUtil.INIT_LOAD_DAO, initPrimeLoadDao);
        //                smjAlarmBillBc = new InitialLoadingBillBC(context);
        //
        //                int smjAlarmPrimeBillListCount = smjAlarmPrimeBillList.size();
        //                for (int i = 0; i < smjAlarmPrimeBillListCount; i++) {
        //                    param.setBillId((String)smjAlarmPrimeBillList.get(i));
        //                    context.put(PublisherParameterBO.PUBLISH_PARAM, param);
        //
        //                    smjAlarmBillBc.setBusinessComponentContext(context);
        //                    smjAlarmBillBc.action();
        //
        //                    conn.commit();
        //                }
        //
        //                if (!dbProblemRetryFlg) {
        //                    retryPoint = 4;
        //                }
        //            }
        //
        //
        //            if (MHH.isDebug()) {
        //                MHH.debug("<<<<他OPCSMJ発生中ビル初期ロード処理>>>> " + initLoadInfo.getTermId());
        //            }
        //
        //            if (retryPoint <= 4) {
        //                // 他OPCSMJ発生中ビル初期ロード処理
        //                param.setOpcSbtCd(secondOpcSbtCd);
        //                initLoadInfo.setUseSchemaName(secondSchemaName);
        //
        //                context.put(IInitialLoadingDaoUtil.INIT_LOAD_DAO, initPrimeLoadDao);
        //                smjAlarmBillBc = new InitialLoadingBillBC(context);
        //
        //                int smjAlarmSecondBillListCount = smjAlarmSecondBillList.size();
        //                for (int i = 0; i < smjAlarmSecondBillListCount; i++) {
        //                    param.setBillId((String)smjAlarmSecondBillList.get(i));
        //                    context.put(PublisherParameterBO.PUBLISH_PARAM, param);
        //
        //                    smjAlarmBillBc.setBusinessComponentContext(context);
        //                    smjAlarmBillBc.action();
        //
        //                    conn.commit();
        //                }
        //
        //                if (!dbProblemRetryFlg) {
        //                    retryPoint = 5;
        //                }
        //            }
        //
        //            if (smjAlarmPrimeBillList.size() > 0 || smjAlarmSecondBillList.size() > 0) {
        //
        //                IBusinessComponent smjBillDispBc;
        //
        //                if (MHH.isDebug()) {
        //                    MHH.debug("<<<<SMJ発生ビル表示電文送信処理>>>> " + initLoadInfo.getTermId());
        //                }
        //
        //                if (retryPoint <= 5) {
        //
        //                    smjBillDispBc = new InitialLoadingSmjBillDispBC(context);
        //                    smjBillDispBc.action();
        //
        //                    if (!dbProblemRetryFlg) {
        //                        retryPoint = 6;
        //                    }
        //                }
        //            }

        // CWK2-0046SP 修正行
        //            if (!initLoadInfo.isRestLoadRank()) {
                    if (!initLoadInfo.isRestLoadRank() && initLoadInfo.isInitLoadable()) {
                        IBusinessComponent smjAlarmBillBc;

                        if (MHH.isDebug()) {
                            MHH.debug("<<<<自OPCSMJ発生中ビル初期ロード処理>>>> " + initLoadInfo.getTermId());
                        }

                        if (retryPoint <= 3) {
                            // 自OPCSMJ発生中ビル初期ロード処理
                            // III-V1-5-1 修正開始
                            // param.setOpcSbtCd(primeOpcSbtCd);
                            // initLoadInfo.setUseSchemaName(primeSchemaName);
                            if(OpsSbtCdConstants.EAST == opcSbtCd || OpsSbtCdConstants.OTHERS == opcSbtCd) {
                                param.setOpcSbtCd(primeOpcSbtCd);
                                initLoadInfo.setUseSchemaName(primeSchemaName);
                            }else {
                                param.setOpcSbtCd(secondOpcSbtCd);
                                initLoadInfo.setUseSchemaName(secondSchemaName);
                            }
                            // III-V1-5-1 修正終了

                            context.put(IInitialLoadingDaoUtil.INIT_LOAD_DAO, initPrimeLoadDao);
                            smjAlarmBillBc = new InitialLoadingBillBC(context);

                            int smjAlarmPrimeBillListCount = smjAlarmPrimeBillList.size();
                            for (int i = 0; i < smjAlarmPrimeBillListCount; i++) {
                                param.setBillId((String)smjAlarmPrimeBillList.get(i));
                                context.put(PublisherParameterBO.PUBLISH_PARAM, param);

                                smjAlarmBillBc.setBusinessComponentContext(context);
                                smjAlarmBillBc.action();

                                conn.commit();
                            }

                            if (!dbProblemRetryFlg) {
                                retryPoint = 4;
                            }
                        }


                        if (MHH.isDebug()) {
                            MHH.debug("<<<<他OPCSMJ発生中ビル初期ロード処理>>>> " + initLoadInfo.getTermId());
                        }

                        if (retryPoint <= 4) {
                            // III-V1-5-1 修正終了
                            // 他OPCSMJ発生中ビル初期ロード処理
                            // param.setOpcSbtCd(secondOpcSbtCd);
                            // initLoadInfo.setUseSchemaName(secondSchemaName);
                            if(OpsSbtCdConstants.EAST == opcSbtCd || OpsSbtCdConstants.OTHERS == opcSbtCd) {
                                param.setOpcSbtCd(secondOpcSbtCd);
                                initLoadInfo.setUseSchemaName(secondSchemaName);
                            }else {
                                param.setOpcSbtCd(primeOpcSbtCd);
                                initLoadInfo.setUseSchemaName(primeSchemaName);
                            }
                            // III-V1-5-1 修正終了
                            
                            context.put(IInitialLoadingDaoUtil.INIT_LOAD_DAO, initPrimeLoadDao);
                            smjAlarmBillBc = new InitialLoadingBillBC(context);

                            int smjAlarmSecondBillListCount = smjAlarmSecondBillList.size();
                            for (int i = 0; i < smjAlarmSecondBillListCount; i++) {
                                param.setBillId((String)smjAlarmSecondBillList.get(i));
                                context.put(PublisherParameterBO.PUBLISH_PARAM, param);

                                smjAlarmBillBc.setBusinessComponentContext(context);
                                smjAlarmBillBc.action();

                                conn.commit();
                            }

                            if (!dbProblemRetryFlg) {
                                retryPoint = 5;
                            }
                        }

                        if (smjAlarmPrimeBillList.size() > 0 || smjAlarmSecondBillList.size() > 0) {

                            IBusinessComponent smjBillDispBc;

                            if (MHH.isDebug()) {
                                MHH.debug("<<<<SMJ発生ビル表示電文送信処理>>>> " + initLoadInfo.getTermId());
                            }

                            if (retryPoint <= 5) {

                                smjBillDispBc = new InitialLoadingSmjBillDispBC(context);
                                smjBillDispBc.action();

                                if (!dbProblemRetryFlg) {
                                    retryPoint = 6;
                                }
                            }
                        }
                    }
                    //CWK2-0136SI3 修正終了

                    //CWK2-0136SI3 修正開始
        //            IBusinessComponent otherAlarmBillBc;
        //
        //            if (MHH.isDebug()) {
        //                MHH.debug("<<<<自OPCSMJ未発生ビル初期ロード処理>>>> " + initLoadInfo.getTermId());
        //            }
        //
        //            if (retryPoint <= 6) {
        //                // 自OPCSMJ未発生ビル初期ロード処理
        //                param.setOpcSbtCd(primeOpcSbtCd);
        //                initLoadInfo.setUseSchemaName(primeSchemaName);
        //
        //                context.put(IInitialLoadingDaoUtil.INIT_LOAD_DAO, initPrimeLoadDao);
        //                otherAlarmBillBc = new InitialLoadingBillBC(context);
        //
        //                int otherAlarmPrimeBillListCount = otherAlarmPrimeBillList.size();
        //                for (int i = 0; i < otherAlarmPrimeBillListCount; i++) {
        //                    param.setBillId((String)otherAlarmPrimeBillList.get(i));
        //                    context.put(PublisherParameterBO.PUBLISH_PARAM, param);
        //
        //                    otherAlarmBillBc.setBusinessComponentContext(context);
        //                    otherAlarmBillBc.action();
        //
        //                    conn.commit();
        //                }
        //
        //                if (!dbProblemRetryFlg) {
        //                    retryPoint = 7;
        //                }
        //            }
        //
        //
        //            if (MHH.isDebug()) {
        //                MHH.debug("<<<<他OPCSMJ未発生ビル初期ロード処理>>>> " + initLoadInfo.getTermId());
        //            }
        //
        //            if (retryPoint <= 7) {
        //                // 他OPCSMJ未発生ビル初期ロード処理
        //                param.setOpcSbtCd(secondOpcSbtCd);
        //                initLoadInfo.setUseSchemaName(secondSchemaName);
        //
        //                context.put(IInitialLoadingDaoUtil.INIT_LOAD_DAO, initPrimeLoadDao);
        //                otherAlarmBillBc = new InitialLoadingBillBC(context);
        //
        //                int otherAlarmSecondBillListCount = otherAlarmSecondBillList.size();
        //                for (int i = 0; i < otherAlarmSecondBillListCount; i++) {
        //                    param.setBillId((String)otherAlarmSecondBillList.get(i));
        //                    context.put(PublisherParameterBO.PUBLISH_PARAM, param);
        //
        //                    otherAlarmBillBc.setBusinessComponentContext(context);
        //                    otherAlarmBillBc.action();
        //
        //                    conn.commit();
        //                }
        //
        //                if (!dbProblemRetryFlg) {
        //                    retryPoint = 8;
        //                }
        //            }
        //
        //            if (retryPoint <= 8) {
        //                // 多発警報マスク中警報初期ロード処理
        //                IBusinessComponent alarmChatBc = new InitialLoadingAlarmChatBC(context);
        //                alarmChatBc.action();
        //
        //                conn.commit();
        //
        //                if (!dbProblemRetryFlg) {
        //                    retryPoint = 9;
        //                }
        //            }

        // CWK2-0046SP 修正行
        //            if (!initLoadInfo.isFirstLoadRank()) {
                    if (!initLoadInfo.isFirstLoadRank() && initLoadInfo.isInitLoadable()) {

                        IBusinessComponent otherAlarmBillBc;

                        if (MHH.isDebug()) {
                            MHH.debug("<<<<自OPCSMJ未発生ビル初期ロード処理>>>> " + initLoadInfo.getTermId());
                        }

                        if (retryPoint <= 6) {
                            
                            // 自OPCSMJ未発生ビル初期ロード処理
                            // III-V1-5-1 修正開始
                            // param.setOpcSbtCd(primeOpcSbtCd);
                            // initLoadInfo.setUseSchemaName(primeSchemaName);
                            if(OpsSbtCdConstants.EAST == opcSbtCd || OpsSbtCdConstants.OTHERS == opcSbtCd) {
                                param.setOpcSbtCd(primeOpcSbtCd);
                                initLoadInfo.setUseSchemaName(primeSchemaName);
                            }else {
                                param.setOpcSbtCd(secondOpcSbtCd);
                                initLoadInfo.setUseSchemaName(secondSchemaName);
                            }
                            // III-V1-5-1 修正終了
                            
                            context.put(IInitialLoadingDaoUtil.INIT_LOAD_DAO, initPrimeLoadDao);
                            otherAlarmBillBc = new InitialLoadingBillBC(context);

                            int otherAlarmPrimeBillListCount = otherAlarmPrimeBillList.size();
                            for (int i = 0; i < otherAlarmPrimeBillListCount; i++) {
                                param.setBillId((String)otherAlarmPrimeBillList.get(i));
                                context.put(PublisherParameterBO.PUBLISH_PARAM, param);

                                otherAlarmBillBc.setBusinessComponentContext(context);
                                otherAlarmBillBc.action();

                                conn.commit();
                            }

                            if (!dbProblemRetryFlg) {
                                retryPoint = 7;
                            }
                        }


                        if (MHH.isDebug()) {
                            MHH.debug("<<<<他OPCSMJ未発生ビル初期ロード処理>>>> " + initLoadInfo.getTermId());
                        }

                        if (retryPoint <= 7) {
                            // 他OPCSMJ未発生ビル初期ロード処理
                            // III-V1-5-1 修正開始
                            // param.setOpcSbtCd(secondOpcSbtCd);
                            // initLoadInfo.setUseSchemaName(secondSchemaName);
                            if(OpsSbtCdConstants.EAST == opcSbtCd || OpsSbtCdConstants.OTHERS == opcSbtCd) {
                                param.setOpcSbtCd(secondOpcSbtCd);
                                initLoadInfo.setUseSchemaName(secondSchemaName);
                            }else {
                                param.setOpcSbtCd(primeOpcSbtCd);
                                initLoadInfo.setUseSchemaName(primeSchemaName);
                            }
                            // III-V1-5-1 修正終了

                            context.put(IInitialLoadingDaoUtil.INIT_LOAD_DAO, initPrimeLoadDao);
                            otherAlarmBillBc = new InitialLoadingBillBC(context);

                            int otherAlarmSecondBillListCount = otherAlarmSecondBillList.size();
                            for (int i = 0; i < otherAlarmSecondBillListCount; i++) {
                                param.setBillId((String)otherAlarmSecondBillList.get(i));
                                context.put(PublisherParameterBO.PUBLISH_PARAM, param);

                                otherAlarmBillBc.setBusinessComponentContext(context);
                                otherAlarmBillBc.action();

                                conn.commit();
                            }

                            if (!dbProblemRetryFlg) {
                                retryPoint = 8;
                            }
                        }

                        if (retryPoint <= 8) {
                            // 多発警報マスク中警報初期ロード処理
                            IBusinessComponent alarmChatBc = new InitialLoadingAlarmChatBC(context);
                            alarmChatBc.action();

                            conn.commit();

                            if (!dbProblemRetryFlg) {
                                retryPoint = 9;
                            }
                        }
                    }
                    //CWK2-0136SI3 修正終了

                    //CWK2-0136SI3 修正開始
                    //IBusinessComponent alarmKyoyuBc;

                    //if (MHH.isDebug()) {
                    //    MHH.debug("<<<<自OPC共有警報初期ロード処理>>>> " + initLoadInfo.getTermId());
                    //}

                    //if (retryPoint <= 9) {
                        // 自OPC共有警報初期ロード処理
                    //    param.setOpcSbtCd(primeOpcSbtCd);
                    //    initLoadInfo.setUseSchemaName(primeSchemaName);

                    //    context.put(IInitialLoadingDaoUtil.INIT_LOAD_DAO, initPrimeLoadDao);
                    //    alarmKyoyuBc = new InitialLoadingAlarmKyoyuBC(context);

                    //    ArrayList primeBillList = new ArrayList();
                    //    primeBillList.addAll(smjAlarmPrimeBillList);
                    //    primeBillList.addAll(otherAlarmPrimeBillList);

                    //    int primeBillListCount = primeBillList.size();
                    //    for (int i = 0; i < primeBillListCount; i++) {
                    //        param.setBillId((String)primeBillList.get(i));
                    //        context.put(PublisherParameterBO.PUBLISH_PARAM, param);

                    //        alarmKyoyuBc.setBusinessComponentContext(context);
                    //        alarmKyoyuBc.action();

                    //        conn.commit();
                    //    }

                    //    if (!dbProblemRetryFlg) {
                    //        retryPoint = 10;
                    //    }
                    //}


                    //if (MHH.isDebug()) {
                    //    MHH.debug("<<<<他OPC共有警報初期ロード処理>>>> " + initLoadInfo.getTermId());
                    //}

                    //if (retryPoint <= 10) {
                        // 他OPC共有警報初期ロード処理
                    //    param.setOpcSbtCd(secondOpcSbtCd);
                    //    initLoadInfo.setUseSchemaName(secondSchemaName);

                    //    context.put(IInitialLoadingDaoUtil.INIT_LOAD_DAO, initPrimeLoadDao);
                    //    alarmKyoyuBc = new InitialLoadingAlarmKyoyuBC(context);

                    //    ArrayList secondBillList = new ArrayList();
                    //    secondBillList.addAll(smjAlarmSecondBillList);
                    //    secondBillList.addAll(otherAlarmSecondBillList);

                    //    int secondBillListCount = secondBillList.size();
                    //    for (int i = 0; i < secondBillListCount; i++) {
                    //        param.setBillId((String)secondBillList.get(i));
                    //        context.put(PublisherParameterBO.PUBLISH_PARAM, param);

                    //        alarmKyoyuBc.setBusinessComponentContext(context);
                    //        alarmKyoyuBc.action();

                    //        conn.commit();
                    //    }

                    //    if (!dbProblemRetryFlg) {
                    //        retryPoint = 11;
                    //    }
                    //}
                    //CWK2-0136SI3 修正終了

                    //CWK2-0136SI3 修正開始
                    //if (retryPoint <= 11) {

                        // 初期ロード実行終了処理
                    //    IBusinessComponent initLoadEndBc = new InitialLoadingActionEndBC(context);
                    //    initLoadEndBc.action();

                    //    conn.commit();
                    //}
                    if (retryPoint <= 9) {

                        if (initLoadInfo.isFirstLoadRank()) {
                            // 次初期ロードに引き継ぐビル情報を初期ロード管理機能に設定
                            //CWK2-0184SI4 修正開始
                            //setStoredBill(initLoadInfo);
                            setStoredBill(initLoadInfo, initLoadBillInfo);
                            //CWK2-0184SI4 修正終了

                        } else {

                            // 初期ロード実行終了処理
                            IBusinessComponent initLoadEndBc = new InitialLoadingActionEndBC(context);
                            initLoadEndBc.action();

                            // 引継いだビル情報を初期ロード管理機能から削除
                            clearStoredBill(initLoadInfo);

                            conn.commit();

                        }
                    }
                    //CWK2-0136SI3 修正終了

                } catch (SQLException sqlEx) {
                    //CW22-0307 SI追加開始
                    if (conn != null) {
                        try {
                            conn.rollback();

                        } catch (SQLException rbEx) {
                            throw new BusinessComponentException(rbEx.getMessage(), rbEx);
                        }
                    }
                    //CW22-0307 SI追加終了

                    InitialLoadingBO initLoadInfo = (InitialLoadingBO)context.get(InitialLoadingManager.LOAD_BO);

                    //CW22-0307 SI変更開始
                    //// CWK2-0025S後 修正開始
                    ////// 予備端末切替失敗
                    ////if (initLoadInfo.getSpareInfoList().size() > 0) {
                    ////    IBusinessComponent stopSpareChangeBC = new InitialLoadingActionStopSpareChangeBC(context);
                    ////    stopSpareChangeBC.action();
                    ////}
                    //stopSpareChange(initLoadInfo, context);
                    //// CWK2-0025S後 修正終了
                    try {
                        stopSpareChange(initLoadInfo, context);
                    } catch (BusinessComponentException e1) {
                        if (conn != null) {
                            try {
                                conn.rollback();
                            } catch (SQLException rbEx) {
                                throw new BusinessComponentException(rbEx.getMessage(), rbEx);
                            }
                        }
                        throw e1;
                    } catch (EscapeBusinessComponentException e2) {
                        if (conn != null) {
                            try {
                                conn.rollback();
                            } catch (SQLException rbEx) {
                                throw new BusinessComponentException(rbEx.getMessage(), rbEx);
                            }
                        }
                        throw e2;
                    }
                    //CW22-0307 SI変更終了

                    // II－V1－5(mantis598) 削除開始
                    //IBusinessComponent stopBC = new InitialLoadingActionStopBC(context);
                    //stopBC.action();
                    // II－V1－5(mantis598) 削除終了

                    //CWK2-0184SI4 修正開始
        //            //CWK2-0136SI3 修正開始
        //            setStoredBill(initLoadInfo);
        //            //CWK2-0136SI3 修正終了
                    setStoredBill(initLoadInfo, initLoadBillInfo);
                    //CWK2-0184SI4 修正終了

                    //CW22-0307 SI削除開始
                    //if (conn != null) {
                    //    try {
                    //        conn.rollback();
                    //
                    //    } catch (SQLException rbEx) {
                    //        throw new BusinessComponentException(rbEx.getMessage(), rbEx);
                    //    }
                    //}
                    //CW22-0307 SI削除終了
                    throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);

                } catch (BusinessComponentException bcEx) {
                    //CW22-0307 SI追加開始
                    if (conn != null) {
                        try {
                            conn.rollback();

                        } catch (SQLException rbEx) {
                            throw new BusinessComponentException(rbEx.getMessage(), rbEx);
                        }
                    }
                    //CW22-0307 SI追加終了

                    InitialLoadingBO initLoadInfo = (InitialLoadingBO)context.get(InitialLoadingManager.LOAD_BO);

                    //CW22-0307 SI変更開始
                    //// CWK2-0025S後 修正開始
                    ////// 予備端末切替失敗
                    ////if (initLoadInfo.getSpareInfoList().size() > 0) {
                    ////    IBusinessComponent stopSpareChangeBC = new InitialLoadingActionStopSpareChangeBC(context);
                    ////    stopSpareChangeBC.action();
                    ////}
                    //stopSpareChange(initLoadInfo, context);
                    //// CWK2-0025S後 修正終了
                    try {
                        stopSpareChange(initLoadInfo, context);
                    } catch (BusinessComponentException e1) {
                        if (conn != null) {
                            try {
                                conn.rollback();
                            } catch (SQLException rbEx) {
                                throw new BusinessComponentException(rbEx.getMessage(), rbEx);
                            }
                        }
                        throw e1;
                    } catch (EscapeBusinessComponentException e2) {
                        if (conn != null) {
                            try {
                                conn.rollback();
                            } catch (SQLException rbEx) {
                                throw new BusinessComponentException(rbEx.getMessage(), rbEx);
                            }
                        }
                        throw e2;
                    }
                    //CW22-0307 SI変更終了

                    // II－V1－5(mantis598) 削除開始
                    //IBusinessComponent stopBC = new InitialLoadingActionStopBC(context);
                    //stopBC.action();
                    // II－V1－5(mantis598) 削除終了

                    //CWK2-0184SI4 修正開始
        //            //CWK2-0136SI3 修正開始
        //            setStoredBill(initLoadInfo);
        //            //CWK2-0136SI3 修正終了
                    setStoredBill(initLoadInfo, initLoadBillInfo);
                    //CWK2-0184SI4 修正終了


                    //CW22-0307 SI削除開始
                    //if (conn != null) {
                    //    try {
                    //        conn.rollback();
                    //
                    //    } catch (SQLException rbEx) {
                    //        throw new BusinessComponentException(rbEx.getMessage(), rbEx);
                    //    }
                    //}
                    //CW22-0307 SI削除終了
                    throw bcEx;

                } catch (EscapeBusinessComponentException escEx) {
                    //CW22-0307 SI追加開始
                    if (conn != null) {
                        try {
                            conn.rollback();

                        } catch (SQLException rbEx) {
                            throw new BusinessComponentException(rbEx.getMessage(), rbEx);
                        }
                    }
                    //CW22-0307 SI追加終了

                    InitialLoadingBO initLoadInfo = (InitialLoadingBO)context.get(InitialLoadingManager.LOAD_BO);

                    //CW22-0307 SI変更開始
                    //// CWK2-0025S後 修正開始
                    ////// 予備端末切替失敗
                    ////if (initLoadInfo.getSpareInfoList().size() > 0) {
                    ////    IBusinessComponent stopSpareChangeBC = new InitialLoadingActionStopSpareChangeBC(context);
                    ////    stopSpareChangeBC.action();
                    ////}
                    //stopSpareChange(initLoadInfo, context);
                    //// CWK2-0025S後 修正終了
                    try {
                        stopSpareChange(initLoadInfo, context);
                    } catch (BusinessComponentException e1) {
                        if (conn != null) {
                            try {
                                conn.rollback();
                            } catch (SQLException rbEx) {
                                throw new BusinessComponentException(rbEx.getMessage(), rbEx);
                            }
                        }
                        throw e1;
                    } catch (EscapeBusinessComponentException e2) {
                        if (conn != null) {
                            try {
                                conn.rollback();
                            } catch (SQLException rbEx) {
                                throw new BusinessComponentException(rbEx.getMessage(), rbEx);
                            }
                        }
                        throw e2;
                    }
                    //CW22-0307 SI変更終了

                    //CWK2-0184SI4 修正開始
        //            //CWK2-0136SI3 修正開始
        //            setStoredBill(initLoadInfo);
        //            //CWK2-0136SI3 修正終了
                    setStoredBill(initLoadInfo, initLoadBillInfo);
                    //CWK2-0184SI4 修正終了

                    //CW22-0307 SI削除開始
                    //if (conn != null) {
                    //    try {
                    //        conn.rollback();
                    //
                    //    } catch (SQLException rbEx) {
                    //        throw new BusinessComponentException(rbEx.getMessage(), rbEx);
                    //    }
                    //}
                    //CW22-0307 SI削除終了
                    throw escEx;

                } finally {
                    if (conn != null) {
                        try {
                            conn.close();

                        } catch (SQLException closeEx) {
                            writeWarningLog(closeEx);
                        }
                    }
                }

                if (MHH.isDebug()) {
                    MHH.debug(FUNCTION_NAME + " 終了>>>>>>>>");
                }
            }

    //CWK2-0136SI3 修正開始
    /**
     * <p>[概 要] 次初期ロードに引き継ぐビル情報を初期ロード管理機能に設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param initLoadInfo 初期ロードオブジェクト
     * @param initLoadBillInfo 初期ロード対象ビル
     */
    //CWK2-0184SI4 修正開始
    //private void setStoredBill(InitialLoadingBO initLoadInfo) {
    private void setStoredBill(InitialLoadingBO initLoadInfo, InitialLoadingBillBO initLoadBillInfo) {
    //CWK2-0184SI4 修正終了

        String termId = initLoadInfo.getTermId();
        InitialLoadingManager initLoadManager = InitialLoadingManager.getInstance();
        InitialLoadingTermInfo initLoadTermInfo = initLoadManager.getInitialLoadingTermInfo(termId);

        initLoadTermInfo.setStoredBillBO(initLoadBillInfo);

        if (MHH.isDebug()) {
            MHH.debug(termId + "の初期ロードビル情報を初期ロード管理に設定しました。");
        }

    }

    /**
     * <p>[概 要] 引き継いだビル情報を初期ロード管理機能からクリアします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param initLoadInfo 初期ロードオブジェクト
     */
    private void clearStoredBill(InitialLoadingBO initLoadInfo) {

        String termId = initLoadInfo.getTermId();
        InitialLoadingManager initLoadManager = InitialLoadingManager.getInstance();
        InitialLoadingTermInfo initLoadTermInfo = initLoadManager.getInitialLoadingTermInfo(termId);

        initLoadTermInfo.setStoredBillBO(new InitialLoadingBillBO());

        if (MHH.isDebug()) {
            MHH.debug(termId + "の初期ロードビル情報を初期ロード管理からクリアしました。");
        }

    }
    //CWK2-0136SI3 修正終了

    //CWK2-0136SI3 修正終了

    /**
     * <p>[概 要] 予備端末切替失敗処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2006/12/25 CWK2-0025 S後 対応により追加。
     * <p>        2012/02/16 II－V1－5(mantis598) 対応
     * @param initLoadInfo 初期ロード情報
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    public void stopSpareChange(InitialLoadingBO initLoadInfo, BusinessComponentContext context)
            throws BusinessComponentException, EscapeBusinessComponentException {

        DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

        // II－V1－5(mantis598) 変更開始
        //if (initLoadInfo.isFirstLoadRank()) {
        //    context.put(InitialLoadingManager.SMJ_LOAD_NG_FLG, new Boolean(true));
        //}
        context.put(InitialLoadingManager.INIT_LOAD_NG_FLG, new Boolean(true));
        // II－V1－5(mantis598) 変更終了

        if (MHH.isDebug()) {
                MHH.debug("異常初期ロードの優先順位：" + initLoadInfo.getLoadPriority());
        }

        // 予備端末切替失敗
        IBusinessComponent stopSpareChangeBC = new InitialLoadingActionStopSpareChangeBC(context);
        stopSpareChangeBC.action();
        try {
            conn.commit();
        } catch (SQLException rbEx) {
            throw new BusinessComponentException(rbEx.getMessage(), rbEx);
        }
    }

    /**
     * <p>[概 要] 異常ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    private void writeFatalLog(BusinessComponentContext context) {
        FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setMessageId(CONNECTION_TIMEOUT_ERROR);
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] 警告ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e 警告ログの出力原因となった例外
     */
    private void writeWarningLog(Exception e) {
        WarningLogHelper logHelper = new WarningLogHelper();
        logHelper.setException(e);
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setMessageId(RELEASE_ERROR);
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] 情報ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e 例外
     */
    //CWK2-0054FC2 修正開始
    //private void writeErrorLog(Throwable e) {
    private void writeInformationLog(Throwable e) {
    //CWK2-0054FC2 修正終了
//        ErrorLogHelper logHelper = new ErrorLogHelper();
//        logHelper.setException(e);
        if (MHH.isDebug()) {
            MHH.debug("初期ロード実行機能トランザクション開始時、BusinessComponentException発生");
        }
        InformationLogHelper logHelper = new InformationLogHelper();
        //CWK2-0054FC2 修正終了
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setMessageId(INIT_LOAD_ERROR);
        logHelper.writeLog();
    }
}

/*
 * $Log$
 */
