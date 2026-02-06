package jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage;


import jp.co.ntt_f.ops.message.cs.common.AlarmBO;


/**
 * <p>[概 要] ビル情報書き込み処理を実装した抽象クラスです。</p>
 * <p>[詳 細] ビル情報に書き込む処理を行うライターはこのクラスを継承します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大畑 康一
 */
public abstract class AbstractBillCacheWriter extends AbstractAlarmCacheWriter {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AbstractBillCacheWriter.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * <p>[概 要] ビル情報の書き込み処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param billInfo 警報キャッシュのビル情報オブジェクト
     * @param alarmBO 警報ヘッダ電文オブジェクト
     */
    protected void writeBillInfo(BillInfo billInfo, AlarmBO alarmBO) {

        // ビルID設定
        billInfo.setBillId(alarmBO.getBillId());
        // ブロック支店CD設定
        billInfo.setSitenCd(alarmBO.getSitenCd());
        // ブロック支店名称設定
        billInfo.setSitenNm(alarmBO.getSitenNm());
        // 県域支店CD設定
        billInfo.setEigyoCd(alarmBO.getEigyoCd());
        // 県域支店名称設定
        billInfo.setEigyoNm(alarmBO.getEigyoNm());
        // サービスセンタCD設定
        billInfo.setScCd(alarmBO.getScCd());
        // サービスセンタ名称設定
        billInfo.setScNm(alarmBO.getScNm());
        // ビルランクCD
        billInfo.setBlrankCd(alarmBO.getBlrankCd());
        // ビルランク記号
        billInfo.setBillRk(alarmBO.getBillRk());
        // ビル名称
        billInfo.setBillNm(alarmBO.getBillNm());
        // ビル読み仮名
        billInfo.setBillKnm(alarmBO.getBillKnm());
        // 監視資産管理会社CD
        billInfo.setKSisnkaiCd(alarmBO.getKSisnkaiCd());
        // 監視資産管理会社名称
        billInfo.setKSisnkaiNm(alarmBO.getKSisnkaiNm());
        // 特定作業中フラグ設定
        billInfo.setTokuteiOnFlg(alarmBO.getTokuteiOnFlg());
    }
}

/*
 * $Log: AbstractBillCacheWriter.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
