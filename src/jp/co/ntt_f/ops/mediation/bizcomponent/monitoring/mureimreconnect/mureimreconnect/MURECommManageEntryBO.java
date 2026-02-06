package jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.mureimreconnect.mureimreconnect;

// CWK2-0187 PT2 追加行
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] ＭＵＲＥ通信管理登録情報ビジネスオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <P>[履 歴] 2006/06/22 CWK2-0187 PT2 対応。
 * <p>Copyright(c) 2005, 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 榎本 只広
 * @author 2006/06/22 鈴木 加奈 CWK2-0187 PT2 故障対応
 */
final class MURECommManageEntryBO  implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MURECommManageEntryBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * センタ接続装置ＩＤです。
     */
    private String centerDivId;

    /**
     * ＩＰアドレス（接続中通信サーバ）です。
     */
    private String ipAddress;

    // CWK2-0187 PT2 追加開始
    /**
     * ＩＰアドレス（プライマリ通信サーバ）です。
     */
    private String primIpAdress;

    /**
     * ＩＰアドレス（セカンダリ通信サーバ）です。
     */
    private String scndIpAdress;

    /**
     * 通信サーバ状態フラグ（プライマリ通信サーバ）です。
     */
    private int primTusinFlg = NullValueConstants.INT_NULL;

    /**
     * 通信サーバ状態フラグ（セカンダリ通信サーバ）です。
     */
    private int scndTusinFlg = NullValueConstants.INT_NULL;
    // CWK2-0187 PT2 追加終了

    /**
     * 通信サーバホスト名です。
     */
    private String tushinHostNm;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public MURECommManageEntryBO() {
    }

    /**
     * <p>[概 要]センタ接続装置ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return センタ接続装置ＩＤ。
     */
    public String getCenterDivId() {
        return centerDivId;
    }

    /**
     * <p>[概 要] ＩＰアドレス（接続中通信サーバ）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ＩＰアドレス。
     */
    public String getIpAddress() {
        return ipAddress;
    }

    /**
     * <p>[概 要] 通信サーバホスト名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 通信サーバホスト名。
     */
    public String getTushinHostNm() {
        return tushinHostNm;
    }

    // CWK2-0187 PT2 追加開始
    /**
     * <p>[概 要] ＩＰアドレス（プライマリ通信サーバ）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ＩＰアドレス（プライマリ通信サーバ）
     */
    public String getPrimIpAdress() {
        return primIpAdress;
    }

    /**
     * <p>[概 要] ＩＰアドレス（セカンダリ通信サーバ）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ＩＰアドレス（セカンダリ通信サーバ）
     */
    public String getScndIpAdress() {
        return scndIpAdress;
    }

    /**
     * <p>[概 要] 通信サーバ状態フラグ（プライマリ通信サーバ）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newPrimTusinFlg 通信サーバ状態フラグ（プライマリ通信サーバ）
     */
    public void setPrimTusinFlg(int newPrimTusinFlg) {
        primTusinFlg = newPrimTusinFlg;
    }

    /**
     * <p>[概 要] 通信サーバ状態フラグ（セカンダリ通信サーバ）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newScndTusinFlg 通信サーバ状態フラグ（セカンダリ通信サーバ）
     */
    public void setScndTusinFlg(int newScndTusinFlg) {
        scndTusinFlg = newScndTusinFlg;
    }
    // CWK2-0187 PT2 追加終了

    /**
     * <p>[概 要]センタ接続装置ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCenterDivId センタ接続装置ＩＤ
     */
    public void setCenterDivId(String newCenterDivId) {
        centerDivId = newCenterDivId;
    }

    /**
     * <p>[概 要] ＩＰアドレス（接続中通信サーバ）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newIpAddress ＩＰアドレス。
     */
    public void setIpAddress(String newIpAddress) {
        ipAddress = newIpAddress;
    }

    /**
     * <p>[概 要] 通信サーバホスト名を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTushinHostNm 通信サーバホスト名。
     */
    public void setTushinHostNm(String newTushinHostNm) {
        tushinHostNm = newTushinHostNm;
    }

    // CWK2-0187 PT2 追加開始
    /**
     * <p>[概 要] ＩＰアドレス（プライマリ通信サーバ）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newPrimIpAdress ＩＰアドレス（プライマリ通信サーバ）
     */
    public void setPrimIpAdress(String newPrimIpAdress) {
        primIpAdress = newPrimIpAdress;
    }

    /**
     * <p>[概 要] ＩＰアドレス（セカンダリ通信サーバ）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newScndIpAdress ＩＰアドレス（セカンダリ通信サーバ）
     */
    public void setScndIpAdress(String newScndIpAdress) {
        scndIpAdress = newScndIpAdress;
    }

    /**
     * <p>[概 要] 通信サーバ状態フラグ（プライマリ通信サーバ）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 通信サーバ状態フラグ（プライマリ通信サーバ）
     */
    public int getPrimTusinFlg() {
        return primTusinFlg;
    }

    /**
     * <p>[概 要] 通信サーバ状態フラグ（セカンダリ通信サーバ）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 通信サーバ状態フラグ（セカンダリ通信サーバ）
     */
    public int getScndTusinFlg() {
        return scndTusinFlg;
    }
    // CWK2-0187 PT2 追加終了

    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append("centerDivId = [");
        sb.append(centerDivId);
        sb.append("]");
        sb.append("ipAddress = [");
        sb.append(ipAddress);
        sb.append("]");
        sb.append("tushinHostNm = [");
        sb.append(tushinHostNm);
        sb.append("]");
        // CWK2-0187 PT2 追加開始
        sb.append("primIpAdress = [");
        sb.append(primIpAdress);
        sb.append("]");
        sb.append("scndIpAdress = [");
        sb.append(scndIpAdress);
        sb.append("]");
        sb.append("primTusinFlg = [");
        sb.append(primTusinFlg);
        sb.append("]");
        sb.append("scndTusinFlg = [");
        sb.append(scndTusinFlg);
        sb.append("]");
        // CWK2-0187 PT2 追加終了

        return new String(sb);

    }

}

/*
 * $Log: MURECommManageEntryBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
