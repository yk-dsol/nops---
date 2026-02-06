package jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.common.constants;


/**
 * <p>[概 要] 発生系RowGroupで使用する定数定義クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] 不変 - このクラスのインスタンスは定数として扱えます。
 *            外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 山中 泉
 */
public final class GenSttnRowGroupConstants {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: GenSttnRowGroupConstants.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * ツールチップに表示する項目（ビル読み仮名）です。
     */
    public static final String BILL_KANA = "ビル読み仮名　　：";

    /**
     * ツールチップに表示させる改行コードです。
     */
    public static final String BR = "<br>";

    /**
     * ツールチップに表示させる項目（ビル資産管理会社）です。
     */
    public static final String BILL_SISAN = "ビル資産管理会社：";

    /**
     * ツールチップに表示させる項目（設備資産管理事業所）です。
     */
    public static final String SETUBI_JIGYOU = "設備資産管理事業所：";

    /**
     * ツールチップに表示させる項目（ユニット台数）です。
     */
    public static final String UNIT_NUM = "ユニット台数　　　：";

    /**
     * テーブルの行の1行目を表します。
     */
    public static final int FIRST_TABLE_ROW = 0;

    /**
     * テーブルの行の2行目を表します。
     */
    public static final int SECOND_TABLE_ROW = 1;

    /**
     * テーブルの行の3行目を表します。
     */
    public static final int THIRD_TABLE_ROW = 2;

    /**
     * テーブルの行の4行目を表します。
     */
    public static final int FORTH_TABLE_ROW = 3;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 外部からのインスタンス化を禁止します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private GenSttnRowGroupConstants() {

    }

}


/*
 * $Log: GenSttnRowGroupConstants.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
