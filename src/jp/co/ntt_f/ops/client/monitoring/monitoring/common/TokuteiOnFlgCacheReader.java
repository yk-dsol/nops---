package jp.co.ntt_f.ops.client.monitoring.monitoring.common;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.AbstractAlarmCacheReader;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.BillInfo;

/**
 * <p>[概 要] 警報キャッシュから特定作業中フラグを取得する共通クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大畑 康一
 */
public class TokuteiOnFlgCacheReader extends AbstractAlarmCacheReader {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TokuteiOnFlgCacheReader.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public TokuteiOnFlgCacheReader() {
    }

    /**
     * <p>[概 要] 警報キャッシュから特定作業中フラグを取得します。</p>
     * <p>[詳 細] 受け取ったビルIDに該当するビルの特定作業中フラグを取得し返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param readHelper ビルIDを格納した配列
     * @return ビルIDをキーに、特定作業中フラグが格納されたHashMap
     */
    public Collection readCache(Object readHelper) {
        Object[] objects = (Object[]) readHelper;
        // 戻り値のマップ生成
        Map rtnMap = new HashMap();

        // ビルIDの件数分ループ
        int count = objects.length;
        for (int i = 0; i < count; i++) {
            BillInfo billInfo = getBillInfo((String) objects[i]);

            rtnMap.put(billInfo.getBillId(), new Integer(billInfo.getTokuteiOnFlg()));
        }

        // コレクションにキャストしリターン
        return rtnMap.values();
    }
}

/*
 * $Log: TokuteiOnFlgCacheReader.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */