package jp.co.ntt_f.ops.monitoring.common.message;

import jp.co.ntt_f.ops.base.message.timer.AbstractTimeoutMessage;

/**
 * <p>[概 要] タイムアウト電文を表現します。</p>
 * <p>[詳 細] 監視タイマ管理機能よりタイマ登録されたタスクの起動時に使用する電文です。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 榎本 只広
 */
public final class TimeoutInfoBO extends AbstractTimeoutMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TimeoutInfoBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 機能ＩＤです。
     */
    private String funcId;

    /**
     * ビルＩＤです。
     */
    private String billId;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public TimeoutInfoBO() {
    }

    /**
     * <p>[概 要] 機能ＩＤを返します。</P>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 機能ＩＤ
     */
    public String getFuncId() {
        return funcId;
    }

    /**
     * <p>[概 要] 機能ＩＤを設定します。</P>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFuncId 機能ＩＤ
     */
    public void setFuncId(String newFuncId) {
        this.funcId = newFuncId;
    }

    /**
     * <p>[概 要] ビルＩＤを返します。</P>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルＩＤ
     */
    public String getBillId() {
        return billId;
    }

    /**
     * <p>[概 要] ビルＩＤを設定します。</P>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillId ビルＩＤ
     */
    public void setBillId(String newBillId) {
        this.billId = newBillId;
    }

    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append(super.toString());
        sb.append(", ");
        sb.append(", funcId = ");
        sb.append(funcId);
        sb.append(", billId = ");
        sb.append(billId);

        return new String(sb);

    }

}

/*
 * $Log: TimeoutInfoBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
