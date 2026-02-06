package jp.co.ntt_f.ops.monitoring.bizcomponent.support.operatorfirstactionsupport.kannithrhld.kannithrhld;

import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.UpdateClause;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.KanniItsudatsuFlgConstants;
import jp.co.ntt_f.ops.common.constants.KanniKubunConstants;
import jp.co.ntt_f.ops.common.constants.KanninStsCdConstants;
import jp.co.ntt_f.ops.common.constants.KeisokuErrCdConstants;
import jp.co.ntt_f.ops.message.cs.common.KanniThrhldPublishBO;
import jp.co.ntt_f.ops.monitoring.bizcomponent.support.operatorfirstactionsupport.common.AbstractKannithrhldMonitoringBC;
import jp.co.ntt_f.ops.monitoring.bizcomponent.support.operatorfirstactionsupport.common.SelectBillTokuiInfoGetDAO;
import jp.co.ntt_f.ops.monitoring.bizcomponent.support.operatorfirstactionsupport.common.SelectNoticeInfoTokuiInfoGetDAO;
import jp.co.ntt_f.ops.monitoring.bizcomponent.support.operatorfirstactionsupport.common.TokuiInfoUmuInputBO;
import jp.co.ntt_f.ops.monitoring.common.constants.FunctionConstants;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 簡易しきい値管理のビジネスコンポーネントです。</p>
 * <p>[詳 細] 簡易しきい値監視設備の簡易しきい値逸脱チェックと端末への簡易しきい値通知を行います。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE6 1.6.0, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/12/18 v3_2-35 新規
 *            2008/04/03 CW32-0419 SIバグ修正。
 *            2008/04/12 CW32-0461SI 修正。
 *            2008/04/22 CW32-0489 SIバグ修正。
 *            2008/04/28 CW32-0499 SIバグ修正。
 *            2013/05/20 故障管理ID:0001450 対応。</p>
 * <p>Copyright(c) 2007,2013 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/12/18 米谷 幸城 初版
 * @author 2008/04/03 山田 直樹 CW32-0419 SIバグ修正
 * @author 2008/04/12 米谷 幸城 CW32-0461SI 修正
 * @author 2008/04/22 山田 直樹 CW32-0489 SIバグ修正
 * @author 2008/04/28 山田 直樹 CW32-0499 SIバグ修正
 * @author 2013/05/20 飯島 健一 故障管理ID:0001450 故障対応
 */
final class KanniThrhldTimerManageBC extends AbstractKannithrhldMonitoringBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: KanniThrhldTimerManageBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = FunctionConstants.KANNI_THRHLD_TIMER_MANAGE_NM;

    /**
     * ログに出力する簡易しきい値Enの検索キーの書式です。
     */
    private static final String KANNI_THRHLD_SRCH_KEYS_FORMAT = "A_KANNI_SHIKII_ID = {0}";

    /**
     * 簡易しきい値Enテーブル名です。
     */
    private static final String KANNI_THRHLD_TABLE_NAME = "E_KANNI_THRHLD";

    /**
     * 実行機能ＩＤ です。
     */
    private static final String FUNCTION_ID = FunctionConstants.KANNI_THRHLD_TIMER_MANAGE_ID;

    /**
     * 0:終了通知を表します。
     */
    private static final int END_NOTICE = 0;

    /**
     * 1:逸脱通知を表します。
     */
    private static final int DEVIATED_NOTICE = 1;

    // CW32-0419 SI 削除開始
    ///**
    // * 簡易しきい値監視終了通知時、通知内容に設定する固定文字列です。
    // */
    //private static final String EXIT_TUCHI_NM = "終了予定日時となりました。"
    //        + "簡易しきい値監視を継続するか問い合わせて下さい。\n"
    //        + "【確認】ボタンで簡易しきい値監視を終了します。\n"
    //        + "継続する場合は、【再設定】で終了予定を延長して下さい。";
    // CW32-0419 SI 削除終了

    /**
     * SimpleSQLExecuterで実行するSQLのヒント句です。
     */
    private static final String HINT = DBUtil.createUpdHintComment("KanniThrhldTimerManageBC");

    /**
     * SimpleSQLExecuterで実行するSQLのアクセスパスです。
     */
    private static final String ACCESSPATH_KANNI_THRHL = "INDEX(E_KANNI_THRHLD E_KANNI_THRHLD_P)";

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(KanniThrhldTimerManageBC.class);

    /**
     * 簡易しきい値リトライ通知リスト。
     */
    private ArrayList retryNoticeArrays = new ArrayList();

    /**
     * 簡易しきい値終了通知リストです。
     */
    private ArrayList exitNoticeArrays = new ArrayList();

    /**
     * 簡易しきい値逸脱通知リストです。
     */
    private ArrayList dvatNoticeArrays = new ArrayList();

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public KanniThrhldTimerManageBC(BusinessComponentContext context) {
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
     * <p>[概 要] コンポーネントのメイン処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
            throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("▼" + FUNCTION_NAME + "処理 開始▼");
        }

        // コネクションをコンテキストから取得します。
        DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);
        // 東西OPC識別CDをコンテキストから取得します。
        int opcSbtCd = ((Integer)context.get(IBusinessComponent.OPC_SBT_CD_KEY)).intValue();
        if (MHH.isDebug()) {
            MHH.debug("　<コンテキストからの引継ぎパラメータ>");
            MHH.debug("　東西OPC識別：" + opcSbtCd);
        }

        // 簡易しきい値監視設備を検索する。
        SelectKanniThrhldEquipDAO kanniThrhldEquipDAO = new SelectKanniThrhldEquipDAO();
        List kanniThrhldEquipInfoList;
        try {
            // 簡易しきい値監視設備検索クラスの実行
            kanniThrhldEquipInfoList = (List)kanniThrhldEquipDAO.select(conn, null);
        } catch (SQLException ex) {
            throw new BusinessComponentException(ex.getMessage(), ex);
        }

        // 簡易しきい値監視設備検索結果が空の場合、処理を終了する。
        if (kanniThrhldEquipInfoList.isEmpty()) {
            if (MHH.isDebug()) {
                MHH.debug("処理対象の簡易しきい値管理設備がないため、処理終了");
            }
            return;
        }

        // 簡易しきい値監視設備検索結果の件数分、以下の処理を繰り返す。
        for (int i = 0; i < kanniThrhldEquipInfoList.size(); i++) {

            // 検索結果の簡易しきい値監視設備情報を取得する
            KanniThrhldEquipResultInfoBO resultBO
                = (KanniThrhldEquipResultInfoBO) kanniThrhldEquipInfoList.get(i);

            // 検索結果の簡易しきい値管理ＩＤを簡易しきい値管理入力情報に設定する
            KanniThrhldTimerManageInputBO manageInputBO = new KanniThrhldTimerManageInputBO();
            manageInputBO.setKanniShikiiId(resultBO.getKanniShikiiId());

            // 検索結果の簡易しきい値ステータスコードが１（逸脱済）、３（終了済）、６（終了済（装置対象なし）
            // のいずれかの場合、
            // 簡易しきい値リトライ通知リストに電文情報を追加する。
            // CW32-0489 SI変更開始
            //if (resultBO.getKanninStsCd() == KanninStsCdConstants.DEVIATED
            //        || resultBO.getKanninStsCd() == KanninStsCdConstants.END) {
            if (resultBO.getKanninStsCd() == KanninStsCdConstants.DEVIATED
                    || resultBO.getKanninStsCd() == KanninStsCdConstants.END
                    || resultBO.getKanninStsCd() == KanninStsCdConstants.END_NO_TARGET_EQUIP) {
            // CW32-0489 SI変更終了

                // 取得した簡易しきい値監視設備情報を元に通知情報(要求電文)を作成する。
                KanniThrhldPublishBO messageBO = setKanniThrhldNoticeInfo(conn, resultBO);
                if (messageBO == null) {
                    continue;
                }

                // CW32-0461SI追加開始
                messageBO.setKeisoku(resultBO.getKanniItsudatsuValue());
                // CW32-0461SI追加終了

                // 終了済みのリトライの場合
                // CW32-0489 SI変更行
                //if (resultBO.getKanninStsCd() == KanninStsCdConstants.END) {

                if (resultBO.getKanninStsCd() == KanninStsCdConstants.END
                        || resultBO.getKanninStsCd() == KanninStsCdConstants.END_NO_TARGET_EQUIP) {
                    // 通知内容を固定文字列で更新する。
                    // CW32-0419 SI削除行
                    // messageBO.setTuchiNm(EXIT_TUCHI_NM);
                    // 通知種別に0(簡易しきい値終了通知)を設定する。
                    messageBO.setKanniThrhldNoticeKind(END_NOTICE);

                // 逸脱済みのリトライの場合
                } else {
                    // 通知種別に1(簡易しきい値逸脱通知)を設定する。
                    messageBO.setKanniThrhldNoticeKind(DEVIATED_NOTICE);
                }

                // 簡易しきい値リトライ通知リストに通知情報(要求電文)を追加する。
                retryNoticeArrays.add(messageBO);

            // 検索結果の簡易しきい値ステータスコードが１または３以外の場合、簡易しきい値監視設備の
            // 有効性チェック処理を呼び出す
            } else {
                evaluateMonitorEquipValidity(conn, resultBO, manageInputBO);
            }
        }

        if (MHH.isDebug()) {
            MHH.debug("簡易しきい値リトライ通知リスト【" + retryNoticeArrays + "】");
            MHH.debug("簡易しきい値終了通知リスト【" + exitNoticeArrays + "】");
            MHH.debug("簡易しきい値逸脱通知リスト【" + dvatNoticeArrays + "】");
        }

        //  簡易しきい値リトライ通知リストの設定件数分簡易しきい値配信要求を行う
        for (int i = 0; i < retryNoticeArrays.size(); i++) {
            // 現在位置の要求電文情報を取得する
            KanniThrhldPublishBO messageBO
                = (KanniThrhldPublishBO) retryNoticeArrays.get(i);
            if (messageBO == null) {
                continue;
            }

            // 電文情報に東西OPC識別CD、通知日時を設定する。
            messageBO.setOpcSbtCd(opcSbtCd);
            messageBO.setNoticeDate(new Timestamp(System.currentTimeMillis()));

            // 配信SVに簡易しきい値配信要求を行う
            sendToPublishingServer(messageBO);
        }

        //  簡易しきい値終了通知リストの設定件数分簡易しきい値配信要求を行う
        for (int i = 0; i < exitNoticeArrays.size(); i++) {
            // 現在位置の要求電文情報を取得する
            KanniThrhldPublishBO messageBO
            = (KanniThrhldPublishBO) exitNoticeArrays.get(i);
            if (messageBO == null) {
                continue;
            }

            // 電文情報に東西OPC識別CD、通知日時、通知内容、通知種別を設定する。
            messageBO.setOpcSbtCd(opcSbtCd);
            messageBO.setNoticeDate(messageBO.getEndYtiTime());
            // CW32-0419 SI削除行
            //messageBO.setTuchiNm(EXIT_TUCHI_NM);
            messageBO.setKanniThrhldNoticeKind(0);

            // 配信SVに簡易しきい値配信要求を行う
            sendToPublishingServer(messageBO);
        }

        // 簡易しきい値逸脱通知リストの設定件数分簡易しきい値配信要求を行う
        for (int i = 0; i < dvatNoticeArrays.size(); i++) {
            // 現在位置の要求電文情報を取得する
            KanniThrhldPublishBO messageBO
            = (KanniThrhldPublishBO) dvatNoticeArrays.get(i);
            if (messageBO == null) {
                continue;
            }

            // 電文情報に東西OPC識別CD、通知日時、通知種別を設定する。
            messageBO.setOpcSbtCd(opcSbtCd);
            messageBO.setNoticeDate(new Timestamp(System.currentTimeMillis()));
            messageBO.setKanniThrhldNoticeKind(1);

            // 配信SVに簡易しきい値配信要求を行う
            sendToPublishingServer(messageBO);
        }
    }

    /**
     * <p>[概 要] 簡易しきい値監視設備の有効性チェック処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 簡易しきい値監視設備情報の簡易しきい値管理IDに対応するレコードが簡易しきい値Enに</p>
     * <p>        存在しない場合、処理を終了し呼出元に返ります。</p>
     * @param conn DBコネクション
     * @param monitorEquipInfo 簡易しきい値監視設備情報
     * @param manageInputInfo 簡易しきい値管理入力情報
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    private void evaluateMonitorEquipValidity(
                DBConnection conn,
                KanniThrhldEquipResultInfoBO monitorEquipInfo,
                KanniThrhldTimerManageInputBO manageInputInfo)
        throws BusinessComponentException, EscapeBusinessComponentException {

        // 簡易しきい値通知情報を検索する。
        KanniNoticeResultInfoBO resultInfo = selectKanniNoticeInfo(conn, monitorEquipInfo);
        if (resultInfo == null) {
            return;
        }

        manageInputInfo.setEigyoCd(resultInfo.getEigyoCd());  // 県域支店ＣＤ
        manageInputInfo.setScCd(resultInfo.getScCd());        // サービスセンタＣＤ

        // CW32-0499 SI変更開始
        if (MHH.isDebug()) {
            MHH.debug("取得監視装置ＩＤ【" + resultInfo.getSotiId() + "】");
            MHH.debug("取得計測ＩＤ【" + resultInfo.getKeisokuId() + "】");
        }
        // 取得した監視装置Ｅｎの監視装置ＩＤ、または計測Ｅｎの計測ＩＤが未設定(null)の場合、
        // 無効な装置と判断する。
        //if (resultInfo.getSotiId() == null) {
        if (resultInfo.getSotiId() == null
                || resultInfo.getKeisokuId() == null) {
        // CW32-0499 SI変更終了

            // CW32-0489 SI追加開始
            // 簡易しきい値ステータスコード
            int kanniStsCd;

            // 取得した簡易しきい値ステータスコードが４（終了通知済み）の場合
            if (monitorEquipInfo.getKanninStsCd() == KanninStsCdConstants.END_NOTICE_ALARM_CONFIRM) {
                // 簡易しきい値管理入力情報の簡易しきい値ステータスコードに
                // ７（終了通知済み（対象装置なし））を設定する。
                kanniStsCd = KanninStsCdConstants.END_CONFIRM_NO_TARGET_EQUIP;
            } else {
                kanniStsCd = KanninStsCdConstants.TIMEOUT_NO_TARGET_EQUIP;
            }

            // CW32-0489 SI追加終了

            // CW32-0489 SI変更開始
            //// 簡易しきい値管理入力情報の簡易しきい値ステータスコードに
            //// ５（タイムアウト時対象設備なし）を設定する
            //manageInputInfo.setKanninStsCd(KanninStsCdConstants.TIMEOUT_NO_TARGET_EQUIP);

            //// 簡易しきい値設備情報の簡易しきい値ステータスコードを
            //// ５（タイムアウト時対象設備なし）に更新する。
            //if (!updateKanninStsCd(conn, monitorEquipInfo, KanninStsCdConstants.TIMEOUT_NO_TARGET_EQUIP)) {
            //    // 更新失敗時、この簡易しきい値監視設備情報は無視する。
            //    return;
            //}

            // 簡易しきい値管理入力情報に簡易しきい値ステータスコードを設定する。
            manageInputInfo.setKanninStsCd(kanniStsCd);

            // 簡易しきい値管理Enの簡易しきい値ステータスコードを更新する。
            if (!updateKanninStsCd(conn, monitorEquipInfo, kanniStsCd)) {
                // 更新失敗時、この簡易しきい値監視設備情報は無視する。
                return;
            }
            // CW32-0489 SI変更終了

            // 簡易しきい値監視終了通知処理を呼び出す。
            doMonitorEndNotice(conn, monitorEquipInfo, resultInfo, manageInputInfo);

        // 取得した装置情報の監視装置ＩＤが設定されている場合
        } else {
            // 定間隔計測値取得処理を呼び出す。
            getRegintMeasInfo(conn, monitorEquipInfo, resultInfo, manageInputInfo);
        }
    }

    /**
     * <p>[概 要] 定間隔計測値取得処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param monitorEquipInfo 簡易しきい値監視設備情報
     * @param noticeInfo 簡易しきい値通知情報
     * @param manageInputInfo 簡易しきい値管理入力情報
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    private void getRegintMeasInfo(
                DBConnection conn,
                KanniThrhldEquipResultInfoBO monitorEquipInfo,
                KanniNoticeResultInfoBO noticeInfo,
                KanniThrhldTimerManageInputBO manageInputInfo)
        throws BusinessComponentException, EscapeBusinessComponentException {

        // 簡易しきい値監視設備の定間隔計測情報を取得する。
        SelectRegintMeasInfoDAO regintMeasInfoDAO = new SelectRegintMeasInfoDAO();
        List regintMeasInfoList;
        try {
            // 簡易しきい値監視設備検索クラスの実行
            regintMeasInfoList = (List)regintMeasInfoDAO.select(conn, monitorEquipInfo);
        } catch (SQLException ex) {
            throw new BusinessComponentException(ex.getMessage(), ex);
        }

        // 検索結果が0件の場合、簡易しきい値監視終了通知処理を呼び出す。
        if (regintMeasInfoList.isEmpty()) {
            doMonitorEndNotice(conn, monitorEquipInfo, noticeInfo, manageInputInfo);

        // 検索結果が1件以上の場合
        } else {
            // 検索結果の定間隔計測情報を取得する。
            RegintMeasResultInfoBO resultInfoBo = (RegintMeasResultInfoBO)regintMeasInfoList.get(0);

            // 簡易しきい値監視設備情報の逸脱判定前フラグが0（正常）の場合
            if (monitorEquipInfo.getItsudatsuJudgeBeforeFlg().equals(KanniItsudatsuFlgConstants.NORMAL)) {

                // 定間隔計測情報の計測値が空(null)でない場合、簡易しきい値計測逸脱状態判定処理を
                // 呼び出す。
                if (resultInfoBo.getKeisoku() != null) {
                    doMeasDvatStatJudge(conn, monitorEquipInfo, noticeInfo, resultInfoBo, manageInputInfo);

                // 定間隔計測情報の計測値が空(null)の場合、簡易しきい値監視終了通知処理を呼び出す。
                } else {
                    doMonitorEndNotice(conn, monitorEquipInfo, noticeInfo, manageInputInfo);
                }

            // 簡易しきい値監視設備情報の逸脱フラグが1（上限逸脱）または2（下限逸脱）の場合
            } else if (monitorEquipInfo.getItsudatsuJudgeBeforeFlg().equals(KanniItsudatsuFlgConstants.MAX_DEVIATED)
                        || monitorEquipInfo.getItsudatsuJudgeBeforeFlg().equals(
                                KanniItsudatsuFlgConstants.MIN_DEVIATED)) {

                // 定間隔計測情報の計測値エラーコードが2（計測不能）、または3（計測値異常）、
                // または9（計測端子なし）の場合
                if (resultInfoBo.getKeisokuErrCd() == KeisokuErrCdConstants.MEASUREMENT_BAD
                        || resultInfoBo.getKeisokuErrCd() == KeisokuErrCdConstants.MEASUREMENT_VALUE_TROUBLE
                        || resultInfoBo.getKeisokuErrCd() == KeisokuErrCdConstants.NO_MEASUREMENT_TERMINAL) {

                    // 簡易しきい値監視設備逸脱状態更新のDAOを宣言する。
                    UpdateSelectKanniThrhldEquipStatDAO kanniThrhldEquipStatUpdateDAO
                        = new UpdateSelectKanniThrhldEquipStatDAO();

                    // 故障管理ID:0001450 変更開始
                    //// 簡易しきい値監視設備情報の逸脱フラグ設定値を元に簡易しきい値管理入力情報を設定する。
                    //// 逸脱フラグ=簡易しきい値監視設備情報の逸脱フラグ設定値
                    //manageInputInfo.setItsudatsuFlg(monitorEquipInfo.getItsudatsuJudgeBeforeFlg());
                    // 計測値エラーが有りなので、計測値は逸脱状態ではないと判断する。
                    // 簡易しきい値管理入力情報の逸脱フラグに0（正常）を設定する。
                    manageInputInfo.setItsudatsuFlg(KanniItsudatsuFlgConstants.NORMAL);
                    // 故障管理ID:0001450 変更終了
                    kanniThrhldEquipStatUpdateDAO.addUpdateColumn(
                            UpdateSelectKanniThrhldEquipStatDAO.COLUMN_ITSUDATSU_FLG);

                    // 計測値=定間隔計測情報の計測値
                    manageInputInfo.setKeisoku(resultInfoBo.getKeisoku());
                    kanniThrhldEquipStatUpdateDAO.addUpdateColumn(
                            UpdateSelectKanniThrhldEquipStatDAO.COLUMN_KANNI_ITSUDATSU_VALUE);

                    if (monitorEquipInfo.getItsudatsuJudgeBeforeFlg().equals(KanniItsudatsuFlgConstants.MAX_DEVIATED)) {
                        // 上限逸脱開始日時=null
                        manageInputInfo.setKanninUpTime(null);
                        kanniThrhldEquipStatUpdateDAO.addUpdateColumn(
                                UpdateSelectKanniThrhldEquipStatDAO.COLUMN_KANNIN_UP_TIME);
                    } else {
                        // 下限逸脱開始日時=null
                        manageInputInfo.setKanninDownTime(null);
                        kanniThrhldEquipStatUpdateDAO.addUpdateColumn(
                                UpdateSelectKanniThrhldEquipStatDAO.COLUMN_KANNIN_DOWN_TIME);
                    }

                    // 入力情報を元に、簡易しきい値監視設備逸脱状態を更新する。更新の成否は意識しない。
                    try {
                        kanniThrhldEquipStatUpdateDAO.update(conn, manageInputInfo, true);
                    } catch (SQLException ex) {
                        throw new BusinessComponentException(ex.getMessage(), ex);
                    }

                // 定間隔計測情報の計測値エラーコードが2（計測不能）、または3（計測値異常）、
                // または9（計測端子なし）以外の場合
                } else {

                    // 定間隔計測情報の計測値が空(null)でない場合、簡易しきい値計測逸脱状態判定処理を
                    // 呼び出す。
                    if (resultInfoBo.getKeisoku() != null) {
                        doMeasDvatStatJudge(conn, monitorEquipInfo, noticeInfo, resultInfoBo, manageInputInfo);

                    // 定間隔計測情報の計測値が空(null)の場合、簡易しきい値監視終了通知処理を呼び出す。
                    } else {
                        doMonitorEndNotice(conn, monitorEquipInfo, noticeInfo, manageInputInfo);
                    }
                }
            }
        }
    }

    /**
     * <p>[概 要] 簡易しきい値計測逸脱状態判定処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param monitorEquipInfo 簡易しきい値監視設備情報
     * @param noticeInfo 簡易しきい値通知情報
     * @param regintMeasInfo 定間隔計測情報
     * @param manageInputInfo 簡易しきい値管理入力情報
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    private void doMeasDvatStatJudge(
                DBConnection conn,
                KanniThrhldEquipResultInfoBO monitorEquipInfo,
                KanniNoticeResultInfoBO noticeInfo,
                RegintMeasResultInfoBO regintMeasInfo,
                KanniThrhldTimerManageInputBO manageInputInfo)
        throws BusinessComponentException, EscapeBusinessComponentException {

        // 簡易しきい値監視設備の計測値の逸脱状態を判定する。
        //簡易しきい値監視設備情報の簡易しきい値指定区分が1(上限)、または3(両方有効)の場合
        if (monitorEquipInfo.getKanniKubun() == KanniKubunConstants.MAX_THRHLD
                || monitorEquipInfo.getKanniKubun() == KanniKubunConstants.MAX_MIN_THRHLD) {

            // 定間隔計測情報の計測値(逸脱値) > 簡易しきい値監視設備情報の簡易しきい値
            // 上限値の場合、逸脱判定後フラグに1(上限を設定)
            if (regintMeasInfo.getKeisoku().compareTo(monitorEquipInfo.getKanniUpValue()) > 0) {
                monitorEquipInfo.setItsudatsuJudgeAfterFlg(KanniItsudatsuFlgConstants.MAX_DEVIATED);

            // 簡易しきい値監視設備情報の計測値(逸脱値) ≦ 簡易しきい値監視設備情報の簡易しきい値
            // 上限値の場合、逸脱判定後フラグに0(正常)を設定
            } else {
                monitorEquipInfo.setItsudatsuJudgeAfterFlg(KanniItsudatsuFlgConstants.NORMAL);
            }
        } else {
            // 下限逸脱に初期値:0(正常)を設定
            monitorEquipInfo.setItsudatsuJudgeAfterFlg(KanniItsudatsuFlgConstants.NORMAL);
        }

        // 逸脱判定後フラグが1(上限)以外の場合
        if (!monitorEquipInfo.getItsudatsuJudgeAfterFlg().equals(KanniItsudatsuFlgConstants.MAX_DEVIATED)) {

            //簡易しきい値監視設備情報の簡易しきい値指定区分が2(下限)、または3(両方有効)の場合
            if (monitorEquipInfo.getKanniKubun() == KanniKubunConstants.MIN_THRHLD
                    || monitorEquipInfo.getKanniKubun() == KanniKubunConstants.MAX_MIN_THRHLD) {

                // 定間隔計測情報の計測値(逸脱値) < 簡易しきい値監視設備情報の簡易しきい値
                // 下限値の場合、逸脱判定後フラグに2(下限を設定)
                if (regintMeasInfo.getKeisoku().compareTo(monitorEquipInfo.getKanniDownValue()) < 0) {
                    monitorEquipInfo.setItsudatsuJudgeAfterFlg(KanniItsudatsuFlgConstants.MIN_DEVIATED);

                // 簡易しきい値監視設備情報の計測値(逸脱値) ≧ 簡易しきい値監視設備情報の簡易しきい値
                // 下限値の場合、逸脱判定後フラグに0(正常)を設定
                } else {
                    monitorEquipInfo.setItsudatsuJudgeAfterFlg(KanniItsudatsuFlgConstants.NORMAL);
                }
            }
        }

        // 簡易しきい値監視設備逸脱状態更新のDAOを宣言する。
        UpdateSelectKanniThrhldEquipStatDAO kanniThrhldEquipStatUpdateDAO
            = new UpdateSelectKanniThrhldEquipStatDAO();

        // 逸脱判定前フラグ、逸脱判定後フラグ設定値を元に簡易しきい値Enの更新項目および更新情報を設定する。
        String beforeValue = monitorEquipInfo.getItsudatsuJudgeBeforeFlg();
        String afterValue = monitorEquipInfo.getItsudatsuJudgeAfterFlg();

        // 逸脱判定前フラグ=0(正常)の場合
        if (beforeValue.equals(KanniItsudatsuFlgConstants.NORMAL)) {
            // 逸脱判定後フラグ=1(上限逸脱)の場合
            if (afterValue.equals(KanniItsudatsuFlgConstants.MAX_DEVIATED)) {

                // 逸脱判定前フラグ:0(正常)・逸脱判定後フラグ:1(上限逸脱)の場合の簡易しきい値En更新情報を設定する
                // 上限逸脱開始日時=システム時間
                kanniThrhldEquipStatUpdateDAO.addUpdateColumn(
                        UpdateSelectKanniThrhldEquipStatDAO.COLUMN_KANNIN_UP_TIME);
                manageInputInfo.setKanninUpTime(new Timestamp(System.currentTimeMillis()));
                monitorEquipInfo.setKanninUpTime(manageInputInfo.getKanninUpTime());

                // 逸脱フラグ=逸脱判定後フラグ
                manageInputInfo.setItsudatsuFlg(monitorEquipInfo.getItsudatsuJudgeAfterFlg());
                kanniThrhldEquipStatUpdateDAO.addUpdateColumn(
                        UpdateSelectKanniThrhldEquipStatDAO.COLUMN_ITSUDATSU_FLG);
                // 簡易しきい値逸脱値=計測値
                manageInputInfo.setKeisoku(regintMeasInfo.getKeisoku());
                kanniThrhldEquipStatUpdateDAO.addUpdateColumn(
                        UpdateSelectKanniThrhldEquipStatDAO.COLUMN_KANNI_ITSUDATSU_VALUE);

            // 逸脱判定後フラグ=2(下限逸脱)の場合
            } else if (afterValue.equals(KanniItsudatsuFlgConstants.MIN_DEVIATED)) {

                // 逸脱判定前フラグ:0(正常)・逸脱判定後フラグ:2(下限逸脱)の場合の簡易しきい値En更新情報を設定する
                // 下限逸脱開始日時=システム時間
                kanniThrhldEquipStatUpdateDAO.addUpdateColumn(
                        UpdateSelectKanniThrhldEquipStatDAO.COLUMN_KANNIN_DOWN_TIME);
                manageInputInfo.setKanninDownTime(new Timestamp(System.currentTimeMillis()));
                monitorEquipInfo.setKanninDownTime(manageInputInfo.getKanninDownTime());

                // 逸脱フラグ=逸脱判定後フラグ
                manageInputInfo.setItsudatsuFlg(monitorEquipInfo.getItsudatsuJudgeAfterFlg());
                kanniThrhldEquipStatUpdateDAO.addUpdateColumn(
                        UpdateSelectKanniThrhldEquipStatDAO.COLUMN_ITSUDATSU_FLG);
                // 簡易しきい値逸脱値=計測値
                manageInputInfo.setKeisoku(regintMeasInfo.getKeisoku());
                kanniThrhldEquipStatUpdateDAO.addUpdateColumn(
                        UpdateSelectKanniThrhldEquipStatDAO.COLUMN_KANNI_ITSUDATSU_VALUE);
            }

        // 逸脱判定前フラグ=1(上限逸脱)の場合
        } else if (beforeValue.equals(KanniItsudatsuFlgConstants.MAX_DEVIATED)) {

            // 逸脱判定後フラグ=0(正常)の場合
            if (afterValue.equals(KanniItsudatsuFlgConstants.NORMAL)) {
                // 逸脱判定前フラグ:1(上限逸脱)・逸脱判定後フラグ:0(正常)の場合の簡易しきい値En更新情報を設定する
                // 上限逸脱開始日時=null
                manageInputInfo.setKanninUpTime(null);
                kanniThrhldEquipStatUpdateDAO.addUpdateColumn(
                        UpdateSelectKanniThrhldEquipStatDAO.COLUMN_KANNIN_UP_TIME);
                // 逸脱フラグ=逸脱判定後フラグ
                manageInputInfo.setItsudatsuFlg(monitorEquipInfo.getItsudatsuJudgeAfterFlg());
                kanniThrhldEquipStatUpdateDAO.addUpdateColumn(
                        UpdateSelectKanniThrhldEquipStatDAO.COLUMN_ITSUDATSU_FLG);
                // 簡易しきい値逸脱値=null
                manageInputInfo.setKeisoku(null);
                kanniThrhldEquipStatUpdateDAO.addUpdateColumn(
                        UpdateSelectKanniThrhldEquipStatDAO.COLUMN_KANNI_ITSUDATSU_VALUE);

            // 逸脱判定後フラグ=1(上限逸脱)の場合
            } else if (afterValue.equals(KanniItsudatsuFlgConstants.MAX_DEVIATED)) {

                // 逸脱判定前フラグ:1(上限逸脱)・逸脱判定後フラグ:1(上限逸脱)の場合の簡易しきい値En更新情報を設定する
                // 簡易しきい値逸脱値=計測値
                manageInputInfo.setKeisoku(regintMeasInfo.getKeisoku());
                kanniThrhldEquipStatUpdateDAO.addUpdateColumn(
                        UpdateSelectKanniThrhldEquipStatDAO.COLUMN_KANNI_ITSUDATSU_VALUE);

            // 逸脱判定後フラグ=2(下限逸脱)の場合
            } else if (afterValue.equals(KanniItsudatsuFlgConstants.MIN_DEVIATED)) {

                // 逸脱判定前フラグ:1(上限逸脱)・逸脱判定後フラグ:2(下限逸脱)の場合の簡易しきい値En更新情報を設定する
                // 上限逸脱開始日時=null
                manageInputInfo.setKanninUpTime(null);
                kanniThrhldEquipStatUpdateDAO.addUpdateColumn(
                        UpdateSelectKanniThrhldEquipStatDAO.COLUMN_KANNIN_UP_TIME);
                // 下限逸脱開始日時=システム時間
                kanniThrhldEquipStatUpdateDAO.addUpdateColumn(
                        UpdateSelectKanniThrhldEquipStatDAO.COLUMN_KANNIN_DOWN_TIME);
                manageInputInfo.setKanninDownTime(new Timestamp(System.currentTimeMillis()));
                monitorEquipInfo.setKanninDownTime(manageInputInfo.getKanninDownTime());

                // 逸脱フラグ=逸脱判定後フラグ
                manageInputInfo.setItsudatsuFlg(monitorEquipInfo.getItsudatsuJudgeAfterFlg());
                kanniThrhldEquipStatUpdateDAO.addUpdateColumn(
                        UpdateSelectKanniThrhldEquipStatDAO.COLUMN_ITSUDATSU_FLG);
                // 簡易しきい値逸脱値=計測値
                manageInputInfo.setKeisoku(regintMeasInfo.getKeisoku());
                kanniThrhldEquipStatUpdateDAO.addUpdateColumn(
                        UpdateSelectKanniThrhldEquipStatDAO.COLUMN_KANNI_ITSUDATSU_VALUE);
            }

        // 逸脱判定前フラグ=2(下限逸脱)の場合
        } else if (beforeValue.equals(KanniItsudatsuFlgConstants.MIN_DEVIATED)) {

            // 逸脱判定後フラグ=0(正常)の場合
            if (afterValue.equals(KanniItsudatsuFlgConstants.NORMAL)) {
                // 逸脱判定前フラグ:2(下限逸脱)・逸脱判定後フラグ:0(正常)の場合の簡易しきい値En更新情報を設定する
                // 下限逸脱開始日時=null
                manageInputInfo.setKanninDownTime(null);
                kanniThrhldEquipStatUpdateDAO.addUpdateColumn(
                        UpdateSelectKanniThrhldEquipStatDAO.COLUMN_KANNIN_DOWN_TIME);
                // 逸脱フラグ=逸脱判定後フラグ
                manageInputInfo.setItsudatsuFlg(monitorEquipInfo.getItsudatsuJudgeAfterFlg());
                kanniThrhldEquipStatUpdateDAO.addUpdateColumn(
                        UpdateSelectKanniThrhldEquipStatDAO.COLUMN_ITSUDATSU_FLG);
                // 簡易しきい値逸脱値=null
                manageInputInfo.setKeisoku(null);
                kanniThrhldEquipStatUpdateDAO.addUpdateColumn(
                        UpdateSelectKanniThrhldEquipStatDAO.COLUMN_KANNI_ITSUDATSU_VALUE);

            // 逸脱判定後フラグ=1(上限逸脱)の場合
            } else if (afterValue.equals(KanniItsudatsuFlgConstants.MAX_DEVIATED)) {

                // 逸脱判定前フラグ:2(下限逸脱)・逸脱判定後フラグ:1(上限逸脱)の場合の簡易しきい値En更新情報を設定する
                // 上限逸脱開始日時=システム時間
                kanniThrhldEquipStatUpdateDAO.addUpdateColumn(
                        UpdateSelectKanniThrhldEquipStatDAO.COLUMN_KANNIN_UP_TIME);
                manageInputInfo.setKanninUpTime(new Timestamp(System.currentTimeMillis()));
                monitorEquipInfo.setKanninUpTime(manageInputInfo.getKanninUpTime());

                // 下限逸脱開始日時=null
                manageInputInfo.setKanninDownTime(null);
                kanniThrhldEquipStatUpdateDAO.addUpdateColumn(
                        UpdateSelectKanniThrhldEquipStatDAO.COLUMN_KANNIN_DOWN_TIME);
                // 逸脱フラグ=逸脱判定後フラグ
                manageInputInfo.setItsudatsuFlg(monitorEquipInfo.getItsudatsuJudgeAfterFlg());
                kanniThrhldEquipStatUpdateDAO.addUpdateColumn(
                        UpdateSelectKanniThrhldEquipStatDAO.COLUMN_ITSUDATSU_FLG);
                // 簡易しきい値逸脱値=計測値
                manageInputInfo.setKeisoku(regintMeasInfo.getKeisoku());
                kanniThrhldEquipStatUpdateDAO.addUpdateColumn(
                        UpdateSelectKanniThrhldEquipStatDAO.COLUMN_KANNI_ITSUDATSU_VALUE);

            // 逸脱判定後フラグ=2(下限逸脱)の場合
            } else if (afterValue.equals(KanniItsudatsuFlgConstants.MIN_DEVIATED)) {

                // 逸脱判定前フラグ:2(下限逸脱)・逸脱判定後フラグ:2(下限逸脱)の場合の簡易しきい値En更新情報を設定する
                // 簡易しきい値逸脱値=計測値
                manageInputInfo.setKeisoku(regintMeasInfo.getKeisoku());
                kanniThrhldEquipStatUpdateDAO.addUpdateColumn(
                        UpdateSelectKanniThrhldEquipStatDAO.COLUMN_KANNI_ITSUDATSU_VALUE);
            }
        }

        // 逸脱判定前フラグ、逸脱判定後フラグがともに正常とならない場合、
        // 簡易しきい値監視設備の逸脱状態を更新する。
        if (!(beforeValue.equals(KanniItsudatsuFlgConstants.NORMAL) && afterValue.equals(
                KanniItsudatsuFlgConstants.NORMAL))) {
            int updateRecCount = 0;
            try {
                updateRecCount = kanniThrhldEquipStatUpdateDAO.update(conn, manageInputInfo, true);
            } catch (SQLException ex) {
                throw new BusinessComponentException(ex.getMessage(), ex);
            }

            // 更新件数が1件以外時、以降の通知処理を行わない。
            if (updateRecCount != 1) {
                return;
            }
        }

        // 逸脱判定後フラグが正常の場合、簡易しきい値監視終了通知処理を呼び出す。
        if (afterValue.equals(KanniItsudatsuFlgConstants.NORMAL)) {
            doMonitorEndNotice(conn, monitorEquipInfo, noticeInfo, manageInputInfo);

        // 逸脱判定後フラグが正常以外の場合、簡易しきい値監視逸脱通知処理を呼び出す。
        } else {
            doMonitorDvatNotice(conn, monitorEquipInfo, noticeInfo, manageInputInfo);
        }
    }

    /**
     * <p>[概 要] 簡易しきい値監視終了通知処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param monitorEquipInfo 簡易しきい値監視設備情報
     * @param noticeInfo 簡易しきい値通知情報
     * @param manageInputInfo 簡易しきい値管理入力情報
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    private void doMonitorEndNotice(
                DBConnection conn,
                KanniThrhldEquipResultInfoBO monitorEquipInfo,
                KanniNoticeResultInfoBO noticeInfo,
                KanniThrhldTimerManageInputBO manageInputInfo)
        throws BusinessComponentException, EscapeBusinessComponentException {

        // 簡易しきい値監視設備情報の簡易しきい値ステータスコードが4(終了通知済み)の場合、処理を終了する。
        if (monitorEquipInfo.getKanninStsCd() == KanninStsCdConstants.END_NOTICE_ALARM_CONFIRM) {
            return;
        }

        // 簡易しきい値終了の通知実施有無を判定する。
        // システム日時 < 簡易しきい値監視設備情報の終了予定日時の場合、処理を終了する。
        if (monitorEquipInfo.getEndYtiTime().after(new Timestamp(System.currentTimeMillis()))) {
            return;
        }

        // システム日時 ≧ 簡易しきい値監視設備情報の終了予定日時の場合、ステータスコードの更新、
        // 通知情報設定を行う。
        // CW32-0489 SI変更開始
        //// 簡易しきい値管理入力情報の簡易しきい値ステータスコードに3(終了済み)を設定する。
        //manageInputInfo.setKanninStsCd(KanninStsCdConstants.END);

        // 簡易しきい値管理入力情報の簡易しきい値ステータスコードが5(タイムアウト時対象装置なし)の場合、
        // 簡易しきい値管理入力情報の簡易しきい値ステータスコードを6(終了済み(対象装置なし))に更新する。
        if (manageInputInfo.getKanninStsCd() == KanninStsCdConstants.TIMEOUT_NO_TARGET_EQUIP) {
            manageInputInfo.setKanninStsCd(KanninStsCdConstants.END_NO_TARGET_EQUIP);
        } else {
            //簡易しきい値管理入力情報の簡易しきい値ステータスコードに3(終了済み)を設定する。
            manageInputInfo.setKanninStsCd(KanninStsCdConstants.END);
        }
        // CW32-0489 SI変更終了

        // 簡易しきい値監視設備の簡易しきい値ステータスコードを更新する。
        // CW32-0489 SI変更行
        //if (!updateKanninStsCd(conn, monitorEquipInfo, KanninStsCdConstants.END)) {
        if (!updateKanninStsCd(conn, monitorEquipInfo, manageInputInfo.getKanninStsCd())) {
            // 更新失敗時はこの簡易しきい値監視設備情報を無視する。
            return;
        }

        // 簡易しきい値通知情報設定処理を呼び出し、作成した通知情報(要求電文情報)を
        // 簡易しきい値終了通知リストに追加する。
        exitNoticeArrays.add(
                setKanniThrhldNoticeInfo(conn, monitorEquipInfo, noticeInfo, manageInputInfo));

    }

    /**
     * <p>[概 要] 簡易しきい値監視逸脱通知処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param monitorEquipInfo 簡易しきい値監視設備情報
     * @param noticeInfo 簡易しきい値通知情報
     * @param manageInputInfo 簡易しきい値管理入力情報
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    private void doMonitorDvatNotice(
                DBConnection conn,
                KanniThrhldEquipResultInfoBO monitorEquipInfo,
                KanniNoticeResultInfoBO noticeInfo,
                KanniThrhldTimerManageInputBO manageInputInfo)
        throws BusinessComponentException, EscapeBusinessComponentException {

        // 簡易しきい値監視設備情報の逸脱判定後フラグが1(上限)の場合
        if (monitorEquipInfo.getItsudatsuJudgeAfterFlg().equals(KanniItsudatsuFlgConstants.MAX_DEVIATED)) {

            // システム時間 ≧ 簡易しきい値監視設備情報の上限逸脱開始日時
            //   + 簡易しきい値監視設備情報の上限逸脱継続時間の場合
            // (上限逸脱開始日時:年月日のミリ秒)
            // (上限逸脱継続時間(分))
            Timestamp kanninUpTime = new Timestamp(monitorEquipInfo.getKanninUpTime().getTime()
                    + (monitorEquipInfo.getKanninUpKeizoku() * 60 * 1000));
            if (!kanninUpTime.after(new Timestamp(System.currentTimeMillis()))) {
                // 簡易しきい値管理入力情報の簡易しきい値ステータスコードに1(逸脱済み)を設定する
                manageInputInfo.setKanninStsCd(KanninStsCdConstants.DEVIATED);

                // 簡易しきい値監視設備の簡易しきい値ステータスコードを1(逸脱済み)に更新する。
                if (!updateKanninStsCd(conn, monitorEquipInfo, KanninStsCdConstants.DEVIATED)) {
                    // 更新失敗時はこの簡易しきい値監視設備情報を無視する。
                    return;
                }

                // 簡易しきい値通知情報設定処理を呼び出し、作成した通知情報(要求電文情報)を
                // 簡易しきい値逸脱通知リストに追加する。
                dvatNoticeArrays.add(
                        setKanniThrhldNoticeInfo(conn, monitorEquipInfo, noticeInfo, manageInputInfo));
            }

        // 簡易しきい値監視設備情報の逸脱判定後フラグが2(下限)の場合
        } else if (monitorEquipInfo.getItsudatsuJudgeAfterFlg().equals(KanniItsudatsuFlgConstants.MIN_DEVIATED)) {

            // システム時間 ≧ 簡易しきい値監視設備情報の下限逸脱開始日時
            //   + 簡易しきい値監視設備情報の下限逸脱継続時間の場合
            // (下限逸脱開始日時:年月日のミリ秒)
            // (下限逸脱継続時間(分))
            Timestamp kanninDownTime = new Timestamp(monitorEquipInfo.getKanninDownTime().getTime()
                    + (monitorEquipInfo.getKanninDownKeizoku() * 60 * 1000));
            if (!kanninDownTime.after(new Timestamp(System.currentTimeMillis()))) {
                // 簡易しきい値管理入力情報の簡易しきい値ステータスコードに1(逸脱済み)を設定する
                manageInputInfo.setKanninStsCd(KanninStsCdConstants.DEVIATED);

                // 簡易しきい値監視設備の簡易しきい値ステータスコードを1(逸脱済み)に更新する。
                if (!updateKanninStsCd(conn, monitorEquipInfo, KanninStsCdConstants.DEVIATED)) {
                    // 更新失敗時はこの簡易しきい値監視設備情報を無視する。
                    return;
                }

                // 簡易しきい値通知情報設定処理を呼び出し、作成した通知情報(要求電文情報)を
                // 簡易しきい値逸脱通知リストに追加する。
                dvatNoticeArrays.add(
                        setKanniThrhldNoticeInfo(conn, monitorEquipInfo, noticeInfo, manageInputInfo));
            }
        }
    }

    /**
     * <p>[概 要] 簡易しきい値通知情報設定処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 簡易しきい値監視設備取得処理から簡易しきい値通知情報設定処理を呼び出す場合、</p>
     * <p>        当メソッドを呼び出してください。</p>
     * @param conn DBコネクション
     * @param monitorEquipInfo 簡易しきい値監視設備情報
     * @return 簡易しきい値配信要求電文情報、対応する簡易しきい値Enのデータがない場合はnullを返却する。
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    private KanniThrhldPublishBO setKanniThrhldNoticeInfo(
            DBConnection conn,
            KanniThrhldEquipResultInfoBO monitorEquipInfo)
    throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("簡易しきい値通知情報取得");
        }

        // 簡易しきい値通知情報を取得する。
        KanniNoticeResultInfoBO resultInfo = selectKanniNoticeInfo(conn, monitorEquipInfo);
        if (resultInfo == null) {
            return null;
        }

        // 県域支店ＣＤ、サービスセンタＣＤを簡易しきい値管理入力情報に設定する。
        KanniThrhldTimerManageInputBO manageInputInfo = new KanniThrhldTimerManageInputBO();
        manageInputInfo.setEigyoCd(resultInfo.getEigyoCd());  // 県域支店ＣＤ
        manageInputInfo.setScCd(resultInfo.getScCd());        // サービスセンタＣＤ

        return setKanniThrhldNoticeInfo(conn, monitorEquipInfo, resultInfo, manageInputInfo);

    }

    /**
     * <p>[概 要] 簡易しきい値通知情報設定処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param monitorEquipInfo 簡易しきい値監視設備情報
     * @param noticeInfo 簡易しきい値通知情報
     * @param manageInputInfo 簡易しきい値管理入力情報
     * @return 簡易しきい値配信要求電文情報
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    private KanniThrhldPublishBO setKanniThrhldNoticeInfo(
            DBConnection conn,
            KanniThrhldEquipResultInfoBO monitorEquipInfo,
            KanniNoticeResultInfoBO noticeInfo,
            KanniThrhldTimerManageInputBO manageInputInfo)
    throws BusinessComponentException, EscapeBusinessComponentException {

        // 計測内容・計測単位の各情報を取得する。
        SelectKeisokuInfoDAO keisokuInfoDAO = new SelectKeisokuInfoDAO();
        List keisokuInfoList;
        KeisokuResultInfoBO keisokuResultInfo = null;
        try {
            keisokuInfoList = (List)keisokuInfoDAO.select(conn, monitorEquipInfo);
        } catch (SQLException ex) {
            throw new BusinessComponentException(ex.getMessage(), ex);
        }

        // 検索結果がない場合、nullを返却する。
        if (keisokuInfoList.isEmpty()) {
            return null;
        }

        // 検索結果の計測情報を取得する。
        keisokuResultInfo = (KeisokuResultInfoBO)keisokuInfoList.get(0);

        // 簡易しきい値配信要求電文のインスタンスを生成する。
        KanniThrhldPublishBO messageBO = new KanniThrhldPublishBO();

        // RE試験状態を取得する。
        SelectRETestStsDAO reTestStsDAO = new SelectRETestStsDAO();
        List reTestStsInfoList;
        try {
            reTestStsInfoList = (List)reTestStsDAO.select(conn, monitorEquipInfo);
        } catch (SQLException ex) {
            throw new BusinessComponentException(ex.getMessage(), ex);
        }
        int reTestStsCountVal = ((Integer)reTestStsInfoList.get(0)).intValue();

        // 検索結果のカウント結果が0件の場合、電文のRE試験状態項目に0(未試験)を設定する。
        if (reTestStsCountVal == 0) {
            messageBO.setReTestSts(0);
        // 検索結果のカウント結果が1件以上の場合、電文のRE試験状態項目に1(試験中)を設定する。
        } else if (reTestStsCountVal >= 1) {
            messageBO.setReTestSts(1);
        }


        // 装置試験状態を取得する。
        SelectSotiTestStsDAO sotiTestStsDAO = new SelectSotiTestStsDAO();
        List sotiTestStsInfoList;
        try {
            sotiTestStsInfoList = (List)sotiTestStsDAO.select(conn, monitorEquipInfo);
        } catch (SQLException ex) {
            throw new BusinessComponentException(ex.getMessage(), ex);
        }
        int sotiTestStsCountVal = ((Integer)sotiTestStsInfoList.get(0)).intValue();

        // 検索結果のカウント結果が0件の場合、電文の装置試験状態項目に0(未試験)を設定する。
        if (sotiTestStsCountVal == 0) {
            messageBO.setSotiTestSts(0);
        // 検索結果のカウント結果が1件以上の場合、電文の装置試験状態項目に1(試験中)を設定する。
        } else if (sotiTestStsCountVal >= 1) {
            messageBO.setSotiTestSts(1);
        }


        // 入局状態を取得する。
        SelectEnterStsDAO enterStsDAO = new SelectEnterStsDAO();
        List enterStsInfoList;
        try {
            enterStsInfoList = (List)enterStsDAO.select(conn, monitorEquipInfo);
        } catch (SQLException ex) {
            throw new BusinessComponentException(ex.getMessage(), ex);
        }

        // 検索結果のカウント結果が0件の場合、電文の入局状態項目に0(退局)を設定する。
        int enterStsCountVal = ((Integer)enterStsInfoList.get(0)).intValue();
        if (enterStsCountVal == 0) {
            messageBO.setEnterSts(0);
        // 検索結果のカウント結果が1件以上の場合、電文の入局状態項目に1(入局中)を設定する。
        } else if (enterStsCountVal >= 1) {
            messageBO.setEnterSts(1);
        }


        // 特異情報検索条件をBOに設定する。
        TokuiInfoUmuInputBO inputBO = new TokuiInfoUmuInputBO();
        // 県域支店ＣＤ＝簡易しきい値管理入力情報の同項目
        inputBO.setEigyoCd(manageInputInfo.getEigyoCd());
        // サービスセンタＣＤ＝簡易しきい値管理入力情報の同項目
        inputBO.setScCd(manageInputInfo.getScCd());
        // ビルＩＤ＝簡易しきい値監視設備情報の同項目
        inputBO.setBillId(monitorEquipInfo.getBillId());
        // 監視装置ID＝簡易しきい値監視設備情報の同項目
        inputBO.setSotiId(monitorEquipInfo.getSotiId());

        // ビル特異情報有無を取得する。
        SelectBillTokuiInfoGetDAO billTokuiInfoUmuDAO = new SelectBillTokuiInfoGetDAO(null);
        List billTokuiInfoUmuList;
        try {
            billTokuiInfoUmuList = (List)billTokuiInfoUmuDAO.select(conn, inputBO);
        } catch (SQLException ex) {
            throw new BusinessComponentException(ex.getMessage(), ex);
        }

        // 検索結果のカウント結果が0件の場合、電文のビル特異情報有無項目に0(無し)を設定する。
        int billTokuiInfoUmuCountVal = ((Integer)billTokuiInfoUmuList.get(0)).intValue();
        if (billTokuiInfoUmuCountVal == 0) {
            messageBO.setBillTokuiInfoUmu(0);
        // 検索結果のカウント結果が1件以上の場合、電文のビル特異情報有無項目に1(有り)を設定する。
        } else if (billTokuiInfoUmuCountVal >= 1) {
            messageBO.setBillTokuiInfoUmu(1);
        }


        // 装置特異情報有無を取得する。
        SelectNoticeInfoTokuiInfoGetDAO sotiTokuiInfoUmuDAO = new SelectNoticeInfoTokuiInfoGetDAO(null);
        List sotiTokuiInfoUmuList;
        try {
            sotiTokuiInfoUmuList = (List)sotiTokuiInfoUmuDAO.select(conn, inputBO);
        } catch (SQLException ex) {
            throw new BusinessComponentException(ex.getMessage(), ex);
        }

        // 検索結果のカウント結果が0件の場合、電文の装置特異情報有無項目に0(無し)を設定する。
        int sotiTokuiInfoUmuCountVal = ((Integer)sotiTokuiInfoUmuList.get(0)).intValue();
        if (sotiTokuiInfoUmuCountVal == 0) {
            messageBO.setSotiTokuiInfoUmu(0);
        // 検索結果のカウント結果が1件以上の場合、電文の装置特異情報有無項目に1(有り)を設定する。
        } else if (sotiTokuiInfoUmuCountVal >= 1) {
            messageBO.setSotiTokuiInfoUmu(1);
        }


        //  端末グループIDを取得する。
        SelectTermGroupIdDAO termGroupIdDAO = new SelectTermGroupIdDAO();
        List termGroupIdInfoList;
        try {
            termGroupIdInfoList = (List)termGroupIdDAO.select(conn, monitorEquipInfo);
        } catch (SQLException ex) {
            throw new BusinessComponentException(ex.getMessage(), ex);
        }

        // 検索結果の端末グループIDを要求電文の端末グループIDに設定する。
        if (!termGroupIdInfoList.isEmpty()) {
            // 検索結果の端末グループID情報を電文の端末グループＩＤに設定する。
            messageBO.setTermGroupId(((Long)termGroupIdInfoList.get(0)).longValue());
        }

        // 送信元機能ID:M0601
        messageBO.setSenderFunctionId(FUNCTION_ID);
        // 送信元機能名:簡易しきい値管理機能
        messageBO.setSenderFunctionName(FUNCTION_NAME);
        // 簡易しきい値管理ＩＤ
        messageBO.setKanniShikiiId(monitorEquipInfo.getKanniShikiiId());
        // 簡易しきい値名称
        messageBO.setKanniShikiiNm(monitorEquipInfo.getKanniShikiiNm());
        // 通知日時
        // 連絡先
        messageBO.setRenrakuNm(monitorEquipInfo.getRenrakuNm());
        // 通知内容
        messageBO.setTuchiNm(monitorEquipInfo.getTuchiNm());
        // 県域支店ＣＤ
        messageBO.setEigyoCd(noticeInfo.getEigyoCd());
        // 県域支店名称
        messageBO.setEigyoNm(noticeInfo.getEigyoNm());
        // サービスセンタＣＤ
        messageBO.setScCd(noticeInfo.getScCd());
        // サービスセンタ名称
        messageBO.setScNm(noticeInfo.getScNm());
        // ビルＩＤ
        messageBO.setBillId(monitorEquipInfo.getBillId());
        // ビル名称
        messageBO.setBillNm(noticeInfo.getBillNm());
        // ビル読み仮名
        messageBO.setBillKnm(noticeInfo.getBillKnm());
        // ビルランク記号
        messageBO.setBillRank(noticeInfo.getBillRank());
        // ビル資産管理会社CD
        messageBO.setBillSisnkaiCd(noticeInfo.getBillSisnkaiCd());
        // ビル資産管理会社名称
        messageBO.setBillSisnkaiNm(noticeInfo.getBillSisnkaiNm());
        // 設置フロアＣＤ
        messageBO.setFloorCd(noticeInfo.getFloorCd());
        // 設置フロア名称
        messageBO.setFloorNm(noticeInfo.getFloorNm());
        // 監視装置ＩＤ
        messageBO.setSotiId(monitorEquipInfo.getSotiId());
        // 機器品名ＣＤ
        messageBO.setKikiCd(noticeInfo.getKikiCd());
        // 監視装置名称（共有）
        messageBO.setSotNm1(noticeInfo.getSotNm1());
        // 監視装置名称（個別）
        messageBO.setSotNm2(noticeInfo.getSotNm2());
        // 号器
        messageBO.setGoki(noticeInfo.getGoki());
        // 装置資産管理会社ＣＤ
        messageBO.setSotiSisnkaiCd(noticeInfo.getSotiSisnkaiCd());
        // 装置資産管理会社名称
        messageBO.setSotiSisnkaiNm(noticeInfo.getSotiSisnkaiNm());
        // 資産管理事業所ＣＤ
        messageBO.setSisnjgshCd(noticeInfo.getSisnjgshCd());
        // 計測内容ＣＤ
        messageBO.setKeisokuCd(keisokuResultInfo.getKeisokuCd());
        // 計測内容名称
        messageBO.setKeisokuNm(keisokuResultInfo.getKeisokuNm());
        // 逸脱フラグ
        if (monitorEquipInfo.getItsudatsuJudgeAfterFlg() == null) {
            // 逸脱後判定フラグが未設定の場合、逸脱フラグに逸脱判定前フラグを設定
            messageBO.setItsudatsuFlg(monitorEquipInfo.getItsudatsuJudgeBeforeFlg());
        } else {
            // 上記以外の場合、逸脱フラグに逸脱判定後フラグを設定
            messageBO.setItsudatsuFlg(monitorEquipInfo.getItsudatsuJudgeAfterFlg());
        }
        // 極性
        messageBO.setKyokusei(keisokuResultInfo.getKyokusei());
        // 計測値
        messageBO.setKeisoku(manageInputInfo.getKeisoku());
        // 計測単位ＣＤ
        messageBO.setKeisokutaniCd(keisokuResultInfo.getKeisokutaniCd());
        // 計測単位名称
        messageBO.setKeisokutaniNm(keisokuResultInfo.getKeisokutaniNm());
        // 終了予定日時
        messageBO.setEndYtiTime(monitorEquipInfo.getEndYtiTime());
        // 通知端末種別ＣＤ
        messageBO.setTermTuchi(monitorEquipInfo.getTermTuchi());
        // 簡易しきい値指定区分
        messageBO.setKanniKubun(monitorEquipInfo.getKanniKubun());
        // 簡易しきい値上限値
        messageBO.setKanniUpValue(monitorEquipInfo.getKanniUpValue());     // 簡易しきい値上限値
        // 簡易しきい値下限値
        messageBO.setKanniDownValue(monitorEquipInfo.getKanniDownValue()); // 簡易しきい値下限値
        // 上限逸脱継続時間
        messageBO.setKanninUpKeizoku(monitorEquipInfo.getKanninUpKeizoku());     // 上限逸脱継続時間
        // 下限逸脱継続時間
        messageBO.setKanninDownKeizoku(monitorEquipInfo.getKanninDownKeizoku()); // 下限逸脱継続時間

        return messageBO;

    }

    /**
     * <p>[概 要] 簡易しきい値監視設備ステータスコード更新処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param monitorEquipInfo 簡易しきい値監視設備情報
     * @param stsCd ステータスコード更新値
     * @return 更新に成功した場合true、失敗した場合falseを返却
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    private boolean updateKanninStsCd(
            DBConnection conn, KanniThrhldEquipResultInfoBO monitorEquipInfo, int stsCd)
        throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("簡易しきい値監視設備ステータスコード更新");
            MHH.debug("簡易しきい値管理ＩＤ【" + monitorEquipInfo.getKanniShikiiId() + "】");
            MHH.debug("ステータスコード【" + stsCd + "】");
        }

        // ヒント句を設定します。
        HintClause hint = new HintClause();
        hint.clear();
        hint.setAccessPath(ACCESSPATH_KANNI_THRHL);
        hint.setComment(HINT);

        // SET句を設定します。
        UpdateClause update = new UpdateClause();
        update.clear();
        // 簡易しきい値・簡易しきい値ステータスコード = 引数のステータスコード更新値
        update.intColumn("A_KANNIN_STS_CD").setValue(stsCd);
        // 簡易しきい値・レコード更新日時 = システム日時
        update.timestampColumn("A_REC_TIMESTAMP").setSysdate();
        // 簡易しきい値・レコード更新者 = M0601(簡易しきい値管理機能ＩＤ)
        update.stringColumn("A_REC_UPDATE_ID").setValue(FUNCTION_ID);

        // WHERE条件の設定
        WhereClause where = new WhereClause();
        where.clear();
        // 簡易しきい値・簡易しきい値管理ＩＤ　＝　バインド変数（簡易しきい値監視設備の簡易しきい値管理ＩＤ）
        where.longColumn("A_KANNI_SHIKII_ID").equal(monitorEquipInfo.getKanniShikiiId());

        int updateRecCount = 0;
        try {
            // for update指定でupdate実行
            updateRecCount = SimpleSQLExecuter.updateWait(
                    conn, KANNI_THRHLD_TABLE_NAME, update, where, hint);
        } catch (SQLException ex) {
            throw new BusinessComponentException(ex.getMessage(), ex);
        }

        // 更新件数が1件以外時更新失敗とする。
        if (updateRecCount != 1) {
            return false;
        }
        return true;
    }

    /**
     * <p>[概 要] 簡易しきい値通知情報検索処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param monitorEquipInfo 簡易しきい値監視設備情報
     * @return 簡易しきい値通知情報。簡易しきい値管理IDに対応する通知情報が取得できなかった場合はnullを返却する。
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    private KanniNoticeResultInfoBO selectKanniNoticeInfo(
                DBConnection conn, KanniThrhldEquipResultInfoBO monitorEquipInfo)
        throws BusinessComponentException, EscapeBusinessComponentException {

        // 簡易しきい値通知情報を検索する。
        SelectKanniNoticeInfoDAO kanniNoticeInfoDAO = new SelectKanniNoticeInfoDAO();
        List kanniNoticeInfoList;
        try {
            kanniNoticeInfoList = (List)kanniNoticeInfoDAO.select(conn, monitorEquipInfo);
        } catch (SQLException ex) {
            throw new BusinessComponentException(ex.getMessage(), ex);
        }

        // 検索結果がない場合、nullを返却する。
        if (kanniNoticeInfoList.isEmpty()) {
            return null;
        } else {
            // 検索結果の簡易しきい値装置情報を返却する。
            return (KanniNoticeResultInfoBO)kanniNoticeInfoList.get(0);
        }
    }
}

/*
 * $Log: KanniThrhldTimerManageBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
