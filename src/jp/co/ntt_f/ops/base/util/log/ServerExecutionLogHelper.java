package jp.co.ntt_f.ops.base.util.log;

import jp.co.nttcom.parts.io.MessageHandler;

/**
 * <p>[概 要] サーバ実行ログを出力するためのヘルパークラスです。</p>
 * <p>[詳 細] オブジェクトのフィールドに設定された内容からサーバ実行ログを
 *            出力します。このクラスの利用者は以下のフィールドに値を設定後、
 *            writeLog メソッドを実行して下さい。</p>
 * <ul>
 * <li>依頼元機能名</li>
 * <li>依頼／応答区分</li>
 * <li>実行機能名</li>
 * <li>ユーザ ID</li>
 * <li>電文トレース</li>
 * </ul>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] CWK2-0039SP 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 * @author 2006/03/30 重井 真 CWK2-0039SP ログ改善
 * @author 2006/05/11 重井 真 CWK2-0150SP バグ対応
 */
public class ServerExecutionLogHelper extends AbstractLogHelper {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ServerExecutionLogHelper.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    //CWK2-0039SP 追加開始
    /**
     * 電文の種類を特定できる各電文独自のフィールドを定義したテーブルです。
     */
    private static final String[] DETECTION_FIELDS = {
        "eisClientId = ",
        "dialogMessage = ",
        "sessIdFrameId = ",
        "currentTaskId = ",
        "stackException = "
    };

    /**
     * 簡略化された電文トレースに含める最後のフィールドを定義したテーブルです。
     */
    private static final String[] SPLIT_FIELDS = {
        //CWK2-0150SP 修正行
        //"senderFunctionId = ",
        "senderIpAddress = ",
        null,
        "userId = ",
        null,
        null
    };
    //CWK2-0039SP 追加終了

    /**
     * 依頼元機能名です。
     */
    protected String requesterName;

    /**
     * 依頼／応答区分です。
     */
    protected boolean isRequest;

    /**
     * 電文トレースです。
     */
    protected String messageTrace;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public ServerExecutionLogHelper() {
        super();
        logLevel = MessageHandler.INFO;
        logType = LogType.ACTION;
    }

    /**
     * <p>[概 要] 依頼元機能名を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRequesterName 依頼元機能名
     */
    public void setRequesterName(String newRequesterName) {
        requesterName = newRequesterName;
    }

    /**
     * <p>[概 要] 依頼／応答区分を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param b 依頼なら true、応答なら false
     */
    public void setRequestOrResponse(boolean b) {
        isRequest = b;
    }

    /**
     * <p>[概 要] 電文トレースを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMessageTrace 電文トレース
     */
    public void setMessageTrace(String newMessageTrace) {
        //CWK2-0039SP 修正行
        //messageTrace = newMessageTrace;
        messageTrace = simplifyMessageTrace(newMessageTrace);
    }

    /**
     * <p>[概 要] 簡略化された電文トレースを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0039SP 対応により追加</p>
     * @param newSimplifiedMessageTrace 簡略化された電文トレース
     */
    public void setSimplifiedMessageTrace(String newSimplifiedMessageTrace) {
        messageTrace = newSimplifiedMessageTrace;
    }

    /**
     * <p>[概 要] ログメッセージを返します。</p>
     * <p>[詳 細] オブジェクトのフィールドに設定されている内容から
     *            ログメッセージを編集し、編集した結果を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ログメッセージ
     */
    protected String toLogMessage() {

        StringBuffer sb = new StringBuffer(BUFFER_SIZE);

        sb.append(LOCAL_HOST_NAME);
        sb.append(COLUMN_SEPARATOR);
        sb.append(LOCAL_HOST_ADDRESS);
        sb.append(COLUMN_SEPARATOR);
        sb.append(logType);
        sb.append(COLUMN_SEPARATOR);
        sb.append(requesterName);
        sb.append(COLUMN_SEPARATOR);
        sb.append(isRequest ? "=>" : "<=");
        sb.append(COLUMN_SEPARATOR);
        sb.append(executorName);
        sb.append(COLUMN_SEPARATOR);
        sb.append(userId);
        sb.append(COLUMN_SEPARATOR);
        sb.append(messageTrace);
        sb.append(COLUMN_SEPARATOR);

        return new String(sb);

    }

    /**
     * <p>[概 要] 電文トレースを簡略化します。</p>
     * <p>[詳 細] 電文トレースから電文の種類を判別し、以下の電文だった場合には
     *            電文トレースの内容を簡略化します (和名や個別部などをカットします)。</p>
     * <ol type="1">
     * <li>C/S 間電文</li>
     * <li>RMI 要求電文</li>
     * <li>SOAP 要求電文</li>
     * <li>タイムアウト電文</li>
     * <li>SNMP 送受信応答電文</li>
     * </ol>
     * <p>[備 考] MURE/IMRE 電文、およびノード間電文については setSimplifiedMessageTrace
     *            メソッドにて簡略化された電文トレースを直接設定するのでこのメソッドでの
     *            判別対象には含めていません。</p>
     * <p>[履 歴] CWK2-0039SP 対応により追加。</p>
     * @param targetMessageTrace 簡略化する電文トレース
     * @return 簡略化された電文トレース
     */
    private String simplifyMessageTrace(String targetMessageTrace) {

        // 簡略化できない場合は電文トレースをそのまま返す
        if ((targetMessageTrace == null) || (targetMessageTrace.length() == 0)) {
            return targetMessageTrace;
        }

        String newMessageTrace = null;
        int size = DETECTION_FIELDS.length;

        for (int i = 0; i < size; i++) {
            // 電文の種類を特定できるフィールドが電文トレースに含まれているかチェックする
            int index = targetMessageTrace.indexOf(DETECTION_FIELDS[i]);

            if (index < 0) {
                // 電文の種類を特定できるフィールドが電文トレースに含まれていなければ
                // 次の電文の種類を特定できるフィールドについてチェックを行う
                continue;
            }

            // 電文トレースの簡略化とは電文トレース内のあるフィールド以降の
            // 文字列を全て切り捨てることを指す。
            // よって、電文の種類を特定できた場合は簡略化された電文トレースに
            // 含める最後のフィールドの出現位置を検索する。
            // ただし、電文の種類を特定するフィールドと、簡略化された電文
            // トレースに含める最後のフィールドが同じ場合は検索そのものが
            // 無駄になるのでスキップしている
            if (SPLIT_FIELDS[i] != null) {
                index = targetMessageTrace.indexOf(SPLIT_FIELDS[i]);

                if (index < 0) {
                    // 簡略化された電文トレースに含める最後のフィールドが
                    // 出現しなかった場合は簡略化できないので処理を打ち切る
                    break;
                }
            }

            // 不要なトレース内容を切り捨てて電文トレースを簡略化する。
            // ただし、電文トレース自体が簡略化された電文トレースに含める
            // 最後のフィールドのトレースで終了している場合は何もせずに
            // 処理を打ち切る
            index = targetMessageTrace.indexOf(",", index);

            if (index >= 0) {
                newMessageTrace = targetMessageTrace.substring(0, index);
            }

            break;
        }

        // 電文トレースを簡略化できた場合は簡略化した内容を返す。
        // 簡略化できなかった場合は電文トレースをそのまま返す
        return (newMessageTrace == null) ? targetMessageTrace : newMessageTrace;

    }

}

/*
 * $Log: ServerExecutionLogHelper.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
