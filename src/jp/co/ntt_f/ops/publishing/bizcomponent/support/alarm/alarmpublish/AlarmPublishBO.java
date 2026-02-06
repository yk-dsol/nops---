package jp.co.ntt_f.ops.publishing.bizcomponent.support.alarm.alarmpublish;

// III-V1-5-1 追加行
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] アラーム配信依頼電文クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1</p>
 * <p>[履 歴] 2017/06/01 III-V1-5-1 変更。</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.2 $</p>
 * @author 武正 貴嗣
 * @author 2017/06/01 陳 ろ III-V1-5-1 変更。
 */
public final class AlarmPublishBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AlarmPublishBO.java,v 1.2 2017/06/01 01:45:04 chin Exp $";

    /**
     * 当クラスを取得するキーです。
     */
    public static final String ALARMPUBLISH = "ALARMPUBLISH";

    /**
     * アラーム設定ID名です。
     */
    private String almsId;

    // III-V1-5-1 追加行
    /**
     * アラーム属するOPC区分です。
     */
    private int alarmOpcKbn = NullValueConstants.INT_NULL;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] this(<code>null</code>) へ処理を委譲します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public AlarmPublishBO() {
        super();
    }

    /**
     * <p>[概 要] アラーム設定IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return almsId
     */
    public String getAlmsId() {
        return almsId;
    }

    /**
     * <p>[概 要] アラーム設定IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAlmsId アラーム設定ID
     */
    public void setAlmsId(String newAlmsId) {
        almsId = newAlmsId;
    }

    /**
     * <p>[概 要] アラーム属するOPC区分を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] III-V1-5-1 新規</p>
     * @return アラーム属するOPC区分
     */
    public int getAlarmOpcKbn() {
        return alarmOpcKbn;
    }

    /**
     * <p>[概 要] アラーム属するOPC区分を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] III-V1-5-1 新規</p>
     * @param newOpcKbn OPC区分
     */
    public void setAlarmOpcKbn(int newOpcKbn) {
        alarmOpcKbn = newOpcKbn;
    }
}

/*
 * $Log: AlarmPublishBO.java,v $
 * Revision 1.2  2017/06/01 01:45:04  chin
 * III-V1-5-1 変更 コーディング完了
 *
 */
