package jp.co.ntt_f.ops.message.eis.base.items;

import jp.co.ntt_f.ops.base.message.eis.items.AbstractAtomicItem;
import jp.co.ntt_f.ops.base.message.eis.items.AbstractByteItem;

/**
 * <p>[概 要] グループリーダーを表現します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 上田 友彦
 */
public final class SwitchBackGroupLeaderFlag extends AbstractByteItem {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SwitchBackGroupLeaderFlag.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 対象外を示す値です。
     */
    private static final byte FLG_NON_LEADER = (byte) 0;

    /**
     * リーダ－を示す値です。
     */
    private static final byte FLG_LEADER = (byte) 1;

    /**
     * NULL オブジェクトです。
     */
    public static final SwitchBackGroupLeaderFlag NULL = new SwitchBackGroupLeaderFlag();

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SwitchBackGroupLeaderFlag() {
        super();
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 指定された初期値でインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param flg グループリーダのフラグ
     * @throws IllegalArgumentException value のサイズが内部で保持しているバイト配列の
     *         サイズを超えている場合
     */
    public SwitchBackGroupLeaderFlag(boolean flg) {
        super();
        if (flg) {
            super.updateValue(FLG_LEADER);
        } else {
            super.updateValue(FLG_NON_LEADER);
        }
    }

    /**
     * <p>[概 要] このクラスのインスタンスを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このクラスのインスタンス
     */
    protected AbstractAtomicItem newInstance() {
        return new SwitchBackGroupLeaderFlag();
    }

    /**
     * <p>[概 要] グループリーダであるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return グループリーダなら true、そうでなければ false
     */
    public boolean isGroupLeader() {
        return (value == FLG_LEADER);
    }
}

/*
 * $Log: SwitchBackGroupLeaderFlag.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
