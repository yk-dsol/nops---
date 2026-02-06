package jp.co.ntt_f.ops.message.cs.eventhistory.eventhistorysrch.eventhistorysrch;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;

/**
 * <p>[概 要] イベント履歴検索設定用時間しきい値情報BOです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 柳 立川
 */
public class EventHistoryTimeSikiGetBO extends AbstractCsMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EventHistoryTimeSikiGetBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 設定値識別名称1です。
     */
    private String setteisbtNm1;

    /**
     * 時間しきい値1設定値です。
     */
    private int tm1Value = NullValueConstants.INT_NULL;

    /**
     * 設定値識別名称2です。
     */
    private String setteisbtNm2;

    /**
     * 時間しきい値2設定値です。
     */
    private int tm2Value = NullValueConstants.INT_NULL;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public EventHistoryTimeSikiGetBO() {
        super();
    }

    /**
     * <p>[概 要] コピーコンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param requestMessage 対象の電文
     */
    public EventHistoryTimeSikiGetBO(AbstractCsMessage requestMessage) {
        super(requestMessage);
    }

    /**
     * <p>[概 要] 設定値識別名称1を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設定値識別名称1
     */
    public String getSetteisbtNm1() {
        return setteisbtNm1;
    }

    /**
     * <p>[概 要] 設定値識別名称1を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSetteisbtNm1 設定値識別名称1
     */
    public void setSetteisbtNm1(String newSetteisbtNm1) {
        setteisbtNm1 = newSetteisbtNm1;
    }

    /**
     * <p>[概 要] 時間しきい値1設定値を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 時間しきい値1設定値
     */
    public int getTm1Value() {
        return tm1Value;
    }

    /**
     * <p>[概 要] 時間しきい値1設定値を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTm1Value 時間しきい値1設定値
     */
    public void setTm1Value(int newTm1Value) {
        tm1Value = newTm1Value;
    }

    /**
     * <p>[概 要] 設定値識別名称2を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設定値識別名称2
     */
    public String getSetteisbtNm2() {
        return setteisbtNm2;
    }

    /**
     * <p>[概 要] 設定値識別名称2を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSetteisbtNm2 設定値識別名称2
     */
    public void setSetteisbtNm2(String newSetteisbtNm2) {
        setteisbtNm2 = newSetteisbtNm2;
    }

    /**
     * <p>[概 要] 時間しきい値2設定値を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 時間しきい値2設定値
     */
    public int getTm2Value() {
        return tm2Value;
    }

    /**
     * <p>[概 要] 時間しきい値2設定値を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTm2Value 時間しきい値2設定値
     */
    public void setTm2Value(int newTm2Value) {
        tm2Value = newTm2Value;
    }

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();
        sb.append(super.toString());
        sb.append(", setteisbtNm = ");
        sb.append(setteisbtNm1);
        sb.append(", tm1Value = ");
        sb.append(tm1Value);
        sb.append(", setteisbtNm = ");
        sb.append(setteisbtNm2);
        sb.append(", tm2Value = ");
        sb.append(tm2Value);

        return sb.toString();
    }
}

/*
 * $Log: EventHistoryTimeSikiGetBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
