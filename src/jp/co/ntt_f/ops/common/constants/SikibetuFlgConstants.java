package jp.co.ntt_f.ops.common.constants;

/**
 * <p>[概 要] 識別フラグの定数定義クラスです。</p>
 * <p>[詳 細] 運転状態、故障診断、遠隔試験診断を識別します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] 不変 - このクラスのインスタンスは定数として扱えます。
 *            外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伊藤 正顕
 */
public final class SikibetuFlgConstants {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SikibetuFlgConstants.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 運転状態を表します。
     */
    public static final int OPERATION_STATE = 0;

    /**
     * 故障診断を表します。
     */
    public static final int TROUBLE_CHECK = 1;

    /**
     * 遠隔試験診断を表します。
     */
    public static final int REMOTE_TEST_CHECK = 2;

    /**
     * 自動遠隔試験診断を表します。
     */
    public static final int AUTO_REMOTE_TEST_CHECK = 3;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private SikibetuFlgConstants() {

    }
}

/*
 * $Log: SikibetuFlgConstants.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */