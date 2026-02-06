package jp.co.ntt_f.ops.client.monitoring.monitoring.engmanageinfodisp.engmanageinfodisp;

import jp.co.ntt_f.ops.client.base.gui.widgets.IFilterMenuTarget;

/**
 * <p>[概 要] メニューアイテム「設備監視システム ＥＮＧ管理情報表示画面」表示対象を表現するインターフェースです。</p>
 * <p>[詳 細] このインターフェースが実装する <code>#canVisibleEngManageInfoDisp()</code> メソッドが
 * 返す boolean 値によって<code>EngManageInfoDispFilterPopupMenuItemCreator</code>
 * から作成されるアイテムが変化します。
 * <p />
 * canVisibleEngManageInfoDisp() が true のとき
 * <pre>
 * ┌──────────┐
 * │hoge 1              │
 * ├──────────┤
 * │hoge 2              │
 * ├──────────┤
 * │ＥＮＧ情報          │
 * ├──────────┤
 * │hoge 3              │
 * ├──────────┤
 * │hoge 4              │
 * </pre>
 * と表示されＥＮＧ管理情報が選択時に
 * ＥＮＧ管理情報表示アイテムが選択時 <code>#getEngManageInfoDispReqCP()</code>
 * のメソッドを呼び出し
 * <pre>
 * EngManageInfoDispCL frame = new EngManageInfoDispCL();
 * frame.setVisible(true);
 * frame.receiveParentParameter(target.getEngManageInfoDispReqCP());
 * frame.displayEngManageInfoDisp();
 * </pre>
 * ＥＮＧ管理情報表示画面の表示（上記コード）を行います。
 * <p />
 * canVisibleEngManageInfoDisp() が false のとき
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
 * と表示され「ＥＮＧ管理情報表示」アイテムは表示されません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 橋本 浩一
 * @see EngManageInfoDispFilterPopupMenuItemCreator
 */
public interface IEngManageInfoDispFilterMenuTarget extends IFilterMenuTarget {

    /**
     * 履歴情報格納変数です。
     */
    String rcsid = "$Id: IEngManageInfoDispFilterMenuTarget.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";


    /**
     * <p>[概 要] メニューアイテム「ＥＮＧ管理情報表示」の表示可能フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 「ＥＮＧ管理情報」の表示可能フラグ
     */
    boolean canVisibleA030100();


    /**
     * <p>[概 要] ＥＮＧ管理情報表示画面受取パラメータを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ＥＮＧ管理情報表示画面受取パラメータ
     */
    IEngManageInfoDispCP getEngManageInfoDispReqCP();

}

/*
 * $Log: IEngManageInfoDispFilterMenuTarget.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */