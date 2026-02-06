package jp.co.ntt_f.ops.mediation.base.constants;

/**
 * <p>[概 要] 通信サーバ共通の定数コレクションです。</p>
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
public final class MediationServerConstants {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MediationServerConstants.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 通信サーバのアプリケーション名です。
     */
    public static final String SERVER_APP_NAME = "MediationServer";

    /**
     * MURE/IMRE の着呼コネクションの総称です。
     * アプリケーション名、およびコネクションファクトリ名として使用します。
     */
    public static final String INBOUND_MURE = "InboundMure";

    /**
     * 監視サーバの発呼コネクションの総称です。アプリケーション名として使用します。
     */
    public static final String OUTBOUND_MONITORING_SERVER = "OutboundMonitoringServer";

    /**
     * 計測情報収集サーバの発呼コネクションの総称です。
     * アプリケーション名、およびコネクションファクトリ名として使用します。
     */
    public static final String OUTBOUND_MEASUREMENT_SERVER = "OutboundMeasurementServer";

    /**
     * 業務サーバの発呼コネクションの総称です。
     * アプリケーション名、およびコネクションファクトリ名として使用します。
     */
    public static final String OUTBOUND_OPERATION_SERVER = "OutboundOperationServer";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private MediationServerConstants() {
    }

}

/*
 * $Log: MediationServerConstants.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
