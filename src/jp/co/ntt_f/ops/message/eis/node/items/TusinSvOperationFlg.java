package jp.co.ntt_f.ops.message.eis.node.items;

import jp.co.ntt_f.ops.base.message.eis.items.AbstractAtomicItem;
import jp.co.ntt_f.ops.base.message.eis.items.AbstractShortItem;

/**
 * <p>[概 要] 通信ＳＶ操作フラグを表現します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 通信ＳＶ操作フラグは 通信サーバ, 監視サーバによって参照、設定される項目のため、
 *            明示的に初期値を与えるコンストラクタ、setメソットを提供します。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <P>[履 歴] 2006/06/15 CWK2-0187 PT2 対応により追加。
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/06/15 鈴木 加奈 初版
 */
public final class TusinSvOperationFlg extends AbstractShortItem {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TusinSvOperationFlg.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * サーバ操作なしを示す定数です。
     */
    private static final short FLG_NOMAL = (short)0;

    /**
     * サーバ操作中を示す定数です。
     */
    private static final short FLG_OPERATION = (short)1;

    /**
     * Null オブジェクトです。
     */
    public static final TusinSvOperationFlg NULL = new TusinSvOperationFlg();

    /**
     * サーバ操作なしを示すインスタンスです。
     */
    public static final TusinSvOperationFlg NOMAL = new TusinSvOperationFlg(FLG_NOMAL);

    /**
     * サーバ操作中を示すインスタンスです。
     */
    public static final TusinSvOperationFlg OPERATION = new TusinSvOperationFlg(FLG_OPERATION);



    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public TusinSvOperationFlg() {
        super();
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 指定された初期値でインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param flg 通信ＳＶ操作フラグ
     */
    public TusinSvOperationFlg(short flg) {
        super(flg);
    }

    /**
     * <p>[概 要] 通信ＳＶ操作フラグがサーバ操作なしであるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サーバ操作なしなら true、そうでなければ false
     */
    public boolean isOFF() {
        return (value == FLG_NOMAL);
    }

    /**
     * <p>[概 要] 通信ＳＶ操作フラグがサーバ操作中であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サーバ操作中なら true、そうでなければ false
     */
    public boolean isON() {
        return (value == FLG_OPERATION);
    }

    /**
     * <p>[概 要] このクラスのインスタンスを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このクラスのインスタンス
     */
    protected AbstractAtomicItem newInstance() {
        return new TusinSvOperationFlg();
    }

}

/*
 * $Log: TusinSvOperationFlg.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
