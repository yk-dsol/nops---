package jp.co.ntt_f.ops.message.eis.node.items;

import jp.co.ntt_f.ops.base.message.eis.items.AbstractAtomicItem;
import jp.co.ntt_f.ops.base.message.eis.items.AbstractByteItem;

/**
 * <p>[概 要] エンジン有無フラグを表現します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] エンジン有無フラグは 通信サーバ, 監視サーバによって参照、設定される項目のため、
 *            明示的に初期値を与えるコンストラクタ、setメソットを提供します。</p>
  * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大羽 秀樹
 */
public final class EngineFlg extends AbstractByteItem {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EngineFlg.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * エンジン無しを示す値です。
     * (ビルにエンジンが無く、他ビルから電力供給なし)
     */
    private static final byte FLG_NON = (byte)0;

    /**
     * エンジン有りを示す値です。
     * (ビルにエンジンが有り、他ビルへの電力供給なし)
     */
    private static final byte FLG_EXIST = (byte)1;

    /**
     * エンジン有り（共有）を示す値です。
     * (ビルにエンジンが有り、他ビルへの電力供給あり)
     */
    private static final byte FLG_EXIST_COMMON = (byte)2;

    /**
     * エンジン無し（共有）を示す値です。
     * (ビルにエンジンが無く、他ビルから電力供給あり)
     */
    private static final byte FLG_NON_COMMON = (byte)3;

    /**
     * エンジン無しを示すインスタンスです。
     */
    public static final EngineFlg NON_ENGINE = new EngineFlg(FLG_NON);

    /**
     * エンジン有りを示すインスタンスです。
     */
    public static final EngineFlg EXIST_ENGINE = new EngineFlg(FLG_EXIST);

    /**
     * エンジン有り（共有）を示すインスタンスです。
     */
    public static final EngineFlg EXIST_ENGINE_COMMON = new EngineFlg(FLG_EXIST_COMMON);

    /**
     * エンジン無し（共有）を示すインスタンスです。
     */
    public static final EngineFlg NON_ENGINE_COMMON = new EngineFlg(FLG_NON_COMMON);

    /**
     * Null オブジェクトです。
     */
    public static final EngineFlg NULL = new EngineFlg();

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public EngineFlg() {
        super();
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 指定された初期値でインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param flg エンジン有無フラグ
     */
    public EngineFlg(byte flg) {
        super(flg);
    }

    /**
     * <p>[概 要] エンジン無しであるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return エンジン無しなら true、そうでなければ false
     */
    public boolean isNonEngine() {
        return (value == FLG_NON);
    }

    /**
     * <p>[概 要] エンジン有りであるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return エンジン有りなら true、そうでなければ false
     */
    public boolean isExistEngine() {
        return (value == FLG_EXIST);
    }

    /**
     * <p>[概 要] エンジン有り(共有)であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return エンジン有り（共有）なら true、そうでなければ false
     */
    public boolean isExistEngineCommon() {
        return (value == FLG_EXIST_COMMON);
    }

    /**
     * <p>[概 要] エンジン無し（共有）であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return エンジン無し（共有）なら true、そうでなければ false
     */
    public boolean isNonEngineCommon() {
        return (value == FLG_NON_COMMON);
    }

    /**
     * <p>[概 要] このクラスのインスタンスを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このクラスのインスタンス
     */
    protected AbstractAtomicItem newInstance() {
        return new EngineFlg();
    }

}

/*
 * $Log: EngineFlg.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

