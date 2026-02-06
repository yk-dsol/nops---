package jp.co.ntt_f.ops.client.monitoring.monitoring.powerfailmonitor.powerfailmonitor;

import java.util.Date;

// CW22-0187SI 追加行
import jp.co.ntt_f.ops.client.monitoring.common.constants.BlRankCdConstants;
import jp.co.ntt_f.ops.common.constants.KeihoDtSbtFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;

/**
 * <p>[概 要] XML作成メソッドの引数を表現したクラスです。</p>
 * <p>[詳 細] XML作成メソッドを呼び出す場合は、このクラスのインスタンスを生成し渡します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/01/25 v2_2-18 新規</p>
 * <p>[履 歴] 2007/03/15 CW22-0187 SI 修正</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/01/25 浅野 智博 初版
 * @author 2007/03/15 浅野 智博 CW22-0187 SI バグ修正
 */
final class PowerfailMonitorXMLCreatorParameters {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: PowerfailMonitorXMLCreatorParameters.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * ブロック支店ＣＤです。
     */
    private int sitenCd = NullValueConstants.INT_NULL;

    /**
     * 県域支店ＣＤです。
     */
    private int eigyoCd = NullValueConstants.INT_NULL;

    /**
     * 県域支店名称です。
     */
    private String eigyoNm = null;

    /**
     * サービスセンタＣＤです。
     */
    private int scCd = NullValueConstants.INT_NULL;

    /**
     * サービスセンタ名称です。
     */
    private String scNm = null;

    /**
     * ビルランク記号です。
     */
    private String blRank = null;

    /**
     * ビル名称です。
     */
    private String billNm = null;

    /**
     * ビル資産管理会社名称です。
     */
    private String sisnkaiNm = null;

    /**
     * エンジン有無フラグです。
     */
    private int engFlag = NullValueConstants.INT_NULL;

    /**
     * 警報発生日時です。
     */
    private Date alarmGenDt = null;

    /**
     * 警報日時識別(発生)です。
     */
    private int genKeihoDtSbt = NullValueConstants.INT_NULL;

    /**
     * 警報復旧日時です。
     */
    private Date alarmRestDt = null;

    /**
     * 警報日時識別(復旧)です。
     */
    private int restKeihoDtSbt = NullValueConstants.INT_NULL;

    /**
     * 経過時間です。
     */
    private String keikaTime = null;

    /**
     * 経過時間識別です。
     */
    private int keikaTimeSbt = NullValueConstants.INT_NULL;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public PowerfailMonitorXMLCreatorParameters() {
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 連絡先一覧機能用です。</p>
     * @param alarmInfo 停電監視機能で使用する警報情報
     */
    public PowerfailMonitorXMLCreatorParameters(PowerfailMonitorAlarmInfo alarmInfo) {

        // 警報情報をパラメータに設定する。
        // ブロック支店CD
        sitenCd = alarmInfo.getSitenCd();
        // 県域支店CD
        eigyoCd = alarmInfo.getEigyoCd();
        // 県域支店名称
        eigyoNm = alarmInfo.getEigyoNm();
        // サービスセンタCD
        scCd = alarmInfo.getScCd();
        // サービスセンタ名称
        scNm = alarmInfo.getScNm();
        // ビルランク記号
        // CW22-0187SI 修正開始
        //blRank = alarmInfo.getBillRk();
        if (alarmInfo.getBlrankCd() == BlRankCdConstants.BILRANK_STAN ) {
            blRank = "";
        } else {
            blRank = alarmInfo.getBillRk();
        }
        // CW22-0187SI 修正終了
        // ビル名称
        billNm = alarmInfo.getBillNm();
        // ビル資産管理会社名称
        sisnkaiNm = alarmInfo.getKSisnkaiNm();
        // エンジン有無フラグ
        engFlag = alarmInfo.getEngFlag();
        // 警報発生日時
        alarmGenDt = alarmInfo.getLatestGenDate();
        // 警報復旧日時
        alarmRestDt = alarmInfo.getLatestRestDate();
        // 警報日時識別(発生)
        genKeihoDtSbt = alarmInfo.getLatestGenDateSbt();
        // 警報日時識別(復旧)
        restKeihoDtSbt = alarmInfo.getLatestRestDateSbt();
        // 経過時間
        // CW22-0187SI 修正開始
        //keikaTime = alarmInfo.getTableKeikaTime();
        keikaTime = PowerfailMonitorFormatUtil.getKeitaTime(
                alarmInfo.getLatestGenDate(),
                alarmInfo.getLatestRestDate(),
                alarmInfo.getPresentMilliSecond());
        // CW22-0187SI 修正終了
        // 経過時間識別
        if ((alarmInfo.getLatestGenDateSbt() == KeihoDtSbtFlgConstants.INIT_INFO)
                || (alarmInfo.getLatestRestDateSbt() == KeihoDtSbtFlgConstants.INIT_INFO)) {

            // 最新発生日時識別または最新復旧日時識別が初期情報の場合は「初期情報」をセット
            keikaTimeSbt = KeihoDtSbtFlgConstants.INIT_INFO;

        } else {
            // 最新発生日時識別および最新復旧日時識別が初期情報ではない場合は「変化情報」をセット
            keikaTimeSbt = KeihoDtSbtFlgConstants.CHG_INFO;
        }
    }

    /**
     * <p>[概 要] 警報発生日時を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報発生日時
     */
    public Date getAlarmGenDt() {
        return alarmGenDt;
    }

    /**
     * <p>[概 要] 警報発生日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAlarmGenDt 警報発生日時
     */
    public void setAlarmGenDt(Date newAlarmGenDt) {
        alarmGenDt = newAlarmGenDt;
    }

    /**
     * <p>[概 要] 警報復旧日時を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報復旧日時
     */
    public Date getAlarmRestDt() {
        return alarmRestDt;
    }

    /**
     * <p>[概 要] 警報復旧日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAlarmRestDt 警報復旧日時
     */
    public void setAlarmRestDt(Date newAlarmRestDt) {
        alarmRestDt = newAlarmRestDt;
    }

    /**
     * <p>[概 要] ビル名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル名称
     */
    public String getBillNm() {
        return billNm;
    }

    /**
     * <p>[概 要] ビル名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillNm ビル名称
     */
    public void setBillNm(String newBillNm) {
        billNm = newBillNm;
    }

    /**
     * <p>[概 要] ビルランクを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルランク
     */
    public String getBlRank() {
        return blRank;
    }

    /**
     * <p>[概 要] ビルランクを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBlRank ビルランク
     */
    public void setBlRank(String newBlRank) {
        blRank = newBlRank;
    }

    /**
     * <p>[概 要] 県域支店ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域支店ＣＤ
     */
    public int getEigyoCd() {
        return eigyoCd;
    }

    /**
     * <p>[概 要] 県域支店を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEigyoCd 県域支店ＣＤ
     */
    public void setEigyoCd(int newEigyoCd) {
        eigyoCd = newEigyoCd;
    }

    /**
     * <p>[概 要] 県域支店名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域支店名称
     */
    public String getEigyoNm() {
        return eigyoNm;
    }

    /**
     * <p>[概 要] 県域支店名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEigyoNm 県域支店名称
     */
    public void setEigyoNm(String newEigyoNm) {
        eigyoNm = newEigyoNm;
    }

    /**
     * <p>[概 要] エンジン有無フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return エンジン有無フラグ
     */
    public int getEngFlag() {
        return engFlag;
    }

    /**
     * <p>[概 要] エンジン有無フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEngFlag エンジン有無フラグ
     */
    public void setEngFlag(int newEngFlag) {
        engFlag = newEngFlag;
    }

    /**
     * <p>[概 要] 警報日時識別（発生）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報日時識別（発生）
     */
    public int getGenKeihoDtSbt() {
        return genKeihoDtSbt;
    }

    /**
     * <p>[概 要] 警報日時識別（発生）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGenKeihoDtSbt 警報日時識別（発生）
     */
    public void setGenKeihoDtSbt(int newGenKeihoDtSbt) {
        genKeihoDtSbt = newGenKeihoDtSbt;
    }

    /**
     * <p>[概 要] 経過時間を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 経過時間
     */
    public String getKeikaTime() {
        return keikaTime;
    }

    /**
     * <p>[概 要] 経過時間を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeikaTime 経過時間
     */
    public void setKeikaTime(String newKeikaTime) {
        keikaTime = newKeikaTime;
    }

    /**
     * <p>[概 要] 経過時間識別を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 経過時間識別
     */
    public int getKeikaTimeSbt() {
        return keikaTimeSbt;
    }

    /**
     * <p>[概 要] 経過時間識別を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeikaTimeSbt 経過時間識別
     */
    public void setKeikaTimeSbt(int newKeikaTimeSbt) {
        keikaTimeSbt = newKeikaTimeSbt;
    }

    /**
     * <p>[概 要] 警報日時識別（復旧）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報日時識別（復旧）
     */
    public int getRestKeihoDtSbt() {
        return restKeihoDtSbt;
    }

    /**
     * <p>[概 要] 警報日時識別（復旧）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRestKeihoDtSbt 警報日時識別（復旧）
     */
    public void setRestKeihoDtSbt(int newRestKeihoDtSbt) {
        restKeihoDtSbt = newRestKeihoDtSbt;
    }

    /**
     * <p>[概 要] サービスセンタＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サービスセンタＣＤ
     */
    public int getScCd() {
        return scCd;
    }

    /**
     * <p>[概 要] サービスセンタＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newScCd サービスセンタＣＤ
     */
    public void setScCd(int newScCd) {
        scCd = newScCd;
    }

    /**
     * <p>[概 要] サービスセンタ名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サービスセンタ名称
     */
    public String getScNm() {
        return scNm;
    }

    /**
     * <p>[概 要] サービスセンタ名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newScNm サービスセンタ名称
     */
    public void setScNm(String newScNm) {
        scNm = newScNm;
    }

    /**
     * <p>[概 要] ビル資産管理会社名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル資産管理会社名称
     */
    public String getSisnkaiNm() {
        return sisnkaiNm;
    }

    /**
     * <p>[概 要] ビル資産管理会社名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnkaiNm ビル資産管理会社名称
     */
    public void setSisnkaiNm(String newSisnkaiNm) {
        sisnkaiNm = newSisnkaiNm;
    }

    /**
     * <p>[概 要] ブロック支店ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ブロック支店ＣＤ
     */
    public int getSitenCd() {
        return sitenCd;
    }

    /**
     * <p>[概 要] ブロック支店ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSitenCd ブロック支店ＣＤ
     */
    public void setSitenCd(int newSitenCd) {
        sitenCd = newSitenCd;
    }

    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        // ブロック支店ＣＤ
        sb.append("sitenCd = ");
        sb.append(sitenCd);
        // 県域支店ＣＤ
        sb.append(", eigyoCd = ");
        sb.append(eigyoCd);
        // 県域支店名称
        sb.append(", eigyoNm = ");
        sb.append(eigyoNm);
        // サービスセンタＣＤ
        sb.append(", scCd = ");
        sb.append(scCd);
        // サービスセンタ名称
        sb.append(", scNm = ");
        sb.append(scNm);
        // ビルランク記号
        sb.append(", blRank = ");
        sb.append(blRank);
        // ビル名称
        sb.append(", billNm = ");
        sb.append(billNm);
        // ビル資産管理会社名称
        sb.append(", sisnkaiNm = ");
        sb.append(sisnkaiNm);
        // エンジン有無フラグ
        sb.append(", engFlag = ");
        sb.append(engFlag);
        // 警報発生日時
        sb.append(", alarmGenDt = ");
        sb.append(alarmGenDt);
        // 警報日時識別(発生)
        sb.append(", genKeihoDtSbt = ");
        sb.append(genKeihoDtSbt);
        // 警報復旧日時
        sb.append(", alarmRestDt = ");
        sb.append(alarmRestDt);
        // 警報日時識別(復旧)
        sb.append(", restKeihoDtSbt = ");
        sb.append(restKeihoDtSbt);
        // 経過時間
        sb.append(", keikaTime = ");
        sb.append(keikaTime);
        // 経過時間識別
        sb.append(", keikaTimeSbt = ");
        sb.append(keikaTimeSbt);

        return sb.toString();
    }
}

/*
 * $Log: PowerfailMonitorXMLCreatorParameters.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
