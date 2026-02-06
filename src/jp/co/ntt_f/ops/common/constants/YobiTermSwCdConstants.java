package jp.co.ntt_f.ops.common.constants;

/**
 * <p>[概 要] 予備端末切替状況CDの定数コレクションです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] 不変 - このクラスは定数のみを定義します。外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大藪 有理
 */
public final class YobiTermSwCdConstants {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: YobiTermSwCdConstants.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 切替中であることを示します。
     */
    public static final int DURING_CHANGE = 1;

    /**
     * 切替完了であることを示します。
     */
    public static final int CHANGE_COMP = 2;

    /**
     * 切替異常であることを示します。
     */
    public static final int DURING_TROUBLE = 3;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private YobiTermSwCdConstants() {
    }

}

/*
 * $Log: YobiTermSwCdConstants.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
