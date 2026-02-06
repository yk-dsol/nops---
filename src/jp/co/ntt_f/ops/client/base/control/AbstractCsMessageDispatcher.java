package jp.co.ntt_f.ops.client.base.control;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.base.net.CommunicationClient;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.services.control.IRaspberryInitializer;


/**
 * <p>[概 要] CS 間メッセージのディスパッチャーの骨格実装です。</p>
 * <p>[詳 細] リスナーの登録及び実行を行います。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 西村 正英
 */
public abstract class AbstractCsMessageDispatcher implements ICsMessageDispatcher {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AbstractCsMessageDispatcher.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(AbstractCsMessageDispatcher.class);

    /**
     * リスナーリストです。
     */
    private List listenerList = Collections.synchronizedList(new ArrayList());


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected AbstractCsMessageDispatcher() {
    }


    /**
     * <p>[概 要] CS 間メッセージのリスナーを登録します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param listener CS 間メッセージのリスナー
     */
    public final void addCsMessageListener(ICsMessageListener listener) {

        // リスナーリストに登録
        listenerList.add(listener);

    }


    /**
     * <p>[概 要] 指定された CS 間メッセージのリスナーを削除します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param listener CS 間メッセージのリスナー
     */
    public final void removeCsMessageListener(ICsMessageListener listener) {

        // リスナーリストから削除
        listenerList.remove(listener);

    }


    /**
     * <p>[概 要] 登録されている CS 間メッセージの全リスナーを実行します。</p>
     * <p>[詳 細] メッセージ受信時に実行します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param message メッセージ
     */
    public final void dispatch(ICsMessage message) {

        // メッセージを判定
        if (message == null) {
            return;
        }

        // デバック出力の場合
        if (MHH.isDebug()) {
            MHH.debug(message.toString());
        }

        // リスナーリストを同期保護(synchronized ブロック)
        synchronized (listenerList) {
            // リスナーリストの反復子を設定
            Iterator i = listenerList.iterator();
            while (i.hasNext()) {
                // 登録されている CS 間メッセージのリスナーを実行
                ((ICsMessageListener)i.next()).csMessageArrived(message);
            }
        }

    }


    /**
     * <p>[概 要] 初期処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param args 初期処理に与えられたパラメータを格納した Hashtable
     */
    public final void initialize(Hashtable args) {
        // パターンリスト
        List patternList = new ArrayList();
        // キー単位の反復子を設定
        Iterator it = args.keySet().iterator();

        while (it.hasNext()) {
            // キーを設定
            String key = (String)it.next();
            // キーがコンフィグパス以外の場合
            if (!key.equals(IRaspberryInitializer.CONFIG_PATH_KEY)) {
                // 指定キーで値を取り出し設定
                String regex = (String)args.get(key);
                // 値をパターンにコンパイル
                Pattern pattern = Pattern.compile(regex);
                // パターンリストにパターンを登録
                patternList.add(pattern);
            }
        }

        // 通信クライアントのディスパッチパターンに登録
        CommunicationClient.getInstance().addDispatchPattern(this, patternList);
    }

}


/*
 * $Log: AbstractCsMessageDispatcher.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */