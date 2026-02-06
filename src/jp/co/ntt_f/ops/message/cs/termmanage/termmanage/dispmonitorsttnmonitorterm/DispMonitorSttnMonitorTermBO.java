package jp.co.ntt_f.ops.message.cs.termmanage.termmanage.dispmonitorsttnmonitorterm;

import java.util.List;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;

/**
 * <p>[概 要] 監視状況表示画面のCS間メッセージです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 八木橋 学
 * @see AbstractCsMessage
 */
public final class DispMonitorSttnMonitorTermBO extends AbstractCsMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: DispMonitorSttnMonitorTermBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * メッセージIDです。
     */
    public static final String MESSAGE_ID = "AB0001";

    /**
     * 監視パターンＣＤです。
     */
    private String monitorPtnCd = "";

    /**
     * 統制排他機能用フラグです。
     */
    private Boolean exclusiveFlg = null;

    /**
     * 端末管理IDです。
     */
    private String termID = null;

    /**
     * 配信サーバ・接続端末管理の端末管IDです。
     */
    private String delyTermID = null;

    /**
     * 処理IDです。
     */
    private String processId = null;

    /**
     * パターン名です。
     */
    private String pattern = null;

    /**
     * パターン修正フラグです。
     */
    private String revFlg = null;

    /**
     * 監視端末種別ＣＤです。
     */
    private String monitorTermKind = null;

    /**
     * 統制です。
     */
    private String control = null;

    /**
     * 端末グループです。
     */
    private String termGroup = null;

    /**
     * 端末名です。
     */
    private String termName = null;

    /**
     * 故障です。
     */
    private String trouble = null;

    /**
     * 停電です。
     */
    private String powerFailure = null;

    /**
     * 通信異常です。
     */
    private String comTrouble = null;

    /**
     * 端末状態です。
     */
    private String termStatus = null;

    /**
     * 予備端末切替状況です。
     */
    private String spareTermChangeStatus = null;

    /**
     * オペレータです。
     */
    private String operater = null;

    /**
     * 詳細行のコレクションです。
     */
    private List detail = null;

    /**
     * 属性情報よりソートキーを取得する為のキーです。
     */
    private String[] opcKey = null;

    /**
     * 属性情報より並べ替え順を取得する為のキーです。
     */
    private boolean[] opcOrder = null;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public DispMonitorSttnMonitorTermBO() {
        super();
        setMessageId(MESSAGE_ID);
    }

    /**
     * <p>[概 要] コピーコンストラクタです。電文共通項目のみコピーします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    requestMessage  コピーの基になるメッセージ
     */
    public DispMonitorSttnMonitorTermBO(AbstractCsMessage requestMessage) {
        super(requestMessage);
    }

    /**
     * <p>[概 要] 端末管理IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   端末管理ID
     */
    public String getTermID() {
        return termID;
    }

    /**
     * <p>[概 要] 配信サーバ・接続端末管理の端末管理IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   配信サーバ・接続端末管理の端末管理ID
     */
    public String getDelyTermID() {
        return delyTermID;
    }

    /**
     * <p>[概 要] パターン名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   パターン名称
     */
    public String getPattern() {
        return pattern;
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
     * <p>[概 要] 監視パターンCDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   監視パターンCD
     */
    public String getMonitorPtnCd() {
        return monitorPtnCd;
    }

    /**
     * <p>[概 要] パターン修正フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   パターン修正フラグ
     */
    public String getRevFlg() {
        return revFlg;
    }

    /**
     * <p>[概 要] 監視端末種別を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   監視端末種別
     */
    public String getMonitorTermKind() {
        return monitorTermKind;
    }

    /**
     * <p>[概 要] 統制を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   統制
     */
    public String getControl() {
        return control;
    }

    /**
     * <p>[概 要] 端末グループを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   端末グループ
     */
    public String getTermGroup() {
        return termGroup;
    }

    /**
     * <p>[概 要] 端末名を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   端末名
     */
    public String getTermName() {
        return termName;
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
     * <p>[概 要] 停電を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   停電
     */
    public String getPowerFailure() {
        return powerFailure;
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
     * <p>[概 要] 端末状態を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   端末状態
     */
    public String getTermStatus() {
        return termStatus;
    }

    /**
     * <p>[概 要] 予備端末切替状況を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   予備端末切替状況
     */
    public String getSpareTermChangeStatus() {
        return spareTermChangeStatus;
    }

    /**
     * <p>[概 要] オペレータ名を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   オペレータ名
     */
    public String getOperater() {
        return operater;
    }

    /**
     * <p>[概 要] テーブル詳細行を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   テーブル詳細行
     */
    public List getDetail() {
        return detail;
    }

    /**
     * <p>[概 要] 統制排他用フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   統制排他用フラグ
     */
    public boolean isExclusiveFlg() {
        return exclusiveFlg.booleanValue();
    }

    /**
     * <p>[概 要] ソートキーのパラメータを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   ソートキーのパラメータ
     */
    public String[] getOpcKey() {
        return opcKey;
    }

    /**
     * <p>[概 要] 昇順降順のパラメータを取得します。</p>
     * <p>[詳 細] 昇順の場合はtrue、降順の場合はfalseを取得します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   昇順降順のパラメータ
     */
    public boolean[] getOpcOrder() {
        return opcOrder;
    }

    /**
     * <p>[概 要] 端末管理IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    newTermID パターン名
     */
    public void setTermID(String newTermID) {
        termID = newTermID;
    }

    /**
     * <p>[概 要] 配信サーバ・接続端末管理の端末管理IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    newDelyTermID 配信サーバ・接続端末管理の端末管理ID
     */
    public void setDelyTermID(String newDelyTermID) {
        delyTermID = newDelyTermID;
    }

    /**
     * <p>[概 要] パターン名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    newPattern パターン名称
     */
    public void setPattern(String newPattern) {
        pattern = newPattern;
    }

    /**
     * <p>[概 要] オペレータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    newProcessId 処理ID
     */
    public void setProcessId(String newProcessId) {
        processId = newProcessId;
    }

    /**
     * <p>[概 要] 監視パターンCDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    newMonitorPtnCd 監視パターンCD
     */
    public void setMonitorPtnCd(String newMonitorPtnCd) {
        monitorPtnCd = newMonitorPtnCd;
    }

    /**
     * <p>[概 要] パターン修正フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    newRevFlg パターン修正フラグ
     */
    public void setRevFlg(String newRevFlg) {
        revFlg = newRevFlg;
    }

    /**
     * <p>[概 要] 監視端末種別を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    newMonitorTermKind 監視端末種別
     */
    public void setMonitorTermKind(String newMonitorTermKind) {
        monitorTermKind = newMonitorTermKind;
    }

    /**
     * <p>[概 要] 統制を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    newControl 統制
     */
    public void setControl(String newControl) {
        control = newControl;
    }

    /**
     * <p>[概 要] 端末グループを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    newTermGroup 端末グループ
     */
    public void setTermGroup(String newTermGroup) {
        termGroup = newTermGroup;
    }

    /**
     * <p>[概 要] 端末名を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    newTermName 端末名
     */
    public void setTermName(String newTermName) {
        termName = newTermName;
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
     * <p>[概 要] 停電を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    newPowerFailure 停電
     */
    public void setPowerFailure(String newPowerFailure) {
        powerFailure = newPowerFailure;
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
     * <p>[概 要] 端末状態を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    newTermStatus 端末状態
     */
    public void setTermStatus(String newTermStatus) {
        termStatus = newTermStatus;
    }

    /**
     * <p>[概 要] 予備端末切替状況を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    newSpareTermChangeStatus 予備端末切替状況
     */
    public void setSpareTermChangeStatus(String newSpareTermChangeStatus) {
        spareTermChangeStatus = newSpareTermChangeStatus;
    }

    /**
     * <p>[概 要] オペレータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    newOperater オペレータ
     */
    public void setOperater(String newOperater) {
        operater = newOperater;
    }

    /**
     * <p>[概 要] テーブル詳細行を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    newDetail テーブル詳細行
     */
    public void setDetail(List newDetail) {
        detail = newDetail;
    }

    /**
     * <p>[概 要] 統制排他用フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    newExclusiveFlg 統制排他用フラグ
     */
    public void setExclusiveFlg(boolean newExclusiveFlg) {
        exclusiveFlg = new Boolean(newExclusiveFlg);
    }

    /**
     * <p>[概 要] ソートキーのパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    newOpcKey ソートキーのパラメータ
     */
    public void setOpcKey(String[] newOpcKey) {
        opcKey = newOpcKey;
    }

    /**
     * <p>[概 要] 昇順降順のパラメータを設定します。</p>
     * <p>[詳 細] 昇順の場合はtrue、降順の場合はfalseを設定します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    newOpcOrder 並び順のパラメータ
     */
    public void setOpcOrder(boolean[] newOpcOrder) {
        opcOrder = newOpcOrder;
    }

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   ビジネスオブジェクト設定情報
     */
    public String toString() {
        StringBuffer sb = new StringBuffer();

        sb.append(super.toString());
        sb.append(", termId = ");
        sb.append(termID);
        sb.append(", processId = ");
        sb.append(processId);
        sb.append(", monitorPtnCd = ");
        sb.append(monitorPtnCd);
        sb.append(", revFlg = ");
        sb.append(revFlg);
        sb.append(", monitorTermKind = ");
        sb.append(monitorTermKind);
        sb.append(", control = ");
        sb.append(control);
        sb.append(", termGroup = ");
        sb.append(termGroup);
        sb.append(", termName = ");
        sb.append(termName);
        sb.append(", trouble = ");
        sb.append(trouble);
        sb.append(", powerFailure = ");
        sb.append(powerFailure);
        sb.append(", comTrouble = ");
        sb.append(comTrouble);
        sb.append(", termStatus = ");
        sb.append(termStatus);
        sb.append(", spareTermChangeStatus = ");
        sb.append(spareTermChangeStatus);
        sb.append(", operater = ");
        sb.append(operater);
        sb.append(", delyTermID = ");
        sb.append(delyTermID);
        sb.append(", exclusiveFlg = ");
        sb.append(exclusiveFlg);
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
        sb.append(", opcKey = ");
        sb.append(opcKey);
        sb.append(", opcOrder = ");
        sb.append(opcOrder);
        sb.append(", pattern = ");
        sb.append(pattern);

        return sb.toString();
    }
}

/*
 * $Log: DispMonitorSttnMonitorTermBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */