package jp.co.ntt_f.ops.message.eis.node;

import jp.co.ntt_f.ops.base.message.eis.AbstractEisMessage;
import jp.co.ntt_f.ops.base.message.eis.IEisMessageItem;
import jp.co.ntt_f.ops.base.message.eis.items.node.NodeCommonHeader;
import jp.co.ntt_f.ops.message.eis.node.common.AbstractAlarmInfoMsg;
import jp.co.ntt_f.ops.message.eis.node.group.AlarmInfoList;
import jp.co.ntt_f.ops.message.eis.node.group.CommonMonitorGroup;
import jp.co.ntt_f.ops.message.eis.node.group.MeasValAlarmInfoList;
import jp.co.nttcom.raspberry.integration.systemconnection.IConnectionPathInfo;
//III-V1-4 対応 追加開始
import jp.co.nttcom.raspberry.integration.systemconnection.messagedefinition.MessageFormatInfo;
//III-V1-4 対応 追加終了

/**
 * <p>[概 要] 警報情報電文を表現します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 通信SV、監視SV間で使用される電文です。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2017/05/12 III-V1-4 対応。</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.2 $</p>
 * @author 榎本 只広
 * @author 2017/05/12 小池 弘幸 III-V1-4 変更
 */
public final class MsgAlarmInfoBO extends AbstractAlarmInfoMsg {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MsgAlarmInfoBO.java,v 1.2 2017/05/17 04:16:19 h-koike Exp $";

    /**
     * 警報情報のリストです。
     */
    private AlarmInfoList alarmInfoList = new AlarmInfoList();

    /**
     * 警報情報計測値リストです。
     */
    private MeasValAlarmInfoList measValAlarmInfoList = new MeasValAlarmInfoList();

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] this(<code>null</code>) へ処理を委譲します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public MsgAlarmInfoBO() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 接続パス情報を指定してインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param pathInfo 接続パス情報
     */
    public MsgAlarmInfoBO(IConnectionPathInfo pathInfo) {
        super(pathInfo);
    }

    /**
     * <p>[概 要] 警報情報のリストを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報情報のリスト
     */
    public AlarmInfoList getAlarmInfoList() {
        return alarmInfoList;
    }

    /**
     * <p>[概 要] 警報情報のリストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAlarmInfoList 警報情報のリスト
     */
    public void setAlarmInfoList(AlarmInfoList newAlarmInfoList) {
        alarmInfoList = newAlarmInfoList;
    }

    /**
     * <p>[概 要] 警報情報計測値リストを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return measValAlarmInfoList 警報情報計測値リスト
     */
    public MeasValAlarmInfoList getMeasValAlarmInfoList() {
        return measValAlarmInfoList;
    }

    /**
     * <p>[概 要] 警報情報計測値リストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMeasValAlarmInfoList 警報情報計測値リスト
     */
    public void setMeasValAlarmInfoList(
            MeasValAlarmInfoList newMeasValAlarmInfoList) {
        this.measValAlarmInfoList = newMeasValAlarmInfoList;
    }
    /**
     * <p>[概 要] このクラスのインスタンスを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param pathInfo 接続パス情報
     * @return このクラスのインスタンス
     */
    protected AbstractEisMessage newInstance(IConnectionPathInfo pathInfo) {
        return new MsgAlarmInfoBO(pathInfo);
    }

    /**
     * <p>[概 要] この電文オブジェクトのフォーマット情報を生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return この電文オブジェクトのフォーマット情報
     */
    protected IEisMessageItem[] getFormat() {

        return new IEisMessageItem[] {
            commonHeader,
            commonMonitorGroup,
            alarmInfoList,
            measValAlarmInfoList
        };

    }

    /**
     * <p>[概 要] フォーマット情報に従って生成された電文項目オブジェクトの参照を
     *            更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param items 新しく生成された電文項目オブジェクトの配列
     */
    protected void updateItemReferences(IEisMessageItem[] items) {

        commonHeader = (NodeCommonHeader)items[0];
        commonMonitorGroup = (CommonMonitorGroup)items[1];
        alarmInfoList = (AlarmInfoList)items[2];
        measValAlarmInfoList = (MeasValAlarmInfoList) items[3];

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
        sb.append(", alarmInfoList = ");
        sb.append(alarmInfoList);
        sb.append(", measValAlarmInfoList = ");
        sb.append(measValAlarmInfoList);

        return sb.toString();

    }

    /**
     * <p>[概 要] 継承された抽象メソッドを実装します。</p>
     * <p>[詳 細] ポーティングにより追加した抽象メソッドであり、
     *            このメソッドを使用している箇所はありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/5/12 III-V1-4 追加</p>
     * @param paramMessageFormatInfo 未使用
     */
    public void setMessageFormatInfo(MessageFormatInfo paramMessageFormatInfo) {
        // 抽象メソッドを実装するのみとし、
        // メソッド内への処理の実装はしない。
    }

}

/*
 * $Log: MsgAlarmInfoBO.java,v $
 * Revision 1.2  2017/05/17 04:16:19  h-koike
 * コーディング完了
 *
 */
