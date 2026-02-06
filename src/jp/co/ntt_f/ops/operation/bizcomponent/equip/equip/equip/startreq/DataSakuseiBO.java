package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.startreq;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] データ作成要求管理情報格納クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 松村 康右
 * @author 2006/07/03 広瀬 直之 CWK2-0237PT2
 */
public final class DataSakuseiBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: DataSakuseiBO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    // CWK2-0237PT2 追加開始
    /**
     * データ作成要求管理IDです。
     */
    private long dataSakuseiId = NullValueConstants.LONG_NULL;
    // CWK2-0237PT2 追加終了

    /**
     * データ作成要求ＩＤです。
     */
    private long dataSaId = NullValueConstants.LONG_NULL;

    /**
     * データ作成要求者ＩＤです。
     */
    private String dataYoukyuId;

    /**
     * データ作成スキーマ名です。
     */
    private String dataSaNm;

    /**
     * 東西ＯＰＣ識別ＣＤです。
     */
    private int opssbtCd = NullValueConstants.INT_NULL;

    /**
     * データ作成識別ＣＤです。
     */
    private int dataSasbtCd = NullValueConstants.INT_NULL;

    /**
     * データ作成対象ＩＤです。
     */
    private String dataSatblId;

    /**
     * データ作成フラグです。
     */
    private int dataSaFlg = NullValueConstants.INT_NULL;

    /**
     * データ反映処理状態です。
     */
    private int dataSaSts = NullValueConstants.INT_NULL;

    /**
     * ユーザーIDです。
     */
    private String userId;

    /**
     * 業務規制状態です。
     */
    private int gyoKiseiSts = NullValueConstants.INT_NULL;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public DataSakuseiBO() {
    }

    // CWK2-0237PT2 追加開始
    /**
     * <p>[概 要] データ作成要求管理IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return データ作成要求管理ID
     */
    public long getDataSakuseiId() {
        return dataSakuseiId;
    }

    /**
     * <p>[概 要] データ作成要求管理IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDataSakuseiId データ作成要求管理ID
     */
    public void setDataSakuseiId(long newDataSakuseiId) {
        dataSakuseiId = newDataSakuseiId;
    }
    // CWK2-0237PT2 追加終了

    /**
     * <p>[概 要] データ作成要求ＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return dataSaId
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
     * <p>[概 要] データ作成要求者ＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return dataYoukyuId
     */
    public String getDataYoukyuId() {
        return dataYoukyuId;
    }

    /**
     * <p>[概 要] データ作成要求者ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDataYoukyuId データ作成要求者ＩＤ
     */
    public void setDataYoukyuId(String newDataYoukyuId) {
        this.dataYoukyuId = newDataYoukyuId;
    }

    /**
     * <p>[概 要] データ作成スキーマ名を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return dataSaNm
     */
    public String getDataSaNm() {
        return dataSaNm;
    }

    /**
     * <p>[概 要] データ作成スキーマ名を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDataSaNm データ作成スキーマ名
     */
    public void setDataSaNm(String newDataSaNm) {
        this.dataSaNm = newDataSaNm;
    }

    /**
     * <p>[概 要] 東西ＯＰＣ識別ＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return opssbtCd
     */
    public int getOpssbtCd() {
        return opssbtCd;
    }

    /**
     * <p>[概 要] 東西ＯＰＣ識別ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOpssbtCd 東西ＯＰＣ識別ＣＤ
     */
    public void setOpssbtCd(int newOpssbtCd) {
        this.opssbtCd = newOpssbtCd;
    }

    /**
     * <p>[概 要] データ作成識別ＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return dataSasbtCd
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
     * @return dataSatblId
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
     * <p>[概 要] データ作成フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return dataSaFlg
     */
    public int getDataSaFlg() {
        return dataSaFlg;
    }

    /**
     * <p>[概 要] データ作成フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDataSaFlg データ作成フラグ
     */
    public void setDataSaFlg(int newDataSaFlg) {
        this.dataSaFlg = newDataSaFlg;
    }

    /**
     * <p>[概 要] データ反映処理状態を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return dataSaFlg
     */
    public int getDataSaSts() {
        return dataSaSts;
    }

    /**
     * <p>[概 要] データ反映処理状態を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDataSaSts データ反映処理状態
     */
    public void setDataSaSts(int newDataSaSts) {
        this.dataSaSts = newDataSaSts;
    }

    /**
     * <p>[概 要] ユーザーＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ユーザーＩＤ
     */
    public String getUserId() {
        return userId;
    }

    /**
     * <p>[概 要] ユーザーＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザーＩＤ
     */
    public void setUserId(String newUserId) {
        this.userId = newUserId;
    }

    /**
     * <p>[概 要] 業務規制状態を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return gyoKiseiSts
     */
    public int getGyoKiseiSts() {
        return gyoKiseiSts;
    }

    /**
     * <p>[概 要] 業務規制状態を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGyoKiseiSts 業務規制状態
     */
    public void setGyoKiseiSts(int newGyoKiseiSts) {
        this.gyoKiseiSts = newGyoKiseiSts;
    }

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {
        StringBuffer sb = new StringBuffer();
        // CWK2-0237PT2 修正開始
        sb.append("dataSakuseiId = ").append(dataSakuseiId);
        sb.append(", dataSaId = ").append(dataSaId);
        //sb.append("dataSaId = ").append(dataSaId);
        // CWK2-0237PT2 修正開始
        sb.append(", dataYoukyuId = ").append(dataYoukyuId);
        sb.append(", dataSaNm = ").append(dataSaNm);
        sb.append(", opssbtCd = ").append(opssbtCd);
        sb.append(", dataSasbtCd = ").append(dataSasbtCd);
        sb.append(", dataSatblId = ").append(dataSatblId);
        sb.append(", dataSaFlg = ").append(dataSaFlg);
        sb.append(", dataSaSts = ").append(dataSaSts);
        sb.append(", userId = ").append(userId);
        sb.append(", gyoKiseiSts = ").append(gyoKiseiSts);
        return sb.toString();
    }
}

/*
 * $Log: DataSakuseiBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
