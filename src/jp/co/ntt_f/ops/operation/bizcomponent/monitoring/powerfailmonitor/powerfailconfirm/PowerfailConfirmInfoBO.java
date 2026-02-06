package jp.co.ntt_f.ops.operation.bizcomponent.monitoring.powerfailmonitor.powerfailconfirm;

import java.sql.Timestamp;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 警報確認へ挿入する情報を保持するクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/01/18 v2_2-18 新規</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/01/18 松宮 亜希 初版
 */
public final class PowerfailConfirmInfoBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: PowerfailConfirmInfoBO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 警報確認ＩＤです。
     */
    private long kakuninId = NullValueConstants.LONG_NULL;

    /**
     * 警報ＩＤです。
     */
    private long keihoId = NullValueConstants.LONG_NULL;

    /**
     * 警報確認日時です。
     */
    private Timestamp kakuninMdt = null;

    /**
     * 確認者所属会社名称です。
     */
    private String kakuCompNm = null;

    /**
     * 確認者所属部署名称です。
     */
    private String kakuBumnNm = null;

    /**
     * 警報確認者名です。
     */
    private String kakuninNm = null;

    /**
     * 端末管理ＩＤです。
     */
    private String termId = null;

    /**
     * ユーザ区分コードです。
     */
    private int userKbnCd = NullValueConstants.INT_NULL;

    /**
     * ＩＰアドレスです。
     */
    private String ipAddress = null;

    /**
     * レコード更新者です。
     */
    private String recUpdateId = null;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public PowerfailConfirmInfoBO() {
        super();
    }

    /**
     * <p>[概 要] 警報確認ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKakuninId 警報確認ＩＤ
     */
    public void setKakuninId(long newKakuninId) {
        kakuninId = newKakuninId;
    }

    /**
     * <p>[概 要] 警報確認ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報確認ＩＤ
     */
    public long getKakuninId() {
        return kakuninId;
    }

    /**
     * <p>[概 要] 警報ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihoId 警報ＩＤ
     */
    public void setKeihoId(long newKeihoId) {
        keihoId = newKeihoId;
    }

    /**
     * <p>[概 要] 警報ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報ＩＤ
     */
    public long getKeihoId() {
        return keihoId;
    }

    /**
     * <p>[概 要] 警報確認日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKakuninMdt 警報確認日時
     */
    public void setKakuninMdt(Timestamp newKakuninMdt) {
        kakuninMdt = newKakuninMdt;
    }

    /**
     * <p>[概 要] 警報確認日時を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報確認日時
     */
    public Timestamp getKakuninMdt() {
        return kakuninMdt;
    }

    /**
     * <p>[概 要] 確認者所属会社名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKakuCompNm 確認者所属会社名称
     */
    public void setKakuCompNm(String newKakuCompNm) {
        kakuCompNm = newKakuCompNm;
    }

    /**
     * <p>[概 要] 確認者所属会社名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 確認者所属会社名称
     */
    public String getKakuCompNm() {
        return kakuCompNm;
    }

    /**
     * <p>[概 要] 確認者所属部署名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKakuBumnNm 確認者所属部署名称
     */
    public void setKakuBumnNm(String newKakuBumnNm) {
        kakuBumnNm = newKakuBumnNm;
    }

    /**
     * <p>[概 要] 確認者所属部署名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 確認者所属部署名称
     */
    public String getKakuBumnNm() {
        return kakuBumnNm;
    }

    /**
     * <p>[概 要] 警報確認者名を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKakuninNm 警報確認者名
     */
    public void setKakuninNm(String newKakuninNm) {
        kakuninNm = newKakuninNm;
    }

    /**
     * <p>[概 要] 警報確認者名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報確認者名
     */
    public String getKakuninNm() {
        return kakuninNm;
    }

    /**
     * <p>[概 要] 端末管理ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTermId 端末管理ＩＤ
     */
    public void setTermId(String newTermId) {
        termId = newTermId;
    }

    /**
     * <p>[概 要] 端末管理ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 端末管理ＩＤ
     */
    public String getTermId() {
        return termId;
    }

    /**
     * <p>[概 要] ユーザ区分コードを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserKbnCd ユーザ区分コード
     */
    public void setUserKbnCd(int newUserKbnCd) {
        userKbnCd = newUserKbnCd;
    }

    /**
     * <p>[概 要] ユーザ区分コードを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ユーザ区分コード
     */
    public int getUserKbnCd() {
        return userKbnCd;
    }

    /**
     * <p>[概 要] ＩＰアドレスを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newIpAddress ＩＰアドレス
     */
    public void setIpAddress(String newIpAddress) {
        ipAddress = newIpAddress;
    }

    /**
     * <p>[概 要] ＩＰアドレスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ＩＰアドレス
     */
    public String getIpAddress() {
        return ipAddress;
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
     * <p>[概 要] レコード更新者を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return レコード更新者
     */
    public String getRecUpdateId() {
        return recUpdateId;
    }

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {
        StringBuffer sb = new StringBuffer();

        // 警報確認ＩＤ
        sb.append("kakuninId = ");
        sb.append(kakuninId);
        // 警報ＩＤ
        sb.append(", keihoId = ");
        sb.append(keihoId);
        // 警報確認日時
        sb.append(", kakuninMdt = ");
        sb.append(kakuninMdt);
        // 確認者所属会社名称
        sb.append(", kakuCompNm = ");
        sb.append(kakuCompNm);
        // 確認者所属部署名称
        sb.append(", kakuBumnNm = ");
        sb.append(kakuBumnNm);
        // 警報確認者名
        sb.append(", kakuninNm = ");
        sb.append(kakuninNm);
        // 端末管理ＩＤ
        sb.append(", termId = ");
        sb.append(termId);
        // ユーザ区分コード
        sb.append(", userKbnCd = ");
        sb.append(userKbnCd);
        // ＩＰアドレス
        sb.append(", ipAddress = ");
        sb.append(ipAddress);
        // レコード更新者
        sb.append(", recUpdateId = ");
        sb.append(recUpdateId);

        return sb.toString();
    }

}

/*
 * $Log: PowerfailConfirmInfoBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */