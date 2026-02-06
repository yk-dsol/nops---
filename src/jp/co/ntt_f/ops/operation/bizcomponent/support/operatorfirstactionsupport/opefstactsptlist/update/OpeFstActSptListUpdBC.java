package jp.co.ntt_f.ops.operation.bizcomponent.support.operatorfirstactionsupport.opefstactsptlist.update;

import java.math.BigDecimal;
import java.sql.SQLException;
// CWIII-1489 追加行
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.ISelectDataAccessObject;
import jp.co.ntt_f.ops.base.util.db.InsertClause;
// CWIII-1489 追加行
import jp.co.ntt_f.ops.base.util.db.OrderByClause;
import jp.co.ntt_f.ops.base.util.db.SelectClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.UpdateClause;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.OracleErrCdConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.common.OpeFstActSptComKeihouNaiyoListBO;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.opefstactsptlist.OpeFstActSptListUpdReqBO;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.opefstactsptlist.OpeFstActSptListUpdResBO;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.opefstactsptlist.OpeFstActSptListSrchReqBO;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.opefstactsptlist.OpeFstActSptListNoticeInfoJokenListBO;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.ntt_f.ops.operation.bizcomponent.support.operatorfirstactionsupport.common.OpeFstActSptComLockReqResBO;
import jp.co.ntt_f.ops.operation.bizcomponent.support.operatorfirstactionsupport.common.OpeFstActSptComRecLockSyalmDAO;
import jp.co.ntt_f.ops.operation.bizcomponent.support.operatorfirstactionsupport.common.OpeFstActSptComRecLockTaioubunruiMeiDAO;
import jp.co.ntt_f.ops.operation.bizcomponent.support.operatorfirstactionsupport.common.OpeFstActSptComTblLockSyalmDAO;
import jp.co.ntt_f.ops.operation.bizcomponent.support.operatorfirstactionsupport.common.OpeFstActSptComTblLockTaioubunruiMeiDAO;
import jp.co.ntt_f.ops.operation.bizcomponent.support.operatorfirstactionsupport.opefstactsptlist.search.OpeFstActSptListSrchNoticeInfoJokenListDAO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] オペレータ初動サポート一覧作成、更新処理です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE8, Raspberry1.4.1, WebLogic 12.2.1</p>
 * <p>[履 歴] 2008/01/11 v3_2-35 新規<br>
 *            2020/08/18 CWIII-1489 対応</p>
 * <p>Copyright(c) 2008,2020 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2008/01/11 富永　賢士 初版
 * @author 2020/08/18 鈴木 蒼也 CWIII-1489 対応
 */
public class OpeFstActSptListUpdBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: OpeFstActSptListUpdBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "オペレータ初動サポート一覧更新BC";

    /**
     * プログラム名です。
     */
    private static final String PROGRAM_NAME = "OpeFstActSptListUpdBC";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
            .getMessageHandlingHelper(OpeFstActSptListUpdBC.class);

    /**
     * SQLエラーメッセージIDです。
     */
    private static final String SQL_ERROR = "CZ00101";

    /**
     * 排他エラーメッセージIDです。
     */
    private static final String LOCK_ERROR = "CZ00120";

    /**
     * 該当データなしメッセージ ID です。
     */
    private static final String EXIST_ERROR = "CZ00121";

    /**
     * アラーム設定条件重複メッセージ ID です。
     */
    private static final String REPEAT_SYSALMSETJO_ERROR = "CM03001";

    /**
     * DB 障害オラクルエラーコード(リソース・ビジー)時のリトライ回数です。
     */
    private static final int RE_TRY_NUMBER_OF_TIMES = 3;

    /**
     * DB 障害オラクルエラーコード(リソース・ビジー)時のリトライまでの待機時間(ミリ秒)です。
     */
    private static final int RE_TRY_WAIT_TIME = 100;

    // CWIII-1489 追加開始
    /**
     * 現用サイトの対応分類CDの初期値です。
     */
    private static final int GENYOU_DEFAULT_TAIOUBUNRUI_CD = 11;
    
    /**
     * 予備サイトの対応分類CDの初期値です。
     */
    private static final int YOBI_DEFAULT_TAIOUBUNRUI_CD = 12;
    
    /**
     * 対応分類CDの最大値です。
     */
    private static final int MAX_TAIOUBUNRUI_CD = 9999;
    // CWIII-1489 追加終了


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public OpeFstActSptListUpdBC(BusinessComponentContext context) {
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

        // リクエストBO
        OpeFstActSptListUpdReqBO req = null;
        // レスポンスBO
        OpeFstActSptListUpdResBO res = null;

        try {
            //コネクションの取得をします。
            DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);
            //電文からリクエストBOを取得
            req = (OpeFstActSptListUpdReqBO) context.get(ICsMessage.REQUEST_MESSAGE_KEY);
            res = new OpeFstActSptListUpdResBO(req);
            // 結果異常に設定
            res.setReqSbt(req.getReqSbt());
            res.setProcSbt(req.getProcSbt());
            res.setProcResult(OpeFstActSptListUpdResBO.PROCRESULT_ERR);
            res.setProcessResult(ProcessResultConstants.ERROR);

            // リクエストBOから要求種別、処理種別を取得
            int reqSbt  = req.getReqSbt();
            int procSbt = req.getProcSbt();

            // 要求種別が対応分類の場合
            if (reqSbt == OpeFstActSptListUpdReqBO.REQSBT_TAIOUBUNRUI) {
                // 処理種別が追加の場合
                if (procSbt == OpeFstActSptListUpdReqBO.PROCSBT_ADD) {
                     // 対応分類追加BC
                    res = entryTaiou(conn, req);
                // 処理種別が変更の場合
                } else if (procSbt == OpeFstActSptListUpdReqBO.PROCSBT_CHG) {
                       // 対応分類変更BC
                    res = updTaiou(conn, req);
                }
              // 要求種別がアラームの場合
            } else if (reqSbt == OpeFstActSptListUpdReqBO.REQSBT_SYSALM) {
                // 処理種別が追加の場合
                if (procSbt == OpeFstActSptListUpdReqBO.PROCSBT_ADD) {
                    // アラーム追加BC
                    res = entryNotice(conn, req);
                   // 処理種別が変更の場合
                } else if (procSbt == OpeFstActSptListUpdReqBO.PROCSBT_CHG) {
                    // アラーム更新BC
                    res = updNotice(conn, req);
                }
            }

        } catch (SQLException sqle) {
            // 競合発生の場合
            if (sqle.getErrorCode() == OracleErrCdConstants.ORA_00054) {
                // エラー電文
                res.setDialogMessageId(LOCK_ERROR);
                res.setDialogMessage(MessageHandlerUtil.getMessage(LOCK_ERROR));
                res.setProcResult(OpeFstActSptListUpdResBO.PROCRESULT_ERR);
                res.setProcessResult(ProcessResultConstants.ERROR);
            } else {
                // エラー電文
                res.setDialogMessageId(SQL_ERROR);
                res.setDialogMessage(MessageHandlerUtil.getMessage(SQL_ERROR,
                        new String[] {String.valueOf(sqle.getErrorCode())}));
                res.setProcResult(OpeFstActSptListUpdResBO.PROCRESULT_ERR);
                res.setProcessResult(ProcessResultConstants.ERROR);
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
     * <p>[概 要] 対応分類追加処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param req 要求パラメータ
     * @return res 結果パラメータ
     * @throws SQLException DBアクセスエラー
     * @throws BusinessComponentException 終了処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 終了処理の実行に失敗した場合
     */
    protected OpeFstActSptListUpdResBO entryTaiou(DBConnection conn, OpeFstActSptListUpdReqBO req)
            throws SQLException, BusinessComponentException, EscapeBusinessComponentException {

        OpeFstActSptListUpdResBO res = new OpeFstActSptListUpdResBO(req);
        // 結果設定
        res.setReqSbt(req.getReqSbt());
        res.setProcSbt(req.getProcSbt());
        res.setProcResult(OpeFstActSptListUpdResBO.PROCRESULT_ERR);
        res.setProcessResult(ProcessResultConstants.ERROR);

        // 対応分類名称表ロックDAO
        ISelectDataAccessObject lockDao = new OpeFstActSptComTblLockTaioubunruiMeiDAO(req.getUserId());

        // 対応分類名称表ロック
        for (int i = 0; i < RE_TRY_NUMBER_OF_TIMES; i++) {
            try {
                // ロック実行
                lockDao.select(conn, null);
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

        // 優先順位最大値+1
        SelectClause selClause = new SelectClause();
        HintClause hintClauseSel = new HintClause();

        hintClauseSel.setAccessPath("");
        hintClauseSel.setComment(DBUtil.createSelHintComment(PROGRAM_NAME));

        selClause.column("NVL(MAX(A_TAIOUBUNRUI_YUSEN), 0) + 1 AS TAIOUBUNRUI_YUSEN_MAX");
        List ret = null;
        ret = (List) SimpleSQLExecuter.select(conn, "E_TAIOUBUNRUI_MEI", selClause, hintClauseSel);
        // NVLで1or優先順位MAX+1が返ってくるため０件はありえない
        HashMap hashYusenmax = (HashMap) ret.get(0);
        int yusenMax = Integer.parseInt(hashYusenmax.get("TAIOUBUNRUI_YUSEN_MAX").toString());

        // 対応分類CD払い出し
        selClause.clear();
        selClause.column("A_TAIOUBUNRUI_CD_ID_SEQ.NEXTVAL AS TAIOUBUNRUI_CD_NEXT");
        ret = (List) SimpleSQLExecuter.select(conn, "DUAL", selClause, hintClauseSel);
        // SEQの払い出しで０件はありえない
        HashMap hashCd = (HashMap) ret.get(0);
        int taiouCdNext = Integer.parseInt(hashCd.get("TAIOUBUNRUI_CD_NEXT").toString());
        
        // CWIII-1489 追加開始
        OrderByClause orderByClause = new OrderByClause();
        selClause.clear();
        selClause.column("A_TAIOUBUNRUI_CD");
        orderByClause.column("A_TAIOUBUNRUI_CD");
        ret = null;
        
        // 対応分類CD一覧を取得
        ret = (List) SimpleSQLExecuter.select(conn, "E_TAIOUBUNRUI_MEI", selClause, orderByClause, hintClauseSel);
        List<Integer> taiouBunruiCdList = new ArrayList<Integer>();
        
        for(int i = 0;i < ret.size();i++) {
            HashMap hashTaiouBunruiCd = (HashMap) ret.get(i);
            taiouBunruiCdList.add(Integer.parseInt(hashTaiouBunruiCd.get("A_TAIOUBUNRUI_CD").toString()));
        }
        
        // 対応分類CD一覧と払い出したシーケンス値が重複していないか確認
        if(taiouBunruiCdList.contains(taiouCdNext)) {
            // 現在のシーケンス値
            int curSequence = 0;
            
            if(taiouCdNext % 2 == 1) {
                // 取得したシーケンス番号が奇数の場合現用と判断し
                // 対応分類CDの初期値を11に設定する
                curSequence = GENYOU_DEFAULT_TAIOUBUNRUI_CD;
            }else {
                // 取得したシーケンス番号が奇数の場合予備と判断し
                // 対応分類CDの初期値を12に設定する
                curSequence = YOBI_DEFAULT_TAIOUBUNRUI_CD;
            }
            
            // 対応分類CDの空き番が見つかるまでループ
            // 見つからなかった場合はエラーメッセージを設定する
            while(true) {
                
                if(curSequence > MAX_TAIOUBUNRUI_CD) {
                    // 一意制約違反のSQLExceptionを作成
                    throw new SQLException("", "", OracleErrCdConstants.ORA_00001);
                }
                
                if(!taiouBunruiCdList.contains(curSequence)) {
                    // 登録する対応分類CDに空き番の対応分類CDを設定
                    taiouCdNext = curSequence;
                    break;
                }
                
                curSequence += 2;
                
            }
            
        }
        // CWIII-1489 追加終了
        
        // 優先順位最大値+1,対応分類CDを設定
        req.getTaioubunruiData().setTaioubunruiCd(taiouCdNext);
        req.getTaioubunruiData().setTaioubunruiYusen(yusenMax);

        // 対応分類追加(INSERT)
        HintClause hintClauseIns = new HintClause();
        InsertClause insertClause = new InsertClause();

        hintClauseIns.setAccessPath("");
        hintClauseIns.setComment(DBUtil.createInsHintComment(PROGRAM_NAME));
        insertClause.intColumn("A_TAIOUBUNRUI_CD").setValue(taiouCdNext);
        insertClause.stringColumn("A_TAIOUBUNRUI_NM").setValue(req.getTaioubunruiData().getTaioubunruiNm());
        insertClause.intColumn("A_TAIOUBUNRUI_YUSEN").setValue(yusenMax);
        insertClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();
        insertClause.stringColumn("A_REC_UPDATE_ID").setValue(req.getUserId());
        SimpleSQLExecuter.insert(conn, "E_TAIOUBUNRUI_MEI", insertClause, hintClauseIns);

        // 登録結果正常
        res.setTaioubunruiData(req.getTaioubunruiData());
        res.setProcessResult(ProcessResultConstants.NORMAL);
        res.setProcResult(OpeFstActSptListUpdResBO.PROCRESULT_OK);

        return res;
    }

    /**
     * <p>[概 要] 対応分類更新処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param req 要求パラメータ
     * @return res 結果パラメータ
     * @throws SQLException DBアクセスエラー
     * @throws BusinessComponentException 終了処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 終了処理の実行に失敗した場合
     */
    protected OpeFstActSptListUpdResBO updTaiou(DBConnection conn, OpeFstActSptListUpdReqBO req)
            throws SQLException, BusinessComponentException, EscapeBusinessComponentException {

        OpeFstActSptListUpdResBO res = new OpeFstActSptListUpdResBO(req);
        // 結果設定
        res.setReqSbt(req.getReqSbt());
        res.setProcSbt(req.getProcSbt());
        res.setProcResult(OpeFstActSptListUpdResBO.PROCRESULT_ERR);
        res.setProcessResult(ProcessResultConstants.ERROR);

        // 対応分類名称レコードロックDAO
        ISelectDataAccessObject lockDao = new OpeFstActSptComRecLockTaioubunruiMeiDAO(req.getUserId());
        List result = null;
        // ロックリクエストに対応分類CDを設定
        OpeFstActSptComLockReqResBO lockReq = new OpeFstActSptComLockReqResBO(req);
        lockReq.setLockId(req.getTaioubunruiData().getTaioubunruiCd());

        // 対応分類名称レコードロック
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
            // 削除済(存在なし)エラー（正常扱い）
            res.setDialogMessageId(EXIST_ERROR);
            res.setDialogMessage(MessageHandlerUtil.getMessage(EXIST_ERROR));
            res.setProcResult(OpeFstActSptListUpdResBO.PROC_RESULT_EXISTERR);
            res.setProcessResult(ProcessResultConstants.NORMAL);
            res.setTaioubunruiData(req.getTaioubunruiData());
            return res;
        }

        // 対応分類変更(UPDATE)
        HintClause hintClause = new HintClause();
        UpdateClause updateClause = new UpdateClause();
        WhereClause whereClause = new WhereClause();

        hintClause.setAccessPath("INDEX(E_TAIOUBUNRUI_MEI E_TAIOUBUNRUI_MEI_P)");
        hintClause.setComment(DBUtil.createUpdHintComment(PROGRAM_NAME));
        updateClause.stringColumn("A_TAIOUBUNRUI_NM").setValue(req.getTaioubunruiData().getTaioubunruiNm());
        updateClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();
        updateClause.stringColumn("A_REC_UPDATE_ID").setValue(req.getUserId());
        whereClause.intColumn("A_TAIOUBUNRUI_CD").equal(req.getTaioubunruiData().getTaioubunruiCd());

        SimpleSQLExecuter.update(conn, "E_TAIOUBUNRUI_MEI", updateClause, whereClause, hintClause, false);

        // 結果正常
        res.setTaioubunruiData(req.getTaioubunruiData());
        res.setProcessResult(ProcessResultConstants.NORMAL);
        res.setProcResult(OpeFstActSptListUpdResBO.PROCRESULT_OK);

        return res;
    }

    /**
     * <p>[概 要] アラーム追加処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param req 要求パラメータ
     * @return res 結果パラメータ
     * @throws SQLException DBアクセスエラー
     * @throws BusinessComponentException 終了処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 終了処理の実行に失敗した場合
     */
    protected OpeFstActSptListUpdResBO entryNotice(DBConnection conn, OpeFstActSptListUpdReqBO req)
            throws SQLException, BusinessComponentException, EscapeBusinessComponentException {

        OpeFstActSptListUpdResBO res = new OpeFstActSptListUpdResBO(req);
        // 結果設定
        res.setReqSbt(req.getReqSbt());
        res.setProcSbt(req.getProcSbt());
        res.setProcResult(OpeFstActSptListUpdResBO.PROCRESULT_ERR);
        res.setProcessResult(ProcessResultConstants.ERROR);

        // アラーム表ロックDAO
        ISelectDataAccessObject lockDao = new OpeFstActSptComTblLockSyalmDAO(req.getUserId());

        // アラーム表ロックロック
        for (int i = 0; i < RE_TRY_NUMBER_OF_TIMES; i++) {
            try {
                // ロック実行
                lockDao.select(conn, null);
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

        // 優先順位最大値+1取得(SELECT)
        SelectClause selClause = new SelectClause();
        HintClause hintClauseSel = new HintClause();

        //ヒント句です。
        hintClauseSel.setAccessPath("");
        hintClauseSel.setComment(DBUtil.createSelHintComment(PROGRAM_NAME));
        //SELECT文の項目です。
        selClause.column("NVL(MAX(A_ALM_YUSEN),0) + 1 AS A_ALM_YUSEN_MAX");
        List ret = null;
        ret = (List) SimpleSQLExecuter.select(conn, "E_SYALM", selClause, hintClauseSel);
        // NVLで1or優先順位MAX+1が返ってくるため０件はありえない
        HashMap hashYusen = (HashMap) ret.get(0);
        int yusenMax = Integer.parseInt(hashYusen.get("A_ALM_YUSEN_MAX").toString());

        //SELECT文の項目です。
        selClause.clear();
        selClause.column("A_ALM_ID_SEQ.NEXTVAL AS ALM_ID_NEXT");
        ret = (List) SimpleSQLExecuter.select(conn, "DUAL", selClause, hintClauseSel);
        // SEQの払い出しで０件はありえない
        HashMap hashCd = (HashMap) ret.get(0);
        long almIdNext = Long.parseLong(hashCd.get("ALM_ID_NEXT").toString());

        // 優先順位最大値+1,アラームIDを設定
        req.getSysalmData().setAlmID(almIdNext);
        req.getSysalmData().setAlmYusen(yusenMax);

        // アラーム追加(INSERT)
        HintClause hintClauseIns = new HintClause();
        InsertClause insertClause = new InsertClause();

        hintClauseIns.setAccessPath("");
        hintClauseIns.setComment(DBUtil.createInsHintComment(PROGRAM_NAME));

        insertClause.longColumn("A_ALM_ID").setValue(almIdNext);
        insertClause.stringColumn("A_ALM_NM").setValue(req.getSysalmData().getAlmNm());
        insertClause.intColumn("A_ALM_YUSEN").setValue(yusenMax);
        insertClause.stringColumn("A_RENRAKU_NM").setValue(req.getSysalmData().getRenrakuNm());
        insertClause.stringColumn("A_ALM_NAIYO").setValue(req.getSysalmData().getAlmNaiyo());
        insertClause.intColumn("A_ALM_TUCHI_TIME").setValue(req.getSysalmData().getAlmTuchiTime());
        insertClause.intColumn("A_TUCHI_INTV").setValue(req.getSysalmData().getTuchiIntv());
        insertClause.intColumn("A_TUCHI_KAIJO").setValue(req.getSysalmData().getTuchiKaijo());
        insertClause.intColumn("A_TERM_TUCHI").setValue(req.getSysalmData().getTermTuchi());
        insertClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();
        insertClause.stringColumn("A_REC_UPDATE_ID").setValue(req.getUserId());

        SimpleSQLExecuter.insert(conn, "E_SYALM", insertClause, hintClauseIns);

        // 結果正常
        res.setSysalmData(req.getSysalmData());
        res.setProcessResult(ProcessResultConstants.NORMAL);
        res.setProcResult(OpeFstActSptListUpdResBO.PROCRESULT_OK);

        return res;
    }

    /**
     * <p>[概 要] アラーム更新処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param req 要求パラメータ
     * @return res 結果パラメータ
     * @throws SQLException DBアクセスエラー
     * @throws BusinessComponentException 終了処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 終了処理の実行に失敗した場合
     */
    protected OpeFstActSptListUpdResBO updNotice(DBConnection conn, OpeFstActSptListUpdReqBO req)
            throws SQLException, BusinessComponentException, EscapeBusinessComponentException {

        OpeFstActSptListUpdResBO res = new OpeFstActSptListUpdResBO(req);
        // 結果設定
        res.setReqSbt(req.getReqSbt());
        res.setProcSbt(req.getProcSbt());
        res.setProcResult(OpeFstActSptListUpdResBO.PROCRESULT_ERR);
        res.setProcessResult(ProcessResultConstants.ERROR);

        // アラーム重複チェック
        // アラームIDに属するアラーム条件一覧を取得
        OpeFstActSptListSrchReqBO jokenReq = new OpeFstActSptListSrchReqBO(req);

        // 要求種別アラーム設定条件の検索を設定
        int []reqSbt = new int[1];
        reqSbt[0] = OpeFstActSptListSrchReqBO.REQSBT_SYSALM_JOKEN;
        jokenReq.setReqSbt(reqSbt);
        jokenReq.setSelectOpcSbtCd(req.getSelectOpcSbtCd());
        jokenReq.setSrchId(req.getSysalmData().getAlmID());
        // アラーム条件一覧検索DAO
        ISelectDataAccessObject dao = new OpeFstActSptListSrchNoticeInfoJokenListDAO(req.getUserId());
        List jokenList = null;
        jokenList = (List) dao.select(conn, jokenReq);

        boolean repeatChkNgFlg = false;
        // アラーム設定条件数分ループ
        for (int i = 0; i < jokenList.size(); i++) {
            // アラーム条件一覧リストからチェック対象を取得
            OpeFstActSptListNoticeInfoJokenListBO chkData = (OpeFstActSptListNoticeInfoJokenListBO) jokenList.get(i);
            List keihouList = null;
            keihouList = chkData.getKeihouList();
            // 警報リスト数分ループ
            for (int k = 0; k < keihouList.size(); k++) {
                OpeFstActSptComKeihouNaiyoListBO keihouData = (OpeFstActSptComKeihouNaiyoListBO) keihouList.get(k);

                // 重複チェック要求を設定
                OpeFstActSptListUpdNoticeInfoRepeatChkReqBO almChkReq =
                    new OpeFstActSptListUpdNoticeInfoRepeatChkReqBO();
                almChkReq.setAlmId(req.getSysalmData().getAlmID());
                almChkReq.setAlmTuchiTime(req.getSysalmData().getAlmTuchiTime());
                almChkReq.setTuchiIntv(req.getSysalmData().getTuchiIntv());
                almChkReq.setTuchiKaijo(req.getSysalmData().getTuchiKaijo());
                almChkReq.setAlmChkEnWizSetData(chkData.getResEnData());
                almChkReq.getAlmChkEnWizSetData().setKeihousbtCdw(keihouData.getKeihousbtCd());
                almChkReq.getAlmChkEnWizSetData().setKeihouCdw(keihouData.getKeihouCd());
                almChkReq.getAlmChkEnWizSetData().setKeihoSibtCdw(keihouData.getKeihouSibtCd());
                almChkReq.getAlmChkEnWizSetData().setKeihoSistCdw(keihouData.getKeihouSistCd());

                // アラーム重複チェック一覧検索DAO
                ISelectDataAccessObject chkDao = new OpeFstActSptListUpdNoticeInfoRepeatChkDAO(req.getUserId());
                List cntList = null;
                cntList = (List) chkDao.select(conn, almChkReq);
                long cnt = ((BigDecimal) cntList.get(0)).longValue();
                if (cnt > 0) {
                    repeatChkNgFlg = true;
                    break;
                }
            }
            if (repeatChkNgFlg) {
                break;
            }
        }
        // 重複チェックエラーの場合
        if (repeatChkNgFlg) {
            // エラー（アラーム設定条件重複エラー）
            res.setDialogMessageId(REPEAT_SYSALMSETJO_ERROR);
            res.setDialogMessage(MessageHandlerUtil.getMessage(REPEAT_SYSALMSETJO_ERROR));
            res.setProcResult(OpeFstActSptListUpdResBO.PROCRESULT_ERR);
            res.setProcessResult(ProcessResultConstants.NORMAL);
            return res;
        }

        // アラームレコードロックDAO
        ISelectDataAccessObject lockDao = new OpeFstActSptComRecLockSyalmDAO(req.getUserId());
        List result = null;
        // ロックリクエストに対応分類CDを設定
        OpeFstActSptComLockReqResBO lockReq = new OpeFstActSptComLockReqResBO(req);
        lockReq.setLockId(req.getSysalmData().getAlmID());

        // アラームレコードロック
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
            // 削除済(存在なし)エラー（正常扱い）
            res.setDialogMessageId(EXIST_ERROR);
            res.setDialogMessage(MessageHandlerUtil.getMessage(EXIST_ERROR));
            res.setProcResult(OpeFstActSptListUpdResBO.PROC_RESULT_EXISTERR);
            res.setProcessResult(ProcessResultConstants.NORMAL);
            res.setSysalmData(req.getSysalmData());
            return res;
        }

        // アラーム変更(UPDATE)
        HintClause hintClause = new HintClause();
        UpdateClause updateClause = new UpdateClause();
        WhereClause whereClause = new WhereClause();

        hintClause.setAccessPath("INDEX(E_SYALM E_SYALM_P)");
        hintClause.setComment(DBUtil.createUpdHintComment(PROGRAM_NAME));
        updateClause.stringColumn("A_ALM_NM").setValue(req.getSysalmData().getAlmNm());
        updateClause.stringColumn("A_RENRAKU_NM").setValue(req.getSysalmData().getRenrakuNm());
        updateClause.stringColumn("A_ALM_NAIYO").setValue(req.getSysalmData().getAlmNaiyo());
        updateClause.intColumn("A_ALM_TUCHI_TIME").setValue(req.getSysalmData().getAlmTuchiTime());
        updateClause.intColumn("A_TUCHI_INTV").setValue(req.getSysalmData().getTuchiIntv());
        updateClause.intColumn("A_TUCHI_KAIJO").setValue(req.getSysalmData().getTuchiKaijo());
        updateClause.intColumn("A_TERM_TUCHI").setValue(req.getSysalmData().getTermTuchi());
        updateClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();
        updateClause.stringColumn("A_REC_UPDATE_ID").setValue(req.getUserId());
        whereClause.longColumn("A_ALM_ID").equal(req.getSysalmData().getAlmID());

        SimpleSQLExecuter.update(conn, "E_SYALM", updateClause, whereClause, hintClause, false);

        // 検索結果正常
        res.setSysalmData(req.getSysalmData());
        res.setProcessResult(ProcessResultConstants.NORMAL);
        res.setProcResult(OpeFstActSptListUpdResBO.PROCRESULT_OK);
        return res;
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
 * $Log: OpeFstActSptListUpdBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
