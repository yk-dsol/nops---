package jp.co.ntt_f.ops.common.util.csv;

import java.io.IOException;

 /**
 * <p>[概 要] CSVファイル書き込みクラスです。</p>
 * <p>[詳 細] 指定した要素をCSVファイルに書き込みます。</p>
 * <p>[備 考] 各要素がカンマ（,）で区切られたファイルが作成されます。<br>
 *            メソッドはすべて親クラスのものを使用します。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 田中 和樹
 */

public class CSVWriter extends DelimiterFileWriter {

    /**
     *  履歴情報格納変数です。
     */
     private static final String rcsid = "$Id: CSVWriter.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 区切り文字です。
     */
     private static final String DELIMITER = ",";

    /**
     * <p>[機  能] デフォルトコンストラクタ。</p>
     * <p>[解  説] 明示的にコンストラクタを設定。</p>
     * <p>[備  考] 特にありません。</p>
     */
     public CSVWriter() {
         super();
     }


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 指定したファイルがすでに存在する場合は上書きとなります。</p>
     * @param fileName ファイル名
     * @exception IOException 書き込み異常
     */
     public CSVWriter(String fileName) throws IOException {

        // 親クラスコンストラクタ呼び出し
        super(fileName, DELIMITER);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 追加書き込み指定にtrueを指定すると追加書き込みとなります。</p>
     * @param fileName ファイル名
     * @param append ファイル追加書き込み指定（true:追加書き込み、false:上書き）
     * @exception IOException 書き込み異常
     */
    public CSVWriter(String fileName, boolean append)
          throws IOException {

        // 親クラスコンストラクタ呼び出し
        super(fileName, DELIMITER, append);
    }

}

/*
 * $Log: CSVWriter.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
