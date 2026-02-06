package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.maskmanage.maskmanage;

import java.util.ArrayList;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 検索処理のキー値となる項目のリストを格納します。</p>
 * <p>[詳 細] マスク管理機能内において使用します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 島田 文男
 */
final class SrchKeyListBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SrchKeyListBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * キー値のリストです。
     */
    private ArrayList keyList = new ArrayList();


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SrchKeyListBO() {
        super();
    }


    /**
     * <p>[概 要] キー値のリストを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルIDのリスト
     */
    public ArrayList getKeyList() {
        return keyList;
    }

    /**
     * <p>[概 要] キー値のリストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeyList キー値のリスト
     */
    public void setKeyList(ArrayList newKeyList) {
        this.keyList = newKeyList;
    }

    /**
     * <p>[概 要] 保持情報の文字列表現を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列表現
     */
    public String toString() {
        return "keyList = " + keyList.toString();
    }

}

/*
 * $Log: SrchKeyListBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
