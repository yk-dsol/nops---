package jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.common.util;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 業務規制状態チェックパラメータ格納用ビジネスオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 石川 知恵子
 */
public final class RgltStateCheckBO  implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RgltStateCheckBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 処理区分です。
     */
    private int processDiv = NullValueConstants.INT_NULL;

    /**
     * センタ接続装置ＩＤです。
     */
    private String centerDivId;

    /**
     * 情報転送装置ＵＡです。
     */
    private short xferuaNo = NullValueConstants.SHORT_NULL;

    /**
     * 通信サーバホスト名です。
     */
    private String tushinHostNm;

    /**
     * 業務規制状態です。
     */
    private int rgltState = NullValueConstants.INT_NULL;

    /**
     * コンテキストから受信電文を取得するKEYです。
     */
    public static final String RGLTSTATE_MESSAGE_KEY = "RGLTSTATE_MESSAGE_KEY";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public RgltStateCheckBO() {
    }

    /**
     * <p>[概 要]処理区分を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 処理区分
     */
    public int getProcessDiv() {
        return processDiv;
    }

    /**
     * <p>[概 要]処理区分を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newProcessDiv 処理区分
     */
    public void setProcessDiv(int newProcessDiv) {
        this.processDiv = newProcessDiv;
    }

    /**
     * <p>[概 要]センタ接続装置ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return センタ接続装置ＩＤ
     */
    public String getCenterDivId() {
        return centerDivId;
    }

    /**
     * <p>[概 要]センタ接続装置ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCenterDivId センタ接続装置ＩＤ
     */
    public void setCenterDivId(String newCenterDivId) {
        this.centerDivId = newCenterDivId;
    }

    /**
     * <p>[概 要] 情報転送装置ＵＡを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 情報転送装置ＵＡ
     */
    public short getXferuaNo() {
        return xferuaNo;
    }

    /**
     * <p>[概 要] 情報転送装置ＵＡを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newXferuaNo 情報転送装置ＵＡ
     */
    public void setXferuaNo(short newXferuaNo) {
        this.xferuaNo = newXferuaNo;
    }

    /**
     * <p>[概 要] 通信サーバホスト名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 通信サーバホスト名
     */
    public String getTushinHostNm() {
        return tushinHostNm;
    }

    /**
     * <p>[概 要] 通信サーバホスト名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTushinHostNm 通信サーバホスト名
     */
    public void setTushinHostNm(String newTushinHostNm) {
        this.tushinHostNm = newTushinHostNm;
    }

    /**
     * <p>[概 要]業務規制状態を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 業務規制状態
     */
    public int getRgltState() {
        return rgltState;
    }

    /**
     * <p>[概 要]業務規制状態を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRgltState 業務規制状態
     */
    public void setRgltState(int newRgltState) {
        this.rgltState = newRgltState;
    }
    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append("processDiv = [");
        sb.append(processDiv);
        sb.append("]");
        sb.append("centerDivId = [");
        sb.append(centerDivId);
        sb.append("]");
        sb.append("xferuaNo = [");
        sb.append(xferuaNo);
        sb.append("]");
        sb.append("tushinHostNm = [");
        sb.append(tushinHostNm);
        sb.append("]");
        sb.append("rgltState = [");
        sb.append(rgltState);
        sb.append("]");
        return new String(sb);

    }

}

/*
 * $Log: RgltStateCheckBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
