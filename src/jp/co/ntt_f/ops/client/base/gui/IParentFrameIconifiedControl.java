package jp.co.ntt_f.ops.client.base.gui;

/**
 * <p>[概 要] 親画面の最小化を制御するためのインターフェースです。</p>
 * <p>[詳 細] 子画面の最小化を制御する際に、親画面の最小化も連動して制御します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/05/19 CWK2-0097FC 対応により追加。</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/05/19 西村 正英 初版
 */
public interface IParentFrameIconifiedControl {

    /**
     * 履歴情報格納変数です。
     */
    String rcsid = "$Id: IParentFrameIconifiedControl.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * <p>[概 要] 親画面を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 親画面
     */
    AbstractFrame getParentFrame();
}

/*
 * $Log: IParentFrameIconifiedControl.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */