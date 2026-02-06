package jp.co.ntt_f.ops.message.eis.node.items;

import jp.co.ntt_f.ops.base.message.eis.items.AbstractAtomicItem;
import jp.co.ntt_f.ops.base.message.eis.items.AbstractByteItem;

/**
 * <p>[概 要] 警報マスク中フラグを表現します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 警報マスク中フラグは 通信サーバ, 監視サーバによって参照、設定される項目のため、
 *            明示的に初期値を与えるコンストラクタ、setメソットを提供します。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大羽 秀樹
 */
public final class KeihoMskcFlg extends AbstractByteItem {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: KeihoMskcFlg.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 対象外(表示対象)を示す変数です。
     */
    private static final byte FLG_NON = (byte)0;

    /**
     * 対象(表示しない)を示す変数です。
     */
    private static final byte FLG_TARGET = (byte)1;

    /**
     * 中断(マスクを中断し表示対象)を示す変数です。
     */
    private static final byte FLG_SUSPEND = (byte)2;

    /**
     * 対象外(表示対象)を示すインスタンスです。
     */
    public static final KeihoMskcFlg NON_TARGET = new KeihoMskcFlg(FLG_NON);

    /**
     * 対象(表示しない)を示すインスタンスです。
     */
    public static final KeihoMskcFlg TARGET = new KeihoMskcFlg(FLG_TARGET);

    /**
     * 中断(マスクを中断し表示対象)を示すインスタンスです。
     */
    public static final KeihoMskcFlg SUSPEND = new KeihoMskcFlg(FLG_SUSPEND);

    /**
     * Null オブジェクトです。
     */
    public static final KeihoMskcFlg NULL = new KeihoMskcFlg();

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public KeihoMskcFlg() {
        super();
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 指定された初期値でインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param flg 警報マスク中フラグ
     */
    public KeihoMskcFlg(byte flg) {
        super(flg);
    }

    /**
     * <p>[概 要] 対象外(表示対象)であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対象外(表示対象)なら true、そうでなければ false
     */
    public boolean isNonTarget() {
        return (value == FLG_NON);
    }

    /**
     * <p>[概 要] 対象(表示しない)であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対象(表示しない)なら true、そうでなければ false
     */
    public boolean isTarget() {
        return (value == FLG_TARGET);
    }

    /**
     * <p>[概 要] 中断(マスクを中断し表示対象)であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 中断(マスクを中断し表示対象)なら true、そうでなければ false
     */
    public boolean isSuspend() {
        return (value == FLG_SUSPEND);
    }

    /**
     * <p>[概 要] このクラスのインスタンスを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このクラスのインスタンス
     */
    protected AbstractAtomicItem newInstance() {
        return new KeihoMskcFlg();
    }

}

/*
 * $Log: KeihoMskcFlg.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */