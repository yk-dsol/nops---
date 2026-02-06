package jp.co.ntt_f.ops.client.base.control;

import java.util.Hashtable;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.base.net.StationedPathInactivityMonitor;
import jp.co.ntt_f.ops.client.base.util.ClientUtil;
import jp.co.ntt_f.ops.client.common.constants.ClientCommonPathConstants;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.parts.string.ComwarePrimitiveCheckException;
import jp.co.nttcom.parts.string.PrimitiveChecker;
import jp.co.nttcom.parts.xml.ComwareXMLAccessException;
import jp.co.nttcom.parts.xml.XMLReader;
import jp.co.nttcom.raspberry.services.control.ComwareAppInitFinException;
import jp.co.nttcom.raspberry.services.control.IRaspberryInitializer;
import jp.co.nttcom.raspberry.services.control.IRaspberryFinalizer;

/**
 * <p>[概 要] 端末個別設定の初期処理及び終了処理を定義します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE6 1.6.0, Raspberry 1.3.7</p>
 * <p>[履 歴] 2012/09/13 故障管理ID:0001433 対応 新規</p>
 * <p>Copyright(c) 2012 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2012/09/13 中沢 悠人  初版
 */
public final class TermIndividualSettingInitFin implements IRaspberryInitializer, IRaspberryFinalizer {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TermIndividualSettingInitFin.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil.getMessageHandlingHelper(TermIndividualSettingInitFin.class);

    /**
     * クライアント設定ファイルのファイル名をパラメータマップから取得するためのキーです。
     */
    private static final String CONFIG_FILE = "CONFIG_FILE";

    /**
     * 個別最大無通信監視間隔の定義名です。
     */
    private static final String INDIVIDUAL_INACTIVITY_TIMEOUT = "INDIVIDUAL_INACTIVITY_TIMEOUT";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public TermIndividualSettingInitFin() {
    }

    /**
     * <p>[概 要] 初期処理を実行します。</p>
     * <p>[詳 細] 引数の Hashtable に常駐パスの初期設定値を格納しています。</p>
     * <p>[備 考] 特にありません。</p>
     * @param args 初期処理に必要なパラメータを格納した Hashtable
     * @throws ComwareAppInitFinException 初期処理に失敗した場合
     */
    public void initialize(Hashtable args) throws ComwareAppInitFinException {

        // デバック出力の場合
        if (MHH.isDebug()) {
            MHH.debug("端末個別設定の初期処理開始");
        }

        String configFile = (String) args.get(CONFIG_FILE);

        if ((configFile == null) || (configFile.length() == 0)) {
            // configFileの取得に失敗
            throw new ComwareAppInitFinException(CONFIG_FILE + " is not omissible");
        }

        StringBuffer sb = new StringBuffer();
        sb.append(ClientCommonPathConstants.AP_CONFIG_PATH);
        sb.append(ClientUtil.FILE_SEPARATOR);
        sb.append(configFile);
        String configFilePath = new String(sb);

        // デバック出力の場合
        if (MHH.isDebug()) {
            MHH.debug("端末個別設定ファイルの絶対パス【configFilePath = [" + configFilePath + "]】");
        }

        XMLReader xmlReader = new XMLReader();
        Document document = null;

        try {
            // 端末個別設定ファイル(xml)を読み込む
            document = xmlReader.loadDocument(configFilePath);
        } catch (ComwareXMLAccessException xmlEx) {
            throw new ComwareAppInitFinException(xmlEx, "Could not load a config file");
        }

        // xmlファイルから読み取った内容を解析して各所に設定する

        // 無通信監視の設定処理を実行する
        this.setInactivityMonitorSetting(document);

    }

    /**
     * <p>[概 要] 無通信監視に関する値の編集・設定を行います。</p>
     * <p>[詳 細] 設定ファイルを読み込み、要素および属性の値を取得し設定します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param document 設定ファイルの内容
     * @throws ComwareAppInitFinException 設定ファイルの解析に失敗した場合
     */
    private void setInactivityMonitorSetting(Document document) throws ComwareAppInitFinException {

        // 設定ファイルの内容を取得する
        Element rootElement = document.getDocumentElement();

        // 設定ファイルの中身から個別最大無通信間隔を取得する
        NodeList individualInactivityTimeoutElements = rootElement.getElementsByTagName(INDIVIDUAL_INACTIVITY_TIMEOUT);

        Element individualInactivityTimeoutElement = (Element)individualInactivityTimeoutElements.item(0);

        //設定ファイルの中身から取得した個別最大無通信間隔未設定の場合
        if (null == individualInactivityTimeoutElement.getFirstChild()) {
           return;
        }

        ///設定ファイルの中身から取得した個別最大無通信間隔設定された場合
        String textIndividualInactivityTimeout =
            individualInactivityTimeoutElement.getFirstChild().getNodeValue().trim();

        // デバック出力の場合
        if (MHH.isDebug()) {
            MHH.debug("個別最大無通信監視間隔【textIndividualInactivityTimeout = [" + textIndividualInactivityTimeout + "]】");
        }

        if ((textIndividualInactivityTimeout != null) && !("".equals(textIndividualInactivityTimeout))) {

            // 個別最大無通信監視間隔が設定されている場合

            // 個別最大無通信監視間隔の値が、決められた形式・範囲内の値である事を確認する
            // 検証内容は以下の通り
            // 形式：数値であること
            // 範囲：数値の範囲が1 ～ 2147483647(0x7fffffff) であること
            try {
                PrimitiveChecker.checkInteger(
                        textIndividualInactivityTimeout, 1, Integer.MAX_VALUE);
            } catch (ComwarePrimitiveCheckException checkEx) {
                throw new ComwareAppInitFinException(checkEx, checkEx.getMessage());
            }

            // 常駐パス無通信監視情報のインスタンスを取得する
            StationedPathInactivityMonitor spimInstance = StationedPathInactivityMonitor.getInstance();
            // 常駐パス無通信監視情報の個別無通信監視間隔に設定する
            spimInstance.setTextIndividualInactivityTimeout(textIndividualInactivityTimeout);
        }
    }

    /**
     * <p>[概 要] 終了処理を実行します。</p>
     * <p>[詳 細] 何もしません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param args 終了処理に必要なパラメータを格納した Hashtable
     * @throws ComwareAppInitFinException 初期処理に失敗した場合
     */
    public void terminate(Hashtable args) throws ComwareAppInitFinException {
    }
}

/*
 * $Log: TermIndividualSettingInitFin.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */