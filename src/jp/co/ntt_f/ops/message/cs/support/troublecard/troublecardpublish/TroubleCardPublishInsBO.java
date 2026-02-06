package jp.co.ntt_f.ops.message.cs.support.troublecard.troublecardpublish;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.message.cs.support.common.AbstractSupportRequestMsgBO;

/**
 * <p>[概 要] 関連設備FDC発行（設備選択）のＦＤＣ発行機能の要求／応答ビジネスオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 遠藤 充浩
 */
public class TroubleCardPublishInsBO extends AbstractSupportRequestMsgBO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TroubleCardPublishInsBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * メッセージIDです。
     */
    public static final String MESSAGE_ID = "BF3101";

    /**
     * 対応基本IDです。
     */
    private long taiouId = NullValueConstants.LONG_NULL;

    /**
     * 対応番号です。
     */
    private String taiouNo;

    /**
     * FDC番号(カード番号)です。
     */
    private String fdcNo;

    /**
     * SOPHIA故障カードIDです。
     */
    private String sophiaTroubleCardId;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public TroubleCardPublishInsBO() {
        super();
        setMessageId(MESSAGE_ID);
    }

    /**
     * <p>[概 要] コピーコンストラクタです。電文共通項目のみコピーします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param requestMessage  コピーの基になるメッセージ
     */
    public TroubleCardPublishInsBO(AbstractCsMessage requestMessage) {
        super(requestMessage);
        setMessageId(MESSAGE_ID);
    }

    /**
     * <p>[概 要] FDC番号(カード番号)を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return FDC番号(カード番号)
     */
    public String getFdcNo() {
        return fdcNo;
    }

    /**
     * <p>[概 要] FDC番号(カード番号)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFdcNo FDC番号(カード番号)
     */
    public void setFdcNo(String newFdcNo) {
        fdcNo = newFdcNo;
    }

    /**
     * <p>[概 要] SOPHIA故障カードIDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return SOPHIA故障カードID
     */
    public String getSophiaTroubleCardId() {
        return sophiaTroubleCardId;
    }

    /**
     * <p>[概 要] SOPHIA故障カードIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSophiaTroubleCardId SOPHIA故障カードID
     */
    public void setSophiaTroubleCardId(String newSophiaTroubleCardId) {
        sophiaTroubleCardId = newSophiaTroubleCardId;
    }

    /**
     * <p>[概 要] 対応基本IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応基本ID
     */
    public long getTaiouId() {
        return taiouId;
    }

    /**
     * <p>[概 要] 対応基本IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaiouId 対応基本ID
     */
    public void setTaiouId(long newTaiouId) {
        taiouId = newTaiouId;
    }

    /**
     * <p>[概 要] 対応番号を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応番号
     */
    public String getTaiouNo() {
        return taiouNo;
    }

    /**
     * <p>[概 要] 対応番号を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaiouNo 対応番号
     */
    public void setTaiouNo(String newTaiouNo) {
        taiouNo = newTaiouNo;
    }
}

/*
 * $Log: TroubleCardPublishInsBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
