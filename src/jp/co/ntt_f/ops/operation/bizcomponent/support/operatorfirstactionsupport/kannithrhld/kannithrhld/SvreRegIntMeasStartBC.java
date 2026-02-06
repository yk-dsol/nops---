package jp.co.ntt_f.ops.operation.bizcomponent.support.operatorfirstactionsupport.kannithrhld.kannithrhld;

import java.sql.SQLException;
import java.text.DecimalFormat;
import java.text.MessageFormat;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMap;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMapKeys;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.OrderByClause;
import jp.co.ntt_f.ops.base.util.db.SelectClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.UpdateClause;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.ServerSbtConstants;
import jp.co.ntt_f.ops.common.constants.SvrJotaiFlgConstants;
import jp.co.ntt_f.ops.common.util.db.MultipurpCodeManager;
// III-V1-5-1 追加行
import jp.co.ntt_f.ops.common.util.db.OperatingSiteStateManager;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.regintmeasdisp.regintmeasdispoutsdconnect.RegIntMeasDispStartReqMsgBO;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.regintmeasdisp.regintmeasdispoutsdconnect.RegIntMeasDispStartReqMsgGroup;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.regintmeasdisp.regintmeasdispoutsdconnect.RegIntMeasManageIdGetReplyMsgBO;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.regintmeasdisp.regintmeasdispoutsdconnect.RegIntMeasManageIdGetReplyMsgGroup;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.regintmeasdisp.regintmeasdispoutsdconnect.RegIntMeasManageIdGetReqBC;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.regintmeasdisp.regintmeasdispoutsdconnect.RegIntMeasManageIdGetReqMsgBO;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.regintmeasdisp.regintmeasdispoutsdconnect.RegIntMeasStartReqBC;
import jp.co.ntt_f.ops.operation.bizcomponent.support.common.operatorfirstactionsupport.AbstractOperatorFirstActionBC;
import jp.co.ntt_f.ops.operation.common.constants.FunctionConstants;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] サイト切替切戻時定間隔計測開始のビジネスコンポーネントです。</p>
 * <p>[詳 細] サイト切替切戻時に、簡易しきい値監視設備の定間隔計測開始要求を行います。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2007/12/28 v3_2-35 新規</p>
 * <p>[履 歴] 2017/07/24 2017/05/26 III-V1-5-1 変更。</p>
 * <p>Copyright(c) 2007,2016 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.2 $</p>
 * @author 2007/12/28 米谷 幸城 初版
 * @author 2017/07/24 飯島 健一 III-V1-5-1 変更
 */
final class SvreRegIntMeasStartBC extends AbstractOperatorFirstActionBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SvreRegIntMeasStartBC.java,v 1.2 2017/07/24 05:41:17 k-iijima Exp $";

    /**
     * 実行機能名です。
     */
    // III-V1-5-1 修正行
    //private static final String FUNCTION_NAME = "激甚時定間隔計測開始処理";
    private static final String FUNCTION_NAME = "サイト切替切戻時定間隔計測開始処理";

    /**
     * SimpleSQLExecuterで実行するSELECT SQLのヒント句です。
     */
    private static final String HINT_SEL = DBUtil.createSelHintComment("SvreRegIntMeasStartBC");

    /**
     * SimpleSQLExecuterで実行するSELECT SQL（サーバ管理テーブル参照）のアクセスパスです。
     */
    private static final String SRCH_SERVER_ACCESSPATH = "INDEX(E_SERVER E_SERVER_N2)";

    /**
     * SimpleSQLExecuterで実行するUPDATE SQLのヒント句です。
     */
    private static final String HINT_UPD = DBUtil.createUpdHintComment("SvreRegIntMeasStartBC");

    /**
     * SimpleSQLExecuterで実行するUPDATE SQL（簡易しきい値En更新）のアクセスパスです。
     */
    private static final String UPD_KANNI_THRHLD_ACCESSPATH = "INDEX(E_KANNI_THRHLD E_KANNI_THRHLD_P)";

    /**
     * サーバ管理テーブルのテーブル名です。
     */
    private static final String SERVER_TABLE_NAME = "E_SERVER";

    /**
     * 汎用コードマスタのテーブル名です。
     */
    private static final String MULTIPURP_TABLE_NAME = "E_MULTIPURP_CODE";

    /**
     * 簡易しきい値Enテーブル名です。
     */
    private static final String KANNI_THRHLD_TABLE_NAME = "E_KANNI_THRHLD";

    /**
     * ログに出力するサーバ管理テーブルの検索キーの書式です。
     */
    private static final String SERVER_SRCH_KEYS_FORMAT
        = "A_OPSSBT_CD = {0}"
        + ", A_SVR_JOTAI_FLG = {1}"
        + ", A_SERVER_SBT = {2}";

    /**
     * ログに出力する汎用コードマスタ検索キーの書式です。
     */
    private static final String SLEEP_SEC_SRCH_KEYS_FORMAT
        = "A_MULTCODE_ID = {0}"
        + ", A_CODE_PROP = {1}";

    /**
     * ログに出力するコード属性設定内容の書式です。
     */
    private static final String SLEEP_SEC_VALUE_FORMAT = "{0} = {1}";

    /**
     * ログに出力する簡易しきい値Enの検索キーの書式です。
     */
    private static final String KANNI_THRHLD_SRCH_KEYS_FORMAT = "A_KANNI_SHIKII_ID = {0}";

    /**
     * 簡易しきい値管理ＩＤの0パディングフォーマット(16桁)です。
     */
    private static final String KANNI_SHIKII_ID_PADDING_FORMAT = "0000000000000000";

    /**
     * 簡易しきい値管理ＩＤの0パディングフォーマットからの下6桁切出し位置です。
     */
    private static final int KANNI_SHIKII_ID_SPLIT_INDEX = 6;

    /**
     * 定間隔計測管理ＩＤ払出要求情報の端末管理ＩＤ設定値です。
     */
    private static final String TERM_ID = "300.300.300.300";

    /**
     * 定間隔計測管理ＩＤ払出要求情報の画面ＩＤ上7桁設定値です。
     */
    private static final String GAMEN_ID_HEAD = "M020200";

    /**
     * 定間隔計測管理ＩＤ払出要求情報保守WEB識別フラグ設定値(0:設備監視)です。
     */
    private static final int HWEBFLG = 0;

    /**
     * 定間隔計測管理ＩＤ払出要求情報のユーザ区分ＣＤ設定値(11:監視端末)です。
     */
    private static final int USER_KBN_CD = 11;

    /**
     * 激甚時定間隔計測開始処理スリープ時間のデフォルト値(分)です。
     */
    private static final int DEFAULT_SLEEP_VAL = 20;

    /**
     * 簡易しきい値登録要求電文の電文IDです。
     */
    private static final String BKUPTHRHLD_ENTRY_REQMSG_ID = "BM0205";

    /**
     * 表示画面数制限チェックフラグ:0(チェック不要)
     */
    private static final int DISP_LIM_CHK_FLG = 0;

    /**
     * 汎用コードマスタ検索用のコード値
     */
    private static final String MULT_CODE_PROP = "0";

    /**
     * システムエラー時のメッセージID
     */
    private static final String SYSTEM_ERROR = "LZ00104";

    /**
     * 必須データ無し時のエラーメッセージID
     */
    private static final String DATA_NOT_FOUND_ERROR = "LZ00108";

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(SvreRegIntMeasStartBC.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public SvreRegIntMeasStartBC(BusinessComponentContext context) {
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
            MHH.debug("▼" + FUNCTION_NAME + " 開始▼");
        }

        // 引継ぎパラメータを取得
        DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);
        Integer opcSbtCd = (Integer)context.get(IBusinessComponent.OPC_SBT_CD_KEY);
        // III-V1-5-1 削除行
        //String svreEventFlg = (String)context.get(SvreRegIntMeasStartBT.SVRE_EVENT_FLG);
        String funcId;
        String funcName;
        // III-V1-5-1 削除開始
        //// 切替イベント時の機能ID、機能名を設定
        //if (svreEventFlg != null && svreEventFlg.equals(SvreRegIntMeasStartBT.SVRE_EVENT_KIRIKAE)) {
        // III-V1-5-1 削除終了
        funcId = FunctionConstants.SVRECHANGE_REGINTMEAS_START_ID;
        funcName = FunctionConstants.SVRECHANGE_REGINTMEAS_START_NM;

        // III-V1-5-1 削除開始
        // 切戻イベント時の機能ID、機能名を設定
        //} else {
        //    funcId = FunctionConstants.SVRERECOV_REGINTMEAS_START_ID;
        //    funcName = FunctionConstants.SVRERECOV_REGINTMEAS_START_NM;
        //}
        // III-V1-5-1 削除終了

        // III-V1-5-1 追加開始
        // 当機能を実行する業務サーバかの判定処理の引数を取得する
        int siteSbtCd;
        try {
            siteSbtCd = OperatingSiteStateManager.getSiteSbtCd(conn);
        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
        // III-V1-5-1 追加終了
        if (MHH.isDebug()) {
            // III-V1-5-1 削除行
            //MHH.debug("　<コンテキストからの引継ぎパラメータ>");
            MHH.debug("  東西OPC識別:" + opcSbtCd.intValue());
            // III-V1-5-1 修正行
            //MHH.debug("  激甚イベントフラグ:" + svreEventFlg);
            MHH.debug("  サイト種別（現用＝１、予備＝２）:" + siteSbtCd);
            MHH.debug("  機能ID:" + funcId);
            MHH.debug("  機能名:" + funcName);
        }

        // サイト切替切戻時の定間隔計測開始処理を行う業務サーバかを判定する。
        // III-V1-5-1 修正行
        //if (!isTargetOperationSv(conn, opcSbtCd.intValue())) {
        if (!isTargetOperationSv(conn, siteSbtCd)) {
            return;
        }

        long sleepMilliSec;
        // 汎用コードマスタからスリープ時間を取得し、指定時間分スリープする。
        // また、汎用コードマスタからの取得結果(分)をミリ秒に変換してスリープ時間とする。
        try {
            sleepMilliSec = (MultipurpCodeManager.getTimerProperty(
                                  conn, MultipurpCodeManager.REGINT_MEAS_START_SLEEP_SEC, MULT_CODE_PROP,
                                  MultipurpCodeManager.CODE_PROP1, DEFAULT_SLEEP_VAL)) * 60 * 1000;
        } catch (SQLException ex) {
            throw new BusinessComponentException(ex.getMessage(), ex);
        }

        try {
            if (MHH.isDebug()) {
                MHH.debug("　<スリープ開始:time(秒)=" + sleepMilliSec + ">");
            }
            Thread.sleep(sleepMilliSec);
            if (MHH.isDebug()) {
                MHH.debug("　<スリープ終了>");
            }
        } catch (InterruptedException ex) {
            // 割り込み発生時
            throw new BusinessComponentException(ex.getMessage(), ex);
        }

        // 激甚時簡易しきい値監視設備情報を検索する。
        SelectSvreKanniThrhldEquipDAO svreKanniThrhldEquipDAO = new SelectSvreKanniThrhldEquipDAO();
        List svreKanniThrhldEquipInfoList;
        try {
            // 簡易しきい値監視設備検索クラスの実行
            svreKanniThrhldEquipInfoList = (List)svreKanniThrhldEquipDAO.select(conn,
                    new KanniThrhldMonitorEquipInputBO());
        } catch (SQLException ex) {
            throw new BusinessComponentException(ex.getMessage(), ex);
        }

        // 検索結果が0件の場合、処理を終了する。
        if (svreKanniThrhldEquipInfoList.isEmpty()) {
            return;
        }

        // 簡易しきい値管理ID下6桁の0パディング用formatを作成
        DecimalFormat format = new DecimalFormat(KANNI_SHIKII_ID_PADDING_FORMAT);

        // 激甚定間隔計測開始処理を行うサーバのIPを取得。
        String ipAddress = AdhocConfigMap.get(AdhocConfigMapKeys.HOST_ADDRESS);

        // 検索結果が1件以上の場合、件数分以下を繰り返す。
        for (int i = 0; i < svreKanniThrhldEquipInfoList.size(); i++) {
            // 検索結果の激甚時簡易しきい値監視設備情報を取得する
            SvreKanniThrhldEquipResultBO resultBO
                = (SvreKanniThrhldEquipResultBO)svreKanniThrhldEquipInfoList.get(i);

            // 簡易しきい値管理IDの下6桁文字列を取得する。
            String kanniShikkiIdWk = format.format(resultBO.getKanniShikiiId());
            String kanniShikkiIdSp
                = kanniShikkiIdWk.substring(kanniShikkiIdWk.length() - KANNI_SHIKII_ID_SPLIT_INDEX);
            // 取得した激甚時簡易しきい値監視設備情報を元に、定間隔計測管理ＩＤ払出要求情報を設定する。
            RegIntMeasManageIdGetReqMsgBO reqMsgBO
                = new RegIntMeasManageIdGetReqMsgBO();
            // クライアントＩＤ(業務SVのIPアドレス＋簡易しきい値管理ID下16桁(0パディング)）の下6桁
            reqMsgBO.setClientId(ipAddress + kanniShikkiIdSp);
            // 電文ID:簡易しきい値登録要求電文(BM0205)
            reqMsgBO.setMessageId(BKUPTHRHLD_ENTRY_REQMSG_ID);
            // 東西OPC識別
            reqMsgBO.setOpcSbtCd(opcSbtCd.intValue());
            // ユーザID:激甚時簡易しきい値監視設備情報のレコード更新者を設定
            reqMsgBO.setUserId(resultBO.getRecUpdateId());
            // 個人ユーザID:激甚時簡易しきい値監視設備情報のレコード更新者を設定
            reqMsgBO.setPersonalUserId(resultBO.getRecUpdateId());
            // 個人氏名（漢字）
            reqMsgBO.setPersonalUserName(null);
            // 会社
            reqMsgBO.setCompanyNm(null);
            // 部署
            reqMsgBO.setBusyoNm(null);
            // 端末管理ID
            reqMsgBO.setTermId(TERM_ID);
            // ユーザ区分コード
            reqMsgBO.setUserKbnCd(USER_KBN_CD);
            // 送信元機能ID
            reqMsgBO.setSenderFunctionId(funcId);
            // 送信元機能名
            reqMsgBO.setSenderFunctionName(funcName);
            // 送信元IPアドレス
            reqMsgBO.setSenderIpAddress(ipAddress);
            // 発生時刻:コンストラクタで設定済み
            // ログトレースキー:コンストラクタで設定済み
            // セッションID
            reqMsgBO.setSessionId(null);
            // 画面ID
            reqMsgBO.setGamenId(GAMEN_ID_HEAD + kanniShikkiIdSp);
            // 保守WEB識別フラグ
            reqMsgBO.setHwebFlg(HWEBFLG);
            // ビルID
            reqMsgBO.setBillId(resultBO.getBillId());
            // 遠隔制御要求管理ＩＤ
            reqMsgBO.setRemoteCtrlReqManageId(NullValueConstants.LONG_NULL);
            // 表示画面数制限チェックフラグ:0(チェック不要)
            reqMsgBO.setDispLimChkFlg(DISP_LIM_CHK_FLG);

            // 定間隔計測管理ＩＤ払出要求情報をコンテキストに設定する。
            context.put(RegIntMeasManageIdGetReqMsgBO.PARAM_KEY, reqMsgBO);

            // 定間隔計測管理ＩＤ取得要求処理を実行する。
            IBusinessComponent regIntMeasManageIdGetReqBC = new RegIntMeasManageIdGetReqBC(
                            context);
            regIntMeasManageIdGetReqBC.action();

            // コンテキストから定間隔計測管理ＩＤ払出応答情報を取得する。
            RegIntMeasManageIdGetReplyMsgBO replyMsgBO =
                (RegIntMeasManageIdGetReplyMsgBO) context.get(RegIntMeasManageIdGetReplyMsgBO.PARAM_KEY);
            if (MHH.isDebug()) {
                MHH.debug("定間隔計測管理ＩＤ払出応答情報 [" + replyMsgBO.toString() + "]");
            }

            // 払出応答情報のステータス項目が0:正常の場合
            if (replyMsgBO.getStatus() == RegIntMeasManageIdGetReplyMsgBO.STATUS_NORMAL) {

                // 親クラス項目以外の定間隔計測開始要求電文情報を設定する
                RegIntMeasDispStartReqMsgBO reqBO = new RegIntMeasDispStartReqMsgBO(reqMsgBO);
                reqBO.setBillId(reqMsgBO.getBillId());                     // ビルID

                // 繰り返し部
                RegIntMeasDispStartReqMsgGroup[] groupList
                    = new RegIntMeasDispStartReqMsgGroup[replyMsgBO.getGroupNum()];
                for (int j = 0; j < replyMsgBO.getGroupNum(); j++) {
                    RegIntMeasManageIdGetReplyMsgGroup group = replyMsgBO.getGroupList()[j];
                    groupList[j] = new RegIntMeasDispStartReqMsgGroup();
                    groupList[j].setStatKind(group.getIdExpenProcResult());  // ID払出処理結果
                    groupList[j].setTeikanKid(group.getTeikanKid());         // 定間隔計測管理ID
                    groupList[j].setXferId(group.getXferId());               // 情報転送装置ID
                    groupList[j].setSotiId(group.getSotiId());               // 監視装置ID
                }
                reqBO.setGroupList(groupList);
                context.put(RegIntMeasDispStartReqMsgBO.PARAM_KEY, reqBO);

                // 定間隔計測開始要求処理を呼び出す。
                IBusinessComponent bc = new RegIntMeasStartReqBC(context);
                bc.action();
            // 払出応答情報のステータス項目が1:異常の場合
            } else if (replyMsgBO.getStatus() == RegIntMeasManageIdGetReplyMsgBO.STATUS_ERROR) {
                // 管理しきい値En更新情報を設定する。
                KanniThrhldMonitorEquipInputBO inputBO = new KanniThrhldMonitorEquipInputBO();
                inputBO.setKanniShikiiId(resultBO.getKanniShikiiId());  // 簡易しきい値管理ＩＤ
                inputBO.setRecUpdateId(funcId);                         // レコード更新者
                // 簡易しきい値ステータスＣＤ:払出応答情報のエラー内容
                inputBO.setKanninStsCd(replyMsgBO.getErrorNaiyo());

                // 簡易しきい値監視設備の対象レコードを更新する。
                updateKanninStsCd(conn, inputBO);
            }
        }
    }

    /**
     * <p>[概 要] 当機能を実行する業務サーバかの判定処理です。</p>
     * <p>[詳 細] サイト切替切戻時の定間隔計測開始処理を行う業務サーバかを判定します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param opcSbtCd 東西OPC識別CD
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @return 判定結果 true(処理対象サーバの場合)、false(処理対象サーバでない場合)
     */
    private boolean isTargetOperationSv(DBConnection conn, int opcSbtCd)
            throws BusinessComponentException, EscapeBusinessComponentException {

        try {
            // ヒント句の設定
            HintClause hint = new HintClause();
            hint.clear();
            hint.setAccessPath(SRCH_SERVER_ACCESSPATH);
            hint.setComment(HINT_SEL);

            // SELECT項目の設定
            SelectClause select = new SelectClause();
            select.clear();
            select.column("A_IP_ADDRESS");

            // WHERE条件の設定
            WhereClause where = new WhereClause();
            where.clear();
            // サーバ管理・東西ＯＰＣ識別ＣＤ = バインド変数(東西ＯＰＣ識別ＣＤ)
            where.intColumn("A_OPSSBT_CD").equal(opcSbtCd);
            // サーバ管理・サーバ状態フラグ = 0(正常)
            where.intColumn("A_SVR_JOTAI_FLG").equal(SvrJotaiFlgConstants.NORMAL);
            // サーバ管理・サーバ種別 = 4(業務サーバ)
            where.stringColumn("A_SERVER_SBT").equal(ServerSbtConstants.OPERATION);

            // ORDER BY条件の設定
            OrderByClause orderBy = new OrderByClause();
            orderBy.clear();
            // サーバ管理・サーバ管理ＩＤ（昇順）
            orderBy.column("A_SERVERM_ID").asc();

            Iterator serverIpResultIt =
                SimpleSQLExecuter.select(
                        conn, SERVER_TABLE_NAME, select, where, orderBy, hint).iterator();
            if (serverIpResultIt.hasNext()) {
                // 1件目のIPアドレスを取得し、自ホストのIPアドレスと等しいかを比較する。
                String resultIpAddress = (String)((Map)serverIpResultIt.next()).get("A_IP_ADDRESS");
                String ipAddress = AdhocConfigMap.get(AdhocConfigMapKeys.HOST_ADDRESS);
                if (MHH.isDebug()) {
                    MHH.debug("　<IPアドレスの比較>");
                    MHH.debug("　サーバ管理から取得したIPアドレス：" + resultIpAddress);
                    MHH.debug("　自ホストのIPアドレス：" + ipAddress);
                }
                if (ipAddress == null) {
                    // IPアドレスの取得に失敗した場合はLZ00104(システム異常)のメッセージを
                    // エラーレベルで出力
                    writeErrorLog(SYSTEM_ERROR);

                    throw new EscapeBusinessComponentException();

                } else if (!resultIpAddress.equals(ipAddress)) {
                    // サーバ管理から取得したIPアドレスと自ホストのIPアドレスが等しくない場合は
                    // 処理を終了する。
                    return false;
                }

            } else {
                // 東西ＯＰＣ識別ＣＤに対応するIPアドレスが取得できない場合、
                // LZ00108(データが存在しません)メッセージを出力する
                String keys = MessageFormat.format(
                        SERVER_SRCH_KEYS_FORMAT,
                        new Object[] {new Integer(opcSbtCd), new Integer(SvrJotaiFlgConstants.NORMAL),
                                      ServerSbtConstants.OPERATION});
                writeErrorLog(DATA_NOT_FOUND_ERROR, new String[] {SERVER_TABLE_NAME, keys});

                throw new EscapeBusinessComponentException();
            }

            // サーバ管理から取得したIPアドレスと自ホストのIPアドレスが等しい場合
            return true;
        } catch (SQLException ex) {
            throw new BusinessComponentException(ex.getMessage(), ex);
        }
    }

    /**
     * <p>[概 要] 簡易しきい値監視設備ステータスコード更新処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param updateInfo 簡易しきい値En更新情報
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    private void updateKanninStsCd(DBConnection conn, KanniThrhldMonitorEquipInputBO updateInfo)
        throws BusinessComponentException, EscapeBusinessComponentException {

        // ヒント句を設定します。
        HintClause hint = new HintClause();
        hint.clear();
        hint.setAccessPath(UPD_KANNI_THRHLD_ACCESSPATH);
        hint.setComment(HINT_UPD);

        // SET句を設定します。
        UpdateClause update = new UpdateClause();
        update.clear();
        // 簡易しきい値・簡易しきい値ステータスコード = 引数のステータスコード更新値
        update.intColumn("A_KANNIN_STS_CD").setValue(updateInfo.getKanninStsCd());
        // 簡易しきい値・レコード更新日時 = システム日時
        update.timestampColumn("A_REC_TIMESTAMP").setSysdate();
        // 簡易しきい値・レコード更新者 = M0601(簡易しきい値管理機能ＩＤ)
        update.stringColumn("A_REC_UPDATE_ID").setValue(updateInfo.getRecUpdateId());

        // WHERE条件の設定
        WhereClause where = new WhereClause();
        where.clear();
        // 簡易しきい値・簡易しきい値管理ＩＤ　＝　バインド変数（簡易しきい値監視設備の簡易しきい値管理ＩＤ）
        where.longColumn("A_KANNI_SHIKII_ID").equal(updateInfo.getKanniShikiiId());

        // III-V1-5-1 削除行
        //int updateRecCount = 0;
        try {
            // III-V1-5-1 修正行
            // for update指定でupdate実行
            //updateRecCount = SimpleSQLExecuter.updateWait(
            SimpleSQLExecuter.updateWait(
                    conn, KANNI_THRHLD_TABLE_NAME, update, where, hint);
        } catch (SQLException ex) {
            throw new BusinessComponentException(ex.getMessage(), ex);
        }
    }
}

/*
 * $Log: SvreRegIntMeasStartBC.java,v $
 * Revision 1.2  2017/07/24 05:41:17  k-iijima
 * III-V1-5-1変更 コーディング完了
 *
 */
