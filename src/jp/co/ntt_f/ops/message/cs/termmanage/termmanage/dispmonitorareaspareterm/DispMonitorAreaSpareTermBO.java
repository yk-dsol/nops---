package jp.co.ntt_f.ops.message.cs.termmanage.termmanage.dispmonitorareaspareterm;

import java.util.List;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;

/**
 * <p>[概 要] 監視区域表示（予備端末）画面のCS間メッセージです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 八木橋 学
 */
public final class DispMonitorAreaSpareTermBO extends AbstractCsMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: DispMonitorAreaSpareTermBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * メッセージIDです。
     */
    public static final String MESSAGE_ID = "AB0004";

    /**
     * 呼び出し元画面が監視設定状況表示画面の場合設定された場合の値です。
     */
    public static final int DISP_MONITOR_SETUP_STTN_CUST_TERM_ON = 1;

    /**
     * ツリーノード情報のコレクションです。
     */
    private List detailTree = null;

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
     * ビル名称です。
     */
    private String billName = null;

    /**
     * ビル資産管理会社名称です。
     */
    private String sisnkaiName = null;

    /**
     * 業拡装置有無フラグです。
     */
    private int gyokakuFlg = NullValueConstants.INT_NULL;

    /**
     * 処理IDです。
     */
    private String processId = null;

    /**
     * 監視状況表示画面で選択された端末IDです。
     */
    private String selectedTermId = null;

    /**
     * 個別監視フラグです。
     */
    private int kansiFlg = NullValueConstants.INT_NULL;

    /**
     * 監視状況表示画面で選択されたユーザ区分です。
     */
    private int selectedUserKbnCd = NullValueConstants.INT_NULL;

    /**
     * 異常端末一覧のコレクションです。
     */
    private List detailTable = null;

    /**
     * 異常端末一覧の「端末名称」データです。
     */
    private String termName = null;

    /**
     * 異常端末一覧の「端末グループ名称」データです。
     */
    private String termGroupNm = null;

    /**
     * 異常端末一覧の「故障」データです。
     */
    private String trouble = null;

    /**
     * 異常端末一覧の「停電」データです。
     */
    private String powerFailure = null;

    /**
     * 異常端末一覧の「通信異常」データです。
     */
    private String comTrouble = null;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public DispMonitorAreaSpareTermBO() {
        setMessageId(MESSAGE_ID);
    }

    /**
     * <p>[概 要] コピーコンストラクタです。電文共通項目のみコピーします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param  requestMessage  CS間電文
     */
    public DispMonitorAreaSpareTermBO(AbstractCsMessage requestMessage) {
        super(requestMessage);
    }

    /**
     * <p>[概 要] ブロック支店CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   ブロック支店CD
     */
    public int getBlockCd() {
        return blockCd;
    }

    /**
     * <p>[概 要] ブロック支店名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   ブロック支店名称
     */
    public String getBlockName() {
        return blockName;
    }

    /**
     * <p>[概 要] ツリーのコレクションを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   ツリーのコレクション
     */
    public List getDetailTree() {
        return detailTree;
    }

    /**
     * <p>[概 要] 県域支店CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   県域支店CD
     */
    public int getPrefCd() {
        return prefCd;
    }

    /**
     * <p>[概 要] 県域支店名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   県域支店名称
     */
    public String getPrefName() {
        return prefName;
    }

    /**
     * <p>[概 要] サービスセンタCDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   サービスセンタCD
     */
    public int getScCd() {
        return scCd;
    }

    /**
     * <p>[概 要] サービスセンタ名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   サービスセンタ名称
     */
    public String getScName() {
        return scName;
    }

    /**
     * <p>[概 要] ビルIDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   ビルID
     */
    public String getBillId() {
        return billId;
    }

    /**
     * <p>[概 要] ビル名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   ビル名称
     */
    public String getBillName() {
        return billName;
    }

    /**
     * <p>[概 要] ビル資産管理会社名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   ビル資産管理会社名称
     */
    public String getSisnkaiName() {
        return sisnkaiName;
    }

    /**
     * <p>[概 要] 業拡装置有無フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   業拡装置有無フラグ
     */
    public int getGyokakuFlg() {
        return gyokakuFlg;
    }

    /**
     * <p>[概 要] 監視状況表示画面で選択された端末IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   監視状況表示画面で選択された端末ID
     */
    public String getSelectedTermId() {
        return selectedTermId;
    }

    /**
     * <p>[概 要] 監視状況表示画面で選択されたユーザ区分を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   監視状況表示画面で選択されたユーザ区分
     */
    public int getSelectedUserKbnCd() {
        return selectedUserKbnCd;
    }

    /**
     * <p>[概 要] 個別監視フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   個別監視フラグ
     */
    public int getKansiFlg() {
        return kansiFlg;
    }

    /**
     * <p>[概 要] 処理IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   処理ID
     */
    public String getProcessId() {
        return processId;
    }

    /**
     * <p>[概 要] 異常端末一覧のコレクションを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   異常端末一覧のコレクション
     */
    public List getDetailTable() {
        return detailTable;
    }

    /**
     * <p>[概 要] 通信異常を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   通信異常
     */
    public String getComTrouble() {
        return comTrouble;
    }

    /**
     * <p>[概 要] 停電を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   停電
     */
    public String getPowerFailure() {
        return powerFailure;
    }

    /**
     * <p>[概 要] 端末グループ名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   端末グループ名称
     */
    public String getTermGroupNm() {
        return termGroupNm;
    }

    /**
     * <p>[概 要] 故障を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   故障
     */
    public String getTrouble() {
        return trouble;
    }

    /**
     * <p>[概 要] 端末名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   端末名称
     */
    public String getTermName() {
        return termName;
    }

    /**
     * <p>[概 要] ブロック支店CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    newBlockCd ブロック支店CD
     */
    public void setBlockCd(int newBlockCd) {
        blockCd = newBlockCd;
    }

    /**
     * <p>[概 要] ブロック支店名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    newBlockName ブロック支店名称
     */
    public void setBlockName(String newBlockName) {
        blockName = newBlockName;
    }

    /**
     * <p>[概 要] ツリーのコレクションを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    newDetailTree ツリーのコレクション
     */
    public void setDetailTree(List newDetailTree) {
        detailTree = newDetailTree;
    }

    /**
     * <p>[概 要] 県域支店CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    newPrefCd 県域支店CD
     */
    public void setPrefCd(int newPrefCd) {
        prefCd = newPrefCd;
    }

    /**
     * <p>[概 要] 県域支店名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    newPrefName 県域支店名称
     */
    public void setPrefName(String newPrefName) {
        prefName = newPrefName;
    }

    /**
     * <p>[概 要] サービスセンタCDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    newScCd サービスセンタCD
     */
    public void setScCd(int newScCd) {
        scCd = newScCd;
    }

    /**
     * <p>[概 要] サービスセンタ名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    newScName サービスセンタ名称
     */
    public void setScName(String newScName) {
        scName = newScName;
    }

    /**
     * <p>[概 要] ビルIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    newBillId ビルID
     */
    public void setBillId(String newBillId) {
        billId = newBillId;
    }

    /**
     * <p>[概 要] ビル名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    newBillName ビル名称
     */
    public void setBillName(String newBillName) {
        billName = newBillName;
    }

    /**
     * <p>[概 要] ビル資産管理会社名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    newSisnkaiName ビル資産管理会社名称
     */
    public void setSisnkaiName(String newSisnkaiName) {
        sisnkaiName = newSisnkaiName;
    }

    /**
     * <p>[概 要] 業拡装置有無フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    newGykknsFlg 業拡装置有無フラグ
     */
    public void setGyokakuFlg(int newGykknsFlg) {
        gyokakuFlg = newGykknsFlg;
    }

    /**
     * <p>[概 要] 画面間パラメータ端末管理IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    newSelectedTermId 画面間パラメータ端末管理ID
     */
    public void setSelectedTermId(String newSelectedTermId) {
        selectedTermId = newSelectedTermId;
    }

    /**
     * <p>[概 要] 監視状況表示画面で選択されたユーザ区分を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    newSelectedUserKbnCd 監視状況表示画面で選択されたユーザ区分
     */
    public void setSelectedUserKbnCd(int newSelectedUserKbnCd) {
        selectedUserKbnCd = newSelectedUserKbnCd;
    }

    /**
     * <p>[概 要] 個別監視フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    newKansiFlg 個別監視フラグ
     */
    public void setKansiFlg(int newKansiFlg) {
        kansiFlg = newKansiFlg;
    }

    /**
     * <p>[概 要] 処理IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    newProcessId 処理ID
     */
    public void setProcessId(String newProcessId) {
        processId = newProcessId;
    }

    /**
     * <p>[概 要] 異常端末一覧のコレクションを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    newDetailTable 異常端末一覧のコレクション
     */
    public void setDetailTable(List newDetailTable) {
        detailTable = newDetailTable;
    }


    /**
     * <p>[概 要] 通信異常を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    newComTrouble 通信異常
     */
    public void setComTrouble(String newComTrouble) {
        comTrouble = newComTrouble;
    }

    /**
     * <p>[概 要] 停電を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    newPowerFailure 停電
     */
    public void setPowerFailure(String newPowerFailure) {
        powerFailure = newPowerFailure;
    }

    /**
     * <p>[概 要] 端末グループ名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    newTermGroupNm 端末グループ名称
     */
    public void setTermGroupNm(String newTermGroupNm) {
        termGroupNm = newTermGroupNm;
    }

    /**
     * <p>[概 要] 故障を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    newTrouble 故障
     */
    public void setTrouble(String newTrouble) {
        trouble = newTrouble;
    }

    /**
     * <p>[概 要] 端末名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    newTermName 端末名称
     */
    public void setTermName(String newTermName) {
        termName = newTermName;
    }

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   文字列
     */
    public String toString() {
        StringBuffer sb = new StringBuffer();

        sb.append(super.toString());
        sb.append(", detailTree = ");
        sb.append(detailTree);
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
        sb.append(", processId = ");
        sb.append(processId);
        sb.append(", processId = ");
        sb.append(processId);
        sb.append(", billId = ");
        sb.append(billId);
        sb.append(", billName = ");
        sb.append(billName);
        sb.append(", sisnkaiName = ");
        sb.append(sisnkaiName);
        sb.append(", gyokakuFlg = ");
        sb.append(gyokakuFlg);
        sb.append(", selectedTermId = ");
        sb.append(selectedTermId);
        sb.append(", kansiFlg = ");
        sb.append(kansiFlg);
        sb.append(", selectedUserKbnCd = ");
        sb.append(selectedUserKbnCd);
        sb.append(", termName = ");
        sb.append(termName);
        sb.append(", termGroupNm = ");
        sb.append(termGroupNm);
        sb.append(", trouble = ");
        sb.append(trouble);
        sb.append(", powerFailure = ");
        sb.append(powerFailure);
        sb.append(", comTrouble = ");
        sb.append(comTrouble);
        sb.append(", detailTable = {");
        if (detailTable != null) {
            for (int i = 0; i < detailTable.size(); i++) {
                if (i > 0) {
                    sb.append(", ");
                }
                sb.append("[");
                sb.append(i);
                sb.append("] = ");
                sb.append("{");
                sb.append(detailTable.get(i)).toString();
                sb.append("}");
            }
        }
        sb.append("}");


        return sb.toString();
    }
}

/*
 * $Log: DispMonitorAreaSpareTermBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */