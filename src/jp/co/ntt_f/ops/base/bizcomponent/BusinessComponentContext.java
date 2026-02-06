package jp.co.ntt_f.ops.base.bizcomponent;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

//CWK2-0039SP 追加開始
import java.util.Collection;
import java.util.Collections;
//CWK2-0039SP 追加終了

/**
 * <p>[概 要] ビジネスコンポーネント間で共有するオブジェクトを格納するクラスです。</p>
 * <p>[詳 細] ビジネスコンポーネント間で共有するオブジェクトを格納します。
 *            ビジネスオブジェクトは、同オブジェクト内のBusinessComponentContentに格納します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] J2SE 1.4.2, Raspberry1.3.7</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 上田 友彦
 * @author 2006/02/10 重井 真 CWK2-0089SI3 バグ修正
 * @author 2006/04/14 重井 真 CWK2-0039SP  ログ改善
 */
public class BusinessComponentContext implements Cloneable {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BusinessComponentContext.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ビジネスコンポーネント間で共有するオブジェクトを格納するMapです。
     */
    private Map map;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] HashMapを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public BusinessComponentContext() {
        map = new HashMap();
    }

    /**
     * <p>[概 要] ビジネスコンポーネント間で共有するオブジェクトを名前を指定して設定します。</p>
     * <p>[詳 細] ビジネスコンポーネント間で共有するオブジェクトを名前を指定して設定します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param key 定める名前
     * @param value 共有するオブジェクト
     */
    public void put(String key, Object value) {
        map.put(key, value);
    }

    /**
     * <p>[概 要] ビジネスコンポーネント間で共有するオブジェクトを名前を指定して取得します。</p>
     * <p>[詳 細] ビジネスコンポーネント間で共有するオブジェクトを名前を指定して取得します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param key 指定する名前
     * @return 指定した名前に対応するオブジェクト
     */
    public Object get(String key) {
        return map.get(key);
    }

    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {
        return map.toString();
    }

    /**
     * <p>[概 要] このオブジェクトのシャロウコピーを作成して返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return コピーオブジェクトのインスタンス
     */
    public Object clone() {
        //コピーオブジェクトのインスタンス
        //CWK2-0089 SI3 修正開始
        //BusinessComponentContext businessComponentContext =
        //    new BusinessComponentContext();
        BusinessComponentContext businessComponentContext = null;

        try {
            businessComponentContext = (BusinessComponentContext)super.clone();
        } catch (CloneNotSupportedException e) {
            // Object#clone を呼び出しているので実際にこの例外を
            // キャッチすることはありえない点に注意
            businessComponentContext = new BusinessComponentContext();
        }
        //CWK2-0089 SI3 修正完了

        //共有するオブジェクトを格納するMapのコピー
        Set set = map.keySet();
        Iterator iter = set.iterator();
        while (iter.hasNext()) {
            String key = (String) iter.next();
            Object obj = map.get(key);
            businessComponentContext.put(key, obj);
        }
        return (businessComponentContext);
    }

    /**
     * <p>[概 要] 指定された名前でオブジェクトが設定されているかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0039SP 対応により追加。</p>
     * @param key 指定された名前
     * @return オブジェクトが設定されていれば true、そうでなければ false
     */
    public boolean containsKey(String key) {
        return map.containsKey(key);
    }

    /**
     * <p>[概 要] このコンテキストに格納されているキーのセットビューを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] このメソッドが返すキーのセットビューは読み取り専用です。</p>
     * <p>[履 歴] CWK2-0039SP 対応により追加。</p>
     * @return このコンテキストに格納されているキーのセットビュー
     */
    public Set keySet() {
        return Collections.unmodifiableSet(map.keySet());
    }

    /**
     * <p>[概 要] このコンテキストに格納されている値のコレクションビューを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] このメソッドが返す値のコレクションビューは読み取り専用です。</p>
     * <p>[履 歴] CWK2-0039SP 対応により追加。</p>
     * @return このコンテキストに格納されている値のコレクションビュー
     */
    public Collection values() {
        return Collections.unmodifiableCollection(map.values());
    }

}

/*
 * $Log: BusinessComponentContext.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
