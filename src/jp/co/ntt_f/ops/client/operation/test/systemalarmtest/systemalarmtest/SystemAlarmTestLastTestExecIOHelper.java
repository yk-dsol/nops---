package jp.co.ntt_f.ops.client.operation.test.systemalarmtest.systemalarmtest;

import java.io.File;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;

import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.common.constants.ClientCommonPathConstants;
import jp.co.ntt_f.ops.client.operation.common.util.misc.InputHistoryFileManager;
import jp.co.nttcom.parts.io.ComwareConfigAccessException;
import jp.co.nttcom.parts.io.ConfigInformation;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.parts.xml.XMLWriter;

import org.w3c.dom.DOMImplementation;
import org.w3c.dom.Document;
import org.w3c.dom.DocumentType;
import org.w3c.dom.Element;

/**
 * <p>[概 要] 前回試験実施日ファイル入出力の補助を行うクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/11/08 v3_1-56 新規</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/11/08 原口 雅則 初版
 */
final class SystemAlarmTestLastTestExecIOHelper {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SystemAlarmTestLastTestExecIOHelper.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
    .getMessageHandlingHelper(SystemAlarmTestLastTestExecIOHelper.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private SystemAlarmTestLastTestExecIOHelper() {
    }

    /**
     * <p>[概 要] 前回試験実施日管理ファイル入力処理を行いそのファイルの情報のイベント処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param parentFrame システム警報試験画面
     * @param scCd サービスセンタＣＤ
     * @return 前回試験実施日
     */
    static synchronized String inputFile(SystemAlarmTestCL parentFrame, int scCd) {

        String execDate = null;

        // IOのスレッドの同期を取るため synchronized static
        try {

            // 入出力管理ファイルの存在チェック
            String configFile = ClientCommonPathConstants.INH_PATH
                            + File.separator
                            + InputHistoryFileManager.SYSTEMALARMTEST_FILE;
            File f = new File(configFile);

            // ファイルが存在しなければ読み込む必要はないので処理終了
            if (!f.exists()) {
                if (MHH.isDebug()) {
                    MHH.debug("前回試験実施日管理ファイルが存在しない");
                }
                return execDate;
            }

            ConfigInformation configInfo = InputHistoryFileManager
            .inputLoadConfig(parentFrame,
                    InputHistoryFileManager.SYSTEMALARMTEST_FILE);

            execDate = configInfo.getParameter(String.valueOf(scCd));

        } catch (ComwareConfigAccessException e) {

            // InputHistoryFileManager でファイルダイアログ表示されるので
            // 何も行わない。
        }

        return execDate;
    }

    /**
     * <p>[概 要] 前回試験実施日管理ファイルを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param parentFrame システム警報試験画面
     * @param scCd サービスセンタＣＤ
     * @param testExecDate 試験実施日
     */
    static synchronized void outputFile(SystemAlarmTestCL parentFrame, int scCd, String testExecDate) {

        // IOのスレッドの同期を取るため synchronized static
        try {

            // 入出力管理ファイルの存在チェック
            String configFile = ClientCommonPathConstants.INH_PATH
                            + File.separator
                            + InputHistoryFileManager.SYSTEMALARMTEST_FILE;
            File f = new File(configFile);

            // ファイルが存在しなければ空ファイルを作成
            if (!f.exists()) {

                createEmptyFile(f);
            }

            ConfigInformation configInfo = InputHistoryFileManager.outputLoadConfig(parentFrame,
                    InputHistoryFileManager.SYSTEMALARMTEST_FILE);

            configInfo.setParameter(String.valueOf(scCd), testExecDate);

            InputHistoryFileManager.storeConfig(parentFrame,
                    InputHistoryFileManager.SYSTEMALARMTEST_FILE,
                    configInfo);

        } catch (ComwareConfigAccessException e) {

            // InputHistoryFileManager でファイルダイアログ表示されるので
            // 何も行わない。
        }
    }

    /**
     * <p>[概 要] 要素が空の inh_systemalarmtest.xml を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param f ファイル
     */
    private static void createEmptyFile(File f) {

        try {

            DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();

            DocumentBuilder documentBuilder = dbf.newDocumentBuilder();

            DOMImplementation domImplementation = documentBuilder.getDOMImplementation();

            DocumentType documentType = domImplementation.createDocumentType(
                    "preferences", null, "dtds/preferences.dtd");

            Document document = domImplementation.createDocument(null, "preferences", documentType);

            Element element = document.getDocumentElement();
            element.setAttribute("EXTERNAL_XML_VERSION", "1.0");

            Element elementRoot = document.createElement("root");
            elementRoot.setAttribute("type", "user");
            element.appendChild(elementRoot);

            Element elementMap = document.createElement("map");
            elementRoot.appendChild(elementMap);

            document.setNodeValue(element.getNodeValue());

            XMLWriter xmlWriter = new XMLWriter();
            xmlWriter.storeDocument(f.getPath(), document);

        } catch (Exception e) {

            // falls through
        }
    }
}

/*
 * $Log: SystemAlarmTestLastTestExecIOHelper.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
