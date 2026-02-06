package jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.regintmeasinfo;

import java.math.BigDecimal;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 定間隔計測値ＳＮＭＰ通信異常回復更新格納クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 長野 初美
 */
final class RegIntMeasValSnmpCommTrblRecovUpdBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RegIntMeasValSnmpCommTrblRecovUpdBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 監視装置 ID です。
     */
    private String sotiId;

    /**
     * 要求種別 CD です。
     */
    private int youkyuSbt = NullValueConstants.INT_NULL;

    /**
     * 計測値です。
     */
    private BigDecimal keisoku;

    /**
     * 更新前計測値エラーコードです。
     */
    private int updPrevKeisokuErrCd = NullValueConstants.INT_NULL;

    /**
     * 更新後計測値エラーコードです。
     */
    private int updAftrkeisokuErrCd = NullValueConstants.INT_NULL;

    /**
     * レコード更新者です。
     */
    private String recUpdateId;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public RegIntMeasValSnmpCommTrblRecovUpdBO() {
    }

    /**
     * <p>[概 要] 監視装置 ID を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置 ID
     */
    public String getSotiId() {
        return sotiId;
    }

    /**
     * <p>[概 要] 監視装置 ID を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotiId 監視装置 ID
     */
    public void setSotiId(String newSotiId) {
        sotiId = newSotiId;
    }

    /**
     * <p>[概 要] 要求種別 CD を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 要求種別 CD
     */
    public int getYoukyuSbt() {
        return youkyuSbt;
    }

    /**
     * <p>[概 要] 要求種別 CD を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newYoukyuSbt 要求種別 CD
     */
    public void setYoukyuSbt(int newYoukyuSbt) {
        youkyuSbt = newYoukyuSbt;
    }

    /**
     * <p>[概 要] 計測値を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測値
     */
    public BigDecimal getKeisoku() {
        return keisoku;
    }

    /**
     * <p>[概 要] 計測値を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisoku 計測値
     */
    public void setKeisoku(BigDecimal newKeisoku) {
        keisoku = newKeisoku;
    }

    /**
     * <p>[概 要] 更新前計測値エラーコードを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 更新前計測値エラーコード
     */
    public int getUpdPrevKeisokuErrCd() {
        return updPrevKeisokuErrCd;
    }

    /**
     * <p>[概 要] 更新前計測値エラーコードを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUpdPrevKeisokuErrCd 更新前計測値エラーコード
     */
    public void setUpdPrevKeisokuErrCd(int newUpdPrevKeisokuErrCd) {
        updPrevKeisokuErrCd = newUpdPrevKeisokuErrCd;
    }

    /**
     * <p>[概 要] 更新後計測値エラーコードを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 更新後計測値エラーコード
     */
    public int getUpdAftrkeisokuErrCd() {
        return updAftrkeisokuErrCd;
    }

    /**
     * <p>[概 要] 更新後計測値エラーコードを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUpdAftrkeisokuErrCd 更新後計測値エラーコード
     */
    public void setUpdAftrkeisokuErrCd(int newUpdAftrkeisokuErrCd) {
        updAftrkeisokuErrCd = newUpdAftrkeisokuErrCd;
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

        sb.append("sotiId = ");
        sb.append(sotiId);
        sb.append(", youkyuSbt = ");
        sb.append(youkyuSbt);
        sb.append(", keisoku = ");
        sb.append(keisoku);
        sb.append(", updPrevKeisokuErrCd = ");
        sb.append(updPrevKeisokuErrCd);
        sb.append(", updAftrkeisokuErrCd = ");
        sb.append(updAftrkeisokuErrCd);
        sb.append(", recUpdateId = ");
        sb.append(recUpdateId);

        return sb.toString();
    }
}

/*
 * $Log: RegIntMeasValSnmpCommTrblRecovUpdBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
