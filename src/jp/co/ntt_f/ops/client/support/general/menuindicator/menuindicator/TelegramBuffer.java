package jp.co.ntt_f.ops.client.support.general.menuindicator.menuindicator;

import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 電文格納領域を定義します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 葛西 孝史
 */
public final class TelegramBuffer {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TelegramBuffer.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(TelegramBuffer.class);

    /**
     * 保持する電文配列です。
     */
    private String[] value = null;

    /**
     * 電文のコピー格納用配列です。
     */
    private String[] workValue = null;

    /**
     * このクラスの唯一のインスタンスです。
     */
    private static TelegramBuffer buf;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private TelegramBuffer() {
    }

    /**
     * <p>[概 要] このクラスのインスタンスを返します。</p>
     * <p>[詳 細] このクラスのインスタンスはこのメソッドでのみ取得可能です。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このクラスのインスタンス
     */
    public static synchronized TelegramBuffer getInstance() {
        if (buf == null) {
            buf = new TelegramBuffer();
        }
        return buf;
    }

    /**
     * <p>[概 要] ワークエリアの値を更新し、
     *     電文送信制御を別スレッドで起動します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param v 設定する電文情報
     */
    public  void putValue(String[] v) {

        /*
         * ワークエリアの更新
         */
        synchronized (this) {
            if (value != null) {
                // 保持エリアがクリアされていない場合

                // 作業用一時電文保持変数
                StringBuffer tmpValue = new StringBuffer();

                // 現在保持されている電文と新たに渡された電文を一文字ずつ比較する
                for (int i = 0; i < value[0].length(); i++) {
                    tmpValue.append(v[0].charAt(i) == '1' || value[0].charAt(i) == '1'
                        ? "1" : "0");
                }

                // ワークエリアを更新
                value = new String[]{tmpValue.toString()};

            } else {
                // 保持エリアがクリアされていたならば、新しい電文で上書き
                value = v;
            }

        }
        if (MHH.isDebug()) {
            MHH.debug("ＶＢ送信電文が設定されました。=> " + value[0]);
        }

        /*
         * 電文送信スレッドを起動
         */
        TelegramSendManager t = new TelegramSendManager();
        t.start();
    }

    /**
     * <p>[概 要] 保持していた値を取得し、ワークエリアをクリアします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 保持していた電文情報
     */
    public synchronized String[] getValue() {
        if (value == null) {
            workValue = null;
        } else {
            // deepコピーします。
            workValue = new String[value.length];
            for (int i = 0; i < value.length; i++) {
                workValue[i] = new String(value[i]);
            }
        }
        // 保持エリアをクリアします。
        value = null;
        return workValue;
    }
}

/*
 * $Log: TelegramBuffer.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */