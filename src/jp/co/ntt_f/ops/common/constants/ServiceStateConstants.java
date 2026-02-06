package jp.co.ntt_f.ops.common.constants;

/**
 * <p>[概 要] サービスの状態を示す定数のコレクションです。</p>
 * <p>[詳 細] サービスの状態遷移を管理するために使用する定数を定義します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] 不変 - このクラスは定数のみを定義します。外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 */
public final class ServiceStateConstants {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ServiceStateConstants.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * サービスが利用不可能であることを示します。
     */
    public static final int UNAVAILABLE = 0;

    /**
     * サービスが初期処理中であることを示します。
     */
    public static final int INITIALIZING = 1;

    /**
     * サービスが利用可能であることを示します。
     */
    public static final int AVAILABLE = 2;

    /**
     * サービスが終了処理中であることを示します。
     */
    public static final int TERMINATING = 3;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private ServiceStateConstants() {
    }

}

/*
 * $Log: ServiceStateConstants.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
