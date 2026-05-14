/**
 * Generated from schema type t=AlarmMaskSetupReqBO@java:jp.co.ntt_f.ops.operation.soap.monitoring
 */
package jp.co.ntt_f.ops.operation.soap.monitoring;

import jp.co.ntt_f.ops.operation.bizcomponent.monitoring.alarmmask.KeihoMskIdArrayBO;
import jp.co.ntt_f.ops.operation.bizcomponent.monitoring.alarmmask.SotiIdArrayBO;

/**
 * <p>[概 要] Soapの依頼電文抽象クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] wscldのAntタスクで自動生成後に修正。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE21.0.8, Raspberry 1.4.2, WebLogic 14.1.2, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>[履 歴] CWIII-0225 対応。</p>
 * <p>        IV-V1-2-1 対応。</p>
 * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision$</p>
 * @author 鈴木 貞祥
 * @author 2017/10/21 土屋 裕児 CWIII-0225 対応
 * @author 2026/03/17 市川 伸悟 IV-V1-2-1 対応
 */
public class AlarmMaskSetupReqBO extends jp.co.ntt_f.ops.base.message.soap.AbstractSoapRequestMessage {
    
    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id$";

    // IV-V1-2-1 変更開始　String[]→KeihoMskIdArrayBO
    //   private java.lang.String[] keihoMskId;
    private KeihoMskIdArrayBO keihoMskId;

    //public String[] getKeihoMskId() {
    public KeihoMskIdArrayBO getKeihoMskId() {
        return this.keihoMskId;
    }

    //public void setKeihoMskId(String[] keihoMskId) {
    public void setKeihoMskId(KeihoMskIdArrayBO keihoMskId) {
        this.keihoMskId = keihoMskId;
    }
    // IV-V1-2-1 変更終了

    private java.lang.String repeatKeihoMskId;

    public java.lang.String getRepeatKeihoMskId() {
        return this.repeatKeihoMskId;
    }

    public void setRepeatKeihoMskId(java.lang.String repeatKeihoMskId) {
        this.repeatKeihoMskId = repeatKeihoMskId;
    }

    private java.lang.String repeatSotiId;

    public java.lang.String getRepeatSotiId() {
        return this.repeatSotiId;
    }

    public void setRepeatSotiId(java.lang.String repeatSotiId) {
        this.repeatSotiId = repeatSotiId;
    }

    private java.lang.String sguJisiEYMD;

    public java.lang.String getSguJisiEYMD() {
        return this.sguJisiEYMD;
    }

    public void setSguJisiEYMD(java.lang.String sguJisiEYMD) {
        this.sguJisiEYMD = sguJisiEYMD;
    }

    private java.lang.String sguJisiSYMD;

    public java.lang.String getSguJisiSYMD() {
        return this.sguJisiSYMD;
    }

    public void setSguJisiSYMD(java.lang.String sguJisiSYMD) {
        this.sguJisiSYMD = sguJisiSYMD;
    }

    // IV-V1-2-1 変更開始　String[]→SotiIdArrayBO
    //private String[] sotiId;
    private SotiIdArrayBO sotiId;

    //public String[] getSotiId() {
    public SotiIdArrayBO getSotiId() {
        return this.sotiId;
    }

    //public void setSotiId(String[] sotiId) {
    public void setSotiId(SotiIdArrayBO sotiId) {
        this.sotiId = sotiId;
    }
    // IV-V1-2-1 変更終了　String[]→SotiIdArrayBO

    private java.lang.String updKind;

    public java.lang.String getUpdKind() {
        return this.updKind;
    }

    public void setUpdKind(java.lang.String updKind) {
        this.updKind = updKind;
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
        sb.append("updKind = ");
        sb.append(updKind);
        sb.append(", repeatNumKei = ");
        sb.append(repeatKeihoMskId);
        if (keihoMskId != null) {
            // IV-V1-2-1 変更開始　String[]→KeihoMskIdArrayBO
            for (int i = 0; i < getKeihoMskId().getkeihoMskId().size(); i++) {
                sb.append(", keihoMskId = ");
                sb.append(keihoMskId.getkeihoMskId().get(i));
            }
            // IV-V1-2-1 変更終了　String[]→KeihoMskIdArrayBO
        }
        sb.append(", sguJisiSYMD = ");
        sb.append(sguJisiSYMD);
        sb.append(", sguJisiEYMD = ");
        sb.append(sguJisiEYMD);
        sb.append(", repeatNumSoti = ");
        sb.append(repeatSotiId);
        if (sotiId != null) {
            // IV-V1-2-1 変更開始　String[]→SotiIdArrayBO
            for (int i = 0; i < sotiId.getSotiId().size(); i++) {
                sb.append(", sotiId = ");
                sb.append(sotiId.getSotiId().get(i));
            }
            // IV-V1-2-1 変更終了　String[]→SotiIdArrayBO
        }
        return sb.toString();
    }

}

/*
 * $Log$
 */
