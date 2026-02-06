package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.maskmanage.maskmanage;

import java.util.ArrayList;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] エンジン共有ビル情報ワークエリアを表現します。</p>
 * <p>[詳 細] マスク管理機能内において使用します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大羽 秀樹
 */
final class ComEngBilInfoWorkAreaBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ComEngBilInfoWorkAreaBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * エンジン共有ビル情報リストです。
     */
    private ArrayList comEngBilInfoList = new ArrayList();


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     */
    public ComEngBilInfoWorkAreaBO() {
    }


    /**
     * <p>[概 要] エンジン共有ビル情報リストを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return エンジン共有ビル情報リスト
     */
    public ArrayList getComEngBilInfoList() {
        return comEngBilInfoList;
    }

    /**
     * <p>[概 要] エンジン共有ビル情報リストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newComEngBilInfoList エンジン共有ビル情報リスト
     */
    public void setComEngBilInfoList(ArrayList newComEngBilInfoList) {
        comEngBilInfoList = newComEngBilInfoList;
    }

    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append("ComEngBilInfoWorkAreaBO = { ");
        if (comEngBilInfoList.size() == 0) {
            sb.append("comEngBilInfoList = null");
        }
        for (int i = 0; i < comEngBilInfoList.size(); i++) {
            sb.append("comEngBilInfoList[" + i + "]");
            sb.append(comEngBilInfoList.get(i));
            if (!(i == comEngBilInfoList.size() - 1)) {
                sb.append(", ");
            }
        }
        sb.append("} ");

        return new String(sb);
    }

}

/*
 * $Log: ComEngBilInfoWorkAreaBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
