package jp.co.ntt_f.ops.message.cs.monitoring.commonitormanage.commonitormanage;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;

/**
 * <p>[概 要] 特定作業中状態取得の結果電文クラスです。</p>
 * <p>[詳 細] 特定作業中状態取得の結果を保持するためのＣＳ電文クラスです。</p>
 *            ビルEnで取得した情報をこのクラスに格納し、SpecifyWorkFlgGetRsltBOに
 *            リスト型で格納します。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 久保 崇
 */
public class SpecifyWorkFlgGetRsltListBO extends AbstractCsMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SpecifyWorkFlgGetRsltListBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ビルＩＤです。
     */
    private String billID = null;

    /**
     * 県域支店ＣＤです。
     */
    private int eigyoCD = NullValueConstants.INT_NULL;

    /**
     * サービスセンタＣＤです。
     */
    private int scCD = NullValueConstants.INT_NULL;

    /**
     * ビル名称です。
     */
    private String billNM = null;

    /**
     * 特定作業中フラグです。
     */
    private int tokuteiOnFlg = NullValueConstants.INT_NULL;

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SpecifyWorkFlgGetRsltListBO() {
        super();
    }

   /**
    * <p>[概 要] コピーコンストラクタです。電文共通項目のみコピーします。</p>
    * <p>[詳 細] 特にありません。</p>
    * <p>[備 考] 特にありません。</p>
    * @param requestMessage 要求電文
     */
    public SpecifyWorkFlgGetRsltListBO(AbstractCsMessage requestMessage) {
        super(requestMessage);
    }

    /**
     * <p>[概 要] ビルＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillID ビルＩＤ
     */
    public void setBillID(String newBillID) {
        billID = newBillID;
    }

    /**
     * <p>[概 要]ビルＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルＩＤ
     */
    public String getBillID() {
        return billID;
    }

    /**
     * <p>[概 要] 県域支店ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEigyoCD 県域支店支店ＣＤ
     */
    public void setEigyoCD(int newEigyoCD) {
        eigyoCD = newEigyoCD;
    }

    /**
     * <p>[概 要] 県域支店ＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域支店ＣＤ
     */
    public int getEigyoCD() {
        return eigyoCD;
    }

    /**
     * <p>[概 要] サービスセンタＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newScCD サービスセンタＣＤ
     */
    public void setScCD(int newScCD) {
        scCD = newScCD;
    }

    /**
     * <p>[概 要] サービスセンタＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サービスセンタＣＤ
     */
    public int getScCD() {
        return scCD;
    }

    /**
     * <p>[概 要] ビル名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillNM ビル名称
     */
    public void setBillNM(String newBillNM) {
        billNM = newBillNM;
    }

    /**
     * <p>[概 要] ビル名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル名称
     */
    public String getBillNM() {
        return billNM;
    }

    /**
     * <p>[概 要] 特定作業中フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTokuteiOnFlg 特定作業中フラグ
     */
    public void setTokuteiOnFlg(int newTokuteiOnFlg) {
        tokuteiOnFlg = newTokuteiOnFlg;
    }

    /**
     * <p>[概 要] 特定作業中フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 特定作業中フラグ
     */
    public int getTokuteiOnFlg() {
        return tokuteiOnFlg;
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
        sb.append(", billID = ");
        sb.append(billID);
        sb.append(", eigyoCD = ");
        sb.append(eigyoCD);
        sb.append(", scCD = ");
        sb.append(scCD);
        sb.append(", billNM = ");
        sb.append(billNM);
        sb.append(", tokuteiOnFlg = ");
        sb.append(tokuteiOnFlg);

        return sb.toString();
    }
}

/*
 * $Log: SpecifyWorkFlgGetRsltListBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */