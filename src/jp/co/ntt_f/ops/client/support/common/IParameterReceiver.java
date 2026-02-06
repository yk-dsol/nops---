package jp.co.ntt_f.ops.client.support.common;

import jp.co.ntt_f.ops.client.base.gui.AbstractFrame;

/**
 * <p>[概 要] 前画面から画面間パラメータを受けるためのインターフェースです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 遠藤 充浩
 */
public interface IParameterReceiver {

    /**
     * 履歴情報格納変数です。
     */
    public static final String rcsid = "$Id: IParameterReceiver.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * <p>[概 要] 前画面からパラメータを受けます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param parameter 前画面から受け取った画面間パラメータ
     */
    public void receiveParameter(Object parameter);

    /**
     * <p>[概 要] 前画面のインスタンスとパラメータを受けます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param parentFrame 前画面のインスタンス
     * @param parameter 前画面から受け取った画面間パラメータ
     */
    public void receiveParameter(AbstractFrame parentFrame, Object parameter);
}

/*
 * $Log: IParameterReceiver.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
