package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.reflectprocstat;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] データ作成要求管理テーブル格納電文です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 唐 智明
 */
public final class DataSakuseiBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: DataSakuseiBO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 監視依頼ＩＤです。
     */
    private String dataCreateId;

    /**
     * データ作成識別ＣＤです
     */
    private String dataDistingCd;

    /**
     * データ作成対象ＩＤです
     */
    private String dataTargetId;

    /**
     * データ反映処理状態です
     */
    private String dataReflectState;

    /**
     * エラー内容です。
     */
    private String errorNaiyo;

    /**
     * ユーザーIDです。
     */
    private String userId;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public DataSakuseiBO() {
    }

    /**
     * <p>[概 要] 監視依頼ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視依頼ＩＤ
     */
    public String getDataCreateId() {
       return dataCreateId;
    }

    /**
     * <p>[概 要] 監視依頼ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newdataCreateId 監視依頼ＩＤ
     */
    public void setDataCreateId(String newdataCreateId) {
        this.dataCreateId = newdataCreateId;
    }

    /**
     * <p>[概 要] データ作成識別ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return データ作成識別ＣＤ
     */
    public String getDataDistingCd() {
       return dataDistingCd;
    }

    /**
     * <p>[概 要] データ作成識別ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newdataDistingCd データ作成識別ＣＤ
     */
    public void setDataDistingCd(String newdataDistingCd) {
        this.dataDistingCd = newdataDistingCd;
    }

    /**
     * <p>[概 要] データ作成対象ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return データ作成対象ＩＤ
     */
    public String getDataTargetId() {
       return dataTargetId;
    }

    /**
     * <p>[概 要] データ作成対象ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newdataTargetId データ作成対象ＩＤ
     */
    public void setDataTargetId(String newdataTargetId) {
        this.dataTargetId = newdataTargetId;
    }

    /**
     * <p>[概 要] データ反映処理状態を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return データ反映処理状態
     */
    public String getdataReflectState () {
       return dataReflectState;
    }

    /**
     * <p>[概 要] データ反映処理状態を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDataReflectState データ反映処理状態
     */
    public void setDataReflectState (String newDataReflectState) {
        this.dataReflectState  = newDataReflectState;
    }

    /**
     * <p>[概 要] エラー内容を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return エラー内容
     */
    public String getErrorNaiyo() {
       return errorNaiyo;
    }

    /**
     * <p>[概 要] エラー内容を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newErrorNaiyo エラー内容
     */
    public void setErrorNaiyo(String newErrorNaiyo) {
        this.errorNaiyo  = newErrorNaiyo;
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
     * <p>[概 要] 保持情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 保持情報
     */
    public String toString() {
        StringBuffer sb = new StringBuffer("");

        sb.append("dataCreateId = ");
        sb.append(dataCreateId);
        sb.append(", dataDistingCd = ");
        sb.append(dataDistingCd);
        sb.append(", datasatblId = ");
        sb.append(dataTargetId);
        sb.append(", dataTargetId = ");
        sb.append(dataReflectState);
        sb.append(", errorNaiyo = ");
        sb.append(errorNaiyo);
        sb.append(", userId = ");
        sb.append(userId);
        return sb.toString();
    }
}

/*
 * $Log: DataSakuseiBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
