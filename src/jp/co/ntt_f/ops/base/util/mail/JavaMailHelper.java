package jp.co.ntt_f.ops.base.util.mail;

import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Date;

import javax.activation.DataHandler;
import javax.mail.Message;
import javax.mail.MessagingException;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeBodyPart;
import javax.mail.internet.MimeMessage;
import javax.mail.internet.MimeMultipart;

import jp.co.nttcom.raspberry.services.lookup.ComwareCannotLookupException;
import jp.co.nttcom.raspberry.services.lookup.ComwareLookupException;
import jp.co.nttcom.raspberry.services.lookup.LookupService;

/**
 * <p>[概 要] JavaMailのサポートクラスです。</p>
 * <p>[詳 細] 指定内容に基づきメール送信します。
 *            定められた回数送信処理をリトライします。</p>
 * <p>[備 考] １メール送信に付きこのクラスを１インスタンス作成する
 *            ようにして下さい。インスタンスを共有しない。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, JavaMail1.3</p>
 * <p>[履 歴] 2006/07/04 CWK2-0231SI4 対応。
 *            2006/07/07 CWK2-0300SI4 対応。</p>
 * <p>[履 歴] 2007/02/19 CW22-7021SI 修正。</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 上田 友彦
 * @author 2006/07/04 藤本 勇人 CWK2-0231SI4 対応
 * @author 2006/07/07 武正 貴嗣 CWK2-0300SI4 対応
 * @author 2007/02/19 寺下 真理子 CW22-7021SI修正
 */
public class JavaMailHelper {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: JavaMailHelper.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * メール送信元のメールアドレス
     */
    private String fromAddress;

    /**
     * メール送信元の名前
     */
    private String fromName;

    /**
     * メール送信先(to)のメールアドレスを格納
     */
    private ArrayList toAddressList;

    /**
     * メール送信先(to)の名前を格納
     */
    private ArrayList toNameList;

    /**
     * メール送信先(cc)のメールアドレスを格納
     */
    private ArrayList ccAddressList;

    /**
     * メール送信先(cc)の名前を格納
     */
    private ArrayList ccNameList;

    /**
     * メール送信先(bcc)のメールアドレスを格納
     */
    private ArrayList bccAddressList;

    /**
     * メール送信先(bcc)のメールアドレスを格納
     */
    private ArrayList bccNameList;

    /**
     * メールタイトル
     */
    private String subject;

    /**
     * メール本文
     */
    private String message;

    /**
     * 添付ファイルを格納（ストリーム形式）
     */
    private ArrayList attachmentList;

    /**
     * 添付ファイルの名前を格納
     */
    private ArrayList attachmentNameList;

    // CWK2-0300 SI4 削除開始(使用していないので)
//    /**
//     * リトライした回数
//     */
//    private int retryTimes = 0;
    // CWK2-0300 SI4 削除終了

    /**
     * リトライした間隔
     */
    private int retryInterval = 0;

    /**
     * リトライする回数
     */
    private int appointedRetryTimes;

    /**
     * Jndiメールセッション
     */
    private String jndiMailSession;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public JavaMailHelper() {

    }

    /**
     * <p>[概 要] HTML形式のメールを送信します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 実際に送信するのはtransportメソッドです。</p>
     * @throws JavaMailHelperException ヘルパーでの例外
     * @throws IllegalArgumentException パラメータエラー
     */
    public void htmlMailSend() throws JavaMailHelperException {
        // CWK2-0231SI4 修正開始
        // mailSend("text/html");
        // CW22-7021SI 修正開始
        //mailSend("text/html","mixed");
        mailSend("text/html", "mixed", null);
        // CW22-7021SI 修正終了
        // CWK2-0231SI4 修正終了
    }

    /**
     * <p>[概 要] テキスト形式のメールを送信します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 実際に送信するのはtransportメソッドです。</p>
     * @throws JavaMailHelperException ヘルパーでの例外
     * @throws IllegalArgumentException パラメータエラー
     */
    public void mailSend() throws JavaMailHelperException {
        // CWK2-0231SI4 修正開始
        // mailSend("text/plain");
        // CW22-7021SI 修正開始
        //mailSend("text/plain","mixed");
        mailSend("text/plain", "mixed", null);
        // CW22-7021SI 修正開始
        // CWK2-0231SI4 修正終了
    }

    /**
     * <p>[概 要] i-mode形式のメールを送信します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 実際に送信するのはtransportメソッドです。</p>
     * <p>[履 歴] 2006/07/04 CWK2-0231SI4 による追加。</p>
     * @throws JavaMailHelperException ヘルパーでの例外
     * @throws IllegalArgumentException パラメータエラー
     */
    public void imodeMailSend() throws JavaMailHelperException {
        // CW22-7021SI 修正開始
        //mailSend("text/plain",null);
        mailSend("text/plain", null, "1");
        // CW22-7021SI 修正開始
    }

    /**
     * <p>[概 要] テキスト形式のメール(添付ファイルなし)を送信します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 実際に送信するのはtransportメソッドです。</p>
     * <p>[履 歴] 2007/02/20 CW22-7021SI による追加。</p>
     * @throws JavaMailHelperException ヘルパーでの例外
     * @throws IllegalArgumentException パラメータエラー
     */
    public void pcMailSend() throws JavaMailHelperException {
        mailSend("text/plain", null, "2");
    }

    /**
     * <p>[概 要] メールを送信します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 実際に送信するのはtransportメソッドです。</p>
     * @param contentType メール形式
     * @param multipartContextType マルチパートのContextType null:マルチパートとしない
     * @param mailSendFlg i-modeかPCであるかのフラグ(添付ファイルを添付しない場合の文字コードの判定に使用)
     * @throws JavaMailHelperException ヘルパーでの例外
     * @throws IllegalArgumentException パラメータエラー
     */
// CWK2-0231SI4 修正開始
//    private void mailSend(String contentType) throws JavaMailHelperException {
      // CW22-7021SI 修正開始
      //private void mailSend(String contentType, String multipartContextType) throws JavaMailHelperException {
      private void mailSend(String contentType, String multipartContextType, String mailSendFlg)
          throws JavaMailHelperException {
      // CW22-7021SI 修正終了
// CWK2-0231SI4 修正終了
        //パラメータチェック送信先
        if ((toAddressList == null)
                    && (ccAddressList == null)
                    && (bccAddressList == null)) {
            throw new IllegalArgumentException();
        }
        //パラメータチェック送信元
        if (fromAddress == null || ((fromAddress.trim().equals("")))) {
            throw new IllegalArgumentException();
        }

        //定数取得 リトライ回数、リトライ間隔、JNDIメールセッション
        appointedRetryTimes = Integer.parseInt(
                JavaMailHelperConfigMap.get(JavaMailHelperConfigMap.RETRY_COUNT));
        jndiMailSession = JavaMailHelperConfigMap.get(
                JavaMailHelperConfigMap.JNDI_MAIL_SESSION);
        retryInterval = Integer.parseInt(
                JavaMailHelperConfigMap.get(JavaMailHelperConfigMap.RETRY_INTERVAL));

        //RaspberryのJNDIルックアップ機能を使用してJNDIからメールセッション取得
        LookupService lookupService  = LookupService.getInstance();
        Session session;
        try {
            //Sessionの取得を要求する。キャッシュの利用を許容("true")する。
            session =
                (Session) (lookupService.getObject(jndiMailSession, true));
        } catch (ComwareLookupException e) {
            //オブジェクトが見つからない場合の例外処理
            throw new JavaMailHelperException(e.getMessage(), e);
        } catch (ComwareCannotLookupException e) {
            //例外が発生した場合の例外処理
            throw new JavaMailHelperException(e.getMessage(), e);
        }
        try {

            //メッセージの生成
            MimeMessage msg = new MimeMessage(session);

            //送信元Fromを設定
            msg.setFrom(new InternetAddress(fromAddress, MailUtil.encodeWordJIS(fromName), "iso-2022-jp"));

            //宛先Toを設定
            if (toAddressList != null) {
                InternetAddress[] tolist = new InternetAddress[toAddressList.size()];
                for (int i = 0; i != toAddressList.size(); i++) {
                    tolist[i] = new InternetAddress();
                    tolist[i].setAddress((String) toAddressList.get(i));
                    tolist[i].setPersonal(MailUtil.encodeWordJIS((String) toNameList.get(i)), "iso-2022-jp");
                }
                msg.setRecipients(Message.RecipientType.TO, tolist);
            }

            //宛先CCを設定
            if (ccAddressList != null) {
                InternetAddress[] cclist = new InternetAddress[ccAddressList.size()];
                for (int i = 0; i != ccAddressList.size(); i++) {
                    cclist[i] = new InternetAddress();
                    cclist[i].setAddress((String) ccAddressList.get(i));
                    cclist[i].setPersonal(MailUtil.encodeWordJIS((String) ccNameList.get(i)), "iso-2022-jp");
                }
                msg.setRecipients(Message.RecipientType.CC, cclist);
            }

            //宛先BCCを設定
            if (bccAddressList != null) {
                InternetAddress[] bcclist = new InternetAddress[bccAddressList.size()];
                for (int i = 0; i != bccAddressList.size(); i++) {
                    bcclist[i] = new InternetAddress();
                    bcclist[i].setAddress((String) bccAddressList.get(i));
                    bcclist[i].setPersonal(MailUtil.encodeWordJIS((String) bccNameList.get(i)), "iso-2022-jp");
                }
                msg.setRecipients(Message.RecipientType.BCC, bcclist);
            }

            //メールタイトルを設定
            if (subject != null) {
                msg.setSubject(MailUtil.encodeWordJIS(subject));
            }

            // CWK2-0231SI4 追加開始
            if (multipartContextType == null) {
                // multipartContextTypeが設定されていなければ
                // contextTypeをそのまま設定してメール送信する。
                if (message != null) {
                    // CWK2-0300SI4 修正開始
//                    msg.setText(message, "iso-2022-jp");
                    // CW22-7021SI 修正開始
                    //msg.setText(MailUtil.toJIS(message), "UTF-8");
                    //i-modeへ送信する場合
                    if ("1".equals(mailSendFlg)) {
                        msg.setText(MailUtil.toJIS(message), "UTF-8");
                        //PCへ送信する場合
                    } else if ("2".equals(mailSendFlg)) {
                        msg.setText(MailUtil.encodeWordJISText(message), "iso-2022-jp");
                    }
                    // CW22-7021SI 修正終了
                    // CWK2-0300SI4 修正終了
                }
            } else {
            // CWK2-0231SI4 追加終了
                //複数の「部分」から成るメールを生成する
                // CWK2-0231SI4 修正開始
                // MimeMultipart content = new MimeMultipart();
                MimeMultipart content = new MimeMultipart(multipartContextType);
                // CWK2-0231SI4 追加終了
                msg.setContent(content);

                //メール本文を設定
                if (message != null) {
                    MimeBodyPart textPart = new MimeBodyPart();
                    MailUtil.setTextContent(textPart, contentType, message);

                    content.addBodyPart(textPart);
                }

                //添付ファイルを設定
                if (attachmentList != null) {
                    for (int i = 0; i != attachmentList.size(); i++) {
                        MimeBodyPart attachmentPart = new MimeBodyPart();
                        ByteArrayDataSource fds =
                            new ByteArrayDataSource((InputStream) attachmentList.get(i)
                                                        , "application/octet-stream;");
                        DataHandler dh = new DataHandler(fds);
                        attachmentPart.setDataHandler(dh);

                        //ファイル名をセットする。
                        MailUtil.setFileName(attachmentPart
                                , MailUtil.encodeWordJIS((String) attachmentNameList.get(i))
                                , "iso-2022-jp"
                                , null);
                        content.addBodyPart(attachmentPart);
                    }
                }
            // CWK2-0231SI4 追加開始
            }
            // CWK2-0231SI4 追加終了
            //送信日付の設定
            msg.setSentDate(new Date());
            //送信
            this.transport(msg);

        //メールエンコードエラー
        } catch (UnsupportedEncodingException e) {
            throw new JavaMailHelperException(e.getMessage(), e);
        //IOエラー
        } catch (IOException e) {
            throw new JavaMailHelperException(e.getMessage(), e);
        //メッセージエラー
        } catch (MessagingException e) {
            throw new JavaMailHelperException(e.getMessage(), e);
        //送信エラー
        } catch (JavaMailHelperException e) {
            throw e;
        //想定外エラー
        } catch (Exception e) {
            throw new JavaMailHelperException(e.getMessage(), e);
        } finally {
            //利用後、オブジェクトをキャッシュに戻す
            if (session != null) {
                lookupService.storeObject (session, jndiMailSession);
            }
        }

    }

    /**
     * <p>[概 要] メール送信。</p>
     * <p>[詳 細] メール送信を成功するまで指定回数リトライします。</p>
     * <p>[備 考] 特にありません。</p>
     * @param paramMsg     送信メッセージ
     * @throws JavaMailHelperException 送信でエラーの場合
     */
    private void transport(MimeMessage paramMsg) throws JavaMailHelperException {
        //成功するまで指定回数リトライ
        for (int i = 0; i <= appointedRetryTimes; i++) {
            try {
                //メッセージの送信
                Transport.send(paramMsg);
                break;
            } catch (MessagingException e) {
                if (i == appointedRetryTimes) {
                    throw new JavaMailHelperException(e.getMessage(), e);
                }
                try {
                    //リトライ間隔、停止
                    Thread.sleep(retryInterval);
                } catch (InterruptedException e1) {
                }
            }
        }
    }

    /**
     * <p>[概 要] 送信元を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param paramAdress     送信元のメールアドレス
     * @param paramName       送信元の名前
       */
    public void setFrom(String paramAdress, String paramName) {
        fromAddress = paramAdress;
        fromName = paramName;
    }

    /**
     * <p>[概 要] 送信先(to)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 複数ある場合は、複数回呼び出します。</p>
     * @param paramAdress     送信先(to)のメールアドレス
     * @param paramName       送信先(to)の名前
     */
    public void setTo(String paramAdress, String paramName) {

        if (this.toAddressList == null) {
            this.toAddressList = new ArrayList();
            this.toNameList = new ArrayList();
        }
        this.toAddressList.add(paramAdress);
        this.toNameList.add(paramName);
    }

    /**
     * <p>[概 要] 送信先(cc)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 複数ある場合は、複数回呼び出します。</p>
     * @param paramAdress     送信先(cc)のメールアドレス
     * @param paramName       送信先(cc)の名前
     */
    public void setCc(String paramAdress, String paramName) {

        if (this.ccAddressList == null) {
            this.ccAddressList = new ArrayList();
            this.ccNameList = new ArrayList();
        }
        this.ccAddressList.add(paramAdress);
        this.ccNameList.add(paramName);
    }

    /**
     * <p>[概 要] 送信先(bcc)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 複数ある場合は、複数回呼び出します。</p>
     * @param paramAdress     送信先(bcc)のメールアドレス
     * @param paramName       送信先(bcc)の名前
     */
    public void setBcc(String paramAdress, String paramName) {

        if (this.bccAddressList == null) {
            this.bccAddressList = new ArrayList();
            this.bccNameList = new ArrayList();
        }
        this.bccAddressList.add(paramAdress);
        this.bccNameList.add(paramName);
    }

    /**
     * <p>[概 要] メールタイトルを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param paramSubject     メールタイトル
     */
    public void setSubject(String paramSubject) {
        this.subject = paramSubject;
    }

    /**
     * <p>[概 要] メール本文を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param paramMessage     メール本文
     */
    public void setMessage(String paramMessage) {
        this.message = paramMessage;
    }

    /**
     * <p>[概 要] 添付ファイルを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 複数ある場合は、複数回呼び出します。</p>
     * @param paramStream     添付ファイルのストリーム
     * @param paramName       添付ファイル名
     */
    public void setAttach(InputStream paramStream, String paramName) {

        if (this.attachmentList == null) {
            this.attachmentList = new ArrayList();
            this.attachmentNameList = new ArrayList();
        }
        this.attachmentList.add(paramStream);
        this.attachmentNameList.add(paramName);
    }


}

/*
 * $Log: JavaMailHelper.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

