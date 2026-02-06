package jp.co.ntt_f.ops.monitoring.common.message;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.monitoring.common.message.group.AlarmStatChgList;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 警報状態変化電文を表現します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 監視SVで使用される電文です。
 *            個別部の setter メソッドを定義しています。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伴 宏瑛
 */
public final class AlarmStatChgBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AlarmStatChgBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 東西OPC識別CDです。
     */
    private int opcSbtCd = NullValueConstants.INT_NULL;

    /**
     * 電文種別です。
     */
    private int messageKind = NullValueConstants.INT_NULL;

    /**
     * 警報状態変化のリストです。
     */
    private AlarmStatChgList alarmStatChgList = new AlarmStatChgList();

    /**
     * <p>[概 要] コンストラクタです。
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public AlarmStatChgBO() {
    }

    /**
     * <p>[概 要] 東西OPC識別CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 東西OPC識別CD
     */
    public final int getOpcSbtCd() {
        return opcSbtCd;
    }

    /**
     * <p>[概 要] 東西OPC識別CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOpcSbtCd 東西OPC識別CD
     */
    public final void setOpcSbtCd(int newOpcSbtCd) {
        this.opcSbtCd = newOpcSbtCd;
    }

    /**
     * <p>[概 要] 電文種別を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 電文種別
     */
    public final int getMessageKind() {
        return messageKind;
    }

    /**
     * <p>[概 要] 電文種別を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMessageKind 電文種別
     */
    public final void setMessageKind(int newMessageKind) {
        this.messageKind = newMessageKind;
    }

    /**
     * <p>[概 要] 警報状態変化のリストを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報状態変化リスト
     */
    public AlarmStatChgList getAlarmStatChgList() {
        return alarmStatChgList;
    }

    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append("opcSbtCd = ");
        sb.append(opcSbtCd);
        sb.append(", messageKind = ");
        sb.append(messageKind);
        sb.append(", alarmStatChgList = ");
        sb.append(alarmStatChgList);

        return sb.toString();

    }

}

/*
 * $Log: AlarmStatChgBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
