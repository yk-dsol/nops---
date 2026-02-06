package jp.co.ntt_f.ops.client.monitoring.monitoring.confirmalarm.confirmalarmdetail;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.AbstractAlarmCacheReader;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.BillInfo;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] 警報確認詳細機能で使用する警報キャッシュの参照処理です。</p>
 * <p>[詳 細] 特定作業中状態更新イベントの際に使用されます。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 久保 崇
 */
public class UpdSpecificWorkCacheReader extends AbstractAlarmCacheReader {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: UpdSpecificWorkCacheReader.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(UpdSpecificWorkCacheReader.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    UpdSpecificWorkCacheReader() {
    }

    /**
     * <p>[概 要] 警報キャッシュの参照処理を実行します。</p>
     * <p>[詳 細] 警報キャッシュから警報確認詳細機能で必要となるデータを取得し、取得した
     *            データを警報確認詳細機能で使用する警報情報のコレクションに格納して返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param readHelper 警報キャッシュを参照する際に使用するビルID
     * @return 警報キャッシュから読み取った情報を格納したコレクション
     */
    public Collection readCache(Object readHelper) {

        // ビルIDの取得
        String billId = (String)readHelper;
        // 警報キャッシュから読み取った情報を格納するリスト
        List bufferAlarmInfoList = new ArrayList();

        if (MHH.isDebug()) {
            MHH.debug("billId " + billId + "");
        }
        // ビル情報の取得
        BillInfo billInfo = this.getBillInfo(billId);
        if (MHH.isDebug()) {
            MHH.debug("billInfo " + billInfo + "");
        }
        // ビル情報を取得
        if (billInfo != null) {

            // 特定作業中フラグ取得
            int specifinWorkFlg = billInfo.getTokuteiOnFlg();

            // 取得した特定作業中フラグ情報を追加
            bufferAlarmInfoList.add(new Integer(specifinWorkFlg));
        }
        return bufferAlarmInfoList;
    }
}

/*
 * $Log: UpdSpecificWorkCacheReader.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
