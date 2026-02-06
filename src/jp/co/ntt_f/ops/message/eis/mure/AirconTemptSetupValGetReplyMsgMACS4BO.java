package jp.co.ntt_f.ops.message.eis.mure;

import jp.co.ntt_f.ops.base.message.eis.AbstractEisMessage;
import jp.co.ntt_f.ops.base.message.eis.AbstractMureMessage;
import jp.co.ntt_f.ops.base.message.eis.IEisMessageItem;
import jp.co.ntt_f.ops.base.message.eis.items.ReservedItem;
import jp.co.ntt_f.ops.base.message.eis.items.mure.MureCommonHeader;
import jp.co.ntt_f.ops.message.eis.common.items.ChNo;
import jp.co.ntt_f.ops.message.eis.common.items.ClockInfo;
import jp.co.ntt_f.ops.message.eis.common.items.ErrCd;
import jp.co.ntt_f.ops.message.eis.common.items.Ondo;
import jp.co.ntt_f.ops.message.eis.common.items.ProcResult;
import jp.co.ntt_f.ops.message.eis.common.items.REUANo;
import jp.co.ntt_f.ops.message.eis.common.items.ShoriNo;
import jp.co.ntt_f.ops.message.eis.common.items.Uketuke;
import jp.co.ntt_f.ops.message.eis.common.items.UntnCd;
import jp.co.ntt_f.ops.message.eis.common.items.ZoneNo;
import jp.co.ntt_f.ops.message.eis.mure.group.AirconTemptSetupValGetReplyMsgMACS4GroupList;
import jp.co.nttcom.raspberry.integration.systemconnection.IConnectionPathInfo;
//III-V1-4 対応 追加開始
import jp.co.nttcom.raspberry.integration.systemconnection.messagedefinition.MessageFormatInfo;
//III-V1-4 対応 追加終了


/**
 * <p>[概 要] 空調温度設定値取得応答電文（ＭＡＣＳⅣ）です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] MURE/IMRE からの通知でのみ使用される電文のため、本来の性質は読み取り
 *            専用となります。このため、個別部の setter メソッドについては定義を
 *            省略しています。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2017/05/12 III-V1-4 対応</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.2 $</p>
 * @author 原口 雅則
 * @author 2017/05/12 小池 弘幸 III-V1-4 変更
 */
public final class AirconTemptSetupValGetReplyMsgMACS4BO extends AbstractMureMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AirconTemptSetupValGetReplyMsgMACS4BO.java,v 1.2 2017/05/17 04:16:15 h-koike Exp $";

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
    private ErrCd errCd = ErrCd.NULL;

    /**
     * チャネル番号です。
     */
    private ChNo chNo = ChNo.NULL;

    /**
     * 処理番号です。
     */
    private ShoriNo shoriNo = ShoriNo.NULL;

    /**
     * ゾーン番号です。
     */
    private ZoneNo zoneNo = ZoneNo.NULL;

    /**
     * 受付結果です。
     */
    private Uketuke uketuke = Uketuke.NULL;

    /**
     * 室内温度です。
     */
    private Ondo ondo = Ondo.NULL;

    /**
     * 運転モードです。
     */
    private UntnCd untnCd = UntnCd.NULL;

    /**
     * 繰り返し部のリストです。
     */
    private AirconTemptSetupValGetReplyMsgMACS4GroupList groupList =
                                    new AirconTemptSetupValGetReplyMsgMACS4GroupList();

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] this(<code>null</code>) へ処理を委譲します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public AirconTemptSetupValGetReplyMsgMACS4BO() {

        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 接続パス情報を指定してインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param pathInfo 接続パス情報
     */
    public AirconTemptSetupValGetReplyMsgMACS4BO(IConnectionPathInfo pathInfo) {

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
     * <p>[概 要] 時計情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 時計情報
     */
    public ClockInfo getClockInfo() {

        return clockInfo;
    }

    /**
     * <p>[概 要] 予備を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 予備
     */
    public ReservedItem getReservedItem() {

        return reserve;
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
     * <p>[概 要] チャネル番号を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return チャネル番号
     */
    public ChNo getChNo() {

        return chNo;
    }

    /**
     * <p>[概 要] 処理番号を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 処理番号
     */
    public ShoriNo getShoriNo() {

        return shoriNo;
    }

    /**
     * <p>[概 要] ゾーン番号を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ゾーン番号
     */
    public ZoneNo getZoneNo() {

        return zoneNo;
    }

    /**
     * <p>[概 要] 受付結果を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 受付結果
     */
    public Uketuke getUketuke() {

        return uketuke;
    }

    /**
     * <p>[概 要] 室内温度を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 室内温度
     */
    public Ondo getOndo() {

        return ondo;
    }

    /**
     * <p>[概 要] 運転モードを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 運転モード
     */
    public UntnCd getUntnCd() {

        return untnCd;
    }

    /**
     * <p>[概 要] 繰り返し部のリストを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 繰り返し部のリスト
     */
    public AirconTemptSetupValGetReplyMsgMACS4GroupList getGroupList() {
        return groupList;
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
        sb.append(", clockInfo = ");
        sb.append(clockInfo);
        sb.append(", procResult = ");
        sb.append(procResult);
        sb.append(", errCd = ");
        sb.append(errCd);
        sb.append(", chNo = ");
        sb.append(chNo);
        sb.append(", shoriNo = ");
        sb.append(shoriNo);
        sb.append(", zoneNo = ");
        sb.append(zoneNo);
        if (procResult.isNormal()) {
            sb.append(", uketuke = ");
            sb.append(uketuke);
            sb.append(", ondo = ");
            sb.append(ondo);
            sb.append(", untnCd = ");
            sb.append(untnCd);
            sb.append(", groupList = ");
            sb.append(groupList);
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

        return new AirconTemptSetupValGetReplyMsgMACS4BO(pathInfo);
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
                        errCd,
                        chNo,
                        shoriNo,
                        zoneNo,
                        uketuke,
                        ondo,
                        untnCd,
                        groupList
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
        reUaNo     = (REUANo)      items[1];
        clockInfo  = (ClockInfo)   items[2];
        reserve    = (ReservedItem)items[3];
        procResult = (ProcResult)  items[4];
        errCd      = (ErrCd)       items[5];
        chNo       = (ChNo)        items[6];
        shoriNo    = (ShoriNo)     items[7];
        zoneNo     = (ZoneNo)      items[8];
        uketuke    = (Uketuke)     items[9];
        ondo       = (Ondo)        items[10];
        untnCd     = (UntnCd)      items[11];
        groupList  = (AirconTemptSetupValGetReplyMsgMACS4GroupList) items[12];

    }


    /**
     * <p>[概 要] バイトメッセージの形式が許容できるかどうかを返します。</p>
     * <p>[詳 細] ゾーン番号まで生成され、かつ処理結果が異常ならば、電文の内容が
     *            NG 応答であることが確定するため、true を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param items 新しく生成された電文項目オブジェクトの配列
     * @return バイトメッセージの形式が許容できるなら true、そうでなければ false
     */
    protected boolean isAllowableFormat(IEisMessageItem[] items) {

        // まず、このメソッドの呼び出しタイミングが継続フラグを生成できなかった場合で
        // あることを確認する。それ以外のタイミングは一切許容しない
        if (!((items[8] != null) && (items[9] == null))) {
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
 * $Log: AirconTemptSetupValGetReplyMsgMACS4BO.java,v $
 * Revision 1.2  2017/05/17 04:16:15  h-koike
 * コーディング完了
 *
 */
