package jp.co.ntt_f.ops.operation.common.util.misc;

import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] XMLへの変換の際に使用するクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/4/14 CWK2-0284PT 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 山中 泉
 * @author 2006/4/14 藤本 薫 CWK2-0284PT バグ修正
 */
public final class XmlChgUtil {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: XmlChgUtil.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(XmlChgUtil.class);

    // CWK2-0284PT 追加開始
    /**
     * 不正電文受信のメッセージIDです。
     */
    private static final String ERR_ABNORMAL_MSG_RECEIPT = "LZ00105";
    // CWK2-0284PT 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private XmlChgUtil() {
    }

    /**
     * <p>[概 要] 対象データを形式ごとに分割し、リストにして返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param data 対象データ
     * @param functionName 実行機能名
     * @param userId ユーザID
     * @return リスト
     * @throws EscapeBusinessComponentException 処理に失敗した場合
     */
    // CWK2-0284PT 修正開始
    // public static List getFormatList(String data) {
    public static List getFormatList(String data, String functionName, String userId)
                                                throws EscapeBusinessComponentException {
    // CWK2-0284PT 修正終了

        List list = new ArrayList();
        int count = 0;
        try {
            while (count < data.getBytes("MS932").length) {
                String format = new String (data.getBytes("MS932"), count, 1, "MS932");
                String info = null;
                if (format.equals("1")) {
                    info = new String(data.getBytes("MS932"), count, 11,
                                    "MS932");
                    count = count + 11;
                } else if (format.equals("2")) {
                    info = new String(data.getBytes("MS932"), count, 4,
                                    "MS932");
                    count = count + 4;
                } else if (format.equals("3")) {
                    info = new String(data.getBytes("MS932"), count, 10,
                                    "MS932");
                    count = count + 10;
                } else if (format.equals("4")) {
                    int size = Integer.parseInt(new String (data.getBytes("MS932"), count + 1, 2, "MS932"));
                    info = new String(data.getBytes("MS932"), count, size + 3,
                                    "MS932");
                    count = count + size + 3;
                } else if (format.equals("5")) {
                    info = new String(data.getBytes("MS932"), count, 20,
                                    "MS932");
                    count = count + 20;
                } else if (format.equals("6")) {
                    int size = Integer.parseInt(new String (data.getBytes("MS932"), count + 1, 2, "MS932"));
                    info = new String(data.getBytes("MS932"), count, size + 3,
                                    "MS932");
                    count = count + size + 3;
                // CWK2-0284PT 追加開始
                } else {
                    // 不正な形式の場合
                    // エラーログ出力
                    writeErrorLogMsg(functionName, userId, ERR_ABNORMAL_MSG_RECEIPT, null);
                    throw new EscapeBusinessComponentException();
                // CWK2-0284PT 追加終了
                }

                list.add(info);
            }
        } catch (UnsupportedEncodingException e) {
            // 起こらない
            if (MHH.isDebug()) {
                MHH.debug("あり得ないデータが入力されている");
            }
        }
        return list;
    }

    /**
     * <p>[概 要] 文字列のバイト数を返します。</p>
     * <p>[詳 細] 文字エンコーディングはMS932です</p>
     * <p>[備 考] 特にありません。</p>
     * @param s 文字列
     * @return 文字列のバイト数
     */
    public static int lengthByte(String s) {
        int length = 0;
        try {
            // 仕様変更になりました。2倍して全角設定してます。
            length = (s.getBytes("MS932").length) / 2;
        } catch (UnsupportedEncodingException e) {
            // 起こりえないので処理しない
        }
        return length;
    }

    /**
     * <p>[概 要] エラーログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0284PT対応により追加。</p>
     * @param functionName 実行機能名
     * @param userId ユーザID
     * @param msgCode メッセージコード
     * @param msgValue メッセージ
     */
    private static void writeErrorLogMsg(String functionName, String userId, String msgCode, Object[] msgValue) {

        ErrorLogHelper logHelper = new ErrorLogHelper();
        logHelper.setExecutorName(functionName);
        logHelper.setUserId(userId);
        logHelper.setMessageId(msgCode);
        logHelper.setMessageValues(msgValue);
        logHelper.writeLog();
    }
}

/*
 * $Log: XmlChgUtil.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
