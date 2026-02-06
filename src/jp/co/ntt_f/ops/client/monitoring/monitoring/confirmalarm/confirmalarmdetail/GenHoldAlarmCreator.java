package jp.co.ntt_f.ops.client.monitoring.monitoring.confirmalarm.confirmalarmdetail;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;

import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.ManyAlarmMaskTargetFinder;
//CWK2-0173 SI4 追加行
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.constants.GenRestDistingConstants;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.AbstractAlarmCacheReader;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.AlarmCacheException;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.AlarmCacheManager;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.AlarmInfo;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.BillInfo;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;

/**
 * <p>[概 要] 多発マスク設定を行う際に発生保持する警報を取得するユーティリティクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/04/28 CWK2-0173 SI4 対応。</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 原口 雅則
 * @author 2006/04/26 原口 雅則 CWK2-0173 SI4 バグ修正
 */
public final class GenHoldAlarmCreator {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: GenHoldAlarmCreator.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "発生保持警報情報取得機能";

    /**
     * 発生保持する警報情報を保持する警報格納 Map です。
     */
    private HashMap newestAlarmInfoMap = new HashMap();

    /**
     * システムエラーの場合に出力する異常ログのメッセージＩＤです。
     */
    private static final String MESSAGE_ID_SYSTEMERROR = "LZ00104";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param billId ビルＩＤ
     * @param readHelper 警報キャッシュを参照する際に使用するヘルパーオブジェクト
     */
    public GenHoldAlarmCreator(String billId, Object readHelper) {
        this.setNewestAlarmInfo(billId, readHelper);
    }

    /**
     * <p>[概 要] 発生保持する警報情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param billId ビルＩＤ
     * @param readHelper 警報キャッシュを参照する際に使用するヘルパーオブジェクト
     */
    private void setNewestAlarmInfo(String billId, Object readHelper) {

        // 警報キャッシュから取得する警報情報リスト
        List alarmInfoList = createAlarmInfoList(billId, readHelper);

        // 前情報の情報を取得
        ConfirmAlarmDetailAlarmInfo beforeAlarmInfo = null;

        // 取得した警報情報の中から最新の発生警報IDを検索する
        // 多発マスク設定なので警報が１件もないということはありえないはずなので考慮しない
        for (int i = 0; i < alarmInfoList.size(); i++) {

            // 現在情報の情報を取得
            ConfirmAlarmDetailAlarmInfo nowAlarmInfo =
                (ConfirmAlarmDetailAlarmInfo) alarmInfoList.get(i);

            // CWK2-0173 SI4 追加開始
            // 発生・復旧識別が「復旧」のレコードは無視する
            // 復旧しかないレコード以外が存在しない場合は多発設定できないはずなので考慮しない
            if (nowAlarmInfo.getGenRestDisting() == GenRestDistingConstants.RESTORATION) {
                continue;
            }
            // CWK2-0173 SI4 追加終了

            // １件目は無条件に設定
            // CWK2-0173 SI4 修正開始
            //if (i == 0) {
            if (beforeAlarmInfo == null) {
            // CWK2-0173 SI4 修正終了
                newestAlarmInfoMap.put(billId, nowAlarmInfo);
                beforeAlarmInfo = nowAlarmInfo;
                continue;
            }

            // 警報発生日時が最新のもので上書きする
            if (nowAlarmInfo.getAlarmGenDt().after(beforeAlarmInfo.getAlarmGenDt())) {
                newestAlarmInfoMap.put(billId, nowAlarmInfo);
            }

            beforeAlarmInfo = nowAlarmInfo;
        }
    }

    /**
     * <p>[概 要] ビル情報を格納するリストから警報情報のリストを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param billId ビルＩＤ
     * @param readHelper 警報キャッシュを参照する際に使用するヘルパーオブジェクト
     * @return 警報情報のリスト
     */
    private List createAlarmInfoList(String billId, Object readHelper) {

        // 警報キャッシュから取得する警報情報リスト
        List alarmInfoList = null;

        // 警報キャッシュの参照処理のオブジェクトを生成
        GenHoldAlarmCacheReader reader = new GenHoldAlarmCacheReader();
        // 警報キャッシュマネージャを取得
        AlarmCacheManager manager = AlarmCacheManager.getInstance();

        // 警報キャッシュの参照処理で使用するパラメータを生成
        AlarmHoldParameter param = new AlarmHoldParameter
                (billId, (ConfirmAlarmDetailAlarmInfo) readHelper);

        try {

            // 警報キャッシュの参照処理を実行
            alarmInfoList = (List) manager.readCache(reader, param);
        } catch (AlarmCacheException e) {

            // システム異常ログを出力
            this.writeFatalErrorLog(MESSAGE_ID_SYSTEMERROR, FUNCTION_NAME, e);
        }
        return alarmInfoList;
    }

    /**
     * <p>[概 要] 発生保持する警報情報を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param billId ビルＩＤ
     * @return 発生保持する警報情報
     */
    public ConfirmAlarmDetailAlarmInfo getNewestSetsubiStatAlarmInfo(String billId) {
        return (ConfirmAlarmDetailAlarmInfo) this.newestAlarmInfoMap.get(billId);
    }

    /**
     * <p>[概 要] システム異常ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param messageID 表示するメッセージID
     * @param functionName 実行機能名
     * @param ex 発生した例外オブジェクト
     */
    private void writeFatalErrorLog(String messageID, String functionName, Exception ex) {
        // エラーログ処理
        FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
        logHelper.setExecutorName(functionName);
        logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
        logHelper.setMessageId(messageID);
        if (ex != null) {
            logHelper.setException(ex);
        }
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] 警報キャッシュの参照処理で使用するパラメータクラスです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
     * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision: 1.1.1.1 $</p>
     * @author 原口 雅則
     */
    private final class AlarmHoldParameter {

        /**
         * 履歴情報格納変数です。
         */
        private static final String rcsid = "$Id: GenHoldAlarmCreator.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

        /**
         * ビルＩＤです。
         */
        private String billId;

        /**
         * 監視装置ＩＤです。
         */
        private String sotiId;

        /**
         * 警報種別ＣＤです。
         */
        private int keihousbtCd = NullValueConstants.INT_NULL;

        /**
         * 警報内容ＣＤです。
         */
        private int keihouCd = NullValueConstants.INT_NULL;

        /**
         * 警報識別ＣＤです。
         */
        private int keihoSibtCd = NullValueConstants.INT_NULL;

        /**
         * 警報識別詳細ＣＤです。
         */
        private int keihoSistCd = NullValueConstants.INT_NULL;

        /**
         * <p>[概 要] コンストラクタです。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newBillId ビルＩＤ
         * @param alarmInfo 警報確認詳細画面の警報情報保持クラス
         */
        private AlarmHoldParameter(String newBillId, ConfirmAlarmDetailAlarmInfo alarmInfo) {

            this.billId = newBillId;
            sotiId = alarmInfo.getSotiId();
            keihousbtCd = alarmInfo.getKeihousbtCd();
            keihouCd = alarmInfo.getKeihouCd();
            keihoSibtCd = alarmInfo.getKeihoSibtCd();
            keihoSistCd = alarmInfo.getKeihoSistCd();
        }

        /**
         * <p>[概 要] ビルＩＤを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return ビルＩＤ
         */
        private String getBillId() {
            return billId;
        }

        /**
         * <p>[概 要] 警報識別ＣＤを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 警報識別ＣＤ
         */
        private int getKeihoSibtCd() {
            return keihoSibtCd;
        }

        /**
         * <p>[概 要] 警報識別詳細ＣＤを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 警報識別詳細ＣＤ
         */
        private int getKeihoSistCd() {
            return keihoSistCd;
        }

        /**
         * <p>[概 要] 警報内容ＣＤを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 警報内容ＣＤ
         */
        private int getKeihouCd() {
            return keihouCd;
        }

        /**
         * <p>[概 要] 警報種別ＣＤを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 警報種別ＣＤ
         */
        private int getKeihousbtCd() {
            return keihousbtCd;
        }

        /**
         * <p>[概 要] 監視装置ＩＤを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 監視装置ＩＤ
         */
        private String getSotiId() {
            return sotiId;
        }
    }

    /**
     * <p>[概 要] 発生保持する警報情報を取得する警報キャッシュの参照処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
     * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision: 1.1.1.1 $</p>
     * @author 原口 雅則
     */
    private final class GenHoldAlarmCacheReader extends AbstractAlarmCacheReader {

        /**
         * 履歴情報格納変数です。
         */
        private static final String rcsid = "$Id: GenHoldAlarmCreator.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

        /**
         * <p>[概 要] コンストラクタです。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         */
        private GenHoldAlarmCacheReader() {
        }

        /**
         * <p>[概 要] 警報キャッシュの参照処理を実行します。</p>
         * <p>[詳 細] 警報キャッシュから多発マスク設定で必要となるデータを取得し、取得した
         *            データを多発マスク設定で使用する警報情報のコレクションに格納して返します。</p>
         * <p>[備 考] 特にありません。</p>
         * @param readHelper 警報キャッシュを参照する際に使用するヘルパーオブジェクト
         * @return 警報キャッシュから読み取った情報を格納したコレクション
         */
        public Collection readCache(Object readHelper) {

            // 非同期警報受信通知イベントのパラメータ情報を取得
            AlarmHoldParameter parameter = (AlarmHoldParameter) readHelper;

            // 警報キャッシュから読み取った情報を格納するリスト
            List bufferAlarmInfoList = new ArrayList();

            // 発生警報IDから警報情報の取得
            BillInfo billInfo = this.getBillInfo(parameter.getBillId());

            // ビル情報が取得出来た場合
            if (billInfo != null) {

                // 多発警報マスク解除の条件に該当する警報情報リスト取得
                List maskAlarmList = billInfo.findAlarmInfoList(new ManyAlarmMaskTargetFinder(
                        parameter.getSotiId(),
                        parameter.getKeihousbtCd(),
                        parameter.getKeihouCd(),
                        parameter.getKeihoSibtCd(),
                        parameter.getKeihoSistCd()));

                for (int i = 0; i < maskAlarmList.size(); i++) {

                    // 警報情報リストから警報情報取得
                    AlarmInfo alarmInfo = (AlarmInfo) maskAlarmList.get(i);

                    // 警報情報を生成
                    ConfirmAlarmDetailAlarmInfo confirmAlarm = new ConfirmAlarmDetailAlarmInfo();

                    // 警報情報の発生警報ＩＤ
                    confirmAlarm.setGenId(alarmInfo.getGenId());
                    // 警報情報の復旧警報ＩＤ
                    confirmAlarm.setRestId(alarmInfo.getRestId());
                    // 警報情報の警報発生日時
                    confirmAlarm.setAlarmGenDt(alarmInfo.getAlarmGenDt());
                    // CWK2-0173 SI4 追加開始
                    // 警報情報の発生・復旧識別
                    confirmAlarm.setGenRestDisting(alarmInfo.getGenRestDisting());
                    // CWK2-0173 SI4 追加終了

                    // 警報情報を追加
                    bufferAlarmInfoList.add(confirmAlarm);
                }
            }
            return bufferAlarmInfoList;
        }
    }
}

/*
 * $Log: GenHoldAlarmCreator.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
