package jp.co.ntt_f.ops.client.monitoring.monitoring.powerfailinfodisp.powerfailinfodisp;

import jp.co.ntt_f.ops.client.base.gui.widgets.IFilterMenuTarget;

/**
 * <p>[概 要] メニューアイテム「設備監視システム 停電情報表示画面」表示対象を表現するインターフェースです。</p>
 * <p>[詳 細] このインターフェースが実装する <code>#canVisibleA040100()</code> メソッドが
 * 返す boolean 値によって<code>PowerfailInfoDispFilterPopupMenuItemCreator</code>
 * から作成されるアイテムが変化します。
 * <p />
 * canVisibleA040100() が true のとき
 * <pre>
 * ┌──────────┐
 * │hoge 1              │
 * ├──────────┤
 * │hoge 2              │
 * ├──────────┤
 * │停電情報            │
 * ├──────────┤
 * │hoge 3              │
 * ├──────────┤
 * │hoge 4              │
 * </pre>
 * と表示され停電情報表示が選択時に
 * 停電情報表示アイテムが選択時 <code>#getPowerfailInfoDispReqCP()</code>
 * のメソッドを呼び出し
 * <pre>
 * PowerfailInfoDispCL frame = new PowerfailInfoDispCL();
 * frame.setVisible(true);
 * frame.receiveParentParameter(target.getPowerfailInfoDispReqCP());
 * frame.displayPowerfailInfoDisp();
 * </pre>
 * 停電情報表示画面の表示（上記コード）を行います。
 * <p />
 * canVisibleA040100() が false のとき
 * <pre>
 * ┌──────────┐
 * │hoge 1              │
 * ├──────────┤
 * │hoge 2              │
 * ├──────────┤
 * │hoge 3              │
 * ├──────────┤
 * │hoge 4              │
 * </pre>
 * と表示され「停電情報表示」アイテムは表示されません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 田島 邦彦
 * @see PowerfailInfoDispFilterPopupMenuItemCreator
 */
public interface IPowerfailInfoDispFilterMenuTarget extends IFilterMenuTarget {

    /**
     * 履歴情報格納変数です。
     */
    String rcsid = "$Id: IPowerfailInfoDispFilterMenuTarget.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * <p>[概 要] メニューアイテム「停電情報表示」の表示可能フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 「停電情報表示」の表示可能フラグ
     */
    boolean canVisibleA040100();

    /**
     * <p>[概 要] 停電情報表示画面受取パラメータを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 停電情報表示画面受取パラメータ
     */
    IPowerfailInfoDispCP getPowerfailInfoDispReqCP();

}

/*
 * $Log: IPowerfailInfoDispFilterMenuTarget.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */