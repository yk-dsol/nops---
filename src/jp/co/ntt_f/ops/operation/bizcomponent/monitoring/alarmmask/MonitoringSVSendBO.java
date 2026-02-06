package jp.co.ntt_f.ops.operation.bizcomponent.monitoring.alarmmask;

import java.sql.Timestamp;

import jp.co.ntt_f.ops.operation.soap.monitoring.AlarmMaskSetupReqBO;

/**
 * <p>[概 要] 監視ＳＶ送信処理情報クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鈴木 貞祥
 */
final class MonitoringSVSendBO extends AlarmMaskSetupReqBO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MonitoringSVSendBO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * コンテキストにマッピングする際のキーです
     */
    public static final String MESSAGE_KEY = "MonitoringSVSendBO";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public MonitoringSVSendBO() {
        super();
    }

    /**
     * IPアドレス（接続先監視サーバー）。
     */
    private String connectIpAddress;

    /**
     * ビルID。
     */
    private String billId;

    /**
     * 処理基準日時。
     */
    private Timestamp procBaseDt;

    /**
     * <p>[概 要] IPアドレス（接続先監視サーバー）を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return IPアドレス（接続先監視サーバー）
     */
    public String getConnectIpAddress() {
        return connectIpAddress;
    }

    /**
     * <p>[概 要] IPアドレス（接続先監視サーバー）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newConnectIpAddress IPアドレス（接続先監視サーバー）
     */
    public void setConnectIpAddress(String newConnectIpAddress) {
        this.connectIpAddress = newConnectIpAddress;
    }

    /**
     * <p>[概 要] ビルIDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルID
     */
    public String getBillId() {
        return billId;
    }

    /**
     * <p>[概 要] ビルIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillId ビルID
     */
    public void setBillId(String newBillId) {
        this.billId = newBillId;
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
        sb.append("connectIpAddress = ");
        sb.append(connectIpAddress);
        sb.append(", billId = ");
        sb.append(billId);
        sb.append(", procBaseDt = ");
        sb.append(procBaseDt);

        return sb.toString();
    }
}

/*
 * $Log: MonitoringSVSendBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
