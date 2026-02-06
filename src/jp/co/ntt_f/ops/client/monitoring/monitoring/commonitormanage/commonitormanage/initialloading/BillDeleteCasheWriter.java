package jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.initialloading;

import java.util.List;

import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.AbstractAlarmCacheWriter;
import jp.co.ntt_f.ops.message.cs.termmanage.alarmpublishing.initialloadingaction.DeleteBuildingRequestBO;

/**
 * <p>[概 要] 初期ロードビル削除要求電文のライターです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 災害対策用端末ユーザ、情報表示端末ユーザ、お客様監視端末ユーザ、お客様ユーザ以外の場合に使用します。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大畑 康一
 */
public final class BillDeleteCasheWriter extends AbstractAlarmCacheWriter {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BillDeleteCasheWriter.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public BillDeleteCasheWriter() {
    }

    /**
     * <p>[概 要] 警報キャッシュのビル情報を削除します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param writeHelper 警報キャッシュを更新する際に使用するヘルパーオブジェクト
     */
    public void writeCache(Object writeHelper) {
        // ビル削除要求電文にキャスト
        DeleteBuildingRequestBO billBO = (DeleteBuildingRequestBO) writeHelper;

        // 削除ビル情報リスト取得
        List deleteBillList = billBO.getDelBuildingList();

        // 削除ビル数取得
        int billCount = deleteBillList.size();
        for (int i = 0; i < billCount; i++) {
            // ビルIDのビル情報を削除
            removeBillInfo((String) deleteBillList.get(i));
        }
    }

}

/*
 * $Log: BillDeleteCasheWriter.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
