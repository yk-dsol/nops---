package jp.co.ntt_f.ops.message.cs.termmanage.termmanage.dispmonitorarea;

import java.util.List;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;

/**
 * <p>[概 要] 監視区域表示画面のCS間メッセージです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 後藤 正樹
 */
public final class DispMonitorAreaBO extends AbstractCsMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: DispMonitorAreaBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * メッセージIDです。
     */
    public static final String MESSAGE_ID = "AB0003";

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
     * 業拡用監視フラグです。
     */
    private int gykknsFlg = NullValueConstants.INT_NULL;

    /**
     * 処理IDです。
     */
    private String processId = null;

    /**
     * 監視状況表示画面で選択された端末IDです。
     */
    private String selectedTermId = null;

    /**
     * 呼び出し元画面が監視設定状況表示画面の場合設定されるフラグです。
     */
    private int cutomerFlg = NullValueConstants.INT_NULL;

    /**
     * 個別監視フラグです。
     */
    private int kansiFlg = NullValueConstants.INT_NULL;

    /**
     * 監視状況表示画面で選択されたユーザ区分です。
     */
    private int selectedUserKbnCd = NullValueConstants.INT_NULL;

    /**
     * DBLINKアクセスを制限する為のチェック用の東西OPC識別CDです。
     */
    private int checkOpcSbt = NullValueConstants.INT_NULL;

    /**
     * 設定状況CDです。
     */
    private int setupCd = NullValueConstants.INT_NULL;

    /**
     * 監視パターンCDです。
     */
    private String kansipCd = null;

    /**
     * 端末グループIDです。
     */
    private long termGid = NullValueConstants.LONG_NULL;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public DispMonitorAreaBO() {
        setMessageId(MESSAGE_ID);
    }

    /**
     * <p>[概 要] コピーコンストラクタです。電文共通項目のみコピーします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param  requestMessage  CS間電文
     */
    public DispMonitorAreaBO(AbstractCsMessage requestMessage) {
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
     * <p>[概 要] 業拡用監視フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   業拡用監視フラグ
     */
    public int getGykknsFlg() {
        return gykknsFlg;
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
     * <p>[概 要] 呼び出し元画面が監視設定状況表示画面の場合設定されるフラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   呼び出し元画面が監視設定状況表示画面の場合設定されるフラグ
     */
    public int getCutomerFlg() {
        return cutomerFlg;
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
     * <p>[概 要] DBLINKアクセスを制限する為のチェック用の東西OPC識別CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   東西OPC識別CD
     */
    public int getCheckOpcSbt() {
        return checkOpcSbt;
    }

    /**
     * <p>[概 要] 設置状況CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   設定状況CD
     */
    public int getSetupCd() {
        return setupCd;
    }

    /**
     * <p>[概 要] 監視パターンCDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視パターンCD
     */
    public String getKansipCd() {
        return kansipCd;
    }

    /**
     * <p>[概 要] 端末グループIDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 端末グループID
     */
    public long getTermGid() {
        return termGid;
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
     * <p>[概 要] 業拡用監視フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    newGykknsFlg 業拡用監視フラグ
     */
    public void setGykknsFlg(int newGykknsFlg) {
        gykknsFlg = newGykknsFlg;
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
     * <p>[概 要] 呼び出し元画面が監視設定状況表示画面の場合設定されるフラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    newCutomerFlg 呼び出し元画面が監視設定状況表示画面の場合設定されるフラグ
     */
    public void setCutomerFlg(int newCutomerFlg) {
        cutomerFlg = newCutomerFlg;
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
     * <p>[概 要] DBLINKアクセスを制限する為のチェック用の東西OPC識別CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    newCheckOpcSbt 東西OPC識別CD
     */
    public void setCheckOpcSbt(int newCheckOpcSbt) {
        checkOpcSbt = newCheckOpcSbt;
    }

    /**
     * <p>[概 要] 設定状況CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    newSetupCd 設定状況CD
     */
    public void setSetupCd(int newSetupCd) {
        setupCd = newSetupCd;
    }

    /**
     * <p>[概 要] 監視パターンCDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKansipCd 監視パターンCD
     */
    public void setKansipCd(String newKansipCd) {
        kansipCd = newKansipCd;
    }
    /**
     * <p>[概 要] 端末グループIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTermGid 端末グループID
     */
    public void setTermGid(long newTermGid) {
        termGid = newTermGid;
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
        sb.append(", detailTree = { ");
        if (detailTree != null) {
            for (int i = 0; i < detailTree.size(); i++) {
                if (i > 0) {
                    sb.append(",");
                }
                sb.append("[" + Integer.toString(i) + "] = ");
                sb.append(detailTree.get(i).toString());
            }
        }
        sb.append("}");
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
        sb.append(", billId = ");
        sb.append(billId);
        sb.append(", billName = ");
        sb.append(billName);
        sb.append(", sisnkaiName = ");
        sb.append(sisnkaiName);
        sb.append(", gykknsFlg = ");
        sb.append(gykknsFlg);
        sb.append(", selectedTermId = ");
        sb.append(selectedTermId);
        sb.append(", cutomerFlg = ");
        sb.append(cutomerFlg);
        sb.append(", kansiFlg = ");
        sb.append(kansiFlg);
        sb.append(", selectedUserKbnCd = ");
        sb.append(selectedUserKbnCd);
        sb.append(", setupCd = ");
        sb.append(setupCd);
        sb.append(", kansipCd = ");
        sb.append(kansipCd);
        sb.append(", termGid = ");
        sb.append(termGid);
        sb.append(", checkOpcSbt = ");
        sb.append(checkOpcSbt);

        return sb.toString();
    }
}

/*
 * $Log: DispMonitorAreaBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */