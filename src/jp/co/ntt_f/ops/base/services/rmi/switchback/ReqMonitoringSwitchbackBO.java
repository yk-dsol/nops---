package jp.co.ntt_f.ops.base.services.rmi.switchback;

import java.io.Serializable;

/**
 * <p>[概 要] 監視サーバ切戻の要求電文です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 上田 友彦
 */
public class ReqMonitoringSwitchbackBO implements Serializable {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ReqMonitoringSwitchbackBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * グループリーダフラグです。
     */
    private boolean groupLeaderFlag = false;

    /**
     * 切戻対象サーバです。
     */
    private String switchBackTarget;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public ReqMonitoringSwitchbackBO() {
    }

    /**
     * <p>[概 要] グループリーダフラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return グループリーダフラグ
     */
    public boolean isGroupLeaderFlag() {
        return groupLeaderFlag;
    }

    /**
     * <p>[概 要] グループリーダフラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGroupLeaderFlag グループリーダフラグ
     */
    public void setGroupLeaderFlag(boolean newGroupLeaderFlag) {
        this.groupLeaderFlag = newGroupLeaderFlag;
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
        sb.append("groupＬeaderFlag = ");
        sb.append(this.groupLeaderFlag);
        sb.append(", switchBackTarget = ");
        sb.append(this.switchBackTarget);
        return new String(sb);

    }

}

/*
 * $Log: ReqMonitoringSwitchbackBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
