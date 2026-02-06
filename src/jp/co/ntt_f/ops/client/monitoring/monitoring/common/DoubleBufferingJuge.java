package jp.co.ntt_f.ops.client.monitoring.monitoring.common;

import jp.co.ntt_f.ops.base.services.control.AdhocConfigMap;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMapKeys;

/**
 * <p>[概 要] ダブルバッファリングを行うかどうかを判定します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッドセーフ - このクラスは static メソッドのみ提供しますが、
 *            全てのメソッドが複数のスレッドから並行して使用できるよう
 *            十分な内部での同期を含んでいます。外部での同期は必要ありません。</p>
 * <p>[環 境] JavaSE6, Raspberry 1.3.7</p>
 * <p>[履 歴] 2012/02/06 II-V1-5(Mantis620) 追加</p>
 * <p>Copyright(c) 2005,2012 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 西村 正英
 * @author 2012/02/06 轟 鉄也 II-V1-5(Mantis620) 追加
 */
public final class DoubleBufferingJuge {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: DoubleBufferingJuge.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    // II-V1-5(Mantis620)追加開始
    /**
     * ダブルバッファリングされた 1 行中りの描画時間 ( ミリ秒 )を取得するキー文字列
     */
    private static final String BUFFERED_ADD_ROW_MSEC = "_BUFFERED_ADD_ROW_MSEC";

    /**
     * ダブルバッファリングされた 1 行中りの描画時間 ( ミリ秒 )を取得するキー文字列
     */
    private static final String USUALLY_ADD_ROW_MSEC = "_USUALLY_ADD_ROW_MSEC";
    //  II-V1-5(Mantis620)追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private DoubleBufferingJuge() {
    }

    /**
     * <p>[概 要] ダブルバッファリングを行うかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param tableRowCount      テーブルの行グループ数
     * @param alarmInfoListCount 警報情報リスト数
     * @return ダブルバッファリングを行うなら true、そうでなければ false
     */
    public static boolean isDoubleBuffering(int tableRowCount, int alarmInfoListCount) {

        // ダブルバッファリングされた 1 行中りの描画時間 ( ミリ秒 )
        int bufferedAddRowMsec = Integer.parseInt(AdhocConfigMap.get(AdhocConfigMapKeys.BUFFERED_ADD_ROW_MSEC));
        // 通常時の 1 行中りの描画時間 ( ミリ秒 )
        int usuallyAddRowMsec = Integer.parseInt(AdhocConfigMap.get(AdhocConfigMapKeys.USUALLY_ADD_ROW_MSEC));
        // 画面へダブルバッファリングで描画した際に想定される時間
        long doubleBufferingTime = (tableRowCount * bufferedAddRowMsec);
        // 一行単位でテーブルを更新(行の追加、更新、削除)した際に想定される時間
        long eachRowsUpdate = (usuallyAddRowMsec * alarmInfoListCount);

        // ダブルバッファリングを行う場合
        if (doubleBufferingTime < eachRowsUpdate) {

            return true;
        }

        return false;
    }

    /**
     * <p>[概 要] ダブルバッファリングを行うかどうかを返します。</p>
     *            各画面毎の個別設定値を用いる場合に使用するメソッドです。
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2012/02/06 II-V1-5(Mantis620)追加</p>
     * @param tableRowCount      テーブルの行グループ数
     * @param alarmInfoListCount 警報情報リスト数
     * @param gamenId 画面ID
     * @return ダブルバッファリングを行うなら true、そうでなければ false
     */
    public static boolean isDoubleBuffering(int tableRowCount, int alarmInfoListCount, String gamenId) {

        // ダブルバッファリングされた 1 行中りの描画時間 ( ミリ秒 )を取得するキー項目
        String bufferAddRowKeys = gamenId +  BUFFERED_ADD_ROW_MSEC;
        // 通常時の 1 行中りの描画時間 ( ミリ秒 )を取得するキー項目
        String usuallyAddRowKeys = gamenId + USUALLY_ADD_ROW_MSEC;

        // 指定された画面IDに対する個別の設定値が存在しない場合、既存の共通値を適用する。
        if (AdhocConfigMap.get(bufferAddRowKeys) == null
                || AdhocConfigMap.get(usuallyAddRowKeys) == null) {
            isDoubleBuffering(tableRowCount, alarmInfoListCount);
        }
        // ダブルバッファリングされた 1 行中りの描画時間 ( ミリ秒 )
        int bufferedAddRowMsec = Integer.parseInt(AdhocConfigMap.get(bufferAddRowKeys));

        // 通常時の 1 行中りの描画時間 ( ミリ秒 )
        int usuallyAddRowMsec = Integer.parseInt(AdhocConfigMap.get(usuallyAddRowKeys));
        // 画面へダブルバッファリングで描画した際に想定される時間
        long doubleBufferingTime = (tableRowCount * bufferedAddRowMsec);
        // 一行単位でテーブルを更新(行の追加、更新、削除)した際に想定される時間
        long eachRowsUpdate = (usuallyAddRowMsec * alarmInfoListCount);

        // ダブルバッファリングを行う場合
        if (doubleBufferingTime < eachRowsUpdate) {
            return true;
        }
        return false;
    }
}

/*
 * $Log: DoubleBufferingJuge.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */