package jp.co.ntt_f.ops.mediation.common.bizcomponent.retry;

import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.message.timer.AbstractTimeoutMessage;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;

/**
 * <p>[概 要] リトライタイムアウト通知電文です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 藤本 薫
 */
public final class RetryTimeoutNoticeBO extends AbstractTimeoutMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RetryTimeoutNoticeBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * BusinessComponentContextに設定する時のキー名です。
     */
    public static final String PARAM_KEY = "RETRYTIMEOUTNOTICEBO_PARAM_KEY";

    /**
     * 業務コード値です。
     */
    private String oprtCd;

    /**
     * センタ接続装置IDです。
     */
    private String centerDivId;

    /**
     * 情報転送装置IDです。
     */
    private String xferId;

    /**
     * RE･UA番号です。
     */
    private int reUaNo = NullValueConstants.INT_NULL;

    /**
     * チャネル番号です。
     */
    private int chNo = NullValueConstants.INT_NULL;

    /**
     * 処理番号です。
     */
    private String shoriNo;

    /**
     * テキスト管理番号です。
     */
    private int textNo = NullValueConstants.INT_NULL;

    /**
     * タスクIDです。
     */
    private String taskId;

    /**
     * タイムアウトで起動するビジネスコンポーネントです。
     */
    private IBusinessComponent timeoutBC;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public RetryTimeoutNoticeBO() {
    }

    /**
     * <p>[概 要] 業務コード値を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 業務コード値
     */
    public String getOprtCd() {
        return oprtCd;
    }

    /**
     * <p>[概 要] 業務コード値を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOprtCd 業務コード値
     */
    public void setOprtCd(String newOprtCd) {
        oprtCd = newOprtCd;
    }

    /**
     * <p>[概 要] センタ接続装置IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return センタ接続装置ID
     */
    public String getCenterDivId() {
        return centerDivId;
    }

    /**
     * <p>[概 要] センタ接続装置IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCenterDivId センタ接続装置ID
     */
    public void setCenterDivId(String newCenterDivId) {
        centerDivId = newCenterDivId;
    }

    /**
     * <p>[概 要] 情報転送装置IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 情報転送装置ID
     */
    public String getXferId() {
        return xferId;
    }

    /**
     * <p>[概 要] 情報転送装置IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newXferId 情報転送装置ID
     */
    public void setXferId(String newXferId) {
        xferId = newXferId;
    }

    /**
     * <p>[概 要] RE･UA番号を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return RE･UA番号
     */
    public int getReUaNo() {
        return reUaNo;
    }

    /**
     * <p>[概 要] RE･UA番号を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newReUaNo RE･UA番号
     */
    public void setReUaNo(int newReUaNo) {
        reUaNo = newReUaNo;
    }

    /**
     * <p>[概 要] チャネル番号を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return チャネル番号
     */
    public int getChNo() {
        return chNo;
    }

    /**
     * <p>[概 要] チャネル番号を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newChNo チャネル番号
     */
    public void setChNo(int newChNo) {
        chNo = newChNo;
    }

    /**
     * <p>[概 要] 処理番号を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 処理番号
     */
    public String getShoriNo() {
        return shoriNo;
    }

    /**
     * <p>[概 要] 処理番号を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newShoriNo 処理番号
     */
    public void setShoriNo(String newShoriNo) {
        shoriNo = newShoriNo;
    }

    /**
     * <p>[概 要] テキスト管理番号を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return テキスト管理番号
     */
    public int getTextNo() {
        return textNo;
    }

    /**
     * <p>[概 要] テキスト管理番号を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTextNo テキスト管理番号
     */
    public void setTextNo(int newTextNo) {
        textNo = newTextNo;
    }

    /**
     * <p>[概 要] タスクIDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return タスクID
     */
    public String getTaskId() {
        return taskId;
    }

    /**
     * <p>[概 要] タスクIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaskId タスクID
     */
    public void setTaskId(String newTaskId) {
        taskId = newTaskId;
    }

    /**
     * <p>[概 要] タイムアウトで起動するビジネスコンポーネントを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return タイムアウトで起動するビジネスコンポーネント
     */
    public IBusinessComponent getTimeoutBC() {
        return timeoutBC;
    }

    /**
     * <p>[概 要] タイムアウトで起動するビジネスコンポーネントを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTimeoutBC タイムアウトで起動するビジネスコンポーネント
     */
    public void setTimeoutBC(IBusinessComponent newTimeoutBC) {
        timeoutBC = newTimeoutBC;
    }

    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append(super.toString());
        sb.append(", oprtCd = ");
        sb.append(oprtCd);
        sb.append(", centerDivId = ");
        sb.append(centerDivId);
        sb.append(", xferId = ");
        sb.append(xferId);
        sb.append(", reUaNo = ");
        sb.append(reUaNo);
        sb.append(", chNo = ");
        sb.append(chNo);
        sb.append(", shoriNo = ");
        sb.append(shoriNo);
        sb.append(", textNo = ");
        sb.append(textNo);
        sb.append(", taskId = ");
        sb.append(taskId);
        sb.append(", timeoutBC = ");
        sb.append(timeoutBC);

        return sb.toString();

    }

}

/*
 * $Log: RetryTimeoutNoticeBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
