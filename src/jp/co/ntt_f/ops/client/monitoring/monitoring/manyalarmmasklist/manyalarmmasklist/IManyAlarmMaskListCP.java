package jp.co.ntt_f.ops.client.monitoring.monitoring.manyalarmmasklist.manyalarmmasklist;

/**
 * <p>[概 要] 多発警報マスク一覧画面への画面間パラメータを表現するインターフェースです。</p>
 * <p>[詳 細] 多発警報マスク一覧画面へ値を渡すためのインターフェースクラスです。</p>
 * <p>[備 考] 各項目の値は多発警報マスク一覧を呼ぶ側で設定を行います。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 橋本 浩一
 */
public interface IManyAlarmMaskListCP {

    /**
     * 履歴情報格納変数です。
     */
    String rcsid = "$Id: IManyAlarmMaskListCP.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * <p>[概 要] 東西ＯＰＣ識別ＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 東西ＯＰＣ識別ＣＤ
     */
    public int getA060100eandwOpcDistingCd();

}

/*
 * $Log: IManyAlarmMaskListCP.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */