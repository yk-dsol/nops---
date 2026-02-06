package jp.co.ntt_f.ops.message.cs.common.utihonkoseisrch;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;


/**
 * <p>[概 要] 内訳本体／構成品情報要求電文です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2 WebLogic8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伊藤 正顕
 */
public class UtiHonKoseiInfoReqMsgBO extends AbstractCsMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: UtiHonKoseiInfoReqMsgBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 電文ＩＤです。
     */
    public static final String MESSAGE_ID = "BK0001";

    /**
     * 送信元機能ID(定間隔計測表示)です。
     */
    public static final String SENDER_FUNCTIONID_REGINTMEASDISP = "C080100";

    /**
     * 送信元機能ID(運転状態情報設定)です。
     */
    public static final String SENDER_FUNCTIONID_OPESTATINFOSETUP = "C090100";

    /**
     * 送信元機能ID(遠隔制御設定)です。
     */
    public static final String SENDER_FUNCTIONID_REMOTECTRLSETUP = "D010200";

    /**
     * バーコード番号です。
     */
    private String barcode = null;

    /**
     * ダイアログメッセージID(該当データ無し)です。
     */
    private String nodataDialogMessageId = null;


    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public UtiHonKoseiInfoReqMsgBO() {

        super();
    }


    /**
     * <p>[概 要] バーコード番号を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBarcode バーコード番号
     */
    public void setBarcode(String newBarcode) {

        this.barcode = newBarcode;
    }


    /**
     * <p>[概 要] バーコード番号を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return バーコード番号
     */
    public String getBarcode() {

        return barcode;
    }


    /**
     * <p>[概 要] ダイアログメッセージID(該当データ無し)を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ダイアログメッセージID(該当データ無し)
     */
    public String getNodataDialogMessageId() {

        if (super.getSenderFunctionId().equals(SENDER_FUNCTIONID_REGINTMEASDISP)) {
            // 定間隔計測表示機能
            nodataDialogMessageId = UtiHonKoseiInfoRsltMsgBO.NODATA_REGINTMEASDISP;

        } else if (super.getSenderFunctionId().equals(SENDER_FUNCTIONID_OPESTATINFOSETUP)) {
            // 運転状態情報設定機能

            nodataDialogMessageId = UtiHonKoseiInfoRsltMsgBO.NODATA_OPESTATINFOSETUP;

        } else if (super.getSenderFunctionId().equals(SENDER_FUNCTIONID_REMOTECTRLSETUP)) {
            // 遠隔制御設定機能

            nodataDialogMessageId = UtiHonKoseiInfoRsltMsgBO.NODATA_REMOTECTRLSETUP;
        }
        return nodataDialogMessageId;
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
        sb.append(", barcode = ");
        sb.append(barcode);
        sb.append(", nodataDialogMessageId = ");
        sb.append(nodataDialogMessageId);
        return sb.toString();
    }

}

/*
 * $Log: UtiHonKoseiInfoReqMsgBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */