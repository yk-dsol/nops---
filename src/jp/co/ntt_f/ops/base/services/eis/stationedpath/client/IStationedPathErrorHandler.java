package jp.co.ntt_f.ops.base.services.eis.stationedpath.client;

/**
 * <p>[概 要] 常駐パスエラーハンドラのインターフェースです。</p>
 * <p>[詳 細] 常駐パスによる電文送受信におけるエラー発生の通知を受け取るための
 *            インターフェースです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 */
public interface IStationedPathErrorHandler {

    /**
     * 履歴情報格納変数です。
     */
    String rcsid = "$Id: IStationedPathErrorHandler.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * <p>[概 要] 電文送受信におけるエラー発生の通知を受け取ります。</p>
     * <p>[詳 細] 常駐パスはこのコールバックを使って常駐パスによる電文送受信で
     *            エラーが発生したことを通知します。</p>
     * <p>[備 考] (以下を参照)</p>
     * <ol type="1">
     * <li>常駐パスがこのコールバックを使う際には例外処理を行わないため、
     *     このメソッドから例外（実行時例外も含む）をスローしないように
     *     実装する必要がある点に注意して下さい。</li>
     * <li>常駐パスはこのメソッドでの処理が非同期に実行されることを前提としているため、
     *     このメソッドに時間のかかる処理を実装してはならない点に注意して下さい。</li>
     * <li>常駐パスはこのメソッドでの処理が常駐パスとの同期を伴わないことを
     *     前提としているため、このメソッドに常駐パスとの同期を伴う処理を実装しては
     *     ならない点に注意して下さい。</li>
     * </ol>
     * @param clientId 常駐パスのクライアント ID
     * @param e 常駐パスによる電文送受信で発生した例外
     */
    void handleError(String clientId, Exception e);

}

/*
 * $Log: IStationedPathErrorHandler.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
