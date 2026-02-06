package jp.co.ntt_f.ops.message.cs.termmanage.termmanage.setupmonitorareamonitorterm;

import java.util.List;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;

/**
 * <p>[概 要] 監視区域設定画面のCS間メッセージです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 上田 直樹
 */
public final class SetupMonitorAreaMonitorTermBO extends AbstractCsMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SetupMonitorAreaMonitorTermBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * メッセージIDです。
     */
    public static final String MESSAGE_ID = "AB0009";

    /**
     * コンボボックスのコレクションです。
     */
    private List detailCombo = null;

    /**
     * ツリーノード情報のコレクションです。
     */
    private List detailTree = null;

    /**
     * サブのコンボボックスのコレクションです。
     */
    private List detailComboSub = null;

    /**
     * サブのツリーノード情報のコレクションです。
     */
    private List detailTreeSub = null;

    /**
     * 監視パターンＣＤです。
     */
    private String monitorPtnCd = null;

    /**
     * 監視パターン名称です。
     */
    private String monitorPtnName = null;

    /**
     * 端末グループＩＤです。
     */
    private long termGroupId = NullValueConstants.LONG_NULL;

    /**
     * サブの端末グループＩＤです。
     */
    private long termGroupIdSub = NullValueConstants.LONG_NULL;

    /**
     * 端末グループ名称です。
     */
    private String termGroupName = null;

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
     * 処理IDです。
     */
    private String processId = null;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SetupMonitorAreaMonitorTermBO() {
        setMessageId(MESSAGE_ID);
    }

    /**
     * <p>[概 要] コピーコンストラクタです。電文共通項目のみコピーします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param  requestMessage  CS間電文
     */
    public SetupMonitorAreaMonitorTermBO(AbstractCsMessage requestMessage) {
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
     * <p>[概 要] コンボボックスのコレクションを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return コンボボックスのコレクション
     */
    public List getDetailCombo() {
        return detailCombo;
    }

    /**
     * <p>[概 要] コンボボックス（サブ）のコレクションを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return コンボボックス（サブ）のコレクション
     */
    public List getDetailComboSub() {
        return detailComboSub;
    }

    /**
     * <p>[概 要] ツリーのコレクションを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ツリーのコレクション
     */
    public List getDetailTree() {
        return detailTree;
    }

    /**
     * <p>[概 要] ツリー（サブ）のコレクションを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ツリー（サブ）のコレクション
     */
    public List getDetailTreeSub() {
        return detailTreeSub;
    }

    /**
     * <p>[概 要] 監視パターンCDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視パターンCD
     */
    public String getMonitorPtnCd() {
        return monitorPtnCd;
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
     * <p>[概 要] 処理IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 処理ID
     */
    public String getProcessId() {
        return processId;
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
     * <p>[概 要] 端末グループIDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 端末グループID
     */
    public long getTermGroupId() {
        return termGroupId;
    }

    /**
     * <p>[概 要] サブの端末グループIDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サブの端末グループID
     */
    public long getTermGroupIdSub() {
        return termGroupIdSub;
    }

    /**
     * <p>[概 要] 端末グループ名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 端末グループ名称
     */
    public String getTermGroupName() {
        return termGroupName;
    }

    /**
     * <p>[概 要] 監視パターン名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視パターン名称
     */
    public String getMonitorPtnName() {
        return monitorPtnName;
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
     * <p>[概 要] コンボボックスのコレクションを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDetailCombo コンボボックスのコレクション
     */
    public void setDetailCombo(List newDetailCombo) {
        detailCombo = newDetailCombo;
    }

    /**
     * <p>[概 要] コンボボックス（サブ）のコレクションを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDetailComboSub コンボボックス（サブ）のコレクション
     */
    public void setDetailComboSub(List newDetailComboSub) {
        detailComboSub = newDetailComboSub;
    }

    /**
     * <p>[概 要] ツリーのコレクションを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDetailTree ツリーのコレクション
     */
    public void setDetailTree(List newDetailTree) {
        detailTree = newDetailTree;
    }

    /**
     * <p>[概 要] ツリー（サブ）のコレクションを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDetailTreeSub ツリー（サブ）のコレクション
     */
    public void setDetailTreeSub(List newDetailTreeSub) {
        detailTreeSub = newDetailTreeSub;
    }

    /**
     * <p>[概 要] 監視パターンCDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMonitorPtnCd 監視パターンCD
     */
    public void setMonitorPtnCd(String newMonitorPtnCd) {
        monitorPtnCd = newMonitorPtnCd;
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
     * <p>[概 要] 処理IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newProcessId 処理ID
     */
    public void setProcessId(String newProcessId) {
        processId = newProcessId;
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
     * <p>[概 要] 端末グループIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTermGroupId 端末グループID
     */
    public void setTermGroupId(long newTermGroupId) {
        termGroupId = newTermGroupId;
    }

    /**
     * <p>[概 要] サブの端末グループIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTermGroupIdSub サブの端末グループID
     */
    public void setTermGroupIdSub(long newTermGroupIdSub) {
        termGroupIdSub = newTermGroupIdSub;
    }

    /**
     * <p>[概 要] 端末グループ名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTermGroupName 端末グループ名称
     */
    public void setTermGroupName(String newTermGroupName) {
        termGroupName = newTermGroupName;
    }

    /**
     * <p>[概 要] 監視パターン名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMonitorPtnName 監視パターン名称
     */
    public void setMonitorPtnName(String newMonitorPtnName) {
        monitorPtnName = newMonitorPtnName;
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
        sb.append(", monitorPtnCd = ");
        sb.append(monitorPtnCd);
        sb.append(", termGroupId = ");
        sb.append(termGroupId);
        sb.append(", termGroupIdSub = ");
        sb.append(termGroupIdSub);
        sb.append(", termGroupName = ");
        sb.append(termGroupName);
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
        sb.append(", detailCombo = {");
        if (detailCombo != null) {
            for (int i = 0; i < detailCombo.size(); i++) {
                if (i > 0) {
                    sb.append(", ");
                }
                sb.append("[");
                sb.append(i);
                sb.append("] = ");
                sb.append("{");
                sb.append(detailCombo.get(i)).toString();
                sb.append("}");
            }
        }
        sb.append("}");
        sb.append(", detailTree = {");
        if (detailTree != null) {
            for (int i = 0; i < detailTree.size(); i++) {
                if (i > 0) {
                    sb.append(", ");
                }
                sb.append("[");
                sb.append(i);
                sb.append("] = ");
                sb.append("{");
                sb.append(detailTree.get(i)).toString();
                sb.append("}");
            }
        }
        sb.append("}");
        sb.append(", detailComboSub = {");
        if (detailComboSub != null) {
            for (int i = 0; i < detailComboSub.size(); i++) {
                if (i > 0) {
                    sb.append(", ");
                }
                sb.append("[");
                sb.append(i);
                sb.append("] = ");
                sb.append("{");
                sb.append(detailComboSub.get(i)).toString();
                sb.append("}");
            }
        }
        sb.append("}");
        sb.append(", detailTreeSub = {");
        if (detailTreeSub != null) {
            for (int i = 0; i < detailTreeSub.size(); i++) {
                if (i > 0) {
                    sb.append(", ");
                }
                sb.append("[");
                sb.append(i);
                sb.append("] = ");
                sb.append("{");
                sb.append(detailTreeSub.get(i)).toString();
                sb.append("}");
            }
        }
        sb.append("}");

        return sb.toString();
    }
}

/*
 * $Log: SetupMonitorAreaMonitorTermBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */