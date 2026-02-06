package jp.co.ntt_f.ops.common.util.csv;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;

import jp.co.nttcom.parts.string.StringDelimiter;

 /**
 * <p>[概 要] 区切り文字で区切られたファイル読み込みクラスです。</p>
 * <p>[詳 細] ファイルから指定した区切り文字で区切られた要素を読み込みます。</p>
 * <p>[備 考] このクラスはjo.co.nttcom.parts.string.StringDelimiterが必要です。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 田中 和樹
 */

public class DelimiterFileReader {

    /**
     * 履歴情報格納変数です。
     */
    private String rcsid = "$Id: DelimiterFileReader.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグ定数です。
     */
    private static final boolean DEBUG = false;

    /**
     * ファイル操作バッファです。
     */
    private BufferedReader fileBuffer = null;

    /**
     * デリミッタ出力オブジェクトです。
     */
    private StringDelimiter strDelimiter = null;

    /**
     * 区切り文字です。
     */
    private String delimiter = null;


    /**
     * <p>[機  能] デフォルトコンストラクタ。</p>
     * <p>[解  説] 明示的にデフォルトコンストラクタを設定。</p>
     * <p>[備  考] 特にありません。</p>
     */
    public DelimiterFileReader() {
    }


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param fileName ファイル名
     * @param delimiterString 区切り文字
     * @exception FileNotFoundException ファイルなし
     * @throws UnsupportedEncodingException 文字のエンコーディングがサポートされていない場合
     */
    public DelimiterFileReader(String fileName, String delimiterString)
        throws FileNotFoundException, UnsupportedEncodingException {

        // 区切り文字設定
        delimiter = delimiterString;

        // デリミタ出力インスタンス生成
        strDelimiter = new StringDelimiter(true);

        // ファイル操作バッファ生成
        this.createBuffer(fileName);
    }


    /**
     * <p>[概 要] ファイルのクローズを行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @exception IOException 入出力異常
     */
    public void close() throws IOException {
        if (fileBuffer != null) {
            fileBuffer.close();
            fileBuffer = null;
        }
    }


    /**
     * <p>[概 要] ファイルの1行読み込みを行います。</p>
     * <p>[詳 細] デリミタファイルの一行分を読み込みます。</p>
     * <p>[備 考] 特にありません。</p>
     * @return String[] 1行分データ
     * @exception IOException 入出力異常
     */
    public String[] readLine() throws IOException {

        // 返却用データ
        String[] retString = null;

        // 読み込み開始
        String line = fileBuffer.readLine();
        if (line != null) {
            retString = strDelimiter.specifiedDelimit(line, delimiter);
        }
        return retString;
    }


    /**
     * <p>[概 要] ファイルの1行読み込み（要素指定）を行います。</p>
     * <p>[詳 細] デリミタファイルの一行分を読み込み、指定された要素を行います。</p>
     * <p>[備 考] 指定する要素の先頭番号は0とします。</p>
     * @param elementNumber 要素番号
     * @return String 指定された要素
     * @exception IOException 入出力異常
     */
     public String readLine(int elementNumber) throws IOException {

        // 返却用データ
        String retStr = null;

        // 読み込み開始
        String line = fileBuffer.readLine();
        if (line != null) {
            retStr = strDelimiter.specifiedDelimit(line, elementNumber, delimiter);
        }
         return retStr;
     }


    /**
     * <p>[概 要] ファイルの1行読み込み（範囲指定）を行います。</p>
     * <p>[詳 細] デリミタファイルの一行分を読み込み、指定された範囲の要素を返却します。</p>
     * <p>[備 考] 指定する要素の先頭番号は0とします。<br>
     *             a,b,c,d,e,fでc,d,eを取り出したいときは
     *             開始要素番号は2、終了要素番号は4を指定します。</p>
     * @param start 開始要素番号
     * @param end 終了要素番号
     * @return String[] 指定された要素
     * @exception IOException 入出力異常
     */
    public String[] readLine(int start, int end) throws IOException {

        // 返却用データ
        String[] retString = null;

        // 読み込み開始
        String line = fileBuffer.readLine();
        if (line != null) {
            retString = strDelimiter.specifiedDelimit(line, start, end, delimiter);
        }
        return retString;
    }


    /**
     * <p>[概 要] ファイルの1行読み込み（複数要素指定）を行います。</p>
     * <p>[詳 細] デリミタファイルの一行分を読み込み、指定された複数の要素を返却します。</p>
     * <p>[備 考] 指定する要素の先頭番号は0とします。<br>
     *             a,b,c,d,e,fでa,c,dを取り出したいときは
     *             指定要素番号に0,2,3が格納された配列を指定する。</p>
     * @param elementNumbers 指定要素番号（複数）
     * @return String[] 指定された要素
     * @exception IOException 入出力異常
     */
    public String[] readLine(int[] elementNumbers) throws IOException {

        // 返却用データ
        String[] retString = null;

        // 読み込み開始
        String line = fileBuffer.readLine();
        if (line != null) {
            retString = strDelimiter.specifiedDelimit(line, elementNumbers,
                            delimiter);
        }
        return retString;
    }


    /**
     * <p>[概 要] バッファ生成を行います。</p>
     * <p>[詳 細] 行取得用バッファを生成します。</p>
     * <p>[備 考] 特にありません。<br>
     * @param fileName ファイル名
     * @exception FileNotFoundException ファイルなし
     * @throws UnsupportedEncodingException 文字のエンコーディングがサポートされていない場合
     */
    private void createBuffer(String fileName) throws FileNotFoundException, UnsupportedEncodingException {

        // バッファ生成
        fileBuffer = new BufferedReader(
                        new InputStreamReader(new FileInputStream(fileName), "MS932"));
    }
}

/*
 * $Log: DelimiterFileReader.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
