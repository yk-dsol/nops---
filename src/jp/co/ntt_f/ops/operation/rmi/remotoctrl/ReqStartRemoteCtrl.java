package jp.co.ntt_f.ops.operation.rmi.remotoctrl;

import jp.co.ntt_f.ops.base.message.rmi.AbstractRmiRequestMessage;


/**
 * <p>[概 要] 遠隔制御開始要求パラメータオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伊藤 正顕
 */
public final class ReqStartRemoteCtrl extends AbstractRmiRequestMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ReqStartRemoteCtrl.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 情報取得フラグ（定間隔計測）です。
     */
    public static final String INFOGETFLAG_REGULAR_INTERVALS_MEASUREMENT = "0";

    /**
     * 情報取得フラグ（運転状態）です。
     */
    public static final String INFOGETFLAG_OPERATION_STATE = "1";

    /**
     * 監視装置ＩＤです。
     */
    private String sotiId;

    /**
     * 情報取得フラグです。
     */
    private String infoGetFlag;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public ReqStartRemoteCtrl() {

    }


    /**
     * <p>[概 要] 監視装置ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置ＩＤ
     */
    public String getSotiId() {

        return sotiId;
    }


    /**
     * <p>[概 要] 監視装置ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotiId 監視装置ＩＤ
     */
    public void setSotiId(String newSotiId) {

        sotiId = newSotiId;
    }


    /**
     * <p>[概 要] 情報取得フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 情報取得フラグ
     */
    public String getInfoGetFlag() {

        return infoGetFlag;
    }


    /**
     * <p>[概 要] 情報取得フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newInfoGetFlag 情報取得フラグ
     */
    public void setInfoGetFlag(String newInfoGetFlag) {

        infoGetFlag = newInfoGetFlag;
    }


    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] "name = value, name = value, ..." の書式で全てのパラメータの内容を
     *            書式編集した文字列を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer(super.toString());
        sb.append(", sotiId = ");
        sb.append(sotiId);
        sb.append(", infoGetFlag = ");
        sb.append(infoGetFlag);
        return new String(sb);
    }
}

/*
 * $Log: ReqStartRemoteCtrl.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */