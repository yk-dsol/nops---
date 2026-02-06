package jp.co.ntt_f.ops.message.eis.node.items;

import jp.co.ntt_f.ops.base.message.eis.items.AbstractAtomicItem;
import jp.co.ntt_f.ops.base.message.eis.items.AbstractByteItem;

/**
 * <p>[概 要] 新設中試験モードフラグを表現します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 新設中試験モードフラグは 通信サーバ, 監視サーバによって参照、設定される項目のため、
 *            明示的に初期値を与えるコンストラクタ、setメソットを提供します。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大羽 秀樹
 */
public class SinsetuFlg extends AbstractByteItem {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SinsetuFlg.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 無しを示す定数です。
     */
    private static final byte FLG_NON = (byte)0;

    /**
     * 有りを示す定数です。
     */
    private static final byte FLG_EXIST = (byte)1;

    /**
     * 無しを示すインスタンスです。
     */
    public static final SinsetuFlg NOT_EXIST = new SinsetuFlg(FLG_NON);

    /**
     * 有りを示すインスタンスです。
     */
    public static final SinsetuFlg EXIST = new SinsetuFlg(FLG_EXIST);

    /**
     * Null オブジェクトです。
     */
    public static final SinsetuFlg NULL = new SinsetuFlg();


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SinsetuFlg() {
        super();
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 指定された初期値でインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param flg 新設中試験モードフラグ
     */
    public SinsetuFlg(byte flg) {
        super(flg);
    }

    /**
     * <p>[概 要] 無しであるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 無しなら true、そうでなければ false
     */
    public boolean isNotExist() {
        return (value == FLG_NON);
    }

    /**
     * <p>[概 要] 有りであるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 有りなら true、そうでなければ false
     */
    public boolean isExist() {
        return (value == FLG_EXIST);
    }

    /**
     * <p>[概 要] このクラスのインスタンスを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このクラスのインスタンス
     */
    protected AbstractAtomicItem newInstance() {
        return new SinsetuFlg();
    }

}

/*
 * $Log: SinsetuFlg.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */