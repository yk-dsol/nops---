
package jp.co.ntt_f.ops.operation.bizcomponent.monitoring.alarmmask;

import jp.co.ntt_f.ops.operation.soap.monitoring.AlarmMaskSetupReqBO;

/**
 * <p>[概 要] 警報マスク設定終了日時削除情報クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鈴木 貞祥
 */
final class AlarmMaskSetupEndYmdDeleteBO extends AlarmMaskSetupReqBO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AlarmMaskSetupEndYmdDeleteBO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * コンテキストにマッピングする際のキーです
     */
    public static final String MESSAGE_KEY = "AlarmMaskSetupEndYmdDeleteBO";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public AlarmMaskSetupEndYmdDeleteBO() {
        super();
    }

    /**
     * 監視装置ID。
     */
    private String endYmdSotiId;

    /**
     * 警報マスク設定ID。
     */
    private String endYmdKeihoMaskId;

    /**
     * <p>[概 要] 監視装置IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置ID
     */
    public String getEndYmdSotiId() {
        return endYmdSotiId;
    }

    /**
     * <p>[概 要] 監視装置IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEndYmdSotiId 監視装置ID
     */
    public void setEndYmdSotiId(String newEndYmdSotiId) {
        this.endYmdSotiId = newEndYmdSotiId;
    }

    /**
     * <p>[概 要] 警報マスク設定IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報マスク設定ID
     */
    public String getEndYmdKeihoMaskId() {
        return endYmdKeihoMaskId;
    }

    /**
     * <p>[概 要] 警報マスク設定IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEndYmdKeihoMaskId 警報マスク設定ID
     */
    public void setEndYmdKeihoMaskId(String newEndYmdKeihoMaskId) {
        this.endYmdKeihoMaskId = newEndYmdKeihoMaskId;
    }

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {

        StringBuffer sb = new StringBuffer(1024);

        // 共通項目系ダンプ
        sb.append("endYmdSotiId = ");
        sb.append(endYmdSotiId);
        sb.append("endYmdKeihoMaskId = ");
        sb.append(endYmdKeihoMaskId);
       return sb.toString();
    }
}

/*
 * $Log: AlarmMaskSetupEndYmdDeleteBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
