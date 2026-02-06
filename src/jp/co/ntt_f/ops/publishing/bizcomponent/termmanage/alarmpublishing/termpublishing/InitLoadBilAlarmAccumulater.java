package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.termpublishing;

import java.util.LinkedList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.bizcomponent.updatepublishinginfo.TerminalBO;
import jp.co.ntt_f.ops.message.cs.common.AlarmBO;
import jp.co.ntt_f.ops.message.cs.common.PowerfailBO;
import jp.co.ntt_f.ops.message.cs.monitoring.confirmalarm.confirmalarmdetail.ConfirmAlarmNoticeBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 初期ロード中ビル警報蓄積クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1</p>
 * <p>[履 歴] 2007/1/26 v2_2-18 変更
 *            2020/12/22 III-V2-2 変更。</p>
 * <p>Copyright(c) 2005,2021 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision$</p>
 * @author 大藪 有理
 * @author 2007/1/26 山田 直樹 v2_2-18変更
 * @author 2020/12/22 陳 ろ III-V2-2 変更。
 */
public final class InitLoadBilAlarmAccumulater {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id$";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "初期ロード中ビル警報蓄積クラス";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(InitLoadBilAlarmAccumulater.class);

    /**
     * 端末情報BOです。
     */
    private TerminalBO termBO;

    /**
     * 初期ロード中ビルIDです。
     */
    private String bilId = "";

    /**
     * 警報電文リストです。
     */
    private LinkedList alarmList = new LinkedList();


    /**
     * <p>[概 要] 端末情報BOを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 端末情報BO
     */
    public TerminalBO getTermBO() {
        return termBO;
    }

    /**
     * <p>[概 要] 端末情報BOを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTermBO 端末情報BO
     */
    public void setTermBO(TerminalBO newTermBO) {
        termBO = newTermBO;
    }

    /**
     * <p>[概 要] 初期ロード中ビルIDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 初期ロード中ビルID
     */
    public String getBilId() {
        return bilId;
    }

    /**
     * <p>[概 要] 初期ロード中ビルIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBilId 初期ロード中ビルID
     */
    public void setBilId(String newBilId) {
        bilId = newBilId;
    }

    /**
     * <p>[概 要] 警報電文を警報電文リストに追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param alarm 警報電文
     */
    public void addAlarm(AlarmBO alarm) {
        alarmList.addLast(alarm);
    }

    /**
     * <p>[概 要] 警報電文を警報電文リストに追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v2_2-18 追加
     * @param alarm 停電警報電文
     */
    public void addAlarm(PowerfailBO alarm) {
        alarmList.addLast(alarm);
    }

    /**
     * <p>[概 要] 警報消込通知電文を警報電文リストに追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2020/12/22 III-V2-2 追加。</p>
     * @param confirmAlarm 警報消込通知電文
     */
    public void addAlarm(ConfirmAlarmNoticeBO confirmAlarm) {
        alarmList.addLast(confirmAlarm);
    }

    /**
     * <p>[概 要] 警報電文リストを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return alarmList 警報電文リスト
     */
    public List getAlarmList() {
        return alarmList;
    }

    /**
     * <p>[概 要] 警報蓄積情報をクリアします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void clear() {
        alarmList.clear();
        termBO = null;
        bilId = "";
    }

}

/*
 * $Log$
 */