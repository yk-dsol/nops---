package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.maskmanage.maskmanage;

import java.util.ArrayList;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 電力共有ビル情報ワークグループを表現します。</p>
 * <p>[詳 細] マスク管理機能内において使用します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大羽 秀樹
 */
final class ComElecBilInfoGroupBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ComElecBilInfoGroupBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ビルＩＤ（該当ビルＩＤ）です。
     */
    private String bilId = null;

    /**
     * 親ビルＩＤ（電力共有）です。
     */
    private String parentBilId = null;

    /**
     * 子ビル情報のリスト（電力共有）です。
     */
    private ArrayList childBilInfoList = new ArrayList();


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public ComElecBilInfoGroupBO() {
    }


    /**
     * <p>[概 要] ビルＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルＩＤ
     */
    public String getBilId() {
        return bilId;
    }

    /**
     * <p>[概 要] ビルＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBilId ビルＩＤ
     */
    public void setBilId(String newBilId) {
        bilId = newBilId;
    }

    /**
     * <p>[概 要] 親ビルＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 親ビルＩＤ
     */
    public String getParentBilId() {
        return parentBilId;
    }

    /**
     * <p>[概 要] 親ビルＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newParentBilId 親ビルＩＤ
     */
    public void setParentBilId(String newParentBilId) {
        parentBilId = newParentBilId;
    }

    /**
     * <p>[概 要] 子ビル情報のリストを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 子ビル情報のリスト
     */
    public ArrayList getChildBilInfoList() {
        return childBilInfoList;
    }

    /**
     * <p>[概 要] 子ビル情報のリストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newChildBilInfoList 子ビル情報のリスト
     */
    public void setChildBilInfoList(ArrayList newChildBilInfoList) {
        childBilInfoList = newChildBilInfoList;
    }

    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append("ComElecBilInfoGroupBO = { ");
        sb.append("bilId = ");
        sb.append(bilId);
        sb.append(", parentBilId = ");
        sb.append(parentBilId);
        sb.append(", ");
        if (childBilInfoList.size() == 0) {
            sb.append("childBilInfoList = null");
        }
        for (int i = 0; i < childBilInfoList.size(); i++) {
            sb.append("childBilInfoList[" + i + "]");
            sb.append(childBilInfoList.get(i));
        }
        sb.append("}");

        return new String(sb);

    }

}

/*
 * $Log: ComElecBilInfoGroupBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
