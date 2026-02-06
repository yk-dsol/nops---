package jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.mureimreconnect.mureimreconnect;

import jp.co.ntt_f.ops.base.message.eis.items.AbstractAtomicItem;
import jp.co.ntt_f.ops.base.message.eis.items.AbstractShortItem;

/**
 * <p>[概 要] ＭＵＲＥ接続設定電文送信可否を表現します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] ＭＵＲＥ接続設定電文送信可否は 通信サーバによって参照、設定される項目のため、
 *            明示的に初期値を与えるコンストラクタ、setメソットを提供します。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <P>[履 歴] 2006/07/20 CWK2-0187 PT2 対応により追加。
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/07/20 津崎 真一 初版
 */
public class MURESendFlg extends AbstractShortItem {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MURESendFlg.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 送信するを示す定数です。
     */
    private static final short FLG_SEND = (short)0;

    /**
     * 送信しないを示す定数です。
     */
    private static final short FLG_NOT_SEND = (short)1;

    /**
     * Null オブジェクトです。
     */
    public static final MURESendFlg NULL = new MURESendFlg();

    /**
     * 送信するを示すインスタンスです。
     */
    public static final MURESendFlg SEND = new MURESendFlg(FLG_SEND);

    /**
     * 送信しないを示すインスタンスです。
     */
    public static final MURESendFlg NOT_SEND = new MURESendFlg(FLG_NOT_SEND);
    
    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public MURESendFlg() {
        super();
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 指定された初期値でインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param flg ＭＵＲＥ接続設定電文送信可否フラグ
     */
    public MURESendFlg(short flg) {
        super(flg);
    }

    /**
     * <p>[概 要] ＭＵＲＥ接続設定電文送信可否フラグが送信するであるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 送信するなら true、そうでなければ false
     */
    public boolean isSend() {
        return (value == FLG_SEND);
    }

    /**
     * <p>[概 要] ＭＵＲＥ接続設定電文送信可否フラグが送信しないであるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 送信しないなら true、そうでなければ false
     */
    public boolean isNotSend() {
        return (value == FLG_NOT_SEND);
    }

    /**
     * <p>[概 要] このクラスのインスタンスを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このクラスのインスタンス
     */
    protected AbstractAtomicItem newInstance() {
        return new MURESendFlg();
    }
}
