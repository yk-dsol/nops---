package jp.co.ntt_f.ops.message.cs.support.supportbasic.common;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] メーカ公開情報ＢＯです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 宋 万発
 */
public class SupportMakerOpenBO
        implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SupportMakerOpenBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * メーカ公開IDです。
     */
    private long makerId = NullValueConstants.LONG_NULL;

    /**
     * 対応基本IDです。
     */
    private long taiouId = NullValueConstants.LONG_NULL;

    /**
     * メーカ名CDです。
     */
    private int makerCd = NullValueConstants.INT_NULL;

    /**
     * メーカ名称です。
     */
    private String makerNm;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SupportMakerOpenBO() {
        super();
    }

    /**
     * <p>[概 要] メーカ公開IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return メーカ公開ID
     */
    public long getMakerId() {
        return makerId;
    }

    /**
     * <p>[概 要] メーカ公開IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMakerId メーカ公開ID
     */
    public void setMakerId(long newMakerId) {
        makerId = newMakerId;
    }

    /**
     * <p>[概 要] 対応基本IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応基本ID
     */
    public long getTaiouId() {
        return taiouId;
    }

    /**
     * <p>[概 要] 対応基本IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaiouId 対応基本ID
     */
    public void setTaiouId(long newTaiouId) {
        taiouId = newTaiouId;
    }

    /**
     * <p>[概 要] メーカ名CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return メーカ名CD
     */
    public int getMakerCd() {
        return makerCd;
    }

    /**
     * <p>[概 要] メーカ名CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMakerCd メーカ名CD
     */
    public void setMakerCd(int newMakerCd) {
        makerCd = newMakerCd;
    }

    /**
     * <p>[概 要] メーカ名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return メーカ名称
     */
    public String getMakerNm() {
        return makerNm;
    }

    /**
     * <p>[概 要] メーカ名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMakerNm メーカ名称
     */
    public void setMakerNm(String newMakerNm) {
        makerNm = newMakerNm;
    }


    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();
        sb.append(super.toString());
        sb.append(", makerId = ");
        sb.append(makerId);
        sb.append(", taiouId = ");
        sb.append(taiouId);
        sb.append(", makerCd = ");
        sb.append(makerCd);
        sb.append(", makerNm = ");
        sb.append(makerNm);

        return sb.toString();
    }
}

/*
 * $Log: SupportMakerOpenBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
