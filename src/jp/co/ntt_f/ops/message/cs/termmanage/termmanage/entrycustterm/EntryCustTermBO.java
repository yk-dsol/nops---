package jp.co.ntt_f.ops.message.cs.termmanage.termmanage.entrycustterm;

import java.sql.Timestamp;
import java.util.List;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;

/**
 * <p>[概 要] お客様端末登録画面のCS間メッセージです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 服部 真一
 */
public final class EntryCustTermBO extends AbstractCsMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EntryCustTermBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * メッセージIDです。
     */
    public static final String MESSAGE_ID = "AB0015";

    /**
     * 詳細行のコレクションです。
     */
    private List detail = null;

    /**
     * 端末管理識別ＩＤです。
     */
    private Integer termManageDistingId = null;

    /**
     * 端末管理ＩＤです。
     */
    private String termManageId = null;

    /**
     * 端末名称です。
     */
    private String termName = null;

    /**
     * ユーザ区分ＣＤです。
     */
    private Integer userKbCd = null;

    /**
     * 監視端末種別ＣＤです。
     */
    private Integer monitorTermKindCd = null;

    /**
     * ＩＰアドレスです。
     */
    private String ipAddress = null;

    /**
     * 端末状態名称です。
     */
    private String termStateName = null;

    /**
     * 予備端末管理ＩＤです。
     */
    private String spareTermId = null;

    /**
     * 端末状態ＣＤです。
     */
    private Integer termStateCd = null;

    /**
     * 個別監視フラグです。
     */
    private Integer indvMonitorFlag = null;

    /**
     * レコード更新日時です。
     */
    private Timestamp updateTime = null;

    /**
     * レコード更新者です。
     */
    private String updateUser = null;

    /**
     * プロセスＩＤです。
     */
    private String processId = null;

    /**
     * ユーザーＩＤです。
     */
    private String userId = null;

    /**
     * DBLINK名です。
     */
    private String dbLinkNm = null;

    /**
     * 端末状態確認用フラグです。
     */
    private int termStatFlg = 0;

    /**
     * 運用状態フラグです。
     */
    private boolean operationFlg;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public EntryCustTermBO() {
        super.setMessageId(MESSAGE_ID);
    }

    /**
     * <p>[概 要] コピーコンストラクタです。電文共通項目のみコピーします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    requestMessage  CS間電文
     */
    public EntryCustTermBO(AbstractCsMessage requestMessage) {
        super(requestMessage);
    }

    /**
     * <p>[概 要] 詳細行のコレクションを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   詳細行のコレクション
     */
    public List getDetail() {
        return detail;
    }

    /**
     * <p>[概 要] 詳細行のコレクションを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    newDetail 詳細行のコレクション
     */
    public void setDetail(List newDetail) {
        detail = newDetail;
    }

    /**
     * <p>[概 要] 個別監視フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   個別監視フラグ
     */
    public Integer getIndvMonitorFlag() {
        return indvMonitorFlag;
    }

    /**
     * <p>[概 要] 個別監視フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    newIndvMonitorFlag 個別監視フラグ
     */
    public void setIndvMonitorFlag(Integer newIndvMonitorFlag) {
        indvMonitorFlag = newIndvMonitorFlag;
    }

    /**
     * <p>[概 要] ＩＰアドレスを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   ＩＰアドレス
     */
    public String getIpAddress() {
        return ipAddress;
    }

    /**
     * <p>[概 要] ＩＰアドレスを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    newIpAddress ＩＰアドレス
     */
    public void setIpAddress(String newIpAddress) {
        ipAddress = newIpAddress;
    }

    /**
     * <p>[概 要] 監視端末種別ＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   監視端末種別ＣＤ
     */
    public Integer getMonitorTermKindCd() {
        return monitorTermKindCd;
    }

    /**
     * <p>[概 要] 監視端末種別ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    newMonitorTermKindCd 監視端末種別ＣＤ
     */
    public void setMonitorTermKindCd(Integer newMonitorTermKindCd) {
        monitorTermKindCd = newMonitorTermKindCd;
    }

    /**
     * <p>[概 要] プロセスＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   プロセスＩＤ
     */
    public String getProcessId() {
        return processId;
    }

    /**
     * <p>[概 要] プロセスＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    newProcessId プロセスＩＤ
     */
    public void setProcessId(String newProcessId) {
        processId = newProcessId;
    }

    /**
     * <p>[概 要] 予備端末管理ＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   予備端末管理ＩＤ
     */
    public String getSpareTermId() {
        return spareTermId;
    }

    /**
     * <p>[概 要] 予備端末管理ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    newSpareTermId 予備端末管理ＩＤ
     */
    public void setSpareTermId(String newSpareTermId) {
        spareTermId = newSpareTermId;
    }

    /**
     * <p>[概 要] 端末管理ＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   端末管理ＩＤ
     */
    public String getTermManageId() {
        return termManageId;
    }

    /**
     * <p>[概 要] 端末管理ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    newTermManageId 端末管理ＩＤ
     */
    public void setTermManageId(String newTermManageId) {
        termManageId = newTermManageId;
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
     * <p>[概 要] 端末名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    newTermName 端末名称
     */
    public void setTermName(String newTermName) {
        termName = newTermName;
    }

    /**
     * <p>[概 要] 端末状態ＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   端末状態ＣＤ
     */
    public Integer getTermStateCd() {
        return termStateCd;
    }

    /**
     * <p>[概 要] 端末状態ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    newTermStateCd 端末状態ＣＤ
     */
    public void setTermStateCd(Integer newTermStateCd) {
        termStateCd = newTermStateCd;
    }

    /**
     * <p>[概 要] 端末状態名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   端末状態名称
     */
    public String getTermStateName() {
        return termStateName;
    }

    /**
     * <p>[概 要] 端末状態名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    newTermStateName 端末状態名称
     */
    public void setTermStateName(String newTermStateName) {
        termStateName = newTermStateName;
    }

    /**
     * <p>[概 要] レコード更新日時を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   レコード更新日時
     */
    public Timestamp getUpdateTime() {
        return updateTime;
    }

    /**
     * <p>[概 要] レコード更新日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    newUpdateTime レコード更新日時
     */
    public void setUpdateTime(Timestamp newUpdateTime) {
        updateTime = newUpdateTime;
    }

    /**
     * <p>[概 要] レコード更新者を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   レコード更新者
     */
    public String getUpdateUser() {
        return updateUser;
    }

    /**
     * <p>[概 要] レコード更新者を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    newUpdateUser レコード更新者
     */
    public void setUpdateUser(String newUpdateUser) {
        updateUser = newUpdateUser;
    }

    /**
     * <p>[概 要] ユーザーＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   ユーザーＩＤ
     */
    public String getUserId() {
        return userId;
    }

    /**
     * <p>[概 要] ユーザーＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    newUserId ユーザーＩＤ
     */
    public void setUserId(String newUserId) {
        userId = newUserId;
    }

    /**
     * <p>[概 要] 端末管理識別ＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   端末管理識別ＩＤ
     */
    public Integer getTermManageDistingId() {
        return termManageDistingId;
    }

    /**
     * <p>[概 要] 端末管理識別ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    newTermSbtId 端末管理識別ＩＤ
     */
    public void setTermManageDistingId(Integer newTermSbtId) {
        termManageDistingId = newTermSbtId;
    }

    /**
     * <p>[概 要] ユーザ区分ＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   ユーザ区分ＣＤ
     */
    public Integer getUserKbCd() {
        return userKbCd;
    }

    /**
     * <p>[概 要] ユーザ区分ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    newUserKbCd ユーザ区分ＣＤ
     */
    public void setUserKbCd(Integer newUserKbCd) {
        userKbCd = newUserKbCd;
    }

    /**
     * <p>[概 要] DBLINK名を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   DBLINK名
     */
    public String getDbLinkNm() {
        return dbLinkNm;
    }

    /**
     * <p>[概 要] DBLINK名を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    newDbLinkNm DBLINK名
     */
    public void setDbLinkNm(String newDbLinkNm) {
        dbLinkNm = newDbLinkNm;
    }

    /**
     * <p>[概 要] 端末状態確認用フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   端末状態確認用フラグ
     */
    public int getTermStatFlg() {
        return termStatFlg;
    }

    /**
     * <p>[概 要] 端末状態確認用フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    newTermStatFlg 端末状態確認用フラグ
     */
    public void setTermStatFlg(int newTermStatFlg) {
        termStatFlg = newTermStatFlg;
    }

    /**
     * <p>[概 要] 運用状態フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   運用状態フラグ
     */
    public boolean isOperationFlg() {
        return operationFlg;
    }

    /**
     * <p>[概 要] 運用状態フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    newOperationFlg 運用状態フラグ
     */
    public void setOperationFlg(boolean newOperationFlg) {
        operationFlg = newOperationFlg;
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
        sb.append(", termManageDistingId = ");
        sb.append(termManageDistingId);
        sb.append(", termManageId = ");
        sb.append(termManageId);
        sb.append(", termName = ");
        sb.append(termName);
        sb.append(", monitorTermKindCd = ");
        sb.append(monitorTermKindCd);
        sb.append(", userKbCd = ");
        sb.append(userKbCd);
        sb.append(", ipAddress = ");
        sb.append(ipAddress);
        sb.append(", spareTermId = ");
        sb.append(spareTermId);
        sb.append(", indvMonitorFlag = ");
        sb.append(indvMonitorFlag);
        sb.append(", termStateName = ");
        sb.append(termStateName);
        sb.append(", processId = ");
        sb.append(processId);
        sb.append(", userId = ");
        sb.append(userId);
        sb.append(", termStateCd = ");
        sb.append(termStateCd);
        sb.append(", updateTime = ");
        sb.append(updateTime);
        sb.append(", updateUser = ");
        sb.append(updateUser);
        sb.append(", dbLinkNm = ");
        sb.append(dbLinkNm);
        sb.append(", termStatFlg = ");
        sb.append(termStatFlg);
        sb.append(", operationFlg = ");
        sb.append(operationFlg);
        return sb.toString();
    }
}

/*
 * $Log: EntryCustTermBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */