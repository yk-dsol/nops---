package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.common;

import java.util.ArrayList;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 検索処理のキー値となる項目のリストを格納します。</p>
 * <p>[詳 細] 削除済装置検索で使用します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2010/10/27 故障管理ID:0001204 新規。</p>
 * <p>Copyright(c) 2010 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2010/10/27 方 頴慧 初版
 */
final class DelSotiGetBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: DelSotiGetBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 警報リストです。
     */
    private ArrayList keihoList = new ArrayList();

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public DelSotiGetBO() {
        super();
    }

    /**
     * <p>[概 要] 警報リストを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報リスト
     */
    public ArrayList getKeihoList() {
        return keihoList;
    }

    /**
     * <p>[概 要] 警報リストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihoList 警報リスト
     */
    public void setKeihoList(ArrayList newKeihoList) {
        this.keihoList = newKeihoList;
    }

    /**
     * <p>[概 要] 保持情報の文字列表現を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        for (int i = 0; i < keihoList.size(); i++) {
            sb.append("keihoList[" + i + "]");
            sb.append(keihoList.get(i));
        }
        sb.append("}");

        return sb.toString();
    }

}

/*
 * $Log: DelSotiGetBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
