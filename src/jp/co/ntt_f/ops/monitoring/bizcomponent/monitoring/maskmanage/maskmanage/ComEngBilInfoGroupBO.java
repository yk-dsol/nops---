package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.maskmanage.maskmanage;

import java.util.ArrayList;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] エンジン共有ビル情報ワークグループを表現します。</p>
 * <p>[詳 細] マスク管理機能内において使用します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大羽 秀樹
 */
final class ComEngBilInfoGroupBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ComEngBilInfoGroupBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ビルＩＤ（該当ビルＩＤ）です。
     */
    private String bilId = null;

    /**
     * 親ビルＩＤ（エンジン共有）です。
     */
    private ArrayList parentBilIdList = new ArrayList();

    /**
     * 子ビル情報（エンジン共有）です。
     */
    private ArrayList childBilInfoList = new ArrayList();


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     */
    public ComEngBilInfoGroupBO() {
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
     * <p>[概 要] 親ビルＩＤリストを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 親ビルＩＤリスト
     */
    public ArrayList getParentBilIdList() {
        return parentBilIdList;
    }

    /**
     * <p>[概 要] 親ビルＩＤリストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newParentBilIdList 親ビルＩＤリスト
     */
    public void setParentBilIdList(ArrayList newParentBilIdList) {
        parentBilIdList = newParentBilIdList;
    }

    /**
     * <p>[概 要] 子ビルＩＤリストを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 子ビルＩＤリスト
     */
    public ArrayList getChildBilInfoList() {
        return childBilInfoList;
    }

    /**
     * <p>[概 要] 子ビルＩＤリストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newChildBilInfoList 子ビルＩＤリスト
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

        sb.append("ComEngBilInfoGroupBO = { ");
        sb.append("bilId = ");
        sb.append(bilId);
        sb.append(", parentBilIdList = ");
        sb.append(parentBilIdList);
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
 * $Log: ComEngBilInfoGroupBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
