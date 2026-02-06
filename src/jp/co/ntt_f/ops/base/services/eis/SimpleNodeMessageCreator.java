package jp.co.ntt_f.ops.base.services.eis;

/**
 * <p>[概 要] ノード間通信における電文オブジェクト生成クラスです。</p>
 * <p>[詳 細] 抽象クラスのクラス説明を参照して下さい。</p>
 * <p>[備 考] 抽象クラスのクラス説明を参照して下さい。</p>
 * <p>[同 期] スレッドセーフ - このクラスのインスタンスは可変ですが、
 *            全てのメソッドが複数のスレッドから並行して使用できるよう
 *            十分な内部での同期を含んでいます。外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 */
public class SimpleNodeMessageCreator extends AbstractRootMessageCreator {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SimpleNodeMessageCreator.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 電文 ID のオフセットです。
     */
    private static final int MESSAGE_ID_OFFSET = 19;

    /**
     * 電文 ID の長さです。
     */
    private static final int MESSAGE_ID_LENGTH = 6;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SimpleNodeMessageCreator() {
    }

    /**
     * <p>[概 要] 電文 ID のオフセットを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 電文 ID のオフセット
     */
    protected int getMessageIdOffset() {
        return MESSAGE_ID_OFFSET;
    }

    /**
     * <p>[概 要] 電文 ID のバイト数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 電文 ID のバイト数
     */
    protected int getMessageIdLength() {
        return MESSAGE_ID_LENGTH;
    }

}

/*
 * $Log: SimpleNodeMessageCreator.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
