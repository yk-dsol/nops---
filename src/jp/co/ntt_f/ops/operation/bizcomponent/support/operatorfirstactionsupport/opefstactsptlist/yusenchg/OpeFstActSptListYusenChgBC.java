package jp.co.ntt_f.ops.operation.bizcomponent.support.operatorfirstactionsupport.opefstactsptlist.yusenchg;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.ISelectDataAccessObject;
import jp.co.ntt_f.ops.base.util.db.SelectClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.UpdateClause;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.OracleErrCdConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.opefstactsptlist.OpeFstActSptListTaioubunruiListBO;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.opefstactsptlist.OpeFstActSptListYusenChgReqBO;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.opefstactsptlist.OpeFstActSptListYusenChgResBO;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.opefstactsptlist.OpeFstActSptListNoticeInfoListBO;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.ntt_f.ops.operation.bizcomponent.support.operatorfirstactionsupport.common.OpeFstActSptComTblLockSyalmDAO;
import jp.co.ntt_f.ops.operation.bizcomponent.support.operatorfirstactionsupport.common.OpeFstActSptComTblLockTaioubunruiMeiDAO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
* <p>[概 要] オペレータ初動サポート一覧優先順位変更処理です。</p>
* <p>[詳 細] 特にありません。</p>
* <p>[備 考] 特にありません。</p>
* <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
* <p>[履 歴] 2008/01/11 v3_2-35 新規</p>
* <p>[履 歴] 2008/04/07 CW32-0453SIバグ修正</p>
* <p>Copyright(c) 2008 NTT FACILITIES. All rights reserved.</p>
* <p>$Revision: 1.1.1.1 $</p>
* @author 2008/01/11 富永　賢士 初版
* @author 2008/04/07 富永　賢士 CW32-0453SI修正
*/
public class OpeFstActSptListYusenChgBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: OpeFstActSptListYusenChgBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "オペレータ初動サポート一覧優先順位変更BC";

    /**
     * プログラム名です。
     */
    private static final String PROGRAM_NAME = "OpeFstActSptListYusenChgBC";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
            .getMessageHandlingHelper(OpeFstActSptListYusenChgBC.class);

    /**
     * SQLエラーメッセージIDです。
     */
    private static final String SQL_ERROR = "CZ00101";

    /**
     * 排他エラーメッセージIDです。
     */
    private static final String LOCK_ERROR = "CZ00120";

    // CW32-0453 SI修正開始
    ///**
    // * 該当データなしメッセージ ID です。
    // */
    //private static final String EXIST_ERROR = "CZ00121";
    /**
     * 最新でないメッセージ ID です。
     */
    private static final String REFRESH_ERROR = "CZ00017";
    // CW32-0453 SI修正終了

    /**
     * DB 障害オラクルエラーコード(リソース・ビジー)時のリトライ回数です。
     */
    private static final int RE_TRY_NUMBER_OF_TIMES = 3;

    /**
     * DB 障害オラクルエラーコード(リソース・ビジー)時のリトライまでの待機時間(ミリ秒)です。
     */
    private static final int RE_TRY_WAIT_TIME = 100;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public OpeFstActSptListYusenChgBC(BusinessComponentContext context) {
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
        OpeFstActSptListYusenChgReqBO req = null;
        // レスポンスBO
        OpeFstActSptListYusenChgResBO res = null;

        try {
            //コネクションの取得をします。
            DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);
            //電文からリクエストBOを取得
            req = (OpeFstActSptListYusenChgReqBO) context.get(ICsMessage.REQUEST_MESSAGE_KEY);
            res = new OpeFstActSptListYusenChgResBO(req);

            // 要求種別が対応分類の場合
            if (req.getReqSbt() == OpeFstActSptListYusenChgReqBO.REQSBT_TAIOUBUNRUI) {
                // 対応分類優先順位変更BC
                res = yusenChgTaiou(conn, req);
            // 要求種別がアラームの場合
            } else if (req.getReqSbt() == OpeFstActSptListYusenChgReqBO.REQSBT_SYSALM) {
                // アラーム優先順位変更BC
                res = yusenChgNotice(conn, req);
            }

        } catch (SQLException sqle) {
            // 競合発生の場合
            if (sqle.getErrorCode() == OracleErrCdConstants.ORA_00054) {
                // エラー電文
                res.setDialogMessageId(LOCK_ERROR);
                res.setDialogMessage(MessageHandlerUtil.getMessage(LOCK_ERROR));
                res.setProcResult(OpeFstActSptListYusenChgResBO.PROCRESULT_ERR);
                res.setProcessResult(ProcessResultConstants.ERROR);
            } else {
                // エラー電文
                res.setDialogMessageId(SQL_ERROR);
                res.setDialogMessage(MessageHandlerUtil.getMessage(SQL_ERROR,
                        new String[] {String.valueOf(sqle.getErrorCode())}));
                res.setProcResult(OpeFstActSptListYusenChgResBO.PROCRESULT_ERR);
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
     * <p>[概 要] 対応分類優先順位変更処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param req 要求パラメータ
     * @return res 結果パラメータ
     * @throws SQLException DBアクセスエラー
     * @throws BusinessComponentException 終了処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 終了処理の実行に失敗した場合
     */
    protected OpeFstActSptListYusenChgResBO yusenChgTaiou(DBConnection conn, OpeFstActSptListYusenChgReqBO req)
            throws SQLException, BusinessComponentException, EscapeBusinessComponentException {

        OpeFstActSptListYusenChgResBO res = new OpeFstActSptListYusenChgResBO(req);
        // 結果異常に設定
        res.setReqSbt(req.getReqSbt());
        res.setProcResult(OpeFstActSptListYusenChgResBO.PROCRESULT_ERR);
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

        // 対応分類Enから対応分類CD取得（検索条件なし）
        SelectClause selClause = new SelectClause();
        HintClause hintClauseSel = new HintClause();
        //ヒント句です。
        hintClauseSel.setAccessPath("INDEX(E_TAIOUBUNRUI_MEI E_TAIOUBUNRUI_MEI_P)");
        hintClauseSel.setComment(DBUtil.createSelHintComment(PROGRAM_NAME));

        //SELECT文の項目です。
        selClause.column("A_TAIOUBUNRUI_CD");
        //検索を開始
        Iterator it = SimpleSQLExecuter.select(conn, "E_TAIOUBUNRUI_MEI",
            selClause, hintClauseSel).iterator();
        List resultList = new ArrayList();
        while (it.hasNext()) {
            resultList.add(((HashMap)it.next()).get("A_TAIOUBUNRUI_CD"));
        }

        // 電文と対応分類Enの一致チェック
        boolean chkNgFlg = false;
        boolean findFlg  = false;
        List chgKeyList = req.getTaioubunruiList();
        OpeFstActSptListTaioubunruiListBO chgKeyData = null;

        // 件数チェック
        if (chgKeyList.size() != resultList.size() || resultList.size() <= 0) {
            chkNgFlg = true;
        } else {
            // 電文の対応分類CD分ループ
            for (int i = 0; i < chgKeyList.size(); i++) {
                chgKeyData = (OpeFstActSptListTaioubunruiListBO) chgKeyList.get(i);
                findFlg = false;
                // 対応分類Enの対応分類CD分ループ
                for (int k = 0; k < resultList.size(); k++) {
                    // 電文と対応分類Enの対応分類CDチェック
                    if (chgKeyData.getTaioubunruiCd()
                        == Integer.parseInt(resultList.get(k).toString())) {
                        findFlg = true;
                        break;
                       }
                }
                if (!findFlg) {
                    // 未検出はチェック終了
                    chkNgFlg = true;
                    break;
                }
            }
        }
        if (chkNgFlg) {
            // 削除済み（存在チェック）エラー
            // CW32-0453 SI修正開始
            //res.setDialogMessageId(EXIST_ERROR);
            //res.setDialogMessage(MessageHandlerUtil.getMessage(EXIST_ERROR));
            res.setDialogMessageId(REFRESH_ERROR);
            res.setDialogMessage(MessageHandlerUtil.getMessage(REFRESH_ERROR));
            // CW32-0453 SI修正開始
            res.setProcResult(OpeFstActSptListYusenChgResBO.PROC_RESULT_EXISTERR);
            res.setProcessResult(ProcessResultConstants.ERROR);
            return res;
        }

        for (int i = 0; i < chgKeyList.size(); i++) {
            // 対応分類一覧リストの対応分類CD,優先順位を取得
            chgKeyData = (OpeFstActSptListTaioubunruiListBO)chgKeyList.get(i);

            // 対応分類優先順位変更(UPDATE)
            HintClause hintClause = new HintClause();
            UpdateClause updateClause = new UpdateClause();
            WhereClause whereClause = new WhereClause();

            hintClause.setAccessPath("INDEX(E_TAIOUBUNRUI_MEI E_TAIOUBUNRUI_MEI_P)");
            hintClause.setComment(DBUtil.createUpdHintComment(PROGRAM_NAME));
            updateClause.longColumn("A_TAIOUBUNRUI_YUSEN").setValue(chgKeyData.getTaioubunruiYusen());
            updateClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();
            updateClause.stringColumn("A_REC_UPDATE_ID").setValue(req.getUserId());
            whereClause.longColumn("A_TAIOUBUNRUI_CD").equal(chgKeyData.getTaioubunruiCd());

            SimpleSQLExecuter.update(conn, "E_TAIOUBUNRUI_MEI", updateClause, whereClause, hintClause, false);
        }

        // 結果正常
        res.setProcessResult(ProcessResultConstants.NORMAL);
        res.setProcResult(OpeFstActSptListYusenChgResBO.PROCRESULT_OK);

        return res;
    }

    /**
     * <p>[概 要] アラーム優先順位変更処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param req 要求パラメータ
     * @return res 結果パラメータ
     * @throws SQLException DBアクセスエラー
     * @throws BusinessComponentException 終了処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 終了処理の実行に失敗した場合
     */
    protected OpeFstActSptListYusenChgResBO yusenChgNotice(DBConnection conn, OpeFstActSptListYusenChgReqBO req)
            throws SQLException, BusinessComponentException, EscapeBusinessComponentException {

        OpeFstActSptListYusenChgResBO res = new OpeFstActSptListYusenChgResBO(req);
        // 結果異常に設定
        res.setReqSbt(req.getReqSbt());
        res.setProcResult(OpeFstActSptListYusenChgResBO.PROCRESULT_ERR);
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

        // アラームEnからアラームID取得（検索条件なし）
        SelectClause selClause = new SelectClause();
        HintClause hintClauseSel = new HintClause();
        //ヒント句です。
        hintClauseSel.setAccessPath("");
        hintClauseSel.setComment(DBUtil.createSelHintComment(PROGRAM_NAME));

        //SELECT文の項目です。
        selClause.column("A_ALM_ID");
        //検索を開始
        Iterator it = SimpleSQLExecuter.select(conn, "E_SYALM", selClause , hintClauseSel).iterator();
        List resultList = new ArrayList();
        while (it.hasNext()) {
            resultList.add(((HashMap)it.next()).get("A_ALM_ID"));
        }

        // 電文とアラームEnの一致チェック
        boolean chkNgFlg = false;
        boolean findFlg  = false;
        List chgKeyList = req.getSysalmList();
        OpeFstActSptListNoticeInfoListBO chgKeyData = null;

        // 件数チェック
        if (chgKeyList.size() != resultList.size() || resultList.size() <= 0) {
            chkNgFlg = true;
        } else {
            // 電文のアラームID分ループ
            for (int i = 0; i < chgKeyList.size(); i++) {
                chgKeyData = (OpeFstActSptListNoticeInfoListBO) chgKeyList.get(i);
                findFlg = false;
                // アラームEnのアラームID分ループ
                for (int k = 0; k < resultList.size(); k++) {
                    // 電文とアラームEnのアラームIDチェック
                    if (chgKeyData.getAlmID()
                        == Long.parseLong(resultList.get(k).toString())) {
                        findFlg = true;
                        break;
                    }
                }
                if (!findFlg) {
                    // 未検出はチェック終了
                    chkNgFlg = true;
                    break;
                }
            }
        }
        if (chkNgFlg) {
            // 削除済み（存在チェック）エラー
            // CW32-0453 SI修正開始
            //res.setDialogMessageId(EXIST_ERROR);
            //res.setDialogMessage(MessageHandlerUtil.getMessage(EXIST_ERROR));
            res.setDialogMessageId(REFRESH_ERROR);
            res.setDialogMessage(MessageHandlerUtil.getMessage(REFRESH_ERROR));
            // CW32-0453 SI修正開始
            res.setProcResult(OpeFstActSptListYusenChgResBO.PROC_RESULT_EXISTERR);
            res.setProcessResult(ProcessResultConstants.NORMAL);
            return res;
        }

        for (int i = 0; i < chgKeyList.size(); i++) {
            // アラーム一覧リストのアラームID,優先順位を取得
            chgKeyData = (OpeFstActSptListNoticeInfoListBO)chgKeyList.get(i);

            // アラーム優先順位変更(UPDATE)
            HintClause hintClause = new HintClause();
            UpdateClause updateClause = new UpdateClause();
            WhereClause whereClause = new WhereClause();

            hintClause.setAccessPath("INDEX(E_SYALM E_SYALM_P)");
            hintClause.setComment(DBUtil.createUpdHintComment(PROGRAM_NAME));

            updateClause.intColumn("A_ALM_YUSEN").setValue(chgKeyData.getAlmYusen());
            updateClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();
            updateClause.stringColumn("A_REC_UPDATE_ID").setValue(req.getUserId());
            whereClause.longColumn("A_ALM_ID").equal(chgKeyData.getAlmID());

            SimpleSQLExecuter.update(conn, "E_SYALM", updateClause, whereClause, hintClause, false);
        }

        // 更新結果正常
        res.setProcessResult(ProcessResultConstants.NORMAL);
        res.setProcResult(OpeFstActSptListYusenChgResBO.PROCRESULT_OK);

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
 * $Log: OpeFstActSptListYusenChgBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
