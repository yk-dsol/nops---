package jp.co.ntt_f.ops.base.services.timer;

/**
 * <p>[概 要] 時間間隔を表すオブジェクトのインターフェースです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 */
public interface ITimeSpan {

    /**
     * 履歴情報格納変数です。
     */
    String rcsid = "$Id: ITimeSpan.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * <p>[概 要] 時間間隔をミリ秒で表現した値を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 時間間隔をミリ秒で表現した値
     */
    long toMillis();

}

/*
 * $Log: ITimeSpan.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
