package jp.co.ntt_f.ops.message.eis.node;

import jp.co.ntt_f.ops.base.message.eis.AbstractEisMessage;
import jp.co.ntt_f.ops.base.message.eis.AbstractNodeMessage;
import jp.co.ntt_f.ops.base.message.eis.IEisMessageItem;
import jp.co.ntt_f.ops.base.message.eis.items.node.EisMessageId;
import jp.co.ntt_f.ops.base.message.eis.items.node.NodeCommonHeader;
import jp.co.ntt_f.ops.base.message.eis.items.common.CenterDivId;
import jp.co.ntt_f.ops.message.eis.common.items.ShoriNo;
import jp.co.ntt_f.ops.message.eis.node.items.SerialChNo;
import jp.co.ntt_f.ops.message.eis.node.items.SotiId;
import jp.co.ntt_f.ops.message.eis.node.items.UntngId;
import jp.co.ntt_f.ops.message.eis.node.items.XferId;
import jp.co.ntt_f.ops.message.eis.node.items.XferuaNo;
import jp.co.nttcom.raspberry.integration.systemconnection.IConnectionPathInfo;
//III-V1-4 対応 追加開始
import jp.co.nttcom.raspberry.integration.systemconnection.messagedefinition.MessageFormatInfo;
//III-V1-4 対応 追加終了


/**
 * <p>[概 要] 運転状態要求情報電文です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2017/05/12 III-V1-4 対応。</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.2 $</p>
 * @author 山中 泉
 * @author 2017/05/12 小池 弘幸 III-V1-4 変更
 */
public class OpeStatReqInfoBO extends AbstractNodeMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: OpeStatReqInfoBO.java,v 1.2 2017/05/17 04:16:19 h-koike Exp $";

    /**
     * この電文のメッセージ ID です。
     */
    public static final EisMessageId MESSAGE_ID = new EisMessageId("FC1003");

    /**
     * センタ接続装置IDです。
     */
    private CenterDivId centerDivId = CenterDivId.NULL;

    /**
     * 情報転送装置IDです。
     */
    private XferId xferId = XferId.NULL;

    /**
     * 情報転送装置UAです。
     */
    private XferuaNo xferuaNo = XferuaNo.NULL;

    /**
     * 処理番号です。
     */
    private ShoriNo shoriNo = ShoriNo.NULL;

    /**
     * 監視装置IDです。
     */
    private SotiId sotiId = SotiId.NULL;

    /**
     * シリアルチャネル番号です。
     */
    private SerialChNo serialChNo = SerialChNo.NULL;

    /**
     * 運転状態グループIDです。
     */
    private UntngId untngId = UntngId.NULL;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public OpeStatReqInfoBO() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 接続パス情報を指定してインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param pathInfo 接続パス情報
     */
    public OpeStatReqInfoBO(IConnectionPathInfo pathInfo) {
        super(pathInfo);
        setEisMessageId(MESSAGE_ID);
    }

    /**
     * <p>[概 要] センタ接続装置IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return センタ接続装置ID
     */
    public CenterDivId getCenterDivId() {
        return centerDivId;
    }

    /**
     * <p>[概 要] シリアルチャネル番号を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return シリアルチャネル番号
     */
    public SerialChNo getSerialChNo() {
        return serialChNo;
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
     * <p>[概 要] 監視装置IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置ID
     */
    public SotiId getSotiId() {
        return sotiId;
    }

    /**
     * <p>[概 要] 運転状態グループIDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 運転状態グループID
     */
    public UntngId getUntngId() {
        return untngId;
    }

    /**
     * <p>[概 要] 情報転送装置UAを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 情報転送装置UA
     */
    public XferuaNo getXferuaNo() {
        return xferuaNo;
    }

    /**
     * <p>[概 要] センタ接続装置IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCenterDivId センタ接続装置ID
     */
    public void setCenterDivId(CenterDivId newCenterDivId) {
        centerDivId = newCenterDivId;
    }

    /**
     * <p>[概 要] シリアルチャネル番号を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSerialChNo シリアルチャネル番号
     */
    public void setSerialChNo(SerialChNo newSerialChNo) {
        serialChNo = newSerialChNo;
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
     * <p>[概 要] 監視装置IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotiId 監視装置ID
     */
    public void setSotiId(SotiId newSotiId) {
        sotiId = newSotiId;
    }

    /**
     * <p>[概 要] 運転状態グループIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUntngId 運転状態グループID
     */
    public void setUntngId(UntngId newUntngId) {
        untngId = newUntngId;
    }

    /**
     * <p>[概 要] 情報転送装置UAを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newXferuaNo 情報転送装置UA
     */
    public void setXferuaNo(XferuaNo newXferuaNo) {
        xferuaNo = newXferuaNo;
    }

    /**
     * <p>[概 要] 情報転送装置IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 情報転送装置ID
     */
    public XferId getXferId() {
        return xferId;
    }

    /**
     * <p>[概 要] 情報転送装置IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newXferId 情報転送装置ID
     */
    public void setXferId(XferId newXferId) {
        xferId = newXferId;
    }

    /**
     * <p>[概 要] このクラスのインスタンスを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param pathInfo 接続パス情報
     * @return このクラスのインスタンス
     */
    protected AbstractEisMessage newInstance(IConnectionPathInfo pathInfo) {
        return new OpeStatReqInfoBO(pathInfo);
    }

    /**
     * <p>[概 要] この電文オブジェクトのフォーマット情報を生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return この電文オブジェクトのフォーマット情報
     */
    protected IEisMessageItem[] getFormat() {
        return new IEisMessageItem[] {commonHeader, centerDivId, xferId, xferuaNo,
                        shoriNo, sotiId, serialChNo, untngId};
    }

    /**
     * <p>[概 要] フォーマット情報に従って生成された電文項目オブジェクトの参照を更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param items 新しく生成された電文項目オブジェクトの配列
     */
    protected void updateItemReferences(IEisMessageItem[] items) {
        commonHeader = (NodeCommonHeader) items[0];
        centerDivId = (CenterDivId) items[1];
        xferId = (XferId) items[2];
        xferuaNo = (XferuaNo) items[3];
        shoriNo = (ShoriNo) items[4];
        sotiId = (SotiId) items[5];
        serialChNo = (SerialChNo) items[6];
        untngId = (UntngId) items[7];
    }

    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {
        StringBuffer sb = new StringBuffer();
        sb.append(commonHeader.toString());
        sb.append(", centerDivId = ");
        sb.append(centerDivId.toString());
        sb.append(", xferId = ");
        sb.append(xferId.toString());
        sb.append(", xferuaNo = ");
        sb.append(xferuaNo.toString());
        sb.append(", shoriNo = ");
        sb.append(shoriNo.toString());
        sb.append(", sotiId = ");
        sb.append(sotiId.toString());
        sb.append(", serialChNo = ");
        sb.append(serialChNo.toString());
        sb.append(", untngId = ");
        sb.append(untngId.toString());
        return new String(sb);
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
 * $Log: OpeStatReqInfoBO.java,v $
 * Revision 1.2  2017/05/17 04:16:19  h-koike
 * コーディング完了
 *
 */