package jp.co.ntt_f.ops.message.eis.node.items;

import jp.co.ntt_f.ops.base.message.eis.items.AbstractAtomicItem;
import jp.co.ntt_f.ops.base.message.eis.items.AbstractByteItem;

/**
 * <p>[概 要] 未確認画面表示フラグを表現します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 未確認画面表示フラグは 通信サーバ, 監視サーバによって参照、設定される項目のため、
 *            明示的に初期値を与えるコンストラクタ、setメソットを提供します。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大羽 秀樹
 */
public class MikakuFlg extends AbstractByteItem {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MikakuFlg.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 「確認していない」を示す定数です。
     */
    private static final byte FLG_NON = (byte)0;

    /**
     * 「確認した」を示す定数です。
     */
    private static final byte FLG_CHECK = (byte)1;

    /**
     * 「確認していない」を示すインスタンスです。
     */
    public static final MikakuFlg NON_CHECK = new MikakuFlg(FLG_NON);

    /**
     * 「確認した」を示すインスタンスです。
     */
    public static final MikakuFlg CHECK = new MikakuFlg(FLG_CHECK);

    /**
     * Null オブジェクトです。
     */
    public static final MikakuFlg NULL = new MikakuFlg();


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public MikakuFlg() {
        super();
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 指定された初期値でインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param flg 未確認画面表示フラグ
     */
    public MikakuFlg(byte flg) {
        super(flg);
    }

    /**
     * <p>[概 要] 「確認していない」であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 「確認していない」なら true、そうでなければ false
     */
    public boolean isNonCheck() {
        return (value == FLG_NON);
    }

    /**
     * <p>[概 要] 「確認した」であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 「確認した」なら true、そうでなければ false
     */
    public boolean isCheck() {
        return (value == FLG_CHECK);
    }

    /**
     * <p>[概 要] このクラスのインスタンスを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このクラスのインスタンス
     */
    protected AbstractAtomicItem newInstance() {
        return new MikakuFlg();
    }

}

/*
 * $Log: MikakuFlg.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
