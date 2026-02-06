package jp.co.ntt_f.ops.client.support.operatorfirstactionsupport.taiounoticeinfowiz;

import java.util.List;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.taiounoticeinfowiz.TaioubunruiSysalmSetJoEnBO;

/**
 * <p>[概 要対応分類・アラーム作成ウィザード画面返却パラメータです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2007/12/20 v3_2-35 新規</p>
 * <p>[履 歴] 2008/04/01 CW32-0417SIバグ修正</p>
 * <p>Copyright(c) 2007,2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/12/20 尹 星晋 初版
 * @author 2008/04/01 胡 佳平 CW32-0417SI修正
 */
public class TaiouNoticeInfoWizResCP {
    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TaiouNoticeInfoWizResCP.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";
    /**
     * 処理結果定数です。（正常）
     */
    public static final int PROCRESULT_OK = 0;
    /**
     * 処理結果定数です。（キャンセル）
     */
    public static final int PROCRESULT_CANCEL = 1;
    /**
     * 処理結果定数です。（削除済エラー）
     */
    public static final int PROCRESULT_EXISTERR = 2;
    /**
     * 処理結果定数です。（条件削除済エラー）
     */
    public static final int PROCRESULT_EXISTERR_JOKEN = 3;
    /**
     * 処理結果定数です。（異常）
     */
    public static final int PROCRESULT_ERR = 9;
    /**
     * 処理結果です。
     */
    private int procResult = NullValueConstants.INT_NULL;
    /**
     * 対応分類条件ID／アラーム設定条件ＩＤです。
     */
    private long jokenId = NullValueConstants.INT_NULL;
    /**
     * 対応分類条件／アラーム設定条件名称です。
     */
    private String jokenNm = null;
    /**
     * 対応分類名称（アラームWIZのみ）です。
     */
    private String taioubunruiNmw = null;
    /**
     * 対応分類名称／アラーム名称です。
     */
    private String taioubunruiAlmNm = null;
    /**
     * 装置資産管理会社名称です。
     */
    private String sisnkiSotNm = null;
    /**
     * ビル資産管理会社名称です。
     */
    private String sisnkaiBillNm = null;
    /**
     * 装置群名称です。
     */
    private String sotignNm = null;
    /**
     * 装置種別群名称です。
     */
    private String sotisbtNm = null;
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
     * 装置名称（共有＋個別）です。
     */
    private String sotNm = null;
    /**
     * 号器です。
     */
    private int goki = NullValueConstants.INT_NULL;
    // CW32-0417 SI追加開始
    /**
     * 対応分類条件En・アラーム設定条件EnBOです。
     */
    private TaioubunruiSysalmSetJoEnBO enData = null;
    // CW32-0417 SI追加終了
    /**
     * 設定警報内容一覧リストです。
     */
    private List setteikeihounaiyou = null;
    /**
     * <p>[概 要] 対応分類名称／アラーム名称を返します。</p>
     * <p>[備 考] サーバから取得、設定した値を設定</p>
     * <p>[備 考] 特にありません</p>
     * @return 対応分類名称／アラーム名称
     */
    public String getTaioubunruiAlmNm() {
        return taioubunruiAlmNm;
    }
    /**
     * <p>[概 要] 対応分類名称／アラーム名称を設定します。</p>
     * <p>[備 考] サーバから取得、設定した値を設定</p>
     * <p>[備 考] 特にありません</p>
     * @param newTaioubunruiAlmNm 対応分類名称／アラーム名称
     */
    public void setTaioubunruiAlmNm(String newTaioubunruiAlmNm) {
        this.taioubunruiAlmNm = newTaioubunruiAlmNm;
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
     * @param newBillNm billNm を設定。
     */
    public void setBillNm(String newBillNm) {
        this.billNm = newBillNm;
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
     * @param newEigyoNm 県域支店名称。
     */
    public void setEigyoNm(String newEigyoNm) {
        this.eigyoNm = newEigyoNm;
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
     * <p>[概 要] 設定警報内容一覧リストを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設定警報内容一覧リスト
     */
    public List getSetteikeihounaiyou() {
        return setteikeihounaiyou;
    }
    /**
     * <p>[概 要] 設定警報内容一覧リストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSetteikeihounaiyou 設定警報内容一覧リスト
     */
    public void setSetteikeihounaiyou(List newSetteikeihounaiyou) {
        this.setteikeihounaiyou = newSetteikeihounaiyou;
    }
    /**
     * <p>[概 要] 装置群名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 装置群名称
     */
    public String getSotignNm() {
        return sotignNm;
    }
    /**
     * <p>[概 要] 装置群名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotignNm 装置群名称
     */
    public void setSotignNm(String newSotignNm) {
        this.sotignNm = newSotignNm;
    }
    /**
     * <p>[概 要] 装置種別群名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 装置種別群名称
     */
    public String getSotisbtNm() {
        return sotisbtNm;
    }
    /**
     * <p>[概 要] 装置種別群名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotisbtNm 装置種別群名称
     */
    public void setSotisbtNm(String newSotisbtNm) {
        this.sotisbtNm = newSotisbtNm;
    }
    /**
     * <p>[概 要] ビル資産管理会社名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル資産管理会社名称
     */
    public String getSisnkaiBillNm() {
        return sisnkaiBillNm;
    }
    /**
     * <p>[概 要] ビル資産管理会社名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnkaiBillNm ビル資産管理会社名称
     */
    public void setSisnkaiBillNm(String newSisnkaiBillNm) {
        this.sisnkaiBillNm = newSisnkaiBillNm;
    }
    /**
     * <p>[概 要] 装置資産管理会社名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 装置資産管理会社名称
     */
    public String getSisnkiSotNm() {
        return sisnkiSotNm;
    }
    /**
     * <p>[概 要] 装置資産管理会社名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnkiSotNm 装置資産管理会社名称
     */
    public void setSisnkiSotNm(String newSisnkiSotNm) {
        this.sisnkiSotNm = newSisnkiSotNm;
    }
    /**
     * <p>[概 要] 装置名称（共有＋個別）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 装置名称（共有＋個別）
     */
    public String getSotNm() {
        return sotNm;
    }
    /**
     * <p>[概 要] 装置名称（共有＋個別）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotNm 装置名称（共有＋個別）
     */
    public void setTaiouSotNm(String newSotNm) {
        this.sotNm = newSotNm;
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
     * <p>[概 要] 対応分類条件ID／アラーム設定条件ＩＤ を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応分類条件ID／アラーム設定条件ＩＤ
     */
    public long getJokenId() {
        return jokenId;
    }
    /**
     * <p>[概 要] 対応分類条件ID／アラーム設定条件ＩＤ を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newJokenId 対応分類条件ID／アラーム設定条件ＩＤ
     */
    public void setJokenId(long newJokenId) {
        this.jokenId = newJokenId;
    }
    /**
     * <p>[概 要] 対応分類条件／アラーム設定条件名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応分類条件／アラーム設定条件名称
     */
    public String getJokenNm() {
        return jokenNm;
    }
    /**
     * <p>[概 要] 対応分類条件／アラーム設定条件名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newJokenNm 対応分類条件／アラーム設定条件名称
     */
    public void setJokenNm(String newJokenNm) {
        this.jokenNm = newJokenNm;
    }
    /**
     * <p>[概 要] 対応分類名称（ウィザード条件設定）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応分類名称（ウィザード条件設定）
     */
    public String getTaioubunruiNmw() {
        return taioubunruiNmw;
    }
    /**
     * <p>[概 要] 対応分類名称（ウィザード条件設定）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaioubunruiNmw 対応分類名称（ウィザード条件設定）
     */
    public void setTaioubunruiNmw(String newTaioubunruiNmw) {
        this.taioubunruiNmw = newTaioubunruiNmw;
    }
    // CW32-0417 SI追加開始
    /**
     * <p>[概 要] 対応分類条件En・アラーム設定条件EnBOを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
    * @return 対応分類条件En・アラーム設定条件EnBO
    */
    public TaioubunruiSysalmSetJoEnBO getTaioualmBO() {
        return enData;
    }
    /**
     * <p>[概 要] 対応分類条件En・アラーム設定条件EnBOを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
    * @param newEnData 対応分類条件En・アラーム設定条件EnBO
    */
    public void setTaioualmBO(TaioubunruiSysalmSetJoEnBO newEnData) {
        this.enData = newEnData;
    }
    // CW32-0417 SI追加終了
}

/*
 * $Log: TaiouNoticeInfoWizResCP.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */