package jp.co.ntt_f.ops.message.eis.node;

import jp.co.ntt_f.ops.base.message.eis.AbstractEisMessage;
import jp.co.ntt_f.ops.base.message.eis.AbstractNodeMessage;
import jp.co.ntt_f.ops.base.message.eis.IEisMessageItem;
import jp.co.ntt_f.ops.base.message.eis.items.common.CenterDivId;
import jp.co.ntt_f.ops.base.message.eis.items.node.EisMessageId;
import jp.co.ntt_f.ops.base.message.eis.items.node.NodeCommonHeader;
import jp.co.ntt_f.ops.message.eis.common.items.MeasInterval;
import jp.co.ntt_f.ops.message.eis.node.group.FixtimeMeasExtrChgReqGroupList;
import jp.co.ntt_f.ops.message.eis.node.items.TeijiScheId;
import jp.co.ntt_f.ops.message.eis.node.items.TeijiYoukyuId;
import jp.co.nttcom.raspberry.integration.systemconnection.IConnectionPathInfo;
//III-V1-4 対応 追加開始
import jp.co.nttcom.raspberry.integration.systemconnection.messagedefinition.MessageFormatInfo;
//III-V1-4 対応 追加終了

/**
 * <p>[概 要] 定時計測採取変更要求電文(計測⇒通信)です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2017/05/12 III-V1-4 対応。</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.2 $</p>
 * @author 廣瀬 直之
 * @author 2017/05/12 小池 弘幸 III-V1-4 変更
 */
public class FixtimeMeasExtrChgReqBO extends AbstractNodeMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: FixtimeMeasExtrChgReqBO.java,v 1.2 2017/05/17 04:16:18 h-koike Exp $";

    /**
     * この電文のメッセージIDです。
     */
    public static final EisMessageId MESSAGE_ID = new EisMessageId("GC1009");

    /**
     * 定時計測要求IDです。
     */
    private TeijiYoukyuId teijiYoukyuId = TeijiYoukyuId.NULL;

    /**
     * 計測間隔です。
     */
    private MeasInterval measInterval = MeasInterval.NULL;

    /**
     * 定時計測スケジュールIDです。
     */
    private TeijiScheId teijiScheId = TeijiScheId.NULL;

    /**
     * センタ接続装置IDです。
     */
    private CenterDivId centerDivId = CenterDivId.NULL;

    /**
     * 繰り返し部のリストです。
     */
    private FixtimeMeasExtrChgReqGroupList groupList = new FixtimeMeasExtrChgReqGroupList();

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] this(<code>null</code>) へ処理を委譲します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public FixtimeMeasExtrChgReqBO() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 接続パス情報を指定してインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param pathInfo 接続パス情報
     */
    public FixtimeMeasExtrChgReqBO(IConnectionPathInfo pathInfo) {
        super(pathInfo);
        setEisMessageId(MESSAGE_ID);
    }

    /**
     * <p>[概 要] 定時計測要求IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 定時計測要求ID
     */
    public TeijiYoukyuId getTeijiYoukyuId() {
        return teijiYoukyuId;
    }

    /**
     * <p>[概 要] 定時計測要求IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTeijiYoukyuId 定時計測要求ID
     */
    public void setTeijiYoukyuId(TeijiYoukyuId newTeijiYoukyuId) {
        teijiYoukyuId = newTeijiYoukyuId;
    }

    /**
     * <p>[概 要] 計測間隔を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測間隔
     */
    public MeasInterval getMeasInterval() {
        return measInterval;
    }

    /**
     * <p>[概 要] 計測間隔を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMeasInterval 計測間隔
     */
    public void setMeasInterval(MeasInterval newMeasInterval) {
        measInterval = newMeasInterval;
    }

    /**
     * <p>[概 要] 定時計測スケジュールIDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 定時計測スケジュールID
     */
    public TeijiScheId getTeijiScheId() {
        return teijiScheId;
    }

    /**
     * <p>[概 要] 定時計測スケジュールIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTeijiScheId 定時計測スケジュールID
     */
    public void setTeijiScheId(TeijiScheId newTeijiScheId) {
        teijiScheId = newTeijiScheId;
    }

    /**
     * <p>[概 要] センタ接続装置IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return センタ接続装置ID
     */
    public CenterDivId getCenterDivId() {
        return centerDivId;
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
     * <p>[概 要] 繰り返し部のリストを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 繰り返し部のリスト
     */
    public FixtimeMeasExtrChgReqGroupList getGroupList() {
        return groupList;
    }

    /**
     * <p>[概 要] 繰り返し部のリストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGroupList 繰り返し部のリスト
     */
    public void setGroupList(FixtimeMeasExtrChgReqGroupList newGroupList) {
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
        return new FixtimeMeasExtrChgReqBO(pathInfo);
    }

    /**
     * <p>[概 要] この電文オブジェクトのフォーマット情報を生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return この電文オブジェクトのフォーマット情報
     */
    protected IEisMessageItem[] getFormat() {

        return new IEisMessageItem[] {commonHeader, teijiYoukyuId, measInterval, teijiScheId, centerDivId, groupList};

    }

    /**
     * <p>[概 要] フォーマット情報に従って生成された電文項目オブジェクトの参照を
     *            更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param items 新しく生成された電文項目オブジェクトの配列
     */
    protected void updateItemReferences(IEisMessageItem[] items) {

        commonHeader = (NodeCommonHeader) items[0];
        teijiYoukyuId = (TeijiYoukyuId) items[1];
        measInterval = (MeasInterval) items[2];
        teijiScheId = (TeijiScheId) items[3];
        centerDivId = (CenterDivId) items[4];
        groupList = (FixtimeMeasExtrChgReqGroupList) items[5];

    }

    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return オブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append(super.toString());
        sb.append(", teijiYoukyuId = ");
        sb.append(teijiYoukyuId);
        sb.append(", measInterval = ");
        sb.append(measInterval);
        sb.append(", teijiScheId = ");
        sb.append(teijiScheId);
        sb.append(", centerDivId = ");
        sb.append(centerDivId);
        sb.append(", groupList = ");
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
 * $Log: FixtimeMeasExtrChgReqBO.java,v $
 * Revision 1.2  2017/05/17 04:16:18  h-koike
 * コーディング完了
 *
 */