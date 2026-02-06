package jp.co.ntt_f.ops.operation.bizcomponent.datareflect.monitoringcomm.monitoringcomm;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 監視サーバＩＰ情報です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/05/17 CWK2-0258SI4 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 前田 淳子
 * @author 2006/05/17 西田 淳 CWK2-0258SI4 バグ修正
 */
public final class MonitoringServerIpBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MonitoringServerIpBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ＩＰアドレスです。
     */
// CWK2-0258 SI4 修正行
//    private String connectIpAddress;
    private String connectIpAddress = null;

    /**
     * サーバ状態フラグです。
     */
    private int connectSvrJotaiFlg = NullValueConstants.INT_NULL;

    /**
     * 代替ＩＰアドレスです。
     */
    private String trblIpAddress;

    /**
     * 代替サーバ状態フラグです。
     */
    private int trblSvrJotaiFlg = NullValueConstants.INT_NULL;

    /**
     * データ作成要求ＩＤです。
     */
// CWK2-0258 SI4 追加行
    private long dataSaId = NullValueConstants.LONG_NULL;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public MonitoringServerIpBO() {
    }

    /**
     * <p>[概 要] ＩＰアドレスを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ＩＰアドレス
     */
    public String getConnectIpAddress() {
        return connectIpAddress;
    }

    /**
     * <p>[概 要] ＩＰアドレスを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newConnectIpAddress ＩＰアドレス
     */
    public void setConnectIpAddress(String newConnectIpAddress) {
        this.connectIpAddress = newConnectIpAddress;
    }

    /**
     * <p>[概 要] サーバ状態フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サーバ状態フラグ
     */
    public int getConnectSvrJotaiFlg() {
        return connectSvrJotaiFlg;
    }

    /**
     * <p>[概 要] サーバ状態フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newConnectSvrJotaiFlg サーバ状態フラグ
     */
    public void setConnectSvrJotaiFlg(int newConnectSvrJotaiFlg) {
        this.connectSvrJotaiFlg = newConnectSvrJotaiFlg;
    }

    /**
     * <p>[概 要] 代替ＩＰアドレスを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 代替ＩＰアドレス
     */
    public String getTrblIpAddress() {
        return trblIpAddress;
    }

    /**
     * <p>[概 要] 代替ＩＰアドレスを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTrblIpAddress 代替ＩＰアドレス
     */
    public void setTrblIpAddress(String newTrblIpAddress) {
        this.trblIpAddress = newTrblIpAddress;
    }

    /**
     * <p>[概 要] 代替サーバ状態フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 代替サーバ状態フラグ
     */
    public int getTrblSvrJotaiFlg() {
        return trblSvrJotaiFlg;
    }

    /**
     * <p>[概 要] 代替サーバ状態フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTrblSvrJotaiFlg 代替サーバ状態フラグ
     */
    public void setTrblSvrJotaiFlg(int newTrblSvrJotaiFlg) {
        this.trblSvrJotaiFlg = newTrblSvrJotaiFlg;
    }

    /**
     * <p>[概 要] データ作成要求ＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0258SI4対応により追加。</p>
     * @return データ作成要求ＩＤ
     */
    public long getDataSaId() {
        return dataSaId;
    }

    /**
     * <p>[概 要] データ作成要求ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0258SI4対応により追加。</p>
     * @param newDataSaId データ作成要求ＩＤ
     */
    public void setDataSaId(long newDataSaId) {
        dataSaId = newDataSaId;
    }

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {

        StringBuffer sb = new StringBuffer("");

        sb.append("connectIpAddress = ");
        sb.append(connectIpAddress);
        sb.append(", connectSvrJotaiFlg = ");
        sb.append(connectSvrJotaiFlg);
        sb.append(", trblIpAddress = ");
        sb.append(trblIpAddress);
        sb.append(", trblSvrJotaiFlg = ");
        sb.append(trblSvrJotaiFlg);
// CWK2-0258 SI4 追加開始
        sb.append(", dataSaId = ");
        sb.append(dataSaId);
// CWK2-0258 SI4 追加終了

        return sb.toString();
    }

}

/*
 * $Log: MonitoringServerIpBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
