package jp.co.ntt_f.ops.mediation.bizcomponent.base.msgrcpt;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.parts.xml.ComwareXMLAccessException;
import jp.co.nttcom.parts.xml.XMLReader;
import jp.co.nttcom.raspberry.services.control.ComwareAppInitFinException;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
/**
 * <p>[概 要] 受信電文管理機能の設定ファイルを読み込み、内部で保持します。</p>
 * <p>[詳 細] (以下を参照)</p>
 * <ol type="1">
 * <li>設定ファイルを読み込み、保持情報を構築します。</li>
 * <li>自サーバの閉塞状態を保持します。</li>
 * </ol>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE6, Raspberry 1.3.7</p>
 * <p>[同 期] スレッド互換 - このクラスを安全に並行して使用するためには
 *            外部での同期が必要になります。</p>
 * <p>[履 歴] 2012/02/10 II-V1-5-2 新規</p>
 * <p>Copyright(c) 2012 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2012/02/10 林 範そく 初版
 */
public final class MessageReceiptManagerCache {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MessageReceiptManagerCache.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH =
            MessageHandlerUtil.getMessageHandlingHelper(MessageReceiptManagerCache.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "受信電文管理機能";

    /**
     * このクラスの唯一のインスタンスです。
     */
    private static MessageReceiptManagerCache instance = new MessageReceiptManagerCache();

    /**
     * 設定可能なキューグループ名
     */
    private static final String[] GROUPS = {"Group1", "Group2", "Group3", "Group4", "Group5"};

    /**
     * 電文格納キューグループ検索用マップです。
     * <table border="1">
     *     <tr>
     *         <th>キー</th>
     *         <th>値</th>
     *     <tr>
     *         <td>電文ID</td>
     *         <td>グループID</td>
     *     </tr>
     * </table>
     */
    private Map groupMatchingMap = new HashMap();

    /**
     * 電文格納キューグループのスレッド数マップです。
     * <table border="1">
     *     <tr>
     *         <th>キー</th>
     *         <th>値</th>
     *     <tr>
     *         <td>グループID</td>
     *         <td>スレッド数</td>
     *     </tr>
     * </table>
     */
    private Map groupThreadCntMap = new HashMap();

    /**
     * 電文ID・ビジネストランザクションクラス対応情報マップです。
     * <table border="1">
     *     <tr>
     *         <th>キー</th>
     *         <th>値</th>
     *     <tr>
     *         <td>電文ID</td>
     *         <td>ビジネストランザクションクラス</td>
     *     </tr>
     * </table>
     */
    private Map btMatchingMap = new HashMap();

    /**
     * キュー電文最大数です。
     */
    private int maxMessageNum = 0;

    /**
     * 受信電文管理状態監視間隔です。(秒)
     */
    private int reportInterval = 0;

    /**
     * 自サーバの閉塞フラグです。
     */
    private boolean shutdownRequestedFlg = true;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private MessageReceiptManagerCache() {
    }

    /**
     * <p>[概 要] このクラスのインスタンスを返します。</p>
     * <p>[詳 細] このクラスのインスタンスはこのメソッドでのみ取得可能です。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このクラスのインスタンス
     */
    public static MessageReceiptManagerCache getInstance() {

        return instance;
    }

    /**
     * <p>[概 要] 初期処理を実行します。</p>
     * <p>[詳 細] 設定ファイルの内容をロードします。</p>
     * <p>[備 考] 特にありません。</p>
     * @param configFile 設定ファイルのフルパス名
     * @throws ComwareAppInitFinException 設定ファイルの解析に失敗した場合
     */
    public void initialize(String configFile) throws ComwareAppInitFinException {

        XMLReader xmlReader = new XMLReader();
        Document document = null;

        try {
            document = xmlReader.loadDocument(configFile);
        } catch (ComwareXMLAccessException xmlEx) {
            throw new ComwareAppInitFinException(
                    xmlEx, "Could not load a config file (" + configFile + ")");
        }

        try {
            this.traverseDocument(document);
        } catch (NumberFormatException formatEx) {
            throw new ComwareAppInitFinException(formatEx, "");
        }
    }

    /**
     * <p>[概 要] グループIDを返します。</p>
     * <p>[詳 細] 電文格納キューグループ検索用MAPから
     *            電文IDに紐つくグループIDを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param key 電文ID
     * @return 属するグループID
     */
    public String getGroupId(String key) {

        return (String) this.groupMatchingMap.get(key);
    }

    /**
     * <p>[概 要] 電文格納キューグループのスレッド数マップビューを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] このメソッドが返すマップビューは読み取り専用です。</p>
     * @return 電文格納キューグループのスレッド数マップビュー
     */
    public Map getGroupThreadCntMap() {

        return Collections.unmodifiableMap(this.groupThreadCntMap);
    }

    /**
     * <p>[概 要] 受信電文管理状態監視間隔を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 受信電文管理状態監視間隔(秒)
     */
    public int getReportInterval() {

        Integer interval = new Integer(this.reportInterval);
        return interval.intValue();
    }

    /**
     * <p>[概 要] すべてのキューに格納可能な電文最大数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return キュー電文最大数
     */
    public int getMaxMessageNum() {

        Integer maxNum = new Integer(this.maxMessageNum);
        return maxNum.intValue();
    }

    /**
     * <p>[概 要] 電文IDに該当するビジネストランザクションクラスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param messageId 電文ID
     * @return ビジネストランザクションクラス
     */
    public Class getBusinessTransaction(String messageId) {

        return (Class) this.btMatchingMap.get(messageId);
    }

    /**
     * <p>[概 要] 自サーバの閉塞状態を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 自サーバの閉塞状態 true:閉塞状態 false:起動状態
     */
    public boolean isShutdownRequested() {

        return this.shutdownRequestedFlg;
    }

    /**
     * <p>[概 要] 閉塞状態を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param flag true:閉塞状態 false:起動状態
     */
    public void setShutdownRequestedFlg(boolean flag) {

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + " 閉塞状態 : " + flag);
        }

        this.shutdownRequestedFlg = flag;
    }

    /**
     * <p>[概 要] 設定ファイルの内容の解析を実行します。</p>
     * <p>[詳 細] (以下を参照)</p>
     * <ol type="1">
     * <li>キュー電文最大数を取得します。</li>
     * <li>受信電文管理状態監視間隔値を取得します。</li>
     * <li> キューグループ情報を取得します。</li>
     * <li>電文ID・ビジネストランザクション対応情報を取得します。</li>
     * </ol>
     * <p>[備 考] 設定ファイルの解析に失敗した場合は例外をスローします。</p>
     * @param document 設定ファイルの内容
     * @throws ComwareAppInitFinException 設定ファイルの解析に失敗した場合
     */
    private void traverseDocument(Document document) throws ComwareAppInitFinException {

        Element rootElement = document.getDocumentElement();

        // キュー電文最大数を取得します。
        NodeList maxMessageNumNodeList =
            rootElement.getElementsByTagName("Max_message_num");
        Element maxMessageNumNode = (Element) maxMessageNumNodeList.item(0);
        int checkMessageNum = Integer.valueOf(
                                        this.getTextValue(maxMessageNumNode)).intValue();
        // キュー電文最大数の有効範囲チェックを行います。
        if (checkMessageNum < 1 || checkMessageNum > 999999) {
            // 範囲外の処理です。
            throw new ComwareAppInitFinException(
                "The text of Max_message_num is not available (" + checkMessageNum + ")");
        }
        this.maxMessageNum = checkMessageNum;

        // 受信電文管理状態監視間隔値を取得します。
        Element reportIntervalElement =
            (Element) rootElement.getElementsByTagName("Report-interval").item(0);
        int checkInterval = Integer.valueOf(
                                    this.getTextValue(reportIntervalElement)).intValue();
        // 受信電文管理状態監視間隔値の有効範囲チェックを行います。
        if (checkInterval < 60 || checkInterval > 7200) {
            // 範囲外の処理です。
            throw new ComwareAppInitFinException(
                "The text of Report-interval is not available (" + checkInterval + ")");
        }
        this.reportInterval = checkInterval;

        // キューグループ情報を取得します。
        NodeList queueGroupElements = rootElement.getElementsByTagName("QueueGroup");
        int queueGroupCnt = queueGroupElements.getLength();
        Element queueGroupElement;
        Element threadSizeElement;
        Element messageidElement;
        NodeList messageidElements;
        String groupId;
        String messageId;
        int threadSize;
        int messageidCnt;
        for (int i = 0; i < queueGroupCnt; i++) {
            queueGroupElement = (Element) queueGroupElements.item(i);
            // グループIDを取得します。
            groupId = queueGroupElement.getAttribute("name");

            // 設定可能のキューグループ以外が設定された場合例外をスローする。
            if (!Arrays.asList(GROUPS).contains(groupId)) {
                throw new ComwareAppInitFinException("Can not set " + groupId + " in MessageManager.xml");
            }

            // グループ内のスレッド数を取得します。
            threadSizeElement =
                (Element) queueGroupElement.getElementsByTagName("thread-size").item(0);
            threadSize = Integer.valueOf(this.getTextValue(threadSizeElement)).intValue();
            // スレッド数の有効範囲チェックを行います。
            if (threadSize < 1 || threadSize > 100) {
                // 範囲外の処理です。
                throw new ComwareAppInitFinException(
                        "The text of thread-size is not available (" + threadSize + ")");
            }
            this.groupThreadCntMap.put(groupId, new Integer(threadSize));

            // グループに振分け対象となる電文IDを取得します。
            messageidElements = queueGroupElement.getElementsByTagName("messageid");
            messageidCnt = messageidElements.getLength();
            for (int j = 0; j < messageidCnt; j++) {
                messageidElement = (Element) messageidElements.item(j);
                messageId = this.getTextValue(messageidElement);
                // 電文IDの空欄チェックを行います。
                if (messageId.isEmpty()) {
                    // 空欄の場合の処理です。
                    throw new ComwareAppInitFinException(
                            "The text of messageid is not omissible");
                }
                groupMatchingMap.put(messageId, groupId);
            }
        }

        // 電文ID・ビジネストランザクション対応情報を取得します。
        NodeList idbtMappingElements = rootElement.getElementsByTagName("idbt-Mapping");
        int idbtMappingCnt = idbtMappingElements.getLength();
        Element idbtMappingElement;
        Element msgidElement;
        Element btClazzElement;
        Class btClazz;
        String btClazzName;
        String msgId;
        for (int i = 0; i < idbtMappingCnt; i++) {
            idbtMappingElement = (Element) idbtMappingElements.item(i);
            // 電文IDを取得します。
            msgidElement =
                (Element) idbtMappingElement.getElementsByTagName("messageid").item(0);
            msgId = this.getTextValue(msgidElement);
            // 電文IDの空欄チェックを行います。
            if (msgId.isEmpty()) {
                // 空欄の場合の処理です。
                throw new ComwareAppInitFinException(
                        "The text of messageid is not omissible");
            }

            // ビジネストランザクションクラス名を取得します。
            btClazzElement = (Element) idbtMappingElement.getElementsByTagName(
                                                "businesstransactio-class").item(0);
            btClazzName = this.getTextValue(btClazzElement);
            // ビジネストランザクションクラスの空欄チェックを行います。
            if (btClazzName.isEmpty()) {
                throw new ComwareAppInitFinException(
                        "The text of businesstransactio-class is not omissible");
            }

            // ビジネストランザクションクラスをロードします。
            btClazz = this.loadClass(btClazzName, IBusinessComponent.class.getName());
            this.btMatchingMap.put(msgId, btClazz);
        }
    }

    /**
     * <p>[概 要] 要素に指定された文字列を返します。</p>
     * <p>[詳 細] 要素の子ノードを検索し、要素に指定された文字列を取得します。
     *            取得した文字列の前後に空白文字が存在する場合はそれらを全て
     *            削除します。この削除については java.lang.String#trim の仕様と
     *            一致します。</p>
     * <p>[備 考] 空要素だった場合は 空文字を返します。</p>
     * @param element 要素
     * @return 要素に指定された文字列
     */
    private String getTextValue(Element element) {

        Node childNode = element.getFirstChild();
        String textValue = "";
        String nodeValue;

        while (childNode != null) {
            nodeValue = childNode.getNodeValue().trim();
            if (nodeValue.length() > 0) {
                textValue = nodeValue;
                break;
            }
            childNode = childNode.getNextSibling();
        }
        return textValue;
    }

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
    private final Class loadClass(
        String className,
        String requiredInterfaceName
    )   throws ComwareAppInitFinException
    {

        try {
            Class clazz = Class.forName(className);

            if (this.isImplemented(clazz, requiredInterfaceName)) {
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
     * <p>[概 要] 指定されたクラスが指定されたインターフェースを
     *            実装しているかどうかを返します。</p>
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
 * $Log: MessageReceiptManagerCache.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
