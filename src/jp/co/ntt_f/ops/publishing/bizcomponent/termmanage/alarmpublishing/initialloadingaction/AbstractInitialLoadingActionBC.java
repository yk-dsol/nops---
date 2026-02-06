package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.initialloadingaction;

import java.sql.SQLException;
import java.util.ArrayList;
//CWIII-0561SI 削除行
//import java.util.Iterator;
import java.util.List;

import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMap;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMapKeys;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
// CWK2-0257PT2 行削除
//import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.ISelectDataAccessObject;
// CWK2-0257PT2 修正開始
//import jp.co.ntt_f.ops.base.util.db.SelectClause;
//import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
//import jp.co.ntt_f.ops.base.util.db.WhereClause;
// CWK2-0257PT2 修正終了
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
//CWK2-0052FC2 追加開始
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
//CWK2-0052FC2 追加終了
import jp.co.ntt_f.ops.base.util.log.LogUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.common.constants.HeHuFlgConstants;
import jp.co.ntt_f.ops.common.constants.KansiFlagConstants;
import jp.co.ntt_f.ops.common.constants.KeihoSibtCdConstants;
// CW31-0497 SI追加行
import jp.co.ntt_f.ops.common.constants.KeihoSistCdConstants;
import jp.co.ntt_f.ops.common.constants.ManyMaskFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.EngBatSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.KeihoKakuninFlgConstants;
import jp.co.ntt_f.ops.common.constants.MessageKindConstants;
import jp.co.ntt_f.ops.common.constants.RecvElecTypeConstants;
import jp.co.ntt_f.ops.common.constants.TaiocyuFlgConstants;
import jp.co.ntt_f.ops.common.constants.BkeiFlgConstants;
import jp.co.ntt_f.ops.common.constants.MainDuringTrblFlagConstants;
import jp.co.ntt_f.ops.common.constants.MikakuFlgConstants;
import jp.co.ntt_f.ops.common.constants.TokuiFlgConstants;
import jp.co.ntt_f.ops.common.constants.UserDivCdConstants;
import jp.co.ntt_f.ops.common.constants.SinsetuFlgConstants;
import jp.co.ntt_f.ops.common.util.db.MultipurpCodeManager;
import jp.co.ntt_f.ops.message.cs.common.AlarmBO;
import jp.co.ntt_f.ops.message.cs.common.AlarmDetailBO;
import jp.co.ntt_f.ops.message.cs.common.AlarmMeasBO;
// CWIII-0561SI 削除行
//import jp.co.ntt_f.ops.message.cs.common.AlarmTimeThresholdBO;
import jp.co.ntt_f.ops.message.cs.common.CommonAlarmDetailBO;
import jp.co.ntt_f.ops.message.cs.common.PowerfailBO;
import jp.co.ntt_f.ops.message.cs.common.PowerfailDetailBO;
import jp.co.ntt_f.ops.message.cs.common.StatChgBO;
import jp.co.ntt_f.ops.message.cs.termmanage.alarmpublishing.initialloadingaction.DeleteBuildingRequestBO;
import jp.co.ntt_f.ops.message.cs.termmanage.alarmpublishing.initialloadingaction.EngStrgbatInfoBO;
import jp.co.ntt_f.ops.message.cs.termmanage.alarmpublishing.initialloadingaction.EngInfoMessageBO;
import jp.co.ntt_f.ops.message.cs.termmanage.alarmpublishing.initialloadingaction.InitialLoadingBuildingEndBO;
import jp.co.ntt_f.ops.message.cs.termmanage.alarmpublishing.initialloadingaction.StrgbatInfoMessageBO;
import jp.co.ntt_f.ops.message.cs.termmanage.alarmpublishing.initialloadingaction.EngInfoHeadBO;
import jp.co.ntt_f.ops.message.cs.termmanage.alarmpublishing.initialloadingaction.StrgbatInfoHeadBO;
import jp.co.ntt_f.ops.message.cs.termmanage.alarmpublishing.initialloadingaction.BkupREInfoBO;
import jp.co.ntt_f.ops.message.cs.termmanage.alarmpublishing.initialloadingaction.BkupREInfoMessageBO;
import jp.co.ntt_f.ops.publishing.bizcomponent.base.AbstractPublishingCommunicationBC;
import jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.termpublishing.ResultSetupStatSbtCdBO;
import jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.termpublishing.SelectKiKeisokuRDAO;
// CWIII-0561SI 削除行
//import jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.termpublishing.SelectKiKeisokuRSevereDAO;
import jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.termpublishing.SelectSetupStatSbtCdDAO;
//CWIII-0561SI 削除行
//import jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.termpublishing.SelectSetupStatSbtCdSevereDAO;
import jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.termpublishing.SelectTimeSikiDAO;
//CWIII-0561SI 削除行
//import jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.termpublishing.SelectTimeSikiSevereDAO;
import jp.co.ntt_f.ops.publishing.common.constants.PublishingFunctionIdConstants;
import jp.co.ntt_f.ops.publishing.common.services.bizobject.PublisherParameterBO;
import jp.co.ntt_f.ops.publishing.common.services.util.PublishingUtil;
import jp.co.ntt_f.ops.publishing.common.constants.PublishingConstants;
import jp.co.ntt_f.ops.publishing.common.constants.PublishingFunctionNameConstants;
// CWK2-0257PT2 修正開始
import jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.termpublishing.ChatteringInfoBO;
import jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.termpublishing.SelectChatteringDAO;
// CWK2-0257PT2 修正終了

/**
 * <p>[概 要] 初期ロード実行機能の抽象コンポーネントクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>[履 歴] 2005/12/1 CWK2-0227PT 対応。<br>
 *            2005/12/13 CWK2-0290PT 対応。<br>
 *            2006/2/15 CWK2-0089SI3 対応。<br>
 *            2006/4/26 CWK2-0046SI4 対応。<br>
 *            2006/5/15 CWK2-0294SI4 対応。<br>
 *            2006/7/3 CWK2-0257PT2 対応。<br>
 *            2006/7/13 CWK2-0024PT3 対応。<br>
 *            2006/8/7  CWK2-0052FC2 対応。<br>
 *            2006/12/18 v2_2-28 変更<br>
 *            2006/12/21 v2_2-27 変更<br>
 *            2007/2/1   v2_2-18 変更<br>
 *            2007/3/2   CW22-0071 SIバグ修正<br>
 *            2007/3/8   CW22-0147 SIバグ修正<br>
 *            2007/3/13  CW22-0159 SIバグ修正<br>
 *            2007/3/19  CW22-0174 SIバグ修正<br>
 *            2007/3/20  CW22-0154 SIバグ修正<br>
 *            2007/3/23  CW22-0217 SIバグ修正<br>
 *            2007/3/28  CW22-0140 SIバグ修正<br>
 *            2007/4/25  CW22-0340 SIバグ修正<br>
 *            2007/4/25  CW22-0343 SIバグ修正<br>
 *            2007/12/18 v3_1-43,v3_2-365 変更<br>
 *            2008/3/3   CW31-0291 SIバグ修正<br>
 *            2008/4/24  CW31-0497 SIバグ修正<br>
 *            2017/12/26 CWIII-0561SI 対応</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision$</p>
 * @author 戸谷 孝太郎
 * @author 2006/2/15 大藪 有理 CWK2-0089SI3 リソース改善
 * @author 2006/4/26 西田 淳 CWK2-0046SI4 バグ修正
 * @author 2006/5/15 西田 淳 CWK2-0294SI4 バグ修正
 * @author 2006/7/3 戸谷 孝太郎 CWK2-0257PT2 バグ修正
 * @author 2006/7/13 瀧宮 善正 CWK2-0024PT3 バグ修正
 * @author 2006/8/7 上間 祐芳 CWK2-0052FC2 メッセージ種別修正
 * @author 2006/12/18 山田 直樹 v2_2-28変更
 * @author 2006/12/21 山田 直樹 v2_2-27変更
 * @author 2007/2/1   山田 直樹 v2_2-18変更
 * @author 2007/3/2   山田 直樹 CW22-0071 SIバグ修正
 * @author 2007/3/8   山田 直樹 CW22-0147 SIバグ修正
 * @author 2007/3/13  山田 直樹 CW22-0159 SIバグ修正
 * @author 2007/3/19  山田 直樹 CW22-0174 SIバグ修正
 * @author 2007/3/20  山田 直樹 CW22-0154 SIバグ修正
 * @author 2007/3/23  山田 直樹 CW22-0217 SIバグ修正
 * @author 2007/3/28  山田 直樹 CW22-0140 SIバグ修正
 * @author 2007/4/25  山田 直樹 CW22-0340 SIバグ修正
 * @author 2007/4/25  山田 直樹 CW22-0343 SIバグ修正
 * @author 2007/12/18 山田 直樹 v3_1-43,v3_2-365 変更
 * @author 2008/3/3   山田 直樹 CW31-0291 SIバグ修正
 * @author 2008/4/24  山田 直樹 CW31-0497 SIバグ修正
 * @author 2017/12/26 飯島 健一 CWIII-0561SI 対応
 * @see AbstractPublishingCommunicationBC
 */
public abstract class AbstractInitialLoadingActionBC extends AbstractPublishingCommunicationBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id$";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(AbstractInitialLoadingActionBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "初期ロード実行抽象処理";

    /**
     * 実行機能IDです。
     */
    private static final String FUNCTION_ID = PublishingFunctionIdConstants.LOADER_ACTION;

    /**
     * DBコネクションです。
     */
    protected final DBConnection conn;

    /**
     * 監視設定チェック処理です。
     */
    private AbstractCheckMonitorSetupUtil checkUtil;

    /**
     * 検索処理オブジェクトが格納されたユーティルクラスです。
     */
    protected IInitialLoadingDaoUtil daoUtil;

    /**
     * データが無い場合に出力する異常ログのメッセージ ID です。
     */
    protected static final String NOT_FOUND_DATA = "LZ00108";

    /**
     * プライマリ東西OPC識別CDです。
     */
    protected final int primeOpcSbtCd;

    /**
     * セカンダリ東西OPC識別CDです。
     */
    protected final int secondOpcSbtCd;

    /**
     * プログラム名です。
     */
    private static final String PGNAME = "AbstractInitialLoadingActionBC";

    /**
     * ヒント句 (SELECT) です。
     */
    private static final String HINT_SEL = DBUtil.createSelHintComment(PGNAME);

    /**
     * 時間しきい値履歴エンティティのエンティティ名称です。
     */
    private static final String E_TIME_SIKI = "E_TIME_SIKI";

    /**
     * 警報計測値履歴エンティティのエンティティ名称です。
     */
    private static final String E_KIKEISOKUR = "E_KIKEISOKUR";

    /**
     * 設定値識別エンティティのエンティティ名称です。
     */
    private static final String E_SETTEI_SBT = "E_SETTEI_SBT";

    /**
     * 警報履歴エンティティのエンティティ名称です。
     */
    private static final String E_KEIHOR = "E_KEIHOR";

    // v2_2-18 追加開始
    /**
     * 商用受電を表します。
     */
    public static final String BUSINES_RECVELEC = "0";

    /**
     * 二次受電を表します。
     */
    public static final String SECOND_RECVELEC = "1";
    // v2_2-18 追加終了


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] コンテキストを指定してインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    protected AbstractInitialLoadingActionBC(BusinessComponentContext context) {

        super(context);
        conn = (DBConnection)context.get(DB_CONNECTION_KEY);

        DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();
        primeOpcSbtCd = dscProxy.getPrimaryOpcSbtCd();
        secondOpcSbtCd = dscProxy.getSecondaryOpcSbtCd();

        checkUtil = (AbstractCheckMonitorSetupUtil)context.get(AbstractCheckMonitorSetupUtil.CHECK_UTIL);
        daoUtil = (IInitialLoadingDaoUtil)context.get(IInitialLoadingDaoUtil.INIT_LOAD_DAO);
    }

    /**
     * <p>[概 要] 削除要求電文を送信します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param initLoadInfo 初期ロード情報
     * @param billList ビルリスト
     * @throws BusinessComponentException コンポーネント実行例外
     * @throws EscapeBusinessComponentException コンポーネント実行例外
     */
    protected void sendDeleteRequest(InitialLoadingBO initLoadInfo, ArrayList billList)
          throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("<<削除要求電文送信処理>> " + initLoadInfo.getTermId());
        }

        DeleteBuildingRequestBO delReqMessage = new DeleteBuildingRequestBO();
        delReqMessage.setDelBuildingList(billList);

        try {
            setCommonHeader(delReqMessage, initLoadInfo, primeOpcSbtCd);

            if (MHH.isDebug()) {
                MHH.debug("削除要求電文 = " + delReqMessage.toString());
            }
            sendSpecificTerminal(initLoadInfo.getTermId(), delReqMessage);

        } catch (EscapeBusinessComponentException e) {
            throw e;
        }
    }


    /**
     * <p>[概 要] 初期ロードビル終了電文を送信します。</p>
     * <p>[詳 細] ビルリスト(単一ビル)とデータ反映リストから
     *            依頼元IDを設定、送信します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param initLoadInfo 初期ロード情報
     * @param billList ビルリスト
     * @param delList  削除ビルリスト
     * @param refList  データ反映ビルリスト
     * @throws BusinessComponentException コンポーネント実行例外
     * @throws EscapeBusinessComponentException コンポーネント実行例外
     */
    //CW22-0174 SI変更行
    //protected void sendBuildingEnd(InitialLoadingBO initLoadInfo, ArrayList billList)
    protected void sendBuildingEnd(InitialLoadingBO initLoadInfo, ArrayList billList, 
            ArrayList delList, ArrayList refList)
          throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("<<初期ロードビル終了電文送信処理>> " + initLoadInfo.getTermId());
        }

        //CW22-0148 SI削除開始
        ////v2_2-27追加行
        ////データ反映初期ロードリスト取得
        //ArrayList refList = (ArrayList)initLoadInfo.getDataRefBuildList();
        //CW22-0148 SI削除終了

        //CW22-0174 SI追加行
        boolean delFlg = false;

        InitialLoadingBuildingEndBO message = new InitialLoadingBuildingEndBO();
        message.setEndBuildingList(billList);

        try {
            setCommonHeader(message, initLoadInfo, primeOpcSbtCd);

            //CW22-0174 SI変更開始
            //v2_2-27追加開始
            //for (int i = 0; i < billList.size(); i++) {
            //    for (int j = 0; j < refList.size(); j++) {
            //        //機能元IDを設定
            //        if (billList.get(i).equals(refList.get(j))) {
            //            message.setSenderFunctionId(PublishingFunctionIdConstants.DATA_REFLECT_INIT_LOAD_REQUEST);
            //            if (MHH.isDebug()) {
            //                MHH.debug("ビルリスト【" + billList.get(i) + "】");
            //                MHH.debug("データ反映初期ロードリスト【" + refList.get(j) + "】");
            //                MHH.debug("機能元IDにB0121を設定");
            //            }
            //            break;
            //        }
            //    }
            //}
            //v2_2-27追加終了

            // 電文種別に「監視対象ビル削除(再生成)」を設定
            message.setMessageKind(MessageKindConstants.MONITORING_TARGET_DELETE_BIL);

            //初期ロードビルが削除対象ビルか比較
            for (int i = 0; i< billList.size(); i++) {
                for (int j =0; j < delList.size(); j++) {
                    //初期ロードビルが削除対象ビルであった場合
                    if (billList.get(i).equals(delList.get(j))) {
                        delFlg = true;
                        if (MHH.isDebug()) {
                            MHH.debug("初期ロードビルは削除対象ビルです。");
                        }
                        break;
                    }
                }
            }
            
            if (MHH.isDebug()) {
                MHH.debug("削除ビルフラグ【" + delFlg + "】");
            }
            
            // 初期ロードビルが削除対象ビルでなかった場合
            if(!delFlg) {
                // 初期ロードビルとデータ反映ビルリストを比較
                for (int i = 0; i < billList.size(); i++) {
                    for (int j = 0; j < refList.size(); j++) {
                        //初期ロードビルがデータ反映ビルであった場合
                        if (billList.get(i).equals(refList.get(j))) {
                            // 依頼元IDを設定
                            if (MHH.isDebug()) {
                                MHH.debug("ビルリスト【" + billList.get(i) + "】");
                                MHH.debug("データ反映初期ロードリスト【" + refList.get(j) + "】");
                                MHH.debug("依頼元IDにB0121を設定");
                            }
                            message.setSenderFunctionId(PublishingFunctionIdConstants.DATA_REFLECT_INIT_LOAD_REQUEST);
                            break;
                        }
                    }
                }
            }
            //CW22-0174 SI変更終了

            if (MHH.isDebug()) {
                MHH.debug("初期ロードビル終了電文 = " + message.toString());
            }
            sendSpecificTerminal(initLoadInfo.getTermId(), message);

        } catch (EscapeBusinessComponentException e) {
            throw e;
        }
    }
    
    /**
     * <p>[概 要] 初期ロードビル終了電文(初期ロード終了時)を送信します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CW22-0154 SI追加
     * @param initLoadInfo 初期ロード情報
     * @param billList 削除ビルリスト
     * @throws BusinessComponentException コンポーネント実行例外
     * @throws EscapeBusinessComponentException コンポーネント実行例外
     */
    protected void sendBuildingAllEnd(InitialLoadingBO initLoadInfo, ArrayList billList)
          throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("<<初期ロードビル終了電文(初期ロード終了時)送信処理>> " + initLoadInfo.getTermId());
        }

        InitialLoadingBuildingEndBO message = new InitialLoadingBuildingEndBO();
        message.setEndBuildingList(billList);

        try {
            setCommonHeader(message, initLoadInfo, primeOpcSbtCd);
            // 電文種別に「監視対象外ビル削除」を設定
            message.setMessageKind(MessageKindConstants.MONITORING_EXCEPT_TARGET_DELETE_BIL);

            if (MHH.isDebug()) {
                MHH.debug("初期ロードビル終了電文(初期ロード終了時) = " + message.toString());
            }
            sendSpecificTerminal(initLoadInfo.getTermId(), message);

        } catch (EscapeBusinessComponentException e) {
            throw e;
        }
    }

    /**
     * <p>[概 要] 設備運転状態情報を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param initLoadInfo 初期ロード情報
     * @param billId ビルID
     * @return 設備運転状態情報
     * @throws BusinessComponentException コンポーネント実行例外
     */
    protected EngStrgbatInfoCollectBO getEngStrgbat(InitialLoadingBO initLoadInfo, String billId)
            throws BusinessComponentException {

        ArrayList resultEngStrgbatAl;
        String useSchemaName = initLoadInfo.getUseSchemaName();

        EngStrgbatInfoCollectBO collect = new EngStrgbatInfoCollectBO();
        collect.setBillId(billId);
        // 参照スキーマ名を設定
        collect.setUseSchemaName(useSchemaName);

        try {
            // 設備運転状態情報を取得
            resultEngStrgbatAl = (ArrayList)daoUtil.getSelUntenTm().select(conn, collect);

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }

        // エンジン情報、蓄電池情報を取得
        for (int engbatCnt = 0; engbatCnt < resultEngStrgbatAl.size(); engbatCnt++) {
            EngStrgbatInfoBO engBatInfo = (EngStrgbatInfoBO)resultEngStrgbatAl.get(engbatCnt);

            // エンジン情報の場合
            if (engBatInfo.getEngbatsbtCd().equals(EngBatSbtCdConstants.ENGINE)) {
                // お客様端末の場合
                if (initLoadInfo.getUserkbnCd() == UserDivCdConstants.CUSTOMER_USER) {
                    // 新設中設備フラグが「新設中以外」の場合
                    if (engBatInfo.getSinsetuFlg() == SinsetuFlgConstants.FLAG_OFF) {
                        // 配信有無チェック
                        if (checkUtil.checkEngine(initLoadInfo, engBatInfo)) {
                            collect.setEngineFlag(true);
                            collect.addEngList(engBatInfo);

                        } else {
                            // エンジン有無が「エンジン無」の場合
                            if (!collect.getEngineFlag()) {
                                // エンジンの他社資産監視設定有無をチェック
                                if (checkUtil.checkTasSisEng(
                                        initLoadInfo.getTermId(), engBatInfo.getSotiId(), engBatInfo.getSSisnkaiCd())) {
                                    collect.setEngineFlag(true);
                                }
                            }
                        }
                    }

                // 以外の場合
                } else {
                    collect.setEngineFlag(true);
                    collect.addEngList(engBatInfo);
                }

            // 蓄電池情報の場合
            } else {
                // 配信有無チェック
                if (checkUtil.checkBat(initLoadInfo, engBatInfo)) {
                    collect.addStrgbatList(engBatInfo);
                }
            }
        }

        if (collect.getEngineFlag()) {
            // 子ビル有無を検索
            ArrayList resultBillTreeChild;
            try {
                resultBillTreeChild = (ArrayList)daoUtil.getSelBillTreeChild().select(conn, collect);

            } catch (SQLException e) {
                throw new BusinessComponentException(e.getMessage(), e);
            }

            // 子ビルが存在する場合
            if (resultBillTreeChild.size() > 0) {
                collect.setShareFlag(true);
            }
        }

        if (!collect.getShareFlag()) {
            // 親ビルを検索
            ArrayList resultBillTreeParent;
            try {
                resultBillTreeParent = (ArrayList)daoUtil.getSelBillTreeParent().select(conn, collect);

            } catch (SQLException e) {
                throw new BusinessComponentException(e.getMessage(), e);
            }

            // お客様端末の場合
            if (initLoadInfo.getUserkbnCd() == UserDivCdConstants.CUSTOMER_USER) {
                label:

                //CWK2-0089SI3 修正開始
                //for (int parentBillCnt = 0; parentBillCnt < resultBillTreeParent.size(); parentBillCnt++) {
                    // 検索パラメータを設定
                //    EngStrgbatInfoCollectBO paramSelEngStrgbatParentInfo = new EngStrgbatInfoCollectBO();
                //    paramSelEngStrgbatParentInfo.setBillId((String)resultBillTreeParent.get(parentBillCnt));
                    // 参照スキーマ名を設定
                //    paramSelEngStrgbatParentInfo.setUseSchemaName(useSchemaName);

                    // 親ビルの設備運転状態情報を取得
                //    ArrayList resultEngParentAl;
                //    try {
                //        resultEngParentAl = (ArrayList)daoUtil.getSelUntenTm()
                //                .select(conn, paramSelEngStrgbatParentInfo);

                //    } catch (SQLException e) {
                //        throw new BusinessComponentException(e.getMessage(), e);
                //    }

                //    for (int engParentCnt = 0; engParentCnt < resultEngParentAl.size(); engParentCnt++) {
                //        EngStrgbatInfoBO engBatParentInfo = (EngStrgbatInfoBO)resultEngParentAl.get(engParentCnt);

                        // 親ビルのエンジンの監視設定が存在する場合
                //        if (checkUtil.checkSisEngine(initLoadInfo, engBatParentInfo)) {
                //            collect.setShareFlag(true);
                //            break label;
                //        }
                //    }
                //}
                try {

                    for (int parentBillCnt = 0; parentBillCnt < resultBillTreeParent.size(); parentBillCnt++) {
                        // 検索パラメータを設定
                        EngStrgbatInfoCollectBO paramSelEngStrgbatParentInfo = new EngStrgbatInfoCollectBO();
                        paramSelEngStrgbatParentInfo.setBillId((String)resultBillTreeParent.get(parentBillCnt));
                        // 参照スキーマ名を設定
                        paramSelEngStrgbatParentInfo.setUseSchemaName(useSchemaName);

                        // 親ビルの設備運転状態情報を取得
                        ArrayList resultEngParentAl;
                        resultEngParentAl = (ArrayList)daoUtil.getSelUntenTm()
                                .select(conn, paramSelEngStrgbatParentInfo);

                        for (int engParentCnt = 0; engParentCnt < resultEngParentAl.size(); engParentCnt++) {
                            EngStrgbatInfoBO engBatParentInfo = (EngStrgbatInfoBO)resultEngParentAl.get(engParentCnt);

                            // 親ビルのエンジンの監視設定が存在する場合
                            //CWK2-0024PT3 修正開始
//                            if (checkUtil.checkSisEngine(initLoadInfo, engBatParentInfo)) {
                            if (engBatParentInfo.getEngbatsbtCd().equals(EngBatSbtCdConstants.ENGINE)
                                    && checkUtil.checkSisEngine(initLoadInfo, engBatParentInfo)) {

                                collect.setShareFlag(true);
                                break label;
                            }
                            //CWK2-0024PT3 修正終了
                        }
                    }

                } catch (SQLException e) {
                    throw new BusinessComponentException(e.getMessage(), e);
                }
                //CWK2-0089SI3 修正終了

            } else {
                // 親ビルが存在する場合
                if (resultBillTreeParent.size() > 0) {
                    collect.setShareFlag(true);
                }
            }
        }

        if (MHH.isDebug()) {
            MHH.debug("設備運転状態情報 = " + collect.toString());
        }

        return collect;
    }

    /**
     * <p>[概 要] 設備運転状態情報電文を送信します。</p>
     * <p>[詳 細] 設備運転状態情報リストを元にエンジン情報電文、蓄電池情報電文を作成し、送信します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param initLoadInfo 初期ロード情報
     * @param engStrgbatCollectAl 設備運転状態情報リスト
     * @throws BusinessComponentException コンポーネント実行例外
     * @throws EscapeBusinessComponentException コンポーネント実行例外
     */
    protected void sendEngStrgbat(InitialLoadingBO initLoadInfo, ArrayList engStrgbatCollectAl)
            throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("<<設備運転状態情報電文編集、送信処理>> " + initLoadInfo.getTermId());
        }

        EngInfoMessageBO engInfoMessage = new EngInfoMessageBO();
        EngInfoHeadBO engInfoHeader;

        StrgbatInfoMessageBO strgbatInfoMessage = new StrgbatInfoMessageBO();
        StrgbatInfoHeadBO strgbatInfoHeader;

        EngStrgbatInfoCollectBO collect;

        // 設備運転状態情報電文を作成
        int listCount = engStrgbatCollectAl.size();
        for (int i = 0; i < listCount; i++) {
            collect = (EngStrgbatInfoCollectBO)engStrgbatCollectAl.get(i);

            // エンジン情報電文に設備運転状態情報を設定
            engInfoHeader = new EngInfoHeadBO();
            engInfoHeader.setBillId(collect.getBillId());
            engInfoHeader.setShareFlag(collect.getShareFlag());
            engInfoHeader.setEngineFlag(collect.getEngineFlag());
            engInfoHeader.setDetailList(collect.getEngList());

            engInfoMessage.addBilInfoList(engInfoHeader);

            // 蓄電池情報電文に蓄電池情報を設定
            strgbatInfoHeader = new StrgbatInfoHeadBO();
            strgbatInfoHeader.setBillId(collect.getBillId());
            strgbatInfoHeader.setDetailList(collect.getStrgbatList());

            strgbatInfoMessage.addBilInfoList(strgbatInfoHeader);
        }


        try {
            // エンジン情報電文を送信
            setCommonHeader(engInfoMessage, initLoadInfo, primeOpcSbtCd);
            if (MHH.isDebug()) {
                MHH.debug("エンジン情報電文 = " + engInfoMessage.toString());
            }
            sendSpecificTerminal(initLoadInfo.getTermId(), engInfoMessage);

        } catch (EscapeBusinessComponentException e) {
            throw e;
        }

        try {
            // 蓄電池情報電文を送信
            setCommonHeader(strgbatInfoMessage, initLoadInfo, primeOpcSbtCd);
            if (MHH.isDebug()) {
                MHH.debug("蓄電池情報電文 = " + strgbatInfoMessage.toString());
            }
            sendSpecificTerminal(initLoadInfo.getTermId(), strgbatInfoMessage);

        } catch (EscapeBusinessComponentException e) {
            throw e;
        }
    }

    /**
     * <p>[概 要] RE情報を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param initLoadInfo 初期ロード情報
     * @param billId ビルID
     * @return RE情報
     * @throws BusinessComponentException コンポーネント実行例外
     */
    protected BkupREInfoBO getRe(InitialLoadingBO initLoadInfo, String billId)
            throws BusinessComponentException {

        PublisherParameterBO param = new PublisherParameterBO();
        param.setBillId(billId);
        // 参照スキーマ名を設定
        param.setUseSchemaName(initLoadInfo.getUseSchemaName());

        // 簡易RE情報を取得
        ArrayList resultReAl;
        try {
            resultReAl = (ArrayList)daoUtil.getSelKannire().select(conn, param);

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }

        BkupREInfoBO reInfo = new BkupREInfoBO();
        reInfo.setBillId(billId);
        // RE有無フラグを設定
        if (resultReAl.size() > 0) {
            for (int j = 0; j < resultReAl.size(); j++) {
                // 監視有無チェック
                if (checkUtil.checkRe(initLoadInfo, (BkupREInfoDetailBO)resultReAl.get(j))) {
                    reInfo.setBkupREFlag(true);
                    break;

                } else {
                    reInfo.setBkupREFlag(false);
                }
            }

        } else {
            reInfo.setBkupREFlag(false);
        }

        return reInfo;
    }

    /**
     * <p>[概 要] RE情報電文を送信します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param initLoadInfo 初期ロード情報
     * @param reInfoAl RE情報リスト
     * @throws BusinessComponentException コンポーネント実行例外
     * @throws EscapeBusinessComponentException コンポーネント実行例外
     */
    protected void sendRe(InitialLoadingBO initLoadInfo, ArrayList reInfoAl)
            throws BusinessComponentException, EscapeBusinessComponentException {

        BkupREInfoMessageBO reMessage = new BkupREInfoMessageBO();
        reMessage.setBilInfoList(reInfoAl);

        try {
            setCommonHeader(reMessage, initLoadInfo, primeOpcSbtCd);
            if (MHH.isDebug()) {
                MHH.debug("RE情報電文 = " + reMessage.toString());
            }
            sendSpecificTerminal(initLoadInfo.getTermId(), reMessage);

        } catch (EscapeBusinessComponentException e) {
            throw e;
        }
    }

    /**
     * <p>[概 要] 警報マスク設定電文を送信します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param initLoadInfo 初期ロード情報
     * @param billId ビルID
     * @param opcSbtCd 東西OPC識別CD
     * @throws BusinessComponentException コンポーネント実行例外
     * @throws EscapeBusinessComponentException コンポーネント実行例外
     */
    protected void sendAlarmMask(InitialLoadingBO initLoadInfo, String billId, int opcSbtCd)
            throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("<<警報マスク設定配信処理>> " + initLoadInfo.getTermId());
        }

        String useSchemaName = initLoadInfo.getUseSchemaName();

        // 検索パラメータを設定
        PublisherParameterBO param = new PublisherParameterBO();
        param.setBillId(billId);
        // 参照スキーマ名を設定
        param.setUseSchemaName(useSchemaName);

        ArrayList detailAl;

        try {
            // 警報マスク設定を取得
            detailAl = (ArrayList)daoUtil.getSelDetailMask().select(conn, param);

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }

        // 警報マスクが存在しない場合
        if (detailAl.size() == 0) {
            return;
        }


        ArrayList resultHeaderAl;
        AlarmBO alarm;

        try {
            // 警報電文ヘッダを取得
            resultHeaderAl = (ArrayList)daoUtil.getSelHeaderGenStatChg().select(conn, param);

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }

        if (resultHeaderAl.size() > 0) {
            alarm = (AlarmBO)resultHeaderAl.get(0);

        } else {
            //CWK2-0052FC2 修正開始
//            writeErrorLog("LB03002", new String[]{param.getBillId()}, null);
            if (MHH.isDebug()) {
                MHH.debug("警報マスク設定配信処理時の警報電文ヘッダサイズが0以下");
            }
            writeInformationLog("LB03002", new String[]{param.getBillId()});
            //CWK2-0052FC2 修正終了
            return;
        }


        StatChgBO detail;

        int detailListCount = detailAl.size();
        for (int i = 0; i < detailListCount; i++) {
            detail = (StatChgBO)detailAl.get(i);

            // 配信有無チェック
            if (checkUtil.checkStatChg(initLoadInfo, alarm, detail, AbstractCheckMonitorSetupUtil.CHECK_MASK)) {
                alarm.addDetailList(detail);
            }
        }


        // 配信する警報マスク設定が存在する場合
        if (alarm.getDetailList().size() > 0) {
            try {
                // 警報マスク設定電文を送信
                alarm.setMessageId(AlarmBO.MESSAGE_ID);
                alarm.setMessageKind(MessageKindConstants.LOAD_ALARM_MASK);
                setCommonHeader(alarm, initLoadInfo, opcSbtCd);
                if (MHH.isDebug()) {
                    MHH.debug("警報マスク設定 = " + alarm.toString());
                }
                sendSpecificTerminal(initLoadInfo.getTermId(), alarm);

            } catch (EscapeBusinessComponentException e) {
                throw e;
            }
        }
    }

    /**
     * <p>[概 要] 通信異常マスク中警報電文を送信します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param initLoadInfo 初期ロード情報
     * @param billId ビルID
     * @param opcSbtCd 東西OPC識別CD
     * @throws BusinessComponentException コンポーネント実行例外
     * @throws EscapeBusinessComponentException コンポーネント実行例外
     */
    protected void sendAlarmTushin(InitialLoadingBO initLoadInfo, String billId, int opcSbtCd)
            throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("<<通信異常マスク中警報配信処理>> " + initLoadInfo.getTermId());
        }

        String useSchemaName = initLoadInfo.getUseSchemaName();

        AlarmBO alarm;
        ArrayList resultHeaderAl = new ArrayList();

        // 検索パラメータを設定
        PublisherParameterBO paramSelHeader = new PublisherParameterBO();
        paramSelHeader.setBillId(billId);
        // 参照スキーマ名を設定
        paramSelHeader.setUseSchemaName(useSchemaName);

        try {
            // 警報電文ヘッダを取得
            resultHeaderAl = (ArrayList)daoUtil.getSelHeaderGenStatChg().select(conn, paramSelHeader);

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }

        if (resultHeaderAl.size() > 0) {
            alarm = (AlarmBO)resultHeaderAl.get(0);

        } else {
            //CWK2-0052FC2 修正開始
//            writeErrorLog("LB03002", new String[]{paramSelHeader.getBillId()}, null);
            if (MHH.isDebug()) {
                MHH.debug("通信異常マスク中警報配信処理時の警報電文ヘッダサイズが0以下");
            }
            writeInformationLog("LB03002", new String[]{paramSelHeader.getBillId()});
            //CWK2-0052FC2 修正終了
            return;
        }


        ArrayList resultDetailTushinRestAl = new ArrayList();
        ArrayList resultDetailTushinGenAl = new ArrayList();

        ArrayList detailGenList = new ArrayList();
        ArrayList detailRestList = new ArrayList();

        PublisherParameterBO paramSelRest = new PublisherParameterBO();
        PublisherParameterBO paramSelGen = new PublisherParameterBO();

        AlarmHistoryBO detailRest;
        AlarmDetailBO detailGen;

        try {
            // 通信異常マスク中復旧警報を取得
            paramSelRest.setBillId(billId);
            // 参照スキーマ名を設定
            paramSelRest.setUseSchemaName(useSchemaName);
            resultDetailTushinRestAl = (ArrayList)daoUtil.getSelTushinDetailRest().select(conn, paramSelRest);

            int detailTushinRestCount = resultDetailTushinRestAl.size();
            for (int i = 0; i < detailTushinRestCount; i++) {
                detailRest = (AlarmHistoryBO)resultDetailTushinRestAl.get(i);

                // 検索パラメータを設定
                paramSelGen.setBillId(billId);
                paramSelGen.setKeihouCd(detailRest.getKeihouCd());
                paramSelGen.setKeihousbtCd(detailRest.getKeihousbtCd());
                paramSelGen.setKeihoSibtCd(detailRest.getKeihoSibtCd());
                paramSelGen.setKeihoSistCd(detailRest.getKeihoSistCd());
                paramSelGen.setSotiId(detailRest.getSotiId());
                // 参照スキーマ名を設定
                paramSelGen.setUseSchemaName(useSchemaName);

                // 通信異常マスク中発生警報を取得
                resultDetailTushinGenAl
                    = (ArrayList)daoUtil.getSelTushinDetailGen().select(conn, paramSelGen);

//CWK2-0046SI4 修正開始
//                // 通信異常マスク中発生警報がある場合
//                if (resultDetailTushinGenAl.size() > 0) {
//                    // 復旧警報に発生警報IDを設定
//                    detailGen = (AlarmDetailBO)resultDetailTushinGenAl.get(0);
//                    ((AlarmHistoryBO)resultDetailTushinRestAl.get(i)).setGenId(detailGen.getGenId());
//                    // 通信異常マスク中発生警報を編集
//                    editDetailTushinGen(detailGen);
//                    // 警報情報リストに発生、復旧警報を追加
//                    detailGenList.add(detailGen);
//                    detailRestList.add(detailRest);
//                }

                // 通信異常マスク中発生警報がある場合
                if (resultDetailTushinGenAl.size() > 0) {
                    // 通信異常マスク中発生警報を取得します。
                    detailGen = (AlarmDetailBO)resultDetailTushinGenAl.get(0);
                    // 新設監視有無をチェック
                    if (checkUtil.checkMonitoringNewEquip(initLoadInfo, detailGen)) {
                        ((AlarmHistoryBO)resultDetailTushinRestAl.get(i)).setGenId(detailGen.getGenId());
                        // 通信異常マスク中発生警報を編集
                        editDetailTushinGen(detailGen);
                        // 警報情報リストに発生、復旧警報を追加
                        detailGenList.add(detailGen);
                        detailRestList.add(detailRest);
                    } else {
                        // 監視端末ユーザ または 統制措置者端末ユーザ の場合
                        if (initLoadInfo.getUserkbnCd() == UserDivCdConstants.MONITORING_TERMINAL_USER
                                || initLoadInfo.getUserkbnCd() == UserDivCdConstants.REGULATION_TERMINAL_USER) {
                            // 個別監視の場合
                            if (initLoadInfo.getKansiFlg() == KansiFlagConstants.INDIVIDUAL) {
                                // システム確認を行う
                                InitialLoadingBO initLoadRest = new InitialLoadingBO();
                                initLoadRest.setKeihoId(detailRest.getKeihoId());
                                initLoadRest.setUseSchemaName(initLoadInfo.getUseSchemaName());
                                checkUtil.updateMikakuFlg(initLoadRest);
                            }
                        }
                    }
                }
//CWK2-0046SI4 修正終了
            }

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }


        AlarmDetailBO detail;

        // 通信異常マスク中発生警報配信処理
        int detailGenListCount = detailGenList.size();
        for (int i = 0; i < detailGenListCount; i++) {
            detail = (AlarmDetailBO)detailGenList.get(i);

            // 通信異常マスク中警報を編集
            editDetailTushin(detail);

            // 配信有無チェック
            if (!checkUtil.checkAlarmTushin(initLoadInfo, alarm, detail)) {
                continue;
            }

            // CWK2-0257PT2 修正開始
//            // 多発警報マスク中フラグを設定
//            try {
//                detail.setManyMaskFlg(getManyMaskFlg(initLoadInfo, detail));
//
//            } catch (BusinessComponentException bcEx) {
//                writeFatalErrorLog(bcEx);
//                detail.setManyMaskFlg(ManyMaskFlgConstants.NOT_MANY_MASK);
//            }
            // CWK2-0257PT2 修正終了

            // 計測値を取得
            try {
                // CWIII-0561SI 修正行
                //getMeasThreshold(detail);
                getMeasThreshold(detail, opcSbtCd);

            } catch (BusinessComponentException bcEx) {
                writeFatalErrorLog(bcEx);
            }

            alarm.addDetailList(detail);
        }

        // 配信する通信異常マスク中警報が存在する場合
        if (alarm.getDetailList().size() > 0) {
            try {
                // 通信異常マスク中警報を送信
                alarm.setMessageId(AlarmBO.MESSAGE_ID);
                alarm.setMessageKind(MessageKindConstants.LOAD_DURING_GEN_ALARM);
                setCommonHeader(alarm, initLoadInfo, opcSbtCd);
                if (MHH.isDebug()) {
                    MHH.debug("通信異常マスク中発生警報 = " + alarm.toString());
                }
                sendSpecificTerminal(initLoadInfo.getTermId(), alarm);

            } catch (EscapeBusinessComponentException e) {
                throw e;
            }
        }

        // ユーザ区分CDが「監視端末」、もしくは「統制端末」で
        // 且つ、個別監視フラグが「個別監視」の場合
        if ((initLoadInfo.getUserkbnCd() == UserDivCdConstants.MONITORING_TERMINAL_USER
                || initLoadInfo.getUserkbnCd() == UserDivCdConstants.REGULATION_TERMINAL_USER)
                && initLoadInfo.getKansiFlg() == KansiFlagConstants.INDIVIDUAL) {

            // 通信異常マスク中復旧警報配信処理
            int detailRestListCount = detailRestList.size();
            ArrayList sendRestList = new ArrayList();

            for (int i = 0; i < detailRestListCount; i++) {
                detailRest = (AlarmHistoryBO)detailRestList.get(i);

                // 配信有無チェック
                if (!checkUtil.checkAlarmConfirm(initLoadInfo, detailRest)) {
                    continue;
                }

                // 警報情報を作成
                detail = makeDetail(detailRest);
                detail.setKeihoKakuninFlg(KeihoKakuninFlgConstants.FLAG_ON);

                // CWK2-0257PT2 修正開始
//                // 多発警報マスク中フラグを設定
//                try {
//                    detail.setManyMaskFlg(getManyMaskFlg(initLoadInfo, detail));
//
//                } catch (BusinessComponentException bcEx) {
//                    writeFatalErrorLog(bcEx);
//                    detail.setManyMaskFlg(ManyMaskFlgConstants.NOT_MANY_MASK);
//                }
                // CWK2-0257PT2 修正終了

                // 計測値を取得
                try {
                    // CWIII-0561SI 修正行
                    //getMeasThreshold(detail);
                    getMeasThreshold(detail, opcSbtCd);

                } catch (BusinessComponentException bcEx) {
                    writeFatalErrorLog(bcEx);
                }

                sendRestList.add(detail);
            }

            // 配信する確認警報が存在する場合
            if (sendRestList.size() > 0) {
                // 警報電文を配信
                try {
                    alarm.setMessageId(AlarmBO.MESSAGE_ID);
                    alarm.setMessageKind(MessageKindConstants.LOAD_CONFIRM_ALARM);
                    alarm.setDetailList(sendRestList);
                    setCommonHeader(alarm, initLoadInfo, opcSbtCd);
                    if (MHH.isDebug()) {
                        MHH.debug("通信異常マスク中確認画面用復旧警報 = " + alarm.toString());
                    }
                    sendSpecificTerminal(initLoadInfo.getTermId(), alarm);

                } catch (EscapeBusinessComponentException e) {
                    throw e;
                }
            }
        }
    }

    /**
     * <p>[概 要] 確認警報電文を送信します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param initLoadInfo 初期ロード情報
     * @param billId ビルID
     * @param opcSbtCd 東西OPC識別CD
     * @throws BusinessComponentException コンポーネント実行例外
     * @throws EscapeBusinessComponentException コンポーネント実行例外
     */
    protected void sendAlarmConfirm(InitialLoadingBO initLoadInfo, String billId, int opcSbtCd)
            throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("<<確認警報配信処理>> " + initLoadInfo.getTermId());
        }

        String useSchemaName = initLoadInfo.getUseSchemaName();

        AlarmBO alarm = new AlarmBO();

        ArrayList resultHeaderAl;
        ArrayList resultDetailAl = new ArrayList();

        AlarmHistoryBO preDat = new AlarmHistoryBO();
        AlarmHistoryBO currentDat;

        AlarmDetailBO detail;

        // 検索パラメータを作成
        PublisherParameterBO param = new PublisherParameterBO();
        param.setBillId(billId);
        // 参照スキーマ名を設定
        param.setUseSchemaName(useSchemaName);

        try {
            // 未確認発生警報を取得
            resultDetailAl.addAll(daoUtil.getSelConDetailGen().select(conn, param));
            resultDetailAl.addAll(daoUtil.getSelConDetailCommGen().select(conn, param));

            // 確認済発生警報を取得
            resultDetailAl.addAll(daoUtil.getSelConDetailConfirm().select(conn, param));

            // 未確認復旧警報を取得
            resultDetailAl.addAll(daoUtil.getSelConDetailRest().select(conn, param));
            resultDetailAl.addAll(daoUtil.getSelConDetailCommRest().select(conn, param));

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }

        int resultDetailCount = resultDetailAl.size();
        for (int i = 0; i < resultDetailCount; i++) {
            currentDat = (AlarmHistoryBO)resultDetailAl.get(i);

            // 配信有無チェック
            if (!checkUtil.checkAlarmConfirm(initLoadInfo, currentDat)) {
                continue;
            }

            // 警報電文ヘッダに差異がある場合
            if (preDat.getSitenHistoryId() != currentDat.getSitenHistoryId()
                    || preDat.getEigyoHistoryId() != currentDat.getEigyoHistoryId()
                    || preDat.getScHistoryId() != currentDat.getScHistoryId()
                    || preDat.getBillHistoryId() != currentDat.getBillHistoryId()
                    || preDat.getKSisnkaiHistoryId() != currentDat.getKSisnkaiHistoryId()) {

                // 配信する確認警報が存在する場合
                if (alarm.getDetailList().size() > 0) {
                    // 警報電文を配信
                    try {
                        alarm.setMessageId(AlarmBO.MESSAGE_ID);
                        alarm.setMessageKind(MessageKindConstants.LOAD_CONFIRM_ALARM);
                        setCommonHeader(alarm, initLoadInfo, opcSbtCd);
                        if (MHH.isDebug()) {
                            MHH.debug("確認警報 = " + alarm.toString());
                        }
                        sendSpecificTerminal(initLoadInfo.getTermId(), alarm);

                    } catch (EscapeBusinessComponentException e) {
                        throw e;
                    }
                }

                // 警報電文ヘッダ情報を取得
                try {
                    // 参照スキーマ名を設定
                    currentDat.setUseSchemaName(useSchemaName);
                    resultHeaderAl = (ArrayList)daoUtil.getSelHeaderHistory().select(conn, currentDat);

                } catch (SQLException e) {
                    throw new BusinessComponentException(e.getMessage(), e);
                }

                if (resultHeaderAl.size() > 0) {
                    alarm = (AlarmBO)resultHeaderAl.get(0);

                } else {
                    //CWK2-0052FC2 修正開始
//                    writeErrorLog("LB03002", new String[]{currentDat.getBillId()}, null);
                    if (MHH.isDebug()) {
                        MHH.debug("確認警報配信処理時の警報電文ヘッダサイズが0以下");
                    }
                    writeInformationLog("LB03002", new String[]{currentDat.getBillId()});
                    //CWK2-0052FC2 修正終了

                    preDat = new AlarmHistoryBO();
                    alarm = new AlarmBO();
                    continue;
                }
            }

            // v3_2-365 追加開始
            // ビル特異情報有無フラグを警報電文ヘッダに設定
            alarm.setBilTokuInfoFlg(currentDat.getBilTokuiInfoUmuFlg());
            // v3_2-365 追加終了

            // 警報情報を作成
            detail = makeDetail(currentDat);
            editDetailConfirm(detail, currentDat);

            // CWK2-0257PT2 修正開始
//            // 多発警報マスク中フラグを設定
//            try {
//                detail.setManyMaskFlg(getManyMaskFlg(initLoadInfo, detail));
//
//            } catch (BusinessComponentException bcEx) {
//                writeFatalErrorLog(bcEx);
//                detail.setManyMaskFlg(ManyMaskFlgConstants.NOT_MANY_MASK);
//            }
//
//            // 発生復旧フラグの値が「復旧」で且つ、多発警報マスク中警報の場合
//            if (detail.getHeHuFlg() == HeHuFlgConstants.RESTORATION
//                    && detail.getManyMaskFlg() == ManyMaskFlgConstants.MANY_MASK) {
//                try {
//
//                    // 発生警報IDの配信対象区分を更新
//                    initLoadInfo.setKeihoId(detail.getGenId());
//                    checkUtil.updateMikakuFlg(initLoadInfo);
//
//                    // 復旧警報IDの配信対象区分を更新
//                    initLoadInfo.setKeihoId(detail.getRecvId());
//                    checkUtil.updateMikakuFlg(initLoadInfo);
//
//                } catch (BusinessComponentException bcEx) {
//                    throw bcEx;
//                }
//            }

            // 多発警報設定が可能な警報種別である場合
            if (PublishingUtil.isPossibleChattering(detail.getKeihousbtCd())) {

                ChatteringInfoBO chattInfo = null;
                try {
                    // 多発警報設定を検索
                    chattInfo = getChatteringInfo(initLoadInfo, detail);

                    // 多発警報マスク中フラグを設定
                    if (chattInfo != null && detail.getKhafuDt().after(chattInfo.getChattSetMdt())) {
                        detail.setManyMaskFlg(ManyMaskFlgConstants.MANY_MASK);

                    } else {
                        detail.setManyMaskFlg(ManyMaskFlgConstants.NOT_MANY_MASK);
                    }

                } catch (BusinessComponentException bcEx) {
                    writeFatalErrorLog(bcEx);
                    detail.setManyMaskFlg(ManyMaskFlgConstants.NOT_MANY_MASK);
                }


                // 発生復旧フラグの値が「復旧」で且つ、多発警報マスク中警報の場合
                if (detail.getHeHuFlg() == HeHuFlgConstants.RESTORATION
                        && detail.getManyMaskFlg() == ManyMaskFlgConstants.MANY_MASK) {
                    try {
                        if (!(chattInfo != null && detail.getGenId() == chattInfo.getGenId())) {
                            // 発生警報IDの配信対象区分を更新
                            initLoadInfo.setKeihoId(detail.getGenId());
                            checkUtil.updateMikakuFlg(initLoadInfo);
                        }

                        // 復旧警報IDの配信対象区分を更新
                        initLoadInfo.setKeihoId(detail.getRecvId());
                        checkUtil.updateMikakuFlg(initLoadInfo);

                    } catch (BusinessComponentException bcEx) {
                        throw bcEx;
                    }
                }
            }
            // CWK2-0257PT2 修正終了

            // 計測値を取得
            try {
                // CWIII-0561SI 修正行
                //getMeasThreshold(detail);
                getMeasThreshold(detail, opcSbtCd);

            } catch (BusinessComponentException bcEx) {
                writeFatalErrorLog(bcEx);
            }

            //v2_2-28追加開始
            if (detail.getMeasList().size() > 0) {
                //設定値識別CD変換
                // CWIII-0561SI 修正行
                //rplSikiVal(detail);
                rplSikiVal(detail, opcSbtCd);
            }
            //v2_2-28追加終了


            alarm.addDetailList(detail);

            preDat = currentDat;
        }

        // 配信する確認警報が存在する場合
        if (alarm.getDetailList().size() > 0) {
            // 警報電文を配信
            try {
                alarm.setMessageId(AlarmBO.MESSAGE_ID);
                alarm.setMessageKind(MessageKindConstants.LOAD_CONFIRM_ALARM);
                setCommonHeader(alarm, initLoadInfo, opcSbtCd);
                if (MHH.isDebug()) {
                    MHH.debug("確認警報 = " + alarm.toString());
                }
                sendSpecificTerminal(initLoadInfo.getTermId(), alarm);

            } catch (EscapeBusinessComponentException e) {
                throw e;
            }
        }
    }

    /**
     * <p>[概 要] 発生警報電文、状態変化情報電文を送信します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param initLoadInfo 初期ロード情報
     * @param billId ビルID
     * @param refList データ反映ビルリスト
     * @param opcSbtCd 東西OPC識別CD
     * @throws BusinessComponentException コンポーネント実行例外
     * @throws EscapeBusinessComponentException コンポーネント実行例外
     */
    //CW22-0140 SI変更行
    //protected void sendAlarmGenStatChg(InitialLoadingBO initLoadInfo, String billId, int opcSbtCd)
    protected void sendAlarmGenStatChg(InitialLoadingBO initLoadInfo, String billId, 
            int opcSbtCd, ArrayList refList)
            throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("<<発生警報、状態変化情報電文配信処理>> " + initLoadInfo.getTermId());
        }

        AlarmBO alarm;

        ArrayList resultHeaderAl;
        ArrayList resultDetailAl = new ArrayList();
        // v3_1-43 変更行
        //ArrayList resultStatChgAl;
        ArrayList resultStatChgAl = new ArrayList();
        // CW31-0291 SI 追加行
        ArrayList resultStatChgBKei = new ArrayList();

        // 検索パラメータを設定
        PublisherParameterBO param = new PublisherParameterBO();
        param.setBillId(billId);
        // 参照スキーマ名を設定
        param.setUseSchemaName(initLoadInfo.getUseSchemaName());

        try {
            // 警報電文ヘッダを取得
            resultHeaderAl = (ArrayList)daoUtil.getSelHeaderGenStatChg().select(conn, param);

            // 警報情報を取得
            //CW22-0140 SI変更開始
            //resultDetailAl.addAll(daoUtil.getSelDetailGen().select(conn, param));
            boolean dataRefFlg = false;

            // 初期ロードビルがデータ反映ビルか比較
            for (int i=0; i < refList.size(); i++) {
                if (billId.equals(refList.get(i))) {
                    dataRefFlg = true;
                    break;
                }
            }

            if (dataRefFlg) {
                // データ反映ビルの場合、警報情報(ST警報含む)を取得します。
                resultDetailAl.addAll(daoUtil.getSelDetailGenDr().select(conn, param));
            } else {
                // 警報情報(ST警報除く)を取得します。
                resultDetailAl.addAll(daoUtil.getSelDetailGen().select(conn, param));
            }
            //CW22-0140 SI変更終了

            // 警報情報（通信異常）を取得
            resultDetailAl.addAll(daoUtil.getSelDetailCommGen().select(conn, param));

            // 状態変化情報を取得
            resultStatChgAl = (ArrayList)daoUtil.getSelStatChg().select(conn, param);

            // v3_1-43 追加開始
            // 状態変化情報(B系)を取得
            // CW31-0291 SI 修正行
            //resultStatChgAl.addAll(daoUtil.getSelBkupAlarmStatChgInfo().select(conn, param));
            resultStatChgBKei = (ArrayList)daoUtil.getSelBkupAlarmStatChgInfo().select(conn, param);
            // v3_1-43 追加終了

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }

        if (resultHeaderAl.size() > 0) {
            alarm = (AlarmBO)resultHeaderAl.get(0);

        } else {
            //CWK2-0052FC2 修正開始
//            writeErrorLog("LB03002", new String[]{param.getBillId()}, null);
            if (MHH.isDebug()) {
                MHH.debug("発生警報、状態変化情報電文配信処理時の警報電文ヘッダサイズが0以下");
            }
            writeInformationLog("LB03002", new String[]{param.getBillId()});
            //CWK2-0052FC2 修正終了

            return;
        }

        // 発生警報電文を配信
        sendAlarmGen(initLoadInfo, alarm, resultDetailAl, opcSbtCd);

        // 状態変化電文を配信
        // CW31-0291 SI 修正行
        //sendAlarmStatChg(initLoadInfo, alarm, resultStatChgAl, opcSbtCd);
        sendAlarmStatChg(initLoadInfo, alarm, resultStatChgAl, resultStatChgBKei, opcSbtCd);
    }

    /**
     * <p>[概 要] 発生警報電文を送信します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param initLoadInfo 初期ロード情報
     * @param alarm 警報電文ヘッダ
     * @param detailList 発生警報情報リスト
     * @param opcSbtCd 東西OPC識別CD
     * @throws BusinessComponentException コンポーネント実行例外
     * @throws EscapeBusinessComponentException コンポーネント実行例外
     */
    protected void sendAlarmGen(InitialLoadingBO initLoadInfo, AlarmBO alarm, ArrayList detailList, int opcSbtCd)
            throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("<<発生警報配信処理>> " + initLoadInfo.getTermId());
        }

        AlarmDetailBO detail;

        alarm.setDetailList(new ArrayList());
        ArrayList kyoyuDetailAl = new ArrayList();

        int detailListCount = detailList.size();
        for (int i = 0; i < detailListCount; i++) {
            detail = (AlarmDetailBO)detailList.get(i);

            // 発生警報を編集
            editDetailGen(detail);

            // 配信有無チェック
            initLoadInfo.setOpcSbtCd(opcSbtCd);
            int checkResult = checkUtil.checkAlarmGen(initLoadInfo, alarm, detail);

            // 共有警報の配信有の場合
            if (checkResult == AbstractCheckMonitorSetupUtil.PUBLISH_KYOYU_ON) {
                kyoyuDetailAl.add(makeCommonDetail(detail));
                continue;

            // 発生警報の配信無の場合
            } else if (checkResult == AbstractCheckMonitorSetupUtil.PUBLISH_GEN_OFF) {
                continue;
            }

            // 監視警報区分が「以外」以外の場合
            if (!(PublishingUtil.changeAlarmKind(detail.getKeihousbtCd()) == NullValueConstants.INT_NULL)) {

                // CWK2-0257PT2 修正開始
//                // 多発警報マスク中フラグを設定
//                try {
//                    detail.setManyMaskFlg(getManyMaskFlg(initLoadInfo, detail));
//
//                } catch (BusinessComponentException bcEx) {
//                    writeFatalErrorLog(bcEx);
//                    detail.setManyMaskFlg(ManyMaskFlgConstants.NOT_MANY_MASK);
//                }

                // 多発警報設定が可能な警報種別である場合
                if (PublishingUtil.isPossibleChattering(detail.getKeihousbtCd())) {

                    ChatteringInfoBO chattInfo = null;
                    try {
                        // 多発警報設定を検索
                        chattInfo = getChatteringInfo(initLoadInfo, detail);

                        // 多発警報マスク中フラグを設定
                        if (chattInfo != null && detail.getKhafuDt().after(chattInfo.getChattSetMdt())) {
                            detail.setManyMaskFlg(ManyMaskFlgConstants.MANY_MASK);

                        } else {
                            detail.setManyMaskFlg(ManyMaskFlgConstants.NOT_MANY_MASK);
                        }

                    } catch (BusinessComponentException bcEx) {
                        writeFatalErrorLog(bcEx);
                        detail.setManyMaskFlg(ManyMaskFlgConstants.NOT_MANY_MASK);
                    }
                }
                // CWK2-0257PT2 修正終了

                // 計測値を取得
                try {
                    // CWIII-0561SI 修正行
                    //getMeasThreshold(detail);
                    getMeasThreshold(detail, opcSbtCd);

                } catch (BusinessComponentException bcEx) {
                    writeFatalErrorLog(bcEx);
                }
            }

            //v2_2-28追加開始
            if (detail.getMeasList().size() > 0) {
                //設定値識別CD変換
                // CWIII-0561SI 修正行
                //rplSikiVal(detail);
                rplSikiVal(detail, opcSbtCd);
            }
            //v2_2-28追加終了

            alarm.addDetailList(detail);
        }

        // 配信する発生警報が存在する場合
        if (alarm.getDetailList().size() > 0) {
            try {
                // 発生警報電文を送信
                alarm.setMessageId(AlarmBO.MESSAGE_ID);
                alarm.setMessageKind(MessageKindConstants.LOAD_DURING_GEN_ALARM);
                setCommonHeader(alarm, initLoadInfo, opcSbtCd);
                if (MHH.isDebug()) {
                    MHH.debug("発生警報 = " + alarm.toString());
                }
                sendSpecificTerminal(initLoadInfo.getTermId(), alarm);

            } catch (EscapeBusinessComponentException e) {
                throw e;
            }
        }

        // 配信する共有警報が存在する場合
        if (kyoyuDetailAl.size() > 0) {
            try {
                // 共有警報電文を送信
                alarm.setDetailList(kyoyuDetailAl);

                alarm.setMessageId(AlarmBO.MESSAGE_ID);
                alarm.setMessageKind(MessageKindConstants.LOAD_COM_ALARM);
                setCommonHeader(alarm, initLoadInfo, opcSbtCd);
                if (MHH.isDebug()) {
                    MHH.debug("共有警報 = " + alarm.toString());
                }
                sendSpecificTerminal(initLoadInfo.getTermId(), alarm);

            } catch (EscapeBusinessComponentException e) {
                throw e;
            }
        }
    }

    /**
     * <p>[概 要] 状態変化電文を送信します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CW31-0291 SI 変更</p>
     * @param initLoadInfo 初期ロード情報
     * @param alarm 警報電文ヘッダ
     * @param detailList 状態変化情報リスト(Ｂ系以外)
     * @param detailBkeiList 状態変化情報リスト(Ｂ系)
     * @param opcSbtCd 東西OPC識別CD
     * @throws BusinessComponentException コンポーネント実行例外
     * @throws EscapeBusinessComponentException コンポーネント実行例外
     */
    //protected void sendAlarmStatChg(
    //        InitialLoadingBO initLoadInfo,
    //        AlarmBO alarm,
    //        ArrayList detailList,
    //        int opcSbtCd)
    //        throws BusinessComponentException, EscapeBusinessComponentException {
    protected void sendAlarmStatChg(
            InitialLoadingBO initLoadInfo,
            AlarmBO alarm,
            ArrayList detailList,
            ArrayList detailBkeiList,
            int opcSbtCd)
            throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("<<状態変化情報配信処理>> " + initLoadInfo.getTermId());
        }

        StatChgBO detail;

        alarm.setDetailList(new ArrayList());

        int detailListCount = detailList.size();
        for (int i = 0; i < detailListCount; i++) {
            detail = (StatChgBO)detailList.get(i);

            // 状態変化情報を編集
            editDetailStatChg(detail);

            // 配信有無チェック
            if (checkUtil.checkStatChg(initLoadInfo, alarm, detail, AbstractCheckMonitorSetupUtil.CHECK_STATCHG)) {
                alarm.addDetailList(detail);
            }
        }

        // CW31-0291 SI追加開始
        int detailBkeiListCount = detailBkeiList.size();
        for (int i = 0; i < detailBkeiListCount; i++) {
            detail = (StatChgBO)detailBkeiList.get(i);

            // 状態変化情報(Ｂ系)を編集
            editDetailBkeiStatChg(detail);

            // 配信有無チェック
            if (checkUtil.checkStatChg(initLoadInfo, alarm, detail, AbstractCheckMonitorSetupUtil.CHECK_STATCHG)) {
                alarm.addDetailList(detail);
            }
        }
        // CW31-0291 SI追加終了

        // 配信する状態変化情報が存在する場合
        if (alarm.getDetailList().size() > 0) {
            try {
                // 状態変化情報電文を送信
                alarm.setMessageId(AlarmBO.MESSAGE_ID);
                alarm.setMessageKind(MessageKindConstants.LOAD_STATUS_CHG);
                setCommonHeader(alarm, initLoadInfo, opcSbtCd);
                if (MHH.isDebug()) {
                    MHH.debug("状態変化情報電文 = " + alarm.toString());
                }
                sendSpecificTerminal(initLoadInfo.getTermId(), alarm);

            } catch (EscapeBusinessComponentException e) {
                throw e;
            }
        }
    }

    /**
     * <p>[概 要] 共有警報電文を送信します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param initLoadInfo 初期ロード情報
     * @param billId ビルID
     * @param opcSbtCd 東西OPC識別CD
     * @throws BusinessComponentException コンポーネント実行例外
     * @throws EscapeBusinessComponentException コンポーネント実行例外
     */
    protected void sendAlarmKyoyu(InitialLoadingBO initLoadInfo, String billId, int opcSbtCd)
            throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("<<共有警報配信処理>> " + initLoadInfo.getTermId());
        }

        String useSchemaName = initLoadInfo.getUseSchemaName();

        // 検索パラメータを設定
        PublisherParameterBO param = new PublisherParameterBO();
        param.setBillId(billId);
        // 参照スキーマ名を設定
        param.setUseSchemaName(useSchemaName);

        ArrayList detailAl;

        try {
            // 共有警報を取得
            detailAl = (ArrayList)daoUtil.getSelKyoyuDetail().select(conn, param);

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }

        // 共有警報が存在しない場合
        if (detailAl.size() == 0) {
            return;
        }


        ArrayList resultHeaderAl = new ArrayList();
        AlarmBO alarm;

        // 検索パラメータを設定
        PublisherParameterBO paramSelHeader = new PublisherParameterBO();
        paramSelHeader.setBillId(billId);
        // 参照スキーマ名を設定
        paramSelHeader.setUseSchemaName(useSchemaName);

        try {
            // 警報電文ヘッダを取得
            resultHeaderAl = (ArrayList)daoUtil.getSelHeaderGenStatChg().select(conn, paramSelHeader);

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }

        if (resultHeaderAl.size() > 0) {
            alarm = (AlarmBO)resultHeaderAl.get(0);

        } else {
            //CWK2-0052FC2 修正開始
//            writeErrorLog("LB03002", new String[]{paramSelHeader.getBillId()}, null);
            if (MHH.isDebug()) {
                MHH.debug("共有警報配信処理時の警報電文ヘッダサイズが0以下");
            }
            writeInformationLog("LB03002", new String[]{paramSelHeader.getBillId()});
            //CWK2-0052FC2 修正終了
            return;
        }


        CommonAlarmDetailBO detail;

        int detailListCount = detailAl.size();
        for (int i = 0; i < detailListCount; i++) {
            detail = (CommonAlarmDetailBO)detailAl.get(i);

            // 配信有無チェック
            initLoadInfo.setOpcSbtCd(opcSbtCd);
            if (checkUtil.checkAlarmKyoyu(initLoadInfo, alarm, detail)) {
                // 共有警報を編集
                editDetailKyoyu(detail);

                alarm.addDetailList(detail);
            }
        }

        // 配信する共有警報が存在する場合
        if (alarm.getDetailList().size() > 0) {
            try {
                // 共有警報を送信
                alarm.setMessageId(AlarmBO.MESSAGE_ID);
                alarm.setMessageKind(MessageKindConstants.LOAD_COM_ALARM);
                setCommonHeader(alarm, initLoadInfo, opcSbtCd);
                if (MHH.isDebug()) {
                    MHH.debug("共有警報 = " + alarm.toString());
                }
                sendSpecificTerminal(initLoadInfo.getTermId(), alarm);

            } catch (EscapeBusinessComponentException e) {
                throw e;
            }
        }
    }

    /**
     * <p>[概 要] 警報電文に警報情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param historyInfo 警報履歴情報
     * @return 警報情報
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected AlarmDetailBO makeDetail(AlarmHistoryBO historyInfo)
            throws BusinessComponentException {

        AlarmDetailBO detail = new AlarmDetailBO();

        // 警報履歴情報を警報情報に設定
        detail.setKhafuDt(historyInfo.getKhafuDt());
        detail.setHeHuFlg(historyInfo.getHeHuFlg());
        detail.setMbFlg(historyInfo.getMbFlg());
        detail.setSotiId(historyInfo.getSotiId());
        detail.setSotNm1(historyInfo.getSotNm1());
        detail.setSotNm2(historyInfo.getSotNm2());
        detail.setSSisnkaiCd(historyInfo.getSSisnkaiCd());
        detail.setSSisnkaiNm(historyInfo.getSSisnkaiNm());
        detail.setSisnjgshCd(historyInfo.getSisnjgshCd());
        detail.setSisnjgshNm(historyInfo.getSisnjgshNm());
        detail.setKikiCd(historyInfo.getKikiCd());
        detail.setResikenFlg(historyInfo.getResikenFlg());
        detail.setFloorCd(historyInfo.getFloorCd());
        detail.setFloorNm(historyInfo.getFloorNm());
        detail.setSotiIfCd(historyInfo.getSotiIfCd());
        detail.setGoki(historyInfo.getGoki());
        detail.setUnitSu(historyInfo.getUnitSu());
        detail.setKeihodtSbt(historyInfo.getKeihodtSbt());
        detail.setKeihoSibtCd(historyInfo.getKeihoSibtCd());
        detail.setKeihoSistCd(historyInfo.getKeihoSistCd());
        detail.setKeihousbtCd(historyInfo.getKeihousbtCd());
        detail.setKeihousbtNm(historyInfo.getKeihousbtNm());
        detail.setKyoyuFlg(historyInfo.getKyoyuFlg());
        detail.setKeihouCd(historyInfo.getKeihouCd());
        detail.setKeihouNm(historyInfo.getKeihouNm());
        detail.setTaioubunruiCd(historyInfo.getTaioubunruiCd());
        detail.setTaioubunruiNm(historyInfo.getTaioubunruiNm());
        detail.setTaiocyuFlg(historyInfo.getTaiocyuFlg());
        detail.setSikenFlg(historyInfo.getSikenFlg());
        detail.setSinsetuFlg(historyInfo.getSinsetuFlg());
        detail.setKeihoMskcFlg(historyInfo.getKeihoMskcFlg());
        detail.setTidenmskcFlg(historyInfo.getTidenmskcFlg());
        detail.setHoudenFlg(historyInfo.getHoudenFlg());
        detail.setEnsikenFlg(historyInfo.getEnsikenFlg());
        detail.setTushincFlg(historyInfo.getTushincFlg());
        detail.setBkeiFlg(historyInfo.getBkeiFlg());
        detail.setGykFlg(historyInfo.getGykFlg());
        detail.setTikitansisbtCd(historyInfo.getTikitansisbtCd());
        detail.setKeisokuGid(historyInfo.getKeisokuGid());
        detail.setShindanG(historyInfo.getShindanG());
        detail.setYokukaisbtCd(historyInfo.getYokukaisbtCd());
        detail.setMTroublecFlg(MainDuringTrblFlagConstants.NORMAL);
        // v3_2-365 追加開始
        detail.setSotiTokuInfoFlg(historyInfo.getSotiTokuiInfoUmuFlg());
        detail.setKeihoTokuInfoFlg(historyInfo.getKeihoTokuiInfoUmuFlg());
        // v3_2-365 追加終了

        // 発生警報ID、復旧警報IDを設定
        if (detail.getHeHuFlg() == HeHuFlgConstants.GENERATING) {
            detail.setGenId(historyInfo.getKeihoId());
            detail.setRecvId(historyInfo.getRecvId());

        } else if (detail.getHeHuFlg() == HeHuFlgConstants.RESTORATION) {
            detail.setGenId(historyInfo.getGenId());
            detail.setRecvId(historyInfo.getKeihoId());
        }

        return detail;
    }

    /**
     * <p>[概 要] 多発警報マスク中警報電文を送信します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param initLoadInfo 初期ロード情報
     * @param opcSbtCd 東西OPC識別CD
     * @throws BusinessComponentException コンポーネント実行例外
     * @throws EscapeBusinessComponentException コンポーネント実行例外
     */
    protected void sendAlarmChat(InitialLoadingBO initLoadInfo, int opcSbtCd)
            throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("<<多発マスク中警報警報配信処理>> " + initLoadInfo.getTermId());
        }

        AlarmBO alarm = new AlarmBO();

        ArrayList resultDetailChatGenAl = new ArrayList();
        ArrayList resultDetailAl = new ArrayList();

        PublisherParameterBO paramSelHeader = new PublisherParameterBO();
        ArrayList resultHeaderAl;

        AlarmHistoryBO preDat = new AlarmHistoryBO();
        AlarmHistoryBO currentDat;

        AlarmDetailBO detail;
        AlarmHistoryBO historyInfo;

        try {
            // 多発警報マスク中発生警報を取得
            resultDetailChatGenAl = (ArrayList)daoUtil.getSelChatDetailGen().select(conn, initLoadInfo);
            resultDetailAl.addAll(resultDetailChatGenAl);

            int detailChatGenCount = resultDetailChatGenAl.size();
            for (int i = 0; i < detailChatGenCount; i++) {
                historyInfo = (AlarmHistoryBO)resultDetailChatGenAl.get(i);

                // 多発警報マスク中発生警報に復旧IDが設定されている場合
                if (historyInfo.getRecvId() != PublishingConstants.DB_LONG_NULL) {
                    // 参照スキーマ名を設定
                    historyInfo.setUseSchemaName(initLoadInfo.getUseSchemaName());
                    // 多発警報マスク中発生警報に対応する復旧警報を取得
                    resultDetailAl.addAll(daoUtil.getSelChatDetailRest().select(conn, historyInfo));
                }
            }

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }

        int resultDetailCount = resultDetailAl.size();
        for (int i = 0; i < resultDetailCount; i++) {
            currentDat = (AlarmHistoryBO)resultDetailAl.get(i);

            // 配信有無チェック
            if (!checkUtil.checkAlarmChat(initLoadInfo, currentDat)) {
                continue;
            }

            // ビルIDに差異がある場合
            if (!currentDat.getBillId().equals(preDat.getBillId())) {
                // 配信する確認警報が存在する場合
                if (alarm.getDetailList().size() > 0) {
                    // 警報電文を配信
                    try {
                        alarm.setMessageId(AlarmBO.MESSAGE_ID);
                        alarm.setMessageKind(MessageKindConstants.LOAD_MANY_ALARM);
                        setCommonHeader(alarm, initLoadInfo, opcSbtCd);
                        if (MHH.isDebug()) {
                            MHH.debug("多発警報マスク中警報 = " + alarm.toString());
                        }
                        sendSpecificTerminal(initLoadInfo.getTermId(), alarm);

                    } catch (EscapeBusinessComponentException e) {
                        throw e;
                    }
                }

                // 警報電文ヘッダ情報を取得
                paramSelHeader.setBillId(currentDat.getBillId());
                // 参照スキーマ名を設定
                paramSelHeader.setUseSchemaName(initLoadInfo.getUseSchemaName());
                try {
                    resultHeaderAl = (ArrayList)daoUtil.getSelHeaderGenStatChg().select(conn, paramSelHeader);

                } catch (SQLException e) {
                    throw new BusinessComponentException(e.getMessage(), e);
                }

                if (resultHeaderAl.size() > 0) {
                    alarm = (AlarmBO)resultHeaderAl.get(0);

                } else {
                    //CWK2-0052FC2 修正開始
//                    writeErrorLog("LB03002", new String[]{paramSelHeader.getBillId()}, null);
                    if (MHH.isDebug()) {
                        MHH.debug("多発マスク中警報警報配信処理時の警報電文ヘッダサイズが0以下");
                    }
                    writeInformationLog("LB03002", new String[]{paramSelHeader.getBillId()});
                    //CWK2-0052FC2 修正終了

                    preDat = new AlarmHistoryBO();
                    alarm = new AlarmBO();
                    continue;
                }
            }

            // 警報情報を作成
            detail = makeDetail(currentDat);
            editDetailChat(detail);

            // 計測値を取得
            try {
                // CWIII-0561SI 修正行
                //getMeasThreshold(detail);
                getMeasThreshold(detail, opcSbtCd);

            } catch (BusinessComponentException bcEx) {
                writeFatalErrorLog(bcEx);
            }

            //v2_2-28追加開始
            if (detail.getMeasList().size() > 0) {

                //設定値識別CD変換
                // CWIII-0561SI 修正行
                //rplSikiVal(detail);
                rplSikiVal(detail, opcSbtCd);
            }
            //v2_2-28追加終了

            alarm.addDetailList(detail);

            preDat = currentDat;
        }

        // 配信する確認警報が存在する場合
        if (alarm.getDetailList().size() > 0) {
            // 警報電文を配信
            try {
                alarm.setMessageId(AlarmBO.MESSAGE_ID);
                alarm.setMessageKind(MessageKindConstants.LOAD_MANY_ALARM);
                setCommonHeader(alarm, initLoadInfo, opcSbtCd);
                if (MHH.isDebug()) {
                    MHH.debug("多発警報マスク中警報 = " + alarm.toString());
                }
                sendSpecificTerminal(initLoadInfo.getTermId(), alarm);

            } catch (EscapeBusinessComponentException e) {
                throw e;
            }
        }
    }


    /**
     * <p>[概 要] 停電警報電文を送信します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v2_2-18追加
     * @param initLoadInfo 初期ロード情報
     * @param billId ビルID
     * @param opcSbtCd 東西OPC識別CD
     * @throws BusinessComponentException コンポーネント実行例外
     * @throws EscapeBusinessComponentException コンポーネント実行例外
     */
    protected void sendAlarmPowerfail(InitialLoadingBO initLoadInfo, String billId, int opcSbtCd)
            throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("<<停電電文配信処理>> " + initLoadInfo.getTermId());
        }

        PowerfailBO alarm = new PowerfailBO();
        PowerfailDetailBO detail = new PowerfailDetailBO();
        ResultPowerfailDetailBO resultHahu = new ResultPowerfailDetailBO();
        ResultPowerfailDetailBO resultDetail = new ResultPowerfailDetailBO();

        // ヘッダ情報格納用リスト
        ArrayList resultHeaderAl = new ArrayList();
        // 詳細情報発生復旧警報ＩＤ格納用リスト
        ArrayList resultHahuIdAl = new ArrayList();
        // 詳細情報格納用リスト
        ArrayList resultDetailAl = new ArrayList();
        // ビル階層数格納用リスト
        List resultList = null;

        int count = 0;
        // 受電形態の初期値に商用受電を設定
        int receivedType = RecvElecTypeConstants.BUSINES_RECVELEC;
        // 汎用コードマスタ検索用受電形態
        String receivedTypeKey = BUSINES_RECVELEC;
        String receivedTypeNm = "";

        // 検索パラメータを設定
        PublisherParameterBO param = new PublisherParameterBO();
        param.setBillId(billId);
        param.setTermId(initLoadInfo.getTermId());

        if (MHH.isDebug()) {
            MHH.debug("ビルID【" + param.getBillId() + "】");
        }

        // 参照スキーマ名を設定
        param.setUseSchemaName(initLoadInfo.getUseSchemaName());

        try {
            // 停電警報電文ヘッダを取得
            resultHeaderAl = (ArrayList)daoUtil.getSelHeaderPowerfail().select(conn, param);

            if (resultHeaderAl.isEmpty()) {
                if (MHH.isDebug()) {
                    MHH.debug("停電警報電文配信処理時の警報電文ヘッダサイズが0以下");
                }
                return;
            }

            // 停電ヘッダ情報設定
            alarm = (PowerfailBO)resultHeaderAl.get(0);

            // 停電電文配信有無チェック
            if (!checkUtil.checkPowerfail(initLoadInfo, alarm)) {
                if (MHH.isDebug()) {
                    MHH.debug("[破棄][ビル停電電文配信有無チェック]  " + param.getTermId());
                }
                return;
            }

            if (MHH.isDebug()) {
                MHH.debug("[配信][ビル停電電文配信有無チェック]  " + initLoadInfo.getTermId());
            }

            // ビル階層の件数を取得
            resultList = (List)daoUtil.getSelBilHierarchy().select(conn, param);

            count = ((Integer)resultList.get(0)).intValue();

            // 受電形態を設定
            if (count > 0) {
                receivedTypeKey = SECOND_RECVELEC;
                receivedType    = RecvElecTypeConstants.SECOND_RECVELEC;
            }

            // 受電形態名称を取得
            // CW22-0071 SI変更開始
            //receivedTypeNm = MultipurpCodeManager.getMultipurpCode(conn,
            //        MultipurpCodeManager.RECEIVED_TYPE,
            //        receivedTypeKey,
            //        MultipurpCodeManager.CODE_PROP_NM);
            receivedTypeNm = MultipurpCodeManager.getMultipurpCode(conn,
                    MultipurpCodeManager.RECEIVED_TYPE,
                    receivedTypeKey,
                    MultipurpCodeManager.CODE_PROP1);
            // CW22-0071 SI変更終了

            // 受電形態と受電形態名称を設定
            alarm.setReceivedType(receivedType);
            alarm.setReceivedTypeNm(receivedTypeNm);

            if (MHH.isDebug()) {
                MHH.debug("受電形態【" + alarm.getReceivedType() + "】");
                MHH.debug("受電形態名称【" + alarm.getReceivedTypeNm() + "】");
            }

            // 停電警報最新発生復旧警報ＩＤを取得
            resultHahuIdAl.addAll(daoUtil.getSelPowerfailHahuId().select(conn, param));

            int resultHahuIdCount = resultHahuIdAl.size();

            for (int i = 0; i < resultHahuIdCount; i++) {
                resultHahu = (ResultPowerfailDetailBO)resultHahuIdAl.get(i);

                // パラメータとして最新発生(復旧)IDを設定
                if (resultHahu.getLatestRestId() == NullValueConstants.LONG_NULL) {
                    param.setKeihoId(resultHahu.getLatestGenId());
                } else {
                    param.setKeihoId(resultHahu.getLatestRestId());
                }

                //停電警報詳細情報を取得
                resultDetailAl.addAll(daoUtil.getSelPowerfailDetail().select(conn, param));
            }

            int resultDetailCount = resultDetailAl.size();

            // 詳細件数分、電文編集を行う
            for (int j = 0; j < resultDetailCount; j++) {
                resultDetail = (ResultPowerfailDetailBO)resultDetailAl.get(j);

                // 詳細電文配信有無チェック
                if (!checkUtil.checkPowerfailDetail(initLoadInfo, alarm, resultDetail)) {
                    continue;
                }

                // 停電詳細情報を編集
                detail = editDetailPowerfail(initLoadInfo, alarm, resultDetail);

                // 電文リストに格納
                alarm.addDetailList(detail);
            }

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }

        // 配信する停電情報が存在する場合
        if (!alarm.getDetailList().isEmpty()) {
            try {
                // 停電情報電文を送信
                alarm.setMessageId(PowerfailBO.MESSAGE_ID);
                alarm.setMessageKind(MessageKindConstants.LOAD_POWERFAIL_ALARM);
                setCommonHeader(alarm, initLoadInfo, opcSbtCd);
                if (MHH.isDebug()) {
                    MHH.debug("停電警報電文 = " + alarm.toString());
                }
                sendSpecificTerminal(initLoadInfo.getTermId(), alarm);

            } catch (EscapeBusinessComponentException e) {
                throw e;
            }
        }
    }

    // CWK2-0257PT2 修正開始
//    /**
//     * <p>[概 要] 多発警報マスク有無を判断します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param initLoadInfo 初期ロード情報
//     * @param detail 警報情報
//     * @return 警報リスト
//     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
//     */
//    protected int getManyMaskFlg(InitialLoadingBO initLoadInfo, AlarmDetailBO detail)
//            throws BusinessComponentException {
//
//        SelectClause selClause = new SelectClause();
//        HintClause hintClause = new HintClause();
//        WhereClause where = new WhereClause();
//
//        selClause.clear();
//        hintClause.setComment(HINT_SEL);
//        where.clear();
//
//        where.stringColumn("A_TERM_ID").equal(initLoadInfo.getTermId());
//        where.stringColumn("A_SOTI_ID").equal(detail.getSotiId());
//        where.intColumn("A_KEIHO_SIST_CD").equal(detail.getKeihoSistCd());
//        where.intColumn("A_KEIHO_SIBT_CD").equal(detail.getKeihoSibtCd());
//        where.intColumn("A_KEIHOUSBT_CD").equal(detail.getKeihousbtCd());
//        where.intColumn("A_KEIHOU_CD").equal(detail.getKeihouCd());
//
//        int count = 0;
//        try {
//            count = SimpleSQLExecuter.selectCount(conn, "E_CHATTERING", where, hintClause);
//
//        } catch (SQLException sqlEx) {
//            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
//        }
//
//        if (count > 0) {
//            return ManyMaskFlgConstants.MANY_MASK;
//
//        } else {
//            return ManyMaskFlgConstants.NOT_MANY_MASK;
//        }
//    }
    // CWK2-0257PT2 修正終了

    /**
     * <p>[概 要] 多発警報設定を検索します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
   　* <p>[履 歴] CWK2-0257PT2 対応により追加。</p>
     * @param initLoadInfo 初期ロード情報
     * @param detail 警報情報
     * @return 多発警報設定情報
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected ChatteringInfoBO getChatteringInfo(InitialLoadingBO initLoadInfo, AlarmDetailBO detail)
            throws BusinessComponentException {

        PublisherParameterBO param = new PublisherParameterBO();

        param.setTermId(initLoadInfo.getTermId());
        param.setSotiId(detail.getSotiId());
        param.setKeihoSistCd(detail.getKeihoSistCd());
        param.setKeihoSibtCd(detail.getKeihoSibtCd());
        param.setKeihousbtCd(detail.getKeihousbtCd());
        param.setKeihouCd(detail.getKeihouCd());


        ArrayList resultAl = null;
        SelectChatteringDAO selChatt = new SelectChatteringDAO(FUNCTION_NAME, null);

        try {
            resultAl = (ArrayList)selChatt.select(conn, param);

        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        }

        if (resultAl.size() > 0) {
            return (ChatteringInfoBO)resultAl.get(0);

        } else {
            return null;
        }
    }

    /**
     * <p>[概 要] 計測値を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/12/26 CWIII-0561SI 対応。</p>
     * @param detail 警報情報
     * @param opcSbtCd 東西OPC識別CD
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    // CWIII-0561SI 修正行
    //private void getMeasThreshold(AlarmDetailBO detail)
    private void getMeasThreshold(AlarmDetailBO detail, int opcSbtCd)
            throws BusinessComponentException {

        PublisherParameterBO param = new PublisherParameterBO();

        // CWIII-0561SI 追加行
        param.setOpcSbtCd(opcSbtCd);
        
        try {
            // 警報識別CDが「時間しきい値」の場合
            if (detail.getKeihoSibtCd() == KeihoSibtCdConstants.TIME_THRESHOLD) {
                // 検索パラメータに警報IDを設定
                if (detail.getHeHuFlg() == HeHuFlgConstants.GENERATING) {
                    param.setKeihoId(detail.getGenId());
                } else if (detail.getHeHuFlg() == HeHuFlgConstants.RESTORATION) {
                    param.setKeihoId(detail.getRecvId());
                }

                // 時間しきい値を検索
                detail.setTimeThresholdList(getTimeThresholdList(param));


            // 警報識別CDが「時間しきい値」以外の場合
            } else {
                // 警報情報に計測値グループIDが設定されている場合
                if (detail.getKeisokuGid() != PublishingConstants.DB_LONG_NULL) {
                    // 検索パラメータに計測値グループIDを設定
                    param.setKeisokuGid(detail.getKeisokuGid());

                    // 警報計測値を検索
                    detail.setMeasList(getMeasList(param));
                }
            }

        } catch (BusinessComponentException bcEx) {
            throw bcEx;
        }
    }

    /**
     * <p>[概 要] 時間しきい値履歴を検索します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/12/26 CWIII-0561SI 対応。</p>
     * @param param 配信サーバ用検索パラメータ
     * @return 警報情報
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    private List getTimeThresholdList(PublisherParameterBO param)
            throws BusinessComponentException {

        ArrayList timeThresholdList = new ArrayList();
        ISelectDataAccessObject selTimeSiki;

        // CWIII-0561SI 修正開始
        //if (PublishingUtil.isSvreOpretion()) {
        //    selTimeSiki = new SelectTimeSikiSevereDAO(FUNCTION_NAME, null);
        //} else {
        //    selTimeSiki = new SelectTimeSikiDAO(FUNCTION_NAME, null);
        //}
        selTimeSiki = new SelectTimeSikiDAO(FUNCTION_NAME, null);
        // CWIII-0561SI 修正終了

        try {
            timeThresholdList = (ArrayList)selTimeSiki.select(conn, param);

        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        }

//      CWK2-0053S後 修正開始
//      if (timeThresholdList.size() == 0) {
//          String serchKey = "keihoId=" + Long.toString(param.getKeihoId());
//          writeErrorLog(
//                  NOT_FOUND_DATA,
//                  new String[]{E_TIME_SIKI, serchKey},
//                  null);
//      }
        if (MHH.isDebug()) {
           MHH.debug("時間しきい値履歴データ件数=" + timeThresholdList.size() + ":" + param);
        }
//      CWK2-0053S後 修正終了

        return timeThresholdList;
    }

    /**
     * <p>[概 要] 警報計測値履歴を検索します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/12/26 CWIII-0561SI 対応。</p>
     * @param param 配信サーバ用検索パラメータ
     * @return 警報情報
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    private List getMeasList(PublisherParameterBO param)
            throws BusinessComponentException {

        ArrayList measList = new ArrayList();
        ISelectDataAccessObject selKiKeisokuR;

        // CWIII-0561SI 修正開始
        //if (PublishingUtil.isSvreOpretion()) {
        //    selKiKeisokuR = new SelectKiKeisokuRSevereDAO(FUNCTION_NAME, null);
        //} else {
        //    selKiKeisokuR = new SelectKiKeisokuRDAO(FUNCTION_NAME, null);
        //}
        selKiKeisokuR = new SelectKiKeisokuRDAO(FUNCTION_NAME, null);
        // CWIII-0561SI 修正終了

        try {
            measList = (ArrayList)selKiKeisokuR.select(conn, param);

        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        }

        if (measList.size() == 0) {
            String tableName = E_KIKEISOKUR + " " + E_SETTEI_SBT;
            String serchKey = "keisokuGid=" + Long.toString(param.getKeisokuGid());
            writeErrorLog(
                    NOT_FOUND_DATA,
                    new String[]{tableName, serchKey},
                    null);
        }

        return measList;
    }

    /**
     * <p>[概 要] 電文に電文共通ヘッダを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param csMessage 電文
     * @param initLoadInfo 初期ロード情報
     * @param opcSbtCd 東西OPC識別CD
     */
    protected void setCommonHeader(
            AbstractCsMessage csMessage,
            InitialLoadingBO initLoadInfo,
            int opcSbtCd) {

        csMessage.setClientId(initLoadInfo.getTermId());
        csMessage.setOpcSbtCd(opcSbtCd);
        csMessage.setSenderFunctionId(FUNCTION_ID);
        csMessage.setSenderFunctionName(PublishingFunctionNameConstants.LOADER_ACTION);
        csMessage.setSenderIpAddress(AdhocConfigMap.get(AdhocConfigMapKeys.HOST_ADDRESS));
    }

    /**
     * <p>[概 要] 通信異常マスク中発生警報を編集します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param detail 通信異常マスク中発生警報
     */
    private void editDetailTushinGen(AlarmDetailBO detail) {

        detail.setHeHuFlg(HeHuFlgConstants.GENERATING);
    }

    /**
     * <p>[概 要] 通信異常マスク中警報を編集します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param detail 通信異常マスク中警報
     */
    private void editDetailTushin(AlarmDetailBO detail) {

        detail.setKeihoKakuninFlg(KeihoKakuninFlgConstants.FLAG_OFF);
        detail.setMTroublecFlg(MainDuringTrblFlagConstants.NORMAL);
    }

    /**
     * <p>[概 要] 確認警報を編集します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param detail 確認警報
     * @param historyInfo 確認情報
     */
    private void editDetailConfirm(AlarmDetailBO detail, AlarmHistoryBO historyInfo) {

        // 未確認警報の場合
        if (historyInfo.getMikakuFlg() == MikakuFlgConstants.NOT_CONFIRMED) {
            detail.setKeihoKakuninFlg(KeihoKakuninFlgConstants.FLAG_ON);

        // 確認済警報の場合
        } else {
            detail.setKeihoKakuninFlg(KeihoKakuninFlgConstants.CONFIRMED_GEN);
        }
    }

    /**
     * <p>[概 要] 発生警報を編集します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param detail 発生警報
     */
    private void editDetailGen(AlarmDetailBO detail) {

        detail.setHeHuFlg(HeHuFlgConstants.GENERATING);
        detail.setKeihoKakuninFlg(KeihoKakuninFlgConstants.FLAG_OFF);
        detail.setTaiocyuFlg(TaiocyuFlgConstants.FLG_BEFORE);
        detail.setBkeiFlg(BkeiFlgConstants.FLG_MASK);
        // CW31-0497 SI変更開始
        //detail.setMTroublecFlg(MainDuringTrblFlagConstants.NORMAL);
        
        // 発生警報の警報識別ＣＤが５（通信異常）でかつ、警報識別詳細ＣＤが１５（簡易ＲＥ通信異常）
        if (detail.getKeihoSibtCd() == KeihoSibtCdConstants.COMM_TROUBLE 
                && detail.getKeihoSistCd() == KeihoSistCdConstants.BKUPRE_COMM_ERROR) {
            // Ｍ系異常中フラグに２（Ｂ系監視中）を設定
            detail.setMTroublecFlg(MainDuringTrblFlagConstants.BKUP_MONITORING);
        } else {
            // Ｍ系異常中フラグに０（正常）を設定
            detail.setMTroublecFlg(MainDuringTrblFlagConstants.NORMAL);   
        }
        // CW31-0497 SI変更終了
    }

    /**
     * <p>[概 要] 状態変化情報を編集します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param detail 状態変化情報
     */
    private void editDetailStatChg(StatChgBO detail) {

        detail.setHeHuFlg(HeHuFlgConstants.GENERATING);
        detail.setMTroublecFlg(MainDuringTrblFlagConstants.TROUBLE);
    }

    /**
     * <p>[概 要] 状態変化情報(Ｂ系)を編集します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CW31-0291 SI追加</p>
     * @param detail 状態変化(Ｂ系)情報
     */
    private void editDetailBkeiStatChg(StatChgBO detail) {

        detail.setHeHuFlg(HeHuFlgConstants.GENERATING);
        detail.setMTroublecFlg(MainDuringTrblFlagConstants.BKUP_MONITORING);
    }

    /**
     * <p>[概 要] 多発警報マスク中警報を編集します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param detail 多発警報マスク中警報
     */
    private void editDetailChat(AlarmDetailBO detail) {

        detail.setKeihoKakuninFlg(KeihoKakuninFlgConstants.FLAG_OFF);
        detail.setManyMaskFlg(ManyMaskFlgConstants.MANY_MASK);
    }

    /**
     * <p>[概 要] 共有警報を編集します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param detail 多発警報マスク中警報
     */
    private void editDetailKyoyu(CommonAlarmDetailBO detail) {

        detail.setHeHuFlg(HeHuFlgConstants.GENERATING);
    }

    /**
     * <p>[概 要] 停電警報を編集します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v2_2-18 追加 </p>
     * @param initLoadInfo 初期ロード情報
     * @param resultDetail 停電詳細警報情報
     * @param alarm 停電ヘッダ情報
     * @throws BusinessComponentException コンポーネント実行例外
     * @return detail 停電詳細警報電文情報
     */
    protected PowerfailDetailBO editDetailPowerfail(InitialLoadingBO initLoadInfo , PowerfailBO alarm,
            ResultPowerfailDetailBO resultDetail)
        throws BusinessComponentException {
    
        ArrayList troubleList = new ArrayList();
        // v3_2-365 追加行
        ArrayList bilPowerFailSpecialList = new ArrayList();
        boolean  powerfailKakuflg = true;
    
        PowerfailDetailBO detail = new PowerfailDetailBO();
    
        detail.setFirstGenDate(resultDetail.getFirstGenDate());
        detail.setFirstGenDateFlg(resultDetail.getFirstGenDateFlg());
        detail.setFirstGenId(resultDetail.getFirstGenId());
        detail.setFirstRestId(resultDetail.getFirstRestId());
        detail.setFloorCd(resultDetail.getFloorCd());
        detail.setGyksotiFlg(resultDetail.getGyksotiFlg());
        detail.setHanteiHeHuFlg(NullValueConstants.INT_NULL);
        detail.setKansiId(resultDetail.getKansiId());
        detail.setKeihoSibtCd(resultDetail.getKeihoSibtCd());
        detail.setLatestGenDate(resultDetail.getLatestGenDate());
        detail.setLatestGenDateFlg(resultDetail.getLatestGenDateFlg());
        detail.setLatestGenId(resultDetail.getLatestGenId());
        detail.setLatestRestDate(resultDetail.getLatestRestDate());
        detail.setLatestRestDateFlg(resultDetail.getLatestRestDateFlg());
        detail.setLatestRestId(resultDetail.getLatestRestId());
        detail.setSisnkaiOfficeCd(resultDetail.getSisnkaiOfficeCd());
        detail.setSisnkaiSoCd(resultDetail.getSisnkaiSoCd());
        detail.setSotiIfCd(resultDetail.getSotiIfCd());
        detail.setTaioubunruiCd(resultDetail.getTaioubunruiCd());
        detail.setTaioubunruiNm(resultDetail.getTaioubunruiNm());
        detail.setTeidenNum(resultDetail.getTeidenNum());
        detail.setTotalDtSbt(resultDetail.getTotalDtSbt());
        detail.setTotalSec(resultDetail.getTotalSec());
    
        // 発生復旧フラグ設定
        if (resultDetail.getLatestRestId() != NullValueConstants.LONG_NULL) {
            detail.setHanteiHeHuFlg(HeHuFlgConstants.RESTORATION);
        } else {
            detail.setHanteiHeHuFlg(HeHuFlgConstants.GENERATING);
        }
    
        // M系異常設定
        ISelectDataAccessObject selMTrouble;
        // v3_2-365 追加行
        ISelectDataAccessObject selBilPowerFailSpecial;
        
        //CW22-0343 SI変更開始
        ////CW22-0340 SI変更行
        ////selMTrouble = new SelectTimerCommunicateInfoGenDAO(FUNCTION_NAME, null);
        //selMTrouble = new SelectTimerCommunicateInfoGenDAO(FUNCTION_NAME, null, initLoadInfo.getUseSchemaName());
    
        //try {
        //    // M系異常取得
        //    troubleList = (ArrayList)selMTrouble.select(conn, resultDetail);
        //} catch (SQLException sqlEx) {
        //    throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        //}    
        //// M系異常設定
        //if (!troubleList.isEmpty()) {
        //    detail.setMTroublecFlg(MainDuringTrblFlagConstants.TROUBLE);
        //} else {
        //    detail.setMTroublecFlg(MainDuringTrblFlagConstants.NORMAL);
        //}
        
        // 警報識別ＣＤがマクロ以外の場合、Ｍ系異常発生件数を取得
        if (detail.getKeihoSibtCd() != KeihoSibtCdConstants.MACRO) {
            
            selMTrouble = new SelectTimerCommunicateInfoGenDAO(FUNCTION_NAME, null, initLoadInfo.getUseSchemaName());

            try {
                // M系異常発生件数取得
                troubleList = (ArrayList)selMTrouble.select(conn, resultDetail);
            } catch (SQLException sqlEx) {
                throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
            }

            // M系異常フラグ設定
            if (((Integer)troubleList.get(0)).intValue() > 0) {
                detail.setMTroublecFlg(MainDuringTrblFlagConstants.TROUBLE);    
            } else {
                detail.setMTroublecFlg(MainDuringTrblFlagConstants.NORMAL);
            }
            
        // 警報識別ＣＤがマクロの場合、Ｍ系異常フラグに正常を設定
        } else {
            detail.setMTroublecFlg(MainDuringTrblFlagConstants.NORMAL);
        }
        //CW22-0343 SI変更終了
        
        // v3_2-365 追加開始
        // 停電ビル特異情報有無情報を取得
        selBilPowerFailSpecial = new SelectBilPowerFailSpecialInfoDAO(FUNCTION_NAME, null, initLoadInfo.getUseSchemaName());
        
        // ビルＩＤを設定
        resultDetail.setBillId(alarm.getBillId());

        try {
            // 停電ビル特異情報有無情報件数取得
            bilPowerFailSpecialList = (ArrayList)selBilPowerFailSpecial.select(conn, resultDetail);
        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        }

        // 停電ビル特異情報有無情報設定
        if (((Integer)bilPowerFailSpecialList.get(0)).intValue() > 0) {
            detail.setTokuInfoFlg(TokuiFlgConstants.FLG_ON);    
        } else {
            detail.setTokuInfoFlg(TokuiFlgConstants.FLG_OFF);
        }
        if (MHH.isDebug()) {
            MHH.debug("停電ビル特異情報有無フラグ【" + detail.getTokuInfoFlg() + "】");
        }
        // v3_2-365 追加終了
    
        if (MHH.isDebug()) {
            MHH.debug("M系異常【" + detail.getMTroublecFlg() + "】");
        }
    
        // ビル停電確認フラグ取得
        powerfailKakuflg = checkUtil.getPowerfailKakuflg(initLoadInfo, alarm, resultDetail);
    
        if (MHH.isDebug()) {
            MHH.debug("ビル停電確認フラグ【" + powerfailKakuflg + "】");
        }
        
        // CW22-0147 SI変更開始
        // 初回発生確認フラグ設定
        //if (resultDetail.getFirstGenId() != NullValueConstants.LONG_NULL) {
        //    detail.setFirstGenFlg(setPowerfailKakuflg(powerfailKakuflg));
        //}
        //// 最新発生確認フラグ設定
        //if (resultDetail.getLatestGenId() != NullValueConstants.LONG_NULL) {
        //    detail.setFirstRestFlg(setPowerfailKakuflg(powerfailKakuflg));
        //}
        //// 初回復旧確認フラグ設定
        //if (resultDetail.getFirstRestId() != NullValueConstants.LONG_NULL) {
        //    detail.setLatestGenFlg(setPowerfailKakuflg(powerfailKakuflg));
        //}
        //// 最新復旧確認フラグ設定
        //if (resultDetail.getLatestRestId() != NullValueConstants.LONG_NULL) {
        //    detail.setLatestRestFlg(setPowerfailKakuflg(powerfailKakuflg));
        //}
        
        // 停電確認有りの場合
        if (powerfailKakuflg) {

            if (MHH.isDebug()) {
                MHH.debug("停電確認有り");
            }
            
            // 監視・統制(個別)端末の場合
            // CW22-0159 SI変更開始
            //if ((initLoadInfo.getKansiFlg() == KansiFlagConstants.INDIVIDUAL 
            //        && initLoadInfo.getTermSbt() == UserDivCdConstants.MONITORING_TERMINAL_USER)
            //        || (initLoadInfo.getKansiFlg() == KansiFlagConstants.INDIVIDUAL 
            //                && initLoadInfo.getTermSbt() == UserDivCdConstants.REGULATION_TERMINAL_USER)) {
            if ((initLoadInfo.getKansiFlg() == KansiFlagConstants.INDIVIDUAL 
                    && initLoadInfo.getUserkbnCd() == UserDivCdConstants.MONITORING_TERMINAL_USER)
                    || (initLoadInfo.getKansiFlg() == KansiFlagConstants.INDIVIDUAL 
                            && initLoadInfo.getUserkbnCd() == UserDivCdConstants.REGULATION_TERMINAL_USER)) {
            // CW22-0159 SI変更終了

                if (MHH.isDebug()) {
                    MHH.debug("停電確認有り->監視・統制(個別)端末");
                }
                // 確認日時による、確認フラグ設定処理
                setPowerfailKakuflg(detail,resultDetail);

            // 監視・統制(個別)端末以外の場合
            } else {
                if (MHH.isDebug()) {
                    MHH.debug("停電確認有り->監視・統制(個別)端末以外");
                }
                
                // 初回発生確認フラグ設定
                // 確認済みを設定
                detail.setFirstGenFlg(MikakuFlgConstants.CONFIRMED);
                
                // 初回復旧確認フラグ設定
                // 初回復旧IDがNULLでない場合
                if (resultDetail.getFirstRestId() != NullValueConstants.LONG_NULL) {            
                    // 確認済みを設定
                    detail.setFirstRestFlg(MikakuFlgConstants.CONFIRMED);
                }
                
                // 最新発生確認フラグ設定
                // 確認済みを設定
                detail.setLatestGenFlg(MikakuFlgConstants.CONFIRMED);
                
                // 最新復旧確認フラグ設定
                // 最新復旧IDがNULLでない場合
                if (resultDetail.getLatestRestId() != NullValueConstants.LONG_NULL) {
                    // 確認済みを設定
                    detail.setLatestRestFlg(MikakuFlgConstants.CONFIRMED);
                }
            }
            
        // 停電確認無しの場合
        } else {
            if (MHH.isDebug()) {
                MHH.debug("停電確認無し");
            }
            // 初回発生確認フラグ
            // 確認済みを設定
            detail.setFirstGenFlg(MikakuFlgConstants.CONFIRMED);

            // 初回復旧確認フラグ
            if (resultDetail.getFirstRestId() != NullValueConstants.LONG_NULL) {
                // 確認済みを設定
                detail.setFirstRestFlg(MikakuFlgConstants.CONFIRMED);
            }

            // 最新発生確認フラグ
            // 確認済みを設定
            detail.setLatestGenFlg(MikakuFlgConstants.CONFIRMED);

            // 最新復旧確認フラグ
            if (resultDetail.getLatestRestId() != NullValueConstants.LONG_NULL) {
                // 確認済みを設定
                detail.setLatestRestFlg(MikakuFlgConstants.CONFIRMED);
            }
        }

        // CW22-0147 SI変更終了
    
        if (MHH.isDebug()) {
            MHH.debug("編集後停電電文【" + detail.toString() + "】");
        }
        return detail;
    
    }

    ///**
    // * <p>[概 要] 各確認フラグを設定します。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * <p>[履 歴] v2_2-18 追加
    // *            CW22-0147 SI 削除 </p>
    // * @param kakuFlg ビル停電確認フラグ
    // * @return 確認フラグ
    // */
    //protected int setPowerfailKakuflg(boolean kakuFlg) {
    //    // 確認フラグが「ビル停電確認有り」
    //    if (kakuFlg) {
    //        return MikakuFlgConstants.NOT_CONFIRMED;
    //    } else {
    //        return MikakuFlgConstants.CONFIRMED;
    //    }
    //}
    
    /**
     * <p>[概 要] 各確認フラグを設定します。</p>
     * <p>[詳 細] </p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CW22-0147 SI 追加</p>
     * @param kakuFlg ビル停電確認フラグ
     */
    protected void setPowerfailKakuflg(PowerfailDetailBO detail, ResultPowerfailDetailBO resultDetail ) {
        
        // 初回発生確認フラグ設定
        // 初回発生確認日時がnullの場合
        if (resultDetail.getFirstGenKakuDate() == null) {
            // 未確認を設定
            detail.setFirstGenFlg(MikakuFlgConstants.NOT_CONFIRMED);
            
        // 初回発生確認日時がnull以外の場合
        } else {
            // 確認済みを設定
            detail.setFirstGenFlg(MikakuFlgConstants.CONFIRMED);
        }
        
        // 初回復旧確認フラグ設定
        if (resultDetail.getFirstRestId() != NullValueConstants.LONG_NULL) {
            
            // 初回復旧確認日時がnullの場合
            if (resultDetail.getFirstRestKakuDate() == null) {
                // 未確認を設定
                detail.setFirstRestFlg(MikakuFlgConstants.NOT_CONFIRMED);
                
            // 初回復旧確認日時がnull以外の場合
            } else {
                // 確認済みを設定
                detail.setFirstRestFlg(MikakuFlgConstants.CONFIRMED);
            }
            
        }
        
        // 最新発生確認フラグ設定
        // 最新発生確認日時がnullの場合
        if (resultDetail.getLatestGenKakuDate() == null) {
            // 未確認を設定
            detail.setLatestGenFlg(MikakuFlgConstants.NOT_CONFIRMED);
        // 最新発生確認日時がnull以外の場合
        } else {
            // 確認済みを設定
            detail.setLatestGenFlg(MikakuFlgConstants.CONFIRMED);
        }
        
        // 最新復旧確認フラグ設定
        if (resultDetail.getLatestRestId() != NullValueConstants.LONG_NULL) {
            
            // 最新復旧確認日時がnullの場合
            if (resultDetail.getLatestRestKakuDate() == null) {
                // 未確認を設定
                detail.setLatestRestFlg(MikakuFlgConstants.NOT_CONFIRMED);
                
            // 最新復旧確認日時がnull以外の場合
            } else {
                // 確認済みを設定
                detail.setLatestRestFlg(MikakuFlgConstants.CONFIRMED);
            }
            
        }

    }

    /**
     * <p>[概 要] 検索処理オブジェクト格納クラスを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param initLoadDaoUtil 検索オブジェクト
     */
    protected void setDataAccessObject(IInitialLoadingDaoUtil initLoadDaoUtil) {

        daoUtil = initLoadDaoUtil;
    }

    /**
     * <p>[概 要] 共有警報を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param detail 警報情報
     * @return 共有警報情報
     */
    protected CommonAlarmDetailBO makeCommonDetail(AlarmDetailBO detail) {

        CommonAlarmDetailBO commonDetail = new CommonAlarmDetailBO();

        // CWK2-0294 SI4 修正開始
//        if (detail.getHeHuFlg() == HeHuFlgConstants.GENERATING) {
//            commonDetail.setKeihoId(detail.getGenId());
//
//        } else if (detail.getHeHuFlg() == HeHuFlgConstants.RESTORATION) {
//            commonDetail.setKeihoId(detail.getRecvId());
//        }
        commonDetail.setKeihoId(detail.getGenId());
        // CWK2-0294 SI4 修正終了

        commonDetail.setHeHuFlg(detail.getHeHuFlg());
        commonDetail.setSotiId(detail.getSotiId());
        commonDetail.setSSisnkaiCd(detail.getSSisnkaiCd());
        commonDetail.setKeihousbtCd(detail.getKeihousbtCd());
        commonDetail.setTikitansisbtCd(detail.getTikitansisbtCd());
        commonDetail.setMbFlg(detail.getMbFlg());
        commonDetail.setKeihoSibtCd(detail.getKeihoSibtCd());
        commonDetail.setKeihoSistCd(detail.getKeihoSistCd());

        return commonDetail;
    }

    /**
     * <p>[概 要] 計測値がデータ作成中か判定し、設定値識別CDを変換します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v2_2-28追加</p>
     * <p>[履 歴] 2017/12/26 CWIII-0561SI 対応。</p>
     * @param detail 警報情報
     * @param opcSbtCd 東西OPC識別CD
     * @throws BusinessComponentException コンポーネント実行例外
     */
    // CWIII-0561SI 修正行
    //private void rplSikiVal(AlarmDetailBO detail) throws BusinessComponentException {
    private void rplSikiVal(AlarmDetailBO detail, int opcSbtCd) throws BusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("設定値識別CD変換処理開始");
        }

        AlarmMeasBO measInfo = null;
        ResultSetupStatSbtCdBO statSbtCdInfo = null;

        List list = new ArrayList();
        List statSbtCdList = new ArrayList();
        //CW22-0201 SI追加行
        List measList = new ArrayList();

        // CWIII-0561SI 削除開始
        //Iterator measItr = null;
        //Iterator statSbtCdItr = null;
        // CWIII-0561SI 削除終了

        //CW22-0201 SI追加行
        //計測値リストを取得する
        measList = detail.getMeasList();
        //設定値識別CDを取得する
        // CWIII-0561SI 修正行
        //statSbtCdList = getSetupStatSbtCd(detail);
        statSbtCdList = getSetupStatSbtCd(detail, opcSbtCd);

        //CW22-0201 SI変更開始
        //measItr = detail.getMeasList().iterator();
        //statSbtCdItr = statSbtCdList.iterator();

        //計測値の件数分、設定値識別CDを変換する
        //while (measItr.hasNext()) {
        //    measInfo = (AlarmMeasBO)measItr.next();
        // statSbtCdInfo = (ResultSetupStatSbtCdBO)statSbtCdItr.next();
        //
        //    int setteiJyotai = statSbtCdInfo.getSetupStatSbtCd();
        //    int sikiCd = measInfo.getSetteisbtCd();
        //
        //    if (MHH.isDebug()) {
        //        MHH.debug("設定値状態識別BO   = [" + statSbtCdInfo.toString() + "]");
        //    }
        //
        //    //設定値識別CDを変換、格納する
        //    int setteiSikiCd = setteiJyotai * 100 + sikiCd;
        //    measInfo.setSetteisbtCd(setteiSikiCd);
        //
        //    if (MHH.isDebug()) {
        //        MHH.debug("設定値状態識別CD   = [" + setteiJyotai + "]");
        //        MHH.debug("設定値識別CD       = [" + sikiCd + "]");
        //        MHH.debug("変換後設定値識別CD = [" + measInfo.getSetteisbtCd() + "]");
        //    }
        //
        //    list.add(measInfo);
        //}

        //計測値の件数分、設定値識別CDを変換する
        for(int i = 0; i < measList.size(); i++ ) {
            measInfo = (AlarmMeasBO) measList.get(i);
            // 設定値識別CDを設定
            int sikiCd = measInfo.getSetteisbtCd();

            for (int j = 0; j < statSbtCdList.size(); j++) {
                statSbtCdInfo = (ResultSetupStatSbtCdBO) statSbtCdList.get(j);
                // 設定値状態識別CDを設定
                int setteiJyotai = statSbtCdInfo.getSetupStatSbtCd();
                // 計測値履歴IDが一致していた場合
                if (measInfo.getKeisokuRid() == statSbtCdInfo.getKeisokuRid()) {
                    // 設定値識別CDを変換、格納する。
                    int setteiSikiCd = setteiJyotai * 100 + sikiCd;
                    measInfo.setSetteisbtCd(setteiSikiCd);
                    if (MHH.isDebug()) {
                        MHH.debug("設定値状態識別CD   = [" + setteiJyotai + "]");
                        MHH.debug("設定値識別CD       = [" + sikiCd + "]");
                        MHH.debug("変換後設定値識別CD = [" + measInfo.getSetteisbtCd() + "]");
                    }
                    // リストに格納する。
                    list.add(measInfo);
                    break;
                }
            }
        }
        //CW22-0201 SI変更終了

        //再度リストに格納
        detail.setMeasList(list);

        if (MHH.isDebug()) {
            MHH.debug("設定値識別CD変換処理終了");
        }

    }


    /**
     * <p>[概 要] 設定値状態識別CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v2_2-28追加</p>
     * @param  detail 警報情報
     * @param opcSbtCd 東西OPC識別CD
     * @return resultList 設定状態識別CDリスト
     * @throws BusinessComponentException コンポーネント実行例外
     */
    // CWIII-0561SI 修正行
    //private List getSetupStatSbtCd(AlarmDetailBO detail) throws BusinessComponentException {
    private List getSetupStatSbtCd(AlarmDetailBO detail, int opcSbtCd) throws BusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("設定値状態識別CD取得処理開始");
        }

        ArrayList statSbtList = new ArrayList();
        ISelectDataAccessObject selStatSbtCd;

        // CWIII-0561SI 修正開始
        //if (PublishingUtil.isSvreOpretion()) {
        //    selStatSbtCd = new SelectSetupStatSbtCdSevereDAO(FUNCTION_NAME, null);
        //} else {
        //    selStatSbtCd = new SelectSetupStatSbtCdDAO(FUNCTION_NAME, null);
        //}
        selStatSbtCd = new SelectSetupStatSbtCdDAO(FUNCTION_NAME, null, opcSbtCd);
        // CWIII-0561SI 修正終了


        try {
            //設定値状態識別CDを検索
            statSbtList = (ArrayList)selStatSbtCd.select(conn, detail);

        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        }

        if (MHH.isDebug()) {
            MHH.debug("設定値状態識別CD取得処理終了");
        }

        return statSbtList;
    }


    /**
     * <p>[概 要] 予期できないシステム異常ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e 例外
     */
    private void writeFatalErrorLog(Exception e) {

        FatalErrorLogHelper logHelper = LogUtil.createFatalErrorLogHelper(
                getFunctionName(),
                null,
                new BusinessComponentException(e.getMessage(), e)
                );

        logHelper.writeLog();
    }

    /**
     * <p>[概 要] 情報ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0052FC2 修正により追加</p>
     * @param messageId エラーメッセージID
     * @param strList 置換文字列
     */
    private void writeInformationLog(String messageId, String[] strList) {

        InformationLogHelper logHelper = new InformationLogHelper();
        logHelper.setExecutorName(getFunctionName());
        logHelper.setMessageId(messageId);
        logHelper.setMessageValues(strList);
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] 異常ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param messageId エラーメッセージID
     * @param e 例外
     * @param strList 置換文字列
     */
    private void writeErrorLog(String messageId, String[] strList, Throwable e) {

        ErrorLogHelper logHelper = new ErrorLogHelper();
        logHelper.setException(e);
        logHelper.setExecutorName(getFunctionName());
        logHelper.setMessageId(messageId);
        logHelper.setMessageValues(strList);
        logHelper.writeLog();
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
 * $Log$
 */