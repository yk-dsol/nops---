package jp.co.ntt_f.ops.base.services.eis;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

import jp.co.nttcom.parts.xml.ComwareXMLAccessException;
import jp.co.nttcom.parts.xml.XMLReader;
import jp.co.nttcom.raspberry.services.control.ComwareAppInitFinException;

/**
 * <p>[概 要] 汎用オブジェクトキャッシュの骨格実装です。</p>
 * <p>[詳 細] (以下を参照)</p>
 * <ol type="1">
 * <li>マップで実装するタイプのキャッシュです。</li>
 * <li>キャッシュの内容は全て設定ファイルから構築します。</li>
 * <li>設定ファイルは $RASPBERRY_HOME/(アプリケーション名)/config 以下の
 *     ディレクトリに配置されているものとします。</li>
 * <li>設定ファイルにはキャッシュからオブジェクトを取得するためのキーと、
 *     キャッシュされるオブジェクトのクラス名を定義します。</li>
 * <li>このクラスでは設定ファイルに定義されたオブジェクトを生成し、
 *     設定ファイルに定義されたキーと関連付けてマップに保持します。</li>
 * </ol>
 * <p>[備 考] アプリケーション名は AdhocConfigMap から取得するため、このキャッシュが
 *            設定ファイルを参照するまでに AdhocConfigMap の初期設定が完了しなければ
 *            ならない点に注意して下さい。</p>
 * <p>[同 期] スレッド互換 - このクラスを安全に並行して使用するためには
 *            外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 */
public abstract class AbstractSimpleObjectCache {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AbstractSimpleObjectCache.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 検索キーの要素名です。
     */
    private static final String ELEMENT_SEARCH_KEY = "search-key";

    /**
     * キャッシュ対象オブジェクトの要素名です。
     */
    private static final String ELEMENT_CACHED_OBJECT = "cached-object";

    /**
     * オブジェクトをキャッシュするためのマップです。
     */
    protected Map cache = new HashMap();

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected AbstractSimpleObjectCache() {
    }

    /**
     * <p>[概 要] 初期処理を実行します。</p>
     * <p>[詳 細] (以下を参照)</p>
     * <ol type="1">
     * <li>設定ファイルを読み込みます。</li>
     * <li>設定ファイルに定義されているメッセージ生成オブジェクトのインスタンスを
     *     生成します。</li>
     * <li>設定ファイルに定義されているビジネスコンポーネントの Class オブジェクトを
     *     取得します。</li>
     * <li>上記 2 つのオブジェクトをこのオブジェクトの内部にキャッシュします。</li>
     * </ol>
     * <p>[備 考] 特にありません。</p>
     * @param configFile 設定ファイルのフルパス名
     * @throws ComwareAppInitFinException 初期処理に失敗した場合
     */
    public void initialize(String configFile) throws ComwareAppInitFinException {

        XMLReader xmlReader = new XMLReader();
        Document document = null;

        try {
            document = xmlReader.loadDocument(configFile);
        } catch (ComwareXMLAccessException cxaEx) {
            throw new ComwareAppInitFinException(cxaEx, "Could not load a config file");
        }

        Map resultMap = traverseDocument(document);

        Iterator it = resultMap.keySet().iterator();
        Map newCache = new HashMap();

        while (it.hasNext()) {
            String searchKey = (String)it.next();
            String className = (String)resultMap.get(searchKey);
            Object obj = createCachedObject(className);
            newCache.put(searchKey, obj);
        }

        Map oldCache = cache;
        cache = newCache;
        oldCache.clear();

    }

    /**
     * <p>[概 要] 指定されたキーがキャッシュに存在するかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param key 検索キー
     * @return キャッシュに存在すれば true、存在しなければ false
     */
    public boolean contains(String key) {
        return cache.containsKey(key);
    }

    /**
     * <p>[概 要] キャッシュ対象のオブジェクトを生成します。</p>
     * <p>[詳 細] サブクラスはこのメソッドをオーバーライドして、キャッシュ対象の
     *            オブジェクトを返すよう実装しなければなりません。</p>
     * <p>[備 考] ヘルパーメソッドとして loadClass メソッド、および createObject
     *            メソッドが提供されていますので、これらのメソッドを用いて
     *            オブジェクトを生成して下さい。</p>
     * @param className クラス名
     * @return キャッシュ対象のオブジェクト
     * @throws ComwareAppInitFinException オブジェクトの生成に失敗した場合
     */
    protected abstract Object createCachedObject(String className)
        throws ComwareAppInitFinException;

    /**
     * <p>[概 要] 指定されたクラスをロードします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 指定されたクラスが存在しない場合、または指定されたクラスが特定の
     *            インターフェースを実装していない場合は例外をスローします。</p>
     * @param className クラス名
     * @param requiredInterfaceName ロードするクラスが実装を要求されるインターフェース名
     * @return ロードしたクラスの Class オブジェクト
     * @throws ComwareAppInitFinException クラスのロードに失敗した場合
     */
    protected final Class loadClass(
        String className,
        String requiredInterfaceName
    )   throws ComwareAppInitFinException
    {

        try {
            Class clazz = Class.forName(className);

            if (isImplemented(clazz, requiredInterfaceName)) {
                return clazz;
            } else {
                throw new ComwareAppInitFinException(
                    className + " must implement " + requiredInterfaceName);
            }
        } catch (ClassNotFoundException cnfEx) {
            throw new ComwareAppInitFinException(
                cnfEx, "No such class (" + className + ")");
        }

    }

    /**
     * <p>[概 要] 指定されたクラスのインスタンスを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param clazz インスタンスを生成するクラスの Class オブジェクト
     * @return 生成したインスタンス
     * @throws ComwareAppInitFinException インスタンスの生成に失敗した場合
     */
    protected final Object createObject(Class clazz)
        throws ComwareAppInitFinException
    {

        try {
            return clazz.newInstance();
        } catch (Exception ex) {
            throw new ComwareAppInitFinException(
                ex, "Could not instantiate " + clazz.getName());
        }

    }

    /**
     * <p>[概 要] 設定ファイルの内容を解析し、解析結果を返します。</p>
     * <p>[詳 細] 設定ファイルを読み込み、キャッシュするオブジェクトのクラス名と、
     *            キャッシュからオブジェクトを取り出す際のキーを取得します。</p>
     * <p>[備 考] 空要素を検出した場合は例外をスローします。</p>
     * @param document 設定ファイルの内容
     * @return 解析結果となる TraverseResult オブジェクトを格納したリスト
     * @throws ComwareAppInitFinException 設定ファイルの解析に失敗した場合
     */
    private Map traverseDocument(Document document) throws ComwareAppInitFinException {

        Map resultMap = new HashMap();

        NodeList mappingElements = document.getElementsByTagName("mapping");
        int mappingElementCount = mappingElements.getLength();

        for (int i = 0; i < mappingElementCount; i++) {
            Node mappingElement = mappingElements.item(i);

            String searchKey
                = findElementValue(mappingElement, ELEMENT_SEARCH_KEY);

            if (searchKey == null) {
                throw new ComwareAppInitFinException(
                    "The text of search-key is not omissible");
            }

            String className
                = findElementValue(mappingElement, ELEMENT_CACHED_OBJECT);

            if (className == null) {
                throw new ComwareAppInitFinException(
                    "The text of cached-object is not omissible");
            }

            resultMap.put(searchKey, className);
        }

        return resultMap;

    }

    /**
     * <p>[概 要] ノード集合から要素の値を取得します。</p>
     * <p>[詳 細] 指定されたノードの子ノードを検索し、指定された要素の値を取得します。</p>
     * <p>[備 考] 要素が見つからなかった場合は null を返します。</p>
     * @param root 検索対象のノード
     * @param elementName 検索対象の要素名
     * @return 要素の値
     */
    private String findElementValue(Node root, String elementName) {

        if (!root.hasChildNodes()) {
            return null;
        }

        NodeList nodes = root.getChildNodes();
        int nodeCount = nodes.getLength();

        for (int i = 0; i < nodeCount; i++) {
            Node node = nodes.item(i);

            if (node.getNodeType() == Node.ELEMENT_NODE) {
                if (node.getNodeName().equals(elementName)) {
                    if (node.hasChildNodes()) {
                        NodeList valueNodes = node.getChildNodes();
                        int valueNodeCount = valueNodes.getLength();

                        for (int j = 0; j < valueNodeCount; j++) {
                            Node valueNode = valueNodes.item(j);
                            String value = valueNode.getNodeValue().trim();
                            if (value.length() > 0) {
                                return value;
                            }
                        }
                    }

                    break;
                } else {
                    if (node.hasChildNodes()) {
                        String value = findElementValue(node, elementName);
                        if (value != null) {
                            return value;
                        }
                    }
                }
            }
        }

        return null;

    }

    /**
     * <p>[概 要] 指定されたクラスが指定されたインターフェースを実装しているかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param clazz クラス
     * @param interfaceName インターフェース名
     * @return 実装していれば true、そうでなければ false
     */
    private boolean isImplemented(Class clazz, String interfaceName) {

        Class targetClass = clazz;

        while (targetClass != null) {
            Class[] interfaces = targetClass.getInterfaces();

            for (int i = 0; i < interfaces.length; i++) {
                if (interfaces[i].getName().equals(interfaceName)) {
                    return true;
                } else {
                    if (isImplemented(interfaces[i], interfaceName)) {
                        return true;
                    }
                }
            }

            targetClass = targetClass.getSuperclass();
        }

        return false;

    }

}

/*
 * $Log: AbstractSimpleObjectCache.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
