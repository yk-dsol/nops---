package jp.co.ntt_f.ops.measurement.bizcomponent.equipinfoget.fixtimemeasextr.fixtimemeasextr;

import java.text.SimpleDateFormat;
import java.util.Date;

import jp.co.ntt_f.ops.base.message.eis.AbstractNodeMessage;
import jp.co.ntt_f.ops.base.message.timer.AbstractTimeoutMessage;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;

/**
 * <p>[概 要] タイマ開始要求タイムアウト電文です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 藤本 薫
 */
public final class TimerStartReqBO extends AbstractTimeoutMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TimerStartReqBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 開始を表す要求区分です。
     */
    public static final int REQDIV_START = 1;

    /**
     * 変更を表す要求区分です。
     */
    public static final int REQDIV_CHG = 2;

    /**
     * 終了を表す要求区分です。
     */
    public static final int REQDIV_END = 3;

    /**
     * リトライ開始要求を表す要求区分です。
     */
    public static final int REQDIV_RESTART_REQ = 4;

    /**
     * リトライ変更要求を表す要求区分です。
     */
    public static final int REQDIV_RECHG_REQ = 5;

    /**
     * 要求区分です。
     */
    private int reqDiv = NullValueConstants.INT_NULL;

    /**
     * 定時計測スケジュールIDです。
     */
    private long teijiScheId = NullValueConstants.LONG_NULL;

    /**
     * 起動開始時間です。
     */
    private Date startTime;

    /**
     * 送信電文です。
     */
    private AbstractNodeMessage[] sendMessage;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public TimerStartReqBO() {
    }

    /**
     * <p>[概 要] 要求区分を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 要求区分
     */
    public int getReqDiv() {
        return reqDiv;
    }

    /**
     * <p>[概 要] 要求区分を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newReqDiv 要求区分
     */
    public void setReqDiv(int newReqDiv) {
        reqDiv = newReqDiv;
    }

    /**
     * <p>[概 要] 定時計測スケジュールIDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 定時計測スケジュールID
     */
    public long getTeijiScheId() {
        return teijiScheId;
    }

    /**
     * <p>[概 要] 定時計測スケジュールIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTeijiScheId 定時計測スケジュールID
     */
    public void setTeijiScheId(long newTeijiScheId) {
        teijiScheId = newTeijiScheId;
    }

    /**
     * <p>[概 要] 起動開始時間を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 起動開始時間
     */
    public Date getStartTime() {
        return startTime;
    }

    /**
     * <p>[概 要] 起動開始時間を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newStartTime 起動開始時間
     */
    public void setStartTime(Date newStartTime) {
        startTime = newStartTime;
    }

    /**
     * <p>[概 要] 送信電文を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 送信電文
     */
    public AbstractNodeMessage[] getSendMessage() {
        return sendMessage;
    }

    /**
     * <p>[概 要] 送信電文を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSendMessage 送信電文
     */
    public void setSendMessage(AbstractNodeMessage[] newSendMessage) {
        sendMessage = newSendMessage;
    }

    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        SimpleDateFormat df = new SimpleDateFormat("yyyy/MM/dd HH:mm:ss");

        StringBuffer sb = new StringBuffer();

        sb.append(super.toString());
        sb.append(", reqDiv = ");
        sb.append(reqDiv);
        sb.append(", teijiScheId = ");
        sb.append(teijiScheId);
        sb.append(", startTime = ");
        sb.append(df.format(startTime));
        sb.append(", sendMessage = ");
        if (sendMessage != null) {
            sb.append("{");
            for (int i = 0; i < sendMessage.length; i++) {
                if (i > 0) {
                    sb.append(", ");
                }
                sb.append("[");
                sb.append(i);
                sb.append("] = ");
                sb.append(sendMessage[i]);
            }
            sb.append("}");
        } else {
            sb.append(sendMessage);
        }

        return sb.toString();

    }

}

/*
 * $Log: TimerStartReqBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
