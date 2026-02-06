package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.synchroctrl.synchroctrl;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 業務規制状態を判定するビジネスオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 中村 哲也
 */
public final class RegulationStateJudgeBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RegulationStateJudgeBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * コンテキストから受信電文を取得するKEYです。
     */
    public static final String PARAM_KEY = "REGULATION_STATEJUDGE_KEY";

    /**
     * 情報転送装置IDです。
     */
    private String xferId;

    /**
     * 業務規制状態です。
     */
    private int gyoKiseiSts;

    /**
     * 電文破棄判定フラグです。
     */
    private boolean annulmentFlg = false;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public RegulationStateJudgeBO() {
        super();
    }

    /**
     * <p>[概 要] 電文破棄対象を判定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 電文破棄対象判定結果
     */
    public boolean isAnnulment() {
        return this.annulmentFlg;
    }

    /**
     * <p>[概 要] 電文破棄対象判定結果を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAnnulmentFlg 電文破棄対象フラグ
     */
    public void setAnnulment(boolean newAnnulmentFlg) {
        this.annulmentFlg = newAnnulmentFlg;
    }

    /**
     * <p>[概 要] 情報転送装置IDを取得します。</p>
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
        this.xferId = newXferId;
    }

    /**
     * <p>[概 要]業務規制状態を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 業務規制状態
     */
    public int getGyoKiseiSts() {
        return gyoKiseiSts;
    }

    /**
     * <p>[概 要]業務規制状態を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGyoKiseiSts 業務規制状態
     */
    public void setGyoKiseiSts(int newGyoKiseiSts) {
        this.gyoKiseiSts = newGyoKiseiSts;
    }

    /**
     * <p>[概 要] 保持情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 保持情報
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append("annulmentFlg = ");
        sb.append(this.annulmentFlg);
        sb.append(", xferId = ");
        sb.append(this.xferId);
        sb.append(", gyoKiseiSts = ");
        sb.append(this.gyoKiseiSts);

        return sb.toString();
    }

}

/*
 * $Log: RegulationStateJudgeBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
