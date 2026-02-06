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
import jp.co.ntt_f.ops.message.eis.common.items.REUANo;
import jp.co.ntt_f.ops.message.eis.mure.group.DvatInfoList;
import jp.co.nttcom.raspberry.integration.systemconnection.IConnectionPathInfo;
//III-V1-4 対応 追加開始
import jp.co.nttcom.raspberry.integration.systemconnection.messagedefinition.MessageFormatInfo;
//III-V1-4 対応 追加終了

/**
 * <p>[概 要] 計測しきい値逸脱初期情報電文を表現します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] MURE/IMRE からの通知でのみ使用される電文のため、本来の性質は読み取り
 *            専用となります。このため、個別部の setter メソッドについては定義を
 *            省略しています。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2017/05/12 III-V1-4 対応。</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.2 $</p>
 * @author 大羽 秀樹
 * @author 2017/05/12 小池 弘幸 III-V1-4 変更
 */
public final class MeasThrhldDvatInitInfoBO extends AbstractMureMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MeasThrhldDvatInitInfoBO.java,v 1.2 2017/05/17 04:16:15 h-koike Exp $";

    /**
     * RE・UA 番号です。
     */
    private REUANo reUaNo = REUANo.NULL;

    /**
     * 時計情報です。
     */
    private ClockInfo clockInfo = ClockInfo.NULL;

    /**
     * 予備です。
     */
    private ReservedItem reserve = ReservedItem.RESERVED_ITEM_1;

    /**
     * 処理結果です。
     */
    private ProcResult procResult = ProcResult.NULL;

    /**
     * エラーコードです。
     */
    private ErrCd errCode = ErrCd.NULL;

    /**
     * 逸脱情報(グループ)のリストです。
     */
    private IEisListItem dvatInfoList = EisUtil.unmodifiableListItem(new DvatInfoList());

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] this(<code>null</code>) へ処理を委譲します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public MeasThrhldDvatInitInfoBO() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 接続パス情報を指定してインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param pathInfo 接続パス情報
     */
    public MeasThrhldDvatInitInfoBO(IConnectionPathInfo pathInfo) {
        super(pathInfo);
    }

    /**
     * <p>[概 要] RE・UA 番号を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return RE・UA 番号
     */
    public REUANo getREUANo() {
        return reUaNo;
    }

    /**
     * <p>[概 要] 時計情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 時計情報
     */
    public ClockInfo getClockInfo() {
        return clockInfo;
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
    public ErrCd getErrCode() {
        return errCode;
    }

    /**
     * <p>[概 要] 逸脱情報(グループ)のリストを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 逸脱情報(グループ)のリスト
     */
    public IEisListItem getDvatInfoList() {
        return dvatInfoList;
    }

    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append(commonHeader);
        sb.append(", reUaNo = ");
        sb.append(reUaNo);
        sb.append(", clockInfo = ");
        sb.append(clockInfo);
        sb.append(", procResult = ");
        sb.append(procResult);
        sb.append(", errCode = ");
        sb.append(errCode);

        if (procResult.isNormal()) {
            sb.append(", dvatInfoList = ");
            sb.append(dvatInfoList);
        }

        return sb.toString();

    }

    /**
     * <p>[概 要] このクラスのインスタンスを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param pathInfo 接続パス情報
     * @return このクラスのインスタンス
     */
    protected AbstractEisMessage newInstance(IConnectionPathInfo pathInfo) {
        return new MeasThrhldDvatInitInfoBO(pathInfo);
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
            clockInfo,
            reserve,
            procResult,
            errCode,
            dvatInfoList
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
        clockInfo = (ClockInfo)items[2];
        reserve = (ReservedItem)items[3];
        procResult = (ProcResult)items[4];
        errCode = (ErrCd)items[5];
        dvatInfoList = EisUtil.unmodifiableListItem((IEisListItem)items[6]);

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

        // まず、このメソッドの呼び出しタイミングが逸脱情報リストを生成できなかった場合で
        // あることを確認する。それ以外のタイミングは一切許容しない。
        if (!((items[5] != null) && (items[6] == null))) {
            return false;
        }

        // さらに処理結果が異常であるかどうかを確認する。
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
 * $Log: MeasThrhldDvatInitInfoBO.java,v $
 * Revision 1.2  2017/05/17 04:16:15  h-koike
 * コーディング完了
 *
 */
