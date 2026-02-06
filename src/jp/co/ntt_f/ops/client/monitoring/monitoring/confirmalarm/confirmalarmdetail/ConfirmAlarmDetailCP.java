package jp.co.ntt_f.ops.client.monitoring.monitoring.confirmalarm.confirmalarmdetail;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;

/**
 * <p>[概 要] 警報確認詳細画面への画面間パラメータクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 久保 崇
 */
public class ConfirmAlarmDetailCP implements ConfirmAlarmDetailCpIF {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ConfirmAlarmDetailCP.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 東西OPC識別CDです。
     */
    private int eandwOpcDistingCd = NullValueConstants.INT_NULL;

    /**
     * ブロック支店CDです。
     */
    private int blockBranchCd = NullValueConstants.INT_NULL;

    /**
     * 県域支店CDです。
     */
    private int kenikiBranchCd = NullValueConstants.INT_NULL;

    /**
     * サービスセンタCDです。
     */
    private int scCd = NullValueConstants.INT_NULL;

    /**
     * ビルIDです。
     */
    private String bilId;

    /**
     * <p>[概 要] 東西OPC識別CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 東西OPC識別CD
     */
    public int getA010200eandwOpcDistingCd() {
        return eandwOpcDistingCd;
    }

    /**
     * <p>[概 要] 東西OPC識別CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param neweandwOpcDistingCd 東西OPC識別CD
     */
    public void setA010200eandwOpcDistingCd(int neweandwOpcDistingCd) {
        eandwOpcDistingCd = neweandwOpcDistingCd;
    }

    /**
     * <p>[概 要] ブロック支店CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ブロック支店CD
     */
    public int getA010200blockBranchCd() {
        return blockBranchCd;
    }

    /**
     * <p>[概 要] ブロック支店CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newblockBranchCd ブロック支店CD
     */
    public void setA010200blockBranchCd(int newblockBranchCd) {
        blockBranchCd = newblockBranchCd;
    }

    /**
     * <p>[概 要] 県域支店CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域支店CD
     */
    public int getA010200kenikiBranchCd() {
        return kenikiBranchCd;
    }

    /**
     * <p>[概 要] 県域支店CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newkenikiBranchCd 県域支店CD
     */
    public void setA010200kenikiBranchCd(int newkenikiBranchCd) {
        kenikiBranchCd = newkenikiBranchCd;
    }

    /**
     * <p>[概 要] サービスセンタCDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サービスセンタCD
     */
    public int getA010200scCd() {
        return scCd;
    }

    /**
     * <p>[概 要] サービスセンタCDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newscCd サービスセンタCD
     */
    public void setA010200scCd(int newscCd) {
        scCd = newscCd;
    }

    /**
     * <p>[概 要] ビルIDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルID
     */
    public String getA010200bilId() {
        return bilId;
    }
    /**
     * <p>[概 要] ビルIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBilId ビルID
     */
    public void setA010200bilId(String newBilId) {
        bilId = newBilId;
    }

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {
        StringBuffer sb = new StringBuffer();

        sb.append("eandwOpcDistingCd = ");
        sb.append(eandwOpcDistingCd);
        sb.append(", blockBranchCd = ");
        sb.append(blockBranchCd);
        sb.append(", kenikiBranchCd = ");
        sb.append(kenikiBranchCd);
        sb.append(", scCd = ");
        sb.append(scCd);
        sb.append(", bilId = ");
        sb.append(bilId);

        return sb.toString();
    }
}


/*
 * $Log: ConfirmAlarmDetailCP.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
