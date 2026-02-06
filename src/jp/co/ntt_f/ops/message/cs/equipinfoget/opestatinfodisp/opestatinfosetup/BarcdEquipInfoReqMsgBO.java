package jp.co.ntt_f.ops.message.cs.equipinfoget.opestatinfodisp.opestatinfosetup;



/**
 * <p>[概 要] バーコード設備情報要求電文です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2 WebLogic8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伊藤 正顕
 */
public class BarcdEquipInfoReqMsgBO extends AbstractOpeStatInfoSetupReqMsgBO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BarcdEquipInfoReqMsgBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ブロック支店ＣＤです。
     */
    private int[] sitenCd = null;

    /**
     * 県域支店ＣＤです。
     */
    private int[] eigyoCd = null;

    /**
     * サービスセンタＣＤです。
     */
    private int[] scCd = null;

    /**
     * 監視装置ＩＤ件数です。
     */
    private int sotiIdCnt = 0;

    /**
     * 監視装置ＩＤです。
     */
    private String[] sotiId = null;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public BarcdEquipInfoReqMsgBO() {

        super();
    }


    /**
     * <p>[概 要] ブロック支店ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSitenCd ブロック支店ＣＤ
     */
    public void setSitenCd(int[] newSitenCd) {

        this.sitenCd = newSitenCd;
    }


    /**
     * <p>[概 要] 県域支店ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEigyoCd 県域支店ＣＤ
     */
    public void setEigyoCd(int[] newEigyoCd) {

        this.eigyoCd = newEigyoCd;
    }


    /**
     * <p>[概 要] サービスセンタＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newScCd サービスセンタＣＤ
     */
    public void setScCd(int[] newScCd) {

        this.scCd = newScCd;
    }


    /**
     * <p>[概 要] 監視装置ＩＤ件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotiIdCnt 監視装置ＩＤ件数
     */
    public void setSotiIdCnt(int newSotiIdCnt) {

        this.sotiIdCnt = newSotiIdCnt;
    }


    /**
     * <p>[概 要] 監視装置ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotiId 監視装置ＩＤ
     */
    public void setSotiId(String[] newSotiId) {

        this.sotiId = newSotiId;
    }


    /**
     * <p>[概 要] ブロック支店ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ブロック支店ＣＤ
     */
    public int[] getSitenCd() {

        return sitenCd;
    }


    /**
     * <p>[概 要] 県域支店ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域支店ＣＤ
     */
    public int[] getEigyoCd() {

        return eigyoCd;
    }


    /**
     * <p>[概 要] サービスセンタＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サービスセンタＣＤ
     */
    public int[] getScCd() {

        return scCd;
    }


    /**
     * <p>[概 要] 監視装置ＩＤ件数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置ＩＤ件数
     */
    public int getSotiIdCnt() {

        return sotiIdCnt;
    }


    /**
     * <p>[概 要] 監視装置ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置ＩＤ
     */
    public String[] getSotiId() {

        return sotiId;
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
        if (sitenCd != null) {
            for (int i = 0; i < sitenCd.length; i++) {
                sb.append(", sitenCd[" + i + "] = ");
                sb.append(sitenCd[i]);
            }
        } else {
            sb.append(", sitenCd =" + sitenCd);
        }
        if (eigyoCd != null) {
            for (int i = 0; i < eigyoCd.length; i++) {
                sb.append(", eigyoCd[" + i + "] = ");
                sb.append(eigyoCd[i]);
            }
        } else {
            sb.append(", eigyoCd =" + eigyoCd);
        }
        if (scCd != null) {
            for (int i = 0; i < scCd.length; i++) {
                sb.append(", scCd[" + i + "] = ");
                sb.append(scCd[i]);
            }
        } else {
            sb.append(", scCd =" + scCd);
        }
        sb.append(", sotiIdCnt = ");
        sb.append(sotiIdCnt);
        if (sotiId != null) {
            for (int i = 0; i < sotiId.length; i++) {
                sb.append(", sotiId[" + i + "] = ");
                sb.append(sotiId[i]);
            }
        } else {
            sb.append(", sotiId =" + sotiId);
        }

        return sb.toString();
    }
}

/*
 * $Log: BarcdEquipInfoReqMsgBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */