package jp.co.ntt_f.ops.operation.bizcomponent.monitoring.gensttnlist.gensttnlist;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 設定状況CD検索条件格納クラスです。</p>
 * <p>[詳 細] お客様用監視設備資産管理会社En、および対象設定用監視設備資産管理会社Enの検索条件を格納するクラスです。</p>
 * <p>[備 考] BC、DAOクラスから呼び出されます。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/3/6 CWK2-0225 PT 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大畑 康一
 * @author 2006/3/6 橋本 浩一 CWK2-0225 PT バグ修正
 */
public class SetteiCdSrchBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SetteiCdSrchBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    // CWK2-0225 PT 削除開始
    // /**
    //  * ユーザIDです。
    //  */
    // private String userId;
    // CWK2-0225 PT 削除終了

    /**
     * 端末管理IDです。
     */
    private String termId;

    /**
     * ユーザ区分コードです。
     */
    private int userKbnCd;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SetteiCdSrchBO() {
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
     * <p>[概 要] 端末管理IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTermId 個別監視フラグ
     */
    public void setTermId(String newTermId) {
        termId = newTermId;
    }

    /**
     * <p>[概 要] ユーザ区分コードを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserKbnCd ユーザ区分コード
     */
    public void setUserKbnCd(int newUserKbnCd) {
        userKbnCd = newUserKbnCd;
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
     * <p>[概 要] 端末管理IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 端末管理ID
     */
    public String getTermId() {
        return termId;
    }

    /**
     * <p>[概 要] ユーザ区分コードを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ユーザ区分コード
     */
    public int getUserKbnCd() {
        return userKbnCd;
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
        // sb.append("userId = ");
        // sb.append(userId);
        // CWK2-0225 PT 削除終了
        sb.append(", termId = ");
        sb.append(termId);
        sb.append(", userKbnCd = ");
        sb.append(userKbnCd);

        return sb.toString();
    }

}

/*
 * $Log: SetteiCdSrchBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */