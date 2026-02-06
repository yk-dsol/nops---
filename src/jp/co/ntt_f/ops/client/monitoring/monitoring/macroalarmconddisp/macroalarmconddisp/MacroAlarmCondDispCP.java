package jp.co.ntt_f.ops.client.monitoring.monitoring.macroalarmconddisp.macroalarmconddisp;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;

/**
 * <p>[概 要] マクロ警報条件表示画面への画面間パラメータクラスです。</p>
 * <p>[詳 細] マクロ警報条件表示画面へ値を渡すためのクラスです。</p>
 * <p>[備 考] 各項目の値はマクロ警報条件表示を呼ぶ側で設定を行います。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 久保 崇
 */
public class MacroAlarmCondDispCP implements IMacroAlarmCondDispCP {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MacroAlarmCondDispCP.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 東西ＯＰＣ識別ＣＤです。
     */
    private int eandwOpCDistingCD = NullValueConstants.INT_NULL;

    /**
     * ブロック支店ＣＤです。
     */
    private int blockBranchCD = NullValueConstants.INT_NULL;

    /**
     * 県域支店ＣＤです。
     */
    private int kenikiBranchCD = NullValueConstants.INT_NULL;

    /**
     * サービスセンタＣＤです。
     */
    private int scCD = NullValueConstants.INT_NULL;

    /**
     * 警報履歴IDです。
     */
    private long alarmHistoryID = NullValueConstants.LONG_NULL;

    /**
     * ビルＩＤです。
     */
    private String billID;

    /**
     * <p>[概 要] 東西ＯＰＣ識別ＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 東西ＯＰＣ識別ＣＤ
     */
    public int getA070100EandwOpcDistingCd() {
        return eandwOpCDistingCD;
    }

    /**
     * <p>[概 要] 東西ＯＰＣ識別ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEandwOpCDistingCD 東西ＯＰＣ識別ＣＤ
     */
    public void setA070100eandwOpCDistingCD(int newEandwOpCDistingCD) {
        eandwOpCDistingCD = newEandwOpCDistingCD;
    }

    /**
     * <p>[概 要] 警報履歴ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAlarmHistoryID 警報履歴ＩＤ
     */
    public void setA070100AlarmHistoryID(long newAlarmHistoryID) {
        alarmHistoryID = newAlarmHistoryID;
    }

    /**
     * <p>[概 要] 警報履歴ＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報履歴ＩＤ
     */
    public long getA070100AlarmHistoryID() {
        return alarmHistoryID;
    }

    /**
     * <p>[概 要] ブロック支店ＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ブロック支店ＣＤ
     */
    public int getBlockBranchCD() {
        return blockBranchCD;
    }

    /**
     * <p>[概 要] ブロック支店ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBlockBranchCD ブロック支店ＣＤ
     */
    public void setBlockBranchCD(int newBlockBranchCD) {
        blockBranchCD = newBlockBranchCD;
    }

    /**
     * <p>[概 要] 県域支店ＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域支店ＣＤ
     */
    public int getkenikiBranchCD() {
        return kenikiBranchCD;
    }

    /**
     * <p>[概 要] 県域支店ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKenikiBranchCD 県域支店ＣＤ
     */
    public void setkenikiBranchCD(int newKenikiBranchCD) {
        kenikiBranchCD = newKenikiBranchCD;
    }

    /**
     * <p>[概 要] サービスセンタＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サービスセンタＣＤ
     */
    public int getscCD() {
        return scCD;
    }

    /**
     * <p>[概 要] サービスセンタＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newscCD サービスセンタＣＤ
     */
    public void setscCD(int newscCD) {
        scCD = newscCD;
    }

    /**
     * <p>[概 要] ビルＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルＩＤ
     */
    public String getA070100BillID() {
        return billID;
    }
    /**
     * <p>[概 要] ビルＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillID ビルＩＤ
     */
    public void setA070100BillID(String newBillID) {
        billID = newBillID;
    }

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {
        StringBuffer sb = new StringBuffer();

        sb.append("eandwOpCDistingCD = ");
        sb.append(eandwOpCDistingCD);
        sb.append(", alarmHistoryID = ");
        sb.append(alarmHistoryID);
        sb.append(", blockBranchCD = ");
        sb.append(blockBranchCD);
        sb.append(", kenikiBranchCD = ");
        sb.append(kenikiBranchCD);
        sb.append(", scCD = ");
        sb.append(scCD);
        sb.append(", billID = ");
        sb.append(billID);

        return sb.toString();
    }

}

/*
 * $Log: MacroAlarmCondDispCP.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
