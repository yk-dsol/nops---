package jp.co.ntt_f.ops.message.eis.node;

import jp.co.ntt_f.ops.base.message.eis.AbstractEisMessage;
import jp.co.ntt_f.ops.base.message.eis.AbstractNodeMessage;
import jp.co.ntt_f.ops.base.message.eis.IEisMessageItem;
import jp.co.ntt_f.ops.base.message.eis.items.common.CenterDivId;
import jp.co.ntt_f.ops.base.message.eis.items.node.EisMessageId;
import jp.co.ntt_f.ops.base.message.eis.items.node.NodeCommonHeader;
import jp.co.ntt_f.ops.message.eis.common.items.ClockInfo;
import jp.co.ntt_f.ops.message.eis.common.items.ErrCd;
import jp.co.ntt_f.ops.message.eis.common.items.ProcResult;
import jp.co.ntt_f.ops.message.eis.common.items.REStat;
import jp.co.ntt_f.ops.message.eis.common.items.REUANo;
import jp.co.ntt_f.ops.message.eis.node.group.DayReptInfoExtrMsgGroupList;
import jp.co.ntt_f.ops.message.eis.node.group.MaxMinKeisokuGroupList;
import jp.co.nttcom.raspberry.integration.systemconnection.IConnectionPathInfo;
//III-V1-4 対応 追加開始
import jp.co.nttcom.raspberry.integration.systemconnection.messagedefinition.MessageFormatInfo;
//III-V1-4 対応 追加終了

/**
 * <p>[概 要] 日報情報採取電文です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2006/04/21 CWK2-0098 SI4 対応。
 *            2017/05/12 III-V1-4 対応。</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.2 $</p>
 * @author 長野 初美
 * @author 2006/04/21 梅崎 聡 CWK2-0098 SI4 故障対応
 * @author 2017/05/12 小池 弘幸 III-V1-4 変更
 */
public class DayReptInfoExtrMsgBO extends AbstractNodeMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: DayReptInfoExtrMsgBO.java,v 1.2 2017/05/17 04:16:19 h-koike Exp $";

    /**
     * この電文のメッセージ ID です。
     */
    public static final EisMessageId MESSAGE_ID = new EisMessageId("GC1101");

    // CWK2-0098SI4 削除開始
//  /**
//   * 日報情報採取受付処理のJMS QUEUE の JNDI名です。
//   */
//  public static final String QUEUE = "jms/DayReptInfoExtrMeasAcceptMDBQueue";
    // CWK2-0098SI4 削除終了

    /**
     * センタ接続装置 ID です。
     */
    private CenterDivId centerDivId = CenterDivId.NULL;

    /**
     * RE・UA 番号です。
     */
    private REUANo reUaNo = REUANo.NULL;

    /**
     * 時計情報（定刻値採取日時）です。
     */
    private ClockInfo teikokuValClockInfo = ClockInfo.NULL;

    /**
     * 処理結果です。
     */
    private ProcResult procResult = ProcResult.NULL;

    /**
     * エラーコードです。
     */
    private ErrCd errCd = ErrCd.NULL;

    /**
     * RE 状態です。
     */
    private REStat reStat = REStat.NULL;

    /**
     * 繰り返し部のリストです。
     */
    private DayReptInfoExtrMsgGroupList groupList
                                    = new DayReptInfoExtrMsgGroupList();
    /**
     * 時計情報（最大最小値採取日付）です。
     */
    private ClockInfo maxMinValClockInfo = ClockInfo.NULL;

    /**
     * 最大最小値計測情報のリストです。
     */
    private MaxMinKeisokuGroupList maxMinKeisokuGroupList
                                    = new MaxMinKeisokuGroupList();

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] this(<code>null</code>) へ処理を委譲します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public DayReptInfoExtrMsgBO() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 接続パス情報を指定してインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param pathInfo 接続パス情報
     */
    public DayReptInfoExtrMsgBO(IConnectionPathInfo pathInfo) {
        super(pathInfo);
        setEisMessageId(MESSAGE_ID);
    }

    /**
     * <p>[概 要] センタ接続装置 ID を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return センタ接続装置 ID
     */
    public CenterDivId getCenterDivId() {
        return centerDivId;
    }

    /**
     * <p>[概 要] センタ接続装置 ID を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCenterDivId センタ接続装置 ID
     */
    public void setCenterDivId(CenterDivId newCenterDivId) {
        centerDivId = newCenterDivId;
    }

    /**
     * <p>[概 要] RE・UA 番号を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return RE・UA 番号
     */
    public REUANo getReUaNo() {
        return reUaNo;
    }

    /**
     * <p>[概 要] RE・UA 番号を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newReUaNo RE・UA 番号
     */
    public void setReUaNo(REUANo newReUaNo) {
        reUaNo = newReUaNo;
    }

    /**
     * <p>[概 要] 時計情報（定刻値採取日時）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 時計情報（定刻値採取日時）
     */
    public ClockInfo getTeikokuValClockInfo() {
        return teikokuValClockInfo;
    }
    /**
     * <p>[概 要] 時計情報（定刻値採取日時）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTeikokuValClockInfo 時計情報（定刻値採取日時）
     */
    public void setTeikokuValClockInfo(ClockInfo newTeikokuValClockInfo) {
        teikokuValClockInfo = newTeikokuValClockInfo;
    }

    /**
     * <p>[概 要] 処理結果を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 処理結果
     */
    public ProcResult getProcResult() {
        return procResult;
    }

    /**
     * <p>[概 要] 処理結果を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newProcResult 処理結果
     */
    public void setProcResult(ProcResult newProcResult) {
        procResult = newProcResult;
    }

    /**
     * <p>[概 要] エラーコードを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return エラーコード
     */
    public ErrCd getErrCd() {
        return errCd;
    }

    /**
     * <p>[概 要] エラーコードを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newErrCd エラーコード
     */
    public void setErrCd(ErrCd newErrCd) {
        errCd = newErrCd;
    }

    /**
     * <p>[概 要] RE 状態を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return RE 状態
     */
    public REStat getReStat() {
        return reStat;
    }

    /**
     * <p>[概 要] RE 状態を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newReStat RE状態
     */
    public void setReStat(REStat newReStat) {
        reStat = newReStat;
    }

    /**
     * <p>[概 要] 繰り返し部のリストを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 繰り返し部のリスト
     */
    public DayReptInfoExtrMsgGroupList getGroupList() {
        return groupList;
    }

    /**
     * <p>[概 要] 繰り返し部のリストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGroupList 繰り返し部のリスト
     */
    public void setGroupList(DayReptInfoExtrMsgGroupList newGroupList) {
        groupList = newGroupList;
    }

    /**
     * <p>[概 要] 時計情報（最大最小値採取日付）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 時計情報（最大最小値採取日付）
     */
    public ClockInfo getMaxMinValClockInfo() {
        return maxMinValClockInfo;
    }

    /**
     * <p>[概 要] 時計情報（最大最小値採取日付）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMinMaxValClockInfo 時計情報（最大最小値採取日付）
     */
    public void setMaxMinValClockInfo(ClockInfo newMinMaxValClockInfo) {
        maxMinValClockInfo = newMinMaxValClockInfo;
    }

    /**
     * <p>[概 要] 最大最小値計測情報のリストを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最大最小値計測情報のリスト
     */
    public MaxMinKeisokuGroupList getMaxMinKeisokuGroupList() {
        return maxMinKeisokuGroupList;
    }

    /**
     * <p>[概 要] 最大最小値計測情報のリストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMaxMinValKeisokuGroupList 最大最小値計測情報のリスト
     */
    public void setMaxMinKeisokuGroupList(
                    MaxMinKeisokuGroupList newMaxMinValKeisokuGroupList) {
        maxMinKeisokuGroupList = newMaxMinValKeisokuGroupList;
    }

    /**
     * <p>[概 要] このクラスのインスタンスを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param pathInfo 接続パス情報
     * @return このクラスのインスタンス
     */
    protected AbstractEisMessage newInstance(IConnectionPathInfo pathInfo) {
        return new DayReptInfoExtrMsgBO(pathInfo);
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
            centerDivId,
            reUaNo,
            teikokuValClockInfo,
            procResult,
            errCd,
            reStat,
            groupList,
            maxMinValClockInfo,
            maxMinKeisokuGroupList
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
        centerDivId = (CenterDivId)items[1];
        reUaNo = (REUANo)items[2];
        teikokuValClockInfo = (ClockInfo)items[3];
        procResult = (ProcResult)items[4];
        errCd = (ErrCd)items[5];
        reStat = (REStat)items[6];
        groupList = (DayReptInfoExtrMsgGroupList)items[7];
        maxMinValClockInfo = (ClockInfo)items[8];
        maxMinKeisokuGroupList = (MaxMinKeisokuGroupList)items[9];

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
        sb.append(", centerDivId = ");
        sb.append(centerDivId);
        sb.append(", reUaNo = ");
        sb.append(reUaNo);
        sb.append(", teikokuValClockInfo = ");
        sb.append(teikokuValClockInfo);
        sb.append(", procResult = ");
        sb.append(procResult);
        sb.append(", errCd = ");
        sb.append(errCd);
        sb.append(", reStat = ");
        sb.append(reStat);
        sb.append(", groupList = ");
        sb.append(groupList);
        sb.append(", maxMinValClockInfo = ");
        sb.append(maxMinValClockInfo);
        sb.append(", maxMinKeisokuGroupList = ");
        sb.append(maxMinKeisokuGroupList);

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
 * $Log: DayReptInfoExtrMsgBO.java,v $
 * Revision 1.2  2017/05/17 04:16:19  h-koike
 * コーディング完了
 *
 */