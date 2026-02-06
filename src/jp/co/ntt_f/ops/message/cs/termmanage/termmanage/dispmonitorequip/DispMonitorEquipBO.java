package jp.co.ntt_f.ops.message.cs.termmanage.termmanage.dispmonitorequip;

import java.util.List;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;

/**
 * <p>[概 要] 監視設備表示画面のCS間メッセージです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 服部 真一
 */
public final class DispMonitorEquipBO extends AbstractCsMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: DispMonitorEquipBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * メッセージIDです。
     */
    public static final String MESSAGE_ID = "AB0005";

    /**
     * 設定状況ＣＤです。
     */
    private int setupSttnCd = NullValueConstants.INT_NULL;

    /**
     * 対象設定用新設中設備監視設定Enの設定状況ＣＤです。
     */
    private int newEquipSetupSttnCd = NullValueConstants.INT_NULL;

    /**
     * 個別監視フラグです。
     */
    private int kansiFlg = NullValueConstants.INT_NULL;

    /**
     * ブロック支店ＣＤです。
     */
    private int sitenCd = NullValueConstants.INT_NULL;

    /**
     * フロア名称です。
     */
    private String floorName = null;

    /**
     * 監視装置名称（共有）です。
     */
    private String sotiNameOwnership = null;

    /**
     * 監視装置名称（個別）です。
     */
    private String sotiNameIndividual = null;

    /**
     * 号機です。
     */
    private Integer gokiNum = null;

    /**
     * 資産管理会社名称です。
     */
    private String sisnkaiName = null;

    /**
     * ビルＩＤです。
     */
    private String billId = null;

    /**
     * プロセスIDです。
     */
    private String processId = null;

    /**
     * 詳細行のコレクションです。
     */
    private List detail = null;

    /**
     * 状況表示画面で選択された端末IDです。
     */
    private String selectedTermId = null;

    /**
     * 状況表示画面で選択されたユーザ区分CDです。
     */
    private int selectedUserKbnCd = NullValueConstants.INT_NULL;

    /**
     * 対象ビルの所属するOPC区分です。
     */
    private int billOpsKbn = NullValueConstants.INT_NULL;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public DispMonitorEquipBO() {
        super.setMessageId(MESSAGE_ID);
    }

    /**
     * <p>[概 要] コピーコンストラクタです。電文共通項目のみコピーします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param requestMessage 電文共通項目
     */
    public DispMonitorEquipBO(AbstractCsMessage requestMessage) {
        super(requestMessage);
    }

    /**
     * <p>[概 要] ビルＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルＩＤ
     */
    public String getBillId() {
        return billId;
    }

    /**
     * <p>[概 要] ビルＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillId ビルＩＤ
     */
    public void setBillId(String newBillId) {
        billId = newBillId;
    }

    /**
     * <p>[概 要] フロア名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return フロア名称
     */
    public String getFloorName() {
        return floorName;
    }

    /**
     * <p>[概 要] フロア名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFloorName フロア名称
     */
    public void setFloorName(String newFloorName) {
        floorName = newFloorName;
    }

    /**
     * <p>[概 要] 号機を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 号機
     */
    public Integer getGokiNum() {
        return gokiNum;
    }

    /**
     * <p>[概 要] 号機を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGokiNum 号機
     */
    public void setGokiNum(Integer newGokiNum) {
        gokiNum = newGokiNum;
    }

    /**
     * <p>[概 要] 資産管理会社名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社名称
     */
    public String getSisnkaiName() {
        return sisnkaiName;
    }

    /**
     * <p>[概 要] 資産管理会社名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnkaiName 資産管理会社名称
     */
    public void setSisnkaiName(String newSisnkaiName) {
        sisnkaiName = newSisnkaiName;
    }

    /**
     * <p>[概 要] 監視装置名称（個別）を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置名称（個別）
     */
    public String getSotiNameIndividual() {
        return sotiNameIndividual;
    }

    /**
     * <p>[概 要] 監視装置名称（個別）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotiNameIndividual 監視装置名称（個別）
     */
    public void setSotiNameIndividual(String newSotiNameIndividual) {
        sotiNameIndividual = newSotiNameIndividual;
    }

    /**
     * <p>[概 要] 監視装置名称（共有）を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置名称（共有）
     */
    public String getSotiNameOwnership() {
        return sotiNameOwnership;
    }

    /**
     * <p>[概 要] 監視装置名称（共有）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotiNameOwnership 監視装置名称（共有）
     */
    public void setSotiNameOwnership(String newSotiNameOwnership) {
        sotiNameOwnership = newSotiNameOwnership;
    }

    /**
     * <p>[概 要] 処理ＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 処理ＩＤ
     */
    public String getProcessId() {
        return processId;
    }

    /**
     * <p>[概 要] 処理ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newProcessId 処理ＩＤ
     */
    public void setProcessId(String newProcessId) {
        processId = newProcessId;
    }

    /**
     * <p>[概 要] 詳細行のコレクションを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 詳細行のコレクション
     */
    public List getDetail() {
        return detail;
    }

    /**
     * <p>[概 要] 詳細行のコレクションを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDetail 詳細行のコレクション
     */
    public void setDetail(List newDetail) {
        detail = newDetail;
    }

    /**
     * <p>[概 要] 設定状況ＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設定状況ＣＤ
     */
    public int getSetupSttnCd() {
        return setupSttnCd;
    }

    /**
     * <p>[概 要] 設定状況ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSetupSttnCd 設定状況ＣＤ
     */
    public void setSetupSttnCd(int newSetupSttnCd) {
        setupSttnCd = newSetupSttnCd;
    }

    /**
     * <p>[概 要] ブロック支店ＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ブロック支店ＣＤ
     */
    public int getSitenCd() {
        return sitenCd;
    }
    /**
     * <p>[概 要] ブロック支店ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSitenCd ブロック支店ＣＤ
     */
    public void setSitenCd(int newSitenCd) {
        sitenCd = newSitenCd;
    }

    /**
     * <p>[概 要] 監視状況表示画面で選択された端末IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視状況表示画面で選択された端末ID
     */
    public String getSelectedTermId() {
        return selectedTermId;
    }

    /**
     * <p>[概 要] 画面間パラメータ端末管理IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSelectedTermId 画面間パラメータ端末管理ID
     */
    public void setSelectedTermId(String newSelectedTermId) {
        selectedTermId = newSelectedTermId;
    }

    /**
     * <p>[概 要] 対象設定用新設中設備監視設定Enの設定状況ＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設定状況ＣＤ
     */
    public int getNewEquipSetupSttnCd() {
        return newEquipSetupSttnCd;
    }

    /**
     * <p>[概 要] 対象設定用新設中設備監視設定Enの設定状況ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newNewEquipSetupSttnCd 設定状況ＣＤ
     */
    public void setNewEquipSetupSttnCd(int newNewEquipSetupSttnCd) {
        newEquipSetupSttnCd = newNewEquipSetupSttnCd;
    }

    /**
     * <p>[概 要] 個別監視フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 個別監視フラグ
     */
    public int getKansiFlg() {
        return kansiFlg;
    }
    /**
     * <p>[概 要] 個別監視フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKansiFlg 個別監視フラグ
     */
    public void setKansiFlg(int newKansiFlg) {
        kansiFlg = newKansiFlg;
    }

    /**
     * <p>[概 要] 画面選択されたユーザ区分CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 画面選択されたユーザ区分CD
     */
    public int getSelectedUserKbnCd() {
        return selectedUserKbnCd;
    }

    /**
     * <p>[概 要] 画面選択されたユーザ区分CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSelectedUserKbnCd 画面選択されたユーザ区分CD
     */
    public void setSelectedUserKbnCd(int newSelectedUserKbnCd) {
        selectedUserKbnCd = newSelectedUserKbnCd;
    }

    /**
     * <p>[概 要] 対象ビルの所属するOPC区分を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対象ビルの所属するOPC区分
     */
    public int getBillOpsKbn() {
        return billOpsKbn;
    }
    /**
     * <p>[概 要] 対象ビルの所属するOPC区分を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillOpsKbn 対象ビルの所属するOPC区分
     */
    public void setBillOpsKbn(int newBillOpsKbn) {
        billOpsKbn = newBillOpsKbn;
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
        sb.append(" setupSttnCd = ");
        sb.append(setupSttnCd);
        sb.append(" newEquipSetupSttnCd = ");
        sb.append(newEquipSetupSttnCd);
        sb.append(" kansiFlg = ");
        sb.append(kansiFlg);
        sb.append(" sitenCd = ");
        sb.append(sitenCd);
        sb.append(" floorName = ");
        sb.append(floorName);
        sb.append(" sotiNameOwnership = ");
        sb.append(sotiNameOwnership);
        sb.append(" sotiNameIndividual = ");
        sb.append(sotiNameIndividual);
        sb.append(" gokiNum = ");
        sb.append(gokiNum);
        sb.append(" sisnkaiName = ");
        sb.append(sisnkaiName);
        sb.append(" billId = ");
        sb.append(billId);
        sb.append(" processId = ");
        sb.append(processId);
        sb.append(" selectedTermId = ");
        sb.append(selectedTermId);
        sb.append(" selectedUserKbnCd = ");
        sb.append(selectedUserKbnCd);
        sb.append(" billOpsKbn = ");
        sb.append(billOpsKbn);
        sb.append(", detail = {");
        if (detail != null) {
            for (int i = 0; i < detail.size(); i++) {
                if (i > 0) {
                    sb.append(", ");
                }
                sb.append("[");
                sb.append(i);
                sb.append("] = ");
                sb.append("{");
                sb.append(detail.get(i)).toString();
                sb.append("}");
            }
        }
        sb.append("}");

        return sb.toString();
    }
}

/*
 * $Log: DispMonitorEquipBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */