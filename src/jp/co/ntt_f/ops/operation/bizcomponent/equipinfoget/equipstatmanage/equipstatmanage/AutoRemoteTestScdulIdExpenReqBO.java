package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.equipstatmanage.equipstatmanage;

import java.sql.Timestamp;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;

/**
 * <p>[概 要] 自動遠隔試験スケジュールID払出要求電文クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/3/17 CWK2-0080 SI4 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 広瀬 直之
 * @author 2006/3/17 藤本 薫 CWK2-0080 SI4 バグ修正
 */
public class AutoRemoteTestScdulIdExpenReqBO extends AbstractEquipStatManageBO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AutoRemoteTestScdulIdExpenReqBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 監視装置IDです。
     */
    private String sotiId;

    /**
     * 起動日時です。
     */
    private Timestamp kidoMdt;

    /**
     * 自動遠隔試験スケジュールIDです。
     */
    private String autoRemId;

    // CWK2-0080 SI4 追加開始
    /**
     * ロック指定有無です。
     */
    private boolean isLock = false;
    // CWK2-0080 SI4 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public AutoRemoteTestScdulIdExpenReqBO() {
        super();
    }

    /**
     * <p>[概 要] コピーコンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param requestMessage 対象の電文
     */
    public AutoRemoteTestScdulIdExpenReqBO(AbstractCsMessage requestMessage) {
        super(requestMessage);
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
        this.sotiId = newSotiId;
    }

    /**
     * <p>[概 要] 起動日時を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 起動日時
     */
    public Timestamp getKidoMdt() {
        return kidoMdt;
    }

    /**
     * <p>[概 要] 起動日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKidoMdt 起動日時
     */
    public void setKidoMdt(Timestamp newKidoMdt) {
        this.kidoMdt = newKidoMdt;
    }

    /**
     * <p>[概 要] 自動遠隔試験スケジュールIDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 自動遠隔試験スケジュールID
     */
    public String getAutoRemId() {
        return autoRemId;
    }

    /**
     * <p>[概 要] 自動遠隔試験スケジュールIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAutoRemId 自動遠隔試験スケジュールID
     */
    public void setAutoRemId(String newAutoRemId) {
        autoRemId = newAutoRemId;
    }

    /**
     * <p>[概 要] ロック指定有無を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0080 SI4 修正により追加。</p>
     * @return ロック指定有の場合はtrue、無の場合はfalse
     */
    public boolean isLock() {
        return isLock;
    }

    /**
     * <p>[概 要] ロック指定有無を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0080 SI4 修正により追加。</p>
     * @param newIsLock ロック指定有無
     */
    public void setLock(boolean newIsLock) {
        isLock = newIsLock;
    }

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append(super.toString());
        sb.append(", sotiId = ");
        sb.append(sotiId);
        sb.append(", kidoMdt = ");
        sb.append(kidoMdt.toString());
        sb.append(", autoRemId = ");
        sb.append(autoRemId);
        // CWK2-0080 SI4 追加開始
        sb.append(", isLock = ");
        sb.append(isLock);
        // CWK2-0080 SI4 追加終了
        return sb.toString();
    }
}

/*
 * $Log: AutoRemoteTestScdulIdExpenReqBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */