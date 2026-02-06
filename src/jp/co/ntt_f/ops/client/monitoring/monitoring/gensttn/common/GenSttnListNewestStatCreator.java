package jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.common;

import java.util.ArrayList;
import java.util.Collection;
// CWK2-0008SP(CWK2-0130SI3) 追加行
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.IMonitoringEventParameters;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.AbstractAlarmCacheReader;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.AlarmCacheException;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.AlarmCacheManager;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.AlarmInfo;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.BillInfo;

/**
 * <p>[概 要] ビル状態と設備状態の最新状態を保持・取得するための機能を提供します。</p>
 * <p>[詳 細] インスタンス化したタイミングで警報キャッシュからReadし最新の状態を保持します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/03/22 CWK2-0008 SP（CWK2-0130 SI3） 対応。
 *            2006/08/30 CWK2-0035 MA  対応。
 *            2008/03/10 CW31-0324SI 修正</p>
 * <p>Copyright(c) 2005,2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 梶村 健太
 * @author 2006/03/22 梶村 健太 CWK2-0008 SP（CWK2-0130 SI3） 対応
 * @author 2006/08/30 原口 雅則 CWK2-0035 MA  バグ修正
 * @author 2008/03/10 方 頴慧 CW31-0324SI 修正
 */
public final class GenSttnListNewestStatCreator {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: GenSttnListNewestStatCreator.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "最新状態取得機能";

    /**
     * システムエラーの場合に出力する異常ログのメッセージＩＤです。
     */
    private static final String SYSTEM_ERROR_LOG = "LZ00104";

    /**
     * ビルＩＤに紐付く最新状態を保持する警報格納 Map です。
     */
    private HashMap newestBillMap = new HashMap();

    /**
     * ビルＩＤ・フロアＣＤに紐付く最新状態を保持する警報格納 Map です。
     */
    private HashMap newestBillFloorMap = new HashMap();

    /**
     * 監視装置ＩＤに紐付く最新状態を保持する警報格納 Map です。
     */
    private HashMap newestSetsubiMap = new HashMap();

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param readHelper 警報キャッシュを参照する際に使用するヘルパーオブジェクト
     */
    public GenSttnListNewestStatCreator(Object readHelper) {
        this.setNewestStat(readHelper);
    }

    /**
     * <p>[概 要] ビルＩＤに紐付く最新の警報情報を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillId ビルＩＤ
     * @return ビルＩＤに紐付く最新の警報情報
     */
    public GenSttnListNewestAlarmInfo getNewestBillStatAlarmInfo(String newBillId) {
        return (GenSttnListNewestAlarmInfo) this.newestBillMap.get(newBillId);
    }

    /**
     * <p>[概 要] ビルＩＤに紐付く警報情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillId ビルＩＤ
     * @param newAlarmInfo 警報情報
     */
    private void setBillStatAlarmInfo(String newBillId, GenSttnListNewestAlarmInfo newAlarmInfo) {
        this.newestBillMap.put(newBillId, newAlarmInfo);
    }

    /**
     * <p>[概 要] ビルＩＤ・フロアＣＤに紐付く最新の警報情報を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillId ビルＩＤ
     * @param newFloorCd フロアＣＤ
     * @return ビルＩＤ・フロアＣＤに紐付く最新の警報情報
     */
    public GenSttnListNewestAlarmInfo getNewestBillFloorStatAlarmInfo(String newBillId, int newFloorCd) {
        HashMap reMap = (HashMap) this.newestBillFloorMap.get(newBillId);
        if (reMap == null) {
            return null;
        }
        return (GenSttnListNewestAlarmInfo) reMap.get(new Integer(newFloorCd));
    }

    /**
     * <p>[概 要] ビルＩＤ・フロアＣＤに紐付く警報情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillId ビルＩＤ
     * @param newFloorCd フロアＣＤ
     * @param newAlarmInfo 警報情報
     */
    private void setBillFloorStatAlarmInfo(
            String newBillId, int newFloorCd, GenSttnListNewestAlarmInfo newAlarmInfo) {

        // フロアＣＤに紐付く最新状態を保持する警報格納 Map 定義
        HashMap newestReMap = null;
        if (newestBillFloorMap.get(newBillId) == null) {
            // フロアＣＤに紐付く最新状態を保持する警報格納 Map 生成
            newestReMap = new HashMap();
        } else {
            // フロアＣＤに紐付く最新状態を保持する警報格納 Map 取得
            newestReMap = (HashMap) this.newestBillFloorMap.get(newBillId);
        }
        newestReMap.put(new Integer(newFloorCd), newAlarmInfo);
        this.newestBillFloorMap.put(newBillId, newestReMap);
    }

    /**
     * <p>[概 要] 監視装置ＩＤに紐付く最新の警報情報を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotiId 監視装置ＩＤ
     * @return 監視装置ＩＤに紐付く最新の警報情報
     */
    public GenSttnListNewestAlarmInfo getNewestSetsubiStatAlarmInfo(String newSotiId) {
        return (GenSttnListNewestAlarmInfo) this.newestSetsubiMap.get(newSotiId);
    }

    /**
     * <p>[概 要] 監視装置ＩＤに紐付く警報情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotiId 監視装置ＩＤ
     * @param newAlarmInfo 警報情報
     */
    private void setSetsubiStatAlarmInfo(String newSotiId, GenSttnListNewestAlarmInfo newAlarmInfo) {
        this.newestSetsubiMap.put(newSotiId, newAlarmInfo);
    }

    /**
     * <p>[概 要] ビル情報を格納するリストから警報情報のリストを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param readHelper 警報キャッシュを参照する際に使用するヘルパーオブジェクト
     * @return 警報情報のリスト
     */
    private List createAlarmInfoList(Object readHelper) {

        // 警報キャッシュから取得する警報情報リスト
        List alarmInfoList = null;

        // 警報キャッシュの参照処理のオブジェクトを生成
        BillInfoCacheReader reader = new BillInfoCacheReader();
        // 警報キャッシュマネージャを取得
        AlarmCacheManager manager = AlarmCacheManager.getInstance();
        try {

            // 警報キャッシュの参照処理を実行
            alarmInfoList = (List) manager.readCache(reader, readHelper);
        } catch (AlarmCacheException e) {

            // システム異常ログを出力
            this.writeFatalErrorLog(SYSTEM_ERROR_LOG, FUNCTION_NAME, null, e);
        }
        return alarmInfoList;
    }

    /**
     * <p>[概 要] ビル状態と設備状態の最新状態を保持します。</p>
     * <p>[詳 細] このメソッドを呼出した時点の警報キャッシュの内容で
     *            ビル状態と設備状態の最新状態が取得可能となります。</p>
     * <p>[備 考] 特にありません。</p>
     * @param readHelper 警報キャッシュを参照する際に使用するヘルパーオブジェクト
     */
    private void setNewestStat(Object readHelper) {

        // 警報キャッシュに登録されている警報情報取得
        List allAlarmInfoList = createAlarmInfoList(readHelper);
        // 新しい警報情報を作成
        List copyAlarmInfoList = new ArrayList();
        // 警報情報のコピー生成
        copyAlarmInfoList.addAll(allAlarmInfoList);

        // CWK2-0008SP(CWK2-0130SI3) 修正開始
        //// 並べ替え処理を実行(システムデフォルトソートの並べ替え条件)
        //GenSttnListSystemDefaultSorter.sortSystemdefaultAlarmInfoList(copyAlarmInfoList);

        // 発生日付の昇順に並べ替え
        Collections.sort(copyAlarmInfoList, new GenSttnListComparator(new String[]{"09", "00", "00"},
                                                             new boolean[]{true, true, true}));
        // CWK2-0008SP(CWK2-0130SI3) 修正終了

        GenSttnListNewestAlarmInfo beforeAlarmInfo;

        // 警報情報の件数により、処理を振り分ける
        int copyList = copyAlarmInfoList.size();
        switch (copyList) {
        case 0:
            // 警報情報が０件の場合、処理を終了
            return;
        case 1:
            // 警報情報が１件の場合、１件つめて返却
            beforeAlarmInfo = (GenSttnListNewestAlarmInfo) copyAlarmInfoList.get(0);

            // ビルＩＤに紐付く警報情報
            this.setBillStatAlarmInfo(beforeAlarmInfo.getBillId(), beforeAlarmInfo);
            // ビルＩＤ・フロアＣＤに紐付く警報情報
            this.setBillFloorStatAlarmInfo(beforeAlarmInfo.getBillId(), beforeAlarmInfo.getFloorCd(), beforeAlarmInfo);
            // 監視装置ＩＤに紐付く警報情報
            this.setSetsubiStatAlarmInfo(beforeAlarmInfo.getSotiId(), beforeAlarmInfo);
            // 処理を終了
            return;
        default:
            // 警報情報が１件より大きい場合、１件目をつめる
            beforeAlarmInfo = (GenSttnListNewestAlarmInfo) copyAlarmInfoList.get(0);

            // ビルＩＤに紐付く警報情報
            this.setBillStatAlarmInfo(beforeAlarmInfo.getBillId(), beforeAlarmInfo);
            // ビルＩＤ・フロアＣＤに紐付く警報情報
            this.setBillFloorStatAlarmInfo(beforeAlarmInfo.getBillId(), beforeAlarmInfo.getFloorCd(), beforeAlarmInfo);
            // 監視装置ＩＤに紐付く警報情報
            this.setSetsubiStatAlarmInfo(beforeAlarmInfo.getSotiId(), beforeAlarmInfo);
        }

        // 最新の警報保持マップを作成する処理（２件目から処理を行う）
        // なお、１件目の設定は上部で処理済である
        for (int i = 1; i < copyList; i++) {
            // 現在警報の情報を取得
            GenSttnListNewestAlarmInfo afterAlarmInfo = (GenSttnListNewestAlarmInfo) copyAlarmInfoList.get(i);

            // 前警報の情報を取得
            beforeAlarmInfo = (GenSttnListNewestAlarmInfo) copyAlarmInfoList.get(i - 1);

            // 前警報とビルＩＤが異なる場合追加
            if (!afterAlarmInfo.getBillId().equals(beforeAlarmInfo.getBillId())) {
                // 前警報と異なる場合、前警報の警報情報を設定しておく
                // ビルＩＤに紐付く警報情報
                this.setBillStatAlarmInfo(beforeAlarmInfo.getBillId(), beforeAlarmInfo);
            }

            // 前警報とビルＩＤまたはフロアＣＤが異なる場合追加
            if (!afterAlarmInfo.getBillId().equals(beforeAlarmInfo.getBillId())
                    || afterAlarmInfo.getFloorCd() != beforeAlarmInfo.getFloorCd()) {
                // 前警報と異なる場合、前警報の警報情報を設定しておく
                // ビルＩＤ・フロアＣＤに紐付く警報情報
                this.setBillFloorStatAlarmInfo(
                        beforeAlarmInfo.getBillId(), beforeAlarmInfo.getFloorCd(), beforeAlarmInfo);
            }

            // 前警報と装置ＩＤが異なる場合追加
            if (!afterAlarmInfo.getSotiId().equals(beforeAlarmInfo.getSotiId())) {
                // 前警報と異なる場合、前警報の警報情報を設定しておく
                // 監視装置ＩＤに紐付く警報情報
                this.setSetsubiStatAlarmInfo(beforeAlarmInfo.getSotiId(), beforeAlarmInfo);
            }

            // 最後の警報の場合最後の警報は最新発生警報のはずである
            if (i == copyList - 1) {
                // ビルＩＤに紐付く警報情報
                this.setBillStatAlarmInfo(afterAlarmInfo.getBillId(), afterAlarmInfo);
                // ビルＩＤ・フロアＣＤに紐付く警報情報
                this.setBillFloorStatAlarmInfo(afterAlarmInfo.getBillId(), afterAlarmInfo.getFloorCd(), afterAlarmInfo);
                // 監視装置ＩＤに紐付く警報情報
                this.setSetsubiStatAlarmInfo(afterAlarmInfo.getSotiId(), afterAlarmInfo);
            }
        }
    }

    /**
     * <p>[概 要] システム異常ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param messageID 表示するメッセージID
     * @param functionName 実行機能名
     * @param messageParam メッセージのプレースホルダに埋め込む文字列(なければnull)
     * @param ex 発生した例外オブジェクト
     */
    private void writeFatalErrorLog(
            String messageID, String functionName, String[] messageParam, Exception ex) {
        // エラーログ処理
        FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
        logHelper.setExecutorName(functionName);
        logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
        logHelper.setMessageId(messageID);
        if (messageParam != null) {
            // nullでなければ置換文字列を設定する。nullでもよいと思われるが、
            // 明示的に文書の記述がないので、nullは渡さないようにする。
            logHelper.setMessageValues(messageParam);
        }
        if (ex != null) {
            logHelper.setException(ex);
        }
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] クリエータに対してクリア処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void clear() {
        newestBillMap.clear();
        newestBillFloorMap.clear();
        newestSetsubiMap.clear();
    }

    /**
     * <p>[概 要] 警報キャッシュのビル情報リーダークラスです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
     *            使用するためには外部での同期が必要になります。</p>
     * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
     * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision: 1.1.1.1 $</p>
     * @author 梶村 健太
     */
    private final class BillInfoCacheReader extends AbstractAlarmCacheReader {

        /**
         * 履歴情報格納変数です。
         */
        private static final String rcsid = "$Id: GenSttnListNewestStatCreator.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

        /**
         * <p>[概 要] コンストラクタです。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         */
        private BillInfoCacheReader() {
        }

        /**
         * <p>[概 要] 警報キャッシュに登録されているビル情報参照処理を実行します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param readHelper 警報キャッシュを参照する際に使用するヘルパーオブジェクト
         * @return 警報キャッシュから読み取った情報を格納したコレクション
         */
        public Collection readCache(Object readHelper) {

            // 監視業務で使用するイベントのパラメータ情報を取得
            IMonitoringEventParameters eventParameters = (IMonitoringEventParameters) readHelper;

            // ビル情報を格納するリスト
            List billInfoList;

            // 非同期警報受信通知イベントのパラメータ情報がない場合
            if (eventParameters == null) {

                // 全てのビル情報を格納するリストを取得
                billInfoList = this.getBillInfoList();
            } else {

                // ビル情報を格納するリストを初期化
                billInfoList = new ArrayList();
                // 指定されたビルIDに関連するビル情報を取得
                billInfoList.add(this.getBillInfo(eventParameters.getBillId()));
            }

            // 返却する警報情報のリストを生成
            List bufferAlarmInfoList = new ArrayList();

            // ビル情報のリスト件数分処理繰返し
            for (Iterator billIte = billInfoList.iterator(); billIte.hasNext();) {

                // ビル情報リストからビル情報取得
                BillInfo billInfo = (BillInfo) billIte.next();

                // CWK2-0035 MA 追加開始
                if (billInfo == null) {
                    continue;
                }
                // CWK2-0035 MA 追加終了

                // ビル情報から警報情報リスト取得
                List alarmInfoList = billInfo.getAlarmInfoList();

                // 警報情報のリスト件数分処理繰返し
                for (Iterator alarmIte = alarmInfoList.iterator(); alarmIte.hasNext();) {

                    // 警報情報リストから警報情報取得
                    AlarmInfo alarmInfo = (AlarmInfo) alarmIte.next();

                    // ビル状態と設備状態の最新状態を保持するための警報情報を生成
                    GenSttnListNewestAlarmInfo genSttnListNewestAlarmInfo = new GenSttnListNewestAlarmInfo();

                    // ビル情報のビルＩＤ
                    genSttnListNewestAlarmInfo.setBillId(billInfo.getBillId());
                    // ビル情報の特定作業中フラグ
                    genSttnListNewestAlarmInfo.setTokuteiOnFlg(billInfo.getTokuteiOnFlg());
                    // ビル情報のエンジン有無
                    genSttnListNewestAlarmInfo.setEngFlag(billInfo.getEngFlag());
                    // ビル情報の簡易RE有無
                    genSttnListNewestAlarmInfo.setBkupREFlag(billInfo.getBkupREFlag());
                    // CW31-0324SI 追加開始
                    // ビル情報の入局状態
                    genSttnListNewestAlarmInfo.setEnterStat(billInfo.getEnterStat());
                    // CW31-0324SI 追加終了

                    // 発生中警報情報の停電（Ｍ系）
                    genSttnListNewestAlarmInfo.setPowerFailM(billInfo.getUdgenAlarmInfo().getPowerFailMnCnt());
                    // 発生中警報情報の停電（Ｂ系）
                    genSttnListNewestAlarmInfo.setPowerFailB(billInfo.getUdgenAlarmInfo().getPowerFailBCnt());

                    // 警報情報の最新ＲＥ試験中フラグ
                    genSttnListNewestAlarmInfo.setNewestResikenFlg(alarmInfo.getNewestResikenFlg());
                    // 警報情報の最新Ｍ系異常中フラグ
                    genSttnListNewestAlarmInfo.setNewestMTroublecFlg(alarmInfo.getNewestMTroublecFlg());
                    // 警報情報の最新装置試験中フラグ
                    genSttnListNewestAlarmInfo.setNewestSikenFlg(alarmInfo.getNewestSikenFlg());
                    // 警報情報の最新新設中試験モードフラグ
                    genSttnListNewestAlarmInfo.setNewestSinsetuFlg(alarmInfo.getNewestSinsetuFlg());
                    // 警報情報の監視装置ＩＤ
                    genSttnListNewestAlarmInfo.setSotiId(alarmInfo.getSotiId());
                    // 警報情報の設置フロアＣＤ
                    genSttnListNewestAlarmInfo.setFloorCd(alarmInfo.getFloorCd());
                    // 警報情報の警報発生日時
                    genSttnListNewestAlarmInfo.setAlarmGenDt(alarmInfo.getAlarmGenDt());

                    // ビル状態と設備状態の最新状態を保持するための警報情報を追加
                    bufferAlarmInfoList.add(genSttnListNewestAlarmInfo);
                }
            }
            return bufferAlarmInfoList;
        }
    }
}

/*
 * $Log: GenSttnListNewestStatCreator.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */