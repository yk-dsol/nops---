package jp.co.ntt_f.ops.snmp.common.bizcomponent.monitoring.snmpconnect.snmptrap;

import java.sql.Timestamp;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 簡易ＲＥ収容情報検索のビジネスオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 兼子 英明
 */
public class BackupRECommServerManageBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BackupRECommServerManageBO.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 簡易RE・通信サーバ管理IDです。
     */
    private long kannireTusinId;

    /**
     * 簡易REIDです。
     */
    private String kannireId;

    /**
     * サーバ管理IDです。
     */
    private long servermId;

    /**
     * レコード更新日時です。
     */
    private Timestamp recTimestamp;

    /**
     * レコード更新者です。
     */
    private String recUpdateId;


    /**
     * <p>[概 要] 簡易RE・通信サーバ管理IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 簡易RE・通信サーバ管理ID
     */
    public long getkannireTusinId() {
        return kannireTusinId;
    }

    /**
     * <p>[概 要] 簡易RE・通信サーバ管理IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newkannireTusinId 簡易RE・通信サーバ管理ID
     */
    public void setkannireTusinId(long newkannireTusinId) {
        kannireTusinId = newkannireTusinId;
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
     * <p>[概 要] サーバ管理IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サーバ管理ID
     */
    public long getServermId() {
        return servermId;
    }

    /**
     * <p>[概 要] サーバ管理IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newServermId サーバ管理ID
     */
    public void setServermId(long newServermId) {
        servermId = newServermId;
    }

    /**
     * <p>[概 要] レコード更新日時を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return レコード更新日時
     */
    public Timestamp getRecTimestamp() {
        return recTimestamp;
    }

    /**
     * <p>[概 要] レコード更新日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRecTimestamp レコード更新日時
     */
    public void setRecTimestamp(Timestamp newRecTimestamp) {
        recTimestamp = newRecTimestamp;
    }

    /**
     * <p>[概 要] レコード更新者を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return レコード更新者
     */
    public String getRecUpdateId() {
        return recUpdateId;
    }

    /**
     * <p>[概 要] レコード更新者を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRecUpdateId レコード更新者
     */
    public void setRecUpdateId(String newRecUpdateId) {
        recUpdateId = newRecUpdateId;
    }

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();
        sb.append("backupRECommServerManageBO = [");
        sb.append("kannireTusinId = ");
        sb.append(kannireTusinId);
        sb.append(", kannireId = ");
        sb.append(kannireId);
        sb.append(", servermId = ");
        sb.append(servermId);
        sb.append(", recTimestamp = ");
        sb.append(recTimestamp);
        sb.append(", recUpdateId = ");
        sb.append(recUpdateId);
        sb.append("]");

        return sb.toString();

    }
}

/*
 * $Log: BackupRECommServerManageBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
