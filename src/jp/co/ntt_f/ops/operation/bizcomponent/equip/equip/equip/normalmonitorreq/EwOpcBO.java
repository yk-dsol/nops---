package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.normalmonitorreq;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 東西OPC状態テーブル検索・結果保持クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 中谷 崇浩
 */
public final class EwOpcBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EwOpcBO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 東西OPC識別CDです。
     */
    private int opcSbtCd = NullValueConstants.INT_NULL;

    /**
     * 激甚状態です。
     */
    private int gekijinFlg = NullValueConstants.INT_NULL;

    /**
     * 装置IDです。
     */
    private String sotiId;

    /**
     * 東西OPC識別に該当データがなかったかどうかを判定します。
     */
    private boolean ewOpcNoRecord;


    /**
     * 監視装置Enに該当データがなかったかどうかを判定します。
     */
    private boolean sotiNoRecord;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public EwOpcBO() {
    }

    /**
     * <p>[概 要] 東西OPC識別CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 東西OPC識別CD
     */
    public int getOpcSbtCd() {
        return opcSbtCd;
    }

    /**
     * <p>[概 要] 激甚状態を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 激甚状態
     */
    public int getGekijinFlg() {
       return gekijinFlg;
    }

    /**
     * <p>[概 要] 装置ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 装置ＩＤ
     */
    public String getSotiId() {
       return sotiId;
    }

    /**
     * <p>[概 要] 東西OPC識別CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOpcSbtCd 東西OPC識別CD
     */
    public void setOpcSbtCd(int newOpcSbtCd) {
        opcSbtCd = newOpcSbtCd;
    }

    /**
     * <p>[概 要] 激甚状態を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGekijinFlg 激甚状態
     */
    public void setGekijinFlg(int newGekijinFlg) {
        gekijinFlg = newGekijinFlg;
    }

    /**
     * <p>[概 要] 装置ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotiId 装置ＩＤ
     */
    public void setSotiId(String newSotiId) {
        sotiId = newSotiId;
    }

    /**
     * <p>[概 要] 東西OPC識別に該当データがなかったかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 東西OPC識別に該当データがなかったかどうか
     */
    public boolean isEwOpcNoRecord() {
        return ewOpcNoRecord;
    }

    /**
     * <p>[概 要] 東西OPC識別に該当データがなかったかどうかを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEwOpcNoRecord 東西OPC識別に該当データがなかったかどうか
     */
    public void setEwOpcNoRecord(boolean newEwOpcNoRecord) {
        this.ewOpcNoRecord = newEwOpcNoRecord;
    }

    /**
     * <p>[概 要] 監視装置Enに該当データがなかったかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置Enに該当データがなかったかどうか
     */
    public boolean isSotiNoRecord() {
        return sotiNoRecord;
    }

    /**
     * <p>[概 要] 監視装置Enに該当データがなかったかどうかを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotiNoRecord 監視装置Enに該当データがなかったかどうか
     */
    public void setSotiNoRecord(boolean newSotiNoRecord) {
        this.sotiNoRecord = newSotiNoRecord;
    }
    /**
     * <p>[概 要] 保持情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 保持情報
     */
    public String toString() {

        StringBuffer sb = new StringBuffer(128);

        sb.append("opcSbtCd = ");
        sb.append(opcSbtCd);
        sb.append(", gekijinFlg = ");
        sb.append(gekijinFlg);
        sb.append(", sotiId = ");
        sb.append(sotiId);
        sb.append(", ewOpcNoRecord = ");
        sb.append(ewOpcNoRecord);
        sb.append(", sotiNoRecord = ");
        sb.append(sotiNoRecord);

        return sb.toString();
    }
}

/*
 * $Log: EwOpcBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
