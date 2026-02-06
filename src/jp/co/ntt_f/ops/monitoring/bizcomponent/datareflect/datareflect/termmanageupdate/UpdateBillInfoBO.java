package jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.termmanageupdate;

import java.util.List;
import java.util.ArrayList;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 更新ビルデータ格納クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] 2010/04/12 故障管理ID:0000550 対応。</p>
 * <p>Copyright(c) 2005,2010 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 戸谷 孝太郎
 * @author 2010/04/12 方 頴慧 故障管理ID:0000550 修正
 */
public final class UpdateBillInfoBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: UpdateBillInfoBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 当クラスを取得するキーです。
     */
    public static final String PARAM_KEY = "UPDATE_BILL_INFO";

    /**
     * 更新ビルデータリストです。
     */
    private List updateBillInfoList = new ArrayList();

    /**
     * 初期ロード対象ビルIDリストです。
     */
    private List initLoadBillIdList = new ArrayList();

    // 故障管理ID:0000550 追加開始
    /**
     * ビル追加・削除対象ＢＯです。
     */
    private AddDelBillBO addDelBillBO = new AddDelBillBO();
    // 故障管理ID:0000550 追加終了


    /**
     * <p>[概 要] 更新ビルデータリストを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 更新ビルデータリスト
     */
    public List getUpdateBillInfoList() {
        return updateBillInfoList;
    }

    /**
     * <p>[概 要] 更新ビルデータリストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUpdateBillInfoList 更新ビルデータリスト
     */
    public void setUpdateBillInfoList(List newUpdateBillInfoList) {
        updateBillInfoList = newUpdateBillInfoList;
    }

    /**
     * <p>[概 要] 初期ロード対象ビルIDリストを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 初期ロード対象ビルIDリスト
     */
    public List getInitLoadBillIdList() {
        return initLoadBillIdList;
    }

    /**
     * <p>[概 要] 初期ロード対象ビルIDリストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newInitLoadBillIdList 初期ロード対象ビルIDリスト
     */
    public void setInitLoadBillIdList(List newInitLoadBillIdList) {
        initLoadBillIdList = newInitLoadBillIdList;
    }

    // 故障管理ID:0000550 追加開始
    /**
     * <p>[概 要] 追加・削除ビルIDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 更新ビルID
     */
    public AddDelBillBO getAddDelBillBO() {
        return addDelBillBO;
    }

    /**
     * <p>[概 要] 追加・削除ビルIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAddDelBillBO 追加ビルID
     */
    public void setAddDelBillBO(AddDelBillBO newAddDelBillBO) {
        addDelBillBO = newAddDelBillBO;
    }
    // 故障管理ID:0000550 追加終了

    /**
     * <p>[概 要] 保持情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 保持情報
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append("updateBillInfoList = {");
        int updateBillInfoSize = updateBillInfoList.size();
        for (int i = 0; i < updateBillInfoSize; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append("[");
            sb.append(i);
            sb.append("] = ");
            sb.append("{");
            sb.append(updateBillInfoList.get(i).toString());
            sb.append("}");
        }
        sb.append("}");

        sb.append(", initLoadBillIdList = {");
        int initLoadBillIdSize = initLoadBillIdList.size();
        for (int i = 0; i < initLoadBillIdSize; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append("[");
            sb.append(i);
            sb.append("] = ");
            sb.append(initLoadBillIdList.get(i)).toString();
        }
        sb.append("}");

        // 故障管理ID:0000550 追加開始
        sb.append("addDelBillBO = ");
        sb.append(addDelBillBO);
        // 故障管理ID:0000550 追加終了

        return sb.toString();
    }
}

/*
 * $Log: UpdateBillInfoBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */