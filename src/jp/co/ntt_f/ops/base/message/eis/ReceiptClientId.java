package jp.co.ntt_f.ops.base.message.eis;

/**
 * <p>[概 要] クライアント ID のコレクションです。</p>
 * <p>[詳 細] Raspberry フレームワークが着呼で受信した電文をリスナへ振り分ける際に
 *            使用するクライアント ID を定義します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] 不変 - このクラスはインスタンス化できません。また、このクラスに
 *            定義される定数も全て String オブジェクトのため不変となります。
 *            外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 */
public final class ReceiptClientId {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ReceiptClientId.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * MURE/IMRE です。
     */
    public static final String MURE = "MURE";

    /**
     * 通信サーバです。
     */
    public static final String MEDIATION = "MEDIATION";

    /**
     * 監視サーバです。
     */
    public static final String MONITORING = "MONITORING";

    /**
     * 計測情報収集サーバです。
     */
    public static final String MEASUREMENT = "MEASUREMENT";

    /**
     * 業務サーバです。
     */
    public static final String OPERATION = "OPERATION";

    /**
     * 配信サーバです。
     */
    public static final String PUBLISHING = "PUBLISHING";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private ReceiptClientId() {
    }

}

/*
 * $Log: ReceiptClientId.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
