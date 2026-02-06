package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.maskmanage.maskmanage;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 下位方向の装置共有情報ワークグループを表現します。</p>
 * <p>[詳 細] マスク管理機能内において使用します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大羽 秀樹
 */
final class LowerComEquipInfoGroupBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: LowerComEquipInfoGroupBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 子監視装置ＩＤです。
     */
    private String childSotiId = null;

    /**
     * 監視装置子ビルＩＤです。
     */
    private String childBilId = null;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public LowerComEquipInfoGroupBO() {
    }


    /**
     * <p>[概 要] 子監視装置ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 子監視装置ＩＤ
     */
    public String getChildSotiId() {
        return childSotiId;
    }

    /**
     * <p>[概 要] 子監視装置ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newChildSotiId 子監視装置ＩＤ
     */
    public void setChildSotiId(String newChildSotiId) {
        this.childSotiId = newChildSotiId;
    }

    /**
     * <p>[概 要] 監視装置子ビルＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置子ビルＩＤ
     */
    public String getChildBilId() {
        return childBilId;
    }

    /**
     * <p>[概 要] 監視装置子ビルＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newChildBilId 監視装置子ビルＩＤ
     */
    public void setChildBilId(String newChildBilId) {
        this.childBilId = newChildBilId;
    }

    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append("LowerComEquipInfoGroupBO = {");
        sb.append("childSotiId = ");
        sb.append(childSotiId);
        sb.append(", childBilId = ");
        sb.append(childBilId);
        sb.append("}");

        return new String(sb);
    }

}

/*
 * $Log: LowerComEquipInfoGroupBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
