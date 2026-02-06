package jp.co.ntt_f.ops.client.monitoring.monitoring.manyalarmmasklist.manyalarmmasklist;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;

/**
 * <p>[概 要] 多発警報マスク一覧画面への画面間パラメータクラスです。</p>
 * <p>[詳 細] 多発警報マスク一覧画面へ値を渡すためのクラスです。</p>
 * <p>[備 考] 各項目の値は多発警報マスク一覧を呼ぶ側で設定を行います。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 橋本 浩一
 */
public class ManyAlarmMaskListCP implements IManyAlarmMaskListCP {
    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ManyAlarmMaskListCP.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 東西ＯＰＣ識別ＣＤです。
     */
    private int eandwOpcDistingCd = NullValueConstants.INT_NULL;

    /**
     * ブロック支店ＣＤです。
     */
    private int blockBranchCd = NullValueConstants.INT_NULL;

    /**
     * 県域支店ＣＤです。
     */
    private int kenikiBranchCd = NullValueConstants.INT_NULL;

    /**
     * サービスセンタＣＤです。
     */
    private int scCd = NullValueConstants.INT_NULL;

    /**
     * ビルＩＤです。
     */
    private String bilId;

    /**
     * <p>[概 要] 東西ＯＰＣ識別ＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 東西ＯＰＣ識別ＣＤ
     */
    public int getA060100eandwOpcDistingCd() {
        return eandwOpcDistingCd;
    }

    /**
     * <p>[概 要] 東西ＯＰＣ識別ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param neweandwOpcDistingCd 東西ＯＰＣ識別ＣＤ
     */
    public void setA060100eandwOpcDistingCd(int neweandwOpcDistingCd) {
        eandwOpcDistingCd = neweandwOpcDistingCd;
    }

    /**
     * <p>[概 要] ブロック支店ＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ブロック支店ＣＤ
     */
    public int getA060100blockBranchCd() {
        return blockBranchCd;
    }

    /**
     * <p>[概 要] ブロック支店ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newblockBranchCd ブロック支店ＣＤ
     */
    public void setA060100blockBranchCd(int newblockBranchCd) {
        blockBranchCd = newblockBranchCd;
    }

    /**
     * <p>[概 要] 県域支店ＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域支店ＣＤ
     */
    public int getA060100kenikiBranchCd() {
        return kenikiBranchCd;
    }

    /**
     * <p>[概 要] 県域支店ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newkenikiBranchCd 県域支店ＣＤ
     */
    public void setA060100kenikiBranchCd(int newkenikiBranchCd) {
        kenikiBranchCd = newkenikiBranchCd;
    }

    /**
     * <p>[概 要] サービスセンタＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サービスセンタＣＤ
     */
    public int getA060100scCd() {
        return scCd;
    }

    /**
     * <p>[概 要] サービスセンタＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newscCd サービスセンタＣＤ
     */
    public void setA060100scCd(int newscCd) {
        scCd = newscCd;
    }

    /**
     * <p>[概 要] ビルＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルＩＤ
     */
    public String getA060100bilId() {
        return bilId;
    }
    /**
     * <p>[概 要] ビルＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newbilId ビルＩＤ
     */
    public void setA060100bilId(String newbilId) {
        bilId = newbilId;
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
 * $Log: ManyAlarmMaskListCP.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
