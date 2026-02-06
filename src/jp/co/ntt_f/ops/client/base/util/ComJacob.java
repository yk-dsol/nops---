package jp.co.ntt_f.ops.client.base.util;

import com.jacob.com.Dispatch;
import com.jacob.com.Variant;


/**
 * <p>[概 要] COMコンポーネントにアクセスするクラスです。</p>
 * <p>[詳 細] JACOBを用い、COMコンポーネントにアクセスします。</p>
 * <p>[備 考] ComUtilクラス以外から使用しないでください。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] CWK2-0012S後 対応。</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * @author 藤本 薫
 * @author 2006/11/10 重井 真 CWK2-0012S後 故障対応
 */
class ComJacob {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ComJacob.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    //CWK2-0012S後 追加開始
    /**
     * COM 呼び出し後の待機時間です。
     */
    private final long waitTime;
    //CWK2-0012S後 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0012S後 対応により追加。</p>
     * @param newWaitTime COM 呼び出し後の待機時間
     */
    ComJacob(long newWaitTime) {
        waitTime = newWaitTime;
    }

    /**
     * <p>[概 要] COMコンポーネントのメソッドを呼び出します。</p>
     * <p>[詳 細] JACOBのメソッド呼び出しを使用します。</p>
     * <p>[備 考] ComUtilクラス以外から使用しないでください。</p>
     * @param progId プログラムID
     * @param method メソッド名
     * @param args メソッドへの引数
     * @return 呼び出しメソッドの戻り値。戻り値がない場合はnull。
     */
    protected String[] call(String progId, String method, String[] args) {

        Dispatch comObj = new Dispatch(progId);

        try{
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
                // 戻り値をStringの配列に変換
                ret = v.toSafeArray().toStringArray();
            }
            return ret;
        } finally {
            comObj.safeRelease();

            //CWK2-0012S後 追加開始
            if (waitTime > 0L) {
                try {
                    Thread.sleep(waitTime);
                } catch (InterruptedException irEx) {
                    Thread.currentThread().interrupt();
                }
            }
            //CWK2-0012S後 追加終了
        }

    }

}


/*
 * $Log: ComJacob.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */