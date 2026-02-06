package jp.co.ntt_f.ops.message.cs.monitoring.macroalarmconddisp.macroalarmconddisp;

import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;

/**
 * <p>[概 要] マクロ警報発生条件の情報を保持するクラスです。</p>
 * <p>[詳 細] 特にありません。
 *            ＢＣ、ＤＡＯから呼び出されます。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/05/14 CW22-0151SI 変更。
 *            2008/01/26 v3_2-35 変更。
 * <p>Copyright(c) 2005,2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 久保 崇
 * @author 2007/05/14 方頴慧  CW22-0151SI 変更
 * @author 2008/01/26 井堀 亮佑 v3_2-35 変更
 */
public class MacroAlarmGenCondBO extends AbstractCsMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MacroAlarmGenCondBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 発生・復旧フラグ（警報履歴）です。
     */
    private int heHuFlg = NullValueConstants.INT_NULL;

    /**
     * 発生・復旧名称（警報履歴）です。
     */
    private String heHuNM = null;

    /**
     * 発生・復旧名称（マクロ警報条件）です。
     */
    private String srcHeHuNM = null;

    /**
     * 警報発生・復旧日時です。
     */
    private String khafuDT = null;

    /**
     * ビルランクＣＤです。
     */
    private int blRankCD = NullValueConstants.INT_NULL;

    /**
     * ビルランク名称です。
     */
    private String blRankNM = null;

    /**
     * 設置フロアＣＤです。
     */
    private int floorCD = NullValueConstants.INT_NULL;

    /**
     * 設置フロア名称です。
     */
    private String floorNM = null;

    /**
     * 監視装置ＩＤです。
     */
    private String sotiID = null;

    /**
     * Ｍ系・簡易ＲＥ識別フラグです。
     */
    private int mbFlg = NullValueConstants.INT_NULL;

    /**
     * 警報内容ＣＤです。
     */
    private int keihouCD = NullValueConstants.INT_NULL;

    /**
     * 警報内容名称です。
     */
    private String keihouNM = null;

    /**
     * 警報種別ＣＤです。
     */
    private int keihouSbtCD = NullValueConstants.INT_NULL;

    /**
     * 警報種別名称です。
     */
    private String keihouSbtNM = null;

    /**
     * 地気端子種別ＣＤです。
     */
    private int tikitansiSbtCD = NullValueConstants.INT_NULL;

    /**
     * 警報日時識別です。
     */
    private int keihoDtSbt = NullValueConstants.INT_NULL;

    /**
     * 警報識別ＣＤです。
     */
    private int keihoSibtCD = NullValueConstants.INT_NULL;

    /**
     * 時間しきい値１設定値です。
     */
    private int tm1Value = NullValueConstants.INT_NULL;

    /**
     * 時間しきい値２設定値です。
     */
    private int tm2Value = NullValueConstants.INT_NULL;

    /**
     * 警報識別詳細ＣＤです。
     */
    private int keihoSistCD = NullValueConstants.INT_NULL;

    /**
     * 対応分類ＣＤです。
     */
    private int taioubunruiCD = NullValueConstants.INT_NULL;

    /**
     * 対応分類名称です。
     */
    private String taioubunruiNM = null;

    /**
     * 共有フラグです。
     */
    private int kyoyuFlg = NullValueConstants.INT_NULL;

    /**
     * 警報計測値グループＩＤです。
     */
    private long keisokuGID = NullValueConstants.LONG_NULL;

    /**
     * ブロック支店名称です。
     */
    private String sitenNM = null;

    /**
     * 県域支店名称です。
     */
    private String eigyoNM = null;

    /**
     * サービスセンタ名称です。
     */
    private String scNM = null;

    /**
     * ビル名称です。
     */
    private String billNM = null;

    /**
     * 監視装置名称（共有）です。
     */
    private String sotNM1 = null;

    /**
     * 監視装置名称（個別）です。
     */
    private String sotNM2 = null;

    /**
     * 号器です。
     */
    private int goki = NullValueConstants.INT_NULL;

    /**
     * 設備Ｉ/Ｆ種別ＣＤです。
     */
    private int sotiIFCD = NullValueConstants.INT_NULL;

    /**
     * 資産管理会社名称（ビル）です。
     */
    private String sisnkaiBkNM = null;

    /**
     * 資産管理会社名称（装置）です。
     */
    private String sisnkaiSoNM = null;
    //CW22-0151SI 追加開始
    /**
     * 警報IDです。
     */
    private long keihoID = NullValueConstants.LONG_NULL;
    //CW22-0151SI 追加終了

    // v3_2-35 追加開始
    /**
     * 資産管理会社ＣＤ（ビル）です。
     */
    private short sisnkaiBillCd = NullValueConstants.SHORT_NULL;

    /**
     * 資産管理会社ＣＤ（装置）です。
     */
    private short sisnkaiSoCd = NullValueConstants.SHORT_NULL;
    // v3_2-35 追加終了

    /**
     * 警報計測値履歴リストです。
     */
    private List detailList = new ArrayList();

    /**
     * 件数です。
     */
    private int rowCnt;

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public MacroAlarmGenCondBO() {
        super();
    }

    /**
     * <p>[概 要] 発生・復旧フラグ（警報履歴）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 警報履歴テーブルから取得するパラメータを設定します。
     *            マクロ警報情報、マクロ警報発生条件両方において使用します。</p>
     * @param newHehuFlg 発生・復旧フラグ（警報履歴）
     */
    public void setHeHuFlg(int newHehuFlg) {
        heHuFlg = newHehuFlg;
    }
    /**
     * <p>[概 要] 発生・復旧フラグ（警報履歴）を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 警報履歴テーブルから取得するパラメータを設定します。
     *            マクロ警報情報、マクロ警報発生条件両方において使用します。</p>
     * @return 発生・復旧フラグ（警報履歴）
     */
    public int getHeHuFlg() {
        return heHuFlg;
    }

    /**
     * <p>[概 要] 発生・復旧名称（警報履歴）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 警報履歴テーブルから取得した発生・復旧フラグを使用し、
     *            汎用コードテーブルから取得するパラメータを設定します。
     *            マクロ警報情報、マクロ警報発生条件両方において使用します。</p>
     * @param newHeHuNM 発生・復旧名称（警報履歴）
     */
    public void setHeHuNM(String newHeHuNM) {
        heHuNM = newHeHuNM;
    }
    /**
     * <p>[概 要] 発生・復旧名称（警報履歴）を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 警報履歴テーブルから取得した発生・復旧フラグを使用し、
     *            汎用コードテーブルから取得したパラメータを取得します。
     *            マクロ警報情報、マクロ警報発生条件両方において使用します。</p>
     * @return 発生・復旧名称（警報履歴）
     */
    public String getHeHuNM() {
        return heHuNM;
    }

    /**
     * <p>[概 要] 発生・復旧名称（マクロ警報条件）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] マクロ警報条件テーブルから取得した発生・復旧フラグを使用し、
     *            汎用コードテーブルから取得したパラメータを設定します。
     *            マクロ警報発生条件において使用します。</p>
     * @param newSrcHeHuNM 発生・復旧名称（マクロ警報条件）
     */
    public void setSrcHeHuNM(String newSrcHeHuNM) {
        srcHeHuNM = newSrcHeHuNM;
    }

    /**
     * <p>[概 要] 発生・復旧名称（マクロ警報条件）を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] マクロ警報条件テーブルから取得した発生・復旧フラグを使用し、
     *            汎用コードテーブルから取得したパラメータを取得します。
     *            マクロ警報発生条件において使用します。</p>
     * @return 発生・復旧名称（マクロ警報条件）
     */
    public String getSrcHeHuNM() {
        return srcHeHuNM;
    }

    /**
     * <p>[概 要] 警報発生・復旧日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKhafuDT 警報発生・復旧日時
     */
    public void setKhafuDT(String newKhafuDT) {
        khafuDT = newKhafuDT;
    }

    /**
     * <p>[概 要] 警報発生・復旧日時を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報発生・復旧日時
     */
    public String getKhafuDT() {
        return khafuDT;
    }

    /**
     * <p>[概 要] ビルランクＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBlRankCD ビルランクＣＤ
     */
    public void setBlRankCD(int newBlRankCD) {
        blRankCD = newBlRankCD;
    }
    /**
     * <p>[概 要] ビルランクＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルランクＣＤ
     */
    public int getBlRankCD() {
        return blRankCD;
    }

    /**
     * <p>[概 要] ビルランク名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBlRankNM ビルランク名称
     */
    public void setBlRankNM(String newBlRankNM) {
        blRankNM = newBlRankNM;
    }
    /**
     * <p>[概 要] ビルランク名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルランク名称
     */
    public String getBlRankNM() {
        return blRankNM;
    }

    /**
     * <p>[概 要] 設置フロアＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFloorCD 設置フロアＣＤ
     */
    public void setFloorCD(int newFloorCD) {
        floorCD = newFloorCD;
    }
    /**
     * <p>[概 要] 設置フロアＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設置フロアＣＤ
     */
    public int getFloorCD() {
        return floorCD;
    }

    /**
     * <p>[概 要] 設置フロア名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFloorNM 設置フロア名称
     */
    public void setFloorNM(String newFloorNM) {
        floorNM = newFloorNM;
    }

    /**
     * <p>[概 要] 設置フロア名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設置フロア名称
     */
    public String getFloorNM() {
        return floorNM;
    }

    /**
     * <p>[概 要] 監視装置ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotiID 監視装置ＩＤ
     */
    public void setSotiID(String newSotiID) {
        sotiID = newSotiID;
    }

    /**
     * <p>[概 要] 監視装置ＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置ＩＤ
     */
    public String getSotiID() {
        return sotiID;
    }

    /**
     * <p>[概 要] Ｍ系・簡易ＲＥ識別フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMbFlg Ｍ系・簡易ＲＥ識別フラグ
     */
    public void setMbFlg(int newMbFlg) {
        mbFlg = newMbFlg;
    }
    /**
     * <p>[概 要] Ｍ系・簡易ＲＥ識別フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return Ｍ系・簡易ＲＥ識別フラグ
     */
    public int getMbFlg() {
        return mbFlg;
    }

    /**
     * <p>[概 要] 警報内容ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihouCD 警報内容ＣＤ
     */
    public void setKeihouCD(int newKeihouCD) {
        keihouCD = newKeihouCD;
    }
    /**
     * <p>[概 要] 警報内容ＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報内容ＣＤ
     */
    public int getKeihouCD() {
        return keihouCD;
    }

    /**
     * <p>[概 要] 警報内容名称設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihouNM 警報内容名称
     */
    public void setKeihouNM(String newKeihouNM) {
        keihouNM = newKeihouNM;
    }

    /**
     * <p>[概 要] 警報内容名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報内容名称
     */
    public String getKeihouNM() {
        return keihouNM;
    }

    /**
     * <p>[概 要] 警報種別ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihouSbtCD 警報種別ＣＤ
     */
    public void setKeihouSbtCD(int newKeihouSbtCD) {
        keihouSbtCD = newKeihouSbtCD;
    }
    /**
     * <p>[概 要] 警報種別ＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報種別ＣＤ
     */
    public int getKeihouSbtCD() {
        return keihouSbtCD;
    }

    /**
     * <p>[概 要] 警報種別名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihouSbtNM 警報種別名称
     */
    public void setKeihouSbtNM(String newKeihouSbtNM) {
        keihouSbtNM = newKeihouSbtNM;
    }

    /**
     * <p>[概 要] 警報種別名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報種別名称
     */
    public String getKeihouSbtNM() {
        return keihouSbtNM;
    }

    /**
     * <p>[概 要] 地気端子種別ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTikitansiSbtCD 地気端子種別ＣＤ
     */
    public void setTikitansiSbtCD(int newTikitansiSbtCD) {
        tikitansiSbtCD = newTikitansiSbtCD;
    }
    /**
     * <p>[概 要] 地気端子種別ＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 地気端子種別ＣＤ
     */
    public int getTikitansiSbtCDD() {
        return tikitansiSbtCD;
    }

    /**
     * <p>[概 要] 警報日時識別を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihoDtSbt 警報日時識別
     */
    public void setKeihoDtSbt(int newKeihoDtSbt) {
        keihoDtSbt = newKeihoDtSbt;
    }

    /**
     * <p>[概 要] 警報日時識別を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報日時識別
     */
    public int getKeihoDtSbt() {
        return keihoDtSbt;
    }

    /**
     * <p>[概 要] 警報識別ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihoSibtCD 警報識別ＣＤ
     */
    public void setKeihoSibtCD(int newKeihoSibtCD) {
        keihoSibtCD = newKeihoSibtCD;
    }

    /**
     * <p>[概 要] 警報識別ＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報識別ＣＤ
     */
    public int getKeihoSibtCD() {
        return keihoSibtCD;
    }

    /**
     * <p>[概 要] 時間しきい値１設定値を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 時間しきい値１設定値
     */
    public int getTm1Value() {
        return tm1Value;
    }

    /**
     * <p>[概 要] 時間しきい値１設定値を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTm1Value 時間しきい値１設定値
     */
    public void setTm1Value(int newTm1Value) {
        tm1Value = newTm1Value;
    }

    /**
     * <p>[概 要] 時間しきい値２設定値を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 時間しきい値２設定値
     */
    public int getTm2Value() {
        return tm2Value;
    }

    /**
     * <p>[概 要] 時間しきい値２設定値を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTm2Value 時間しきい値２設定値
     */
    public void setTm2Value(int newTm2Value) {
        tm2Value = newTm2Value;
    }

    /**
     * <p>[概 要] 警報識別詳細ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihoSistCD 警報識別詳細ＣＤ
     */
    public void setKeihoSistCD(int newKeihoSistCD) {
        keihoSistCD = newKeihoSistCD;
    }

    /**
     * <p>[概 要] 警報識別詳細ＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報識別詳細ＣＤ
     */
    public int getKeihoSistCD() {
        return keihoSistCD;
    }

    /**
     * <p>[概 要] 対応分類ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaioubunruiCD 対応分類ＣＤ
     */
    public void setTaioubunruiCD(int newTaioubunruiCD) {
        taioubunruiCD = newTaioubunruiCD;
    }

    /**
     * <p>[概 要] 対応分類ＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応分類ＣＤ
     */
    public int getTaioubunruiCD() {
        return taioubunruiCD;
    }

    /**
     * <p>[概 要] 対応分類名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaioubunruiNM 対応分類名称
     */
    public void setTaioubunruiNM(String newTaioubunruiNM) {
        taioubunruiNM = newTaioubunruiNM;
    }

    /**
     * <p>[概 要] 対応分類名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応分類名称
     */
    public String getTaioubunruiNM() {
        return taioubunruiNM;
    }

    /**
     * <p>[概 要] 共有フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKyoyuFlg 共有フラグ
     */
    public void setKyoyuFlg(int newKyoyuFlg) {
        kyoyuFlg = newKyoyuFlg;
    }

    /**
     * <p>[概 要] 共有フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 共有フラグ
     */
    public int getKyoyuFlg() {
        return kyoyuFlg;
    }

    /**
     * <p>[概 要] 警報計測値グループＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisokuGID 警報計測値グループＩＤ
     */
    public void setKeisokuGID(long newKeisokuGID) {
        keisokuGID = newKeisokuGID;
    }

    /**
     * <p>[概 要] 警報計測値グループＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報計測値グループＩＤ
     */
    public long getKeisokuGID() {
        return keisokuGID;
    }

    /**
     * <p>[概 要] ブロック支店名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSitenNM ブロック支店名称
     */
    public void setSitenNM(String newSitenNM) {
        sitenNM = newSitenNM;
    }

    /**
     * <p>[概 要] ブロック支店名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ブロック支店名称
     */
    public String getSitenNM() {
        return sitenNM;
    }

    /**
     * <p>[概 要] 県域支店名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEigyoNM 県域支店名称
     */
    public void setEigyoNM(String newEigyoNM) {
        eigyoNM = newEigyoNM;
    }

    /**
     * <p>[概 要] 県域支店名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域支店名称
     */
    public String getEigyoNM() {
        return eigyoNM;
    }

    /**
     * <p>[概 要] サービスセンタ名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newScNM サービスセンタ名称
     */
    public void setScNM(String newScNM) {
        scNM = newScNM;
    }

    /**
     * <p>[概 要] サービスセンタ名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サービスセンタ名称
     */
    public String getScNM() {
        return scNM;
    }

    /**
     * <p>[概 要] ビル名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillNM ビル名称
     */
    public void setBillNM(String newBillNM) {
        billNM = newBillNM;
    }

    /**
     * <p>[概 要] ビル名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル名称
     */
    public String getBillNM() {
        return billNM;
    }

    /**
     * <p>[概 要] 監視装置名称（共有）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotNM1 監視装置名称（共有）
     */
    public void setSotNM1(String newSotNM1) {
        sotNM1 = newSotNM1;
    }

    /**
     * <p>[概 要] 監視装置名称（共有）を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置名称（共有）
     */
    public String getSotNM1() {
        return sotNM1;
    }

    /**
     * <p>[概 要] 監視装置名称（個別）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotNM2 監視装置名称（個別）
     */
    public void setSotNM2(String newSotNM2) {
        sotNM2 = newSotNM2;
    }

    /**
     * <p>[概 要] 監視装置名称（個別）を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置名称（個別）
     */
    public String getSotNM2() {
        return sotNM2;
    }

    /**
     * <p>[概 要] 号器を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGoki 号器
     */
    public void setGoki(int newGoki) {
        goki = newGoki;
    }

    /**
     * <p>[概 要] 号器を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 号器
     */
    public int getGoki() {
        return goki;
    }

    /**
     * <p>[概 要] 設備Ｉ/Ｆ種別ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotiIFCD 設備Ｉ/Ｆ種別ＣＤ
     */
    public void setSotiIFCD(int newSotiIFCD) {
        sotiIFCD = newSotiIFCD;
    }

    /**
     * <p>[概 要] 設備Ｉ/Ｆ種別ＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備Ｉ/Ｆ種別ＣＤ
     */
    public int getSotiIFCD() {
        return sotiIFCD;
    }

    /**
     * <p>[概 要] 資産管理会社名称（ビル）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnkaiBkNM 資産管理会社名称（ビル）
     */
    public void setSisnkaiBkNM(String newSisnkaiBkNM) {
        sisnkaiBkNM = newSisnkaiBkNM;
    }

    /**
     * <p>[概 要] 資産管理会社名称（ビル）を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社名称（ビル）
     */
    public String getSisnkaiBkNM() {
        return sisnkaiBkNM;
    }

    /**
     * <p>[概 要] 資産管理会社名称（装置）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnkaiSoNM 資産管理会社名称（装置）
     */
    public void setSisnkaiSoNM(String newSisnkaiSoNM) {
        sisnkaiSoNM = newSisnkaiSoNM;
    }

    /**
     * <p>[概 要] 資産管理会社名称（装置）を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社名称（装置）
     */
    public String getSisnkaiSoNM() {
        return sisnkaiSoNM;
    }

    //CW22-0151SI 追加開始
    /**
     * <p>[概 要] 警報IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihoID 資産管理会社名称（装置）
     */
    public void setKeihoID(long newKeihoID) {
        keihoID = newKeihoID;
    }

    /**
     * <p>[概 要] 警報IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社名称（装置）
     */
    public long getKeihoID() {
        return keihoID;
    }
    //CW22-0151SI 追加終了

    // v3_2-35 追加開始
    /**
     * <p>[概 要] 資産管理会社ＣＤ（ビル）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnkaiBillCd 資産管理会社ＣＤ（ビル）
     */
    public void setSisnkaiBillCd(short newSisnkaiBillCd) {
        sisnkaiBillCd = newSisnkaiBillCd;
    }

    /**
     * <p>[概 要] 資産管理会社ＣＤ（ビル）を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社ＣＤ（ビル）
     */
    public short getSisnkaiBillCd() {
        return sisnkaiBillCd;
    }

    /**
     * <p>[概 要] 資産管理会社ＣＤ（装置）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnkaiSoCd 資産管理会社ＣＤ（装置）
     */
    public void setSisnkaiSoCd(short newSisnkaiSoCd) {
        sisnkaiSoCd = newSisnkaiSoCd;
    }

    /**
     * <p>[概 要] 資産管理会社ＣＤ（装置）を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社ＣＤ（装置）
     */
    public short getSisnkaiSoCd() {
        return sisnkaiSoCd;
    }
    // v3_2-35 追加終了

    /**
     * <p>[概 要] 警報計測値履歴リストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDetailList 警報計測値履歴リスト
     */
    public void setDetailList(List newDetailList) {
        detailList = newDetailList;
    }
    /**
     * <p>[概 要] 警報計測値履歴リストを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報計測値履歴リスト
     */
    public List getDetailList() {
        return detailList;
    }

    /**
     * <p>[概 要] 件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRowCnt 件数
     */
    public void setRowCnt(int newRowCnt) {
        rowCnt = newRowCnt;
    }

    /**
     * <p>[概 要] 件数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 件数
     */
    public int getRowCnt() {
        return rowCnt;
    }

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {
        StringBuffer sb = new StringBuffer();

        sb.append(super.toString());

        sb.append(", heHuFlg = ");
        sb.append(heHuFlg);
        sb.append(", heHuNM = ");
        sb.append(heHuNM);
        sb.append(", khafuDT = ");
        sb.append(khafuDT);
        sb.append(", blRankCD = ");
        sb.append(blRankCD);
        sb.append(", blRankNM = ");
        sb.append(blRankNM);
        sb.append(", floorCD = ");
        sb.append(floorCD);
        sb.append(", floorNM = ");
        sb.append(floorNM);
        sb.append(", sotiID = ");
        sb.append(sotiID);
        sb.append(", mbFlg = ");
        sb.append(mbFlg);
        sb.append(", keihouCD = ");
        sb.append(keihouCD);
        sb.append(", keihouNM = ");
        sb.append(keihouNM);
        sb.append(", keihouSbtCD = ");
        sb.append(keihouSbtCD);
        sb.append(", keihouSbtNM = ");
        sb.append(keihouSbtNM);
        sb.append(", tikitansiSbtCD = ");
        sb.append(tikitansiSbtCD);
        sb.append(", keihoDtSbt = ");
        sb.append(keihoDtSbt);
        sb.append(", keihoSibtCD = ");
        sb.append(keihoSibtCD);
        sb.append(", tm1Value = ");
        sb.append(tm1Value);
        sb.append(", tm2Value = ");
        sb.append(tm2Value);
        sb.append(", keihoSistCD = ");
        sb.append(keihoSistCD);
        sb.append(", taioubunruiCD = ");
        sb.append(taioubunruiCD);
        sb.append(", taioubunruiNM = ");
        sb.append(taioubunruiNM);
        sb.append(", kyoyuFlg = ");
        sb.append(kyoyuFlg);
        sb.append(", keisokuGID = ");
        sb.append(keisokuGID);
        sb.append(", sitenNM = ");
        sb.append(sitenNM);
        sb.append(", eigyoNM = ");
        sb.append(eigyoNM);
        sb.append(", scNM = ");
        sb.append(scNM);
        sb.append(", billNM = ");
        sb.append(billNM);
        sb.append(", sotNM1 = ");
        sb.append(sotNM1);
        sb.append(", sotNM2 = ");
        sb.append(sotNM2);
        sb.append(", goki = ");
        sb.append(goki);
        sb.append(", sotiIFCD = ");
        sb.append(sotiIFCD);
        sb.append(", sisnkaiBkNM = ");
        sb.append(sisnkaiBkNM);
        sb.append(", sisnkaiSoNM = ");
        sb.append(sisnkaiSoNM);
        //CW22-0151SI 追加開始
        sb.append(", keihoID = ");
        sb.append(keihoID);
        //CW22-0151SI 追加終了
        // v3_2-35 追加開始
        sb.append(", sisnkaiBillCd = ");
        sb.append(sisnkaiBillCd);
        sb.append(", sisnkaiSoCd = ");
        sb.append(sisnkaiSoCd);
        // v3_2-35 追加終了
        sb.append(", detailList = {");
        int size = detailList.size();
        for (int i = 0; i < size; i++) {
            if (0 < i) {
                sb.append(", ");
            }
            sb.append("[");
            sb.append(i);
            sb.append("] = ");
            sb.append("{");
            sb.append(detailList.get(i));
            sb.append("}");
        }
        sb.append("}");

        return sb.toString();
    }
}

/*
 * $Log: MacroAlarmGenCondBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */