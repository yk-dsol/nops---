/**
 * Generated from schema type t=AlarmMaskSetupReqBO@java:jp.co.ntt_f.ops.operation.soap.monitoring
 */
package jp.co.ntt_f.ops.operation.soap.monitoring;

/**
 * <p>[概 要] Soapの依頼電文抽象クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] wscldのAntタスクで自動生成後に修正。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>[履 歴] CWIII-0225 対応。</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision$</p>
 * @author 鈴木 貞祥
 * @author 2017/10/21 土屋 裕児 CWIII-0225 対応
 */
public class AlarmMaskSetupReqBO extends jp.co.ntt_f.ops.base.message.soap.AbstractSoapRequestMessage {
    
    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id$";

    private java.lang.String[] keihoMskId;

    public java.lang.String[] getKeihoMskId() {
        return this.keihoMskId;
    }

    public void setKeihoMskId(java.lang.String[] keihoMskId) {
        this.keihoMskId = keihoMskId;
    }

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

    private java.lang.String[] sotiId;

    public java.lang.String[] getSotiId() {
        return this.sotiId;
    }

    public void setSotiId(java.lang.String[] sotiId) {
        this.sotiId = sotiId;
    }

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
            for (int i = 0; i < getKeihoMskId().length; i++) {
                sb.append(", keihoMskId = ");
                sb.append(keihoMskId[i]);
            }
        }
        sb.append(", sguJisiSYMD = ");
        sb.append(sguJisiSYMD);
        sb.append(", sguJisiEYMD = ");
        sb.append(sguJisiEYMD);
        sb.append(", repeatNumSoti = ");
        sb.append(repeatSotiId);
        if (sotiId != null) {
            for (int i = 0; i < sotiId.length; i++) {
                sb.append(", sotiId = ");
                sb.append(sotiId[i]);
            }
        }
        return sb.toString();
    }

}

/*
 * $Log$
 */
