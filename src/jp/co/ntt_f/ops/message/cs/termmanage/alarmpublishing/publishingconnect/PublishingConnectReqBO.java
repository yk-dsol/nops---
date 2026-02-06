package jp.co.ntt_f.ops.message.cs.termmanage.alarmpublishing.publishingconnect;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;

/**
 * <p>[概 要] 配信接続要求電文クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 戸谷 孝太郎
 * @see AbstractCsMessage
 */
public final class PublishingConnectReqBO extends AbstractCsMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: PublishingConnectReqBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 警報電文メッセージIDです。
     */
    public static final String MESSAGE_ID = "AB0025";

    /**
     * ユーザ名称です。
     */
    private String userNm;

    /**
     * ブロック支店CDです。
     */
    private int[] sitenCd;

    /**
     * 県域支店CDです。
     */
    private int[] eigyoCd;

    /**
     * サービスセンタCDです。
     */
    private int[] scCd;

    /**
     * 機能番号です。
     */
    private int[] functionNo;

    /**
     * 全国端末フラグです。
     */
    private boolean wholeCountryFlg;

    /**
     * 再接続フラグです。
     */
    private boolean reconnectFlg;

    /**
     * 参照スキーマ区分です。
     */
    private boolean reverseOpcAccessFlg;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public PublishingConnectReqBO() {
        setMessageId(MESSAGE_ID);
    }


    /**
     * <p>[概 要] ユーザ名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ユーザ名称
     */
    public String getUserNm() {
        return userNm;
    }

    /**
     * <p>[概 要] ユーザ名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserNm ユーザ名称
     */
    public void setUserNm(String newUserNm) {
        userNm = newUserNm;
    }

    /**
     * <p>[概 要] ブロック支店CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ブロック支店CD
     */
    public int[] getSitenCd() {
        return sitenCd;
    }

    /**
     * <p>[概 要] ブロック支店CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSitenCd ブロック支店CD
     */
    public void setSitenCd(int[] newSitenCd) {
        sitenCd = newSitenCd;
    }

    /**
     * <p>[概 要] 県域支店CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域支店CD
     */
    public int[] getEigyoCd() {
        return eigyoCd;
    }

    /**
     * <p>[概 要] 県域支店CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEigyoCd 県域支店CD
     */
    public void setEigyoCd(int[] newEigyoCd) {
        eigyoCd = newEigyoCd;
    }

    /**
     * <p>[概 要] サービスセンタCDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サービスセンタCD
     */
    public int[] getScCd() {
        return scCd;
    }

    /**
     * <p>[概 要] サービスセンタCDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newScCd サービスセンタCD
     */
    public void setScCd(int[] newScCd) {
        scCd = newScCd;
    }

    /**
     * <p>[概 要] 機能番号を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 機能番号
     */
    public int[] getFunctionNo() {
        return functionNo;
    }

    /**
     * <p>[概 要] 機能番号を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFunctionNo 機能番号
     */
    public void setFunctionNo(int[] newFunctionNo) {
        functionNo = newFunctionNo;
    }

    /**
     * <p>[概 要] 全国端末フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 全国端末フラグ
     */
    public boolean getWholeCountryFlg() {
        return wholeCountryFlg;
    }

    /**
     * <p>[概 要] 全国端末フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newWholeCountryFlg 全国端末フラグ
     */
    public void setWholeCountryFlg(boolean newWholeCountryFlg) {
        wholeCountryFlg = newWholeCountryFlg;
    }

    /**
     * <p>[概 要] 再接続フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 再接続フラグ
     */
    public boolean getReconnectFlg() {
        return reconnectFlg;
    }

    /**
     * <p>[概 要] 再接続フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newReconnectFlg 再接続フラグ
     */
    public void setReconnectFlg(boolean newReconnectFlg) {
        reconnectFlg = newReconnectFlg;
    }

    /**
     * <p>[概 要] 参照スキーマ区分を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 参照スキーマ区分
     */
    public boolean getReverseOpcAccessFlg() {
        return reverseOpcAccessFlg;
    }

    /**
     * <p>[概 要] 参照スキーマ区分を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSchemaKbn 参照スキーマ区分
     */
    public void setReverseOpcAccessFlg(boolean newSchemaKbn) {
        reverseOpcAccessFlg = newSchemaKbn;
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
        sb.append(", userNm = ");
        sb.append(userNm);

        if (sitenCd != null) {
            for (int i = 0; i < sitenCd.length; i++) {
                sb.append(", sitenCd[");
                sb.append(i);
                sb.append("] = ");
                sb.append(sitenCd[i]);
            }
        } else {
            sb.append(", sitenCd[] =");
            sb.append(sitenCd);
        }

        if (eigyoCd != null) {
            for (int i = 0; i < eigyoCd.length; i++) {
                sb.append(", eigyoCd[");
                sb.append(i);
                sb.append("] = ");
                sb.append(eigyoCd[i]);
            }
        } else {
            sb.append(", eigyoCd[] =");
            sb.append(eigyoCd);
        }

        if (scCd != null) {
            for (int i = 0; i < scCd.length; i++) {
                sb.append(", scCd[");
                sb.append(i);
                sb.append("] = ");
                sb.append(scCd[i]);
            }
        } else {
            sb.append(", scCd[] =");
            sb.append(scCd);
        }

        if (functionNo != null) {
            for (int i = 0; i < functionNo.length; i++) {
                sb.append(", functionNo[");
                sb.append(i);
                sb.append("] = ");
                sb.append(functionNo[i]);
            }
        } else {
            sb.append(", functionNo[] =");
            sb.append(functionNo);
        }

        sb.append(", wholeCountryFlg = ");
        sb.append(wholeCountryFlg);
        sb.append(", reconnectFlg = ");
        sb.append(reconnectFlg);
        sb.append(", reverseOpcAccessFlg = ");
        sb.append(reverseOpcAccessFlg);

        return sb.toString();
    }
}

/*
 * $Log: PublishingConnectReqBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */