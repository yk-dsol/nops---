package jp.co.ntt_f.ops.mediation.base.services.eis.mure;

import jp.co.nttcom.raspberry.common.connection.IMessage;
import jp.co.nttcom.raspberry.integration.systemconnection.IConnectionPathInfo;
import jp.co.nttcom.raspberry.integration.systemconnection.messagedefinition.ComwareMessageDefinitionException;

import jp.co.ntt_f.ops.base.message.eis.AbstractMureMessage;
import jp.co.ntt_f.ops.base.message.eis.items.common.CenterDivId;
import jp.co.ntt_f.ops.base.message.eis.items.common.OpcSbtCd;
import jp.co.ntt_f.ops.base.services.eis.AbstractRootMessageCreator;
import jp.co.ntt_f.ops.base.util.log.DecodeErrorLogHelper;

/**
 * <p>[概 要] MURE/IMRE から電文を受信した際に Raspberry フレームワークによって
 *            起動される電文生成オブジェクトです。</p>
 * <p>[詳 細] スーパークラスのクラス説明を参照して下さい。</p>
 * <p>[備 考] スーパークラスのクラス説明を参照して下さい。</p>
 * <p>[同 期] スレッドセーフ - このクラスのインスタンスは可変ですが、
 *            全てのメソッドが複数のスレッドから並行して使用できるよう
 *            十分な内部での同期を含んでいます。外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 */
public final class MureMessageCreator extends AbstractRootMessageCreator {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MureMessageCreator.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "MURE/IMRE電文受信処理";

    /**
     * 電文 ID のオフセットです。
     */
    private static final int MESSAGE_ID_OFFSET = 10;

    /**
     * 電文 ID の長さです。
     */
    private static final int MESSAGE_ID_LENGTH = 8;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public MureMessageCreator() {
    }

    /**
     * <p>[概 要] 電文のバイトシーケンスから新しい電文オブジェクトのインスタンスを
     *            生成します。</p>
     * <p>[詳 細] スーパークラスの createMessage メソッドを実行し、生成された電文
     *            オブジェクトにセンタ接続装置 ID と東西 OPC 識別コードを設定します。</p>
     * <p>[備 考] 生成される電文オブジェクトが jp.co.ntt_f.ops.base.message.eis.AbstractMureMessage
     *            のサブクラスでない場合、例外がスローされます。</p>
     * @param byteMessage 電文のバイトシーケンス
     * @param pathInfo 接続パス情報
     * @return 新しい電文オブジェクトのインスタンス
     * @throws ComwareMessageDefinitionException 電文の内容が異常である場合
     */
    public IMessage createMessage(byte[] byteMessage, IConnectionPathInfo pathInfo)
        throws ComwareMessageDefinitionException
    {

        if (pathInfo == null) {
            throw new ComwareMessageDefinitionException("ConnectionPathInfo is null");
        }

        String ipAddress = pathInfo.getIpAddress().getHostAddress();

        MureCommonInfoHolder holder = MureCommonInfoHolder.getInstance();
        MureCommonInfo mureInfo = holder.get(ipAddress);

        // すでに MURE/IMRE との常駐パスが切断されている場合は電文を破棄する
        if (mureInfo == null) {
            writeMessageDestructionLog(ipAddress, byteMessage);
            return null;
        }

        // MURE/IMRE から電文を受信したので、現在のヘルスチェック応答待ちは
        // 不要となる。よってヘルスチェック応答タイマタスクをキャンセルする
        MureUtil.cancelReplyTimerTask(mureInfo);

        IMessage message = super.createMessage(byteMessage, pathInfo);

        if (message == null) {
            return null;
        }

        CenterDivId centerDivId
            = new CenterDivId(mureInfo.getCenterDivId());
        OpcSbtCd opcSbtCd
            = new OpcSbtCd(mureInfo.getOpcSbtCd());

        AbstractMureMessage mureMessage = (AbstractMureMessage)message;
        mureMessage.setCenterDivId(centerDivId);
        mureMessage.setOpcSbtCd(opcSbtCd);

        return message;

    }

    /**
     * <p>[概 要] 電文 ID のオフセットを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 電文 ID のオフセット
     */
    protected int getMessageIdOffset() {
        return MESSAGE_ID_OFFSET;
    }

    /**
     * <p>[概 要] 電文 ID のバイト数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 電文 ID のバイト数
     */
    protected int getMessageIdLength() {
        return MESSAGE_ID_LENGTH;
    }

    /**
     * <p>[概 要] 電文を破棄した場合のログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ipAddress MURE/IMRE の IP アドレス
     * @param byteMessage 電文のバイトシーケンス
     */
    private void writeMessageDestructionLog(String ipAddress, byte[] byteMessage) {

        DecodeErrorLogHelper logHelper = new DecodeErrorLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setMessageId("LJ01012");
        logHelper.setMessageValues(new String[] {ipAddress});
        logHelper.setByteMessage(byteMessage);
        logHelper.writeLog();

    }

}

/*
 * $Log: MureMessageCreator.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
