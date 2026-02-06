package jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.common;

import java.util.List;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.taiounoticeinfowiz.TaioubunruiSysalmSetJoEnBO;

/**
 * <p>[概 要] コンボ・一覧リスト取得要求BOです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2007/12/20 v3_2-35 新規</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/12/20 平山 剛士 初版
 */
public class OpeFstActSptComComboListGetReqBO extends AbstractCsMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: OpeFstActSptComComboListGetReqBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * コンボ取得です。
     */
    public static final int REQSBT_COMBOGET = 1;
    /**
     * リスト取得です。
     */
    public static final int REQSBT_LISTGET = 2;
    /**
     * コンボ・リスト取得です。
     */
    public static final int REQSBT_COMBO_LISTGET = 3;

    /**
     * 県域コンボリストです。
     */
    public static final int COMBOSBT_EIGYO = 1;
    /**
     * サービスセンタコンボリストです。
     */
    public static final int COMBOSBT_SC = 2;
    /**
     * フロアコンボリストです。
     */
    public static final int COMBOSBT_FLOOR = 3;
    /**
     * 設備群コンボリストです。
     */
    public static final int COMBOSBT_SOTIGN = 4;
    /**
     * 設備種別群コンボリストです。
     */
    public static final int COMBOSBT_SOTISBT = 5;
    /**
     * 資産会社コンボリストです。
     */
    public static final int COMBOSBT_SISNKAI = 6;
    /**
     * 対応分類コンボリストです。
     */
    public static final int COMBOSBT_TAIOUBUNRUI = 7;
    /**
     * 警報種別コンボリストです。
     */
    public static final int COMBOSBT_KEIHOUSBT = 8;
    /**
     * 設備群＋設備種別群コンボリストです。（対・アWIZで使用）
     */
    public static final int COMBOSBT_SOTIGN_SOTISBT = 10;

    /**
     * ビル一覧リストです。
     */
    public static final int LISTSBT_BILL = 1;
    /**
     * 設備・号器一覧リストです。
     */
    public static final int LISTSBT_SETUBIGOKI = 2;
    /**
     * 計測内容リストです。
     */
    public static final int LISTSBT_KEISOKU = 3;
    /**
     * 警報（共通)リストです。
     */
    public static final int LISTSBT_KEIHOU_COM = 4;
    /**
     * 警報(ビル)リストです。
     */
    public static final int LISTSBT_KEIHOU_BILL = 5;
    /**
     * 警報(装置)リストです。
     */
    public static final int LISTSBT_KEIHOU_SOTI = 6;
    /**
     * 条件展開リストです。
     */
    public static final int LISTSBT_JOKENTENKAI = 7;
    /**
     * 要求種別です。
     */
    private int reqSbt = NullValueConstants.INT_NULL;
    /**
     * コンボリスト種別です。
     */
    private int[] comboSbt = null;
    /**
     * 一覧リスト種別です。
     */
    private int[] listSbt = null;
    /**
     * 選択OPC識別です。
     */
    private int selectOpcSbtCd = NullValueConstants.INT_NULL;
    /**
     * 県域支店CDです。
     */
    private int eigyoCd = NullValueConstants.INT_NULL;
    /**
     * 個別監視／基本監視区分です。
     */
    private int kansiFlg = NullValueConstants.INT_NULL;
    /**
     * サービスセンタCDです。
     */
    private int scCd = NullValueConstants.INT_NULL;
    /**
     * ビルIDです。
     */
    private String billId = null;
    /**
     * 設置フロアCDです。
     */
    private int floorCd = NullValueConstants.INT_NULL;
    /**
     * 装置群CDです。
     */
    private int sotignCd = NullValueConstants.INT_NULL;
    /**
     * 監視装置IDです。
     */
    private String sotiId = null;
    /**
     * 対応分類条件En・アラーム設定条件EnBOです。
     */
    private TaioubunruiSysalmSetJoEnBO keyEnData = null;
    /**
     * 警報内容一覧リストです。
     */
    private List keihouNaiyoList = null;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public OpeFstActSptComComboListGetReqBO() {
        super();
        keyEnData = new TaioubunruiSysalmSetJoEnBO();
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param requestMessage コピー元のメッセージ
     */
    public OpeFstActSptComComboListGetReqBO(AbstractCsMessage requestMessage) {
        super(requestMessage);
        keyEnData = new TaioubunruiSysalmSetJoEnBO();
    }

    /**
     * <p>[概 要] 要求種別を返します。</p>
     * <p>[詳 細] 要求BOの値を設定</p>
     * <p>[備 考] 1：コンボリスト取得</p>
     * <p>        2：一覧リスト取得</p>
     * <p>        3：コンボリストおよび一覧リスト取得</p>
     * @return 要求種別
     */
    public int setReqSbt() {
        return reqSbt;
    }

    /**
     * <p>[概 要] 要求種別を返します。</p>
     * <p>[詳 細] 要求BOの値を設定</p>
     * <p>[備 考] 1：コンボリスト取得</p>
     * <p>        2：一覧リスト取得</p>
     * <p>        3：コンボリストおよび一覧リスト取得</p>
     * @return 要求種別
     */
    public int getReqSbt() {
        return reqSbt;
    }
    /**
     * <p>[概 要] 要求種別を設定します。</p>
     * <p>[詳 細] 要求BOの値を設定</p>
     * <p>[備 考] 1：コンボリスト取得</p>
     * <p>        2：一覧リスト取得</p>
     * <p>        3：コンボリストおよび一覧リスト取得</p>
     * @param newReqSbt 要求種別
     */
    public void setReqSbt(int newReqSbt) {
        this.reqSbt = newReqSbt;
    }
    /**
     * <p>[概 要] コンボリスト種別を返します。</p>
     * <p>[詳 細] 要求BOの値を設定</p>
     * <p>[備 考] 1：県域コンボリスト</p>
     * <p>        2：サービスセンタコンボリスト</p>
     * <p>        3：フロアコンボリスト</p>
     * <p>        4：設備群コンボリスト</p>
     * <p>        5：設備種別群コンボリスト</p>
     * <p>        6：資産管理会社コンボリスト</p>
     * <p>        7：対応分類コンボリスト</p>
     * @return コンボリスト種別
     */
    public int[] getComboSbt() {
        return comboSbt;
    }
    /**
     * <p>[概 要] コンボリスト種別を設定します。</p>
     * <p>[詳 細] 要求BOの値を設定</p>
     * <p>[備 考] 1：県域コンボリスト</p>
     * <p>        2：サービスセンタコンボリスト</p>
     * <p>        3：フロアコンボリスト</p>
     * <p>        4：設備群コンボリスト</p>
     * <p>        5：設備種別群コンボリスト</p>
     * <p>        6：資産管理会社コンボリスト</p>
     * <p>        7：対応分類コンボリスト</p>
     * @param newComboSbt コンボリスト種別
     */
    public void setComboSbt(int[] newComboSbt) {
        this.comboSbt = newComboSbt;
    }
    /**
     * <p>[概 要] 一覧リスト種別を返します。</p>
     * <p>[詳 細] 要求BOの値を設定</p>
     * <p>[備 考] 1：ビル一覧リスト</p>
     * <p>        2：設備・号器一覧リスト</p>
     * <p>        3：計測内容一覧リスト</p>
     * <p>        4：警報（共通）一覧リスト</p>
     * <p>        5：警報（ビル）一覧リスト</p>
     * <p>        6：警報（装置）一覧リスト</p>
     * @return 一覧リスト種別
     */
    public int[] getListSbt() {
        return listSbt;
    }
    /**
     * <p>[概 要] 一覧リスト種別を設定します。</p>
     * <p>[詳 細] 要求BOの値を設定</p>
     * <p>[備 考] 1：県域コンボリスト</p>
     * <p>        2：サービスセンタコンボリスト</p>
     * <p>        3：フロアコンボリスト</p>
     * <p>        4：設備群コンボリスト</p>
     * <p>        5：設備種別群コンボリスト</p>
     * <p>        6：資産管理会社コンボリスト</p>
     * <p>        7：対応分類コンボリスト</p>
     * @param newListSbt 一覧リスト種別
     */
    public void setListSbt(int[] newListSbt) {
        this.listSbt = newListSbt;
    }
    /**
     * <p>[概 要] 選択OPC識別を返します。</p>
     * <p>[詳 細] 特にありません</p>
     * <p>[備 考] 特にありません</p>
     * @return 選択OPC識別
     */
    public int getSelectOpcSbtCd() {
        return selectOpcSbtCd;
    }
    /**
     * <p>[概 要] 選択OPC識別を設定します。</p>
     * <p>[詳 細] 特にありません</p>
     * <p>[備 考] 特にありません</p>
     * @param newSelectOpcSbtCd 選択OPC識別
     */
    public void setSelectOpcSbtCd(int newSelectOpcSbtCd) {
        this.selectOpcSbtCd = newSelectOpcSbtCd;
    }
    /**
     * <p>[概 要] 県域支店CDを返します。</p>
     * <p>[詳 細] 特にありません</p>
     * <p>[備 考] 特にありません</p>
     * @return 県域支店CD
     */
    public int getEigyoCd() {
        return eigyoCd;
    }
    /**
     * <p>[概 要] 県域支店CDを設定します。</p>
     * <p>[詳 細] 特にありません</p>
     * <p>[備 考] 特にありません</p>
     * @param newEigyoCd 県域支店CD
     */
    public void setEigyoCd(int newEigyoCd) {
        this.eigyoCd = newEigyoCd;
    }
    /**
     * <p>[概 要] 個別監視／基本監視区分を返します。</p>
     * <p>[詳 細] 県域コンボリスト取得時に設定</p>
     * <p>[備 考] 1：個別監視</p>
     * <p>        2：基本監視</p>
     * @return 個別監視／基本監視区分
     */
    public int getKansiFlg() {
        return kansiFlg;
    }
    /**
     * <p>[概 要] 個別監視／基本監視区分を設定します。</p>
     * <p>[詳 細] 県域コンボリスト取得時に設定</p>
     * <p>[備 考] 1：個別監視</p>
     * <p>        2：基本監視</p>
     * @param newKansiFlg 個別監視／基本監視区分
     */
    public void setKansiFlg(int newKansiFlg) {
        this.kansiFlg = newKansiFlg;
    }
    /**
     * <p>[概 要] サービスセンタCDを返します。</p>
     * <p>[詳 細] 特にありません</p>
     * <p>[備 考] 特にありません</p>
     * @return サービスセンタCD
     */
    public int getScCd() {
        return scCd;
    }
    /**
     * <p>[概 要] サービスセンタCDを設定します。</p>
     * <p>[詳 細] 特にありません</p>
     * <p>[備 考] 特にありません</p>
     * @param newScCd サービスセンタCD
     */
    public void setScCd(int newScCd) {
        this.scCd = newScCd;
    }
    /**
     * <p>[概 要] ビルIDを返します。</p>
     * <p>[詳 細] 特にありません</p>
     * <p>[備 考] 特にありません</p>
     * @return ビルID
     */
    public String getBillId() {
        return billId;
    }
    /**
     * <p>[概 要] ビルIDを設定します。</p>
     * <p>[詳 細] 特にありません</p>
     * <p>[備 考] 特にありません</p>
     * @param newBillId ビルID
     */
    public void setBillId(String newBillId) {
        this.billId = newBillId;
    }
    /**
     * <p>[概 要] 設置フロアCDを返します。</p>
     * <p>[詳 細] 特にありません</p>
     * <p>[備 考] 特にありません</p>
     * @return 設置フロアCD
     */
    public int getFloorCd() {
        return floorCd;
    }
    /**
     * <p>[概 要] 設置フロアCDを設定します。</p>
     * <p>[詳 細] 特にありません</p>
     * <p>[備 考] 特にありません</p>
     * @param newFloorCd 設置フロアCD
     */
    public void setFloorCd(int newFloorCd) {
        this.floorCd = newFloorCd;
    }
    /**
     * <p>[概 要] 装置群CDを返します。</p>
     * <p>[詳 細] 特にありません</p>
     * <p>[備 考] 特にありません</p>
     * @return 装置群CD
     */
    public int getSotignCd() {
        return sotignCd;
    }
    /**
     * <p>[概 要] 装置群CDを設定します。</p>
     * <p>[詳 細] 特にありません</p>
     * <p>[備 考] 特にありません</p>
     * @param newSotignCd 装置群CD
     */
    public void setSotignCd(int newSotignCd) {
        this.sotignCd = newSotignCd;
    }
    /**
     * <p>[概 要] 監視装置IDを返します。</p>
     * <p>[詳 細] 特にありません</p>
     * <p>[備 考] 特にありません</p>
     * @return 監視装置ID
     */
    public String getSotiId() {
        return sotiId;
    }
    /**
     * <p>[概 要] 監視装置IDを設定します。</p>
     * <p>[詳 細] 特にありません</p>
     * <p>[備 考] 特にありません</p>
     * @param newSotiId 監視装置ID
     */
    public void setSotiId(String newSotiId) {
        this.sotiId = newSotiId;
    }
    /**
     * <p>[概 要] 対応分類条件En・アラーム設定条件EnBOを返します。</p>
     * <p>[詳 細] 対応分類・アラームEnのBO</p>
     * <p>        結果を取得した値のみ設定</p>
     * <p>[備 考] 対応分類・アラームEnBO参照</p>
     * @return 対応分類条件En・アラーム設定条件EnBO
     */
    public TaioubunruiSysalmSetJoEnBO getKeyEnData() {
    return keyEnData;
    }
    /**
     * <p>[概 要] 対応分類条件En・アラーム設定条件EnBOを設定します。</p>
     * <p>[詳 細] 対応分類・アラームEnのBO</p>
     * <p>        結果を取得した値のみ設定</p>
     * <p>[備 考] 対応分類・アラームEnBO参照</p>
     * @param newKeyEnData 対応分類条件En・アラーム設定条件EnBO
     */
    public void setKeyEnData(TaioubunruiSysalmSetJoEnBO newKeyEnData) {
        this.keyEnData = newKeyEnData;
    }
    /**
     * <p>[概 要] 警報内容一覧リストを返します。</p>
     * <p>[詳 細] 特にありません</p>
     * <p>[備 考] 特にありません</p>
     * @return 警報内容一覧リスト
     */
    public List getKeihouNaiyoList() {
        return keihouNaiyoList;
    }
    /**
     * <p>[概 要] 警報内容一覧リストを設定します。</p>
     * <p>[詳 細] 特にありません</p>
     * <p>[備 考] 特にありません</p>
     * @param newKeihouNaiyoList 警報内容一覧リスト
     */
    public void setKeihouNaiyoList(List newKeihouNaiyoList) {
        this.keihouNaiyoList = newKeihouNaiyoList;
    }
    /**
     * <p>[概 要] 保持情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 保持情報
     */
    public String toString() {

        StringBuffer sb = new StringBuffer("");
        sb.append(super.toString());
        sb.append(", ");                                   //
        sb.append("reqSbt = ");                            //
        sb.append(reqSbt);                                 // 要求種別
        sb.append(", ");                                   //
        if (comboSbt != null) {                           // コンボリスト種別NULLチェック
            sb.append("comboSbt.count = ");                //
            sb.append(comboSbt.length);                    // コンボリスト数
            for (int i = 0; i < comboSbt.length; i++) {   // 配列数分、ループ
                sb.append(", ");                           //
                sb.append("comboSbt[");                    //
                sb.append(i);                              // コンボリスト配列
                sb.append("]");                            //
                sb.append(" = ");                          //
                sb.append(comboSbt[i]);                    // コンボリスト配列の種別
            }
        }
        sb.append(", ");                                   //
        if (listSbt != null) {                            // 一覧リスト種別NULLチェック
            sb.append("listSbt.count = ");                 //
            sb.append(listSbt.length);                     // 一覧リスト数
            for (int i = 0; i < listSbt.length; i++) {    // 配列数分、ループ
                sb.append(", ");                           //
                sb.append("listSbt[");                     //
                sb.append(i);                              // 一覧リスト配列
                sb.append("]");                            //
                sb.append(" = ");                          //
                sb.append(listSbt[i]);                     // 一覧リスト配列の種別
            }
        }
        sb.append(", ");                                   //
        sb.append("selectOpcSbtCd = ");                    //
        sb.append(selectOpcSbtCd);                         // 選択OPC識別
        sb.append(", ");                                   //
        sb.append("eigyoCd = ");                           //
        sb.append(eigyoCd);                                // 県域支店CD
        sb.append(", ");                                   //
        sb.append("kansiFlg = ");                          //
        sb.append(kansiFlg);                               // 個別監視／基本監視区分
        sb.append(", ");                                   //
        sb.append("scCd = ");                              //
        sb.append(scCd);                                   // サービスセンタCD
        sb.append(", ");                                   //
        sb.append("billId = ");                            //
        sb.append(billId);                                 // ビルID
        sb.append(", ");                                   //
        sb.append("floorCd = ");                           //
        sb.append(floorCd);                                // 設置フロアCD
        sb.append(", ");                                   //
        sb.append("sotignCd = ");                          //
        sb.append(sotignCd);                               // 装置群CD
        sb.append(", ");                                   //
        sb.append("sotiId = ");                            //
        sb.append(sotiId);                                 // 監視装置ID
        sb.append(keyEnData.toString());                   // 対応分類条件En・アラーム設定条件EnBO
        if (keihouNaiyoList != null) {                    // 警報内容一覧リストNULLチェック
            sb.append(keihouNaiyoList.toString());         // 警報内容一覧リスト
        }
        return sb.toString();
    }
}

/*
 * $Log: OpeFstActSptComComboListGetReqBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
