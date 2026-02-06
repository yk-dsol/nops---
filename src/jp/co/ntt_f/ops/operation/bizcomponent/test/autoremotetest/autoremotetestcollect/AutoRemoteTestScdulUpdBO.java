package jp.co.ntt_f.ops.operation.bizcomponent.test.autoremotetest.autoremotetestcollect;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 自動遠隔試験スケジュール更新格納クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 長野 初美
 */
final class AutoRemoteTestScdulUpdBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AutoRemoteTestScdulUpdBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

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
     * 更新前試験状態 CD です。
     */
    private int updPrevSknjisCd = NullValueConstants.INT_NULL;

    /**
     * 更新後試験状態 CD です。
     */
    private int updAftrSknjisCd = NullValueConstants.INT_NULL;

    /**
     * エラー CD です。
     */
    private String errorCd;

    /**
     * レコード更新者です。
     */
    private String recUpdateId;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public AutoRemoteTestScdulUpdBO() {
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
     * @param newSerialChNo シリアルチャネル番号
     */
    public void setSerialChNo(int newSerialChNo) {
        serialChNo = newSerialChNo;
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
     * <p>[概 要] 更新前試験状態 CD を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 更新前試験状態 CD
     */
    public int getUpdPrevSknjisCd() {
        return updPrevSknjisCd;
    }

    /**
     * <p>[概 要] 更新前試験状態 CD を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUpdPrevsknjisCd 更新前試験状態 CD
     */
    public void setUpdPrevSknjisCd(int newUpdPrevsknjisCd) {
        updPrevSknjisCd = newUpdPrevsknjisCd;
    }

    /**
     * <p>[概 要] 更新後試験状態 CD を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 更新後試験状態 CD
     */
    public int getUpdAftrSknjisCd() {
        return updAftrSknjisCd;
    }

    /**
     * <p>[概 要] 更新後試験状態 CD を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUpdAftrsknjisCd 更新後試験状態 CD
     */
    public void setUpdAftrSknjisCd(int newUpdAftrsknjisCd) {
        updAftrSknjisCd = newUpdAftrsknjisCd;
    }

    /**
     * <p>[概 要] エラー CD を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return エラー CD
     */
    public String getErrorCd() {
        return errorCd;
    }

    /**
     * <p>[概 要] エラー CD を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newErrorCd エラー CD
     */
    public void setErrorCd(String newErrorCd) {
        errorCd = newErrorCd;
    }

    /**
     * <p>[概 要] レコード更新者を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return レコード更新者
     */
    public String getRecUpdateId() {
        return recUpdateId;
    }

    /**
     * <p>[概 要] レコード更新者を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRecUpdateId レコード更新者
     */
    public void setRecUpdateId(String newRecUpdateId) {
        recUpdateId = newRecUpdateId;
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
        sb.append(", updPrevSknjisCd = ");
        sb.append(updPrevSknjisCd);
        sb.append(", updAftrSknjisCd = ");
        sb.append(updAftrSknjisCd);
        sb.append(", errorCd = ");
        sb.append(errorCd);
        sb.append(", recUpdateId = ");
        sb.append(recUpdateId);

        return sb.toString();

    }
}

/*
 * $Log: AutoRemoteTestScdulUpdBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
