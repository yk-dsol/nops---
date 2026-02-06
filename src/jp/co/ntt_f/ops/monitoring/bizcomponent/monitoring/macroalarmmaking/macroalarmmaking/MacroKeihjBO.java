package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.macroalarmmaking.macroalarmmaking;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] マクロ警報条件情報のビジネスオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/05/15 CWK2-0108 FC 対応。</p>
 * <p>Copyright(c) 2005, 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 榎本 只広
 * @author 2006/05/15 鈴木 加奈 CWK2-0108 FC バグ修正
 */
final class MacroKeihjBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MacroKeihjBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ビルＩＤです。
     */
    private String billId;

    /**
     * マクロ警報ＩＤです。
     */
    private String macroKeihoId;

    /**
     * 発生・復旧フラグです。
     */
    private int heHuFlg = NullValueConstants.INT_NULL;

    /**
     * 警報内容ＣＤです。
     */
    private int keihouCd = NullValueConstants.INT_NULL;

    /**
     * しきい値警報区分です。
     */
    private int sikikhKbn = NullValueConstants.INT_NULL;

    /**
     * 監視装置ＩＤです。
     */
    private String sotiId;

    /**
     * 警報種別ＣＤです。
     */
    private int keihousbtCd = NullValueConstants.INT_NULL;

    /**
     * マクロ警報条件ＩＤです。
     */
    private String macroKeihcId;

    /**
     * 監視装置ＩＤ(マクロ警報用)です。
     */
    private String macroSotiId;

    // CWK2-0108 FC 追加開始
    /**
     * 情報転送装置ＩＤです。
     */
    private String xferId;
    // CWK2-0108 FC 追加終了


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public MacroKeihjBO() {
        super();
    }

    /**
     * <p>[概 要] ビルＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルＩＤ
     */
    public String getBillId() {
        return billId;
    }

    /**
     * <p>[概 要] ビルＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillId ビルＩＤ
     */
    public void setBillId(String newBillId) {
        billId = newBillId;
    }

    /**
     * <p>[概 要] 発生・復旧フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発生・復旧フラグ
     */
    public int getHeHuFlg() {
        return heHuFlg;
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
     * <p>[概 要] 警報内容ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報内容ＣＤ
     */
    public int getKeihouCd() {
        return keihouCd;
    }

    /**
     * <p>[概 要] 警報内容ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihouCd 警報内容ＣＤ
     */
    public void setKeihouCd(int newKeihouCd) {
        keihouCd = newKeihouCd;
    }

    /**
     * <p>[概 要] 警報種別ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報種別ＣＤ
     */
    public int getKeihousbtCd() {
        return keihousbtCd;
    }

    /**
     * <p>[概 要] 警報種別ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihousbtCd 警報種別ＣＤ
     */
    public void setKeihousbtCd(int newKeihousbtCd) {
        keihousbtCd = newKeihousbtCd;
    }

    /**
     * <p>[概 要] マクロ警報ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return マクロ警報ＩＤ
     */
    public String getMacroKeihoId() {
        return macroKeihoId;
    }

    /**
     * <p>[概 要] マクロ警報ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMacroKeihoId マクロ警報ＩＤ
     */
    public void setMacroKeihoId(String newMacroKeihoId) {
        macroKeihoId = newMacroKeihoId;
    }

    /**
     * <p>[概 要] しきい値警報区分を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return しきい値警報区分
     */
    public int getSikikhKbn() {
        return sikikhKbn;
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
     * <p>[概 要] 監視装置ＩＤ返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置ＩＤ
     */
    public String getSotiId() {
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
     * <p>[概 要] マクロ警報条件ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return マクロ警報条件ＩＤ
     */
    public String getMacroKeihcId() {
        return macroKeihcId;
    }

    /**
     * <p>[概 要] マクロ警報条件ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMacroKeihcId マクロ警報条件ＩＤ
     */
    public void setMacroKeihcId(String newMacroKeihcId) {
        macroKeihcId = newMacroKeihcId;
    }

    /**
     * <p>[概 要] 監視装置ＩＤ(マクロ警報用)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置ＩＤ(マクロ警報用)
     */
    public String getMacroSotiId() {
        return macroSotiId;
    }

    /**
     * <p>[概 要] 監視装置ＩＤ(マクロ警報用)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMacroSotiId 監視装置ＩＤ(マクロ警報用)
     */
    public void setMacroSotiId(String newMacroSotiId) {
        macroSotiId = newMacroSotiId;
    }

    // CWK2-0108 FC 追加開始
    /**
     * <p>[概 要] 情報転送装置ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 情報転送装置ＩＤ
     */
    public String getXferId() {
        return xferId;
    }

    /**
     * <p>[概 要] 情報転送装置ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newXferId 情報転送装置ＩＤ
     */
    public void setXferId(String newXferId) {
        xferId = newXferId;
    }
    // CWK2-0108 FC 追加終了

    /**
     * <p>[概 要] 保持情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 保持情報
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append("billId = ");
        sb.append(billId);
        sb.append(", macroKeihoId = ");
        sb.append(macroKeihoId);
        sb.append(", heHuFlg = ");
        sb.append(heHuFlg);
        sb.append(", keihouCd = ");
        sb.append(keihouCd);
        sb.append(", sikikhKbn = ");
        sb.append(sikikhKbn);
        sb.append(", sotiId = ");
        sb.append(sotiId);
        sb.append(", keihousbtCd = ");
        sb.append(keihousbtCd);
        sb.append(", macroKeihcId = ");
        sb.append(macroKeihcId);
        sb.append(", macroSotiId = ");
        sb.append(macroSotiId);
        // CWK2-0108 FC 追加開始
        sb.append(", xferId = ");
        sb.append(xferId);
        // CWK2-0108 FC 追加終了

        return sb.toString();
    }

}

/*
 * $Log: MacroKeihjBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
