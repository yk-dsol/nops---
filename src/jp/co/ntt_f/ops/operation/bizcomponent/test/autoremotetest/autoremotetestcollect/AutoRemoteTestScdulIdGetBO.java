package jp.co.ntt_f.ops.operation.bizcomponent.test.autoremotetest.autoremotetestcollect;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 自動遠隔試験スケジュール ID 取得格納クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 長野 初美
 */
final class AutoRemoteTestScdulIdGetBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AutoRemoteTestScdulIdGetBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 情報転送装置 ID です。
     */
    private String xferId;

    /**
     * シリアルチャネル番号です。
     */
    private int serialChNo = NullValueConstants.INT_NULL;

    /**
     * 現用フラグです。
     */
    private int genyouFlg = NullValueConstants.INT_NULL;

    /**
     * 試験状態 CD です。
     */
    private int sknjisCd = NullValueConstants.INT_NULL;

    /**
     * 自動遠隔試験スケジュール ID です。
     */
    private String autoRemId;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public AutoRemoteTestScdulIdGetBO() {
    }

    /**
     * <p>[概 要] 情報転送装置 ID を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 情報転送装置 ID
     */
    public String getXferId() {
        return xferId;
    }

    /**
     * <p>[概 要] 情報転送装置 ID を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newXferId 情報転送装置 ID
     */
    public void setXferId(String newXferId) {
        xferId = newXferId;
    }

    /**
     * <p>[概 要] シリアルチャネル番号を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return シリアルチャネル番号
     */
    public int getSerialChNo() {
        return serialChNo;
    }

    /**
     * <p>[概 要] シリアルチャネル番号を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newChNo シリアルチャネル番号
     */
    public void setSerialChNo(int newChNo) {
        serialChNo = newChNo;
    }

    /**
     * <p>[概 要] 現用フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 現用フラグ
     */
    public int getGenyouFlg() {
        return genyouFlg;
    }

    /**
     * <p>[概 要] 現用フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGenyouFlg 現用フラグ
     */
    public void setGenyouFlg(int newGenyouFlg) {
        genyouFlg = newGenyouFlg;
    }

    /**
     * <p>[概 要] 試験状態 CD を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 試験状態 CD
     */
    public int getSknjisCd() {
        return sknjisCd;
    }

    /**
     * <p>[概 要] 試験状態 CD を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSknjisCd 試験状態 CD
     */
    public void setSknjisCd(int newSknjisCd) {
        sknjisCd = newSknjisCd;
    }

    /**
     * <p>[概 要] 自動遠隔試験スケジュール ID を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 自動遠隔試験スケジュール ID
     */
    public String getAutoRemId() {
        return autoRemId;
    }

    /**
     * <p>[概 要] 自動遠隔試験スケジュール ID を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAutoRemId 自動遠隔試験スケジュール ID
     */
    public void setAutoRemId(String newAutoRemId) {
        autoRemId = newAutoRemId;
    }

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();
        sb.append("xferId = ");
        sb.append(xferId);
        sb.append(", serialChNo = ");
        sb.append(serialChNo);
        sb.append(", genyouFlg = ");
        sb.append(genyouFlg);
        sb.append(", sknjisCd = ");
        sb.append(sknjisCd);
        sb.append(", autoRemId = ");
        sb.append(autoRemId);

        return sb.toString();

    }
}

/*
 * $Log: AutoRemoteTestScdulIdGetBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
