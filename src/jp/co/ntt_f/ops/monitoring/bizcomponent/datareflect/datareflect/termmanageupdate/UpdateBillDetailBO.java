package jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.termmanageupdate;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 更新ビル詳細データ格納クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.3 $</p>
 * @author 戸谷 孝太郎
 */
public final class UpdateBillDetailBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: UpdateBillDetailBO.java,v 1.3 2017/06/26 10:03:29 chin Exp $";

    /**
     * 更新ビルIDです。
     */
    private String updateBillId;

    /**
     * 設備追加フラグです。
     */
    private boolean equipAddFlg = false;

    /**
     * 設備削除フラグです。
     */
    private boolean equipDelFlg = false;


    /**
     * <p>[概 要] 更新ビルIDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 更新ビルID
     */
    public String getUpdateBillId() {
        return updateBillId;
    }

    /**
     * <p>[概 要] 更新ビルIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUpdateBillId 更新ビルID
     */
    public void setUpdateBillId(String newUpdateBillId) {
        updateBillId = newUpdateBillId;
    }

    /**
     * <p>[概 要] 設備追加フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備追加フラグ
     */
    public boolean getEquipAddFlg() {
        return equipAddFlg;
    }

    /**
     * <p>[概 要] 設備追加フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEquipAddFlg 設備追加フラグ
     */
    public void setEquipAddFlg(boolean newEquipAddFlg) {
        equipAddFlg = newEquipAddFlg;
    }

    /**
     * <p>[概 要] 設備削除フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備削除フラグ
     */
    public boolean getEquipDelFlg() {
        return equipDelFlg;
    }

    /**
     * <p>[概 要] 設備削除フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEquipDelFlg 設備削除フラグ
     */
    public void setEquipDelFlg(boolean newEquipDelFlg) {
        equipDelFlg = newEquipDelFlg;
    }

    /**
     * <p>[概 要] 保持情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 保持情報
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append("updateBillId = ");
        sb.append(updateBillId);
        sb.append(", equipAddFlg = ");
        sb.append(equipAddFlg);
        sb.append(", equipDelFlg = ");
        sb.append(equipDelFlg);

        return sb.toString();
    }
}

/*
 * $Log: UpdateBillDetailBO.java,v $
 * Revision 1.3  2017/06/26 10:03:29  chin
 * III-V1-5-1 変更 コーディング完了(DBLink復元)
 *
 */