package jp.co.ntt_f.ops.base.bizcomponent;

/**
 * <p>[概 要] コンポーネント実行例外です。</p>
 * <p>[詳 細] コンポーネント実行時に発生した例外をラップするクラスです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] CWK2-0039SP 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 上田 友彦
 * @author 2006/03/31 重井 真 CWK2-0039SP ログ改善
 */
public class BusinessComponentException extends Exception {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BusinessComponentException.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    //CWK2-0039SP 追加開始
    /**
     * ビジネスコンポーネントコンテキストです。
     */
    private BusinessComponentContext context = null;
    //CWK2-0039SP 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param message メッセージ
     */
    public BusinessComponentException(String message) {
        super(message);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param message メッセージ
     * @param e 例外クラス
     */
    public BusinessComponentException(String message, Exception e) {
        super(message, e);
    }

    /**
     * <p>[概 要] ビジネスコンポーネントコンテキストを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0039SP 対応により追加。</p>
     * @return ビジネスコンポーネントコンテキスト
     */
    public BusinessComponentContext getBusinessComponentContext() {
        return context;
    }

    /**
     * <p>[概 要] ビジネスコンポーネントコンテキストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0039SP 対応により追加。</p>
     * @param newContext ビジネスコンポーネントコンテキスト
     */
    public void setBusinessComponentContext(BusinessComponentContext newContext) {
        context = newContext;
    }

}

/*
 * $Log: BusinessComponentException.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
