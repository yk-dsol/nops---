package jp.co.ntt_f.ops.client.operation.equipinfoget.checkinfodisp.checkinfodisp;

import jp.co.ntt_f.ops.client.base.gui.widgets.IFilterMenuTarget;


/**
 * <p>[概 要] メニューアイテム「診断情報」表示対象を表現するインターフェースです。</p>
 * <p>[詳 細] このインターフェースが実装する <code>#canVisibleCheckInfo()</code> メソッドが
 * 返す boolean 値によって<code>CheckInfoDispFilterPopupMenuItemCreator</code>
 * から作成されるアイテムが変化します。
 * <p />
 * canVisibleCheckInfo() が true のとき
 * <pre>
 * ┌─────┐
 * │定間隔計測│
 * ├─────┤
 * │運転状態  │
 * ├─────┤
 * │診断情報  │
 * ├─────┤
 * │hoge 1    │
 * ├─────┤
 * │hoge 2    │
 * </pre>
 * と表示され診断情報が選択時に
 * ＥＮＧ（ビル）アイテムが選択時 <code>#getCheckInfoDispReqCP()</code>
 * のメソッドを呼び出し
 * <pre>
 * CheckInfoDispCL frame = new CheckInfoDispCL();
 * frame.receiveParentParameter(target.getCheckInfoDispReqCP());
 * frame.show();
 * frame.toFront();
 * frame.displayCheckInfoDisp();
 * </pre>
 * 診断情報表示画面の表示（上記コード）を行います。
 * <p />
 * canVisibleCheckInfo() が false のとき
 * <pre>
 * ┌─────┐
 * │定間隔計測│
 * ├─────┤
 * │運転状態  │
 * ├─────┤
 * │hoge 1    │
 * ├─────┤
 * │hoge 2    │
 * </pre>
 * と表示され「診断情報」アイテムは表示されません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, JClass 6.3</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 * @see CheckInfoDispFilterPopupMenuItemCreator
 */
public interface ICheckInfoFilterMenuTarget extends IFilterMenuTarget {

    /**
     * 履歴情報格納変数です。
     */
    String rcsid = "$Id: ICheckInfoFilterMenuTarget.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";


    /**
     * <p>[概 要] メニューアイテム「診断情報」の表示可能フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 「診断情報」の表示可能フラグ
     */
    boolean canVisibleCheckInfo();


    /**
     * <p>[概 要] 診断情報表示画面受取パラメータを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 診断情報表示画面受取パラメータ
     */
    ICheckInfoDispCP getCheckInfoDispReqCP();
}

/*
 * $Log: ICheckInfoFilterMenuTarget.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */