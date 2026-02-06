package jp.co.ntt_f.ops.message.eis.mure;

import jp.co.ntt_f.ops.base.message.eis.AbstractEisMessage;
import jp.co.ntt_f.ops.base.message.eis.AbstractMureMessage;
import jp.co.ntt_f.ops.base.message.eis.IEisListItem;
import jp.co.ntt_f.ops.base.message.eis.IEisMessageItem;
import jp.co.ntt_f.ops.base.message.eis.items.mure.BusinessId;
import jp.co.ntt_f.ops.base.message.eis.items.mure.MureCommonHeader;
import jp.co.ntt_f.ops.base.message.eis.items.mure.ReId;
import jp.co.ntt_f.ops.message.eis.common.items.MeasInterval;
import jp.co.ntt_f.ops.message.eis.common.items.YoukyuId;
import jp.co.ntt_f.ops.message.eis.mure.group.REUANoList;
import jp.co.nttcom.raspberry.integration.systemconnection.IConnectionPathInfo;
//III-V1-4 対応 追加開始
import jp.co.nttcom.raspberry.integration.systemconnection.messagedefinition.MessageFormatInfo;
//III-V1-4 対応 追加終了

/**
 * <p>[概 要] 定間隔計測開始要求電文です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2017/05/12 III-V1-4 対応。</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.2 $</p>
 * @author 長野 初美
 * @author 2017/05/12 小池 弘幸 III-V1-4 変更
 */
public final class RegIntMeasStartReqBO extends AbstractMureMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RegIntMeasStartReqBO.java,v 1.2 2017/05/17 04:16:14 h-koike Exp $";

    /**
     * この電文の業務識別子です。
     */
    private static final BusinessId BUSINESS_ID = new BusinessId("M7010102");

    /**
     * この電文の RE・ID です。
     */
    private static final ReId RE_ID = new ReId(new byte[] {(byte) 0x87, (byte) 0x40 });

    /**
     * 要求 ID です。
     */
    private YoukyuId youkyuId = YoukyuId.NULL;

    /**
     * 計測間隔を表現します。
     */
    private static final int MEAS_INTERVAL = 30;

    /**
     * 計測間隔です。
     */
    private MeasInterval measInterval = new MeasInterval((short) MEAS_INTERVAL);

    /**
     * RE・UA 番号のリストです。
     */
    private IEisListItem reUaNoList = new REUANoList();

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] this(<code>null</code>) へ処理を委譲します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public RegIntMeasStartReqBO() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 接続パス情報を指定してインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param pathInfo 接続パス情報
     */
    public RegIntMeasStartReqBO(IConnectionPathInfo pathInfo) {
        super(pathInfo);

        // Null オブジェクトを定数オブジェクトに置き換える
        setBusinessId(BUSINESS_ID);
        setReId(RE_ID);
    }

    /**
     * <p>[概 要] 要求 ID を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 要求 ID
     */
    public YoukyuId getYoukyuId() {
        return youkyuId;
    }

    /**
     * <p>[概 要] 要求 ID を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newYoukyuId 要求 ID
     */
    public void setYoukyuId(YoukyuId newYoukyuId) {
        youkyuId = newYoukyuId;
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
     * <p>[概 要] RE・UA 番号のリストを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return RE・UA 番号のリスト
     */
    public IEisListItem getReUaNoList() {
        return reUaNoList;
    }

    /**
     * <p>[概 要] RE・UA 番号のリストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newReUaNoList RE・UA 番号のリスト
     */
    public void setReUaNoList(IEisListItem newReUaNoList) {
        reUaNoList = newReUaNoList;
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
        sb.append(", youkyuId = ");
        sb.append(youkyuId);
        sb.append(", measInterval = ");
        sb.append(measInterval);
        sb.append(", reUaNoList = ");
        sb.append(reUaNoList);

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
        return new RegIntMeasStartReqBO(pathInfo);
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
            youkyuId,
            measInterval,
            reUaNoList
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
        youkyuId = (YoukyuId) items[1];
        measInterval = (MeasInterval) items[2];
        reUaNoList = (REUANoList) items[3];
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
 * $Log: RegIntMeasStartReqBO.java,v $
 * Revision 1.2  2017/05/17 04:16:14  h-koike
 * コーディング完了
 *
 */
