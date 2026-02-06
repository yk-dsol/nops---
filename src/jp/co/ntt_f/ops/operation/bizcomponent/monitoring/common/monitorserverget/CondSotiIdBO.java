package jp.co.ntt_f.ops.operation.bizcomponent.monitoring.common.monitorserverget;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 監視ＳＶ検索情報クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, Oracle JDBC Driver 10.1.0</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鈴木 貞祥
 */
final class CondSotiIdBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CondSotiIdBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * コンテキストにマッピングする際のキーです
     */
    public static final String MESSAGE_KEY = "CondSotiIdBO";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public CondSotiIdBO() {
        super();
    }

    /**
     * IPアドレス（接続先監視サーバー）。
     */
    private String connectIpAddress;

    /**
     * サーバー状態フラグ（接続先監視サーバー）。
     */
    private int connectSvrJotaiFlg;

    /**
     * IPアドレス（代替用監視サーバー）。
     */
    private String trblIpAddress;

    /**
     * サーバー状態フラグ（代替用監視サーバー）。
     */
    private int trblSvrJotaiFlg;

    /**
     * ユーザID
     */
    private String userId;

    /**
     * 監視装置ID。
     */
    private String sotiId;

    /**
     * 情報転送装置ID。
     */
    private String xferId;

    /**
     * 設備Ｉ／Ｆ種別。
     */
    private int sotiIfCd;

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
     * <p>[概 要] サーバー状態フラグ（接続先監視サーバー）を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サーバー状態フラグ（接続先監視サーバー）
     */
    public int getConnectSvrJotaiFlg() {
        return connectSvrJotaiFlg;
    }

    /**
     * <p>[概 要] サーバー状態フラグ（接続先監視サーバー）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newConnectSvrJotaiFlg サーバー状態フラグ（接続先監視サーバー）
     */
    public void setConnectSvrJotaiFlg(int newConnectSvrJotaiFlg) {
        this.connectSvrJotaiFlg = newConnectSvrJotaiFlg;
    }

        /**
     * <p>[概 要] IPアドレス（代替用監視サーバー）を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return IPアドレス（代替用監視サーバー）
     */
    public String getTrblIpAddress() {
        return trblIpAddress;
    }

    /**
     * <p>[概 要] IPアドレス（代替用監視サーバー）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTrblIpAddress IPアドレス（代替用監視サーバー）
     */
    public void setTrblIpAddress(String newTrblIpAddress) {
        this.trblIpAddress = newTrblIpAddress;
    }

    /**
     * <p>[概 要] サーバー状態フラグ（代替用監視サーバー）を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サーバー状態フラグ（代替用監視サーバー）
     */
    public int getTrblSvrJotaiFlg() {
        return trblSvrJotaiFlg;
    }

    /**
     * <p>[概 要] サーバー状態フラグ（代替用監視サーバー）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTrblSvrJotaiFlg サーバー状態フラグ（代替用監視サーバー）
     */
    public void setTrblSvrJotaiFlg(int newTrblSvrJotaiFlg) {
        this.trblSvrJotaiFlg = newTrblSvrJotaiFlg;
    }

    /**
     * <p>[概 要] ユーザIDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ユーザID
     */
    public String getUserId() {
        return userId;
    }

    /**
     * <p>[概 要] ユーザIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public void setUserId(String newUserId) {
        this.userId = newUserId;
    }

    /**
     * <p>[概 要] 監視装置IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置ID
     */
    public String getSotiId() {
        return sotiId;
    }

    /**
     * <p>[概 要] 監視装置IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotiId 監視装置ID
     */
    public void setSotiId(String newSotiId) {
        this.sotiId = newSotiId;
    }

    /**
     * <p>[概 要] 情報転送装置IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 情報転送装置ID
     */
    public String getXferId() {
        return xferId;
    }

    /**
     * <p>[概 要] 情報転送装置IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newXferId 情報転送装置ID
     */
    public void setXferId(String newXferId) {
        this.xferId = newXferId;
    }

    /**
     * <p>[概 要] 設備Ｉ／Ｆ種別を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備Ｉ／Ｆ種別
     */
    public int getSotiIfCd() {
        return sotiIfCd;
    }

    /**
     * <p>[概 要] 設備Ｉ／Ｆ種別を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotiIfCd 設備Ｉ／Ｆ種別
     */
    public void setSotiIfCd(int newSotiIfCd) {
        this.sotiIfCd = newSotiIfCd;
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
        sb.append("connectSvrJotaiFlg = ");
        sb.append(connectSvrJotaiFlg);
        sb.append("trblIpAddress = ");
        sb.append(trblIpAddress);
        sb.append("trblSvrJotaiFlg = ");
        sb.append(trblSvrJotaiFlg);
        sb.append(", userId = ");
        sb.append(userId);
        sb.append(", sotiId = ");
        sb.append(sotiId);
        sb.append(", xferId = ");
        sb.append(xferId);
        sb.append(", sotiIfCd = ");
        sb.append(sotiIfCd);

        return sb.toString();
    }
}

/*
 * $Log: CondSotiIdBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
