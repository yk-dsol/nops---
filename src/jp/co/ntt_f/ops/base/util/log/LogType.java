package jp.co.ntt_f.ops.base.util.log;

/**
 * <p>[概 要] ログ種類のコレクションです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] 不変 - このクラスはインスタンス化できません。また、このクラスに
 *            定義される定数も全て String オブジェクトのため不変となります。
 *            外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 */
public final class LogType {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: LogType.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行ログを示します。
     */
    public static final String ACTION = "ACT";

    /**
     * ノード間接続ログを示します。
     */
    public static final String CONNECTION = "CON";

    /**
     * ノード間切断ログを示します。
     */
    public static final String DISCONNECTION = "DCN";

    /**
     * 情報ログを示します。
     */
    public static final String INFORMATION = "INF";

    /**
     * 警告ログを示します。
     */
    public static final String WARNING = "WAR";

    /**
     * 処理異常ログを示します。
     */
    public static final String ERROR = "ERR";

    /**
     * システム異常ログを示します。
     */
    public static final String FATAL_ERROR = "FTL";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス化を禁止します。</p>
     */
    private LogType() {
    }

}

/*
 * $Log: LogType.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
