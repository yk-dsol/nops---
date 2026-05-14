package jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.bilsttnlistfilter;

import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.AbstractAlarmCacheReader;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.BillInfo;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/**
 * <p>[概 要] 蓄電池最短保持時間の詳細情報表示処理で使用するビル情報取得処理です。</p>
 * <p>[詳 細] 蓄電池最短保持時間のツールチップ表示の際に使用されます。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JDK 21.0.8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2026/02/09 IV-V1-2-3 新規</p>
 * <p>Copyright(c) 2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * @author 2026/02/09 金 スヒョン IV-V1-2-3 初版
 */
public class BilSttnListFilterBillInfoCacheReader extends AbstractAlarmCacheReader{

  /**
   * <p>[概 要] コンストラクタです。</p>
   * <p>[詳 細] 特にありません。</p>
   * <p>[備 考] 特にありません。</p>
   */
  public BilSttnListFilterBillInfoCacheReader() {
  }
  
  /**
   * <p>[概 要] 警報キャッシュの参照処理を実行します。</p>
   * <p>[詳 細] 警報キャッシュから蓄電池最短保持時間の詳細情報表示で必要となるデータを取得する。</p>
   * <p>[備 考] 特にありません。</p>
   * @param readHelper 警報キャッシュを参照する際に使用するビルID
   * @return 警報キャッシュから読み取った情報を格納したコレクション
   */
  public Collection readCache(Object readHelper) {
    
    // ビルIDの取得
    String billId = (String)readHelper;
    
    // ビル情報を格納するリスト
    List billInfoList = new ArrayList();
    
    // ビル情報の取得
    BillInfo billInfo = this.getBillInfo(billId);
    billInfoList.add(billInfo);
    
    return billInfoList;
  }
  
  
}
