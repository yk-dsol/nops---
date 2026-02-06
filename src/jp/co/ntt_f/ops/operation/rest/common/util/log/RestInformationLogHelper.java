package jp.co.ntt_f.ops.operation.rest.common.util.log;

import jp.co.ntt_f.ops.base.util.log.LogType;
import jp.co.nttcom.parts.io.MessageHandler;

/**
 * <p>[概 要] REST情報ログを出力するためのヘルパークラスです。</p>
 * <p>[詳 細] オブジェクトのフィールドに設定された内容から情報ログを出力します。
 *            このクラスの利用者は以下のフィールドに値を設定後、writeLog メソッドを
 *            実行して下さい。</p>
 * <ul>
 * <li>実行機能名</li>
 * <li>ユーザ ID</li>
 * <li>メッセージ ID</li>
 * <li>メッセージのプレースホルダに埋め込む値（任意）</li>
 * </ul>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1</p>
 * <p>Copyright(c) 2021 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision$</p>
 * @author 竹田 徳幸
 */
public class RestInformationLogHelper extends AbstractRestLogHelper {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id$";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public RestInformationLogHelper() {
        super();
        logLevel = MessageHandler.INFO;
        logType = LogType.INFORMATION;
    }
}

/*
 * $Log$
 */
