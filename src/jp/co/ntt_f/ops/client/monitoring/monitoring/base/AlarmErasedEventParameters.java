package jp.co.ntt_f.ops.client.monitoring.monitoring.base;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>[概 要] 警報消込通知イベントのパラメータ情報を表現します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE8, Raspberry1.4.1</p>
 * <p>[履 歴] 2020/12/25 III-V2-2 新規追加</p>
 * <p>Copyright(c) 2021 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision$</p>
 * @author 2020/12/25 鈴木 蒼也 III-V2-2 新規追加
 */
public final class AlarmErasedEventParameters implements IMonitoringEventParameters {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id$";

    /**
     * ビルID です。
     */
    private String billId;
    
    /**
     * 警報確認詳細格納リストです。
     */
    private List detailList = new ArrayList();


    /**
     * <p>[概 要] ビルID を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルID
     */
    public String getBillId() {

        return this.billId;
    }
    
    /**
     * <p>[概 要] ビルIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillId ビルID
     */
    public void setBillId(String newBillId) {

        this.billId = newBillId;
    }
    
    /**
     * <p>[概 要] 警報確認詳細リストを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報確認詳細リスト
     */
    public List getDetailList() {
        return detailList;
    }
    
    /**
     * <p>[概 要] 警報確認詳細リストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDetailList 警報確認詳細リスト
     */
    public void setDetailList(List newDetailList) {
        detailList = newDetailList;
    }
    
    /**
     * <p>[概 要] 発生警報 ID のリストを返します。</p>
     * <p>[詳 細] このイベントオブジェクトでは実装されていません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return null
     */
    public long[] getGenIdList() {

        return null;
    }

    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append("billId = ");
        sb.append(billId);
        sb.append(", detailList = {");
        int size = (detailList != null ? detailList.size() : 0);
        for (int i = 0; i < size; i++) {
            if (0 < i) {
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
 * $Log$
 */