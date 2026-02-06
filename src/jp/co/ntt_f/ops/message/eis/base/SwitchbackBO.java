package jp.co.ntt_f.ops.message.eis.base;

import jp.co.ntt_f.ops.base.message.eis.AbstractEisMessage;
import jp.co.ntt_f.ops.base.message.eis.AbstractNodeMessage;
import jp.co.ntt_f.ops.base.message.eis.IEisMessageItem;
import jp.co.ntt_f.ops.base.message.eis.items.node.EisMessageId;
import jp.co.ntt_f.ops.base.message.eis.items.node.NodeCommonHeader;
import jp.co.ntt_f.ops.message.eis.base.items.SwitchBackGroupLeaderFlag;
import jp.co.ntt_f.ops.message.eis.base.items.SwitchBackTarget;
import jp.co.nttcom.raspberry.integration.systemconnection.IConnectionPathInfo;
// III-V1-4 対応 追加開始
import jp.co.nttcom.raspberry.integration.systemconnection.messagedefinition.MessageFormatInfo;
// III-V1-4 対応 追加終了

/**
 * <p>[概 要] 切戻し電文を表現します。</p>
 * <p>[詳 細] 監視サーバ切戻し機能で、通信サーバから監視サーバへ強制送信される
 *            切戻しを通達する電文です。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2017/05/12 III-V1-4 対応</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.2 $</p>
 * @author 上田 友彦
 * @author 2017/05/12 小池 弘幸 III-V1-4 変更
 */
public final class SwitchbackBO extends AbstractNodeMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SwitchbackBO.java,v 1.2 2017/05/17 04:16:19 h-koike Exp $";

    /**
     * この電文のメッセージ ID です。
     */
    public static final EisMessageId MESSAGE_ID = new EisMessageId("DJ0001");

    /**
     * 切戻対象となるサーバのIPアドレスです。
     */
    private SwitchBackTarget switchBackTarget = SwitchBackTarget.NULL;

    /**
     * グループリーダ－フラグです。
     */
    private SwitchBackGroupLeaderFlag switchBackGroupLeaderFlag = SwitchBackGroupLeaderFlag.NULL;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] this(<code>null</code>) へ処理を委譲します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SwitchbackBO() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 接続パス情報を指定してインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param pathInfo 接続パス情報
     */
    public SwitchbackBO(IConnectionPathInfo pathInfo) {
        super(pathInfo);
    }

    /**
     * <p>[概 要] 切戻対象となるサーバのIPアドレスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 切戻対象となるサーバのIPアドレス
     */
    public SwitchBackTarget getSwitchBackTarget() {
        return switchBackTarget;
    }

    /**
     * <p>[概 要] 切戻対象となるサーバのIPアドレスを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSwitchBackTarget 切戻対象となるサーバのIPアドレス
     */
    public void setSwitchBackTarget(SwitchBackTarget newSwitchBackTarget) {
        switchBackTarget = newSwitchBackTarget;
    }

    /**
     * <p>[概 要] グループリーダ－フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return グループリーダ－フラグ
     */
    public SwitchBackGroupLeaderFlag getSwitchBackGroupLeaderFlag() {
        return switchBackGroupLeaderFlag;
    }

    /**
     * <p>[概 要] グループリーダ－フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSwitchBackGroupLeaderFlg グループリーダ－フラグ
     */
    public void setSwitchBackGroupLeaderFlag(SwitchBackGroupLeaderFlag newSwitchBackGroupLeaderFlg) {
        switchBackGroupLeaderFlag = newSwitchBackGroupLeaderFlg;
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
        sb.append(", switchBackTarget = ");
        sb.append(switchBackTarget);
        sb.append(", switchBackGroupLeaderFlag = ");
        sb.append(switchBackGroupLeaderFlag);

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
        return new SwitchbackBO(pathInfo);
    }

    /**
     * <p>[概 要] この電文オブジェクトのフォーマット情報を生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return この電文オブジェクトのフォーマット情報
     */
    protected IEisMessageItem[] getFormat() {
        return new IEisMessageItem[] {
                  commonHeader
                , switchBackTarget
                , switchBackGroupLeaderFlag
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
        switchBackTarget = (SwitchBackTarget)items[1];
        switchBackGroupLeaderFlag = (SwitchBackGroupLeaderFlag)items[2];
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
 * $Log: SwitchbackBO.java,v $
 * Revision 1.2  2017/05/17 04:16:19  h-koike
 * コーディング完了
 *
 */
