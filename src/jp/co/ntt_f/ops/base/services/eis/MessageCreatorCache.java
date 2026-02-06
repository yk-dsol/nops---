package jp.co.ntt_f.ops.base.services.eis;

import jp.co.nttcom.raspberry.integration.systemconnection.messagedefinition.IMessageCreator;
import jp.co.nttcom.raspberry.services.control.ComwareAppInitFinException;

/**
 * <p>[概 要] 電文生成オブジェクトのキャッシュです。</p>
 * <p>[詳 細] メッセージ ID と電文生成オブジェクトのマッピングをキャッシュします。</p>
 * <p>[備 考] 電文生成オブジェクトは必ず Raspberry フレームワークが提供する
 *            IMessageCreator インターフェースを実装しなければなりません。</p>
 * <p>[同 期] スレッド互換 - このクラスを安全に並行して使用するためには
 *            外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 * @see AbstractSimpleObjectCache
 */
public final class MessageCreatorCache extends AbstractSimpleObjectCache {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MessageCreatorCache.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * このクラスの唯一のインスタンスです。
     */
    private static final MessageCreatorCache instance = new MessageCreatorCache();

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private MessageCreatorCache() {
    }

    /**
     * <p>[概 要] このクラスのインスタンスを返します。</p>
     * <p>[詳 細] このクラスのインスタンスはこのメソッドでのみ取得可能です。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このクラスのインスタンス
     */
    public static MessageCreatorCache getInstance() {
        return instance;
    }

    /**
     * <p>[概 要] 電文 ID に対応する電文生成オブジェクトを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 電文生成オブジェクトがキャッシュされていない場合は null を
     *            返します。</p>
     * @param messageId 電文 ID
     * @return 電文生成オブジェクト
     */
    public IMessageCreator get(String messageId) {
        return (IMessageCreator)cache.get(messageId);
    }

    /**
     * <p>[概 要] 電文生成オブジェクトを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param className クラス名
     * @return 電文生成オブジェクト
     * @throws ComwareAppInitFinException オブジェクトの生成に失敗した場合
     */
    protected Object createCachedObject(String className)
        throws ComwareAppInitFinException
    {
        return createObject(loadClass(className, IMessageCreator.class.getName()));
    }

}

/*
 * $Log: MessageCreatorCache.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
