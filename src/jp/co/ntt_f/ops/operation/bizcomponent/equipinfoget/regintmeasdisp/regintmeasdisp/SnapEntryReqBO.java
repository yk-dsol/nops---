package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.regintmeasdisp.regintmeasdisp;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] スナップ登録条件格納クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 藤本 薫
 */
final class SnapEntryReqBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SnapEntryReqBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ビルIDです。
     */
    private String billId;

    /**
     * スナップグループ管理IDです。
     */
    private long snapGid = NullValueConstants.LONG_NULL;

    /**
     * 定間隔計測スナップIDです。
     */
    private long teikanSnapId = NullValueConstants.LONG_NULL;

    /**
     * 個人ユーザIDです。
     */
    private String kojinUserId;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SnapEntryReqBO() {
    }

    /**
     * <p>[概 要] ビルIDを返します。</p>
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
        billId = newBillId;
    }

    /**
     * <p>[概 要] スナップグループ管理IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return スナップグループ管理ID
     */
    public long getSnapGid() {
        return snapGid;
    }

    /**
     * <p>[概 要] スナップグループ管理IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSnapGid スナップグループ管理ID
     */
    public void setSnapGid(long newSnapGid) {
        snapGid = newSnapGid;
    }

    /**
     * <p>[概 要] 定間隔計測スナップIDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 定間隔計測スナップID
     */
    public long getTeikanSnapId() {
        return teikanSnapId;
    }

    /**
     * <p>[概 要] 定間隔計測スナップIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTeikanSnapId 定間隔計測スナップID
     */
    public void setTeikanSnapId(long newTeikanSnapId) {
        teikanSnapId = newTeikanSnapId;
    }

    /**
     * <p>[概 要] 個人ユーザIDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 個人ユーザID
     */
    public String getKojinUserId() {
        return kojinUserId;
    }

    /**
     * <p>[概 要] 個人ユーザIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKojinUserId 個人ユーザID
     */
    public void setKojinUserId(String newKojinUserId) {
        kojinUserId = newKojinUserId;
    }

    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();
        sb.append("billId = ");
        sb.append(billId);
        sb.append(", snapGid = ");
        sb.append(snapGid);
        sb.append(", teikanSnapId = ");
        sb.append(teikanSnapId);
        sb.append(", kojinUserId = ");
        sb.append(kojinUserId);

        return sb.toString();

    }

}

/*
 * $Log: SnapEntryReqBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
