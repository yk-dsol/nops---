package jp.co.ntt_f.ops.client.monitoring.monitoring.accominfodetail.accominfodetail;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;

/**
 * <p>[概 要] 収容情報詳細画面への画面間パラメータクラスです。</p>
 * <p>[詳 細] 収容情報詳細画面へ値を渡すためのクラスです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 田島 邦彦
 */
public class AccomInfoDetailCP implements IAccomInfoDetailCP {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AccomInfoDetailCP.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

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
     * 監視装置ＩＤです。
     */
    private String sotiId;

    /**
     * 警報履歴ＩＤです。
     */
    private long alarmId = NullValueConstants.LONG_NULL;

    /**
     * <p>[概 要] 東西ＯＰＣ識別ＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 東西ＯＰＣ識別ＣＤ
     */
    public int getA050100eandwOpcDistingCd() {
        return eandwOpcDistingCd;
    }

    /**
     * <p>[概 要] 東西ＯＰＣ識別ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param neweandwOpcDistingCd 東西ＯＰＣ識別ＣＤ
     */
    public void seteandwOpcDistingCd(int neweandwOpcDistingCd) {
        eandwOpcDistingCd = neweandwOpcDistingCd;
    }

    /**
     * <p>[概 要] ブロック支店ＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ブロック支店ＣＤ
     */
    public int getA050100blockBranchCd() {
        return blockBranchCd;
    }

    /**
     * <p>[概 要] ブロック支店ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newblockBranchCd ブロック支店ＣＤ
     */
    public void setblockBranchCd(int newblockBranchCd) {
        blockBranchCd = newblockBranchCd;
    }

    /**
     * <p>[概 要] 県域支店ＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域支店ＣＤ
     */
    public int getA050100kenikiBranchCd() {
        return kenikiBranchCd;
    }

    /**
     * <p>[概 要] 県域支店ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newkenikiBranchCd 県域支店ＣＤ
     */
    public void setkenikiBranchCd(int newkenikiBranchCd) {
        kenikiBranchCd = newkenikiBranchCd;
    }

    /**
     * <p>[概 要] サービスセンタＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サービスセンタＣＤ
     */
    public int getA050100scCd() {
        return scCd;
    }

    /**
     * <p>[概 要] サービスセンタＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newscCd サービスセンタＣＤ
     */
    public void setscCd(int newscCd) {
        scCd = newscCd;
    }

    /**
     * <p>[概 要] ビルＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルＩＤ
     */
    public String getA050100bilId() {
        return bilId;
    }
    /**
     * <p>[概 要] ビルＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newbilId ビルＩＤ
     */
    public void setbilId(String newbilId) {
        bilId = newbilId;
    }

    /**
     * <p>[概 要] 監視装置ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置ＩＤ
     */
    public String getA050100sotiId() {
        return sotiId;
    }

    /**
     * <p>[概 要] 監視装置ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotiId 監視装置ＩＤ
     */
    public void setSotiId(String newSotiId) {
        sotiId = newSotiId;
    }

    /**
     * <p>[機 能] 警報履歴ＩＤを取得します。</p>
     * <p>[説 明] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報履歴ＩＤ
     */
    public long getA050100alarmId() {
        return alarmId;
    }

    /**
     * <p>[機 能] 警報履歴ＩＤを設定します。</p>
     * <p>[説 明] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAlarmId 警報履歴ＩＤ
     */
    public void setAlarmId(long newAlarmId) {
        this.alarmId = newAlarmId;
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
        sb.append(", sotiId = ");
        sb.append(sotiId);
        sb.append(", alarmId = ");
        sb.append(alarmId);

        return sb.toString();
    }
}

/*
 * $Log: AccomInfoDetailCP.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
