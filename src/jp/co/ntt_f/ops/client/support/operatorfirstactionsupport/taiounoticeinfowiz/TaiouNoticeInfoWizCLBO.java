package jp.co.ntt_f.ops.client.support.operatorfirstactionsupport.taiounoticeinfowiz;

import java.util.List;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.taiounoticeinfowiz.TaioubunruiSysalmSetJoEnBO;

/**
 * <p>[概 要] 対応分類・アラーム作成ウィザードのＢＯ</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2007/12/17 v3_2-35 新規</p>
 * <p>[履 歴] 2008/05/14 CW32-0482 SI(2)修正</p>
 * <p>Copyright(c) 2007,2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/12/17 尹 星晋 初版
 * @author 2008/05/14 富永　賢士 CW32-0482 SI(2)修正
 */
public class TaiouNoticeInfoWizCLBO {
    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TaiouNoticeInfoWizCLBO.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";
    /**
     * 対応分類（新規）
     */
    public static final int STARTUPSBT_TAIOUBUNRUI_ADD = 1;
    /**
     * 対応分類（変更）
     */
    public static final int STARTUPSBT_TAIOUBUNRUI_CHANGE = 2;
    /**
     * アラーム（新規）
     */
    public static final int STARTUPSBT_ARAMU_ADD = 3;
    /**
     * アラーム（変更）
     */
    public static final int STARTUPSBT_ARAMU_CHANGE = 4;
    // CW32-0482 SI(2)追加開始
    /**
     * 設備群・設備種別群ステータス　コンボ設定要状態
     */
    public static final int SOTIGN_SBTGN_STS_COMBOSET_REQ = 1;
    /**
     * 設備群・設備種別群ステータス　コンボ設定済状態
     */
    public static final int SOTIGN_SBTGN_STS_COMBOSET_COMP = 0;
    // CW32-0482 SI(2)追加終了
    /**
     * 起動元種別です。
     */
    private int startUpSbt = NullValueConstants.INT_NULL;
    /**
     * 選択OPCです。
     */
    private int selectOpcSbtCd = NullValueConstants.INT_NULL;
    /**
     * 対応分類条件En・アラーム設定条件EnBOです。
     */
    private TaioubunruiSysalmSetJoEnBO enData = null;
    /**
     * 対応分類名称／アラーム名称です。
     */
    private String taioubunruiNmAlmNm = null;
    /**
     * 変更前条件区分（ステップ用)です。
     */
    private int beforejokenKbn = NullValueConstants.INT_NULL;
    /**
     * 対応分類名称（ウィザード条件設定）です。
     */
    private String taioubunruiNmw = null;
    /**
     * ビル資産管理会社名称です。
     */
    private String sisnkaiBillNm = null;
    /**
     * 装置資産管理会社名称です。
     */
    private String sisnkaiSotNm = null;
    /**
     * 変更前装置資産管理会社ＣＤです。
     */
    private int beforeSisnkaiSotCd = NullValueConstants.INT_NULL;
    /**
     * 設備群名称です。
     */
    private String sotignNm = null;
    /**
     * 設備種別群名称です。
     */
    private String sotisbtNm = null;
    /**
     * 県域支店ＣＤです。
     */
    private int eigyoCd = NullValueConstants.INT_NULL;
    /**
     * 県域支店名称です。
     */
    private String eigyoNm = null;
    /**
     * 個別監視／基本監視区分です。
     */
    private int kansiFlg = NullValueConstants.INT_NULL;
    /**
     * サービスセンタＣＤです。
     */
    private int scCd = NullValueConstants.INT_NULL;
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
     * ビル名称（表示用）（ビルランク＋ビル名称）です。
     */
    private String dispBillNm = null;
    /**
     * 変更前ビルＩＤです。
     */
    private String beforeBillId = null;
    /**
     * 変更前装置ＩＤです。
     */
    private String beforeSotiId = null;
    /**
     * 変更前条件区分です。
     */
    private int beforejoken = NullValueConstants.INT_NULL;
    /**
     * ビルの特定次ステップです。
     */
    private int billstep = NullValueConstants.INT_NULL;
    /**
     * 変更前ビルの特定次ステップです。
     */
    private int beforeBillstep = NullValueConstants.INT_NULL;
    /**
     * 設置フロアCDです。
     */
    private int floorCd = NullValueConstants.INT_NULL;
    /**
     * 設置フロア名称です。
     */
    private String floorNm = null;
    /**
     * 監視装置名称（共有＋個別）です。
     */
    private String sotNm = null;
    /**
     * 号器です。
     */
    private int goKi = NullValueConstants.INT_NULL;
    /**
     * 設備・号器名称です。
     */
    private String setubiGokiNm = null;
    /**
     * 選択用装置群CD（設備・号器絞り込み用)です。
     */
    private int selectSotignCd = NullValueConstants.INT_NULL;
    /**
     * 選択用装置種別群CD（設備・号器絞り込み用)です。
     */
    private int selectSotisbtCd = NullValueConstants.INT_NULL;
    // CW32-0482 SI(2)追加開始
    /**
     * 設備群・設備種別群ステータスです。
     */
    private int sotignSbtgnSts = NullValueConstants.INT_NULL;
    // CW32-0482 SI(2)追加終了
    /**
     * 対応分類コンボリストです。
     */
    private List taioubunruiComboList = null;
    /**
     * ビル資産会社コンボリストです。
     */
    private List sisnkaiBillComboList = null;
    /**
     * 設備種別群コンボリストです。
     */
    private List sotisbtComboList = null;
    /**
     * 県域コンボリストです。
     */
    private List eigyoComboList = null;
    /**
     * サービスセンタコンボリストです。
     */
    private List scComboList = null;
    /**
     * ビル一覧リストです。
     */
    private List billList = null;
    /**
     * フロアコンボリストです。
     */
    private List floorComboList = null;
    /**
     * 設備・号器一覧リストです。
     */
    private List setubiGokiList = null;
    /**
     * 設備群コンボリストです。
     */
    private List sotignComboList = null;
    /**
     * 警報種別コンボリストです。
     */
    private List keihousbtComboList = null;
    /**
     * 警報内容一覧リストです。
     */
    private List keihouNaiyoList = null;
    /**
     * 設定警報内容一覧です。
     */
    private List setupKeihouList = null;
    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public TaiouNoticeInfoWizCLBO() {
        super();
        enData = new TaioubunruiSysalmSetJoEnBO();
    }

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
    /**
     * <p>[概 要] 変更前条件区分（ステップ用)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 変更前条件区分（ステップ用)
     */
    public int getBeforejokenKbn() {
        return beforejokenKbn;
    }
    /**
     * <p>[概 要] 変更前条件区分（ステップ用)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBeforejokenKbn 変更前条件区分（ステップ用)
     */
    public void setBeforejokenKbn(int newBeforejokenKbn) {
        this.beforejokenKbn = newBeforejokenKbn;
    }
    /**
     * <p>[概 要] ビル一覧リストを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル一覧リスト
     */
    public List getBillList() {
        return billList;
    }
    /**
     * <p>[概 要] ビル一覧リストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillList ビル一覧リスト
     */
    public void setBillList(List newBillList) {
        this.billList = newBillList;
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
     * <p>[概 要] 県域支店ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域支店ＣＤ
     */
    public int getEigyoCd() {
        return eigyoCd;
    }
    /**
     * <p>[概 要] 県域支店ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEigyoCd 県域支店ＣＤ
     */
    public void setEigyoCd(int newEigyoCd) {
        this.eigyoCd = newEigyoCd;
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
     * <p>[概 要]  県域コンボリストを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return  県域コンボリスト
     */
    public List getEigyoComboList() {
        return eigyoComboList;
    }
    /**
     * <p>[概 要] フロアコンボリストを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return fフロアコンボリスト
     */
    public List getFloorComboList() {
        return floorComboList;
    }
    /**
     * <p>[概 要] フロアコンボリストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFloorComboList フロアコンボリスト
     */
    public void setFloorComboList(List newFloorComboList) {
        this.floorComboList = newFloorComboList;
    }
    /**
     * <p>[概 要] 個別監視／基本監視区分を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 個別監視／基本監視区分
     */
    public int getKansiFlg() {
        return kansiFlg;
    }
    /**
     * <p>[概 要] 個別監視／基本監視区分を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKansiFlg 個別監視／基本監視区分
     */
    public void setKansiFlg(int newKansiFlg) {
        this.kansiFlg = newKansiFlg;
    }
    /**
     * <p>[概 要] 警報内容一覧リストを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報内容一覧リスト
     */
    public List getKeihouNaiyoList() {
        return keihouNaiyoList;
    }
    /**
     * <p>[概 要] 警報内容一覧リストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihouNaiyoList 警報内容一覧リスト
     */
    public void setKeihouNaiyoList(List newKeihouNaiyoList) {
        this.keihouNaiyoList = newKeihouNaiyoList;
    }
    /**
     * <p>[概 要] 警報種別コンボリストを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報種別コンボリスト
     */
    public List getKeihousbtComboList() {
        return keihousbtComboList;
    }
    /**
     * <p>[概 要] 警報種別コンボリストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihousbtComboList 警報種別コンボリスト
     */
    public void setKeihousbtComboList(List newKeihousbtComboList) {
        this.keihousbtComboList = newKeihousbtComboList;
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
        this.scCd = newScCd;
    }
    /**
     * <p>[概 要] サービスセンタコンボリストを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サービスセンタコンボリスト
     */
    public List getScComboList() {
        return scComboList;
    }
    /**
     * <p>[概 要] サービスセンタコンボリストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newScComboList サービスセンタコンボリスト
     */
    public void setScComboList(List newScComboList) {
        this.scComboList = newScComboList;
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
     * <p>[概 要] 選択OPCを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 選択OPC
     */
    public int getSelectOpcSbtCd() {
        return selectOpcSbtCd;
    }
    /**
     * <p>[概 要] 選択OPCを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSelectOpcSbtCd 選択OPC
     */
    public void setSelectOpcSbtCd(int newSelectOpcSbtCd) {
        this.selectOpcSbtCd = newSelectOpcSbtCd;
    }
    /**
     * <p>[概 要] 設備・号器一覧リストを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備・号器一覧リスト
     */
    public List getSetubiGokiList() {
        return setubiGokiList;
    }
    /**
     * <p>[概 要] 設備・号器一覧リストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSetubiGokiList 設備・号器一覧リスト
     */
    public void setSetubiGokiList(List newSetubiGokiList) {
        this.setubiGokiList = newSetubiGokiList;
    }
    /**
     * <p>[概 要] 設備群コンボリストを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備群コンボリスト
     */
    public List getSotignComboList() {
        return sotignComboList;
    }
    /**
     * <p>[概 要] 設備群コンボリストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotignComboList 設備群コンボリスト
     */
    public void setSotignComboList(List newSotignComboList) {
        this.sotignComboList = newSotignComboList;
    }
    /**
     * <p>[概 要] 設備群名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備群名称
     */
    public String getSotignNm() {
        return sotignNm;
    }
    /**
     * <p>[概 要] 設備群名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotignNm 設備群名称
     */
    public void setSotignNm(String newSotignNm) {
        this.sotignNm = newSotignNm;
    }
    /**
     * <p>[概 要] 設備種別群コンボリストを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備種別群コンボリスト
     */
    public List getSotisbtComboList() {
        return sotisbtComboList;
    }
    /**
     * <p>[概 要] 設備種別群コンボリストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newsotisbtComboList 設備種別群コンボリスト
     */
    public void setSotisbtComboList(List newsotisbtComboList) {
        this.sotisbtComboList = newsotisbtComboList;
    }
    /**
     * <p>[概 要] 設備種別群名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備種別群名称
     */
    public String getSotisbtNm() {
        return sotisbtNm;
    }
    /**
     * <p>[概 要] 設備種別群名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotisbtNm 設備種別群名称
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
    public String getSisnkaiSotNm() {
        return sisnkaiSotNm;
    }
    /**
     * <p>[概 要] 装置資産管理会社名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnkaiSotNm 装置資産管理会社名称
     */
    public void setSisnkaiSotNm(String newSisnkaiSotNm) {
        this.sisnkaiSotNm = newSisnkaiSotNm;
    }
    /**
     * <p>[概 要] 対応分類コンボリストを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応分類コンボリスト
     */
    public List getTaioubunruiComboList() {
        return taioubunruiComboList;
    }
    /**
     * <p>[概 要] 対応分類コンボリストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaioubunruiComboList 対応分類コンボリスト
     */
    public void setTaioubunruiComboList(List newTaioubunruiComboList) {
        this.taioubunruiComboList = newTaioubunruiComboList;
    }
    /**
     * <p>[概 要] 県域コンボリストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEigyoComboList 県域コンボリスト
     */
    public void setEigyoComboList(List newEigyoComboList) {
        this.eigyoComboList = newEigyoComboList;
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
    public int getGoKi() {
        return goKi;
    }
   /**
    * <p>[概 要] 号器を設定します。</p>
    * <p>[詳 細] 特にありません。</p>
    * <p>[備 考] 特にありません。</p>
    * @param newGoKi 号器
    */
    public void setGoKi(int newGoKi) {
        this.goKi = newGoKi;
    }
   /**
    * <p>[概 要] 変更前ビルの特定次ステップを返します。</p>
    * <p>[詳 細] 特にありません。</p>
    * <p>[備 考] 特にありません。</p>
    * @return 変更前ビルの特定次ステップ
    */
    public int getBeforeBillstep() {
        return beforeBillstep;
    }
   /**
    * <p>[概 要] 変更前ビルの特定次ステップを設定します。</p>
    * <p>[詳 細] 特にありません。</p>
    * <p>[備 考] 特にありません。</p>
    * @param newBillstep 変更前ビルの特定次ステップ
    */
    public void setBeforeBillstep(int newBillstep) {
        this.beforeBillstep = newBillstep;
    }
   /**
    * <p>[概 要] 変更前ビルＩＤを返します。</p>
    * <p>[詳 細] 特にありません。</p>
    * <p>[備 考] 特にありません。</p>
    * @return 変更前ビルＩＤ
    */
    public String getBeforeBillId() {
        return beforeBillId;
    }
   /**
    * <p>[概 要] 変更前ビルＩＤを設定します。</p>
    * <p>[詳 細] 特にありません。</p>
    * <p>[備 考] 特にありません。</p>
    * @param newBeforeBillId 変更前ビルＩＤ
    */
    public void setBeforeBillId(String newBeforeBillId) {
        this.beforeBillId = newBeforeBillId;
    }
    /**
     * <p>[概 要] 変更前装置ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 変更前装置ＩＤ
     */
    public String getBeforeSotiId() {
        return beforeSotiId;
    }
    /**
     * <p>[概 要] 変更前装置ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBeforeSotiId 変更前装置ＩＤ
     */
    public void setBeforeSotiId(String newBeforeSotiId) {
        beforeSotiId = newBeforeSotiId;
    }
    /**
     * <p>[概 要] 変更前条件区分を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 変更前条件区分
     */
    public int getBeforejoken() {
        return beforejoken;
    }
    /**
     * <p>[概 要] 変更前条件区分を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBeforejoken 変更前条件区分
     */
    public void setBeforejoken(int newBeforejoken) {
        beforejoken = newBeforejoken;
    }
   /**
    * <p>[概 要] ビルの特定次ステップを返します。</p>
    * <p>[詳 細] 特にありません。</p>
    * <p>[備 考] 特にありません。</p>
    * @return ビルの特定次ステップ
    */
    public int getBillstep() {
        return billstep;
    }
   /**
    * <p>[概 要] ビルの特定次ステップを設定します。</p>
    * <p>[詳 細] 特にありません。</p>
    * <p>[備 考] 特にありません。</p>
    * @param newBillstep ビルの特定次ステップ
    */
    public void setBillstep(int newBillstep) {
        this.billstep = newBillstep;
    }
   /**
    * <p>[概 要] 設置フロアCDを返します。</p>
    * <p>[詳 細] 特にありません。</p>
    * <p>[備 考] 特にありません。</p>
    * @return フロアCD
    */
    public int getFloorCd() {
        return floorCd;
    }
   /**
    * <p>[概 要] 設置フロアCDを設定します。</p>
    * <p>[詳 細] 特にありません。</p>
    * <p>[備 考] 特にありません。</p>
    * @param newFloorCd フロアCD
    */
    public void setFloorCd(int newFloorCd) {
        this.floorCd = newFloorCd;
    }
   /**
    * <p>[概 要] 設定警報内容一覧を返します。</p>
    * <p>[詳 細] 特にありません。</p>
    * <p>[備 考] 特にありません。</p>
    * @return 設定警報内容一覧
    */
    public List getSetupKeihouList() {
        return setupKeihouList;
    }
   /**
    * <p>[概 要] 遷移イベントを設定します。</p>
    * <p>[詳 細] 特にありません。</p>
    * <p>[備 考] 特にありません。</p>
    * @param newSetupKeihouNaiyoList 設定警報内容一覧
    */
    public void setSetupKeihouList(List newSetupKeihouNaiyoList) {
        this.setupKeihouList = newSetupKeihouNaiyoList;
    }
    /**
     * <p>[概 要] 変更前装置資産管理会社ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 変更前装置資産管理会社ＣＤ
     */
    public int getBeforeSisnkaiSotCd() {
        return beforeSisnkaiSotCd;
    }
    /**
     * <p>[概 要] 変更前装置資産管理会社ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBeforeSisnkaiSotCd 変更前装置資産管理会社ＣＤ
     */
    public void setBeforeSisnkaiSotCd(int newBeforeSisnkaiSotCd) {
        this.beforeSisnkaiSotCd = newBeforeSisnkaiSotCd;
    }
    /**
     * <p>[概 要] ビル名称（表示用）（ビルランク＋ビル名称）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 変更前装置資産管理会社ＣＤ
     */
    public String getDispBillNm() {
        return dispBillNm;
    }
    /**
     * <p>[概 要] ビル名称（表示用）（ビルランク＋ビル名称）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDispBillNm ビル名称（表示用）（ビルランク＋ビル名称）
     */
    public void setDispBillNm(String newDispBillNm) {
        this.dispBillNm = newDispBillNm;
    }
   /**
    * <p>[概 要] 設備・号器を返します。</p>
    * <p>[詳 細] 特にありません。</p>
    * <p>[備 考] 特にありません。</p>
    * @return 設備・号器
    */
    public String getSetubiGokiNm() {
        return setubiGokiNm;
    }
   /**
    * <p>[概 要] 設備・号器を設定します。</p>
    * <p>[詳 細] 特にありません。</p>
    * <p>[備 考] 特にありません。</p>
    * @param newSetubiGokiNm 設備・号器
    */
    public void setSetubiGokiNm(String newSetubiGokiNm) {
        this.setubiGokiNm = newSetubiGokiNm;
    }
    /**
     * <p>[概 要] ビル資産会社コンボリストを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル資産会社コンボリスト
     */
    public List getSisnkaiBillComboList() {
        return sisnkaiBillComboList;
    }
    /**
     * <p>[概 要] ビル資産会社コンボリストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnkaiBillComboList ビル資産会社コンボリスト
     */
    public void setSisnkaiBillComboList(List newSisnkaiBillComboList) {
        this.sisnkaiBillComboList = newSisnkaiBillComboList;
    }
   /**
    * <p>[概 要] 監視装置名称（共有＋個別）を返します。</p>
    * <p>[詳 細] 特にありません。</p>
    * <p>[備 考] 特にありません。</p>
    * @return 監視装置名称（共有＋個別）
    */
    public String getSotNm() {
        return sotNm;
    }
   /**
    * <p>[概 要] 監視装置名称（共有＋個別）を設定します。</p>
    * <p>[詳 細] 特にありません。</p>
    * <p>[備 考] 特にありません。</p>
    * @param newSotNm 監視装置名称（共有＋個別）
    */
    public void setSotNm(String newSotNm) {
        this.sotNm = newSotNm;
    }
    /**
     * <p>[概 要] 対応分類名称／アラーム名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応分類名称／アラーム名称
     */
    public String getTaioubunruiNmAlmNm() {
        return taioubunruiNmAlmNm;
    }
    /**
     * <p>[概 要] 対応分類名称／アラーム名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaioubunruiNmAlmNm 対応分類名称／アラーム名称
     */
    public void setTaioubunruiNmAlmNm(String newTaioubunruiNmAlmNm) {
        this.taioubunruiNmAlmNm = newTaioubunruiNmAlmNm;
    }
    /**
     * <p>[概 要] 選択用装置群CD（設備・号器絞り込み用)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 装置群CD（ウィザード条件設定）
     */
    public int getSelectSotignCd() {
        return selectSotignCd;
    }
    /**
     * <p>[概 要] 選択用装置群CD（設備・号器絞り込み用)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSelectSotignCd 装置群CD（ウィザード条件設定）
     */
    public void setSelectSotignCd(int newSelectSotignCd) {
        selectSotignCd = newSelectSotignCd;
    }
    /**
     * <p>[概 要] 選択用装置種別群CD（設備・号器絞り込み用)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 装置種別群CD（ウィザード条件設定）
     */
    public int getSelectSotisbtCd() {
        return selectSotisbtCd;
    }
    /**
     * <p>[概 要] 選択用装置種別群CD（設備・号器絞り込み用)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSelectSotisbtCd 装置種別群CD（ウィザード条件設定）
     */
    public void setSelectSotisbtCd(int newSelectSotisbtCd) {
        selectSotisbtCd = newSelectSotisbtCd;
    }
    // CW32-0482 SI(2)追加開始
    /**
     * <p>[概 要] 設備群・設備種別群ステータスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備群・設備種別群ステータス
     */
    public int getSotignSbtgnSts() {
        return sotignSbtgnSts;
    }
    /**
     * <p>[概 要] 設備群・設備種別群ステータスを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotignSbtgnSts 設備群・設備種別群ステータス
     */
    public void setSotignSbtgnSts(int newSotignSbtgnSts) {
        sotignSbtgnSts = newSotignSbtgnSts;
    }
    // CW32-0482 SI(2)追加終了
}

/*
 * $Log: TaiouNoticeInfoWizCLBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */