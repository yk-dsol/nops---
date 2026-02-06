package jp.co.ntt_f.ops.client.support.eventhistory.common;

import jp.co.ntt_f.ops.client.support.eventhistory.eventhistorysrch.eventhistorysrch.EventHistorySrchDialog;

/**
 * <p>[概 要] サーバ通信結果ダイアログを表示ためのインターフェースです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 千葉 哲也
 */
public interface IEventMsgDialogCallBack {

    /**
     * 履歴情報格納変数です。
     */
    public static final String rcsid = "$Id: IEventMsgDialogCallBack.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * <p>[概 要] 結果ダイアログを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ダイアログ
     */
    public EventHistorySrchDialog resultEventDialog();
}

/*
 * $Log: IEventMsgDialogCallBack.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
