package jp.co.ntt_f.ops.client.support.operatorfirstactionsupport.kannithrhldwiz;

import java.math.BigDecimal;
import java.sql.Timestamp;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;

/**
 * <p>[概 要] 簡易しきい値ウィザードの結果情報です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2007/12/04 v3_2-35 新規</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/12/04 鄭 宰奉 初版
 */
public class KanniThrhldResCP {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: KanniThrhldResCP.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";
    /**
     * 処理結果定数です。（正常）
     */
    public static final int PROCRESULT_OK = 0;
    /**
     * 処理結果定数です。（キャンセル）
     */
    public static final int PROCRESULT_CANCEL = 1;
    /**
     * 処理結果定数です。（削除済(存在なし)エラー）
     */
    public static final int PROCRESULT_EXISTERR = 2;
    /**
     * 処理結果定数です。（異常）
     */
    public static final int PROCRESULT_ERR = 9;
    /**
     * 起動元種別です。
     */
    private int startUpSbt = NullValueConstants.INT_NULL;

    /**
     * 処理結果です。
     */
    private int procResult = NullValueConstants.INT_NULL;
    /**
     * 簡易しきい値管理IDです。
     */
    private long kanniShikiiId = NullValueConstants.LONG_NULL;
    /**
     * 簡易しきい値名称です。
     */
    private String kanniShikiiNm = null;
    /**
     * 県域支店名称です。
     */
    private String eigyoNm = null;
    /**
     * サービスセンタ名称です。
     */
    private String scNm = null;
    /**
     * ビルランク名称です。
     */
    private String blrankNm = null;
    /**
     * ビル名称です。
     */
    private String billNm = null;
    /**
     * 設置フロア名称です。
     */
    private String floorNm = null;
    /**
     * 監視装置名称（共有+個別）です。
     */
    private String sotNm = null;
    /**
     * 号器です。
     */
    private int goki = NullValueConstants.INT_NULL;
    /**
     * 極性です。
     */
    private String kyokuseiNm = null;
    /**
     * 計測単位名称です。
     */
    private String keisokuTaniNm = null;
    /**
     * 簡易しきい値上限値です。
     */
    private BigDecimal kanniUpValue = null;
    /**
     * 簡易しきい値下限値です。
     */
    private BigDecimal kanniDownValue = null;
    /**
     * 上限逸説継続時間です。
     */
    private int kanninUpKeizoku = NullValueConstants.INT_NULL;
    /**
     * 下限逸説継続時間です。
     */
    private int kanninDownKeizoku = NullValueConstants.INT_NULL;
    /**
     * 終了予定日付です。
     */
    private Timestamp endYtiTime = null;
    /**
     * 簡易しきい値ステータスです。
     */
    private int kanniSts = NullValueConstants.INT_NULL;
    /**
     * 連絡先です。
     */
    private String renrakuNm = null;
    /**
     * 通知内容です。
     */
    private String tuchiNm = null;
    /**
     * 計測内容名称です。
     */
    private String keisokuNm = null;
    /**
     * 簡易しきい値指定区分です。
     */
    private int kanniKubun = NullValueConstants.INT_NULL;
    /**
     * <p>[概 要] 起動元種別を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 起動元種別
     */
    public int getStartUpSbt() {
        return startUpSbt;
    }
    /**
     * <p>[概 要] 起動元種別を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newStartUpSbt 起動元種別
     */
    public void setStartUpSbt(int newStartUpSbt) {
        this.startUpSbt = newStartUpSbt;
    }
    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public KanniThrhldResCP() {
        super();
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
        this.billNm = newBillNm;
    }
    /**
     * <p>[概 要] 簡易しきい値下限値を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 簡易しきい値下限値
     */
    public BigDecimal getKanniDownValue() {
        return kanniDownValue;
    }
    /**
     * <p>[概 要] 簡易しきい値下限値を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKanniDownValue 簡易しきい値下限値
     */
    public void setKanniDownValue(BigDecimal newKanniDownValue) {
        this.kanniDownValue = newKanniDownValue;
    }
    /**
     * <p>[概 要] 下限逸説継続時間を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 下限逸説継続時間
     */
    public int getKanninDownKeizoku() {
        return kanninDownKeizoku;
    }
    /**
     * <p>[概 要] 下限逸説継続時間を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKanninDownKeizoku 下限逸説継続時間
     */
    public void setKanninDownKeizoku(int newKanninDownKeizoku) {
        this.kanninDownKeizoku = newKanninDownKeizoku;
    }
    /**
     * <p>[概 要] 上限逸説継続時間を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 上限逸説継続時間
     */
    public int getKanninUpKeizoku() {
        return kanninUpKeizoku;
    }
    /**
     * <p>[概 要] 上限逸説継続時間を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKanninUpKeizoku 上限逸説継続時間
     */
    public void setKanninUpKeizoku(int newKanninUpKeizoku) {
        this.kanninUpKeizoku = newKanninUpKeizoku;
    }
    /**
     * <p>[概 要] 簡易しきい値ステータスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 簡易しきい値ステータス
     */
    public int getKanniSts() {
        return kanniSts;
    }
    /**
     * <p>[概 要] 簡易しきい値ステータスを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKanniSts 簡易しきい値ステータス
     */
    public void setKanniSts(int newKanniSts) {
        this.kanniSts = newKanniSts;
    }
    /**
     * <p>[概 要] 簡易しきい値上限値を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 簡易しきい値上限値
     */
    public BigDecimal getKanniUpValue() {
        return kanniUpValue;
    }
    /**
     * <p>[概 要] 簡易しきい値上限値を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKanniUpValue 簡易しきい値上限値
     */
    public void setKanniUpValue(BigDecimal newKanniUpValue) {
        this.kanniUpValue = newKanniUpValue;
    }
    /**
     * <p>[概 要] 計測単位名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測単位名称
     */
    public String getKeisokuTaniNm() {
        return keisokuTaniNm;
    }
    /**
     * <p>[概 要] 計測単位名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisokuTaniNm 計測単位名称
     */
    public void setKeisokuTaniNm(String newKeisokuTaniNm) {
        this.keisokuTaniNm = newKeisokuTaniNm;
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
        this.eigyoNm = newEigyoNm;
    }
    /**
     * <p>[概 要] 極性を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 極性
     */
    public String getKyokuseiNm() {
        return kyokuseiNm;
    }
    /**
     * <p>[概 要] 極性を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKyokuseiNm 極性
     */
    public void setKyokuseiNm(String newKyokuseiNm) {
        this.kyokuseiNm = newKyokuseiNm;
    }
    /**
     * <p>[概 要] 処理結果を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 処理結果
     */
    public int getProcResult() {
        return procResult;
    }
    /**
     * <p>[概 要] 処理結果を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newProcResult 処理結果
     */
    public void setProcResult(int newProcResult) {
        this.procResult = newProcResult;
    }
    /**
     * <p>[概 要] 連絡先を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 連絡先
     */
    public String getRenrakuNm() {
        return renrakuNm;
    }
    /**
     * <p>[概 要] 連絡先を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRenrakuNm 連絡先
     */
    public void setRenrakuNm(String newRenrakuNm) {
        this.renrakuNm = newRenrakuNm;
    }
    /**
     * <p>[概 要] 設置フロア名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設置フロア名称
     */
    public String getFloorNm() {
        return floorNm;
    }
    /**
     * <p>[概 要] 設置フロア名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFloorNm 設置フロア名称
     */
    public void setFloorNm(String newFloorNm) {
        this.floorNm = newFloorNm;
    }
    /**
     * <p>[概 要] 号器を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 号器
     */
    public int getGoki() {
        return goki;
    }
    /**
     * <p>[概 要] 号器を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGoki 号器
     */
    public void setGoki(int newGoki) {
        this.goki = newGoki;
    }
    /**
     * <p>[概 要] 通知内容を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 通知内容
     */
    public String getTuchiNm() {
        return tuchiNm;
    }
    /**
     * <p>[概 要] 通知内容を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTuchiNm 通知内容
     */
    public void setTuchiNm(String newTuchiNm) {
        this.tuchiNm = newTuchiNm;
    }
    /**
     * <p>[概 要] ビルランク名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルランク名称
     */
    public String getBlrankNm() {
        return blrankNm;
    }
    /**
     * <p>[概 要] ビルランク名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBlrankNm ビルランク名称
     */
    public void setBlrankNm(String newBlrankNm) {
        this.blrankNm = newBlrankNm;
    }
    /**
     * <p>[概 要] 簡易しきい値管理IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 簡易しきい値管理ID
     */
    public long getKanniShikiiId() {
        return kanniShikiiId;
    }
    /**
     * <p>[概 要] 簡易しきい値管理IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKanniShikiiId 簡易しきい値管理ID
     */
    public void setKanniShikiiId(long newKanniShikiiId) {
        this.kanniShikiiId = newKanniShikiiId;
    }
    /**
     * <p>[概 要] 簡易しきい値名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 簡易しきい値名称
     */
    public String getKanniShikiiNm() {
        return kanniShikiiNm;
    }
    /**
     * <p>[概 要] 簡易しきい値名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKanniShikiiNm 簡易しきい値名称
     */
    public void setKanniShikiiNm(String newKanniShikiiNm) {
        this.kanniShikiiNm = newKanniShikiiNm;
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
        this.scNm = newScNm;
    }
    /**
     * <p>[概 要] 監視装置名称（共有+個別）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置名称（共有+個別）
     */
    public String getSotNm() {
        return sotNm;
    }
    /**
     * <p>[概 要] 監視装置名称（共有+個別）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotNm 監視装置名称（共有+個別）
     */
    public void setSotNm(String newSotNm) {
        this.sotNm = newSotNm;
    }
    /**
     * <p>[概 要] 終了予定日付を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 終了予定日付
     */
    public Timestamp getEndYtiTime() {
        return endYtiTime;
    }
    /**
     * <p>[概 要] 終了予定日付を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEndYtiTime 終了予定日付
     */
    public void setEndYtiTime(Timestamp newEndYtiTime) {
        this.endYtiTime = newEndYtiTime;
    }
    /**
     * <p>[概 要] 計測内容名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測内容名称
     */
    public String getKeisokuNm() {
        return keisokuNm;
    }
    /**
     * <p>[概 要] 計測内容名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisokuNm 計測内容名称
     */
    public void setKeisokuNm(String newKeisokuNm) {
        this.keisokuNm = newKeisokuNm;
    }
    /**
     * <p>[概 要] 簡易しきい値指定区分を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 簡易しきい値指定区分
     */
    public int getKanniKubun() {
        return kanniKubun;
    }
    /**
     * <p>[概 要] 簡易しきい値指定区分を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKanniKubun 簡易しきい値指定区分
     */
    public void setKanniKubun(int newKanniKubun) {
        this.kanniKubun = newKanniKubun;
    }
}

/*
 * $Log: KanniThrhldResCP.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
