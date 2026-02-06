package jp.co.ntt_f.ops.base.services.rmi.switchback;

import java.io.Serializable;

/**
 * <p>[概 要] サーバ切戻の要求電文です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 上田 友彦
 */
public class ReqSwitchbackBO implements Serializable {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ReqSwitchbackBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 切戻対象サーバです。
     */
    private String switchBackTarget;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public ReqSwitchbackBO() {
    }

    /**
     * <p>[概 要] 切戻対象サーバを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 切戻対象サーバ
     */
    public String getSwitchBackTarget() {
        return this.switchBackTarget;
    }

    /**
     * <p>[概 要] 切戻対象サーバを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSwitchBackTarget 切戻対象サーバ
     */
    public void setSwitchBackTarget(String newSwitchBackTarget) {
        this.switchBackTarget = newSwitchBackTarget;
    }

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();
        sb.append("switchBackTarget = ");
        sb.append(this.switchBackTarget);
        return new String(sb);

    }

}

/*
 * $Log: ReqSwitchbackBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
