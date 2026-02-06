package jp.co.ntt_f.ops.message.cs.termmanage.termmanage.setupppntterm;

import java.util.List;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;

/**
 * <p>[概 要] ピンポイント端末設定表示画面のCS間メッセージです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 後藤 正樹
 */
public final class SetupPpntTermBO extends AbstractCsMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SetupPpntTermBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * メッセージIDです。
     */
    public static final String MESSAGE_ID = "AB0010";

    /**
     * 端末グループＩＤ添字定数です。(ビル検索用)
     */
    public static final int B_TERM_GROUP_ID_POSITION = 0;

    /**
     * 端末グループ名称添字定数です。(ビル検索用)
     */
    public static final int B_TERM_GROUP_NAME_POSITION = 1;

    /**
     * ブロック支店ＣＤ添字定数です。(ビル検索用)
     */
    public static final int B_BLK_CD_POSITION = 2;

    /**
     * ブロック支店名称添字定数です。(ビル検索用)
     */
    public static final int B_BLK_NAME_POSITION = 3;

    /**
     * 県域支店ＣＤ添字定数です。(ビル検索用)
     */
    public static final int B_PREF_CD_POSITION = 4;

    /**
     * 県域支店名称添字定数です。(ビル検索用)
     */
    public static final int B_PREF_NAME_POSITION = 5;

    /**
     * サービスセンタＣＤ添字定数です。(ビル検索用)
     */
    public static final int B_SC_CD_POSITION = 6;

    /**
     * サービスセンタ名称添字定数です。(ビル検索用)
     */
    public static final int B_SC_NAME_POSITION = 7;

    /**
     * ビルIDの添字定数です。(ビル検索用)
     */
    public static final int B_BILL_ID_POSITION = 8;

    /**
     * ビル名称の添字定数です。(ビル検索用)
     */
    public static final int B_BILL_NAME_POSITION = 9;

    /**
     * ビルランクの添字定数です。(ビル検索用)
     */
    public static final int B_BILL_RANK_NAME_PISITION  = 10;

    /**
     * コンボボックスで選択された端末IDです。
     */
    private String selectedTermId = null;

    /**
     * コンボボックスで選択された端末名です。
     */
    private String selectedTermNm = null;

    /**
     * コンボボックスに選択されている端末の端末状態CDです。
     */
    private int selectedTermPosCd = NullValueConstants.INT_NULL;

    /**
     * コンボボックスに選択されている端末の端末状態名称です。
     */
    private String selectedTermPosNm = null;

    /**
     * コンボボックスに格納されている端末管理IDです。
     */
    private String comboTermId = null;

    /**
     * コンボボックスに格納されている端末管理名です。
     */
    private String comboTermNm = null;

    /**
     * コンボボックスリスト格納コレクションです。
     */
    private List termComboBoxDetail = null;

    /**
     * テーブルデータ格納コレクションです。
     */
    private List detail = null;

    /**
     * 端末グループID
     */
    private long termGId = NullValueConstants.LONG_NULL;

    /**
     * 端末グループ名称
     */
    private String termGNm = null;

    /**
     * ブロック支店ＣＤです。
     */
    private int blockCd = NullValueConstants.INT_NULL;

    /**
     * ブロック支店名称です。
     */
    private String blockName = null;

    /**
     * 県域支店ＣＤです。
     */
    private int prefCd = NullValueConstants.INT_NULL;

    /**
     * 県域支店名称です。
     */
    private String prefName = null;

    /**
     * サービスセンタＣＤです。
     */
    private int scCd = NullValueConstants.INT_NULL;

    /**
     * サービスセンタ名称です。
     */
    private String scName = null;

    /**
     * ビルIDです。
     */
    private String billId = null;

    /**
     * ビルランク名称です。
     */
    private String billRankName = null;

    /**
     * ビル名称です。
     */
    private String billName = null;

    /**
     * ビル検索で取得したリストです。(重複チェック後のデータ)
     */
    private List repeatBillSearchInfo = null;

    /**
     * 重複した一番初めのビル名称です。
     */
    private String repeatBillName = null;

    /**
     * 端末グループ名称を取得するためのビル検索から取得したリストです。
     */
    private List fromBillSrchScrnInfo = null;

    /**
     * 処理IDです。
     */
    private String processId = null;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SetupPpntTermBO() {
        setMessageId(MESSAGE_ID);
    }

    /**
     * <p>[概 要] コピーコンストラクタです。電文共通項目のみコピーします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param  requestMessage  CS間電文
     */
    public SetupPpntTermBO(AbstractCsMessage requestMessage) {
        super(requestMessage);
    }

    /**
     * <p>[概 要] ブロック支店CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ブロック支店CD
     */
    public int getBlockCd() {
        return blockCd;
    }

    /**
     * <p>[概 要] ブロック支店名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ブロック支店名称
     */
    public String getBlockName() {
        return blockName;
    }

    /**
     * <p>[概 要] 県域支店CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域支店CD
     */
    public int getPrefCd() {
        return prefCd;
    }

    /**
     * <p>[概 要] 県域支店名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域支店名称
     */
    public String getPrefName() {
        return prefName;
    }

    /**
     * <p>[概 要] サービスセンタCDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サービスセンタCD
     */
    public int getScCd() {
        return scCd;
    }

    /**
     * <p>[概 要] サービスセンタ名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サービスセンタ名称
     */
    public String getScName() {
        return scName;
    }

    /**
     * <p>[概 要] ビルIDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルID
     */
    public String getBillId() {
        return billId;
    }

    /**
     * <p>[概 要] ビル名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル名称
     */
    public String getBillName() {
        return billName;
    }

    /**
     * <p>[概 要] コンボボックスに格納されている端末管理IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return コンボボックスに格納されている端末管理ID
     */
    public String getComboTermId() {
        return comboTermId;
    }

    /**
     * <p>[概 要] コンボボックスに格納されている端末管理名を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return コンボボックスに格納されている端末管理名
     */
    public String getComboTermNm() {
        return comboTermNm;
    }

    /**
     * <p>[概 要] テーブルデータ格納コレクションを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return テーブルデータ格納コレクション
     */
    public List getDetail() {
        return detail;
    }

    /**
     * <p>[概 要] コンボボックスで選択された端末IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return コンボボックスで選択された端末ID
     */
    public String getSelectedTermId() {
        return selectedTermId;
    }

    /**
     * <p>[概 要] コンボボックスで選択された端末名を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return コンボボックスで選択された端末名
     */
    public String getSelectedTermNm() {
        return selectedTermNm;
    }

    /**
     * <p>[概 要] コンボボックスに選択されている端末の端末状態CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return コンボボックスに選択されている端末の端末状態CD
     */
    public int getSelectedTermPosCd() {
        return selectedTermPosCd;
    }

    /**
     * <p>[概 要] コンボボックスに選択されている端末の端末状態名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return コンボボックスに選択されている端末の端末状態名称
     */
    public String getSelectedTermPosNm() {
        return selectedTermPosNm;
    }

    /**
     * <p>[概 要] コンボボックスリスト格納コレクションを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return コンボボックスリスト格納コレクション
     */
    public List getTermComboBoxDetail() {
        return termComboBoxDetail;
    }

    /**
     * <p>[概 要] 端末グループ名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 端末グループ名称
     */
    public String getTermGNm() {
        return termGNm;
    }

    /**
     * <p>[概 要] 端末グループIDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 端末グループID
     */
    public long getTermGId() {
        return termGId;
    }

    /**
     * <p>[概 要] ビルランク名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルランク名称
     */
    public String getBillRankName() {
        return billRankName;
    }

    /**
     * <p>[概 要] ビル検索で取得したリストを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル検索で取得したリスト
     */
    public List getRepeatBillSearchInfo() {
        return repeatBillSearchInfo;
    }

    /**
     * <p>[概 要] 重複した一番初めのビル名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 重複した一番初めのビル名称
     */
    public String getRepeatBillName() {
        return repeatBillName;
    }

    /**
     * <p>[概 要] 端末グループ名称を取得するためのビル検索から取得したリストを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 端末グループ名称を取得するためのビル検索から取得したリスト
     */
    public List getFromBillSrchScrnInfo() {
        return fromBillSrchScrnInfo;
    }

    /**
     * <p>[概 要] 処理IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 処理ID
     */
    public String getProcessId() {
        return processId;
    }

    /**
     * <p>[概 要] ブロック支店CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBlockCd ブロック支店CD
     */
    public void setBlockCd(int newBlockCd) {
        blockCd = newBlockCd;
    }

    /**
     * <p>[概 要] ブロック支店名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBlockName ブロック支店名称
     */
    public void setBlockName(String newBlockName) {
        blockName = newBlockName;
    }

    /**
     * <p>[概 要] 県域支店CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newPrefCd 県域支店CD
     */
    public void setPrefCd(int newPrefCd) {
        prefCd = newPrefCd;
    }

    /**
     * <p>[概 要] 県域支店名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newPrefName 県域支店名称
     */
    public void setPrefName(String newPrefName) {
        prefName = newPrefName;
    }

    /**
     * <p>[概 要] サービスセンタCDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newScCd サービスセンタCD
     */
    public void setScCd(int newScCd) {
        scCd = newScCd;
    }

    /**
     * <p>[概 要] サービスセンタ名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newScName サービスセンタ名称
     */
    public void setScName(String newScName) {
        scName = newScName;
    }

    /**
     * <p>[概 要] ビルIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillId ビルID
     */
    public void setBillId(String newBillId) {
        billId = newBillId;
    }

    /**
     * <p>[概 要] ビル名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillName ビル名称
     */
    public void setBillName(String newBillName) {
        billName = newBillName;
    }

    /**
     * <p>[概 要] 処理IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newProcessId 処理ID
     */
    public void setProcessId(String newProcessId) {
        processId = newProcessId;
    }

    /**
     * <p>[概 要] コンボボックスに格納されている端末管理IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newComboTermId コンボボックスに格納されている端末管理ID
     */
    public void setComboTermId(String newComboTermId) {
        comboTermId = newComboTermId;
    }

    /**
     * <p>[概 要] コンボボックスに格納されている端末管理名を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newComboTermNm コンボボックスに格納されている端末管理名
     */
    public void setComboTermNm(String newComboTermNm) {
        comboTermNm = newComboTermNm;
    }

    /**
     * <p>[概 要] テーブルデータ格納コレクションを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDetail テーブルデータ格納コレクション
     */
    public void setDetail(List newDetail) {
        detail = newDetail;
    }

    /**
     * <p>[概 要] コンボボックスで選択された端末IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSelectedTermId コンボボックスで選択された端末ID
     */
    public void setSelectedTermId(String newSelectedTermId) {
        selectedTermId = newSelectedTermId;
    }

    /**
     * <p>[概 要] コンボボックスで選択された端末名を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSelectedTermNm コンボボックスで選択された端末名
     */
    public void setSelectedTermNm(String newSelectedTermNm) {
        selectedTermNm = newSelectedTermNm;
    }

    /**
     * <p>[概 要] コンボボックスに選択されている端末の端末状態CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSelectedTermPosCd コンボボックスに選択されている端末の端末状態CD
     */
    public void setSelectedTermPosCd(int newSelectedTermPosCd) {
        selectedTermPosCd = newSelectedTermPosCd;
    }

    /**
     * <p>[概 要] コンボボックスに選択されている端末の端末状態名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSelectedTermPosNm コンボボックスに選択されている端末の端末状態名称
     */
    public void setSelectedTermPosNm(String newSelectedTermPosNm) {
        selectedTermPosNm = newSelectedTermPosNm;
    }

    /**
     * <p>[概 要] コンボボックスリスト格納コレクションを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTermComboBoxDetail コンボボックスリスト格納コレクション
     */
    public void setTermComboBoxDetail(List newTermComboBoxDetail) {
        termComboBoxDetail = newTermComboBoxDetail;
    }

    /**
     * <p>[概 要] 端末グループIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTermGId 端末グループID
     */
    public void setTermGId(long newTermGId) {
        termGId = newTermGId;
    }

    /**
     * <p>[概 要] 端末グループ名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTermGNm 端末グループ名称
     */
    public void setTermGNm(String newTermGNm) {
        termGNm = newTermGNm;
    }

    /**
     * <p>[概 要] ビルランク名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillRankName ビルランク名称
     */
    public void setBillRankName(String newBillRankName) {
        billRankName = newBillRankName;
    }

    /**
     * <p>[概 要] ビル検索で取得したリストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillSearchInfo ビル検索で取得したリスト
     */
    public void setRepeatBillSearchInfo(List newBillSearchInfo) {
        repeatBillSearchInfo = newBillSearchInfo;
    }

    /**
     * <p>[概 要] 重複した一番初めのビルIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRepeatBillName 重複した一番初めのビル名称
     */
    public void setRepeatBillName(String newRepeatBillName) {
        repeatBillName = newRepeatBillName;
    }

    /**
     * <p>[概 要] 端末グループ名称を取得するためのビル検索から取得したリストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFromBillSrchScrnInfo 端末グループ名称を取得するためのビル検索から取得したリスト
     */
    public void setFromBillSrchScrnInfo(List newFromBillSrchScrnInfo) {
        fromBillSrchScrnInfo = newFromBillSrchScrnInfo;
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
        sb.append(", selectedTermId = ");
        sb.append(selectedTermId);
        sb.append(", selectedTermNm = ");
        sb.append(selectedTermNm);
        sb.append(", selectedTermPosCd = ");
        sb.append(selectedTermPosCd);
        sb.append(", selectedTermPosNm = ");
        sb.append(selectedTermPosNm);
        sb.append(", comboTermId = ");
        sb.append(comboTermId);
        sb.append(", comboTermNm = ");
        sb.append(comboTermNm);
        sb.append(", termComboBoxDetail = { ");
        if (termComboBoxDetail != null) {
            for (int i = 0; i < termComboBoxDetail.size(); i++) {
                if (i > 0) {
                    sb.append(",");
                }
                sb.append("[" + Integer.toString(i) + "] = ");
                sb.append(termComboBoxDetail.get(i).toString());
            }
        }
        sb.append("}");
        sb.append(", detail = { ");
        if (detail != null) {
            for (int i = 0; i < detail.size(); i++) {
                if (i > 0) {
                    sb.append(",");
                }
                sb.append("[" + Integer.toString(i) + "] = ");
                sb.append(detail.get(i).toString());
            }
        }
        sb.append("}");
        sb.append(", termGId = ");
        sb.append(termGId);
        sb.append(", termGNm = ");
        sb.append(termGNm);
        sb.append(", blockCd = ");
        sb.append(blockCd);
        sb.append(", blockName = ");
        sb.append(blockName);
        sb.append(", prefCd = ");
        sb.append(prefCd);
        sb.append(", prefName = ");
        sb.append(prefName);
        sb.append(", scCd = ");
        sb.append(scCd);
        sb.append(", scName = ");
        sb.append(scName);
        sb.append(", billId = ");
        sb.append(billId);
        sb.append(", billRankName = ");
        sb.append(billRankName);
        sb.append(", billName = ");
        sb.append(billName);
        sb.append(", repeatBillSearchInfo = { ");
        if (repeatBillSearchInfo != null) {
            for (int i = 0; i < repeatBillSearchInfo.size(); i++) {
                if (i > 0) {
                    sb.append(",");
                }
                sb.append("[" + Integer.toString(i) + "] = ");
                sb.append(repeatBillSearchInfo.get(i).toString());
            }
        }
        sb.append("}");
        sb.append(", fromBillSrchScrnInfo = { ");
        if (fromBillSrchScrnInfo != null) {
            for (int i = 0; i < fromBillSrchScrnInfo.size(); i++) {
                if (i > 0) {
                    sb.append(",");
                }
                sb.append("[" + Integer.toString(i) + "] = ");
                sb.append(fromBillSrchScrnInfo.get(i).toString());
            }
        }
        sb.append("}");
        sb.append(fromBillSrchScrnInfo);
        sb.append(", repeatBillName = ");
        sb.append(repeatBillName);
        sb.append(", processId = ");
        sb.append(processId);

        return sb.toString();
    }
}

/*
 * $Log: SetupPpntTermBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */