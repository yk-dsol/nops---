package jp.co.ntt_f.ops.client.common.gui.menu;

import jp.co.ntt_f.ops.client.base.gui.widgets.IFilterMenuTarget;


/**
 * <p>[概 要] メニューアイテム「作業警報判別」表示対象を表現するインターフェースです。</p>
 * <p>[詳 細] このインターフェースが実装する <code>#canVisibleWorkAlarmJudge()</code> メソッドが
 * 返す boolean 値によって<code>WorkAlarmJudgeFilterPopupMenuItemCreator</code>
 * から作成されるアイテムが変化します。
 * <p />
 * canVisibleWorkAlarmJudge() が true のとき
 * <pre>
 * ┌──────┐
 * │定間隔計測  │
 * ├──────┤
 * │運転状態    │
 * ├──────┤
 * │作業警報判別│
 * ├──────┤
 * │hoge 1      │
 * ├──────┤
 * │hoge 2      │
 * </pre>
 * と表示されます。
 * <p />
 * canVisibleWorkAlarmJudge() が false のとき
 * <pre>
 * ┌──────┐
 * │定間隔計測  │
 * ├──────┤
 * │運転状態    │
 * ├──────┤
 * │hoge 1      │
 * ├──────┤
 * │hoge 2      │
 * </pre>
 * と表示され「作業警報判別」アイテムは表示されません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE8</p>
 * <p>[履 歴] 2020/02/04 III-V2-1 新規</p>
 * <p>Copyright(c) 2020 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision$</p>
 * @author 2020/02/04 鈴木 蒼也 III-V2-1 新規
 * @see WorkAlarmJudgeFilterPopupMenuItemCreator
 */
public interface IWorkAlarmJudgeFilterMenuTarget extends IFilterMenuTarget {

    /**
     * 履歴情報格納変数です。
     */
    String rcsid = "$Id$";


    /**
     * <p>[概 要] メニューアイテム「作業警報判別」の表示可能フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 「作業警報判別」の表示可能フラグ
     */
    boolean canVisibleWorkAlarmJudge();


    /**
     * <p>[概 要] 作業警報判別機能受取パラメータを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 作業警報判別機能受取パラメータ
     */
    IWorkAlarmJudgeCP getWorkAlarmJudgeCP();
}

/*
 * $Log$
 */