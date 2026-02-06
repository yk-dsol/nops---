package jp.co.ntt_f.ops.publishing.base.services.rmi.reconnect;

import java.io.Serializable;

/**
 * <p>[概 要] 配信サーバ再接続の要求電文です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 上田 友彦
 */
public class ReqPublishingReconnectBO implements Serializable {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ReqPublishingReconnectBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 接続先監視SVのIPアドレスです。
     */
    private String reconnectTarget;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public ReqPublishingReconnectBO() {
    }

    /**
     * <p>[概 要] 接続先監視SVのIPアドレスを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 接続先監視SVのIPアドレス
     */
    public String getReconnectTarget() {
        return this.reconnectTarget;
    }

    /**
     * <p>[概 要] 接続先監視SVのIPアドレスを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newReconnectTarget 接続先監視SVのIPアドレス
     */
    public void setReconnectTarget(String newReconnectTarget) {
        this.reconnectTarget = newReconnectTarget;
    }

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();
        sb.append("reconnectTarget = ");
        sb.append(this.reconnectTarget);
        return new String(sb);

    }

}

/*
 * $Log: ReqPublishingReconnectBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
