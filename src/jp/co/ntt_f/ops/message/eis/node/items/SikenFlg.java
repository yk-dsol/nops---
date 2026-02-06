package jp.co.ntt_f.ops.message.eis.node.items;

import jp.co.ntt_f.ops.base.message.eis.items.AbstractAtomicItem;
import jp.co.ntt_f.ops.base.message.eis.items.AbstractByteItem;

/**
 * <p>[概 要] 装置試験中フラグを表現します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 装置試験中フラグは 通信サーバ, 監視サーバによって参照、設定される項目のため、
 *            明示的に初期値を与えるコンストラクタ、setメソットを提供します。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大羽 秀樹
 */
public final class SikenFlg extends AbstractByteItem {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SikenFlg.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 未試験を示す定数です。
     */
    private static final byte FLG_NON = (byte)0;

    /**
     * 試験中を示す定数です。
     */
    private static final byte FLG_TEST = (byte)1;

    /**
     * 未試験を示すインスタンスです。
     */
    public static final SikenFlg NON_TEST = new SikenFlg(FLG_NON);

    /**
     * 試験中を示すインスタンスです。
     */
    public static final SikenFlg TEST = new SikenFlg(FLG_TEST);

    /**
     * Null オブジェクトです。
     */
    public static final SikenFlg NULL = new SikenFlg();

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SikenFlg() {
        super();
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 指定された初期値でインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param flg 装置試験中フラグ
     */
    public SikenFlg(byte flg) {
        super(flg);
    }

    /**
     * <p>[概 要] 未試験であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 未試験なら true、そうでなければ false
     */
    public boolean isNonTest() {
        return (value == FLG_NON);
    }

    /**
     * <p>[概 要] 試験中であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 試験中なら true、そうでなければ false
     */
    public boolean isTest() {
        return (value == FLG_TEST);
    }
    /**
     * <p>[概 要] このクラスのインスタンスを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このクラスのインスタンス
     */
    protected AbstractAtomicItem newInstance() {
        return new SikenFlg();
    }

}

/*
 * $Log: SikenFlg.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
