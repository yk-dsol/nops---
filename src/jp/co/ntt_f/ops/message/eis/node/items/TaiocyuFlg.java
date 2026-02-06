package jp.co.ntt_f.ops.message.eis.node.items;

import jp.co.ntt_f.ops.base.message.eis.items.AbstractAtomicItem;
import jp.co.ntt_f.ops.base.message.eis.items.AbstractByteItem;

/**
 * <p>[概 要] 対応中フラグを表現します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 対応中フラグは 通信サーバ, 監視サーバによって参照、設定される項目のため、
 *            明示的に初期値を与えるコンストラクタ、setメソットを提供します。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大羽 秀樹
 */
public class TaiocyuFlg extends AbstractByteItem {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TaiocyuFlg.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 対応前を示す定数です。
     */
    private static final byte FLG_BEFORE = (byte)0;

    /**
     * 対応中を示す定数です。
     */
    private static final byte FLG_SUPPORT = (byte)1;

    /**
     * Null オブジェクトです。
     */
    public static final TaiocyuFlg NULL = new TaiocyuFlg();

    /**
     * 対応前を示すインスタンスです。
     */
    public static final TaiocyuFlg BEFORE_SUPPORT = new TaiocyuFlg(FLG_BEFORE);

    /**
     * 対応中を示すインスタンスです。
     */
    public static final TaiocyuFlg SUPPORT = new TaiocyuFlg(FLG_SUPPORT);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public TaiocyuFlg() {
        super();
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 指定された初期値でインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param flg 対応中フラグ
     */
    public TaiocyuFlg(byte flg) {
        super(flg);
    }

    /**
     * <p>[概 要] 対応前であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応前なら true、そうでなければ false
     */
    public boolean isBeforeSupport() {
        return (value == FLG_BEFORE);
    }

    /**
     * <p>[概 要] 対応中であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応中なら true、そうでなければ false
     */
    public boolean isSupport() {
        return (value == FLG_SUPPORT);
    }

    /**
     * <p>[概 要] このクラスのインスタンスを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このクラスのインスタンス
     */
    protected AbstractAtomicItem newInstance() {
        return new TaiocyuFlg();
    }

}

/*
 * $Log: TaiocyuFlg.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */