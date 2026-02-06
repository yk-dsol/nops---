package jp.co.ntt_f.ops.client.monitoring.monitoring.macroalarmconddisp.macroalarmconddisp;

/**
 * <p>[概 要] マクロ警報条件表示画面への画面間パラメータを表現するインターフェースです。</p>
 * <p>[詳 細] マクロ警報条件表示画面へ値を渡すためのインターフェースクラスです。</p>
 * <p>[備 考] 各項目の値は警報条件表示を呼ぶ側で設定を行います。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 久保 崇
 */
public interface IMacroAlarmCondDispCP {

    /**
     * 履歴情報格納変数です。
     */
    String rcsid = "$Id: IMacroAlarmCondDispCP.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * <p>[概 要] 東西ＯＰＣ識別ＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 東西ＯＰＣ識別ＣＤ
     */
    public int getA070100EandwOpcDistingCd();

    /**
     * <p>[概 要] 警報履歴ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報履歴ＩＤ
     */
    public long getA070100AlarmHistoryID();

    /**
     * <p>[概 要] ビルＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルＩＤ
     */
    public String getA070100BillID();

}

/*
 * $Log: IMacroAlarmCondDispCP.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */