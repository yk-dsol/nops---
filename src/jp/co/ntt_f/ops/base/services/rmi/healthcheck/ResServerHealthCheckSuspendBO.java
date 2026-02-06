package jp.co.ntt_f.ops.base.services.rmi.healthcheck;

import java.io.Serializable;

/**
 * <p>[概 要] サーバ間ヘルスチェック中断応答電文です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 上田 友彦
 */
public final class ResServerHealthCheckSuspendBO implements Serializable {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ResServerHealthCheckSuspendBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ステータスです。
     */
    private String status;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public ResServerHealthCheckSuspendBO() {
    }

    /**
     * <p>[概 要] ステータスを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ステータス
     */
    public String getStatus() {
        return this.status;
    }

    /**
     * <p>[概 要] ステータスを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newStatus ステータス
     */
    public void setStatus(String newStatus) {
        this.status = newStatus;
    }

    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();
        sb.append("status = ");
        sb.append(this.status);
        return new String(sb);

    }

}

/*
 * $Log: ResServerHealthCheckSuspendBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
