package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.initialloadingaction;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.ISelectDataAccessObject;
import jp.co.ntt_f.ops.base.util.db.SelectClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.InitLoadKbnCdConstants;
import jp.co.ntt_f.ops.common.constants.UserDivCdConstants;
import jp.co.ntt_f.ops.common.constants.KeihouSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.TikiTansiSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.KeihouKbnConstants;
import jp.co.ntt_f.ops.common.constants.KTermSbtConstants;
import jp.co.ntt_f.ops.message.cs.termmanage.alarmpublishing.initialloadingaction.InitialLoadingStartBO;
import jp.co.ntt_f.ops.message.cs.termmanage.alarmpublishing.initialloadingaction.AlarmTermKindSetupInfoBO;
import jp.co.ntt_f.ops.publishing.common.constants.InitialLoadingModeConstants;
import jp.co.ntt_f.ops.publishing.common.services.station.InitialLoadingManager;

/**
 * <p>[概 要] 初期ロード処理（警報以外）のコンポーネントクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] 2006/04/06 CWK2-0046SP 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 戸谷 孝太郎
 * @author 2006/4/6 西田 淳 CWK2-0046SP 性能改善
 * @see AbstractInitialLoadingActionBC
 */
public final class InitialLoadingExceptAlarmBC extends AbstractInitialLoadingActionBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: InitialLoadingExceptAlarmBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(InitialLoadingExceptAlarmBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "初期ロード処理（警報以外）";

    /**
     * プログラム名です。
     */
    private static final String PGNAME = "InitialLoadingExceptAlarmBC";

    /**
     * ヒント句 (SELECT) です。
     */
    private static final String HINT_SEL = DBUtil.createSelHintComment(PGNAME);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] コンテキストを指定してインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    protected InitialLoadingExceptAlarmBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] 初期ロード処理（警報以外）を実行します。</p>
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

        ArrayList addPrimeBillList = initLoadBill.getAddPrimeBillList();
        ArrayList addSecondBillList = initLoadBill.getAddSecondBillList();
        ArrayList updPrimeBillList = initLoadBill.getUpdPrimeBillList();
        ArrayList updSecondBillList = initLoadBill.getUpdSecondBillList();
        ArrayList delBillList = initLoadBill.getDelBillList();

        // 初期ロード開始通知を送信
        sendInitialLoadStart(initLoadInfo);

        // 処理対象ビルが存在して、
        // 且つ初期ロードモードが「通常」、「予備端末切替」の場合
        if ((delBillList.size() > 0
                || addPrimeBillList.size() > 0
                || addSecondBillList.size() > 0
                || updPrimeBillList.size() > 0
                || updSecondBillList.size() > 0)
                && (initLoadInfo.getLoadMode().equals(InitialLoadingModeConstants.NORMAL)
                || initLoadInfo.getLoadMode().equals(InitialLoadingModeConstants.SPARE)
                || initLoadInfo.getLoadMode().equals(InitialLoadingModeConstants.DATA_REFLECT))) {

            // 初期ロード区分CDが「全初期ロード」の場合
            if (initLoadInfo.getInitLoadKbnCd() == InitLoadKbnCdConstants.ALL) {
                // ユーザ区分CDが「監視端末」の場合
                if (initLoadInfo.getUserkbnCd() == UserDivCdConstants.MONITORING_TERMINAL_USER
                        || initLoadInfo.getUserkbnCd() == UserDivCdConstants.REGULATION_TERMINAL_USER) {
                    // 監視端末種別CDが「監視端末」の場合
                    if (initLoadInfo.getKtermSbt() == KTermSbtConstants.MONITORING) {
                        // 監視端末監視警報種別、監視端子種別設定情報電文送信処理
                        sendAlarmKindSetupInfoMonitor(initLoadInfo);

                    // 監視端末種別CDが「ピンポイント端末」、もしくは「予備端末」の場合
                    } else {
                        // ピンポイント端末・予備端末監視警報種別、監視端子種別設定情報電文送信処理
                        sendAlarmKindSetupInfoPinSpare(initLoadInfo);
                    }

                // ユーザ区分CDが「お客様端末」の場合
                } else if (initLoadInfo.getUserkbnCd() == UserDivCdConstants.CUSTOMER_USER) {
                    // お客様端末監視警報種別、監視端子種別設定情報電文送信処理
                    sendAlarmKindSetupInfoCustomer(initLoadInfo);
                }
            }
        }

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + " 終了>>>>>>>>");
        }
    }

    /**
     * <p>[概 要] 初期ロード開始通知を送信します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param initLoadInfo 初期ロード情報
     * @throws BusinessComponentException コンポーネント実行例外
     * @throws EscapeBusinessComponentException コンポーネント実行例外
     */
    private void sendInitialLoadStart(InitialLoadingBO initLoadInfo)
            throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("<<初期ロード開始通知送信処理>> " + initLoadInfo.getTermId());
        }

        InitialLoadingStartBO initLoadStartMessage = new InitialLoadingStartBO();
// CWK2-0046SP 追加行
        initLoadStartMessage.setKansiFlg(initLoadInfo.getKansiFlg());

        try {
            setCommonHeader(initLoadStartMessage, initLoadInfo, primeOpcSbtCd);
            sendSpecificTerminal(initLoadInfo.getTermId(), initLoadStartMessage);

// CWK2-0046SP 追加開始
            if (MHH.isDebug()) {
                MHH.debug("初期ロード開始通知電文：" + initLoadStartMessage);
            }
// CWK2-0046SP 追加終了
        } catch (EscapeBusinessComponentException e) {
            throw e;
        }
    }

    /**
     * <p>[概 要] 監視端末の監視警報種別、監視端子種別設定情報電文送信処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param initLoadInfo 初期ロード情報
     * @throws BusinessComponentException コンポーネント実行例外
     * @throws EscapeBusinessComponentException コンポーネント実行例外
     */
    private void sendAlarmKindSetupInfoMonitor(InitialLoadingBO initLoadInfo)
            throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("<<監視端末監視警報種別、監視端子種別設定情報電文送信処理>> " + initLoadInfo.getTermId());
        }

        // 監視警報区分の監視設定を取得
        ArrayList resultAl;
        ISelectDataAccessObject selKnsKeiKbn = new SelectKnsKeiKbnSetupInfoDAO(null);

        try {
            resultAl = (ArrayList)selKnsKeiKbn.select(conn, initLoadInfo);

        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        }


        AlarmTermKindSetupInfoBO setupMessage = new AlarmTermKindSetupInfoBO();

        for (int i = 0; i < resultAl.size(); i++) {
            setKansiKeihouSbtFlgMonitor(setupMessage, ((Integer)resultAl.get(i)).intValue());
        }

        // 監視警報種別・端子種別設定情報電文を送信
        try {
            setCommonHeader(setupMessage, initLoadInfo, primeOpcSbtCd);
            if (MHH.isDebug()) {
                MHH.debug("監視警報種別、監視端子種別設定情報電文 = " + setupMessage.toString());
            }
            sendSpecificTerminal(initLoadInfo.getTermId(), setupMessage);

        } catch (EscapeBusinessComponentException e) {
            throw e;
        }
    }

    /**
     * <p>[概 要] ピンポイント端末・予備端末の監視警報種別、監視端子種別設定情報電文送信処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param initLoadInfo 初期ロード情報
     * @throws BusinessComponentException コンポーネント実行例外
     * @throws EscapeBusinessComponentException コンポーネント実行例外
     */
    private void sendAlarmKindSetupInfoPinSpare(InitialLoadingBO initLoadInfo)
            throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("<<ピンポイント端末・予備端末監視警報種別、監視端子種別設定情報電文送信処理>> " + initLoadInfo.getTermId());
        }

        AlarmTermKindSetupInfoBO setupMessage = new AlarmTermKindSetupInfoBO();

        setupMessage.setSmjFlg(true);
        setupMessage.setMjFlg(true);
        setupMessage.setMnFlg(true);
        setupMessage.setStFlg(true);
        setupMessage.setPowerFailureFlg(true);
        setupMessage.setCommTroubleFlg(true);
        setupMessage.setDtFlg(true);
        setupMessage.setDiFlg(true);
        setupMessage.setUsFlg(true);
        setupMessage.setReTestingFlg(true);


        // 監視警報種別・端子種別設定情報電文を送信
        try {
            setCommonHeader(setupMessage, initLoadInfo, primeOpcSbtCd);
            if (MHH.isDebug()) {
                MHH.debug("監視警報種別、監視端子種別設定情報電文 = " + setupMessage.toString());
            }
            sendSpecificTerminal(initLoadInfo.getTermId(), setupMessage);

        } catch (EscapeBusinessComponentException e) {
            throw e;
        }
    }

    /**
     * <p>[概 要] 監視端末の監視警報種別情報設定処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param setupMessage 警報・端子種別設定情報電文
     * @param keihouKbnCd 監視警報区分CD
     * @throws BusinessComponentException コンポーネント実行例外
     */
    private void setKansiKeihouSbtFlgMonitor(AlarmTermKindSetupInfoBO setupMessage, int keihouKbnCd)
            throws BusinessComponentException {

        // 故障警報の場合
        if (keihouKbnCd == KeihouKbnConstants.TROUBLE) {
            setupMessage.setSmjFlg(true);
            setupMessage.setMjFlg(true);
            setupMessage.setMnFlg(true);
            setupMessage.setStFlg(true);

        // 停電警報の場合
        } else if (keihouKbnCd == KeihouKbnConstants.POWER_FAILURE) {
            setupMessage.setPowerFailureFlg(true);

        // 通信異常警報の場合
        } else if (keihouKbnCd == KeihouKbnConstants.COMM_TROUBLE) {
            setupMessage.setCommTroubleFlg(true);
        }

        setupMessage.setDtFlg(true);
        setupMessage.setDiFlg(true);
        setupMessage.setUsFlg(true);
        setupMessage.setReTestingFlg(true);
    }

    /**
     * <p>[概 要] お客様端末の監視警報種別、監視端子種別設定情報電文送信処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param initLoadInfo 初期ロード情報
     * @throws BusinessComponentException コンポーネント実行例外
     * @throws EscapeBusinessComponentException コンポーネント実行例外
     */
    private void sendAlarmKindSetupInfoCustomer(InitialLoadingBO initLoadInfo)
            throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("<<お客様端末監視警報種別、監視端子種別設定情報電文送信処理>> " + initLoadInfo.getTermId());
        }

        AlarmTermKindSetupInfoBO setupMessage = new AlarmTermKindSetupInfoBO();

        Collection collection = null;
        Iterator it = null;

        HintClause hintClauseSel = new HintClause();
        SelectClause sel = new SelectClause();
        WhereClause where = new WhereClause();


        // 監視警報種別の監視設定を取得
        hintClauseSel.clear();
        hintClauseSel.setComment(HINT_SEL);

        sel.clear();
        sel.column("A_KEIHOUSBT_CD");

        where.clear();
        where.stringColumn("A_TERM_ID").equal(initLoadInfo.getTermId());
        where.intColumn("A_USERKBN_CD").equal(initLoadInfo.getUserkbnCd());

        try {
            collection  = SimpleSQLExecuter.select(conn, "E_KANSI_KEIHOSBT", sel,  where, hintClauseSel);

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }

        it = collection.iterator();
        while (it.hasNext()) {
            Map map = (HashMap)it.next();

            // 警報種別、警報端子種別設定情報電文に監視警報種別の監視設定を設定
            setKansiKeihouSbtFlg(setupMessage, ((BigDecimal)map.get("A_KEIHOUSBT_CD")).intValue());
        }


        // 監視端子種別の監視設定を取得
        hintClauseSel.clear();
        hintClauseSel.setComment(HINT_SEL);

        sel.clear();
        sel.column("A_TIKITANSISBT_CD");

        where.clear();
        where.stringColumn("A_TERM_ID").equal(initLoadInfo.getTermId());
        where.intColumn("A_USERKBN_CD").equal(initLoadInfo.getUserkbnCd());

        try {
            collection  = SimpleSQLExecuter.select(conn, "E_KANSI_TIKISBT", sel,  where, hintClauseSel);

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }

        it = collection.iterator();
        while (it.hasNext()) {
            Map map = (HashMap)it.next();

            // 警報・端子種別設定情報電文に監視端子種別の監視設定を設定
            setKansiTikiTansiSbtFlg(setupMessage, ((BigDecimal)map.get("A_TIKITANSISBT_CD")).intValue());
        }

        // 警報・端子種別設定情報電文を送信
        try {
            setCommonHeader(setupMessage, initLoadInfo, primeOpcSbtCd);
            if (MHH.isDebug()) {
                MHH.debug("監視警報種別、監視端子種別設定情報電文 = " + setupMessage.toString());
            }
            sendSpecificTerminal(initLoadInfo.getTermId(), setupMessage);

        } catch (EscapeBusinessComponentException e) {
            throw e;
        }
    }

    /**
     * <p>[概 要] お客様端末の監視警報種別情報設定処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param setupMessage 警報・端子種別設定情報電文
     * @param keihouSbtCd 監視警報種別CD
     */
    private void setKansiKeihouSbtFlg(AlarmTermKindSetupInfoBO setupMessage, int keihouSbtCd) {

        // SMJの場合
        if (keihouSbtCd == KeihouSbtCdConstants.SMJ) {
            setupMessage.setSmjFlg(true);

        // MJの場合
        } else if (keihouSbtCd == KeihouSbtCdConstants.MJ) {
            setupMessage.setMjFlg(true);

        // 通信異常の場合
        } else if (keihouSbtCd == KeihouSbtCdConstants.COMM_TROUBLE) {
            setupMessage.setCommTroubleFlg(true);

        // 停電の場合
        } else if (keihouSbtCd == KeihouSbtCdConstants.POWER_FAILURE) {
            setupMessage.setPowerFailureFlg(true);

        // MNの場合
        } else if (keihouSbtCd == KeihouSbtCdConstants.MN) {
            setupMessage.setMnFlg(true);

        // STの場合
        } else if (keihouSbtCd == KeihouSbtCdConstants.ST) {
            setupMessage.setStFlg(true);

        // DTの場合
        } else if (keihouSbtCd == KeihouSbtCdConstants.DT) {
            setupMessage.setDtFlg(true);

        // DIの場合
        } else if (keihouSbtCd == KeihouSbtCdConstants.DI) {
            setupMessage.setDiFlg(true);

        // USの場合
        } else if (keihouSbtCd == KeihouSbtCdConstants.US) {
            setupMessage.setUsFlg(true);

        // RE試験中の場合
        } else if (keihouSbtCd == KeihouSbtCdConstants.RE_TESTING) {
            setupMessage.setReTestingFlg(true);
        }
    }

    /**
     * <p>[概 要] 警報・端子種別設定情報電文に監視端子種別の監視設定を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param setupMessage 警報・端子種別設定情報電文
     * @param tikitansiSbtCd 監視端子種別CD
     */
    private void setKansiTikiTansiSbtFlg(AlarmTermKindSetupInfoBO setupMessage, int tikitansiSbtCd) {

        // 蓄電池放電の場合
        if (tikitansiSbtCd == TikiTansiSbtCdConstants.BATTERY_DISCHARGE) {
            setupMessage.setBatteryDischargeFlg(true);

        // 蓄電池充電の場合
        } else if (tikitansiSbtCd == TikiTansiSbtCdConstants.BATTERY_CHARGE) {
            setupMessage.setBatteryChargeFlg(true);

        // エンジン運転の場合
        } else if (tikitansiSbtCd == TikiTansiSbtCdConstants.ENGINE_OPERATION) {
            setupMessage.setEngineOperationFlg(true);

        // エンジン故障の場合
        } else if (tikitansiSbtCd == TikiTansiSbtCdConstants.ENGINE_TROUBLE) {
            setupMessage.setEngineTroubleFlg(true);

        // 劣化判定試験の場合
        } else if (tikitansiSbtCd == TikiTansiSbtCdConstants.REKKA_TEST) {
            setupMessage.setRekkaTestFlg(true);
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
 * $Log: InitialLoadingExceptAlarmBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */