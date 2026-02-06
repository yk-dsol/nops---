package jp.co.ntt_f.ops.measurement.bizcomponent.equipinfoget.fixtimemeasextr.fixtimemeasextr;

import java.text.SimpleDateFormat;
import java.util.Date;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.message.eis.node.FixtimeMeasExtrStartReqBO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 定時計測採取開始依頼クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 藤本 薫
 */
final class FixtimeMeasExtrStartBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: FixtimeMeasExtrStartBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * BusinessComponentContextに設定する時のキー名です。
     */
    static final String PARAM_KEY = "FIXTIMEMEASEXTRSTARTREQBO_PARAM_KEY";

    /**
     * 東西OPC識別CDです。
     */
    private int opcSbtCd;

    /**
     * ユーザIDです。
     */
    private String userId;

    /**
     * 定時計測スケジュールIDです。
     */
    private long teijiScheId;

    /**
     * 要求区分です。
     */
    private int reqDiv = NullValueConstants.INT_NULL;

    /**
     * 起動開始時間です。
     */
    private Date startTime;

    /**
     * 定時計測採取開始要求電文です。
     */
    private FixtimeMeasExtrStartReqBO[] fixtimeMeasExtrStartReqBO;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public FixtimeMeasExtrStartBO() {
    }


    /**
     * <p>[概 要] 東西OPC識別CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 東西OPC識別CD
     */
    public int getOpcSbtCd() {
        return opcSbtCd;
    }

    /**
     * <p>[概 要] 東西OPC識別CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOpcSbtCd 東西OPC識別CD
     */
    public void setOpcSbtCd(int newOpcSbtCd) {
        opcSbtCd = newOpcSbtCd;
    }

    /**
     * <p>[概 要] ユーザIDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ユーザID
     */
    public String getUserId() {
        return userId;
    }

    /**
     * <p>[概 要] ユーザIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public void setUserId(String newUserId) {
        userId = newUserId;
    }

    /**
     * <p>[概 要] 定時計測スケジュールIDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 定時計測スケジュールID
     */
    public long getTeijiScheId() {
        return teijiScheId;
    }

    /**
     * <p>[概 要] 定時計測スケジュールIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTeijiScheId 定時計測スケジュールID
     */
    public void setTeijiScheId(long newTeijiScheId) {
        teijiScheId = newTeijiScheId;
    }

    /**
     * <p>[概 要] 要求区分を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 要求区分
     */
    public int getReqDiv() {
        return reqDiv;
    }

    /**
     * <p>[概 要] 要求区分を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newReqDiv 要求区分
     */
    public void setReqDiv(int newReqDiv) {
        reqDiv = newReqDiv;
    }

    /**
     * <p>[概 要] 起動開始時間を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 起動開始時間
     */
    public Date getStartTime() {
        return startTime;
    }

    /**
     * <p>[概 要] 起動開始時間を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newStartTime 起動開始時間
     */
    public void setStartTime(Date newStartTime) {
        startTime = newStartTime;
    }

    /**
     * <p>[概 要] 定時計測採取開始要求電文を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 定時計測採取開始要求電文
     */
    public FixtimeMeasExtrStartReqBO[] getFixtimeMeasExtrStartReqBO() {
        return fixtimeMeasExtrStartReqBO;
    }

    /**
     * <p>[概 要] 定時計測採取開始要求電文を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFixtimeMeasExtrStartReqBO 定時計測採取開始要求電文
     */
    public void setFixtimeMeasExtrStartReqBO(FixtimeMeasExtrStartReqBO[] newFixtimeMeasExtrStartReqBO) {
        fixtimeMeasExtrStartReqBO = newFixtimeMeasExtrStartReqBO;
    }

    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        SimpleDateFormat df = new SimpleDateFormat("yyyy/MM/dd HH:mm:ss");

        StringBuffer sb = new StringBuffer();

        sb.append("opcSbtCd = ");
        sb.append(opcSbtCd);
        sb.append(", userId = ");
        sb.append(userId);
        sb.append(", teijiScheId = ");
        sb.append(teijiScheId);
        sb.append(", reqDiv = ");
        sb.append(reqDiv);
        sb.append(", startTime = ");
        sb.append(df.format(startTime));
        sb.append(", fixtimeMeasExtrStartReqBO = ");
        if (fixtimeMeasExtrStartReqBO != null) {
            sb.append("{");
            for (int i = 0; i < fixtimeMeasExtrStartReqBO.length; i++) {
                if (i > 0) {
                    sb.append(", ");
                }
                sb.append("[");
                sb.append(i);
                sb.append("] = ");
                sb.append(fixtimeMeasExtrStartReqBO[i]);
            }
            sb.append("}");
        } else {
            sb.append(fixtimeMeasExtrStartReqBO);
        }
        return sb.toString();

    }


}

/*
 * $Log: FixtimeMeasExtrStartBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
