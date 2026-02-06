package jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.initloadrequest;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

import jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.termmanageupdate.AddDelBillBO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] ビルID取得格納クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/08/28 CWK2-0114PT2 対応
 *            2010/04/09 故障管理ID:0000550 対応。</p>
 * <p>Copyright(c) 2005,2010 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 梅崎 聡
 * @author 2006/08/28 津崎 真一 CWK2-0114PT2 故障対応
 * @author 2010/04/09 方 頴慧 故障管理ID:0000550 修正
 */
public class BillIdGetBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BillIdGetBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * BusinessComponentContextに設定する時のキー名です。
     */
    public static final String PARAM_KEY = "BILLIDGETBO_PARAM_KEY";

    /**
     * 初期ロード対象ビルIDです。
     */
    private Map initLdbillId = new HashMap();

    /**
     * 装置追加・削除対象ビルIDです。
     */
    private Map equipBillId = new HashMap();

// CWK2-0114PT2 追加開始
    /**
     * 通信経路共有追加ビル情報です。
     */
    private Map addBillId = new HashMap();

    /**
     * 通信経路共有削除ビル情報です。
     */
    private Map delBillId = new HashMap();
// CWK2-0114PT2 追加終了

    // 故障管理ID:0000550 追加開始
    /**
     * ビル追加・削除対象ビル情報です。
     */
    private AddDelBillBO addDelBillBO = new AddDelBillBO();
    // 故障管理ID:0000550 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public BillIdGetBO() {
    }

    /**
     * <p>[概 要] 初期ロード対象ビルIDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 初期ロード対象ビルID
     */
    public Map getInitLdbillId() {
        return initLdbillId;
    }

    /**
     * <p>[概 要] 装置追加・削除対象ビルIDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 装置追加・削除対象ビルID
     */
    public Map getEquipBillId() {
        return equipBillId;
    }

    /**
     * <p>[概 要] 初期ロード対象ビルIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newInitLdbillId 初期ロード対象ビルID
     */
    public void setInitLdbillId(Map newInitLdbillId) {
        initLdbillId = newInitLdbillId;
    }

    /**
     * <p>[概 要] 装置追加・削除対象ビルIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEquipBillId 装置追加・削除対象ビルID
     */
    public void setEquipBillId(Map newEquipBillId) {
        equipBillId = newEquipBillId;
    }

// CWK2-0114PT2 追加開始
    /**
     * <p>[概 要] 通信経路共有追加ビル情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 通信経路共有追加ビル情報
     */
    public Map getAddBillId() {
        return addBillId;
    }

    /**
     * <p>[概 要] 通信経路共有追加ビル情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAddBillId 通信経路共有追加ビルID
     */
    public void setAddBillId(Map newAddBillId) {
        addBillId = newAddBillId;
    }

    /**
     * <p>[概 要] 通信経路共有削除ビル情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 通信経路共有削除ビル情報
     */
    public Map getDelBillId() {
        return delBillId;
    }

    /**
     * <p>[概 要] 通信経路共有削除ビル情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDelBillId 通信経路共有削除ビルID
     */
    public void setDelBillId(Map newDelBillId) {
        delBillId = newDelBillId;
    }
// CWK2-0114PT2 追加終了

    // 故障管理ID:0000550 追加開始
    /**
     * <p>[概 要] 追加・削除ビル情報を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 追加・削除ビル情報
     */
    public AddDelBillBO getAddDelBillBO() {
        return addDelBillBO;
    }

    /**
     * <p>[概 要] 追加・削除ビル情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAddDelBillBO 追加・削除ビル情報
     */
    public void setAddDelBillBO(AddDelBillBO newAddDelBillBO) {
        addDelBillBO = newAddDelBillBO;
    }

    // 故障管理ID:0000550 追加終了
    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列表現
     */
    public String toString() {
        StringBuffer sb = new StringBuffer();
        sb.append("initLdbillId = ");
        Iterator it1 = initLdbillId.values().iterator();
        while (it1.hasNext()) {
            sb.append(it1.next().toString());
            sb.append(", ");
        }

        sb.append("equipBillId = ");
        Set set = equipBillId.keySet();
        ArrayList lst = new ArrayList(set);
        for (int i = 0; lst.size() > i; i++) {
            sb.append("[ ");
            sb.append(lst.get(i));
            sb.append("=");
            boolean[] bool = (boolean[])equipBillId.get(lst.get(i));
            for (int j = 0; bool.length > j; j++) {
                sb.append(bool[j] + " ");
            }
            sb.append("], ");
        }

// CWK2-0114PT2 追加開始
        sb.append("addBillId = ");
        Iterator it2 = addBillId.values().iterator();
        while (it2.hasNext()) {
            sb.append(it2.next().toString());
            sb.append(", ");
        }

        sb.append("delBillId = ");
        Iterator it3 = delBillId.values().iterator();
        while (it3.hasNext()) {
            sb.append(it3.next().toString());
            sb.append(", ");
        }
// CWK2-0114PT2 追加終了

        // 故障管理ID:0000550 追加開始
        sb.append("addDelBillBO = ");
        sb.append(addDelBillBO);
        // 故障管理ID:0000550 追加終了

        return sb.toString();
    }
}

/*
 * $Log: BillIdGetBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
