package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.initialloadingaction;

import java.sql.SQLException;
import java.util.ArrayList;

import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.util.db.ISelectDataAccessObject;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.KeihoSistCdConstants;
import jp.co.ntt_f.ops.common.constants.KeihouSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.MbFlgConstants;
import jp.co.ntt_f.ops.common.constants.SinsetuFlgConstants;
import jp.co.ntt_f.ops.common.constants.TidenEngSbtConstants;
import jp.co.ntt_f.ops.common.constants.TikiTansiSbtCdConstants;
import jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.termpublishing.SelectKansiTikiSbtDAO;
import jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.termpublishing.SelectKansiKeihoSbtDAO;
import jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.termpublishing.SelectOkKanSetSisnDAO;
import jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.termpublishing.SelectOkKoAreaDAO;
import jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.termpublishing.SelectParentCommTrblSotiMurePrimeDAO;
import jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.termpublishing.SelectParentCommTrblSotiRePrimeDAO;
import jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.termpublishing.SelectParentCommTrblSotiSluPrimeDAO;
import jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.termpublishing.SelectParentCommTrblSotiMureSecondDAO;
import jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.termpublishing.SelectParentCommTrblSotiReSecondDAO;
import jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.termpublishing.SelectParentCommTrblSotiSluSecondDAO;
import jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.termpublishing.SelectChildCommTrblSotiMurePrimeDAO;
import jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.termpublishing.SelectChildCommTrblSotiRePrimeDAO;
import jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.termpublishing.SelectChildCommTrblSotiSluPrimeDAO;
import jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.termpublishing.SelectChildCommTrblSotiMureSecondDAO;
import jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.termpublishing.SelectChildCommTrblSotiReSecondDAO;
import jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.termpublishing.SelectChildCommTrblSotiSluSecondDAO;
import jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.termpublishing.SelectTasSisDAO;
import jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.termpublishing.SelectTasSisEngKaiDAO;
import jp.co.ntt_f.ops.publishing.common.services.bizobject.PublisherParameterBO;
import jp.co.ntt_f.ops.message.cs.common.AlarmBO;
import jp.co.ntt_f.ops.message.cs.common.AlarmDetailBO;
import jp.co.ntt_f.ops.message.cs.common.CommonAlarmDetailBO;
import jp.co.ntt_f.ops.message.cs.common.StatChgBO;
import jp.co.ntt_f.ops.message.cs.termmanage.alarmpublishing.initialloadingaction.EngStrgbatInfoBO;

/**
 * <p>[概 要] お客様端末の監視設定チェックユーティルクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] 2006/4/26 CWK2-0046SI4 対応。
 *            2006/5/2 CWK2-0094SI4 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 戸谷 孝太郎
 * @author 2006/4/26 西田 淳 CWK2-0046SI4 バグ修正
 * @author 2006/5/2 戸谷 孝太郎 CWK2-0094SI4 バグ修正
 * @see AbstractCheckMonitorSetupUtil
 */
public final class CheckMonitorSetupCustomerUtil extends AbstractCheckMonitorSetupUtil {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CheckMonitorSetupCustomerUtil.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(CheckMonitorSetupCustomerUtil.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "お客様端末監視設定チェック処理";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] コンテキストを指定してインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    public CheckMonitorSetupCustomerUtil(BusinessComponentContext context) {
        super(context);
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

        // お客様監視設備資産管理会社の監視設定をチェック
        if (!checkOkKanSetSisn(initLoadInfo.getTermId(), engBatInfo.getSSisnkaiCd())) {
            return false;
        }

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

        // お客様監視設備資産管理会社の監視設定をチェック
        if (checkOkKanSetSisn(initLoadInfo.getTermId(), engBatInfo.getSSisnkaiCd())) {
            return true;
        }

        // 他社資産設定の監視設定をチェック
        if (checkTasSisEng(initLoadInfo.getTermId(), engBatInfo.getSotiId(), engBatInfo.getSSisnkaiCd())) {
            return true;
        }

        return false;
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

        // お客様監視設備資産管理会社の監視設定をチェック
        if (!checkOkKanSetSisn(initLoadInfo.getTermId(), engBatInfo.getSSisnkaiCd())) {
            return false;
        }

        return true;
    }

    /**
     * <p>[概 要] RE情報の配信有無を判断します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param initLoadInfo 初期ロード情報
     * @param reInfo RE情報
     * @return 配信有無
     * @throws BusinessComponentException コンポーネント実行例外
     */
    public boolean checkRe(InitialLoadingBO initLoadInfo, BkupREInfoDetailBO reInfo)
            throws BusinessComponentException {

        // お客様監視設備資産管理会社の監視設定をチェック
        if (!(checkOkKanSetSisn(initLoadInfo.getTermId(), reInfo.getSSisnkaiCd()))) {
            if (MHH.isDebug()) {
                MHH.debug("[破棄][RE情報][お客様監視設備資産管理会社チェック] "
                        + initLoadInfo.getTermId() + "  "
                        + "kanniREId = " + reInfo.getKanniREId()
                        + ", sSisnkaiCd = " + reInfo.getSSisnkaiCd());
            }
            return false;
        }

        if (MHH.isDebug()) {
            MHH.debug("[配信][RE情報]  "
                    + initLoadInfo.getTermId() + "  "
                    + "kanniREId = " + reInfo.getKanniREId());
        }
        return true;
    }

    /**
     * <p>[概 要] 新設設備の監視有無を判断します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0046SI4対応により追加。
     * @param initLoadInfo 初期ロード情報
     * @param detail 発生警報
     * @return 監視有無
     * @throws BusinessComponentException コンポーネント実行例外
     */
    public boolean checkMonitoringNewEquip(
            InitialLoadingBO initLoadInfo,
            AlarmDetailBO detail)
            throws BusinessComponentException {

        // 新設中設備フラグをチェック
        if (detail.getSinsetuFlg() == SinsetuFlgConstants.FLAG_ON) {
            if (MHH.isDebug()) {
                MHH.debug("[破棄][通信異常マスク中警報][新設中設備フラグチェック] "
                        + initLoadInfo.getTermId() + "  "
                        + "genId = " + detail.getGenId()
                        + ", recvId = " + detail.getRecvId()
                        + ", sinsetuFlg = " + detail.getSinsetuFlg());
            }
            return false;
        }

        return true;

    }

    /**
     * <p>[概 要] 通信異常マスク中警報の配信有無を判断します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param initLoadInfo 初期ロード情報
     * @param alarm 警報電文ヘッダ
     * @param detail 通信異常マスク中警報
     * @return 配信有無
     * @throws BusinessComponentException コンポーネント実行例外
     */
    public boolean checkAlarmTushin(
            InitialLoadingBO initLoadInfo,
            AlarmBO alarm,
            AlarmDetailBO detail)
            throws BusinessComponentException {

        // M系・簡易REフラグをチェック
        if (detail.getMbFlg() == MbFlgConstants.BKUPRE) {
            if (MHH.isDebug()) {
                MHH.debug("[破棄][通信異常マスク中警報][M系・簡易REフラグチェック] "
                        + initLoadInfo.getTermId() + "  "
                        + "genId = " + detail.getGenId()
                        + ", recvId = " + detail.getRecvId()
                        + ", mbFlg = " + detail.getMbFlg());
            }
            return false;
        }

//CWK2-0046SI4 削除開始
//        // 新設中設備フラグをチェック
//        if (detail.getSinsetuFlg() == SinsetuFlgConstants.FLAG_ON) {
//            if (MHH.isDebug()) {
//                MHH.debug("[破棄][通信異常マスク中警報][新設中設備フラグチェック] "
//                        + initLoadInfo.getTermId() + "  "
//                        + "genId = " + detail.getGenId()
//                        + ", recvId = " + detail.getRecvId()
//                        + ", sinsetuFlg = " + detail.getSinsetuFlg());
//            }
//            return false;
//        }
//CWK2-0046SI4 削除終了

        // お客様監視設備資産管理会社の監視設定をチェック
        if (!(checkOkKanSetSisn(initLoadInfo.getTermId(), detail.getSSisnkaiCd()))) {
            if (MHH.isDebug()) {
                MHH.debug("[破棄][通信異常マスク中警報][お客様監視設備資産管理会社チェック] "
                        + initLoadInfo.getTermId() + "  "
                        + "genId = " + detail.getGenId()
                        + ", recvId = " + detail.getRecvId()
                        + ", sSisnkaiCd = " + detail.getSSisnkaiCd());
            }
            return false;
        }

        // 検索パラメータを設定
        PublisherParameterBO param = new PublisherParameterBO();

        param.setTermId(initLoadInfo.getTermId());
        param.setTermSbt(initLoadInfo.getUserkbnCd());
        param.setKeihousbtCd(detail.getKeihousbtCd());
        param.setTikitansisbtCd(detail.getTikitansisbtCd());

        // 監視警報種別、監視端子種別をチェック
        if (!(checkKeihoSbt(param))) {
            if (MHH.isDebug()) {
                MHH.debug("[破棄][通信異常マスク中警報][監視警報種別、監視端子種別チェック] "
                        + initLoadInfo.getTermId() + "  "
                        + "genId = " + detail.getGenId()
                        + ", recvId = " + detail.getRecvId()
                        + ", param = " + param.toString());
            }
            return false;
        }

        if (MHH.isDebug()) {
            MHH.debug("[配信][通信異常マスク中警報]  " + initLoadInfo.getTermId()
                    + initLoadInfo.getTermId() + "  "
                    + "genId = " + detail.getGenId()
                    + ", recvId = " + detail.getRecvId());
        }
        return true;
    }

    /**
     * <p>[概 要] 発生警報の配信有無を判断します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param initLoadInfo 初期ロード情報
     * @param alarm 警報電文ヘッダ
     * @param detail 発生警報
     * @return 配信有無
     * @throws BusinessComponentException コンポーネント実行例外
     */
    public int checkAlarmGen(
            InitialLoadingBO initLoadInfo,
            AlarmBO alarm,
            AlarmDetailBO detail)
            throws BusinessComponentException {

        // M系・簡易REフラグをチェック
        if (detail.getMbFlg() == MbFlgConstants.BKUPRE) {
            if (MHH.isDebug()) {
                MHH.debug("[破棄][発生警報][M系・簡易REフラグチェック] "
                        + initLoadInfo.getTermId() + "  "
                        + "genId = " + detail.getGenId()
                        + ", recvId = " + detail.getRecvId()
                        + ", mbFlg = " + detail.getMbFlg());
            }
            return PUBLISH_GEN_OFF;
        }

        // 新設中設備フラグをチェック
        if (detail.getSinsetuFlg() == SinsetuFlgConstants.FLAG_ON) {
            if (MHH.isDebug()) {
                MHH.debug("[破棄][発生警報][新設中設備フラグチェック] "
                        + initLoadInfo.getTermId() + "  "
                        + "genId = " + detail.getGenId()
                        + ", recvId = " + detail.getRecvId()
                        + ", sinsetuFlg = " + detail.getSinsetuFlg());
            }
            return PUBLISH_GEN_OFF;
        }

        // CWK2-0094SI4 修正開始
//        // お客様監視設備資産管理会社の監視設定をチェック
//        if (!(checkOkKanSetSisn(initLoadInfo.getTermId(), detail.getSSisnkaiCd()))) {
//            if (MHH.isDebug()) {
//                MHH.debug("[破棄][発生警報][お客様監視設備資産管理会社チェック] "
//                        + initLoadInfo.getTermId() + "  "
//                        + "genId = " + detail.getGenId()
//                        + ", recvId = " + detail.getRecvId()
//                        + ", sSisnkaiCd = " + detail.getSSisnkaiCd());
//            }
//            // 共有警報の配信有無チェック
//            if (checkKyoyuCustomerGen(initLoadInfo, detail)) {
//                return PUBLISH_KYOYU_ON;
//
//            } else {
//                return PUBLISH_GEN_OFF;
//            }
//        }
//
//        // 検索パラメータを設定
//        PublisherParameterBO param = new PublisherParameterBO();
//
//        param.setTermId(initLoadInfo.getTermId());
//        param.setTermSbt(initLoadInfo.getUserkbnCd());
//        param.setKeihousbtCd(detail.getKeihousbtCd());
//        param.setTikitansisbtCd(detail.getTikitansisbtCd());
//
//        // 監視警報種別、監視端子種別をチェック
//        if (!(checkKeihoSbt(param))) {
//            if (MHH.isDebug()) {
//                MHH.debug("[破棄][発生警報][監視警報種別、監視端子種別チェック] "
//                        + initLoadInfo.getTermId() + "  "
//                        + "genId = " + detail.getGenId()
//                        + ", recvId = " + detail.getRecvId()
//                        + ", param = " + param.toString());
//            }
//            return PUBLISH_GEN_OFF;
//        }

        // 検索パラメータを設定
        PublisherParameterBO param = new PublisherParameterBO();

        param.setTermId(initLoadInfo.getTermId());
        param.setTermSbt(initLoadInfo.getUserkbnCd());
        param.setKeihousbtCd(detail.getKeihousbtCd());
        param.setTikitansisbtCd(detail.getTikitansisbtCd());

        // 監視警報種別、監視端子種別をチェック
        if (!(checkKeihoSbt(param))) {
            if (MHH.isDebug()) {
                MHH.debug("[破棄][発生警報][監視警報種別、監視端子種別チェック] "
                        + initLoadInfo.getTermId() + "  "
                        + "genId = " + detail.getGenId()
                        + ", recvId = " + detail.getRecvId()
                        + ", param = " + param.toString());
            }
            return PUBLISH_GEN_OFF;
        }

        // お客様監視設備資産管理会社の監視設定をチェック
        if (!(checkOkKanSetSisn(initLoadInfo.getTermId(), detail.getSSisnkaiCd()))) {
            if (MHH.isDebug()) {
                MHH.debug("[破棄][発生警報][お客様監視設備資産管理会社チェック] "
                        + initLoadInfo.getTermId() + "  "
                        + "genId = " + detail.getGenId()
                        + ", recvId = " + detail.getRecvId()
                        + ", sSisnkaiCd = " + detail.getSSisnkaiCd());
            }
            // 共有警報の配信有無チェック
            if (checkKyoyuCustomerGen(initLoadInfo, detail)) {
                return PUBLISH_KYOYU_ON;

            } else {
                return PUBLISH_GEN_OFF;
            }
        }
        // CWK2-0094SI4 修正終了

        if (MHH.isDebug()) {
            MHH.debug("[配信][発生警報]  " + initLoadInfo.getTermId()
                    + initLoadInfo.getTermId() + "  "
                    + "genId = " + detail.getGenId()
                    + ", recvId = " + detail.getRecvId());
        }
        return PUBLISH_GEN_ON;
    }

    /**
     * <p>[概 要] 状態変化情報・警報マスク設定の配信有無を判断します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param initLoadInfo 初期情報オブジェクト
     * @param alarm 警報電文ヘッダ
     * @param detail 状態変化情報・警報マスク設定
     * @param alarmKindCd 警報種別CD
     * @return 配信有無
     * @throws BusinessComponentException コンポーネント実行例外
     */
    public boolean checkStatChg(
            InitialLoadingBO initLoadInfo,
            AlarmBO alarm,
            StatChgBO detail,
            int alarmKindCd)
            throws BusinessComponentException {

        // 新設中設備フラグをチェック
        if (detail.getSinsetuFlg() == SinsetuFlgConstants.FLAG_ON) {
            if (MHH.isDebug()) {
                MHH.debug("[破棄][状態変化・警報マスク設定][新設中設備フラグチェック] "
                        + initLoadInfo.getTermId() + "  "
                        + "genId = " + detail.getGenId()
                        + ", recvId = " + detail.getRecvId()
                        + ", sinsetuFlg = " + detail.getSinsetuFlg());
            }
            return false;
        }

        // お客様監視設備資産管理会社の監視設定をチェック
        if (!(checkOkKanSetSisn(initLoadInfo.getTermId(), detail.getSSisnkaiCd()))) {
            if (MHH.isDebug()) {
                MHH.debug("[破棄][状態変化・警報マスク設定][お客様監視設備資産管理会社チェック] "
                        + initLoadInfo.getTermId() + "  "
                        + "genId = " + detail.getGenId()
                        + ", recvId = " + detail.getRecvId()
                        + ", sSisnkaiCd = " + detail.getSSisnkaiCd());
            }
            return false;
        }

        // 処理対象が「状態変化情報」の場合
        if (alarmKindCd == CHECK_STATCHG) {
            // 検索パラメータを設定
            PublisherParameterBO param = new PublisherParameterBO();

            param.setTermId(initLoadInfo.getTermId());
            param.setTermSbt(initLoadInfo.getUserkbnCd());
            param.setKeihousbtCd(detail.getKeihousbtCd());
            param.setTikitansisbtCd(detail.getTikitansisbtCd());

            // 監視警報種別、監視端子種別をチェック
            if (!(checkKeihoSbt(param))) {
                if (MHH.isDebug()) {
                    MHH.debug("[破棄][状態変化・警報マスク設定][監視警報種別、監視端子種別チェック] "
                            + initLoadInfo.getTermId() + "  "
                            + "genId = " + detail.getGenId()
                            + ", recvId = " + detail.getRecvId()
                            + ", param = " + param.toString());
                }
                return false;
            }
        }

        if (MHH.isDebug()) {
            MHH.debug("[配信][状態変化・警報マスク設定]  "
                    + initLoadInfo.getTermId() + "  "
                    + "keihoId = " + initLoadInfo.getKeihoId());
        }
        return true;
    }

    /**
     * <p>[概 要] 多発警報マスク中警報の配信有無を判断します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param initLoadInfo 初期ロード情報
     * @param historyInfo 多発警報マスク中警報
     * @return 配信有無
     * @throws BusinessComponentException コンポーネント実行例外
     */
    public boolean checkAlarmChat(InitialLoadingBO initLoadInfo, AlarmHistoryBO historyInfo)
            throws BusinessComponentException {

        // お客様用監視区域設定の監視設定をチェック
        if (!checkOkKoarea(initLoadInfo, historyInfo)) {
            if (MHH.isDebug()) {
                MHH.debug("[破棄][多発警報マスク中警報][お客様用監視区域設定チェック] "
                        + initLoadInfo.getTermId() + "  "
                        + "keihoId = " + historyInfo.getKeihoId()
                        + ", historyInfo = " + historyInfo.toString());
            }
            return false;
        }

        // M系・簡易REフラグをチェック
        if (historyInfo.getMbFlg() == MbFlgConstants.BKUPRE) {
            if (MHH.isDebug()) {
                MHH.debug("[破棄][多発警報マスク中警報][M系・簡易REフラグチェック] "
                        + initLoadInfo.getTermId() + "  "
                        + "keihoId = " + historyInfo.getKeihoId()
                        + ", mbFlg = " + historyInfo.getMbFlg());
            }
            return false;
        }

        // 新設中設備フラグをチェック
        if (historyInfo.getSinsetuFlg() == SinsetuFlgConstants.FLAG_ON) {
            if (MHH.isDebug()) {
                MHH.debug("[破棄][多発警報マスク中警報][新設中設備フラグチェック] "
                        + initLoadInfo.getTermId() + "  "
                        + "keihoId = " + historyInfo.getKeihoId()
                        + ", sinsetuFlg = " + historyInfo.getSinsetuFlg());
            }
            return false;
        }

        // お客様監視設備資産管理会社の監視設定をチェック
        if (!(checkOkKanSetSisn(initLoadInfo.getTermId(), historyInfo.getSSisnkaiCd()))) {
            if (MHH.isDebug()) {
                MHH.debug("[破棄][多発警報マスク中警報][お客様監視設備資産管理会社チェック] "
                        + initLoadInfo.getTermId() + "  "
                        + "keihoId = " + historyInfo.getKeihoId()
                        + ", sSisnkaiCd = " + historyInfo.getSSisnkaiCd());
            }
            return false;
        }

        // 検索パラメータを設定
        PublisherParameterBO param = new PublisherParameterBO();

        param.setTermId(initLoadInfo.getTermId());
        param.setTermSbt(initLoadInfo.getUserkbnCd());
        param.setKeihousbtCd(historyInfo.getKeihousbtCd());
        param.setTikitansisbtCd(historyInfo.getTikitansisbtCd());

        // 監視警報種別、監視端子種別をチェック
        if (!(checkKeihoSbt(param))) {
            if (MHH.isDebug()) {
                MHH.debug("[破棄][多発警報マスク中警報][監視警報種別、監視端子種別チェック] "
                        + initLoadInfo.getTermId() + "  "
                        + "keihoId = " + historyInfo.getKeihoId()
                        + ", param = " + param.toString());
            }
            return false;
        }

        if (MHH.isDebug()) {
            MHH.debug("[配信][多発警報マスク中警報]  "
                    + initLoadInfo.getTermId() + "  "
                    + "keihoId = " + historyInfo.getKeihoId());
        }
        return true;
    }

    /**
     * <p>[概 要] 共有警報の配信有無を判断します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param initLoadInfo 初期ロード情報
     * @param alarm 警報電文
     * @param detail 共有警報
     * @return 配信有無
     * @throws BusinessComponentException コンポーネント実行例外
     */
    public boolean checkAlarmKyoyu(
            InitialLoadingBO initLoadInfo,
            AlarmBO alarm,
            CommonAlarmDetailBO detail)
            throws BusinessComponentException {

        // M系・簡易REフラグをチェック
        if (detail.getMbFlg() == MbFlgConstants.BKUPRE) {
            if (MHH.isDebug()) {
                MHH.debug("[破棄][共有警報][M系・簡易REフラグチェック] "
                        + initLoadInfo.getTermId() + "  "
                        + "keihoId = " + detail.getKeihoId()
                        + ", mbFlg = " + detail.getMbFlg());
            }
            return false;
        }

        // 新設中設備フラグをチェック
        if (detail.getSinsetuFlg() == SinsetuFlgConstants.FLAG_ON) {
            if (MHH.isDebug()) {
                MHH.debug("[破棄][共有警報][新設中設備フラグチェック] "
                        + initLoadInfo.getTermId() + "  "
                        + "keihoId = " + detail.getKeihoId()
                        + ", sinsetuFlg = " + detail.getSinsetuFlg());
            }
            return false;
        }

        // CWK2-0094SI4 修正開始
//        // お客様監視設備資産管理会社の監視設定をチェック
//        if (checkOkKanSetSisn(initLoadInfo.getTermId(), detail.getSSisnkaiCd())) {
//            // 検索パラメータを設定
//            PublisherParameterBO param = new PublisherParameterBO();
//
//            param.setTermId(initLoadInfo.getTermId());
//            param.setTermSbt(initLoadInfo.getUserkbnCd());
//            param.setKeihousbtCd(detail.getKeihousbtCd());
//            param.setTikitansisbtCd(detail.getTikitansisbtCd());
//
//            // 監視警報種別、監視端子種別をチェック
//            if (!(checkKeihoSbt(param))) {
//                if (MHH.isDebug()) {
//                    MHH.debug("[破棄][通信異常マスク中警報][監視警報種別、監視端子種別チェック] "
//                            + initLoadInfo.getTermId() + "  "
//                            + "keihoId = " + detail.getKeihoId()
//                            + ", param = " + param.toString());
//                }
//                return false;
//            }
//
//        } else {
//            // 共有警報の配信有無チェック
//            if (!checkKyoyuCustomer(initLoadInfo, alarm, detail)) {
//                if (MHH.isDebug()) {
//                    MHH.debug("[破棄][共有警報][お客様監視設備資産管理会社チェック] "
//                            + initLoadInfo.getTermId() + "  "
//                            + "keihoId = " + detail.getKeihoId()
//                            + ", sSisnkaiCd = " + detail.getSSisnkaiCd());
//                }
//                return false;
//            }
//        }

        // 検索パラメータを設定
        PublisherParameterBO param = new PublisherParameterBO();

        param.setTermId(initLoadInfo.getTermId());
        param.setTermSbt(initLoadInfo.getUserkbnCd());
        param.setKeihousbtCd(detail.getKeihousbtCd());
        param.setTikitansisbtCd(detail.getTikitansisbtCd());

        // 監視警報種別、監視端子種別をチェック
        if (!(checkKeihoSbt(param))) {
            if (MHH.isDebug()) {
                MHH.debug("[破棄][通信異常マスク中警報][監視警報種別、監視端子種別チェック] "
                        + initLoadInfo.getTermId() + "  "
                        + "keihoId = " + detail.getKeihoId()
                        + ", param = " + param.toString());
            }
            return false;
        }

        // お客様監視設備資産管理会社の監視設定をチェック
        if (!checkOkKanSetSisn(initLoadInfo.getTermId(), detail.getSSisnkaiCd())) {

            // 共有警報の配信有無チェック
            if (!checkKyoyuCustomer(initLoadInfo, alarm, detail)) {
                if (MHH.isDebug()) {
                    MHH.debug("[破棄][共有警報][お客様監視設備資産管理会社チェック] "
                            + initLoadInfo.getTermId() + "  "
                            + "keihoId = " + detail.getKeihoId()
                            + ", sSisnkaiCd = " + detail.getSSisnkaiCd());
                }
                return false;
            }
        }
        // CWK2-0094SI4 修正終了

        if (MHH.isDebug()) {
            MHH.debug("[配信][共有警報]  " + initLoadInfo.getTermId()
                    + initLoadInfo.getTermId() + "  "
                    + "keihoId = " + detail.getKeihoId());
        }
        return true;
    }

    /**
     * <p>[概 要] 監視警報種別、監視端子種別の監視設定を検索します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param param 配信サーバ用検索パラメータ
     * @return 監視設定有無
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected boolean checkKeihoSbt(PublisherParameterBO param)
            throws BusinessComponentException {

        // 監視警報種別の監視設定をチェック
        int count = 0;
        ISelectDataAccessObject selKansiKeihoSbt = new SelectKansiKeihoSbtDAO();

        try {
            count = ((Integer)(((ArrayList)selKansiKeihoSbt.select(conn, param)).get(0))).intValue();

        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        }

        if (count > 0) {
            return true;

        } else {
            // 監視端子種別の監視設定をチェック
            return checkKidou(param);
        }
    }

    /**
     * <p>[概 要] 監視端子種別の監視設定を検索します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param param 配信サーバ用検索パラメータ
     * @return 監視設定有無
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected boolean checkKidou(PublisherParameterBO param)
            throws BusinessComponentException {

        int count = 0;
        ISelectDataAccessObject selKidou = new SelectKansiTikiSbtDAO(FUNCTION_NAME, null);

        try {
            count = ((Integer)(((ArrayList)selKidou.select(conn, param)).get(0))).intValue();

        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        }

        if (count > 0) {
            return true;
        }

        return false;
    }

    /**
     * <p>[概 要] お客様用監視設備資産管理会社の監視設定有無を検索します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param termId 端末管理ID
     * @param sSisnkaiCd 資産管理会社CD
     * @return 監視設定有無
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    private boolean checkOkKanSetSisn(String termId, int sSisnkaiCd)
            throws BusinessComponentException {

        PublisherParameterBO param = new PublisherParameterBO();

        param.setTermId(termId);
        param.setSSisnkaiCd(sSisnkaiCd);


        int count = 0;

        ISelectDataAccessObject selOkKanSetSisn = new SelectOkKanSetSisnDAO(FUNCTION_NAME, null);
        try {
            count = ((Integer)((ArrayList)selOkKanSetSisn.select(conn, param)).get(0)).intValue();

        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        }

        if (count == 0) {
            return false;
        }

        return true;
    }

    /**
     * <p>[概 要] お客様用個別区域設定の監視設定有無を検索します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param initLoadInfo 初期ロード情報
     * @param historyInfo 警報履歴情報
     * @return 監視設定有無
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    private boolean checkOkKoarea(InitialLoadingBO initLoadInfo, AlarmHistoryBO historyInfo)
            throws BusinessComponentException {

        PublisherParameterBO param = new PublisherParameterBO();

        param.setTermId(initLoadInfo.getTermId());
        param.setSitenCd(historyInfo.getSitenCd());
        param.setEigyoCd(historyInfo.getEigyoCd());
        param.setScCd(historyInfo.getScCd());
        param.setBillId(historyInfo.getBillId());


        int count = 0;

        ISelectDataAccessObject selOkKoArea = new SelectOkKoAreaDAO(FUNCTION_NAME, null);
        try {
            count = ((Integer)(((ArrayList)selOkKoArea.select(conn, param)).get(0))).intValue();

        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        }

        if (count == 0) {
            return false;
        }

        return true;
    }

    /**
     * <p>[概 要] 共有警報の配信有無を判断します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param initLoadInfo 初期ロード情報
     * @param alarm 警報電文
     * @param detail 警報情報
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @return 配信有無
     */
    private boolean checkKyoyuCustomer(
            InitialLoadingBO initLoadInfo,
            AlarmBO alarm,
            CommonAlarmDetailBO detail)
            throws BusinessComponentException {

        // 警報種別CDが「通信異常」の場合
        if (detail.getKeihousbtCd() == KeihouSbtCdConstants.COMM_TROUBLE) {
            // 共有装置有無をチェック
            if (checkSoti(initLoadInfo, alarm, detail)) {
                return true;
            }

        } else {
            // 警報種別CDが「停電」の場合
            if (detail.getKeihousbtCd() == KeihouSbtCdConstants.POWER_FAILURE) {
                // 停電の他社資産設定の監視設定をチェック
                if (checkTasSisTiden(initLoadInfo.getTermId(), detail.getSotiId(), detail.getSSisnkaiCd())) {
                    return true;
                }
            }

            // 地気端子種別CDが「エンジン運転」、「エンジン故障」の場合
            if (detail.getTikitansisbtCd() == TikiTansiSbtCdConstants.ENGINE_OPERATION
                    || detail.getTikitansisbtCd() == TikiTansiSbtCdConstants.ENGINE_TROUBLE) {
                // エンジンの他社資産設定の監視設定をチェック
                if (checkTasSisEng(initLoadInfo.getTermId(), detail.getSotiId(), detail.getSSisnkaiCd())) {
                    return true;
                }
            }
        }

        return false;
    }

    /**
     * <p>[概 要] 共有警報の配信有無を判断します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param initLoadInfo 初期ロード情報
     * @param detail 警報情報
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @return 配信有無
     */
    private boolean checkKyoyuCustomerGen(InitialLoadingBO initLoadInfo, AlarmDetailBO detail)
            throws BusinessComponentException {

        // 警報種別CDが「通信異常」の場合
        if (detail.getKeihousbtCd() == KeihouSbtCdConstants.COMM_TROUBLE) {
            // 共有装置有無をチェック
            if (checkSotiGen(initLoadInfo, detail)) {
                return true;
            }

        } else {
            // 警報種別CDが「停電」の場合
            if (detail.getKeihousbtCd() == KeihouSbtCdConstants.POWER_FAILURE) {
                // 停電の他社資産設定の監視設定をチェック
                if (checkTasSisTiden(initLoadInfo.getTermId(), detail.getSotiId(), detail.getSSisnkaiCd())) {
                    return true;
                }
            }

            // 地気端子種別CDが「エンジン運転」、「エンジン故障」の場合
            if (detail.getTikitansisbtCd() == TikiTansiSbtCdConstants.ENGINE_OPERATION
                    || detail.getTikitansisbtCd() == TikiTansiSbtCdConstants.ENGINE_TROUBLE) {
                // エンジンの他社資産設定の監視設定をチェック
                if (checkTasSisEng(initLoadInfo.getTermId(), detail.getSotiId(), detail.getSSisnkaiCd())) {
                    return true;
                }
            }
        }

        return false;
    }

    /**
     * <p>[概 要] 共有装置有無を判断します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param initLoadInfo 初期ロード情報
     * @param alarm 警報電文
     * @param detail 警報情報
     * @return 配信有無
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    private boolean checkSoti(InitialLoadingBO initLoadInfo,
            AlarmBO alarm,
            CommonAlarmDetailBO detail)
            throws BusinessComponentException {

        // 検索パラメータを設定
        PublisherParameterBO param = new PublisherParameterBO();

        param.setTermId(initLoadInfo.getTermId());
        param.setBillId(alarm.getBillId());
        param.setSotiId(detail.getSotiId());


        ISelectDataAccessObject selCommTrblSoti = null;

        // 警報識別詳細CDが「基板異常」、もしくは「MURE/IMRE通信異常」の場合
        if (detail.getKeihoSistCd() == KeihoSistCdConstants.BASE_ERROR
                || detail.getKeihoSistCd() == KeihoSistCdConstants.MURE_COMM_ERROR) {
            if (initLoadInfo.getOpcSbtCd() == primeOpcSbtCd) {
                selCommTrblSoti = new SelectChildCommTrblSotiMurePrimeDAO(FUNCTION_NAME, null);

            } else {
                selCommTrblSoti = new SelectChildCommTrblSotiMureSecondDAO(FUNCTION_NAME, null);
            }

        // 警報識別詳細CDが「RE通信異常」、もしくは「業務規制」の場合
        } else if (detail.getKeihoSistCd() == KeihoSistCdConstants.RE_COMM_ERROR
                    || detail.getKeihoSistCd() == KeihoSistCdConstants.BIZ_RGLT) {
            if (initLoadInfo.getOpcSbtCd() == primeOpcSbtCd) {
                selCommTrblSoti = new SelectChildCommTrblSotiRePrimeDAO(FUNCTION_NAME, null);

            } else {
                selCommTrblSoti = new SelectChildCommTrblSotiReSecondDAO(FUNCTION_NAME, null);
            }

        // 警報識別詳細CDが「S/L-U通信異常」、「M/L-U通信異常」、もしくは「FU通信異常」の場合
        } else {
            if (initLoadInfo.getOpcSbtCd() == primeOpcSbtCd) {
                selCommTrblSoti = new SelectChildCommTrblSotiSluPrimeDAO(FUNCTION_NAME, null);

            } else {
                selCommTrblSoti = new SelectChildCommTrblSotiSluSecondDAO(FUNCTION_NAME, null);
            }
        }

        // 通信異常の装置を取得
        ArrayList resultAl;
        try {
            resultAl = (ArrayList)selCommTrblSoti.select(conn, param);

        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        }

        if (((Integer)resultAl.get(0)).intValue() > 0) {
            return true;
        }

        return false;
    }

    /**
     * <p>[概 要] 共有装置有無を判断します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param initLoadInfo 初期ロード情報
     * @param detail 警報情報
     * @return 配信有無
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    private boolean checkSotiGen(InitialLoadingBO initLoadInfo, AlarmDetailBO detail)
         throws BusinessComponentException {

        // 検索パラメータを設定
        PublisherParameterBO param = new PublisherParameterBO();

        param.setTermId(initLoadInfo.getTermId());
        param.setSotiId(detail.getSotiId());


        ISelectDataAccessObject selCommTrblSoti = null;

        // 警報識別詳細CDが「基板異常」、もしくは「MURE/IMRE通信異常」の場合
        if (detail.getKeihoSistCd() == KeihoSistCdConstants.BASE_ERROR
                || detail.getKeihoSistCd() == KeihoSistCdConstants.MURE_COMM_ERROR) {
            if (initLoadInfo.getOpcSbtCd() == primeOpcSbtCd) {
                selCommTrblSoti = new SelectParentCommTrblSotiMurePrimeDAO(FUNCTION_NAME, null);

            } else {
                selCommTrblSoti = new SelectParentCommTrblSotiMureSecondDAO(FUNCTION_NAME, null);
            }

        // 警報識別詳細CDが「RE通信異常」、もしくは「業務規制」の場合
        } else if (detail.getKeihoSistCd() == KeihoSistCdConstants.RE_COMM_ERROR
                    || detail.getKeihoSistCd() == KeihoSistCdConstants.BIZ_RGLT) {
            if (initLoadInfo.getOpcSbtCd() == primeOpcSbtCd) {
                selCommTrblSoti = new SelectParentCommTrblSotiRePrimeDAO(FUNCTION_NAME, null);

            } else {
                selCommTrblSoti = new SelectParentCommTrblSotiReSecondDAO(FUNCTION_NAME, null);
            }

        // 警報識別詳細CDが「S/L-U通信異常」、「M/L-U通信異常」、もしくは「FU通信異常」の場合
        } else {
            if (initLoadInfo.getOpcSbtCd() == primeOpcSbtCd) {
                selCommTrblSoti = new SelectParentCommTrblSotiSluPrimeDAO(FUNCTION_NAME, null);

            } else {
                selCommTrblSoti = new SelectParentCommTrblSotiSluSecondDAO(FUNCTION_NAME, null);
            }
        }

        // 通信異常の装置を取得
        ArrayList resultAl;
        try {
            resultAl = (ArrayList)selCommTrblSoti.select(conn, param);

        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        }

        if (((Integer)resultAl.get(0)).intValue() > 0) {
            return true;
        }

        return false;
    }

    /**
     * <p>[概 要] 停電の他社資産設定の監視設定をチェックします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param termId 端末管理ID
     * @param sotiId 監視装置ID
     * @param sSisnkaiCd 監視設備資産管理会社CD
     * @return 配信有無
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    public boolean checkTasSisTiden(String termId, String sotiId, int sSisnkaiCd)
            throws BusinessComponentException {

        // 検索パラメータを設定
        PublisherParameterBO param = new PublisherParameterBO();

        param.setTermId(termId);
        param.setSotiId(sotiId);
        param.setSSisnkaiCd(sSisnkaiCd);

        param.setTidenEngSbt(TidenEngSbtConstants.POWER_FAILURE);


        int count = 0;
        SelectTasSisDAO selTasSis = new SelectTasSisDAO(FUNCTION_NAME, null);

        try {
            count = ((Integer)(((ArrayList)selTasSis.select(conn, param)).get(0))).intValue();

        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        }

        if (count == 0) {
            return false;
        }

        return true;
    }

    /**
     * <p>[概 要] エンジンの他社資産設定の監視設定をチェックします。</p>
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

        // 検索パラメータを設定
        PublisherParameterBO param = new PublisherParameterBO();

        param.setTermId(termId);
        param.setSotiId(sotiId);
        param.setSSisnkaiCd(sSisnkaiCd);

        param.setTidenEngSbt(TidenEngSbtConstants.ENGINE);


        int count = 0;

        // 他社資産設定をチェック
        SelectTasSisDAO selTasSis = new SelectTasSisDAO(FUNCTION_NAME, null);

        try {
            count = ((Integer)(((ArrayList)selTasSis.select(conn, param)).get(0))).intValue();

        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        }

        if (count == 0) {
            return false;
        }


        // 他社資産エンジン設定解除をチェック
        SelectTasSisEngKaiDAO selTasSisEngKai = new SelectTasSisEngKaiDAO(FUNCTION_NAME, null);

        try {
            count = ((Integer)(((ArrayList)selTasSisEngKai.select(conn, param)).get(0))).intValue();

        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        }

        if (count > 0) {
            return false;
        }

        return true;
    }
}

/*
 * $Log: CheckMonitorSetupCustomerUtil.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */