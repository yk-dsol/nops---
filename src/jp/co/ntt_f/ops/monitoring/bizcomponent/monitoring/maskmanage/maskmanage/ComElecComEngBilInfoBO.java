package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.maskmanage.maskmanage;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 電力共有ビル情報及びエンジン共有ビル情報検索情報です。</p>
 * <p>[詳 細] マスク管理機能内で使用します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大羽 秀樹
 */
final class ComElecComEngBilInfoBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ComElecComEngBilInfoBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 親子フラグ(0:親/1:子)です。
     */
    private int oyakoFlg = NullValueConstants.INT_NULL;

    /**
     * 目的区分です。
     */
    private int moktkiKbn = NullValueConstants.INT_NULL;

    /**
     * 自ビルＩＤです。
     */
    private String thisBilId = null;

    /**
     * 親ビルＩＤです。
     */
    private String parentBilId = null;

    /**
     * 子ビルＩＤです。
     */
    private String childBilId = null;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public ComElecComEngBilInfoBO() {
    }


    /**
     * <p>[概 要] 親子フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 親子フラグ
     */
    public int getOyakoFlg() {
        return oyakoFlg;
    }

    /**
     * <p>[概 要] 親子フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOyakoFlg 親子フラグ
     */
    public void setOyakoFlg(int newOyakoFlg) {
        this.oyakoFlg = newOyakoFlg;
    }

    /**
     * <p>[概 要] 目的区分を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 目的区分
     */
    public int getMoktkiKbn() {
        return moktkiKbn;
    }

    /**
     * <p>[概 要] 目的区分を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMoktkiKbn 目的区分
     */
    public void setMoktkiKbn(int newMoktkiKbn) {
        this.moktkiKbn = newMoktkiKbn;
    }

    /**
     * <p>[概 要] 自ビルIDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 自ビルID
     */
    public String getThisBilId() {
        return thisBilId;
    }

    /**
     * <p>[概 要] 自ビルIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newThisBilId 自ビルID
     */
    public void setThisBilId(String newThisBilId) {
        this.thisBilId = newThisBilId;
    }

    /**
     * <p>[概 要] 親ビルＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 親ビルＩＤ
     */
    public String getParentBilId() {
        return parentBilId;
    }

    /**
     * <p>[概 要] 親ビルＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newParentBilId 親ビルＩＤ
     */
    public void setParentBilId(String newParentBilId) {
        this.parentBilId = newParentBilId;
    }

    /**
     * <p>[概 要] 子ビルＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 子ビルＩＤ
     */
    public String getChildBilId() {
        return childBilId;
    }

    /**
     * <p>[概 要] 子ビルＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newChildBilId 子ビルＩＤ
     */
    public void setChildBilId(String newChildBilId) {
        this.childBilId = newChildBilId;
    }

    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append("ComElecComEngBilInfoBO = [");
        sb.append("oyakoFlg = ");
        sb.append(oyakoFlg);
        sb.append(", moktkiKbn = ");
        sb.append(moktkiKbn);
        sb.append(", thisBilId = ");
        sb.append(thisBilId);
        sb.append(", parentBilId = ");
        sb.append(parentBilId);
        sb.append(", childBilId = ");
        sb.append(childBilId);
        sb.append("]");

        return new String(sb);
    }

}

/*
 * $Log: ComElecComEngBilInfoBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
