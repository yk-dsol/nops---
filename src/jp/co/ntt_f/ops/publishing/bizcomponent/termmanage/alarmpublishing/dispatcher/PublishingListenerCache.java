package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.dispatcher;

import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.services.eis.AbstractSimpleObjectCache;
import jp.co.nttcom.raspberry.services.control.ComwareAppInitFinException;

/**
 * <p>[概 要] リスナから生成されるビジネスコンポーネントのキャッシュです。</p>
 * <p>[詳 細] 電文 ID とビジネスコンポーネントのマッピングをキャッシュします。</p>
 * <p>[備 考] ビジネスコンポーネントは必ずシステム基盤が提供する IBusinessComponent
 *            インターフェースを実装しなければなりません。</p>
 * <p>[同 期] スレッド互換 - このクラスを安全に並行して使用するためには
 *            外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大藪 有理
 * @see AbstractSimpleObjectCache
 */
public final class PublishingListenerCache extends AbstractSimpleObjectCache {
    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: PublishingListenerCache.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * このクラスの唯一のインスタンスです。
     */
    private static final PublishingListenerCache instance = new PublishingListenerCache();

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private PublishingListenerCache() {
    }

    /**
     * <p>[概 要] このクラスのインスタンスを返します。</p>
     * <p>[詳 細] このクラスのインスタンスはこのメソッドでのみ取得可能です。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このクラスのインスタンス
     */
    public static PublishingListenerCache getInstance() {
        return instance;
    }

    /**
     * <p>[概 要] 電文 ID に対応するビジネスコンポーネントの class オブジェクトを
     *            返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] class オブジェクトがキャッシュされていない場合は null を返します。</p>
     * @param messageId 電文 ID
     * @return ビジネスコンポーネントの class オブジェクト
     */
    public Class get(String messageId) {
        return (Class)cache.get(messageId);
    }

    /**
     * <p>[概 要] ビジネスコンポーネントの Class オブジェクトを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param className クラス名
     * @return ビジネスコンポーネントの Class オブジェクト
     * @throws ComwareAppInitFinException オブジェクトの生成に失敗した場合
     */
    protected Object createCachedObject(String className)
        throws ComwareAppInitFinException
    {
        return loadClass(className, IBusinessComponent.class.getName());
    }

}

/*
 * $Log: PublishingListenerCache.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
