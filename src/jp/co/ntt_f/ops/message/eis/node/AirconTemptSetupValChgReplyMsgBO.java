package jp.co.ntt_f.ops.message.eis.node;

import jp.co.ntt_f.ops.base.message.eis.AbstractEisMessage;
import jp.co.ntt_f.ops.base.message.eis.AbstractNodeMessage;
import jp.co.ntt_f.ops.base.message.eis.IEisMessageItem;
import jp.co.ntt_f.ops.base.message.eis.items.node.EisMessageId;
import jp.co.ntt_f.ops.base.message.eis.items.node.NodeCommonHeader;
import jp.co.ntt_f.ops.message.eis.common.items.ClockInfo;
import jp.co.ntt_f.ops.message.eis.common.items.ErrCd;
import jp.co.ntt_f.ops.message.eis.common.items.ProcResult;
import jp.co.ntt_f.ops.message.eis.common.items.ShoriNo;
import jp.co.ntt_f.ops.message.eis.common.items.Uketuke;
import jp.co.ntt_f.ops.message.eis.common.items.ZoneNo;
import jp.co.ntt_f.ops.message.eis.node.items.SeigyoGid;
import jp.co.ntt_f.ops.message.eis.node.items.SerialChNo;
import jp.co.ntt_f.ops.message.eis.node.items.XferuaNo;
import jp.co.nttcom.raspberry.integration.systemconnection.IConnectionPathInfo;
//III-V1-4 対応 追加開始
import jp.co.nttcom.raspberry.integration.systemconnection.messagedefinition.MessageFormatInfo;
//III-V1-4 対応 追加終了

/**
 * <p>[概 要] 空調温度設定値変更応答電文です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2017/05/12 III-V1-4 対応。</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.2 $</p>
 * @author 原口 雅則
 * @author 2017/05/12 小池 弘幸 III-V1-4 変更
 */
public class AirconTemptSetupValChgReplyMsgBO extends AbstractNodeMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AirconTemptSetupValChgReplyMsgBO.java,v 1.2 2017/05/17 04:16:19 h-koike Exp $";

    /**
     * この電文のメッセージ ID です。
     */
    public static final EisMessageId MESSAGE_ID = new EisMessageId("FD1008");

    /**
     * 情報転送装置 UA です。
     */
    private XferuaNo xferuaNo = XferuaNo.NULL;

    /**
     * 時計情報です。
     */
    private ClockInfo clockInfo = ClockInfo.NULL;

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
    private SerialChNo serialChNo = SerialChNo.NULL;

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
     * 制御依頼グループ ID です。
     */
    private SeigyoGid seigyoGid = SeigyoGid.NULL;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] this(<code>null</code>) へ処理を委譲します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public AirconTemptSetupValChgReplyMsgBO() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 接続パス情報を指定してインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param pathInfo 接続パス情報
     */
    public AirconTemptSetupValChgReplyMsgBO(IConnectionPathInfo pathInfo) {
        super(pathInfo);
        setEisMessageId(MESSAGE_ID);
    }

    /**
     * <p>[概 要] 情報転送装置 UA を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 情報転送装置 UA
     */
    public XferuaNo getXferuaNo() {
        return xferuaNo;
    }

    /**
     * <p>[概 要] 情報転送装置 UA を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newXferuaNo 情報転送装置 UA
     */
    public void setXferuaNo(XferuaNo newXferuaNo) {
        xferuaNo = newXferuaNo;
    }

    /**
     * <p>[概 要] 時計情報を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 時計情報
     */
    public ClockInfo getClockInfo() {
        return clockInfo;
    }

    /**
     * <p>[概 要] 時計情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newClockInfo 時計情報
     */
    public void setClockInfo(ClockInfo newClockInfo) {
        clockInfo = newClockInfo;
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
     * <p>[概 要] チャネル番号を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return チャネル番号
     */
    public SerialChNo getSerialChNo() {

        return serialChNo;
    }

    /**
     * <p>[概 要] チャネル番号を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSerialChNo チャネル番号
     */
    public void setSerialChNo(SerialChNo newSerialChNo) {

        serialChNo = newSerialChNo;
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
     * <p>[概 要] 処理番号を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newShoriNo 処理番号
     */
    public void setShoriNo(ShoriNo newShoriNo) {

        shoriNo = newShoriNo;
    }

    /**
     * <p>[概 要] ゾーン番号を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ゾーン番号
     */
    public ZoneNo getZoneNo() {
        return zoneNo;
    }

    /**
     * <p>[概 要] ゾーン番号を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newZoneNo ゾーン番号
     */
    public void setZoneNo(ZoneNo newZoneNo) {
        zoneNo = newZoneNo;
    }

    /**
     * <p>[概 要] 受付結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 受付結果
     */
    public Uketuke getUketuke() {
        return uketuke;
    }

    /**
     * <p>[概 要] 受付結果を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUketuke 受付結果
     */
    public void setUketuke(Uketuke newUketuke) {
        uketuke = newUketuke;
    }

    /**
     * <p>[概 要] 制御依頼グループ ID を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 制御依頼グループ ID
     */
    public SeigyoGid getSeigyoGid() {
        return seigyoGid;
    }

    /**
     * <p>[概 要] 制御依頼グループ ID を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSeigyoGid 制御依頼グループ ID
     */
    public void setSeigyoGid(SeigyoGid newSeigyoGid) {
        seigyoGid = newSeigyoGid;
    }

    /**
     * <p>[概 要] このクラスのインスタンスを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param pathInfo 接続パス情報
     * @return このクラスのインスタンス
     */
    protected AbstractEisMessage newInstance(IConnectionPathInfo pathInfo) {
        return new AirconTemptSetupValChgReplyMsgBO(pathInfo);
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
            xferuaNo,
            clockInfo,
            procResult,
            errCd,
            serialChNo,
            shoriNo,
            zoneNo,
            uketuke,
            seigyoGid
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
        xferuaNo   = (XferuaNo)   items[1];
        clockInfo  = (ClockInfo)  items[2];
        procResult = (ProcResult) items[3];
        errCd      = (ErrCd)      items[4];
        serialChNo = (SerialChNo) items[5];
        shoriNo    = (ShoriNo)    items[6];
        zoneNo     = (ZoneNo)     items[7];
        uketuke    = (Uketuke)    items[8];
        seigyoGid  = (SeigyoGid)  items[9];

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
        sb.append(", xferuaNo =");
        sb.append(xferuaNo);
        sb.append(", clockInfo =");
        sb.append(clockInfo);
        sb.append(", procResult =");
        sb.append(procResult);
        sb.append(", errCd =");
        sb.append(errCd);
        sb.append(", serialChNo =");
        sb.append(serialChNo);
        sb.append(", shoriNo =");
        sb.append(shoriNo);
        sb.append(", zoneNo =");
        sb.append(zoneNo);
        sb.append(", uketuke =");
        sb.append(uketuke);
        sb.append(", seigyoGid =");
        sb.append(seigyoGid);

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
 * $Log: AirconTemptSetupValChgReplyMsgBO.java,v $
 * Revision 1.2  2017/05/17 04:16:19  h-koike
 * コーディング完了
 *
 */
