package jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.rgltmsgmkng;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;
import java.math.BigDecimal;

/**
 * <p>[概 要] 情報転送装置ＲＥ種別のビジネスオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[環 境] 2006/10/06 CWK2-0085 MA 対応により追加。</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/10/06 鈴木 加奈 初版
 */
public final class EXferSbtCdBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EXferSbtCdBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     *  ＲＥ種別ＣＤです。
     */
    private BigDecimal resbtCd;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public EXferSbtCdBO() {
    }

    /**
     * <p>[概 要] ＲＥ種別ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newResbtCd ＲＥ種別ＣＤ
     */
    public void setResbtCd(BigDecimal newResbtCd) {
        this.resbtCd = newResbtCd;
    }

    /**
     * <p>[概 要] ＲＥ種別ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ＲＥ種別ＣＤ
     */
    public BigDecimal getResbtCd() {
        return this.resbtCd;
    }

    /**
     * <p>[概 要] 保持情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 保持情報
     */
    public String toString() {

        StringBuffer sb = new StringBuffer("");
        sb.append("resbtCd = ");
        sb.append(resbtCd);

        return sb.toString();
    }
}

/*
 * $Log: EXferSbtCdBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

