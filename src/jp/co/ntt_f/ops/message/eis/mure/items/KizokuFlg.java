package jp.co.ntt_f.ops.message.eis.mure.items;

import jp.co.ntt_f.ops.base.message.eis.IValidatable;
import jp.co.ntt_f.ops.base.message.eis.items.AbstractAtomicItem;
import jp.co.ntt_f.ops.base.message.eis.items.AbstractSingleByteStringItem;

/**
 * <p>[概 要] 継続フラグを表現します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 継続フラグは MURE/IMRE によって設定される項目であり、通信サーバ上の
 *            業務プログラムは常に値を参照するのみとなります。
 *            このため、このクラスでは明示的な初期値を与えることが可能となる
 *            コンストラクタは提供しません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 田中 謙司
 */
public final class KizokuFlg extends AbstractSingleByteStringItem implements IValidatable {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: KizokuFlg.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * バイト配列のサイズです。
     */
    private static final int SIZE = 1;

    /**
     * Null オブジェクトです。
     */
    public static final KizokuFlg NULL = new KizokuFlg();

    /**
     * 終了を示します。
     */
    private static final String FLG_FORM1_FINISH = "0";

    /**
     * 継続情報ありを示します。
     */
    private static final String FLG_FORM1_CONTINUE = "1";

    /**
     * 終了を示します。
     */
    private static final String FLG_FORM2_FINISH = "A";

    /**
     * 継続情報ありを示します。
     */
    private static final String FLG_FORM2_CONTINUE = "B";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public KizokuFlg() {
        super(SIZE);
    }

    /**
     * <p>[概 要] このクラスのインスタンスを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このクラスのインスタンス
     */
    protected AbstractAtomicItem newInstance() {
        return new KizokuFlg();
    }

    /**
     * <p>[概 要] 終了かどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 終了なら true、継続情報ありなら false
     */
    public boolean isFinish() {
        return (FLG_FORM1_FINISH.equals(value)
                || FLG_FORM2_FINISH.equals(value));
    }

    /**
     * <p>[概 要] 継続情報ありかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 継続情報ありなら true、終了なら false
     */
    public boolean isContinue() {
        return (FLG_FORM1_CONTINUE.equals(value)
                || FLG_FORM2_CONTINUE.equals(value));
    }

    /**
     * <p>[概 要] フォーマット２かどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return フォーマット２なら true、それ以外ならfalse
     */
    public boolean isFormat2() {
        return (value.equals(FLG_FORM2_FINISH)
              || value.equals(FLG_FORM2_CONTINUE));
    }

    /**
     * <p>[概 要] 継続フラグが範囲内であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 範囲内なら true、範囲外なら false
     * @see jp.co.ntt_f.ops.base.message.eis.IValidatable#isValid()
     */
    public boolean isValid() {
        return ((value != null)
             && ((value.equals(FLG_FORM1_FINISH))
             ||  (value.equals(FLG_FORM1_CONTINUE))
             ||  (value.equals(FLG_FORM2_FINISH))
             ||  (value.equals(FLG_FORM2_CONTINUE))));
    }
}

/*
 * $Log: KizokuFlg.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
