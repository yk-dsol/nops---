package jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.fixtimemeasinfo;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 定時計測要求管理登録格納クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/3/8 CWK2-0305PT 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 広瀬 直之
 * @author 2006/3/8 藤本 薫 CWK2-0305PT バグ修正
 */
final class FixtimeMeasReqContRegiBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: FixtimeMeasReqContRegiBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 定時計測要求管理IDです。
     */
    private long teijiReqId = NullValueConstants.LONG_NULL;

    /**
     * 定時計測要求IDです。
     */
    private long teijiYoukyuId = NullValueConstants.LONG_NULL;

    /**
     * 状態種別フラグです。
     */
    private int jyotaisbtFlg = NullValueConstants.INT_NULL;

    /**
     * 定時計測スケジュールIDです。
     */
    private long teijiScheId = NullValueConstants.LONG_NULL;

    // CWK2-0305PT 追加開始
    /**
     * センタ接続装置IDです。
     */
    private String centerDivId = null;
    // CWK2-0305PT 追加終了

    /**
     * レコード更新者です。
     */
    private String recUpdateId;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public FixtimeMeasReqContRegiBO() {
        super();
    }

    /**
     * <p>[概 要] 定時計測要求管理IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 定時計測要求管理ID
     */
    public long getTeijiReqId() {
        return teijiReqId;
    }

    /**
     * <p>[概 要] 定時計測要求管理IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTeijiReqId 定時計測要求管理ID
     */
    public void setTeijiReqId(long newTeijiReqId) {
        teijiReqId = newTeijiReqId;
    }

    /**
     * <p>[概 要] 定時計測要求IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 定時計測要求ID
     */
    public long getTeijiYoukyuId() {
        return teijiYoukyuId;
    }

    /**
     * <p>[概 要] 定時計測要求IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTeijiYoukyuId 定時計測要求ID
     */
    public void setTeijiYoukyuId(long newTeijiYoukyuId) {
        teijiYoukyuId = newTeijiYoukyuId;
    }

    /**
     * <p>[概 要] 状態種別フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 状態種別フラグ
     */
    public int getJyotaisbtFlg() {
        return jyotaisbtFlg;
    }

    /**
     * <p>[概 要] 状態種別フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newJyotaisbtFlg 状態種別フラグ
     */
    public void setJyotaisbtFlg(int newJyotaisbtFlg) {
        jyotaisbtFlg = newJyotaisbtFlg;
    }

    /**
     * <p>[概 要] 定時計測スケジュールIDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 定時計測スケジュールID
     */
    public long getTeijiScheId() {
        return teijiScheId;
    }

    /**
     * <p>[概 要] 定時計測スケジュールIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTeijiScheId 定時計測スケジュールID
     */
    public void setTeijiScheId(long newTeijiScheId) {
        teijiScheId = newTeijiScheId;
    }

    // CWK2-0305PT 追加開始
    /**
     * <p>[概 要] センタ接続装置IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return センタ接続装置ID
     */
    public String getCenterDivId() {
        return centerDivId;
    }

    /**
     * <p>[概 要] センタ接続装置IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCenterDivId センタ接続装置ID
     */
    public void setCenterDivId(String newCenterDivId) {
        centerDivId = newCenterDivId;
    }
    // CWK2-0305PT 追加終了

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
     * <p>[概 要] レコード更新者を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRecUpdateId レコード更新者
     */
    public void setRecUpdateId(String newRecUpdateId) {
        recUpdateId = newRecUpdateId;
    }

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();
        sb.append("teijiReqId = ");
        sb.append(teijiReqId);
        sb.append(", teijiYoukyuId = ");
        sb.append(teijiYoukyuId);
        sb.append(", jyotaisbtFlg = ");
        sb.append(jyotaisbtFlg);
        sb.append(", teijiScheId = ");
        sb.append(teijiScheId);
        // CWK2-0305PT 追加開始
        sb.append(", centerDivId = ");
        sb.append(centerDivId);
        // CWK2-0305PT 追加終了
        sb.append(", recUpdateId = ");
        sb.append(recUpdateId);

        return sb.toString();

    }
}

/*
 * $Log: FixtimeMeasReqContRegiBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
