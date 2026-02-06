package jp.co.ntt_f.ops.client.common.transitioncontrol;

import jp.co.ntt_f.ops.client.base.gui.AbstractFrame;

/**
 * <p>[概 要] 起動に制限がある画面の起動状態を管理するインタフェースです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/06/15 CWK2-0048 PT2対応。</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/06/15 和泉 龍 初版
 */
interface IStatManage {

    /**
     * 履歴情報格納変数です。
     */
    public static final String rcsid = "$Id: IStatManage.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * <p>[概 要] 同一条件で、起動状態の画面があれば取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param fromCL 起動元画面
     * @param data 生成判定に使用するデータ
     * @return 同一条件で、起動状態の画面があればその画面、なければnull
     * @throws TransitionException 起動状態取得に失敗した場合
     */
    public abstract AbstractFrame get(AbstractFrame fromCL,
            ITransitionControlData data) throws TransitionException;

    /**
     * <p>[概 要] 画面を起動状態に設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param fromCL 起動元画面
     * @param toCL 起動状態を設定する画面
     * @param data 生成判定に使用するデータ
     * @throws TransitionException 起動状態設定に失敗した場合
     */
    public abstract void set(AbstractFrame fromCL, AbstractFrame toCL,
            ITransitionControlData data) throws TransitionException;

    /**
     * <p>[概 要] 画面の起動状態を解除します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param toCL 画面
     */
    public abstract void remove(AbstractFrame toCL);
}

/*
 * $Log: IStatManage.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */