package jp.co.ntt_f.ops.operation.bizcomponent.datareflect.monitoringcomm.monitoringcomm;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] データ反映送信電文詳細情報です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 前田 淳子
 */
public final class DataRefrectDetailBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: DataRefrectDetailBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * データ作成要求管理ＩＤです。
     */
    private long dataSakuseiId = NullValueConstants.LONG_NULL;

    /**
     * データ作成要求ＩＤです。
     */
    private long dataSaId = NullValueConstants.LONG_NULL;

    /**
     * データ作成識別ＣＤです。
     */
    private int dataSasbtCd = NullValueConstants.INT_NULL;

    /**
     * データ作成対象ＩＤです。
     */
    private String dataSatblId;

    /**
     * 監視依頼日時です。
     */
    private String kansiIraiDt;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public DataRefrectDetailBO() {
    }

    /**
     * <p>[概 要] データ作成要求管理ＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return データ作成要求管理ＩＤ
     */
    public long getDataSakuseiId() {
        return dataSakuseiId;
    }

    /**
     * <p>[概 要] データ作成要求管理ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDataSakuseiId データ作成要求管理ＩＤ
     */
    public void setDataSakuseiId(long newDataSakuseiId) {
        this.dataSakuseiId = newDataSakuseiId;
    }

    /**
     * <p>[概 要] データ作成要求ＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return データ作成要求ＩＤ
     */
    public long getDataSaId() {
        return dataSaId;
    }

    /**
     * <p>[概 要] データ作成要求ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDataSaId データ作成要求ＩＤ
     */
    public void setDataSaId(long newDataSaId) {
        this.dataSaId = newDataSaId;
    }

    /**
     * <p>[概 要] データ作成識別ＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return データ作成識別ＣＤ
     */
    public int getDataSasbtCd() {
        return dataSasbtCd;
    }

    /**
     * <p>[概 要] データ作成識別ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDataSasbtCd データ作成識別ＣＤ
     */
    public void setDataSasbtCd(int newDataSasbtCd) {
        this.dataSasbtCd = newDataSasbtCd;
    }

    /**
     * <p>[概 要] データ作成対象ＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return データ作成対象ＩＤ
     */
    public String getDataSatblId() {
        return dataSatblId;
    }

    /**
     * <p>[概 要] データ作成対象ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDataSatblId データ作成対象ＩＤ
     */
    public void setDataSatblId(String newDataSatblId) {
        this.dataSatblId = newDataSatblId;
    }

    /**
     * <p>[概 要] 監視依頼日時を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視依頼日時
     */
    public String getKansiIraiDt() {
        return kansiIraiDt;
    }

    /**
     * <p>[概 要] 監視依頼日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKansiIraiDt 監視依頼日時
     */
    public void setKansiIraiDt(String newKansiIraiDt) {
        this.kansiIraiDt = newKansiIraiDt;
    }

    /**
     * <p>[概 要] 保持情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 保持情報
     */
    public String toString() {

        StringBuffer sb = new StringBuffer("");

        sb.append("dataSakuseiId = ");
        sb.append(dataSakuseiId);
        sb.append(", dataSaReqId = ");
        sb.append(dataSaId);
        sb.append(", dataSasbtCd = ");
        sb.append(dataSasbtCd);
        sb.append(", dataSatblId = ");
        sb.append(dataSatblId);
        sb.append(", kansiIraiDt = ");
        sb.append(kansiIraiDt);

        return sb.toString();
    }

}

/*
 * $Log: DataRefrectDetailBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
