package jp.co.ntt_f.ops.base.util.log;

import jp.co.nttcom.parts.io.MessageHandler;

/**
 * <p>[概 要] ノード間接続／切断ログを出力するためのヘルパークラスです。</p>
 * <p>[詳 細] オブジェクトのフィールドに設定された内容からノード間接続／切断ログを
 *            出力します。このクラスの利用者は以下のフィールドに値を設定後、
 *            write*Log メソッドのいずれかを実行して下さい。</p>
 * <ul>
 * <li>対向サーバ IP アドレス</li>
 * <li>対向サーバホスト名</li>
 * <li>対向サーバホスト種別</li>
 * </ul>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 */
public class NodeConnectionLogHelper extends AbstractLogHelper {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: NodeConnectionLogHelper.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 接続方向で発呼を示します。
     */
    private static final String OUTBOUND_CONNECTION = "=>";

    /**
     * 接続方向で着呼を示します。
     */
    private static final String INBOUND_CONNECTION = "<=";

    /**
     * 接続方向で切断を示します。
     */
    private static final String DISCONNECTION = "--";

    /**
     * 接続方向です。
     */
    protected String direction;

    /**
     * 対向サーバのホスト名です。
     */
    protected String oppositeServerName;

    /**
     * 対向サーバの IP アドレスです。
     */
    protected String oppositeServerAddress;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public NodeConnectionLogHelper() {
        super();
        logLevel = MessageHandler.INFO;
    }

    /**
     * <p>[概 要] 対向サーバの IP アドレスを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOppositeServerAddress 対向サーバの IP アドレス
     */
    public void setOppositeServerAddress(String newOppositeServerAddress) {
        oppositeServerAddress = newOppositeServerAddress;
    }

    /**
     * <p>[概 要] 対向サーバのホスト名を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOppositeServerName 対向サーバのホスト名
     */
    public void setOppositeServerName(String newOppositeServerName) {
        oppositeServerName = newOppositeServerName;
    }

    /**
     * <p>[概 要] ログメッセージを出力します。</p>
     * <p>[詳 細] 抽象クラスの実装をそのまま実行すると接続方向をログに
     *            出力できないのでプロテクトします。</p>
     * <p>[備 考] 特にありません。</p>
     * @throws UnsupportedOperationException このメソッドを呼び出した場合
     */
    public void writeLog() {
        throw new UnsupportedOperationException("This method can not invoke directly");
    }

    /**
     * <p>[概 要] 発呼接続のログメッセージを出力します。</p>
     * <p>[詳 細] 接続方向を発呼に設定してからログメッセージを編集し、
     *            編集した結果を出力します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void writeOutboundConnectionLog() {
        logType = LogType.CONNECTION;
        direction = OUTBOUND_CONNECTION;
        super.writeLog();
    }

    /**
     * <p>[概 要] 着呼接続のログメッセージを出力します。</p>
     * <p>[詳 細] 接続方向を着呼に設定してからログメッセージを編集し、
     *            編集した結果を出力します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void writeInboundConnectionLog() {
        logType = LogType.CONNECTION;
        direction = INBOUND_CONNECTION;
        super.writeLog();
    }

    /**
     * <p>[概 要] 切断のログメッセージを出力します。</p>
     * <p>[詳 細] 接続方向を切断に設定してからログメッセージを編集し、
     *            編集した結果を出力します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void writeDisconnectionLog() {
        logType = LogType.DISCONNECTION;
        direction = DISCONNECTION;
        super.writeLog();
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
        sb.append(direction);
        sb.append(COLUMN_SEPARATOR);
        sb.append(oppositeServerName);
        sb.append(COLUMN_SEPARATOR);
        sb.append(oppositeServerAddress);
        sb.append(COLUMN_SEPARATOR);
        sb.append(logType);
        sb.append(COLUMN_SEPARATOR);

        return new String(sb);

    }

}

/*
 * $Log: NodeConnectionLogHelper.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
