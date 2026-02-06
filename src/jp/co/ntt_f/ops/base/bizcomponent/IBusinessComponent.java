package jp.co.ntt_f.ops.base.bizcomponent;

/**
 * <p>[概 要] ビジネスコンポーネントを意味するインターフェースです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java 1.8.0_102, Raspberry 1.4.1_007</p>
 * <p>[履 歴] CWK2-0039SP 対応。<br>
 *            2017/05/02 III-V1-5-1 変更</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.2 $</p>
 * @author 上田 友彦
 * @author 2006/03/28 重井 真 CWK2-0039SP ログ改善
 * @author 2017/05/02 飯島 健一 III-V1-5-1 変更
 */
public interface IBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    String rcsid = "$Id: IBusinessComponent.java,v 1.2 2017/05/17 04:44:00 k-iijima Exp $";

    /**
     * データベースコネクションをコンテキストへ設定する際に指定するキーです。
     */
    String DB_CONNECTION_KEY = "DB_CONNECTION_KEY";

    // III-V1-5-1 追加開始
    /**
     * 東側のユーザでアクセスするデータベースコネクションをコンテキストへ設定する際に指定するキーです。
     */
    String EAST_DB_CONNECTION_KEY = "EAST_DB_CONNECTION_KEY";

    /**
     * 西側のユーザでアクセスするデータベースコネクションをコンテキストへ設定する際に指定するキーです。
     */
    String WEST_DB_CONNECTION_KEY = "WEST_DB_CONNECTION_KEY";
    // III-V1-5-1 追加終了

    /**
     * 東西 OPC 識別 CD をコンテキストへ設定する際に指定するキーです。
     */
    String OPC_SBT_CD_KEY = "OPC_SBT_CD_KEY";

    /**
     * サーバの IP アドレスをコンテキストへ設定する際に指定するキーです。
     */
    String HOST_ADDRESS_KEY = "HOST_ADDRESS_KEY";

    /**
     * サーバのホスト名をコンテキストへ設定する際に指定するキーです。
     */
    String HOST_NAME_KEY = "HOST_NAME_KEY";

    /**
     * サーバ種別をコンテキストへ設定する際に指定するキーです。
     */
    String SERVER_SBT_KEY = "SERVER_SBT_KEY";

    /**
     * 激甚状態をコンテキストへ設定する際に指定するキーです。
     */
    String GEKIJIN_FLG_KEY = "GEKIJIN_FLG_KEY";

    //CWK2-0039SP 追加開始
    /**
     * ログトレースキーをコンテキストへ設定する際に指定するキーです。
     */
    String LOG_TRACE_KEY = "LOG_TRACE_KEY";
    //CWK2-0039SP 追加終了

    /**
     * <p>[概 要] コンポーネントの実行メソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @throws BusinessComponentException コンポーネントの実行に失敗した場合
     * @throws EscapeBusinessComponentException コンポーネントの実行に失敗した場合
     */
    void action() throws BusinessComponentException, EscapeBusinessComponentException;

    /**
     * <p>[概 要] ビジネスコンポーネントコンテキストを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビジネスコンポーネントコンテキスト
     */
    BusinessComponentContext getBusinessComponentContext();

    /**
     * <p>[概 要] ビジネスコンポーネントコンテキストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context ビジネスコンポーネントコンテキスト
     */
    void setBusinessComponentContext(BusinessComponentContext context);

    /**
     * <p>[概 要] 実行機能名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 実行機能名
     */
    String getFunctionName();

}

/*
 * $Log: IBusinessComponent.java,v $
 * Revision 1.2  2017/05/17 04:44:00  k-iijima
 * III-V1-5-1対応コーディング完了
 *
 */

