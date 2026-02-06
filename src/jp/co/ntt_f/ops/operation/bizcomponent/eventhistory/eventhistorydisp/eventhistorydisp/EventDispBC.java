package jp.co.ntt_f.ops.operation.bizcomponent.eventhistory.eventhistorydisp.eventhistorydisp;

// CWK2-0198SI4 追加行
import java.sql.Blob;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.SelectClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
//CWK2-0070SI4 削除
//import jp.co.ntt_f.ops.common.bizcomponent.supportbasic.SComItemNameSetDAO;
import jp.co.ntt_f.ops.common.bizcomponent.supportbasic.SComSupportHistoryEntryBC;
//CWK2-0070SI4 削除
//import jp.co.ntt_f.ops.common.constants.JohoKbnCdConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.message.cs.eventhistory.eventhistorydisp.eventhistorydisp.SupportInfoEntryChgBO;
import jp.co.ntt_f.ops.message.cs.support.common.SComRelatedFileInfoBO;
import jp.co.ntt_f.ops.message.cs.support.common.SComSupportBasicEntryBO;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] イベント履歴情報表示のビジネスコンポーネントクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/04/03 CWK2-0070SI4 対応。</p>
 * <p>        2006/04/27 CWK2-0198SI4 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 田尻 秀信 初版
 * @author 2006/04/03 内海 淳 CWK2-0070SI4 対応
 * @author 2006/04/27 山口 優 CWK2-0198SI4 対応
 */
public class EventDispBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EventDispBC.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "イベント履歴対応履歴登録ビジネスコンポーネント";

    /**
     * クラス名です。
     */
    private static final String CLASS_NAME = "EventDispBC";

    /**
     * 開始ログのメッセージ ID です。
     */
    private static final String START_MESSAGE = "LZ00106";

    /**
     * 終了ログのメッセージ ID です。
     */
    private static final String END_MESSAGE = "LZ00107";

    /**
     * システム異常ログのメッセージ ID です。
     */
    private static final String SYSTEM_ERROR = "LZ00104";

    /**
     * DBでNullを設定。
     */
    public static final int DB_INT_NULL = -1;

    /**
     * DBでNullを設定。
     */
    public static final String DB_STRING_NULL = "";

    /**
     * リクエストBOです。
     */
    private SupportInfoEntryChgBO req = null;

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(EventDispBC.class);

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createInsHintComment("EventDispBC");

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public EventDispBC(BusinessComponentContext context) {
        super(context);
        // リクエストBOを設定。
        req = (SupportInfoEntryChgBO)context.get(ICsMessage.REQUEST_MESSAGE_KEY);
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
        // ユーザーID格納用です。
        String userId = "";

        // レスポンスBOです。
        SupportInfoEntryChgBO res = null;
        // ユーザIDを取得します。
        userId = req.getUserId();

        // 登録成功件数です。
        int successCount = 0;
        // 登録失敗件数です。
        int failureCount = 0;

        // 開始ログを出力します。
        writeLog(context, FUNCTION_NAME, START_MESSAGE, CLASS_NAME, userId);

        try {
            // 登録用BOを取得します。
            SComSupportBasicEntryBO entryBo = req.getSComSupportBasicEntryBO();
            // 関連ファイル情報取得
            getRelatedFileInfo((DBConnection)context.get(DB_CONNECTION_KEY), entryBo);
            //CWK2-0070SI4 修正開始
            //// 対応情報ＡＰＩのバグを回避するためにダミー警報ＩＤを設定する。後で消すこと
            //entryBo.setKeihoId(99999);
            // イベント履歴系画面からの遷移判定を設定する。
            entryBo.setIsEventFlg(true);
            //CWK2-0070SI4 修正終了
            // コンテキストに登録します。
            context.put(ICsMessage.REQUEST_MESSAGE_KEY, entryBo);
            if (MHH.isDebug()) {
                MHH.debug("■対応履歴登録API設定パラメータ " + entryBo);
            }
            // (共通クラス）対応履歴処理を呼び出します。
            SComSupportHistoryEntryBC entryBc = new SComSupportHistoryEntryBC(context);
            entryBc.action();

            // 共通クラスからの返却値を取得します。
            SComSupportBasicEntryBO resBo = (SComSupportBasicEntryBO)context.get(ICsMessage.RESPONSE_MESSAGE_KEY);
            if (resBo.isProcessResultNormal()) {
                // 成功件数をカウントアップします。
                successCount++;
                if (MHH.isDebug()) {
                    MHH.debug("成功件数カウントアップ:" + successCount);
                }
            } else {
                // 失敗件数をカウントアップします。
                failureCount++;
                if (MHH.isDebug()) {
                    MHH.debug("失敗件数カウントアップ:" + failureCount);
                }
            }
        } catch (BusinessComponentException e) {
            writeErrorLog(e, FUNCTION_NAME, SYSTEM_ERROR, userId);
            // 失敗件数をカウントアップします。
            failureCount++;
            if (MHH.isDebug()) {
                MHH.debug("失敗件数カウントアップ:" + failureCount);
            }
        } catch (EscapeBusinessComponentException e) {
            writeErrorLog(e, FUNCTION_NAME, SYSTEM_ERROR, userId);
            // 失敗件数をカウントアップします。
            failureCount++;
            if (MHH.isDebug()) {
                MHH.debug("失敗件数カウントアップ:" + failureCount);
            }
        } catch (Exception e) {
            writeErrorLog(e, FUNCTION_NAME, SYSTEM_ERROR, userId);
            // 失敗件数をカウントアップします。
            failureCount++;
            if (MHH.isDebug()) {
                MHH.debug("失敗件数カウントアップ:" + failureCount);
            }
        }

        // レスポンスBOを設定します。
        res = new SupportInfoEntryChgBO(req);
        res.setProcessResult(ProcessResultConstants.NORMAL);
        // 成功件数を設定します。
        res.setSuccessCount(successCount);
        // 失敗件数を設定します。
        res.setFailureCount(failureCount);

        if (MHH.isDebug()) {
            MHH.debug("成功件数:" + successCount + "失敗件数:" + failureCount);
        }

        //コンテキストに登録します。
        context.put(ICsMessage.RESPONSE_MESSAGE_KEY, res);

        //終了ログを出力します。
        writeLog(context, FUNCTION_NAME, END_MESSAGE, CLASS_NAME, userId);
    }

    /**
     * <p>[概 要] 関連ファイル情報を取得します。</p>
     * <p>[詳 細] 関連ファイル、パス、ファイルサイズを取得し更新情報に設定します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param reqBo 対応基本ビジネスオブジェクト
     * @throws SQLException データベースアクセス異常
     */
    private void getRelatedFileInfo(DBConnection conn, SComSupportBasicEntryBO reqBo) throws SQLException {

        if (MHH.isDebug()) {
            MHH.debug("■■■■■関連ファイル情報取得処理 開始■■■■■");
        }

        // キー情報が無い場合、関連ファイル情報を取得しない
        if (reqBo.getTaiouRId() == NullValueConstants.LONG_NULL
                && reqBo.getRenHaisnSId() == NullValueConstants.LONG_NULL) {
            return;
        }

        // SQL生成部品
        SelectClause select   = new SelectClause();
        WhereClause where     = new WhereClause();
        HintClause hint       = new HintClause();

        // 検索結果格納リストです。
        List lstTempFileList = new ArrayList();

        /*
         * SELECT句の作成
         */
        select.column("A_TEMP_FILE_NM");
        select.column("A_TEMP_FILE");
        // ヒント句です。
        hint.setComment(HINT);

        /*
         * WHERE句の作成
         */
        if (reqBo.getTaiouRId() != NullValueConstants.LONG_NULL) {
            // 対応履歴ＩＤを条件に追加
            where.longColumn("A_TAIOU_RID").equal(reqBo.getTaiouRId());
        }
        if (reqBo.getRenHaisnSId() != NullValueConstants.LONG_NULL) {
            // 連絡・情報配信履歴ＩＤを条件に追加
            where.longColumn("A_REN_HAISN_S_ID").equal(reqBo.getRenHaisnSId());
        }

        /*
         * SQL実行
         */
        Iterator result = SimpleSQLExecuter.
                         select(conn, "E_TAIO_TENP", select, where, hint).iterator();

        // 結果件数分ループ
        int count = 0;
        while (result.hasNext()) {
            count++;
            // 検索結果結果
            Map workRecord = (Map)result.next();

            // 関連ファイル情報格納BO
            SComRelatedFileInfoBO fileInfoBO = new SComRelatedFileInfoBO();

            // ファイルのフルパスを取得
            String strFullPath = (String)workRecord.get("A_TEMP_FILE_NM");
            // ファイルオブジェクトを取得
            // CWK2-0198SI4 修正開始
//            byte[] strMainBodyOfObject = (byte[])workRecord.get("A_TEMP_FILE");
            Blob blob = (Blob) workRecord.get("A_TEMP_FILE");
            byte[] strMainBodyOfObject = blob.getBytes(1, (int)blob.length());
            // CWK2-0198SI4 修正終了
            fileInfoBO.setTempFileNm(strFullPath);  // ファイル名を設定する。
            fileInfoBO.setAddDelFlg(SComRelatedFileInfoBO.ADD_FLG);
            fileInfoBO.setTempFile(strMainBodyOfObject); // 添付ファイルを設定する。
            fileInfoBO.setTempFileSize(strMainBodyOfObject.length); // 添付ファイルサイズを設定する。

            // 関連ファイル保持リストに一件追加
            lstTempFileList.add(fileInfoBO);
        }

        // リクエストBOに関連ファイル情報を設定
        if (count != 0) {
            // 関連ファイル情報数設定
            reqBo.setTempFileNum(count);
            // 関連ファイル情報設定
            reqBo.setTempFileList(lstTempFileList);
        }

        // 対応履歴ID、連絡配信履歴IDを初期化
        setSupportHistoryParam(reqBo);

        if (MHH.isDebug()) {
            MHH.debug("関連ファイル情報数：" + count);
            MHH.debug("■■■■■関連ファイル情報取得処理 終了■■■■■");
        }
    }

    /**
     * <p>[概 要] 対応履歴登録APIに渡すパラメータを整理します。</p>
     * <p>[詳 細] 関連ファイル検索で必要だが、対応情報ＡＰＩに渡すと
     *            不具合が生じる項目を初期化して渡さないようにします。</p>
     * <p>[備 考] 特にありません。</p>
     * @param reqBo 対応基本ビジネスオブジェクト
     */
    private void setSupportHistoryParam(SComSupportBasicEntryBO reqBo) {
        // キー情報の初期化
        //（関連ファイル検索で必要だが、対応情報APIに渡すと不都合が生じる項目）
        reqBo.setTaiouRId(NullValueConstants.LONG_NULL);
        // CWK2-0198SI4 修正開始
//        reqBo.setRenHaisnSId(NullValueConstants.LONG_NULL);
        reqBo.setRenHaisnSId(NullValueConstants.LONG_NULL);
        // CWK2-0198SI4 修正終了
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
     * <p>[概 要] 情報ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param functionName 実行機能名
     * @param messageId メッセージID
     * @param className クラス名
     * @param userId    ユーザID
     */
    public void writeLog(BusinessComponentContext context, String functionName,
            String messageId, String className, String userId) {
        InformationLogHelper logHelper = new InformationLogHelper();
        String[] valuse = new String[1];
        valuse[0] = className;
        logHelper.setExecutorName(functionName);
        logHelper.setMessageValues(valuse);
        logHelper.setMessageId(messageId);
        logHelper.setUserId(userId);
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] Errorログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e 警告ログの出力原因となった例外
     * @param functionName 実行機能名
     * @param messageId メッセージID
     * @param userId    ユーザID
     */
    public void writeErrorLog(Exception e,  String functionName,
            String messageId, String userId) {
        ErrorLogHelper logHelper = new ErrorLogHelper();
        logHelper.setExecutorName(functionName);
        logHelper.setMessageId(messageId);
        logHelper.setException(e);
        logHelper.setUserId(userId);
        logHelper.writeLog();
    }
}

/*
 * $Log: EventDispBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */