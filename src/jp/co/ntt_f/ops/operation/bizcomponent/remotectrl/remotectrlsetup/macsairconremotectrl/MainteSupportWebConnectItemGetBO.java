package jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.macsairconremotectrl;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 保守支援Ｗｅｂ接続項目の取得格納クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2 WebLogic8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 中嶋 崇明
 */
public final class MainteSupportWebConnectItemGetBO
        implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MainteSupportWebConnectItemGetBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 起動元区分です。
     */
    private int startKbn = NullValueConstants.INT_NULL;

    /**
     * 要求管理ID（取得条件）です。
     */
    private long condYoukyukId = NullValueConstants.LONG_NULL;

    /**
     * 監視装置ID（取得条件）です。
     */
    private String condSotiId;

    //--------------------------------------------------------------------------
    /**
     * 要求管理IDです。
     */
    private long youkyukId = NullValueConstants.LONG_NULL;

    /**
     * 要求管理ID（運転状態情報収集）です。
     */
    private long opeYoukyukId = NullValueConstants.LONG_NULL;

    /**
     * 監視装置IDです。
     */
    private String sotiId;

    /**
     * 遠隔制御設定IDです。
     */
    private long enkseId = NullValueConstants.LONG_NULL;

    /**
     * 運転状態グループIDです。
     */
    private long untngId = NullValueConstants.LONG_NULL;

    /**
     * 温度情報グループIDです。
     */
    private long ondgId = NullValueConstants.LONG_NULL;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public MainteSupportWebConnectItemGetBO() {
        super();
    }

    /**
     * <p>[概 要] 起動元区分を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 起動元区分
     */
    public int getStartKbn() {

        return startKbn;
    }


    /**
     * <p>[概 要] 起動元区分を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newStartKbn 起動元区分
     */
    public void setStartKbn(int newStartKbn) {

        startKbn = newStartKbn;
    }

    /**
     * <p>[概 要] 要求管理ID（取得条件）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 要求管理ID（取得条件）
     */
    public long getCondYoukyukId() {
        return condYoukyukId;
    }

    /**
     * <p>[概 要] 要求管理ID（取得条件）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCondYoukyukId 要求管理ID（取得条件）
     */
    public void setCondYoukyukId(long newCondYoukyukId) {
        condYoukyukId = newCondYoukyukId;
    }

    /**
     * <p>[概 要] 監視装置ID（取得条件）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置ID（取得条件）
     */
    public String getCondSotiId() {
        return condSotiId;
    }

    /**
     * <p>[概 要] 監視装置ID（取得条件）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCondSotiId 監視装置ID（取得条件）
     */
    public void setCondSotiId(String newCondSotiId) {
        condSotiId = newCondSotiId;
    }

    /**
     * <p>[概 要] 要求管理IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 要求管理ID
     */
    public long getYoukyukId() {
        return youkyukId;
    }

    /**
     * <p>[概 要] 要求管理IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newYoukyukId 要求管理ID
     */
    public void setYoukyukId(long newYoukyukId) {
        youkyukId = newYoukyukId;
    }

    /**
     * <p>[概 要] 要求管理ID（運転状態情報収集）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 要求管理ID（運転状態情報収集）
     */
    public long getOpeYoukyukId() {
        return opeYoukyukId;
    }

    /**
     * <p>[概 要] 要求管理ID（運転状態情報収集）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOpeYoukyukId 要求管理ID（運転状態情報収集）
     */
    public void setOpeYoukyukId(long newOpeYoukyukId) {
        opeYoukyukId = newOpeYoukyukId;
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
     * <p>[概 要] 遠隔制御設定IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 遠隔制御設定ID
     */
    public long getEnkseId() {
        return enkseId;
    }

    /**
     * <p>[概 要] 遠隔制御設定IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEnkseId 遠隔制御設定ID
     */
    public void setEnkseId(long newEnkseId) {
        enkseId = newEnkseId;
    }

    /**
     * <p>[概 要] 運転状態グループIDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 運転状態グループID
     */
    public long getUntngId() {
        return untngId;
    }

    /**
     * <p>[概 要] 運転状態グループIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUntngId 運転状態グループID
     */
    public void setUntngId(long newUntngId) {
        untngId = newUntngId;
    }

    /**
     * <p>[概 要] 温度情報グループIDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 温度情報グループID
     */
    public long getOndgId() {
        return ondgId;
    }

    /**
     * <p>[概 要] 温度情報グループIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOndgId 温度情報グループID
     */
    public void setOndgId(long newOndgId) {
        ondgId = newOndgId;
    }

    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] "name = value, name = value, ..." の書式で全てのパラメータの内容を
     *            書式編集した文字列を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();
        sb.append(", startKbn = ");
        sb.append(startKbn);
        sb.append(", condYoukyukId = ");
        sb.append(condYoukyukId);
        sb.append(", condSotiId = ");
        sb.append(condSotiId);
        sb.append(", youkyukId = ");
        sb.append(youkyukId);
        sb.append(", opeYoukyukId = ");
        sb.append(opeYoukyukId);
        sb.append(", sotiId = ");
        sb.append(sotiId);
        sb.append(", enkseId = ");
        sb.append(enkseId);
        sb.append(", untngId = ");
        sb.append(untngId);
        sb.append(", ondgId = ");
        sb.append(ondgId);

        return sb.toString();

    }
}
/*
 * $Log: MainteSupportWebConnectItemGetBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
