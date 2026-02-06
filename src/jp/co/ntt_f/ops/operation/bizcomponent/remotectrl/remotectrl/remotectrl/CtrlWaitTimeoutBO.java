package jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrl.remotectrl;

import jp.co.ntt_f.ops.base.message.timer.AbstractTimeoutMessage;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;

/**
 * <p>[概 要] 制御待ちタイムアウト通知電文です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/5/18 CWK2-0083 SP 対応により追加。</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 野崎 啓史
 */

public final class CtrlWaitTimeoutBO extends AbstractTimeoutMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CtrlWaitTimeoutBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * BusinessComponentContextに設定する時のキー名です。
     */
    public static final String PARAM_KEY = "CTRLWAITTIMEOUTBO_PARAM_KEY";

    /**
     * 制御依頼グループIDです。
     */
    private long seigyoGid = NullValueConstants.LONG_NULL;

    /**
     * 個人ユーザＩＤです。
     */
    private String personalUserId;

    /**
     * 遠隔制御待ち合わせ間隔です。
     */
    private int actInterval = NullValueConstants.INT_NULL;

    /**
     * <p>[概 要] 制御依頼グループIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSeigyoGid 制御依頼グループID
     */
    public void setSeigyoGid(long newSeigyoGid) {

        seigyoGid = newSeigyoGid;
    }

    /**
     * <p>[概 要] 制御依頼グループIDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 制御依頼グループID
     */
    public long getSeigyoGid() {

        return seigyoGid;
    }

    /**
     * <p>[概 要] 個人ユーザＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 個人ユーザＩＤ
     */
    public String getPersonalUserId() {
        return personalUserId;
    }

    /**
     * <p>[概 要] 個人ユーザＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newPersonalUserId ユーザID
     */
    public void setPersonalUserId(String newPersonalUserId) {
        personalUserId = newPersonalUserId;
    }

    /**
     * <p>[概 要] 遠隔制御待ち合わせ間隔を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return actInterval 遠隔制御待ち合わせ間隔
     */
    public int getActInterval() {
        return actInterval;
    }

    /**
     * <p>[概 要] 遠隔制御待ち合わせ間隔を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newActInterval 遠隔制御待ち合わせ間隔
     */
    public void setActInterval(int newActInterval) {
        actInterval = newActInterval;
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public CtrlWaitTimeoutBO() {
        super();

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
        sb.append(", seigyoGid = ");
        sb.append(seigyoGid);
        sb.append(", personalUserId = ");
        sb.append(personalUserId);
        sb.append(", actInterval = ");
        sb.append(actInterval);
        return sb.toString();
    }
}
/*
 * $Log: CtrlWaitTimeoutBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */