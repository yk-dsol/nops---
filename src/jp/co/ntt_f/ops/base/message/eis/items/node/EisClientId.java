package jp.co.ntt_f.ops.base.message.eis.items.node;

import jp.co.ntt_f.ops.base.message.eis.ReceiptClientId;
import jp.co.ntt_f.ops.base.message.eis.items.AbstractAtomicItem;
import jp.co.ntt_f.ops.base.message.eis.items.AbstractSingleByteStringItem;

/**
 * <p>[概 要] クライアント ID を表現します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] ClientId という名称は Raspberry が使用しているため、
 *            クラス名には用いていません。</p>
 * <p>[同 期] 不変 - このクラスのインスタンスは定数として扱えます。
 *            外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 */
public final class EisClientId extends AbstractSingleByteStringItem {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EisClientId.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * Null オブジェクトです。
     */
    public static final EisClientId NULL = new EisClientId();

    /**
     * 通信サーバを示します。
     */
    public static final EisClientId MEDIATION
        = new EisClientId(ReceiptClientId.MEDIATION);

    /**
     * 監視サーバを示します。
     */
    public static final EisClientId MONITORING
        = new EisClientId(ReceiptClientId.MONITORING);

    /**
     * 計測情報収集サーバを示します。
     */
    public static final EisClientId MEASUREMENT
        = new EisClientId(ReceiptClientId.MEASUREMENT);

    /**
     * 配信サーバを示します。
     */
    public static final EisClientId PUBLISHING
        = new EisClientId(ReceiptClientId.PUBLISHING);

    /**
     * 業務サーバを示します。
     */
    public static final EisClientId OPERATION
        = new EisClientId(ReceiptClientId.OPERATION);

    /**
     * バイト配列のサイズです。
     */
    public static final int SIZE = 15;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public EisClientId() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 指定された初期値でインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param clientId クライアント ID
     */
    public EisClientId(String clientId) {
        super(SIZE, clientId);
    }

    /**
     * <p>[概 要] このクラスのインスタンスを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このクラスのインスタンス
     */
    protected AbstractAtomicItem newInstance() {
        return new EisClientId();
    }

}

/*
 * $Log: EisClientId.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
