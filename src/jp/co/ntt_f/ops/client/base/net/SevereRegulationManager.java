package jp.co.ntt_f.ops.client.base.net;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.parts.xml.ComwareXMLAccessException;
import jp.co.nttcom.parts.xml.XMLReader;
import jp.co.nttcom.raspberry.services.control.ComwareAppInitFinException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

/**
 * <p>[概 要] 激甚業務規制の管理を行います。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 西村 正英
 */
public final class SevereRegulationManager {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SevereRegulationManager.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil.getMessageHandlingHelper(SevereRegulationManager.class);

    /**
     * このクラスの唯一のインスタンスです。
     */
    private static SevereRegulationManager thisInstance = new SevereRegulationManager();

    /**
     * 激甚業務規制中の電文 ID パターンを格納する Map です。
     */
    private Map regulatedPatternMap = Collections.synchronizedMap(new HashMap());

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private SevereRegulationManager() {
    }

    /**
     * <p>[概 要] このクラスのインスタンスを返します。</p>
     * <p>[詳 細] このクラスのインスタンスはこのメソッドでのみ取得可能です。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このクラスのインスタンス
     */
    public static SevereRegulationManager getInstance() {

        return thisInstance;
    }

    /**
     * <p>[概 要] 初期処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param configFile クライアント設定ファイルの絶対パス
     * @throws ComwareAppInitFinException 初期処理に失敗した場合
     */
    public void initialize(String configFile) throws ComwareAppInitFinException {

        // デバック出力の場合
        if (MHH.isDebug()) {

            MHH.debug("激甚業務規制のクライアント設定ファイルの絶対パス【configFile = [" + configFile + "]】");
        }

        XMLReader xmlReader = new XMLReader();
        Document document = null;

        try {

            document = xmlReader.loadDocument(configFile);
        } catch (ComwareXMLAccessException xmlEx) {

            throw new ComwareAppInitFinException(xmlEx, "Could not load a config file");
        }

        this.createRegulatedPatternMap(document);
    }

    /**
     * <p>[概 要] 激甚業務規制中の電文 ID パターンを格納する Map を生成します。</p>
     * <p>[詳 細] 設定ファイルを読み込み、要素および属性の値を取得します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param document 設定ファイルの内容
     * @throws ComwareAppInitFinException 設定ファイルの解析に失敗した場合
     */
    private void createRegulatedPatternMap(Document document) throws ComwareAppInitFinException {

        Element rootElement = document.getDocumentElement();

        NodeList severeRegulationElements = rootElement.getElementsByTagName("severe-regulation");
        int severeRegulationElementCount = severeRegulationElements.getLength();

        for (int i = 0; i < severeRegulationElementCount; i++) {

            Element severeRegulationElement = (Element) severeRegulationElements.item(i);

            NodeList severeFlagElements = severeRegulationElement.getElementsByTagName("severe-flag");
            // severe-flag 要素は severe-regulation 要素内で一つしか記述できない
            Element severeFlagElement = (Element) severeFlagElements.item(0);
            // 激甚フラグを取得(Mapに格納するキー)
            String severeFlag = severeFlagElement.getFirstChild().getNodeValue().trim();

            NodeList messageIdPatternsElements = severeRegulationElement.getElementsByTagName("messageid-patterns");
            // messageid-patterns 要素は severe-regulation 要素内で一つしか記述できない
            Element messageIdPatternsElement = (Element) messageIdPatternsElements.item(0);

            // messageid-patternsがない場合
            if (messageIdPatternsElement == null) {

                continue;
            }

            NodeList messageIdPatternElements = messageIdPatternsElement.getElementsByTagName("messageid-pattern");
            int messageIdPatternElementCount = messageIdPatternElements.getLength();
            // 電文IDパターンリストを生成
            List messageIdPatternList = new ArrayList(messageIdPatternElementCount);

            for (int j = 0; j < messageIdPatternElementCount; j++) {

                Element messageIdPatternElement = (Element) messageIdPatternElements.item(j);

                // 値をパターンにコンパイル
                Pattern pattern = Pattern.compile(messageIdPatternElement.getFirstChild().getNodeValue().trim());

                messageIdPatternList.add(pattern);
            }

            // 激甚業務規制中の電文 ID パターンを格納するMapに登録
            regulatedPatternMap.put(severeFlag, messageIdPatternList);
        }
    }

    /**
     * <p>[概 要] 指定された電文 ID が激甚業務規制中の電文 ID パターンかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param opcSvreFlag 激甚フラグ
     * @param messageId   電文 ID
     * @return 激甚業務規制中の電文 ID パターンの場合は true、そうでなければ false
     */
    public boolean isRegulatedPattern(int opcSvreFlag, String messageId) {

        // 激甚業務規制中の電文IDパターンマップを同期保護(synchronized ブロック)
        synchronized (regulatedPatternMap) {

            // 指定された激甚フラグをキーに格納されている激甚業務規制中の電文IDパターンリストを取得
            List regulatedPatternList = (ArrayList) regulatedPatternMap.get(String.valueOf(opcSvreFlag));
            if (regulatedPatternList == null) {

                return false;
            }

            // 激甚業務規制中の電文IDパターンリストの反復子を設定
            Iterator it = regulatedPatternList.iterator();
            while (it.hasNext()) {

                Pattern p = (Pattern) it.next();
                Matcher m = p.matcher(messageId);

                if (m.matches()) {

                    return true;
                }
            }
        }
        return false;
    }
}

/*
 * $Log: SevereRegulationManager.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */