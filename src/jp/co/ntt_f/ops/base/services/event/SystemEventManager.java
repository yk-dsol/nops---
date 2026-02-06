package jp.co.ntt_f.ops.base.services.event;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.parts.xml.ComwareXMLAccessException;
import jp.co.nttcom.parts.xml.XMLReader;
import jp.co.nttcom.raspberry.services.control.ComwareAppInitFinException;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMap;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMapKeys;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
//CWK2-0038 SI4 修正行
//import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.base.util.log.LogUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.ServerExecutionLogHelper;

/**
 * <p>[概 要] システムイベントを管理します。</p>
 * <p>[詳 細] (以下を参照)</p>
 * <ol type="1">
 * <li>設定ファイルからシステムイベントの定義内容を読み込み、内部でキャッシュします。</li>
 * <li>他機能からの要求に応じて、キャッシュを参照しながらイベントフローを実行します。</li>
 * <li>イベントステップの実行に失敗した場合は設定ファイルの定義内容に応じて
 *     実行を継続するか中止するかを決定します。</li>
 * </ol>
 * <p>[備 考] イベントフローの実行は保護されません。
 *            イベントフローの実行中にノードをシャットダウンした場合、イベントフローは
 *            イベントフローを実行しているスレッドの終了時点で中止されます。
 *            これによってリソースが不整合な状態に陥る可能性がある点に注意して下さい。</p>
 * <p>[同 期] スレッド互換 - このクラスを安全に並行して使用するためには
 *            外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/03/14 CWK2-0038 SI4対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 * @author 2006/03/14 重井 真 CWK2-0038 SI4 ログレベル変更対応 (INFO→WARN)
 */
public final class SystemEventManager {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SystemEventManager.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "システムイベント機能";

    /**
     * このクラスの唯一のインスタンスです。
     */
    private static final SystemEventManager instance = new SystemEventManager();

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(SystemEventManager.class);

    /**
     * イベントごとのイベントフロー実行情報をキャッシュするためのマップです。
     */
    private Map eventMap = new HashMap();

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private SystemEventManager() {
    }

    /**
     * <p>[概 要] このクラスのインスタンスを返します。</p>
     * <p>[詳 細] このクラスのインスタンスはこのメソッドでのみ取得可能です。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このクラスのインスタンス
     */
    public static SystemEventManager getInstance() {
        return instance;
    }

    /**
     * <p>[概 要] 指定されたイベントのイベントフローを実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] コンテキストの生成はこのメソッドで行います。</p>
     * @param eventId イベント ID
     * @return イベントフローが最後まで実行された場合は true、そうでなければ false
     * @throws NoSuchEventException 指定されたイベントが存在しない場合
     */
    public boolean executeEventFlow(String eventId) throws NoSuchEventException {
        return executeEventFlow(eventId, new BusinessComponentContext());
    }

    /**
     * <p>[概 要] 指定されたイベントのイベントフローを実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] イベントフロー実行前にコンテキストの初期設定を行う場合は、
     *            こちらの形式で呼び出すことになります。</p>
     * @param eventId イベント ID
     * @param context コンテキスト
     * @return イベントフローが最後まで実行された場合は true、そうでなければ false
     * @throws NoSuchEventException 指定されたイベントが存在しない場合
     */
    public boolean executeEventFlow(String eventId, BusinessComponentContext context)
        throws NoSuchEventException
    {

        // イベント ID に該当するイベントフロー実行情報を取得する
        List list = (List)eventMap.get(eventId);

        if (list == null) {
            throw new NoSuchEventException();
        }

        // イベントフロー開始ログを出力する
        //CWK2-0038 SI4 修正行
        //writeInformationLog("LJ02001", new String[] {eventId});
        writeWarningLog("LJ02001", new String[] {eventId});

        int size = list.size();

        // イベントフロー実行情報に設定されているイベントステップを先頭から順に実行する
        for (int i = 0; i < size; i++) {
            EventStepInfo stepInfo = (EventStepInfo)list.get(i);

            IBusinessComponent bc = createBusinessComponent(stepInfo.getStepClass());

            if (bc == null) {
                // イベントステップに定義されたビジネスコンポーネントの生成に失敗した場合
                // （ビルドミスによる実行時エラー）でも exitOnFailure の設定は有効とし、
                // exitOnFailure の値が true の場合のみイベントフローの実行を中止する
                if (stepInfo.exitOnFailure()) {
                    //CWK2-0038 SI4 修正行
                    //writeInformationLog("LJ02003", new String[] {eventId});
                    writeWarningLog("LJ02003", new String[] {eventId});
                    return false;
                } else {
                    continue;
                }
            }

            Map stepParameters = stepInfo.getStepParameters();
            Iterator it = stepParameters.keySet().iterator();

            // イベントステップに指定された全てのパラメータをビジネスコンポーネント
            // コンテキストへ追加する
            while (it.hasNext()) {
                String key = (String)it.next();
                String value = (String)stepParameters.get(key);
                context.put(key, value);
            }

            // イベントステップに指定されたビジネスコンポーネントを実行する
            bc.setBusinessComponentContext(context);
            boolean rc = executeBusinessComponent(bc);

            // ビジネスコンポーネントが異常終了した場合は exitOnFailure を参照し、
            // 値が true の場合のみイベントフローの実行を中止する。
            if (!rc && stepInfo.exitOnFailure()) {
                //CWK2-0038 SI4 修正行
                //writeInformationLog("LJ02003", new String[] {eventId});
                writeWarningLog("LJ02003", new String[] {eventId});
                return false;
            }
        }

        // イベントフロー終了ログを出力する
        //CWK2-0038 SI4 修正行
        //writeInformationLog("LJ02002", new String[] {eventId});
        writeWarningLog("LJ02002", new String[] {eventId});

        return true;

    }

    /**
     * <p>[概 要] 初期処理を実行します。</p>
     * <p>[詳 細] 設定ファイルを解析し、解析した結果をこのオブジェクトの内部に
     *            キャッシュします。</p>
     * <p>[備 考] 特にありません。</p>
     * @param configFile 設定ファイルの絶対パス
     * @throws ComwareAppInitFinException 初期処理に失敗した場合
     */
    public void initialize(String configFile) throws ComwareAppInitFinException {

        if (MHH.isDebug()) {
            MHH.debug("configFile = [" + configFile + "]");
        }

        XMLReader xmlReader = new XMLReader();
        Document document = null;

        try {
            // 設定ファイルの読み込みと DTD に基づいた妥当性の検証を実行する
            document = xmlReader.loadDocument(configFile);
        } catch (ComwareXMLAccessException xmlEx) {
            throw new ComwareAppInitFinException(xmlEx, "Could not load a config file");
        }

        // DOM ツリーを解析し、イベント ID ごとのイベントフロー実行情報を編集する
        Map resultMap = traverseDocument(document);

        Iterator it = resultMap.keySet().iterator();

        // ビジネスコンポーネントのインスタンス生成に関するコストを削減するため、
        // イベントステップに指定されたビジネスコンポーネントの Class オブジェクトを
        // あらかじめロードしてイベントフロー実行情報へキャッシュする
        while (it.hasNext()) {
            String eventId = (String)it.next();

            List list = (List)resultMap.get(eventId);
            int size = list.size();

            for (int i = 0; i < size; i++) {
                EventStepInfo stepInfo = (EventStepInfo)list.get(i);
                Class clazz = loadClass(
                    stepInfo.getStepClassName(), IBusinessComponent.class.getName());
                stepInfo.setStepClass(clazz);
            }
        }

        // 今回の解析結果を前回の解析結果と置き換える
        Map oldMap = eventMap;
        eventMap = resultMap;
        oldMap.clear();

    }

    /**
     * <p>[概 要] 設定ファイルの内容を解析し、解析結果を返します。</p>
     * <p>[詳 細] 設定ファイルを読み込み、要素および属性の値を取得します。</p>
     * <p>[備 考] 空要素を検出した場合、エラーログを出力して処理を継続します。</p>
     * @param document 設定ファイルの内容
     * @return 解析結果となる TraverseResult オブジェクトを格納したリスト
     * @throws ComwareAppInitFinException 設定ファイルの解析に失敗した場合
     */
    private Map traverseDocument(Document document) throws ComwareAppInitFinException {

        Map resultMap = new HashMap();

        Element rootElement = document.getDocumentElement();

        // 全ての event 要素を取得する
        NodeList eventElements = rootElement.getElementsByTagName("event");
        int eventElementCount = eventElements.getLength();

        // 全ての event 要素について先頭から順番に解析する
        for (int i = 0; i < eventElementCount; i++) {
            Element eventElement = (Element)eventElements.item(i);

            // id 属性の取得
            String eventId = eventElement.getAttribute("id");
            List resultList = new ArrayList();

            // 一つの event 要素内で定義された全ての step 要素を取得する
            NodeList stepElements = eventElement.getElementsByTagName("step");
            int stepElementCount = stepElements.getLength();

            // 全ての step 要素について先頭から順番に解析する
            for (int j = 0; j < stepElementCount; j++) {
                Element stepElement = (Element)stepElements.item(j);

                // exitOnFailure 属性の取得
                Boolean exitOnFailure
                    = Boolean.valueOf(stepElement.getAttribute("exitOnFailure"));

                // class-name 要素の取得
                NodeList classNameElements
                    = stepElement.getElementsByTagName("class-name");

                // class-name 要素は step 要素内で一つしか記述できない
                Element classNameElement = (Element)classNameElements.item(0);

                String stepClassName = getTextValue(classNameElement);

                // class-name 要素に何も記述されていない場合は解析エラーとする
                if (stepClassName == null) {
                    throw new ComwareAppInitFinException(
                        "The text of element(class-name) is not omissible");
                }

                // 一つの step 要素内で定義された全ての param 要素を取得する
                NodeList paramElements
                    = stepElement.getElementsByTagName("param");

                // 全ての param 要素を param-name をキー、param-value を値とする
                // マップへ変換する
                Map stepParameters = getStepParameters(paramElements);

                // これまでの解析結果からイベントステップ情報を生成する
                EventStepInfo stepInfo = new EventStepInfo(
                    stepClassName, stepParameters, exitOnFailure.booleanValue());

                // イベントステップ情報をイベントフロー実行情報へ追加する
                resultList.add(stepInfo);
            }

            // イベント ID とイベントフロー実行情報のマッピングを追加する
            resultMap.put(eventId, resultList);
        }

        return resultMap;

    }

    /**
     * <p>[概 要] 要素に指定された文字列を取得します。</p>
     * <p>[詳 細] 要素の子ノードを検索し、要素に指定された文字列を取得します。
     *            取得した文字列の前後に空白文字が存在する場合はそれらを全て
     *            削除します。この削除については java.lang.String#trim の仕様と
     *            一致します。</p>
     * <p>[備 考] 空要素だった場合は null を返します。</p>
     * @param element 要素
     * @return 要素に指定された文字列
     */
    private String getTextValue(Element element) {

        String textValue = null;

        Node childNode = element.getFirstChild();

        while (childNode != null) {
            String nodeValue = childNode.getNodeValue().trim();
            if (nodeValue.length() > 0) {
                textValue = nodeValue;
                break;
            }

            childNode = childNode.getNextSibling();
        }

        return textValue;

    }

    /**
     * <p>[概 要] step 要素内の全ての param 要素を取得します。</p>
     * <p>[詳 細] (以下を参照)
     * <ol type="1">
     * <li>step 要素内の全ての param 要素を取得し、結果をマップに設定します。</li>
     * <li>マップに設定する際のキーは param-name 要素、値は param-value 要素から
     *     取得します。</li>
     * <li>上記の要素から取得した文字列の前後に空白文字が存在する場合はそれらを全て
     *     削除します。この削除については java.lang.String#trim の仕様と一致します。</li>
     * </ol>
     * <p>[備 考] param 要素が存在しない場合は空のマップを返します。</p>
     * @param paramElements 全ての param 要素
     * @return 全ての param 要素の定義内容を格納したマップ
     * @throws ComwareAppInitFinException param-name 要素が空要素の場合
     */
    private Map getStepParameters(NodeList paramElements)
        throws ComwareAppInitFinException
    {

        Map stepParameters = new HashMap();

        int paramElementCount = paramElements.getLength();

        // 全ての param 要素を param-name をキー、param-value を値とするマップへ変換する
        for (int i = 0; i < paramElementCount; i++) {
            Element paramElement = (Element)paramElements.item(i);

            // param-name 要素の取得
            NodeList paramNameElements =
                paramElement.getElementsByTagName("param-name");

            // param-name 要素は param 要素内で一つしか記述できない
            Element paramNameElement = (Element)paramNameElements.item(0);

            String paramName = getTextValue(paramNameElement);

            // param-name 要素に何も記述されていない場合は解析エラーとする
            if (paramName == null) {
                throw new ComwareAppInitFinException(
                    "The text of element(param-name) is not omissible");
            }

            // param-value 要素の取得
            NodeList paramValueElements =
                paramElement.getElementsByTagName("param-value");

            // param-value 要素は param 要素内で一つしか記述できない
            Element paramValueElement = (Element)paramValueElements.item(0);

            String paramValue = getTextValue(paramValueElement);

            // param-name 要素をキー、param-value 要素を値としてマッピングする
            stepParameters.put(paramName, paramValue);
        }

        return stepParameters;

    }

    /**
     * <p>[概 要] 指定されたクラスをロードします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 指定されたクラスが存在しない場合、または指定されたクラスが特定の
     *            インターフェースを実装していない場合はエラーログを出力します。</p>
     * @param className クラス名
     * @param requiredInterfaceName ロードするクラスが実装を要求されるインターフェース名
     * @return ロードしたクラスの Class オブジェクト
     * @throws ComwareAppInitFinException クラスのロードに失敗した場合
     */
    private Class loadClass(String className, String requiredInterfaceName)
        throws ComwareAppInitFinException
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

    /**
     * <p>[概 要] 指定されたビジネスコンポーネントのインスタンスを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] インスタンスの生成に失敗した場合はシステム異常ログを出力して
     *            null を返します。</p>
     * @param clazz ビジネスコンポーネントの Class オブジェクト
     * @return 生成したインスタンス
     */
    private IBusinessComponent createBusinessComponent(Class clazz) {

        IBusinessComponent bc = null;

        try {
            bc = (IBusinessComponent)clazz.newInstance();
        } catch (Exception ex) {
            writeFatalErrorLog(FUNCTION_NAME, ex);
        }

        return bc;

    }

    /**
     * <p>[概 要] ビジネスコンポーネントを実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bc ビジネスコンポーネント
     * @return 正常終了した場合は true、そうでなければ false
     */
    private boolean executeBusinessComponent(IBusinessComponent bc) {

        // ビジネスコンポーネント実行前に機能実行ログを出力する
        ServerExecutionLogHelper execLogHelper = new ServerExecutionLogHelper();

        execLogHelper.setRequesterName(FUNCTION_NAME);
        execLogHelper.setRequestOrResponse(true);
        execLogHelper.setExecutorName(bc.getFunctionName());
        execLogHelper.setUserId(AdhocConfigMap.get(AdhocConfigMapKeys.BASE_USER_ID));
        execLogHelper.setMessageTrace(bc.getBusinessComponentContext().toString());

        execLogHelper.writeLog();

        boolean rc = false;

        try {
            bc.action();
            rc = true;
        } catch (EscapeBusinessComponentException escEx) {
            // 何もしない
        } catch (BusinessComponentException bizEx) {
            String executorName = bc.getFunctionName();
            String userId = AdhocConfigMap.get(AdhocConfigMapKeys.BASE_USER_ID);
            FatalErrorLogHelper logHelper
                = LogUtil.createFatalErrorLogHelper(executorName, userId, bizEx);
            logHelper.writeLog();
        } catch (Exception ex) {
            writeFatalErrorLog(bc.getFunctionName(), ex);
        }

        return rc;

    }

    /**
     * <p>[概 要] 情報ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0038 SI4 修正により削除</p>
     * @param messageId メッセージ ID
     * @param messageValues メッセージのプレースホルダに設定する文字列
     */
    //private void writeInformationLog(String messageId, String[] messageValues) {
    //
    //    InformationLogHelper logHelper = new InformationLogHelper();
    //
    //    logHelper.setExecutorName(FUNCTION_NAME);
    //    logHelper.setUserId(AdhocConfigMap.get(AdhocConfigMapKeys.BASE_USER_ID));
    //    logHelper.setMessageId(messageId);
    //    logHelper.setMessageValues(messageValues);
    //
    //    logHelper.writeLog();
    //
    //}

    /**
     * <p>[概 要] 警告ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0038 SI4 修正により追加</p>
     * @param messageId メッセージ ID
     * @param messageValues メッセージのプレースホルダに設定する文字列
     */
    private void writeWarningLog(String messageId, String[] messageValues) {

        WarningLogHelper logHelper = new WarningLogHelper();

        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId(AdhocConfigMap.get(AdhocConfigMapKeys.BASE_USER_ID));
        logHelper.setMessageId(messageId);
        logHelper.setMessageValues(messageValues);

        logHelper.writeLog();

    }

    /**
     * <p>[概 要] システム異常ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param functionName 実行機能名
     * @param t システム異常ログの出力原因となった例外
     */
    private void writeFatalErrorLog(String functionName, Throwable t) {

        FatalErrorLogHelper logHelper = new FatalErrorLogHelper();

        logHelper.setExecutorName(functionName);
        logHelper.setUserId(AdhocConfigMap.get(AdhocConfigMapKeys.BASE_USER_ID));
        logHelper.setMessageId("LZ00104");
        logHelper.setException(t);

        logHelper.writeLog();

    }

}

/*
 * $Log: SystemEventManager.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
