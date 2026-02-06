package jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage;

import jp.co.ntt_f.ops.client.monitoring.monitoring.common.CommonOpcInfoMap;
import jp.co.ntt_f.ops.client.monitoring.monitoring.confirmalarm.confirmalarmdetail.ConfirmAlarmDetailCP;

/**
 * <p>[概 要] ワーカースレッドで非同期警報受信時に警報確認詳細画面を起動させる為のクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大畑 康一
 */
public final class OpenConfirmAlarmDetailAtAsyncTask extends AbstractOpenConfrimAlarmDetailTask {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: OpenConfirmAlarmDetailAtAsyncTask.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 警報キャッシュのビル情報です。
     */
    private final BillInfo billInfo;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillInfo 警報キャッシュのビル情報
     */
    public OpenConfirmAlarmDetailAtAsyncTask(BillInfo newBillInfo) {
        this.billInfo = newBillInfo;
    }

    /**
     * <p>[概 要] 非同期警報受信時の表示対象となったビル情報を警報確認詳細画面間パラメータに設定し返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報確認詳細画面間パラメータ
     */
    protected ConfirmAlarmDetailCP getDispTargetAlarmCP() {
        // 警報確認詳細画面間パラメータ
        ConfirmAlarmDetailCP cp = new ConfirmAlarmDetailCP();
        // ブロック支店CD設定
        cp.setA010200blockBranchCd(billInfo.getSitenCd());
        // 県域支店CD設定
        cp.setA010200kenikiBranchCd(billInfo.getEigyoCd());
        // サービスセンタCD設定
        cp.setA010200scCd(billInfo.getScCd());
        // ビルID設定
        cp.setA010200bilId(billInfo.getBillId());
        // 東西OPC識別CD設定
        cp.setA010200eandwOpcDistingCd(
                CommonOpcInfoMap.getInstance().getOpssbtCd(billInfo.getSitenCd()));

        return cp;
    }
}

/*
 * $Log: OpenConfirmAlarmDetailAtAsyncTask.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
