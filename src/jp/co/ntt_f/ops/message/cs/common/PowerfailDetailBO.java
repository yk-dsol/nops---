package jp.co.ntt_f.ops.message.cs.common;

import java.util.Date;

import jp.co.ntt_f.ops.common.constants.MainDuringTrblFlagConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;

/**
 * <p>[概 要] ビル停電管理詳細情報の格納クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/01/29 v2_2-18 新規
 *            2007/12/12 v3_2-365 変更</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/01/29 大久保彰 初版
 * @author 2007/12/12 方 頴慧 v3_2-365 変更
 */
public final class PowerfailDetailBO implements IPowerfailDetailBO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: PowerfailDetailBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 監視装置IDです。
     */
    private String kansiId = null;

    /**
     * 初回発生警報IDです。
     */
    private long firstGenId = NullValueConstants.LONG_NULL;

    /**
     * 初回発生日時です。
     */
    private Date firstGenDate = null;

    /**
     * 初回発生日時識別です。
     */
    private int firstGenDateFlg = NullValueConstants.INT_NULL;

    /**
     * 初回発生確認フラグです。
     */
    private int firstGenFlg = NullValueConstants.INT_NULL;

    /**
     * 初回復旧警報IDです。
     */
    private long firstRestId = NullValueConstants.LONG_NULL;

    /**
     * 初回復旧確認フラグです。
     */
    private int firstRestFlg = NullValueConstants.INT_NULL;

    /**
     * 最新発生警報IDです。
     */
    private long latestGenId = NullValueConstants.LONG_NULL;

    /**
     * 最新発生日時です。
     */
    private Date latestGenDate = null;

    /**
     * 最新発生日時識別です。
     */
    private int latestGenDateFlg = NullValueConstants.INT_NULL;

    /**
     * 最新発生確認フラグです。
     */
    private int latestGenFlg = NullValueConstants.INT_NULL;

    /**
     * 最新復旧警報IDです。
     */
    private long latestRestId = NullValueConstants.LONG_NULL;

    /**
     * 最新復旧日時です。
     */
    private Date latestRestDate = null;

    /**
     * 最新復旧日時識別です。
     */
    private int latestRestDateFlg = NullValueConstants.INT_NULL;

    /**
     * 最新復旧確認フラグです。
     */
    private int latestRestFlg = NullValueConstants.INT_NULL;

    /**
     * 停電回数です。
     */
    private int teidenNum = NullValueConstants.INT_NULL;

    /**
     * 累積経過秒です。
     */
    private int totalSec = NullValueConstants.INT_NULL;

    /**
     * 累積日時識別です。
     */
    private int totalDtSbt = NullValueConstants.INT_NULL;

    /**
     * 警報識別ＣＤです。
     */
    private int keihoSibtCd = NullValueConstants.INT_NULL;

    /**
     * 対応分類ＣＤです。
     */
    private int taioubunruiCd = NullValueConstants.INT_NULL;

    /**
     * 対応分類名称です。
     */
    private String taioubunruiNm = null;

    /**
     * Ｍ系異常です。
     */
    private int mTroublecFlg = MainDuringTrblFlagConstants.NORMAL;

    /**
     * 発生復旧フラグです。
     */
    private int hanteiHeHuFlg = NullValueConstants.INT_NULL;

    /**
     * 設置フロアＣＤです。
     */
    private int floorCd = NullValueConstants.INT_NULL;

    /**
     * 装置資産管理会社ＣＤです。
     */
    private int sisnkaiSoCd = NullValueConstants.INT_NULL;

    /**
     * 装置資産管理事業所ＣＤです。
     */
    private int sisnkaiOfficeCd = NullValueConstants.INT_NULL;

    /**
     * 設備Ｉ／Ｆ種別です。
     */
    private int sotiIfCd = NullValueConstants.INT_NULL;

    /**
     * 業拡装置フラグです。
     */
    private int gyksotiFlg = NullValueConstants.INT_NULL;

    //v3_2-365 追加開始
    /**
     * 停電ビル特異情報有無フラグです。
     */
    private int tokuinfoFlg = NullValueConstants.INT_NULL;
    //v3_2-365 追加終了

    /**
     * <p>[概 要] 監視装置IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKansiId 監視装置ID
     */
    public void setKansiId(String newKansiId) {
        kansiId =  newKansiId;
    }

    /**
     * <p>[概 要] 監視装置IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置ID
     */
    public String getKansiId() {
        return kansiId;
    }

    /**
     * <p>[概 要] 初回発生警報IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFirstGenId 初回発生警報ID
     */
    public void setFirstGenId(long newFirstGenId) {
        firstGenId =  newFirstGenId;
    }

    /**
     * <p>[概 要] 初回発生警報IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 初回発生警報ID
     */
    public long getFirstGenId() {
        return firstGenId;
    }

    /**
     * <p>[概 要] 初回発生日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFirstGenDate 初回発生日時
     */
    public void setFirstGenDate(Date newFirstGenDate) {
        firstGenDate =  newFirstGenDate;
    }

    /**
     * <p>[概 要] 初回発生日時を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 初回発生日時
     */
    public Date getFirstGenDate() {
        return firstGenDate;
    }

    /**
     * <p>[概 要] 初回発生日時識別を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFirstGenDateFlg 初回発生日時識別
     */
    public void setFirstGenDateFlg(int newFirstGenDateFlg) {
        firstGenDateFlg =  newFirstGenDateFlg;
    }

    /**
     * <p>[概 要] 初回発生日時識別を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 初回発生日時識別
     */
    public int getFirstGenDateFlg() {
        return firstGenDateFlg;
    }

    /**
     * <p>[概 要] 初回発生確認フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFirstGenFlg 初回発生確認フラグ
     */
    public void setFirstGenFlg(int newFirstGenFlg) {
        firstGenFlg =  newFirstGenFlg;
    }

    /**
     * <p>[概 要] 初回発生確認フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 初回発生確認フラグ
     */
    public int getFirstGenFlg() {
        return firstGenFlg;
    }

    /**
     * <p>[概 要] 初回復旧警報IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFirstRestId 初回復旧警報ID
     */
    public void setFirstRestId(long newFirstRestId) {
        firstRestId =  newFirstRestId;
    }

    /**
     * <p>[概 要] 初回復旧警報IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 初回復旧警報ID
     */
    public long getFirstRestId() {
        return firstRestId;
    }

    /**
     * <p>[概 要] 初回復旧確認フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFirstRestFlg 初回復旧確認フラグ
     */
    public void setFirstRestFlg(int newFirstRestFlg) {
        firstRestFlg =  newFirstRestFlg;
    }

    /**
     * <p>[概 要] 初回復旧確認フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 初回復旧確認フラグ
     */
    public int getFirstRestFlg() {
        return firstRestFlg;
    }

    /**
     * <p>[概 要] 最新発生警報IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newLatestGenId 最新発生警報ID
     */
    public void setLatestGenId(long newLatestGenId) {
        latestGenId =  newLatestGenId;
    }

    /**
     * <p>[概 要] 最新発生警報IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新発生警報ID
     */
    public long getLatestGenId() {
        return latestGenId;
    }

    /**
     * <p>[概 要] 最新発生日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newLatestGenDate 最新発生日時
     */
    public void setLatestGenDate(Date newLatestGenDate) {
        latestGenDate =  newLatestGenDate;
    }

    /**
     * <p>[概 要] 最新発生日時を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新発生日時
     */
    public Date getLatestGenDate() {
        return latestGenDate;
    }

    /**
     * <p>[概 要] 最新発生日時識別を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newLatestGenDateFlg 最新発生日時識別
     */
    public void setLatestGenDateFlg(int newLatestGenDateFlg) {
        latestGenDateFlg =  newLatestGenDateFlg;
    }

    /**
     * <p>[概 要] 最新発生日時識別を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新発生日時識別
     */
    public int getLatestGenDateFlg() {
        return latestGenDateFlg;
    }

    /**
     * <p>[概 要] 最新発生確認フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newLatestGenFlg 最新発生確認フラグ
     */
    public void setLatestGenFlg(int newLatestGenFlg) {
        latestGenFlg =  newLatestGenFlg;
    }

    /**
     * <p>[概 要] 最新発生確認フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新発生確認フラグ
     */
    public int getLatestGenFlg() {
        return latestGenFlg;
    }

    /**
     * <p>[概 要] 最新復旧警報IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newLatestRestId 最新復旧警報ID
     */
    public void setLatestRestId(long newLatestRestId) {
        latestRestId =  newLatestRestId;
    }

    /**
     * <p>[概 要] 最新復旧警報IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新復旧警報ID
     */
    public long getLatestRestId() {
        return latestRestId;
    }

    /**
     * <p>[概 要] 最新復旧日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newLatestRestDate 最新復旧日時
     */
    public void setLatestRestDate(Date newLatestRestDate) {
        latestRestDate =  newLatestRestDate;
    }

    /**
     * <p>[概 要] 最新復旧日時を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新復旧日時
     */
    public Date getLatestRestDate() {
        return latestRestDate;
    }

    /**
     * <p>[概 要] 最新復旧日時識別を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newLatestRestDateFlg 最新復旧日時識別
     */
    public void setLatestRestDateFlg(int newLatestRestDateFlg) {
        latestRestDateFlg =  newLatestRestDateFlg;
    }

    /**
     * <p>[概 要] 最新復旧日時識別を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新復旧日時識別
     */
    public int getLatestRestDateFlg() {
        return latestRestDateFlg;
    }

    /**
     * <p>[概 要] 最新復旧確認フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newLatestRestFlg 最新復旧確認フラグ
     */
    public void setLatestRestFlg(int newLatestRestFlg) {
        latestRestFlg =  newLatestRestFlg;
    }

    /**
     * <p>[概 要] 最新復旧確認フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新復旧確認フラグ
     */
    public int getLatestRestFlg() {
        return latestRestFlg;
    }

    /**
     * <p>[概 要] 停電回数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTeidenNum 停電回数
     */
    public void setTeidenNum(int newTeidenNum) {
        teidenNum =  newTeidenNum;
    }

    /**
     * <p>[概 要] 停電回数を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 停電回数
     */
    public int getTeidenNum() {
        return teidenNum;
    }

    /**
     * <p>[概 要] 累積経過秒を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTotalSec 累積経過秒
     */
    public void setTotalSec(int newTotalSec) {
        totalSec =  newTotalSec;
    }

    /**
     * <p>[概 要] 累積経過秒を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 累積経過秒
     */
    public int getTotalSec() {
        return totalSec;
    }

    /**
     * <p>[概 要] 累積日時識別を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTotalDtSbt 累積日時識別
     */
    public void setTotalDtSbt(int newTotalDtSbt) {
        totalDtSbt =  newTotalDtSbt;
    }

    /**
     * <p>[概 要] 累積日時識別を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 累積日時識別
     */
    public int getTotalDtSbt() {
        return totalDtSbt;
    }

    /**
     * <p>[概 要] 警報識別ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihoSibtCd 警報識別ＣＤ
     */
    public void setKeihoSibtCd(int newKeihoSibtCd) {
        keihoSibtCd =  newKeihoSibtCd;
    }

    /**
     * <p>[概 要] 警報識別ＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報識別ＣＤ
     */
    public int getKeihoSibtCd() {
        return keihoSibtCd;
    }

    /**
     * <p>[概 要] 対応分類ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaioubunruiCd 対応分類ＣＤ
     */
    public void setTaioubunruiCd(int newTaioubunruiCd) {
        taioubunruiCd =  newTaioubunruiCd;
    }

    /**
     * <p>[概 要] 対応分類ＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応分類ＣＤ
     */
    public int getTaioubunruiCd() {
        return taioubunruiCd;
    }

    /**
     * <p>[概 要] 対応分類名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応分類名称
     */
    public String getTaioubunruiNm() {
        return taioubunruiNm;
    }

    /**
     * <p>[概 要] 対応分類名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaioubunruiNm 対応分類名称
     */
    public void setTaioubunruiNm(String newTaioubunruiNm) {
        taioubunruiNm = newTaioubunruiNm;
    }

    /**
     * <p>[概 要] Ｍ系異常を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMTroublecFlg Ｍ系異常
     */
    public void setMTroublecFlg(int newMTroublecFlg) {
        mTroublecFlg =  newMTroublecFlg;
    }

    /**
     * <p>[概 要] Ｍ系異常を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return Ｍ系異常
     */
    public int getMTroublecFlg() {
        return mTroublecFlg;
    }

    /**
     * <p>[概 要] 発生復旧フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newHanteiHeHuFlg 発生復旧フラグ
     */
    public void setHanteiHeHuFlg(int newHanteiHeHuFlg) {
        hanteiHeHuFlg =  newHanteiHeHuFlg;
    }

    /**
     * <p>[概 要] 発生復旧フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発生復旧フラグ
     */
    public int getHanteiHeHuFlg() {
        return hanteiHeHuFlg;
    }

    /**
     * <p>[概 要] 設置フロアＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFloorCd 設置フロアＣＤ
     */
    public void setFloorCd(int newFloorCd) {
        floorCd =  newFloorCd;
    }

    /**
     * <p>[概 要] 設置フロアＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設置フロアＣＤ
     */
    public int getFloorCd() {
        return floorCd;
    }

    /**
     * <p>[概 要] 装置資産管理会社ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnkaiSoCd 装置資産管理会社ＣＤ
     */
    public void setSisnkaiSoCd(int newSisnkaiSoCd) {
        sisnkaiSoCd =  newSisnkaiSoCd;
    }

    /**
     * <p>[概 要] 装置資産管理会社ＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 装置資産管理会社ＣＤ
     */
    public int getSisnkaiSoCd() {
        return sisnkaiSoCd;
    }

    /**
     * <p>[概 要] 装置資産管理事業所ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnkaiOfficeCd 装置資産管理事業所ＣＤ
     */
    public void setSisnkaiOfficeCd(int newSisnkaiOfficeCd) {
        sisnkaiOfficeCd =  newSisnkaiOfficeCd;
    }

    /**
     * <p>[概 要] 装置資産管理事業所ＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 装置資産管理事業所ＣＤ
     */
    public int getSisnkaiOfficeCd() {
        return sisnkaiOfficeCd;
    }

    /**
     * <p>[概 要] 設備Ｉ／Ｆ種別を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotiIfCd 設備Ｉ／Ｆ種別
     */
    public void setSotiIfCd(int newSotiIfCd) {
        sotiIfCd =  newSotiIfCd;
    }

    /**
     * <p>[概 要] 設備Ｉ／Ｆ種別を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備Ｉ／Ｆ種別
     */
    public int getSotiIfCd() {
        return sotiIfCd;
    }

    /**
     * <p>[概 要] 業拡装置フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGyksotiFlg 業拡装置フラグ
     */
    public void setGyksotiFlg(int newGyksotiFlg) {
        gyksotiFlg =  newGyksotiFlg;
    }

    /**
     * <p>[概 要] 業拡装置フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 業拡装置フラグ
     */
    public int getGyksotiFlg() {
        return gyksotiFlg;
    }

    /**
     * <p>[概 要] 停電ビル特異情報有無フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/12/12 v3_2-365 新規。</p>
     * @param newtokuinfoFlg 停電ビル特異情報有無フラグ
     */
    public void setTokuInfoFlg(int newtokuinfoFlg) {
        tokuinfoFlg =  newtokuinfoFlg;
    }

    /**
     * <p>[概 要] 停電ビル特異情報有無フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/12/12 v3_2-365 新規。</p>
     * @return 停電ビル特異情報有無フラグ
     */
    public int getTokuInfoFlg() {
        return tokuinfoFlg;
    }

    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();
        // 監視装置ID
        sb.append("kansiId = ");
        sb.append(kansiId);
        // 初回発生警報ID
        sb.append(", firstGenId = ");
        sb.append(firstGenId);
        // 初回発生日時
        sb.append(", firstGenDate = ");
        sb.append(firstGenDate);
        // 初回発生日時識別
        sb.append(", firstGenDateFlg = ");
        sb.append(firstGenDateFlg);
        // 初回発生確認フラグ
        sb.append(", firstGenFlg = ");
        sb.append(firstGenFlg);
        // 初回復旧警報ID
        sb.append(", firstRestId = ");
        sb.append(firstRestId);
        // 初回復旧確認フラグ
        sb.append(", firstRestFlg = ");
        sb.append(firstRestFlg);
        // 最新発生警報ID
        sb.append(", latestGenId = ");
        sb.append(latestGenId);
        // 最新発生日時
        sb.append(", latestGenDate = ");
        sb.append(latestGenDate);
        // 最新発生日時識別
        sb.append(", latestGenDateFlg = ");
        sb.append(latestGenDateFlg);
        // 最新発生確認フラグ
        sb.append(", latestGenFlg = ");
        sb.append(latestGenFlg);
        // 最新復旧警報ID
        sb.append(", latestRestId = ");
        sb.append(latestRestId);
        // 最新復旧日時
        sb.append(", latestRestDate = ");
        sb.append(latestRestDate);
        // 最新復旧日時識別
        sb.append(", latestRestDateFlg = ");
        sb.append(latestRestDateFlg);
        // 最新復旧確認フラグ
        sb.append(", latestRestFlg = ");
        sb.append(latestRestFlg);
        // 停電回数
        sb.append(", teidenNum = ");
        sb.append(teidenNum);
        // 累積経過秒
        sb.append(", totalSec = ");
        sb.append(totalSec);
        // 累積日時識別
        sb.append(", totalDtSbt = ");
        sb.append(totalDtSbt);
        // 警報識別ＣＤ
        sb.append(", keihoSibtCd = ");
        sb.append(keihoSibtCd);
        // 対応分類ＣＤ
        sb.append(", taioubunruiCd = ");
        sb.append(taioubunruiCd);
        //対応分類名称
        sb.append(", taioubunruiNm = ");
        sb.append(taioubunruiNm);
        // Ｍ系異常
        sb.append(", mTroublecFlg = ");
        sb.append(mTroublecFlg);
        // 発生復旧フラグ
        sb.append(", hanteiHeHuFlg = ");
        sb.append(hanteiHeHuFlg);
        // 設置フロアＣＤ
        sb.append(", floorCd = ");
        sb.append(floorCd);
        // 装置資産管理会社ＣＤ
        sb.append(", sisnkaiSoCd = ");
        sb.append(sisnkaiSoCd);
        // 装置資産管理事業所ＣＤ
        sb.append(", sisnkaiOfficeCd = ");
        sb.append(sisnkaiOfficeCd);
        // 設備Ｉ／Ｆ種別
        sb.append(", sotiIfCd = ");
        sb.append(sotiIfCd);
        // 業拡装置フラグ
        sb.append(", gyksotiFlg = ");
        sb.append(gyksotiFlg);
        //v3_2-365 追加開始
        // 停電ビル特異情報有無フラグ
        sb.append(", tokuinfoFlg = ");
        sb.append(tokuinfoFlg);
        //v3_2-365 追加終了

        return sb.toString();
    }

    /**
     * <p>[概 要] ビル停電管理詳細電文のディープコピーを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル停電管理詳細電文
     */
    public Object clone() {

        PowerfailDetailBO obj = new PowerfailDetailBO();

        obj.setKansiId(this.kansiId);
        obj.setFirstGenId(this.firstGenId);
        obj.setFirstGenDate(this.firstGenDate);
        obj.setFirstGenDateFlg(this.firstGenDateFlg);
        obj.setFirstGenFlg(this.firstGenFlg);
        obj.setFirstRestId(this.firstRestId);
        obj.setFirstRestFlg(this.firstRestFlg);
        obj.setLatestGenId(this.latestGenId);
        obj.setLatestGenDate(this.latestGenDate);
        obj.setLatestGenDateFlg(this.latestGenDateFlg);
        obj.setLatestGenFlg(this.latestGenFlg);
        obj.setLatestRestId(this.latestRestId);
        obj.setLatestRestDate(this.latestRestDate);
        obj.setLatestRestDateFlg(this.latestRestDateFlg);
        obj.setLatestRestFlg(this.latestRestFlg);
        obj.setTeidenNum(this.teidenNum);
        obj.setTotalSec(this.totalSec);
        obj.setTotalDtSbt(this.totalDtSbt);
        obj.setKeihoSibtCd(this.keihoSibtCd);
        obj.setTaioubunruiCd(this.taioubunruiCd);
        obj.setTaioubunruiNm(this.taioubunruiNm);
        obj.setMTroublecFlg(this.mTroublecFlg);
        obj.setHanteiHeHuFlg(this.hanteiHeHuFlg);
        obj.setFloorCd(this.floorCd);
        obj.setSisnkaiSoCd(this.sisnkaiSoCd);
        obj.setSisnkaiOfficeCd(this.sisnkaiOfficeCd);
        obj.setSotiIfCd(this.sotiIfCd);
        obj.setGyksotiFlg(this.gyksotiFlg);
        //v3_2-365 追加開始
        obj.setTokuInfoFlg(this.tokuinfoFlg);
        //v3_2-365 追加終了

        return obj;
    }
}
