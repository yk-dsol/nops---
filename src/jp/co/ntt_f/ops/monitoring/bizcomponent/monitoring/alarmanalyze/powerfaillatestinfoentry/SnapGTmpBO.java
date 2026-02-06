package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.alarmanalyze.powerfaillatestinfoentry;

import java.sql.Timestamp;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] スナップグループ管理一時記憶情報のビジネスオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 榎本 只広
 */
final class SnapGTmpBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SnapGTmpBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * スナップグループ管理ＩＤです。
     */
    private long snapGid;

    /**
     * 記録日時です。
     */
    private Timestamp kirokuMdt;

    /**
     * 削除対象フラグです。
     */
    private int delTaishoFlg;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SnapGTmpBO() {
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
     * <p>[概 要] 削除対象フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 削除対象フラグ
     */
    public int getDelTaishoFlg() {
        return delTaishoFlg;
    }

    /**
     * <p>[概 要] 削除対象フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDelTaishoFlg 削除対象フラグ
     */
    public void setDelTaishoFlg(int newDelTaishoFlg) {
        this.delTaishoFlg = newDelTaishoFlg;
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
        sb.append(", kirokuMdt = ");
        sb.append(kirokuMdt);
        sb.append(", delTaishoFlg = ");
        sb.append(delTaishoFlg);

        return sb.toString();
    }

}

/*
 * $Log: SnapGTmpBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
