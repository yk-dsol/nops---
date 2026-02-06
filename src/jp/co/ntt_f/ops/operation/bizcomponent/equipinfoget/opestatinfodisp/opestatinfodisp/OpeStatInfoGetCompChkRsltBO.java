package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.opestatinfodisp.opestatinfodisp;

import java.sql.Timestamp;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 運転状態情報取得完了チェック結果格納クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鎌田 佳代子
 */
public class OpeStatInfoGetCompChkRsltBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: OpeStatInfoGetCompChkRsltBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 時計情報です。
     */
    private Timestamp time;

    /**
     * エラーＣＤです。
     */
    private String errorCd = null;

    /**
     * メッセージ内容です。
     */
    private String messageNyu = null;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public OpeStatInfoGetCompChkRsltBO() {

    }


    /**
     * <p>[概 要] 時計情報を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 時計情報
     */
    public Timestamp getTime() {

        return time;
    }


    /**
     * <p>[概 要] 時計情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTime 時計情報
     */
    public void setTime(Timestamp newTime) {

        time = newTime;
    }


    /**
     * <p>[概 要] エラーＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return エラーＣＤ
     */
    public String getErrorCd() {

        return errorCd;
    }


    /**
     * <p>[概 要] エラーＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newErrorCd エラーＣＤ
     */
    public void setErrorCd(String newErrorCd) {

        errorCd = newErrorCd;
    }


    /**
     * <p>[概 要] メッセージ内容を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return メッセージ内容
     */
    public String getMessageNyu() {

        return messageNyu;
    }


    /**
     * <p>[概 要] メッセージ内容を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMessageNyu メッセージ内容
     */
    public void setMessageNyu(String newMessageNyu) {

        messageNyu = newMessageNyu;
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
        // 時計情報
        sb.append("time = ");
        sb.append(time);
        // エラーＣＤ
        sb.append(", errorCd = ");
        sb.append(errorCd);
        // エラー内容
        sb.append(", messageNyu = ");
        sb.append(messageNyu);

        return new String(sb);
    }

}

/*
 * $Log: OpeStatInfoGetCompChkRsltBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

