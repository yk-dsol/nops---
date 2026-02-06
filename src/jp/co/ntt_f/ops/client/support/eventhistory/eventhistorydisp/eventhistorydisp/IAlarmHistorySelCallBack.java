package jp.co.ntt_f.ops.client.support.eventhistory.eventhistorydisp.eventhistorydisp;

/**
 * <p>[概 要] 警報履歴選択情報を受けるためのインターフェースです。</p>
 * <p>[詳 細] 警報一覧から選択された警報履歴情報を受け取る処理を行います。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 宋 万発
 */
public interface IAlarmHistorySelCallBack {

    /**
     * 履歴情報格納変数です。
     */
    String rcsid = "$Id: IAlarmHistorySelCallBack.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * <p>[概 要] 警報一覧から警報を選択した後のコールバックを行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param opsSbtCd 東西OPC識別CD
     * @param keihoId 警報ID
     */
    void alarmHistorySelCallBack(int opsSbtCd, long keihoId);

}

/*
 * $Log: IAlarmHistorySelCallBack.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */