package jp.co.ntt_f.ops.message.eis.mure;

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
import jp.co.ntt_f.ops.message.eis.mure.items.KizokuFlg;
import jp.co.ntt_f.ops.message.eis.mure.items.SikibetuFlg;
import jp.co.ntt_f.ops.message.eis.mure.items.SindanInfo;
import jp.co.ntt_f.ops.message.eis.mure.items.SouchiNo;
import jp.co.ntt_f.ops.message.eis.mure.items.TextNo;
import jp.co.nttcom.raspberry.integration.systemconnection.IConnectionPathInfo;
//III-V1-4 対応 追加開始
import jp.co.nttcom.raspberry.integration.systemconnection.messagedefinition.MessageFormatInfo;
//III-V1-4 対応 追加終了


/**
 * <p>[概 要] 自動遠隔試験診断情報電文です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] MURE/IMRE からの通知でのみ使用される電文のため、本来の性質は読み取り
 *            専用となります。このため、個別部の setter メソッドについては定義を
 *            省略しています。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2006/08/16 CWK2-0095 MA 対応。
 *            2017/05/12 III-V1-4 対応。</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.2 $</p>
 * @author 原口 雅則
 * @author 2006/08/16 野崎 啓史 CWK2-0095 MA 故障対応
 * @author 2017/05/12 小池 弘幸 III-V1-4 変更
 */
public final class AutoRemoteTestCheckInfoBO extends AbstractMureMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AutoRemoteTestCheckInfoBO.java,v 1.2 2017/05/17 04:16:17 h-koike Exp $";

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
     * テキスト管理番号です。
     */
    private TextNo textNo = TextNo.NULL;

    /**
     * 継続フラグです。
     */
    private KizokuFlg kizokuFlg = KizokuFlg.NULL;

    /**
     * 識別フラグです。
     */
    private SikibetuFlg sikibetuFlg = SikibetuFlg.NULL;

    /**
     * 装置番号です。
     */
    private SouchiNo souchiNo = SouchiNo.NULL;

    /**
     * 診断情報です。
     */
    private SindanInfo sindanInfo = SindanInfo.NULL;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] this(<code>null</code>) へ処理を委譲します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public AutoRemoteTestCheckInfoBO() {

        this(null);
    }


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 接続パス情報を指定してインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param pathInfo 接続パス情報
     */
    public AutoRemoteTestCheckInfoBO(IConnectionPathInfo pathInfo) {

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
     * <p>[概 要] テキスト管理番号を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return テキスト管理番号
     */
    public TextNo getTextNo() {

        return textNo;
    }

    /**
     * <p>[概 要] 継続フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 継続フラグ
     */
    public KizokuFlg getKizokuFlg() {

        return kizokuFlg;
    }

    /**
     * <p>[概 要] 識別フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 継続フラグ
     */
    public SikibetuFlg getSikibetuFlg() {

        return sikibetuFlg;
    }

    /**
     * <p>[概 要] 装置番号を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 装置番号
     */
    public SouchiNo getSouchiNo() {

        return souchiNo;
    }

    /**
     * <p>[概 要] 診断情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 診断情報
     */
    public SindanInfo getSindanInfo() {

        return sindanInfo;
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
        sb.append(", textNo = ");
        sb.append(textNo);

        if (procResult.isNormal()) {
            sb.append(", kizokuFlg = ");
            sb.append(kizokuFlg);
            sb.append(", sikibetuFlg = ");
            sb.append(sikibetuFlg);
            sb.append(", sotiNo = ");
            sb.append(souchiNo);
            sb.append(", checkInfo = ");
            sb.append(sindanInfo);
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

        return new AutoRemoteTestCheckInfoBO(pathInfo);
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
            textNo,
            kizokuFlg,
            sikibetuFlg,
            souchiNo,
            sindanInfo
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
        reUaNo = (REUANo) items[1];
        clockInfo = (ClockInfo)items[2];
        reserve = (ReservedItem)items[3];
        procResult = (ProcResult)items[4];
        errCd = (ErrCd)items[5];
        chNo = (ChNo)items[6];
        shoriNo = (ShoriNo) items[7];
        textNo = (TextNo) items[8];
        kizokuFlg = (KizokuFlg) items[9];
        sikibetuFlg = (SikibetuFlg) items[10];
        souchiNo = (SouchiNo) items[11];
        sindanInfo = (SindanInfo) items[12];

    }

    /**
     * <p>[概 要] バイトメッセージの形式が許容できるかどうかを返します。</p>
     * <p>[詳 細] テキスト管理番号まで生成され、かつ処理結果が異常ならば、電文の内容が
     *            NG 応答であることが確定するため、true を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param items 新しく生成された電文項目オブジェクトの配列
     * @return バイトメッセージの形式が許容できるなら true、そうでなければ false
     */
    protected boolean isAllowableFormat(IEisMessageItem[] items) {

        // CWK2-0095MA 追加開始
        if (((ProcResult)items[4]).isNormal()) {
            if ((items[8] != null) && (items[9] != null)) {
                return true;
            }
            return false;
        }
        // CWK2-0095MA 追加終了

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
 * $Log: AutoRemoteTestCheckInfoBO.java,v $
 * Revision 1.2  2017/05/17 04:16:17  h-koike
 * コーディング完了
 *
 */