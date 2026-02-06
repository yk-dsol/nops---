package jp.co.ntt_f.ops.message.eis.node.items;

import jp.co.ntt_f.ops.base.message.eis.items.AbstractAtomicItem;
import jp.co.ntt_f.ops.base.message.eis.items.AbstractByteItem;

/**
 * <p>[概 要] 変更通知フラグを表現するクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 藤本 薫
 */
public final class ChgNoticeFlag extends AbstractByteItem {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ChgNoticeFlag.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 設備変更無を示す定数です。
     */
    private static final byte FLAG_OFF = (byte)0;

    /**
     * 設備変更有を示す定数です。
     */
    private static final byte FLAG_ON = (byte)1;

    /**
     * NULLオブジェクトです。
     */
    public static final ChgNoticeFlag NULL = new ChgNoticeFlag();

    /**
     * 設備変更無を示すインスタンスです。
     */
    public static final ChgNoticeFlag OFF = new ChgNoticeFlag(FLAG_OFF);

    /**
     * 設備変更有を示すインスタンスです。
     */
    public static final ChgNoticeFlag ON = new ChgNoticeFlag(FLAG_ON);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public ChgNoticeFlag() {
        super();
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 指定された初期値でインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param flag 変更通知フラグ
     */
    public ChgNoticeFlag(byte flag) {
        super(flag);
    }

    /**
     * <p>[概 要] 変更通知フラグが設備変更無であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備変更無ならtrue、そうでなければfalse
     */
    public boolean isOff() {
        return (value == FLAG_OFF);
    }

    /**
     * <p>[概 要] 変更通知フラグが設備変更有であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備変更有ならtrue、そうでなければfalse
     */

    public boolean isOn() {
        return (value == FLAG_ON);
    }

    /**
     * <p>[概 要] このクラスのインスタンスを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このクラスのインスタンス
     */
    protected AbstractAtomicItem newInstance() {
        return new ChgNoticeFlag();
    }

}

/*
 * $Log: ChgNoticeFlag.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
