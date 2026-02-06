
package jp.co.ntt_f.ops.operation.bizcomponent.monitoring.alarmmask;

import java.sql.Timestamp;

import jp.co.ntt_f.ops.operation.soap.monitoring.AlarmMaskSetupReqBO;

/**
 * <p>[概 要] 警報マスク管理情報クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鈴木 貞祥
 */
final class AlarmMaskManageBO extends AlarmMaskSetupReqBO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AlarmMaskManageBO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * コンテキストにマッピングする際のキーです
     */
    public static final String MESSAGE_KEY = "AlarmMaskManageBO";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public AlarmMaskManageBO() {
        super();
    }

    /**
     * 監視装置ID。
     */
    private String manageSotiId;

    /**
     * 監視装置ID（削除用）。
     */
    private String manageSotiIdDel;

    /**
     * 監視装置ID（更新用）。
     */
    private String manageSotiIdUpd;

    /**
     * 設定解除日時。
     */
    private String setKaiDt;

    /**
     * 警報マスク設定ID。
     */
    private String manageKeihoMaskId;

    /**
     * 警報マスク設定ID（更新用）。
     */
    private String manageKeihoMaskIdUpd;

    /**
     * 状態区分。
     */
    private String jyotaiKbnCd;

    /**
     * 処理基準日時。
     */
    private Timestamp procBaseDt;

    /**
     * <p>[概 要] 監視装置IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置ID
     */
    public String getManageSotiId() {
        return manageSotiId;
    }

    /**
     * <p>[概 要] 監視装置IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newManageSotiId 監視装置ID
     */
    public void setManageSotiId(String newManageSotiId) {
        this.manageSotiId = newManageSotiId;
    }

    /**
     * <p>[概 要] 監視装置ID（削除用）を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置ID（削除用）
     */
    public String getManageSotiIdDel() {
        return manageSotiIdDel;
    }

    /**
     * <p>[概 要] 監視装置ID（削除用）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newManageSotiIdDel 監視装置ID（削除用）
     */
    public void setManageSotiIdDel(String newManageSotiIdDel) {
        this.manageSotiIdDel = newManageSotiIdDel;
    }

    /**
     * <p>[概 要] 監視装置ID（更新用）を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置ID（更新用）
     */
    public String getManageSotiIdUpd() {
        return manageSotiIdUpd;
    }

    /**
     * <p>[概 要] 監視装置ID（更新用）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newManageSotiIdUpd 監視装置ID（更新用）
     */
    public void setManageSotiIdUpd(String newManageSotiIdUpd) {
        this.manageSotiIdUpd = newManageSotiIdUpd;
    }

    /**
     * <p>[概 要] 設定解除日時を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設定解除日時
     */
    public String getSetKaiDt() {
        return setKaiDt;
    }

    /**
     * <p>[概 要] 設定解除日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSetKaiDt 設定解除日時
     */
    public void setSetKaiDt(String newSetKaiDt) {
        this.setKaiDt = newSetKaiDt;
    }

    /**
     * <p>[概 要] 警報マスク設定IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報マスク設定ID
     */
    public String getManageKeihoMaskId() {
        return manageKeihoMaskId;
    }

    /**
     * <p>[概 要] 警報マスク設定IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newManageKeihoMaskId 警報マスク設定ID
     */
    public void setManageKeihoMaskId(String newManageKeihoMaskId) {
        this.manageKeihoMaskId = newManageKeihoMaskId;
    }

    /**
     * <p>[概 要] 警報マスク設定ID（更新用）を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報マスク設定ID（更新用）
     */
    public String getManageKeihoMaskIdUpd() {
        return manageKeihoMaskIdUpd;
    }

    /**
     * <p>[概 要] 警報マスク設定ID（更新用）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newManageKeihoMaskIdUpd 警報マスク設定ID（更新用）
     */
    public void setManageKeihoMaskIdUpd(String newManageKeihoMaskIdUpd) {
        this.manageKeihoMaskIdUpd = newManageKeihoMaskIdUpd;
    }

    /**
     * <p>[概 要] 状態区分CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 状態区分CD
     */
    public String getJyotaiKbnCd() {
        return jyotaiKbnCd;
    }

    /**
     * <p>[概 要] 状態区分CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newJyotaiKbnCd 状態区分CD
     */
    public void setJyotaiKbnCd(String newJyotaiKbnCd) {
        this.jyotaiKbnCd = newJyotaiKbnCd;
    }

    /**
     * <p>[概 要] 処理基準日時を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 状態区分CD
     */
    public Timestamp getProcBaseDt() {
        return procBaseDt;
    }

    /**
     * <p>[概 要] 処理基準日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newProcBaseDt 処理基準日時
     */
    public void setProcBaseDt(Timestamp newProcBaseDt) {
        this.procBaseDt = newProcBaseDt;
    }

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {

        StringBuffer sb = new StringBuffer(1024);

        // 共通項目系ダンプ
        sb.append("manageSotiId = ");
        sb.append(manageSotiId);
        sb.append(", manageSotiIdDel = ");
        sb.append(manageSotiIdDel);
        sb.append(", manageSotiIdUpd = ");
        sb.append(manageSotiIdUpd);
        sb.append(", setKaiDt = ");
        sb.append(setKaiDt);
        sb.append(", manageKeihoMaskId = ");
        sb.append(manageKeihoMaskId);
        sb.append(", manageKeihoMaskIdUpd = ");
        sb.append(manageKeihoMaskIdUpd);
        sb.append(", jyotaiKbnCd = ");
        sb.append(jyotaiKbnCd);
        sb.append(", procBaseDt = ");
        sb.append(procBaseDt);

        return sb.toString();
    }

}

/*
 * $Log: AlarmMaskManageBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
