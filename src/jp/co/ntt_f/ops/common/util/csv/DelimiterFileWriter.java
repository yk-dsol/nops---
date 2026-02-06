package jp.co.ntt_f.ops.common.util.csv;

import java.io.BufferedWriter;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;

 /**
 * <p>[概 要] 区切り文字で区切られたファイル書き込みクラスです。</p>
 * <p>[詳 細] 与えられた要素を区切り文字で区切ってファイルに書き込みます。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 田中 和樹
 */

public class DelimiterFileWriter {

    /**
     * 履歴情報格納変数です。
     */
    private String rcsid  = "$Id: DelimiterFileWriter.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグ定数です。
     */
    private static final boolean DEBUG = false;

    /**
     * オフセットです。
     */
    private static final int OFFSET = 0;

    /**
     * アクセス中ファイル名です。
     */
    private static String openedFile = "";

    /**
     * ファイル操作バッファです。
     */
    private BufferedWriter fileBuffer = null;

    /**
     * 改行フラグです。（true:行に何も追加されてないとき、false:true以外）
     */
    private boolean newLineFlag = true;

    /**
     * 区切り文字です。
     */
    private String delimiter = null;


    /**
     * <p>[概 要] デフォルトコンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public DelimiterFileWriter() {
    }


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 指定したファイルがすでに存在する場合は上書きされます。</p>
     * @param fileName ファイル名
     * @param delimiterString 区切り文字
     * @exception IOException 書き込み異常
     */
    public DelimiterFileWriter(String fileName, String delimiterString)
        throws IOException {

        // 区切り文字設定
        delimiter = delimiterString;

        // ファイル操作バッファ生成
        if (!openedFile.equals(fileName)) {
            this.createBuffer(fileName, false);
            openedFile = fileName;
        } else {
            throw new IOException(fileName + " (Already file opend.)");
        }
    }


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 追加書き込み指定でtrueを指定すると、
     *            すでに存在しているファイルに対して追加書き込みとなります。</p>
     * @param fileName ファイル名
     * @param delimiterString 区切り文字
     * @param append ファイル追加書き込み指定（true:追加書き込み、false:上書き）
     * @exception IOException 書き込み異常
     */
    public DelimiterFileWriter(String fileName, String delimiterString, boolean append)
        throws IOException {

        // 区切り文字設定
        delimiter = delimiterString;

        // ファイル操作バッファ生成
        if (!openedFile.equals(fileName)) {
            this.createBuffer(fileName, append);
            openedFile = fileName;
        } else {
            throw new IOException(fileName + " (Already file opend.)");
        }
    }


    /**
     * <p>[概 要] ファイルのクローズを行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @exception IOException 書き込み異常
     */
    public void close() throws IOException {

        // クローズ
        if (fileBuffer != null) {
            fileBuffer.close();
            fileBuffer = null;
            openedFile = "";
        }
    }


    /**
     * <p>[概 要] ファイルのフラッシュを行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @exception IOException 書き込み異常
     */
    public void flush() throws IOException {

        // クローズ
        if (fileBuffer != null) {
            fileBuffer.flush();
        }
    }


    /**
     * <p>[概 要] ファイルの1行書き込みを行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 与えられた要素をファイルの一行として書き込みます（改行あり）。</p>
     * @param elementString 1行分データ
     * @exception IOException 書き込み異常
     */
    public void writeln(String[] elementString) throws IOException {

        // 書き込み開始
        this.write(elementString);

        // 改行追加
        this.newLine();
    }


    /**
     * <p>[概 要] ファイルの追加書き込み（複数要素）を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 与えられた複数要素をファイルの一行に追加して書き込ます（改行なし）。</p>
     * @param elementString 追加データ
     * @exception IOException 書き込み異常
     */
    public void write(String[] elementString) throws IOException {

        // 書き込み開始
        for (int i = 0; i < elementString.length; i++) {
            this.write(elementString[i]);
        }
    }


    /**
     * <p>[概 要] ファイルの追加書き込み（１要素）を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 与えられた要素をファイルの一行に追加して書き込みます（改行なし）。</p>
     * @param elementString 追加データ
     * @exception IOException 書き込み異常
     */
    public void write(String elementString) throws IOException {

        // 書き込み開始
        if (!newLineFlag) {
            // 区切り文字追加
            fileBuffer.write(delimiter);
        }
        fileBuffer.write(
                        elementString, OFFSET, elementString.length());
        newLineFlag = false;
    }


    /**
     * <p>[概 要] 改行追加を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @exception IOException 書き込み異常
     */
    public void newLine() throws IOException {

        // 改行追加
        fileBuffer.newLine();
        newLineFlag = true;
    }


    /**
     * <p>[概 要] バッファ生成を行います。</p>
     * <p>[詳 細] 行取得用バッファを生成します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param fileName ファイル名
     * @param append ファイル追加書き込み指定（true:追加書き込み、false:上書き）
     * @exception IOException 書き込み異常
     */
    private void createBuffer(String fileName, boolean append) throws IOException {

        // バッファ生成
        fileBuffer = new BufferedWriter(
                        new OutputStreamWriter(new FileOutputStream(fileName), "MS932"));
    }
}

/*
 * $Log: DelimiterFileWriter.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
