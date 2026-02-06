package jp.co.ntt_f.ops.common.bizcomponent.alarm;

import java.io.File;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.sql.Time;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import jp.co.ntt_f.ops.base.bizcomponent.AbstractBusinessComponent;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.message.eis.ReceiptClientId;
import jp.co.ntt_f.ops.base.message.eis.items.common.OpcSbtCd;
import jp.co.ntt_f.ops.base.message.eis.items.node.EisClientId;
import jp.co.ntt_f.ops.base.message.eis.items.node.EisUserId;
import jp.co.ntt_f.ops.base.message.eis.items.node.SenderFunctionId;
import jp.co.ntt_f.ops.base.message.eis.items.node.SenderFunctionName;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.OrderByClause;
import jp.co.ntt_f.ops.base.util.db.SelectClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.AlmSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.KaketukeCdConstants;
import jp.co.ntt_f.ops.common.constants.SvrJotaiFlgConstants;
import jp.co.ntt_f.ops.common.constants.SyuuriCdConstants;
import jp.co.ntt_f.ops.common.constants.TaiouKbnConstants;
import jp.co.ntt_f.ops.common.constants.TaiouSotiSbtCdConstants;
import jp.co.ntt_f.ops.common.util.db.SimpleSQLExecuterUtil;
import jp.co.ntt_f.ops.message.cs.support.common.SComSupportBasicEntryBO;
import jp.co.ntt_f.ops.message.eis.node.SComAlarmTimerManageEisBO;
import jp.co.ntt_f.ops.message.eis.node.items.AlmsId;
import jp.co.ntt_f.ops.message.eis.node.items.OrikaeFlg;
import jp.co.ntt_f.ops.message.eis.node.items.TaiouId;
import jp.co.ntt_f.ops.message.eis.node.items.TaskId;
import jp.co.ntt_f.ops.message.eis.node.items.TuchiIntval;
import jp.co.ntt_f.ops.message.eis.node.items.TuchiMtm;
import jp.co.nttcom.parts.io.ComwareConfigAccessException;
import jp.co.nttcom.parts.io.ConfigInformation;
import jp.co.nttcom.parts.io.ConfigManager;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.integration.systemconnection.ComwareEisConnectionException;

/**
 * <p>[概 要] システムアラーム管理機能（対応）のコンポーネントクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2005/12/08 CWK2-0251PT 対応。</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 二田 貴志
 */
public final class SComSystemAlarmManageSupportBC extends AbstractBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SComSystemAlarmManageSupportBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "システムアラーム管理機能";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(SComSystemAlarmManageSupportBC.class);

    /**
     * クラスの名です。
     */
    private static final String CLASSNAME = "SComSystemAlarmManageSupportBC";

    /**
     * 開始ログのメッセージ ID です。
     */
    private static final String START = "LZ00106";

    /**
     * 終了ログのメッセージ ID です。
     */
    private static final String END = "LZ00107";

    /**
     * データベース異常ログのメッセージ ID です。
     */
    private static final String ALMSBT = "1";

    /**
     * システムアラーム管理の登録ユーザＩＤです。
     */
    private static final String SYSTEM_USER_ID = "システム自動";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHintComment("SComSystemAlarmManageSupportBC");

    /**
     * アクセスパス句(アラームEn)です。
     */
    private static final String ACCESSPATH_ALM = "INDEX(E_ALM E_ALM_N2)";

    /**
     * 設定ファイルのパスです。
     */
    private static final String CONFIG_PATH = "config";

    /**
     * 設定ファイルのパスです。
     */
    private static final String SERVER_PATH = "OperationServer";

    /**
     * 設定ファイル名です。
     */
    private static final String FILE_NAME = "SysAlarmDefSrv.xml";

    /**
     * キー項目（IPアドレス）です。
     */
    private static final String KEY_IP_ADDRESS = "ip_address";

    /**
     * キー項目(PORT番号）です。
     */
    private static final String KEY_PORT_NO = "port_no";

    /**
     * JNDI コンテキストファクトリクラスです。
     */
    public static final String JNDI_FACTORY = "weblogic.jndi.WLInitialContextFactory";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SComSystemAlarmManageSupportBC() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext 共有オブジェクト格納オブジェクト
     */
    public SComSystemAlarmManageSupportBC(BusinessComponentContext componentContext) {
        super(componentContext);
    }

    /**
     * <p>[概 要] コンポーネントのメイン処理。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
            throws BusinessComponentException, EscapeBusinessComponentException {

        SComSupportAlarmAnalyzeLogUtil log = new SComSupportAlarmAnalyzeLogUtil();
        // 開始ログを出力する
        log.writeStartLog(context, FUNCTION_NAME, START, CLASSNAME);

        try {
            // コネクションの取得
            DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

            // 依頼電文の取得
            SComSupportBasicEntryBO sComSupportBasicEntryBO =
                (SComSupportBasicEntryBO)context.get(ICsMessage.REQUEST_MESSAGE_KEY);

            // 警報分析から取得した警報情報のダンプ。
            if (MHH.isDebug()) {
                MHH.debug("■■■０．警報情報のダンプ(REQUEST_MESSAGE_KEY)");
                MHH.debug("○○○ ブロック支店ＣＤ:[" + sComSupportBasicEntryBO.getSitenCd() + "]");
                MHH.debug("○○○ 県域支店ＣＤ:[" + sComSupportBasicEntryBO.getEigyoCd() + "]");
                MHH.debug("○○○ サービスセンタＣＤ:[" + sComSupportBasicEntryBO.getScCd() + "]");
                MHH.debug("○○○ ビルＩＤ:[" + sComSupportBasicEntryBO.getBillId() + "]");
                MHH.debug("○○○ 監視装置ＩＤ:[" + sComSupportBasicEntryBO.getSotiId() + "]");
                MHH.debug("○○○ 資産管理会社ＣＤ:[" + sComSupportBasicEntryBO.getSisnkaiSoCd() + "]");
                MHH.debug("○○○ 監視装置履歴ＩＤ:[" + sComSupportBasicEntryBO.getKsouchiRid() + "]");
                MHH.debug("○○○ 対応区分:[" + sComSupportBasicEntryBO.getTaiouKbn() + "]");
                MHH.debug("○○○ ０報連絡終了数:[" + sComSupportBasicEntryBO.getZerohouE() + "]");
                MHH.debug("○○○ ０報・終報連絡必要数:[" + sComSupportBasicEntryBO.getZerohouSu() + "]");
                MHH.debug("○○○ 終報連絡終了数:[" + sComSupportBasicEntryBO.getRenEndE() + "]");
                MHH.debug("○○○ 修理措置状態ＣＤ:[" + sComSupportBasicEntryBO.getSyuuriCd() + "]");
                MHH.debug("○○○ 駆付状態ＣＤ:[" + sComSupportBasicEntryBO.getKaketukeCd() + "]");
                MHH.debug("○○○ 対応装置種別ＣＤ:[" + sComSupportBasicEntryBO.getTaiouSotiSbtCd() + "]");
                MHH.debug("○○○ 対応基本ＩＤ:[" + sComSupportBasicEntryBO.getTaiouId() + "]");
                MHH.debug("○○○ ユーザＩＤ:[" + sComSupportBasicEntryBO.getUserId() + "]");
                MHH.debug("○○○ 東西ＯＰＣ識別ＣＤ:[" + sComSupportBasicEntryBO.getOpcSbtCd() + "]");
            }
            // 対応基本ＩＤをキーにして、対応基本テーブルを検索し、下記の情報を再設定します。
            this.selectKihon(conn, sComSupportBasicEntryBO);

            // 警報分析から取得した警報情報のダンプ。ＤＢの検索後
            if (MHH.isDebug()) {
                MHH.debug("■■■０．警報情報のダンプ(SELECT * FROM 対応基本 WHERE 対応基本ID = ?)");
                MHH.debug("○○○ ブロック支店ＣＤ:[" + sComSupportBasicEntryBO.getSitenCd() + "]");
                MHH.debug("○○○ 県域支店ＣＤ:[" + sComSupportBasicEntryBO.getEigyoCd() + "]");
                MHH.debug("○○○ サービスセンタＣＤ:[" + sComSupportBasicEntryBO.getScCd() + "]");
                MHH.debug("○○○ ビルＩＤ:[" + sComSupportBasicEntryBO.getBillId() + "]");
                MHH.debug("○○○ 監視装置ＩＤ:[" + sComSupportBasicEntryBO.getSotiId() + "]");
                MHH.debug("○○○ 資産管理会社ＣＤ:[" + sComSupportBasicEntryBO.getSisnkaiSoCd() + "]");
                MHH.debug("○○○ 監視装置履歴ＩＤ:[" + sComSupportBasicEntryBO.getKsouchiRid() + "]");
                MHH.debug("○○○ 対応区分:[" + sComSupportBasicEntryBO.getTaiouKbn() + "]");
                MHH.debug("○○○ ０報連絡終了数:[" + sComSupportBasicEntryBO.getZerohouE() + "]");
                MHH.debug("○○○ ０報・終報連絡必要数:[" + sComSupportBasicEntryBO.getZerohouSu() + "]");
                MHH.debug("○○○ 終報連絡終了数:[" + sComSupportBasicEntryBO.getRenEndE() + "]");
                MHH.debug("○○○ 修理措置状態ＣＤ:[" + sComSupportBasicEntryBO.getSyuuriCd() + "]");
                MHH.debug("○○○ 駆付状態ＣＤ:[" + sComSupportBasicEntryBO.getKaketukeCd() + "]");
                MHH.debug("○○○ 対応装置種別ＣＤ:[" + sComSupportBasicEntryBO.getTaiouSotiSbtCd() + "]");
                MHH.debug("○○○ 対応基本ＩＤ:[" + sComSupportBasicEntryBO.getTaiouId() + "]");
                MHH.debug("○○○ ユーザＩＤ:[" + sComSupportBasicEntryBO.getUserId() + "]");
                MHH.debug("○○○ 東西ＯＰＣ識別ＣＤ:[" + sComSupportBasicEntryBO.getOpcSbtCd() + "]");
            }

            // 警報分析から取得した警報情報の条件にマッチするシステムアラーム設定Enを取得する。
            if (MHH.isDebug()) {
                MHH.debug("■■■１．システムアラーム情報検索処理");
            }
            // システムアラーム設定Enのコレクションを取得
            List lstResult = this.systemAlarmInfoCheck(context, conn, sComSupportBasicEntryBO);
            SComSystemAlarmListBO systemAlarmlistBo = null; // システムアラーム設定En

            if (lstResult != null) {
                if (MHH.isDebug()) {
                    MHH.debug("■■■lstResult.size = " + lstResult.size());
                }

                // 見つかったすべてのシステムアラーム情報エンティティを順番に処理します。
                for (int i = 0; i < lstResult.size(); i++) {
                    systemAlarmlistBo = (SComSystemAlarmListBO)lstResult.get(i);

                    if (MHH.isDebug()) {
                        MHH.debug("■■■ループ No. = " + i);
                    }

                    // 警報分析から取得した警報情報のダンプ。
                    if (MHH.isDebug()) {
                        MHH.debug("■■■１．システムアラーム情報のダンプ");
                        MHH.debug("○○○ システムアラームＩＤ:[" + systemAlarmlistBo.getSysAlmRid() + "]");
                        MHH.debug("○○○ アラーム起動設定フラグ:[" + systemAlarmlistBo.getAlmKidoFlg() + "]");
                        MHH.debug("○○○ 有効期間(開始):[" + systemAlarmlistBo.getYukoFromMdt() + "]");
                        MHH.debug("○○○ 有効期間(終了):[" + systemAlarmlistBo.getYukoEndMdt() + "]");
                        MHH.debug("○○○ 県域支店ＣＤ:[" + systemAlarmlistBo.getEigyoCd() + "]");
                        MHH.debug("○○○ サービスセンタＣＤ:[" + systemAlarmlistBo.getScCd() + "]");
                        MHH.debug("○○○ ビルＩＤ:[" + systemAlarmlistBo.getBillId() + "]");
                        MHH.debug("○○○ 監視装置ＩＤ:[" + systemAlarmlistBo.getSotiId() + "]");
                        MHH.debug("○○○ 資産管理会社ＣＤ:[" + systemAlarmlistBo.getSisnkaiCd() + "]");
                        MHH.debug("○○○ 装置群ＣＤ:[" + systemAlarmlistBo.getSotignCd() + "]");
                        MHH.debug("○○○ 装置種別群ＣＤ:[" + systemAlarmlistBo.getSotisbtCd() + "]");
                    }

                    if (MHH.isDebug()) {
                        MHH.debug("■■■２．システムアラーム設定関連付け判定処理");
                    }
                    // ２．Ａ　対応区分判定処理
                    if (!this.validateTaiouKB(sComSupportBasicEntryBO.getTaiouKbn(), systemAlarmlistBo.getSincyokuSCd())) {
                        // 満たさないのでループをスキップ
                        continue;
                    }
                    // ２．Ｂ　開始・完了フラグ判定処理
                    if (!this.validateStartEndFlag(sComSupportBasicEntryBO, systemAlarmlistBo.getSincyokuSCd(), systemAlarmlistBo.getStEdSFlg())) {
                        // 満たさないのでループをスキップ
                        continue;
                    }
                    // ２．Ｃ　設備判定判定処理
                    if (!this.validateSetsubi(sComSupportBasicEntryBO, systemAlarmlistBo)) {
                        // 満たさないのでループをスキップ
                        continue;
                    }

                    if (MHH.isDebug()) {
                        MHH.debug("■■■３．アラーム設定登録機能呼び出し");
                    }

                    // アラーム設定登録を呼び出します。
                    SComAlarmSetReqBO sComAlarmSetReqBO = new SComAlarmSetReqBO();

                    sComAlarmSetReqBO.setTaiouId(sComSupportBasicEntryBO.getTaiouId());        // 対応基本ＩＤ
                    sComAlarmSetReqBO.setAlmSbt(Integer.parseInt(ALMSBT));                     // アラーム種別　"1"(システム)
                    sComAlarmSetReqBO.setAlmNm(systemAlarmlistBo.getAlmNm());                  // アラーム名称
                    sComAlarmSetReqBO.setAlmKidoFlg(Integer.parseInt(systemAlarmlistBo.getAlmKidoFlg()));   // アラーム起動設定フラグ
                    sComAlarmSetReqBO.setSincyokuSCd(Integer.parseInt(systemAlarmlistBo.getSincyokuSCd())); // 進捗状況区分ＣＤ（起動）
                    sComAlarmSetReqBO.setStEdSFlg(Integer.parseInt(systemAlarmlistBo.getStEdSFlg()));       // 開始・完了フラグ（起動）
                    sComAlarmSetReqBO.setSincyokuECd(Integer.parseInt(systemAlarmlistBo.getSincyokuECd())); // 進捗状況区分ＣＤ（解除）
                    sComAlarmSetReqBO.setStEdEFlg(Integer.parseInt(systemAlarmlistBo.getStEdEFlg()));       // 開始・完了フラグ（解除）
                    sComAlarmSetReqBO.setKanniKidoMdt(startTimer("0000"));                                  // タイマ起動日時
                    sComAlarmSetReqBO.setTuchiIntval(systemAlarmlistBo.getTuchiIntval());                   // 通知間隔
                    sComAlarmSetReqBO.setTuchiMtm(startTimer(systemAlarmlistBo.getTuchiIntval()));          // 通知時間(現在時間＋通知間隔)
                    sComAlarmSetReqBO.setOrikaeFlg(Integer.parseInt(systemAlarmlistBo.getOrikaeFlg()));     // 繰り返し有効フラグ
                    sComAlarmSetReqBO.setTermTuchi(Integer.parseInt(systemAlarmlistBo.getTermTuchi()));     // 通知端末（端末通知）
                    sComAlarmSetReqBO.setTuchiNm(systemAlarmlistBo.getTuchiNm());                           // 通知内容
                    sComAlarmSetReqBO.setUserId(SYSTEM_USER_ID);                                            // ユーザＩＤ"システム自動"

                    // リクエストBOの設定
                    context.put(ICsMessage.REQUEST_MESSAGE_KEY, sComAlarmSetReqBO);
                    // BCの呼び出し
                    SComAlarmSetBC sComAlarmSetBc = new SComAlarmSetBC(context);
                    sComAlarmSetBc.action();
                    // レスポンスBOの設定(アラーム設定ＩＤ)
                    SComAlarmSetResBO resBo = (SComAlarmSetResBO)context.get(ICsMessage.RESPONSE_MESSAGE_KEY);

                    // コミット処理を行う。
                    conn.commit();

                    if (MHH.isDebug()) {
                        MHH.debug("■■■４．送信先監視サーバの取得処理");
                    }

                    Map monitorServerInfo = getMonitorIPAddress(conn);

                    // アラームタイマ管理機能を呼び出す。(監視サーバ上のBCを呼び出すためリモートコールになります。)
                    if (MHH.isDebug()) {
                        MHH.debug("■■■５．アラームタイマ管理機能呼び出し");
                    }

                    // BOの生成と設定 (ユーザＩＤとＯＰＣコードは上位クラスで設定済み。)
                    SComAlarmTimerManageBO alarmTimerManage = new SComAlarmTimerManageBO(sComSupportBasicEntryBO);
                    // アラーム設定ＩＤ
                    alarmTimerManage.setAlmsId(String.valueOf(resBo.getAlmsId()));
                    // 通知時間(現在時間＋通知間隔)
                    alarmTimerManage.setTuchiMtm(startTimer(systemAlarmlistBo.getTuchiIntval()));
                    // 通知間隔
                    alarmTimerManage.setTuchiIntval(systemAlarmlistBo.getTuchiIntval());
                    // 繰り返し有効フラグ
                    alarmTimerManage.setOrikaeFlg(systemAlarmlistBo.getOrikaeFlg());
                    // 対応基本ＩＤ
                    alarmTimerManage.setTaiouId(Long.toString(sComSupportBasicEntryBO.getTaiouId()));
                    // タスクＩＤ（対応履歴登録>新規アラーム設定なのでつねにNULL）
                    alarmTimerManage.setTaskId(systemAlarmlistBo.getTaiouId());

                    // リモート呼び出し(アラームタイマ設定BC)
                    this.invokeEisAlarmTimerSetBC(context, alarmTimerManage, monitorServerInfo);
                }
            } else {
                if (MHH.isDebug()) {
                    MHH.debug("■■■システムアラーム情報検索処理(O件)");
                    MHH.debug("■■■lstResult.size = null");
                }
            }

            /*
             * システムアラームの削除処理実行
             */
            // デバッグログ出力
            if (MHH.isDebug()) {
                MHH.debug("システムアラームの削除実行");
            }

            // 削除対象アラーム設定ID格納
            List almsIdList = new ArrayList();

            // DB検索用部品
            SelectClause select   = new SelectClause();
            WhereClause where     = new WhereClause();
            HintClause hint       = new HintClause();
            // 検索結果格納リストです。
            ArrayList returnResult = new ArrayList();

            // SELECT句
            select.column("A_ALMS_ID");
            select.column("A_SINCYOKU_E_CD");
            select.column("A_ST_ED_E_FLG");
            // HINT句
            hint.setComment(HINT);
            hint.setAccessPath(ACCESSPATH_ALM);
            // WHERE句
            where.longColumn("A_TAIOU_ID").equal(sComSupportBasicEntryBO.getTaiouId());
            where.intColumn("A_ALM_SBT").equal(AlmSbtCdConstants.CD_SYSTEM);
            // SQL実行
            Iterator itl = SimpleSQLExecuter.select(conn, "E_ALM", select, where, hint).iterator();

            // SimpleSqlExecuterから取得したレコードをキーを変更してMAPに登録する。
            ArrayList workResult = new ArrayList();

            // 対応基本に紐付くシステムアラームのレコード数分ループ
            while (itl.hasNext()) {
                // レコード情報取得
                Map record = (Map)itl.next();
                // アラーム設定ＩＤ
                long almsId = SimpleSQLExecuterUtil.getLongNull(record.get("A_ALMS_ID"));
                // 進捗状況区分ＣＤ（解除）
                int sincyokuECd = SimpleSQLExecuterUtil.getIntNull(record.get("A_SINCYOKU_E_CD"));
                // 開始・完了フラグ（解除）
                int stEdEFlg = SimpleSQLExecuterUtil.getIntNull(record.get("A_ST_ED_E_FLG"));

                if (validateTaiouKB(sComSupportBasicEntryBO.getTaiouKbn(),
                                    Integer.toString(sincyokuECd))
                    && validateStartEndFlag(sComSupportBasicEntryBO,
                                            Integer.toString(sincyokuECd),
                                            Integer.toString(stEdEFlg))) {
                    // 対応区分判定処理、開始・完了フラグ判定処理が正常だった場合

                    // 削除対象リストに格納
                    almsIdList.add(Long.toString(almsId));
                }
            }

            // 削除要求電文を生成
            SComAlarmDelBO reqSComBO = new SComAlarmDelBO();
            // アラーム設定IDリスト
            reqSComBO.setAlmIdList(almsIdList);
            // 東西ＯＰＣ別ＣＤ格納
            reqSComBO.setOpcSbtCd(sComSupportBasicEntryBO.getOpcSbtCd());
            // メッセージID格納
            reqSComBO.setMessageId(sComSupportBasicEntryBO.getMessageId());
            // 結果電文をコンポーネントコンテキストに格納
            context.put(ICsMessage.REQUEST_MESSAGE_KEY, reqSComBO);
            // 削除共通ビジネスコンポーネント呼ぶ
            SComAlarmDelBC bc  = null;
            bc = new SComAlarmDelBC(context);
            bc.action();

        } catch (SQLException e) {
            // 終了ログを出力する。
            log.writeEndLog(context, FUNCTION_NAME, END, CLASSNAME);
            throw new BusinessComponentException(e.getMessage(), e);
        }

        // 終了ログを出力する。
        log.writeEndLog(context, FUNCTION_NAME, END, CLASSNAME);
    }

    /**
     * <p>[概 要] リモート呼び出しをします。(アラームタイマ設定BC)</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context BusinessComponentContext
     * @param alarmTimerManage SComAlarmTimerManageBO
     * @param monitorServerInfo サーバ情報
     * @return boolean 実行結果
     * @throws EscapeBusinessComponentException コンポーネント実行例外
     * @throws BusinessComponentException コンポーネント実行例外
     */
    private boolean invokeEisAlarmTimerSetBC(BusinessComponentContext context,
            SComAlarmTimerManageBO alarmTimerManage, Map monitorServerInfo)
            throws BusinessComponentException, EscapeBusinessComponentException {

        boolean ret = false;

        try {
            SComAlarmTimerManageEisBO alarmTimerManageEis = new SComAlarmTimerManageEisBO();
            // ヘッダ部(保持している情報のみ設定)
            // ※クライアントID、送信元IPアドレス、総電文長は、基盤側で設定
            alarmTimerManageEis.setOpcSbtCd(new OpcSbtCd(alarmTimerManage.getOpcSbtCd()));
            alarmTimerManageEis.setEisUserId(new EisUserId(alarmTimerManage.getUserId()));
            alarmTimerManageEis.setPersonalUserId(new EisUserId(alarmTimerManage.getUserId()));
            alarmTimerManageEis.setSenderFunctionId(new SenderFunctionId("F0404"));
            alarmTimerManageEis.setSenderFunctionName(new SenderFunctionName("システムアラーム管理"));
            alarmTimerManageEis.setEisClientId(new EisClientId(ReceiptClientId.OPERATION));
            // メッセージ部
            alarmTimerManageEis.setAlmsId(new AlmsId(alarmTimerManage.getAlmsId()));
            alarmTimerManageEis.setOrikaeFlg(new OrikaeFlg(alarmTimerManage.getOrikaeFlg()));
            alarmTimerManageEis.setTaiouId(new TaiouId(alarmTimerManage.getTaiouId()));
            alarmTimerManageEis.setTaskId(new TaskId(alarmTimerManage.getTaskId()));
            alarmTimerManageEis.setTuchiIntval(new TuchiIntval(alarmTimerManage.getTuchiIntval()));
            alarmTimerManageEis.setTuchiMtm(new TuchiMtm(alarmTimerManage.getTuchiMtm().getTime()));

            super.sendMessage((String)monitorServerInfo.get(KEY_IP_ADDRESS), alarmTimerManageEis);

        } catch (ComwareEisConnectionException e) {
            if (MHH.isDebug()) {
                MHH.debug("▲▲▲ComwareEisConnectionException");
            }
            throw new BusinessComponentException(e.getMessage(), e);
        }

        return ret;
    }

    /**
     * <p>[概 要] システムアラーム情報検索処理を実施する。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     * @param conn DBConnection オブジェクト
     * @param bo ビジネスオブジェクト
     * @return List 検索結果のBOのリスト
     * @throws SQLException  データベース異常場合
     */
    private List systemAlarmInfoCheck(BusinessComponentContext context, DBConnection conn, SComSupportBasicEntryBO bo)
            throws SQLException {

        SComSupportAlarmAnalyzeLogUtil log = new SComSupportAlarmAnalyzeLogUtil();
        // 開始ログを出力する
        log.writeStartLog(context, FUNCTION_NAME, START, "システムアラーム情報検索処理");

        // 警報分析から取得した警報情報の条件に該当する関連付け条件が
        // システムアラーム情報エンティティに存在するか判定

        // DAOの呼び出し
        SComSystemAlarmManageSupportListDAO systemAlarmManageSupportListDAO = new SComSystemAlarmManageSupportListDAO();
        ArrayList result = (ArrayList)systemAlarmManageSupportListDAO.select(conn, bo);

        if (result.size() != 0) {
            if (MHH.isDebug()) {
                MHH.debug ("システムアラーム情報エンティティに存在します。");
            }
            // 終了ログを出力する。
            log.writeEndLog(context, FUNCTION_NAME, END, "システムアラーム情報検索処理");
            return result;

        } else {
            if (MHH.isDebug()) {
                MHH.debug ("システムアラーム情報エンティティに存在しない。");
            }
            // 終了ログを出力する。
            log.writeEndLog(context, FUNCTION_NAME, END, "システムアラーム情報検索処理");
            return null;
        }

    }

    /**
     * <p>[概 要] 対応区分判定処理をします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param taiouKbn 対応区分ＣＤ
     * @param sincyokuSCd 進捗状況区分ＣＤ(開始／終了)
     * @return boolean true: 条件を満たす場合 false: 条件を満たさない場合
     */
    private boolean validateTaiouKB(int taiouKbn, String sincyokuSCd) {

        boolean ret = false;

        try {

            if (MHH.isDebug()) {
                MHH.debug("○○○２．Ａ　対応区分判定処理開始:" + taiouKbn + "=" + sincyokuSCd);
            }

            // Pattern 1: 3 - 0(０報連絡)
            if (taiouKbn == 3 && "0".equals(sincyokuSCd)) {
                ret = true;
            }
            // Pattern 2: 9 - 1(電力会社連絡)
            if (taiouKbn == 9 && "1".equals(sincyokuSCd)) {
                ret = true;
            }
            // Pattern 3: 8 - 2(駆けつけ要請)
            if (taiouKbn == 8 && "2".equals(sincyokuSCd)) {
                ret = true;
            }
            // Pattern 4: 11,12 - 3(駆けつけ)
            if ((taiouKbn == 11 || taiouKbn == 12) && "3".equals(sincyokuSCd)) {
                ret = true;
            }
            // Pattern 5: 14,15,16 - 4(修理・措置)
            if ((taiouKbn == 14 || taiouKbn == 15 || taiouKbn == 16) && "4".equals(sincyokuSCd)) {
                ret = true;
            }
            // Pattern 6: 4 - 5(終報連絡)
            if (taiouKbn == 4 && "5".equals(sincyokuSCd)) {
                ret = true;
            }
            // Pattern 7: 17 - 6(最終検査)
            if (taiouKbn == 17 && "6".equals(sincyokuSCd)) {
                ret = true;
            }
        } finally {
            if (MHH.isDebug()) {
                MHH.debug("○○○２．Ａ　対応区分判定処理終了:" + ret);
            }
        }

        return ret;
    }

    /**
     * <p>[概 要] 開始・完了フラグ判定処理をします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param a 対応履歴BO
     * @param sincyokuCd 進捗区分CD（起動／解除）
     * @param stEdFlg 開始・完了フラグ（起動／解除）
     * @return boolean true: 条件を満たす場合 false: 条件を満たさない場合
     */
    private boolean validateStartEndFlag(SComSupportBasicEntryBO a, String sincyokuCd, String stEdFlg) {
        boolean ret = false;

        // 対応区分ＣＤ
        int taiouKbn = a.getTaiouKbn();
        // ０報連絡終了数
        int zerohouE = a.getZerohouE();
        // ０報・終報連絡必要数
        int zerohouSu = a.getZerohouSu();
        // 終報連絡終了数
        int renEndE = a.getRenEndE();
        // 修理措置状態ＣＤ
        int syuuriCd = a.getSyuuriCd();
        // 駆付状態ＣＤ
        int kaketukeCd = a.getKaketukeCd();

        try {
            if (MHH.isDebug()) {
                MHH.debug("○○○２．Ｂ　開始・完了フラグ判定処理開始:" + sincyokuCd + "=" + stEdFlg);
            }

            // ０報連絡
            if ("0".equals(sincyokuCd)) {
                // 開始
                if ("0".equals(stEdFlg)) {
                    // ０報連絡終了数 < ０報・終報連絡必要数
                    if (zerohouE < zerohouSu) {
                        ret = true;
                    }
                }
                // 完了
                if ("1".equals(stEdFlg)) {
                    // ０報連絡終了数 >= ０報・終報連絡必要数
                    if (zerohouE >= zerohouSu) {
                        ret = true;
                    }
                }
            }

            // 電力会社連絡
            if ("1".equals(sincyokuCd)) {
                // 開始　なし
                // 完了
                if ("1".equals(stEdFlg)) {
                    // 対応区分ＣＤ = "9"(電力会社連絡)
                    if (taiouKbn == TaiouKbnConstants.REN_DEN) {
                        ret = true;
                    }
                }
            }

            // 駆付け要請
            if ("2".equals(sincyokuCd)) {
                // 開始　なし
                // 完了
                if ("1".equals(stEdFlg)) {
                    // 対応区分ＣＤ = "8"(駆付け要請)
                    if (taiouKbn == TaiouKbnConstants.KAKETUKE_RE) {
                        ret = true;
                    }
                }
            }

            // 駆付け
            if ("3".equals(sincyokuCd)) {
                // 開始
                if ("0".equals(stEdFlg)) {
                    // 駆付状態ＣＤ = "1"(駆付け中)
                    if (kaketukeCd == KaketukeCdConstants.EXECUTING) {
                        ret = true;
                    }
                }
                // 完了
                if ("1".equals(stEdFlg)) {
                    // 駆付状態ＣＤ = "2"(駆付け完了)
                    if (kaketukeCd == KaketukeCdConstants.FIN) {
                        ret = true;
                    }
                }
            }

            // 修理・措置
            if ("4".equals(sincyokuCd)) {
                // 開始
                if ("0".equals(stEdFlg)) {
                    // 駆付状態ＣＤ = "1"(修理・措置中) or "2"(仮回復)
                    if (syuuriCd == SyuuriCdConstants.EXECUTING || syuuriCd == SyuuriCdConstants.SUB_RECOVERY) {
                        ret = true;
                    }
                }
                // 完了
                if ("1".equals(stEdFlg)) {
                    // 駆付状態ＣＤ = "3"(本回復)
                    if (syuuriCd == SyuuriCdConstants.RECOVERY) {
                        ret = true;
                    }
                }
            }

            // 終報連絡
            if ("5".equals(sincyokuCd)) {
                // 開始
                if ("0".equals(stEdFlg)) {
                    // 終報連絡終了数 < ０報・終報連絡必要数
                    if (renEndE < zerohouSu) {
                        ret = true;
                    }
                }
                // 完了
                if ("1".equals(stEdFlg)) {
                    // 終報連絡終了数 >= ０報・終報連絡必要数
                    if (renEndE >= zerohouSu) {
                        ret = true;
                    }
                }
            }

            // 最終検査
            if ("6".equals(sincyokuCd)) {
                // 開始　なし
                // 完了
                if ("1".equals(stEdFlg)) {
                    // 対応区分ＣＤ = "17"(最終検査)
                    if (taiouKbn == TaiouKbnConstants.EKNSA) {
                        ret = true;
                    }
                }
            }

         } finally {
            if (MHH.isDebug()) {
                MHH.debug("○○○２．Ｂ　開始・完了フラグ判定処理終了:" + ret);
            }
        }

        return ret;

    }

    /**
     * <p>[概 要] 設備判定処理をします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param a 対応履歴BO
     * @param b システムアラーム設定BO
     * @return boolean true: 条件を満たす場合 false: 条件を満たさない場合
     */
    private boolean validateSetsubi(SComSupportBasicEntryBO a, SComSystemAlarmListBO b) {
        boolean ret = false;

        // システムアラーム設定En
        String sitenCdA = b.getSitenCd(); // ブロック支店ＣＤ
        String eigyoCdA = b.getEigyoCd(); // 県域支店ＣＤ
        String scCdA = b.getScCd();       // サービスセンタＣＤ
        String billIdA = b.getBillId();   // ビルＩＤ
        String sotiIdA = b.getSotiId(); // 監視装置ＩＤ
        String sisnkaiCdA = b.getSisnkaiCd(); // 資産管理会社ＣＤ
        String sotignCd = b.getSotignCd(); // 装置群ＣＤ
        String sotisbtCd = b.getSotisbtCd(); // 装置種別群ＣＤ

        // 対応履歴En
        int sitenCdT = a.getSitenCd(); // ブロック支店ＣＤ
        int eigyoCdT = a.getEigyoCd(); // 県域支店ＣＤ
        int scCdT = a.getScCd();       // サービスセンタＣＤ
        String billIdT = a.getBillId();   // ビルＩＤ
        String sotiIdT = a.getSotiId(); // 監視装置ＩＤ
        int sisnkaiSoCdT = a.getSisnkaiSoCd(); // 資産管理会社ＣＤ
        int taiouSotiSbtCd = a.getTaiouSotiSbtCd(); // 対応装置種別ＣＤ

        try {
            if (MHH.isDebug()) {
                MHH.debug("○○○２．Ｃ　設備判定処理開始");
            }

            // １．地域情報
            // ブロック支店ＣＤ
            if (this.isExist(sitenCdA)) { // 設定されている
                if (!sitenCdA.equals(Integer.toString(sitenCdT))) { // 等しい？
                    if (MHH.isDebug()) {
                        MHH.debug("▲▲▲ブロック支店ＣＤ違い:" + sitenCdA + "=" + sitenCdT);
                    }
                    return false;
                } else {
                    ret = true;
                }
            }

            // 県域支店ＣＤ
            if (this.isExist(eigyoCdA)) { // 設定されている
                if (!eigyoCdA.equals(Integer.toString(eigyoCdT))) { // 等しい？
                    if (MHH.isDebug()) {
                        MHH.debug("▲▲▲県域支店ＣＤ違い:" + eigyoCdA + "=" + eigyoCdT);
                    }
                    return false;
                } else {
                    ret = true;
                }
            }

            // サービスセンタＣＤ
            if (this.isExist(scCdA)) { // 設定されている
                if (!scCdA.equals(Integer.toString(scCdT))) { // 等しい？
                    if (MHH.isDebug()) {
                        MHH.debug("▲▲▲サービスセンタＣＤ違い:" + scCdA + "=" + scCdT);
                    }
                    return false;
                } else {
                    ret = true;
                }
            }

            // ビルＩＤ
            if (this.isExist(billIdA)) { // 設定されている
                if (!billIdA.equals(billIdT)) { // 等しい？
                    if (MHH.isDebug()) {
                        MHH.debug("▲▲▲サービスセンタＣＤ違い:" + billIdA + "=" + billIdT);
                    }
                    return false;
                } else {
                    ret = true;
                }
            }

            // 監視装置ＩＤ
            if (this.isExist(sotiIdA)) { // 設定されている
                if (!sotiIdA.equals(sotiIdT)) { // 等しい？
                    if (MHH.isDebug()) {
                        MHH.debug("▲▲▲監視装置ＩＤ違い:" + sotiIdA + "=" + sotiIdT);
                    }
                    return false;
                } else {
                    ret = true;
                }
            }

            if (MHH.isDebug()) {
                MHH.debug("▲▲▲(途中経過)地域情報判定:" + ret);
            }

            // ２．装置情報
            // 装置群ＣＤ = 監視装置.装置群ＣＤ (ジョインキーなので値が設定されている場合は等しいはず)
            if (this.isExist(sotignCd)) { // 設定されている
                // ジョインキーなので必ず等しい
                // 対応装置種別ＣＤ
                if (TaiouSotiSbtCdConstants.E_SOTI != taiouSotiSbtCd) { // "1"(監視装置)
                    if (MHH.isDebug()) {
                        MHH.debug("▲▲▲対応装置種別ＣＤ違い:" + taiouSotiSbtCd);
                    }
                    return false;
                } else {
                    ret = true;
                }
            }

            // 装置種別群ＣＤ = 監視装置.装置種別群ＣＤ (ジョイン条件なので値が設定されている場合は等しいはず)
            if (this.isExist(sotisbtCd)) { // 設定されている
                // ジョインキーなので必ず等しい
                // 対応装置種別ＣＤ
                if (TaiouSotiSbtCdConstants.E_SOTI != taiouSotiSbtCd) { // "1"(監視装置)
                    if (MHH.isDebug()) {
                        MHH.debug("▲▲▲対応装置種別ＣＤ違い:" + taiouSotiSbtCd);
                    }
                    return false;
                } else {
                    ret = true;
                }
            }

            if (MHH.isDebug()) {
                MHH.debug("▲▲▲(途中経過)装置情報判定:" + ret);
            }

            // ３．資産管理会社ＣＤ
            if (this.isExist(sisnkaiCdA)) { // 設定されている
                if (!sisnkaiCdA.equals(Integer.toString(sisnkaiSoCdT))) { // 等しい？
                    if (MHH.isDebug()) {
                        MHH.debug("▲▲▲資産管理会社ＣＤ違い:" + sisnkaiCdA + "=" + sisnkaiSoCdT);
                    }
                    return false;
                } else {
                    ret = true;
                }
            }

            return ret;

         } finally {
            if (MHH.isDebug()) {
                MHH.debug("○○○２．Ｃ　設備判定処理終了:" + ret);
            }
        }
    }

    /**
     * <p>[概 要] 指定文字列が設定されている。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] true:設定されている
     *            false:空白 or null</p>
     * @return 判定結果
     * @param strValue 指定文字列
     */
    private boolean isExist(String strValue) {
        return !(strValue == null || strValue.equals(""));
    }

    /**
     * <p>[概 要] アラーム通知のタイマーを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param time 通知間隔 HHMM
     * @return 現在の時間＋通知間隔
     */
    private Time startTimer(String time) {

        Calendar cal = Calendar.getInstance();

        Time kanniKidoMdt = null;

        cal.set(Calendar.HOUR_OF_DAY, cal.get(Calendar.HOUR_OF_DAY) + Integer.parseInt(time.substring(0, 2)));
        cal.set(Calendar.MINUTE, cal.get(Calendar.MINUTE) + Integer.parseInt(time.substring(2, 4)));

        kanniKidoMdt = new Time(cal.getTimeInMillis());

        return kanniKidoMdt;

    }

    /**
     * <p>[概 要] 監視サーバのＩＰアドレスを取得します</p>
     * <p>[詳 細] 特にありません</p>
     * <p>[備 考] 特にありません</p>
     * @param conn DBConnection オブジェクト
     * @return String IPアドレス文字列
     * @throws EscapeBusinessComponentException コンポーネント実行例外
     * @throws BusinessComponentException コンポーネント実行例外
     **/
    private Map getMonitorIPAddress(DBConnection conn)
        throws EscapeBusinessComponentException, BusinessComponentException {

        // SGファイルから監視サーバのIPアドレスとポート番号を取得します。
        Map serverInfo = null;

        try {
            serverInfo = getIPAddressInFile();
            // SGファイルから監視サーバのIPアドレスを取得します。
            String serverIP = (String)serverInfo.get(KEY_IP_ADDRESS);

            if (MHH.isDebug()) {
                MHH.debug("△△△IPアドレス:" + serverIP);
            }

            // 指定のＩＰアドレスのサーバEnを取得します。
            Map server = this.getServer(conn, serverIP);
            if (server != null) {
                // 該当サーバの状態フラグを取得します。
                int serverStatus = ((BigDecimal)server.get("A_SVR_JOTAI_FLG")).intValue();
                if (MHH.isDebug()) {
                    MHH.debug("△△△サーバ状態フラグ:" + serverStatus);
                }

                if (serverStatus != SvrJotaiFlgConstants.NORMAL) {
                    // サーバが異常なので、代替サーバを取得します。
                    long subId = ((BigDecimal)server.get("A_SUB_ID")).longValue();
                    Map secondServer = this.getSecondServer(conn, subId);
                    // 代替サーバのＩＰアドレス
                    if (secondServer != null) {
                        serverIP = ((String)secondServer.get("A_IP_ADDRESS"));
                        serverInfo.put(KEY_IP_ADDRESS, serverIP); // IPのリプレース
                        if (MHH.isDebug()) {
                            MHH.debug("△△△代替サーバのＩＰアドレス:" + serverIP);
                        }
                    } else {
                        if (MHH.isDebug()) {
                            MHH.debug("△△△代替サーバがみつかりません。サーバ管理ＩＤ:" + subId);
                        }
                    }
                }
            } else {
                // 指定したサーバがＤＢに登録されていません。
                if (MHH.isDebug()) {
                    MHH.debug("△△△指定したサーバがＤＢに登録されていません:" + serverIP);
                }
            }
        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }

        return serverInfo;
    }

    /**
     * <p>[概 要] 設定ファイルからＩＰアドレスとポート番号を取得します</p>
     * <p>[詳 細] 特にありません</p>
     * <p>[備 考] 特にありません</p>
     * @return Map IPアドレス文字列
     * @throws EscapeBusinessComponentException コンポーネント実行例外
     */
    private Map getIPAddressInFile() throws EscapeBusinessComponentException {

        Map ret = new HashMap(); // 戻りのIPアドレス、ポート番号を含むマップ
        // XMLファイル名を取得
        String raspberryHome = System.getProperty("raspberry.home");
        String configPath = raspberryHome + File.separator + SComSystemAlarmManageSupportBC.SERVER_PATH
                            + File.separator + SComSystemAlarmManageSupportBC.CONFIG_PATH;
        String initFinConfigPath = configPath + File.separator + SComSystemAlarmManageSupportBC.FILE_NAME;

        if (MHH.isDebug()) {
            MHH.debug("○○○XMLファイル:" + initFinConfigPath);
        }

        try {
            // XMLファイルのロード
            ConfigInformation config = ConfigManager.loadConfig(initFinConfigPath);

            // IPアドレスを取得
            ret.put(KEY_IP_ADDRESS, config.getParameter(KEY_IP_ADDRESS));
            // ポート番号を取得
            ret.put(KEY_PORT_NO, config.getParameter(KEY_PORT_NO));

        } catch (ComwareConfigAccessException e) {
            throw new EscapeBusinessComponentException();
        }
        return ret;
    }

    /**
     * <p>[概 要]IPアドレスをキーにして、サーバ状態と代替サーバ管理ＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn コネクションオブジェクト
     * @param ipAddress IPアドレス文字列
     * @return Map 条件に一致したサーバEn
     * @throws SQLException DB操作失敗時
     */
    private Map getServer(DBConnection conn, String ipAddress) throws SQLException {

        Map rtn = null;
        // シンプルSQLのインスタンスです。
        SelectClause selClause = new SelectClause();

        // シンプルSQLのインスタンスです。
        WhereClause where = new WhereClause();

        // シンプルSQLのインスタンスです。
        HintClause hintClauseSel = new HintClause();
        hintClauseSel.setComment(HINT);

        // シンプルSQLのインスタンスです。
        OrderByClause ordClause = new OrderByClause();

        // SELECT句
        selClause.setDistinct(true);
        selClause.column("A_SERVERM_ID");
        selClause.column("A_IP_ADDRESS");
        selClause.column("A_SUB_ID");
        selClause.column("A_SVR_JOTAI_FLG");
        // ORDER句
        ordClause.column("A_IP_ADDRESS");
        // WHERE句
        where.stringColumn("A_IP_ADDRESS").equal(ipAddress); // IPアドレス(キー)

        List result = (List) SimpleSQLExecuter.select(conn, "E_SERVER",
                selClause, where, ordClause, hintClauseSel);

        if (result != null && result.size() > 0) {
            rtn = (Map) result.get(0);
        }
        return rtn;
    }

    /**
     * <p>[概 要]サーバ管理ＩＤをキーにして、ＩＰアドレスを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn コネクションオブジェクト
     * @param serverId サーバ管理ＩＤ文字列
     * @return Map 条件に一致したサーバEn
     * @throws SQLException DB操作失敗時
     */
    private Map getSecondServer(DBConnection conn, long serverId) throws SQLException {

        Map rtn = null;
        // シンプルSQLのインスタンスです。
        SelectClause selClause = new SelectClause();

        // シンプルSQLのインスタンスです。
        WhereClause where = new WhereClause();

        // シンプルSQLのインスタンスです。
        HintClause hintClauseSel = new HintClause();
        hintClauseSel.setComment(HINT);

        // シンプルSQLのインスタンスです。
        OrderByClause ordClause = new OrderByClause();

        // SELECT項目です。
        selClause.setDistinct(true);
        selClause.column("A_SERVERM_ID");
        selClause.column("A_IP_ADDRESS");
        selClause.column("A_SUB_ID");
        selClause.column("A_SVR_JOTAI_FLG");
        // WHERE句
        where.longColumn("A_SERVERM_ID").equal(serverId);

        List result = (List) SimpleSQLExecuter.select(conn, "E_SERVER",
                selClause, where, ordClause, hintClauseSel);
        if (result != null && result.size() > 0) {
            rtn = (Map) result.get(0);
        }
        return rtn;
    }

    /**
     * <p>[概 要] 対応基本の取得を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param reqBo SComSupportBasicEntryBO　対応基本ＢＯ
     * @return 対応基本情報存在判定 true:対応情報存在 false:対応情報無し
     * @throws SQLException SQL例外  コンポーネント実行例外
     * @throws EscapeBusinessComponentException  コンポーネント実行例外
     */
    private boolean selectKihon(DBConnection conn, SComSupportBasicEntryBO reqBo)
            throws SQLException, EscapeBusinessComponentException {

        // BO
        if (MHH.isDebug()) {
            MHH.debug("#####対応基本取得処理(SQL実行) START");
        }
        //
        // SELECT
        //
        SelectClause selClause = new SelectClause();
        WhereClause where = new WhereClause();
        HashMap data = null; //取得データ
        HintClause hintClauseSel = new HintClause();
        hintClauseSel.setComment(HINT);

        selClause.clear();
        where.clear();
        // 項目
        selClause.setDistinct(true);

        selClause.column("A_SITEN_CD");         // 1  ブロック支店ＣＤ
        selClause.column("A_EIGYO_CD");         // 2  県域支店ＣＤ
        selClause.column("A_SC_CD");            // 3  サービスセンタＣＤ
        selClause.column("A_BILL_ID");          // 4  ビルＩＤ
        selClause.column("A_SOTI_ID");          // 5  監視装置ＩＤ
        selClause.column("A_SISNKAI_SOTA_CD");  // 6  資産管理会社ＣＤ
        selClause.column("A_KSOUCHI_RID");      // 7  監視装置履歴ＩＤ
//        selClause.column("A_TAIOU_KBN");      // 8  対応区分
        selClause.column("A_ZEROHOU_E");        // 9  ０報連絡終了数
        selClause.column("A_ZEROHOU_SU");       // 10 ０報・終報連絡必要数
        selClause.column("A_REN_END_E");        // 11 終報連絡終了数
        selClause.column("A_SYUURI_CD");        // 12 修理措置状態ＣＤ
        selClause.column("A_KAKETUKE_CD");      // 13 駆付状態ＣＤ
        selClause.column("A_TAIOU_SOTISBT_CD"); // 14 対応装置種別ＣＤ

        // 検索条件
        where.longColumn("A_TAIOU_ID").equal(reqBo.getTaiouId());
        // 処理実行
        Iterator it = SimpleSQLExecuter.select(conn, "E_TAIOU", selClause, where
                , hintClauseSel).iterator();

        if (it.hasNext()) {
            data = (HashMap)it.next();
            if (data.get("A_SITEN_CD") != null) {
                reqBo.setSitenCd(Integer.parseInt(String.valueOf(data.get("A_SITEN_CD"))));
            }
            if (data.get("A_EIGYO_CD") != null) {
                reqBo.setEigyoCd(Integer.parseInt(String.valueOf(data.get("A_EIGYO_CD"))));
            }
            if (data.get("A_SC_CD") != null) {
                reqBo.setScCd(Integer.parseInt(String.valueOf(data.get("A_SC_CD"))));
            }
            if (data.get("A_BILL_ID") != null) {
                reqBo.setBillId(String.valueOf(data.get("A_BILL_ID")));
            }
            if (data.get("A_SOTI_ID") != null) {
                reqBo.setSotiId(String.valueOf(data.get("A_SOTI_ID")));
            }
            if (data.get("A_SISNKAI_SOTA_CD") != null) {
                reqBo.setSisnkaiSoCd(Integer.parseInt(String.valueOf(data.get("A_SISNKAI_SOTA_CD"))));
            }
            if (data.get("A_KSOUCHI_RID") != null) {
                reqBo.setKsouchiRid(Long.parseLong(String.valueOf(data.get("A_KSOUCHI_RID"))));
            }
//            if (data.get("A_TAIOU_KBN") != null) {
//                reqBo.setTaiouKbn(Integer.parseInt(String.valueOf(data.get("A_TAIOU_KBN"))));
//            }
            if (data.get("A_ZEROHOU_E") != null) {
                reqBo.setZerohouE(Integer.parseInt(String.valueOf(data.get("A_ZEROHOU_E"))));
            }
            if (data.get("A_ZEROHOU_SU") != null) {
                reqBo.setZerohouSu(Integer.parseInt(String.valueOf(data.get("A_ZEROHOU_SU"))));
            }
            if (data.get("A_REN_END_E") != null) {
                reqBo.setRenEndE(Integer.parseInt(String.valueOf(data.get("A_REN_END_E"))));
            }
            if (data.get("A_SYUURI_CD") != null) {
                reqBo.setSyuuriCd(Integer.parseInt(String.valueOf(data.get("A_SYUURI_CD"))));
            }
            if (data.get("A_KAKETUKE_CD") != null) {
                reqBo.setKaketukeCd(Integer.parseInt(String.valueOf(data.get("A_KAKETUKE_CD"))));
            }
            if (data.get("A_TAIOU_SOTISBT_CD") != null) {
                reqBo.setTaiouSotiSbtCd(Integer.parseInt(String.valueOf(data.get("A_TAIOU_SOTISBT_CD"))));
            }

            if (MHH.isDebug()) {
                MHH.debug("#####対象レコードあり");
                MHH.debug("#####対応基本取得処理 (SQL実行)END");
            }
            return true;
        } else {
            if (MHH.isDebug()) {
                MHH.debug("#####対象レコードなし");
                MHH.debug("#####対応基本取得処理 (SQL実行)END");
            }
            return false;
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
 * $Log: SComSystemAlarmManageSupportBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
