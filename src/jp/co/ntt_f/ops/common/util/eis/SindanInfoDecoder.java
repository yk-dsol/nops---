package jp.co.ntt_f.ops.common.util.eis;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/**
 * <p>[概 要] 診断情報のデコーダです。</p>
 * <p>[詳 細] MURE/IMRE から受信した診断情報を文字列に変換します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッドセーフ - このクラスのインスタンスは可変ですが、
 *            全てのメソッドが複数のスレッドから並行して使用できるよう
 *            十分な内部での同期を含んでいます。外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 */
public class SindanInfoDecoder extends OpeStatInfoDecoder {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SindanInfoDecoder.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 形式とデータ長のマッピングです。
     */
    private static final Map SINDAN_INFO_SIZE;

    static {
        Map map = new HashMap();
        map.put("1", new Integer(10));
        map.put("2", new Integer(3));
        map.put("3", new Integer(9));
        map.put("4", new Integer(-1));
        map.put("5", new Integer(19));

        SINDAN_INFO_SIZE = Collections.unmodifiableMap(map);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SindanInfoDecoder() {
    }

    /**
     * <p>[概 要] 形式ごとのデータ長を返します。</p>
     * <p>[詳 細] 指定された形式のデータ長を返します。</p>
     * <p>[備 考] 形式のデータ長が可変長の場合は -1 を返します。</p>
     * @param format 形式
     * @return データ長
     * @throws IllegalArgumentException 想定外の形式が指定された場合
     */
    protected int getDataSize(String format) {

        if (SINDAN_INFO_SIZE.containsKey(format)) {
            return ((Integer)SINDAN_INFO_SIZE.get(format)).intValue();
        } else {
            throw new IllegalArgumentException("Unknown format : " + format);
        }

    }

}

/*
 * $Log: SindanInfoDecoder.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
