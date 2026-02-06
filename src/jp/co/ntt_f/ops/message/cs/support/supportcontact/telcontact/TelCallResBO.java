package jp.co.ntt_f.ops.message.cs.support.supportcontact.telcontact;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;

/**
 * <p>[概 要] 電話発信応答オブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 田尻 秀信
 */
public class TelCallResBO extends AbstractCsMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TelCallResBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * CTIからの応答結果－正常－メッセージＩＤです。
     */
    public static final String CTI_SUCCESS_MESSAGE = "CF26031";

    /**
     * CTIからの応答結果－話中－メッセージＩＤです。
     */
    public static final String CTI_TALK_MESSAGE = "CF26032";

    /**
     * CTIからの応答結果－番号なし－メッセージＩＤです。
     */
    public static final String CTI_NOTELNUMBER_MESSAGE = "CF26033";

    /**
     * CTIからの応答結果－呼出タイムアウト－メッセージＩＤです。
     */
    public static final String CTI_CALLTIMEOUT_MESSAGE = "CF26034";

    /**
     * CTIからの応答結果－呼出その他エラー－メッセージＩＤです。
     */
    public static final String CTI_CALLERRER_MESSAGE = "CF26035";

    /**
     * CTIからの応答結果－発呼元ビジー－メッセージＩＤです。
     */
    public static final String CTI_ORIGINCALLBUSSY_MESSAGE = "CF26036";

    /**
     * CTIからの応答結果－発呼元タイムアウト－メッセージＩＤです。
     */
    public static final String CTI_ORIGINCALLTIMEOUT_MESSAGE = "CF26037";

    /**
     * CTIからの応答結果－発呼キャンセル－メッセージＩＤです。
     */
    public static final String CTI_CANCEL_MESSAGE = "CF26038";

    /**
     * CTIからの応答結果－パラメータ不正－メッセージＩＤです。
     */
    public static final String CTI_BADPARMETER_MESSAGE = "CF26039";

    /**
     * CTIからの応答結果－内部処理NG－メッセージＩＤです。
     */
    public static final String CTI_DISPOSENG_MESSAGE = "CF26040";

    /**
     * CTIからの応答結果コード－正常－です。
     */
    public static final int CTI_SUCCESS_CODE = 0;

    /**
     * CTIからの応答結果コード－話中－です。
     */
    public static final int CTI_TALK_CODE = 1;

    /**
     * CTIからの応答結果コード－番号なし－です。
     */
    public static final int CTI_NOTELNUMBER_CODE = 2;

    /**
     * CTIからの応答結果コード－呼出タイムアウト－です。
     */
    public static final int CTI_CALLTIMEOUT_CODE = 3;

    /**
     * CTIからの応答結果コード－呼出その他エラー－です。
     */
    public static final int CTI_CALLERRER_CODE = 4;

    /**
     * CTIからの応答結果コード－発呼元ビジー－です。
     */
    public static final int CTI_ORIGINCALLBUSSY_CODE = 5;

    /**
     * CTIからの応答結果コード－発呼元タイムアウト－です。
     */
    public static final int CTI_ORIGINCALLTIMEOUT_CODE = 6;

    /**
     * CTIからの応答結果コード－発呼キャンセル－です。
     */
    public static final int CTI_CANCEL_CODE = 7;

    /**
     * CTIからの応答結果コード－パラメータ不正－です。
     */
    public static final int CTI_BADPARMETER_CODE = 8;

    /**
     * CTIからの応答結果コード－内部処理NG－です。
     */
    public static final int CTI_DISPOSENG_CODE = 9;

    /**
     * 接続先電話番号です。
     */
    private String setsuzokuTel = null;

    /**
     * 連絡結果です。
     */
    private int renrakuKekka = NullValueConstants.INT_NULL;

    /**
     * NG要因です。
     */
    private String ngYouinCd = null;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public TelCallResBO() {
        super();
    }

    /**
     * <p>[概 要] コピーコンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param requestMessage 対象の電文
     */
    public TelCallResBO(AbstractCsMessage requestMessage) {
        super(requestMessage);
    }

    /**
     * <p>[概 要] 接続先電話番号を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 接続先電話番号
     */
    public String getSetsuzokuTel() {
        return setsuzokuTel;
    }

    /**
     * <p>[概 要] 接続先電話番号を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSetsuzokuTel 接続先電話番号
     */
    public void setSetsuzokuTel(String newSetsuzokuTel) {
        setsuzokuTel = newSetsuzokuTel;
    }

    /**
     * <p>[概 要] 連絡結果を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRenrakuKekka 連絡結果
     */
    public void setRenrakuKekka(int newRenrakuKekka) {
        renrakuKekka = newRenrakuKekka;
    }

    /**
     * <p>[概 要] 連絡結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 連絡結果
     */
    public int getRenrakuKekka() {
        return renrakuKekka;
    }

    /**
     * <p>[概 要] NG要因を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return NG要因
     */
    public String getNgYouinCd() {
        return ngYouinCd;
    }

    /**
     * <p>[概 要] NG要因を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newNgYouinCd NG要因
     */
    public void setNgYouinCd(String newNgYouinCd) {
        ngYouinCd = newNgYouinCd;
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
        sb.append(", setsuzokuTel = ");
        sb.append(setsuzokuTel);
        sb.append(", renrakuKekka = ");
        sb.append(renrakuKekka);
        sb.append(", ngYouinCd = ");
        sb.append(ngYouinCd);

        return sb.toString();
    }
}

/*
 * $Log: TelCallResBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
