package jp.co.ntt_f.ops.message.eis.node.items;

import jp.co.ntt_f.ops.base.message.eis.items.AbstractAtomicItem;
import jp.co.ntt_f.ops.base.message.eis.items.AbstractByteItem;

/**
 * <p>[概 要] 設定値状態識別ＣＤを表現します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 設定値状態識別ＣＤは 通信サーバ, 監視サーバによって参照、設定される項目のため、
 *            明示的に初期値を与えるコンストラクタを提供します。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 榎本 只広
 */
public final class SetteiJyotaisbtCd extends AbstractByteItem {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SetteiJyotaisbtCd.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 通常を示す変数です。
     */
    private static final byte FLG_NOMAL = (byte)0;

    /**
     * データ作成中を示す変数です。
     */
    private static final byte FLG_DATA_MAKE_DURING = (byte)1;

    /**
     * 通常を示すインスタンスです。
     */
    public static final SetteiJyotaisbtCd NOMAL = new SetteiJyotaisbtCd(FLG_NOMAL);

    /**
     * データ作成中を示すインスタンスです。
     */
    public static final SetteiJyotaisbtCd DATA_MAKE_DURING = new SetteiJyotaisbtCd(FLG_DATA_MAKE_DURING);

    /**
     * Null オブジェクトです。
     */
    public static final SetteiJyotaisbtCd NULL = new SetteiJyotaisbtCd();

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SetteiJyotaisbtCd() {
        super();
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 指定された初期値でインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param cd 設定値状態識別ＣＤ
     */
    public SetteiJyotaisbtCd(byte cd) {
        super(cd);
    }

    /**
     * <p>[概 要] 通常であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 通常なら true、そうでなければ false
     */
    public boolean isNomal() {
        return (value == FLG_NOMAL);
    }

    /**
     * <p>[概 要] データ作成中であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return データ作成中なら true、そうでなければ false
     */
    public boolean isDataMakeDuring() {
        return (value == FLG_DATA_MAKE_DURING);
    }

    /**
     * <p>[概 要] このクラスのインスタンスを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このクラスのインスタンス
     */
    protected AbstractAtomicItem newInstance() {
        return new SetteiJyotaisbtCd();
    }

}

/*
 * $Log: SetteiJyotaisbtCd.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

