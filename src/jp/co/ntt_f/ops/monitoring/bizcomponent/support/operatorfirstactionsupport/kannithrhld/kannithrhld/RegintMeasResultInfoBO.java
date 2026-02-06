package jp.co.ntt_f.ops.monitoring.bizcomponent.support.operatorfirstactionsupport.kannithrhld.kannithrhld;

import java.math.BigDecimal;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 定間隔計測情報検索の検索結果データビジネスオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/12/25 v3_2-35 新規</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/12/25 米谷 幸城 初版
 */
final class RegintMeasResultInfoBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RegintMeasResultInfoBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 計測値です。
     */
    private BigDecimal keisoku = null;

    /**
     * 計測値エラーＣＤです。
     */
    private int keisokuErrCd = NullValueConstants.INT_NULL;

    /**
     * <p>[概 要] 計測値を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return keisoku 計測値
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
        this.keisoku = newKeisoku;
    }

    /**
     * <p>[概 要] 計測値エラーＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return keisokuErrCd 計測値エラーＣＤ
     */
    public int getKeisokuErrCd() {
        return keisokuErrCd;
    }

    /**
     * <p>[概 要] 計測値エラーＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisokuErrCd 計測値エラーＣＤ
     */
    public void setKeisokuErrCd(int newKeisokuErrCd) {
        this.keisokuErrCd = newKeisokuErrCd;
    }

    /**
     * <p>[概 要] 保持情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 保持情報
     */
    public String toString() {

        StringBuffer sb = new StringBuffer("");
        sb.append("keisoku = [");
        sb.append(keisoku);
        sb.append("],");
        sb.append("keisokuErrCd = [");
        sb.append(keisokuErrCd);
        sb.append("]");
        return sb.toString();
    }
}

/*
 * $Log: RegintMeasResultInfoBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
