package jp.co.ntt_f.ops.common.constants;

/**
 * <p>[概 要] 保全上限しきい値マクロ警報対象フラグの定数を管理します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] 不変 - このクラスのインスタンスは定数として扱えます。
 *            外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 野藤 香織
 */
public final class HzUpMacroFlgConstants {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: HzUpMacroFlgConstants.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 保全上限しきい値マクロ警報対象外を表す保全上限しきい値マクロ警報対象フラグです。
     */
    public static final int FLAG_OFF = 0;

    /**
     * 保全上限しきい値マクロ警報対象を表す保全上限しきい値マクロ警報対象フラグです。
     */
    public static final int FLAG_ON = 1;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private HzUpMacroFlgConstants() {
    }

}

/*
 * $Log: HzUpMacroFlgConstants.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */