package jp.co.ntt_f.ops.mediation.base.services.control;

import jp.co.ntt_f.ops.base.services.control.AbstractMainProcess;
import jp.co.ntt_f.ops.mediation.base.constants.MediationServerConstants;

/**
 * <p>[概 要] 通信サーバのメイン処理を実装します。</p>
 * <p>[詳 細] AbstractMainProcess のクラス説明を参照して下さい。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスは main メソッドのみ定義するため、
 *            特にスレッド安全性に関する考慮は行っていません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 */
public final class MediationServer extends AbstractMainProcess {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MediationServer.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 設定ファイルのファイル名です。
     */
    private static final String CONFIG_FILE = "MediationServerInitFin.xml";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス化を禁止します。</p>
     */
    private MediationServer() {
    }

    /**
     * <p>[概 要] アプリケーション名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return アプリケーション名
     */
    protected String getApplicationName() {
        return MediationServerConstants.SERVER_APP_NAME;
    }

    /**
     * <p>[概 要] 設定ファイル名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設定ファイル名
     */
    protected String getConfigFileName() {
        return CONFIG_FILE;
    }

    /**
     * <p>[概 要] 通信サーバのメイン処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param args コマンドライン引数を格納した配列
     */
    public static void main(String[] args) {
        MediationServer server = new MediationServer();
        server.doMain(args);
    }

}

/*
 * $Log: MediationServer.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
