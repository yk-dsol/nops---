package jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.datareflect;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] サーバ管理情報ビジネスオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/12/25 広瀬 直之 初版
 */
final class ServerMgrInfoGetBO  implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ServerMgrInfoGetBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * データ作成要求管理IDです。
     */
    private long dataSakuseiId = NullValueConstants.LONG_NULL;

    /**
     * サーバ管理IDです。
     */
    private long servermId = NullValueConstants.LONG_NULL;

    /**
     * 代替サーバ管理IDです。
     */
    private long subId = NullValueConstants.LONG_NULL;

    /**
     * サーバ状態フラグです。
     */
    private int svrJotaiFlg = NullValueConstants.INT_NULL;

    /**
     * データ作成対象IDです。
     */
    private String dataSatblId = null;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public ServerMgrInfoGetBO() {
    }

    /**
     * <p>[概 要] データ作成要求管理IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return データ作成要求管理ID
     */
    public long getDataSakuseiId() {
        return dataSakuseiId;
    }

    /**
     * <p>[概 要] データ作成要求管理IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDataSakuseiId データ作成要求管理ID
     */
    public void setDataSakuseiId(long newDataSakuseiId) {
        dataSakuseiId = newDataSakuseiId;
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
     * <p>[概 要] 代替サーバ管理IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 代替サーバ管理ID
     */
    public long getSubId() {
        return subId;
    }

    /**
     * <p>[概 要] 代替サーバ管理IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSubId 代替サーバ管理ID
     */
    public void setSubId(long newSubId) {
        subId = newSubId;
    }

    /**
     * <p>[概 要] サーバ状態フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サーバ状態フラグ
     */
    public int getSvrJotaiFlg() {
        return svrJotaiFlg;
    }

    /**
     * <p>[概 要] サーバ状態フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSvrJotaiFlg サーバ状態フラグ
     */
    public void setSvrJotaiFlg(int newSvrJotaiFlg) {
        svrJotaiFlg = newSvrJotaiFlg;
    }

    /**
     * <p>[概 要] データ作成対象IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return データ作成対象ID
     */
    public String getDataSatblId() {
        return dataSatblId;
    }

    /**
     * <p>[概 要] データ作成対象IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDataSatblId データ作成対象ID
     */
    public void setDataSatblId(String newDataSatblId) {
        dataSatblId = newDataSatblId;
    }

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();
        sb.append("dataSakuseiId = ");
        sb.append(dataSakuseiId);
        sb.append(", servermId = ");
        sb.append(servermId);
        sb.append(", subId = ");
        sb.append(subId);
        sb.append(", svrJotaiFlg = ");
        sb.append(svrJotaiFlg);
        sb.append(", dataSatblId = ");
        sb.append(dataSatblId);

        return sb.toString();

    }
}

/*
 * $Log: ServerMgrInfoGetBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
