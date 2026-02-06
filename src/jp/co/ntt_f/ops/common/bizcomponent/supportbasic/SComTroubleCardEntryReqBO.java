package jp.co.ntt_f.ops.common.bizcomponent.supportbasic;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;

/**
 * <p>[概 要] 故障カードテーブル登録時のリクエストBOです。</p>
 * <p>[詳 細] 検索条件を保持します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 遠藤 充浩
 */
public class SComTroubleCardEntryReqBO extends AbstractCsMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SComTroubleCardEntryReqBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 故障カードＩＤです。
     */
    private int fdcId = NullValueConstants.INT_NULL;

    /**
     * 対応基本ＩＤです。
     */
    private long taiouId = NullValueConstants.LONG_NULL;

    /**
     * カード番号です。
     */
    private String cardNo;

    /**
     * ＳＯＰＨＩＡ故障カードＩＤです。
     */
    private String sophiaCardNo;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SComTroubleCardEntryReqBO() {
        super();
    }

    /**
     * <p>[概 要] コピーコンストラクタです。電文共通項目のみコピーします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param requestMessage  コピーの基になるメッセージ
     */
    public SComTroubleCardEntryReqBO(AbstractCsMessage requestMessage) {
        super(requestMessage);
    }

    /**
     * <p>[概 要] カード番号を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return カード番号
     */
    public String getCardNo() {
        return cardNo;
    }

    /**
     * <p>[概 要] カード番号を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCardNo カード番号
     */
    public void setCardNo(String newCardNo) {
        cardNo = newCardNo;
    }

    /**
     * <p>[概 要] 故障カードＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 故障カードＩＤ
     */
    public int getFdcId() {
        return fdcId;
    }

    /**
     * <p>[概 要] 故障カードＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFdcId 故障カードＩＤ
     */
    public void setFdcId(int newFdcId) {
        fdcId = newFdcId;
    }

    /**
     * <p>[概 要] ＳＯＰＨＩＡ故障カードＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ＳＯＰＨＩＡ故障カードＩＤ
     */
    public String getSophiaCardNo() {
        return sophiaCardNo;
    }

    /**
     * <p>[概 要] ＳＯＰＨＩＡ故障カードＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSophiaCardNo ＳＯＰＨＩＡ故障カードＩＤ
     */
    public void setSophiaCardNo(String newSophiaCardNo) {
        sophiaCardNo = newSophiaCardNo;
    }

    /**
     * <p>[概 要] 対応基本ＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応基本ＩＤ
     */
    public long getTaiouId() {
        return taiouId;
    }

    /**
     * <p>[概 要] 対応基本ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaiouId 対応基本ＩＤ
     */
    public void setTaiouId(long newTaiouId) {
        taiouId = newTaiouId;
    }
}

/*
 * $Log: SComTroubleCardEntryReqBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
