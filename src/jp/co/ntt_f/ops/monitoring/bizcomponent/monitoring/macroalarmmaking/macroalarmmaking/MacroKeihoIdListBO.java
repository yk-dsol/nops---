package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.macroalarmmaking.macroalarmmaking;

import java.util.Collection;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] マクロ警報ＩＤコレクション格納用のビジネスオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 榎本 只広
 */
final class MacroKeihoIdListBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MacroKeihoIdListBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * マクロ警報ＩＤコレクションです。
     */
    private Collection macroKeihoIdSet;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public MacroKeihoIdListBO() {
        super();
    }


    /**
     * <p>[概 要] マクロ警報ＩＤコレクションを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return マクロ警報ＩＤコレクション
     */
    public Collection getMacroKeihoIdSet() {
        return macroKeihoIdSet;
    }

    /**
     * <p>[概 要] マクロ警報ＩＤコレクションを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMacroKeihoIdSet マクロ警報ＩＤコレクション
     */
    public void setMacroKeihoIdSet(Collection newMacroKeihoIdSet) {
        macroKeihoIdSet = newMacroKeihoIdSet;
    }

    /**
     * <p>[概 要] 保持情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 保持情報
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append("macroKeihoIdSet = ");
        sb.append(macroKeihoIdSet);

        return sb.toString();
    }

}

/*
 * $Log: MacroKeihoIdListBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
