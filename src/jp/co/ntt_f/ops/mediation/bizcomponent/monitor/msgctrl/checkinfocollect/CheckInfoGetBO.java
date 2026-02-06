package jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.checkinfocollect;

import java.sql.Timestamp;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 診断情報取得情報格納クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry1.3.7</p>
 * <p>[履 歴] 2006/5/26 CWK2-0306 SI4 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 藤本 薫
 * @author 2006/5/26 野崎 啓史 CWK2-0306 SI4 バグ修正
 */
final class CheckInfoGetBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CheckInfoGetBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * センタ接続装置IDです。
     */
    private String centerDivId;

    /**
     * 情報転送装置IDです。
     */
    private String xferId;

    /**
     * 情報転送装置ユニットIDです。
     */
    private String xferunitId;

    /**
     * 監視装置IDです。
     */
    private String sotiId;

    /**
     * 遠隔試験管理IDです。
     */
    private long ensknId = NullValueConstants.LONG_NULL;

    /**
     * 診断グループ識別です。
     */
    private String shindanG;

    /**
     * 識別フラグです。
     */
    private int sikibetuFlg = NullValueConstants.INT_NULL;

    /**
     * 時計情報です。
     */
    private Timestamp time;

    // CWK2-0306SI4 追加開始
    /**
     * 装置番号です。
     */
    private String souchiNo;

    /**
     * 子監視装置IDです。
     */
    private String koSotiId;

    /**
     * 子監視装置履歴IDです。
     */
    private long koSotiRid = NullValueConstants.LONG_NULL;

    /**
     * DT/DIフラグです。
     */
    private int dtDiFlg = NullValueConstants.INT_NULL;
    // CWK2-0306SI4 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public CheckInfoGetBO() {
    }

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

    /**
     * <p>[概 要] 情報転送装置IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 情報転送装置ID
     */
    public String getXferId() {
        return xferId;
    }

    /**
     * <p>[概 要] 情報転送装置IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newXferId 情報転送装置ID
     */
    public void setXferId(String newXferId) {
        xferId = newXferId;
    }

    /**
     * <p>[概 要] 情報転送装置ユニットIDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 情報転送装置ユニットID
     */
    public String getXferunitId() {
        return xferunitId;
    }

    /**
     * <p>[概 要] 情報転送装置ユニットIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newXferunitId 情報転送装置ユニットID
     */
    public void setXferunitId(String newXferunitId) {
        xferunitId = newXferunitId;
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
     * <p>[概 要] 遠隔試験管理IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 遠隔試験管理ID
     */
    public long getEnsknId() {
        return ensknId;
    }

    /**
     * <p>[概 要] 遠隔試験管理IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEnsknId 遠隔試験管理ID
     */
    public void setEnsknId(long newEnsknId) {
        ensknId = newEnsknId;
    }

    /**
     * <p>[概 要] 診断グループ識別を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 診断グループ識別
     */
    public String getShindanG() {
        return shindanG;
    }

    /**
     * <p>[概 要] 診断グループ識別を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newShindanG 診断グループ識別
     */
    public void setShindanG(String newShindanG) {
        shindanG = newShindanG;
    }

    /**
     * <p>[概 要] 識別フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 識別フラグ
     */
    public int getSikibetuFlg() {
        return sikibetuFlg;
    }

    /**
     * <p>[概 要] 識別フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSikibetuFlg 識別フラグ
     */
    public void setSikibetuFlg(int newSikibetuFlg) {
        sikibetuFlg = newSikibetuFlg;
    }

    /**
     * <p>[概 要] 時計情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 時計情報
     */
    public Timestamp getTime() {
        return time;
    }

    /**
     * <p>[概 要] 時計情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTime 時計情報
     */
    public void setTime(Timestamp newTime) {
        time = newTime;
    }

    /**
     * <p>[概 要] 子監視装置IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0306SI4 対応により追加。</p>
     * @return 子監視装置ID
     */
    public String getKoSotiId() {
        return koSotiId;
    }

    /**
     * <p>[概 要] 子監視装置IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0306SI4 対応により追加。</p>
     * @param newKoSotiId 子監視装置ID
     */
    public void setKoSotiId(String newKoSotiId) {
        koSotiId = newKoSotiId;
    }

    /**
     * <p>[概 要] 子監視装置履歴IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0306SI4 対応により追加。</p>
     * @return 子監視装置履歴ID
     */
    public long getKoSotiRid() {
        return koSotiRid;
    }

    /**
     * <p>[概 要] 子監視装置履歴IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0306SI4 対応により追加。</p>
     * @param newKoSotiRid 子監視装置履歴ID
     */
    public void setKoSotiRid(long newKoSotiRid) {
        koSotiRid = newKoSotiRid;
    }

    /**
     * <p>[概 要] 装置番号を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0306SI4 対応により追加。</p>
     * @return 装置番号
     */
    public String getSouchiNo() {
        return souchiNo;
    }

    /**
     * <p>[概 要] 装置番号を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0306SI4 対応により追加。</p>
     * @param newSouchiNo 装置番号
     */
    public void setSouchiNo(String newSouchiNo) {
        souchiNo = newSouchiNo;
    }

    /**
     * <p>[概 要] ＤＴ／ＤＩフラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0306SI4 対応により追加。</p>
     * @return DT/DIフラグ
     */
    public int getDtDiFlg() {
        return dtDiFlg;
    }

    /**
     * <p>[概 要] ＤＴ／ＤＩフラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0306SI4 対応により追加。</p>
     * @param newDtDiFlg DT/DIフラグ 装置番号
     */
    public void setDtDiFlg(int newDtDiFlg) {
        dtDiFlg = newDtDiFlg;
    }


    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append("centerDivId = ");
        sb.append(centerDivId);
        sb.append(", xferId = ");
        sb.append(xferId);
        sb.append(", xferunitId = ");
        sb.append(xferunitId);
        sb.append(", sotiId = ");
        sb.append(sotiId);
        sb.append(", ensknId = ");
        sb.append(ensknId);
        sb.append(", shindanG = ");
        sb.append(shindanG);
        sb.append(", sikibetuFlg = ");
        sb.append(sikibetuFlg);
        sb.append(", time = ");
        sb.append(time);
        // CWK2-0306SI4 追加開始
        sb.append(", souchiNo = ");
        sb.append(souchiNo);
        sb.append(", koSotiId = ");
        sb.append(koSotiId);
        sb.append(", koSotiRid = ");
        sb.append(koSotiRid);
        sb.append(", dtDiFlg = ");
        sb.append(dtDiFlg);
        // CWK2-0306SI4 追加終了

        return sb.toString();

    }
}

/*
 * $Log: CheckInfoGetBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
