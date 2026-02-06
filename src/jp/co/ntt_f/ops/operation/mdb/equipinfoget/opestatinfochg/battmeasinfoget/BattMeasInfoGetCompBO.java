package jp.co.ntt_f.ops.operation.mdb.equipinfoget.opestatinfochg.battmeasinfoget;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;


/**
 * <p>[概 要] 蓄電池計測情報取得完了電文です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/11/01 v3_1-437 新規。</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/11/01 野崎 啓史 初版
 */
public final class BattMeasInfoGetCompBO extends AbstractCsMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BattMeasInfoGetCompBO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 蓄電池計測情報取得完了受付処理のJMS QUEUE の JNDI名です。
     */
    public static final String QUEUE = "jms/BattMeasInfoGetCompAcceptMDBQueue";

    /**
     * 電文IDです。
     */
    public static final String MESSAGE_ID = "LC1017";

    /**
     * 運転状態グループIDです。
     */
    private long untngId = NullValueConstants.LONG_NULL;

    /**
     * 処理番号です。
     */
    private String shoriNo = null;

    /**
     * エラーCDです。
     */
    private String errorCd = null;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public BattMeasInfoGetCompBO() {
        super();
        setMessageId(MESSAGE_ID);
    }

    /**
     * <p>[概 要] 運転状態グループIDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 運転状態グループID
     */
    public long getUntngId() {
        return untngId;
    }

    /**
     * <p>[概 要] 運転状態グループIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUntngId 運転状態グループID
     */
    public void setUntngId(long newUntngId) {
        untngId = newUntngId;
    }

    /**
     * <p>[概 要] 処理番号を返します。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 処理番号
     */
    public String getShoriNo() {
        return shoriNo;
    }

    /**
     * <p>[概 要] 処理番号を設定します。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newShoriNo 処理番号
     */
    public void setShoriNo(String newShoriNo) {
        shoriNo = newShoriNo;
    }

    /**
     * <p>[概 要] エラーCDを返します。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return エラーCD
     */
    public String getErrorCd() {
        return errorCd;
    }

    /**
     * <p>[概 要] エラーCDを設定します。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newErrorCd エラーCD
     */
    public void setErrorCd(String newErrorCd) {
        errorCd = newErrorCd;
    }

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列表現
     */
    public String toString() {
        StringBuffer sb = new StringBuffer();
        sb.append(super.toString());
        sb.append(", untngId = ");
        sb.append(untngId);
        sb.append(", shoriNo = ");
        sb.append(shoriNo);
        sb.append(", errorCd = ");
        sb.append(errorCd);
        return sb.toString();
    }
}
/*
 * $Log: BattMeasInfoGetCompBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
