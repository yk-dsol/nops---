package jp.co.ntt_f.ops.operation.bizcomponent.test.test.remotetestcollect;

/**
 * <p>[概 要] 遠隔試験収集機能の定数定義クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 藤本 薫
 */
final class RemoteTestCollectConstants {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RemoteTestCollectConstants.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 機能IDです。
     */
    static final String FUNCTION_ID = "E0301";

    /**
     * 遠隔試験開始受付処理の実行機能名（処理名）です。
     */
    static final String FUNCTION_NAME_START = "遠隔試験開始受付処理";

    /**
     * 遠隔試験応答受付処理の実行機能名（処理名）です。
     */
    static final String FUNCTION_NAME_REPLY = "遠隔試験応答受付処理";

    /**
     * 遠隔試験中止受付処理の実行機能名（処理名）です。
     */
    static final String FUNCTION_NAME_STOP = "遠隔試験中止受付処理";

    /**
     * 遠隔試験終了受付処理の実行機能名（処理名）です。
     */
    static final String FUNCTION_NAME_END = "遠隔試験終了受付処理";

    /**
     * 遠隔試験実行確認処理の実行機能名（処理名）です。
     */
    static final String FUNCTION_NAME_ACT_CONFIRM = "遠隔試験実行確認処理";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private RemoteTestCollectConstants() {
    }

}

/*
 * $Log: RemoteTestCollectConstants.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */