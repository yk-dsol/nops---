package jp.co.ntt_f.ops.message.cs.termmanage.setuptarget.setupalarmconfirmctrlterm;

import java.util.List;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;

/**
 * <p>[概 要] 警報確認設定（統制）画面のCS間メッセージです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 服部 真一
 */
public final class SetupAlarmConfirmCtrlTermBO extends AbstractCsMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SetupAlarmConfirmCtrlTermBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * メッセージIDです。
     */
    public static final String MESSAGE_ID = "AB0019";

    /**
     * 個別監視フラグです。
     */
    private Integer kansiFlag = null;

    /**
     * 警報種別CD詳細のコレクションです。
     */
    private List keihousbtDetail = null;

    /**
     * 地気端子種別CD詳細のコレクションです。
     */
    private List tikitansisbtDetail = null;

    /**
     * 警報種別CDです。
     */
    private int keihousbtCd;

    /**
     * 地気端子種別CDです。
     */
    private int tikitansisbtCd;

    /**
     * プロセスIDです。
     */
    private String processId;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SetupAlarmConfirmCtrlTermBO() {
        super.setMessageId(MESSAGE_ID);
    }

    /**
     * <p>[概 要] コピーコンストラクタです。電文共通項目のみコピーします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param requestMessage 電文共通項目
     */
    public SetupAlarmConfirmCtrlTermBO(AbstractCsMessage requestMessage) {
        super(requestMessage);
    }

    /**
     * <p>[概 要] 警報種別CD詳細のコレクションを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報種別CD詳細のコレクション
     */
    public List getKeihousbtDetail() {
        return keihousbtDetail;
    }

    /**
     * <p>[概 要] 警報種別CD詳細のコレクションを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihousbtDetail 警報種別CD詳細のコレクション
     */
    public void setKeihousbtDetail(List newKeihousbtDetail) {
        keihousbtDetail = newKeihousbtDetail;
    }

    /**
     * <p>[概 要] 地気端子種別CD詳細のコレクションを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 地気端子種別CD詳細のコレクション
     */
    public List getTikitansisbtDetail() {
        return tikitansisbtDetail;
    }

    /**
     * <p>[概 要] 地気端子種別CD詳細のコレクションを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTikitansisbtDetail 地気端子種別CD詳細のコレクション
     */
    public void setTikitansisbtDetail(List newTikitansisbtDetail) {
        tikitansisbtDetail = newTikitansisbtDetail;
    }

    /**
     * <p>[概 要] 個別監視フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   個別監視フラグ
     */
    public Integer getKansiFlag() {
        return kansiFlag;
    }

    /**
     * <p>[概 要] 個別監視フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    newKansiFlag 個別監視フラグ
     */
    public void setKansiFlag(Integer newKansiFlag) {
        kansiFlag = newKansiFlag;
    }

    /**
     * <p>[概 要] プロセスIDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   プロセスID
     */
    public String getProcessId() {
        return processId;
    }

    /**
     * <p>[概 要] プロセスIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    newProcessId プロセスID
     */
    public void setProcessId(String newProcessId) {
        processId = newProcessId;
    }

    /**
     * <p>[概 要] 警報種別CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   警報種別CD
     */
    public int getKeihousbtCd() {
        return keihousbtCd;
    }

    /**
     * <p>[概 要] 警報種別CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    newKeihousbtCd 警報種別CD
     */
    public void setKeihousbtCd(int newKeihousbtCd) {
        keihousbtCd = newKeihousbtCd;
    }

    /**
     * <p>[概 要] 地気端子種別CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   地気端子種別CD
     */
    public int getTikitansisbtCd() {
        return tikitansisbtCd;
    }

    /**
     * <p>[概 要] 地気端子種別CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    newTikitansisbtCd 地気端子種別CD
     */
    public void setTikitansisbtCd(int newTikitansisbtCd) {
        tikitansisbtCd = newTikitansisbtCd;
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
        sb.append(", tikitansisbtDetail = { ");
        if (tikitansisbtDetail != null) {
            for (int i = 0; i < tikitansisbtDetail.size(); i++) {
                if (i > 0) {
                    sb.append(",");
                }
                sb.append("[" + Integer.toString(i) + "] = ");
                sb.append(tikitansisbtDetail.get(i).toString());
            }
        }
        sb.append("}");
        sb.append(", keihousbtDetail = { ");
        if (keihousbtDetail != null) {
            for (int i = 0; i < keihousbtDetail.size(); i++) {
                if (i > 0) {
                    sb.append(",");
                }
                sb.append("[" + Integer.toString(i) + "] = ");
                sb.append(keihousbtDetail.get(i).toString());
            }
        }
        sb.append("}");
        sb.append(", kansiFlag = ");
        sb.append(kansiFlag);
        sb.append(", processId = ");
        sb.append(processId);
        sb.append(", keihousbtCd = ");
        sb.append(keihousbtCd);
        sb.append(", tikitansisbtCd = ");
        sb.append(tikitansisbtCd);
        return sb.toString();
    }
}

/*
 * $Log: SetupAlarmConfirmCtrlTermBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */