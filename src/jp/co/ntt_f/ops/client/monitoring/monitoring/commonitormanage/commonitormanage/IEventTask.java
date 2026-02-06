package jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage;


/**
 * <p>[概 要] 監視画面管理から画面などに通知するイベント処理をワーカスレッドで実行させる為の
 *            インターフェースです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大畑 康一
 */
public interface IEventTask {

    /**
     * 履歴情報格納変数です。
     */
    String rcsid = "$Id: IEventTask.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * <p>[概 要] ワーカスレッドで実行する処理を実装します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void execute();
}

/*
 * $Log: IEventTask.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
