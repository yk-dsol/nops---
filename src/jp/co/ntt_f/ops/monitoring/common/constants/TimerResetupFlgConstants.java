package jp.co.ntt_f.ops.monitoring.common.constants;

/**
 * <p>[概 要] タイマ再設定フラグの定義クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 榎本 只広
 */
public final class TimerResetupFlgConstants {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TimerResetupFlgConstants.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 削除（異常）を表します。
     */
    public static final int DELETE_TRBL = 0;

    /**
     * 更新を表します。
     */
    public static final int UPDATE_NORMAL = 1;

    /**
     * 削除（正常）を表します。
     */
    public static final int DELETE_NORMAL = 2;

    /**
     * 対象外
     */
    public static final int NON_TARGET = 3;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] インスタンス生成不可です。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private TimerResetupFlgConstants() {
    }

}

/*
 * $Log: TimerResetupFlgConstants.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
