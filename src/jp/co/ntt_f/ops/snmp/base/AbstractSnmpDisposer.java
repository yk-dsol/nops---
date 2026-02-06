package jp.co.ntt_f.ops.snmp.base;

//CWK2-0039SP 追加行
import java.util.Date;

/**
 * <p>[概 要] SNMP集計クラスのスーパークラスです。</p>
 * <p>[詳 細] SNMP集計処理を実行します。</p>
 * <p>[備 考] SNMP送受信結果はresponseに保持されています。
 *            サブクラスからは直接このフィールドを参照してください。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, Parts 6.3</p>
 * <p>[履 歴] CWK2-0039SP 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 藤本 薫
 * @author 2006/03/28 重井 真 CWK2-0039SP ログ改善
 */
public abstract class AbstractSnmpDisposer implements ISnmpDisposer {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AbstractSnmpDisposer.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * SNMP送受信結果です。
     */
    protected InfoResponseBO response;

    /**
     * <p>[概 要] SNMP送受信結果を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newResponse SNMP送受信結果
     */
    public void setResponse(InfoResponseBO newResponse) {
        //CWK2-0039SP 追加開始
        Date lastGetTime = newResponse.getLastGetTime();
        long logTraceKeyTime = 0L;

        if (lastGetTime == null) {
            logTraceKeyTime = System.currentTimeMillis();
        } else {
            logTraceKeyTime = lastGetTime.getTime();
        }

        StringBuffer sb = new StringBuffer();
        sb.append("EQ-");
        sb.append(newResponse.getIpAddress());
        sb.append('-');
        sb.append(logTraceKeyTime);

        newResponse.setLogTraceKey(new String(sb));
        //CWK2-0039SP 追加終了
        this.response = newResponse;
    }

}

/*
 * $Log: AbstractSnmpDisposer.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
