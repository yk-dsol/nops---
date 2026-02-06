package jp.co.ntt_f.ops.base.services.rmi.severe;

/**
 * <p>[概 要] 激甚切替切戻機能でイベントステップを実行する際のコンテキストのキーの定数コレクションです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] 不変 - このクラスは定数のみを定義します。外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 上田 友彦
 */
public final class SevereDestructionContextConstants {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SevereDestructionContextConstants.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ユーザIDをコンテキストに格納するためのキーです。
     */
    public static final String USER_ID_KEY = "USER_ID_KEY";

    /**
     * ユーザ区分CDをコンテキストに格納するためのキーです。
     */
    public static final String USER_KBN_KEY = "USER_KBN_KEY";

    /**
     * 端末IPアドレスをコンテキストに格納するためのキーです。
     */
    public static final String IP_ADDRESS_KEY = "IP_ADDRESS_KEY";

    /**
     * 会社をコンテキストに格納するためのキーです。
     */
    public static final String COMPANY_NM_KEY = "COMPANY_NM_KEY";

    /**
     * 部署をコンテキストに格納するためのキーです。
     */
    public static final String BUSYO_NM_KEY = "BUSYO_NM_KEY";

    /**
     * ユーザ名称をコンテキストに格納するためのキーです。
     */
    public static final String USER_NAME_KEY = "USER_NAME_KEY";

    /**
     * イベント実行カウンタをコンテキストに格納するためのキーです。
     */
    public static final String LOOP_COUNT = "LOOP_COUNT";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private SevereDestructionContextConstants() {
    }

}

/*
 * $Log: SevereDestructionContextConstants.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
