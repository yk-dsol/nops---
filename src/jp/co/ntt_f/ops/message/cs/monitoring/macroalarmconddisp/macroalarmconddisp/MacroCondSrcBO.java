package jp.co.ntt_f.ops.message.cs.monitoring.macroalarmconddisp.macroalarmconddisp;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;

/**
 * <p>[概 要] マクロ警報発生条件の取得に使用する検索条件を格納するクラスです。</p>
 * <p>[詳 細] 特にありません。
 *            ＢＣ、ＤＡＯから呼び出されます。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/05/09 CWK2-0244 SI4 対応。
 *            2006/07/21 CWK2-0003 MA(CWK2-0058 PT3) 対応。
 *            2008/01/26 v3_2-35 変更。</p>
 * <p>Copyright(c) 2005,2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 久保 崇
 * @author 2006/05/09 橋本 浩一 CWK2-0244 SI4 バグ修正
 * @author 2006/07/21 梶村 健太 CWK2-0003 MA(CWK2-0058 PT3) バグ修正
 * @author 2008/01/28 井堀 亮佑 v3_2-35 変更
 */
public class MacroCondSrcBO extends AbstractCsMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MacroCondSrcBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 発生・復旧フラグ
     */
    private int heHuFlg = NullValueConstants.INT_NULL;

    /**
     * ビルＩＤです。
     */
    private String billID = null;

    /**
     * 監視装置ＩＤ
     */
    private String sotiID = null;

    /**
     * 警報種別ＣＤです。
     */
    private int keihouSbtCD = NullValueConstants.INT_NULL;

    /**
     * 警報内容ＣＤです。
     */
    private int keihouCD = NullValueConstants.INT_NULL;

    /**
     * 地気ＩＤです。
     */
    private String chikiId = null;

    // v3_2-35 追加開始
    /**
     * 警報識別ＣＤです。
     */
    private int keihoSibtCD = NullValueConstants.INT_NULL;
    // v3_2-35 追加終了

    // CWK2-0244 SI4 追加開始
    /**
     * 警報識別詳細ＣＤです。
     */
    private int keihoSistCD = NullValueConstants.INT_NULL;

    /**
     * しきい値警報区分です。
     */
    private int sikikhKbn = NullValueConstants.INT_NULL;
    // CWK2-0244 SI4 追加終了

    // CWK2-0003 MA(CWK2-0058 PT3) 追加開始
    /**
     * 計測ＩＤです。
     */
    private String keisokuId = null;
    // CWK2-0003 MA(CWK2-0058 PT3) 追加終了

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public MacroCondSrcBO() {
        super();
    }

    /**
     * <p>[概 要] 発生・復旧フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newHeHuFlg 発生・復旧フラグ
     */
    public void setHeHuFlg(int newHeHuFlg) {
        heHuFlg = newHeHuFlg;
    }

    /**
     * <p>[概 要] 発生・復旧フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発生・復旧フラグ
     */
    public int getHeHuFlg() {
        return heHuFlg;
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
     * <p>[概 要] ビルＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルＩＤ
     */
    public String getBillID() {
        return billID;
    }

    /**
     * <p>[概 要] 監視装置ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotiID 監視装置ＩＤ
     */
    public void setSotiID(String newSotiID) {
        sotiID = newSotiID;
    }

    /**
     * <p>[概 要] 監視装置ＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置ＩＤ
     */
    public String getSotiID() {
        return sotiID;
    }

    /**
     * <p>[概 要] 警報種別ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihouSbtCD 警報種別ＣＤ
     */
    public void setKeihouSbtCD(int newKeihouSbtCD) {
        keihouSbtCD = newKeihouSbtCD;
    }

    /**
     * <p>[概 要] 警報種別ＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報種別ＣＤ
     */
    public int getKeihouSbtCD() {
        return keihouSbtCD;
    }

    /**
     * <p>[概 要] 警報内容ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihouCD 警報種別ＣＤ
     */
    public void setKeihouCD(int newKeihouCD) {
        keihouCD = newKeihouCD;
    }

    /**
     * <p>[概 要] 警報内容ＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報内容ＣＤ
     */
    public int getKeihouCD() {
        return keihouCD;
    }

    /**
     * <p>[概 要] 地気ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newChikiId 地気ＩＤ
     */
    public void setChikiId(String newChikiId) {
        chikiId = newChikiId;
    }

    /**
     * <p>[概 要] 地気ＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 地気ＩＤ
     */
    public String getChikiId() {
        return chikiId;
    }

    // v3_2-35 追加開始
    /**
     * <p>[概 要] 警報識別ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihoSibtCD 警報識別ＣＤ
     */
    public void setKeihoSibtCD(int newKeihoSibtCD) {
        keihoSibtCD = newKeihoSibtCD;
    }

    /**
     * <p>[概 要] 警報識別ＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報識別ＣＤ
     */
    public int getKeihoSibtCD() {
        return keihoSibtCD;
    }
    // v3_2-35 追加終了

    // CWK2-0244 SI4 追加開始
    /**
     * <p>[概 要] 警報識別詳細ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihoSistCD 警報識別詳細ＣＤ
     */
    public void setKeihoSistCD(int newKeihoSistCD) {
        keihoSistCD = newKeihoSistCD;
    }

    /**
     * <p>[概 要] 警報識別詳細ＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報識別詳細ＣＤ
     */
    public int getKeihoSistCD() {
        return keihoSistCD;
    }

    /**
     * <p>[概 要] しきい値警報区分を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSikikhKbn しきい値警報区分
     */
    public void setSikikhKbn(int newSikikhKbn) {
        sikikhKbn = newSikikhKbn;
    }

    /**
     * <p>[概 要] しきい値警報区分を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return しきい値警報区分
     */
    public int getSikikhKbn() {
        return sikikhKbn;
    }
    // CWK2-0244 SI4 追加終了

    /**
     * <p>[概 要] 計測ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0003 MA(CWK2-0058 PT3) 対応により追加。</p>
     * @param newKeisokuId 計測ＩＤ
     */
    public void setKeisokuId(String newKeisokuId) {
        keisokuId = newKeisokuId;
    }

    /**
     * <p>[概 要] 計測ＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0003 MA(CWK2-0058 PT3) 対応により追加。</p>
     * @return 計測ＩＤ
     */
    public String getKeisokuId() {
        return keisokuId;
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
        sb.append(", heHuFlg = ");
        sb.append(heHuFlg);
        sb.append(", billID = ");
        sb.append(billID);
        sb.append(", sotiID = ");
        sb.append(sotiID);
        sb.append(", keihouSbtCD = ");
        sb.append(keihouSbtCD);
        sb.append(", keihouCD = ");
        sb.append(keihouCD);
        sb.append(", chikiId = ");
        sb.append(chikiId);
        // v3_2-35 追加開始
        sb.append(", keihoSibtCD = ");
        sb.append(keihoSibtCD);
        // v3_2-35 追加終了
        // CWK2-0244 SI4 追加開始
        sb.append(", keihoSistCD = ");
        sb.append(keihoSistCD);
        sb.append(", sikikhKbn = ");
        sb.append(sikikhKbn);
        // CWK2-0244 SI4 追加終了
        // CWK2-0003 MA(CWK2-0058 PT3) 追加開始
        sb.append(", keisokuId = ");
        sb.append(keisokuId);
        // CWK2-0003 MA(CWK2-0058 PT3) 追加終了

        return sb.toString();
    }
}

/*
 * $Log: MacroCondSrcBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */