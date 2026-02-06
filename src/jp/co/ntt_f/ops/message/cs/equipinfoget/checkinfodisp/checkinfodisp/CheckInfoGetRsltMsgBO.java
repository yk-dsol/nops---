package jp.co.ntt_f.ops.message.cs.equipinfoget.checkinfodisp.checkinfodisp;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;


/**
 * <p>[概 要] 診断情報取得応答電文です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/01/22 v2_2-22 変更</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆 初版
 * @author 2007/01/22 野崎 啓史 v2_2-22 変更
 */
public final class CheckInfoGetRsltMsgBO extends
                AbstractCheckInfoDispResponseMsgBO {


    /**
     * BusinessComponentContextに設定する時のキー名です。
     */
    public static final String PARAM_KEY = "CHECKINFOGETRSLTMSGBO_PARAM_KEY";

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CheckInfoGetRsltMsgBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    //v2_2-22 追加開始
    /**
     * 処理結果：データ無しです。
     */
    public static final String NO_DATA = "0001";

    /**
     * 診断情報取得で該当データなしの場合のメッセージＩＤです。
     */
    public static final String MESSAGE_ID_CZ00014 = "CZ00014";

    /**
     * お客様端末監視対象装置チェックの結果件数が 0 の場合のメッセージＩＤです。
     */
    public static final String MESSAGE_ID_CC06001 = "CC06001";

    /**
     * エラーコードです。
     */
    private String errorCd = null;

    /**
     * メッセージ内容です。
     */
    private String messageNyu = null;
    //v2_2-22 追加終了

    //v2_2-22 削除開始
    ///**
    // * 診断情報件数です。
    // */
    //private int checkInfoNum = NullValueConstants.INT_NULL;

    ///**
    // * 診断情報です。
    // */
    //private CheckInfo[] checkInfo;
    //v2_2-22 削除終了

    /**
     * 従属診断情報件数です。
     */
    private int subordntCheckInfoNum = NullValueConstants.INT_NULL;

    /**
     * 従属診断情報です。
     */
    private SubordntCheckInfo[] subordntCheckInfo;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param req 診断情報取得要求電文
     */
    //public CheckInfoGetRsltMsgBO(CheckInfoGetReqMsgBO req) {
    public CheckInfoGetRsltMsgBO(AbstractCheckInfoDispRequestMsgBO req) {

        super(req);
    }


    //v2_2-22 削除開始
    ///**
    // * <p>[概 要] 診断情報を返します。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * @return 診断情報
    // */
    //public CheckInfo[] getCheckInfo() {

    //    return checkInfo;
    //}


    ///**
    // * <p>[概 要] 診断情報を設定します。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * @param newCheckInfo 診断情報
    // */
    //public void setCheckInfo(CheckInfo[] newCheckInfo) {

    //    checkInfo = newCheckInfo;
    //}


    ///**
    // * <p>[概 要] 診断情報件数を取得します。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * @return 診断情報件数
    // */
    //public int getCheckInfoNum() {

    //    return checkInfoNum;
    //}


    ///**
    // * <p>[概 要] 診断情報件数を設定します。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * @param newCheckInfoNum 診断情報件数
    // */
    //public void setCheckInfoNum(int newCheckInfoNum) {

    //    checkInfoNum = newCheckInfoNum;
    //}
    //v2_2-22 削除終了

    /**
     * <p>[概 要] エラーコードを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/01/22 v2_2-22 変更</p>
     * @return エラーコード
     */
    public String getErrorCd() {
        return errorCd;
    }

    /**
     * <p>[概 要] エラーコードを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/01/22 v2_2-22 変更</p>
     * @param newErrorCd エラーコード
     */
    public void setErrorCd(String newErrorCd) {
        errorCd = newErrorCd;
    }

    /**
     * <p>[概 要] メッセージ内容を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/01/22 v2_2-22 変更</p>
     * @return メッセージ内容
     */
    public String getMessageNyu() {
        return messageNyu;
    }

    /**
     * <p>[概 要] メッセージ内容を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/01/22 v2_2-22 変更</p>
     * @param newMessageNyu メッセージ内容
     */
    public void setMessageNyu(String newMessageNyu) {
        messageNyu = newMessageNyu;
    }

    /**
     * <p>[概 要] 従属診断情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 従属診断情報
     */
    public SubordntCheckInfo[] getSubordntCheckInfo() {

        return subordntCheckInfo;
    }


    /**
     * <p>[概 要] 従属診断情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSubordntCheckInfo 従属診断情報
     */
    public void setSubordntCheckInfo(SubordntCheckInfo[] newSubordntCheckInfo) {

        subordntCheckInfo = newSubordntCheckInfo;
    }


    /**
     * <p>[概 要] 従属診断情報件数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 従属診断情報件数
     */
    public int getSubordntCheckInfoNum() {

        return subordntCheckInfoNum;
    }


    /**
     * <p>[概 要] 従属診断情報件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSubordntCheckInfoNum 従属診断情報件数
     */
    public void setSubordntCheckInfoNum(int newSubordntCheckInfoNum) {

        subordntCheckInfoNum = newSubordntCheckInfoNum;
    }

    /**
     * <p>[概 要] 処理結果が該当データ無しでtrueを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/01/22 v2_2-22 変更</p>
     * @return 処理結果
     */
    public boolean isProcessResultNoData() {
        if (getProcessResult().equals(NO_DATA)) {
            return true;
        }
        return false;
    }

    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] "name = value, name = value, ..." の書式で全てのパラメータの内容を
     *            書式編集した文字列を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();
        sb.append(super.toString());

        //v2_2-22 変更開始
        //sb.append(", checkInfoNum = ");
        //sb.append(checkInfoNum);
        //sb.append(arrayToString("checkInfo", checkInfo));
        sb.append(", errorCd = ");
        sb.append(errorCd);
        sb.append(", messageNyu = ");
        sb.append(messageNyu);
        //v2_2-22 変更終了

        sb.append(", subordntCheckInfoNum = ");
        sb.append(subordntCheckInfoNum);

        sb.append(arrayToString("subordntCheckInfo", subordntCheckInfo));

        return sb.toString();
    }
}

/*
 * $Log: CheckInfoGetRsltMsgBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */