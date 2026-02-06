package jp.co.ntt_f.ops.message.eis.mure;

import java.io.ByteArrayInputStream;
import jp.co.ntt_f.ops.base.message.eis.AbstractEisMessage;
import jp.co.ntt_f.ops.base.message.eis.AbstractMureMessage;
import jp.co.ntt_f.ops.base.message.eis.IEisMessageItem;
import jp.co.ntt_f.ops.base.message.eis.items.ReservedItem;
import jp.co.ntt_f.ops.base.message.eis.items.mure.MureCommonHeader;
import jp.co.ntt_f.ops.message.eis.common.items.ChNo;
import jp.co.ntt_f.ops.message.eis.common.items.ClockInfo;
import jp.co.ntt_f.ops.message.eis.common.items.ErrCd;
import jp.co.ntt_f.ops.message.eis.common.items.ProcResult;
import jp.co.ntt_f.ops.message.eis.common.items.REUANo;
import jp.co.ntt_f.ops.message.eis.common.items.ShoriNo;
import jp.co.ntt_f.ops.message.eis.mure.items.WattmeterMeasInfo;
import jp.co.nttcom.raspberry.common.connection.IMessage;
import jp.co.nttcom.raspberry.integration.systemconnection.IConnectionPathInfo;
import jp.co.nttcom.raspberry.integration.systemconnection.messagedefinition.ComwareMessageDefinitionException;
//III-V1-4 対応 追加開始
import jp.co.nttcom.raspberry.integration.systemconnection.messagedefinition.MessageFormatInfo;
//III-V1-4 対応 追加終了


/**
 * <p>[概 要] 電力量計測応答電文クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2017/05/12 III-V1-4 対応。</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.2 $</p>
 * @author 山中 泉
 * @author 2017/05/12 小池 弘幸 III-V1-4 変更
 */
public final class WattmeterMeasReplyBO extends AbstractMureMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: WattmeterMeasReplyBO.java,v 1.2 2017/05/17 04:16:16 h-koike Exp $";

    /**
     * RE･UA番号です。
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
     * 電力量計測情報です。
     */
    private WattmeterMeasInfo wattmeterMeasInfo = WattmeterMeasInfo.NULL;

    /**
     * 処理番号です。
     */
    private ShoriNo shoriNo = ShoriNo.NULL;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] this(<code>null</code>) へ処理を委譲します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public WattmeterMeasReplyBO() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 接続パス情報を指定してインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param pathInfo 接続パス情報
     */
    public WattmeterMeasReplyBO(IConnectionPathInfo pathInfo) {
        super(pathInfo);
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
     * <p>[概 要] エラーコードを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return エラーコード
     */
    public ErrCd getErrCd() {
        return errCd;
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
     * <p>[概 要] 予備を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 予備
     */
    public ReservedItem getReserve() {
        return reserve;
    }

    /**
     * <p>[概 要] RE･UA番号を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return RE･UA番号
     */
    public REUANo getReUaNo() {
        return reUaNo;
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
     * <p>[概 要] 電力量計測情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 電力量計測情報
     */
    public WattmeterMeasInfo getWattmeterMeasInfo() {
        return wattmeterMeasInfo;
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
        sb.append(", clockInfo = ");
        sb.append(clockInfo);
        sb.append(", reserve = ");
        sb.append(reserve);
        sb.append(", procResult = ");
        sb.append(procResult);
        sb.append(", errCd = ");
        sb.append(errCd);
        sb.append(", chNo = ");
        sb.append(chNo);
        if (procResult.isNormal()) {
            sb.append(", wattmeterMeasInfo = ");
            sb.append(wattmeterMeasInfo);
        }
        if (procResult.isAbnormal()) {
            sb.append(", shoriNo = ");
            sb.append(shoriNo);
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
        return new WattmeterMeasReplyBO(pathInfo);
    }

    /**
     * <p>[概 要] この電文オブジェクトのフォーマット情報を生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return この電文オブジェクトのフォーマット情報
     */
    protected IEisMessageItem[] getFormat() {
        return new IEisMessageItem[]
            {commonHeader, reUaNo, clockInfo, reserve, procResult, errCd, chNo,
                            wattmeterMeasInfo, shoriNo};
    }

    /**
     * <p>[概 要] フォーマット情報に従って生成された電文項目オブジェクトの参照を
     *            更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param items 新しく生成された電文項目オブジェクトの配列
     */
    protected void updateItemReferences(IEisMessageItem[] items) {
        commonHeader = (MureCommonHeader) items[0];
        reUaNo = (REUANo) items[1];
        clockInfo = (ClockInfo) items[2];
        reserve = (ReservedItem) items[3];
        procResult = (ProcResult) items[4];
        errCd = (ErrCd) items[5];
        chNo = (ChNo) items[6];
        wattmeterMeasInfo = (WattmeterMeasInfo) items[7];
        shoriNo = (ShoriNo) items[8];
    }

    /**
     * <p>[概 要] 電力量計測応答電文を生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param byteMessage 電文の内容が設定されたバイト配列
     * @param newPathInfo 接続パス情報
     * @return バイト配列と接続パス情報に対応する新しい電文オブジェクトのインスタンス
     * @throws ComwareMessageDefinitionException 電文の内容が異常である場合
     */
    public IMessage createMessage(byte[] byteMessage, IConnectionPathInfo newPathInfo)
                    throws ComwareMessageDefinitionException {
        ByteArrayInputStream in = new ByteArrayInputStream(byteMessage);
        IEisMessageItem newMureCommonHeader = commonHeader.createItem(in);
        IEisMessageItem newReUaNo = reUaNo.createItem(in);
        IEisMessageItem newClockInfo = clockInfo.createItem(in);
        IEisMessageItem newReservedItem = reserve.createItem(in);
        IEisMessageItem newProcResult = procResult.createItem(in);
        IEisMessageItem newErrCd = errCd.createItem(in);
        IEisMessageItem newChNo = chNo.createItem(in);
        if (!((ProcResult) newProcResult).isValid()) {
            throw new IllegalArgumentException();
        }
        IEisMessageItem newWattmeterMeasInfo = WattmeterMeasInfo.NULL;
        IEisMessageItem newShoriNo = ShoriNo.NULL;
        // 処理結果が正常の場合は電力量計測情報を生成
        if (((ProcResult) newProcResult).isNormal()) {
            newWattmeterMeasInfo = wattmeterMeasInfo.createItem(in);
        // 処理結果が異常の場合は処理番号を生成
        } else if (((ProcResult) newProcResult).isAbnormal()) {
            newShoriNo = shoriNo.createItem(in);
        }
        IEisMessageItem[] newItems = new IEisMessageItem[]
            {newMureCommonHeader, newReUaNo, newClockInfo, newReservedItem,
                            newProcResult, newErrCd, newChNo, newWattmeterMeasInfo,
                            newShoriNo};
        WattmeterMeasReplyBO newWattmeterMeasReplyBO = (WattmeterMeasReplyBO) newInstance(newPathInfo);
        newWattmeterMeasReplyBO.updateItemReferences(newItems);
        return newWattmeterMeasReplyBO;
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
 * $Log: WattmeterMeasReplyBO.java,v $
 * Revision 1.2  2017/05/17 04:16:16  h-koike
 * コーディング完了
 *
 */
