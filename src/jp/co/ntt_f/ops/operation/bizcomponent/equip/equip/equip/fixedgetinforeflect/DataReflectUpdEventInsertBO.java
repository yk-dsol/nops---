package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.fixedgetinforeflect;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] データ反映更新イベントテーブル格納電文です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/05/23 広瀬 直之 初版
 */
public class DataReflectUpdEventInsertBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: DataReflectUpdEventInsertBO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * BusinessComponentContextに設定する時のキー名です。
     */
    public static final String PARAM_KEY = "DATAREFLECTUPDEVENTINSERTBO_PARAM_KEY";

    /**
     * データ作成要求管理IDです。
     */
    private long dataSakuseiId = NullValueConstants.LONG_NULL;

    /**
     * データ作成要求IDです。
     */
    private long dataSaId = NullValueConstants.LONG_NULL;

    /**
     * 監視依頼IDです。
     */
    private long kansiIraiId = NullValueConstants.LONG_NULL;

    /**
     * データ作成識別CDです。
     */
    private int dataSasbtCd = NullValueConstants.INT_NULL;

    /**
     * データ作成対象IDです。
     */
    private String dataSatblId = null;

    /**
     * レコード更新者です。
     */
    private String recUpdateId = null;

    /**
     * ユーザーIDです。
     */
    private String userId = null;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public DataReflectUpdEventInsertBO() {
    }

    /**
     * <p>[概 要] データ作成要求管理IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return データ作成要求管理ID
     */
    public long getDataSakuseiId() {
        return this.dataSakuseiId;
    }

    /**
     * <p>[概 要] データ作成要求管理IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDataSakuseiId データ作成要求管理ID
     */
    public void setDataSakuseiId(long newDataSakuseiId) {
        this.dataSakuseiId = newDataSakuseiId;
    }

    /**
     * <p>[概 要] データ作成要求IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return データ作成要求ID
     */
    public long getDataSaId() {
        return this.dataSaId;
    }

    /**
     * <p>[概 要] データ作成要求IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDataSaId データ作成要求ID
     */
    public void setDataSaId(long newDataSaId) {
        this.dataSaId = newDataSaId;
    }

    /**
     * <p>[概 要] 監視依頼IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視依頼ID
     */
    public long getKansiIraiId() {
        return this.kansiIraiId;
    }

    /**
     * <p>[概 要] 監視依頼IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKansiIraiId 監視依頼ID
     */
    public void setKansiIraiId(long newKansiIraiId) {
        this.kansiIraiId = newKansiIraiId;
    }

    /**
     * <p>[概 要] データ作成識別CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return データ作成識別CD
     */
    public int getDataSasbtCd() {
        return dataSasbtCd;
    }

    /**
     * <p>[概 要] データ作成識別CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDataSasbtCd データ作成識別CD
     */
    public void setDataSasbtCd(int newDataSasbtCd) {
        this.dataSasbtCd = newDataSasbtCd;
    }

    /**
     * <p>[概 要] データ作成対象IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return データ作成対象ID
     */
    public String getDataSatblId() {
        return dataSatblId;
    }

    /**
     * <p>[概 要] データ作成対象IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDataSatblId データ作成対象ID
     */
    public void setDataSatblId(String newDataSatblId) {
        this.dataSatblId = newDataSatblId;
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
     * <p>[概 要] ユーザーIDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ユーザーID
     */
    public String getUserId() {
        return userId;
    }

    /**
     * <p>[概 要] ユーザーIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザーID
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
        sb.append("dataSakuseiId = ").append(dataSakuseiId);
        sb.append(", dataSaId = ").append(dataSaId);
        sb.append(", kansiIraiId = ").append(kansiIraiId);
        sb.append(", dataSasbtCd = ").append(dataSasbtCd);
        sb.append(", dataSatblId = ").append(dataSatblId);
        sb.append(", recUpdateId = ").append(recUpdateId);
        sb.append(", userId = ").append(userId);
        return sb.toString();
    }
}

/*
 * $Log: DataReflectUpdEventInsertBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
