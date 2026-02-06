package jp.co.ntt_f.ops.client.monitoring.monitoring.common;

import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.common.util.misc.MenuIndicatorUtil;
import jp.co.ntt_f.ops.common.constants.OpsSbtCdConstants;

/**
 * <p>[概 要] 初期ロード中判定処理を行ないます。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/3/13 CWK2-0259 PT 対応により追加。</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/3/13 橋本 浩一 初版
 */
public final class InitialLoadUtil {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: InitialLoadUtil.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * このクラスの唯一のインスタンスです。
     */
    private static InitialLoadUtil thisInstance = new InitialLoadUtil();

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 外部からのインスタンス化を禁止します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private InitialLoadUtil() {
    }

    /**
     * <p>[概 要] このクラスのインスタンスを返します。</p>
     * <p>[詳 細] このクラスのインスタンスはこのメソッドでのみ取得可能です。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このクラスのインスタンス
     */
    public static InitialLoadUtil getInstance() {
        return thisInstance;
    }

    /**
     * <p>[概 要] 初期ロード中判定処理を行います。</p>
     * <p>[詳 細] 呼び出し元に初期ロード中かどうかを返します。</p>
     * <p>[備 考] 東西以外を表す東西OPC識別CDだった場合初期ロード中とみなしtrueを返します。</p>
     * @param clientInfo 端末共通情報
     * @param menuInfo メニューインジケータ情報
     * @return true:初期ロード中である false:初期ロード中でない
     */
    public boolean isInitialLoad(
            ClientCommonInfo clientInfo,
            MenuIndicatorUtil menuInfo) {
        // 全国端末の場合
        if (clientInfo.isAllAreasClient()) {
            // 東パス、西パスのいずれかの初期ロードフラグで判定を行なう
            if (menuInfo.getEastInitialLoadFlg()
                    || menuInfo.getWestInitialLoadFlg()) {
                return true;
            }
        // 全国端末でない場合
        } else {
            // 接続先 OPC 区分が東OPC
            if (String.valueOf(OpsSbtCdConstants.EAST)
                    .equals(clientInfo.getConnOpcKbn())) {
                // 東パスの初期ロードフラグで判定を行なう
                if (menuInfo.getEastInitialLoadFlg()) {
                    return true;
                }
            // 接続先 OPC 区分が西OPC
            } else if (String.valueOf(OpsSbtCdConstants.WEST)
                    .equals(clientInfo.getConnOpcKbn())) {
                // 西パスの初期ロードフラグで判定を行なう
                if (menuInfo.getWestInitialLoadFlg()) {
                    return true;
                }
            // 以外を表す東西OPC識別CDだった場合
            } else {
                // 初期ロード中とみなし抑止させるためにtrueを返す
                return true;
            }
        }
        return false;
    }
}

/*
 * $Log: InitialLoadUtil.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
