package jp.co.ntt_f.ops.message.cs.monitoring.gensttn.opestatinfo;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;

/**
 * <p>[概 要] 設備運転状況項目取得情報要求電文クラスです。</p>
 * <p>[詳 細] 設備運転状況項目取得情報の要求のためのＣＳ電文クラスです。
 * <p>        設備運転状況項目取得情報の要求がこのクラスを通じてサーバ側へ渡されます。
 * <p>        設備運転状況項目取得情報の要求のためには、装置ＩＤは必須となります。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 橋本 浩一
 */
public class OpeStatSelectReqMsgBO extends AbstractCsMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: OpeStatSelectReqMsgBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 設備運転状況項目取得情報の電文ＩＤです。
     */
    public static final String OPESTATINFO_MESSAGE_ID = "BA05002";

    /**
     * 診断情報親装置判定呼び出しです。
     */
    public static final String CHECKINFO_CALL = "CHECKINFO";

    /**
     * 設備運転状況項目取得情報呼び出しです。
     */
    public static final String OPESTATINFO_CALL = "OPESTATINFO";

    /**
     * 監視装置IDです。
     */
    private String sotiId = null;

    /**
     * 機能呼び出しＩDです。
     */
    private String functionCallId = null;

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public OpeStatSelectReqMsgBO() {
        super();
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

        sb.append(super.toString());
        sb.append(", sotiId = ");
        sb.append(sotiId);
        sb.append(", functionCallId = ");
        sb.append(functionCallId);

        return sb.toString();
    }

}

/*
 * $Log: OpeStatSelectReqMsgBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */