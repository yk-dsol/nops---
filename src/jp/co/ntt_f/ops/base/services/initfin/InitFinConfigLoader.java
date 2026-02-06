package jp.co.ntt_f.ops.base.services.initfin;

import java.io.File;
import java.io.IOException;
import java.util.List;

import javax.xml.parsers.ParserConfigurationException;
import javax.xml.parsers.SAXParser;
import javax.xml.parsers.SAXParserFactory;

import org.xml.sax.InputSource;
import org.xml.sax.SAXException;

import jp.co.nttcom.raspberry.services.control.ComwareAppInitFinException;

/**
 * <p>[概 要] InitFinManager 設定ファイルの読み込みと解析を行います。</p>
 * <p>[詳 細] SAX 2 パーサーを用いて InitFinManager 設定ファイルの読み込みと
 *            解析を行います。</p>
 * <p>[備 考] このクラスは、ローカルファイルシステムに設定ファイルが配置されていることを
 *            前提としています。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 * @see jp.co.ntt_f.ops.base.services.initfin.InitFinConfigHandler
 */
public class InitFinConfigLoader {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: InitFinConfigLoader.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * InitFinManager 設定ファイルの絶対パスです。
     */
    private final String absoluteFile;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAbsoluteFile InitFinManager 設定ファイルの絶対パス
     */
    public InitFinConfigLoader(String newAbsoluteFile) {
        absoluteFile = newAbsoluteFile;
    }

    /**
     * <p>[概 要] 設定ファイルの読み込みと解析を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 処理に必要となるオブジェクトについては、全てこのクラスに
     *            定義されたファクトリメソッド経由で取得します。</p>
     * @return 解析結果を格納したリスト
     * @throws ComwareAppInitFinException 読み込み、または解析に失敗した場合
     */
    final List loadConfig() throws ComwareAppInitFinException {

        SAXParserFactory factory = newSAXParserFactory();

        if (factory == null) {
            throw new ComwareAppInitFinException("Null SAXParserFactory");
        }

        InputSource source = newInputSource();

        if (source == null) {
            throw new ComwareAppInitFinException("Null InputSource");
        }

        InitFinConfigHandler handler = newInitFinConfigHandler();

        if (handler == null) {
            throw new ComwareAppInitFinException("Null InitFinConfigHandler");
        }

        SAXParser parser = null;

        try {
            parser = factory.newSAXParser();
            parser.parse(source, handler);
        } catch (IOException ioEx) {
            throw new ComwareAppInitFinException(ioEx, "Config file I/O error");
        } catch (ParserConfigurationException pcEx) {
            throw new ComwareAppInitFinException(pcEx, "Parser configuration error");
        } catch (SAXException saxEx) {
            throw new ComwareAppInitFinException(saxEx, "Parser process error");
        }

        return handler.getResultList();

    }

    /**
     * <p>[概 要] SAXParserFactory のファクトリメソッドです。</p>
     * <p>[詳 細] SAXParserFactory のインスタンスを生成して返します。</p>
     * <p>[備 考] SAXParserFactory の機能のうち、妥当性検証機能を
     *            明示的に有効にしています。</p>
     * @return 新しい SAXParserFactory のインスタンス
     * @throws ComwareAppInitFinException インスタンス生成に失敗した場合
     */
    SAXParserFactory newSAXParserFactory() throws ComwareAppInitFinException {

        SAXParserFactory factory = null;

        try {
            factory = SAXParserFactory.newInstance();
            factory.setFeature(SAXFeatureFlags.VALIDATION, true);
        } catch (ParserConfigurationException pcEx) {
            throw new ComwareAppInitFinException(pcEx, "Parser configuration error");
        } catch (SAXException saxEx) {
            throw new ComwareAppInitFinException(saxEx, "Parser configuration error");
        }

        return factory;

    }

    /**
     * <p>[概 要] InputSource のファクトリメソッドです。</p>
     * <p>[詳 細] InputSource のインスタンスを生成して返します。</p>
     * <p>[備 考] ローカルファイルシステム上の設定ファイルが
     *            読み込まれるように InputSource を生成します。</p>
     * @return 新しい InputSource のインスタンス
     * @throws ComwareAppInitFinException 設定ファイルが存在しない、または読み込めない場合
     */
    InputSource newInputSource() throws ComwareAppInitFinException {

        File file = new File(absoluteFile);

        if (!file.isFile() || !file.canRead()) {
            throw new ComwareAppInitFinException("Illegal file name was specified");
        }

        String uri = "file:" + file.getAbsolutePath();

        if (File.separatorChar == '\\') {
            uri = uri.replace('\\', '/');
        }

        return new InputSource(uri);

    }

    /**
     * <p>[概 要] InitFinConfigHandler のファクトリメソッドです。</p>
     * <p>[詳 細] InitFinConfigHandler のインスタンスを生成して返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 新しい InitFinConfigHandler のインスタンス
     * @throws ComwareAppInitFinException (サブクラスでの例外通知のため予約しています)
     */
    InitFinConfigHandler newInitFinConfigHandler() throws ComwareAppInitFinException {
        return new InitFinConfigHandler(absoluteFile);
    }

}

/*
 * $Log: InitFinConfigLoader.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
