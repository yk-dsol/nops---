package jp.co.ntt_f.ops.message.cs.termmanage.termmanage.entrymonitorterm;

import java.util.List;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;


/**
 * <p>[概 要] 監視端末登録画面のCS間メッセージです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 服部 真一
 */
public final class EntryMonitorTermBO extends AbstractCsMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EntryMonitorTermBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * メッセージIDです。
     */
    public static final String MESSAGE_ID = "AB0006";

    /**
     * 監視区域チェックを行うためのフラグ値です。(チェックしない)
     */
    public static final int SET_CHECK_AERA_OFF = 0;

    /**
     * 監視区域チェックを行うためのフラグ値です。(チェックする)
     */
    public static final int SET_CHECK_AERA_ON = 1;

    /**
     * 詳細行のコレクションです。
     */
    private List detail = null;

    /**
     * 端末管理ＩＤです。
     */
    private String termManageId = null;

    /**
     * 端末名称です。
     */
    private String termName = null;

    /**
     * 監視端末種別ＣＤです。
     */
    private Integer monitorTermKindCd = null;

    /**
     * 監視端末種別名称です。
     */
    private String monitorTermKindName = null;

    /**
     * ユーザ区分ＣＤです。
     */
    private Integer userKbnCd = null;

    /**
     * ＩＰアドレスです。
     */
    private String ipAddress = null;

    /**
     * 予備端末ＩＤです。
     */
    private String spareTermId = null;

    /**
     * 端末状態フラグです。
     */
    private Integer termStateFlag = null;

    /**
     * 個別監視フラグです。
     */
    private Integer indvMonitorFlag = null;

    /**
     * 端末グループ名称です。
     */
    private String termGroupName = null;

    /**
     * 端末状態名称です。
     */
    private String termStateName = null;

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
     * ユーザーＩＤです。
     */
    private String userId = null;

    /**
     * 監視区域チェックを行うためのフラグです。
     */
    private int checkAreaFlg = NullValueConstants.INT_NULL;

    /**
     * 監視区域されているデータの件数です。
     */
    private int areaListCount = NullValueConstants.INT_NULL;

    /**
     * 区域設定されている場合の確認メッセージIDです。
     */
    private String chkMessageId = null;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public EntryMonitorTermBO() {
        super.setMessageId(MESSAGE_ID);
    }

    /**
     * <p>[概 要] コピーコンストラクタです。電文共通項目のみコピーします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param requestMessage 電文共通項目
     */
    public EntryMonitorTermBO(AbstractCsMessage requestMessage) {
        super(requestMessage);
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
        this.detail = newDetail;
    }
    /**
     * <p>[概 要] 個別監視フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 個別監視フラグ
     */
    public Integer getIndvMonitorFlag() {
        return indvMonitorFlag;
    }
    /**
     * <p>[概 要] 個別監視フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newIndvMonitorFlag 個別監視フラグ
     */
    public void setIndvMonitorFlag(Integer newIndvMonitorFlag) {
        this.indvMonitorFlag = newIndvMonitorFlag;
    }

    /**
     * <p>[概 要] ＩＰアドレスを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ＩＰアドレス
     */
    public String getIpAddress() {
        return ipAddress;
    }

    /**
     * <p>[概 要] ＩＰアドレスを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newIpAddress ＩＰアドレス
     */
    public void setIpAddress(String newIpAddress) {
        this.ipAddress = newIpAddress;
    }

    /**
     * <p>[概 要] 監視端末種別ＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視端末種別ＣＤ
     */
    public Integer getMonitorTermKindCd() {
        return monitorTermKindCd;
    }

    /**
     * <p>[概 要] 監視端末種別ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMonitorTermKindCd 監視端末種別ＣＤ
     */
    public void setMonitorTermKindCd(Integer newMonitorTermKindCd) {
        this.monitorTermKindCd = newMonitorTermKindCd;
    }

    /**
     * <p>[概 要] 監視端末種別名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視端末種別名称
     */
    public String getMonitorTermKindName() {
        return monitorTermKindName;
    }

    /**
     * <p>[概 要] 監視端末種別名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMonitorTermKindName 監視端末種別名称
     */
    public void setMonitorTermKindName(String newMonitorTermKindName) {
        this.monitorTermKindName = newMonitorTermKindName;
    }

    /**
     * <p>[概 要] 予備端末ＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 予備端末ＩＤ
     */
    public String getSpareTermId() {
        return spareTermId;
    }

    /**
     * <p>[概 要] 予備端末ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSpareTermId 予備端末ＩＤ
     */
    public void setSpareTermId(String newSpareTermId) {
        this.spareTermId = newSpareTermId;
    }

    /**
     * <p>[概 要] ユーザ区分ＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ユーザ区分ＣＤ
     */
    public Integer getTermKindCd() {
        return userKbnCd;
    }

    /**
     * <p>[概 要] ユーザ区分ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTermKindCd ユーザ区分ＣＤ
     */
    public void setTermKindCd(Integer newTermKindCd) {
        this.userKbnCd = newTermKindCd;
    }

    /**
     * <p>[概 要] 端末管理ＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 端末管理ＩＤ
     */
    public String getTermManageId() {
        return termManageId;
    }

    /**
     * <p>[概 要] 端末管理ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTermManageId 端末管理ＩＤ
     */
    public void setTermManageId(String newTermManageId) {
        this.termManageId = newTermManageId;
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
        this.termName = newTermName;
    }

    /**
     * <p>[概 要] 端末状態フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 端末状態フラグ
     */
    public Integer getTermStateFlag() {
        return termStateFlag;
    }

    /**
     * <p>[概 要] 端末状態フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTermStateFlag 端末状態フラグ
     */
    public void setTermStateFlag(Integer newTermStateFlag) {
        this.termStateFlag = newTermStateFlag;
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
        this.termGroupName = newTermGroupName;
    }

    /**
     * <p>[概 要] 端末状態名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 端末状態名称
     */
    public String getTermStateName() {
        return termStateName;
    }

    /**
     * <p>[概 要] 端末状態名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTermStateName 端末状態名称
     */
    public void setTermStateName(String newTermStateName) {
        termStateName = newTermStateName;
    }

    /**
     * <p>[概 要] レコード更新日時を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return レコード更新日時
     */
    public String getUpdateTime() {
        return updateTime;
    }

    /**
     * <p>[概 要] レコード更新日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUpdateTime レコード更新日時
     */
    public void setUpdateTime(String newUpdateTime) {
        this.updateTime = newUpdateTime;
    }

    /**
     * <p>[概 要] レコード更新者を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return レコード更新者
     */
    public String getUpdateUser() {
        return updateUser;
    }

    /**
     * <p>[概 要] レコード更新者を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUpdateUser レコード更新者
     */
    public void setUpdateUser(String newUpdateUser) {
        this.updateUser = newUpdateUser;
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
     * <p>[概 要] ユーザーＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ユーザーＩＤ
     */
    public String getUserId() {
        return userId;
    }

    /**
     * <p>[概 要] ユーザーＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザーＩＤ
     */
    public void setUserId(String newUserId) {
        userId = newUserId;
    }
    /**
     * <p>[概 要] 監視区域チェックを行うためのフラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視区域チェックを行うためのフラグ
     */
    public int getCheckAreaFlg() {
        return checkAreaFlg;
    }
    /**
     * <p>[概 要] 監視区域チェックを行うためのフラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCheckAreaFlg 監視区域チェックを行うためのフラグ
     */
    public void setCheckAreaFlg(int newCheckAreaFlg) {
        checkAreaFlg = newCheckAreaFlg;
    }
    /**
     * <p>[概 要] 監視区域されているデータのリストを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視区域されているデータの件数
     */
    public int getAreaListCount() {
        return areaListCount;
    }
    /**
     * <p>[概 要] 監視区域されているデータのリストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAreaList 監視区域されているデータの件数
     */
    public void setAreaListCount(int newAreaList) {
        areaListCount = newAreaList;
    }
    /**
     * <p>[概 要] 区域設定されている場合の確認メッセージIDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 区域設定されている場合の確認メッセージID
     */
    public String getChkMessageId() {
        return chkMessageId;
    }
    /**
     * <p>[概 要] 区域設定されている場合の確認メッセージIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newChkMessageId 区域設定されている場合の確認メッセージID
     */
    public void setChkMessageId(String newChkMessageId) {
        chkMessageId = newChkMessageId;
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
        sb.append(", termManageId = ");
        sb.append(termManageId);
        sb.append(", termName = ");
        sb.append(termName);
        sb.append(", monitorTermKindCd = ");
        sb.append(monitorTermKindCd);
        sb.append(", monitorTermKindName = ");
        sb.append(monitorTermKindName);
        sb.append(", userKbnCd = ");
        sb.append(userKbnCd);
        sb.append(", ipAddress = ");
        sb.append(ipAddress);
        sb.append(", spareTermId = ");
        sb.append(spareTermId);
        sb.append(", termStateFlag = ");
        sb.append(termStateFlag);
        sb.append(", indvMonitorFlag = ");
        sb.append(indvMonitorFlag);
        sb.append(", termGroupName = ");
        sb.append(termGroupName);
        sb.append(", termStateName = ");
        sb.append(termStateName);
        sb.append(", processId = ");
        sb.append(processId);
        sb.append(", userId = ");
        sb.append(userId);
        sb.append(", checkAreaFlg = ");
        sb.append(checkAreaFlg);
        sb.append(", areaList = ");
        sb.append(areaListCount);
        sb.append(", chkMessageId = ");
        sb.append(chkMessageId);
        sb.append(", updateTime = ");
        sb.append(updateTime);
        sb.append(", updateUser = ");
        sb.append(updateUser);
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
 * $Log: EntryMonitorTermBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */