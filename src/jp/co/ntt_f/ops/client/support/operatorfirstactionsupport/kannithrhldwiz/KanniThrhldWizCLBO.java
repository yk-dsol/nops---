package jp.co.ntt_f.ops.client.support.operatorfirstactionsupport.kannithrhldwiz;

import java.util.List;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.kannithrhldwiz.KanniThrhldEnBO;

/**
 * <p>[概 要]  簡易しきい値作成ウィザード画面持ち回データです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/12/17 v3_2-35 新規</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/12/17 胡 佳平  初版
 */
public class KanniThrhldWizCLBO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: KanniThrhldWizCLBO.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";
    /**
     * オペレータ初動サポート一覧（新規）
     */
    public static final int STARTUPSBT_OPERATOR_FIRSTACTION_ADD = 1;
    /**
     * オペレータ初動サポート一覧（変更）
     */
    public static final int STARTUPSBT_OPERATOR_FIRSTACTION_CHANGE = 2;
    /**
     * 定間隔計測（新規）
     */
    public static final int STARTUPSBT_REGINTMEASDISP_ADD = 3;
    /**
     * アラーム通知（再設定）
     */
    public static final int STARTUPSBT_ALARM_NOTICE_RESETUP = 4;
    /**
     * 起動元種別です。
     */
    private int startUpSbt = NullValueConstants.INT_NULL;
    /**
     * 選択OPC識別です。
     */
    private int selectOpcSbtCd = NullValueConstants.INT_NULL;
    /**
     * 簡易しきい値Ｅｎ情報です。
     */
    private KanniThrhldEnBO enData = null;
    /**
     * 県域支店名称です。
     */
    private String eigyoNm = null;
    /**
     * 県域支店CDです。
     */
    private int eigyoCd = NullValueConstants.INT_NULL;
    /**
     * 個別監視／基本監視区分です。
     */
    private int kansiFlg = NullValueConstants.INT_NULL;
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
     * 変更前ビルＩＤです。
     */
    private String beforeBillId = null;
    /**
     * 設置フロア名称です。
     */
    private String floorNm = null;
    /**
     * 変更前監視装置ＩＤです。
     */
    private String beforeSotiId = null;
    /**
     * 監視装置名称（共有＋個別）です。
     */
    private String sotNm = null;
    /**
     * 号器です。
     */
    private int goKi = NullValueConstants.INT_NULL;
    /**
     * 計測内容名称です。
     */
    private String keisokuNm = null;
    /**
     * 極性です。
     */
    private String kyokuseiNm = null;
    /**
     * 計測単位名称です。
     */
    private String keisokutaniNm = null;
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
     * 設備群コンボリストです。
     */
    private List sotignComboList = null;
    /**
     * 設備種別群コンボリストです。
     */
    private List sotisbtComboList = null;
    /**
     * 設備・号器一覧リストです。
     */
    private List setubiGokiList = null;
    /**
     * 計測内容一覧リストです。
     */
    private List keisokuList = null;
    /**
     * 遷移イベントです。
     */
    private boolean transitionEvent = true;
    /**
     * 通知端末です。
     */
    private String termTuchi = null;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public KanniThrhldWizCLBO() {
        super();
    }

    /**
     * <p>[概 要] 県域支店CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 画面表示あり。</p>
     * @return 県域支店CD
     */
    public int getEigyoCd() {
        return eigyoCd;
    }
    /**
     * <p>[概 要] 県域支店CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 画面表示あり。</p>
     * @param newEigyoCd 県域支店CD
     */
    public void setEigyoCd(int newEigyoCd) {
        eigyoCd = newEigyoCd;
    }
    /**
     * <p>[概 要] 変更前ビルＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 画面遷移時の値と、次画面遷移時の値が同じが異なるか判定するために退避。</p>
     * @return 変更前ビルＩＤ
     */
    public String getBeforeBillId() {
        return beforeBillId;
    }
    /**
     * <p>[概 要] 変更前ビルＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 画面遷移時の値と、次画面遷移時の値が同じが異なるか判定するために退避。</p>
     * @param newBeforeBillId 変更前ビルＩＤ
     */
    public void setBeforeBillId(String newBeforeBillId) {
        beforeBillId = newBeforeBillId;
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
        billList = newBillList;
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
     * <p>[備 考] 画面表示あり</p>
     * <p>        ◎：最重要</p>
     * <p>        ○：重要</p>
     * <p>        □：一般　□は全角空白</p>
     * <p>        ビルランク設定なしの場合、一般と同じとする。</p>
     * @param newBillNm ビル名称
     */
    public void setBillNm(String newBillNm) {
        billNm = newBillNm;
    }
    /**
     * <p>[概 要] ビルランク名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 画面表示あり</p>
     * <p>        ◎：最重要</p>
     * <p>        ○：重要</p>
     * <p>        □：一般　□は全角空白</p>
     * <p>        ビルランク設定なしの場合、一般と同じとする。</p>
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
        blrankNm = newBlrankNm;
    }
    /**
     * <p>[概 要] 県域支店名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 画面表示あり。</p>
     * @return 県域支店名称
     */
    public String getEigyoNm() {
        return eigyoNm;
    }
    /**
     * <p>[概 要] 県域支店名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 画面表示あり。</p>
     * @param newEigyoNm 県域支店名称
     */
    public void setEigyoNm(String newEigyoNm) {
        eigyoNm = newEigyoNm;
    }
    /**
     * <p>[概 要] フロアコンボリストを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return フロアコンボリスト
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
        floorComboList = newFloorComboList;
    }
    /**
     * <p>[概 要]  設置フロア名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 画面表示あり。</p>
     * @return  設置フロア名称
     */
    public String getFloorNm() {
        return floorNm;
    }
    /**
     * <p>[概 要]  設置フロア名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 画面表示あり。</p>
     * @param newFloorNm  設置フロア名称
     */
    public void setFloorNm(String newFloorNm) {
        floorNm = newFloorNm;
    }
    /**
     * <p>[概 要] 号器を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 画面表示あり。</p>
     * @return 号器
     */
    public int getGoKi() {
        return goKi;
    }
    /**
     * <p>[概 要] 号器を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 画面表示あり。</p>
     * @param newGoKi 号器
     */
    public void setGoKi(int newGoKi) {
        goKi = newGoKi;
    }
    /**
     * <p>[概 要] 個別監視／基本監視区分を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] １：個別監視</p>
     * <p>        ２：基本監視</p>
     * @return 個別監視／基本監視区分
     */
    public int getKansiFlg() {
        return kansiFlg;
    }
    /**
     * <p>[概 要] 個別監視／基本監視区分を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] １：個別監視</p>
     * <p>        ２：基本監視</p>
     * @param newKansiFlg 個別監視／基本監視区分
     */
    public void setKansiFlg(int newKansiFlg) {
        kansiFlg = newKansiFlg;
    }
    /**
     * <p>[概 要] 計測内容一覧リストを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 対応分類・アラーム作成ウィザードのコンボ・一覧リスト取得結果ＢＯ仕様書参照。</p>
     * @return 計測内容一覧リスト
     */
    public List getKeisokuList() {
        return keisokuList;
    }
    /**
     * <p>[概 要] 計測内容一覧リストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 対応分類・アラーム作成ウィザードのコンボ・一覧リスト取得結果ＢＯ仕様書参照。</p>
     * @param newKeisokuList 計測内容一覧リスト
     */
    public void setKeisokuList(List newKeisokuList) {
        keisokuList = newKeisokuList;
    }
    /**
     * <p>[概 要] 計測内容名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 画面表示あり。</p>
     * @return 計測内容名称
     */
    public String getKeisokuNm() {
        return keisokuNm;
    }
    /**
     * <p>[概 要] 計測内容名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 画面表示あり。</p>
     * @param newKeisokuNm 計測内容名称ID
     */
    public void setKeisokuNm(String newKeisokuNm) {
        keisokuNm = newKeisokuNm;
    }
    /**
     * <p>[概 要] 計測単位名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 画面表示あり</p>
     * <p>        計測端子種別ＣＤが２の場合、”分”</p>
     * @return 計測単位名称
     */
    public String getKeisokutaniNm() {
        return keisokutaniNm;
    }
    /**
     * <p>[概 要] 計測単位名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 画面表示あり</p>
     * <p>        計測端子種別ＣＤが２の場合、”分”</p>
     * @param newKeisokutaniNm 計測単位名称
     */
    public void setKeisokutaniNm(String newKeisokutaniNm) {
        keisokutaniNm = newKeisokutaniNm;
    }
    /**
     * <p>[概 要] 県域コンボリストを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 対応分類・アラーム作成ウィザードのコンボ・一覧リスト取得結果ＢＯ仕様書参照。</p>
     * @return 県域コンボリスト
     */
    public List getEigyoComboList() {
        return eigyoComboList;
    }
    /**
     * <p>[概 要] 県域コンボリストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 対応分類・アラーム作成ウィザードのコンボ・一覧リスト取得結果ＢＯ仕様書参照。</p>
     * @param newEigyoComboList 県域コンボリスト
     */
    public void setEigyoComboList(List newEigyoComboList) {
        eigyoComboList = newEigyoComboList;
    }
    /**
     * <p>[概 要] 極性を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 画面表示あり。</p>
     * @return 極性
     */
    public String getKyokuseiNm() {
        return kyokuseiNm;
    }
    /**
     * <p>[概 要] 極性を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 画面表示あり。</p>
     * @param newKyokuseiNm 極性
     */
    public void setKyokuseiNm(String newKyokuseiNm) {
        kyokuseiNm = newKyokuseiNm;
    }
    /**
     * <p>[概 要] サービスセンタコンボリストを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 対応分類・アラーム作成ウィザードのコンボ・一覧リスト取得結果ＢＯ仕様書参照。</p>
     * @return サービスセンタコンボリスト
     */
    public List getScComboList() {
        return scComboList;
    }
    /**
     * <p>[概 要] サービスセンタコンボリストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 対応分類・アラーム作成ウィザードのコンボ・一覧リスト取得結果ＢＯ仕様書参照。</p>
     * @param newScComboList サービスセンタコンボリスト
     */
    public void setScComboList(List newScComboList) {
        scComboList = newScComboList;
    }
    /**
     * <p>[概 要] サービスセンタ名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サービスセンタ名称ID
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
     * <p>[概 要] 選択OPC識別を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] オペレータ初動サポートの場合、画面で選択したOPC/p>
     * <p>        定間隔計測の場合、ビルが属するOPC/p>
     * <p>        アラーム通知の場合、アラーム（電文）のOPC</p>
     * @return 選択OPC
     */
    public int getSelectOpcSbtCd() {
        return selectOpcSbtCd;
    }
    /**
     * <p>[概 要] 選択OPC識別を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] オペレータ初動サポートの場合、画面で選択したOPC/p>
     * <p>        定間隔計測の場合、ビルが属するOPC/p>
     * <p>        アラーム通知の場合、アラーム（電文）のOPC</p>
     * @param newSelectOpcSbtCd 選択OPC
     */
    public void setSelectOpcSbtCd(int newSelectOpcSbtCd) {
        selectOpcSbtCd = newSelectOpcSbtCd;
    }
    /**
     * <p>[概 要] 設備・号器一覧リストを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 対応分類・アラーム作成ウィザードのコンボ・一覧リスト取得結果ＢＯ仕様書参照。</p>
     * @return 設備・号器一覧リスト
     */
    public List getSetubiGokiList() {
        return setubiGokiList;
    }
    /**
     * <p>[概 要] 設備・号器一覧リストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 対応分類・アラーム作成ウィザードのコンボ・一覧リスト取得結果ＢＯ仕様書参照。</p>
     * @param newSetubiGokiList 設備・号器一覧リスト
     */
    public void setSetubiGokiList(List newSetubiGokiList) {
        setubiGokiList = newSetubiGokiList;
    }
    /**
     * <p>[概 要] 変更前監視装置ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 画面遷移時の値と、次画面遷移時の値が同じが異なるか判定するために退避。</p>
     * @return 変更前監視装置ＩＤ
     */
    public String getBeforeSotiId() {
        return beforeSotiId;
    }
    /**
     * <p>[概 要] 変更前監視装置ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 画面遷移時の値と、次画面遷移時の値が同じが異なるか判定するために退避  。</p>
     * @param newBeforeSotiId 変更前監視装置ＩＤ
     */
    public void setBeforeSotiId(String newBeforeSotiId) {
        beforeSotiId = newBeforeSotiId;
    }
    /**
     * <p>[概 要] 設備群コンボリストを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 対応分類・アラーム作成ウィザードのコンボ・一覧リスト取得結果ＢＯ仕様書参照。</p>
     * @return 設備群コンボリスト
     */
    public List getSotignComboList() {
        return sotignComboList;
    }
    /**
     * <p>[概 要] 設備群コンボリストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 対応分類・アラーム作成ウィザードのコンボ・一覧リスト取得結果ＢＯ仕様書参照。</p>
     * @param newSotignComboList 設備群コンボリスト
     */
    public void setSotignComboList(List newSotignComboList) {
        sotignComboList = newSotignComboList;
    }
    /**
     * <p>[概 要] 設備種別群コンボリストを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 対応分類・アラーム作成ウィザードのコンボ・一覧リスト取得結果ＢＯ仕様書参照。</p>
     * @return 設備種別群コンボリスト
     */
    public List getSotisbtComboList() {
        return sotisbtComboList;
    }
    /**
     * <p>[概 要] 設備種別群コンボリストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 対応分類・アラーム作成ウィザードのコンボ・一覧リスト取得結果ＢＯ仕様書参照。</p>
     * @param newSotisbtComboList 設備種別群コンボリスト
     */
    public void setSotisbtComboList(List newSotisbtComboList) {
        sotisbtComboList = newSotisbtComboList;
    }
    /**
     * <p>[概 要] 監視装置名称（共有＋個別）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 画面表示あり</p>
     * <p>        監視装置名称（共有）＋半角スペース＋監視装置名称（個別）</p>
     * @return 監視装置名称（共有＋個別）
     */
    public String getSotNm() {
        return sotNm;
    }
    /**
     * <p>[概 要] 監視装置名称（共有＋個別）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 画面表示あり</p>
     * <p>        監視装置名称（共有）＋半角スペース＋監視装置名称（個別）</p>
     * @param newSotNm 監視装置名称（共有＋個別）
     */
    public void setSotNm(String newSotNm) {
        sotNm = newSotNm;
    }
    /**
     * <p>[概 要] 起動元種別を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] １：オペレータ初動サポート一覧画面（新規追加）</p>
     * <p>        ２：オペレータ初動サポート一覧画面（変更）</p>
     * <p>        ３：定間隔計測画面（新規追加）</p>
     * <p>        ４：アラーム通知画面（再設定）</p>
     * <p>        </p>
     * <p>        １：対応分類（新規）</p>
     * <p>        ２：対応分類（変更）</p>
     * <p>        ３：アラーム（新規）</p>
     * <p>        ４：アラーム（変更）。</p>
     * @return 起動元種別
     */
    public int getStartUpSbt() {
        return startUpSbt;
    }
    /**
     * <p>[概 要] 起動元種別を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] １：オペレータ初動サポート一覧画面（新規追加）</p>
     * <p>        ２：オペレータ初動サポート一覧画面（変更）</p>
     * <p>        ３：定間隔計測画面（新規追加）</p>
     * <p>        ４：アラーム通知画面（再設定）</p>
     * <p>        </p>
     * <p>        １：対応分類（新規）</p>
     * <p>        ２：対応分類（変更）</p>
     * <p>        ３：アラーム（新規）</p>
     * <p>        ４：アラーム（変更）。</p>
     * @param newStartUpSbt 起動元種別
     */
    public void setStartUpSbt(int newStartUpSbt) {
        startUpSbt = newStartUpSbt;
    }
    /**
     * <p>[概 要] 遷移イベントを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] true：次へ</p>
     * <p>        false：戻る</p>
     * @return 遷移イベント
     */
    public boolean isTransitionEvent() {
        return transitionEvent;
    }
    /**
     * <p>[概 要] 遷移イベントを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] true：次へ</p>
     * <p>        false：戻る</p>
     * @param newTransitionEvent 遷移イベント
     */
    public void setTransitionEvent(boolean newTransitionEvent) {
        transitionEvent = newTransitionEvent;
    }

    /**
     * <p>[概 要] 簡易しきい値Ｅｎ情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 簡易しきい値ＥｎＢＯ参照。</p>
     * @return 簡易しきい値Ｅｎ情報
     */
    public KanniThrhldEnBO getEnData() {
        return enData;
    }
    /**
     * <p>[概 要] 簡易しきい値Ｅｎ情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 簡易しきい値ＥｎＢＯ参照。</p>
     * @param newEnData 簡易しきい値Ｅｎ情報
     */
    public void setEnData(KanniThrhldEnBO newEnData) {
        enData = newEnData;
    }
    /**
     * <p>[概 要] 通知端末を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 簡易しきい値ＥｎＢＯ参照。</p>
     * @return 通知端末
     */
    public String getTermTuchi() {
        return termTuchi;
    }
    /**
     * <p>[概 要] 通知端末を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 簡易しきい値ＥｎＢＯ参照。</p>
     * @param newTermTuchi 通知端末
     */
    public void setTermTuchi(String newTermTuchi) {
        termTuchi = newTermTuchi;
    }
}

/*
 * $Log: KanniThrhldWizCLBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
