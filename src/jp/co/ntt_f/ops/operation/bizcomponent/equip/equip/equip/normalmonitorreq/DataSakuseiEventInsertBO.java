package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.normalmonitorreq;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] データ反映更新イベントテーブル格納電文です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 野藤 香織
 */
public class DataSakuseiEventInsertBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: DataSakuseiEventInsertBO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * データ作成要求管理ＩＤです。
     */
    private long dataSakuseiId = NullValueConstants.LONG_NULL;

    /**
     * データ作成要求ＩＤです。
     */
    private long dataSaRequestId = NullValueConstants.LONG_NULL;

    /**
     * 監視依頼ＩＤです。
     */
    private long kansiRequestId = NullValueConstants.LONG_NULL;

    /**
     * データ作成識別ＣＤです。
     */
    private int dataSikibetuCd = NullValueConstants.INT_NULL;

    /**
     * データ作成対象ＩＤです。
     */
    private String dataTaisyoId;

    /**
     * ビルＩＤです。
     */
    private String billId;

    /**
     * レコード更新者です。
     */
    private String recUpdateId;

    /**
     * ユーザーIDです。
     */
    private String userId;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public DataSakuseiEventInsertBO() {
    }

    /**
     * <p>[概 要] データ作成要求管理ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return データ作成要求管理ＩＤ
     */
    public long getDataSakuseiId() {
        return this.dataSakuseiId;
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
    public long getDataSaRequestId() {
        return this.dataSaRequestId;
    }

    /**
     * <p>[概 要] データ作成要求ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDataSaRequestId データ作成要求ＩＤ
     */
    public void setDataSaRequestId(long newDataSaRequestId) {
        this.dataSaRequestId = newDataSaRequestId;
    }

    /**
     * <p>[概 要] 監視依頼ＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視依頼ＩＤ
     */
    public long getKansiRequestId() {
        return this.kansiRequestId;
    }

    /**
     * <p>[概 要] 監視依頼ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKansiRequestId 監視依頼ＩＤ
     */
    public void setKansiRequestId(long newKansiRequestId) {
        this.kansiRequestId = newKansiRequestId;
    }

    /**
     * <p>[概 要] データ作成識別ＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return データ作成識別ＣＤ
     */
    public int getDataSikibetuCd() {
       return dataSikibetuCd;
    }

    /**
     * <p>[概 要] データ作成識別ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDatasikibetuCd データ作成識別ＣＤ
     */
    public void setDataSikibetuCd(int newDatasikibetuCd) {
        this.dataSikibetuCd = newDatasikibetuCd;
    }

    /**
     * <p>[概 要] データ作成対象ＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return データ作成対象ＩＤ
     */
    public String getDataTaisyoId() {
       return dataTaisyoId;
    }

    /**
     * <p>[概 要] データ作成対象ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDataTaisyoId データ作成対象ＩＤ
     */
    public void setDataTaisyoId(String newDataTaisyoId) {
        this.dataTaisyoId = newDataTaisyoId;
    }

    /**
     * <p>[概 要] ビルＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルＩＤ
     */
    public String getBillId() {
        return billId;
    }

    /**
     * <p>[概 要] ビルＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillId ビルＩＤ
     */
    public void setBillId(String newBillId) {
        this.billId = newBillId;
    }

    /**
     * <p>[概 要] レコード更新者を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return recUpdateId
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
       this.recUpdateId = newRecUpdateId;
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
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {
       StringBuffer sb = new StringBuffer();
       sb.append("dataSikibetuCD = ").append(dataSikibetuCd);
       sb.append(", dataTaisyoID = ").append(dataTaisyoId);
       sb.append(", billID = ").append(billId);
       sb.append(", userId = ").append(userId);
       return sb.toString();
    }
}

/*
 * $Log: DataSakuseiEventInsertBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
