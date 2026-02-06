package jp.co.ntt_f.ops.message.cs.termmanage.termmanage.setuptermcompose;

import java.util.List;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;

/**
 * <p>[概 要] 端末構成設定画面のCS間メッセージです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 上田 直樹
 */
public final class SetupTermComposeBO extends AbstractCsMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SetupTermComposeBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * メッセージIDです。
     */
    public static final String MESSAGE_ID = "AB0008";

    /**
     * 端末コンボボックス詳細行のコレクションです。
     */
    private List termComboboxDetail = null;

    /**
     * 端末テーブル詳細行のコレクションです。
     */
    private List termTableDetail = null;

    /**
     * 端末追加行のコレクションです。
     */
    private List addTermList = null;

    /**
     * 端末削除行のコレクションです。
     */
    private List deleteTermList = null;

    /**
     * 端末管理ＩＤです。
     */
    private String termManageId = null;

    /**
     * 端末名称です。
     */
    private String termName = null;

    /**
     * 監視パターンＣＤです。
     */
    private String monitorPatternCd = null;

    /**
     * 監視パターン名称です。
     */
    private String monitorPatternName = null;

    /**
     * 端末グループＩＤです。
     */
    private long termGroupId = NullValueConstants.LONG_NULL;

    /**
     * 端末グループ名称です。
     */
    private String termGroupName = null;

    /**
     * 警報区分ＣＤ(故障)です。
     */
    private int alarmKindCdTrbl = NullValueConstants.INT_NULL;

    /**
     * 警報区分ＣＤ(停電)です。
     */
    private int alarmKindCdPowerfail = NullValueConstants.INT_NULL;

    /**
     * 警報区分ＣＤ(通信異常)です。
     */
    private int alarmKindCdCommTrbl = NullValueConstants.INT_NULL;

    /**
     * 警報確認画面表示フラグです。
     */
    private int alarmConfirmFlag = NullValueConstants.INT_NULL;

    /**
     * レコード更新日時です。
     */
    private String updateTime = null;

    /**
     * レコード更新者です。
     */
    private String updateUser = null;

    /**
     * プロセスIDです。
     */
    private String processId = null;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SetupTermComposeBO() {
        super();
        setMessageId(MESSAGE_ID);
    }

    /**
     * <p>[概 要] コピーコンストラクタです。電文共通項目のみコピーします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param requestMessage リクエストメッセージ
     */
    public SetupTermComposeBO(AbstractCsMessage requestMessage) {
        super(requestMessage);
    }

    /**
     * <p>[概 要] 追加端末リストを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 追加端末リスト
     */
    public List getAddTermList() {
        return addTermList;
    }

    /**
     * <p>[概 要] 追加端末リストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAddTermList 追加端末リスト
     */
    public void setAddTermList(List newAddTermList) {
        addTermList = newAddTermList;
    }

    /**
     * <p>[概 要] 警報確認FLGを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報確認FLG
     */
    public int getAlarmConfirmFlag() {
        return alarmConfirmFlag;
    }

    /**
     * <p>[概 要] 警報確認FLGを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAlarmConfirmFlag 警報確認FLG
     */
    public void setAlarmConfirmFlag(int newAlarmConfirmFlag) {
        alarmConfirmFlag = newAlarmConfirmFlag;
    }

    /**
     * <p>[概 要] 警報種別CD(通信異常)を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報種別CD(通信異常)
     */
    public int getAlarmKindCdCommTrbl() {
        return alarmKindCdCommTrbl;
    }

    /**
     * <p>[概 要] 警報種別CD(通信異常)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAlarmKindCdCommTrbl 警報種別CD(通信異常)
     */
    public void setAlarmKindCdCommTrbl(int newAlarmKindCdCommTrbl) {
        alarmKindCdCommTrbl = newAlarmKindCdCommTrbl;
    }

    /**
     * <p>[概 要] 警報種別CD(停電)を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報種別CD(停電)
     */
    public int getAlarmKindCdPowerfail() {
        return alarmKindCdPowerfail;
    }

    /**
     * <p>[概 要] 警報種別CD(停電)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAlarmKindCdPowerfail 警報種別CD(停電)
     */
    public void setAlarmKindCdPowerfail(int newAlarmKindCdPowerfail) {
        alarmKindCdPowerfail = newAlarmKindCdPowerfail;
    }

    /**
     * <p>[概 要] 警報種別CD(故障)を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報種別CD(故障)
     */
    public int getAlarmKindCdTrbl() {
        return alarmKindCdTrbl;
    }

    /**
     * <p>[概 要] 警報種別CD(故障)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAlarmKindCdTrbl 警報種別CD(故障)
     */
    public void setAlarmKindCdTrbl(int newAlarmKindCdTrbl) {
        alarmKindCdTrbl = newAlarmKindCdTrbl;
    }

    /**
     * <p>[概 要] 削除端末リストを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 削除端末リスト
     */
    public List getDeleteTermList() {
        return deleteTermList;
    }

    /**
     * <p>[概 要] 削除端末リストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDeleteTermList 削除端末リスト
     */
    public void setDeleteTermList(List newDeleteTermList) {
        deleteTermList = newDeleteTermList;
    }

    /**
     * <p>[概 要] 監視パターンCDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視パターンCD
     */
    public String getMonitorPatternCd() {
        return monitorPatternCd;
    }

    /**
     * <p>[概 要] 監視パターンCDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMonitorPatternCd 監視パターンCD
     */
    public void setMonitorPatternCd(String newMonitorPatternCd) {
        monitorPatternCd = newMonitorPatternCd;
    }

    /**
     * <p>[概 要] 監視パターン名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視パターン名称
     */
    public String getMonitorPatternName() {
        return monitorPatternName;
    }

    /**
     * <p>[概 要] 監視パターン名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMonitorPatternName 監視パターン名称
     */
    public void setMonitorPatternName(String newMonitorPatternName) {
        monitorPatternName = newMonitorPatternName;
    }

    /**
     * <p>[概 要] プロセスIDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return プロセスID
     */
    public String getProcessId() {
        return processId;
    }

    /**
     * <p>[概 要] プロセスIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newProcessId プロセスID
     */
    public void setProcessId(String newProcessId) {
        processId = newProcessId;
    }

    /**
     * <p>[概 要] 端末コンボボック詳細を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 端末コンボボック詳細
     */
    public List getTermComboboxDetail() {
        return termComboboxDetail;
    }

    /**
     * <p>[概 要] 端末コンボボック詳細を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTermComboboxDetail 端末コンボボック詳細
     */
    public void setTermComboboxDetail(List newTermComboboxDetail) {
        termComboboxDetail = newTermComboboxDetail;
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
     * <p>[概 要] 端末グループIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTermGroupId 端末グループID
     */
    public void setTermGroupId(long newTermGroupId) {
        termGroupId = newTermGroupId;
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
     * <p>[概 要] 端末グループ名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTermGroupName 端末グループ名称
     */
    public void setTermGroupName(String newTermGroupName) {
        termGroupName = newTermGroupName;
    }

    /**
     * <p>[概 要] 端末管理IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 端末管理ID
     */
    public String getTermManageId() {
        return termManageId;
    }

    /**
     * <p>[概 要] 端末管理IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTermManageId 端末管理ID
     */
    public void setTermManageId(String newTermManageId) {
        termManageId = newTermManageId;
    }

    /**
     * <p>[概 要] 端末名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 端末名称
     */
    public String getTermName() {
        return termName;
    }

    /**
     * <p>[概 要] 端末名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTermName 端末名称
     */
    public void setTermName(String newTermName) {
        termName = newTermName;
    }

    /**
     * <p>[概 要] 端末テーブル詳細を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 端末テーブル詳細
     */
    public List getTermTableDetail() {
        return termTableDetail;
    }

    /**
     * <p>[概 要] 端末テーブル詳細を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTermTableDetail 端末テーブル詳細
     */
    public void setTermTableDetail(List newTermTableDetail) {
        termTableDetail = newTermTableDetail;
    }

    /**
     * <p>[概 要] 更新年月日を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 更新年月日
     */
    public String getUpdateTime() {
        return updateTime;
    }

    /**
     * <p>[概 要] 更新年月日を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUpdateTime 更新年月日
     */
    public void setUpdateTime(String newUpdateTime) {
        updateTime = newUpdateTime;
    }

    /**
     * <p>[概 要] 更新者を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 更新者
     */
    public String getUpdateUser() {
        return updateUser;
    }

    /**
     * <p>[概 要] 更新者を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUpdateUser 更新者
     */
    public void setUpdateUser(String newUpdateUser) {
        updateUser = newUpdateUser;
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
        sb.append(", ProcessId = ");
        sb.append(processId);
        sb.append(", termManageId = ");
        sb.append(termManageId);
        sb.append(", termName = ");
        sb.append(termName);
        sb.append(", monitorPatternCd = ");
        sb.append(monitorPatternCd);
        sb.append(", monitorPatternName = ");
        sb.append(monitorPatternName);
        sb.append(", termGroupId = ");
        sb.append(termGroupId);
        sb.append(", termGroupName = ");
        sb.append(termGroupName);
        sb.append(", alarmKindCdTrbl = ");
        sb.append(alarmKindCdTrbl);
        sb.append(", alarmKindCdPowerfail = ");
        sb.append(alarmKindCdPowerfail);
        sb.append(", alarmKindCdCommTrbl = ");
        sb.append(alarmKindCdCommTrbl);
        sb.append(", alarmConfirmFlag = ");
        sb.append(alarmConfirmFlag);
        sb.append(", updateTime = ");
        sb.append(updateTime);
        sb.append(", updateUser = ");
        sb.append(updateUser);
        sb.append(", termComboboxDetail = {");
        if (termComboboxDetail != null) {
            for (int i = 0; i < termComboboxDetail.size(); i++) {
                if (i > 0) {
                    sb.append(", ");
                }
                sb.append("[");
                sb.append(i);
                sb.append("] = ");
                sb.append("{");
                sb.append(termComboboxDetail.get(i)).toString();
                sb.append("}");
            }
        }
        sb.append("}");
        sb.append(", termTableDetail = {");
        if (termTableDetail != null) {
            for (int i = 0; i < termTableDetail.size(); i++) {
                if (i > 0) {
                    sb.append(", ");
                }
                sb.append("[");
                sb.append(i);
                sb.append("] = ");
                sb.append("{");
                sb.append(termTableDetail.get(i)).toString();
                sb.append("}");
            }
        }
        sb.append("}");
        sb.append(", addTermList = {");
        if (addTermList != null) {
            for (int i = 0; i < addTermList.size(); i++) {
                if (i > 0) {
                    sb.append(", ");
                }
                sb.append("[");
                sb.append(i);
                sb.append("] = ");
                sb.append("{");
                sb.append(addTermList.get(i)).toString();
                sb.append("}");
            }
        }
        sb.append("}");
        sb.append(", deleteTermList = {");
        if (deleteTermList != null) {
            for (int i = 0; i < deleteTermList.size(); i++) {
                if (i > 0) {
                    sb.append(", ");
                }
                sb.append("[");
                sb.append(i);
                sb.append("] = ");
                sb.append("{");
                sb.append(deleteTermList.get(i));
                sb.append("}");
            }
        }
        sb.append("}");

        return sb.toString();
    }
}

/*
 * $Log: SetupTermComposeBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */