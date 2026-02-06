package jp.co.ntt_f.ops.client.monitoring.monitoring.confirmalarm.confirmalarmdetail;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.ManyAlrmMskUnLockEventParameters;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.ManyAlarmMaskTargetFinder;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.MeasureValueUtil;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.MeasureValueUtil.MeasureValueParameters;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.constants.ConfirmDispFlgConstants;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.constants.GenRestDistingConstants;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.AbstractAlarmCacheReader;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.AlarmInfo;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.BillInfo;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.MeasValInfo;
import jp.co.ntt_f.ops.common.constants.KeisokuErrCdConstants;
import jp.co.ntt_f.ops.common.constants.KeisokuTansiSbtCdConstants;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 警報確認詳細機能多発マスク解除イベントで使用する警報キャッシュの参照処理です。</p>
 * <p>[詳 細] 初期表示または非同期電文受信の際に使用されます。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/08/24 CWK2-0144 PT2 対応。
 *            2006/09/04 CWK2-0117 MA  対応。
 *            2007/04/10 CW22-0275SI 修正。
 *            2007/04/16 CW22-0271SI 修正。 
 *            2008/04/11 CW32-0466SI 修正。 </p>
 * <p>Copyright(c) 2005,2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 久保 崇
 * @author 2006/08/24 原口 雅則 CWK2-0144 PT2 対応
 * @author 2006/09/04 原口 雅則 CWK2-0117 MA  対応
 * @author  2007/04/10 中嶋 善夫 CW22-0275SI 修正
 * @author  2007/04/16 方頴慧 CW22-0271SI 修正
 * @author  2008/04/11 方頴慧 CW32-0466SI 修正
 */
public class ManyAlrmMskUnLockCacheReader extends AbstractAlarmCacheReader {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ManyAlrmMskUnLockCacheReader.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
        .getMessageHandlingHelper(ManyAlrmMskUnLockCacheReader.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    ManyAlrmMskUnLockCacheReader() {
    }

    /**
     * イベントパラメータの発生警報ＩＤリストから発生警報ＩＤを取得する際の列番です。
     */
    private static final int FIRST_CACHE_ALARM_INFO = 0;

    /**
     * <p>[概 要] 警報キャッシュの参照処理を実行します。</p>
     * <p>[詳 細] 警報キャッシュから多発マスク解除イベントで必要となるデータを取得し、取得した
     *            データを多発マスク解除イベントで使用する警報情報のコレクションに格納して返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param readHelper 警報キャッシュを参照する際に使用するヘルパーオブジェクト
     * @return 警報キャッシュから読み取った情報を格納したコレクション
     */
    public Collection readCache(Object readHelper) {

        // 非同期警報受信通知イベントのパラメータ情報を取得
        ManyAlrmMskUnLockEventParameters eventParameters = (ManyAlrmMskUnLockEventParameters) readHelper;

        // 警報キャッシュから読み取った情報を格納するリスト
        List bufferAlarmInfoList = new ArrayList();

        // 発生警報IDから警報情報の取得
        BillInfo billInfo = this.getBillInfo(eventParameters.getBillId());

        // ビル情報が取得出来た場合
        if (billInfo != null) {

            // 多発警報マスク解除の条件に該当する警報情報リスト取得
            List maskAlarmList =
                billInfo.findAlarmInfoList(
                        new ManyAlarmMaskTargetFinder(eventParameters.getSotiId(),
                                                      eventParameters.getKeihousbtCd(),
                                                      eventParameters.getKeihouCd(),
                                                      eventParameters.getKeihoSibtCd(),
                                                      eventParameters.getKeihoSistCd()));

            // 最新の発生警報ID格納用変数（初期値にイベントパラメータの発生警報IDを設定）
            long latestGenId = eventParameters.getGenIdList()[FIRST_CACHE_ALARM_INFO];
            // 取得した警報情報の中から最新の発生警報IDを検索する
            for (int i = 0; i < maskAlarmList.size(); i++) {
                AlarmInfo tempAlarmInfo = (AlarmInfo)maskAlarmList.get(i);
                if (latestGenId < tempAlarmInfo.getGenId()) {
                    latestGenId = tempAlarmInfo.getGenId();
                }
            }

            // 最新の警報情報を取得
            AlarmInfo latestAlarmInfo = billInfo.findAlarmInfoAt(latestGenId);
            // 多発解除された警報情報を取得
            AlarmInfo alarmInfo = billInfo.findAlarmInfoAt(eventParameters.getGenIdList()[FIRST_CACHE_ALARM_INFO]);

            // 多発解除された警報情報が警報キャッシュ上に存在する場合
            if (alarmInfo != null) {

                // 比較の結果、発生警報IDが非更新でかつ、復旧警報が非表示の場合
                if (latestGenId == eventParameters.getGenIdList()[FIRST_CACHE_ALARM_INFO]
                        && latestAlarmInfo.getRestConfirmDispFlg() != ConfirmDispFlgConstants.DISP_YES) {

                    // CWK2-0117 MA 追加開始
                    // 発生警報が非表示なケースがあるので、表示対象の警報なら既存の警報情報を取得する
                    if (latestAlarmInfo.getGenConfirmDispFlg() == ConfirmDispFlgConstants.DISP_YES) {
                        bufferAlarmInfoList.add(setConfirmAlarmDetailAlarmInfo(alarmInfo));
                    }
                    // CWK2-0117 MA 追加終了

                    return bufferAlarmInfoList;
                }

                if (alarmInfo.getRestConfirmDispFlg() == ConfirmDispFlgConstants.DISP_YES) {
                    // 比較の結果、既存の警報の復旧情報が表示の場合

                    // 既存の警報情報を取得
                    bufferAlarmInfoList.add(setConfirmAlarmDetailAlarmInfo(alarmInfo));
                }
            }

            // 多発解除された警報情報の発生警報IDと最新警報情報の発生警報IDが一致せず、
            // 確認画面表示フラグの発生、復旧のどちらかが表示の場合
            if (eventParameters.getGenIdList()[FIRST_CACHE_ALARM_INFO] != latestGenId
                    && latestAlarmInfo.isDispConfirmAlarm()) {

                // 最新の警報情報を取得
                bufferAlarmInfoList.add(setConfirmAlarmDetailAlarmInfo(latestAlarmInfo));
            }
        }
        return bufferAlarmInfoList;
    }

    /**
     * <p>[概 要] 警報情報の計測値情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param alarmInfo 警報キャッシュから取得した警報情報
     * @return 警報確認詳細機能で使用する警報情報
     */
    private ConfirmAlarmDetailAlarmInfo setConfirmAlarmDetailAlarmInfo(AlarmInfo alarmInfo) {

        // 警報確認詳細機能で使用する警報情報を生成
        ConfirmAlarmDetailAlarmInfo confirmAlarmDetailAlarmInfo = new ConfirmAlarmDetailAlarmInfo();
        // 計測値情報を格納するリスト
        List measList = new ArrayList();
        // 発生の計測値情報格納用変数
        ConfirmAlarmDetailMeasValInfo genAlarmMeasValInfo = null;
        // 復旧の計測値情報格納用変数
        ConfirmAlarmDetailMeasValInfo restAlarmMeasValInfo = null;

        // 警報情報の発生警報ID
        confirmAlarmDetailAlarmInfo.setGenId(alarmInfo.getGenId());
        // 警報情報の復旧警報ID
        confirmAlarmDetailAlarmInfo.setRestId(alarmInfo.getRestId());
        // 警報情報のＭ系・簡易ＲＥ識別フラグ
        confirmAlarmDetailAlarmInfo.setMbFlg(alarmInfo.getMbFlg());
        // 警報情報の発生・復旧識別
        confirmAlarmDetailAlarmInfo.setGenRestDisting(alarmInfo.getGenRestDisting());
        // 警報情報の警報内容CD
        confirmAlarmDetailAlarmInfo.setKeihouCd(alarmInfo.getKeihouCd());
        // 警報情報の警報内容名称
        confirmAlarmDetailAlarmInfo.setKeihouNm(alarmInfo.getKeihouNm());
        // 警報情報の警報種別CD
        confirmAlarmDetailAlarmInfo.setKeihousbtCd(alarmInfo.getKeihousbtCd());
        // 警報情報の警報種別名称
        confirmAlarmDetailAlarmInfo.setKeihousbtNm(alarmInfo.getKeihousbtNm());
        // 警報情報の警報識別CD
        confirmAlarmDetailAlarmInfo.setKeihoSibtCd(alarmInfo.getKeihoSibtCd());
        // 警報情報の警報識別詳細CD
        confirmAlarmDetailAlarmInfo.setKeihoSistCd(alarmInfo.getKeihoSistCd());
        // 警報情報の対応分類CD
        confirmAlarmDetailAlarmInfo.setTaioubunruiCd(alarmInfo.getTaioubunruiCd());
        // 警報情報の対応分類名称
        confirmAlarmDetailAlarmInfo.setTaioubunruiNm(alarmInfo.getTaioubunruiNm());
        // 警報情報の共有フラグ
        confirmAlarmDetailAlarmInfo.setKyoyuFlg(alarmInfo.getKyoyuFlg());
        // 警報情報の警報日時識別(発生)
        confirmAlarmDetailAlarmInfo.setGenKeihoDtSbt(alarmInfo.getGenKeihoDtSbt());
        // 警報情報の警報日時識別(復旧)
        confirmAlarmDetailAlarmInfo.setRestKeihoDtSbt(alarmInfo.getRestKeihoDtSbt());
        // 警報情報の遠隔試験中フラグ
        confirmAlarmDetailAlarmInfo.setEnsikenFlg(alarmInfo.getEnsikenFlg());
        // 警報情報の多発警報マスク中フラグ
        confirmAlarmDetailAlarmInfo.setManyMaskFlg(alarmInfo.getManyMaskFlg());
        // 警報情報の最新多発警報マスク中フラグ
        confirmAlarmDetailAlarmInfo.setNewestManyMaskFlg(alarmInfo.getNewestManyMaskFlg());
        // CWK2-0144 PT2 追加開始
        // 警報情報の診断情報採取状態フラグ
        confirmAlarmDetailAlarmInfo.setShindanStateFlg(alarmInfo.getShindanStateFlg());
        // CWK2-0144 PT2 追加終了
        // 警報情報の設定値識別CD1
        confirmAlarmDetailAlarmInfo.setSetteisbtCd1(alarmInfo.getSetteisbtCd1());
        // 警報情報の時間しきい値1
        confirmAlarmDetailAlarmInfo.setTm1Value(alarmInfo.getTm1Value());
        // 警報情報の設定値識別CD2
        confirmAlarmDetailAlarmInfo.setSetteisbtCd2(alarmInfo.getSetteisbtCd2());
        // 警報情報の時間しきい値2
        confirmAlarmDetailAlarmInfo.setTm2Value(alarmInfo.getTm2Value());
        //CW22-0271SI 削除開始
        //CW22-0275SI 追加開始
        // 警報情報の自動配信対象フラグ
        //confirmAlarmDetailAlarmInfo.setJidouHaisintsFlg(alarmInfo.getAutoPblsTargetFlg());
        //CW22-0275SI 追加終了
        //CW22-0271SI 削除終了
        // 警報情報の監視装置ID
        confirmAlarmDetailAlarmInfo.setSotiId(alarmInfo.getSotiId());
        // 警報情報の設置フロアCD
        confirmAlarmDetailAlarmInfo.setFloorCd(alarmInfo.getFloorCd());
        // 警報情報の設置フロア名称
        confirmAlarmDetailAlarmInfo.setFloorNm(alarmInfo.getFloorNm());
        // 警報情報の機器品名CD
        confirmAlarmDetailAlarmInfo.setKikiCd(alarmInfo.getKikiCd());
        // 警報情報の監視装置名称（共通）
        confirmAlarmDetailAlarmInfo.setSotNm1(alarmInfo.getSotNm1());
        // 警報情報の監視装置名称（個別）
        confirmAlarmDetailAlarmInfo.setSotNm2(alarmInfo.getSotNm2());
        // 警報情報の号器
        confirmAlarmDetailAlarmInfo.setGoki(alarmInfo.getGoki());
        // 警報情報のユニット数
        confirmAlarmDetailAlarmInfo.setUnitSu(alarmInfo.getUnitSu());
        // 警報情報の監視設備資産管理会社CD
        confirmAlarmDetailAlarmInfo.setSSisnkaiCd(alarmInfo.getSSisnkaiCd());
        // 警報情報の監視設備資産管理会社名称
        confirmAlarmDetailAlarmInfo.setSSisnkaiNm(alarmInfo.getSSisnkaiNm());
        // 警報情報の資産管理事業所CD
        confirmAlarmDetailAlarmInfo.setSisnjgshCd(alarmInfo.getSisnjgshCd());
        // 警報情報の資産管理事業所名称
        confirmAlarmDetailAlarmInfo.setSisnjgshNm(alarmInfo.getSisnjgshNm());
        // CW32-0466SI 追加開始
        // 警報情報の装置特異情報フラグ
        confirmAlarmDetailAlarmInfo.setSotiTokuiFlg(alarmInfo.getSotiTokuInfoFlg());
        // 警報情報の警報特異情報フラグ
        confirmAlarmDetailAlarmInfo.setKeihoTokuiFlg(alarmInfo.getKeihoTokuInfoFlg());
        // CW32-0466SI 追加終了

        // 発生情報を表示する場合
        if (alarmInfo.isDispConfirmAlarm()) {

            // 警報情報の診断グループ識別
            // 診断グループ識別（発生）が設定されている場合
            if (alarmInfo.getGenShindanG() != null) {
                // 警報情報の診断グループ識別（発生）を設定
                confirmAlarmDetailAlarmInfo.setShindanG(alarmInfo.getGenShindanG());
            }

            // 確認画面表示フラグ（復旧）の場合
            if (alarmInfo.getRestConfirmDispFlg() == ConfirmDispFlgConstants.DISP_YES) {

                // 警報情報のRE試験中フラグ（復旧）を設定
                confirmAlarmDetailAlarmInfo.setResikenFlg(alarmInfo.getRestResikenFlg());
                // 警報情報の装置試験中フラグ（復旧）を設定
                confirmAlarmDetailAlarmInfo.setSikenFlg(alarmInfo.getRestSikenFlg());
                // 警報情報の新設中試験モードフラグ（復旧）を設定
                confirmAlarmDetailAlarmInfo.setSinsetuFlg(alarmInfo.getRestSinsetuFlg());
                // 警報情報の対応中フラグ（復旧）を設定
                confirmAlarmDetailAlarmInfo.setTaiocyuFlg(alarmInfo.getRestTaiocyuFlg());
                // 抑止解除種別CD（復旧）を設定
                confirmAlarmDetailAlarmInfo.setYokukaiSbtCd(alarmInfo.getRestYokukaiSbtCd());
                //CW22-0271SI 追加開始
                // 警報情報の自動配信対象フラグ(復旧)を設定
                confirmAlarmDetailAlarmInfo.setJidouHaisintsFlg(alarmInfo.getRestAutoPblsTargetFlg());
                //CW22-0271SI 追加終了

            // 確認画面表示フラグ（発生）の場合
            } else {

                // 警報情報のRE試験中フラグ（発生）を設定
                confirmAlarmDetailAlarmInfo.setResikenFlg(alarmInfo.getGenResikenFlg());
                // 警報情報の装置試験中フラグ（発生）を設定
                confirmAlarmDetailAlarmInfo.setSikenFlg(alarmInfo.getGenSikenFlg());
                // 警報情報の新設中試験モードフラグ（発生）を設定
                confirmAlarmDetailAlarmInfo.setSinsetuFlg(alarmInfo.getGenSinsetuFlg());
                // 警報情報の対応中フラグ（発生）を設定
                confirmAlarmDetailAlarmInfo.setTaiocyuFlg(alarmInfo.getGenTaiocyuFlg());
                // 抑止解除種別CD（発生）を設定
                confirmAlarmDetailAlarmInfo.setYokukaiSbtCd(alarmInfo.getGenYokukaiSbtCd());
                //CW22-0271SI 追加開始
                // 警報情報の自動配信対象フラグ(発生)を設定
                confirmAlarmDetailAlarmInfo.setJidouHaisintsFlg(alarmInfo.getGenAutoPblsTargetFlg());
                //CW22-0271SI 追加終了
            }

            // 警報情報の警報発生日時
            confirmAlarmDetailAlarmInfo.setAlarmGenDt(alarmInfo.getAlarmGenDt());
            // 警報情報の確認画面表示フラグ(発生)
            confirmAlarmDetailAlarmInfo.setGenConfirmDispFlg(alarmInfo.getGenConfirmDispFlg());
            // 警報情報に紐付く発生計測値情報を格納するリストを取得
            List genMeasValInfoList = alarmInfo.getGenMeasValInfoList();
            // 発生計測値情報の件数を取得
            int genMeasValInfoListCount = genMeasValInfoList.size();

            if (genMeasValInfoList != null) {
                measList = new ArrayList();

                if (genMeasValInfoListCount > 0) {

                    // 件数分だけ発生計測値情報を取得
                    for (int j = 0; j < genMeasValInfoListCount; j++) {

                        MeasValInfo genMeasValInfo = (MeasValInfo) genMeasValInfoList.get(j);

                        // 発生計測値情報格納用クラスのインスタンス生成
                        genAlarmMeasValInfo = new ConfirmAlarmDetailMeasValInfo();

                        // 発生計測値情報を設定
                        genAlarmMeasValInfo = setMeasValInfo(genMeasValInfo,
                                                             genAlarmMeasValInfo,
                                                             confirmAlarmDetailAlarmInfo.getSotiIfCd());

                        // 計測値情報取得メソッドの引数を設定
                        MeasureValueUtil.MeasureValueParameters params
                            = this.setMeasPrameters(genAlarmMeasValInfo,
                                    confirmAlarmDetailAlarmInfo.getTm1Value(),
                                    confirmAlarmDetailAlarmInfo.getTm2Value(),
                                    confirmAlarmDetailAlarmInfo.getKeihoSibtCd());

                        // テーブル表示用の計測内容名称の取得
                        String[] genMeasNm = MeasureValueUtil.measureContent(params);
                        // テーブル表示用の計測値の取得
                        String[] genMeasVal = MeasureValueUtil.measureValue(params);

                        // 発生計測値情報のテーブル表示用計測内容名称
                        genAlarmMeasValInfo.setTableMeasNm(genMeasNm[0]);
                        // 発生計測値情報のテーブル表示用計測値
                        genAlarmMeasValInfo.setTableMeasVal(genMeasVal[0]);

                        // 警報情報の発生計測値情報の設定
                        measList.add(genAlarmMeasValInfo);
                        confirmAlarmDetailAlarmInfo.setGenMeasValInfoList(measList);

                        // １件目のみ計測値リストを設定
                        confirmAlarmDetailAlarmInfo.getGenMeasValList().add(genAlarmMeasValInfo);

                        // 計測値情報が2件存在する場合
                        if (genMeasNm[1] != null) {

                            // 発生計測値情報格納用クラスのインスタンス生成
                            genAlarmMeasValInfo = new ConfirmAlarmDetailMeasValInfo();

                            // 発生計測値情報を設定
                            genAlarmMeasValInfo = setMeasValInfo(genMeasValInfo,
                                                                 genAlarmMeasValInfo,
                                                                 confirmAlarmDetailAlarmInfo.getSotiIfCd());

                            // 発生計測値情報のテーブル表示用計測内容名称を設定
                            genAlarmMeasValInfo.setTableMeasNm(genMeasNm[1]);
                            // 発生計測値情報のテーブル表示用計測値を設定
                            genAlarmMeasValInfo.setTableMeasVal(genMeasVal[1]);

                            // 警報情報の発生計測値情報の設定
                            measList.add(genAlarmMeasValInfo);
                            confirmAlarmDetailAlarmInfo.setGenMeasValInfoList(measList);
                        }
                    }

                } else {

                    // 確認画面表示フラグが "発生" または "発生復旧" の場合
                    if (alarmInfo.getGenRestDisting() == GenRestDistingConstants.GENERATING
                            || alarmInfo.getGenRestDisting() == GenRestDistingConstants.GEN_AND_REST) {

                        MeasureValueUtil.MeasureValueParameters params = createMeasureValueParameters(
                                alarmInfo.getKeihoSibtCd(),
                                alarmInfo.getSotiIfCd(),
                                alarmInfo.getSetteisbtCd1(),
                                alarmInfo.getTm1Value(),
                                alarmInfo.getSetteisbtCd2(),
                                alarmInfo.getTm2Value());

                        // テーブル表示用の計測内容名称の取得
                        String[] genMeasNm = MeasureValueUtil.measureContent(params);
                        // テーブル表示用の計測値の取得
                        String[] genMeasVal = MeasureValueUtil.measureValue(params);

                        for (int j = 0; j < genMeasNm.length; j++) {
                            if (genMeasNm[j] == null || genMeasVal[j] == null) {
                                continue;
                            }
                            // 発生計測値情報格納用クラスのインスタンス生成
                            genAlarmMeasValInfo = new ConfirmAlarmDetailMeasValInfo();
                            // 発生計測値情報のテーブル表示用計測内容名称
                            genAlarmMeasValInfo.setTableMeasNm(genMeasNm[j]);
                            // 発生計測値情報のテーブル表示用計測値
                            genAlarmMeasValInfo.setTableMeasVal(genMeasVal[j]);

                            // 警報情報の発生計測値情報の設定
                            measList.add(genAlarmMeasValInfo);
                            confirmAlarmDetailAlarmInfo.setGenMeasValInfoList(measList);
                        }
                    }
                }
            }
        }

        // 復旧情報を表示する場合
        if (alarmInfo.getRestConfirmDispFlg() == ConfirmDispFlgConstants.DISP_YES) {

            // 診断グループ識別（復旧）が設定されている場合
            if (alarmInfo.getRestShindanG() != null) {

                // 警報情報の診断グループ識別（復旧）を設定
                confirmAlarmDetailAlarmInfo.setShindanG(alarmInfo.getRestShindanG());
            }
            // 警報情報の警報復旧日時
            confirmAlarmDetailAlarmInfo.setAlarmRestDt(alarmInfo.getAlarmRestDt());
            // 警報情報の確認画面表示フラグ(復旧)
            confirmAlarmDetailAlarmInfo.setRestConfirmDispFlg(alarmInfo.getRestConfirmDispFlg());
            // 警報情報に紐付く復旧計測値情報を格納するリストを取得
            List restMeasValInfoList = alarmInfo.getRestMeasValInfoList();
            // 復旧計測値情報の件数を取得
            int restMeasValInfoListCount = restMeasValInfoList.size();

            if (restMeasValInfoList != null) {
                measList = new ArrayList();

                if (restMeasValInfoListCount > 0) {

                    // 件数分だけ復旧計測値情報を取得
                    for (int k = 0; k < restMeasValInfoListCount; k++) {

                        MeasValInfo restMeasValInfo = (MeasValInfo) restMeasValInfoList.get(k);

                        // 復旧計測値情報格納用クラスのインスタンス生成
                        restAlarmMeasValInfo = new ConfirmAlarmDetailMeasValInfo();

                        // 復旧計測値情報を設定
                        restAlarmMeasValInfo = setMeasValInfo(restMeasValInfo,
                                                              restAlarmMeasValInfo,
                                                              confirmAlarmDetailAlarmInfo.getSotiIfCd());

                        // 計測値情報取得メソッドの引数を設定
                        MeasureValueUtil.MeasureValueParameters params
                            = this.setMeasPrameters(restAlarmMeasValInfo,
                                    confirmAlarmDetailAlarmInfo.getTm1Value(),
                                    confirmAlarmDetailAlarmInfo.getTm2Value(),
                                    confirmAlarmDetailAlarmInfo.getKeihoSibtCd());

                        // テーブル表示用の計測内容名称の取得
                        String[] restMeasNm = MeasureValueUtil.measureContent(params);
                        // テーブル表示用の計測値の取得
                        String[] restMeasVal = MeasureValueUtil.measureValue(params);

                        // 発生計測値情報のテーブル表示用計測内容名称
                        restAlarmMeasValInfo.setTableMeasNm(restMeasNm[0]);
                        // 発生計測値情報のテーブル表示用計測値
                        restAlarmMeasValInfo.setTableMeasVal(restMeasVal[0]);

                        // 警報情報の復旧計測値情報の設定
                        measList.add(restAlarmMeasValInfo);
                        confirmAlarmDetailAlarmInfo.setRestMeasValInfoList(measList);

                        // １件目のみ計測値リストを設定
                        confirmAlarmDetailAlarmInfo.getRestMeasValList().add(restAlarmMeasValInfo);

                        // 計測値情報が2件存在する場合
                        if (restMeasNm[1] != null) {

                            // 復旧計測値情報格納用クラスのインスタンス生成
                            restAlarmMeasValInfo = new ConfirmAlarmDetailMeasValInfo();

                            // 復旧計測値情報を設定
                            restAlarmMeasValInfo = setMeasValInfo(restMeasValInfo,
                                                                  restAlarmMeasValInfo,
                                                                  confirmAlarmDetailAlarmInfo.getSotiIfCd());

                            // 発生計測値情報のテーブル表示用計測内容名称
                            restAlarmMeasValInfo.setTableMeasNm(restMeasNm[1]);
                            // 発生計測値情報のテーブル表示用計測値
                            restAlarmMeasValInfo.setTableMeasVal(restMeasVal[1]);

                            // 警報情報の復旧計測値情報の設定
                            measList.add(restAlarmMeasValInfo);
                            confirmAlarmDetailAlarmInfo.setRestMeasValInfoList(measList);
                        }
                    }
                } else {

                    // 確認画面表示フラグが "復旧" または "発生復旧" の場合
                    if (alarmInfo.getGenRestDisting() == GenRestDistingConstants.RESTORATION
                            || alarmInfo.getGenRestDisting() == GenRestDistingConstants.GEN_AND_REST) {

                        MeasureValueUtil.MeasureValueParameters params = createMeasureValueParameters(
                                alarmInfo.getKeihoSibtCd(),
                                alarmInfo.getSotiIfCd(),
                                alarmInfo.getSetteisbtCd1(),
                                alarmInfo.getTm1Value(),
                                alarmInfo.getSetteisbtCd2(),
                                alarmInfo.getTm2Value());

                        // テーブル表示用の計測内容名称の取得
                        String[] restMeasNm = MeasureValueUtil.measureContent(params);
                        // テーブル表示用の計測値の取得
                        String[] restMeasVal = MeasureValueUtil.measureValue(params);

                        for (int j = 0; j < restMeasNm.length; j++) {
                            if (restMeasNm[j] == null || restMeasVal[j] == null) {
                                continue;
                            }

                            // 復旧計測値情報格納用クラスのインスタンス生成
                            restAlarmMeasValInfo = new ConfirmAlarmDetailMeasValInfo();
                            // 発生計測値情報のテーブル表示用計測内容名称
                            restAlarmMeasValInfo.setTableMeasNm(restMeasNm[j]);
                            // 発生計測値情報のテーブル表示用計測値
                            restAlarmMeasValInfo.setTableMeasVal(restMeasVal[j]);

                            // 警報情報の発生計測値情報の設定
                            measList.add(restAlarmMeasValInfo);
                            confirmAlarmDetailAlarmInfo.setRestMeasValInfoList(measList);
                        }
                    }
                }
            }
        }

        if (MHH.isDebug()) {
            MHH.debug("confirmAlarmDetailAlarmInfo：" + confirmAlarmDetailAlarmInfo);
        }
        return confirmAlarmDetailAlarmInfo;
    }

    /**
     * <p>[概 要] 警報情報の計測値情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param measValInfo 警報情報の計測値情報
     * @param confirmAlarmDetailMeasValInfo 警報確認詳細の計測値情報
     * @param sotiIfCd 設備IF種別
     * @return 警報確認詳細の計測値情報
     */
    private ConfirmAlarmDetailMeasValInfo setMeasValInfo(MeasValInfo measValInfo,
                                                          ConfirmAlarmDetailMeasValInfo confirmAlarmDetailMeasValInfo,
                                                          int sotiIfCd) {

        // 計測内容CD
        confirmAlarmDetailMeasValInfo.setKeisokuCd(measValInfo.getKeisokuCd());
        // 計測内容名称
        confirmAlarmDetailMeasValInfo.setKeisokuNm(measValInfo.getKeisokuNm());
        // 計測値
        confirmAlarmDetailMeasValInfo.setKeisoku(measValInfo.getKeisoku());
        // 極性
        confirmAlarmDetailMeasValInfo.setKyokusei(measValInfo.getKyokusei());
        // 計測単位名称
        confirmAlarmDetailMeasValInfo.setKeisokutaniNm(measValInfo.getKeisokutaniNm());
        // しきい値設定値
        confirmAlarmDetailMeasValInfo.setSikiValue(measValInfo.getSikiValue());
        // 計測端子種別CD
        confirmAlarmDetailMeasValInfo.setKeisokutansisbtCd(measValInfo.getKeisokutansisbtCd());
        // 計測値エラーコード
        confirmAlarmDetailMeasValInfo.setKeisokuErrCd(measValInfo.getKeisokuErrCd());
        // 設定値識別CD
        confirmAlarmDetailMeasValInfo.setSetteisbtCd(measValInfo.getSetteisbtCd());
        // 設定値識別名称
        confirmAlarmDetailMeasValInfo.setSetteisbtNm(measValInfo.getSetteisbtNm());
        // 設備I/F種別
        confirmAlarmDetailMeasValInfo.setSotiIfCd(sotiIfCd);

        return confirmAlarmDetailMeasValInfo;
    }

    /**
     * <p>[概 要] 計測値取得用の引数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param measInfo 計測値情報
     * @param tm1Value 時間しきい値1
     * @param tm2Value 時間しきい値2
     * @param keihoSibtCd 警報識別CD
     * @return 計測値取得用の引数
     */
    private MeasureValueParameters setMeasPrameters(ConfirmAlarmDetailMeasValInfo measInfo,
                                                     int tm1Value,
                                                     int tm2Value,
                                                     int keihoSibtCd) {

        MeasureValueUtil.MeasureValueParameters params
            = new MeasureValueUtil.MeasureValueParameters();

        // 計測内容名称設定
        params.setKeisokuNm(measInfo.getKeisokuNm());
        // 計測値設定
        params.setMeasValue(measInfo.getKeisoku());
        // 極性設定
        params.setPoleMark(measInfo.getKyokusei());
        // 計測単位名称設定
        params.setUnit(measInfo.getKeisokutaniNm());
        // しきい値設定値設定
        params.setSikiValue(measInfo.getSikiValue());
        // 計測端子種別CD
        params.setKeisokutansisbtCd(measInfo.getKeisokutansisbtCd());
        // 計測値エラーコード
        params.setMeasValueErrorCd(measInfo.getKeisokuErrCd());
        // 設定値識別名称
        params.setSetteisbtNm(measInfo.getSetteisbtNm());
        // 警報識別CD
        params.setKeihoSibtCd(keihoSibtCd);
        // 設備I/F種別
        params.setEquipIFKind(measInfo.getSotiIfCd());
        // 時間しきい値1設定値
        params.setTm1Value(tm1Value);
        // 時間しきい値2設定値
        params.setTm2Value(tm2Value);

        return params;
    }

    /**
     * <p>[概 要] 時間しきい値計測値取得用の引数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param keihoSibtCd 警報識別CD
     * @param sotiIfCd 設備I/F CD
     * @param setteisbtCd1 設定値識別CD1
     * @param tm1Value 時間しきい値1
     * @param setteisbtCd2 設定値識別CD2
     * @param tm2Value 時間しきい値2
     * @return 計測値取得用の引数
     */
    private MeasureValueParameters createMeasureValueParameters(
            int keihoSibtCd,
            int sotiIfCd,
            int setteisbtCd1,
            int tm1Value,
            int setteisbtCd2,
            int tm2Value) {

        MeasureValueUtil.MeasureValueParameters params = new MeasureValueUtil.MeasureValueParameters();

        // 計測単位名称
        params.setUnit("H");
        // 計測端子種別CD
        params.setKeisokutansisbtCd(KeisokuTansiSbtCdConstants.TIME);
        // 計測値エラーコード
        params.setMeasValueErrorCd(KeisokuErrCdConstants.NORMAL);

        // 警報識別CD
        params.setKeihoSibtCd(keihoSibtCd);
        // 設備I/F種別
        params.setEquipIFKind(sotiIfCd);
        // 設定値識別ＣＤ１
        params.setSetteisbtCd1(setteisbtCd1);
        // 時間しきい値1設定値
        params.setTm1Value(tm1Value);
        // 設定値識別ＣＤ２
        params.setSetteisbtCd2(setteisbtCd2);
        // 時間しきい値2設定値
        params.setTm2Value(tm2Value);

        return params;
    }
}

/*
 * $Log: ManyAlrmMskUnLockCacheReader.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
