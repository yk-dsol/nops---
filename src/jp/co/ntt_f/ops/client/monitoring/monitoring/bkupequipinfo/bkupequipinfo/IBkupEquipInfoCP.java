package jp.co.ntt_f.ops.client.monitoring.monitoring.bkupequipinfo.bkupequipinfo;

/**
 * <p>[概 要] Ｂ系装置情報画面への画面間パラメータを表現するインターフェースです。</p>
 * <p>[詳 細] Ｂ系装置情報画面へ値を渡すためのインターフェースクラスです。</p>
 * <p>[備 考] 各項目の値はＢ系装置情報を呼ぶ側で設定を行います。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 橋本 浩一
 */
public interface IBkupEquipInfoCP {

    /**
     * 履歴情報格納変数です。
     */
    String rcsid = "$Id: IBkupEquipInfoCP.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * <p>[概 要] 東西ＯＰＣ識別ＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 東西ＯＰＣ識別ＣＤ
     */
    public int getA020900eandwOpcDistingCd();

    /**
     * <p>[概 要] 監視装置ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置ＩＤ
     */
    public String getA020900SotiId();

}

/*
 * $Log: IBkupEquipInfoCP.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */