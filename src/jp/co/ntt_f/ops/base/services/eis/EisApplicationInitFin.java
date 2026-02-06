package jp.co.ntt_f.ops.base.services.eis;

import java.util.Hashtable;

import jp.co.nttcom.raspberry.services.clientnotification.IReceipt;
import jp.co.nttcom.raspberry.services.clientnotification.ReceiverManager;
import jp.co.nttcom.raspberry.services.control.ComwareAppInitFinException;
import jp.co.nttcom.raspberry.services.control.IRaspberryFinalizer;
import jp.co.nttcom.raspberry.services.control.IRaspberryInitializer;

/**
 * <p>[概 要] サーバ・EIS 間通信機能の初期処理、および終了処理を実行します。</p>
 * <p>[詳 細] 非管理環境におけるサーバ・EIS 間通信機能の汎用的な初期処理、および
 *            終了処理の実装を提供します。
 *            この初期処理・終了処理はサーバ・EIS 間通信機能の管理単位である
 *            アプリケーション単位で行うため、複数のアプリケーションに分割して
 *            接続を管理する場合は、このクラスをパラメータを変更しながら複数回
 *            実行するようにして下さい。なお、パラメータの詳細については以下を
 *            参照して下さい。</p>
 * <b>パラメータ</b>
 * <table border="1">
 *     <tr>
 *         <th>パラメータ名</th>
 *         <th>初期処理</th>
 *         <th>終了処理</th>
 *         <th>パラメータ内容</th>
 *     <tr>
 *         <td>APP_NAME</td>
 *         <td width="10%" align="center">必須</td>
 *         <td width="10%" align="center">必須</td>
 *         <td>CommonEisManager の管理単位となるアプリケーション名です。</td>
 *     </tr>
 *     <tr>
 *         <td>CONFIG_FILE</td>
 *         <td width="10%" align="center">必須</td>
 *         <td width="10%" align="center">不要</td>
 *         <td>サーバ・EIS 間通信機能の設定ファイルのファイル名です。
 *             パスを含める必要はないので注意して下さい。
 *         </td>
 *     </tr>
 *     <tr>
 *         <td>RECEIPT_CLASS</td>
 *         <td width="10%" align="center">任意</td>
 *         <td width="10%" align="center">不要</td>
 *         <td>着呼コネクションで受信した電文の通知先となるリスナのクラス名です。
 *             発呼コネクションのみ定義するアプリケーションの場合は設定不要です。
 *         </td>
 *     </tr>
 *     <tr>
 *         <td>RECEIPT_CLIENT_ID</td>
 *         <td width="10%" align="center">任意</td>
 *         <td width="10%" align="center">任意</td>
 *         <td>上記リスナのクライアント ID です。
 *             発呼コネクションのみ定義するアプリケーションの場合は設定不要です。
 *         </td>
 *     </tr>
 * </table>
 * <p>[備 考] 初期処理パラメータで RECEIPT_CLIENT_ID を指定した場合は、終了処理でも
 *            同じ内容を指定する必要があります。指定されない場合リスナの登録が解除
 *            されないため、メモリリークが発生する点に注意して下さい。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 上田 友彦
 * @author 重井 真
 */
public class EisApplicationInitFin implements IRaspberryInitializer, IRaspberryFinalizer {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EisApplicationInitFin.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * アプリケーション名をパラメータマップから取得するためのキーです。
     */
    private static final String APP_NAME = "APP_NAME";

    /**
     * 設定ファイルのファイル名をパラメータマップから取得するためのキーです。
     */
    private static final String CONFIG_FILE = "CONFIG_FILE";

    /**
     * リスナのクラス名をパラメータマップから取得するためのキーです。
     */
    private static final String RECEIPT_CLASS = "RECEIPT_CLASS";

    /**
     * リスナのクライアント ID をパラメータマップから取得するためのキーです。
     */
    private static final String RECEIPT_CLIENT_ID = "RECEIPT_CLIENT_ID";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public EisApplicationInitFin() {
    }

    /**
     * <p>[概 要] 初期処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param args 初期処理に与えられるパラメータを格納した Hashtable
     * @throws ComwareAppInitFinException 初期処理に失敗した場合
     */
    public void initialize(Hashtable args) throws ComwareAppInitFinException {

        validateInitParams(args);

        String appName = (String)args.get(APP_NAME);
        String configFile = (String)args.get(CONFIG_FILE);
        String receiptClass = (String)args.get(RECEIPT_CLASS);
        String receiptClientId = (String)args.get(RECEIPT_CLIENT_ID);

        IReceipt receipt = null;

        if (receiptClass != null) {
            try {
                Class clazz = Class.forName(receiptClass);
                receipt = (IReceipt)clazz.newInstance();
            } catch (Exception ex) {
                throw new ComwareAppInitFinException(
                    ex, "Could not instantiate " + receiptClass);
            }
        }

        CommonEisManager em = CommonEisManager.getInstance();
        em.initialize(appName, configFile);

        if (receipt != null) {
            ReceiverManager rm = ReceiverManager.getInstance();
            rm.putReceipt(receiptClientId, receipt);
        }

    }

    /**
     * <p>[概 要] 終了処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param args 終了処理に与えられるパラメータを格納した Hashtable
     * @throws ComwareAppInitFinException 終了処理に失敗した場合
     */
    public void terminate(Hashtable args) throws ComwareAppInitFinException {

        validateFinParams(args);

        String appName = (String)args.get(APP_NAME);
        String receiptClientId = (String)args.get(RECEIPT_CLIENT_ID);

        if (receiptClientId != null) {
            ReceiverManager rm = ReceiverManager.getInstance();
            rm.removeReceipt(receiptClientId);
        }

        CommonEisManager em = CommonEisManager.getInstance();
        em.terminate(appName);

    }

    /**
     * <p>[概 要] 初期処理に与えられたパラメータを検証します。</p>
     * <p>[詳 細] パラメータについてはクラス説明を参照して下さい。</p>
     * <p>[備 考] 特にありません。</p>
     * @param args 初期処理に与えられるパラメータを格納した Hashtable
     * @throws ComwareAppInitFinException 不正なパラメータを検出した場合
     */
    protected void validateInitParams(Hashtable args)
        throws ComwareAppInitFinException
    {

        if (!args.containsKey(APP_NAME)) {
            throw new ComwareAppInitFinException(APP_NAME + " is not omissible");
        }

        if (!args.containsKey(CONFIG_FILE)) {
            throw new ComwareAppInitFinException(CONFIG_FILE + " is not omissible");
        }

        boolean containsReceiptClass = args.containsKey(RECEIPT_CLASS);
        boolean containsReceiptClientId = args.containsKey(RECEIPT_CLIENT_ID);

        if (containsReceiptClass) {
            if (!containsReceiptClientId) {
                throw new ComwareAppInitFinException(
                    RECEIPT_CLIENT_ID + " is not omissible");
            }
        } else {
            if (containsReceiptClientId) {
                throw new ComwareAppInitFinException(
                    RECEIPT_CLASS + " is not omissible");
            }
        }

    }

    /**
     * <p>[概 要] 終了処理に与えられたパラメータを検証します。</p>
     * <p>[詳 細] パラメータについてはクラス説明を参照して下さい。</p>
     * <p>[備 考] 特にありません。</p>
     * @param args 終了処理に与えられるパラメータを格納した Hashtable
     * @throws ComwareAppInitFinException 不正なパラメータを検出した場合
     */
    protected void validateFinParams(Hashtable args)
        throws ComwareAppInitFinException
    {

        if (!args.containsKey(APP_NAME)) {
            throw new ComwareAppInitFinException(APP_NAME + " is not omissible");
        }

    }

}

/*
 * $Log: EisApplicationInitFin.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
