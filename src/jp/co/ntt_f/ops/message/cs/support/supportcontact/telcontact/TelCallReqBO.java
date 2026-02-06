package jp.co.ntt_f.ops.message.cs.support.supportcontact.telcontact;

import java.util.ArrayList;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.message.cs.support.common.AbstractSupportRequestMsgBO;

/**
 * <p>[概 要] 電話送信時のリクエストBOです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 田尻 秀信
 */
public class TelCallReqBO extends AbstractSupportRequestMsgBO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TelCallReqBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * メッセージIDです。
     */
    public static final String MESSAGE_ID = "BF2105";

    /**
     * 連絡元電話番号です。
     */
    private String jikkouTel;

    /**
     * 連絡先電話番号です。
     */
    private ArrayList renrakuTel;

    /**
     * <p>[概 要] コピーコンストラクタです。電文共通項目のみコピーします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param requestMessage  コピーの基になるメッセージ
     */
    public TelCallReqBO(AbstractCsMessage requestMessage) {
        super(requestMessage);
        setMessageId(MESSAGE_ID);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public TelCallReqBO() {
        super();
        setMessageId(MESSAGE_ID);
    }

    /**
     * <p>[概 要] 連絡元電話番号を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 連絡元電話番号
     */
    public String getJikkouTel() {
        return jikkouTel;
    }

    /**
     * <p>[概 要] 連絡元電話番号を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newJikkouTel 連絡元電話番号
     */
    public void setJikkouTel(String newJikkouTel) {
        jikkouTel = newJikkouTel;
    }

    /**
     * <p>[概 要] 連絡先電話番号を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 連絡先電話番号
     */
    public ArrayList getRenrakuTel() {
        return renrakuTel;
    }

    /**
     * <p>[概 要] 連絡先電話番号を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRenrakuTel 連絡先電話番号
     */
    public void setRenrakuTel(ArrayList newRenrakuTel) {
        renrakuTel = newRenrakuTel;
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
        sb.append(", jikkouTel = ");
        sb.append(jikkouTel);
        sb.append(", renrakuTel = ");
        sb.append(renrakuTel);

        return sb.toString();
    }
}

/*
 * $Log: TelCallReqBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
