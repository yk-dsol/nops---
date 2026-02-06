package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.initialloadingaction;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.ISelectDataAccessObject;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.UpdateClause;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.LogUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.GykknsFlgConstants;
import jp.co.ntt_f.ops.common.constants.KTermSbtConstants;
import jp.co.ntt_f.ops.common.constants.KansiFlagConstants;
import jp.co.ntt_f.ops.common.constants.KeihoKakuninFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihouSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.MikakuFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.TikiTansiSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.KeihoSibtCdConstants;
import jp.co.ntt_f.ops.common.constants.KeihoSistCdConstants;
import jp.co.ntt_f.ops.common.constants.UserDivCdConstants;
import jp.co.ntt_f.ops.message.cs.common.AlarmBO;
import jp.co.ntt_f.ops.message.cs.common.AlarmDetailBO;
import jp.co.ntt_f.ops.message.cs.common.PowerfailBO;
import jp.co.ntt_f.ops.message.cs.common.PowerfailDetailBO;
import jp.co.ntt_f.ops.message.cs.common.StatChgBO;
import jp.co.ntt_f.ops.message.cs.common.CommonAlarmDetailBO;
import jp.co.ntt_f.ops.message.cs.termmanage.alarmpublishing.initialloadingaction.EngStrgbatInfoBO;
import jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.termpublishing.PowerfailPublisherCountryIndividualBC;
import jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.termpublishing.SelectGykknsFlgDAO;
import jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.termpublishing.SelectKansiKeihoSbtDAO;
import jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.termpublishing.SelectKansiTikiSbtDAO;
import jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.termpublishing.SelectKnsKeiKbnDAO;
import jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.termpublishing.SelectKnsKeiKbnSpareDAO;
import jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.termpublishing.SelectOkKanSetSisnDAO;
import jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.termpublishing.SelectTsKakuSetSisnDAO;
import jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.termpublishing.SelectTsKanSetSisnDAO;
import jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.termpublishing.SelectTsKoAreaDAO;
import jp.co.ntt_f.ops.publishing.common.constants.PublishingConstants;
import jp.co.ntt_f.ops.publishing.common.constants.PublishingFunctionIdConstants;
import jp.co.ntt_f.ops.publishing.common.services.bizobject.PublisherParameterBO;
import jp.co.ntt_f.ops.publishing.common.services.station.AlarmPublisherManager;
import jp.co.ntt_f.ops.publishing.common.services.util.PublishingUtil;
// CWK2-0009PT2 修正開始
import jp.co.ntt_f.ops.common.constants.MbFlgConstants;
// CWK2-0009PT2 修正終了

/**
 * <p>[概 要] 監視設定チェック処理の抽象ユーティルクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] 2005/12/13 CWK2-0290PT 対応。
 *            2006/4/26 CWK2-0046SI4 対応。
 *            2006/5/2 CWK2-0204SI4 対応。
 *            2006/5/23 CWK2-0009PT2 対応。
 *            2007/2/9 v2_2-18 変更
 *            2007/3/6 CW22-0105 SIバグ修正
 *            2007/3/10 CW22-0159 SIバグ修正
 *            2007/4/10 CW22-0316 SIバグ修正</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 戸谷 孝太郎
 * @author 2006/4/26 西田 淳 CWK2-0046SI4 バグ修正
 * @author 2006/5/2 戸谷 孝太郎 CWK2-0204SI4 バグ修正
 * @author 2006/5/23 戸谷 孝太郎 CWK2-0009PT2 バグ修正
 * @author 2007/2/9 山田 直樹 v2_2-18 変更
 * @author 2007/3/6 山田 直樹 CW22-0105 SIバグ修正
 * @author 2007/3/10 山田 直樹 CW22-0159 SIバグ修正
 * @author 2007/4/10 山田 直樹 CW22-0316 SIバグ修正
 */
public abstract class AbstractCheckMonitorSetupUtil {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AbstractCheckMonitorSetupUtil.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(AbstractCheckMonitorSetupUtil.class);

    /**
     * 当クラスを取得するキーです。
     */
    public static final String CHECK_UTIL = "CHECK_UTIL";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "監視設定チェック抽象処理";

    /**
     * DBコネクションです。
     */
    protected final DBConnection conn;

    /**
     * データが無い場合に出力する異常ログのメッセージ ID です。
     */
    protected static final String NOT_FOUND_DATA = "LZ00108";

    /**
     * プログラム名です。
     */
    private static final String PGNAME = "AbstractCheckMonitorSetupUtil";

    /**
     * ヒント句 (UPDATE) です。
     */
    private static final String HINT_UPD = DBUtil.createUpdHintComment(PGNAME);

    /**
     * プライマリ東西OPC識別CDです。
     */
    protected final int primeOpcSbtCd;

    /**
     * セカンダリ東西OPC識別CDです。
     */
    protected final int secondOpcSbtCd;

    /**
     * 警報履歴エンティティのエンティティ名称です。
     */
    private static final String E_KEIHOR = "E_KEIHOR";

    /**
     * 発生警報の配信有無チェック処理の結果が「配信無」であることを示します。
     */
    public static final int PUBLISH_GEN_OFF = 0;

    /**
     * 発生警報の配信有無チェック処理の結果が「配信有」であることを示します。
     */
    public static final int PUBLISH_GEN_ON = 1;

    /**
     * 発生警報の配信有無チェック処理の結果が「配信有（共有警報）」であることを示します。
     */
    public static final int PUBLISH_KYOYU_ON = 9;

    /**
     * チェック対象が「状態変化情報」であることを示します。
     */
    public static final int CHECK_STATCHG = 1;

    /**
     * チェック対象が「警報マスク設定」であることを示します。
     */
    public static final int CHECK_MASK = 2;

    /**
     * 検索結果が「無し」であることを示します。
     */
    public static final int RESULT_NO = 0;

    /**
     * 検索結果が「個別設定有り」であることを示します。
     */
    public static final int RESULT_INDIVIDUAL = 1;

    /**
     * 検索結果が「全設定有り」であることを示します。
     */
    public static final int RESULT_ALL = 2;

    // v2_2-18 追加開始
    /**
     * 監視警報区分エンティティのエンティティ名称です。
     */
    private static final String E_KNS_KEI_KBN = "E_KNS_KEI_KBN";

    /**
     * 監視区域エンティティのエンティティ名称です。
     */
    private static final String E_KANSI_AREA = "E_KANSI_AREA";

    /**
     * 端末管理エンティティのエンティティ名称です。
     */
    private static final String E_TERM = "E_TERM";
    // v2_2-18 追加終了


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] コンテキストを指定してインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    protected AbstractCheckMonitorSetupUtil(BusinessComponentContext context) {

        conn = (DBConnection)context.get(IBusinessComponent.DB_CONNECTION_KEY);
        DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();
        primeOpcSbtCd = dscProxy.getPrimaryOpcSbtCd();
        secondOpcSbtCd = dscProxy.getSecondaryOpcSbtCd();
    }

    /**
     * <p>[概 要] エンジン情報の配信有無を判断します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param initLoadInfo 初期ロード情報
     * @param engBatInfo エンジン情報
     * @return 配信有無
     * @throws BusinessComponentException コンポーネント実行例外
     */
    public boolean checkEngine(
            InitialLoadingBO initLoadInfo, EngStrgbatInfoBO engBatInfo)
            throws BusinessComponentException {

        return true;
    }

    /**
     * <p>[概 要] エンジンの他社資産監視設定有無を検索します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param termId 端末管理ID
     * @param sotiId 監視装置ID
     * @param sSisnkaiCd 監視設備資産管理会社CD
     * @return 配信有無
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    public boolean checkTasSisEng(String termId, String sotiId, int sSisnkaiCd)
            throws BusinessComponentException {
        return true;
    }

    /**
     * <p>[概 要] エンジンの自社、他社の資産監視設定有無を検索します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param initLoadInfo 初期ロード情報
     * @param engBatInfo エンジン情報
     * @return 配信有無
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    public boolean checkSisEngine(
            InitialLoadingBO initLoadInfo, EngStrgbatInfoBO engBatInfo)
            throws BusinessComponentException {

        return true;
    }

    /**
     * <p>[概 要] 蓄電池情報の配信有無を判断します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param initLoadInfo 初期ロード情報
     * @param engBatInfo エンジン情報
     * @return 配信有無
     * @throws BusinessComponentException コンポーネント実行例外
     */
    public boolean checkBat(
            InitialLoadingBO initLoadInfo, EngStrgbatInfoBO engBatInfo)
            throws BusinessComponentException {

        return true;
    }

    /**
     * <p>[概 要] RE情報の監視有無を判断します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param initLoadInfo 初期ロード情報
     * @param reInfo RE情報
     * @return 監視有無
     * @throws BusinessComponentException コンポーネント実行例外
     */
    public boolean checkRe(InitialLoadingBO initLoadInfo, BkupREInfoDetailBO reInfo)
            throws BusinessComponentException {

        return true;
    }

    /**
     * <p>[概 要] 新設設備の監視有無を判断します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0046SI4対応により追加。</p>
     * @param initLoadInfo 初期ロード情報
     * @param detail 発生警報
     * @return 監視有無
     * @throws BusinessComponentException コンポーネント実行例外
     */
    public abstract boolean checkMonitoringNewEquip(
            InitialLoadingBO initLoadInfo,
            AlarmDetailBO detail)
            throws BusinessComponentException;

    /**
     * <p>[概 要] 通信異常マスク中警報の配信有無を判断します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param initLoadInfo 初期ロード情報
     * @param alarm 警報電文ヘッダ情報
     * @param detail 通信異常マスク中警報
     * @return 配信有無
     * @throws BusinessComponentException コンポーネント実行例外
     */
    public abstract boolean checkAlarmTushin(
            InitialLoadingBO initLoadInfo,
            AlarmBO alarm,
            AlarmDetailBO detail)
            throws BusinessComponentException;

    /**
     * <p>[概 要] 確認警報の配信有無を判断します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param initLoadInfo 初期ロード情報
     * @param historyInfo 確認警報
     * @return 配信有無
     * @throws BusinessComponentException コンポーネント実行例外
     */
    public boolean checkAlarmConfirm(InitialLoadingBO initLoadInfo, AlarmHistoryBO historyInfo)
            throws BusinessComponentException {

        return true;
    }

    /**
     * <p>[概 要] 発生警報の配信有無を判断します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param initLoadInfo 初期ロード情報
     * @param alarm 警報電文ヘッダ情報
     * @param detail 発生警報
     * @return 配信有無
     * @throws BusinessComponentException コンポーネント実行例外
     */
    public abstract int checkAlarmGen(
            InitialLoadingBO initLoadInfo,
            AlarmBO alarm,
            AlarmDetailBO detail)
            throws BusinessComponentException;

    /**
     * <p>[概 要] 状態変化情報・警報マスク設定の配信有無を判断します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param initLoadInfo 初期ロード情報
     * @param alarm 警報電文ヘッダ
     * @param detail 状態変化情報・警報マスク設定
     * @param alarmKindCd 警報種別CD
     * @return 配信有無
     * @throws BusinessComponentException コンポーネント実行例外
     */
    public abstract boolean checkStatChg(
            InitialLoadingBO initLoadInfo,
            AlarmBO alarm,
            StatChgBO detail,
            int alarmKindCd)
            throws BusinessComponentException;

    /**
     * <p>[概 要] 多発警報マスク中警報の配信有無を判断します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param initLoadInfo 初期ロード情報
     * @param historyInfo 多発警報マスク中警報
     * @return 配信有無
     * @throws BusinessComponentException コンポーネント実行例外
     */
    public abstract boolean checkAlarmChat(InitialLoadingBO initLoadInfo, AlarmHistoryBO historyInfo)
            throws BusinessComponentException;

    /**
     * <p>[概 要] 共有警報の配信有無を判断します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param initLoadInfo 初期ロード情報
     * @param alarm 警報電文ヘッダ情報
     * @param detail 共有警報
     * @return 配信有無
     * @throws BusinessComponentException コンポーネント実行例外
     */
    public abstract boolean checkAlarmKyoyu(
            InitialLoadingBO initLoadInfo,
            AlarmBO alarm,
            CommonAlarmDetailBO detail)
            throws BusinessComponentException;

    /**
     * <p>[概 要] 警報履歴の配信対象区分を更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo 初期ロード情報オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void updateMikakuFlg(InitialLoadingBO bo)
            throws BusinessComponentException {

        long keihoId = bo.getKeihoId();
        String updEntName = bo.getUseSchemaName() + "E_KEIHOR";

        HintClause hintClauseUpd = new HintClause();
        hintClauseUpd.clear();
        hintClauseUpd.setComment(HINT_UPD);

        UpdateClause updClause = new UpdateClause();
        updClause.clear();
        updClause.intColumn("A_MIKAKU_FLG").setValue(MikakuFlgConstants.CONFIRMED);
        updClause.stringColumn("A_REC_UPDATE_ID").setValue(PublishingFunctionIdConstants.LOADER_ACTION);
        updClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();

        WhereClause where = new WhereClause();
        where.clear();
        where.longColumn("A_KEIHO_ID").equal(keihoId);

        int count = 0;

        try {
            count = SimpleSQLExecuter.update(conn, updEntName, updClause, where, hintClauseUpd, false);

        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        }

        if (MHH.isDebug()) {
            MHH.debug("UPDATE A_MIKAKU_FLG COUNT=" + count);
        }

        if (count == 0) {
            writeErrorLog(FUNCTION_NAME, NOT_FOUND_DATA, new String[]{E_KEIHOR, String.valueOf(keihoId)}, null);
        }
    }

    /**
     * <p>[概 要] 共有警報の配信処理有無を判断します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param detail 警報情報
     * @return 共有警報の配信が必要である場合はtrue、そうでない場合はfalse
     */
    protected boolean checkKyoyu(AlarmDetailBO detail) {

        return (
                (detail.getKeihousbtCd() == KeihouSbtCdConstants.COMM_TROUBLE
                || detail.getKeihousbtCd() == KeihouSbtCdConstants.POWER_FAILURE
                || detail.getTikitansisbtCd() == TikiTansiSbtCdConstants.ENGINE_OPERATION
                // CWK2-0009PT2 修正開始
                //|| detail.getTikitansisbtCd() == TikiTansiSbtCdConstants.ENGINE_TROUBLE)
                || detail.getTikitansisbtCd() == TikiTansiSbtCdConstants.ENGINE_TROUBLE
                || detail.getMbFlg() == MbFlgConstants.BKUPRE)
                // CWK2-0009PT2 修正終了
                && detail.getKeihoSistCd() != KeihoSistCdConstants.SOTI_COMM_ERROR
                && detail.getKeihoSistCd() != KeihoSistCdConstants.SNMP_COMM_ERROR
                // CWK2-0204SI4 修正開始
                //&& detail.getKeihoSistCd() != KeihoSistCdConstants.BKUPRE_COMM_ERROR
                // CWK2-0204SI4 修正終了
                && !(detail.getKeihoSibtCd() == KeihoSibtCdConstants.CHANGE_GROUND
                        && detail.getKeihoSistCd() == KeihoSistCdConstants.MLU_COMM_ERROR));
    }

    /**
     * <p>[概 要] 停電警報の配信処理有無を判断します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v2_2-18 追加
     * @param initLoadInfo 初期ロード情報
     * @param powerfail   停電警報ヘッダ情報
     * @return 停電警報の配信が必要である場合はtrue、そうでない場合はfalse
     * @throws BusinessComponentException コンポーネント例外
     */
    protected boolean checkPowerfail(InitialLoadingBO initLoadInfo , PowerfailBO powerfail) throws BusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("ユーザ区分【" + initLoadInfo.getUserkbnCd() + "】");
        }

        // 検索パラメータを設定
        PublisherParameterBO param = new PublisherParameterBO();

        param.setSitenCd(powerfail.getSitenCd());
        param.setEigyoCd(powerfail.getEigyoCd());
        param.setScCd(powerfail.getScCd());
        param.setBillId(powerfail.getBillId());
        param.setTermId(initLoadInfo.getTermId());
        // CW22-0159 変更行
        //param.setTermSbt(initLoadInfo.getTermSbt());
        param.setTermSbt(initLoadInfo.getUserkbnCd());
        param.setKtermSbt(initLoadInfo.getKtermSbt());
        param.setKeihousbtCd(KeihouSbtCdConstants.POWER_FAILURE);

        // お客様端末
        if (initLoadInfo.getUserkbnCd() == UserDivCdConstants.CUSTOMER_USER) {
            // 監視警報種別の監視設定をチェック
        	// CW22-0159 変更行
        	//if (!checkKeihoSbt(param)) {
            if (!checkKeihoSbtPowerfail(param)) {
                if (MHH.isDebug()) {
                    MHH.debug("[破棄][ビル停電電文配信有無:監視警報種別チェック]  " + initLoadInfo.getTermId());
                }
                return false;
            }

        // 監視端末、統制措置者端末
        } else if (initLoadInfo.getUserkbnCd() == UserDivCdConstants.MONITORING_TERMINAL_USER
                || initLoadInfo.getUserkbnCd() == UserDivCdConstants.REGULATION_TERMINAL_USER) {

            // サービスセンタをチェック
            if (checkSc(param)) {
                if (MHH.isDebug()) {
                    MHH.debug("[破棄][ビル停電電文配信有無:サービスセンタチェック] "
                            + param.getTermId() + "  "
                            + "param = " + param.toString());
                }
                return false;
            }

            return true;

        // 災対、お客様監視、情報表示端末
        } else if (initLoadInfo.getUserkbnCd() == UserDivCdConstants.RESCUE_TERMINAL_USER
                || initLoadInfo.getUserkbnCd() == UserDivCdConstants.CUSTOMER_MONITORING_TERMINAL_USER
                || initLoadInfo.getUserkbnCd() == UserDivCdConstants.INFO_TERMINAL_USER) {

            // 個別監視フラグチェック
            if (initLoadInfo.getKansiFlg() == KansiFlagConstants.INDIVIDUAL) {
                int count = 0;

                // 対象設定用個別区域の監視設定をチェック
                SelectTsKoAreaDAO selTsKoArea = new SelectTsKoAreaDAO(FUNCTION_NAME, null);

                try {
                    count = ((Integer)(((ArrayList)selTsKoArea.select(conn, param)).get(0))).intValue();

                } catch (SQLException sqlEx) {
                    throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
                }

                if (count == 0) {
                    if (MHH.isDebug()) {
                        MHH.debug("[破棄][ビル停電電文配信有無：対象設定用個別区域チェック] "
                                + param.getTermId() + "  "
                                + "param = " + param.toString());
                    }
                    return false;
                }
            }
        }

        return true;

    }

    /**
     * <p>[概 要] 停電警報詳細の配信処理有無を判断します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v2_2-18 追加
     * @param initLoadInfo 初期ロード情報
     * @param powerfail    停電警報ヘッダ情報
     * @param powerfailDetail   停電警報詳細情報
     * @return 停電警報詳細の配信が必要である場合はtrue、そうでない場合はfalse
     * @throws BusinessComponentException コンポーネント例外
     */
    protected boolean checkPowerfailDetail(InitialLoadingBO initLoadInfo , PowerfailBO powerfail ,
            ResultPowerfailDetailBO powerfailDetail) throws BusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("ユーザ区分【" + initLoadInfo.getUserkbnCd() + "】");
        }

        // 検索パラメータを設定
        PublisherParameterBO param = new PublisherParameterBO();

        param.setTermId(initLoadInfo.getTermId());
        // CW22-0159 SI変更開始
        //param.setSSisnkaiCd(initLoadInfo.getSSisnkaiCd());
        //param.setTermSbt(initLoadInfo.getTermSbt());
        param.setSSisnkaiCd(powerfailDetail.getSisnkaiSoCd());
        param.setTermSbt(initLoadInfo.getUserkbnCd());
        // CW22-0159 SI変更終了
        param.setKtermSbt(initLoadInfo.getKtermSbt());
        param.setKeihousbtCd(KeihouSbtCdConstants.POWER_FAILURE);
        param.setScCd(powerfail.getScCd());
        // 警報種別を警報区分へ変換
        param.setKeihouKbn(
                PublishingUtil.changeAlarmKind(KeihouSbtCdConstants.POWER_FAILURE));

        // お客様端末
        if (initLoadInfo.getUserkbnCd() == UserDivCdConstants.CUSTOMER_USER) {

            if (powerfailDetail.getLatestRestId() != NullValueConstants.LONG_NULL) {
                if (MHH.isDebug()) {
                    MHH.debug("[破棄][ビル停電電文配信有無チェック]  " + initLoadInfo.getTermId());
                }
                return false;
            }

            // お客様用監視設備資産管理会社の監視設定をチェック
            int count = 0;
            SelectOkKanSetSisnDAO selOkKanSetSisn = new SelectOkKanSetSisnDAO(FUNCTION_NAME, null);

            try {
                count = ((Integer)((ArrayList)selOkKanSetSisn.select(conn, param)).get(0)).intValue();

            } catch (SQLException sqlEx) {
                throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
            }

            if (count == 0) {
                if (MHH.isDebug()) {
                    MHH.debug("[破棄][お客様監視設備資産管理会社チェック] "
                            + param.getTermId() + "  "
                            + "param = " + param.toString());
                }
                return false;
            }

        // 監視端末、統制措置者端末
        } else if (initLoadInfo.getUserkbnCd() == UserDivCdConstants.MONITORING_TERMINAL_USER
                || initLoadInfo.getUserkbnCd() == UserDivCdConstants.REGULATION_TERMINAL_USER) {

            // 業拡用装置フラグチェック
            if (powerfailDetail.getGyksotiFlg() == GykknsFlgConstants.FLAG_ON) {
                if (MHH.isDebug()) {
                    MHH.debug("[破棄][ビル停電詳細電文配信有無チェック]  " + initLoadInfo.getTermId());
                }
                return false;
            }

            // 停電警報確認フラグ ※初期値は「確認無し」
            int kakuninFlg = KeihoKakuninFlgConstants.FLAG_OFF;
            // 個別監視フラグチェック
            if (initLoadInfo.getKansiFlg() == KansiFlagConstants.INDIVIDUAL) {

                List resultAl = null;

                if (MHH.isDebug()) {
                    MHH.debug("監視端末種別CD【" + param.getKtermSbt() + "】");
                }
                // 監視端末の場合
                if (param.getKtermSbt() == KTermSbtConstants.MONITORING) {
                    // 監視警報区分の監視設定をチェック
                    SelectKnsKeiKbnDAO selKnsKeiKbn = new SelectKnsKeiKbnDAO(FUNCTION_NAME, null);

                    try {
                        resultAl = (List)selKnsKeiKbn.select(conn, param);

                    } catch (SQLException sqlEx) {
                        throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
                    }

                    if (resultAl.size() > 0) {
                        kakuninFlg = ((Integer)resultAl.get(0)).intValue();

                    } else {
                        String serchKey =
                            "kansiPCd=" + PublishingConstants.NEWEST_KANSIP_CD
                            + " termId=" + param.getTermId()
                            + " keihoKbn=" + param.getKeihouKbn();
                        writeErrorLog(FUNCTION_NAME, NOT_FOUND_DATA, new String[]{E_KNS_KEI_KBN, serchKey}, null);
                    }

                // 予備端末の場合
                } else if (param.getKtermSbt() == KTermSbtConstants.SPARE) {
                    // 監視警報区分の監視設定をチェック
                    SelectKnsKeiKbnSpareDAO selKnsKeiSpareKbn = new SelectKnsKeiKbnSpareDAO(FUNCTION_NAME, null);

                    try {
                        resultAl = (List)selKnsKeiSpareKbn.select(conn, param);

                    } catch (SQLException sqlEx) {
                        throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
                    }

                    if (resultAl.size() > 0) {
                        int len = resultAl.size();
                        for (int i = 0; i < len; i++) {
                            // 警報確認フラグの値が「確認」の場合
                            if (((Integer)resultAl.get(i)).intValue() == KeihoKakuninFlgConstants.FLAG_ON) {
                                kakuninFlg = KeihoKakuninFlgConstants.FLAG_ON;
                            }
                        }

                    } else {
                        String tableName = E_KNS_KEI_KBN + " "
                                + E_KANSI_AREA + " "
                                + E_TERM;
                        String serchKey =
                            "scCd=" + param.getScCd()
                            + " kansiPCd=" + PublishingConstants.NEWEST_KANSIP_CD
                            + " keihoKbn=" + param.getKeihouKbn()
                            + " termId=" + param.getTermId();
                        writeErrorLog(FUNCTION_NAME, NOT_FOUND_DATA, new String[]{tableName, serchKey}, null);
                    }

                // ピンポイント端末の場合
                } else if (param.getKtermSbt() == KTermSbtConstants.PINPOINT) {

                    kakuninFlg = KeihoKakuninFlgConstants.FLAG_ON;
                }


            } else {
                // 監視警報種別の監視設定をチェック
            	// CW22-0159 変更行
            	//if (checkKeihoSbt(param)) {
                if (checkKeihoSbtPowerfail(param)) {
                    kakuninFlg = KeihoKakuninFlgConstants.FLAG_ON;
                }
            }

            // 停電確認フラグを格納
            powerfailDetail.setPowerfailKakuFlg(kakuninFlg);

            // CW22-0105 SI変更開始
			//// 最新復旧ＩＤがnullでなく、確認フラグが有りの場合
			//if (powerfailDetail.getLatestRestId() != NullValueConstants.LONG_NULL
			//        && kakuninFlg == KeihoKakuninFlgConstants.FLAG_ON) {
			//    if (MHH.isDebug()) {
			//        MHH.debug("[破棄][ビル停電詳細電文配信有無チェック]  " + initLoadInfo.getTermId());
			//    }
			//    return false;
			//}

            // 個別監視フラグが個別の場合
            if (initLoadInfo.getKansiFlg() == KansiFlagConstants.INDIVIDUAL) {
                // 最新復旧ＩＤがnullでなく、確認フラグが有りでない場合
                if (powerfailDetail.getLatestRestId() != NullValueConstants.LONG_NULL
                        && kakuninFlg != KeihoKakuninFlgConstants.FLAG_ON) {
                    if (MHH.isDebug()) {
                        MHH.debug("[破棄][ビル停電詳細電文配信有無チェック]  " + initLoadInfo.getTermId());
                    }
                    return false;
                }
            // 個別監視フラグが個別以外の場合
            } else {
                // 最新復旧ＩＤがnullでない場合
                if (powerfailDetail.getLatestRestId() != NullValueConstants.LONG_NULL) {
                    if (MHH.isDebug()) {
                        MHH.debug("[破棄][ビル停電詳細電文配信有無チェック]  " + initLoadInfo.getTermId());
                    }
                    return false;
                }
            }
            // CW22-0105 SI変更終了

        // 災対、お客様監視、情報表示端末
        } else if (initLoadInfo.getUserkbnCd() == UserDivCdConstants.RESCUE_TERMINAL_USER
                || initLoadInfo.getUserkbnCd() == UserDivCdConstants.CUSTOMER_MONITORING_TERMINAL_USER
                || initLoadInfo.getUserkbnCd() == UserDivCdConstants.INFO_TERMINAL_USER) {

            // 最新復旧警報ＩＤが設定されている場合
            if (powerfailDetail.getLatestRestId() != NullValueConstants.LONG_NULL) {
                // お客様監視端末かつ業拡フラグが業拡の場合以外
                if (initLoadInfo.getUserkbnCd() != UserDivCdConstants.CUSTOMER_MONITORING_TERMINAL_USER
                		//CW22-0316 SI変更行
                		//|| powerfail.getGyokakuFlg() != GykknsFlgConstants.FLAG_ON) {
                        || powerfailDetail.getGyksotiFlg() != GykknsFlgConstants.FLAG_ON) {
                    if (MHH.isDebug()) {
                        MHH.debug("[破棄][ビル停電詳細電文配信有無チェック]  " + initLoadInfo.getTermId());
                    }
                    return false;
                }
                
            }

            // 監視フラグが個別の場合
            if (initLoadInfo.getKansiFlg() == KansiFlagConstants.INDIVIDUAL) {
                // 対象設定用監視設備資産管理会社の監視設定有無検索
                if (!checkKanSetSisn(initLoadInfo.getTermId(),
                        initLoadInfo.getUserkbnCd(),
                        param.getSSisnkaiCd())) {
                    if (MHH.isDebug()) {
                        MHH.debug("[破棄][ビル停電詳細電文配信有無チェック]  " + initLoadInfo.getTermId());
                    }
                    return false;
                }
            }
            
            //CW22-0316 SI追加開始
        	//確認フラグ
        	int kakuFlg = KeihoKakuninFlgConstants.FLAG_OFF;
            // 個別監視フラグが個別の場合
            if (initLoadInfo.getKansiFlg() == KansiFlagConstants.INDIVIDUAL) {
                // 対象設定用確認設定に監視設定がされている場合
                if (getTsKoAreaFlg(param)) {
                    // 対象設定用確認設備資産管理会社の監視設定をチェック
                    int count = 0;
                    SelectTsKakuSetSisnDAO selTsKakuSetSisn = new SelectTsKakuSetSisnDAO(FUNCTION_NAME, null);

                    try {
                        count = ((Integer)((ArrayList)selTsKakuSetSisn.select(conn, param)).get(0)).intValue();

                    } catch (SQLException sqlEx) {
                        throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
                    }

                    if (count > 0) {
                        // 監視警報種別の監視設定をチェック
                        if (checkKeihoSbtPowerfail(param)) {
                            if (MHH.isDebug()) {
                                MHH.debug("[ビル停電確認有り][ビル停電警報確認有無チェック]  " + initLoadInfo.getTermId());
                            }
                            kakuFlg = KeihoKakuninFlgConstants.FLAG_ON;
                        } else {
                            if (MHH.isDebug()) {
                                MHH.debug("[ビル停電確認無し][ビル停電警報確認有無チェック]  " + initLoadInfo.getTermId());
                            }
                            kakuFlg = KeihoKakuninFlgConstants.FLAG_OFF;
                        }
                    } else {
                        if (MHH.isDebug()) {
                            MHH.debug("[ビル停電確認無し][ビル停電警報確認有無チェック]  " + initLoadInfo.getTermId());
                        }
                        kakuFlg = KeihoKakuninFlgConstants.FLAG_OFF;
                    }
                // 対象設定用確認設定に監視設定がされていない場合
                } else {
                    if (MHH.isDebug()) {
                        MHH.debug("[ビル停電確認無し][ビル停電警報確認有無チェック]  " + initLoadInfo.getTermId());
                    }
                    kakuFlg =  KeihoKakuninFlgConstants.FLAG_OFF;
                }
            // 個別監視フラグが個別以外の場合
            } else {
                // 警報確認フラグ「警報確認無し」を返却
                if (MHH.isDebug()) {
                    MHH.debug("[ビル停電確認無し][ビル停電警報確認有無チェック]  " + initLoadInfo.getTermId());
                }
                kakuFlg = KeihoKakuninFlgConstants.FLAG_OFF;
            }

            // 最新復旧警報ＩＤが設定されている場合
            if (powerfailDetail.getLatestRestId() != NullValueConstants.LONG_NULL) {
                // お客様監視端末の場合
                if (initLoadInfo.getUserkbnCd() == UserDivCdConstants.CUSTOMER_MONITORING_TERMINAL_USER) {
                    // 停電確認なしの場合
                    if (kakuFlg == KeihoKakuninFlgConstants.FLAG_OFF) {
                    	if (MHH.isDebug()) {
                            MHH.debug("[破棄][ビル停電詳細電文配信有無チェック]  " + initLoadInfo.getTermId());
                        }
                        return false;
                    }
                }
            }
            // 停電確認フラグを格納
            powerfailDetail.setPowerfailKakuFlg(kakuFlg);
            //CW22-0316 SI追加終了
        }
        return true;
    }

    /**
     * <p>[概 要] 停電警報詳細の警報確認有無を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v2_2-18 追加
     * @param initLoadInfo 初期ロード情報
     * @param powerfail    停電警報ヘッダ情報
     * @param powerfailDetail   停電警報詳細情報
     * @return 警報確認有りの場合はtrue、警報確認無しの場合はfalse
     * @throws BusinessComponentException コンポーネント例外
     */
    protected boolean getPowerfailKakuflg(InitialLoadingBO initLoadInfo , PowerfailBO powerfail ,
            ResultPowerfailDetailBO powerfailDetail) throws BusinessComponentException {

    	//CW22-0316 SI削除行
        //// 検索パラメータを設定
        //PublisherParameterBO param = new PublisherParameterBO();

        if (MHH.isDebug()) {
            MHH.debug("ユーザ区分【" + initLoadInfo.getUserkbnCd() + "】");
        }

        //CW22-0316 SI削除開始
        //param.setSitenCd(powerfail.getSitenCd());
        //param.setEigyoCd(powerfail.getEigyoCd());
        //param.setScCd(powerfail.getScCd());
        //param.setBillId(powerfail.getBillId());
        //param.setTermId(initLoadInfo.getTermId());
        //// CW22-0159 SI変更開始
        ////param.setTermSbt(initLoadInfo.getTermSbt());
        ////param.setSSisnkaiCd(initLoadInfo.getSSisnkaiCd());
        //param.setTermSbt(initLoadInfo.getUserkbnCd());
        //param.setSSisnkaiCd(powerfailDetail.getSisnkaiSoCd());
        //// CW22-0159 SI変更終了
        //param.setKeihousbtCd(KeihouSbtCdConstants.POWER_FAILURE);
        //CW22-0316 SI削除終了


        // お客様端末
        if (initLoadInfo.getUserkbnCd() == UserDivCdConstants.CUSTOMER_USER) {
            //警報確認フラグを設定
            AlarmPublisherManager publishManager = AlarmPublisherManager.getInstance();
            if (!publishManager.isConfirmTerm(initLoadInfo.getTermId())) {
                if (MHH.isDebug()) {
                    MHH.debug("[ビル停電確認無し][ビル停電警報確認有無チェック]  " + initLoadInfo.getTermId());
                }
                return false;
            }
        // 監視端末、統制措置者端末
        } else if (initLoadInfo.getUserkbnCd() == UserDivCdConstants.MONITORING_TERMINAL_USER
                || initLoadInfo.getUserkbnCd() == UserDivCdConstants.REGULATION_TERMINAL_USER) {
        	//CW22-0316 SI変更開始
			//// 個別監視フラグが個別の場合
			//if (initLoadInfo.getKansiFlg() == KansiFlagConstants.INDIVIDUAL) {
			//	// CW22-0105 SI変更開始
			//    // ビル停電確認フラグが「確認有り」且つ、最新発生確認日時が設定されている場合
			//	//if (powerfailDetail.getPowerfailKakuFlg() == KeihoKakuninFlgConstants.FLAG_ON
			//	//        && powerfailDetail.getLatestGenKakuDate() != null) {
			//	//    if (MHH.isDebug()) {
			//	//        MHH.debug("[ビル停電確認無し][ビル停電警報確認有無チェック]  " + initLoadInfo.getTermId());
			//	//    }
			//	//    return false;
			//	//} else {
			//	//    if (MHH.isDebug()) {
			//	//        MHH.debug("[ビル停電確認有り][ビル停電警報確認有無チェック]  " + initLoadInfo.getTermId());
			//	//    }
			//	//    return true;
			//	//}
			//	
			//	// ビル停電確認フラグが「確認有り」の場合
			//	if (powerfailDetail.getPowerfailKakuFlg() == KeihoKakuninFlgConstants.FLAG_ON) {
			//		
			//		// 最新復旧警報ＩＤが設定されている場合
			//		if (powerfailDetail.getLatestRestId() != NullValueConstants.LONG_NULL) {
			//            // 最新復旧確認日時が設定されている場合
			//    		if (powerfailDetail.getLatestRestKakuDate() != null) {
			//    			if (MHH.isDebug()) {
			//                    MHH.debug("[ビル停電確認無し][ビル停電警報確認有無チェック]  " + initLoadInfo.getTermId());
			//                }
			//                return false;
			//    		}
			//    	// 最新復旧警報ＩＤが設定されていない場合
			//		} else {
			//            // 最新発生確認日時が設定されている場合
			//    		if (powerfailDetail.getLatestGenKakuDate() != null) {
			//    			if (MHH.isDebug()) {
			//                    MHH.debug("[ビル停電確認無し][ビル停電警報確認有無チェック]  " + initLoadInfo.getTermId());
			//                }
			//                return false;
			//    		}
			//		}
			//		
			//	// ビル停電確認フラグが「確認有り」以外の場合
			//	} else {
			//		if (MHH.isDebug()) {
			//            MHH.debug("[ビル停電確認無し][ビル停電警報確認有無チェック]  " + initLoadInfo.getTermId());
			//        }
			//        return false;
			//	}
			//    // CW22-0105 SI変更終了
			//// CW22-0105 SI変更開始
			////}
			//// 個別監視フラグが個別以外の場合
			//} else {
			//    // ビル停電確認フラグが「確認無し」の場合
			//	if (powerfailDetail.getPowerfailKakuFlg() == KeihoKakuninFlgConstants.FLAG_OFF) {
			//		if (MHH.isDebug()) {
			//            MHH.debug("[ビル停電確認無し][ビル停電警報確認有無チェック]  " + initLoadInfo.getTermId());
			//        }
			//		return false;
			//	}
			//}
			//// CW22-0105 SI変更終了
            
            // ビル停電確認フラグが「確認無し」の場合
        	if (powerfailDetail.getPowerfailKakuFlg() == KeihoKakuninFlgConstants.FLAG_OFF) {
        		if (MHH.isDebug()) {
                    MHH.debug("[ビル停電確認無し][ビル停電警報確認有無チェック]  " + initLoadInfo.getTermId());
                }
        		return false;
        	}
            // CW22-0316 SI変更終了
        // 災対、お客様監視、情報表示端末
        } else if (initLoadInfo.getUserkbnCd() == UserDivCdConstants.RESCUE_TERMINAL_USER
                || initLoadInfo.getUserkbnCd() == UserDivCdConstants.CUSTOMER_MONITORING_TERMINAL_USER
                || initLoadInfo.getUserkbnCd() == UserDivCdConstants.INFO_TERMINAL_USER) {
        	
        	//CW22-0316 SI変更開始
			//// 個別監視フラグが個別の場合
			//if (initLoadInfo.getKansiFlg() == KansiFlagConstants.INDIVIDUAL) {
			//    // 対象設定用確認設定に監視設定がされている場合
			//    if (getTsKoAreaFlg(param)) {
			//        // 対象設定用確認設備資産管理会社の監視設定をチェック
			//        int count = 0;
			//        SelectTsKakuSetSisnDAO selTsKakuSetSisn = new SelectTsKakuSetSisnDAO(FUNCTION_NAME, null);
			//
			//        try {
			//            count = ((Integer)((ArrayList)selTsKakuSetSisn.select(conn, param)).get(0)).intValue();
			//
			//        } catch (SQLException sqlEx) {
			//            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
			//        }
			//
			//        if (count > 0) {
			//            // 監視警報種別の監視設定をチェック
			//        	// CW22-0159 変更行
			//        	//if (checkKeihoSbt(param)) {
			//            if (checkKeihoSbtPowerfail(param)) {
			//                if (MHH.isDebug()) {
			//                    MHH.debug("[ビル停電確認有り][ビル停電警報確認有無チェック]  " + initLoadInfo.getTermId());
			//                }
			//                return true;
			//            } else {
			//                if (MHH.isDebug()) {
			//                    MHH.debug("[ビル停電確認無し][ビル停電警報確認有無チェック]  " + initLoadInfo.getTermId());
			//                }
			//                return false;
			//            }
			//        } else {
			//            if (MHH.isDebug()) {
			//                MHH.debug("[ビル停電確認無し][ビル停電警報確認有無チェック]  " + initLoadInfo.getTermId());
			//            }
			//            return false;
			//        }
			//    // 対象設定用確認設定に監視設定がされていない場合
			//    } else {
			//        if (MHH.isDebug()) {
			//            MHH.debug("[ビル停電確認無し][ビル停電警報確認有無チェック]  " + initLoadInfo.getTermId());
			//        }
			//        return false;
			//    }
			//// 個別監視フラグが個別以外の場合
			//} else {
			//    // 警報確認フラグ「警報確認無し」を返却
			//    if (MHH.isDebug()) {
			//        MHH.debug("[ビル停電確認無し][ビル停電警報確認有無チェック]  " + initLoadInfo.getTermId());
			//    }
			//    return false;
			//
        	//ビル停電確認無しの場合、そのまま確認無しを返却する。
        	if (powerfailDetail.getPowerfailKakuFlg() == KeihoKakuninFlgConstants.FLAG_OFF) {
        		if (MHH.isDebug()) {
                    MHH.debug("[ビル停電確認無し][ビル停電警報確認有無チェック]  " + initLoadInfo.getTermId());
                }
        		return false;
        	}
            //CW22-0316 SI変更終了
        }
        if (MHH.isDebug()) {
            MHH.debug("[ビル停電確認有り][ビル停電警報確認有無チェック]  " + initLoadInfo.getTermId());
        }
        return true;
    }


    /**
     * <p>[概 要] 監視警報種別の監視設定を検索します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v2_2-18 追加
     *            CW22-0159 SIバグ修正</p>
     * @param param 配信サーバ用検索パラメータ
     * @return 監視設定有無
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    // CW22-0159 SI変更開始
    //protected boolean checkKeihoSbt(PublisherParameterBO param)
    //      throws BusinessComponentException {
    protected boolean checkKeihoSbtPowerfail(PublisherParameterBO param)
            throws BusinessComponentException {
    // CW22-0159 SI変更終了

        // 監視警報種別の監視設定をチェック
        int count = 0;
        SelectKansiKeihoSbtDAO selKansiKeihoSbt = new SelectKansiKeihoSbtDAO();

        try {
            count = ((Integer)(((ArrayList)selKansiKeihoSbt.select(conn, param)).get(0))).intValue();

        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        }

        if (MHH.isDebug()) {
            MHH.debug("監視警報種別の監視設定件数【" + count + "】");
        }
        if (count > 0) {
            return true;
        }

        return false;
    }

    /**
     * <p>[概 要] 対象設定用監視設備資産管理会社の監視設定有無を検索します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v2_2-18 追加
     * @param termId 端末管理ID
     * @param sSisnkaiCd 資産管理会社CD
     * @param userkbnCd ユーザ区分CD
     * @return 監視設定 true 有り false 無し
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    private boolean checkKanSetSisn(String termId, int userkbnCd, int sSisnkaiCd)
            throws BusinessComponentException {

        PublisherParameterBO param = new PublisherParameterBO();

        param.setTermId(termId);
        param.setTermSbt(userkbnCd);
        param.setSSisnkaiCd(sSisnkaiCd);

        if (MHH.isDebug()) {
            MHH.debug("端末ＩＤ【" + param.getTermId() + "】");
            MHH.debug("ユーザ区分【" + param.getTermSbt() + "】");
            MHH.debug("資産管理会社ＣＤ【" + param.getSSisnkaiCd() + "】");
        }

        int count = 0;

        ISelectDataAccessObject selTsKanSetSisn = new SelectTsKanSetSisnDAO(FUNCTION_NAME, null);
        try {
            count = ((Integer)((ArrayList)selTsKanSetSisn.select(conn, param)).get(0)).intValue();

        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        }

        if (count == 0) {
            return false;
        }

        return true;
    }

    /**
     * <p>[概 要] 対象設定用確認区域の監視設定を検索します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v2_2-18 追加 </p>
     * @param param 検索パラメータ情報
     * @return 監視設定 true 有り false 無し
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    private boolean getTsKoAreaFlg(PublisherParameterBO param)
            throws BusinessComponentException {

        int count = 0;

        ISelectDataAccessObject selTsKanSetSisn = new SelectTsKanSetSisnDAO(FUNCTION_NAME, null);
        try {
            count = ((Integer)((ArrayList)selTsKanSetSisn.select(conn, param)).get(0)).intValue();

        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        }

        if (count == 0) {
            return false;
        }

        return true;
    }

    /**
     * <p>[概 要] サービスセンタが業拡サービスセンタであるかどうかを判断します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v2_2-18 追加 </p>
     * @param param 配信サーバ用検索パラメータ
     * @return 業拡サービスセンタである場合はtrue、そうでない場合はfalse
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected boolean checkSc(PublisherParameterBO param)
            throws BusinessComponentException {

        // 業拡用監視フラグを取得
        ArrayList resultAl;
        SelectGykknsFlgDAO selGykknsFlg = new SelectGykknsFlgDAO(FUNCTION_NAME, null);

        try {
            resultAl = (ArrayList)selGykknsFlg.select(conn, param);

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }

        if (resultAl.size() > 0) {
            int gykknsFlg = ((Integer)resultAl.get(0)).intValue();

            // 業拡サービスセンタである場合
            if (gykknsFlg == GykknsFlgConstants.FLAG_ON) {
                return true;
            }

        } else {
            writeErrorLog(FUNCTION_NAME, "LZ00108", new String[]{"E_SC", "scCd=" + param.getScCd()}, null);
            throw new BusinessComponentException(null);
        }

        return false;
    }

    /**
     * <p>[概 要] 予期できないシステム異常ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param functionName 機能名称
     * @param e 例外
     */
    protected void writeFatalErrorLog(String functionName, Exception e) {

        FatalErrorLogHelper logHelper = LogUtil.createFatalErrorLogHelper(
                functionName,
                null,
                new BusinessComponentException(e.getMessage(), e)
                );

        logHelper.writeLog();
    }

    /**
     * <p>[概 要] 異常ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param functionName 機能名称
     * @param messageId エラーメッセージID
     * @param e 例外
     * @param strList 置換文字列
     */
    protected void writeErrorLog(String functionName, String messageId, String[] strList, Throwable e) {

        ErrorLogHelper logHelper = new ErrorLogHelper();
        logHelper.setException(e);
        logHelper.setExecutorName(functionName);
        logHelper.setMessageId(messageId);
        logHelper.setMessageValues(strList);
        logHelper.writeLog();
    }
}

/*
 * $Log: AbstractCheckMonitorSetupUtil.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */