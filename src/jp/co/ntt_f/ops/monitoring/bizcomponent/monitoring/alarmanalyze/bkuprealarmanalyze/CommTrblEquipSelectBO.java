package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.alarmanalyze.bkuprealarmanalyze;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 通信異常Ｍ系設備取得用ビジネスオブジェクトです。</p>
 * <p>[詳 細] 簡易ＲＥ警報分析機能で使用します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大羽 秀樹
 */
final class CommTrblEquipSelectBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CommTrblEquipSelectBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * （検索時）コンテキストにマッピングする際のキーです。
     */
    protected static final String COMM_TRBL_SELECT = "COMM_TRBL_SELECT";

    /**
     * （件数送信時）コンテキストにマッピングする際のキーです。
     */
    protected static final String COMM_TRBL_COUNT = "COMM_TRBL_COUNT";

    /**
     * 簡易ＲＥＩＤです。
     */
    private String bkupREId = null;

    /**
     * 警報ＩＤ件数です。
     */
    private int keihoIdCount = NullValueConstants.INT_NULL;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public CommTrblEquipSelectBO() {
    }

    /**
     * <p>[概 要] 簡易ＲＥＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 簡易ＲＥＩＤ
     */
    public String getBkupREId() {
        return bkupREId;
    }

    /**
     * <p>[概 要] 簡易ＲＥＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBkupREId 簡易ＲＥＩＤ
     */
    public void setBkupREId(String newBkupREId) {
        bkupREId = newBkupREId;
    }

    /**
     * <p>[概 要] 警報ＩＤ件数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報ＩＤ件数
     */
    public int getKeihoIdCount() {
        return keihoIdCount;
    }

    /**
     * <p>[概 要] 警報ＩＤ件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihoIdCount 警報ＩＤ件数
     */
    public void setKeihoIdCount(int newKeihoIdCount) {
        keihoIdCount = newKeihoIdCount;
    }

    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append("CommTrblEquipSelectBO = {");
        sb.append("bkupREId = ");
        sb.append(bkupREId);
        sb.append(", keihoIdCount = ");
        sb.append(keihoIdCount);
        sb.append("}");

        return new String(sb);

    }

}

/*
 * $Log: CommTrblEquipSelectBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */