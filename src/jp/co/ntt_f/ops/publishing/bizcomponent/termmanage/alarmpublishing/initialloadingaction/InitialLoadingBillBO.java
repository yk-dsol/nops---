package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.initialloadingaction;

import java.util.ArrayList;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 初期ロード対象のビル情報を保持するビジネスオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] 2006/02/27 CWK2-0136SI3 対応。
 *            2007/03/15 CS22-0148 SIバグ修正</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 戸谷 孝太郎
 * @author 2006/2/27 大藪 有理 CWK2-0136SI3 バグ修正
 * @author 2007/3/15 山田 直樹 CW22-0148 SIバグ修正
 * @see IBusinessObject
 */
public final class InitialLoadingBillBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: InitialLoadingBillBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 当クラスを取得するキーです。
     */
    public static final String INIT_LOAD_BILL = "INIT_LOAD_BILL";

    /**
     * 自OPCの更新前監視ビルです。
     */
    private ArrayList prePrimeBillList = new ArrayList();

    /**
     * 他OPCの更新前監視ビルです。
     */
    private ArrayList preSecondBillList = new ArrayList();

    /**
     * 自OPCの更新後監視ビルです。
     */
    private ArrayList lastPrimeBillList = new ArrayList();

    /**
     * 他OPCの更新後監視ビルです。
     */
    private ArrayList lastSecondBillList = new ArrayList();

    /**
     * 自OPCの追加監視ビルです。
     */
    private ArrayList addPrimeBillList = new ArrayList();

    /**
     * 他OPCの追加監視ビルです。
     */
    private ArrayList addSecondBillList = new ArrayList();

    /**
     * 自OPCの更新監視ビルです。
     */
    private ArrayList updPrimeBillList = new ArrayList();

    /**
     * 他OPCの更新監視ビルです。
     */
    private ArrayList updSecondBillList = new ArrayList();

    /**
     * 自他OPCの削除監視ビルです。
     */
    private ArrayList delBillList = new ArrayList();

    /**
     * 自OPCのSMJ発生中ビルです。
     */
    private ArrayList smjAlarmPrimeBillList = new ArrayList();

    /**
     * 他OPCのSMJ発生中ビルです。
     */
    private ArrayList smjAlarmSecondBillList = new ArrayList();

    /**
     * 自OPCのSMJ未発生ビルです。
     */
    private ArrayList otherAlarmPrimeBillList = new ArrayList();

    /**
     * 他OPCのSMJ未発生ビルです。
     */
    private ArrayList otherAlarmSecondBillList = new ArrayList();
    
    // CW22-0148 SI追加開始
    /**
     * データ反映ビルリストです。
     */
    private ArrayList dataRefBillList = new ArrayList();
    // CW22-0148 SI追加終了

    /**
     * <p>[概 要] 自OPCの更新前監視ビルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 自OPCの更新前監視ビル
     */
    public ArrayList getPrePrimeBillList() {
        return prePrimeBillList;
    }

    /**
     * <p>[概 要] 自OPCの更新前監視ビルを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newPrePrimeBillList 自OPCの更新前監視ビル
     */
    public void setPrePrimeBillList(ArrayList newPrePrimeBillList) {
        this.prePrimeBillList = newPrePrimeBillList;
    }

    /**
     * <p>[概 要] 他OPCの更新前監視ビルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 他OPCの更新前監視ビル
     */
    public ArrayList getPreSecondBillList() {
        return preSecondBillList;
    }

    /**
     * <p>[概 要] 他OPCの更新前監視ビルを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newPreSecondBillList 他OPCの更新前監視ビル
     */
    public void setPreSecondBillList(ArrayList newPreSecondBillList) {
        this.preSecondBillList = newPreSecondBillList;
    }

    /**
     * <p>[概 要] 自OPCの更新後監視ビルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 自OPCの更新後監視ビル
     */
    public ArrayList getLastPrimeBillList() {
        return lastPrimeBillList;
    }

    /**
     * <p>[概 要] 自OPCの更新後監視ビルを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newLastPrimeBillList 自OPCの更新後監視ビル
     */
    public void setLastPrimeBillList(ArrayList newLastPrimeBillList) {
        this.lastPrimeBillList = newLastPrimeBillList;
    }

    /**
     * <p>[概 要] 他OPCの更新後監視ビルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 他OPCの更新後監視ビル
     */
    public ArrayList getLastSecondBillList() {
        return lastSecondBillList;
    }

    /**
     * <p>[概 要] 他OPCの更新後監視ビルを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newLastSecondBillList 他OPCの更新後監視ビル
     */
    public void setLastSecondBillList(ArrayList newLastSecondBillList) {
        this.lastSecondBillList = newLastSecondBillList;
    }

    /**
     * <p>[概 要] 自OPCの追加監視ビルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 自OPCの追加監視ビル
     */
    public ArrayList getAddPrimeBillList() {
        return addPrimeBillList;
    }

    /**
     * <p>[概 要] 自OPCの追加監視ビルを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAddPrimeBillList 自OPCの追加監視ビル
     */
    public void setAddPrimeBillList(ArrayList newAddPrimeBillList) {
        this.addPrimeBillList = newAddPrimeBillList;
    }

    /**
     * <p>[概 要] 他OPCの追加監視ビルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 他OPCの追加監視ビル
     */
    public ArrayList getAddSecondBillList() {
        return addSecondBillList;
    }

    /**
     * <p>[概 要] 他OPCの追加監視ビルを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAddSecondBillList 他OPCの追加監視ビル
     */
    public void setAddSecondBillList(ArrayList newAddSecondBillList) {
        this.addSecondBillList = newAddSecondBillList;
    }

    /**
     * <p>[概 要] 自OPCの更新監視ビルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 自OPCの更新監視ビル
     */
    public ArrayList getUpdPrimeBillList() {
        return updPrimeBillList;
    }

    /**
     * <p>[概 要] 自OPCの更新監視ビルを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUpdPrimeBillList 自OPCの更新監視ビル
     */
    public void setUpdPrimeBillList(ArrayList newUpdPrimeBillList) {
        this.updPrimeBillList = newUpdPrimeBillList;
    }

    /**
     * <p>[概 要] 他OPCの更新監視ビルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 他OPCの更新監視ビル
     */
    public ArrayList getUpdSecondBillList() {
        return updSecondBillList;
    }

    /**
     * <p>[概 要] 他OPCの更新監視ビルを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUpdSecondBillList 他OPCの更新監視ビル
     */
    public void setUpdSecondBillList(ArrayList newUpdSecondBillList) {
        this.updSecondBillList = newUpdSecondBillList;
    }

    /**
     * <p>[概 要] 削除監視ビルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 削除監視ビル
     */
    public ArrayList getDelBillList() {
        return delBillList;
    }

    /**
     * <p>[概 要] 削除監視ビルを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDelBillList 削除監視ビル
     */
    public void setDelBillList(ArrayList newDelBillList) {
        this.delBillList = newDelBillList;
    }

    //CWK2-0136SI3 修正開始
    /**
     * <p>[概 要] 削除監視ビルをクリアします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void clearDelBillList() {
        delBillList.clear();
    }
    //CWK2-0136SI3 修正開始

    /**
     * <p>[概 要] 自OPCのSMJ発生中ビルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 自OPCのSMJ発生中ビル
     */
    public ArrayList getSmjAlarmPrimeBillList() {
        return smjAlarmPrimeBillList;
    }

    /**
     * <p>[概 要] 自OPCのSMJ発生中ビルを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSmjAlarmPrimeBillList 自OPCのSMJ発生中ビル
     */
    public void setSmjAlarmPrimeBillList(ArrayList newSmjAlarmPrimeBillList) {
        this.smjAlarmPrimeBillList = newSmjAlarmPrimeBillList;
    }

    /**
     * <p>[概 要] 他OPCのSMJ発生中ビルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 他OPCのSMJ発生中ビル
     */
    public ArrayList getSmjAlarmSecondBillList() {
        return smjAlarmSecondBillList;
    }

    /**
     * <p>[概 要] 他OPCのSMJ発生中ビルを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSmjAlarmSecondBillList 他OPCのSMJ発生中ビル
     */
    public void setSmjAlarmSecondBillList(ArrayList newSmjAlarmSecondBillList) {
        this.smjAlarmSecondBillList = newSmjAlarmSecondBillList;
    }

    /**
     * <p>[概 要] 自OPCのSMJ未発生ビルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 自OPCのSMJ未発生ビル
     */
    public ArrayList getOtherAlarmPrimeBillList() {
        return otherAlarmPrimeBillList;
    }

    /**
     * <p>[概 要] 自OPCのSMJ未発生ビルを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOtherAlarmPrimeBillList 自OPCのSMJ未発生ビル
     */
    public void setOtherAlarmPrimeBillList(ArrayList newOtherAlarmPrimeBillList) {
        this.otherAlarmPrimeBillList = newOtherAlarmPrimeBillList;
    }

    //CWK2-0136SI3 修正開始
    /**
     * <p>[概 要] 自OPCのSMJ未発生ビルをクリアします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void clearOtherAlarmPrimeBillList() {
        otherAlarmPrimeBillList.clear();
    }
    //CWK2-0136SI3 修正終了

    /**
     * <p>[概 要] 他OPCのSMJ未発生ビルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 他OPCのSMJ未発生ビル
     */
    public ArrayList getOtherAlarmSecondBillList() {
        return otherAlarmSecondBillList;
    }

    /**
     * <p>[概 要] 他OPCのSMJ未発生ビルを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOtherAlarmSecondBillList 他OPCのSMJ未発生ビル
     */
    public void setOtherAlarmSecondBillList(ArrayList newOtherAlarmSecondBillList) {
        this.otherAlarmSecondBillList = newOtherAlarmSecondBillList;
    }

    //CWK2-0136SI3 修正開始
    /**
     * <p>[概 要] 自OPCのSMJ未発生ビルをクリアします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void clearOtherAlarmSecondBillList() {
        otherAlarmSecondBillList.clear();
    }
    //CWK2-0136SI3 修正終了
    
    // CW22-0148 SI追加開始
	/**
     * <p>[概 要] データ反映ビルリストを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return データ反映ビルリスト
	 */
	public ArrayList getDataRefBillList() {
		return dataRefBillList;
	}
	/**
	 * <p>[概 要] データ反映ビルリストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
	 * @param dataRefBillList データ反映ビルリストを設定。
	 */
	public void setDataRefBillList(ArrayList dataRefBillList) {
		this.dataRefBillList = dataRefBillList;
	}
	// CW22-0148 SI追加終了

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        int size;

        sb.append("prePrimeBillList = {");
        size = prePrimeBillList.size();
        for (int i = 0; i < size; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append("[");
            sb.append(i);
            sb.append("] = ");
            sb.append((String)(prePrimeBillList.get(i)));
        }
        sb.append("}");

        sb.append(", preSecondBillList = {");
        size = preSecondBillList.size();
        for (int i = 0; i < size; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append("[");
            sb.append(i);
            sb.append("] = ");
            sb.append((String)(preSecondBillList.get(i)));
        }
        sb.append("}");

        sb.append(", lastPrimeBillList = {");
        size = lastPrimeBillList.size();
        for (int i = 0; i < size; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append("[");
            sb.append(i);
            sb.append("] = ");
            sb.append((String)(lastPrimeBillList.get(i)));
        }
        sb.append("}");

        sb.append(", lastSecondBillList = {");
        size = lastSecondBillList.size();
        for (int i = 0; i < size; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append("[");
            sb.append(i);
            sb.append("] = ");
            sb.append((String)(lastSecondBillList.get(i)));
        }
        sb.append("}");

        sb.append(", addPrimeBillList = {");
        size = addPrimeBillList.size();
        for (int i = 0; i < size; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append("[");
            sb.append(i);
            sb.append("] = ");
            sb.append((String)(addPrimeBillList.get(i)));
        }
        sb.append("}");

        sb.append(", addSecondBillList = {");
        size = addSecondBillList.size();
        for (int i = 0; i < size; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append("[");
            sb.append(i);
            sb.append("] = ");
            sb.append((String)(addSecondBillList.get(i)));
        }
        sb.append("}");

        sb.append(", updPrimeBillList = {");
        size = updPrimeBillList.size();
        for (int i = 0; i < size; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append("[");
            sb.append(i);
            sb.append("] = ");
            sb.append((String)(updPrimeBillList.get(i)));
        }
        sb.append("}");

        sb.append(", updSecondBillList = {");
        size = updSecondBillList.size();
        for (int i = 0; i < size; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append("[");
            sb.append(i);
            sb.append("] = ");
            sb.append((String)(updSecondBillList.get(i)));
        }
        sb.append("}");

        sb.append(", delBillList = {");
        size = delBillList.size();
        for (int i = 0; i < size; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append("[");
            sb.append(i);
            sb.append("] = ");
            sb.append((String)(delBillList.get(i)));
        }
        sb.append("}");

        sb.append(", smjAlarmPrimeBillList = {");
        size = smjAlarmPrimeBillList.size();
        for (int i = 0; i < size; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append("[");
            sb.append(i);
            sb.append("] = ");
            sb.append((String)(smjAlarmPrimeBillList.get(i)));
        }
        sb.append("}");

        sb.append(", smjAlarmSecondBillList = {");
        size = smjAlarmSecondBillList.size();
        for (int i = 0; i < size; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append("[");
            sb.append(i);
            sb.append("] = ");
            sb.append((String)(smjAlarmSecondBillList.get(i)));
        }
        sb.append("}");

        sb.append(", otherAlarmPrimeBillList = {");
        size = otherAlarmPrimeBillList.size();
        for (int i = 0; i < size; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append("[");
            sb.append(i);
            sb.append("] = ");
            sb.append((String)(otherAlarmPrimeBillList.get(i)));
        }
        sb.append("}");

        sb.append(", otherAlarmSecondBillList = {");
        size = otherAlarmSecondBillList.size();
        for (int i = 0; i < size; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append("[");
            sb.append(i);
            sb.append("] = ");
            sb.append((String)(otherAlarmSecondBillList.get(i)));
        }
        sb.append("}");
        
        // CW22-0148 SI追加開始
        sb.append(", dataRefBillList = {");
        size = dataRefBillList.size();
        for (int i = 0; i < size; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append("[");
            sb.append(i);
            sb.append("] = ");
            sb.append((String)(dataRefBillList.get(i)));
        }
        // CW22-0148 SI追加終了

        return sb.toString();
    }

}

/*
 * $Log: InitialLoadingBillBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */