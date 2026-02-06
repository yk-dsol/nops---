package jp.co.ntt_f.ops.client.monitoring.monitoring.confirmalarm.confirmalarmdetail;

/**
 * <p>[概 要] 確認警報詳細画面の受け取りパラメータ（ビルID）を表現する
 *            インターフェースです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 久保 崇
 */
public interface ConfirmAlarmDetailCpIF {

    /**
     * 履歴情報格納変数です。
     */
    String rcsid = "$Id: ConfirmAlarmDetailCpIF.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * <p>[概 要] 東西OPC識別CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 東西OPC識別CD
     */
    int getA010200eandwOpcDistingCd();

    /**
     * <p>[概 要] ブロック支店CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ブロック支店CD
     */
    int getA010200blockBranchCd();

    /**
     * <p>[概 要] 県域支店CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域支店CD
     */
    int getA010200kenikiBranchCd();

    /**
     * <p>[概 要] サービスセンタCDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サービスセンタCD
     */
    int getA010200scCd();

    /**
     * <p>[概 要] ビルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル
     */
    String getA010200bilId();
}


/*
 * $Log: ConfirmAlarmDetailCpIF.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
