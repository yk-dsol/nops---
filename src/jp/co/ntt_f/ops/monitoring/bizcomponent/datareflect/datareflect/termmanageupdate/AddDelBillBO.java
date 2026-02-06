package jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.termmanageupdate;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] ビル追加・削除ビル情報格納クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] 2010/04/21 故障管理ID:0000550 新規</p>
 * <p>Copyright(c) 2010 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2010/04/21 方 頴慧 初版
 * @see IBusinessObject
 */
public final class AddDelBillBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AddDelBillBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 当クラスを取得するキーです。
     */
    public static final String ADDDEL_BILL = "AddDelBilllBO";

    /**
     * ビル追加・削除のビルIDです。
     */
    private String billId = null;

    /**
     * 更新者IDです。
     */
    private String recUpdateId = null;

    /**
     * ビル追加・削除フラグです。
     */
    private boolean isAddDelBillFlg = false;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public AddDelBillBO() {
    }

    /**
     * <p>[概 要] ビル追加・削除のビルIDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル追加・削除のビルID
     */
    public String getBillId() {
        return billId;
    }

    /**
     * <p>[概 要] ビル追加・削除のビルIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAddBillId ビル追加・削除のビルID
     */
    public void setAddBillId(String newAddBillId) {
        billId = newAddBillId;
        isAddDelBillFlg = true;
    }

    /**
     * <p>[概 要] ビル追加・削除のビルIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDelBillId ビル追加・削除のビルID
     */
    public void setDelBillId(String newDelBillId) {
        billId = newDelBillId;
        isAddDelBillFlg = false;
    }

    /**
     * <p>[概 要] 更新者IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 更新者ID
     */
    public String getRecUpdateId() {
        return recUpdateId;
    }

    /**
     * <p>[概 要] 更新者IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRecUpdateId 更新者ID
     */
    public void setRecUpdateId(String newRecUpdateId) {
        recUpdateId = newRecUpdateId;
    }

    /**
     * <p>[概 要] ビル追加を判定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル追加・削除フラグ
     * 　　　　 true:追加 false:削除
     */
    public boolean isAddBill() {
        return isAddDelBillFlg;
    }

    /**
     * <p>[概 要] ビル削除を判定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル追加・削除フラグ
     */
    public boolean isDeleteBill() {
        return !isAddDelBillFlg;
    }

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append("billId = ");
        sb.append(billId);
        sb.append(", recUpdateId = ");
        sb.append(recUpdateId);
        sb.append(", isAddDelBillFlg = ");
        sb.append(isAddDelBillFlg);

        return sb.toString();
    }
}

/*
 * $Log: AddDelBillBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */