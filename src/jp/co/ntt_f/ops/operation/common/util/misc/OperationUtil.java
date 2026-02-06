package jp.co.ntt_f.ops.operation.common.util.misc;

import java.util.StringTokenizer;

/**
 * <p>[概 要] 業務サーバで使用するユーティリティメソッドコレクションです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッドセーフ - このクラスは static メソッドのみ提供しますが、
 *            全てのメソッドが複数のスレッドから並行して使用できるよう
 *            十分な内部での同期を含んでいます。外部での同期は必要ありません。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1</p>
 * <p>Copyright(c) 2021 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision$</p>
 * @author 陳 ろ
 */
public final class OperationUtil {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id$";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private OperationUtil() {
    }

    /**
     * <p>[概 要] IPアドレスをゼロ埋めして返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ipaddress IPアドレス
     * @return 編集済IPアドレス
     */
    public static String getZeroFillIpaddress(String ipaddress) {

        // トークン編集用バッファ領域
        StringBuffer token;
        // IPアドレス編集用バッファ領域
        StringBuffer sbip = new StringBuffer("");
        // StringTokenizerオブジェクトの生成
        StringTokenizer stip = new StringTokenizer(ipaddress, ".");

        // IPアドレスの編集
        while (stip.hasMoreTokens()) {
            token = new StringBuffer("");
            token.append(stip.nextToken());
            int fillLength = 3 - token.length();

            // トークンの編集
            for (int fillLoop = 0; fillLoop < fillLength; fillLoop++) {
                token.insert(0, "0");
            }

            // ドット編集
            sbip.append(".");
            sbip.append(token.toString());
        }

        // 先頭のドットを削除する
        sbip.deleteCharAt(0);
        return sbip.toString();
    }
}

/*
 * $Log$
 */