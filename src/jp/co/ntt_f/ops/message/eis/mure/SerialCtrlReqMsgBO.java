package jp.co.ntt_f.ops.message.eis.mure;

import jp.co.ntt_f.ops.base.message.eis.AbstractEisMessage;
import jp.co.ntt_f.ops.base.message.eis.AbstractMureMessage;
import jp.co.ntt_f.ops.base.message.eis.IEisMessageItem;
import jp.co.ntt_f.ops.base.message.eis.items.mure.BusinessId;
import jp.co.ntt_f.ops.base.message.eis.items.mure.MureCommonHeader;
import jp.co.ntt_f.ops.base.message.eis.items.mure.ReId;
import jp.co.ntt_f.ops.message.eis.common.items.ChNo;
import jp.co.ntt_f.ops.message.eis.common.items.SeigyoRelayNo;
import jp.co.ntt_f.ops.message.eis.common.items.REUANo;
import jp.co.ntt_f.ops.message.eis.mure.items.TextNo;
import jp.co.nttcom.raspberry.integration.systemconnection.IConnectionPathInfo;
//III-V1-4 対応 追加開始
import jp.co.nttcom.raspberry.integration.systemconnection.messagedefinition.MessageFormatInfo;
//III-V1-4 対応 追加終了


/**
 * <p>[概 要] シリアル制御依頼電文です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2017/05/12 III-V1-4 対応。</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.2 $</p>
 * @author 原口 雅則
 * @author 2017/05/12 小池 弘幸 III-V1-4 変更
 */
public final class SerialCtrlReqMsgBO extends AbstractMureMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SerialCtrlReqMsgBO.java,v 1.2 2017/05/17 04:16:16 h-koike Exp $";

    /**
     * この電文の業務識別子です。
     */
    private static final BusinessId BUSINESS_ID = new BusinessId("M9010202");

    /**
     * この電文の RE・ID です。
     */
    private static final ReId RE_ID = new ReId(new byte[] {(byte) 0xA4, (byte) 0xE0 });

    /**
     * RE・UA 番号です。
     */
    private REUANo reUaNo = REUANo.NULL;

    /**
     * チャネル番号です。
     */
    private ChNo chNo = ChNo.NULL;

    /**
     * 処理番号です。
     */
    private SeigyoRelayNo seigyoRelayNo = SeigyoRelayNo.NULL;

    /**
     * テキスト管理番号です。
     */
    private TextNo textNo = TextNo.NULL;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] this(<code>null</code>) へ処理を委譲します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SerialCtrlReqMsgBO() {

        this(null);
    }


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 接続パス情報を指定してインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param pathInfo 接続パス情報
     */
    public SerialCtrlReqMsgBO(IConnectionPathInfo pathInfo) {

        super(pathInfo);

        // Null オブジェクトを定数オブジェクトに置き換える
        setBusinessId(BUSINESS_ID);
        setReId(RE_ID);

    }


    /**
     * <p>[概 要] RE・UE 番号を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return RE・UE 番号
     */
    public REUANo getReUaNo() {

        return reUaNo;
    }

    /**
     * <p>[概 要] RE・UE 番号を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newReUaNo RE・UE 番号
     */
    public void setReUaNo(REUANo newReUaNo) {

        reUaNo = newReUaNo;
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
     * <p>[概 要] チャネル番号を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newChNo チャネル番号
     */
    public void setChNo(ChNo newChNo) {

        chNo = newChNo;
    }

    /**
     * <p>[概 要] 処理番号を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 処理番号
     */
    public SeigyoRelayNo getSeigyoRelayNo() {

        return seigyoRelayNo;
    }

    /**
     * <p>[概 要] 処理番号を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSeigyoRelayNo 処理番号
     */
    public void setSeigyoRelayNo(SeigyoRelayNo newSeigyoRelayNo) {

        seigyoRelayNo = newSeigyoRelayNo;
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
     * <p>[概 要] テキスト管理番号を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTextNo テキスト管理番号
     */
    public void setTextNo(TextNo newTextNo) {

        textNo = newTextNo;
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
        sb.append(", chNo = ");
        sb.append(chNo);
        sb.append(", seigyoRelayNo = ");
        sb.append(seigyoRelayNo);
        sb.append(", textNo = ");
        sb.append(textNo);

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

        return new SerialCtrlReqMsgBO(pathInfo);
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
                        chNo,
                        seigyoRelayNo,
                        textNo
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

        commonHeader  = (MureCommonHeader) items[0];
        reUaNo        = (REUANo) items[1];
        chNo          = (ChNo) items[2];
        seigyoRelayNo = (SeigyoRelayNo) items[3];
        textNo        = (TextNo) items[4];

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
 * $Log: SerialCtrlReqMsgBO.java,v $
 * Revision 1.2  2017/05/17 04:16:16  h-koike
 * コーディング完了
 *
 */
