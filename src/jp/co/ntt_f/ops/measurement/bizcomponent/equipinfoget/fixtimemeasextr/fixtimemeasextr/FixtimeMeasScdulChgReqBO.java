package jp.co.ntt_f.ops.measurement.bizcomponent.equipinfoget.fixtimemeasextr.fixtimemeasextr;

import java.sql.Timestamp;

import jp.co.ntt_f.ops.base.message.rmi.AbstractRmiRequestMessage;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;

/**
 * <p>[概 要] 定時計測スケジュール変更依頼クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 藤本 薫
 */
final class FixtimeMeasScdulChgReqBO extends AbstractFixtimeMeasExtrTimerReqBO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: FixtimeMeasScdulChgReqBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * スケジュール開始日時の変更を表す変更区分です。
     */
    static final int CHGDIV_START = 1;

    /**
     * スケジュール実行間隔の変更、または設備追加を表す要求区分です。
     */
    static final int CHGDIV_INTERVAL = 2;

    /**
     * スケジュール終了日時の変更を表す要求区分です。
     */
    static final int CHGDIV_END = 3;

    /**
     * スケジュール開始日時です。
     */
    private Timestamp scheStrtMdt;

    /**
     * スケジュール終了日時です。
     */
    private Timestamp scheEndMdt;

    /**
     * 変更区分です。
     */
    private int chgDiv = NullValueConstants.INT_NULL;

    /**
     * 状態フラグです。
     */
    private int status = NullValueConstants.INT_NULL;

    /**
     * スケジュール実行間隔です。
     */
    private int scheExe = NullValueConstants.INT_NULL;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 要求電文のヘッダの内容をもとにインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param reqMsg 要求電文
     */
    public FixtimeMeasScdulChgReqBO(AbstractRmiRequestMessage reqMsg) {
        setOpcSbtCd(Integer.parseInt(reqMsg.getOpcSbtCd()));
        setUserId(reqMsg.getUserId());
    }

    /**
     * <p>[概 要] スケジュール開始日時を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return スケジュール開始日時
     */
    public Timestamp getScheStrtMdt() {
        return scheStrtMdt;
    }

    /**
     * <p>[概 要] スケジュール開始日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newScheStrtMdt スケジュール開始日時
     */
    public void setScheStrtMdt(Timestamp newScheStrtMdt) {
        scheStrtMdt = newScheStrtMdt;
    }

    /**
     * <p>[概 要] スケジュール終了日時を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return スケジュール終了日時
     */
    public Timestamp getScheEndMdt() {
        return scheEndMdt;
    }

    /**
     * <p>[概 要] スケジュール終了日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newScheEndMdt スケジュール終了日時
     */
    public void setScheEndMdt(Timestamp newScheEndMdt) {
        scheEndMdt = newScheEndMdt;
    }

    /**
     * <p>[概 要] 変更区分を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 変更区分
     */
    public int getChgDiv() {
        return chgDiv;
    }

    /**
     * <p>[概 要] 変更区分を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newChgDiv 変更区分
     */
    public void setChgDiv(int newChgDiv) {
        chgDiv = newChgDiv;
    }

    /**
     * <p>[概 要] 状態フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 状態フラグ
     */
    public int getStatus() {
        return status;
    }

    /**
     * <p>[概 要] 状態フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newStatus 状態フラグ
     */
    public void setStatus(int newStatus) {
        status = newStatus;
    }

    /**
     * <p>[概 要] スケジュール実行間隔を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return スケジュール実行間隔
     */
    public int getScheExe() {
        return scheExe;
    }

    /**
     * <p>[概 要] スケジュール実行間隔を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newScheExe スケジュール実行間隔
     */
    public void setScheExe(int newScheExe) {
        scheExe = newScheExe;
    }

    /**
     * <p>[概 要] 文字列表現を返します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append(super.toString());
        sb.append(", scheStrtMdt = ");
        sb.append(scheStrtMdt);
        sb.append(", scheEndMdt = ");
        sb.append(scheEndMdt);
        sb.append(", chgDiv = ");
        sb.append(chgDiv);
        sb.append(", status = ");
        sb.append(status);
        sb.append(", scheExe = ");
        sb.append(scheExe);

        return sb.toString();
    }
}

/*
 * $Log: FixtimeMeasScdulChgReqBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
