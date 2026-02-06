package jp.co.ntt_f.ops.message.eis.node;

import jp.co.ntt_f.ops.base.message.eis.AbstractEisMessage;
import jp.co.ntt_f.ops.base.message.eis.AbstractNodeMessage;
import jp.co.ntt_f.ops.base.message.eis.IEisMessageItem;
import jp.co.ntt_f.ops.base.message.eis.items.common.CenterDivId;
import jp.co.ntt_f.ops.base.message.eis.items.node.EisMessageId;
import jp.co.ntt_f.ops.base.message.eis.items.node.NodeCommonHeader;
import jp.co.ntt_f.ops.message.eis.common.items.ShoriNo;
import jp.co.ntt_f.ops.message.eis.common.items.Uketuke;
import jp.co.ntt_f.ops.message.eis.common.items.ZoneNo;
import jp.co.ntt_f.ops.message.eis.node.group.AirconTemptSetupValChgReqMsgGroupList;
import jp.co.ntt_f.ops.message.eis.node.items.SerialChNo;
import jp.co.ntt_f.ops.message.eis.node.items.SotiKbnCd;
import jp.co.ntt_f.ops.message.eis.node.items.XferuaNo;
import jp.co.ntt_f.ops.message.eis.node.items.YoukyukId;
import jp.co.nttcom.raspberry.integration.systemconnection.IConnectionPathInfo;
//III-V1-4 対応 追加開始
import jp.co.nttcom.raspberry.integration.systemconnection.messagedefinition.MessageFormatInfo;
//III-V1-4 対応 追加終了

/**
 * <p>[概 要] 空調温度設定値変更要求電文です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2017/05/12 III-V1-4 対応。</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.2 $</p>
 * @author 原口 雅則
 * @author 2017/05/12 小池 弘幸 III-V1-4 変更
 */
public class AirconTemptSetupValChgReqMsgBO extends AbstractNodeMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AirconTemptSetupValChgReqMsgBO.java,v 1.2 2017/05/17 04:16:17 h-koike Exp $";

    /**
     * この電文のメッセージ ID です。
     */
    public static final EisMessageId MESSAGE_ID = new EisMessageId("FD1007");

    /**
     * センタ接続装置 ID です。
     */
    private CenterDivId centerDivId = CenterDivId.NULL;

    /**
     * 装置区分 CD です。
     */
    private SotiKbnCd sotiKbnCd = SotiKbnCd.NULL;

    /**
     * 情報転送装置 UA です。
     */
    private XferuaNo xferuaNo = XferuaNo.NULL;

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
     * 要求管理IDです。
     */
    private YoukyukId youkyukId = YoukyukId.NULL;

    /**
     * 繰り返し部のリストです。
     */
    private AirconTemptSetupValChgReqMsgGroupList groupList =
                                    new AirconTemptSetupValChgReqMsgGroupList();
    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] this(<code>null</code>) へ処理を委譲します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public AirconTemptSetupValChgReqMsgBO() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 接続パス情報を指定してインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param pathInfo 接続パス情報
     */
    public AirconTemptSetupValChgReqMsgBO(IConnectionPathInfo pathInfo) {
        super(pathInfo);
        setEisMessageId(MESSAGE_ID);
    }

    /**
     * <p>[概 要] センタ接続装置 ID を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return センタ接続装置 ID
     */
    public CenterDivId getCenterDivId() {
        return centerDivId;
    }

    /**
     * <p>[概 要] センタ接続装置 ID を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCenterDivId センタ接続装置 ID
     */
    public void setCenterDivId(CenterDivId newCenterDivId) {
        centerDivId = newCenterDivId;
    }

    /**
     * <p>[概 要] 装置区分 CD を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 装置区分 CD
     */
    public SotiKbnCd getSotiKbnCd() {
        return sotiKbnCd;
    }

    /**
     * <p>[概 要] 装置区分 CD を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotiKbnCd 装置区分 CD
     */
    public void setSotiKbnCd(SotiKbnCd newSotiKbnCd) {
        sotiKbnCd = newSotiKbnCd;
    }

    /**
     * <p>[概 要] 情報転送装置UA番号を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 情報転送装置UA番号
     */
    public XferuaNo getXferuaNo() {
        return xferuaNo;
    }

    /**
     * <p>[概 要] 情報転送装置UA番号を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newXferuaNo 情報転送装置UA番号
     */
    public void setXferuaNo(XferuaNo newXferuaNo) {
        xferuaNo = newXferuaNo;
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
     * <p>[概 要] シリアルチャネル番号を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSerialChNo シリアルチャネル番号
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
     * <p>[概 要] ゾーン番号を返します。</p>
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
     * <p>[概 要] 受付結果を返します。</p>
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
     * <p>[概 要] 要求管理IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 要求管理ID
     */
    public YoukyukId getYoukyukId() {

        return youkyukId;
    }

    /**
     * <p>[概 要] 要求管理IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newYoukyukId 要求管理ID
     */
    public void setYoukyukId(YoukyukId newYoukyukId) {

        youkyukId = newYoukyukId;
    }

    /**
     * <p>[概 要] 繰り返し部のリストを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 繰り返し部のリスト
     */
    public AirconTemptSetupValChgReqMsgGroupList getGroupList() {
        return groupList;
    }

    /**
     * <p>[概 要] 繰り返し部のリストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGroupList 繰り返し部のリスト
     */
    public void setGroupList(AirconTemptSetupValChgReqMsgGroupList newGroupList) {
        groupList = newGroupList;
    }

    /**
     * <p>[概 要] このクラスのインスタンスを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param pathInfo 接続パス情報
     * @return このクラスのインスタンス
     */
    protected AbstractEisMessage newInstance(IConnectionPathInfo pathInfo) {
        return new AirconTemptSetupValChgReqMsgBO(pathInfo);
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
            centerDivId,
            sotiKbnCd,
            xferuaNo,
            serialChNo,
            shoriNo,
            zoneNo,
            uketuke,
            youkyukId,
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

        commonHeader = (NodeCommonHeader)items[0];
        centerDivId  = (CenterDivId) items[1];
        sotiKbnCd    = (SotiKbnCd)   items[2];
        xferuaNo     = (XferuaNo)    items[3];
        serialChNo   = (SerialChNo)  items[4];
        shoriNo      = (ShoriNo)     items[5];
        zoneNo       = (ZoneNo)      items[6];
        uketuke      = (Uketuke)     items[7];
        youkyukId    = (YoukyukId)   items[8];
        groupList    = (AirconTemptSetupValChgReqMsgGroupList) items[9];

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
        sb.append(", sotiKbnCd = ");
        sb.append(sotiKbnCd);
        sb.append(", xferuaNo = ");
        sb.append(xferuaNo);
        sb.append(", serialChNo = ");
        sb.append(serialChNo);
        sb.append(", shoriNo = ");
        sb.append(shoriNo);
        sb.append(", zoneNo = ");
        sb.append(zoneNo);
        sb.append(", uketuke = ");
        sb.append(uketuke);
        sb.append(", youkyukId = ");
        sb.append(youkyukId);
        sb.append(", groupList =");
        sb.append(groupList);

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
 * $Log: AirconTemptSetupValChgReqMsgBO.java,v $
 * Revision 1.2  2017/05/17 04:16:17  h-koike
 * コーディング完了
 *
 */
