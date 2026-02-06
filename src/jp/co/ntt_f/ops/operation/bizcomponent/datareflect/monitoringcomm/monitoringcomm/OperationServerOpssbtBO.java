package jp.co.ntt_f.ops.operation.bizcomponent.datareflect.monitoringcomm.monitoringcomm;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 業務サーバの東西ＯＰＣ識別ＣＤです。</p>
 * <p>[詳 細] 固定監視サーバを検索する場合等に使用します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/05/22 CWK2-0259SI4 対応により追加。</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/05/22 西田 淳 初版
 */
public final class OperationServerOpssbtBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: OperationServerOpssbtBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 東西ＯＰＣ識別ＣＤです。
     */
    private int opssbtCd = NullValueConstants.INT_NULL;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public OperationServerOpssbtBO() {
    }

    /**
     * <p>[概 要] 東西ＯＰＣ識別ＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 東西ＯＰＣ識別ＣＤ
     */
    public int getOpssbtCd() {
        return opssbtCd;
    }

    /**
     * <p>[概 要] 東西ＯＰＣ識別ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOpssbtCd 東西ＯＰＣ識別ＣＤ
     */
    public void setOpssbtCd(int newOpssbtCd) {
        opssbtCd = newOpssbtCd;
    }

    /**
     * <p>[概 要] 保持情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 保持情報
     */
    public String toString() {

        StringBuffer sb = new StringBuffer("");

        sb.append("opssbtCd = ");
        sb.append(opssbtCd);

        return sb.toString();
    }

}

/*
 * $Log: OperationServerOpssbtBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
