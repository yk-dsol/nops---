package jp.co.ntt_f.ops.client.support.common;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.base.util.ComUtil;
import jp.co.ntt_f.ops.client.base.util.ComUtilException;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

import com.jacob.com.ComFailException;
import com.jacob.com.Dispatch;
import com.jacob.com.Variant;
//III-V1-5-2 対応 追加開始
import com.jacob.activeX.ActiveXComponent;;
//III-V1-5-2 対応 追加終了

/**
 * <p>[概 要] COMコンポーネントにアクセスするクラスです。</p>
 * <p>[詳 細] JACOBを用い、COMコンポーネントにアクセスします。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1</p>
 * <p>[履 歴] CWK2-0268PT2 対応。
 *            CWK2-0012S後 対応。
 *            2017/06/15 III-V1-5-2 対応。</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.2 $</p>
 * @author 石神 慎也
 * @author 2006/08/29 重井 真 CWK2-0268PT2 故障対応
 * @author 2006/11/10 重井 真 CWK2-0012S後 故障対応
 * @author 2017/06/15 小池 弘幸 III-V1-5-2 変更
 */
public final class ComJacob {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ComJacob.java,v 1.2 2017/06/20 04:56:10 h-koike Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    //CWK2-0268PT2 修正行
    //private static final MessageHandlingHelper MHH = MessageHandlerUtil.getMessageHandlingHelper(ComUtil.class);
    private static final MessageHandlingHelper MHH = MessageHandlerUtil.getMessageHandlingHelper(ComJacob.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 外部からインスタンスを生成することはできません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private ComJacob() {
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
            //return callJacob(progId, method, args);
            // 複数スレッドによる COM コンポーネントの同時実行を防ぐため、
            // グローバルロックを用いた排他制御を行う
            synchronized (ComUtil.class) {
                return callJacob(progId, method, args);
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
     * <p>[概 要] COMコンポーネントのメソッドを呼び出します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 故障カード専用のメソッドです。</p>
     * @param progId プログラムID
     * @param method メソッド名
     * @param args メソッドへの引数
     * @return 呼び出しメソッドの戻り値。戻り値がない場合はnull。
     * @throws IllegalArgumentException 引数がnullの場合（argsを除く）
     * @throws ComUtilException COMコンポーネント通信に失敗した場合
     */
    public static String[] call2(String progId, String method, String[] args)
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
            //return callJacob2(progId, method, args);
            // 複数スレッドによる COM コンポーネントの同時実行を防ぐため、
            // グローバルロックを用いた排他制御を行う
            //CWK2-0012S後 削除行
            //synchronized (ComUtil.class) {
                return callJacob2(progId, method, args);
            //CWK2-0012S後 削除行
            //}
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
     * <p>[概 要] COMコンポーネントのメソッドを呼び出します。</p>
     * <p>[詳 細] JACOBのメソッド呼び出しを使用します。
     * JACOBからの戻り値は以下のようにして、呼び出し元に返却されます。
     * まず、JACOBからの戻り値であるVariantをString配列への変換を試みます。
     * 配列への変換に失敗した場合は、要素数１のString配列を作成し、この中に値をセットして返却します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/15 III-V1-5-2 変更</p>
     * @param progId プログラムID
     * @param method メソッド名
     * @param args メソッドへの引数
     * @return 呼び出しメソッドの戻り値。戻り値がない場合はnull。
     */
    private static String[] callJacob(String progId, String method, String[] args) {

        //III-V1-5-2 対応 変更開始
        //Dispatch comObj = new Dispatch(progId);
        if (MHH.isDebug()) {
            MHH.debug("【DEBUG】COMコンポーネントのメソッド呼び出しを開始します。");
        }
        ActiveXComponent comObj = new ActiveXComponent(progId);
        //III-V1-5-2 対応 変更終了
        try {
            // メソッド呼び出し
            Variant v;
            if (args == null) {
                // 引数なし
                v = Dispatch.call(comObj, method);
            } else {
                // 引数あり
                v = Dispatch.callN(comObj, method, args);
            }

            String[] ret = null;

            if (!v.isNull()) {
                try {
                    // 戻り値をStringの配列に変換
                    ret = v.toSafeArray().toStringArray();
                    if (MHH.isDebug()) {
                        MHH.debug("VBからの戻り値は配列です。");
                    }
                } catch (Exception e) {
                    // 配列でなかった場合
                    ret = new String[1];
                    ret[0] = v.toString();
                    if (MHH.isDebug()) {
                        MHH.debug("VBからの戻り値は配列ではありません。");
                    }
                }
            }
            return ret;
        } finally {
            if (MHH.isDebug()) {
                MHH.debug("Comオブジェクトのリソースを開放。");
            }
            comObj.safeRelease();

            //CWK2-0012S後 追加行
            waitCurrentThread();
        }
    }

    /**
     * <p>[概 要] COMコンポーネントのメソッドを呼び出します。</p>
     * <p>[詳 細] JACOBのメソッド呼び出しを使用します。</p>
     * <p>[備 考] 故障カード専用のメソッドです。
     * パラメータ領域に対して、メソッドの戻り値を設定します。</p>
     * @param progId プログラムID
     * @param method メソッド名
     * @param args メソッドへの引数
     * @return 呼び出しメソッドの戻り値。戻り値がない場合はnull。
     * @throws Exception 例外発生時
     */
    private static String[] callJacob2(String progId, String method, String[] args) throws Exception {

        Dispatch comObj = new Dispatch(progId);
        try {
            Variant v;          // JACOB 戻り値
            Variant[] vList;    // JACOB用 引数
            Variant vWork;      // 引数用のワーク
            List lstReturn;     // 戻り値
            String strDummy;    // 引数が空の場合の置き換え文字列

            // Variantの配列に値を設定する。(putStringRef()を使用する)
            List lstVariant = new ArrayList();
            for (int i = 0; i < args.length; i++) {
                vWork = new Variant();

                if (args[i] == null) {
                    strDummy = new String("");
                    vWork.putStringRef(strDummy);
                } else {
                    vWork.putStringRef(args[i]);
                }
                lstVariant.add(vWork);
            }
            vList = (Variant[])lstVariant.toArray(new Variant[0]);

            v = Dispatch.invokev(comObj, method, 3, vList, new int[vList.length]);

            // パラメータに結果引数を追加する。(配列24番目)
            lstReturn = new ArrayList(Arrays.asList(vList));
            lstReturn.add(v);
            vList = (Variant[])lstReturn.toArray(new Variant[0]);

            // Variant型の配列を String型の配列に型を変換する。
            return formatString(vList);

        } finally {
            if (MHH.isDebug()) {
                MHH.debug("Comオブジェクトのリソースを開放。");
            }
            comObj.safeRelease();

            //CWK2-0012S後 追加行
            waitCurrentThread();
        }
    }

    /**
     * <p>[概 要] 指定された Variant配列 を String配列に変換する。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param v Variant型配列
     * @return String型配列
     */
    private static String[] formatString(Variant[] v) {
        List lstReturn = new ArrayList();
        if (v == null || v.length <= 0) {
            // 引数が不正です。
            return null;
        }
        for (int i = 0; i < v.length; i++) {
            lstReturn.add(v[i].toString());
        }
        return (String[])lstReturn.toArray(new String[0]);
    }

    /**
     * <p>[概 要] システム定数マップで指定された時間だけ
     *            現在のスレッドを待機させます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0012S後 対応により追加。</p>
     */
    private static void waitCurrentThread() {

        long waitTime = ComUtil.getWaitTime();

        if (waitTime > 0L) {
            try {
                Thread.sleep(waitTime);
            } catch (InterruptedException irEx) {
                Thread.currentThread().interrupt();
            }
        }

    }

}

/*
 * $Log: ComJacob.java,v $
 * Revision 1.2  2017/06/20 04:56:10  h-koike
 * III-V1-5-2 その他MaRIA改善：コーディング完了
 *
 */
