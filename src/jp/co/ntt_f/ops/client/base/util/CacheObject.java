package jp.co.ntt_f.ops.client.base.util;

import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.HashMap;
import java.util.Set;

/**
 * <p>[概 要] クライアント情報を表現し、制御を行います。</p>
 * <p>[詳 細] 指定されたキーで格納又は取り出し又は削除を行います。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 西村 正英
 */
public final class CacheObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CacheObject.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * このクラスの唯一のインスタンスです。
     */
    private static CacheObject thisInstance = new CacheObject();

    /**
     * デフォルトのキャッシュサイズです。
     */
    private static final int DEFAULT_CACHE_SIZE = 1000;

    /**
     * オブジェクトを格納するMAPです。
     */
    private Map mapAttribute;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] デフォルトのキャッシュサイズを使用します。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private CacheObject() {

        this(DEFAULT_CACHE_SIZE);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 指定されたキャッシュサイズを使用します。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     * @param iSize キャッシュサイズ
     */
    private CacheObject(int iSize) {

        mapAttribute = Collections.synchronizedMap(new HashMap(iSize));
    }

    /**
     * <p>[概 要] 指定されたキーで格納されているオブジェクトを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param strKeyName バインドキー
     * @return 指定されたキーで格納されているオブジェクト
     */
    public Object getAttribute(String strKeyName) {

        return mapAttribute.get(strKeyName);
    }

    /**
     * <p>[概 要] キーの Set ビューを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return キーの Set ビュー
     */
    public Set getAttributeNames() {

        return mapAttribute.keySet();
    }

    /**
     * <p>[概 要] 指定されたキーで格納されているオブジェクトを削除します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param strKeyName バインドキー
     */
    public void removeAttribute(String strKeyName) {

        mapAttribute.remove(strKeyName);
    }

    /**
     * <p>[概 要] 指定されたキーでオブジェクトを格納します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param strKeyName バインドキー
     * @param objValue   格納するオブジェクト
     */
    public void setAttribute(String strKeyName, Object objValue) {

        mapAttribute.put(strKeyName, objValue);
    }

    /**
     * <p>[概 要] オブジェクトを文字列に変換して返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 格納されている情報を文字列化します。</p>
     * @return 変換後の文字列
     */
    public String toString() {

        // 変換後の文字列格納領域
        StringBuffer sbReturn = new StringBuffer();

        // インスタンスを判定
        if (thisInstance == null) {

            return "null";
        } else {

            // バインドキー一覧を取得する
            Set strKey = getAttributeNames();
            // マップを同期保護(synchronized ブロック)
            synchronized (mapAttribute) {

                // マップの反復子を設定
                Iterator i = strKey.iterator();
                while (i.hasNext()) {

                    String s = (String) i.next();
                    sbReturn.append(s + ClientUtil.LINE_SEPARATOR);
                    Object obj = getAttribute(s);
                    if (obj != null) {

                        sbReturn.append(obj.toString() + ClientUtil.LINE_SEPARATOR);
                    } else {

                        sbReturn.append("null" + ClientUtil.LINE_SEPARATOR);
                    }
                }
            }
        }

        // 変換後の文字列を返す
        return sbReturn.toString();
    }

    /**
     * <p>[概 要] このクラスのインスタンスを返します。</p>
     * <p>[詳 細] このクラスのインスタンスはこのメソッドでのみ取得可能です。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このクラスのインスタンス
     */
    public static CacheObject getInstance() {

        return thisInstance;
    }
}

/*
 * $Log: CacheObject.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */