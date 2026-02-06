package jp.co.ntt_f.ops.base.services.rmi.switchback;

/**
 * <p>[概 要] 監視サーバ切戻処理の実行を監視サーバに対して直接要求するための
 *            リモートオブジェクトです。</p>
 * <p>[詳 細] 基本的に監視サーバ切戻処理は通信サーバを介して実行する必要が
 *            ありますが、アプリケーション入替など一部の特殊な状況ではこの
 *            リモートオブジェクトを介して監視サーバ切戻処理を実行します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッドセーフ - このクラスのインスタンスは可変ですが、
 *            全てのメソッドが複数のスレッドから並行して使用できるよう
 *            十分な内部での同期を含んでいます。外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] CWK2-0241PT2 対応により追加。</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/06/23 重井 真 初版
 */
public class MonitoringSwitchbackImitatorRMI implements ISwitchbackManagerRMI {

    /**
     * 履歴情報格納変数です。
     */
    private String rcsid = "$Id: MonitoringSwitchbackImitatorRMI.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 監視サーバ切戻処理を実行するコンポーネントです。
     */
    private SwitchbackManager sdChangeManager = new SwitchbackManager("KNS");

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public MonitoringSwitchbackImitatorRMI() {
    }

    /**
     * <p>[概 要] 監視サーバ切戻処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param reqMsg サーバ切戻要求電文
     * @return サーバ切戻応答電文
     */
    public ResSwitchbackBO change(ReqSwitchbackBO reqMsg) {
        ResSwitchbackBO resMsg = new ResSwitchbackBO();
        sdChangeManager.doMain(reqMsg, resMsg);
        return resMsg;
    }

}

/*
 * $Log: MonitoringSwitchbackImitatorRMI.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
