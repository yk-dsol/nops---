package jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;

/**
 * <p>[概 要] 画面初期情報取得（他画面起動）応答電文です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 */
public class ScrInitInfoGetOtherReplyMsgBO extends RegIntMeasRedispReplyMsgBO
    implements IScrInitInfoGetRsltBO ,ISystemNumRsltBO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ScrInitInfoGetOtherReplyMsgBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 定間隔計測取得間隔（秒単位）です。
     */
    private long regIntMeasInterval = NullValueConstants.LONG_NULL;

    /**
     * ビルランクリスト情報です。
     */
    private ListInfoBO[] blrankListInfoBO;

    /**
     * 監視収容状態リスト情報です。
     */
    private ListInfoBO[] monitorReceptStatListInfoBO;

    /**
     * 設備状態リスト情報です。
     */
    private ListInfoBO[] equipStatListInfoBO;

    /**
     * システム番号情報です。
     */
    private SystemNumInfoBO[] systemNumInfoBO;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRequestMessage 画面初期情報取得（他画面起動）要求電文
     */
    ScrInitInfoGetOtherReplyMsgBO(ScrInitInfoGetOtherReqMsgBO newRequestMessage) {

        super(newRequestMessage);
    }

    /**
     * <p>[概 要] ビルランクリスト情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルランクリスト情報
     */
    public ListInfoBO[] getBlrankListInfoBO() {

        return blrankListInfoBO;
    }

    /**
     * <p>[概 要] 設備状態リスト情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備状態リスト情報
     */
    public ListInfoBO[] getEquipStatListInfoBO() {

        return equipStatListInfoBO;
    }

    /**
     * <p>[概 要] 監視収容状態リスト情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視収容状態リスト情報
     */
    public ListInfoBO[] getMonitorReceptStatListInfoBO() {

        return monitorReceptStatListInfoBO;
    }

    /**
     * <p>[概 要] 定間隔計測取得間隔（秒単位）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 定間隔計測取得間隔（秒単位）
     */
    public long getRegIntMeasInterval() {

        return regIntMeasInterval;
    }

    /**
     * <p>[概 要] ビルランクリスト情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBlrankListInfoBO ビルランクリスト情報
     */
    public void setBlrankListInfoBO(ListInfoBO[] newBlrankListInfoBO) {

        blrankListInfoBO = newBlrankListInfoBO;
    }

    /**
     * <p>[概 要] 設備状態リスト情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEquipStatListInfoBO 設備状態リスト情報
     */
    public void setEquipStatListInfoBO(ListInfoBO[] newEquipStatListInfoBO) {

        equipStatListInfoBO = newEquipStatListInfoBO;
    }

    /**
     * <p>[概 要] 監視収容状態リスト情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMonitorReceptStatListInfoBO 監視収容状態リスト情報
     */
    public void setMonitorReceptStatListInfoBO(
        ListInfoBO[] newMonitorReceptStatListInfoBO) {

        monitorReceptStatListInfoBO = newMonitorReceptStatListInfoBO;
    }

    /**
     * <p>[概 要] 定間隔計測取得間隔（秒単位）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRegIntMeasInterval 定間隔計測取得間隔（秒単位）
     */
    public void setRegIntMeasInterval(long newRegIntMeasInterval) {

        regIntMeasInterval = newRegIntMeasInterval;
    }

    /**
     * <p>[概 要] システム番号情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return システム番号情報
     */
    public final SystemNumInfoBO[] getSystemNumInfoBO() {

        return systemNumInfoBO;
    }

    /**
     * <p>[概 要] システム番号情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSystemNumInfoBO システム番号情報
     */
    public final void setSystemNumInfoBO(SystemNumInfoBO[] newSystemNumInfoBO) {

        systemNumInfoBO = newSystemNumInfoBO;
    }

    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] "name = value, name = value, ..." の書式で全てのパラメータの内容を
     *            書式編集した文字列を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer(super.toString());
        // 項目ダンプ

        // 定間隔計測取得間隔（秒単位）
        sb.append(", regIntMeasInterval = ");
        sb.append(regIntMeasInterval);

        sb.append(arrayToString("blrankListInfoBO", blrankListInfoBO));
        sb.append(arrayToString("monitorReceptStatListInfoBO",
            monitorReceptStatListInfoBO));
        sb.append(arrayToString("equipStatListInfoBO", equipStatListInfoBO));
        sb.append(arrayToString("systemNumInfoBO", systemNumInfoBO));
        return sb.toString();
    }

    /**
     * <p>[概 要] フィールド値の配列で length が 0 のフィールド値のインスタンスに null を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void setNull() {

        super.setNull();
        if (blrankListInfoBO != null && blrankListInfoBO.length == 0) {
            blrankListInfoBO = null;
        }
        if (monitorReceptStatListInfoBO != null
            && monitorReceptStatListInfoBO.length == 0) {
            monitorReceptStatListInfoBO = null;
        }
        if (equipStatListInfoBO != null && equipStatListInfoBO.length == 0) {
            equipStatListInfoBO = null;
        }
        if (systemNumInfoBO != null && systemNumInfoBO.length == 0) {
            systemNumInfoBO = null;
        }
    }
}

/*
 * $Log: ScrInitInfoGetOtherReplyMsgBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */