package jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.initialloading;

import java.util.List;

import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.AlarmInfo;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.BillInfo;
import jp.co.ntt_f.ops.message.cs.common.AlarmDetailBO;

/**
 * <p>[概 要] ビル退避警報格納クラス。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/10/17 v3_1-23　初版。</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 方 頴慧　v3_1-23 初版
 */
public final class DelBilCopyInfo  {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: DelBilCopyInfo.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 削除ビルID情報 です。
     */
    private String deleteBillId = null;

    /**
     * 削除ビル情報 です。
     */
    private BillInfo delBillInfo = null;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    public DelBilCopyInfo() {
    }

    /**
     * <p>[概 要] 削除ビル情報List。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDeleteBillId  削除ビルＩＤ
     *
     */
    public void setBillDeleteId (String newDeleteBillId) {

        deleteBillId = newDeleteBillId;
    }
    /**
     * <p>[概 要] 削除のビル情報を格納。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDelBillInfo  削除ビル情報
     */
    public void setBillDeleteCopyInfo(BillInfo newDelBillInfo) {
        //削除ビル情報存在する場合
        if (newDelBillInfo != null) {
            delBillInfo = new BillInfo();
            //比較用ビル情報を退避処理
            this.delBillInfo.setBillId(newDelBillInfo.getBillId());
            this.delBillInfo.setConfirmUpdFlg(newDelBillInfo.getConfirmUpdFlg());
            // 比較用警報を退避処理
            List tempAlarmList = newDelBillInfo.getAlarmInfoList();
            for (int i = 0; i < tempAlarmList.size(); i++) {
                AlarmInfo temAlarmInfo = new AlarmInfo();
                AlarmInfo delBillAlarmInfo = (AlarmInfo)newDelBillInfo.getAlarmInfoList().get(i);
                temAlarmInfo.setGenId(delBillAlarmInfo.getGenId());
                temAlarmInfo.setGenConfirmDispFlg(delBillAlarmInfo.getGenConfirmDispFlg());
                temAlarmInfo.setRestConfirmDispFlg(delBillAlarmInfo.getRestConfirmDispFlg());
                this.delBillInfo.getAlarmInfoList().add(temAlarmInfo);
            }
        }
    }

    /**
     * <p>[概 要] 削除のビル情報Listを返す。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル情報数を返す
     *
     */
    public String getBillDeleteId () {
        return  deleteBillId;

    }
    /**
     * <p>[概 要] 退避ビル情報を返す。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 退避ビル情報を返す
     */
    public BillInfo getBillDeleteCopyInfo () {
        return  this.delBillInfo;
    }

    /**
     * <p>[概 要] 退避ビル情報を破棄。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     */
    public  void setCopyInfoClear () {
        this.deleteBillId = null;
        this.delBillInfo = null;
    }
}

/*
 * $Log: DelBilCopyInfo.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */