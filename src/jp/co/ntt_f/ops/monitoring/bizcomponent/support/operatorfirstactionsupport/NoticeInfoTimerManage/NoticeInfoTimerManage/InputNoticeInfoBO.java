package jp.co.ntt_f.ops.monitoring.bizcomponent.support.operatorfirstactionsupport.NoticeInfoTimerManage.NoticeInfoTimerManage;

import java.sql.Timestamp;
import java.util.Iterator;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] アラーム情報の検索条件格納クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2008/01/09 v3_2-35 新規</p>
 * <p>Copyright(c) 2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2008/01/09 山田 直樹 初版
 */
public class InputNoticeInfoBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: InputNoticeInfoBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 処理対象区分がアラームタイマタイムアウト警報であることを表す定数です。
     */
    public static final int TIMEOUT_NOTICE_INFO = 1;

    /**
     * 処理対象区分が配信先アラームまとめ警報であることを表す定数です。
     */
    public static final int ADD_NOTICE_INFO = 2;

    /**
     * アラームＩＤです。
     */
    private long noticeInfoId = NullValueConstants.LONG_NULL;

    /**
     * 処理開始日時です。
     */
    private Timestamp startDt = null;

    /**
     * アラーム通知日時です。
     */
    private Timestamp noticeInfoStartDt = null;

    /**
     * 処理対象区分フラグです。
     */
    private int procKbnFlg = NullValueConstants.INT_NULL;

    /**
     * 監視端末種別フラグです。
     */
    private int kTermSbt = NullValueConstants.INT_NULL;

    /**
     * ビルIDです。
     */
    private String billId = "";

    /**
     * 端末グループIDです。
     */
    private long termGID = NullValueConstants.LONG_NULL;

    /**
     * ビルIDのリストを表すIteraorです。
     */
    private Iterator bilItr = null;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public InputNoticeInfoBO() {
    }

    /**
     * <p>[概 要] アラームＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return アラームＩＤ
     */
    public long getNoticeInfoId() {
        return noticeInfoId;
    }

    /**
     * <p>[概 要] アラームＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newNoticeInfoId アラームＩＤ
     */
    public void setNoticeInfoId(long newNoticeInfoId) {
        noticeInfoId = newNoticeInfoId;
    }

    /**
     * <p>[概 要] 処理開始日時を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 処理開始日時
     */
    public Timestamp getStartDt() {
        return startDt;
    }

    /**
     * <p>[概 要] 処理開始日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newStartDt 処理開始日時
     */
    public void setStartDt(Timestamp newStartDt) {
        startDt = newStartDt;
    }

    /**
     * <p>[概 要] アラーム通知日時を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return アラーム通知日時
     */
    public Timestamp getNoticeInfoStartDt() {
        return noticeInfoStartDt;
    }

    /**
     * <p>[概 要] アラーム通知日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newNoticeInfoStartDt アラーム通知日時
     */
    public void setNoticeInfoStartDt(Timestamp newNoticeInfoStartDt) {
        noticeInfoStartDt = newNoticeInfoStartDt;
    }

    /**
     * <p>[概 要] 処理対象区分フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 処理対象区分フラグ
     */
    public int getProcKbnFlg() {
        return procKbnFlg;
    }

    /**
     * <p>[概 要] 処理対象区分フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newProcKbnFlg 処理対象区分フラグ
     */
    public void setProcKbnFlg(int newProcKbnFlg) {
        procKbnFlg = newProcKbnFlg;
    }

    /**
     * <p>[概 要] ビルIDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルID
     */
    public String getBillId() {
        return billId;
    }

    /**
     * <p>[概 要] ビルIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillId ビルID
     */
    public void setBillId(String newBillId) {
        billId = newBillId;
    }

    /**
     * <p>[概 要] 監視端末種別フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視端末種別フラグ
     */
    public int getKTermSbt() {
        return kTermSbt;
    }

    /**
     * <p>[概 要] 監視端末種別フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTermSbt 監視端末種別フラグ
     */
    public void setKTermSbt(int newTermSbt) {
        kTermSbt = newTermSbt;
    }

    /**
     * <p>[概 要] 端末グループIDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 端末グループID
     */
    public long getTermGID() {
        return termGID;
    }

    /**
     * <p>[概 要] 端末グループIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTermGID 端末グループID
     */
    public void setTermGID(long newTermGID) {
        this.termGID = newTermGID;
    }

    /**
     * <p>[概 要] ビルIDのリストを表すIteraorを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルIDのリストを表すIteraor
     */
    public Iterator getBilItr() {
        return bilItr;
    }

    /**
     * <p>[概 要] ビルIDのリストを表すIteraorを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBilItr ビルIDのリストを表すIteraor
     */
    public void setBilItr(Iterator newBilItr) {
        this.bilItr = newBilItr;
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
        sb.append(", noticeInfoId = ");
        sb.append(noticeInfoId);
        sb.append(", startDt = ");
        sb.append(startDt);
        sb.append(", noticeInfoStartDt = ");
        sb.append(noticeInfoStartDt);
        sb.append(", procKbnFlg = ");
        sb.append(procKbnFlg);
        sb.append(", billId = ");
        sb.append(billId);
        sb.append(", kTermSbt = ");
        sb.append(kTermSbt);
        sb.append(", termGID = ");
        sb.append(termGID);
        sb.append(", bilItr = ");
        sb.append(bilItr);

        return sb.toString();

    }
}

/*
 * $Log: InputNoticeInfoBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
