package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.opestatinfochg.battmeasinfoget;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 定期起動タイマEn排他取得情報格納クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2008/02/29 CW31-0265 SI 新規</p>
 * <p>Copyright(c) 2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2008/02/29 野崎 啓史 初版
 */
final class TeikiTimerSelectBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TeikiTimerSelectBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 機能CDです。
     */
    private String kinouCd = null;

    /**
     * 汎用コードIDです。
     */
    private String multcodeId = null;

    /**
     * コード属性です。
     */
    private String codeProp = null;

    /**
     * <p>[概 要] コード属性を返します。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return コード属性
     */
    String getCodeProp() {
        return codeProp;
    }

    /**
     * <p>[概 要] コード属性を設定します。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCodeProp コード属性
     */
    void setCodeProp(String newCodeProp) {
        codeProp = newCodeProp;
    }

    /**
     * <p>[概 要] 機能CDを返します。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 機能CD
     */
    String getKinouCd() {
        return kinouCd;
    }

    /**
     * <p>[概 要] 機能CDを設定します。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKinouCd 機能CD
     */
    void setKinouCd(String newKinouCd) {
        kinouCd = newKinouCd;
    }

    /**
     * <p>[概 要] 汎用コードIDを返します。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 汎用コードID
     */
    String getMultcodeId() {
        return multcodeId;
    }

    /**
     * <p>[概 要] 汎用コードIDを設定します。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMultcodeId 汎用コードID
     */
    void setMultcodeId(String newMultcodeId) {
        multcodeId = newMultcodeId;
    }

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列表現
     */
    public String toString() {
        StringBuffer sb = new StringBuffer();
        sb.append("kinouCd = ");
        sb.append(kinouCd);
        sb.append(", multcodeId = ");
        sb.append(multcodeId);
        sb.append(", codeProp = ");
        sb.append(codeProp);
        return sb.toString();
    }
}

/*
 * $Log: TeikiTimerSelectBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
