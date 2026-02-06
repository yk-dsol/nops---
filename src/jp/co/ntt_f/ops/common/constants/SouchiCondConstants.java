package jp.co.ntt_f.ops.common.constants;

/**
 * <p>[概 要] 装置状態の定数定義クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] 不変 - このクラスのインスタンスは定数として扱えます。
 *           外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 島田 文男
 */
public final class SouchiCondConstants {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SouchiCondConstants.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 停止中（エンジン）、放電なし（蓄電池）を表します。
     */
    public static final int STOP = 0;

    /**
     * 運転中（エンジン）、放電中（蓄電池）を表します。
     */
    public static final int RUNNING = 1;

    /**
     * 運転中・放電中の発生時刻が不明 を表します。
     */
    public static final int RUNNING_UNKNOWN = 2;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private SouchiCondConstants() {

    }

}

/*
 * $Log: SouchiCondConstants.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
