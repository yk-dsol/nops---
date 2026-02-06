package jp.co.ntt_f.ops.message.cs.monitoring.macroalarmconddisp.macroalarmconddisp;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;

/**
 * <p>[概 要] マクロ警報情報表示の要求電文クラスです。</p>
 * <p>[詳 細] マクロ警報情報表示の要求のためのＣＳ電文クラスです。
 *            マクロ警報情報表示の要求がこのクラスを通じてサーバ側へ渡されます。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 久保 崇
 */
public class MacroAlarmReqMsgBO extends AbstractCsMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MacroAlarmReqMsgBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 警報確認の電文IDです。
     */
    public static final String MACRO_ALARM_COND_DISP_MESSAGE_ID = "BA19001";

    /**
     * 警報履歴IDです。
     */
    private long alarmHistoryID = NullValueConstants.LONG_NULL;

    /**
     * ビルＩＤです。
     */
    private String billID = null;

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public MacroAlarmReqMsgBO() {
        super();
    }

    /**
     * <p>[概 要] 警報履歴ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAlarmHistoryID 警報履歴ＩＤ
     */
    public void setAlarmHistoryID(long newAlarmHistoryID) {
        alarmHistoryID = newAlarmHistoryID;
    }

    /**
     * <p>[概 要] 警報履歴ＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報履歴ＩＤ
     */
    public long getAlarmHistoryID() {
        return alarmHistoryID;
    }

    /**
     * <p>[概 要] ビルIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillID ビルID
     */
    public void setBuillID(String newBillID) {
        billID = newBillID;
    }
    /**
     * <p>[概 要] ビルIDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルID
     */
    public String getBillID() {
        return billID;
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
        sb.append(", alarmHistoryID = ");
        sb.append(alarmHistoryID);
        sb.append(", billID = ");
        sb.append(billID);

        return sb.toString();
    }
}

/*
 * $Log: MacroAlarmReqMsgBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */