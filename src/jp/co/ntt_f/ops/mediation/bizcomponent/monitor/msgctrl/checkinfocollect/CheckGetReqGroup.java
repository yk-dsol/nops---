package jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.checkinfocollect;

import java.sql.Timestamp;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 診断取得依頼です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 藤本 薫
 */
final class CheckGetReqGroup implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CheckGetReqGroup.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * DT復旧/DI発生を示すDT/DIフラグです。
     */
    static final int DTDI_FLG_ON = 1;

    /**
     * DI発生のみを示すDT/DIフラグです。
     */
    static final int DTDI_FLG_OFF = 0;

    /**
     * 可を示す要求可否です。
     */
    static final int REQ_FLG_OK = 0;

    /**
     * 否を示す要求可否です。
     */
    static final int REQ_FLG_NG = 1;

    /**
     * 監視装置IDです。
     */
    private String sotiId;

    /**
     * DT/DIフラグです。
     */
    private int dtDiFlg = NullValueConstants.INT_NULL;

    /**
     * DI発生日時です。
     */
    private Timestamp diHasseiMdt;

    /**
     * 要求可否です。
     */
    private int reqFlg = NullValueConstants.INT_NULL;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public CheckGetReqGroup() {
    }

    /**
     * <p>[概 要] 監視装置IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置ID
     */
    public String getSotiId() {
        return sotiId;
    }

    /**
     * <p>[概 要] 監視装置IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotiId 監視装置ID
     */
    public void setSotiId(String newSotiId) {
        sotiId = newSotiId;
    }

    /**
     * <p>[概 要] DT/DIフラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return DT/DIフラグ
     */
    public int getDtDiFlg() {
        return dtDiFlg;
    }

    /**
     * <p>[概 要] DT/DIフラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDtDiFlg DT/DIフラグ
     */
    public void setDtDiFlg(int newDtDiFlg) {
        dtDiFlg = newDtDiFlg;
    }

    /**
     * <p>[概 要] DI発生日時を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return DI発生日時
     */
    public Timestamp getDiHasseiMdt() {
        return diHasseiMdt;
    }

    /**
     * <p>[概 要] DI発生日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDiHasseiMdt DI発生日時
     */
    public void setDiHasseiMdt(Timestamp newDiHasseiMdt) {
        diHasseiMdt = newDiHasseiMdt;
    }

    /**
     * <p>[概 要] 要求可否を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 要求可否
     */
    public int getReqFlg() {
        return reqFlg;
    }

    /**
     * <p>[概 要] 要求可否を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newReqFlg 要求可否
     */
    public void setReqFlg(int newReqFlg) {
        reqFlg = newReqFlg;
    }

    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append("sotiId = ");
        sb.append(sotiId);
        sb.append("dtDiFlg = ");
        sb.append(dtDiFlg);
        sb.append(", diHasseiMdt = ");
        sb.append(diHasseiMdt);
        sb.append(", reqFlg = ");
        sb.append(reqFlg);

        return sb.toString();

    }
}

/*
 * $Log: CheckGetReqGroup.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
