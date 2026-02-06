package jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;


/**
 * <p>[概 要] サーバから受信した警報をキャッシュするためのクラスです。</p>
 * <p>[詳 細] サーバから受信した警報は全てこのクラスの内部に蓄積されます。
 *            蓄積された警報は各監視画面によって参照、または更新されます。</p>
 * <p>[備 考] 各監視画面からこのクラス（このクラスに蓄積された警報）を
 *            直接参照することはできません。
 *            各監視画面は警報キャッシュマネージャを通してのみこのクラスに
 *            蓄積された警報の参照、および更新が可能となります。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/01/22 v2_2-18 変更</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 * @author 2007/01/22 金 鍾煥 v2_2-18 変更
 */
final class AlarmCache {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AlarmCache.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * このクラスの唯一のインスタンスです。
     */
    private static final AlarmCache instance = new AlarmCache();

    /**
     * 警報・端子種別設定情報です。
     */
    private AlarmTermKindInfo alarmTermKindInfo = new AlarmTermKindInfo();

    /**
     * 多発警報マスク情報を格納するリストです。
     */
    private List manyAlarmMaskInfoList = new ArrayList();

    /**
     * 全てのビル情報を格納するマップです。
     */
    private Map billInfoMap = new HashMap();

    /**
     * ブロック支店CDに対する東西OPC識別CDを格納するマップです。
     */
    private Map opcInfoMap = new HashMap();

    //v2_2-18 追加開始
    /**
     * 端末共通情報です。
     */
    private TerminalCommonInfo terminalCommonInfo = new TerminalCommonInfo();
    //v2_2-18 追加終了
    
    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private AlarmCache() {
    }

    /**
     * <p>[概 要] このクラスのインスタンスを返します。</p>
     * <p>[詳 細] このクラスのインスタンスはこのメソッドでのみ取得可能です。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このクラスのインスタンス
     */
    static AlarmCache getInstance() {

        return instance;
    }

    /**
     * <p>[概 要] 警報・端子種別設定情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報・端子種別設定情報
     */
    AlarmTermKindInfo getAlarmTermKindInfo() {

        return alarmTermKindInfo;
    }

    /**
     * <p>[概 要] 全ての多発警報マスク情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 全ての多発警報マスク情報
     */
    List getManyAlarmMaskInfoList() {

        return manyAlarmMaskInfoList;
    }

    /**
     * <p>[概 要] ビル ID に該当する多発警報マスク情報のリストを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param billId ビル ID
     * @return 多発警報マスク情報リスト
     */
    List getManyAlarmMaskInfoList(String billId) {

        List rtnList = new ArrayList();

        int maskInfoCount = manyAlarmMaskInfoList.size();
        for (int i = 0; i < maskInfoCount; i++) {
            ManyAlarmMaskInfo maskInfo = (ManyAlarmMaskInfo) manyAlarmMaskInfoList.get(i);
            if (billId.equals(maskInfo.getBillId())) {
                // ビルIDに該当した場合、格納
                rtnList.add(maskInfo);
            }
        }
        return rtnList;
    }

    /**
     * <p>[概 要] ビル ID、発生保持警報ID に該当する多発警報マスク情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param billId ビル ID
     * @param genSaveAlarmId 発生保持警報ID
     * @return 多発警報マスク情報
     */
    ManyAlarmMaskInfo getManyAlarmMaskInfo(String billId, long genSaveAlarmId) {
        ManyAlarmMaskInfo rtnAlarmMaskInfo = null;

        int maskInfoCount = manyAlarmMaskInfoList.size();
        for (int i = 0; i < maskInfoCount; i++) {
            ManyAlarmMaskInfo maskInfo = (ManyAlarmMaskInfo) manyAlarmMaskInfoList.get(i);
            if (billId.equals(maskInfo.getBillId())
                    && genSaveAlarmId == maskInfo.getGenSaveAlarmId()) {
                // ビルID、発生保持警報IDが等価なら、戻り値に代入
                rtnAlarmMaskInfo = maskInfo;
            }
        }
        return rtnAlarmMaskInfo;
    }

    /**
     * <p>[概 要] 多発警報マスク情報を多発警報マスク情報のリストに追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAlarmMaskInfo 多発警報マスク設定情報
     */
    void putManyAlarmMaskInfoList(ManyAlarmMaskInfo newAlarmMaskInfo) {

        manyAlarmMaskInfoList.add(newAlarmMaskInfo);
    }

    /**
     * <p>[概 要] 多発警報マスク情報を多発警報マスク情報のリストから削除します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param billId ビルID
     * @param genSaveAlarmId 発生保持警報ID
     */
    void removeManyAlarmMaskInfoList(String billId, long genSaveAlarmId) {

        // リストの削除処理の為、要素の最大数から0になるまでループで処理
        for (int i = manyAlarmMaskInfoList.size() - 1; i >= 0; i--) {
            ManyAlarmMaskInfo maskInfo = (ManyAlarmMaskInfo) manyAlarmMaskInfoList.get(i);
            if (billId.equals(maskInfo.getBillId())
                    && genSaveAlarmId == maskInfo.getGenSaveAlarmId()) {
                // ビルID、発生保持警報IDが等価なら、削除
                manyAlarmMaskInfoList.remove(i);
                break;
            }
        }
    }

    /**
     * <p>[概 要] 全てのビル情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 全てのビル情報
     */
    List getBillInfoList() {

        // 全てのビル情報を格納するリスト
        List billInfoList = new ArrayList();

        Set s = billInfoMap.keySet();
        // 全てのビル情報を格納するマップキーの反復子を設定
        Iterator i = s.iterator();
        while (i.hasNext()) {
            String billId = (String) i.next();
            billInfoList.add(getBillInfo(billId));
        }
        return billInfoList;
    }

    /**
     * <p>[概 要] ビル ID をキーに全てのビル情報を格納するマップよりビル情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param billId ビル ID
     * @return ビル情報
     */
    BillInfo getBillInfo(String billId) {

        return (BillInfo) this.billInfoMap.get(billId);
    }

    /**
     * <p>[概 要] ビル ID をキーに全てのビル情報を格納するマップにビル情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param billId   ビル ID
     * @param billInfo ビル情報
     * @return 指定されたビル ID に関連した以前のビル情報(ただし、以前のビル情報がなければ null)
     */
    BillInfo putBillInfo(String billId, BillInfo billInfo) {

        return (BillInfo) this.billInfoMap.put(billId, billInfo);
    }

    /**
     * <p>[概 要] ビル ID をキーに全てのビル情報を格納するマップからビル情報を削除します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param billId   ビル ID
     * @return 指定されたビル ID に関連した以前のビル情報(ただし、以前のビル情報がなければ null)
     */
    BillInfo removeBillInfo(String billId) {

        return (BillInfo) this.billInfoMap.remove(billId);
    }

    /**
     * <p>[概 要] ブロック支店CDに対する東西OPC識別CDを格納したマップを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 東西OPC識別CD情報
     */
    Map getOpcInfoMap() {
        return this.opcInfoMap;
    }

    /**
     * <p>[概 要] ブロック支店CDをキーに東西OPC識別CDを格納するマップ東西OPC識別CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param sitenCd ブロック支店CD
     * @param opcSbtCd 東西OPC識別CD
     * @return 指定したブロック支店CDに関連した以前の東西OPC識別CD
     */
    Integer putOpcInfoMap(int sitenCd, int opcSbtCd) {

        return (Integer) this.opcInfoMap.put(new Integer(sitenCd), new Integer(opcSbtCd));
    }

    /**
     * <p>[概 要] 端末共通情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/01/17 v2_2-18 追加</p>
     * @return 端末共通情報
     */
    TerminalCommonInfo getTerminalCommonInfo() {

        return terminalCommonInfo;
    }
}

/*
 * $Log: AlarmCache.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
