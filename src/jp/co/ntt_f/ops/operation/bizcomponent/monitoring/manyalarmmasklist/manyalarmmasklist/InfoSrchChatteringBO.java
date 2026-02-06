package jp.co.ntt_f.ops.operation.bizcomponent.monitoring.manyalarmmasklist.manyalarmmasklist;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 多発警報設定情報検索条件格納クラスです。</p>
 * <p>[詳 細] 多発警報設定情報条件の端末管理ＩＤを格納するクラスです。</p>
 * <p>[備 考] BC、DAOクラスから呼び出されます。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 橋本 浩一
 */
public final class InfoSrchChatteringBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: InfoSrchChatteringBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 端末管理ＩＤです。
     */
    private String termId;

    /**
     * 東西ＯＰＣ識別ＣＤです。
     */
    private int opcSbtCd = NullValueConstants.INT_NULL;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public InfoSrchChatteringBO() {
    }

    /**
     * <p>[概 要] 端末管理ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTermId 端末管理ＩＤ
     */
    public void setTermId(String newTermId) {
        termId = newTermId;
    }

    /**
     * <p>[概 要] 端末管理ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 端末管理ＩＤ
     */
    public String getTermId() {
        return termId;
    }

    /**
     * <p>[概 要] 東西ＯＰＣ識別ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOpcSbtCd 東西ＯＰＣ識別ＣＤ
     */
    public void setOpcSbtCd(int newOpcSbtCd) {
        opcSbtCd = newOpcSbtCd;
    }

    /**
     * <p>[概 要] 東西ＯＰＣ識別ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 東西ＯＰＣ識別ＣＤ
     */
    public int getOpcSbtCd() {
        return opcSbtCd;
    }

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {
        StringBuffer sb = new StringBuffer();

        sb.append("termId = ");
        sb.append(termId);
        sb.append(", opcSbtCd = ");
        sb.append(opcSbtCd);

        return sb.toString();
    }

}

/*
 * $Log: InfoSrchChatteringBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */