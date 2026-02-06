package jp.co.ntt_f.ops.client.base.util;

import com.jacob.com.ComFailException;

import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

//CWK2-0012S後 追加開始
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMap;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMapKeys;
//CWK2-0012S後 追加終了

/**
 * <p>[概 要] COMコンポーネントにアクセスするクラスです。</p>
 * <p>[詳 細] Java-COM Bridgeを用い、COMコンポーネントにアクセスします。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] CWK2-0268PT2 対応。
 *            CWK2-0012S後 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 藤本 薫
 * @author 2006/08/29 重井 真 CWK2-0268PT2 故障対応
 * @author 2006/11/10 重井 真 CWK2-0012S後 故障対応
 */
public final class ComUtil {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ComUtil.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil.getMessageHandlingHelper(ComUtil.class);

    //CWK2-0012S後 追加開始
    /**
     * プライベートロックです。
     */
    private static final Object WAIT_TIME_LOCK = new Object();

    /**
     * COM 呼び出し後の待機時間のデフォルト値です。
     */
    private static final long DEFAULT_WAIT_TIME = 0L;

    /**
     * COM 呼び出し後の待機時間です。
     */
    private static long WAIT_TIME = Long.MIN_VALUE;
    //CWK2-0012S後 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 外部からインスタンスを生成することはできません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private ComUtil() {
    }


    /**
     * <p>[概 要] COMコンポーネントのメソッドを呼び出します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param progId プログラムID
     * @param method メソッド名
     * @return 呼び出しメソッドの戻り値。戻り値がない場合はnull。
     * @throws IllegalArgumentException 引数がnullの場合
     * @throws ComUtilException COMコンポーネント通信に失敗した場合
     */
    public static String[] call(String progId, String method) throws ComUtilException {

        return call(progId, method, null);
    }


    /**
     * <p>[概 要] COMコンポーネントのメソッドを呼び出します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param progId プログラムID
     * @param method メソッド名
     * @param args メソッドへの引数
     * @return 呼び出しメソッドの戻り値。戻り値がない場合はnull。
     * @throws IllegalArgumentException 引数がnullの場合（argsを除く）
     * @throws ComUtilException COMコンポーネント通信に失敗した場合
     */
    public static String[] call(String progId, String method, String[] args)
                                           throws ComUtilException {

        if (MHH.isDebug()) {
            StringBuffer buffer = new StringBuffer();
            MHH.debug("【COMコンポーネントにアクセスを開始します】");
            MHH.debug("【プログラムID】：" + progId);
            MHH.debug("【メソッド名】：" + method);
            if (args != null) {
                for (int i = 0; i < args.length; i++) {
                    buffer.append(" args[");
                    buffer.append(i);
                    buffer.append("] = ");
                    buffer.append(args[i]);
                }
            } else {
                buffer.append(" args[] =");
                buffer.append(args);
            }
            MHH.debug("【メソッドへの引数】：" + buffer);
        }

        // 引数チェック
        if (progId == null || progId.trim().equals("")
            || method == null || method.trim().equals("")) {
            throw new IllegalArgumentException();
        }

        try {
            //CWK2-0268PT2 修正開始
            // JACOBを使用
            //ComJacob jacob = new ComJacob();
            //return jacob.call(progId, method, args);
            // 複数スレッドによる COM コンポーネントの同時実行を防ぐため、
            // グローバルロックを用いた排他制御を行う
            synchronized (ComUtil.class) {
                //CWK2-0012S後 修正行
                //ComJacob jacob = new ComJacob();
                ComJacob jacob = new ComJacob(getWaitTime());
                return jacob.call(progId, method, args);
            }
            //CWK2-0268PT2 修正終了
        } catch (ComFailException e) {
            if (MHH.isDebug()) {
                MHH.debug("【Err.Number変換前】：" + e.getHResult());
                MHH.debug("【Err.Number変換後】：" + String.valueOf(e.getHResult() + 2146828288));
                MHH.debug("【エラーメッセージ】：" + e.getMessage());
            }
            throw new ComUtilException(e.getMessage(), e, e.getHResult());
        } catch (Exception e) {
            throw new ComUtilException(e.getMessage(), e);
        }

    }

    /**
     * <p>[概 要] COM 呼び出し後の待機時間を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0012S後 対応により追加。</p>
     * @return 待機時間
     */
    public static long getWaitTime() {

        long waitTime = 0L;

        // システム定数マップからの取得は最初の１回だけとし、取得した待機時間は
        // static 変数にキャッシュする。２回目以降の呼び出しでは static 変数に
        // キャッシュされた値をそのまま返す
        synchronized (WAIT_TIME_LOCK) {
            if (WAIT_TIME == Long.MIN_VALUE) {   
                String s = AdhocConfigMap.get(AdhocConfigMapKeys.WAIT_AFTER_COM_INVOCATION);
                waitTime = DEFAULT_WAIT_TIME;

                try {
                    waitTime = Long.parseLong(s);
                } catch (NumberFormatException numEx) {
                    // 例外発生時はデフォルト値を返すので何もしない
                }

                if (waitTime < 0L) {
                    waitTime = DEFAULT_WAIT_TIME;
                }

                WAIT_TIME = waitTime;
            } else {
                waitTime = WAIT_TIME;
            }
        }

        return waitTime;

    }

}


/*
 * $Log: ComUtil.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */