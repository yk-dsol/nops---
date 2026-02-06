package jp.co.ntt_f.ops.common.bizcomponent.data;

/**
 * <p>[概 要] データ作成フラグの定数定義クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] 不変 - このクラスのインスタンスは定数として扱えます。
 *            外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 広瀬 直之
 */
public final class DataSaFlgConstants {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: DataSaFlgConstants.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * データ作成要求管理テーブルの追加・更新を表します。
     */
    public static final int IF_INSERT_UPDATE = 1;

    /**
     * データ作成要求管理テーブルの削除を表します。
     */
    public static final int IF_DELETE = 2;

    /**
     * 追加を表します。
     */
    public static final int INSERT = 4;

    /**
     * 更新前を表します。
     */
    public static final int BEFORE_UPDATE = 5;

    /**
     * 更新後を表します。
     */
    public static final int AFTER_UPDATE = 6;

    /**
     * 削除を表します。
     */
    public static final int DELETE = 7;

    /**
     * 終了通知済みを表します。
     */
    public static final int NOTICE_END = 9;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private DataSaFlgConstants() {

    }
}

/*
 * $Log: DataSaFlgConstants.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */