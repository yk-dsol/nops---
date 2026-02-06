package jp.co.ntt_f.ops.common.util.csv;

import java.io.FileNotFoundException;
import java.io.UnsupportedEncodingException;

/**
 * <p>[概 要] CSVファイル読み込みクラスです。</p>
 * <p>[詳 細] CSVファイルから指定した要素を読み込みます。</p>
 * <p>[備 考] 入力ファイルは各要素をカンマ（,）で区切ってあることが前提です。<br>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 田中 和樹
 */

public class CSVReader extends DelimiterFileReader {

    /**
     * 履歴情報格納変数です。
     */
   private static final String rcsid = "$Id: CSVReader.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 区切り文字です。
     */
   private static final String DELIMITER = ",";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public CSVReader() {
        super();
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param fileName ファイル名
     * @exception FileNotFoundException ファイルなし
     * @exception UnsupportedEncodingException 文字のエンコーディングがサポートされていない場合
     */
    public CSVReader(String fileName) throws FileNotFoundException, UnsupportedEncodingException {

        // 親クラスコンストラクタ呼び出し
        super(fileName, DELIMITER);
    }
}

/*
 * $Log: CSVReader.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
