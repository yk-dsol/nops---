package jp.co.ntt_f.ops.client.monitoring.monitoring.common;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.AbstractAlarmCacheReader;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 警報キャッシュの東西ＯＰＣ識別マップ参照処理クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 服部 真一
 */
public final class OpcInfoMapCacheReader extends AbstractAlarmCacheReader {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: OpcInfoMapCacheReader.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
            .getMessageHandlingHelper(OpcInfoMapCacheReader.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public OpcInfoMapCacheReader() {
    }

    /**
     * <p>[概 要] 警報キャッシュの参照処理を実行します。</p>
     * <p>[詳 細] 警報キャッシュから東西ＯＰＣ識別マップを取得し、取得した
     *            データを各監視画面で使用する東西ＯＰＣ識別マップのコレクションに格納して返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newReadHelper 警報キャッシュを参照する際に使用するヘルパーオブジェクト
     * @return 警報キャッシュから読み取った情報を格納したコレクション
     */
    public Collection readCache(Object newReadHelper) {

        if (MHH.isDebug()) {
            MHH.debug("東西ＯＰＣ識別：警報キャッシュの参照処理開始");
        }

        // 警報キャッシュから読み取った情報を格納するリスト
        List bufferList = new ArrayList();

        // ブロック支店ＣＤに対する東西ＯＰＣ識別ＣＤを格納するマップ
        Map opcInfoMap = new HashMap();
        opcInfoMap.putAll(this.getOpcInfoMap());

        bufferList.add(opcInfoMap);

        if (MHH.isDebug()) {
            MHH.debug("東西ＯＰＣ識別：警報キャッシュの参照処理終了");
        }
        return bufferList;
    }
}

/*
 * $Log: OpcInfoMapCacheReader.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */