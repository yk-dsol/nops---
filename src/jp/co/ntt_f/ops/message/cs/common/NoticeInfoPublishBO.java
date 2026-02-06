package jp.co.ntt_f.ops.message.cs.common;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] アラーム配信電文を表現します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。<</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/12/28 v3_2-35 新規</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/12/28 井堀　亮佑
 */
public final class NoticeInfoPublishBO extends AbstractCsMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: NoticeInfoPublishBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 配信SV、端末間で使用するアラーム配信電文メッセージIDです。
     */
    public static final String MESSAGE_ID = "AM0001";

    /**
     * 監視SV、配信SV間で使用するアラーム配信電文メッセージIDです。
     */
    public static final String MONITORING_MESSAGE_ID = "CM0001";

    /**
     * アラームIDです。
     */
    private long alarmID = NullValueConstants.LONG_NULL;

    /**
     * アラーム名称です。
     */
    private String alarmNM = null;

    /**
     * 通知日時です。
     */
    private Timestamp noticeTime = null;

    /**
     * 繰り返し通知間隔です。
     */
    private int noticeIntv = NullValueConstants.INT_NULL;

    /**
     * 通知端末種別ＣＤです。
     */
    private int termTuchi = NullValueConstants.INT_NULL;

    /**
     * 連絡先です。
     */
    private String contactSaki = null;

    /**
     * 通知内容です。
     */
    private String notifyContents = null;

    /**
     * 端末グループIDです。
     */
    private long termGID = NullValueConstants.LONG_NULL;

    /**
     * 警報情報のリストです。
     */
    private List noticeInfoPublishList = new ArrayList();

    /**
     * <p>[概 要] コンストラクタです。
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public NoticeInfoPublishBO() {
    }

    /**
     * <p>[概 要] コピーコンストラクタです。電文共通項目のみコピーします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param message  コピーの基になるメッセージ
     */
    public NoticeInfoPublishBO(AbstractCsMessage message) {
        super(message);
    }

    /**
     * <p>[概 要] アラームIDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return アラームID
     */
    public long getAlarmID() {
        return alarmID;
    }

    /**
     * <p>[概 要] アラームIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAlarmID アラームID
     */
    public void setAlarmID(long newAlarmID) {
        this.alarmID = newAlarmID;
    }

    /**
     * <p>[概 要] アラーム名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return アラーム名称
     */
    public String getAlarmNM() {
        return alarmNM;
    }

    /**
     * <p>[概 要] アラーム名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAlarmNM アラーム名称
     */
    public void setAlarmNM(String newAlarmNM) {
        this.alarmNM = newAlarmNM;
    }

    /**
     * <p>[概 要] 通知日時を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 通知日時
     */
    public Timestamp getNoticeTime() {
        return noticeTime;
    }

    /**
     * <p>[概 要] 通知日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newNoticeTime 通知日時
     */
    public void setNoticeTime(Timestamp newNoticeTime) {
        this.noticeTime = newNoticeTime;
    }

    /**
     * <p>[概 要] 繰り返し通知間隔を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 繰り返し通知間隔
     */
    public int getNoticeIntv() {
        return noticeIntv;
    }

    /**
     * <p>[概 要] 繰り返し通知間隔を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newNoticeIntv 繰り返し通知間隔
     */
    public void setNoticeIntv(int newNoticeIntv) {
        this.noticeIntv = newNoticeIntv;
    }

    /**
     * <p>[概 要] 通知端末種別ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 通知端末種別ＣＤ
     */
    public int getTermTuchi() {
        return termTuchi;
    }

    /**
     * <p>[概 要] 通知端末種別ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTermTuchi 通知端末種別ＣＤ
     */
    public void setTermTuchi(int newTermTuchi) {
        this.termTuchi = newTermTuchi;
    }

    /**
     * <p>[概 要] 連絡先を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 連絡先
     */
    public String getContactSaki() {
        return contactSaki;
    }

    /**
     * <p>[概 要] 連絡先を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newContactSaki 連絡先
     */
    public void setContactSaki(String newContactSaki) {
        this.contactSaki = newContactSaki;
    }

    /**
     * <p>[概 要] 通知内容を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 通知内容
     */
    public String getNotifyContents() {
        return notifyContents;
    }

    /**
     * <p>[概 要] 通知内容を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newNotifyContents 通知内容
     */
    public void setNotifyContents(String newNotifyContents) {
        this.notifyContents = newNotifyContents;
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
     * <p>[概 要] 警報格納リストを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報格納リスト
     */
    public List getNoticeInfoPublishList() {
        return noticeInfoPublishList;
    }
    /**
     * <p>[概 要] 警報情報のリストを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newNoticeInfoPublishList 警報情報のリスト
     */
    public void setNoticeInfoPublishList(List newNoticeInfoPublishList) {
        noticeInfoPublishList = newNoticeInfoPublishList;
    }

    /**
     * <p>[概 要] 警報情報のリストを追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo 警報情報
     */
    public void addNoticeInfoPublishList(IBusinessObject bo) {
        noticeInfoPublishList.add(bo);
    }
    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();
        sb.append(" alarmID = ");
        sb.append(alarmID);
        sb.append(",alarmNM = ");
        sb.append(alarmNM);
        sb.append(",noticeTime = ");
        sb.append(noticeTime);
        sb.append(",noticeIntv = ");
        sb.append(noticeIntv);
        sb.append(",termTuchi = ");
        sb.append(termTuchi);
        sb.append(",contactSaki = ");
        sb.append(contactSaki);
        sb.append(",notifyContents = ");
        sb.append(notifyContents);
        sb.append(",termGID = ");
        sb.append(termGID);
        sb.append(", noticeInfoPublishList = {");
        int len = noticeInfoPublishList.size();
        for (int i = 0; i < len; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append("[");
            sb.append(i);
            sb.append("] = ");
            sb.append("{");
            sb.append(noticeInfoPublishList.get(i)).toString();
            sb.append("}");
        }
        sb.append("}");
        return sb.toString();
    }

    /**
     * <p>[概 要] アラーム電文のヘッダ部分のみのディープコピーを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報電文
     */
    public Object headerClone() {

        NoticeInfoPublishBO obj = new NoticeInfoPublishBO(this);

        obj.setAlarmID(this.alarmID);
        obj.setAlarmNM(this.alarmNM);
        obj.setContactSaki(this.contactSaki);
        obj.setNoticeIntv(this.noticeIntv);
        obj.setNoticeTime(this.noticeTime);
        obj.setNotifyContents(this.notifyContents);
        obj.setTermTuchi(this.termTuchi);
        obj.setTermGID(this.termGID);

        return obj;
    }
}

/*
 * $Log: NoticeInfoPublishBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
