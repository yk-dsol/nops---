package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.alarmanalyze.powerfaillatestinfoentry;

import java.sql.Timestamp;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] スナップグループ管理登録情報のビジネスオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 榎本 只広
 */
final class SnapGEntryBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SnapGEntryBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * スナップグループ管理ＩＤです。
     */
    private long snapGid;

    /**
     * ビルＩＤです。
     */
    private String billId;

    /**
     * 組織アカウント名称です。
     */
    private String strNm;

    /**
     * ユーザ名称です。
     */
    private String userNm;

    /**
     * 記録日時です。
     */
    private Timestamp kirokuMdt;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SnapGEntryBO() {
        super();
    }

    /**
     * <p>[概 要] スナップグループ管理ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return スナップグループ管理ＩＤ
     */
    public long getSnapGid() {
        return snapGid;
    }

    /**
     * <p>[概 要] スナップグループ管理ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSnapGid スナップグループ管理ＩＤ
     */
    public void setSnapGid(long newSnapGid) {
        this.snapGid = newSnapGid;
    }

    /**
     * <p>[概 要] ビルＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルＩＤ
     */
    public String getBillId() {
        return billId;
    }

    /**
     * <p>[概 要] ビルＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillId ビルＩＤ
     */
    public void setBillId(String newBillId) {
        this.billId = newBillId;
    }

    /**
     * <p>[概 要] 組織アカウント名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 組織アカウント名称
     */
    public String getStrNm() {
        return strNm;
    }

    /**
     * <p>[概 要] 組織アカウント名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newStrNm 組織アカウント名称
     */
    public void setStrNm(String newStrNm) {
        this.strNm = newStrNm;
    }

    /**
     * <p>[概 要] ユーザ名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ユーザ名称
     */
    public String getUserNm() {
        return userNm;
    }

    /**
     * <p>[概 要] ユーザ名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserNm ユーザ名称
     */
    public void setUserNm(String newUserNm) {
        this.userNm = newUserNm;
    }

    /**
     * <p>[概 要] 記録日時を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 記録日時
     */
    public Timestamp getKirokuMdt() {
        return kirokuMdt;
    }

    /**
     * <p>[概 要] 記録日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKirokuMdt 記録日時
     */
    public void setKirokuMdt(Timestamp newKirokuMdt) {
        this.kirokuMdt = newKirokuMdt;
    }

    /**
     * <p>[概 要] 保持情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 保持情報
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append("snapGid = ");
        sb.append(snapGid);
        sb.append(", billId = ");
        sb.append(billId);
        sb.append(", strNm = ");
        sb.append(strNm);
        sb.append(", userNm = ");
        sb.append(userNm);
        sb.append(", kirokuMdt = ");
        sb.append(kirokuMdt);

        return sb.toString();
    }

}

/*
 * $Log: SnapGEntryBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
