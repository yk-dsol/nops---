package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.wkdel;

// CWK2-0150 MA 追加行
import java.sql.Timestamp;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] データ作成要求管理テーブル格納クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE6, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/09/15 CWK2-0150 MA 対応。
 *            2012/08/22 CWII-1532 SIバグ修正。
 *            2012/08/27 CWII-1552 SIバグ修正。</p>
 * <p>Copyright(c) 2005, 2012 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 胡 震鈺
 * @author 2006/09/15 鈴木 加奈 CWK2-0150 MA 故障対応
 * @author 2012/08/22 林 範そく CWII-1532 SIバグ修正
 * @author 2012/08/27 林 範そく CWII-1552 SIバグ修正
 */
public final class DataSakuseiBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: DataSakuseiBO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * データ作成要求ＩＤです。
     */
    // CWII-1532 SI 修正行
    //private int dataSaId = NullValueConstants.INT_NULL;
    private long dataSaId = NullValueConstants.LONG_NULL;

    /**
     * 監視依頼ＩＤです。
     */
    // CWII-1552 SI 修正行
    //private int kansiIraiId = NullValueConstants.INT_NULL;
    private long kansiIraiId = NullValueConstants.LONG_NULL;

    /**
     * ユーザーIDです。
     */
    private String userId;

    // CWK2-0150 MA 追加開始
    /**
     * 当処理日付です。
     */
    private Timestamp sysDate = null;

    /**
     * データ作成要求管理情報保存期間です。
     */
    private int preservPeriod = NullValueConstants.INT_NULL;
    // CWK2-0150 MA 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public DataSakuseiBO() {
    }

    /**
     * <p>[概 要] データ作成要求ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return データ作成要求ＩＤ
     */
    // CWII-1532 SI 修正行
    //public int getDataSaId() {
    public long getDataSaId() {
       return dataSaId;
    }

    /**
     * <p>[概 要] データ作成要求ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDataSaId データ作成要求ＩＤ
     */
    // CWII-1532 SI 修正行
    //public void setDataSaId(int newDataSaId) {
    public void setDataSaId(long newDataSaId) {
        this.dataSaId = newDataSaId;
    }

    /**
     * <p>[概 要] 監視依頼ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視依頼ＩＤ
     */
    // CWII-1552 SI 修正行
    //public int getKansiIraiId() {
    public long getKansiIraiId() {
       return kansiIraiId;
    }

    /**
     * <p>[概 要] 監視依頼ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKansiIraiId 監視依頼ＩＤ
     */
    // CWII-1552 SI 修正行
    //public void setKansiIraiId(int newKansiIraiId) {
    public void setKansiIraiId(long newKansiIraiId) {
        this.kansiIraiId = newKansiIraiId;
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

    // CWK2-0150 MA 追加開始
    /**
     * <p>[概 要] データ作成要求管理情報保存期間を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return データ作成要求管理情報保存期間
     */
    public int getPreservPeriod() {
        return preservPeriod;
    }

    /**
     * <p>[概 要] データ作成要求管理情報保存期間を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newPreservPeriod データ作成要求管理情報保存期間
     */
    public void setPreservPeriod(int newPreservPeriod) {
        this.preservPeriod = newPreservPeriod;
    }

    /**
     * <p>[概 要] システム日時を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return システム日時
     */
    public Timestamp getSysDate() {
        return sysDate;
    }

    /**
     * <p>[概 要] システム日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSysDate システム日時
     */
    public void setSysDate(Timestamp newSysDate) {
        this.sysDate = newSysDate;
    }
    // CWK2-0150 MA 追加終了

    /**
     * <p>[概 要] 保持情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 保持情報
     */
    public String toString() {
        StringBuffer sb = new StringBuffer("");

        sb.append("dataSaId = ");
        sb.append(dataSaId);
        sb.append(", kansiIraiId = ");
        sb.append(kansiIraiId);
        sb.append(", userId = ");
        sb.append(userId);
        // CWK2-0150 MA 追加開始
        sb.append(", preservPeriod = ");
        sb.append(preservPeriod);
        sb.append(", sysDate = ");
        sb.append(sysDate);
        // CWK2-0150 MA 追加終了
        return sb.toString();
    }

}

/*
 * $Log: DataSakuseiBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
