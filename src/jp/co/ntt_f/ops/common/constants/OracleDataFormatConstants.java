package jp.co.ntt_f.ops.common.constants;

/**
 * <p>[概 要] オラクル日付フォーマットの定数定義クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] 不変 - このクラスのインスタンスは定数として扱えます。
 *            外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 田中 和樹
 */
public final class OracleDataFormatConstants {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: OracleDataFormatConstants.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * タイムスタンプ項目用日付フォーマットです。
     */
    public static final String ORACLE_DATE_FORMAT_FOR_TIMESTAMP = "YYYYMMDDHH24MISS";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private OracleDataFormatConstants() {
    }
}

/*
 * $Log: OracleDataFormatConstants.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
