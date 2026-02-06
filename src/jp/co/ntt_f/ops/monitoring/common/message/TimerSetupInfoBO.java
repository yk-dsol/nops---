package jp.co.ntt_f.ops.monitoring.common.message;

import java.sql.Timestamp;

import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.monitoring.common.constants.TimerResetupFlgConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] タイマ設定電文を表現します。</p>
 * <p>[詳 細] 監視タイマ管理機能へタイマ登録依頼をする場合に使用します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 榎本 只広
 */
public final class TimerSetupInfoBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TimerSetupInfoBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 機能ＩＤです。
     */
    private String funcId;

    /**
     * ビルＩＤです。
     */
    private String billId;

    /**
     * タイムアウト日時です。
     */
    private Timestamp timeoutDt;

    /**
     * 起動用ビジネスコンポーネントです。
     */
    private IBusinessComponent startBC;

    /**
     * 東西ＯＰＣ識別ＣＤです。
     */
    private int opcSbtCd;

    /**
     * タイマ再設定フラグです。
     */
    private int timerResetupFlg = TimerResetupFlgConstants.DELETE_TRBL;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public TimerSetupInfoBO() {
    }

    /**
     * <p>[概 要] 起動用コンポーネントを返します。</P>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 起動用コンポーネント
     */
    public IBusinessComponent getStartBC() {
        return startBC;
    }

    /**
     * <p>[概 要] 起動用コンポーネントを設定します。</P>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newStartBC 起動用コンポーネント
     */
    public void setStartBC(IBusinessComponent newStartBC) {
        this.startBC = newStartBC;
    }

    /**
     * <p>[概 要] 機能ＩＤを返します。</P>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 機能ＩＤ
     */
    public String getFuncId() {
        return funcId;
    }

    /**
     * <p>[概 要] 機能ＩＤを設定します。</P>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFuncId 機能ＩＤ
     */
    public void setFuncId(String newFuncId) {
        this.funcId = newFuncId;
    }

    /**
     * <p>[概 要] ビルＩＤを返します。</P>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルＩＤ
     */
    public String getBillId() {
        return billId;
    }

    /**
     * <p>[概 要] ビルＩＤを設定します。</P>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillId ビルＩＤ
     */
    public void setBillId(String newBillId) {
        this.billId = newBillId;
    }

    /**
     * <p>[概 要] タイムアウト日時を返します。</P>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return タイムアウト日時
     */
    public Timestamp getTimeoutDt() {
        return timeoutDt;
    }

    /**
     * <p>[概 要] タイムアウト日時を設定します。</P>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTimeoutDt タイムアウト日時
     */
    public void setTimeoutDt(Timestamp newTimeoutDt) {
        this.timeoutDt = newTimeoutDt;
    }

    /**
     * <p>[概 要] 東西OPC識別CDを返します。</P>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 東西OPC識別CD
     */
    public int getOpcSbtCd() {
        return opcSbtCd;
    }

    /**
     * <p>[概 要] 東西OPC識別CDを設定します。</P>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOpcSbtCd 東西OPC識別CD
     */
    public void setOpcSbtCd(int newOpcSbtCd) {
        this.opcSbtCd = newOpcSbtCd;
    }

    /**
     * <p>[概 要] タイマ再設定フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return タイマ再設定フラグ
     */
    public int getTimerResetupFlg() {
        return timerResetupFlg;
    }

    /**
     * <p>[概 要] タイマ再設定フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTimerResetupFlg タイマ再設定フラグ
     */
    public void setTimerResetupFlg(int newTimerResetupFlg) {
        timerResetupFlg = newTimerResetupFlg;
    }

    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append("funcId = ");
        sb.append(funcId);
        sb.append(", billId = ");
        sb.append(billId);
        sb.append(", timeoutDt = ");
        sb.append(timeoutDt);
        sb.append(", startBC = ");
        sb.append(startBC.getFunctionName());
        sb.append(", opsSbtCd = ");
        sb.append(opcSbtCd);
        sb.append(", timerResetupFlg = ");
        sb.append(timerResetupFlg);

        return new String(sb);

    }
}

/*
 * $Log: TimerSetupInfoBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */