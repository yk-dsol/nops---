package jp.co.ntt_f.ops.client.common.gui.menu;

import jp.co.ntt_f.ops.client.base.gui.widgets.IFilterMenuTarget;


/**
 * <p>[概 要] メニューアイテム「周知連絡」表示対象を表現するインターフェースです。</p>
 * <p>[詳 細] このインターフェースが実装する #canVisibleComknowRgltInfo*** メソッドが
 * 返す boolean 値によって<code>ComknowRgltInfoFilterPopupMenuItemCreator</code>
 * から作成されるアイテムが変化します。
 * <p />
 * すべての条件が true のとき
 * ビル <code>#canVisibleComknowRgltInfoBil()</code> true
 * 設備 <code>#canVisibleComknowRgltInfoEquip()</code> true
 * <pre>
 * ┌─────┐
 * │定間隔計測│
 * ├─────┤
 * │運転状態  │
 * ├─────┤
 * │周知連絡  │
 * ├─────┤
 * │hoge 1    │
 * ├─────┤
 * │hoge 2    │
 * </pre>
 * と表示され周知連絡が選択時に
 * <pre>
 * ┌─────┐
 * │定間隔計測│
 * ├─────┤
 * │運転状態  │
 * ├─────┤┌───────┐
 * │周知連絡  →│ビル          │
 * ├─────┤├───────┤
 * │hoge 2    ││設備          │
 * ├─────┤└───────┘
 * │hoge 3    │
 * </pre>
 * 上記図のようにサブメニューが表示される。
 * <br />
 * サブメニューの
 * ビルアイテムが選択時 <code>#getCheckInfoDispCPBil()</code>
 * 設備アイテムが選択時 <code>#getCheckInfoDispCPEquip()</code>
 * のメソッドを呼び出し
 * <pre>
 * ComknowRgltInfoCL frame = new ComknowRgltInfoCL();
 * frame.setComknowRgltInfoCP(target.getCheckInfoDispCP*());
 * frame.show();
 * frame.toFront();
 * frame.displayCheckInfoDisp();
 * </pre>
 * 周知連絡画面の表示（上記コード）を行います。
 * <p />
 * ＥＮＧ（ビル）のみが true のとき
 * ビル <code>#canVisibleComknowRgltInfoBil()</code> false
 * 設備 <code>#canVisibleComknowRgltInfoEquip()</code> false
 * <pre>
 * ┌─────┐
 * │定間隔計測│
 * ├─────┤
 * │運転状態  │
 * ├─────┤
 * │周知連絡  │
 * ├─────┤
 * │hoge 1    │
 * ├─────┤
 * │hoge 2    │
 * </pre>
 * <p />
 * 上記図のように表示されメニューの
 * 定間隔計測アイテム（ビル）が選択時 <code>#canVisibleComknowRgltInfoBil()</code>
 * のメソッドを呼び出し
 * <pre>
 * ComknowRgltInfoCL frame = new ComknowRgltInfoCL();
 * frame.setComknowRgltInfoCP(canVisibleComknowRgltInfoBil());
 * frame.show();
 * frame.toFront();
 * frame.displayCheckInfoDisp();
 * </pre>
 * 周知連絡画面の表示（上記コード）を行います。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 * @see ComknowRgltInfoFilterPopupMenuItemCreator
 */
public interface IComknowRgltInfoFilterMenuTarget extends IFilterMenuTarget {

    /**
     * 履歴情報格納変数です。
     */
    String rcsid = "$Id: IComknowRgltInfoFilterMenuTarget.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";


    /**
     * <p>[概 要] メニューアイテム「周知連絡」のサブメニュー「ビル」の表示可能フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サブメニューアイテム「ビル」の表示可能フラグ
     */
    boolean canVisibleComknowRgltInfoBil();


    /**
     * <p>[概 要] メニューアイテム「周知連絡」のサブメニュー「設備」の表示可能フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サブメニューアイテム「設備」の表示可能フラグ
     */
    boolean canVisibleComknowRgltInfoEquip();


    /**
     * <p>[概 要] 保守支援WebB・周知・規制情報受取パラメータ「ビル」を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 保守支援WebB・周知・規制情報受取パラメータ「ビル」
     */
    IComknowRgltInfoCP getComknowRgltInfoCPBil();


    /**
     * <p>[概 要] 保守支援WebB・周知・規制情報受取パラメータ「設備」を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 保守支援WebB・周知・規制情報受取パラメータ「設備」
     */
    IComknowRgltInfoCP getComknowRgltInfoCPEquip();
}

/*
 * $Log: IComknowRgltInfoFilterMenuTarget.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */