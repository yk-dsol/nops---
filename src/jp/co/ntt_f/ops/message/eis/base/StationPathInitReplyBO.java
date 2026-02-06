package jp.co.ntt_f.ops.message.eis.base;

import jp.co.nttcom.raspberry.common.connection.IMessage;
import jp.co.nttcom.raspberry.integration.systemconnection.IConnectionPathInfo;
import jp.co.nttcom.raspberry.integration.systemconnection.messagedefinition.ComwareMessageDefinitionException;
//III-V1-4 対応 追加開始
import jp.co.nttcom.raspberry.integration.systemconnection.messagedefinition.MessageFormatInfo;
//III-V1-4 対応 追加終了

import jp.co.ntt_f.ops.base.message.eis.AbstractEisMessage;
import jp.co.ntt_f.ops.base.message.eis.AbstractNodeMessage;
import jp.co.ntt_f.ops.base.message.eis.IEisMessageItem;
import jp.co.ntt_f.ops.base.message.eis.items.node.EisMessageId;
import jp.co.ntt_f.ops.base.message.eis.items.node.NodeCommonHeader;
import jp.co.ntt_f.ops.message.eis.base.items.CommDirectionDiv;
import jp.co.ntt_f.ops.message.eis.base.items.CommMethodDiv;
import jp.co.ntt_f.ops.message.eis.base.items.MsgDeliveryFlag;

/**
 * <p>[概 要] 常駐パス初期設定応答電文を表現します。</p>
 * <p>[詳 細] 常駐パス接続時にクライアントからサーバへ送信される電文です。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2017/05/12 III-V1-4 対応</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.2 $</p>
 * @author 重井 真
 * @author 2017/05/12 小池 弘幸 III-V1-4 変更
 */
public final class StationPathInitReplyBO extends AbstractNodeMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: StationPathInitReplyBO.java,v 1.2 2017/05/17 04:16:19 h-koike Exp $";

    /**
     * この電文のメッセージ ID です。
     */
    public static final EisMessageId MESSAGE_ID = new EisMessageId("JZ0002");

    /**
     * 通信方式区分です。
     */
    private CommMethodDiv commMethodDiv = CommMethodDiv.NULL;

    /**
     * 通信方向区分です。
     */
    private CommDirectionDiv commDirectionDiv = CommDirectionDiv.NULL;

    /**
     * メッセージ配達フラグです。
     */
    private MsgDeliveryFlag msgDeliveryFlag = MsgDeliveryFlag.NULL;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] this(<code>null</code>) へ処理を委譲します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public StationPathInitReplyBO() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 接続パス情報を指定してインスタンスを初期化します。</p>
     * <p>[備 考] メッセージ配達するかどうかを示す isDelivered は常に true を
     *            返すように設定されます。</p>
     * @param pathInfo 接続パス情報
     */
    public StationPathInitReplyBO(IConnectionPathInfo pathInfo) {
        super(pathInfo);
    }

    /**
     * <p>[概 要] バイト配列の内容から電文オブジェクトのインスタンスを生成します。</p>
     * <p>[詳 細] (以下を参照)</p>
     * <ol type="1">
     * <li>電文オブジェクトのインスタンス生成については抽象クラスの処理をそのまま
     *     使用します。</li>
     * <li>個別電文項目に含まれるメッセージ配達フラグの内容から、電文共通フィールドの
     *     メッセージ配達フラグを設定します。</li>
     * </ol>
     * <p>[備 考] 特にありません。</p>
     * @param byteMessage 電文の内容が設定されたバイト配列
     * @param newPathInfo 接続パス情報
     * @return バイト配列と接続パス情報に対応する新しい電文オブジェクトのインスタンス
     * @throws ComwareMessageDefinitionException 電文の内容が異常である場合
     */
    public IMessage createMessage(byte[] byteMessage, IConnectionPathInfo newPathInfo)
        throws ComwareMessageDefinitionException
    {

        StationPathInitReplyBO message
            = (StationPathInitReplyBO)super.createMessage(byteMessage, newPathInfo);

        message.setDelivered(message.getMsgDeliveryFlag().isDelivered());

        return message;

    }

    /**
     * <p>[概 要] 通信方式区分を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 通信方式区分
     */
    public CommMethodDiv getCommMethodDiv() {
        return commMethodDiv;
    }

    /**
     * <p>[概 要] 通信方式区分を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCommMethodDiv 通信方式区分
     */
    public void setCommMethodDiv(CommMethodDiv newCommMethodDiv) {
        commMethodDiv = newCommMethodDiv;
    }

    /**
     * <p>[概 要] 通信方向区分を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 通信方向区分
     */
    public CommDirectionDiv getCommDirectionDiv() {
        return commDirectionDiv;
    }

    /**
     * <p>[概 要] 通信方向区分を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCommDirectionDiv 通信方向区分
     */
    public void setCommDirectionDiv(CommDirectionDiv newCommDirectionDiv) {
        commDirectionDiv = newCommDirectionDiv;
    }

    /**
     * <p>[概 要] メッセージ配達フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return メッセージ配達フラグ
     */
    public MsgDeliveryFlag getMsgDeliveryFlag() {
        return msgDeliveryFlag;
    }

    /**
     * <p>[概 要] メッセージ配達フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMsgDeliveryFlag メッセージ配達フラグ
     */
    public void setMsgDeliveryFlag(MsgDeliveryFlag newMsgDeliveryFlag) {
        msgDeliveryFlag = newMsgDeliveryFlag;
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
        sb.append(", commMethodDiv = ");
        sb.append(commMethodDiv);
        sb.append(", commDirectionDiv = ");
        sb.append(commDirectionDiv);
        sb.append(", msgDeliveryFlag = ");
        sb.append(msgDeliveryFlag);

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
        return new StationPathInitReplyBO(pathInfo);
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
            commMethodDiv,
            commDirectionDiv,
            msgDeliveryFlag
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
        commMethodDiv = (CommMethodDiv)items[1];
        commDirectionDiv = (CommDirectionDiv)items[2];
        msgDeliveryFlag = (MsgDeliveryFlag)items[3];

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
 * $Log: StationPathInitReplyBO.java,v $
 * Revision 1.2  2017/05/17 04:16:19  h-koike
 * コーディング完了
 *
 */
