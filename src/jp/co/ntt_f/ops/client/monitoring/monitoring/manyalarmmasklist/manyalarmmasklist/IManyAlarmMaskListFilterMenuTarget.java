package jp.co.ntt_f.ops.client.monitoring.monitoring.manyalarmmasklist.manyalarmmasklist;

import jp.co.ntt_f.ops.client.base.gui.widgets.IFilterMenuTarget;

/**
 * <p>[概 要] メニューアイテム「多発警報マスク一覧画面」表示対象を表現するインターフェースです。</p>
 * <p>[詳 細] このインターフェースが実装する <code>#canVisibleA060100()</code> メソッドが
 * 返す boolean 値によって<code>ManyAlarmMaskListFilterPopupMenuItemCreator</code>
 * から作成されるアイテムが変化します。
 * <p />
 * canVisibleA060100() が true のとき
 * <pre>
 * ┌──────────┐
 * │hoge 1              │
 * ├──────────┤
 * │hoge 2              │
 * ├──────────┤
 * │多発警報一覧        │
 * ├──────────┤
 * │hoge 3              │
 * ├──────────┤
 * │hoge 4              │
 * </pre>
 * と表示され多発警報マスク一覧が選択時に
 * 多発警報マスク一覧表示アイテムが選択時 <code>#getManyAlarmMaskListReqCP()</code>
 * のメソッドを呼び出し
 * <pre>
 * ManyAlarmMaskListCL frame = new ManyAlarmMaskListCL();
 * frame.setVisible(true);
 * frame.receiveParentParameter(target.getManyAlarmMaskListReqCP());
 * frame.displayManyAlarmMaskList();
 * </pre>
 * 多発警報マスク一覧画面の表示（上記コード）を行います。
 * <p />
 * canVisibleA060100() が false のとき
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
 * と表示され「多発警報マスク一覧」アイテムは表示されません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 橋本 浩一
 * @see ManyAlarmMaskListFilterPopupMenuItemCreator
 */
public interface IManyAlarmMaskListFilterMenuTarget extends IFilterMenuTarget {

    /**
     * 履歴情報格納変数です。
     */
    String rcsid = "$Id: IManyAlarmMaskListFilterMenuTarget.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * <p>[概 要] メニューアイテム「多発警報マスク一覧」の表示可能フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 「多発警報マスク一覧」の表示可能フラグ
     */
    boolean canVisibleA060100();

    /**
     * <p>[概 要] 多発警報マスク一覧表示画面受取パラメータを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 多発警報マスク一覧表示画面受取パラメータ
     */
    IManyAlarmMaskListCP getManyAlarmMaskListReqCP();

}

/*
 * $Log: IManyAlarmMaskListFilterMenuTarget.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */