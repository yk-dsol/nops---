package jp.co.ntt_f.ops.operation.common.bizcomponent.checkinfochg;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 診断情報変換処理のパラメータクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/4/14 CWK2-0284PT 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 藤本 薫
 * @author 2006/4/14 藤本 薫 CWK2-0284PT バグ修正
 */
public final class CheckInfoChgBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CheckInfoChgBO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * BusinessComponentContextに設定する時のキー名です。
     */
    public static final String PARAM_KEY = "CHECKINFOCHGBO_PARAM_KEY";

    /**
     * 監視装置IDです。
     */
    private String sotiId;

    /**
     * 診断グループ識別です。
     */
    private String shindanG;

    /**
     * ユーザIDです。
     */
    private String userId;

    /**
     * 個人ユーザIDです。
     */
    private String personalUserId;

    /**
     * 機能IDです。
     */
    private String functionId;

    // CWK2-0284PT 追加開始
    /**
     * 実行機能名です。
     */
    private String functionName;
    // CWK2-0284PT 追加終了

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
     * <p>[概 要] 診断グループ識別を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 診断グループ識別
     */
    public String getShindanG() {
        return shindanG;
    }

    /**
     * <p>[概 要] 診断グループ識別を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newShindanG 診断グループ識別
     */
    public void setShindanG(String newShindanG) {
        shindanG = newShindanG;
    }

    /**
     * <p>[概 要] ユーザIDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ユーザID
     */
    public String getUserId() {
        return userId;
    }

    /**
     * <p>[概 要] ユーザIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public void setUserId(String newUserId) {
        userId = newUserId;
    }

    /**
     * <p>[概 要] 個人ユーザIDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 個人ユーザID
     */
    public String getPersonalUserId() {
        return personalUserId;
    }

    /**
     * <p>[概 要] 個人ユーザIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newPersonalUserId 個人ユーザID
     */
    public void setPersonalUserId(String newPersonalUserId) {
        personalUserId = newPersonalUserId;
    }

    /**
     * <p>[概 要] 機能IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 機能ID
     */
    public String getFunctionId() {
        return functionId;
    }

    /**
     * <p>[概 要] 機能IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFunctionId 機能ID
     */
    public void setFunctionId(String newFunctionId) {
        functionId = newFunctionId;
    }

    /**
     * <p>[概 要] 実行機能名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0284PT対応により追加。</p>
     * @return 実行機能名
     */
    public String getFunctionName() {
        return functionName;
    }

    /**
     * <p>[概 要] 実行機能名を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0284PT対応により追加。</p>
     * @param newFunctionName 実行機能名
     */
    public void setFunctionName(String newFunctionName) {
        functionName = newFunctionName;
    }

    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append("sotiId = ");
        sb.append(sotiId);
        sb.append(", shindanG = ");
        sb.append(shindanG);
        sb.append(", userId = ");
        sb.append(userId);
        sb.append(", personalUserId = ");
        sb.append(personalUserId);
        sb.append(", functionId = ");
        sb.append(functionId);
        // CWK2-0284PT 追加開始
        sb.append(", functionName = ");
        sb.append(functionName);
        // CWK2-0284PT 追加終了

        return sb.toString();
    }

}

/*
 * $Log: CheckInfoChgBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
