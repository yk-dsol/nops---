package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.opestatinfochg.common;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 指定した時間以降に復旧した警報を検索する条件を格納するクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/11/20 v3_1-52 新規。</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 野崎 啓史 初版
 */
final class RestKeihorSelectBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RestKeihorSelectBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 監視装置IDです。
     */
    private String sotiId = null;

    /**
     * 地気端子種別CDです。
     */
    private int tikiTansiSbtCd = NullValueConstants.INT_NULL;

    /**
     * 時計情報です。
     */
    private String time = null;

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public RestKeihorSelectBO() {
    }

    /**
     * <p>[概 要] 監視装置IDを返します。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置ID
     */
    public String getSotiId() {
        return sotiId;
    }

    /**
     * <p>[概 要] 監視装置IDを設定します。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotiId 監視装置ID
     */
    public void setSotiId(String newSotiId) {
        sotiId = newSotiId;
    }

    /**
     * <p>[概 要] 地気端子種別CDを返します。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 地気端子種別CD
     */
    public int getTikiTansiSbtCd() {
        return tikiTansiSbtCd;
    }

    /**
     * <p>[概 要] 地気端子種別CDを設定します。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTikiTansiSbtCd 地気端子種別CD
     */
    public void setTikiTansiSbtCd(int newTikiTansiSbtCd) {
        tikiTansiSbtCd = newTikiTansiSbtCd;
    }

    /**
     * <p>[概 要] 時計情報を返します。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 時計情報
     */
    public String getTime() {
        return time;
    }

    /**
     * <p>[概 要] 時計情報を設定します。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTime 時計情報
     */
    public void setTime(String newTime) {
        time = newTime;
    }

    /**
     * <p>[概 要] このオブジェクトの文字列表現を返します。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列表現
     */
    public String toString() {
        StringBuffer sb = new StringBuffer();
        sb.append("sotiId = ");
        sb.append(sotiId);
        sb.append(", tikiTansiSbtCd = ");
        sb.append(tikiTansiSbtCd);
        sb.append(", time = ");
        sb.append(time);
        return sb.toString();
    }
}

/*
 * $Log: RestKeihorSelectBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
