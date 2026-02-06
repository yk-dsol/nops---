package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.monitorreq;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;
import jp.co.ntt_f.ops.common.bizcomponent.data.AbstractDataSakuseiBO;
import jp.co.ntt_f.ops.common.bizcomponent.data.DataSakuseiBO;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import java.util.Date;

/**
 * <p>[概 要] 計測のビジネスオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 前田 淳子
 */
public final class EsMacroKeihoBO extends AbstractDataSakuseiBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EsMacroKeihoBO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * マクロ警報IDです。
     */
    private String macroKeihoId;

    /**
     * ビルIDです。
     */
    private String billId;

    /**
     * 監視装置IDです。
     */
    private String sotiId;

    /**
     * 警報内容CDです。
     */
    private int keihouCd = NullValueConstants.INT_NULL;

    /**
     * 警報種別CDです。
     */
    private int keihousbtCd = NullValueConstants.INT_NULL;

    /**
     * 対応分類CDです。
     */
    private int taioubunruiCd = NullValueConstants.INT_NULL;

    /**
     * 停電マスクフラグです。
     */
    private int tidenmskFlg = NullValueConstants.INT_NULL;

    /**
     * 警報マスクフラグです。
     */
    private int keihoMskFlg = NullValueConstants.INT_NULL;

    /**
     * 自動配信対象フラグです。
     */
    private int autoDelivFlg = NullValueConstants.INT_NULL;

    /**
     * 自動対応管理フラグです。
     */
    private int autoTaioFlg = NullValueConstants.INT_NULL;

    /**
     * データ作成日時です。
     */
    private Date dataTimestanp;

    /**
     * レコード更新日時です。
     */
    private Date recTimestamp;

    /**
     * レコード更新者です。
     */
    private String recUpdateId;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param dataSakuseiBo データ作成BO
     */
    public EsMacroKeihoBO(DataSakuseiBO dataSakuseiBo) {
        super(dataSakuseiBo);
    }

    /**
     * <p>[概 要] マクロ警報IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return マクロ警報ID
     */
    public String getMacroKeihoId() {
        return macroKeihoId;
    }

    /**
     * <p>[概 要] マクロ警報IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMacroKeihoId マクロ警報ID
     */
    public void setMacroKeihoId(String newMacroKeihoId) {
        macroKeihoId = newMacroKeihoId;
    }

    /**
     * <p>[概 要] ビルIDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルID
     */
    public String getBillId() {
        return billId;
    }

    /**
     * <p>[概 要] ビルIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillId ビルID
     */
    public void setBillId(String newBillId) {
        billId = newBillId;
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
     * <p>[概 要] 警報内容CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報内容CD
     */
    public int getKeihouCd() {
        return keihouCd;
    }

    /**
     * <p>[概 要] 警報内容CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihouCd 警報内容CD
     */
    public void setKeihouCd(int newKeihouCd) {
        keihouCd = newKeihouCd;
    }

    /**
     * <p>[概 要] 警報種別CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報種別CD
     */
    public int getKeihousbtCd() {
        return keihousbtCd;
    }

    /**
     * <p>[概 要] 警報種別CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihousbtCd 警報種別CD
     */
    public void setKeihousbtCd(int newKeihousbtCd) {
        keihousbtCd = newKeihousbtCd;
    }

    /**
     * <p>[概 要] 対応分類CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応分類CD
     */
    public int getTaioubunruiCd() {
        return taioubunruiCd;
    }

    /**
     * <p>[概 要] 対応分類CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaioubunruiCd 対応分類CD
     */
    public void setTaioubunruiCd(int newTaioubunruiCd) {
        taioubunruiCd = newTaioubunruiCd;
    }

    /**
     * <p>[概 要] 停電マスクフラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 停電マスクフラグ
     */
    public int getTidenmskFlg() {
        return tidenmskFlg;
    }

    /**
     * <p>[概 要] 停電マスクフラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTidenmskFlg 停電マスクフラグ
     */
    public void setTidenmskFlg(int newTidenmskFlg) {
        tidenmskFlg = newTidenmskFlg;
    }

    /**
     * <p>[概 要] 警報マスクフラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報マスクフラグ
     */
    public int getKeihoMskFlg() {
        return keihoMskFlg;
    }

    /**
     * <p>[概 要] 警報マスクフラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihoMskFlg 警報マスクフラグ
     */
    public void setKeihoMskFlg(int newKeihoMskFlg) {
        keihoMskFlg = newKeihoMskFlg;
    }

    /**
     * <p>[概 要] 自動配信対象フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 自動配信対象フラグ
     */
    public int getAutoDelivFlg() {
        return autoDelivFlg;
    }

    /**
     * <p>[概 要] 自動配信対象フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAutoDelivFlg 自動配信対象フラグ
     */
    public void setAutoDelivFlg(int newAutoDelivFlg) {
        autoDelivFlg = newAutoDelivFlg;
    }

    /**
     * <p>[概 要] 自動対応管理フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 自動対応管理フラグ
     */
    public int getAutoTaioFlg() {
        return autoTaioFlg;
    }

    /**
     * <p>[概 要] 自動対応管理フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAutoTaioFlg 自動対応管理フラグ
     */
    public void setAutoTaioFlg(int newAutoTaioFlg) {
        autoTaioFlg = newAutoTaioFlg;
    }

    /**
     * <p>[概 要] データ作成日時を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return データ作成日時
     */
    public Date getDataTimestanp() {
        return dataTimestanp;
    }

    /**
     * <p>[概 要] データ作成日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDataTimestanp データ作成日時
     */
    public void setDataTimestanp(Date newDataTimestanp) {
        dataTimestanp = newDataTimestanp;
    }

    /**
     * <p>[概 要] レコード更新日時を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return レコード更新日時
     */
    public Date getRecTimestamp() {
        return recTimestamp;
    }

    /**
     * <p>[概 要] レコード更新日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRecTimestamp レコード更新日時
     */
    public void setRecTimestamp(Date newRecTimestamp) {
        recTimestamp = newRecTimestamp;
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
     * <p>[概 要] レコード更新者を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRecUpdateId レコード更新者
     */
    public void setRecUpdateId(String newRecUpdateId) {
        recUpdateId = newRecUpdateId;
    }

    /**
     * <p>[概 要] 保持情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 保持情報
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();
        sb.append("macroKeihoId = ");
        sb.append(macroKeihoId);
        sb.append(", billId = ");
        sb.append(billId);
        sb.append(", sotiId = ");
        sb.append(sotiId);
        sb.append(", keihouCd = ");
        sb.append(keihouCd);
        sb.append(", keihousbtCd = ");
        sb.append(keihousbtCd);
        sb.append(", taioubunruiCd = ");
        sb.append(taioubunruiCd);
        sb.append(", tidenmskFlg = ");
        sb.append(tidenmskFlg);
        sb.append(", keihoMskFlg = ");
        sb.append(keihoMskFlg);
        sb.append(", autoDelivFlg = ");
        sb.append(autoDelivFlg);
        sb.append(", autoTaioFlg = ");
        sb.append(autoTaioFlg);
        sb.append(", dataTimestanp = ");
        sb.append(dataTimestanp);
        sb.append(", recTimestamp = ");
        sb.append(recTimestamp);
        sb.append(", recUpdateId = ");
        sb.append(recUpdateId);

        return sb.toString();
    }

}

/*
 * $Log: EsMacroKeihoBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
