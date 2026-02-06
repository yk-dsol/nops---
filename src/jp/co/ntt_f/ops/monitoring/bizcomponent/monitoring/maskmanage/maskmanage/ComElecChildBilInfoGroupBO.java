package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.maskmanage.maskmanage;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 電力共有子ビル情報グループを表現します。</p>
 * <p>[詳 細] マスク管理機能内において使用します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大羽 秀樹
 */
final class ComElecChildBilInfoGroupBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ComElecChildBilInfoGroupBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 子ビルＩＤ（電力共有）です。
     */
    private String childBilId = null;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public ComElecChildBilInfoGroupBO() {
    }


    /**
     * <p>[概 要] 子ビルＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 子ビルＩＤ
     */
    public String getChildBilId() {
        return childBilId;
    }

    /**
     * <p>[概 要] 子ビルＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newChildBillId 子ビルＩＤ
     */
    public void setChildBilId(String newChildBillId) {
        this.childBilId = newChildBillId;
    }

    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append("ComElecChildBilInfoGroupBO = { ");
        sb.append("childBillId = ");
        sb.append(childBilId);
        sb.append("}");

        return new String(sb);
    }

}

/*
 * $Log: ComElecChildBilInfoGroupBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
