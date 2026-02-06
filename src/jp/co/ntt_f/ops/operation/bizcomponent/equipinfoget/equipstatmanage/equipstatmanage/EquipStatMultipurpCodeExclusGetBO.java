package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.equipstatmanage.equipstatmanage;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 設備状態汎用コードマスタ排他取得格納クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] CWK2-0076 SI4,CWK2-0077 SI4,CWK2-0078 SI4,CWK2-0079 SI4,
 *            CWK2-0080 SI4,CWK2-0081 SI4,CWK2-0082 SI4 対応により追加。</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/3/15 藤本 薫 初版
 */
final class EquipStatMultipurpCodeExclusGetBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EquipStatMultipurpCodeExclusGetBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 東西OPC識別CDです。
     */
    private int opcSbtCd = NullValueConstants.INT_NULL;

    /**
     * 要求種別CDです。
     */
    private int[] youkyuSbt = null;

    /**
     * コード値です。
     */
    private String codeProp = null;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public EquipStatMultipurpCodeExclusGetBO() {
    }

    /**
     * <p>[概 要] 東西OPC識別CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 東西OPC識別CD
     */
    public int getOpcSbtCd() {
        return opcSbtCd;
    }

    /**
     * <p>[概 要] 東西OPC識別CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOpcSbtCd 東西OPC識別CD
     */
    public void setOpcSbtCd(int newOpcSbtCd) {
        opcSbtCd = newOpcSbtCd;
    }

    /**
     * <p>[概 要] 要求種別CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 要求種別CD
     */
    public int[] getYoukyuSbt() {
        return youkyuSbt;
    }

    /**
     * <p>[概 要] 要求種別CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newYoukyuSbt 要求種別CD
     */
    public void setYoukyuSbt(int[] newYoukyuSbt) {
        this.youkyuSbt = newYoukyuSbt;
    }

    /**
     * <p>[概 要] コード値を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return コード値
     */
    public String getCodeProp() {
        return codeProp;
    }

    /**
     * <p>[概 要] コード値を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCodeProp コード値
     */
    public void setCodeProp(String newCodeProp) {
        codeProp = newCodeProp;
    }

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append("opcSbtCd = ");
        sb.append(opcSbtCd);
        sb.append(", youkyuSbt = ");
        if (youkyuSbt != null) {
            sb.append("{");
            for (int i = 0; i < youkyuSbt.length; i++) {
                if (i > 0) {
                    sb.append(", ");
                }
                sb.append("[");
                sb.append(i);
                sb.append("] = ");
                sb.append(youkyuSbt[i]);
            }
            sb.append("}");
        } else {
            sb.append(youkyuSbt);
        }
        sb.append(", codeProp = ");
        sb.append(codeProp);

        return sb.toString();
    }
}

/*
 * $Log: EquipStatMultipurpCodeExclusGetBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
