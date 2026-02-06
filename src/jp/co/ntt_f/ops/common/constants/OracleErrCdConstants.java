package jp.co.ntt_f.ops.common.constants;

/**
 * <p>[概 要] オラクルエラーコードの定数定義クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] 不変 - このクラスのインスタンスは定数として扱えます。
 *            外部での同期は必要ありません。</p>
 * <p>[環 境] JavaSE8, Raspberry1.4.1</p>
 * <p>[履 歴] 2020/08/18 CWIII-1489 対応</p>
 * <p>Copyright(c) 2005,2020 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 榎本 只広
 * @author 2020/08/18 鈴木 蒼也 CWIII-1489 対応
 */
public final class OracleErrCdConstants {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: OracleErrCdConstants.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    //CWIII-1489 追加開始
    /**
     * ORA_00001 「一意制約に反しています。」のエラーコード値を示します。
     */
    public static final int ORA_00001 = 1;
    //CWIII-1489 追加終了

    /**
     * ORA-00054 「リソース・ビジー、NOWAIT が指定されていました。」のエラーコード値を示します。
     */
    public static final int ORA_00054 = 54;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private OracleErrCdConstants() {
    }

}

/*
 * $Log: OracleErrCdConstants.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */