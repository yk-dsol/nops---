package jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.initialloading;

// CWK2-0314PT2 削除行
//import java.util.List;

import jp.co.ntt_f.ops.client.monitoring.monitoring.common.ConfirmAlarmDispJuge;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.constants.GenRestDistingConstants;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.AbstractAlarmDetailCacheWriter;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.AlarmInfo;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.BillInfo;
// CWK2-0314PT2 削除行
//import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.ManyAlarmMaskInfo;
import jp.co.ntt_f.ops.common.constants.EnsikenFlgConstants;
import jp.co.ntt_f.ops.common.constants.HeHuFlgConstants;
import jp.co.ntt_f.ops.common.constants.HoudenFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihoMskcFlgConstants;
// CWK2-0314PT2 削除行
//import jp.co.ntt_f.ops.common.constants.ManyMaskFlgConstants;
import jp.co.ntt_f.ops.common.constants.TidenMskcFlgConstants;
import jp.co.ntt_f.ops.common.constants.YokukaiSbtCdConstants;
import jp.co.ntt_f.ops.message.cs.common.AlarmDetailBO;

/**
 * <p>[概 要] 初期ロード確認警報電文のライターです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/04/26 CWK2-0173 SI4 対応。
 *            2006/05/08 CWK2-0228 SI4 対応。
 *            2006/05/15 CWK2-0273 SI4 対応。
 *            2006/07/06 CWK2-0314 PT2 対応。
 *            2007/04/09 CW22-0270SI 対応。
 *            2007/11/03 v3_1-23 変更。</p>
 *            2007/12/12 v3_2-365 変更。</p>
 *            2010/10/01 故障管理ID:0001112 対応</p>
 * <p>Copyright(c) 2005,2010 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大畑 康一
 * @author 2006/04/26 原口 雅則 CWK2-0173 SI4 バグ修正
 * @author 2006/05/08 梶村 健太 CWK2-0228 SI4 バグ修正
 * @author 2006/05/15 原口 雅則 CWK2-0273 SI4 バグ修正
 * @author 2006/07/06 梶村 健太 CWK2-0314 PT2 バグ修正
 * @author 2007/04/09 田中 壮一 CW22-0270SI バグ修正
 * @author 2007/11/03 方 頴慧 v3_1-23 変更
 * @author 2007/12/12 方 頴慧 v3_2-365 変更
 * @author 2010/10/01 方 頴慧 故障管理ID:0001112 対応
 */
public final class ConfirmAlarmCacheWriter extends AbstractAlarmDetailCacheWriter {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ConfirmAlarmCacheWriter.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public ConfirmAlarmCacheWriter() {
    }

    /**
     * <p>[概 要] 警報毎の書き込み処理を行います。</p>
     * <p>[詳 細] 初期ロードの確認警報に特化した処理です。</p>
     * <p>[備 考] 特にありません。</p>
     * @param billInfo 警報キャッシュのビル情報オブジェクト
     * @param alarmDetailBO 警報個別オブジェクト
     * @param messageKind 電文種別
     */
    //CW22-0270SI 修正開始
    //protected void doWriteProcess(BillInfo billInfo,
    //                              AlarmDetailBO alarmDetailBO) {
    protected void doWriteProcess(BillInfo billInfo,
            AlarmDetailBO alarmDetailBO,
            int messageKind) {
    //CW22-0270SI 修正終了

        // 警報情報オブジェクト定義
        AlarmInfo alarmInfo = null;

        // マスク解除処理呼び出し
        clearMaskFlg(alarmDetailBO);
        // CWK2-0314PT2 削除開始
        //// 多発警報マスク中解除処理呼び出し
        //clearManyMaskFlg(alarmDetailBO);
        // CWK2-0314PT2 削除終了

        // 警報キャッシュから発生警報IDに該当する警報情報取得
        alarmInfo = billInfo.findAlarmInfoAt(alarmDetailBO.getGenId());

        // 発生･復旧識別判定
        if (alarmDetailBO.getHeHuFlg() == HeHuFlgConstants.GENERATING) {
            //-----------------------------
            // 発生の場合、発生警報処理
            //-----------------------------

            // 通信異常マスク中フラグ設定処理
            setTushincFlg(alarmDetailBO);

            // CWK2-0228SI4 削除開始
            //// 発生中警報情報の地気端子種別項目加算処理
            //billInfo.getUdgenAlarmInfo().incrementTikitansi(alarmDetailBO.getTikitansisbtCd(),
            //                                                alarmDetailBO.getSotiId());
            // CWK2-0228SI4 削除終了

            if (alarmInfo == null) {
                // 既存の警報情報が存在しなかった場合(新規警報)

                // 警報情報オブジェクト生成
                alarmInfo = new AlarmInfo();

                // 発生警報ID設定
                alarmInfo.setGenId(alarmDetailBO.getGenId());
                // 発生･復旧識別に"発生"設定
                alarmInfo.setGenRestDisting(GenRestDistingConstants.GENERATING);

                // 確認画面表示フラグ(発生)設定処理(警報確認に表示する警報判定)
                // CWK2-0314PT2 修正開始
                //if (ConfirmAlarmDispJuge.isDispAlarm(alarmDetailBO)
                //        & isDispManyAlarmMask(billInfo, alarmDetailBO, true)) {
                if (ConfirmAlarmDispJuge.isDispAlarm(alarmDetailBO)) {
                // CWK2-0314PT2 修正終了

                    // 表示する警報

                    // 確認画面表示フラグ（発生）に"表示する"を設定
                    setIncUncnfirmdArmInf(billInfo, alarmInfo, alarmDetailBO);

                } else {
                    // 表示しない警報の場合

                    // 確認画面表示フラグ（発生）に"表示しない"を設定
                    setDecUncnfirmdArmInf(billInfo, alarmInfo, alarmDetailBO);
                }

                // 発生中画面表示フラグに"表示しない"を設定
                setDecUdgenArmInf(billInfo, alarmInfo, alarmDetailBO);

                // 共通警報情報書き込み処理呼び出し
                writeCommonAlarmInfo(alarmInfo, alarmDetailBO);
                // 初期情報の書き込み処理呼び出し
                writeOriginalAlarmInfo(alarmInfo, alarmDetailBO);
                // v3_2-365 追加開始
                // 装置特異情報有無フラグと警報特異情報有無フラグの書き込み処理
                writeTokuInfoFlgAlarmInfo(alarmInfo, alarmDetailBO);
                // v3_2-365 追加終了

                // ビル情報の警報情報リストに格納
                billInfo.getAlarmInfoList().add(alarmInfo);
            } else {
                // 既存の警報が存在した場合

                // 発生警報ID設定
                alarmInfo.setGenId(alarmDetailBO.getGenId());
                // 発生･復旧識別に"発生"設定
                alarmInfo.setGenRestDisting(GenRestDistingConstants.GENERATING);

                // 確認画面表示フラグ(発生)設定処理(警報確認に表示する警報判定)
                // CWK2-0314PT2 修正開始
                //if (ConfirmAlarmDispJuge.isDispAlarm(alarmDetailBO)
                //        & isDispManyAlarmMask(billInfo, alarmDetailBO, true)) {
                if (ConfirmAlarmDispJuge.isDispAlarm(alarmDetailBO)) {
                // CWK2-0314PT2 修正終了

                    // 表示する警報

                    // 確認画面表示フラグ（発生）に"表示する"を設定
                    setIncUncnfirmdArmInf(billInfo, alarmInfo, alarmDetailBO);

                } else {
                    // 表示しない警報の場合

                    // 確認画面表示フラグ（発生）に"表示しない"を設定
                    setDecUncnfirmdArmInf(billInfo, alarmInfo, alarmDetailBO);
                }
            }

            // 最新情報の書き込み処理呼び出し
            writeNewestAlarmInfo(alarmInfo, alarmDetailBO);
            // 発生情報の書き込み処理呼び出し
            writeGenAlarmInfo(alarmInfo, alarmDetailBO);
            // CWK2-0273 SI4 追加開始
            // 発生警報のフラグ情報書き込み処理呼び出し
            // CW22-0270SI 修正開始
            //writeGenAlarmFlagInfo(alarmInfo, alarmDetailBO);
            writeGenAlarmFlagInfo(alarmInfo, alarmDetailBO, messageKind);
            // CW22-0270SI 修正終了
            // CWK2-0273 SI4 追加終了
            // 計測値情報書き込み処理呼び出し
            writeMeasVal(alarmInfo.getGenMeasValInfoList(), alarmDetailBO.getMeasList());
        } else if (alarmDetailBO.getHeHuFlg() == HeHuFlgConstants.RESTORATION) {
            //-----------------------------
            // 復旧の場合、復旧警報処理
            //-----------------------------

            // CWK2-0228SI4 削除開始
            //// 発生中警報情報の地気端子種別項目減算処理
            //billInfo.getUdgenAlarmInfo().decrementTikitansi(alarmDetailBO.getTikitansisbtCd(),
            //                                                alarmDetailBO.getSotiId());
            // CWK2-0228SI4 削除終了

            // CWK2-0173 SI4 修正開始
            //// 発生警報ID設定
            //alarmInfo.setGenId(alarmDetailBO.getGenId());
            //// 復旧警報ID設定
            //alarmInfo.setRestId(alarmDetailBO.getRecvId());
            //
            //// 確認画面表示フラグ(復旧)設定処理(警報確認に表示する警報判定)
            //if (ConfirmAlarmDispJuge.isDispAlarm(alarmDetailBO)
            //        & isDispManyAlarmMask(billInfo, alarmDetailBO, false)) {
            //    // 表示する警報、
            //    // かつ多発警報マスク設定の対象警報で確認されていない警報の場合
            //    // (両者の処理を行いたい為、"&"を用いる)
            //
            //    // 発生・復旧識別が"発生"の場合
            //    if (alarmInfo.getGenRestDisting() == GenRestDistingConstants.GENERATING) {
            //        // 発生･復旧識別に"発生・復旧"設定
            //        alarmInfo.setGenRestDisting(GenRestDistingConstants.GEN_AND_REST);
            //    }
            //
            //    // 確認画面表示フラグ（復旧）に"表示する"を設定
            //    setIncUncnfirmdArmInf(billInfo, alarmInfo, alarmDetailBO);
            //} else {
            //    // 表示しない警報の場合
            //
            //    // 確認画面表示フラグ（復旧）に"表示しない"を設定
            //    setDecUncnfirmdArmInf(billInfo, alarmInfo, alarmDetailBO);
            //}

            if (alarmInfo == null) {
                // 既存の警報情報が存在しなかった場合(新規警報)

                // 警報情報オブジェクト生成
                alarmInfo = new AlarmInfo();

                // 発生警報ID設定
                alarmInfo.setGenId(alarmDetailBO.getGenId());
                // 復旧警報ID設定
                alarmInfo.setRestId(alarmDetailBO.getRecvId());
                // 発生･復旧識別に"復旧"設定
                alarmInfo.setGenRestDisting(GenRestDistingConstants.RESTORATION);

                // 確認画面表示フラグ(復旧)設定処理(警報確認に表示する警報判定)
                // CWK2-0314PT2 修正開始
                //if (ConfirmAlarmDispJuge.isDispAlarm(alarmDetailBO)
                //        & isDispManyAlarmMask(billInfo, alarmDetailBO, false)) {
                if (ConfirmAlarmDispJuge.isDispAlarm(alarmDetailBO)) {
                // CWK2-0314PT2 修正終了

                    // 表示する警報

                    // 確認画面表示フラグ（復旧）に"表示する"を設定
                    setIncUncnfirmdArmInf(billInfo, alarmInfo, alarmDetailBO);

                } else {
                    // 表示しない警報の場合

                    // 確認画面表示フラグ（復旧）に"表示しない"を設定
                    setDecUncnfirmdArmInf(billInfo, alarmInfo, alarmDetailBO);
                }

                // 発生中画面表示フラグに"表示しない"を設定
                setDecUdgenArmInf(billInfo, alarmInfo, alarmDetailBO);

                // 共通警報情報書き込み処理呼び出し
                writeCommonAlarmInfo(alarmInfo, alarmDetailBO);
                // 初期情報の書き込み処理呼び出し
                writeOriginalAlarmInfo(alarmInfo, alarmDetailBO);

                // ビル情報の警報情報リストに格納
                billInfo.getAlarmInfoList().add(alarmInfo);
            } else {
                // 既存の警報が存在した場合

                // 発生警報ID設定
                alarmInfo.setGenId(alarmDetailBO.getGenId());
                // 復旧警報ID設定
                alarmInfo.setRestId(alarmDetailBO.getRecvId());

                // 確認画面表示フラグ(復旧)設定処理(警報確認に表示する警報判定)
                // CWK2-0314PT2 修正開始
                //if (ConfirmAlarmDispJuge.isDispAlarm(alarmDetailBO)
                //        & isDispManyAlarmMask(billInfo, alarmDetailBO, false)) {
                if (ConfirmAlarmDispJuge.isDispAlarm(alarmDetailBO)) {
                // CWK2-0314PT2 修正終了

                    // 表示する警報

                    // 発生・復旧識別が"発生"の場合
                    if (alarmInfo.getGenRestDisting() == GenRestDistingConstants.GENERATING) {
                        // 発生･復旧識別に"発生・復旧"設定
                        alarmInfo.setGenRestDisting(GenRestDistingConstants.GEN_AND_REST);
                    }

                    // 確認画面表示フラグ（復旧）に"表示する"を設定
                    setIncUncnfirmdArmInf(billInfo, alarmInfo, alarmDetailBO);

                } else {
                    // 表示しない警報の場合

                    // 確認画面表示フラグ（復旧）に"表示しない"を設定
                    setDecUncnfirmdArmInf(billInfo, alarmInfo, alarmDetailBO);
                    //v3_1-23 追加開始
                    //対応分類付与警報数加算処理
                    setIncTaiouKindCnt(billInfo, alarmInfo, alarmDetailBO);
                    //v3_1-23 追加終了
                }
            }
            // CWK2-0173 SI4 修正終了
            //v3_1-23 追加開始
            //対応分類ＣＤ更新
            updateTaioubunruiCd(alarmInfo,alarmDetailBO);
            //v3_1-23 追加終了
            // 最新情報の書き込み処理呼び出し
            writeNewestAlarmInfo(alarmInfo, alarmDetailBO);
            // 復旧情報の書き込み処理呼び出し
            writeRestAlarmInfo(alarmInfo, alarmDetailBO);
            // CWK2-0273 SI4 追加開始
            // 復旧警報のフラグ情報書き込み処理呼び出し
            // CW22-0270SI 修正開始
            //writeRestAlarmFlagInfo(alarmInfo, alarmDetailBO);
            writeRestAlarmFlagInfo(alarmInfo, alarmDetailBO, messageKind);
            // CW22-0270SI 修正終了
            // CWK2-0273 SI4 追加終了
            // v3_2-365 追加開始
            // 装置特異情報有無フラグと警報特異情報有無フラグの書き込み処理
            writeTokuInfoFlgAlarmInfo(alarmInfo, alarmDetailBO);
            // v3_2-365 追加終了
            // 計測値情報書き込み処理呼び出し
            writeMeasVal(alarmInfo.getRestMeasValInfoList(), alarmDetailBO.getMeasList());
        }
    }

    /**
     * <p>[概 要] 抑止解除種別CDに値が設定されている場合、警報個別オブジェクトに対しマスクフラグを解除します。</p>
     * <p>[詳 細] 抑止解除種別CDに値が設定されていれば、以下のマスクフラグを全て解除します。
     *            <li>警報マスク中フラグ</li>
     *            <li>停電マスク中フラグ</li>
     *            <li>遠隔試験中フラグ</li>
     *            <li>放電マスク中フラグ</li>
     *            多発警報マスクはここでは何もしません。
     *            警報確認詳細画面で表示されないため、、抑止解除CDに「0：未設定を設定する。</p>
     * <p>[備 考] 特にありません。</p>
     * @param alarmDetailBO 警報個別オブジェクト
     */
    private void clearMaskFlg(AlarmDetailBO alarmDetailBO) {

        if (alarmDetailBO.getYokukaisbtCd() != YokukaiSbtCdConstants.NON_SETUP) {
            // 抑止解除種別CDが"未設定"以外の場合

            // 警報マスク中フラグ解除
            alarmDetailBO.setKeihoMskcFlg(KeihoMskcFlgConstants.NOMAL);
            // 停電マスク中フラグ解除
            alarmDetailBO.setTidenmskcFlg(TidenMskcFlgConstants.FLG_GENERAL);
            // 遠隔試験中フラグ解除
            alarmDetailBO.setEnsikenFlg(EnsikenFlgConstants.FLG_NON_TEST);
            // 放電マスク中フラグ解除
            alarmDetailBO.setHoudenFlg(HoudenFlgConstants.GENERAL);
            // 故障管理ID:0001112　追加開始
            // 抑止解除種別CD「０：未設定」する（警報確認詳細画面で解除情報を表示しないように）
            alarmDetailBO.setYokukaisbtCd(YokukaiSbtCdConstants.NON_SETUP);
            // 故障管理ID:0001112　追加終了
        }
    }

    ///**
    // * <p>[概 要] 警報個別オブジェクトに対し多発警報マスク中フラグを解除します。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * <P>[履 歴] CWK2-0314 PT2 バグ修正により削除
    // * @param alarmDetailBO 警報個別オブジェクト
    // */
    //private void clearManyMaskFlg(AlarmDetailBO alarmDetailBO) {
    //    // 多発警報マスク中フラグ解除
    //    alarmDetailBO.setManyMaskFlg(ManyMaskFlgConstants.NOT_MANY_MASK);
    //}

    ///**
    // * <p>[概 要] 多発警報マスク設定の対象警報か判定し、対象であれば多発警報マスクのフラグを
    // *            警報個別オブジェクトに対して設定します。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * <P>[履 歴] CWK2-0314 PT2 バグ修正により削除
    // * @param billInfo 警報キャッシュのビル情報オブジェクト
    // * @param alarmDetailBO 警報個別オブジェクト
    // * @param genOrRest true:発生警報の処理を行う場合 false:復旧警報の処理を行う場合
    // * @return 表示対象の場合true
    // */
    //private boolean isDispManyAlarmMask(BillInfo billInfo, AlarmDetailBO alarmDetailBO, boolean genOrRest) {
    //
    //  // 多発マスク設定情報リスト取得
    //  List manyAlarmInfoList = getManyAlarmMaskInfoList(billInfo.getBillId());
    //
    //  int manyAlarmInfoCount = manyAlarmInfoList.size();
    //  for (int i = 0; i < manyAlarmInfoCount; i++) {
    //      ManyAlarmMaskInfo manyAlarmMaskInfo = (ManyAlarmMaskInfo) manyAlarmInfoList.get(i);
    //
    //      if (genOrRest) {
    //          // 受信した警報が発生警報の場合
    //
    //          // マスク設定された警報かの判定
    //          if (alarmDetailBO.getGenId() == manyAlarmMaskInfo.getGenSaveAlarmId()) {
    //              // 発生警報IDと多発警報マスク情報の発生保持警報IDが等価の場合
    //
    //              // 警報個別オブジェクトの多発警報マスク中フラグに"マスク中"設定
    //              alarmDetailBO.setManyMaskFlg(ManyMaskFlgConstants.MANY_MASK);
    //              // 表示対象の警報とし、直ちに処理終了
    //              return true;
    //          }
    //
    //      } else {
    //          // 受信した警報が復旧警報の場合
    //
    //          // マスク設定された警報かの判定
    //          if (alarmDetailBO.getRecvId() == manyAlarmMaskInfo.getRestId()) {
    //              // 復旧警報IDと多発警報マスク情報の復旧警報IDが等価の場合
    //
    //              // 警報個別オブジェクトの多発警報マスク中フラグに"マスク中"設定
    //              alarmDetailBO.setManyMaskFlg(ManyMaskFlgConstants.MANY_MASK);
    //              // 表示対象の警報とし、直ちに処理終了
    //              return true;
    //
    //          }
    //      }
    //
    //      if (alarmDetailBO.getSotiId().equals(manyAlarmMaskInfo.getSotiId())
    //              && alarmDetailBO.getKeihousbtCd() == manyAlarmMaskInfo.getKeihousbtCd()
    //              && alarmDetailBO.getKeihouCd() == manyAlarmMaskInfo.getKeihouCd()
    //              && alarmDetailBO.getKeihoSibtCd() == manyAlarmMaskInfo.getKeihoSibtCd()
    //              && alarmDetailBO.getKeihoSistCd() == manyAlarmMaskInfo.getKeihoSistCd()) {
    //          // 警報個別オブジェクトが多発警報設定に該当する警報か判定
    //          // 監視装置IDが等価、かつ警報種別CDが等価、かつ警報内容CDが等価
    //          // かつ警報識別CDが等価、かつ警報識別詳細CDが等価の場合
    //
    //          // 警報個別オブジェクトの多発警報マスク中フラグに"マスク中"設定
    //          alarmDetailBO.setManyMaskFlg(ManyMaskFlgConstants.MANY_MASK);
    //          // 表示対象外の警報とし、直ちに処理終了
    //          return false;
    //      }
    //  }
    //
    //  // 多発警報マスクに該当しなければ、表示対象
    //  return true;
    //}
}

/*
 * $Log: ConfirmAlarmCacheWriter.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
