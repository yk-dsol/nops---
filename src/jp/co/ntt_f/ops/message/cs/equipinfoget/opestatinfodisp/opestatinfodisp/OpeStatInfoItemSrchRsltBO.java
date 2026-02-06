package jp.co.ntt_f.ops.message.cs.equipinfoget.opestatinfodisp.opestatinfodisp;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 運転状態情報項目検索結果格納クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鎌田 佳代子
 */
public final class OpeStatInfoItemSrchRsltBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: OpeStatInfoItemSrchRsltBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 運転状態情報項目件数です。
     */
    private int opeStatInfoItemNum = NullValueConstants.INT_NULL;

    /**
     * 運転状態情報項目です。
     */
    private OpeStatInfoItem[] opeStatInfoItem;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public OpeStatInfoItemSrchRsltBO() {

    }


    /**
     * <p>[概 要] 運転状態情報項目件数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 運転状態情報項目件数
     */
    public int getOpeStatInfoItemNum() {

        return opeStatInfoItemNum;
    }


    /**
     * <p>[概 要] 運転状態情報項目件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOpeStatInfoItemNum 運転状態情報項目件数
     */
    public void setOpeStatInfoItemNum(int newOpeStatInfoItemNum) {

        opeStatInfoItemNum = newOpeStatInfoItemNum;
    }


    /**
     * <p>[概 要] 運転状態情報項目を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 運転状態情報項目
     */
    public OpeStatInfoItem[] getOpeStatInfoItem() {

        return opeStatInfoItem;
    }


    /**
     * <p>[概 要] 運転状態情報項目を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOpeStatInfoItem 運転状態情報項目
     */
    public void setOpeStatInfoItem(OpeStatInfoItem[] newOpeStatInfoItem) {

        opeStatInfoItem = newOpeStatInfoItem;
    }


    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] "name = value, name = value, ..." の書式で全てのパラメータの内容を
     *            書式編集した文字列を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();
        sb.append(" opeStatInfoItemNum = ");
        sb.append(opeStatInfoItemNum);
        if (opeStatInfoItem != null) {
            for (int i = 0; i < opeStatInfoItem.length; i++) {
                sb.append(", opeStatInfoItem[");
                sb.append(i);
                sb.append("] = ");
                sb.append(opeStatInfoItem[i]);
            }
        } else {
            sb.append(", opeStatInfoItem[] =");
            sb.append(opeStatInfoItem);
        }

        return sb.toString();
    }
}

/*
 * $Log: OpeStatInfoItemSrchRsltBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */