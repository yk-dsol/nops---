package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.initialloadingaction;

import java.sql.SQLException;
import java.util.ArrayList;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.util.db.ISelectDataAccessObject;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.GykFlgConstants;
import jp.co.ntt_f.ops.common.constants.KTermSbtConstants;
import jp.co.ntt_f.ops.common.constants.KansiFlagConstants;
import jp.co.ntt_f.ops.common.constants.KeihoKakuninFlgConstants;
import jp.co.ntt_f.ops.common.constants.SinsetuFlgConstants;
import jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.termpublishing.SelectKnsKeiKbnDAO;
import jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.termpublishing.SelectKnsKeiKbnSpareDAO;
import jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.termpublishing.SelectKtermKoAreaDAO;
import jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.termpublishing.SelectSinsetuKansiDAO;
import jp.co.ntt_f.ops.publishing.common.constants.PublishingConstants;
import jp.co.ntt_f.ops.publishing.common.services.bizobject.PublisherParameterBO;
import jp.co.ntt_f.ops.publishing.common.services.util.PublishingUtil;
import jp.co.ntt_f.ops.message.cs.common.AlarmBO;
import jp.co.ntt_f.ops.message.cs.common.AlarmDetailBO;
import jp.co.ntt_f.ops.message.cs.common.CommonAlarmDetailBO;
import jp.co.ntt_f.ops.message.cs.common.StatChgBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 監視端末の監視設定チェックユーティルクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] 2005/12/13 CWK2-0290PT 対応。
 *            2006/04/26 CWK2-0046SI4 対応。
 *            2006/06/22 CWK2-0124PT2 対応。
 *            2006/12/18 v2_2-20 変更</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 戸谷 孝太郎
 * @author 2006/4/26 西田 淳 CWK2-0046SI4 バグ修正
 * @author 2006/6/22 西田 淳 CWK2-0124PT2 バグ修正
 * @author 2006/12/18 山田 直樹 v2_2-20変更
 * @see AbstractCheckMonitorSetupUtil
 */
public final class CheckMonitorSetupMonitorUtil extends AbstractCheckMonitorSetupUtil {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CheckMonitorSetupMonitorUtil.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(CheckMonitorSetupMonitorUtil.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "監視端末監視設定チェック処理";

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

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] コンテキストを指定してインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    public CheckMonitorSetupMonitorUtil(BusinessComponentContext context) {
        super(context);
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
    public boolean checkMonitoringNewEquip(
            InitialLoadingBO initLoadInfo,
            AlarmDetailBO detail)
            throws BusinessComponentException {

        // 新設中設備フラグをチェック
        if (detail.getSinsetuFlg() == SinsetuFlgConstants.FLAG_ON) {
            // 新設中設備監視設定の監視設定をチェック
            if (!checkSinsetuKansi(detail.getSotiId())) {
                if (MHH.isDebug()) {
                    MHH.debug("[破棄][通信異常マスク中警報][新設中設備監視設定チェック] "
                            + initLoadInfo.getTermId() + "  "
                            + "genId = " + detail.getGenId()
                            + ", recvId = " + detail.getRecvId()
                            + ", sotiId = " + detail.getSotiId());
                }
                return false;
            }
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

        // 業拡用組織フラグをチェック
        if (detail.getGykFlg() == GykFlgConstants.FLAG_ON) {
            if (MHH.isDebug()) {
                MHH.debug("[破棄][通信異常マスク中警報][業拡フラグチェック] "
                        + initLoadInfo.getTermId() + "  "
                        + "genId = " + detail.getGenId()
                        + ", recvId = " + detail.getRecvId()
                        + ", gykFlg = " + detail.getGykFlg());
            }
            return false;
        }

//CWK2-0046SI4 削除開始
//        // 新設中設備フラグをチェック
//        if (detail.getSinsetuFlg() == SinsetuFlgConstants.FLAG_ON) {
//            // 新設中設備監視設定の監視設定をチェック
//            if (!checkSinsetuKansi(detail.getSotiId())) {
//                if (MHH.isDebug()) {
//                    MHH.debug("[破棄][通信異常マスク中警報][新設中設備監視設定チェック] "
//                            + initLoadInfo.getTermId() + "  "
//                            + "genId = " + detail.getGenId()
//                            + ", recvId = " + detail.getRecvId()
//                            + ", billId = " + alarm.getBillId()
//                            + ", sotiId = " + detail.getSotiId());
//                }
//                return false;
//            }
//        }
//CWK2-0046SI4 削除終了

        if (MHH.isDebug()) {
            MHH.debug("[配信][通信異常マスク中警報]  "
                    + initLoadInfo.getTermId() + "  "
                    + "genId = " + detail.getGenId()
                    + ", recvId = " + detail.getRecvId());
        }
        return true;
    }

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

        // 業拡用組織フラグをチェック
        if (historyInfo.getGykFlg() == GykFlgConstants.FLAG_ON) {
            if (MHH.isDebug()) {
                MHH.debug("[破棄][確認警報][業拡フラグチェック] "
                        + initLoadInfo.getTermId() + "  "
                        + "keihoId = " + historyInfo.getKeihoId()
                        + ", gykFlg = " + historyInfo.getGykFlg());
            }
            return false;
        }

//CWK2-0046SI4 削除開始
//        // 新設中設備フラグをチェック
//        if (historyInfo.getSinsetuFlg() == SinsetuFlgConstants.FLAG_ON) {
//            // 新設中設備監視設定の監視設定をチェック
//            if (!checkSinsetuKansi(historyInfo.getSotiId())) {
//                if (MHH.isDebug()) {
//                    MHH.debug("[破棄][確認警報][新設中設備監視設定チェック] "
//                            + initLoadInfo.getTermId() + "  "
//                            + "keihoId = " + historyInfo.getKeihoId()
//                            + "billId = " + historyInfo.getBillId()
//                            + ", sotiId = " + historyInfo.getSotiId());
//                }
//                // 配信対象区分更新処理
//                try {
//                    initLoadInfo.setKeihoId(historyInfo.getKeihoId());
//                    updateMikakuFlg(initLoadInfo);
//
//                } catch (BusinessComponentException bcEx) {
//                    throw bcEx;
//                }
//
//                return false;
//            }
//        }
//CWK2-0046SI4 削除終了
        // 監視警報区分の確認設定をチェック
        if (!checkKnsKeiKbn(
            initLoadInfo.getTermId(),
            initLoadInfo.getKtermSbt(),
            historyInfo.getScCd(),
            PublishingUtil.changeAlarmKind(historyInfo.getKeihousbtCd())
        )) {
            if (MHH.isDebug()) {
                MHH.debug("[破棄][確認警報][監視警報区分チェック] "
                        + initLoadInfo.getTermId() + "  "
                        + "keihoId = " + historyInfo.getKeihoId()
                        + ", ktermSbt = " + initLoadInfo.getKtermSbt()
                        + ", scCd = " + historyInfo.getScCd());
            }
            return false;
        }

        if (MHH.isDebug()) {
            MHH.debug("[配信][確認警報]  "
                    + initLoadInfo.getTermId() + "  "
                    + "keihoId = " + historyInfo.getKeihoId());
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

        // 業拡用組織フラグをチェック
        if (detail.getGykFlg() == GykFlgConstants.FLAG_ON) {
            if (MHH.isDebug()) {
                MHH.debug("[破棄][発生警報][業拡フラグチェック] "
                        + initLoadInfo.getTermId() + "  "
                        + "genId = " + detail.getGenId()
                        + ", recvId = " + detail.getRecvId()
                        + ", gykFlg = " + detail.getGykFlg());
            }

            return PUBLISH_GEN_OFF;
        }

        // 新設中設備フラグをチェック
        if (detail.getSinsetuFlg() == SinsetuFlgConstants.FLAG_ON) {
            // 新設中設備監視設定の監視設定をチェック
            if (!checkSinsetuKansi(detail.getSotiId())) {
                if (MHH.isDebug()) {
                    MHH.debug("[破棄][発生警報][新設中設備監視設定チェック] "
                            + initLoadInfo.getTermId() + "  "
                            + "genId = " + detail.getGenId()
                            + ", recvId = " + detail.getRecvId()
                            + ", billId = " + alarm.getBillId()
                            + ", sotiId = " + detail.getSotiId());
                }

                return PUBLISH_GEN_OFF;
            }
        }

        if (MHH.isDebug()) {
            MHH.debug("[配信][発生警報]  "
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

// CWK2-0124PT2 追加開始
        // 業拡用組織フラグをチェック
        if (detail.getGykFlg() == GykFlgConstants.FLAG_ON) {
            if (MHH.isDebug()) {
                MHH.debug("[破棄][状態変化・警報マスク設定][業拡フラグチェック] "
                        + initLoadInfo.getTermId() + "  "
                        + "genId = " + detail.getGenId()
                        + ", recvId = " + detail.getRecvId()
                        + ", billId = " + alarm.getBillId()
                        + ", gykFlg = " + detail.getGykFlg());
            }
            return false;
        }
// CWK2-0124PT2 追加終了

        // 新設中設備フラグをチェック
        if (detail.getSinsetuFlg() == SinsetuFlgConstants.FLAG_ON) {
            // 新設中設備監視設定の監視設定をチェック
            if (!(checkSinsetuKansi(detail.getSotiId()))) {
                if (MHH.isDebug()) {
                    MHH.debug("[破棄][状態変化・警報マスク設定][新設中設備監視設定チェック] "
                            + initLoadInfo.getTermId() + "  "
                            + "genId = " + detail.getGenId()
                            + ", recvId = " + detail.getRecvId()
                            + ", billId = " + alarm.getBillId()
                            + ", sotiId = " + detail.getSotiId());
                }
                return false;
            }
        }

        if (MHH.isDebug()) {
            MHH.debug("[配信][状態変化・警報マスク設定]  "
                    + initLoadInfo.getTermId() + "  "
                    + "genId = " + detail.getGenId()
                    + ", recvId = " + detail.getRecvId());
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

        // 個別監視フラグが「個別監視」の場合
        if (initLoadInfo.getKansiFlg() == KansiFlagConstants.INDIVIDUAL) {
            // 監視端末用個別区域の監視設定をチェック
            if (!(checkKtermKoarea(initLoadInfo, historyInfo))) {
                if (MHH.isDebug()) {
                    MHH.debug("[破棄][多発警報マスク中警報][監視端末用個別区域監視設定] "
                            + initLoadInfo.getTermId() + "  "
                            + "keihoId = " + historyInfo.getKeihoId()
                            + ", historyInfo = " + historyInfo.toString());
                }
                return false;
            }
        }

        // 業拡用組織フラグをチェック
        if (historyInfo.getGykFlg() == GykFlgConstants.FLAG_ON) {
            if (MHH.isDebug()) {
                MHH.debug("[破棄][多発警報マスク中警報][業拡フラグチェック] "
                        + initLoadInfo.getTermId() + "  "
                        + "keihoId = " + historyInfo.getKeihoId()
                        + ", gykFlg = " + historyInfo.getGykFlg());
            }
            return false;
        }

        // 新設中設備フラグをチェック
        if (historyInfo.getSinsetuFlg() == SinsetuFlgConstants.FLAG_ON) {
            // 新設中設備監視設定の監視設定をチェック
            if (!(checkSinsetuKansi(historyInfo.getSotiId()))) {
                if (MHH.isDebug()) {
                    MHH.debug("[破棄][多発警報マスク中警報][新設中設備監視設定チェック] "
                            + initLoadInfo.getTermId() + "  "
                            + "keihoId = " + historyInfo.getKeihoId()
                            + ", billId = " + historyInfo.getBillId()
                            + ", sotiId = " + historyInfo.getSotiId());
                }
                return false;
            }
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

        // 業拡用組織フラグをチェック
        if (detail.getGykFlg() == GykFlgConstants.FLAG_ON) {
            if (MHH.isDebug()) {
                MHH.debug("[破棄][共有警報][業拡フラグチェック] "
                        + initLoadInfo.getTermId() + "  "
                        + "keihoId = " + detail.getKeihoId()
                        + ", gykFlg = " + detail.getGykFlg());
            }

            return false;
        }

        // 新設中設備フラグをチェック
        if (detail.getSinsetuFlg() == SinsetuFlgConstants.FLAG_ON) {
            // 新設中設備監視設定の監視設定をチェック
            if (!checkSinsetuKansi(detail.getSotiId())) {
                if (MHH.isDebug()) {
                    MHH.debug("[破棄][共有警報][新設中設備監視設定チェック] "
                            + initLoadInfo.getTermId() + "  "
                            + "keihoId = " + detail.getKeihoId()
                            + ", billId = " + alarm.getBillId()
                            + ", sotiId = " + detail.getSotiId());
                }

                return false;
            }
        }

        if (MHH.isDebug()) {
            MHH.debug("[配信][共有警報]  "
                    + initLoadInfo.getTermId() + "  "
                    + "keihoId = " + detail.getKeihoId());
        }
        return true;
    }

    /**
     * <p>[概 要] 新設中設備監視設定の監視設定有無を検索します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param sotiId 装置ID
     * @return 監視設定有無
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    private boolean checkSinsetuKansi(String sotiId)
            throws BusinessComponentException {

        PublisherParameterBO param = new PublisherParameterBO();
        param.setSotiId(sotiId);


        int count = 0;

        ISelectDataAccessObject selSinsetuKnasi = new SelectSinsetuKansiDAO(FUNCTION_NAME, null);
        try {
            count = ((Integer)(((ArrayList)selSinsetuKnasi.select(conn, param)).get(0))).intValue();

        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        }

        //v2_2-20 変更行
        //if (count == 0) {
        if (count > 0) {
            return false;
        }

        return true;
    }

    /**
     * <p>[概 要] 監視端末用個別区域設定の監視設定有無を検索します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param initLoadInfo 初期ロード情報
     * @param historyInfo 警報履歴情報
     * @return 監視設定有無
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    private boolean checkKtermKoarea(InitialLoadingBO initLoadInfo, AlarmHistoryBO historyInfo)
            throws BusinessComponentException {

        PublisherParameterBO param = new PublisherParameterBO();

        param.setTermId(initLoadInfo.getTermId());
        param.setSitenCd(historyInfo.getSitenCd());
        param.setEigyoCd(historyInfo.getEigyoCd());
        param.setScCd(historyInfo.getScCd());
        param.setBillId(historyInfo.getBillId());


        int count = 0;

        ISelectDataAccessObject selKtermKoArea = new SelectKtermKoAreaDAO(FUNCTION_NAME, null);

        try {
            count = ((Integer)(((ArrayList)selKtermKoArea.select(conn, param)).get(0))).intValue();

        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        }

        if (count == 0) {
            return false;
        }

        return true;
    }

    /**
     * <p>[概 要] 監視警報区分の確認設定有無を検索します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param termId  端末管理ID
     * @param ktermSbtCd 監視端末種別CD
     * @param scCd サービスセンタCD
     * @param keihouKbn 監視警報区分
     * @return 確認設定有無
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    private boolean checkKnsKeiKbn(String termId, int ktermSbtCd, int scCd, int keihouKbn)
            throws BusinessComponentException {

        // 検索パラメータを設定
        PublisherParameterBO param = new PublisherParameterBO();

        param.setTermId(termId);
        param.setScCd(scCd);
        param.setKeihouKbn(keihouKbn);


        ArrayList resultAl = null;

        // 警報確認フラグ ※初期値は「発生」
        int kakuninFlg = KeihoKakuninFlgConstants.FLAG_OFF;

        // 監視端末の場合
        if (ktermSbtCd == KTermSbtConstants.MONITORING) {
            // 監視警報区分の監視設定をチェック
            ISelectDataAccessObject selKnsKeiKbn = new SelectKnsKeiKbnDAO(FUNCTION_NAME, null);
            try {
                resultAl = (ArrayList)selKnsKeiKbn.select(conn, param);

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
        } else if (ktermSbtCd == KTermSbtConstants.SPARE) {
            // 監視警報区分の監視設定をチェック
            ISelectDataAccessObject selKnsKeiSpareKbn = new SelectKnsKeiKbnSpareDAO(FUNCTION_NAME, null);
            try {
                resultAl = (ArrayList)selKnsKeiSpareKbn.select(conn, param);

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
        } else if (ktermSbtCd == KTermSbtConstants.PINPOINT) {
            kakuninFlg = KeihoKakuninFlgConstants.FLAG_ON;
        }

        // 警報確認フラグが「確認」の場合
        if (kakuninFlg == KeihoKakuninFlgConstants.FLAG_ON) {
            return true;
        }

        return false;
    }
}

/*
 * $Log: CheckMonitorSetupMonitorUtil.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */