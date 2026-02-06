package jp.co.ntt_f.ops.operation.bizcomponent.monitoring.gensttnlist.gensttnlist;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] ブロック支店CD検索条件格納クラスです。</p>
 * <p>[詳 細] ユーザEnの検索条件を格納するクラスです。</p>
 * <p>[備 考] BC、DAOクラスから呼び出されます。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/3/6 CWK2-0225 PT 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大畑 康一
 * @author 2006/3/6 橋本 浩一 CWK2-0225 PT バグ修正
 */
public class EUserInfoSrchBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EUserInfoSrchBO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    // CWK2-0225 PT 削除開始
    // /**
    //  * ユーザIDです。
    //  */
    // private String userId;
    // CWK2-0225 PT 削除終了

    /**
     * ユーザ区分CDです。
     */
    private int userKbnCd;

    /**
     * 端末管理IDです。
     */
    private String termId;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public EUserInfoSrchBO() {
    }

    // CWK2-0225 PT 削除開始
    // /**
    //  * <p>[概 要] ユーザIDを返します。</p>
    //  * <p>[詳 細] 特にありません。</p>
    //  * <p>[備 考] 特にありません。</p>
    //  * @return ユーザID
    //  */
    // public String getUserId() {
    //     return userId;
    // }
    // CWK2-0225 PT 削除終了

    /**
     * <p>[概 要] ユーザ区分CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ユーザ区分CD
     */
    public int getUserKbnCd() {
        return userKbnCd;
    }

    /**
     * <p>[概 要] 端末管理IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 端末管理ID
     */
    public String getTermId() {
        return termId;
    }

    // CWK2-0225 PT 削除開始
    // /**
    //  * <p>[概 要] ユーザIDを設定します。</p>
    //  * <p>[詳 細] 特にありません。</p>
    //  * <p>[備 考] 特にありません。</p>
    //  * @param newUserId ユーザID
    //  */
    // public void setUserId(String newUserId) {
    //     userId = newUserId;
    // }
    // CWK2-0225 PT 削除終了

    /**
     * <p>[概 要] ユーザ区分CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserKbnCd ユーザ区分CD
     */
    public void setUserKbnCd(int newUserKbnCd) {
        userKbnCd = newUserKbnCd;
    }

    /**
     * <p>[概 要] 端末管理IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTermId 端末管理ID
     */
    public void setTermId(String newTermId) {
        termId = newTermId;
    }


    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {
        StringBuffer sb = new StringBuffer();

        // CWK2-0225 PT 削除開始
        // sb.append(", userId = ");
        // sb.append(userId);
        // CWK2-0225 PT 削除終了
        sb.append(", userKbnCd = ");
        sb.append(userKbnCd);
        sb.append(", termId = ");
        sb.append(termId);

        return sb.toString();
    }

}

/*
 * $Log: EUserInfoSrchBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */