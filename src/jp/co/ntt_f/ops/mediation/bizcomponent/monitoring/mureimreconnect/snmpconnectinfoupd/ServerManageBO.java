package jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.mureimreconnect.snmpconnectinfoupd;

//CWK2-0043S後 追加行
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] サーバ管理情報ビジネスオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/12/25 CWK2-0043S後 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 榎本 只広
 * @author 2006/12/25 広瀬 直之 CWK2-0043S後
 */
final class ServerManageBO  implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ServerManageBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * サーバ管理ＩＤです。
     */
    private long servermId;

    // CWK2-0043S後 追加開始
    /**
     * 代替サーバ管理IDです。
     */
    private long subId = NullValueConstants.LONG_NULL;

    /**
     * サーバ状態フラグです。
     */
    private int svrJotaiFlg = NullValueConstants.INT_NULL;
    // CWK2-0043S後 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public ServerManageBO() {
    }

    /**
     * <p>[概 要] サーバ管理ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サーバ管理ＩＤ
     */
    public long getServermId() {
        return servermId;
    }

    /**
     * <p>[概 要] サーバ管理ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newServermId サーバ管理ＩＤ
     */
    public void setServermId(long newServermId) {
        servermId = newServermId;
    }

    // CWK2-0043S後 追加開始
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
    // CWK2-0043S後 追加終了

    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        // CWK2-0043S後 修正開始
        //sb.append("servermId = [");
        //sb.append(servermId);
        //sb.append("]");
        sb.append("servermId = ");
        sb.append(servermId);
        sb.append(", subId = ");
        sb.append(subId);
        sb.append(", svrJotaiFlg = ");
        sb.append(svrJotaiFlg);
        // CWK2-0043S後 修正終了

        return new String(sb);

    }

}

/*
 * $Log: ServerManageBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
