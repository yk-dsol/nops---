package jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.bilsttndetail;

import jp.co.ntt_f.ops.client.base.gui.widgets.IFilterMenuTarget;


/**
 * <p>[概 要] ポップアップ表示対象を表現するインターフェースです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 辻本 雅章
 */
public interface IBilSttnDetailFilterMenuTarget extends IFilterMenuTarget {

    /**
     * 履歴情報格納変数です。
     */
    String rcsid = "$Id: IBilSttnDetailFilterMenuTarget.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * <p>[概 要] メニューアイテム「ビル状況詳細表示」の表示可能フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 「ビル状況詳細表示」の表示可能フラグ
     */
    boolean canVisibleBilID();

    /**
     * <p>[概 要] ビル状況詳細表示画面受取パラメータを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル状況詳細表示画面受取パラメータ
     */
    IBilSttnDetailCP getBilSttnDetailCp();

}

/*
 * $Log: IBilSttnDetailFilterMenuTarget.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
