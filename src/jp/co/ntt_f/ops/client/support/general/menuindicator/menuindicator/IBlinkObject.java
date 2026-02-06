package jp.co.ntt_f.ops.client.support.general.menuindicator.menuindicator;

/**
 * <p>[概 要] 点滅可能なオブジェクトを表します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 遠藤 充浩
 */
public interface IBlinkObject {

    /**
     * 履歴情報格納変数です。
     */
    String rcsid = "$Id: IBlinkObject.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 停止状態を表します。
     */
    static final int STATE_STOP = 0;

    /**
     * 点灯状態を表します。
     */
    static final int STATE_LIGHTUP = 1;

    /**
     * 消灯状態を表します。
     */
    static final int STATE_BLACKOUT = 2;

    /**
     * <p>[概 要] 点滅可能な場合点滅を一回行ないます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    void blink();

    /**
     * <p>[概 要] 引数を元にして点灯状態を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param state 状態区分
     */
    void blink(int state);

    /**
     * <p>[概 要] 停止状態にします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    void stop();
}

/*
 * $Log: IBlinkObject.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */