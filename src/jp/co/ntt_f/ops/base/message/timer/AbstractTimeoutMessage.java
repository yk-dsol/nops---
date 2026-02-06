package jp.co.ntt_f.ops.base.message.timer;

//CWK2-0039SP 追加開始
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMap;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMapKeys;
import jp.co.ntt_f.ops.base.util.log.LogTraceKeyHolder;
//CWK2-0039SP 追加終了

/**
 * <p>[概 要] タイムアウト電文を表現するクラスの骨格実装です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] CWK2-0039SP 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 * @author 2006/03/28 重井 真 CWK2-0039SP ログ改善
 */
public abstract class AbstractTimeoutMessage implements ITimeoutMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AbstractTimeoutMessage.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 東西 OPC 識別コードです。
     */
    protected int opcSbtCd;

    /**
     * ユーザ ID です。
     */
    protected String userId;

    /**
     * このタイムアウト電文を処理するタスクのタスク ID です。
     */
    protected String currentTaskId;

    //CWK2-0039SP 追加開始
    /**
     * ログトレースキーです。
     */
    protected String logTraceKey = null;
    //CWK2-0039SP 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public AbstractTimeoutMessage() {
        //CWK2-0039SP 追加開始
        // 業務処理でログトレースキーを設定せずにすむようにコンストラクタで
        // ログトレースキーを設定する。
        // 設定内容についてはログトレースキーがスレッドに関連付けて
        // キャッシュされていればその内容を、キャッシュされていなければ
        // 起点がスケジューラとなる場合のログトレースキーとする。
        String newLogTraceKey = LogTraceKeyHolder.get();

        if (newLogTraceKey == null) {
            StringBuffer sb = new StringBuffer();
            sb.append("SC-");
            sb.append(AdhocConfigMap.get(AdhocConfigMapKeys.HOST_ADDRESS));
            sb.append('-');
            sb.append(System.currentTimeMillis());

            newLogTraceKey = new String(sb);
        }

        logTraceKey = newLogTraceKey;
        //CWK2-0039SP 追加終了
    }

    /**
     * <p>[概 要] 東西 OPC 識別コードを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 東西 OPC 識別コード
     */
    public int getOpcSbtCd() {
        return opcSbtCd;
    }

    /**
     * <p>[概 要] ユーザ ID を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ユーザ ID
     */
    public String getUserId() {
        return userId;
    }

    /**
     * <p>[概 要] このタイムアウト電文を処理するタスクのタスク ID を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return タスク ID
     */
    public String getCurrentTaskId() {
        return currentTaskId;
    }

    /**
     * <p>[概 要] 東西 OPC 識別コードを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOpcSbtCd  東西 OPC 識別コード
     */
    public void setOpcSbtCd(int newOpcSbtCd) {
        opcSbtCd = newOpcSbtCd;
    }

    /**
     * <p>[概 要] ユーザ ID を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザ ID
     */
    public void setUserId(String newUserId) {
        userId = newUserId;
    }

    /**
     * <p>[概 要] このタイムアウト電文を処理するタスクのタスク ID を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCurrentTaskId タスク ID
     */
    public void setCurrentTaskId(String newCurrentTaskId) {
        currentTaskId = newCurrentTaskId;
    }

    /**
     * <p>[概 要] ログトレースキーを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0039SP 対応により追加。</p>
     * @return ログトレースキー
     */
    public String getLogTraceKey() {
        return logTraceKey;
    }

    /**
     * <p>[概 要] ログトレースキーを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0039SP 対応により追加。</p>
     * @param newLogTraceKey ログトレースキー
     */
    public void setLogTraceKey(String newLogTraceKey) {
        logTraceKey = newLogTraceKey;
    }

    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        //CWK2-0039SP 修正開始
        //sb.append("opcSbtCd = ");
        sb.append("logTraceKey = ");
        sb.append(logTraceKey);
        sb.append(", opcSbtCd = ");
        //CWK2-0039SP 修正終了
        sb.append(opcSbtCd);
        sb.append(", userId = ");
        sb.append(userId);
        sb.append(", currentTaskId = ");
        sb.append(currentTaskId);

        return new String(sb);

    }

}

/*
 * $Log: AbstractTimeoutMessage.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
