package jp.co.ntt_f.ops.base.util.log;

import jp.co.nttcom.parts.io.MessageHandler;

/**
 * <p>[概 要] 警告ログを出力するためのヘルパークラスです。</p>
 * <p>[詳 細] オブジェクトのフィールドに設定された内容から警告ログを出力します。
 *            このクラスの利用者は以下のフィールドに値を設定後、writeLog メソッドを
 *            実行して下さい。</p>
 * <ul>
 * <li>実行機能名</li>
 * <li>ユーザ ID</li>
 * <li>メッセージ ID</li>
 * <li>メッセージのプレースホルダに埋め込む値（任意）</li>
 * <li>警告ログの出力原因となった例外</li>
 * </ul>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 */
public class WarningLogHelper extends ErrorLogHelper {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: WarningLogHelper.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public WarningLogHelper() {
        super();
        logLevel = MessageHandler.WARNING;
        logType = LogType.WARNING;
    }

}

/*
 * $Log: WarningLogHelper.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
