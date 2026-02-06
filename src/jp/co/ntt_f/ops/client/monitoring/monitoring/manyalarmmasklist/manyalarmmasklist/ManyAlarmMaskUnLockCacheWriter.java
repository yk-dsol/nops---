package jp.co.ntt_f.ops.client.monitoring.monitoring.manyalarmmasklist.manyalarmmasklist;


import jp.co.ntt_f.ops.client.monitoring.monitoring.common.AbstractManyAlarmMaskUnLockCacheWriter;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.AlarmCacheException;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.ManyAlarmMaskInfo;


/**
 * <p>[概 要] 多発警報マスク解除処理のライターです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大畑 康一
 */
public final class ManyAlarmMaskUnLockCacheWriter extends AbstractManyAlarmMaskUnLockCacheWriter {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ManyAlarmMaskUnLockCacheWriter.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";


    /**
     * <p>[概 要] 警報キャッシュに対して多発警報マスク解除処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param writeHelper 警報キャッシュを更新する際に使用するヘルパーオブジェクト
     * @throws AlarmCacheException 警報キャッシュの書き込みに失敗した場合
     */
    public void writeCache(Object writeHelper) throws AlarmCacheException {
        ManyAlarmMaskUnlockBO bo = (ManyAlarmMaskUnlockBO) writeHelper;

        ManyAlarmMaskInfo alarmMaskInfo = getManyAlarmMaskInfo(bo.getBilId(), bo.getGenIdOld());

        // 警報キャッシュへの多発警報マスク解除更新処理呼び出し
        writeManyAlarmMaskUnLock(alarmMaskInfo);

    }
}

/*
 * $Log: ManyAlarmMaskUnLockCacheWriter.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
