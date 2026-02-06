package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.opestatinfochg.unittotal;

import jp.co.ntt_f.ops.base.message.timer.AbstractTimeoutMessage;


/**
 * <p>[概 要] スケジュール登録要求電文です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/08/15 CWK2-0110 MA 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 山中 泉
 * @author 2006/08/15 野崎 啓史 CWK2-0110 MA 故障対応
 */
public final class UnitTotalStartReqBO extends AbstractTimeoutMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: UnitTotalStartReqBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * IPアドレスです。
     */
    private String ipAddress;

// CWK2-0110MA 追加開始
    /**
     * ユニット集計起動開始時刻です。
     */
    private int unitStartTime;
// CWK2-0110MA 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public UnitTotalStartReqBO() {
    }

    /**
     * <p>[概 要] IPアドレスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return IPアドレス
     */
    public String getIpAddress() {
        return ipAddress;
    }

    /**
     * <p>[概 要] IPアドレスを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newIpAddress IPアドレス
     */
    public void setIpAddress(String newIpAddress) {
        ipAddress = newIpAddress;
    }

    /**
     * <p>[概 要] ユニット集計起動開始時刻を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0110 MA 対応により追加。</p>
     * @return unitStartTime ユニット集計起動開始時刻
     */
    public int getUnitStartTime() {
        return unitStartTime;
    }

    /**
     * <p>[概 要] ユニット集計起動開始時刻を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0110 MA 対応により追加。</p>
     * @param newUnitStartTime ユニット集計起動開始時刻
     */
    public void setUnitStartTime(int newUnitStartTime) {
        unitStartTime = newUnitStartTime;
    }

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列表現
     */
    public String toString() {
        StringBuffer sb = new StringBuffer();
        sb.append(super.toString());
        sb.append(", ipAddress = ");
        sb.append(ipAddress);
        // CWK2-0110MA 追加開始
        sb.append(", unitStartTime = ");
        sb.append(unitStartTime);
        // CWK2-0110MA 追加終了
        return sb.toString();
    }
}
/*
 * $Log: UnitTotalStartReqBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
