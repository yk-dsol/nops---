package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.comreq;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 排他制御チェック用ビジネスコンポーネントパラメータ格納クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/10/11 CWK2-0063MA 対応。
 *            2006/12/15 CWK2-0026S後 対応。</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/10/11 広瀬 直之 初版
 * @author 2006/12/15 中村 哲也 CWK2-0026S後
 */
public final class ComExclusCheckBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ComExclusCheckBO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * BusinessComponentContextに設定する時のキー名です。
     */
    public static final String PARAM_KEY = "COMEXCLUSCHECKBO_PARAM_KEY";

    // CWK2-0026S後 追加開始
    /**
     * 排他種別（WAIT）です。
     */
    public static final String EXCLUS_WAIT = "WAIT";

    /**
     * 排他種別（WAIT）です。
     */
    public static final String EXCLUS_NOWAIT = "NOWAIT";

    /**
     * ユーザIDです。
     */
    private String userId;

    /**
     * 排他種別です。
     */
    private String exclusSbt;

    // CWK2-0026S後 追加終了

    /**
     * 処理続行判定用フラグです。
     */
    private boolean continueFlg = false;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public ComExclusCheckBO() {
        super();
    }

    /**
     * <p>[概 要] 共有オブジェクト格納オブジェクトをクリアします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public static void clearContext(BusinessComponentContext context) {
        context.put(PARAM_KEY, null);
    }

    /**
     * <p>[概 要] 処理続行判定用フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 処理続行判定用フラグ
     */
    public boolean getContinueFlg() {
        return continueFlg;
    }

    /**
     * <p>[概 要] 処理続行判定用フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newContinueFlg 処理続行判定用フラグ
     */
    public void setContinueFlg(boolean newContinueFlg) {
        continueFlg = newContinueFlg;
    }

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();
        sb.append("continueFlg = ");
        sb.append(continueFlg);

        return sb.toString();

    }

    // CWK2-0026S後 追加開始
    /**
     * <p>[概 要] ユーザIDを取得します。</p>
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
        this.userId = newUserId;
    }

    /**
     * <p>[概 要] 排他種別を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 排他種別
     */
    public String getExclusSbt() {
        return exclusSbt;
    }

    /**
     * <p>[概 要] 排他種別を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newExclusSbt 排他種別
     */
    public void setExclusSbt(String newExclusSbt) {
        this.exclusSbt = newExclusSbt;
    }

    // CWK2-0026S後 追加終了

}

/*
 * $Log: ComExclusCheckBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
