package jp.co.ntt_f.ops.operation.bizcomponent.support.alarm.termalarmsetup;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.sql.Time;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.Map;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
// CWK2-0092FC2 削除行
//import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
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
// CWK2-0092FC2 削除行
//import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.bizcomponent.alarm.SComAlarmSetBC;
import jp.co.ntt_f.ops.common.bizcomponent.alarm.SComAlarmSetReqBO;
import jp.co.ntt_f.ops.common.bizcomponent.alarm.SComAlarmSetResBO;
import jp.co.ntt_f.ops.common.bizcomponent.alarm.SComAlarmTimerManageBO;
import jp.co.ntt_f.ops.common.constants.AlmSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.common.constants.SvrJotaiFlgConstants;
import jp.co.ntt_f.ops.message.cs.support.alarm.termalarmsetup.TermAlarmSetupBO;
import jp.co.ntt_f.ops.message.eis.node.SComAlarmTimerManageEisBO;
import jp.co.ntt_f.ops.message.eis.node.items.AlmsId;
import jp.co.ntt_f.ops.message.eis.node.items.OrikaeFlg;
import jp.co.ntt_f.ops.message.eis.node.items.TaiouId;
import jp.co.ntt_f.ops.message.eis.node.items.TaskId;
import jp.co.ntt_f.ops.message.eis.node.items.TuchiIntval;
import jp.co.ntt_f.ops.message.eis.node.items.TuchiMtm;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.integration.systemconnection.ComwareEisConnectionException;

/**
 * <p>[概 要] アラーム設定のビジネスコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/06/14 CWK2-0163SP  対応。
 *            2006/09/11 CWK2-0092FC2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 李 昭連
 * @author 2006/06/14 藤本 勇人 CWK2-0163SP  対応
 * @author 2006/09/11 山口 優   CWK2-0092FC2 対応
 */
public class TermAlarmSetupBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TermAlarmSetupBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(TermAlarmSetupBC.class);

    /**
     * 登録・更新件数が０件の場合のメッセージＩＤです。
     */
    private static final String NO_UPDATE_DATA_MESSAGE = "CZ00014";

    /**
     * システム例外のメッセージＩＤです。
     */
    private static final String SYSTEM_ERROR_MESSAGE = "CZ00102";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "アラーム設定BC";

    /**
     * ヒント句（SELECT）です。
     */
    private static final String HINT_SEL = DBUtil.createSelHintComment("TermAlarmSetupBC");

    /**
     * ヒント句（DELETE）です。
     */
    private static final String HINT_DEL = DBUtil.createDelHintComment("TermAlarmSetupBC");

    /**
     * キー項目（IPアドレス）です。
     */
    private static final String KEY_IP_ADDRESS = "A_IP_ADDRESS";

    /**
     * キー項目（管理サーバＩＤ）です。
     */
    private static final String KEY_SERVERM_ID = "A_SERVERM_ID";

    /**
     * キー項目（代替管理サーバＩＤ）です。
     */
    private static final String KEY_SUB_ID = "A_SUB_ID";

    /**
     * キー項目（激甚管理サーバＩＤ）です。
     */
    private static final String KEY_GEKIJIN_ID = "A_GEKIJIN_ID";

    /**
     * キー項目（サーバ状態フラグ）です。
     */
    private static final String KEY_SVR_JOTAI_FLG = "A_SVR_JOTAI_FLG";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public TermAlarmSetupBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] コンポーネントのメイン処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException  業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException  業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
            throws BusinessComponentException, EscapeBusinessComponentException {

        // 要求電文の取得
        TermAlarmSetupBO req = (TermAlarmSetupBO)context.get(ICsMessage.REQUEST_MESSAGE_KEY);

        // レスポンスBO
        TermAlarmSetupBO res = new TermAlarmSetupBO();
        try {
            // コネクションの取得をします。
            DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);


            if (req.getAlmsId() == NullValueConstants.LONG_NULL) {
                // リクエストにアラーム設定IDが設定されていなかったら新規追加
                res = doRegistAlarmNotice(req, context);

            } else {
                // リクエストにアラーム設定IDが設定されていたら、更新
                // 最新情報を取得します
                List rlst = (List) selAlameNoticeInfo(req, conn);

                // 検索結果チェック
                if (rlst != null && rlst.size() > 0) {
                    // 検索結果が存在する場合
                    Map map = (Map) rlst.iterator().next();

                    // 呼び元の判定
                    if (req.getInitFlg()) {
                        // 端末アラーム設定画面の実行ボタン押下により呼ばれた場合

                        // 前回通知時間を取得します。
                        String tm = req.getTuchiIntval();
                        // 通知間隔を設定している場合
                        if (tm != null && tm.length() > 0) {
                            String tuchiTime = map.get("A_KANNI_KIDO_MDT").toString();
                            // 現在時刻を取得します
                            Calendar calAlm = Calendar.getInstance();
                            // 現在日時
                            calAlm.setTime(new Date());
                            calAlm.set(Calendar.SECOND, 0);
                            calAlm.set(Calendar.MILLISECOND, 0);
                            Time nowMdt = new Time(calAlm.getTimeInMillis());

                            // 前回通知日時
                            calAlm.set(Calendar.YEAR, Integer.parseInt(tuchiTime.substring(0, 4)));
                            calAlm.set(Calendar.MONTH, Integer.parseInt(tuchiTime.substring(5, 7)) - 1);
                            calAlm.set(Calendar.DAY_OF_MONTH, Integer.parseInt(tuchiTime.substring(8, 10)));
                            calAlm.set(Calendar.HOUR_OF_DAY, Integer.parseInt(tuchiTime.substring(11, 13)));
                            calAlm.set(Calendar.MINUTE, Integer.parseInt(tuchiTime.substring(14, 16)));
                            calAlm.set(Calendar.SECOND, 0);
                            calAlm.set(Calendar.MILLISECOND, 0);
                            Time nextMdt = new Time(calAlm.getTimeInMillis());

                            // 次回の通知日時が現在日時より新しくなるまで通知間隔を加算します。
                            while (!nextMdt.after(nowMdt)) {
                                long lngTime = nextMdt.getTime();
                                lngTime = lngTime + (Integer.parseInt(tm.substring(0, 2)) * 60
                                        + Integer.parseInt(tm.substring(2, 4))) * 60 * 1000;
                                nextMdt = new Time(lngTime);
                            }
                            // 基準となる時刻を再設定
                            long baseTime = nextMdt.getTime()
                                    - ((Integer.parseInt(tm.substring(0, 2)) * 60
                                    + Integer.parseInt(tm.substring(2, 4))) * 60 * 1000);

                            // 前回通知日時をセットします。
                            req.setKanniKidoMdt(new Time(baseTime));
                            // 次回通知日時をセットします。
                            req.setTuchiMtm(nextMdt);
                        }

                        // 更新
                        doRegistAlarmNotice(req, context);

                        // レスポンスBOの作成
                        res.setAlmsId(req.getAlmsId());
                        res.setTuchiMtm(req.getTuchiMtm());
                        res.setKanniKidoMdt(req.getKanniKidoMdt());
                        res.setAlmSbt(req.getAlmSbt());

                    } else {
                        // アラーム通知タスクより呼ばれた場合
                        // 最新情報を取得します（アラームID）

                        // 検索結果が存在する場合
                        String tuchiTime = map.get("A_KANNI_KIDO_MDT").toString();
                        // DBから取得した前回通知日時
                        Calendar calAlm = Calendar.getInstance();
                        calAlm.set(Calendar.YEAR, Integer.parseInt(tuchiTime.substring(0, 4)));
                        calAlm.set(Calendar.MONTH, Integer.parseInt(tuchiTime.substring(5, 7)) - 1);
                        calAlm.set(Calendar.DAY_OF_MONTH, Integer.parseInt(tuchiTime.substring(8, 10)));
                        calAlm.set(Calendar.HOUR_OF_DAY, Integer.parseInt(tuchiTime.substring(11, 13)));
                        calAlm.set(Calendar.MINUTE, Integer.parseInt(tuchiTime.substring(14, 16)));
                        calAlm.set(Calendar.SECOND, 0);
                        calAlm.set(Calendar.MILLISECOND, 0);
                        Time lastMdt = new Time(calAlm.getTimeInMillis());
                        // タイムスタンプもう変更しました
                        if (lastMdt.compareTo(req.getKanniKidoMdt()) != 0) {
                            return;
                        } else {
                            // 端末IDが変わりました
                            String termID = (String) map.get("A_TERM_ID");
                            if (termID != null && termID.length() > 0
                                    && !termID.equals(req.getTermId())) {
                                // 端末IDでデータを削除します。
                                delAlameNoticeInfo(NullValueConstants.LONG_NULL, req.getTermId(), conn);
                                return;
                            }
                        }

                        // 繰り返しフラグの判定
                        int orikaeFlg = Integer.parseInt(map.get("A_ORIKAE_FLG").toString());

                        if (orikaeFlg == 0) {
                            // １回通知のみの場合、該当データの削除
                            delAlameNoticeInfo(req.getAlmsId(), null, conn);

                        } else {
                            // 繰り返しやる場合
                            // アラーム通知内容を更新します。
                            // 前回通知日時の設定
                            req.setKanniKidoMdt(req.getTuchiMtm());
                            // 次回通知日時の設定
                            long lngTime = req.getKanniKidoMdt().getTime();
                            String tm = req.getTuchiIntval();
                            lngTime = lngTime + (Integer.parseInt(tm.substring(0, 2)) * 60
                                    + Integer.parseInt(tm.substring(2, 4))) * 60 * 1000;
                            req.setTuchiMtm(new Time(lngTime));

                            // 更新処理を行います。
                            doRegistAlarmNotice(req, context);
                        }

                        // レスポンスBOの作成
                        res.setAlmsId(req.getAlmsId());
                        res.setTuchiMtm(req.getTuchiMtm());
                        res.setKanniKidoMdt(req.getKanniKidoMdt());
                        res.setOrikaeFlg(orikaeFlg);
                        res.setAlmSbt(req.getAlmSbt());
                    }

                    if (req.getAlmSbt() == AlmSbtCdConstants.CD_SYSTEM) {
                        // 監視サーバ側のタイマータスクを更新する。

                        /*
                         * アラームタイマ管理用BOを作成
                         */
                        // 電文共通ヘッダをコピー
                        SComAlarmTimerManageBO alarmTimerManage = new SComAlarmTimerManageBO(req);
                        // アラーム設定ＩＤ
                        alarmTimerManage.setAlmsId(Long.toString(req.getAlmsId()));
                        // 繰り返し有効フラグ
                        alarmTimerManage.setOrikaeFlg(Integer.toString(req.getOrikaeFlg()));
                        // 対応基本ＩＤ
                        alarmTimerManage.setTaiouId(Long.toString(req.getTaiouId()));
                        // 通知時間(現在時間＋通知間隔)
                        //CWK2-0163SP 修正開始
                        //alarmTimerManage.setTuchiMtm(startTimer(req.getTuchiIntval()));
                        alarmTimerManage.setTuchiMtm(req.getTuchiMtm());
                        //CWK2-0163SP 修正終了
                        // 通知間隔
                        alarmTimerManage.setTuchiIntval(req.getTuchiIntval());
                        // タスクＩＤ
                        if (map.get("A_TASK_ID") == null) {
                            // タスクＩＤ
                            alarmTimerManage.setTaskId(null);
                        } else {
                            // タスクＩＤ
                            alarmTimerManage.setTaskId(map.get("A_TASK_ID").toString());
                        }
                        // 電文を送信します。
                        if (MHH.isDebug()) {
                            MHH.debug("●●●電文を送信します");
                        }
                        this.invokeEis(context, alarmTimerManage, conn, req.isGekijinFlg());
                    }

                } else {
                    // 更新の際に検索結果が０件だったらエラー
                    res.setProcessResult(ProcessResultConstants.ERROR);
                    res.setDialogMessageId(NO_UPDATE_DATA_MESSAGE);
                    // 終了
                    return;
                }
            }

            // 検索結果が存在すれば、正常
            res.setProcessResult(ProcessResultConstants.NORMAL);
        } catch (EscapeBusinessComponentException e) {
            res.setProcessResult(ProcessResultConstants.ERROR);
            res.setDialogMessageId(NO_UPDATE_DATA_MESSAGE);
            // CWK2-0163SP 追加
            // ログを出力せずに終了
            return;
        } catch (Exception e) {
            throw new BusinessComponentException(e.getMessage(), e);
        } finally {
            context.put(ICsMessage.REQUEST_MESSAGE_KEY, req);
            context.put(ICsMessage.RESPONSE_MESSAGE_KEY, res);
        }
    }

    /**
     * <p> [概 要] アラーム通知情報をデータベースに登録します。</p>
     * <p> [詳 細] 特にありません。</p>
     * <p> [備 考] 特にありません。</p>
     * @param req リクエストメッセージオブジェクト
     * @return 検索結果
     * @param context 共有オブジェクト格納オブジェクト
     * @throws SQLException DB操作失敗時
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    private TermAlarmSetupBO doRegistAlarmNotice(TermAlarmSetupBO req, BusinessComponentContext context)
            throws SQLException, BusinessComponentException, EscapeBusinessComponentException {

        // BCオブジェクトを生成
        SComAlarmSetBC co  = null;
        // 結果電文を生成
        SComAlarmSetReqBO reqSComBO = new SComAlarmSetReqBO();
        // アラーム名称
        reqSComBO.setAlmNm(req.getAlmNm());
        // 次回通知時間
        reqSComBO.setKanniKidoMdt(req.getKanniKidoMdt());
        // 通知間隔時間
        reqSComBO.setTuchiIntval(req.getTuchiIntval());
        // 通知内容
        reqSComBO.setTuchiMtm(req.getTuchiMtm());
        // 端末管理ID
        reqSComBO.setTermId(req.getTermId());
        // 繰り返しフラグ
        reqSComBO.setOrikaeFlg(req.getOrikaeFlg());
        // 通知内容
        reqSComBO.setTuchiNm(req.getTuchiNm());
        // 起動フラグ
        reqSComBO.setAlmKidoFlg(req.getAlmKidoFlg());
        // 警報識別コード
        reqSComBO.setAlmSbt(req.getAlmSbt());
        // アラームID
        reqSComBO.setAlmsId(req.getAlmsId());
        // 東西ＯＰＣ別ＣＤをセット
        reqSComBO.setOpcSbtCd(req.getOpcSbtCd());
        // 対応基本IDをセット
        reqSComBO.setTaiouId(req.getTaiouId());
        // ユーザIDをセット
        reqSComBO.setUserId(req.getUserId());
        // メッセージID格納
        reqSComBO.setMessageId(req.getMessageId());
        // 結果電文をコンポーネントコンテキストに格納
        context.put(ICsMessage.REQUEST_MESSAGE_KEY, reqSComBO);
        co = new SComAlarmSetBC(context);
        co.action();

        // 結果電文をコンポーネントコンテキストに格納
        SComAlarmSetResBO res = (SComAlarmSetResBO)context.get(ICsMessage.RESPONSE_MESSAGE_KEY);
        if (res.getResultCount() == 0) {
            // 結果が０ならエラー
            throw new EscapeBusinessComponentException();
        }
        // 正常終了
        req.setAlmsId(res.getAlmsId());
        return req;
    }

    /**
     * <p>[概 要] アラーム通知情報を削除する。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param almsId アラームID
     * @param termId 端末ID
     * @param conn DBConnectionオブジェクト
     * @throws SQLException データベースアクセスエラーの場合
     */
    private void delAlameNoticeInfo(long almsId, String termId, DBConnection conn) throws SQLException {
        // ヒント句の設定
        HintClause hintClauseIns = new HintClause();
        hintClauseIns.setComment(HINT_DEL);

        WhereClause where = new WhereClause();

        // Where句を初期化します。
        where = new WhereClause();

        // レコード更新日時を設定
        if (almsId != NullValueConstants.LONG_NULL) {
            where.longColumn("A_ALMS_ID").equal(almsId);
        }
        if (termId != null && termId.length() > 0) {
            where.stringColumn("A_TERM_ID").equal(termId);
        }
        SimpleSQLExecuter.delete(conn, "E_ALM", where, hintClauseIns);
    }

    /**
     * <p>[概 要] アラーム通知最新情報を取得する。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param req リクエストメッセージオブジェクト
     * @param conn DBConnectionオブジェクト
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーの場合
     */
    private Collection selAlameNoticeInfo(TermAlarmSetupBO req, DBConnection conn) throws SQLException {
        // ヒント句の設定
        HintClause hintClauseSel = new HintClause();
        hintClauseSel.setComment(HINT_SEL);

        // 簡易SQL
        SelectClause selClause = new SelectClause();
        WhereClause where = new WhereClause();

        selClause.setDistinct(true);
        selClause.column("A_ALMS_ID");
        selClause.column("A_KANNI_KIDO_MDT");
        selClause.column("A_TERM_ID");
        selClause.column("A_ORIKAE_FLG");
        selClause.column("A_TASK_ID");

        // レコードを取得します
        where.longColumn("A_ALMS_ID").equal(req.getAlmsId());

        Collection result = SimpleSQLExecuter.select(conn,
                "E_ALM", selClause, where, hintClauseSel);

        return result;
    }

    /**
     * <p>[概 要] 電文を使って監視サーバ側のアラームタイマー管理機能を呼び出す。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context BusinessComponentContext
     * @param alarmTimerManage 電文ＢＯ
     * @param conn DBコネクション
     * @param isGekijin 激甚判定フラグ
     * @throws EscapeBusinessComponentException コンポーネント実行例外
     * @throws BusinessComponentException コンポーネント実行例外
     */
    private void invokeEis(BusinessComponentContext context,
                        SComAlarmTimerManageBO alarmTimerManage,
                        DBConnection conn,
                        boolean isGekijin)
            throws BusinessComponentException, EscapeBusinessComponentException  {

        // サーバ情報を取得します。
        Map monitorServerInfo = getMonitorIPAddress(conn, alarmTimerManage, isGekijin);

        // 電文呼び出しをします。
        this.invokeEisAlarmTimerSetBC(context, alarmTimerManage, monitorServerInfo);
    }

    /**
     * <p>[概 要] リモート呼び出し（電文送信）をします。(アラームタイマ設定BC)</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context BusinessComponentContext
     * @param alarmTimerManage SComAlarmTimerManageBO
     * @param monitorServerInfo 通知先の監視サーバのＩＰアドレス情報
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
     * <p>[概 要] 監視サーバのＩＰアドレスを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param alarmTimerManage アラームタイマ管理ＢＯ
     * @param isGekijin 激甚判定フラグ
     * @return String IPアドレス文字列
     * @throws EscapeBusinessComponentException コンポーネント実行例外
     * @throws BusinessComponentException コンポーネント実行例外
     **/
    private Map getMonitorIPAddress(DBConnection conn,
                                    SComAlarmTimerManageBO alarmTimerManage,
                                    boolean isGekijin)
            throws EscapeBusinessComponentException, BusinessComponentException {

        // SGファイルから監視サーバのIPアドレスとポート番号を取得します。
        Map serverInfo = null;
        Map server = null;
        int serverStatus;
        String strIpAddress = null;

        try {
            serverInfo = getServerID(conn, alarmTimerManage);
            // 管理サーバＩＤから監視サーバのIPアドレスを取得します。
            String serverID = ((BigDecimal)serverInfo.get(KEY_SERVERM_ID)).toString();

            // サーバ状態が正常でない場合は、代替サーバ管理IDを遡り正常な管理サーバを探す。
            // 無限ループを回避する為、３回分遡る。
            for (int i = 0; i < 3; i++) {
                if (MHH.isDebug()) {
                    MHH.debug("△△△代替サーバ(" + (i + 1) + ")検索開始 serverID:" + serverID);
                }
                server = this.getServer(conn, serverID);
                if (server != null) {
                    serverStatus = ((BigDecimal)server.get(KEY_SVR_JOTAI_FLG)).intValue();
                    if (MHH.isDebug()) {
                        MHH.debug("△△△代替サーバ(" + (i + 1) + ")状態フラグ:" + serverStatus);
                    }
                    if (serverStatus == SvrJotaiFlgConstants.NORMAL) {
                        // 正常終了時は、該当サーバのＩＰアドレスを取得し繰り返し処理を抜ける。
                        strIpAddress = (String)server.get(KEY_IP_ADDRESS);
                        break;
                    } else {
                        // 正常終了以外の場合は、代替サーバＩＤの設定を行う。
                        if (i == 0 && isGekijin) {
                            // 一件目かつ、激甚中の場合は 激甚サーバ管理ＩＤを代替サーバＩＤとする。
                            serverID = ((BigDecimal)server.get(KEY_GEKIJIN_ID)).toString();
                        } else {
                            // 上記以外の場合は、代替サーバ管理ＩＤを再設定する。
                            serverID = ((BigDecimal)server.get(KEY_SUB_ID)).toString();
                        }
                    }
                } else {
                    // 指定したサーバがＤＢに登録されていません。
                    if (MHH.isDebug()) {
                        MHH.debug("△△△代替サーバ(" + (i + 1) + ")がＤＢに登録されていません。");
                    }
                    throw new BusinessComponentException(SYSTEM_ERROR_MESSAGE);
                }
            }
            if (strIpAddress == null) {
                if (MHH.isDebug()) {
                    MHH.debug("△△△管理サーバの代替サーバが見つかりませんでした。");
                }
                throw new BusinessComponentException(SYSTEM_ERROR_MESSAGE);
            } else {
                if (MHH.isDebug()) {
                    MHH.debug("△△△代替サーバ 検索終了 IpAddress:" + strIpAddress);
                }
                serverInfo.put(KEY_IP_ADDRESS, strIpAddress);
            }
        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }

        return serverInfo;
    }

    /**
     * <p>[概 要] アラーム設定より 管理サーバＩＤの取得を行う。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param alarmTimerManage アラームタイマ管理ＢＯ
     * @return Map 管理サーバＩＤ
     * @throws SQLException SEL例外
     */
    private Map getServerID(DBConnection conn, SComAlarmTimerManageBO alarmTimerManage) throws SQLException {

        Map rtn = null;
        // シンプルSQLのインスタンスです。
        SelectClause selClause = new SelectClause();

        // シンプルSQLのインスタンスです。
        WhereClause where = new WhereClause();

        // シンプルSQLのインスタンスです。
        HintClause hintClauseSel = new HintClause();
        hintClauseSel.setComment(HINT_SEL);

        // SELECT句
        selClause.setDistinct(true);
        selClause.column("A_SERVERM_ID");
        // WHERE句
        where.longColumn("A_ALMS_ID").equal(Long.parseLong(alarmTimerManage.getAlmsId()));

        List result = (List) SimpleSQLExecuter
            .select(conn, "E_ALM", selClause, where, hintClauseSel);

        if (result != null && result.size() > 0) {
            rtn = (Map) result.get(0);
        }
        return rtn;
    }

    /**
     * <p>[概 要] 管理サーバＩＤをキーにして、サーバ管理情報を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn コネクションオブジェクト
     * @param serverID 管理サーバＩＤ
     * @return Map 条件に一致したサーバEn
     * @throws SQLException DB操作失敗時
     */
    private Map getServer(DBConnection conn, String serverID) throws SQLException {

        Map rtn = null;
        // シンプルSQLのインスタンスです。
        SelectClause selClause = new SelectClause();

        // シンプルSQLのインスタンスです。
        WhereClause where = new WhereClause();

        // シンプルSQLのインスタンスです。
        HintClause hintClauseSel = new HintClause();
        hintClauseSel.setComment(HINT_SEL);

        // シンプルSQLのインスタンスです。
        OrderByClause ordClause = new OrderByClause();

        // SELECT句
        selClause.setDistinct(true);
        selClause.column("A_SERVERM_ID");
        selClause.column("A_IP_ADDRESS");
        selClause.column("A_SUB_ID");
        selClause.column("A_GEKIJIN_ID");
        selClause.column("A_SVR_JOTAI_FLG");
        // ORDER句
        ordClause.column("A_IP_ADDRESS");
        // WHERE句
        where.longColumn("A_SERVERM_ID").equal(Long.parseLong(serverID));

        List result = (List) SimpleSQLExecuter.select(conn, "E_SERVER",
                selClause, where, ordClause, hintClauseSel);

        if (result != null && result.size() > 0) {
            rtn = (Map) result.get(0);
        }
        return rtn;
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
     * <p>[概 要] 実行機能名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 実行機能名
     */
    public String getFunctionName() {
        return FUNCTION_NAME;
    }

    /**
     * <p>[概 要] 初期処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 初期処理実行に失敗した場合
     * @throws EscapeBusinessComponentException 初期処理実行に失敗した場合
     */
    protected void init(BusinessComponentContext context)
            throws BusinessComponentException, EscapeBusinessComponentException {
        if (MHH.isDebug()) {
            MHH.debug(getFunctionName() + " ###### 処理開始 #####");
            MHH.debug("req:" + context.get(ICsMessage.REQUEST_MESSAGE_KEY));
        }
    }

    /**
     * <p>[概 要] 入力チェックを行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 入力チェック実行に失敗した場合
     * @throws EscapeBusinessComponentException 入力チェック実行に失敗した場合
     */
    protected void validate(BusinessComponentContext context)
            throws BusinessComponentException, EscapeBusinessComponentException {
        if (MHH.isDebug()) {
            MHH.debug(getFunctionName() + " ###### 入力チェック #####");
        }
    }

    // CWK2-0092FC2 削除開始
//    /**
//     * <p>[概 要] 例外発生時の処理を実行します。</p>
//     * <p>[詳 細] 例外発生時の処理を行います。</p>
//     * <p>[備 考] CWK2-0092FC2 対応により削除。</p>
//     * @param context 共有オブジェクト格納オブジェクト
//     * @param e Exceptionから派生した例外
//     * @throws BusinessComponentException 例外発生時処理の実行に失敗した場合
//     * @throws EscapeBusinessComponentException 例外発生時処理の実行に失敗した場合
//     */
//    protected void doCatch(BusinessComponentContext context, Exception e)
//            throws BusinessComponentException, EscapeBusinessComponentException {
//        AbstractCsMessage req = (AbstractCsMessage) context.get(ICsMessage.REQUEST_MESSAGE_KEY);
//        ErrorLogHelper logHelper = new ErrorLogHelper();
//        logHelper.setExecutorName(FUNCTION_NAME);
//        logHelper.setUserId(req.getUserId());
//        logHelper.setException(e);
//        logHelper.writeLog();
//    }
    // CWK2-0092FC2 削除終了

    /**
     * <p>[概 要] 終了処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 終了処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 終了処理の実行に失敗した場合
     */
    protected void fin(BusinessComponentContext context)
            throws BusinessComponentException, EscapeBusinessComponentException {
        if (MHH.isDebug()) {
            MHH.debug("res:" + context.get(ICsMessage.RESPONSE_MESSAGE_KEY));
            MHH.debug(getFunctionName() + " ###### 処理終了 #####");
        }
    }
}

/*
 * $Log: TermAlarmSetupBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
