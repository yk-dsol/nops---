package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.initialloadingaction;

import java.util.ArrayList;
import java.util.List;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;
import jp.co.ntt_f.ops.message.cs.termmanage.alarmpublishing.initialloadingaction.EngStrgbatInfoBO;

/**
 * <p>[概 要] 設備運転情報収集クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] 2005/12/13 CWK2-0290PT 対応。</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大藪 有理
 * @see IBusinessObject
 */
public final class EngStrgbatInfoCollectBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EngStrgbatInfoCollectBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ビルIDです。
     */
    private String billId;

    /**
     * 共有有無です。
     */
    private boolean shareFlag = false;

    /**
     * エンジン有無です。
     */
    private boolean engineFlag = false;

    /**
     * 使用スキーマ名です。
     */
    private String useSchemaName;

    /**
     * エンジン情報格納リストです。
     */
    private List engList = new ArrayList();

    /**
     * 蓄電池情報格納リストです。
     */
    private List strgbatList = new ArrayList();

    /**
     * <p>[概 要] ビルIDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルID
     */
    public String getBillId() {
        return billId;
    }

    /**
     * <p>[概 要] ビルIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillId ビルID
     */
    public void setBillId(String newBillId) {
        billId = newBillId;
    }

    /**
     * <p>[概 要] 共有有無を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 共有有無
     */
    public boolean getShareFlag() {
        return shareFlag;
    }

    /**
     * <p>[概 要] 共有有無を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newShareFlag 共有有無
     */
    public void setShareFlag(boolean newShareFlag) {
        shareFlag = newShareFlag;
    }

    /**
     * <p>[概 要] エンジン有無を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return エンジン有無
     */
    public boolean getEngineFlag() {
        return engineFlag;
    }

    /**
     * <p>[概 要] エンジン有無を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEngineFlag エンジン有無
     */
    public void setEngineFlag(boolean newEngineFlag) {
        engineFlag = newEngineFlag;
    }

    /**
     * <p>[概 要] 使用スキーマ名を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 使用スキーマ名
     */
    public String getUseSchemaName() {
        return useSchemaName;
    }

    /**
     * <p>[概 要] 使用スキーマ名を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUseSchemaName 使用スキーマ名
     */
    public void setUseSchemaName(String newUseSchemaName) {
        useSchemaName = newUseSchemaName;
    }

    /**
     * <p>[概 要] エンジン情報格納リストを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return エンジン情報格納リスト
     */
    public List getEngList() {
        return engList;
    }

    /**
     * <p>[概 要] エンジン情報格納リストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEngList エンジン情報格納リスト
     */
    public void setEngList(List newEngList) {
        engList = newEngList;
    }

    /**
     * <p>[概 要] エンジン情報格納リストにエンジン情報を追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEng エンジン情報
     */
    public void addEngList(EngStrgbatInfoBO newEng) {
        engList.add(newEng);
    }

    /**
     * <p>[概 要] 蓄電池情報格納リストを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 蓄電池情報格納リスト
     */
    public List getStrgbatList() {
        return strgbatList;
    }

    /**
     * <p>[概 要] 蓄電池情報格納リストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newStrgbatList 蓄電池情報格納リスト
     */
    public void setStrgbatList(List newStrgbatList) {
        strgbatList = newStrgbatList;
    }

    /**
     * <p>[概 要] 蓄電池情報格納リストに蓄電池情報を追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newStrgbat 蓄電池情報
     */
    public void addStrgbatList(EngStrgbatInfoBO newStrgbat) {
        strgbatList.add(newStrgbat);
    }

    /**
     * <p>[概 要] このオブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return オブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append("billId = ");
        sb.append(billId);
        sb.append(", shareFlag = ");
        sb.append(shareFlag);
        sb.append(", engineFlag = ");
        sb.append(engineFlag);
        sb.append(", useSchemaName = ");
        sb.append(useSchemaName);

        sb.append(", strgbatList = {");
        for (int i = 0; i < strgbatList.size(); i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append("[");
            sb.append(i);
            sb.append("] = ");
            sb.append(strgbatList.get(i).toString());
        }
        sb.append("}");

        sb.append(", engList = {");
        for (int i = 0; i < engList.size(); i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append("[");
            sb.append(i);
            sb.append("] = ");
            sb.append(engList.get(i).toString());
        }
        sb.append("}");

        return new String(sb);
    }
}

/*
 * $Log: EngStrgbatInfoCollectBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */