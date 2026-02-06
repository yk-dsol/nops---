package jp.co.ntt_f.ops.message.eis.mure;

import jp.co.ntt_f.ops.base.message.eis.AbstractEisMessage;
import jp.co.ntt_f.ops.base.message.eis.AbstractMureMessage;
import jp.co.ntt_f.ops.base.message.eis.IEisMessageItem;
import jp.co.ntt_f.ops.base.message.eis.items.mure.BusinessId;
import jp.co.ntt_f.ops.base.message.eis.items.mure.ForwardingType;
import jp.co.ntt_f.ops.base.message.eis.items.mure.MureCommonHeader;
import jp.co.ntt_f.ops.base.message.eis.items.mure.ReId;
import jp.co.ntt_f.ops.message.eis.common.items.REUANo;
import jp.co.ntt_f.ops.message.eis.common.items.RelayNo;
import jp.co.nttcom.raspberry.integration.systemconnection.IConnectionPathInfo;
//III-V1-4 対応 追加開始
import jp.co.nttcom.raspberry.integration.systemconnection.messagedefinition.MessageFormatInfo;
//III-V1-4 対応 追加終了


/**
 * <p>[概 要] リレー制御依頼電文です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2017/05/12 III-V1-4 対応。</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.2 $</p>
 * @author 原口 雅則
 * @author 2017/05/12 小池 弘幸 III-V1-4 変更
 */
public final class RelayCtrlReqMsgBO extends AbstractMureMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RelayCtrlReqMsgBO.java,v 1.2 2017/05/17 04:16:15 h-koike Exp $";

    /**
     * この電文の業務識別子です。
     */
    private static final BusinessId BUSINESS_ID = new BusinessId("M9010102");

    /**
     * この電文の RE・ID です。
     */
    private static final ReId RE_ID = new ReId(new byte[] {(byte) 0x86, (byte) 0xE6 });

    /**
     * RE・UA 番号です。
     */
    private REUANo reUaNo = REUANo.NULL;

    /**
     * リレ番号です。
     */
    private RelayNo relayNo = RelayNo.NULL;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] this(<code>null</code>) へ処理を委譲します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public RelayCtrlReqMsgBO() {

        this(null);
    }


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 接続パス情報を指定してインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param pathInfo 接続パス情報
     */
    public RelayCtrlReqMsgBO(IConnectionPathInfo pathInfo) {

        super(pathInfo);

        // Null オブジェクトを定数オブジェクトに置き換える
        setBusinessId(BUSINESS_ID);
        setReId(RE_ID);
        setForwardingType(ForwardingType.SINGLE);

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
     * <p>[概 要] リレ番号を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return リレ番号
     */
    public RelayNo getRelayNo() {

        return relayNo;
    }

    /**
     * <p>[概 要] リレ番号を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRelayNo リレ番号
     */
    public void setRelayNo(RelayNo newRelayNo) {

        relayNo = newRelayNo;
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
        sb.append(", relayNo = ");
        sb.append(relayNo);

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

        return new RelayCtrlReqMsgBO(pathInfo);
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
                        relayNo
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

        commonHeader = (MureCommonHeader) items[0];
        reUaNo = (REUANo) items[1];
        relayNo = (RelayNo) items[2];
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
 * $Log: RelayCtrlReqMsgBO.java,v $
 * Revision 1.2  2017/05/17 04:16:15  h-koike
 * コーディング完了
 *
 */
