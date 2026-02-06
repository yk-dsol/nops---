package jp.co.ntt_f.ops.base.services.rmi.outbound;

import java.io.Serializable;

/**
 * <p>[概 要] 発呼EISアプリケーション再構築の要求電文です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 上田 友彦
 */
public class ReqInitializeBO implements Serializable {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ReqInitializeBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * サーバ種別です。
     */
    private String serverSbt;

    /**
     * EISアプリケーション名の接頭辞です。
     */
    private String eisApplicationPrefix;

    /**
     * コネクションファクトリ名の接頭辞です。
     */
    private String connectionFactoryPrefix;

    /**
     * 送信元機能名。
     */
    private String senderFunctionName;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public ReqInitializeBO() {
    }

    /**
     * <p>[概 要] サーバ種別を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サーバ種別
     */
     public String getServerSbt() {
         return this.serverSbt;
     }

     /**
      * <p>[概 要] サーバ種別を設定します。</p>
      * <p>[詳 細] 特にありません。</p>
      * <p>[備 考] 特にありません。</p>
      * @param newServerSbt サーバ種別
      */
    public void setServerSbt(String newServerSbt) {
        this.serverSbt = newServerSbt;
    }

    /**
     * <p>[概 要] EISアプリケーション名の接頭辞を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return EISアプリケーション名の接頭辞
     */
    String getEisApplicationPrefix() {
        return eisApplicationPrefix;
    }

    /**
     * <p>[概 要] EISアプリケーション名の接頭辞を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEisApplicationPrefix EISアプリケーション名の接頭辞
     */
    public void setEisApplicationPrefix(String newEisApplicationPrefix) {
        this.eisApplicationPrefix = newEisApplicationPrefix;
    }

     /**
      * <p>[概 要] コネクションファクトリ名の接頭辞を取得します。</p>
      * <p>[詳 細] 特にありません。</p>
      * <p>[備 考] 特にありません。</p>
      * @return コネクションファクトリ名の接頭辞
      */
    public String getConnectionFactoryPrefix() {
        return connectionFactoryPrefix;
    }

    /**
     * <p>[概 要] コネクションファクトリ名の接頭辞を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newConnectionFactoryPrefix コネクションファクトリ名の接頭辞
     */
    public void setConnectionFactoryPrefix(String newConnectionFactoryPrefix) {
        this.connectionFactoryPrefix = newConnectionFactoryPrefix;
    }

    /**
     * <p>[概 要] 送信元機能名を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 送信元機能名
     */
   public String getSenderFunctionName() {
       return senderFunctionName;
   }

    /**
     * <p>[概 要] 送信元機能名を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSenderFunctionName 送信元機能名
     */
   public void setSenderFunctionName(String newSenderFunctionName) {
       this.senderFunctionName = newSenderFunctionName;
   }

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();
        sb.append("serverSbt = ");
        sb.append(this.serverSbt);
        sb.append(", connectionFactoryPrefix = ");
        sb.append(this.connectionFactoryPrefix);
        sb.append(", senderFunctionName = ");
        sb.append(this.senderFunctionName);
        return new String(sb);

    }


}

/*
 * $Log: ReqInitializeBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
