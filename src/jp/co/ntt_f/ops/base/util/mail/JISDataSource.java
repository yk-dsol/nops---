package jp.co.ntt_f.ops.base.util.mail;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;

import javax.activation.DataSource;

/**
 * <p>[概 要] JavaMailHelperのサポートクラスです。</p>
 * <p>[詳 細] テキストの本文を送信するための DataSource です。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, JavaMail1.3</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 上田 友彦
 */
public class JISDataSource implements DataSource {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: JISDataSource.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * データです。
     */
    private byte[] data;

    /**
     * <p>[概 要] ISO-2022-JP エンコーディングスキームのデータソースを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param message データソースの元となるメッセージ本文
     */
    public JISDataSource(String message) {

        try {
            data = MailUtil.sjisToJis(
                    MailUtil.correctToCP932(message).getBytes("Windows-31J"));
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException("no support encoding");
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
        return "text/plain; charset=ISO-2022-JP";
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
 * $Log: JISDataSource.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

