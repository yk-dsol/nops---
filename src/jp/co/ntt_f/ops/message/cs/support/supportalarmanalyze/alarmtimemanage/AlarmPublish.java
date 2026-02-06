package jp.co.ntt_f.ops.message.cs.support.supportalarmanalyze.alarmtimemanage;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;

/**
 * <p>[概 要] アラーム配信機能ビジネスオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 邊 煕福
 */
public class AlarmPublish extends AbstractCsMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AlarmPublish.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * アラーム設定IDです。
     */
    private String almsId = null;

    /**
     * アラーム属するOPC区分です。
     */
    private int alarmOpcKbn = NullValueConstants.INT_NULL;

    /**
     * <p>[概 要] アラーム設定IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return アラーム設定ID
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
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append(super.toString());
        sb.append(", almsId = ");
        sb.append(almsId);

        return new String(sb);

    }

    /**
     * <p>[概 要] アラーム属するOPC区分を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return アラーム属するOPC区分
     */
    public int getAlarmOpcKbn() {
        return alarmOpcKbn;
    }

    /**
     * <p>[概 要] アラーム属するOPC区分を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOpcKbn OPC区分
     */
    public void setAlarmOpcKbn(int newOpcKbn) {
        alarmOpcKbn = newOpcKbn;
    }
}

/*
 * $Log: AlarmPublish.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
