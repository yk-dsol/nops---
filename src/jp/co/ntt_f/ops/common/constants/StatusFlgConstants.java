package jp.co.ntt_f.ops.common.constants;

/**
 * <p>[概 要] 状態フラグの定数定義クラスです。</p>
 * <p>[詳 細] 定時計測の処理の実行状態を示します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] 不変 - このクラスのインスタンスは定数として扱えます。
 *            外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伊藤 正顕
 */
public final class StatusFlgConstants {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: StatusFlgConstants.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 未記録（スケジュール登録時）を表します。
     */
    public static final int YET = 0;

    /**
     * 記録完了（定時計測完了）を表します。
     */
    public static final int FIN = 1;

    /**
     * 記録中（定時計測中）を表します。
     */
    public static final int MID = 2;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private StatusFlgConstants() {

    }
}

/*
 * $Log: StatusFlgConstants.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */