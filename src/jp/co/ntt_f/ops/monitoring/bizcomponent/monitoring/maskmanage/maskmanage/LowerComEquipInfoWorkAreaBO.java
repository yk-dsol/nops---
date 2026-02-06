package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.maskmanage.maskmanage;

import java.util.ArrayList;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 下位方向の装置共有情報ワークエリアを表現します。</p>
 * <p>[詳 細] マスク管理機能内において使用します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大羽 秀樹
 */
final class LowerComEquipInfoWorkAreaBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: LowerComEquipInfoWorkAreaBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 下位方向の装置情報のリスト（装置共有）です。
     */
    private ArrayList lowerEquipInfoList = new ArrayList();


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public LowerComEquipInfoWorkAreaBO() {
    }


    /**
     * <p>[概 要] 下位方向の装置情報のリストを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 下位方向の装置情報のリスト
     */
    public ArrayList getLowerEquipInfoList() {
        return lowerEquipInfoList;
    }

    /**
     * <p>[概 要] 下位方向の装置情報のリストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newLowerEquipInfoList 下位方向の装置情報のリスト
     */
    public void setLowerEquipInfoList(ArrayList newLowerEquipInfoList) {
        lowerEquipInfoList = newLowerEquipInfoList;
    }

    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append("LowerComEquipInfoWorkAreaBO = { ");
        if (lowerEquipInfoList.size() == 0) {
            sb.append("lowerEquipInfoList = null");
        }
        for (int i = 0; i < lowerEquipInfoList.size(); i++) {
            sb.append("lowerEquipInfoList[" + i + "]");
            sb.append(lowerEquipInfoList.get(i));
            if (!(i == lowerEquipInfoList.size() - 1)) {
                sb.append(", ");
            }
        }
        sb.append("} ");

        return new String(sb);
    }

}

/*
 * $Log: LowerComEquipInfoWorkAreaBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
