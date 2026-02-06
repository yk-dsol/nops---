package jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage;

import java.util.List;
//CW22-0127SI 修正開始
// CW22-0114SI 修正開始
//import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
//import jp.co.ntt_f.ops.common.constants.GykFlgConstants;
//import jp.co.ntt_f.ops.common.constants.KansiFlagConstants;
//import jp.co.ntt_f.ops.common.constants.UserDivCdConstants;
// CW22-0114SI 修正終了
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.PowerfailJudge;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.constants.AutoRestConstants;
// CW22-0333SI 追加行
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.constants.ConfirmedDeleteFlgConstants;
// CW22-0127SI 修正終了
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.constants.GenRestDistingConstants;
// CW22-0333SI 追加開始
import jp.co.ntt_f.ops.common.constants.HeHuFlgConstants;
import jp.co.ntt_f.ops.common.constants.MikakuFlgConstants;
// CW22-0333SI 追加終了
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.message.cs.common.PowerfailBO;
import jp.co.ntt_f.ops.message.cs.common.PowerfailDetailBO;

/**
 * <p>[概 要] ビル停電管理電文受信時の抽象ライタークラスです。</p>
 * <p>[詳 細] ビル停電管理電文を警報キャッシュに書き込むライタークラスは全てこのクラスを継承します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/01/22 v2_2-18 新規</p>
 * <p>[履 歴] 2007/03/06 CW22-0114 SI バグ対応</p>
 * <p>[履 歴] 2007/03/06 CW22-0126 SI バグ対応</p>
 * <p>[履 歴] 2007/03/09 CW22-0127 SI バグ対応</p>
 * <p>[履 歴] 2007/04/12 CW22-0308 SI バグ対応</p>
 * <p>[履 歴] 2007/04/24 CW22-0333 SI バグ対応</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/01/22 金 鍾煥 初版
 * @author 2007/03/06 金 鍾煥 CW22-0114SIバグ修正
 * @author 2007/03/06 金 鍾煥 CW22-0126SIバグ修正
 * @author 2007/03/09 金 鍾煥 CW22-0127SIバグ修正
 * @author 2007/04/12 原口 雅則 CW22-0308SIバグ対応
 * @author 2007/04/24 原口 雅則 CW22-0333SIバグ対応
 */
public abstract class AbstractPowerfailCacheWriter extends AbstractAlarmCacheWriter {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AbstractPowerfailCacheWriter.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected AbstractPowerfailCacheWriter() {
    }

    /**
     * <p>[概 要] ビル停電管理電文を警報キャッシュに書き込みます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param writeHelper ビル停電管理電文
     */
    public void writeCache(Object writeHelper) {

        // ビル停電管理電文にキャスト
        PowerfailBO powerfailBO = (PowerfailBO) writeHelper;
        // マップに格納されたビル情報取得
        BillInfo billInfo = getBillInfo(powerfailBO.getBillId());
        if (billInfo == null) {
            // ビル情報が存在しない場合
            billInfo = new BillInfo();
        }

        // ビル情報書き込み処理呼び出し
        writeBillInfo(billInfo, powerfailBO);

        // ビル停電管理詳細情報リスト取得
        List powerfailList = powerfailBO.getDetailList();

        // ビル停電管理詳細情報数分ループ
        int powerfailCount = powerfailList.size();
        for (int i = 0; i < powerfailCount; i++) {
            // ビル停電管理詳細情報取得
            PowerfailDetailBO powerfailDetailBO = (PowerfailDetailBO) powerfailList.get(i);

                //-------------------------------------
                // ビル停電管理詳細情報毎の書き込み処理
                //-------------------------------------
                doWriteProcess(billInfo, powerfailDetailBO);

        }

        //CW22-0126 削除開始
        ////未確認警報情報（停電）件数カウント処理
        //billInfo.getUnconfirmedArmInfo().powerfailCount(billInfo);
        //CW22-0126 削除終了
        // 警報キャッシュにビル情報を格納
        AlarmCache.getInstance().putBillInfo(billInfo.getBillId(), billInfo);

    }

    /**
     * <p>[概 要] ビル停電管理電文の情報を警報キャッシュに書き込む。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param billInfo 警報キャッシュのビル情報
     * @param powerfailBO ビル停電管理電文
     */
    protected void writeBillInfo(BillInfo billInfo, PowerfailBO powerfailBO) {
        //ブロック支店ＣＤ
        billInfo.setSitenCd(powerfailBO.getSitenCd());
        //ブロック支店名称
        billInfo.setSitenNm(powerfailBO.getSitenNm());
        //県域支店ＣＤ
        billInfo.setEigyoCd(powerfailBO.getEigyoCd());
        //県域支店名称
        billInfo.setEigyoNm(powerfailBO.getEigyoNm());
        //サービスセンタＣＤ
        billInfo.setScCd(powerfailBO.getScCd());
        //サービスセンタ名称
        billInfo.setScNm(powerfailBO.getScNm());
        //ビルＩＤ
        billInfo.setBillId(powerfailBO.getBillId());
        //ビル名称
        billInfo.setBillNm(powerfailBO.getBillNm());
        //ビル読み仮名
        billInfo.setBillKnm(powerfailBO.getBillKnm());
        //ビルランクＣＤ
        billInfo.setBlrankCd(powerfailBO.getBlrankCd());
        //ビルランク記号
        billInfo.setBillRk(powerfailBO.getBillRk());
        //監視資産管理会社
        billInfo.setKSisnkaiCd(powerfailBO.getKSisnkaiCd());
        //監視資産管理会社名称
        billInfo.setKSisnkaiNm(powerfailBO.getKSisnkaiNm());
        //特定作業中フラグ
        billInfo.setTokuteiOnFlg(powerfailBO.getTokuteiOnFlg());
        //受電形態
        billInfo.setReceivedType(powerfailBO.getReceivedType());
        //受電形態名称
        billInfo.setReceivedTypeNm(powerfailBO.getReceivedTypeNm());
        //業拡装置有無フラグ
        billInfo.setGyokakuFlg(powerfailBO.getGyokakuFlg());
    }

    /**
     * <p>[概 要] 共通初回ビル停電管理情報警報キャッシュ更新</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param powerfailInfo 警報キャッシュのビル情報・ビル停電管理情報
     * @param powerfailDetailBO ビル停電管理電文・ビル停電管理詳細情報
     */
    protected void writeCommonBillInfo(PowerfailInfo powerfailInfo, PowerfailDetailBO powerfailDetailBO) {
        //監視装置ＩＤを設定する
        powerfailInfo.setKansiId(powerfailDetailBO.getKansiId());
    }

    /**
     * <p>[概 要] 共通最新ビル停電管理情報警報キャッシュ更新</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param powerfailInfo 警報キャッシュのビル情報・ビル停電管理情報
     * @param powerfailDetailBO ビル停電管理電文・ビル停電管理詳細情報
     */
    protected void writeCommonPowerfailInfo(PowerfailInfo powerfailInfo, PowerfailDetailBO powerfailDetailBO) {
        //警報分類
        powerfailInfo.setKeihoSibtCd(powerfailDetailBO.getKeihoSibtCd());
        //対応分類ＣＤ
        powerfailInfo.setTaioubunruiCd(powerfailDetailBO.getTaioubunruiCd());
        //対応分類名称
        powerfailInfo.setTaioubunruiNm(powerfailDetailBO.getTaioubunruiNm());
        //Ｍ系異常
        powerfailInfo.setMTroublecFlg(powerfailDetailBO.getMTroublecFlg());
        //設置フロアＣＤ
        powerfailInfo.setFloorCd(powerfailDetailBO.getFloorCd());
        //設備資産管理会社ＣＤ
        powerfailInfo.setSisnkaiSoCd(powerfailDetailBO.getSisnkaiSoCd());
        //設備資産管理事務所ＣＤ
        powerfailInfo.setSisnkaiOfficeCd(powerfailDetailBO.getSisnkaiOfficeCd());
        //設備Ｉ／Ｆ種別ＣＤ
        powerfailInfo.setSotiIfCd(powerfailDetailBO.getSotiIfCd());
        //業拡装置フラグ
        powerfailInfo.setGyksotiFlg(powerfailDetailBO.getGyksotiFlg());
        //停電回数
        powerfailInfo.setTeidenNum(powerfailDetailBO.getTeidenNum());
        //累積経過秒
        powerfailInfo.setTotalSec(powerfailDetailBO.getTotalSec());
        //累積日時識別
        powerfailInfo.setTotalDtSbt(powerfailDetailBO.getTotalDtSbt());
        //CW22-0127 SI 追加開始
        //自動復旧識別フラグ
        powerfailInfo.setAutoRestFlg(AutoRestConstants.AUTOREST_NO_EXIST);
        //CW22-0127 SI 追加終了
        // CW22-0333SI 追加開始
        // 確認時削除フラグ
        if (powerfailDetailBO.getHanteiHeHuFlg() == HeHuFlgConstants.GENERATING) {
            powerfailInfo.setConfirmedDeleteFlg(ConfirmedDeleteFlgConstants.DELETE_NONE);
        } else if (powerfailDetailBO.getHanteiHeHuFlg() == HeHuFlgConstants.RESTORATION) {
            if (powerfailDetailBO.getLatestRestFlg() == MikakuFlgConstants.CONFIRMED) {
                powerfailInfo.setConfirmedDeleteFlg(ConfirmedDeleteFlgConstants.DELETE_YES);
            } else {
                powerfailInfo.setConfirmedDeleteFlg(ConfirmedDeleteFlgConstants.DELETE_NONE);
            }
        }
        // CW22-0333SI 追加終了
    }

    /**
     * <p>[概 要] 発生初回ビル停電管理情報警報キャッシュ更新</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param powerfailInfo 警報キャッシュのビル情報・ビル停電管理情報
     * @param powerfailDetailBO ビル停電管理電文・ビル停電管理詳細情報
     */
    protected void writeGenFirstPowerfailInfo(PowerfailInfo powerfailInfo, PowerfailDetailBO powerfailDetailBO) {
        //初回発生警報ＩＤ
        powerfailInfo.setFirstGenId(powerfailDetailBO.getFirstGenId());
        //初回発生日時
        powerfailInfo.setFirstGenDate(powerfailDetailBO.getFirstGenDate());
        //初回発生日時識別
        powerfailInfo.setFirstGenDateFlg(powerfailDetailBO.getFirstGenDateFlg());
        //初回発生確認フラグ
        powerfailInfo.setFirstGenFlg(powerfailDetailBO.getFirstGenFlg());
    }

    /**
     * <p>[概 要] 発生最新ビル停電管理情報警報キャッシュ更新</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param powerfailInfo 警報キャッシュのビル情報・ビル停電管理情報
     * @param powerfailDetailBO ビル停電管理電文・ビル停電管理詳細情報
     */
    protected void writeGenLatestPowerfailInfo(PowerfailInfo powerfailInfo, PowerfailDetailBO powerfailDetailBO) {
        //最新発生警報ＩＤ
        powerfailInfo.setLatestGenId(powerfailDetailBO.getLatestGenId());
        //最新発生日時
        powerfailInfo.setLatestGenDate(powerfailDetailBO.getLatestGenDate());
        //最新発生日時識別
        powerfailInfo.setLatestGenDateFlg(powerfailDetailBO.getLatestGenDateFlg());
        //最新発生確認フラグ
        powerfailInfo.setLatestGenFlg(powerfailDetailBO.getLatestGenFlg());
    }

    /**
     * <p>[概 要] 復旧初回ビル停電管理情報警報キャッシュ更新</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param powerfailInfo 警報キャッシュのビル情報・ビル停電管理情報
     * @param powerfailDetailBO ビル停電管理電文・ビル停電管理詳細情報
     */
    protected void writeRestFirstPowerfailInfo(PowerfailInfo powerfailInfo, PowerfailDetailBO powerfailDetailBO) {
        //初回復旧警報ＩＤ
        powerfailInfo.setFirstRestId(powerfailDetailBO.getFirstRestId());
        //初回復旧確認フラグ
        powerfailInfo.setFirstRestFlg(powerfailDetailBO.getFirstRestFlg());
    }

    /**
     * <p>[概 要] 復旧最新ビル停電管理情報警報キャッシュ更新</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param powerfailInfo 警報キャッシュのビル情報・ビル停電管理情報
     * @param powerfailDetailBO ビル停電管理電文・ビル停電管理詳細情報
     */
    protected void writeRestLatestPowerfailInfo(PowerfailInfo powerfailInfo, PowerfailDetailBO powerfailDetailBO) {
        //最新復旧警報ＩＤ
        powerfailInfo.setLatestRestId(powerfailDetailBO.getLatestRestId());
        //最新復旧日時
        powerfailInfo.setLatestRestDate(powerfailDetailBO.getLatestRestDate());
        //最新復旧日時識別
        powerfailInfo.setLatestRestDateFlg(powerfailDetailBO.getLatestRestDateFlg());
        //最新復旧確認フラグ
        powerfailInfo.setLatestRestFlg(powerfailDetailBO.getLatestRestFlg());
    }

    /**
     * <p>[概 要] ビル停電管理情報・発生・復旧識別フラグ警報キャッシュ更新</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param powerfailInfo 警報キャッシュのビル情報・ビル停電管理情報
     */
    protected void writeGenRestFlg(PowerfailInfo powerfailInfo) {
        //ビル停電管理情報・最新発生警報ID≠NULL && 最新復旧警報ID＝NULL　１設定
        if ((powerfailInfo.getLatestGenId() != NullValueConstants.LONG_NULL)
                && (powerfailInfo.getLatestRestId() == NullValueConstants.LONG_NULL)) {
            powerfailInfo.setHanteiHeHuFlg(GenRestDistingConstants.GENERATING);
        //ビル停電管理情報・最新発生警報ID＝NULL && 最新復旧警報ID≠NULL　２設定
        } else if ((powerfailInfo.getLatestGenId() == NullValueConstants.LONG_NULL)
                && (powerfailInfo.getLatestRestId() != NullValueConstants.LONG_NULL)) {
            powerfailInfo.setHanteiHeHuFlg(GenRestDistingConstants.RESTORATION);
        //ビル停電管理情報・最新発生警報ID≠NULL && 最新復旧警報ID≠NULL　３設定
        } else if ((powerfailInfo.getLatestGenId() != NullValueConstants.LONG_NULL)
                && (powerfailInfo.getLatestRestId() != NullValueConstants.LONG_NULL)) {
            powerfailInfo.setHanteiHeHuFlg(GenRestDistingConstants.GEN_AND_REST);
        //各取得元データがNULLの場合は設定値なしで登録する
        } else {
            powerfailInfo.setHanteiHeHuFlg(NullValueConstants.INT_NULL);
        }
    }

    /**
     * <p>[概 要] 警報毎の書き込み処理を実装します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param billInfo 警報キャッシュのビル情報
     * @param powerfailDetailBO ビル停電管理電文・ビル停電管理詳細情報
     */
    protected abstract void doWriteProcess(BillInfo billInfo,
                                           PowerfailDetailBO powerfailDetailBO);


    /**
     * <p>[概 要] ビル停電管理情報管理処理</p>
     * <p>[詳 細] ビル停電管理情報を警報キャッシュから削除できるならば削除する</p>
     * <p>[備 考] 特にありません。</p>
     * @param billInfo ビル情報
     * @param powerfailDetailBO ビル停電管理電文・ビル停電管理詳細情報
     * @param powerfailInfo ビル情報・ビル停電管理情報
     */
    protected void managePowerfailInfo(BillInfo billInfo
            , PowerfailDetailBO powerfailDetailBO
            , PowerfailInfo powerfailInfo) {
        // 1  _  ->  1  2  ->  1  2  ->  1  2  ->  1  2  ->  1  2
        // 1  _      1  2      3  -      3  4      5  -      5  6

        // 発生・復旧識別フラグが”発生・復旧”の場合論理削除する
        if (powerfailInfo.getHanteiHeHuFlg() == GenRestDistingConstants.GEN_AND_REST) {

            // 削除対象警報情報
            AlarmInfo alarmInfo = null;

            // ビル停電管理情報の初回発生ＩＤと最新発生ＩＤが違う
            // 且つ初回復旧ＩＤと最新復旧ＩＤが違う場合
            // ビル情報から警報情報を削除する
            if ((powerfailInfo.getFirstGenId() != powerfailInfo.getLatestGenId())
                    && (powerfailInfo.getFirstRestId() != powerfailInfo.getLatestRestId())) {
                // 警報情報の取得
                alarmInfo = billInfo.findAlarmInfoAt(powerfailInfo.getLatestGenId());
                // ビル情報から警報情報の削除
                if (alarmInfo != null) {
                    billInfo.removeAlarmInfoAt(alarmInfo);
                }
            }

            // ビル停電情報の最新発生情報・最新復旧情報の論理削除
            powerfailInfo.setLatestGenId(NullValueConstants.LONG_NULL);
            powerfailInfo.setLatestGenFlg(NullValueConstants.INT_NULL);
            powerfailInfo.setLatestGenDate(null);
            powerfailInfo.setLatestGenDateFlg(NullValueConstants.INT_NULL);

            powerfailInfo.setLatestRestId(NullValueConstants.LONG_NULL);
            powerfailInfo.setLatestRestFlg(NullValueConstants.INT_NULL);
            powerfailInfo.setLatestRestDate(null);
            powerfailInfo.setLatestRestDateFlg(NullValueConstants.INT_NULL);
        }
    }

    /**
     * <p>[概 要] ビル停電管理情報削除処理</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/03/06 CW22-0114SI 修正により削除</p>
     * @param billInfo ビル情報
     * @param powerfailInfo ビル停電管理情報
     */
    //protected void removePowerfailInfo(BillInfo billInfo, PowerfailInfo powerfailInfo) {
    //    //警報確認権限取得
    //    AlarmTermKindInfo alarmTermInfo = getAlarmTermKindInfo();
    //    boolean bAuthority = alarmTermInfo.isPowerFailureFlg();
    //
    //    //発生・復旧識別フラグが”発生・復旧”の場合削除する
    //    if (!bAuthority && (powerfailInfo.getHanteiHeHuFlg() == GenRestDistingConstants.GEN_AND_REST)) {
    //        billInfo.removePowerfailInfoAt(billInfo.findPowerfailInfoAt(powerfailInfo.getKansiId()));
    //    }
    //}

    /**
     * <p>[概 要] ビル停電管理情報削除処理</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/03/06 CW22-0114SI 修正により追加</p>
     * @param billInfo ビル情報
     * @param powerfailInfo ビル停電管理情報
     */
    protected void removePowerfailInfo(BillInfo billInfo, PowerfailInfo powerfailInfo) {

        // CW22-0127SI 修正開始
        // ビル停電管理情報削除判定
        // if (removeJudgePowerfailInfo(powerfailInfo)) {
        if (PowerfailJudge.isRemovablePowerfailInfo(powerfailInfo,
                getAlarmTermKindInfo().isPowerFailureFlg(), getTerminalCommonInfo().getKansiFlg())) {
        // CW22-0127SI 修正終了
            billInfo.removePowerfailInfoAt(billInfo.findPowerfailInfoAt(powerfailInfo.getKansiId()));
        }
    }

    /**
     * <p>[概 要] ビル停電管理情報削除判定処理</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/03/06 CW22-0114SI 修正により追加</p>
     * <p>[履 歴] 2007/03/12 CW22-0127SI 修正により削除</p>
     * @param powerfailInfo ビル停電管理情報
     * @return true:削除対象　false:削除対象外
     */
    //private boolean removeJudgePowerfailInfo(PowerfailInfo powerfailInfo) {
    //
    //    //------------------------------------------------------------------
    //    // ビル停電管理情報削除の条件に該当するものは直ちにリターンし、trueを返す。
    //    // それ以外は削除対象外としメソッド最後のリターン文でfalseを返す。
    //    //------------------------------------------------------------------
    //
    //    // 警報確認権限取得
    //    // 警報・端子種別設定情報は統制措置端末、監視端末、お客様端末の際に正しい値が設定。
    //    // 上記以外の端末においては配信されない為、使用不可
    //    boolean bAuthority = getAlarmTermKindInfo().isPowerFailureFlg();
    //
    //    // ②監視端末の場合
    //    if (ClientCommonInfo.getInstance().isMonitoringTerminalUser()) {
    //
    //        // 警報・端子種別設定判定
    //        if (bAuthority) {
    //
    //            // 設定有の場合
    //            return false;
    //        } else {
    //
    //            // 設定無の場合
    //            // 発生・復旧成立の場合
    //            if (powerfailInfo.getHanteiHeHuFlg() == GenRestDistingConstants.GEN_AND_REST) {
    //
    //                return true;
    //            }
    //        }
    //    }
    //
    //    // ③統制措置端末の場合
    //    if (ClientCommonInfo.getInstance().isRegulationTerminalUser()) {
    //
    //        // 個別監視フラグ判定
    //        if (getTerminalCommonInfo().getKansiFlg() == KansiFlagConstants.BASIC) {
    //
    //            // 基本監視の場合
    //            // ビル停電管理情報の全ての確認フラグが確認済みの場合
    //            if (powerfailInfo.isConfirmed()) {
    //                return true;
    //            }
    //        } else if (getTerminalCommonInfo().getKansiFlg() == KansiFlagConstants.INDIVIDUAL) {
    //
    //            //　個別監視の場合
    //            // 警報・端子種別設定判定
    //            if (bAuthority) {
    //
    //                // 設定有の場合
    //                return false;
    //            } else {
    //
    //                // 設定無の場合
    //                // 発生・復旧成立の場合
    //                if (powerfailInfo.getHanteiHeHuFlg() == GenRestDistingConstants.GEN_AND_REST) {
    //
    //                    return true;
    //                }
    //            }
    //        }
    //    }
    //
    //    // ④災害対策用端末の場合
    //    if (ClientCommonInfo.getInstance().getUserKbnCd() == UserDivCdConstants.RESCUE_TERMINAL_USER) {
    //
    //        // ビル停電管理情報の全ての確認フラグが確認済みの場合
    //        if (powerfailInfo.isConfirmed()) {
    //            return true;
    //        }
    //    }
    //
    //    // ⑤情報表示端末の場合
    //    if (ClientCommonInfo.getInstance().getUserKbnCd() == UserDivCdConstants.INFO_TERMINAL_USER) {
    //
    //        // ビル停電管理情報の全ての確認フラグが確認済みの場合
    //        if (powerfailInfo.isConfirmed()) {
    //            return true;
    //        }
    //    }
    //
    //    // ⑥お客様監視端末の場合
    //    if (ClientCommonInfo.getInstance().getUserKbnCd() == UserDivCdConstants.CUSTOMER_MONITORING_TERMINAL_USER) {
    //
    //        // 業拡装置フラグ判定
    //        if (powerfailInfo.getGyksotiFlg() == GykFlgConstants.FLAG_OFF) {
    //
    //            // ＢＬ設備の場合
    //            // ビル停電管理情報の全ての確認フラグが確認済みの場合
    //            if (powerfailInfo.isConfirmed()) {
    //                return true;
    //            }
    //        } else if (powerfailInfo.getGyksotiFlg() == GykFlgConstants.FLAG_ON) {
    //
    //            // 業拡設備の場合
    //            return false;
    //        }
    //    }
    //
    //    // ⑦お客様端末の場合
    //    if (ClientCommonInfo.getInstance().isCustomerUser()) {
    //
    //        // ビル停電管理情報の全ての確認フラグが確認済みの場合
    //        if (powerfailInfo.isConfirmed()) {
    //            return true;
    //        }
    //    }
    //
    //    // ここまで判定にひっかからなかった場合削除対象外とする
    //    return false;
    //}

    /**
     * <p>[概 要] 未確認警報情報（停電）件数カウント処理</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/03/06 CW22-0126 SI 修正により追加</p>
     * @param billInfo 警報キャッシュのビル情報
     * @param powerfailDetailBO ビル停電管理電文・ビル停電管理詳細情報
     */
    protected void writeUnconfirmedArmInfo(BillInfo billInfo, PowerfailDetailBO powerfailDetailBO) {
        billInfo.getUnconfirmedArmInfo().powerfailCount(powerfailDetailBO);
    }

    /**
     * <p>[概 要] 初期ロード未確認警報情報（停電）件数カウント処理</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/04/12 CW22-0308 SI 修正により追加</p>
     * @param billInfo 警報キャッシュのビル情報
     * @param powerfailDetailBO ビル停電管理電文・ビル停電管理詳細情報
     */
    protected void writeUnconfirmedArmInfoInitialLoad(BillInfo billInfo, PowerfailDetailBO powerfailDetailBO) {
        billInfo.getUnconfirmedArmInfo().powerfailCountInitialLoad(powerfailDetailBO);
    }
}

/*
 * $Log: AbstractPowerfailCacheWriter.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
