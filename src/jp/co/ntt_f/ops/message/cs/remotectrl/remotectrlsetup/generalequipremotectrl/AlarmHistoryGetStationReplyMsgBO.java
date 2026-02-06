package jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.generalequipremotectrl;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;


/**
 * <p>[概 要] 警報履歴取得常駐応答電文です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2 WebLogic8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伊藤 正顕
 */
public class AlarmHistoryGetStationReplyMsgBO extends AbstractCsMessage implements
                IReplyAlarmHistoryGetParamBO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AlarmHistoryGetStationReplyMsgBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ビル警報表示件数です。
     */
    private int billAlarmDispCount = 0;

    /**
     * ビル警報表示情報です。
     */
    private BillAlarmDispInfo[] billAlarmDispInfo = null;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public AlarmHistoryGetStationReplyMsgBO() {

        super();
    }


    /**
     * <p>[概 要] コピーコンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param requestMessage 要求電文
     */
    public AlarmHistoryGetStationReplyMsgBO(AbstractCsMessage requestMessage) {

        super(requestMessage);
    }


    /**
     * <p>[概 要] ビル警報表示件数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル警報表示件数
     */
    public int getBillAlarmDispCount() {

        return billAlarmDispCount;
    }


    /**
     * <p>[概 要] ビル警報表示件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillAlarmDispCount ビル警報表示件数
     */
    public void setBillAlarmDispCount(int newBillAlarmDispCount) {

        billAlarmDispCount = newBillAlarmDispCount;
    }


    /**
     * <p>[概 要] ビル警報表示情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル警報表示情報
     */
    public BillAlarmDispInfo[] getBillAlarmDispInfo() {

        return billAlarmDispInfo;
    }


    /**
     * <p>[概 要] ビル警報表示情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillAlarmDispInfo ビル警報表示情報
     */
    public void setBillAlarmDispInfo(BillAlarmDispInfo[] newBillAlarmDispInfo) {

        billAlarmDispInfo = newBillAlarmDispInfo;
    }


    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();
        sb.append(super.toString());
        sb.append(", billAlarmDispCount = ");
        sb.append(billAlarmDispCount);
        if (billAlarmDispInfo != null) {
            sb.append(", {billAlarmDispInfo[0] = {");
            sb.append(billAlarmDispInfo[0].toString(0));
            sb.append("}");
            for (int i = 1; i < billAlarmDispInfo.length; i++) {
                sb.append(", billAlarmDispInfo[" + i + "] = {");
                sb.append(billAlarmDispInfo[i].toString(i));
                sb.append("}");
            }
            sb.append("}");
        } else {
            sb.append(", billAlarmDispInfo = ");
            sb.append(billAlarmDispInfo);
        }
        return sb.toString();
    }
}

/*
 * $Log: AlarmHistoryGetStationReplyMsgBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */