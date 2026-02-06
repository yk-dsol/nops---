package jp.co.ntt_f.ops.base.services.initfin;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Hashtable;
import java.util.List;

import jp.co.nttcom.raspberry.services.control.IRaspberryInitializer;

import org.xml.sax.Attributes;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;
import org.xml.sax.SAXParseException;
import org.xml.sax.helpers.DefaultHandler;

/**
 * <p>[概 要] InitFinManager 設定ファイル専用の SAX 2 イベントハンドラです。</p>
 * <p>[詳 細] InitFinManager 設定ファイルを SAX 2 パーサーで解析する際に
 *            使用するイベントハンドラです。</p>
 * <p>[備 考] このイベントハンドラは、ローカルファイルシステムに外部 DTD ファイルが
 *            配置されていることを前提としています。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE6, Raspberry 1.3.7</p>
 * <p>[履 歴] 2012/03/28 尹 喜眞 II-V1-4 対応。</p>
 * <p>Copyright(c) 2005,2012 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 * @author 2012/03/28 尹 喜眞 II-V1-4 変更
 * @see InitFinConfigLoader
 */
class InitFinConfigHandler extends DefaultHandler {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: InitFinConfigHandler.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * InitFinManager 設定ファイルの絶対パスです。
     */
    private final String absoluteFile;

    /**
     * InitFinManager 設定ファイルが配置されているディレクトリのパス名です。
     */
    private final String configPath;

    /**
     * 解析結果を格納するリストです。
     */
    private final List initFinInfoList = new ArrayList();

    /**
     * 要素に指定された値を格納するためのバッファです。
     */
    private final StringBuffer currentValue = new StringBuffer(1024);

    /**
     * init-fin の子要素に initializer が含まれているかどうかを示します。
     */
    private boolean containsInit;

    /**
     * init-fin の子要素に finalizer が含まれているかどうかを示します。
     */
    private boolean containsFin;

    /**
     * 現在の要素名が initializer かどうかを示します。
     */
    private boolean isQNameInit;

    /**
     * 現在の initializer 要素の配下で宣言された initializer-class です。
     */
    private String initClassName;

    /**
     * 現在の finalizer 要素の配下で宣言された finalizer-class です。
     */
    private String finClassName;

    /**
     * 現在の initializer 要素の配下で宣言された param-name のリストです。
     */
    private List initParamNames;

    /**
     * 現在の initializer 要素の配下で宣言された param-value のリストです。
     */
    private List initParamValues;

    /**
     * 現在の finalizer 要素の配下で宣言された param-name のリストです。
     */
    private List finParamNames;

    /**
     * 現在の finalizer 要素の配下で宣言された param-value のリストです。
     */
    private List finParamValues;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAbsoluteFile InitFinManager 設定ファイルの絶対パス
     */
    InitFinConfigHandler(String newAbsoluteFile) {

        absoluteFile = newAbsoluteFile;

        String newConfigPath = null;

        if (newAbsoluteFile != null) {
            File file = new File(newAbsoluteFile);
            newConfigPath = file.getParent();
        }

        configPath = newConfigPath;

    }

    /**
     * <p>[概 要] 要素の開始通知を受け取ります。</p>
     * <p>[詳 細] 修飾名に応じて内部状態の初期化を行います。</p>
     * <p>[備 考] 特にありません。</p>
     * @param uri        前置修飾子にマッピングされた名前空間 URI
     * @param localName  前置修飾子を含まないローカル名
     * @param qName      前置修飾子を持つ修飾名
     * @param attributes 指定された属性またはデフォルトの属性
     * @throws SAXException SAX 例外。ほかの例外をラップしている可能性がある
     */
    public void startElement(
        String uri,
        String localName,
        String qName,
        Attributes attributes
    )   throws SAXException
    {

        if (qName.equals("init-fin")) {
            containsInit = false;
            initClassName = null;
            initParamNames = new ArrayList();
            initParamValues = new ArrayList();

            containsFin = false;
            finClassName = null;
            finParamNames = new ArrayList();
            finParamValues = new ArrayList();
        } else if (qName.equals("initializer")) {
            containsInit = true;
            isQNameInit = true;
        } else if (qName.equals("finalizer")) {
            containsFin = true;
            isQNameInit = false;
        }

        currentValue.delete(0, currentValue.length());

    }

    /**
     * <p>[概 要] 要素の終了通知を受け取ります。</p>
     * <p>[詳 細] 修飾名に応じて解析結果の保存を行います。</p>
     * <p>[備 考] 全ての値に String#trim が適用され、一部の ignorableWhitespace が
     *            削除される点に注意して下さい。</p>
     * @param uri       前置修飾子にマッピングされた名前空間 URI
     * @param localName 前置修飾子を含まないローカル名
     * @param qName     前置修飾子を持つ修飾名
     * @throws SAXException SAX 例外。ほかの例外をラップしている可能性がある
     */
    public void endElement(String uri, String localName, String qName)
        throws SAXException
    {

        String value = new String(currentValue).trim();

        if (qName.equals("init-fin")) {
            if (containsInit || containsFin) {
                Hashtable initParams = null;
                Hashtable finParams = null;

                if (containsInit) {
                    initParams = createParamsMap(initParamNames, initParamValues);
                }

                if (containsFin) {
                    finParams = createParamsMap(finParamNames, finParamValues);
                }

                InitFinInfo info = new InitFinInfo(
                    initClassName, initParams, finClassName, finParams);

                initFinInfoList.add(info);
            }
        } else if (qName.equals("initializer-class")) {
            initClassName = value;
        } else if (qName.equals("finalizer-class")) {
            finClassName = value;
        } else if (qName.equals("param-name")) {
            if (isQNameInit) {
                initParamNames.add(value);
            } else {
                finParamNames.add(value);
            }
        } else if (qName.equals("param-value")) {
            if (isQNameInit) {
                initParamValues.add(value);
            } else {
                finParamValues.add(value);
            }
        }

    }

    /**
     * <p>[概 要] 要素内の文字データの通知を受け取ります。</p>
     * <p>[詳 細] 受け取った内容は要素の終了通知を受け取るまで内部で保存します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ch     文字
     * @param start  文字配列内の開始位置
     * @param length 文字配列から使用される文字数
     * @throws SAXException SAX 例外。ほかの例外をラップしている可能性がある
     */
    public void characters(char[] ch, int start, int length)
        throws SAXException
    {
        currentValue.append(ch, start, length);
    }

    /**
     * <p>[概 要] 要素コンテンツに含まれる無視できる空白文字の通知を受け取ります。</p>
     * <p>[詳 細] 受け取った内容は要素の終了通知を受け取るまで内部で保存します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ch     空白文字
     * @param start  文字配列内の開始位置
     * @param length 文字配列から使用される文字数
     * @throws SAXException SAX 例外。ほかの例外をラップしている可能性がある
     */
    public void ignorableWhitespace(char[] ch, int start, int length)
        throws SAXException
    {
        currentValue.append(ch, start, length);
    }

    /**
     * <p>[概 要] 回復可能なパーサエラーの通知を受け取ります。</p>
     * <p>[詳 細] 受け取った例外をさらに上位へ通知します。回復は行いません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e 例外としてエンコードされた警告情報
     * @throws SAXException SAX 例外。ほかの例外をラップしている可能性がある
     */
    public void error(SAXParseException e) throws SAXException {
        throw e;
    }

    /**
     * <p>[概 要] 致命的な XML 構文解析エラーを報告します。</p>
     * <p>[詳 細] 受け取った例外をさらに上位へ通知します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e 例外としてエンコードされたエラー情報
     * @throws SAXException SAX 例外。ほかの例外をラップしている可能性がある
     */
    public void fatalError(SAXParseException e) throws SAXException {
        throw e;
    }

    /**
     * <p>[機 能] DTD ファイルの読み込み先を決定します。</p>
     * <p>[詳 細] DOCTYPE 宣言に記述されている SYSTEM ID を以下の順で検索し、DTD の
     *            読み込み先を決定します。</p>
     * <ol type="1">
     * <li>絶対 URI</li>
     * <li>XML が記述されたファイルを基準とする相対 URI</li>
     * </ol>
     * <p>[備 考] このメソッドは XML ファイルを読み込んだ際にパーサから呼び出されます。</p>
     * @param publicId 参照される外部エンティティの公開識別子。提供されなかった場合は null
     * @param systemId 参照される外部エンティティのシステム識別子
     * @return 新しい入力ソースを記述する InputSource オブジェクト。
     *         パーサにシステム識別子への正規 URI 接続を要求する場合は null
     * @throws SAXException SAX 例外。ほかの例外をラップしている可能性がある
     */
    public InputSource resolveEntity(String publicId, String systemId) throws SAXException {

        // SYSTEM ID が指定されていない場合、null を返す
        if ((systemId == null) || (systemId.length() == 0)) {
            return null;
        }

        // SYSTEM ID が絶対 URI であるかを検証する
        try {
            // URL を生成することができる場合は null を返す
            new URL(systemId);
            return null;
        } catch (MalformedURLException e) {
            // 絶対 URI でないことが確定するだけなので何もしない
        }

        // SYSTEM ID が相対 URI の可能性があるので、XML ファイルがあるディレクトリを
        // 基準とした絶対 URI に変換することが可能かどうかを検証する
        try {

            // II-V1-4 変更行
            // URL base = new File(absoluteFile).toURL();
            URL base = new File(absoluteFile).toURI().toURL();
            URL dtd  = new URL(base, systemId);

            // DTD の URI に接続する
            InputStream in = dtd.openStream();

            // 接続できた場合はそれをもとに InputSource を生成する
            InputSource is = new InputSource(in);
            is.setPublicId(publicId);
            is.setSystemId(dtd.toExternalForm());

            return is;
        } catch (IOException e) {
            // 相対 URI でないことが確定するだけなので何もしない
        }

        // 解決できなかった場合は null を返す
        return null;

    }

    /**
     * <p>[概 要] パーサ警告の通知を受け取ります。</p>
     * <p>[詳 細] 受け取った例外をさらに上位へ通知します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e 例外としてエンコードされたエラー情報
     * @throws SAXException SAX 例外。ほかの例外をラップしている可能性がある
     */
    public void warning(SAXParseException e) throws SAXException {
        throw e;
    }

    /**
     * <p>[概 要] 解析結果を返します。</p>
     * <p>[詳 細] 解析結果は InitFinInfo オブジェクトを要素とするリストです。
     *            InitFinInfo オブジェクトには個々の init-fin 要素に
     *            定義された内容についての解析結果が格納されています。</p>
     * <p>[備 考] 返されるリストは読み取り専用です。</p>
     * @return 解析結果を格納したリスト
     */
    List getResultList() {
        return Collections.unmodifiableList(initFinInfoList);
    }

    /**
     * <p>[概 要] 解析結果からパラメータを格納した Hashtable を生成します。</p>
     * <p>[詳 細] initializer 要素、または finalizer 要素の配下で定義された
     *            param-name 要素、および param-value 要素のペアを全て一つの
     *            Hashtable へ格納します。
     * <p>[備 考] Raspberry フレームワークとの互換性を保つため、IRaspberryInitializer.CONFIG_PATH_KEY
     *            をキー、InitFinManager 設定ファイルが配置されているディレクトリの
     *            パス名を値とするペアを自動的に Hashtable に追加します。</p>
     * @param names  param-name 要素の内容を格納したリスト
     * @param values param-value 要素の内容を格納したリスト
     * @return 生成した Hashtable
     */
    private Hashtable createParamsMap(List names, List values) {

        Hashtable map = new Hashtable();
        int size = names.size();

        for (int i = 0; i < size; i++) {
            map.put(names.get(i), values.get(i));
        }

        map.put(IRaspberryInitializer.CONFIG_PATH_KEY, configPath);

        return map;

    }

}

/*
 * $Log: InitFinConfigHandler.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
