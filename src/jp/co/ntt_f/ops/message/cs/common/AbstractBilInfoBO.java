package jp.co.ntt_f.ops.message.cs.common;

import java.util.ArrayList;
import java.util.List;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 区域情報抽象クラスです。</p>
 * <p>[詳 細] 各ビル情報クラスの親クラスとなります。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大藪 有理
 * @see IBilInfoBO
 */
public abstract class AbstractBilInfoBO implements IBilInfoBO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AbstractBilInfoBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ビルIDです。
     */
    protected String billId;

    /**
     * 設備情報格納リストです。
     */
    protected List detailList = new ArrayList();

    /**
     * <p>[概 要] ビルIDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルID
     */
    public String getBillId() {
        return billId;
    }

    /**
     * <p>[概 要] ビルIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillId ビルID
     */
    public void setBillId(String newBillId) {
        billId = newBillId;
    }

    /**
     * <p>[概 要] 設備情報格納リストを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備情報格納リスト
     */
    public List getDetailList() {
        return detailList;
    }

    /**
     * <p>[概 要] 設備情報格納リストに設備情報を追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDetailList 設備情報格納リスト
     */
    public void setDetailList(List newDetailList) {
        detailList = newDetailList;
    }

    /**
     * <p>[概 要] 設備情報リストに設備情報を追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo 設備情報
     */
    public void addDetailList(IBusinessObject bo) {
        detailList.add(bo);
    }

    /**
     * <p>[概 要] 設備情報格納リストの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備情報格納リストの文字列表現
     */
    public String getDetailListToString() {

        StringBuffer sb = new StringBuffer();

        sb.append("billId = " + billId);
        sb.append(", detailList = {");
        for (int i = 0; i < detailList.size(); i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append("[");
            sb.append(i);
            sb.append("] = ");
            sb.append("{");
            sb.append(detailList.get(i).toString());
            sb.append("}");
        }
        sb.append("}");

        return sb.toString();

    }

}

/*
 * $Log: AbstractBilInfoBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */