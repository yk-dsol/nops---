package jp.co.ntt_f.ops.message.eis.node.items;

import jp.co.ntt_f.ops.base.message.eis.items.AbstractAtomicItem;
import jp.co.ntt_f.ops.base.message.eis.items.AbstractByteItem;

/**
 * <p>[概 要] 発生・復旧フラグを表現します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 発生・復旧フラグは 通信サーバ, 監視サーバによって参照、設定される項目のため、
 *            明示的に初期値を与えるコンストラクタ、setメソットを提供します。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 榎本 只広
 */
public final class HeHuFlg extends AbstractByteItem {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: HeHuFlg.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 復旧を示す値です。
     */
    private static final byte FLG_REST = 0;

    /**
     * 発生を示す値です。
     */
    private static final byte FLG_GEN = 1;

     /**
     * Null オブジェクトです。
     */
    public static final HeHuFlg NULL = new HeHuFlg();

    /**
     * 復旧 オブジェクトです。
     */
    public static final HeHuFlg REST = new HeHuFlg(FLG_REST);

    /**
     * 発生 オブジェクトです。
     */
    public static final HeHuFlg GEN = new HeHuFlg(FLG_GEN);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public HeHuFlg() {
        super();
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 指定された初期値でインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param flg 発生・復旧フラグ
     */
    public HeHuFlg(byte flg) {
        super(flg);
    }

    /**
     * <p>[概 要] 発生・復旧フラグが復旧であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 復旧なら true、そうでなければ false
     */
    public boolean isRest() {
        return (value == FLG_REST);
    }

    /**
     * <p>[概 要] 発生・復旧フラグが発生であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発生なら true、そうでなければ false
     */
    public boolean isGen() {
        return (value == FLG_GEN);
    }


    /**
     * <p>[概 要] このクラスのインスタンスを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このクラスのインスタンス
     */
    protected AbstractAtomicItem newInstance() {
        return new HeHuFlg();
    }

}

/*
 * $Log: HeHuFlg.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
