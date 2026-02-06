package jp.co.ntt_f.ops.message.eis.node.items;

import java.text.SimpleDateFormat;
import java.util.Date;

import jp.co.ntt_f.ops.base.message.eis.items.AbstractAtomicItem;
import jp.co.ntt_f.ops.base.message.eis.items.AbstractLongItem;

/**
 * <p>[概 要] DT復旧日時を表現します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 藤本 薫
 */
public final class DTHukkyuMdt extends AbstractLongItem {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: DTHukkyuMdt.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * NULLオブジェクトです。
     */
    public static final DTHukkyuMdt NULL = new DTHukkyuMdt();

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public DTHukkyuMdt() {
        super();
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 指定された初期値でインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param dtHukkyuMdt DT復旧日時
     */
    public DTHukkyuMdt(long dtHukkyuMdt) {
        super(dtHukkyuMdt);
    }

    /**
     * <p>[概 要] このクラスのインスタンスを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このクラスのインスタンス
     */
    protected AbstractAtomicItem newInstance() {
        return new DTHukkyuMdt();
    }

    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] YYYY/MM/DD hh:mm:ssの形式に変換した結果を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        SimpleDateFormat df = new SimpleDateFormat("yyyy/MM/dd HH:mm:ss");
        return df.format(new Date(value));

    }

}

/*
 * $Log: DTHukkyuMdt.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */