package jp.co.ntt_f.ops.common.constants;

/**
 * <p>[概 要] 対応装置種別ＣＤの定数を管理します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] 不変 - このクラスのインスタンスは定数として扱えます。
 *            外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 瀬尾 高史
 */
public final class TaiouSotiSbtCdConstants {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TaiouSotiSbtCdConstants.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 未設定を表します。
     */
    public static final int YET = 0;

    /**
     * 監視装置を表します。
     */
    public static final int E_SOTI = 1;

    /**
     * センタ接続装置を表します。
     */
    public static final int E_CENTER_DIV = 2;
    /**
     * 情報転送装置を表します。
     */
    public static final int E_XFER = 3;
    /**
     * 情報転送装置ユニットを表します。
     */
    public static final int E_XFERUNIT = 4;
    /**
     * 簡易ＲＥを表します。
     */
    public static final int E_KANNIRE = 5;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private TaiouSotiSbtCdConstants() {
    }

}

/*
 * $Log: TaiouSotiSbtCdConstants.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */