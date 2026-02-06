package jp.co.ntt_f.ops.base.util.mail;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

import javax.activation.DataSource;

/**
 * <p>[概 要] JavaMailHelperのサポートクラスです。</p>
 * <p>[詳 細] 任意のバイナリデータを表現するDataSourceです。</p>
 * <p>[備 考] %JAVAMAIL%\demo のByteArrayDataSourceから作成。
 *            添付ファイル作成時に使用</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, JavaMail1.3</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 上田 友彦
 */
public class ByteArrayDataSource implements DataSource {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ByteArrayDataSource.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * データです。
     */
    private byte[] data;

    /**
     * データの MIME タイプです。
     */
    private String type;

    /**
     * <p>[概 要] input stream から、バイナリデータのデータソースを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param is データソースの元となるストリーム
     * @param type データの MIME タイプ
     * @throws IOException 入出力エラー
     */
    public ByteArrayDataSource(InputStream is, String type) throws IOException {

        this.type = type;

        try {
            ByteArrayOutputStream os = new ByteArrayOutputStream();

            int ch;

            while ((ch = is.read()) != -1) {

                os.write(ch);
            }

            data = os.toByteArray();
        } catch (IOException ioex) {
            throw ioex;
        }
    }

    /**
     * <p>[概 要] データを表す InputStream を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return  データを表す InputStream
     * @throws IOException 入出力エラー
     */
    public InputStream getInputStream() throws IOException {
        if (data == null) {
            throw new IOException("no data");
        }
        return new ByteArrayInputStream(data);
    }

    /**
     * <p>[概 要] データを表す OutputStream を返せないので,例外をスローします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return データを表す OutputStream を返せないので,例外をスロー
     * @throws IOException 入出力エラー
     */
    public OutputStream getOutputStream() throws IOException {
        throw new IOException("cannot do this");
    }

    /**
     * <p>[概 要] データの MIME タイプを文字列形式で返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return データの MIME タイプ
     */
    public String getContentType() {
        return type;
    }

    /**
     * <p>[概 要] このオブジェクトの「名前」を返します。</p>
     * <p>[詳 細] "dummy"文字列を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの「名前」
     */
    public String getName() {
        return "dummy";
    }
}

/*
 * $Log: ByteArrayDataSource.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

