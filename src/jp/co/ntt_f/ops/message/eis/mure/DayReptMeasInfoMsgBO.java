package jp.co.ntt_f.ops.message.eis.mure;

import jp.co.ntt_f.ops.base.message.eis.AbstractEisMessage;
import jp.co.ntt_f.ops.base.message.eis.AbstractMureMessage;
import jp.co.ntt_f.ops.base.message.eis.IEisListItem;
import jp.co.ntt_f.ops.base.message.eis.IEisMessageItem;
import jp.co.ntt_f.ops.base.message.eis.items.ReservedItem;
import jp.co.ntt_f.ops.base.message.eis.items.mure.MureCommonHeader;
import jp.co.ntt_f.ops.base.message.eis.util.EisUtil;
import jp.co.ntt_f.ops.message.eis.common.items.ClockInfo;
import jp.co.ntt_f.ops.message.eis.common.items.ErrCd;
import jp.co.ntt_f.ops.message.eis.common.items.ProcResult;
import jp.co.ntt_f.ops.message.eis.common.items.REStat;
import jp.co.ntt_f.ops.message.eis.common.items.REUANo;
import jp.co.ntt_f.ops.message.eis.mure.group.MaxMinValMeasInfoGroupList;
import jp.co.ntt_f.ops.message.eis.mure.group.MeasInfoList;
import jp.co.nttcom.raspberry.integration.systemconnection.IConnectionPathInfo;
//III-V1-4 対応 追加開始
import jp.co.nttcom.raspberry.integration.systemconnection.messagedefinition.MessageFormatInfo;
//III-V1-4 対応 追加終了

/**
 * <p>[概 要] 日報計測情報電文です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] MURE/IMRE からの通知でのみ使用される電文のため、本来の性質は読み取り
 *            専用となります。このため、個別部の setter メソッドについては定義を
 *            省略しています。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2017/05/12 III-V1-4 対応。</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.2 $</p>
 * @author 長野 初美
 * @author 2017/05/12 小池 弘幸 III-V1-4 変更
 */
public final class DayReptMeasInfoMsgBO extends AbstractMureMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: DayReptMeasInfoMsgBO.java,v 1.2 2017/05/17 04:16:16 h-koike Exp $";

    /**
     * RE・UA 番号です。
     */
    private REUANo reUaNo = REUANo.NULL;

    /**
     * 時計情報（定刻値採取日時）です。
     */
    private ClockInfo teikokuValClockInfo = ClockInfo.NULL;

    /**
     * 予備です。
     */
    private ReservedItem reserve1 = ReservedItem.RESERVED_ITEM_1;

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
     * 定刻値（計測値）のリストです。
     */
    private IEisListItem teikokuValInfoList
        = EisUtil.unmodifiableListItem(new MeasInfoList());

    /**
     * 時計情報（最大最小値採取日付）です。
     */
    private ClockInfo maxMinValClockInfo = ClockInfo.NULL;

    /**
     * 予備です。
     */
    private ReservedItem reserve2 = ReservedItem.RESERVED_ITEM_1;

    /**
     * 最大最小値計測情報のリストです。
     */
    private IEisListItem maxMinValMeasInfoGroupList
                = EisUtil.unmodifiableListItem(new MaxMinValMeasInfoGroupList());


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] this(<code>null</code>) へ処理を委譲します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public DayReptMeasInfoMsgBO() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 接続パス情報を指定してインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param pathInfo 接続パス情報
     */
    public DayReptMeasInfoMsgBO(IConnectionPathInfo pathInfo) {
        super(pathInfo);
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
     * <p>[概 要] 時計情報（定刻値採取日時）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 時計情報（定刻値採取日時）
     */
    public ClockInfo getTteikokuValClockInfo() {
        return teikokuValClockInfo;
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
     * <p>[概 要] エラーコードを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return エラーコード
     */
    public ErrCd getErrCd() {
        return errCd;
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
     * <p>[概 要] 定刻値（計測値）のリストを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 定刻値（計測値）のリスト
     */
    public IEisListItem getTeikokuValInfoList() {
        return teikokuValInfoList;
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
     * <p>[概 要] 最大最小値計測情報のリストを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 繰り返し部のリスト
     */
    public IEisListItem getMaxMinValMeasInfoGroupList() {
        return maxMinValMeasInfoGroupList;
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
        sb.append(", reUaNo = ");
        sb.append(reUaNo);
        sb.append(", teikokuValClockInfo = ");
        sb.append(teikokuValClockInfo);
        sb.append(", procResult = ");
        sb.append(procResult);
        sb.append(", errCd = ");
        sb.append(errCd);

        if (procResult.isNormal()) {
            sb.append(", reStat = ");
            sb.append(reStat);
            sb.append(", teikokuValInfoList = ");
            sb.append(teikokuValInfoList);
            sb.append(", maxMinValClockInfo = ");
            sb.append(maxMinValClockInfo);
            sb.append(", maxMinValMeasInfoGroupList = ");
            sb.append(maxMinValMeasInfoGroupList);
        }

        return new String(sb);

    }

    /**
     * <p>[概 要] このクラスのインスタンスを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param pathInfo 接続パス情報
     * @return このクラスのインスタンス
     */
    protected AbstractEisMessage newInstance(IConnectionPathInfo pathInfo) {
        return new DayReptMeasInfoMsgBO(pathInfo);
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
            reUaNo,
            teikokuValClockInfo,
            reserve1,
            procResult,
            errCd,
            reStat,
            teikokuValInfoList,
            maxMinValClockInfo,
            reserve2,
            maxMinValMeasInfoGroupList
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

        commonHeader = (MureCommonHeader)items[0];
        reUaNo = (REUANo)items[1];
        teikokuValClockInfo = (ClockInfo)items[2];
        reserve1 = (ReservedItem)items[3];
        procResult = (ProcResult)items[4];
        errCd = (ErrCd)items[5];
        reStat = (REStat)items[6];
        teikokuValInfoList = EisUtil.unmodifiableListItem((IEisListItem)items[7]);
        maxMinValClockInfo = (ClockInfo)items[8];
        reserve2 = (ReservedItem)items[9];
        maxMinValMeasInfoGroupList = EisUtil.unmodifiableListItem((IEisListItem)items[10]);
    }

    /**
     * <p>[概 要] バイトメッセージの形式が許容できるかどうかを返します。</p>
     * <p>[詳 細] エラーコードまで生成され、かつ処理結果が異常ならば、電文の内容が
     *            NG 応答であることが確定するため、true を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param items 新しく生成された電文項目オブジェクトの配列
     * @return バイトメッセージの形式が許容できるなら true、そうでなければ false
     */
    protected boolean isAllowableFormat(IEisMessageItem[] items) {

        // まず、このメソッドの呼び出しタイミングが計測間隔を生成できなかった場合で
        // あることを確認する。それ以外のタイミングは一切許容しない
        if (!((items[5] != null) && (items[6] == null))) {
            return false;
        }

        // さらに処理結果が異常であるかどうかを確認する
        return (((ProcResult)items[4]).isAbnormal());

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
 * $Log: DayReptMeasInfoMsgBO.java,v $
 * Revision 1.2  2017/05/17 04:16:16  h-koike
 * コーディング完了
 *
 */
