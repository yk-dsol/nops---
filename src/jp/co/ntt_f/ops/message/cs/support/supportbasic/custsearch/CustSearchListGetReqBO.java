package jp.co.ntt_f.ops.message.cs.support.supportbasic.custsearch;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.message.cs.support.common.AbstractSupportRequestMsgBO;

/**
 * <p>[概 要] お客様検索の検索用レスポンスBOです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 土屋 淳
 */
public class CustSearchListGetReqBO extends AbstractSupportRequestMsgBO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CustSearchListGetReqBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * メッセージIDです。
     */
    public static final String MESSAGE_ID = "BF0700";

    /**
     * 顧客区分です。
     */
    private int kokyakuKbn = NullValueConstants.INT_NULL;

    /**
     * お客様情報です。
     */
    private String customerNm;

    /**
     * 電話番号です。
     */
    private String telno;

    /**
     * <p>[概 要] コピーコンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param requestMessage 対象の電文
     */
    public CustSearchListGetReqBO(AbstractCsMessage requestMessage) {
        super(requestMessage);
        setMessageId(MESSAGE_ID);
    }

    /**
     * <p>[概 要] コピーコンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public CustSearchListGetReqBO() {
        super();
        setMessageId(MESSAGE_ID);
    }

    /**
     * <p>[概 要] 顧客区分を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 顧客区分
     */
    public int getKokyakuKbn() {
        return kokyakuKbn;
    }

    /**
     * <p>[概 要] 顧客区分を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKokyakuKbn 顧客区分
     */
    public void setKokyakuKbn(int newKokyakuKbn) {
        kokyakuKbn = newKokyakuKbn;
    }

    /**
     * <p>[概 要] お客様情報を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return お客様情報
     */
    public String getCustomerNm() {
        return customerNm;
    }

    /**
     * <p>[概 要] お客様情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCustomerNm お客様情報
     */
    public void setCustomerNm(String newCustomerNm) {
        customerNm = newCustomerNm;
    }

    /**
     * <p>[概 要] 電話番号を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 電話番号
     */
    public String getTelno() {
        return telno;
    }

    /**
     * <p>[概 要] 電話番号を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTelno 電話番号
     */
    public void setTelno(String newTelno) {
        telno = newTelno;
    }

}

/*
 * $Log: CustSearchListGetReqBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
