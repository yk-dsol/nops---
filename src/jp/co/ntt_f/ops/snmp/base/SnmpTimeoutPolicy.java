package jp.co.ntt_f.ops.snmp.base;

import com.adventnet.snmp.snmp2.TimeoutPolicy;

/**
 * <p>[概 要] SNMP 送受信におけるタイムアウトポリシーです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッドセーフ - このクラスのインスタンスは可変ですが、
 *            全てのメソッドが複数のスレッドから並行して使用できるよう
 *            十分な内部での同期を含んでいます。外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, AdventNet SNMP API 4</p>
 * <p>[履 歴] 2006/01/26 CWK2-0084PT, CWK2-0087PT 対応。</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 */
public final class SnmpTimeoutPolicy extends TimeoutPolicy {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SnmpTimeoutPolicy.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SnmpTimeoutPolicy() {
    }

    /**
     * <p>[概 要] タイムアウト時間を計算して返します。</p>
     * <p>[詳 細] 引数の timeout をそのまま返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param timeout タイムアウト時間
     * @param retries リトライ回数
     * @return 計算したタイムアウト時間
     */
    public int calculateTimeout(int timeout, int retries) {
        return timeout;
    }

}

/*
 * $Log: SnmpTimeoutPolicy.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
