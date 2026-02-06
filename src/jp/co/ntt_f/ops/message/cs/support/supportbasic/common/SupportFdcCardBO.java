package jp.co.ntt_f.ops.message.cs.support.supportbasic.common;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 対応基本故障カード情報BOです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 唐 俊輝
 */
public class SupportFdcCardBO
        implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SupportFdcCardBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 故障カードIDです。
     */
    private long fdcId = NullValueConstants.LONG_NULL;

    /**
     * 対応基本IDです。
     */
    private long taiouId = NullValueConstants.LONG_NULL;

    /**
     * カード番号です。
     */
    private String cardNo;

    /**
     * SOPHIA故障カードIDです。
     */
    private String sophiaCardNo;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SupportFdcCardBO() {
        super();
    }

    /**
     * <p>[概 要] 故障カードIDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 故障カードID
     */
    public long getFdcId() {
        return fdcId;
    }

    /**
     * <p>[概 要] 故障カードIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFdcId 故障カードID
     */
    public void setFdcId(long newFdcId) {
        fdcId = newFdcId;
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
     * <p>[概 要] カード番号を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return カード番号
     */
    public String getCardNo() {
        return cardNo;
    }

    /**
     * <p>[概 要] カード番号を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCardNo カード番号
     */
    public void setCardNo(String newCardNo) {
        cardNo = newCardNo;
    }

    /**
     * <p>[概 要] SOPHIA故障カードIDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return SOPHIA故障カードID
     */
    public String getSophiaCardNo() {
        return sophiaCardNo;
    }

    /**
     * <p>[概 要] SOPHIA故障カードIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSophiaCardNo SOPHIA故障カードID
     */
    public void setSophiaCardNo(String newSophiaCardNo) {
        sophiaCardNo = newSophiaCardNo;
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
        sb.append(", fdcId = ");
        sb.append(fdcId);
        sb.append(", taiouId = ");
        sb.append(taiouId);
        sb.append(", cardNo = ");
        sb.append(cardNo);
        sb.append(", sophiaCardNo = ");
        sb.append(sophiaCardNo);

        return sb.toString();
    }
}

/*
 * $Log: SupportFdcCardBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
