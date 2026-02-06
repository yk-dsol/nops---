package jp.co.ntt_f.ops.client.common.transitioncontrol;

import jp.co.ntt_f.ops.client.base.gui.AbstractFrame;

/**
 * <p>[概 要] 1端末辺り、1画面しか開けない画面の起動状態を管理するクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/06/15 CWK2-0048 PT2対応。</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/06/15 和泉 龍 初版
 */
final class TermStatManage implements IStatManage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TermStatManage.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 起動している画面です。
     */
    private AbstractFrame frame = null;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public TermStatManage() {
    }

    /**
     * <p>[概 要] 同一条件で、起動状態の画面があれば取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param fromCL 起動元画面
     * @param data 生成判定に使用するデータ
     * @return 同一条件で、起動状態の画面があればその画面、なければnull
     */
    public AbstractFrame get(AbstractFrame fromCL, ITransitionControlData data) {
        return frame;
    }

    /**
     * <p>[概 要] 画面を起動状態に設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param fromCL 起動元画面
     * @param toCL 起動状態を設定する画面
     * @param data 生成判定に使用するデータ
     */
    public void set(AbstractFrame fromCL, AbstractFrame toCL, ITransitionControlData data) {
        frame = toCL;
    }

    /**
     * <p>[概 要] 画面の起動状態を解除します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param toCL 画面
     */
    public void remove(AbstractFrame toCL) {
        frame = null;
    }
}

/*
 * $Log: TermStatManage.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */