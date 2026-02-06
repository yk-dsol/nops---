package jp.co.ntt_f.ops.message.cs.monitoring.confirmalarm.confirmalarmdetail;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.message.cs.common.IAlarmDetailBO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 警報確認情報の格納クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1</p>
 * <p>Copyright(c) 2021 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision$</p>
 * @author 陳 ろ
 */
public class ConfirmAlarmNoticeDetailBO implements IAlarmDetailBO,IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id$";

    /**
     * 発生警報ID
     */
    private long genId = NullValueConstants.LONG_NULL;

    /**
     * (発生または復旧)警報IDです。
     */
    private long alarmID = NullValueConstants.LONG_NULL;

    /**
     * 発生･復旧フラグです。
     */
    private int genRestFlg = NullValueConstants.INT_NULL;

    /**
     * 警報種別名称です。
     */
    private String alarmKindNM;

    /**
     * 監視装置IDです。
     */
    private String sotiId;

    /**
     * 発行者ブロック支店CDです。
     */
    private int sitenCd = NullValueConstants.INT_NULL;


    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public ConfirmAlarmNoticeDetailBO() {
        super();
    }

    /**
     * <p>[概 要] 発生警報IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発生警報ID
     */
    public long getGenId() {
        return genId;
    }

    /**
     * <p>[概 要] 発生警報IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGenId 発生警報ID
     */
    public void setGenId(long newGenId) {
        genId = newGenId;
    }

    /**
     * <p>[概 要] (発生または復旧)警報IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return (発生または復旧)警報ID
     */
    public long getAlarmID() {
        return alarmID;
    }

    /**
     * <p>[概 要] (発生または復旧)警報IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAlarmID (発生または復旧)警報ID
     */
    public void setAlarmID(long newAlarmID) {
        alarmID = newAlarmID;
    }


    /**
     * <p>[概 要] 発生・復旧フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return : GenRestFlg 発生・復旧フラグ
     */
    public int getGenRestFlg() {
        return genRestFlg;
    }

    /**
     * <p>[概 要] 発生・復旧フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 発生："1"、復旧："0"。</p>
     * @param newGenRestFlg 発生・復旧フラグ
     */
    public void setGenRestFlg(int newGenRestFlg) {
        genRestFlg = newGenRestFlg;
    }

    /**
     * <p>[概 要] 警報種別名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報種別名称
     */
    public String getAlarmKindNM() {
        return alarmKindNM;
    }

    /**
     * <p>[概 要] 警報種別名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAlarmKindNM 警報種別名称
     */
    public void setAlarmKindNM(String newAlarmKindNM) {
        alarmKindNM = newAlarmKindNM;
    }

    /**
     * <p>[概 要] 監視装置IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotiId  監視装置ID
     */
    public void setSotiId(String newSotiId) {
        sotiId = newSotiId;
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
     * <p>[概 要] 発行者ブロック支店CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発行者ブロック支店CD
     */
    public int getSitenCd() {
        return sitenCd;
    }

    /**
     * <p>[概 要] 発行者ブロック支店CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSitenCd 発行者ブロック支店CD
     */
    public void setSitenCd(int newSitenCd) {
        sitenCd = newSitenCd;
    }

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {
        StringBuffer sb = new StringBuffer();

        sb.append("genId = ");
        sb.append(genId);
        sb.append(", alarmID = ");
        sb.append(alarmID);
        sb.append(", genRestFlg = ");
        sb.append(genRestFlg);
        sb.append(", alarmKindNM = ");
        sb.append(alarmKindNM);
        sb.append(", sotiId = ");
        sb.append(sotiId);
        sb.append(", sitenCd = ");
        sb.append(sitenCd);

        return sb.toString();
    }

    /**
     * <p>[概 要] 警報情報のディープコピーを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報情報
     */
    public Object clone() {

        ConfirmAlarmNoticeDetailBO detail = new ConfirmAlarmNoticeDetailBO();

        detail.setGenId(this.genId);
        detail.setAlarmID(this.alarmID);
        detail.setGenRestFlg(this.genRestFlg);
        detail.setAlarmKindNM(this.alarmKindNM);
        detail.setSotiId(this.sotiId);
        detail.setSitenCd(this.sitenCd);

        return (detail);
    }
}

/*
 * $Log$
 */