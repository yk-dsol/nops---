package jp.co.ntt_f.ops.measurement.bizcomponent.equipinfoget.fixtimemeasextr.fixtimemeasextr;

import java.sql.Timestamp;

import jp.co.ntt_f.ops.base.message.rmi.AbstractRmiRequestMessage;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;

/**
 * <p>[概 要] 定時計測スケジュール登録依頼クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 藤本 薫
 */
final class FixtimeMeasScdulEntryReqBO extends AbstractFixtimeMeasExtrTimerReqBO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: FixtimeMeasScdulEntryReqBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * スケジュール開始日時です。
     */
    private Timestamp scheStrtMdt;

    /**
     * スケジュール実行間隔です。
     */
    private int scheExe = NullValueConstants.INT_NULL;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 要求電文のヘッダの内容をもとにインスタンスを初期化します。
     * <p>[備 考] 特にありません。</p>
     * @param reqMsg 要求電文
     */
    public FixtimeMeasScdulEntryReqBO(AbstractRmiRequestMessage reqMsg) {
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
        sb.append(", scheExe = ");
        sb.append(scheExe);

        return sb.toString();
    }
}

/*
 * $Log: FixtimeMeasScdulEntryReqBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
