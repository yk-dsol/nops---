package jp.co.ntt_f.ops.client.common.transitioncontrol;

import jp.co.ntt_f.ops.client.base.gui.AbstractFrame;

/**
 * <p>[概 要] 既に画面が起動されていることを示すためにスローされます。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/06/15 CWK2-0048 PT2対応。</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/06/15 和泉 龍 初版
 */
public class AlreadyCreatedException extends Exception {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AlreadyCreatedException.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 既に起動されていた画面です。
     */
    private AbstractFrame openedFrame;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public AlreadyCreatedException() {
        super();
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param message 詳細メッセージ
     */
    public AlreadyCreatedException(String message) {
        super(message);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param message 詳細メッセージ
     * @param cause 原因
     */
    public AlreadyCreatedException(String message, Throwable cause) {
        super(message, cause);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param cause 原因
     */
    public AlreadyCreatedException(Throwable cause) {
        super(cause);
    }

    /**
     * <p>[概 要] 既に起動されていた画面を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param frame 画面
     */
    void setFrame(AbstractFrame frame) {
        openedFrame = frame;
    }

    /**
     * <p>[概 要] 既に起動されていた画面を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 画面
     */
    AbstractFrame getFrame() {
        return openedFrame;
    }
}

/*
 * $Log: AlreadyCreatedException.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */