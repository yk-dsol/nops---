package jp.co.ntt_f.ops.message.cs.equipinfoget.opestatinfodisp.opestatinfodisp;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;


/**
 * <p>[概 要] 運転状態情報取得応答電文です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鎌田 佳代子
 */
public final class OpeStatInfoGetReplyMsgBO extends AbstractOpeStatInfoDispResponseMsgBO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: OpeStatInfoGetReplyMsgBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 継続フラグです。
     */
    private String kizokuFlg = null;

    /**
     * エラーＣＤです。
     */
    private String errorCd = null;

    /**
     * 運転状態情報検索結果です。
     */
    private OpeStatInfoSrchRsltBO opeStatInfoSrchRsltBO = null;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRequestMessage 運転状態情報取得要求電文
     */
    public OpeStatInfoGetReplyMsgBO(AbstractCsMessage newRequestMessage) {

        super(newRequestMessage);
    }


    /**
     * <p>[概 要] 継続フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 継続フラグ
     */
    public String getKizokuFlg() {

        return kizokuFlg;
    }


    /**
     * <p>[概 要] 継続フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKizokuFlg 継続フラグ
     */
    public void setKizokuFlg(String newKizokuFlg) {

        kizokuFlg = newKizokuFlg;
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
     * <p>[概 要] 運転状態情報検索結果を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 運転状態情報検索結果
     */
    public OpeStatInfoSrchRsltBO getOpeStatInfoSrchRsltBO() {

        return opeStatInfoSrchRsltBO;
    }


    /**
     * <p>[概 要] 運転状態情報検索結果を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOpeStatInfoSrchRsltBO 運転状態情報検索結果
     */
    public void setOpeStatInfoSrchRsltBO(OpeStatInfoSrchRsltBO newOpeStatInfoSrchRsltBO) {

        opeStatInfoSrchRsltBO = newOpeStatInfoSrchRsltBO;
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
        sb.append(", kizokuFlg = ");
        sb.append(kizokuFlg);
        sb.append(", errorCd = ");
        sb.append(errorCd);
        sb.append(", opeStatInfoSrchRsltBO = {");
        sb.append(opeStatInfoSrchRsltBO);
        sb.append("}");

        return sb.toString();
    }

}

/*
 * $Log: OpeStatInfoGetReplyMsgBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */