package jp.co.ntt_f.ops.snmp.bizcomponent.bline.monitoring.msgctrl.backupreinfocollect;

import java.util.Date;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 状態変化判定情報を保有します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 兼子 英明
 */
public final class StatChgJudgeProcBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: StatChgJudgeProcBO.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * このオブジェクトをコンテキストやマップに格納する際のキーです。
     */
    public static final String BINDING_KEY = "STATCHGJUDGE_INFO";

    /**
     * 簡易REIDです。
     */
    private String kannireId;

    /**
     * OIDです。
     */
    private String oid;

    /**
     * 取得内容です。
     */
    private String oidvalue;

    /**
     * 取得時間です。
     */
    private Date oidDt;

    /**
     * 発生/復旧区分です。
     */
    private int haFuKbn = NullValueConstants.INT_NULL;

    /**
     * 発生日時です。
     */
    private Date hatuDt;

    /**
     * PDUタイプです。
     */
    private String pduType;

    /**
     * <p>[概 要] 簡易REIDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 簡易REID
     */
    public String getKannireId() {
        return kannireId;
    }

    /**
     * <p>[概 要] 簡易REIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKannireId 簡易REID
     */
    public void setKannireId(String newKannireId) {
        kannireId = newKannireId;
    }

    /**
     * <p>[概 要] OIDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return OID
     */
    public String getOid() {
        return oid;
    }

    /**
     * <p>[概 要] OIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOid OID
     */
    public void setOid(String newOid) {
        oid = newOid;
    }

    /**
     * <p>[概 要] 取得内容を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 取得内容
     */
    public String getOidvalue() {
        return oidvalue;
    }

    /**
     * <p>[概 要] 取得内容を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOidvalue 取得内容
     */
    public void setOidvalue(String newOidvalue) {
        oidvalue = newOidvalue;
    }

    /**
     * <p>[概 要] 取得時間を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 取得時間
     */
    public Date getOidDt() {
        return oidDt;
    }

    /**
     * <p>[概 要] 取得時間を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOidDt 取得時間
     */
    public void setOidDt(Date newOidDt) {
        oidDt = newOidDt;
    }

    /**
     * <p>[概 要] 発生/復旧区分を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発生/復旧区分
     */
    public int getHaFuKbn() {
        return haFuKbn;
    }

    /**
     * <p>[概 要] 発生/復旧区分を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newHaFuKbn 発生/復旧区分
     */
    public void setHaFuKbn(int newHaFuKbn) {
        haFuKbn = newHaFuKbn;
    }

    /**
     * <p>[概 要] 発生日時を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発生日時
     */
    public Date getHatuDt() {
        return hatuDt;
    }

    /**
     * <p>[概 要] 発生日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newHatuDt 発生日時
     */
    public void setHatuDt(Date newHatuDt) {
        hatuDt = newHatuDt;
    }

    /**
     * <p>[概 要] PDUタイプを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return PDUタイプ
     */
    public String getPduType() {
        return pduType;
    }

    /**
     * <p>[概 要] PDUタイプをセットします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newPduType PDUタイプ
     */
    public void setPduType(String newPduType) {
        pduType = newPduType;
    }

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();
        sb.append("SystemAlarmTestManageBO = [");
        sb.append("kannireId = ");
        sb.append(kannireId);
        sb.append(", oid = ");
        sb.append(oid);
        sb.append(", oidvalue = ");
        sb.append(oidvalue);
        sb.append(", oidDt = ");
        sb.append(oidDt);
        sb.append(", haFuKbn = ");
        sb.append(haFuKbn);
        sb.append(", hatuDt = ");
        sb.append(hatuDt);
        sb.append(", pduType = ");
        sb.append(pduType);
        sb.append("]");

        return sb.toString();
    }

}

/*
 * $Log: StatChgJudgeProcBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
