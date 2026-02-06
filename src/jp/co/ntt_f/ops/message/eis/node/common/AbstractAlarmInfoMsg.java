package jp.co.ntt_f.ops.message.eis.node.common;

import jp.co.ntt_f.ops.base.message.eis.AbstractNodeMessage;
import jp.co.ntt_f.ops.message.eis.common.items.ClockInfo;
import jp.co.ntt_f.ops.message.eis.node.group.CommonMonitorGroup;
import jp.co.ntt_f.ops.message.eis.node.items.MsgKind;
import jp.co.nttcom.raspberry.integration.systemconnection.IConnectionPathInfo;

/**
 * <p>[概 要] 電文共通項目を集約し表現するクラスの監視業務部分の実装です。</p>
 * <p>[詳 細] 警報情報を扱うすべての集約した電文項目オブジェクトに継承されます。
 *            このクラスでは共通項目の定義を行っています。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大羽 秀樹
 */
public abstract class AbstractAlarmInfoMsg extends AbstractNodeMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AbstractAlarmInfoMsg.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 共通項目です。
     */
    protected CommonMonitorGroup commonMonitorGroup = new CommonMonitorGroup();

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 接続パス情報を指定してインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param pathInfo 接続パス情報
     */
    public AbstractAlarmInfoMsg(IConnectionPathInfo pathInfo) {
        super(pathInfo);
    }

    /**
     * <p>[概 要] 電文種別を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 電文種別
     */
    public final MsgKind getMsgKind() {
        return commonMonitorGroup.getMsgKind();
    }

    /**
     * <p>[概 要] 電文種別を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param msgKind 電文種別
     */
    public final void setMsgKind(MsgKind msgKind) {
        this.commonMonitorGroup.setMsgKind(msgKind);
    }

    /**
     * <p>[概 要] 時計情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ClockInf 時計情報
     */
    public final ClockInfo getClockInfo() {
        return commonMonitorGroup.getClockInfo();
    }

    /**
     * <p>[概 要] 時計情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param clockInfo 時計情報
     */
    public final void setClockInfo(ClockInfo clockInfo) {
        this.commonMonitorGroup.setClockInfo(clockInfo);
    }

    /**
     * <p>[概 要] 共通項目を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 共通項目
     */
    public final CommonMonitorGroup getCommonMonitorGroup() {
        return commonMonitorGroup;
    }

    /**
     * <p>[概 要] 共通項目を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCommonMonitorGroup 共通項目
     */
    public final void setCommonMonitorGroup(CommonMonitorGroup newCommonMonitorGroup) {
        this.commonMonitorGroup = newCommonMonitorGroup;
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
        sb.append(", commonMonitorGroup = ");
        sb.append(commonMonitorGroup);

        return sb.toString();

    }

}

/*
 * $Log: AbstractAlarmInfoMsg.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

