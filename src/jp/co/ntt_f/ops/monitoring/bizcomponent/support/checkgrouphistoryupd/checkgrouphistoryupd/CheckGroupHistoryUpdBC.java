package jp.co.ntt_f.ops.monitoring.bizcomponent.support.checkgrouphistoryupd.checkgrouphistoryupd;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.eis.IEisMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.UpdateClause;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
//CWK2-0143FC2 追加開始
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
//CWK2-0143FC2 追加終了
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.util.db.MultipurpCodeManager;
import jp.co.ntt_f.ops.message.eis.node.CheckInfoHitorySetBO;
import jp.co.ntt_f.ops.monitoring.bizcomponent.base.AbstractMonitoringBusinessComponent;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 診断情報履歴変更処理用ビジネスコンポーネントです。</p>
 * <p>[詳 細] 受信した診断情報を元に、対応履歴Ｅｎを更新する。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2006/09/20 CWK2-0143FC2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 武正 貴嗣 初版
 * @author 2006/09/20 内海 淳 CWK2-0143FC2 対応。
 */
public class CheckGroupHistoryUpdBC extends AbstractMonitoringBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CheckGroupHistoryUpdBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "診断情報履歴変更処理用ＢＣ";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(CheckGroupHistoryUpdBC.class);

    /**
     * クラスの名です。
     */
    private static final String CLASSNAME = "CheckGroupHistoryUpdBC";

    /**
     * 電文異常ログのメッセージ ID です。
     */
    private static final String BO_ERROR = "LZ00105";

    /**
     * 開始ログのメッセージ ID です。
     */
    private static final String START = "LZ00106";

    /**
     * 終了ログのメッセージ ID です。
     */
    private static final String END = "LZ00107";

    /**
     * データ取得エラー時に出力するログのメッセージIDです。
     */
    private static final String ERROR_MSG_ID = "LZ00108";

    /**
     * ヒント句 (BL_MONITOR_OFF) です。
     */
    private static final String HINT_UPD =
        DBUtil.createUpdHintComment("CheckGroupHistoryUpdBC");

    /**
     * 対応履歴ＩＤに登録するユーザＩＤです。
     */
    private static final String USER_ID = "システム自動";

    /**
     * コードマスタから情報を取得するためのコードです。
     */
    private static final String ALARM_CODE_PROP = "0";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public CheckGroupHistoryUpdBC() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] コンテキストを指定してインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    public CheckGroupHistoryUpdBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] 業務処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     * @throws BusinessComponentException  業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException  業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
                                throws BusinessComponentException, EscapeBusinessComponentException {

        // 開始ログを出力する
        writeStartLog(FUNCTION_NAME, START, CLASSNAME);

        // 変数の設定
        List rirekiLst = null;

        CheckInfoHitorySetBO checkInfoBo = null;

        try {

            if (context.get(IEisMessage.RECEIVED_MESSAGE_KEY) instanceof CheckInfoHitorySetBO) {

                if (MHH.isDebug()) {
                    MHH.debug("診断情報を取得しました。(CheckGroupHistoryUpdBC)");
                }

                // 診断情報を受け取る。
                checkInfoBo = (CheckInfoHitorySetBO)context.get(IEisMessage.RECEIVED_MESSAGE_KEY);

                // データコネクション
                DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

                // コードマスタより警報括り付け時間を取得する。
                String alarmBoundTime = getMultCode(conn);

                if (alarmBoundTime != null) {
                    // 診断情報パラメータを設定します。
                    CheckGroupHistoryUpdBO checkHistoryBo = new CheckGroupHistoryUpdBO();
                    checkHistoryBo.setAlarmBoundTime(alarmBoundTime);
                    checkHistoryBo.setDiHatuDt(checkInfoBo.getDiHatuDt());
                    checkHistoryBo.setSotiId(checkInfoBo.getSotiId());

                    // 診断情報を元に、対応履歴Ｅｎの該当レコード（対応履歴ＩＤ）を取得する。
                    // このＤＡＯ内にてSELECT FOR UPDATE NOWAITを設定
                    CheckGroupHistoryUpdDAO checkGroupDao = new CheckGroupHistoryUpdDAO();
                    rirekiLst = (ArrayList)checkGroupDao.select(conn, checkHistoryBo);

                    if (MHH.isDebug()) {
                        MHH.debug("対応履歴ＩＤを" + rirekiLst.size() + "件取得しました(CheckGroupHistoryUpdBC)");
                    }
                    // 対応履歴ＩＤが複数取得できた場合、すべて更新する。
                    for (int i = 0; i < rirekiLst.size(); i++) {

                        if (rirekiLst.get(i) instanceof Map) {
                            Map rirekiMap = (Map) rirekiLst.get(i);

                            // 診断グループ識別がNULLの場合は、診断情報の内容で更新する。
                            if (rirekiMap.get("A_SHINDAN_G") == null) {

                                // 簡易ＳＱＬにて診断グループ識別を更新する。
                                update(conn, (String) rirekiMap.get("A_TAIOU_RID"), checkInfoBo);

                            }
                        }
                    }
                } else {
                    // 不正電文受信ログを出力する。(コードマスタが取得できない場合)
                    String [] msgStr = new String[]{
                            "E_MULTIPURP_CODE",
                            "A_MULTCODE_ID = " + MultipurpCodeManager.CHECK_BOUND_TIME
                                + ", A_CODE_PROP = " + ALARM_CODE_PROP};

                    //CWK2-0143FC2 修正開始
                    //writeFatalLog(FUNCTION_NAME, ERROR_MSG_ID, msgStr, CLASSNAME);
                    writeErrorLog(FUNCTION_NAME, ERROR_MSG_ID, msgStr, CLASSNAME);
                    //CWK2-0121FC2 修正終了
                }
            } else {
                // 不正電文受信ログを出力する。
                writeFatalLog(FUNCTION_NAME, BO_ERROR, null, CLASSNAME);
            }

        } catch (SQLException e) {
            if (MHH.isDebug()) {
                MHH.debug("SQLExceptionが発生しました。(CheckGroupHistoryUpdBC)");
            }
            throw new BusinessComponentException(e.getMessage(), e);
        } catch (Exception e) {
            if (MHH.isDebug()) {
                MHH.debug("Exceptionが発生しました。(CheckGroupHistoryUpdBC)");
            }
            throw new BusinessComponentException(e.getMessage(), e);
        }

        // 終了ログを出力する。
        writeEndLog(FUNCTION_NAME, END, CLASSNAME);
    }

    /**
     * <p>[概 要] 対応履歴Ｅｎを診断情報を用いて更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn ＤＢコネクション
     * @return 警報括り付け時間
     * @throws SQLException ＤＢエラー
     */
    private String getMultCode(DBConnection conn) throws SQLException {

        // 警報括り付け時間
        String alarmBoundTime = null;

        // コードマスタから警報括り付け時間を取得します。
        Iterator codeInfo = MultipurpCodeManager.getMultipurpCodeIt(
                conn,
                MultipurpCodeManager.CHECK_BOUND_TIME,
                ALARM_CODE_PROP);

        if (codeInfo != null) {
            Map codeMap = (HashMap)codeInfo.next();
            // イベント内容検索キーを使用しイベント内容検索情報の取得を行なう
            alarmBoundTime = (String) codeMap.get(MultipurpCodeManager.CODE_PROP1);
        }

        return alarmBoundTime;
    }

    /**
     * <p>[概 要] 対応履歴Ｅｎを診断情報を用いて更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn ＤＢコネクション
     * @param taiouRId 対応履歴ＩＤ
     * @param updBo 診断情報
     * @throws SQLException ＤＢエラー
     */
    private void update(DBConnection conn, String taiouRId, CheckInfoHitorySetBO updBo)
        throws SQLException {

        UpdateClause updClause = new UpdateClause();    // 更新句
        WhereClause where = new WhereClause();          // 条件句
        int count = 0;                                  // 更新結果件数
        HintClause hintClauseUpd = new HintClause();    // ヒント句

        // 初期化
        hintClauseUpd.clear();
        updClause.clear();
        where.clear();

        // 対応履歴ＩＤの取得
        if (taiouRId != null) {

            // ヒント句の設定
            hintClauseUpd.setComment(HINT_UPD);

            updClause.stringColumn("A_SHINDAN_G").setValue(updBo.getShindanG().getValue()); // 診断グループ識別
            updClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();                      // レコード更新日時
            updClause.stringColumn("A_REC_UPDATE_ID").setValue(USER_ID);                    // レコード更新者

            // 更新条件
            where.longColumn("A_TAIOU_RID").equal(new Long(taiouRId).longValue());

            // 処理実行
            count = SimpleSQLExecuter.update(conn, "E_TAIOUR", updClause, where, hintClauseUpd, false);

            if (count == 1) {
                if (MHH.isDebug()) {
                    MHH.debug("□OK : update(Simple)");
                }
            }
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

    /**
     * <p>[概 要] 開始ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param functionName 実行機能名
     * @param messageId　メッセージID
     * @param className　クラスの名
     */
    private void writeStartLog(String functionName, String messageId, String className) {

        InformationLogHelper logHelper = new InformationLogHelper();
        String[] valuse = new String[1];
        valuse[0] = className;
        logHelper.setExecutorName(functionName);
        logHelper.setMessageValues(valuse);
        logHelper.setMessageId(messageId);
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] システム異常ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param functionName 実行機能名。
     * @param messageId　メッセージID
     * @param message メッセージ
     * @param className　クラスの名
     */
    private void writeFatalLog(String functionName,
            String messageId, String[] message, String className) {

        FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
        String[] valuse = new String[1];
        valuse[0] = className;
        logHelper.setMessageValues(valuse);
        logHelper.setExecutorName(functionName);
        logHelper.setMessageId(messageId);
        logHelper.setMessageValues(message);
        logHelper.writeLog();
    }

    //CWK2-0143FC2 追加開始
    /**
     * <p>[概 要] 処理異常ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param functionName 実行機能名。
     * @param messageId　メッセージID
     * @param message メッセージ
     * @param className　クラスの名
     */
    private void writeErrorLog(String functionName,
            String messageId, String[] message, String className) {

        ErrorLogHelper logHelper = new ErrorLogHelper();
        String[] valuse = new String[1];
        valuse[0] = className;
        logHelper.setMessageValues(valuse);
        logHelper.setExecutorName(functionName);
        logHelper.setMessageId(messageId);
        logHelper.setMessageValues(message);
        logHelper.writeLog();
    }
    //CWK2-0143FC2 追加終了

    /**
     * <p>[概 要] 終了ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param functionName 実行機能名。
     * @param messageId　メッセージID
     * @param className　クラスの名
     */
    private void writeEndLog(String functionName,
            String messageId, String className) {

        InformationLogHelper logHelper = new InformationLogHelper();
        String[] valuse = new String[1];
        valuse[0] = className;
        logHelper.setMessageValues(valuse);
        logHelper.setExecutorName(functionName);
        logHelper.setMessageId(messageId);
        logHelper.writeLog();
    }

}

/*
 * $Log: CheckGroupHistoryUpdBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
