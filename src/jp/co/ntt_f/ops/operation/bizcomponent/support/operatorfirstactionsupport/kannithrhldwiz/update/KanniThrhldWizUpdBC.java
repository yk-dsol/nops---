package jp.co.ntt_f.ops.operation.bizcomponent.support.operatorfirstactionsupport.kannithrhldwiz.update;

import java.sql.SQLException;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.IDeleteDataAccessObject;
import jp.co.ntt_f.ops.base.util.db.IInsertDataAccessObject;
import jp.co.ntt_f.ops.base.util.db.ISelectDataAccessObject;
import jp.co.ntt_f.ops.base.util.db.IUpdateDataAccessObject;
import jp.co.ntt_f.ops.base.util.db.SelectClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
// CW32-0411 SI追加開始
import jp.co.ntt_f.ops.common.constants.KanninStsCdConstants;
// CW32-0411 SI追加終了
import jp.co.ntt_f.ops.common.constants.OracleErrCdConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.kannithrhldwiz.KanniThrhldWizReqBO;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.kannithrhldwiz.KanniThrhldWizResBO;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.regintmeasdisp.regintmeasdispoutsdconnect.RegIntMeasDispEndReqMsgBO;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.regintmeasdisp.regintmeasdispoutsdconnect.RegIntMeasEndReqBC;
import jp.co.ntt_f.ops.operation.bizcomponent.support.operatorfirstactionsupport.common.OpeFstActSptComLockReqResBO;
import jp.co.ntt_f.ops.operation.bizcomponent.support.operatorfirstactionsupport.common.OpeFstActSptComRecLockKanniThrhldDAO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 簡易しきい値追加・変更処理BCです。</p>
 * <p>[詳 細] BC呼出し。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2007/12/21 v3_2-35 新規</p>
 * <p>[履 歴] 2008/03/14 CW32-0372SI 修正</p>
 * <p>[履 歴] 2008/04/04 CW32-0411SI 修正</p>
 * <p>[履 歴] 2008/04/04 CW32-0416SI 修正</p>
 * <p>[履 歴] 2008/04/14 CW32-0372SI 修正（差戻対応）</p>
 * <p>Copyright(c) 2007,2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/12/21 平山 剛士 初版
 * @author 2008/03/14 平山 剛士 CW32-0372SI修正
 * @author 2008/04/04 平山 剛士 CW32-0411SI修正
 * @author 2008/04/04 平山 剛士 CW32-0416SI修正
 * @author 2008/04/14 平山 剛士 CW32-0372SI修正（差戻対応）
 */

public class KanniThrhldWizUpdBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: KanniThrhldWizUpdBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "簡易しきい値追加・変更処理";

    /**
     * プログラム名です。
     */
    private static final String PGNAME = "KanniThrhldWizUpdBC";

    /**
     * ORA-00001 「ORA-00001 一意制約：(XXXXXXX)に反しています。」のエラーコード値を示します。
     */
    public static final int ORA_00001 = 1;

    /**
     * SQLエラーメッセージIDです。
     */
    private static final String SQL_ERROR = "CZ00101";

    /**
     * 排他エラーメッセージIDです。
     */
    private static final String LOCK_ERROR = "CZ00120";

    /**
     * DB 障害オラクルエラーコード(リソース・ビジー)時のリトライ回数です。
     */
    private static final int RE_TRY_NUMBER_OF_TIMES = 3;

    /**
     * DB 障害オラクルエラーコード(リソース・ビジー)時のリトライまでの待機時間(ミリ秒)です。
     */
    private static final int RE_TRY_WAIT_TIME = 100;
    /**
     * 端末管理IDです。
     */
    private static final String TERMID = "300.300.300.300";

    /**
     * 管理しきい値管理IDフォーマット用です。
     */
    private static final String ZERO_FORMAT = "0000000000000000";

    /**
     * 画面IDです。
     */
    private static final String GAMEN_ID = "M020200";

    /**
     * 送信元機能IDです。
     */
    private static final String SEND_FUNCTION_ID = "M0101";

    /**
     * ヒント句 (SELECT) です。
     */
    private static final String HINT_SEL = DBUtil.createSelHintComment(PGNAME);

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(KanniThrhldWizUpdBC.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public KanniThrhldWizUpdBC(BusinessComponentContext context) {
        super(context);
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

        // 簡易しきい値ウィザード要求BO
        KanniThrhldWizReqBO req = null;
        // 簡易しきい値ウィザード結果BO
        KanniThrhldWizResBO res = null;

        try {

            //電文からリクエストBOを取得
            req = (KanniThrhldWizReqBO)context.get(ICsMessage.REQUEST_MESSAGE_KEY);
            res = new KanniThrhldWizResBO();
            // 処理結果に9（異常）をデフォルト設定する
            res.setReqSbt(req.getReqSbt());
            res.setChkSbt(req.getChkSbt());
            res.setProcResult(KanniThrhldWizResBO.PROCRESULT_ERR);
            res.setProcessResult(ProcessResultConstants.ERROR);
            // CW32-0411 SI修正開始
            // 簡易しきい値ステータスCDの値に0（初期値）を設定する
            res.getResultEnData().setKanninStsCd(KanninStsCdConstants.NORMAL);
            // CW32-0411 SI修正終了

            //起動元種別の値が1、または3（新規追加）の場合
            if (req.getStartUpSbt()
                == KanniThrhldWizReqBO.STARTUPSBT_OPERATOR_FIRSTACTION_ADD
                || req.getStartUpSbt() == KanniThrhldWizReqBO.STARTUPSBT_REGINTMEASDISP_ADD) {
                //簡易しきい値追加BC
                // CW32-0416 SI修正開始
                // res = kanniThrhldWizEntry(context, req);
                kanniThrhldWizEntry(context, req, res);
                // CW32-0416 SI修正終了

            //起動元種別の値が2（変更）の場合
            } else if (req.getStartUpSbt() == KanniThrhldWizReqBO.STARTUPSBT_OPERATOR_FIRSTACTION_CHANGE) {
                //簡易しきい値変更BC
                // CW32-0416 SI修正開始
                // res = kanniThrhldWizUpd(context, req);
                kanniThrhldWizUpd(context, req, res);
                // CW32-0416 SI修正終了


            //起動元種別の値が4（再設定）の場合
            } else if (req.getStartUpSbt() == KanniThrhldWizReqBO.STARTUPSBT_ALARM_NOTICE_RESETUP) {
                //簡易しきい値再設定BC
                // CW32-0416 SI修正開始
                // res = kanniThrhldWizReSetupt(context, req);
                kanniThrhldWizReSetupt(context, req, res);
                // CW32-0416 SI修正終了
            }

        } catch (SQLException sqle) {
            // 一意制約エラー
            if (sqle.getErrorCode() == ORA_00001) {
                res.setProcResult(KanniThrhldWizResBO.PROCRESULT_REPEATCHKERR);
                res.setProcessResult(ProcessResultConstants.NORMAL);
            } else if (sqle.getErrorCode() == OracleErrCdConstants.ORA_00054) {
                // エラー電文
                res.setDialogMessageId(LOCK_ERROR);
                res.setDialogMessage(MessageHandlerUtil.getMessage(LOCK_ERROR));
            } else {
                // エラー電文
                res.setDialogMessageId(SQL_ERROR);
                res.setDialogMessage(MessageHandlerUtil.getMessage(SQL_ERROR,
                        new String[] {String.valueOf(sqle.getErrorCode())}));
            }
            throw new EscapeBusinessComponentException();
        } catch (Exception e) {
            throw new BusinessComponentException(e.getMessage(), e);
        } finally {
            context.put(ICsMessage.REQUEST_MESSAGE_KEY, req);
            context.put(ICsMessage.RESPONSE_MESSAGE_KEY, res);
        }
    }

    /**
     * <p>[概 要] 簡易しきい値追加処理</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param req 要求パラメータ
     * @param res 結果パラメータ
     * @throws SQLException DBアクセスエラー
     * @throws BusinessComponentException 終了処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 終了処理の実行に失敗した場合
     */
    // CW32-0416 SI修正開始
    // protected KanniThrhldWizResBO kanniThrhldWizUpd(BusinessComponentContext context, KanniThrhldWizReqBO req)
    // throws SQLException, BusinessComponentException, EscapeBusinessComponentException {
    protected void kanniThrhldWizEntry(BusinessComponentContext context,
                                        KanniThrhldWizReqBO req, KanniThrhldWizResBO res)
    throws SQLException, BusinessComponentException, EscapeBusinessComponentException {
    // CW32-0416 SI修正終了

        // 追加件数
        int count = 0;
        // DAOインターフェイスの定義
        IInsertDataAccessObject daoInsert = null;    // 追加用
        // 優先順位最大値+1取得
        SelectClause selClause = new SelectClause();
        HintClause hintClauseSel = new HintClause();
        // 定間隔計測要求フラグに9（初期値（異常））を設定する
        int stflg = 9;

        //コネクションの取得をします。
        DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

        // 簡易しきい値管理IDの取得(SimpleSQL)
        //ヒント句です。
        hintClauseSel.setComment(HINT_SEL);
        //SELECT文の項目です。
        selClause.column(" A_KANNI_SHIKII_ID_SEQ.NEXTVAL AS A_KANNI_SHIKII_ID_MAX");
        //検索を開始
        Iterator it = SimpleSQLExecuter.select(conn, "DUAL",
            selClause, hintClauseSel).iterator();
        List resultList = new ArrayList();
        while (it.hasNext()) {
          resultList.add(((HashMap)it.next()).get("A_KANNI_SHIKII_ID_MAX"));
        }

        // 簡易しきい値管理IDをリクエスト電文に設定
        req.getKeyEnData().setKanniShikiiId(Long.parseLong(resultList.get(0).toString()));

        // 簡易しきい値追加DAO呼出し
        daoInsert = new KanniThrhldWizInsertDAO(req.getUserId());
        count = daoInsert.insert(conn, req);

        // 登録が成功した場合、定間隔要求フラグに0（定間隔計測要求実施予定）を設定する
        if (count > 0) {
            stflg = 0;
        } else {
            stflg = 1;
        }
        // 定間隔要求フラグが0の場合、定間隔管理ID取得処理＆定間隔開始処理の呼出し
        if (stflg == 0) {
            IBusinessComponent idGetBC = new KanniThrhldWizRegIntMeasBC(context);
            idGetBC.action();
            // CW32-0411 SI修正開始
            // 定間隔開始処理結果の簡易しきい値ステータス設定
            KanniThrhldWizResBO idGetRes = (KanniThrhldWizResBO)context.get(ICsMessage.RESPONSE_MESSAGE_KEY);
            res.getResultEnData().setKanninStsCd(idGetRes.getResultEnData().getKanninStsCd());
            // CW32-0411 SI修正終了
        }

        // 結果正常
        res.setProcResult(KanniThrhldWizResBO.PROCRESULT_OK);
        res.setProcessResult(ProcessResultConstants.NORMAL);
        // 簡易しきい値管理ID
        res.getResultEnData().setKanniShikiiId(req.getKeyEnData().getKanniShikiiId());

        // CW32-0416 SI修正開始
        // return res;
        // CW32-0416 SI修正終了
    }

    /**
     * <p>[概 要] 簡易しきい値変更処理</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param req 要求パラメータ
     * @param res 結果パラメータ
     * @throws SQLException DBアクセスエラー
     * @throws BusinessComponentException 終了処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 終了処理の実行に失敗した場合
     */
    // CW32-0416 SI修正開始
    // protected KanniThrhldWizResBO kanniThrhldWizUpd(BusinessComponentContext context, KanniThrhldWizReqBO req)
    // throws SQLException, BusinessComponentException, EscapeBusinessComponentException {
    protected void kanniThrhldWizUpd(BusinessComponentContext context,
                                               KanniThrhldWizReqBO req, KanniThrhldWizResBO res)
    throws SQLException, BusinessComponentException, EscapeBusinessComponentException {
    // CW32-0416 SI修正終了

        // 更新件数
        int count = 0;
        // DAOインターフェイスの定義
        IInsertDataAccessObject daoInsert = null;    // 追加用
        IUpdateDataAccessObject daoUpdate = null;    // 更新用
        // CW32-0416 SI修正開始
        SelectClause selClause = new SelectClause();
        HintClause hintClauseSel = new HintClause();
        // CW32-0416 SI修正終了
        // 定間隔計測要求フラグに9（初期値（異常））を設定する
        int stflg = 9;

        //コネクションの取得をします。
        DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

        // 更新対象のレコードロックを行う
        // ロックリクエストに簡易しきい値管理IDを設定
        OpeFstActSptComLockReqResBO lockReq = new OpeFstActSptComLockReqResBO(req);
        lockReq.setLockId(req.getKeyEnData().getKanniShikiiId());

        // 簡易しきい値レコードロックDAO
        ISelectDataAccessObject lockDao = new OpeFstActSptComRecLockKanniThrhldDAO(lockReq.getUserId());
        List result = null;

        // 簡易しきい値管理IDレコードロック
        for (int i = 0; i < RE_TRY_NUMBER_OF_TIMES; i++) {
            try {
                // ロック実行
                result = (List) lockDao.select(conn, lockReq);
                // ロック成功の場合
                break;
            } catch (SQLException sqle) {
                if (sqle.getErrorCode() == OracleErrCdConstants.ORA_00054) {
                    if (i == (RE_TRY_NUMBER_OF_TIMES - 1)) {
                        throw sqle;
                    }
                    try {
                        // リソース・ビジーの場合に指定ミリ秒待機させる
                        Thread.sleep(RE_TRY_WAIT_TIME);
                    } catch (InterruptedException ie) {
                        // 何もしない
                    }
                } else {
                    // リソース・ビジー以外は例外スローを行なう
                    throw sqle;
                }
            }
        }

        // ロック０件の場合
        if (result.size() <= 0) {

            // CW32-0416 SI修正開始
            // 簡易しきい値管理IDの取得(SimpleSQL)
            //ヒント句です。
            hintClauseSel.setComment(HINT_SEL);
            //SELECT文の項目です。
            selClause.column(" A_KANNI_SHIKII_ID_SEQ.NEXTVAL AS A_KANNI_SHIKII_ID_MAX");
            //検索を開始
            Iterator it = SimpleSQLExecuter.select(conn, "DUAL",
                selClause, hintClauseSel).iterator();
            List resultList = new ArrayList();
            while (it.hasNext()) {
              resultList.add(((HashMap)it.next()).get("A_KANNI_SHIKII_ID_MAX"));
            }

            // 簡易しきい値管理IDをリクエスト電文に設定
            req.getKeyEnData().setKanniShikiiId(Long.parseLong(resultList.get(0).toString()));
            // CW32-0416 SI修正終了

            // 簡易しきい値追加DAO呼出し
            daoInsert = new KanniThrhldWizInsertDAO(req.getUserId());
            count = daoInsert.insert(conn, req);
            // 登録が成功した場合、定間隔要求フラグに0（定間隔計測要求実施予定）を設定する
            if (count > 0) {
                stflg = 0;
            } else {
                // 処理結果に2（重複チェックエラー）を設定する
                res.setProcResult(KanniThrhldWizResBO.PROCRESULT_REPEATCHKERR);
                res.setProcessResult(ProcessResultConstants.NORMAL);
                // CW32-0416 SI修正開始
                //return res;
                // CW32-0416 SI修正終了
                return;
            }
        // ロックが正常に終了した場合
        } else {
            // W32-0416 SI修正開始
            // ロックで取得した値を、要求BOの簡易しきい値ステータスCDを設定
            OpeFstActSptComLockReqResBO record = new OpeFstActSptComLockReqResBO();
            record = (OpeFstActSptComLockReqResBO) result.get(0);
            req.getKeyEnData().setKanninStsCd((int)record.getLockId());
            // W32-0416 SI修正終了

            // 簡易しきい値変更DAO呼出し
            daoUpdate = new KanniThrhldWizUpdateDAO(req.getUserId());
            count = daoUpdate.update(conn, req);
            // 更新が成功した場合
            if (count > 0) {
                // W32-0416 SI修正開始
//              // 簡易しきい値ステータスコードの取得(SimpleSQL)
//              SelectClause selClause = new SelectClause();
//              HintClause hintClauseSel = new HintClause();
//              WhereClause whereClause = new WhereClause();
//              //ヒント句です。
//              hintClauseSel.setAccessPath("INDEX(E_KANNI_THRHLD E_KANNI_THRHLD_P)");
//              hintClauseSel.setComment(DBUtil.createSelHintComment(PGNAME));
//
//              //SELECT文の項目です。
//              selClause.column(" A_KANNIN_STS_CD");
//              whereClause.longColumn("A_KANNI_SHIKII_ID").equal(req.getKeyEnData().getKanniShikiiId());
//
//              //検索を開始(where句ありのselect指定)
//              Iterator it = SimpleSQLExecuter.select(conn, "E_KANNI_THRHLD",
//                  selClause, whereClause, hintClauseSel).iterator();
//              List resultList = new ArrayList();
//              while (it.hasNext()) {
//                resultList.add(((HashMap)it.next()).get("A_KANNIN_STS_CD"));
//              }
//              int kanninStsCd = Integer.parseInt(resultList.get(0).toString());
//              // 簡易しきい値ステータスコードの値が8以上の場合
//              if (kanninStsCd >= 8) {
                // 更新前の簡易しきい値ステータスコードの値が8以上の場合
                if (req.getKeyEnData().getKanninStsCd() >= KanninStsCdConstants.REGINT_MEAS_ERR_SYSTEM_TRBL) {
                    // W32-0416 SI修正終了
                    // 定間隔要求フラグに0を設定する
                   stflg = 0;
                }
            }
        }

        // 定間隔要求フラグが0の場合、定間隔管理ID取得処理＆定間隔開始処理の呼出し
        if (stflg == 0) {
            IBusinessComponent idGetBC = new KanniThrhldWizRegIntMeasBC(context);
            idGetBC.action();
            // CW32-0411 SI修正開始
            // 定間隔開始処理結果の簡易しきい値ステータス設定
            KanniThrhldWizResBO idGetRes = (KanniThrhldWizResBO)context.get(ICsMessage.RESPONSE_MESSAGE_KEY);
            res.getResultEnData().setKanninStsCd(idGetRes.getResultEnData().getKanninStsCd());
            // CW32-0411 SI修正終了
        }

        // 結果正常
        res.setProcResult(KanniThrhldWizResBO.PROCRESULT_OK);
        res.setProcessResult(ProcessResultConstants.NORMAL);
        // 簡易しきい値管理ID
        res.getResultEnData().setKanniShikiiId(req.getKeyEnData().getKanniShikiiId());

        // CW32-0416 SI修正開始
        // return res;
        // CW32-0416 SI修正終了
    }

    /**
     * <p>[概 要] 簡易しきい値再設定処理</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param req 要求パラメータ
     * @param res 結果パラメータ
     * @throws SQLException DBアクセスエラー
     * @throws BusinessComponentException 終了処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 終了処理の実行に失敗した場合
     * @throws InterruptedException インターバル制御に失敗した場合
     */
    // CW32-0416 SI修正開始
    // protected KanniThrhldWizResBO kanniThrhldWizReSetupt(BusinessComponentContext context, KanniThrhldWizReqBO req)
    // throws SQLException, BusinessComponentException, EscapeBusinessComponentException, InterruptedException {
    // CW32-0416 SI修正終了
    protected void kanniThrhldWizReSetupt(BusinessComponentContext context,
                                                           KanniThrhldWizReqBO req, KanniThrhldWizResBO res)
    throws SQLException, BusinessComponentException, EscapeBusinessComponentException, InterruptedException {

        // 削除フラグ
        int delFlg = 0;
        int countDel = 0;
        int count = 0;
        // DAOインターフェイスの定義
        IInsertDataAccessObject daoInsert = null;    // 追加用
        IDeleteDataAccessObject daoDelete = null;    // 削除用
        // CW32-0416 SI修正開始
        // 定間隔計測要求フラグに9（初期値（異常））を設定する
        // int keisokuFlg = 9;
        // CW32-0416 SI修正終了

        // CW32-0372 SI追加開始
        // 古い簡易しきい値管理IDをWORKエリアにバックアップする（定間隔計測終了にて使用）
        long oldKanniShikiiId = req.getKeyEnData().getKanniShikiiId();
        // CW32-0372 SI追加終了

        //コネクションの取得をします。
        DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

        // 更新対象のレコードロックを行う
        // ロックリクエストに簡易しきい値管理IDを設定
        OpeFstActSptComLockReqResBO lockReq = new OpeFstActSptComLockReqResBO(req);
        lockReq.setLockId(req.getKeyEnData().getKanniShikiiId());

        // 簡易しきい値レコードロックDAO
        ISelectDataAccessObject lockDao = new OpeFstActSptComRecLockKanniThrhldDAO(lockReq.getUserId());
        List result = null;

        // 簡易しきい値管理IDレコードロック
        for (int i = 0; i < RE_TRY_NUMBER_OF_TIMES; i++) {
            try {
                // ロック実行
                result = (List) lockDao.select(conn, lockReq);
                // ロック成功の場合
                break;
            } catch (SQLException sqle) {
                if (sqle.getErrorCode() == OracleErrCdConstants.ORA_00054) {
                    if (i == (RE_TRY_NUMBER_OF_TIMES - 1)) {
                        throw sqle;
                    }
                    try {
                        // リソース・ビジーの場合に指定ミリ秒待機させる
                        Thread.sleep(RE_TRY_WAIT_TIME);
                    } catch (InterruptedException ie) {
                        // 何もしない
                    }
                } else {
                    // リソース・ビジー以外は例外スローを行なう
                    throw sqle;
                }
            }
        }

        // ロック０件の場合
        if (result.size() <= 0) {
            delFlg = 0;

        // ロックが正常に終了した場合
        } else {
            delFlg = 1;
        }

        // 再設定元のレコード削除処理
        if (delFlg == 1) {
            // 簡易しきい値削除DAO呼出し
            daoDelete = new KanniThrhldWizDeleteDAO(req.getUserId());
            countDel = daoDelete.delete(conn, req);
        }
        // CW32-0372 SI（差戻対応）削除開始
        // if (countDel > 0) {
        // CW32-0372 SI（差戻対応）削除終了
            // 簡易しきい値管理IDを新規に払い出した後、追加処理を行う
            // CW32-0372 SI追加開始
            // 簡易しきい値管理IDの取得(SimpleSQL)
            SelectClause selClause = new SelectClause();
            HintClause hintClauseSel = new HintClause();
            //ヒント句です。
            hintClauseSel.setComment(HINT_SEL);
            //SELECT文の項目です。
            selClause.column(" A_KANNI_SHIKII_ID_SEQ.NEXTVAL AS A_KANNI_SHIKII_ID_MAX");
            //検索を開始
            Iterator it = SimpleSQLExecuter.select(conn, "DUAL",
                selClause, hintClauseSel).iterator();
            List resultList = new ArrayList();
            while (it.hasNext()) {
                resultList.add(((HashMap)it.next()).get("A_KANNI_SHIKII_ID_MAX"));
            }

            // 簡易しきい値管理IDをリクエスト電文に設定
            req.getKeyEnData().setKanniShikiiId(Long.parseLong(resultList.get(0).toString()));
            // CW32-0372 SI追加終了

            // 簡易しきい値の追加
            // 簡易しきい値追加DAO呼出し
            daoInsert = new KanniThrhldWizInsertDAO(req.getUserId());
            count = daoInsert.insert(conn, req);

        // CW32-0372 SI（差戻対応）削除開始
        // }
        // CW32-0372 SI（差戻対応）削除終了

        // 正常に終了した場合、定間隔計測要求フラグに0を設定する
        // CW32-0416 SI修正開始
        //keisokuFlg = 0;
        // CW32-0416 SI修正終了

        // 削除レコード有の場合、定間隔終了要求を行う
        if (countDel > 0) {

            // 定間隔計測終了要求パラメータ
            RegIntMeasDispEndReqMsgBO endReqBO = new RegIntMeasDispEndReqMsgBO();
            // クライアントID
            endReqBO.setClientId(req.getClientId());
            // 電文ＩＤ
            endReqBO.setMessageId(req.getMessageId());
            // 東西OPC識別CD
            endReqBO.setOpcSbtCd(req.getSelectOpcSbtCd());
            // ユーザID
            endReqBO.setUserId(null);
            // 個人ユーザID
            endReqBO.setPersonalUserId(null);
            // 個人氏名（漢字）
            endReqBO.setPersonalUserName(null);
            // 会社
            endReqBO.setCompanyNm(null);
            // 部署
            endReqBO.setBusyoNm(null);
            // 端末管理ID
            endReqBO.setTermId(TERMID);
            // ユーザ区分コード
            endReqBO.setUserKbnCd(11);
            // 送信元機能ID
            endReqBO.setSenderFunctionId(SEND_FUNCTION_ID);
            // 送信元機能名
            endReqBO.setSenderFunctionName(FUNCTION_NAME);
            // 送信元IPアドレス
            endReqBO.setSenderIpAddress(req.getSenderIpAddress());
            // 処理結果
            endReqBO.setProcessResult(null);
            // メッセージID
            endReqBO.setDialogMessageId(null);
            // メッセージ
            endReqBO.setDialogMessage(null);
            // 発生時刻 AbstractCsMessageコンストラクタで設定
            // ログトレースキー
            endReqBO.setLogTraceKey(req.getLogTraceKey());
            // セッションID
            endReqBO.setSessionId(null);
            // 画面ID
            DecimalFormat format = new DecimalFormat(ZERO_FORMAT);
            String strKanniId = format.format(oldKanniShikiiId);
            endReqBO.setGamenId(GAMEN_ID + strKanniId.substring(strKanniId.length() - 6));
            // 保守Web識別フラグ
            endReqBO.setHwebFlg(0);

            // パラメーター格納
            context.put(RegIntMeasDispEndReqMsgBO.PARAM_KEY, endReqBO);
            // 定間隔計測停止を呼出す
            RegIntMeasEndReqBC endReqBC = new RegIntMeasEndReqBC(context);
            endReqBC.action();
        }

        // レコード追加が正常に行われた場合、定間隔計測開始処理を行う
        // if (keisokuFlg == 0) {
        // CW32-0416 SI修正開始
        if (count > 0) {
        // CW32-0416 SI修正終了
            IBusinessComponent idGetBC = new KanniThrhldWizRegIntMeasBC(context);
            idGetBC.action();
            // CW32-0411 SI修正開始
            // 定間隔開始処理結果の簡易しきい値ステータス設定
            KanniThrhldWizResBO idGetRes = (KanniThrhldWizResBO)context.get(ICsMessage.RESPONSE_MESSAGE_KEY);
            res.getResultEnData().setKanninStsCd(idGetRes.getResultEnData().getKanninStsCd());
            // CW32-0411 SI修正終了
        }

        // 結果正常
        res.setProcResult(KanniThrhldWizResBO.PROCRESULT_OK);
        res.setProcessResult(ProcessResultConstants.NORMAL);
        // 簡易しきい値管理ID
        res.getResultEnData().setKanniShikiiId(req.getKeyEnData().getKanniShikiiId());

        // CW32-0416 SI修正開始
        // return res;
        // CW32-0416 SI修正終了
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
 * $Log: KanniThrhldWizUpdBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
