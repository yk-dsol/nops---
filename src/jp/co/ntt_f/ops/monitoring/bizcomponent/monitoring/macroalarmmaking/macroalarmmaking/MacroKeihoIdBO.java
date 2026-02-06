package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.macroalarmmaking.macroalarmmaking;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] マクロ警報ＩＤのビジネスオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 榎本 只広
 */
final class MacroKeihoIdBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MacroKeihoIdBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * マクロ警報ＩＤです。
     */
    private String macroKeihoId;

    /**
     * マクロ警報条件ＩＤです。
     */
    private String macroKeihcId;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public MacroKeihoIdBO() {
        super();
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
     * <p>[概 要] 保持情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 保持情報
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append("macroKeihoId = ");
        sb.append(macroKeihoId);
        sb.append("macroKeihcId = ");
        sb.append(macroKeihcId);

        return sb.toString();
    }

}

/*
 * $Log: MacroKeihoIdBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
