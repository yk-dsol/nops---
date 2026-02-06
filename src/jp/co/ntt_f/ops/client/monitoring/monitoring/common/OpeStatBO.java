package jp.co.ntt_f.ops.client.monitoring.monitoring.common;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.message.cs.monitoring.gensttn.opestatinfo.OpeStatSelectReqMsgBO;

/**
 * <p>[概 要] 設備運転状況項目クラスです。</p>
 * <p>[詳 細] 設備運転状況項目クラスを経由し、コンテキストメニューに必要なデータを取得します。</p>
 * <p>[備 考] 設備運転状況項目の要求で、送信元機能ID、送信元機能名、
 *            東西ＯＰＣ識別ＣＤ、監視装置IDを設定します。
 *            設備運転状況項目の応答で、件数、試験項目名称、処理番号を設定します。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 橋本 浩一
 */
public class OpeStatBO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: OpeStatBO.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 診断情報親装置判定呼び出しです。
     */
    public static final String CHECKINFO_CALL = OpeStatSelectReqMsgBO.CHECKINFO_CALL;

    /**
     * 設備運転状況項目取得情報呼び出しです。
     */
    public static final String OPESTATINFO_CALL = OpeStatSelectReqMsgBO.OPESTATINFO_CALL;

    /**
     * 送信元機能IDです。
     */
    private String senderFunctionId = null;

    /**
     * 送信元機能名です。
     */
    private String senderFunctionName = null;

    /**
     * 東西ＯＰＣ識別ＣＤです。
     */
    private int eandwOpcDistingCd = NullValueConstants.INT_NULL;

    /**
     * 監視装置IDです。
     */
    private String sotiId = null;

    /**
     * 件数です。
     */
    private int infoRsltCnt = 0;

    /**
     * 試験項目名称です。
     */
    private String sknKomokuNm = null;

    /**
     * 処理番号です。
     */
    private String shoriNo = null;

    /**
     * 子監視装置ＩＤです。
     */
    private String childSotiId;

    /**
     * 機能呼び出しＩDです。
     */
    private String functionCallId = null;

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public OpeStatBO() {
        super();
    }

    /**
     * <p>[概 要] 送信元機能IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSenderFunctionId 送信元機能ID
     */
    public void setSenderFunctionId(String newSenderFunctionId) {
        senderFunctionId = newSenderFunctionId;
    }

    /**
     * <p>[概 要] 送信元機能IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 送信元機能ID
     */
    public String getSenderFunctionId() {
        return senderFunctionId;
    }

    /**
     * <p>[概 要] 送信元機能名を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSenderFunctionName 送信元機能名
     */
    public void setSenderFunctionName(String newSenderFunctionName) {
        senderFunctionName = newSenderFunctionName;
    }

    /**
     * <p>[概 要] 送信元機能名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 送信元機能名
     */
    public String getSenderFunctionName() {
        return senderFunctionName;
    }

    /**
     * <p>[概 要] 東西ＯＰＣ識別ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEandwOpcDistingCd 東西ＯＰＣ識別ＣＤ
     */
    public void setEandwOpcDistingCd(int newEandwOpcDistingCd) {
        eandwOpcDistingCd = newEandwOpcDistingCd;
    }

    /**
     * <p>[概 要] 東西ＯＰＣ識別ＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 東西ＯＰＣ識別ＣＤ
     */
    public int getEandwOpcDistingCd() {
        return eandwOpcDistingCd;
    }

    /**
     * <p>[概 要] 監視装置IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotiId 監視装置ID
     */
    public void setSotiId(String newSotiId) {
        sotiId = newSotiId;
    }

    /**
     * <p>[概 要] 監視装置IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置ID
     */
    public String getSotiId() {
        return sotiId;
    }

    /**
     * <p>[概 要] 件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newInfoRsltCnt 件数
     */
    public void setInfoRsltCnt(int newInfoRsltCnt) {
        infoRsltCnt = newInfoRsltCnt;
    }

    /**
     * <p>[概 要] 件数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 件数
     */
    public int getInfoRsltCnt() {
        return infoRsltCnt;
    }

    /**
     * <p>[概 要] 試験項目名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSknKomokuNm 試験項目名称
     */
    public void setSknKomokuNm(String newSknKomokuNm) {
        sknKomokuNm = newSknKomokuNm;
    }

    /**
     * <p>[概 要] 試験項目名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 試験項目名称
     */
    public String getSknKomokuNm() {
        return sknKomokuNm;
    }

    /**
     * <p>[概 要] 処理番号を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newShoriNo 処理番号
     */
    public void setShoriNo(String newShoriNo) {
        shoriNo = newShoriNo;
    }

    /**
     * <p>[概 要] 処理番号を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 処理番号
     */
    public String getShoriNo() {
        return shoriNo;
    }

    /**
     * <p>[概 要] 子監視装置ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newChildSotiId 子監視装置ＩＤ
     */
    public void setChildSotiId(String newChildSotiId) {
        childSotiId = newChildSotiId;
    }

    /**
     * <p>[概 要] 子監視装置ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 子監視装置ＩＤ
     */
    public String getChildSotiId() {
        return childSotiId;
    }

    /**
     * <p>[概 要] 呼び出しＩDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFunctionCallId 呼び出しＩD
     */
    public void setFunctionCallId(String newFunctionCallId) {
        functionCallId = newFunctionCallId;
    }

    /**
     * <p>[概 要] 呼び出しＩDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 呼び出しＩD
     */
    public String getFunctionCallId() {
        return functionCallId;
    }

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {
        StringBuffer sb = new StringBuffer();

        sb.append("senderFunctionId = ");
        sb.append(senderFunctionId);
        sb.append(", senderFunctionName = ");
        sb.append(senderFunctionName);
        sb.append(", eandwOpcDistingCd = ");
        sb.append(eandwOpcDistingCd);
        sb.append(", sotiId = ");
        sb.append(sotiId);
        sb.append(", infoRsltCnt = ");
        sb.append(infoRsltCnt);
        sb.append(", sknKomokuNm = ");
        sb.append(sknKomokuNm);
        sb.append(", shoriNo = ");
        sb.append(shoriNo);
        sb.append(", childSotiId = ");
        sb.append(childSotiId);
        sb.append(", functionCallId = ");
        sb.append(functionCallId);

        return sb.toString();
    }

}

/*
 * $Log: OpeStatBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
