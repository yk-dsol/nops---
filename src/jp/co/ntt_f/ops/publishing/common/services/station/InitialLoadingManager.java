package jp.co.ntt_f.ops.publishing.common.services.station;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
// CWIII-0944 追加行
import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
import jp.co.ntt_f.ops.base.util.db.ISelectDataAccessObject;
// CWIII-0944 追加行
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
//CWK2-0053FC2 修正開始
//import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
//CWK2-0053FC2 修正終了
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
// CWIII-0944 追加行
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.common.bizcomponent.updatepublishinginfo.TerminalBO;
import jp.co.ntt_f.ops.common.constants.KansiFlagConstants;
//CWK2-0051FC2 追加行
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
// CWIII-0944 追加行
import jp.co.ntt_f.ops.common.constants.OpsSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.UserDivCdConstants;
import jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.initialloadingaction.InitialLoadingActionBT;
import jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.initialloadingaction.InitialLoadingBO;
//CWK2-0136SI3 修正開始
import jp.co.ntt_f.ops.publishing.common.constants.InitialLoadingPriorityConstants;
//CWK2-0136SI3 修正終了
import jp.co.ntt_f.ops.publishing.common.constants.InitialLoadingModeConstants;
import jp.co.ntt_f.ops.publishing.common.constants.PublishingFunctionNameConstants;
import jp.co.ntt_f.ops.publishing.common.services.db.SelectFirstLoadTerminalDAO;
import jp.co.ntt_f.ops.publishing.common.services.db.SelectKeihoSMJDAO;
import jp.co.ntt_f.ops.publishing.common.services.db.SelectTermNoLockDAO;
// CWIII-0944 削除開始
////CWK2-0136SI3 修正開始
//import jp.co.ntt_f.ops.publishing.common.services.util.PublishingUtil;
////CWK2-0136SI3 修正終了
// CWIII-0944 削除終了
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 初期ロード管理機能クラスです。</p>
 * <p>[詳 細] 初期ロード実行機能のスレッドプールへの追加を管理します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>[履 歴] 2006/02/27 CWK2-0136 SI3 対応。
 * <p>        2006/05/15 CWK2-0184 SI4 対応。
 *            2006/08/07 CWK2-0051 FC2 対応。
 *            2006/08/07 CWK2-0053 FC2 対応。
 *            2006/12/13 CWK2-0025 S後 対応。</p>
 * <p>[履 歴] 2011/7/15 システム正常性監視強化 変更
 *            2011/8/26 システム正常性監視強化 SIバグ修正
 *            2012/02/16 II－V1－5(mantis598)変更。</p>
 * <p>[履 歴] 2017/06/09 III-V1-5-1 変更</p>
 * <p>[履 歴] 2018/06/25 CWIII-0944 修正</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.15 $</p>
 * @author 笹本 雅也
 * @author 2006/02/27 大藪 有理 CWK2-0136 SI3 バグ修正
 * @author 2006/05/15 戸谷 孝太郎 CWK2-0184 SI4 バグ修正
 * @author 2006/08/07 上間 祐芳 CWK2-0051 FC2 メッセージ種別修正
 * @author 2006/08/07 上間 祐芳 CWK2-0053 FC2 メッセージ種別修正
 * @author 2006/12/13 野崎 啓史 CWK2-0025 S後 故障対応
 * @author 2011/7/15 東川佳弘 システム正常性監視強化 変更
 * @author 2011/8/26 東川佳弘 システム正常性監視強化 SIバグ修正
 * @author 2012/02/16 山田 直樹 II－V1－5(mantis598)変更
 * @author 2017/06/09 田頭 翼 III-V1-5-1 変更
 * @author 2018/06/25 陳 ろ CWIII-0944 修正
 */
public final class InitialLoadingManager {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: InitialLoadingManager.java,v 1.15 2017/06/26 04:53:29 t.tagashira Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(InitialLoadingManager.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = PublishingFunctionNameConstants.LOADER_MANAGER;

    // CWIII-0944 追加開始
    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージ ID です。
     */
    private static final String RELEASE_ERROR = "LZ00110";
    // CWIII-0944 追加終了

    /**
     * このクラスの唯一のインスタンスです。
     */
    private static final InitialLoadingManager instance = new InitialLoadingManager();

    /**
     * 初期ロード情報格納オブジェクトのキーです。
     */
    public static final String LOAD_BO = "LOAD_BO";

    /**
     * 初期ロード管理用マップです。
     */
    private Map loadingManagerMap = Collections.synchronizedMap(new HashMap());

    /**
     * 初期ロード中スレッド数です。
     */
    //CWK2-0136SI3 修正開始
    //private int duringLoadNum;
    private int duringLoadNum = 0;
    //CWK2-0136SI3 修正終了

    // II－V1－5(mantis598) 更新開始
    //// CWK2-0025S後 追加開始
    ///**
    // * SMJ初期ロード異常フラグオブジェクトのキーです。
    // */
    //public static final String SMJ_LOAD_NG_FLG = "SMJ_LOAD_NG_FLG";
    //// CWK2-0025S後 追加終了
    /**
     * 初期ロード処理異常フラグオブジェクトのキーです。
     */
    public static final String INIT_LOAD_NG_FLG = "INIT_LOAD_NG_FLG";
    // II－V1－5(mantis598) 更新終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private InitialLoadingManager() {
    }

    /**
     * <p>[概 要] このクラスのインスタンスを返します。</p>
     * <p>[詳 細] このクラスのインスタンスはこのメソッドでのみ取得可能です。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このクラスのインスタンス
     */
    public static InitialLoadingManager getInstance() {
        return instance;
    }

    /**
     * <p>[概 要] 初期ロード管理機能を初期化します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void init() {
        duringLoadNum = 0;
    }

    /**
     * <p>[概 要] 初期ロード管理マップに対して端末管理IDを追加します。</p>
     * <p>[詳 細] 未登録の端末の場合のみ、マップに追加します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param keytermid 処理対象端末管理ID
     * @return 未登録の端末の場合はtrue、そうでない場合はfalse
     */
    //CWK2-0136SI3 修正開始
    //public void addTermId(String keytermid) {
    public boolean addTermId(String keytermid) {
    //CWK2-0136SI3 修正終了

        if (!loadingManagerMap.containsKey(keytermid)) {
            if (MHH.isDebug()) {
                MHH.debug("端末[" + keytermid + "]を初期ロード管理機能に登録しました。");
            }
            InitialLoadingTermInfo info = new InitialLoadingTermInfo();
            info.setTermId(keytermid);
            loadingManagerMap.put(keytermid, info);

            //CWK2-0136SI3 修正開始
            return true;
            //CWK2-0136SI3 修正終了
        }

        //CWK2-0136SI3 修正開始
        return false;
        //CWK2-0136SI3 修正終了
    }

    /**
     * <p>[概 要] 初期ロード管理マップに登録してある初期ロード端末情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param keyTermId 処理対象端末管理ID
     * @return 初期ロード端末情報
     */
    public InitialLoadingTermInfo getInitialLoadingTermInfo(String keyTermId) {
        return (InitialLoadingTermInfo)loadingManagerMap.get(keyTermId);
    }

    /**
     * <p>[概 要] 初期ロード管理マップに登録してある端末管理IDを削除します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param keyTermId 処理対象端末管理ID
     */
    public void removeTermId(String keyTermId) {

        // 初期ロード管理用マップをロック
        synchronized (loadingManagerMap) {

            if (MHH.isDebug()) {
                MHH.debug("端末[" + keyTermId + "]を初期ロード管理機能から削除しました。");
            }
            loadingManagerMap.remove(keyTermId);

        }
    }

    /**
     * <p>[概 要] 初期ロード管理用マップと初期ロード中スレッド数をクリアします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void clear() {
        loadingManagerMap.clear();
        duringLoadNum = 0;
    }

    /**
     * <p>[概 要] 初期ロードスレッドプールへの要求の追加を行います。</p>
     * <p>[詳 細] 端末の優先度に応じ、スレッドプールに空きがある場合は、要求をスレッドプールに追加します。
     *            スレッドプールに空きがない場合は、要求を初期ロード端末情報に格納し、待機させます。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    public void startInitialLoading(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        // 初期ロード対象端末の初期ロード要求リストを取得
        InitialLoadingBO bo = (InitialLoadingBO)context.get(LOAD_BO);
        String termId = bo.getTermId();

        if (MHH.isDebug()) {
            MHH.debug("初期ロード追加処理を開始します。端末管理ID：" + termId + ", 初期ロードモード= " + bo.getLoadMode());
        }

        // 初期ロード管理用マップをロック
        synchronized (loadingManagerMap) {

            InitialLoadingTermInfo info = (InitialLoadingTermInfo)loadingManagerMap.get(termId);

            if (info == null) {
                //CWK2-0053FC2 修正開始
//                ErrorLogHelper logHelper = new ErrorLogHelper();
                if (MHH.isDebug()) {
                    MHH.debug("初期ロード追加処理開始時、初期ロード端末情報取得失敗");
                }
                InformationLogHelper logHelper = new InformationLogHelper();
                //CWK2-0053FC2 修正終了
                logHelper.setExecutorName(FUNCTION_NAME);
                logHelper.setMessageId("LB03003");
                logHelper.setMessageValues(new String[]{bo.getTermId()});
                logHelper.writeLog();

                throw new EscapeBusinessComponentException();
            }

            // 初期ロードモードが予備端末切替の場合は、予備端末切替情報を初期ロード端末情報に格納します
            if (bo.getLoadMode().equals(InitialLoadingModeConstants.SPARE)) {

                InitialLoadingBO spareInfo = new InitialLoadingBO();
                spareInfo.setTermId(bo.getTermId());
                spareInfo.setTroubleIpAddress(bo.getTroubleIpAddress());
                spareInfo.setTroubleTermId(bo.getTroubleTermId());
                spareInfo.setTroubleTermNm(bo.getTroubleTermNm());
                spareInfo.setTroubleUserkbnCd(bo.getTroubleUserkbnCd());

                info.addSpareInfo(spareInfo);
                if (MHH.isDebug()) {
                    MHH.debug("端末管理ID：" + termId + "に対して" + spareInfo.getTroubleIpAddress() + "の予備端末切替情報を追加しました");
                }
            }

            // 初期ロードモードがデータ反映の場合は、データ反映ビル情報を初期ロード端末情報に格納します
            if (bo.getLoadMode().equals(InitialLoadingModeConstants.DATA_REFLECT)) {

                List dataRefBuildList = bo.getDataRefBuildList();
                info.addDataRefBuildList(dataRefBuildList);

                if (MHH.isDebug()) {
                    MHH.debug("端末管理ID：" + termId + "に対して" + dataRefBuildList.size() + "件のデータ反映ビル情報を追加しました");
                }
            }

            // 要求を追加可能な場合は、端末ごとの初期ロード要求キューに要求を追加します
            if (info.isPossibleAddRequest()) {

                info.addReqLoad(bo);
                if (MHH.isDebug()) {
                    MHH.debug("端末管理ID：" + termId + "に要求を新たに追加しました");
                }

                // 優先度に応じたスレッド数に空きが有る場合は、スレッドプールに要求を追加します
                if (!info.getDuringLoadFlag() && checkInitialLoading(context)) {

                    // 端末が当配信サーバに接続されているか確認します
                    AlarmPublisherManager publisherManager = AlarmPublisherManager.getInstance();
                    if (publisherManager.containsKey(termId)) {

                        if (MHH.isDebug()) {
                            MHH.debug("端末[" + termId + "]を初期ロードスレッドプールに追加");
                        }

                        //CWK2-0136SI3 修正開始
                        // 予備端末情報をまとめて引き渡します
                        //bo.setSpareInfoList(new ArrayList(info.getSpareInfo()));
                        //info.clearSpareInfo();

                        // データ反映ビル情報をまとめて引き渡します
                        //bo.setDataRefBuildList(new ArrayList(info.getDataRefBuildList()));
                        //info.clearDataRefBuildList();
                        setStoredInfo(bo, info);
                        //CWK2-0136SI3 修正終了

                        info.setDuringLoadFlag(true);
                        duringLoadNum++;

                        BusinessComponentContext threadcon = new BusinessComponentContext();
                        threadcon.put(LOAD_BO, bo);

                        InitialLoadingActionBT threadBT = new InitialLoadingActionBT(threadcon);
                        ThreadPoolManager poolManager = ThreadPoolManager.getInstance();

                        // スレッドプールに要求を追加
                        try {
                            poolManager.putLoaderThread(threadBT);
                        // スレッドプールそのものでエラーが発生した場合は、再試行します
                        } catch (EscapeBusinessComponentException escEx) {
                            if (MHH.isDebug()) {
                                MHH.debug("端末[" + termId + "]の初期ロード失敗(続行有)");
                            }
                            info.removeFirstReqLoad();
                            info.setDuringLoadFlag(false);
                            duringLoadNum--;
                            startInitialLoading(context);
                        }

                    // 要求端末がすでに当配信サーバから切断されている場合は、初期ロード管理機能から削除します
                    } else {
                        removeTermId(termId);
                    }
                }
            } else {
                if (MHH.isDebug()) {
                    MHH.debug("端末管理ID：" + termId + "は初期ロード中か、既に要求が存在するため、要求を追加しませんでした。");
                }
            }
            // CWIII-0944 追加行
            // 初期ロード要求中の端末に関する情報をログ出力する
            writeMapInfoLog();
        }

        if (MHH.isDebug()) {
            MHH.debug("初期ロード追加処理を終了します。端末管理ID：" + termId + ", 初期ロードモード= " + bo.getInitLoadKbnCd());
        }

    }

    /**
     * <p>[概 要] 初期ロード実行の終了処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    public void endInitialLoading(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        // 初期ロード対象端末の初期ロード要求リストを取得
        InitialLoadingBO bo = (InitialLoadingBO)context.get(LOAD_BO);
        String termId = bo.getTermId();
        AlarmPublisherManager publisherManager = AlarmPublisherManager.getInstance();

        if (MHH.isDebug()) {
            MHH.debug("端末管理ID：" + termId + "の初期ロードが終了しました。次初期ロード端末検索処理を開始します。");
        }

         // 初期ロード管理用マップをロック
        synchronized (loadingManagerMap) {

            duringLoadNum--;
            InitialLoadingTermInfo info = (InitialLoadingTermInfo)loadingManagerMap.get(bo.getTermId());

            if (info == null) {
                //CWK2-0053FC2 修正開始
//                ErrorLogHelper logHelper = new ErrorLogHelper();
                if (MHH.isDebug()) {
                    MHH.debug("初期ロード追加処理終了時、次初期ロード端末情報取得失敗");
                }
                InformationLogHelper logHelper = new InformationLogHelper();
                //CWK2-0053FC2 修正終了
                logHelper.setExecutorName(FUNCTION_NAME);
                logHelper.setMessageId("LB03003");
                logHelper.setMessageValues(new String[]{bo.getTermId()});
                logHelper.writeLog();

                throw new EscapeBusinessComponentException();
            }

            info.removeFirstReqLoad();
            info.setDuringLoadFlag(false);

            // II－V1－5(mantis598) 更新開始
            ////CWK2-0136SI3 修正開始
            //// CWK2-0025S後 修正開始
            //////最優先ロードが終了した場合、SMJ未発生ビルロード要求を追加可能であれば追加する
            ////if (bo.isFirstLoadRank()) {
            ////最優先ロードが終了し、SMJ初期ロード異常でない場合、SMJ未発生ビルロード要求を追加可能であれば追加する
            //Boolean smjLoadNgFlg = (Boolean)context.get(SMJ_LOAD_NG_FLG);
            //if (MHH.isDebug()) {
            //    MHH.debug("取得SMJ初期ロード異常フラグ：" + smjLoadNgFlg);
            //}
            //if ((smjLoadNgFlg == null || !smjLoadNgFlg.booleanValue())
            //        && bo.isFirstLoadRank()) {
            //// CWK2-0025S後 修正終了

            //    if (info.isPossibleAddRequest()) {

            //        InitialLoadingBO restInitLoadBO = new InitialLoadingBO();
            //        restInitLoadBO.setLoadMode(bo.getLoadMode());
            //        restInitLoadBO.setTermId(bo.getTermId());
            //        restInitLoadBO.setUserkbnCd(bo.getUserkbnCd());
            //        restInitLoadBO.setLoadPriority(InitialLoadingPriorityConstants.REST_FIRST_PRIORITY);
            //        info.addReqLoad(restInitLoadBO);

            //        if (MHH.isDebug()) {
            //            MHH.debug("端末管理ID：" + termId + "SMJ未発生ビルロード要求を追加しました。");
            //        }

            //    }
            //}
            ////CWK2-0136SI3 修正終了

            //// CWK2-0025S後 追加行
            //context.put(SMJ_LOAD_NG_FLG, null);
            Boolean initLoadNgFlg = (Boolean)context.get(INIT_LOAD_NG_FLG);
            if (initLoadNgFlg == null) {
                initLoadNgFlg = new Boolean(false);
            }
            if (MHH.isDebug()) {
                MHH.debug("初期ロード処理異常フラグ：" + initLoadNgFlg);
            }

            // 初期ロード処理が異常、または初期ロード優先度が最優先の端末の場合
            // キューに端末情報を追加する。
            if (initLoadNgFlg.booleanValue() || bo.isFirstLoadRank()) {
                if (info.isPossibleAddRequest()) {
                    InitialLoadingBO restInitLoadBO = new InitialLoadingBO();
                    restInitLoadBO.setLoadMode(bo.getLoadMode());
                    restInitLoadBO.setTermId(bo.getTermId());
                    restInitLoadBO.setUserkbnCd(bo.getUserkbnCd());

                    // 初期ロード優先度が最優先の端末の場合
                    if (bo.isFirstLoadRank() && !initLoadNgFlg.booleanValue()) {
                        restInitLoadBO.setLoadPriority(InitialLoadingPriorityConstants.REST_FIRST_PRIORITY);
                    } else {
                        restInitLoadBO.setLoadPriority(bo.getLoadPriority());
                    }

                    info.addReqLoad(restInitLoadBO);

                    if (MHH.isDebug()) {
                        MHH.debug("端末管理ID：" + termId + "が異常となったため、再度要求を追加しました。");
                    }
                }
            }

            context.put(INIT_LOAD_NG_FLG, null);
            // II－V1－5(mantis598) 更新終了

            // 要求端末がすでに当配信サーバから切断されている場合は、初期ロード管理機能から削除します
            if (!publisherManager.containsKey(termId)) {
                removeTermId(termId);
            }
        }
    }

    /**
     * <p>[概 要] 次に初期ロードを実行する端末を検索し、初期ロードスレッドプールに要求を追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    public void nextInitialLoading(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        // 初期ロード管理用マップをロック
        synchronized (loadingManagerMap) {

            // 次に初期ロードする端末を検索
            AlarmPublisherManager publisherManager = AlarmPublisherManager.getInstance();
            Iterator ite = loadingManagerMap.values().iterator();
            InitialLoadingTermInfo info = null;
            TerminalBO paramBO = new TerminalBO();
            TerminalBO termBO = null;
            String termId = null;
            boolean loadFlag = false;
            //CWK2-0136SI3 修正開始
            InitialLoadingBO bo = null;
            //CWK2-0136SI3 修正終了

            // CWIII-0944 修正開始
            //// コネクションの取得
            //DBConnection conn = (DBConnection)context.get(IBusinessComponent.DB_CONNECTION_KEY);
            DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();
            DBConnection conn = null;
            // CWIII-0944 修正終了

            // CWIII-0944 修正開始
            //// 最優先の初期ロードが待機しているか検索します
            //termBO = getFirstPriorityTerminal(conn);
            try {
                // コネクションの取得
                conn = dscProxy.getDBConnection(OpsSbtCdConstants.EAST);

                if (conn == null) {
                    FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
                    logHelper.setExecutorName(FUNCTION_NAME);
                    logHelper.setMessageId("LZ00112");
                    logHelper.writeLog();
                    throw new BusinessComponentException("LZ00112");
                }

                // 最優先の初期ロードが待機しているか検索します
                termBO = getFirstPriorityTerminal(conn);
            } catch (SQLException sqlEx) {
                throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
            } finally {
                if (conn != null) {
                    try {
                        conn.close();
                    } catch (SQLException closeEx) {
                        writeWarningLog(closeEx);
                    }
                }
            }
            // CWIII-0944 修正終了

            if (termBO != null) {
                if (MHH.isDebug()) {
                    MHH.debug("最優先初期ロード端末は" + termBO.getTermId() + "です");
                }
                info = (InitialLoadingTermInfo)loadingManagerMap.get(termBO.getTermId());
                //CWK2-0136SI3 修正開始
                bo = info.getFirstReqLoad();
                bo.setLoadPriority(InitialLoadingPriorityConstants.FIRST_PRIORITY);
                //CWK2-0136SI3 修正終了
                loadFlag = true;
            }

            // 第二優先の初期ロードが待機しているか検索します
            if (!loadFlag) {

                ite = loadingManagerMap.values().iterator();

                while (ite.hasNext()) {

                    info = (InitialLoadingTermInfo)ite.next();

                    // 初期ロード待ちの要求が存在し、初期ロード実行中でない場合は、次に実行する候補とします
                    if (!info.getDuringLoadFlag() && info.getReqLoadListSize() > 0) {

                        // 端末情報取得
                        if (publisherManager.containsKey(info.getTermId())) {
                            paramBO.setTermId(info.getTermId());
                            // CWK2-0051FC2 修正開始
//                            paramBO.setTermSbt(publisherManager.getUserkbnCd(info.getTermId()));
                            int userKbnCd = publisherManager.getUserkbnCd(info.getTermId());
                            if (userKbnCd == NullValueConstants.INT_NULL) {
                                if (MHH.isDebug()) {
                                    MHH.debug("第二優先の初期ロード対象端末検索時、ユーザ区分CD取得失敗");
                                }
                                continue;
                            }
                            paramBO.setTermSbt(userKbnCd);
                            // CWK2-0051FC2 修正終了

                            // CWIII-0944 修正開始
                            //termBO = selectTermInfo(conn, paramBO);
                            int opcSbtCd = publisherManager.getOpcSbtCd(info.getTermId());
                            // 取得した東西OPC識別CDが予想外の値の場合
                            if (!(opcSbtCd == OpsSbtCdConstants.EAST
                                    | opcSbtCd == OpsSbtCdConstants.WEST
                                    | opcSbtCd == OpsSbtCdConstants.OTHERS)) {
                                MHH.debug("東西OPC識別CDは" + opcSbtCd);
                                MHH.debug("第二優先の初期ロード対象端末検索時、東西OPC識別CD取得失敗");
                                continue;
                            }

                            MHH.debug("第二優先の初期ロード検索対象端末：" + info.getTermId()
                                    + " ,東西OPC識別CD：" + opcSbtCd);

                            try {
                                if (opcSbtCd == OpsSbtCdConstants.OTHERS) {
                                    // 全国端末の場合
                                    conn = dscProxy
                                            .getDBConnection(OpsSbtCdConstants.EAST);
                                } else {
                                    // 全国端末以外の場合
                                    conn = dscProxy.getDBConnection(opcSbtCd);
                                }

                                if (conn == null) {
                                    FatalErrorLogHelper logHelper =
                                            new FatalErrorLogHelper();
                                    logHelper.setExecutorName(FUNCTION_NAME);
                                    logHelper.setMessageId("LZ00112");
                                    logHelper.writeLog();
                                    throw new BusinessComponentException("LZ00112");
                                }

                                termBO = selectTermInfo(conn, paramBO);
                            } catch (SQLException sqlEx) {
                                throw new BusinessComponentException(sqlEx.getMessage(),
                                        sqlEx);
                            } finally {
                                if (conn != null) {
                                    try {
                                        conn.close();
                                    } catch (SQLException closeEx) {
                                        writeWarningLog(closeEx);
                                    }
                                }
                            }
                            // CWIII-0944 修正終了

                            //CWK2-0136SI3 修正開始
                            //if (isSecondPriority(termBO)) {
                            bo = info.getFirstReqLoad();

                            if ((bo.isLoadRankEstimated() && bo.isRestLoadRank()) || isSecondPriority(termBO, bo)) {
                            //CWK2-0136SI3 修正終了
                                loadFlag = true;
                                if (MHH.isDebug()) {
                                    MHH.debug("端末管理ID：" + info.getTermId() + "の第二優先初期ロードを次に実行します。");
                                }
                                break;
                            }
                        } else {
                            removeTermId(termId);
                            continue;
                        }
                    }
                }
            }

            // 第三優先の初期ロードが待機しているか検索します
            if (!loadFlag) {

                ite = loadingManagerMap.values().iterator();

                while (ite.hasNext()) {

                    info = (InitialLoadingTermInfo)ite.next();

                    // 初期ロード待ちの要求が存在し、初期ロード実行中でない場合は、次に実行する候補とします
                    if (!info.getDuringLoadFlag() && info.getReqLoadListSize() > 0) {

                        // 端末情報取得
                        if (publisherManager.containsKey(info.getTermId())) {
                            paramBO.setTermId(info.getTermId());
                            // CWK2-0051FC2 修正開始
//                            paramBO.setTermSbt(publisherManager.getUserkbnCd(info.getTermId()));
                            int userKbnCd = publisherManager.getUserkbnCd(info.getTermId());
                            if (userKbnCd == NullValueConstants.INT_NULL) {
                                if (MHH.isDebug()) {
                                    MHH.debug("第三優先の初期ロード対象端末検索時、ユーザ区分CD取得失敗");
                                }
                                continue;
                            }
                            paramBO.setTermSbt(userKbnCd);
                            // CWK2-0051FC2 修正終了

                            // CWIII-0944 修正開始
                            //termBO = selectTermInfo(conn, paramBO);
                            int opcSbtCd = publisherManager.getOpcSbtCd(info.getTermId());
                            // 取得した東西OPC識別CDが予想外の値の場合
                            if (!(opcSbtCd == OpsSbtCdConstants.EAST
                                    | opcSbtCd == OpsSbtCdConstants.WEST
                                    | opcSbtCd == OpsSbtCdConstants.OTHERS)) {
                                MHH.debug("東西OPC識別CDは" + opcSbtCd);
                                MHH.debug("第三優先の初期ロード対象端末検索時、東西OPC識別CD取得失敗");
                                continue;
                            }

                            MHH.debug("第三優先の初期ロード検索対象端末：" + info.getTermId()
                                    + " ,東西OPC識別CD：" + opcSbtCd);

                            try {
                                if (opcSbtCd == OpsSbtCdConstants.OTHERS) {
                                    // 全国端末の場合
                                    conn = dscProxy
                                            .getDBConnection(OpsSbtCdConstants.EAST);
                                } else {
                                    // 全国端末以外の場合
                                    conn = dscProxy.getDBConnection(opcSbtCd);
                                }

                                if (conn == null) {
                                    FatalErrorLogHelper logHelper =
                                            new FatalErrorLogHelper();
                                    logHelper.setExecutorName(FUNCTION_NAME);
                                    logHelper.setMessageId("LZ00112");
                                    logHelper.writeLog();
                                    throw new BusinessComponentException("LZ00112");
                                }

                                termBO = selectTermInfo(conn, paramBO);
                            } catch (SQLException sqlEx) {
                                throw new BusinessComponentException(sqlEx.getMessage(),
                                        sqlEx);
                            } finally {
                                if (conn != null) {
                                    try {
                                        conn.close();
                                    } catch (SQLException closeEx) {
                                        writeWarningLog(closeEx);
                                    }
                                }
                            }
                            // CWIII-0944 修正終了

                            //CWK2-0136SI3 修正開始
                            //if (isThirdPriority(termBO)) {
                            bo = info.getFirstReqLoad();

                            if (isThirdPriority(termBO, bo)) {
                            //CWK2-0136SI3 修正終了
                                loadFlag = true;
                                if (MHH.isDebug()) {
                                   MHH.debug("端末管理ID：" + info.getTermId() + "の第三初期ロードを次に実行します。");
                                }
                                break;
                            }
                        } else {
                            removeTermId(termId);
                            continue;
                        }
                    }
                }
            }

            // 最低優先の初期ロードが待機しているか検索します
            if (!loadFlag) {

                ite = loadingManagerMap.values().iterator();

                while (ite.hasNext()) {

                    info = (InitialLoadingTermInfo)ite.next();

                    // 初期ロード待ちの要求が存在し、初期ロード実行中でない場合は、次に実行する候補とします
                    if (!info.getDuringLoadFlag() && info.getReqLoadListSize() > 0) {

                        // 端末情報設定
                        if (publisherManager.containsKey(info.getTermId())) {
                            termBO.setTermId(info.getTermId());
                            // CWK2-0051FC2 修正開始
//                            termBO.setTermSbt(publisherManager.getUserkbnCd(info.getTermId()));
                            int userKbnCd = publisherManager.getUserkbnCd(info.getTermId());
                            if (userKbnCd == NullValueConstants.INT_NULL) {
                                if (MHH.isDebug()) {
                                    MHH.debug("最低優先の初期ロード対象端末検索時、ユーザ区分CD取得失敗");
                                }
                                continue;
                            }
                            paramBO.setTermSbt(userKbnCd);
                            // CWK2-0051FC2 修正終了

                            //CWK2-0136SI3 修正開始
                            //if (isLowestPriority(termBO)) {
                            bo = info.getFirstReqLoad();

                            if (isLowestPriority(termBO, bo)) {
                            //CWK2-0136SI3 修正終了
                                loadFlag = true;
                                if (MHH.isDebug()) {
                                    MHH.debug("端末管理ID：" + info.getTermId() + "の最低優先初期ロードを次に実行します。");
                                }
                                break;
                            }
                        } else {
                            removeTermId(termId);
                            continue;
                        }
                    }
                }
            }

            if (loadFlag) {

                termId = info.getTermId();

                if (publisherManager.containsKey(termId)) {

                    if (MHH.isDebug()) {
                        MHH.debug("端末[" + termId + "]を初期ロードスレッドプールに追加");
                    }
                    // 端末情報を引き渡します
                    //CWK2-0136SI3 修正開始
                    //InitialLoadingBO bo = info.getFirstReqLoad();

                    // 予備端末切替情報をまとめて引き渡します
                    //bo.setSpareInfoList(new ArrayList(info.getSpareInfo()));
                    //info.clearSpareInfo();

                    // データ反映ビル情報をまとめて引き渡します
                    //bo.setDataRefBuildList(new ArrayList(info.getDataRefBuildList()));
                    //info.clearDataRefBuildList();
                    setStoredInfo(bo, info);
                    //CWK2-0136SI3 修正終了

                    info.setDuringLoadFlag(true);
                    duringLoadNum++;

                    //CWK2-0184SI4 修正開始
//                    context.put(LOAD_BO, bo);
//                    InitialLoadingActionBT threadBT = new InitialLoadingActionBT(newContext);
                    BusinessComponentContext newContext = new BusinessComponentContext();
                    newContext.put(LOAD_BO, bo);

                    InitialLoadingActionBT threadBT = new InitialLoadingActionBT(newContext);
                    //CWK2-0184SI4 修正終了

                    ThreadPoolManager poolManager = ThreadPoolManager.getInstance();

                    try {
                        poolManager.putLoaderThread(threadBT);
                    } catch (EscapeBusinessComponentException escEx) {

                        if (MHH.isDebug()) {
                            MHH.debug("端末[" + termId + "]の初期ロード失敗(続行有)");
                        }
                        info.removeFirstReqLoad();
                        info.setDuringLoadFlag(false);
                        duringLoadNum--;
                        endInitialLoading(context);

                    }
                } else {
                    removeTermId(termId);
                    nextInitialLoading(context);
                }
            } else {
                if (MHH.isDebug()) {
                    MHH.debug("初期ロード実行可能な端末がありませんでした。");
                }
            }
            if (MHH.isDebug()) {
                MHH.debug("次初期ロード端末検索処理を終了します。");
            }
            // CWIII-0944 追加行
            // 初期ロード要求中の端末に関する情報をログ出力する
            writeMapInfoLog();
        }
    }

    /**
     * <p>[概 要] 初期ロード実行スレッドに関する情報を取得します。</p>
     * <p>[詳 細] 取得フォーマットは以下の通りです。
     * <pre>waitingLoadNum=2,waitingLoadTerms=|id1|id2|</pre>
     * waitingLoadNum は、初期ロード待ち中の端末数です。
     * waitingLoadTerms は、初期ロード待ち中の端末管理ＩＤ一覧です。
     * </p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2011/7/15 システム正常性監視強化 追加
     *            2011/8/26 システム正常性監視強化 SIバグ修正</p>
     * @return 初期ロード実行スレッドに関する情報
     */
    public String getThreadInfo() {
        String ret = null;
        // 初期ロード管理用マップをロック
        synchronized (loadingManagerMap) {
            // システム正常性監視強化 SI修正開始
            // StringBuffer sb = new StringBuffer();
            // int waitingLoadNum = loadingManagerMap.size() - duringLoadNum;
            // sb.append("waitingLoadNum=").append(waitingLoadNum);
            // sb.append(",waitingLoadTerms=|");
            // Iterator it = loadingManagerMap.values().iterator();
            // while (it.hasNext()) {
            //     InitialLoadingTermInfo info = (InitialLoadingTermInfo)it.next();
            //     if (!info.getDuringLoadFlag()) {
            //         sb.append(info.getTermId()).append('|');
            //     }
            // }
            StringBuffer waitingLoadTerms = new StringBuffer();
            waitingLoadTerms.append("waitingLoadTerms=|");
            Iterator it = loadingManagerMap.values().iterator();
            int waitingLoadNum = 0;
            while (it.hasNext()) {
                InitialLoadingTermInfo info = (InitialLoadingTermInfo)it.next();
                if (!info.getDuringLoadFlag() && info.getReqLoadListSize() > 0) {
                    waitingLoadNum++;
                    waitingLoadTerms.append(info.getTermId()).append('|');
                }
            }
            StringBuffer sb = new StringBuffer();
            sb.append("waitingLoadNum=").append(waitingLoadNum).append(',');
            sb.append(waitingLoadTerms.toString());
            // システム正常性監視強化 SI修正終了
            ret = sb.toString();
        }
        return ret;
    }

    /**
     * <p>[概 要] 初期ロード要求端末の情報を端末管理エンティティから取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn ＤＢコネクション
     * @param bo 端末情報ビジネスオブジェクト
     * @return 端末管理エンティティから取得した端末情報
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    private TerminalBO selectTermInfo(DBConnection conn, TerminalBO bo)
        throws BusinessComponentException, EscapeBusinessComponentException {

        List resultList = null;
        TerminalBO termBO = null;

        // 端末情報をＤＢから検索
        ISelectDataAccessObject dao = new SelectTermNoLockDAO(FUNCTION_NAME, null);
        try {
            resultList = (List)dao.select(conn, bo);
        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }

        if (resultList.size() > 0) {
            termBO = (TerminalBO)resultList.get(0);
        } else {
            //CWK2-0051FC2 修正開始
//            writeErrorLog("LB03001", new String[]{bo.getTermId()});
            if (MHH.isDebug()) {
                MHH.debug("端末管理エンティティから初期ロード対象の端末情報取得失敗");
            }
            writeInformationLog("LB03001", new String[]{bo.getTermId()});
            //CWK2-0051FC2 修正終了
            throw new EscapeBusinessComponentException();
        }
        return termBO;
    }

    /**
     * <p>[概 要] 初期ロード実行可否を判定し、結果を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @return 初期ロードが即時実行可能な場合はtrue、そうでない場合はfalse
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    private boolean checkInitialLoading(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        // コネクションの取得
        DBConnection conn = (DBConnection)context.get(IBusinessComponent.DB_CONNECTION_KEY);

        // 初期ロード対象端末の初期ロード要求リストを取得
        InitialLoadingBO bo = (InitialLoadingBO)context.get(LOAD_BO);
        String termId = bo.getTermId();

        // 端末配信管理機能のインスタンスを取得
        AlarmPublisherManager publisherManager = AlarmPublisherManager.getInstance();
        int userKbnCd = publisherManager.getUserkbnCd(termId);

        //CWK2-0051FC2 追加開始
        if (userKbnCd == NullValueConstants.INT_NULL) {
            if (MHH.isDebug()) {
                MHH.debug("初期ロード実行可否を判定時、ユーザ区分CD取得失敗");
            }
            return false;
        }
        //CWK2-0051FC2 追加終了

        TerminalBO paramBO = new TerminalBO();
        paramBO.setTermId(termId);
        paramBO.setTermSbt(userKbnCd);

        TerminalBO termBO = null;
        termBO = selectTermInfo(conn, paramBO);

        // スレッドプールに追加できるかをチェック
        //CWK2-0136SI3 修正開始
        //if (isLowestPriority(termBO) || isThirdPriority(termBO)
        //    || isSecondPriority(termBO) || isFirstPriority(conn, termBO)) {
        //    return true;
        //}
        if (isFirstPriority(conn, termBO, bo) || isSecondPriority(termBO, bo)
            || isThirdPriority(termBO, bo) || isLowestPriority(termBO, bo)) {
            return true;
        }
        //CWK2-0136SI3 修正終了

        if (MHH.isDebug()) {
            MHH.debug("スレッドプールに空きがないため、端末管理ID：" + termId + "の初期ロード実行は待機します");
        }
        return false;
    }

    /**
     * <p>[概 要] 自配信サーバに接続されている端末の中で、優先度が最優先の端末を返します。</p>
     * <p>[詳 細] 該当する端末が存在しない場合はnullを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn ＤＢコネクション
     * @return 優先度が最優先の端末情報オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    private TerminalBO getFirstPriorityTerminal(DBConnection conn) throws BusinessComponentException {

        //CWK2-0136SI3 修正開始
        TerminalBO bo = new TerminalBO();

        bo.setReverseOpcAccessFlg(false);

        //CWK2-0136SI3 修正終了
        List resultList = null;
        ISelectDataAccessObject dao = new SelectFirstLoadTerminalDAO(FUNCTION_NAME, null);
        try {
            //CWK2-0136SI3 修正開始
            //resultList = (List)dao.select(conn, null);
            resultList = (List)dao.select(conn, bo);
            ///CWK2-0136SI3 修正終了
        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }

        // III-V1-5-1 修正開始
        // 現用側の個別区域内でＳＭＪ警報が発生しているか検索
        List svreResultList = null;
        bo.setReverseOpcAccessFlg(true);

        try {
            svreResultList = (List)dao.select(conn, bo);
        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
        resultList.addAll(svreResultList);

        // //CWK2-0136SI3 修正開始
        // if (PublishingUtil.isSvreOpretion()) {
        // 
        //     // 被災側の個別区域内でＳＭＪ警報が発生しているか検索
        //     List svreResultList = null;
        //     bo.setReverseOpcAccessFlg(true);
        // 
        //     try {
        //         svreResultList = (List)dao.select(conn, bo);
        //     } catch (SQLException e) {
        //         throw new BusinessComponentException(e.getMessage(), e);
        //     }
        // 
        //     resultList.addAll(svreResultList);
        // }
        // //CWK2-0136SI3 修正終了
        // III-V1-5-1 修正終了

        //CWK2-0136SI3 修正開始
        //TerminalBO bo = null;
        //CWK2-0136SI3 修正終了
        InitialLoadingTermInfo info = null;
        Iterator ite = resultList.iterator();
        while (ite.hasNext()) {

            bo = (TerminalBO)ite.next();
            info = (InitialLoadingTermInfo)loadingManagerMap.get(bo.getTermId());

            if (info != null) {
                // 初期ロード待ちの要求が存在し、初期ロード実行中でなく、ランクが未評価の場合は、次に実行する候補とします
                //CWK2-0136SI3 修正開始
                //if (!info.getDuringLoadFlag() && info.getReqLoadListSize() > 0) {
                if (!info.getDuringLoadFlag() && info.getReqLoadListSize() > 0
                    && !info.getFirstReqLoad().isLoadRankEstimated()) {
                //CWK2-0136SI3 修正終了

                    // 初期ロード中スレッド数が最優先スレッドプール数未満なら初期ロード実行可能とする
                    ThreadPoolManager poolManager = ThreadPoolManager.getInstance();
                    if (duringLoadNum < poolManager.getFirstLoaderNum()) {
                        return bo;
                    }
                }
            }
        }

        return null;
    }

    /**
     * <p>[概 要] 初期ロード要求端末の優先度が最優先かどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn ＤＢコネクション
     * @param bo 端末情報ビジネスオブジェクト
     * @param initLoadBO 初期ロードビジネスオブジェクト
     * @return 優先度が最優先の場合はtrue、そうでない場合はfalse
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    //CWK2-0136SI3 修正開始
    //private boolean isFirstPriority(DBConnection conn, TerminalBO bo) throws BusinessComponentException {
    private boolean isFirstPriority(DBConnection conn, TerminalBO bo, InitialLoadingBO initLoadBO)
        throws BusinessComponentException {
    //CWK2-0136SI3 修正終了

        // 監視端末か統制措置者端末の場合
        int userKbnCd = bo.getTermSbt();
        if (userKbnCd == UserDivCdConstants.MONITORING_TERMINAL_USER
            || userKbnCd == UserDivCdConstants.REGULATION_TERMINAL_USER) {

            int kansiFlag = bo.getKansiFlg();
            // 個別監視フラグが「個別」の場合
            if (kansiFlag == KansiFlagConstants.INDIVIDUAL) {

                // 個別区域内でＳＭＪ警報が発生しているか検索
                List resultList = null;
                ISelectDataAccessObject dao = new SelectKeihoSMJDAO(FUNCTION_NAME, null);
                //CWK2-0136SI3 修正開始
                bo.setReverseOpcAccessFlg(false);
                //CWK2-0136SI3 修正終了

                try {
                    resultList = (List)dao.select(conn, bo);
                } catch (SQLException e) {
                    throw new BusinessComponentException(e.getMessage(), e);
                }

                int count = 0;
                count = ((Integer)resultList.get(0)).intValue();

                // III-V1-5-1 削除開始
                ////CWK2-0136SI3 修正開始
                //if (PublishingUtil.isSvreOpretion()) {
                //
                //    // 被災側の個別区域内でＳＭＪ警報が発生しているか検索
                //    List svreResultList = null;
                //    bo.setReverseOpcAccessFlg(true);
                //
                //    try {
                //        svreResultList = (List)dao.select(conn, bo);
                //    } catch (SQLException e) {
                //        throw new BusinessComponentException(e.getMessage(), e);
                //    }
                //
                //    count = count + ((Integer)svreResultList.get(0)).intValue();
                //}
                //CWK2-0136SI3 修正終了
                // III-V1-5-1 削除終了

                // 個別区域内にＳＭＪが発生中の場合
                if (count > 0) {

                    if (MHH.isDebug()) {
                        MHH.debug("端末管理ID：" + bo.getTermId() + "の初期ロード優先度は最優先です");
                    }
                    // 初期ロード中スレッド数が最優先スレッドプール数未満なら初期ロード実行可能とする
                    ThreadPoolManager poolManager = ThreadPoolManager.getInstance();
                    if (duringLoadNum < poolManager.getFirstLoaderNum()) {
                        //CWK2-0136SI3 修正開始
                        initLoadBO.setLoadPriority(InitialLoadingPriorityConstants.FIRST_PRIORITY);
                        //CWK2-0136SI3 修正終了
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /**
     * <p>[概 要] 初期ロード要求端末の優先度が第二位かどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo 端末情報ビジネスオブジェクト
     * @param initLoadBO 初期ロードビジネスオブジェクト
     * @return 優先度が第二位の場合はtrue、そうでない場合はfalse
     */
    //CWK2-0136SI3 修正開始
    //private boolean isSecondPriority(TerminalBO bo) {
    private boolean isSecondPriority(TerminalBO bo, InitialLoadingBO initLoadBO) {
    //CWK2-0136SI3 修正終了

        // 監視端末か統制措置者端末の場合
        int userKbnCd = bo.getTermSbt();
        if (userKbnCd == UserDivCdConstants.MONITORING_TERMINAL_USER
            || userKbnCd == UserDivCdConstants.REGULATION_TERMINAL_USER) {

            int kansiFlag = bo.getKansiFlg();
            // 個別監視フラグが「個別」の場合
            if (kansiFlag == KansiFlagConstants.INDIVIDUAL) {

                if (MHH.isDebug()) {
                    MHH.debug("端末管理ID：" + bo.getTermId() + "の初期ロード優先度は第二位です");
                }
                // 初期ロード中スレッド数が第二優先スレッドプール数未満なら初期ロード実行可能とする
                ThreadPoolManager poolManager = ThreadPoolManager.getInstance();
                if (duringLoadNum < poolManager.getSecondLoaderNum()) {
                    //CWK2-0136SI3 修正開始
                    initLoadBO.setLoadPriority(InitialLoadingPriorityConstants.SECOND_PRIORITY);
                    //CWK2-0136SI3 修正終了
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * <p>[概 要] 初期ロード要求端末の優先度が第三位かどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo 端末情報ビジネスオブジェクト
     * @param initLoadBO 初期ロードビジネスオブジェクト
     * @return 優先度が第三位の場合はtrue、そうでない場合はfalse
     */
    //CWK2-0136SI3 修正開始
    //private boolean isThirdPriority(TerminalBO bo) {
    private boolean isThirdPriority(TerminalBO bo, InitialLoadingBO initLoadBO) {
    //CWK2-0136SI3 修正終了

        // 監視端末か統制措置者端末の場合
        int userKbnCd = bo.getTermSbt();
        if (userKbnCd == UserDivCdConstants.MONITORING_TERMINAL_USER
            || userKbnCd == UserDivCdConstants.REGULATION_TERMINAL_USER) {

            int kansiFlag = bo.getKansiFlg();
            // 個別監視フラグが「基本」の場合
            if (kansiFlag == KansiFlagConstants.BASIC) {

                if (MHH.isDebug()) {
                    MHH.debug("端末管理ID：" + bo.getTermId() + "の初期ロード優先度は第三位です");
                }
                // 初期ロード中スレッド数が第三優先スレッドプール数未満なら初期ロード実行可能とする
                ThreadPoolManager poolManager = ThreadPoolManager.getInstance();
                if (duringLoadNum < poolManager.getThirdLoaderNum()) {
                    //CWK2-0136SI3 修正開始
                    initLoadBO.setLoadPriority(InitialLoadingPriorityConstants.THIRD_PRIORITY);
                    //CWK2-0136SI3 修正終了
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * <p>[概 要] 初期ロード要求端末の優先度が最低かどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo 端末情報ビジネスオブジェクト
     * @param initLoadBO 初期ロードビジネスオブジェクト
     * @return 優先度が最低の場合はtrue、そうでない場合はfalse
     */
    //CWK2-0136SI3 修正開始
    //private boolean isLowestPriority(TerminalBO bo) {
    private boolean isLowestPriority(TerminalBO bo, InitialLoadingBO initLoadBO) {
    //CWK2-0136SI3 修正終了

        // 監視端末か統制措置者端末以外の場合
        int userKbnCd = bo.getTermSbt();
        if (!(userKbnCd == UserDivCdConstants.MONITORING_TERMINAL_USER
            || userKbnCd == UserDivCdConstants.REGULATION_TERMINAL_USER)) {

            if (MHH.isDebug()) {
                MHH.debug("端末管理ID：" + bo.getTermId() + "の初期ロード優先度は最低です");
            }
            // 初期ロード中スレッド数が最低優先スレッドプール数未満なら初期ロード実行可能とする
            ThreadPoolManager poolManager = ThreadPoolManager.getInstance();
            if (duringLoadNum < poolManager.getLowestLoaderNum()) {
                //CWK2-0136SI3 修正開始
                initLoadBO.setLoadPriority(InitialLoadingPriorityConstants.LOWEST_PRIORITY);
                //CWK2-0136SI3 修正終了
                return true;
            }
        }
        return false;
    }

    //CWK2-0136SI3 修正開始
    /**
     * <p>[概 要] 待機中に蓄積された情報を初期ロードオブジェクトに設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param initLoadBO 初期ロードオブジェクト
     * @param initLoadTermInfo 初期ロード端末情報オブジェクト
     */
    private void setStoredInfo(InitialLoadingBO initLoadBO, InitialLoadingTermInfo initLoadTermInfo) {

        // 予備端末切替情報をまとめて引き渡します
        initLoadBO.setSpareInfoList(new ArrayList(initLoadTermInfo.getSpareInfo()));
        initLoadTermInfo.clearSpareInfo();

        // データ反映ビル情報をまとめて引き渡します
        initLoadBO.setDataRefBuildList(new ArrayList(initLoadTermInfo.getDataRefBuildList()));
        initLoadTermInfo.clearDataRefBuildList();

        // 前回までの初期ロードビル情報を引き渡します
        initLoadBO.setStoredBillBO(initLoadTermInfo.getStoredBillBO());

        // 再接続フラグを引き渡します
        initLoadBO.setReconnectFlg(initLoadTermInfo.getReconnectFlg());
        initLoadTermInfo.setReconnectFlg(false);

    }
    //CWK2-0136SI3 修正終了

    // CWIII-0944 追加開始
    /**
     * <p>[概 要] 初期ロード要求中の端末に関する情報をログ出力します。</p>
     * <p>[詳 細] 取得フォーマットは以下の通りです。
     * <pre>
     * requestedNum=2,requestedTerms=[id1,opcsbt=1,duringLoadFlag=1][id2,opcsbt=1,duringLoadFlag=1]
     * </pre>
     * requestedNum は、初期ロード要求中端末数です。
     * requestedTerms は、初期ロード要求中の端末一覧です。
     * </p>
     * <p>[備 考] 特にありません。</p>
     */
    public void writeMapInfoLog() {
        StringBuffer requestedTerms = new StringBuffer();
        Iterator it = loadingManagerMap.values().iterator();
        int requestedNum = 0;
        int opcSbtCd = NullValueConstants.INT_NULL;
        AlarmPublisherManager publisherManager = AlarmPublisherManager.getInstance();
        while (it.hasNext()) {
            InitialLoadingTermInfo info = (InitialLoadingTermInfo) it.next();
            if (info.getReqLoadListSize() > 0) {
                opcSbtCd = publisherManager.getOpcSbtCd(info.getTermId());
                requestedNum++;
                requestedTerms.append("[").append(info.getTermId()).append(",");
                requestedTerms.append("opcSbtCd=").append(opcSbtCd).append(",");
                requestedTerms.append("duringLoadFlag=").append(info.getDuringLoadFlag());
                requestedTerms.append("]");
            }
        }
        writeInformationLog("LZ00999", new String[] {"requestedNum=" + requestedNum + ","
                + "requestedTerms=" + requestedTerms.toString()});
    }
    // CWIII-0944 追加終了

    /**
     * <p>[概 要] 異常ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param messageId エラーメッセージID
     * @param strList 置換文字列
     */
    //CWK2-0051FC2 修正開始
//    private void writeErrorLog(String messageId, String[] strList) {
    private void writeInformationLog(String messageId, String[] strList) {
    //CWK2-0051FC2 修正終了

        //CWK2-0051FC2 修正開始
//        ErrorLogHelper logHelper = new ErrorLogHelper();
        InformationLogHelper logHelper = new InformationLogHelper();
        //CWK2-0051FC2 修正終了
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setMessageId(messageId);
        logHelper.setMessageValues(strList);
        logHelper.writeLog();
    }

    // CWIII-0944 追加開始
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
    // CWIII-0944 追加終了
}

/*
 * $Log: InitialLoadingManager.java,v $
 * Revision 1.15  2017/06/26 04:53:29  t.tagashira
 * 製造レビュー＿コメント票（様式）V4 - 初期ロード関連.xls No38の対応
 *
 */
