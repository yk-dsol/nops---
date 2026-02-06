package jp.co.ntt_f.ops.client.support.eventhistory.eventhistorysrch.eventhistorysrch;

import jp.co.ntt_f.ops.client.base.gui.widgets.IFilterMenuTarget;

/**
 * <p>[概 要] ポップアップ表示対象を表現するインターフェースです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 遠藤 充浩
 */
public interface IEventHistoryFilterMenuTarget extends IFilterMenuTarget {

    /**
     * 履歴情報格納変数です。
     */
    String rcsid = "$Id: IEventHistoryFilterMenuTarget.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";


    /**
     * <p>[概 要] 「ビル」の表示可能フラグを返します。</p>
     * <p>[詳 細] フレームの表示判定ロジックを組み込んでください。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 表示 可／不可フラグ
     */
    boolean canVisibleEventHistorySrchClOfBill();

    /**
     * <p>[概 要] 次画面への画面間パラメータを返します。</p>
     * <p>[詳 細] 「ビル」用のパラメータを作成してください。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 画面間パラメータ
     * @see EventHistorySrchCP
     */
    EventHistorySrchCP getEventHistorySrchCpOfBill();

    /**
     * <p>[概 要] 「設備」の表示可能フラグを返します。</p>
     * <p>[詳 細] フレームの表示判定ロジックを組み込んでください。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 表示 可／不可フラグ
     */
    boolean canVisibleEventHistorySrchClOfEquip();

    /**
     * <p>[概 要] 次画面への画面間パラメータを返します。</p>
     * <p>[詳 細] 「設備」用のパラメータを作成してください。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 画面間パラメータ
     * @see EventHistorySrchCP
     */
    EventHistorySrchCP getEventHistorySrchCpOfEquip();
}

/*
 * $Log: IEventHistoryFilterMenuTarget.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
