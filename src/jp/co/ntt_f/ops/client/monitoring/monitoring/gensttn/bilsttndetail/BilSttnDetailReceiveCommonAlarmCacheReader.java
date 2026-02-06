package jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.bilsttndetail;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import jp.co.ntt_f.ops.client.monitoring.monitoring.base.CommonAlarmEventParameters;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.AbstractAlarmCacheReader;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.BillInfo;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.UdgenAlarmInfo;

/**
 * <p>[概 要] ビル状況詳細機能で使用する警報キャッシュの参照処理です。</p>
 * <p>[詳 細] 共有警報受信イベントの際に使用されます。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2005/11/29 CWK2-0190 PT 対応。</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 辻本 雅章
 */
final class BilSttnDetailReceiveCommonAlarmCacheReader extends AbstractAlarmCacheReader {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BilSttnDetailReceiveCommonAlarmCacheReader.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    BilSttnDetailReceiveCommonAlarmCacheReader() {
    }

    /**
     * <p>[概 要] 警報キャッシュの参照処理を実行します。</p>
     * <p>[詳 細] 警報キャッシュからビル状況詳細機能で必要となるデータを取得し、取得した
     *            データをビル状況詳細機能で使用する警報情報のコレクションに格納して返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param readHelper 警報キャッシュを参照する際に使用するイベントパラメータ
     * @return 警報キャッシュから読み取った情報を格納したコレクション
     */
    public Collection readCache(Object readHelper) {
        // ビルIDの取得
        CommonAlarmEventParameters eventParams = (CommonAlarmEventParameters) readHelper;

        // 警報キャッシュから読み取った情報を格納するリスト
        List bufferAlarmInfoList = new ArrayList();

        // ビル情報の取得
        BillInfo billInfo = getBillInfo(eventParams.getBillId());

        // ビル情報を取得
        if (billInfo != null) {
            // 発生中警報情報を取得する
            UdgenAlarmInfo udgenAlarmInfo = billInfo.getUdgenAlarmInfo();

            // 返却するビル情報
            BilSttnDetailBillInfo rkBilInfo = new BilSttnDetailBillInfo();

            // 通信異常(共有)件数
            rkBilInfo.setCommTrblComCnt(udgenAlarmInfo.getCommTrblComCnt());
            // Ｂ系(共有)件数
            rkBilInfo.setBcComCnt(udgenAlarmInfo.getBcComCnt());
            // ENG(運転)(共有)件数
            rkBilInfo.setEngOpeComCnt(udgenAlarmInfo.getEngOpeComCnt());
            // ENG(故障)(共有)件数
            rkBilInfo.setEngTrblComCnt(udgenAlarmInfo.getEngTrblComCnt());
            // 停電（共有）件数
            rkBilInfo.setPowerFailComCnt(udgenAlarmInfo.getPowerFailComCnt());

            // 通信異常件数
            rkBilInfo.setCommTrblCnt(udgenAlarmInfo.getCommTrblMnCnt());
            // 停電件数
            rkBilInfo.setPowerFailCnt(udgenAlarmInfo.getPowerFailMnCnt());
            // B系件数
            rkBilInfo.setBcCnt(udgenAlarmInfo.getSmjBCnt()
                    + udgenAlarmInfo.getMjBCnt()
                    + udgenAlarmInfo.getMnBCnt()
                    + udgenAlarmInfo.getCommTrblBCnt()
                    + udgenAlarmInfo.getPowerFailBCnt());
            // ENG(運転)件数
            rkBilInfo.setEngOpeCnt(udgenAlarmInfo.getEngOpeCnt());
            // ENG(故障)件数
            rkBilInfo.setEngTrblCnt(udgenAlarmInfo.getEngTrblCnt());
            bufferAlarmInfoList.add(rkBilInfo);
        } else {
            // ビル情報が取得できなかった場合 nullを返却
            return null;
        }

        return bufferAlarmInfoList;
    }
}

/*
 * $Log: BilSttnDetailReceiveCommonAlarmCacheReader.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */