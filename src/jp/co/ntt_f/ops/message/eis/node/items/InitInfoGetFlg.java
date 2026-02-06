package jp.co.ntt_f.ops.message.eis.node.items;

import jp.co.ntt_f.ops.base.message.eis.items.AbstractAtomicItem;
import jp.co.ntt_f.ops.base.message.eis.items.AbstractByteItem;

/**
 * <p>[概 要] 初期情報取得中フラグを表現します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 初期情報取得中フラグは 通信サーバ, 監視サーバによって参照、設定される項目のため、
 *            明示的に初期値を与えるコンストラクタ、setメソットを提供します。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大羽 秀樹
 */
public final class InitInfoGetFlg extends AbstractByteItem {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: InitInfoGetFlg.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 通常を示す変数です。
     */
    private static final byte FLG_GENERAL = (byte)0;

    /**
     * 初期情報取得中を示す変数です。
     */
    private static final byte FLG_GETTING = (byte)1;

    /**
     * 通常を示すインスタンスです。
     */
    public static final InitInfoGetFlg GENERAL = new InitInfoGetFlg(FLG_GENERAL);

    /**
     * 初期情報取得中を示すインスタンスです。
     */
    public static final InitInfoGetFlg INFO_GETTING = new InitInfoGetFlg(FLG_GETTING);

    /**
     * Null オブジェクトです。
     */
    public static final InitInfoGetFlg NULL = new InitInfoGetFlg();

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public InitInfoGetFlg() {
        super();
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 指定された初期値でインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param flg 初期情報取得中フラグ
     */
    public InitInfoGetFlg(byte flg) {
        super(flg);
    }

    /**
     * <p>[概 要] 通常であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 通常なら true、そうでなければ false
     */
    public boolean isGeneral() {
        return (value == FLG_GENERAL);
    }

    /**
     * <p>[概 要] 初期情報取得中であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 初期情報取得中なら true、そうでなければ false
     */
    public boolean isInfoGetting() {
        return (value == FLG_GETTING);
    }

    /**
     * <p>[概 要] このクラスのインスタンスを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このクラスのインスタンス
     */
    protected AbstractAtomicItem newInstance() {
        return new InitInfoGetFlg();
    }

}

/*
 * $Log: InitInfoGetFlg.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

