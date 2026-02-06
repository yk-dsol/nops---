package jp.co.ntt_f.ops.client.operation.equipinfoget.regintmeasdisp.regintmeasdisp;

import jp.co.ntt_f.ops.client.base.gui.widgets.IFilterMenuTarget;


/**
 * <p>[概 要] メニューアイテム「定間隔計測表示」表示対象を表現するインターフェースです。</p>
 * <p>[詳 細] このインターフェースが実装する #canVisibleRegIntMeasDisp*** メソッドが
 * 返す boolean 値によって<code>RegIntMeasDispFilterPopupMenuItemCreator</code>
 * から作成されるアイテムが変化します。
 * <p />
 * すべての条件が true のとき
 * ビル <code>#canVisibleRegIntMeasDispBil()</code> true
 * 設備 <code>#canVisibleRegIntMeasDispEquip()</code> true
 * 蓄電池（ビル） <code>#canVisibleRegIntMeasDispStrgbat()</code> true
 * ＥＮＧ（ビル） <code>#canVisibleRegIntMeasDispEng()</code> true
 * <pre>
 * ┌─────┐
 * │定間隔計測│
 * ├─────┤
 * │運転状態  │
 * ├─────┤
 * │hoge 1    │
 * ├─────┤
 * │hoge 2    │
 * ├─────┤
 * │hoge 3    │
 * </pre>
 * と表示され定間隔計測が選択時に
 * <pre>
 * ┌─────┐┌───────┐
 * │定間隔計測 ?│ビル          │
 * ├─────┤├───────┤
 * │運転状態  ││設備          │
 * ├─────┤├───────┤
 * │hoge 1    ││蓄電池（ビル）│
 * ├─────┤├───────┤
 * │hoge 2    ││ＥＮＧ（ビル）│
 * ├─────┤└───────┘
 * │hoge 3    │
 * </pre>
 * 上記図のようにサブメニューが表示される。
 * <br />
 * サブメニューの
 * ビルアイテムが選択時 <code>#getCheckInfoDispCPBil()</code>
 * 設備アイテムが選択時 <code>#getCheckInfoDispCPEquip()</code>
 * 蓄電池（ビル）アイテムが選択時 <code>#getCheckInfoDispCPEng()</code>
 * ＥＮＧ（ビル）アイテムが選択時 <code>#getCheckInfoDispCPEng()</code>
 * のメソッドを呼び出し
 * <pre>
 * RegIntMeasDispCL frame = new RegIntMeasDispCL();
 * frame.setRegIntMeasDispCP(target.getCheckInfoDispCP*());
 * frame.show();
 * frame.toFront();
 * frame.displayCheckInfoDisp();
 * </pre>
 * 定間隔計測表示画面の表示（上記コード）を行います。
 * <p />
 * ビル,蓄電池（ビル）が true のとき
 * ビル <code>#canVisibleRegIntMeasDispBil()</code> true
 * 設備 <code>#canVisibleRegIntMeasDispEquip()</code> false
 * 蓄電池（ビル） <code>#canVisibleRegIntMeasDispStrgbat()</code> true
 * ＥＮＧ（ビル） <code>#canVisibleRegIntMeasDispEng()</code> false
 * <pre>
 * ┌─────┐┌───────┐
 * │定間隔計測 ?│ビル          │
 * ├─────┤├───────┤
 * │運転状態  ││蓄電池（ビル）│
 * ├─────┤└───────┘
 * │hoge 1    │
 * ├─────┤
 * │hoge 2    │
 * ├─────┤
 * │hoge 3    │
 * </pre>
 * 上記図のようにサブメニューが表示される。
 * <p />
 * サブメニューの
 * ビルアイテムが選択時 <code>#getCheckInfoDispCPBil()</code>
 * 蓄電池（ビル）アイテムが選択時 <code>#getCheckInfoDispCPEng()</code>
 * のメソッドを呼び出し
 * <pre>
 * RegIntMeasDispCL frame = new RegIntMeasDispCL();
 * frame.setRegIntMeasDispCP(target.getCheckInfoDispCP*());
 * frame.show();
 * frame.toFront();
 * frame.displayCheckInfoDisp();
 * </pre>
 * 定間隔計測表示画面の表示（上記コード）を行います。
 * <p />
 * ビルのみが true のとき
 * ビル <code>#canVisibleRegIntMeasDispBil()</code> true
 * 設備 <code>#canVisibleRegIntMeasDispEquip()</code> false
 * 蓄電池（ビル） <code>#canVisibleRegIntMeasDispStrgbat()</code> false
 * ＥＮＧ（ビル） <code>#canVisibleRegIntMeasDispEng()</code> false
 * <pre>
 * ┌─────┐
 * │定間隔計測│
 * ├─────┤
 * │運転状態  │
 * ├─────┤
 * │hoge 1    │
 * ├─────┤
 * │hoge 2    │
 * ├─────┤
 * │hoge 3    │
 * </pre>
 * <p />
 * 上記図のように表示されメニューの
 * 定間隔計測アイテム（ビル）が選択時 <code>#getCheckInfoDispCPBil()</code>
 * のメソッドを呼び出し
 * <pre>
 * RegIntMeasDispCL frame = new RegIntMeasDispCL();
 * frame.setRegIntMeasDispCP(target.getCheckInfoDispCPBil());
 * frame.show();
 * frame.toFront();
 * frame.displayCheckInfoDisp();
 * </pre>
 * 定間隔計測表示画面の表示（上記コード）を行います。
 * <p />
 * ＥＮＧ（ビル）のみが true のとき
 * ビル <code>#canVisibleRegIntMeasDispBil()</code> false
 * 設備 <code>#canVisibleRegIntMeasDispEquip()</code> false
 * 蓄電池（ビル） <code>#canVisibleRegIntMeasDispStrgbat()</code> false
 * ＥＮＧ（ビル） <code>#canVisibleRegIntMeasDispEng()</code> true
 * <pre>
 * ┌─────┐
 * │定間隔計測│
 * ├─────┤
 * │運転状態  │
 * ├─────┤
 * │hoge 1    │
 * ├─────┤
 * │hoge 2    │
 * ├─────┤
 * │hoge 3    │
 * </pre>
 * </pre>
 * <p />
 * 上記図のように表示されメニューの
 * 定間隔計測アイテム（ＥＮＧ（ビル））が選択時 <code>#canVisibleRegIntMeasDispEng()</code>
 * のメソッドを呼び出し
 * <pre>
 * RegIntMeasDispCL frame = new RegIntMeasDispCL();
 * frame.setRegIntMeasDispCP(canVisibleRegIntMeasDispEng());
 * frame.show();
 * frame.toFront();
 * frame.displayCheckInfoDisp();
 * </pre>
 * 定間隔計測表示画面の表示（上記コード）を行います。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, JClass 6.3</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 * @see RegIntMeasDispFilterPopupMenuItemCreator
 */
public interface IRegIntMeasDispFilterMenuTarget extends IFilterMenuTarget {

    /**
     * 履歴情報格納変数です。
     */
    String rcsid = "$Id: IRegIntMeasDispFilterMenuTarget.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";


    /**
     * <p>[概 要] メニューアイテム「定間隔計測」のサブメニューアイテム「ビル」表示可能フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サブメニューアイテム「ビル」の表示可能フラグ
     */
    boolean canVisibleRegIntMeasDispBil();


    /**
     * <p>[概 要] メニューアイテム「定間隔計測」のサブメニュー「設備」の表示可能フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サブメニューアイテム「設備」の表示可能フラグ
     */
    boolean canVisibleRegIntMeasDispEquip();


    /**
     * <p>[概 要] メニューアイテム「定間隔計測」のサブメニュー「蓄電池（ビル）」の表示可能フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サブメニューアイテム「蓄電池（ビル）」の表示可能フラグ
     */
    boolean canVisibleRegIntMeasDispStrgbat();


    /**
     * <p>[概 要] メニューアイテム「定間隔計測」のサブメニュー「ＥＮＧ（ビル）」の表示可能フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サブメニューアイテム「ＥＮＧ（ビル）」の表示可能フラグ
     */
    boolean canVisibleRegIntMeasDispEng();


    /**
     * <p>[概 要] 定間隔計測表示画面受取パラメータ「ビル」を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 定間隔計測表示画面受取パラメータ「ビル」
     */
    IRegIntMeasDispCP getCheckInfoDispCPBil();


    /**
     * <p>[概 要] 定間隔計測表示画面受取パラメータ「設備」を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 定間隔計測表示画面受取パラメータ「設備」
     */
    IRegIntMeasDispCP getCheckInfoDispCPEquip();


    /**
     * <p>[概 要] 定間隔計測表示画面受取パラメータ「蓄電池（ビル）」を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 定間隔計測表示画面受取パラメータ「蓄電池（ビル）」
     */
    IRegIntMeasDispCP getCheckInfoDispCPStrgbat();


    /**
     * <p>[概 要] 定間隔計測表示画面受取パラメータ「ＥＮＧ（ビル）」を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 定間隔計測表示画面受取パラメータ「ＥＮＧ（ビル）」
     */
    IRegIntMeasDispCP getCheckInfoDispCPEng();
}

/*
 * $Log: IRegIntMeasDispFilterMenuTarget.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */