package jp.co.ntt_f.ops.snmp.bizcomponent.bline.monitoring.msgctrl.backupreinforeq;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 簡易ＲＥ対象装置検索用のビジネスオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 兼子 英明
 */
public class BackupRETargetEquipSrchBO implements IBusinessObject {
    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BackupRETargetEquipSrchBO.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * IPアドレスです。
     */
    private String ipAddress;

    /**
     * 簡易REIDです。
     */
    private String kannireId;

    /**
     * <p>[概 要] IPアドレスを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return IPアドレス
     */
    public String getIpAddress() {
        return ipAddress;
    }

    /**
     * <p>[概 要] IPアドレスを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newIpAddress IPアドレス
     */
    public void setIpAddress(String newIpAddress) {
        ipAddress = newIpAddress;
    }

    /**
     * <p>[概 要] 簡易REIDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 簡易REID
     */
    public String getKannireId() {
        return kannireId;
    }

    /**
     * <p>[概 要] 簡易REIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKannireId 簡易REID
     */
    public void setKannireId(String newKannireId) {
        kannireId = newKannireId;
    }

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();
        sb.append("BackupRETargetEquipSrchBO = [");
        sb.append("ipAddress = ");
        sb.append(ipAddress);
        sb.append(", kannireId = ");
        sb.append(kannireId);
        sb.append("]");

        return sb.toString();

    }
}

/*
 * $Log: BackupRETargetEquipSrchBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
