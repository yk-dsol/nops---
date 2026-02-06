package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.initialloadingaction;

import java.sql.SQLException;
import java.util.ArrayList;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.util.db.ISelectDataAccessObject;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.KansiFlagConstants;
import jp.co.ntt_f.ops.common.constants.SinsetuFlgConstants;
import jp.co.ntt_f.ops.message.cs.common.AlarmBO;
import jp.co.ntt_f.ops.message.cs.common.AlarmDetailBO;
import jp.co.ntt_f.ops.message.cs.common.CommonAlarmDetailBO;
import jp.co.ntt_f.ops.message.cs.common.StatChgBO;
import jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.termpublishing.SelectTsKoAreaDAO;
import jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.termpublishing.SelectTsKanSetSisnDAO;
import jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.termpublishing.SelectTsSinSetKanDAO;
import jp.co.ntt_f.ops.publishing.common.services.bizobject.PublisherParameterBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 災対・情報表示・お客様監視端末の監視設定チェックユーティルクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] 2006/04/26 CWK2-0046SI4 対応。
 *            2006/12/18 v2_2-20 変更、削除</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 戸谷 孝太郎
 * @author 2006/4/26 西田 淳 CWK2-0046SI4 バグ修正
 * @author 2006/12/18 山田 直樹 v2_2-20 変更、削除
 * @see AbstractCheckMonitorSetupUtil
 */
public final class CheckMonitorSetupMesrInfoUtil extends AbstractCheckMonitorSetupUtil {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CheckMonitorSetupMesrInfoUtil.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(CheckMonitorSetupMesrInfoUtil.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "災対・情報表示・お客様監視端末監視設定チェック処理";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] コンテキストを指定してインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    public CheckMonitorSetupMesrInfoUtil(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] 新設設備の監視有無を判断します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param initLoadInfo 初期ロード情報
     * @param detail 発生警報
     * @return 監視有無
     * @throws BusinessComponentException コンポーネント実行例外
     */
//CWK2-0046SI4 修正開始
    public boolean checkMonitoringNewEquip(
            InitialLoadingBO initLoadInfo,
            AlarmDetailBO detail)
            throws BusinessComponentException {

        // 個別監視フラグが「個別監視」の場合
        if (initLoadInfo.getKansiFlg() == KansiFlagConstants.INDIVIDUAL) {

            // 新設中設備の場合
            if (detail.getSinsetuFlg() == SinsetuFlgConstants.FLAG_ON) {
                // 対象設定用新設中設備監視設定の監視設定をチェック
                if (checkTsSinsetuKansi(
                        initLoadInfo.getTermId(),
                        initLoadInfo.getUserkbnCd(),
                        detail.getSotiId())
                        == AbstractCheckMonitorSetupUtil.RESULT_NO) {
                    if (MHH.isDebug()) {
                        MHH.debug("[破棄][通信異常マスク中警報][対象設定用新設中設備監視設定チェック] "
                                + initLoadInfo.getTermId() + "  "
                                + "genId = " + detail.getGenId()
                                + ", recvId = " + detail.getRecvId()
                                + ", userkbnCd = " + initLoadInfo.getUserkbnCd()
                                + ", sotiId = " + detail.getSotiId());
                    }
                    return false;
                }
            }

        // 個別監視フラグが「基本監視」の場合
        // v2_2-20 変更行
        //} else {
        }
            // v2_2-20 削除開始
        //    // 新設中設備の場合
        //    if (detail.getSinsetuFlg() == SinsetuFlgConstants.FLAG_ON) {
        //        if (MHH.isDebug()) {
        //            MHH.debug("[破棄][通信異常マスク中警報][新設中設備フラグチェック] "
        //                    + initLoadInfo.getTermId() + "  "
        //                    + "genId = " + detail.getGenId()
        //                    + ", recvId = " + detail.getRecvId()
        //                    + ", sinsetuFlg = " + detail.getSinsetuFlg());
        //        }
        //        return false;
        //    }
        //}
        // v2_2-20 削除終了

        return true;

    }
//CWK2-0046SI4 修正終了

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

        // 個別監視フラグが「個別監視」の場合
        if (initLoadInfo.getKansiFlg() == KansiFlagConstants.INDIVIDUAL) {
            // 対象設定用監視設備資産管理会社の監視設定をチェック
            if (!checkKanSetSisn(initLoadInfo.getTermId(),
                    initLoadInfo.getUserkbnCd(),
                    detail.getSSisnkaiCd())) {
                if (MHH.isDebug()) {
                    MHH.debug("[破棄][通信異常マスク中警報][対象設定用監視設備資産管理会社チェック] "
                            + initLoadInfo.getTermId() + "  "
                            + "genId = " + detail.getGenId()
                            + ", recvId = " + detail.getRecvId()
                            + ", userkbnCd = " + initLoadInfo.getUserkbnCd()
                            + ", sSisnkaiCd = " + detail.getSSisnkaiCd());
                }
                return false;
            }

//CWK2-0046SI4 削除開始
//            // 新設中設備の場合
//            if (detail.getSinsetuFlg() == SinsetuFlgConstants.FLAG_ON) {
//                // 対象設定用新設中設備監視設定の監視設定をチェック
//                if (checkTsSinsetuKansi(
//                        initLoadInfo.getTermId(),
//                        initLoadInfo.getUserkbnCd(),
//                        detail.getSotiId())
//                        == AbstractCheckMonitorSetupUtil.RESULT_NO) {
//                    if (MHH.isDebug()) {
//                        MHH.debug("[破棄][通信異常マスク中警報][対象設定用新設中設備監視設定チェック] "
//                                + initLoadInfo.getTermId() + "  "
//                                + "genId = " + detail.getGenId()
//                                + ", recvId = " + detail.getRecvId()
//                                + ", userkbnCd = " + initLoadInfo.getUserkbnCd()
//                                + ", billId = " + alarm.getBillId()
//                                + ", sotiId = " + detail.getSotiId());
//                    }
//                    return false;
//                }
//            }


        // 個別監視フラグが「基本監視」の場合
//        } else {
//            // 新設中設備の場合
//            if (detail.getSinsetuFlg() == SinsetuFlgConstants.FLAG_ON) {
//                if (MHH.isDebug()) {
//                    MHH.debug("[破棄][通信異常マスク中警報][新設中設備フラグチェック] "
//                            + initLoadInfo.getTermId() + "  "
//                            + "genId = " + detail.getGenId()
//                            + ", recvId = " + detail.getRecvId()
//                            + ", sinsetuFlg = " + detail.getSinsetuFlg());
//                }
//                return false;
//            }
//CWK2-0046SI4 削除終了
        }

        if (MHH.isDebug()) {
            MHH.debug("[配信][通信異常マスク中警報]  "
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

        // 個別監視フラグが「個別監視」の場合
        if (initLoadInfo.getKansiFlg() == KansiFlagConstants.INDIVIDUAL) {
            // 対象設定用監視設備資産管理会社の監視設定をチェック
            if (!checkKanSetSisn(initLoadInfo.getTermId(),
                    initLoadInfo.getUserkbnCd(),
                    detail.getSSisnkaiCd())) {
                if (MHH.isDebug()) {
                    MHH.debug("[破棄][発生警報][対象設定用監視設備資産管理会社チェック] "
                            + initLoadInfo.getTermId() + "  "
                            + "genId = " + detail.getGenId()
                            + ", recvId = " + detail.getRecvId()
                            + ", userkbnCd = " + initLoadInfo.getUserkbnCd()
                            + ", sSisnkaiCd = " + detail.getSSisnkaiCd());
                }

                // 新設中設備フラグをチェック
                if (detail.getSinsetuFlg() == SinsetuFlgConstants.FLAG_ON) {
                    // 対象設定用新設中設備監視設定の監視設定をチェック
                    if (!(checkTsSinsetuKansi(
                            initLoadInfo.getTermId(),
                            initLoadInfo.getUserkbnCd(),
                            detail.getSotiId())
                            == AbstractCheckMonitorSetupUtil.RESULT_INDIVIDUAL)) {
                        return PUBLISH_GEN_OFF;
                    }
                }

                // 共有警報配信処理有無チェック
                if (checkKyoyu(detail)) {
                    return PUBLISH_KYOYU_ON;

                } else {
                    return PUBLISH_GEN_OFF;
                }
            }

            // 新設中設備の場合
            if (detail.getSinsetuFlg() == SinsetuFlgConstants.FLAG_ON) {
                // 対象設定用新設中設備監視設定の監視設定をチェック
                if (checkTsSinsetuKansi(
                        initLoadInfo.getTermId(),
                        initLoadInfo.getUserkbnCd(),
                        detail.getSotiId())
                        == AbstractCheckMonitorSetupUtil.RESULT_NO) {
                    if (MHH.isDebug()) {
                        MHH.debug("[破棄][発生警報][対象設定用新設中設備監視設定チェック] "
                                + initLoadInfo.getTermId() + "  "
                                + "genId = " + detail.getGenId()
                                + ", recvId = " + detail.getRecvId()
                                + ", userkbnCd = " + initLoadInfo.getUserkbnCd()
                                + ", billId = " + alarm.getBillId()
                                + ", sotiId = " + detail.getSotiId());
                    }

                    return PUBLISH_GEN_OFF;
                }
            }

        // 個別監視フラグが「基本監視」の場合
        //v2_2-20 変更行
        //} else {
        }
        //v2_2-20 削除開始
        //    // 新設中設備の場合
        //    if (detail.getSinsetuFlg() == SinsetuFlgConstants.FLAG_ON) {
        //        if (MHH.isDebug()) {
        //            MHH.debug("[破棄][発生警報][新設中設備フラグチェック] "
        //                    + initLoadInfo.getTermId() + "  "
        //                    + "genId = " + detail.getGenId()
        //                    + ", recvId = " + detail.getRecvId()
        //                    + ", sinsetuFlg = " + detail.getSinsetuFlg());
        //        }
        //        return PUBLISH_GEN_OFF;
        //    }
        //}
        //v2_2-20 削除終了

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
     * @param initLoadInfo 初期ロード情報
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

        // 個別監視フラグが「個別監視」の場合
        if (initLoadInfo.getKansiFlg() == KansiFlagConstants.INDIVIDUAL) {
            // 対象設定用監視設備資産管理会社の監視設定をチェック
            if (!(checkKanSetSisn(initLoadInfo.getTermId(),
                    initLoadInfo.getUserkbnCd(),
                    detail.getSSisnkaiCd()))) {
                if (MHH.isDebug()) {
                    MHH.debug("[破棄][状態変化・警報マスク設定][対象設定用監視設備資産管理会社チェック] "
                            + initLoadInfo.getTermId() + "  "
                            + "genId = " + detail.getGenId()
                            + ", recvId = " + detail.getRecvId()
                            + ", userkbnCd = " + initLoadInfo.getUserkbnCd()
                            + ", sSisnkaiCd = " + detail.getSSisnkaiCd());
                }
                return false;
            }

            // 新設中設備の場合
            if (detail.getSinsetuFlg() == SinsetuFlgConstants.FLAG_ON) {
                // 対象設定用新設中設備監視設定の監視設定をチェック
                if (checkTsSinsetuKansi(
                        initLoadInfo.getTermId(),
                        initLoadInfo.getUserkbnCd(),
                        detail.getSotiId())
                        == AbstractCheckMonitorSetupUtil.RESULT_NO) {
                    if (MHH.isDebug()) {
                        MHH.debug("[破棄][状態変化・警報マスク設定][対象設定用新設中設備監視設定チェック] "
                                + initLoadInfo.getTermId() + "  "
                                + "genId = " + detail.getGenId()
                                + ", recvId = " + detail.getRecvId()
                                + ", userkbnCd = " + initLoadInfo.getUserkbnCd()
                                + ", billId = " + alarm.getBillId()
                                + ", sotiId = " + detail.getSotiId());
                    }
                    return false;
                }
            }

        // 個別監視フラグが「基本監視」の場合
        // v2_2-20 変更行
        //} else {
        }
        // v2_2-20 削除開始
        //    // 新設中設備の場合
        //    if (detail.getSinsetuFlg() == SinsetuFlgConstants.FLAG_ON) {
        //        if (MHH.isDebug()) {
        //            MHH.debug("[破棄][状態変化・警報マスク設定][新設中設備監視フラグチェック] "
        //                    + initLoadInfo.getTermId() + "  "
        //                    + "genId = " + detail.getGenId()
        //                    + ", recvId = " + detail.getRecvId()
        //                    + ", sinsetuFlg = " + detail.getSinsetuFlg());
        //        }
        //        return false;
        //    }
        //}
        // v2_2-20 削除終了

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
            // 対象設定用個別区域の監視設定をチェック
            if (!checkTsKoarea(initLoadInfo, historyInfo)) {
                if (MHH.isDebug()) {
                    MHH.debug("[破棄][多発警報マスク中警報][対象設定用個別監視区域設定チェック] "
                            + initLoadInfo.getTermId() + "  "
                            + "keihoId = " + historyInfo.getKeihoId()
                            + ", historyInfo = " + historyInfo.toString());
                }
                return false;
            }

            // 対象設定用監視設備資産管理会社の監視設定をチェック
            if (!checkKanSetSisn(initLoadInfo.getTermId(),
                    initLoadInfo.getUserkbnCd(),
                    historyInfo.getSSisnkaiCd())) {
                if (MHH.isDebug()) {
                    MHH.debug("[破棄][多発警報マスク中警報][対象設定用監視設備資産管理会社チェック] "
                            + initLoadInfo.getTermId() + "  "
                            + "keihoId = " + historyInfo.getKeihoId()
                            + ", userkbnCd = " + initLoadInfo.getUserkbnCd()
                            + ", sSisnkaiCd = " + historyInfo.getSSisnkaiCd());
                }
                return false;
            }

            // 新設中設備の場合
            if (historyInfo.getSinsetuFlg() == SinsetuFlgConstants.FLAG_ON) {
                // 対象設定用新設中設備監視設定の監視設定をチェック
                if (checkTsSinsetuKansi(
                        initLoadInfo.getTermId(),
                        initLoadInfo.getUserkbnCd(),
                        historyInfo.getSotiId())
                        == AbstractCheckMonitorSetupUtil.RESULT_NO) {
                    if (MHH.isDebug()) {
                        MHH.debug("[破棄][多発警報マスク中警報][対象設定用新設中設備監視設定チェック] "
                                + initLoadInfo.getTermId() + "  "
                                + "keihoId = " + historyInfo.getKeihoId()
                                + ", userkbnCd = " + initLoadInfo.getUserkbnCd()
                                + ", billId = " + historyInfo.getBillId()
                                + ", sotiId = " + historyInfo.getSotiId());
                    }
                    return false;
                }
            }


        // 個別監視フラグが「基本監視」の場合
            //v2_2-20 変更行
        //} else {
        }
        //v2_2-20 削除開始
        //    // 新設中設備の場合
        //    if (historyInfo.getSinsetuFlg() == SinsetuFlgConstants.FLAG_ON) {
        //        if (MHH.isDebug()) {
        //            MHH.debug("[破棄][多発警報マスク中警報][新設中設備フラグチェック] "
        //                    + initLoadInfo.getTermId() + "  "
        //                    + "keihoId = " + historyInfo.getKeihoId()
        //                    + ", sinsetuFlg = " + historyInfo.getSinsetuFlg());
        //        }
        //        return false;
        //    }
        //}
        //v2_2-20 削除終了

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

        // 個別監視フラグが「個別監視」の場合
        if (initLoadInfo.getKansiFlg() == KansiFlagConstants.INDIVIDUAL) {
            // 新設中設備の場合
            if (detail.getSinsetuFlg() == SinsetuFlgConstants.FLAG_ON) {
                // 対象設定用新設中設備監視設定の監視設定をチェック
                int resultKbnCd = checkTsSinsetuKansi(
                                            initLoadInfo.getTermId(),
                                            initLoadInfo.getUserkbnCd(),
                                            detail.getSotiId());

                if (resultKbnCd == AbstractCheckMonitorSetupUtil.RESULT_NO) {
                    MHH.debug("[破棄][共有警報][対象設定用新設中設備監視設定チェック] "
                            + initLoadInfo.getTermId() + "  "
                            + "keihoId = " + detail.getKeihoId()
                            + ", userkbnCd = " + initLoadInfo.getUserkbnCd()
                            + ", billId = " + alarm.getBillId()
                            + ", sotiId = " + detail.getSotiId());
                    return false;
                }

                if (resultKbnCd == AbstractCheckMonitorSetupUtil.RESULT_ALL) {
                    // 対象設定用監視設備資産管理会社の監視設定をチェック
                    if (!checkKanSetSisn(initLoadInfo.getTermId(),
                            initLoadInfo.getUserkbnCd(),
                            detail.getSSisnkaiCd())) {
                        if (MHH.isDebug()) {
                            MHH.debug("[破棄][共有警報][対象設定用監視設備資産管理会社チェック] "
                                    + initLoadInfo.getTermId() + "  "
                                    + "keihoId = " + detail.getKeihoId()
                                    + ", userkbnCd = " + initLoadInfo.getUserkbnCd()
                                    + ", sSisnkaiCd = " + detail.getSSisnkaiCd());
                        }
                        return false;
                    }
                }
            }

        // 個別監視フラグが「基本監視」の場合
        // v2_2-20 変更行
        //} else {
        }
        // v2_2-20 削除開始
        //    // 新設中設備の場合
        //    if (detail.getSinsetuFlg() == SinsetuFlgConstants.FLAG_ON) {
        //        if (MHH.isDebug()) {
        //            MHH.debug("[破棄][共有警報][新設中設備フラグチェック] "
        //                    + initLoadInfo.getTermId() + "  "
        //                    + "keihoId = " + detail.getKeihoId()
        //                    + ", sinsetuFlg = " + detail.getSinsetuFlg());
        //        }
        //        return false;
        //    }
        //}
        // v2_2-20 削除終了

        if (MHH.isDebug()) {
            MHH.debug("[配信][共有警報]  "
                    + initLoadInfo.getTermId() + "  "
                    + "keihoId = " + detail.getKeihoId());
        }
        return true;
    }

    /**
     * <p>[概 要] 対象設定用新設中設備監視設定の監視設定有無を検索します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param termId 端末管理ID
     * @param userkbnCd ユーザ区分CD
     * @param sotiId 装置ID
     * @return 検索結果
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    private int checkTsSinsetuKansi(String termId, int userkbnCd, String sotiId)
            throws BusinessComponentException {

        PublisherParameterBO param = new PublisherParameterBO();

        param.setTermId(termId);
        param.setTermSbt(userkbnCd);
        param.setSotiId(sotiId);


        ArrayList resultAl;
        ISelectDataAccessObject selTsSinSetKan = new SelectTsSinSetKanDAO(FUNCTION_NAME, null);
        try {
            resultAl = (ArrayList)selTsSinSetKan.select(conn, param);

        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        }

        //v2_2-20 変更行
        //if (resultAl.size() == 0) {
        if (resultAl.size() > 0) {
            return AbstractCheckMonitorSetupUtil.RESULT_NO;

        //v2_2-20 削除開始
        //} else  if (((Integer)resultAl.get(0)).intValue() == SetteiCdConstants.ALL) {
        //    return AbstractCheckMonitorSetupUtil.RESULT_ALL;
        //v2_2-20 削除終了

        } else {
            return AbstractCheckMonitorSetupUtil.RESULT_INDIVIDUAL;

        }
    }

    /**
     * <p>[概 要] 対象設定用監視設備資産管理会社の監視設定有無を検索します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param termId 端末管理ID
     * @param sSisnkaiCd 資産管理会社CD
     * @param userkbnCd ユーザ区分CD
     * @return 監視設定有無
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    private boolean checkKanSetSisn(String termId, int userkbnCd, int sSisnkaiCd)
            throws BusinessComponentException {

        PublisherParameterBO param = new PublisherParameterBO();

        param.setTermId(termId);
        param.setTermSbt(userkbnCd);
        param.setSSisnkaiCd(sSisnkaiCd);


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
     * <p>[概 要] 対象設定用個別区域の監視設定有無を検索します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param initLoadInfo 初期ロードオブジェクト
     * @param historyInfo 警報履歴情報
     * @return 監視設定有無
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    private boolean checkTsKoarea(InitialLoadingBO initLoadInfo, AlarmHistoryBO historyInfo)
            throws BusinessComponentException {

        PublisherParameterBO param = new PublisherParameterBO();

        param.setTermId(initLoadInfo.getTermId());
        param.setTermSbt(initLoadInfo.getUserkbnCd());
        param.setSitenCd(historyInfo.getSitenCd());
        param.setEigyoCd(historyInfo.getEigyoCd());
        param.setScCd(historyInfo.getScCd());
        param.setBillId(historyInfo.getBillId());


        int count = 0;

        ISelectDataAccessObject selTsKoArea = new SelectTsKoAreaDAO(FUNCTION_NAME, null);
        try {
            count = ((Integer)(((ArrayList)selTsKoArea.select(conn, param)).get(0))).intValue();

        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        }

        if (count == 0) {
            return false;
        }

        return true;
    }
}

/*
 * $Log: CheckMonitorSetupMesrInfoUtil.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */