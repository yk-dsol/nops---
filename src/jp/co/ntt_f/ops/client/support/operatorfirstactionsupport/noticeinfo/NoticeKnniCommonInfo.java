
package jp.co.ntt_f.ops.client.support.operatorfirstactionsupport.noticeinfo;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;

/**
 * <p>[概 要] アラーム通知・簡易しきい値通知共通情報クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[履 歴] 2008/01/10 v3_2-35 新規</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2008/01/10 方 頴慧  2008/01/10 初版
 */
public class NoticeKnniCommonInfo {

    /**
     * アラーム通知／簡易しきい値判定フラグです。
     */
    private int noticeInfoFlg = NullValueConstants.INT_NULL;;

    /**
     * 東西ＯＰＣ識別ＣＤです。
     */
    private int opcCd  = NullValueConstants.INT_NULL;;

    /**
     * アラームＩＤ／簡易しきい値ＩＤです。
     */
    private long noticeInfoId = NullValueConstants.LONG_NULL;

    /**
     * アラーム名称／簡易しきい値名称です。
     */
    private String noticeInfoNm = null;

    /**
     * 通知日時です。
     */
    private Timestamp infoTime = null;

    /**
     * 連絡先です。
     */
    private String contactTo = null;

    /**
     * 通知内容です。
     */
    private String infoContent = null;

    /**
     *  アラーム通知の画面警報ペイン表示情報リストです。
     */
    private ArrayList keihoList = new ArrayList();

    /**
     * システム日時です。
     */
    private Date systemTime = null;

    /**
     * MAPキーです。
     */
    private String mapKey = null;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */

    public NoticeKnniCommonInfo() {
    }

    /**
     * <p>[概 要] コピーコンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param oldInfo コピー元情報
     */

    public NoticeKnniCommonInfo(NoticeKnniCommonInfo oldInfo) {

        // アラームＩＤ／簡易しきい値ＩＤ
        setNoticeInfoId(oldInfo.getNoticeInfoId());
        // アラーム名称／簡易しきい値名称
        setNoticeInfoNm(oldInfo.getNoticeInfoNm());
        // アラーム通知／簡易しきい値判定フラグ
        setNoticeInfoFlg(oldInfo.getNoticeInfoFlg());
        // 東西ＯＰＣ識別ＣＤ
        setOpcCd(oldInfo.getOpcCd());
        // 通知内容
        setInfoContent(oldInfo.getInfoContent());
        // 連絡先
        setcontactTo(oldInfo.getContactTo());
        // 通知日時
        Timestamp time = new Timestamp(oldInfo.getInfoTime().getTime());
        setInfoTime(time);
        // アラーム通知受信システム日時
        Date dayTime = new Date(oldInfo.getSystemTime().getTime());
        setSystemTime(dayTime);
        // ＭＡＰキー
        setMapKey(oldInfo.getMapKey());
    }

    /**
     * <p>[概 要] 通知内容を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 通知内容
     */
    public String getInfoContent() {
        return infoContent;
    }

    /**
     * <p>[概 要] 通知内容を設定ます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newInfoContent 通知内容
     */

    public void setInfoContent(String newInfoContent) {
        this.infoContent = newInfoContent;
    }

    /**
     * <p>[概 要] 通知日時を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 通知日時
     */

    public Timestamp getInfoTime() {
        return infoTime;
    }

    /**
     * <p>[概 要] 通知日時を設定ます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newInfoTime 通知日時
     */

    public void setInfoTime(Timestamp newInfoTime) {
        this.infoTime = newInfoTime;
    }

    /**
     * <p>[概 要] アラーム通知／簡易しきい値判定フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return アラーム通知／簡易しきい値判定フラグ
     */

    public int getNoticeInfoFlg() {
        return noticeInfoFlg;
    }

    /**
     * <p>[概 要] アラーム通知／簡易しきい値判定フラグを設定ます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newNoticeInfoFlg アラーム通知／簡易しきい値判定フラグ
     */

    public void setNoticeInfoFlg(int newNoticeInfoFlg) {
        this.noticeInfoFlg = newNoticeInfoFlg;
    }

    /**
     * <p>[概 要] アラームＩＤ／簡易しきい値ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return アラームＩＤ／簡易しきい値ＩＤ
     */

    public long getNoticeInfoId() {
        return noticeInfoId;
    }

    /**
     * <p>[概 要] アラームＩＤ／簡易しきい値ＩＤを設定ます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newNoticeInfoId アラームＩＤ／簡易しきい値ＩＤ
     */

    public void setNoticeInfoId(long newNoticeInfoId) {
        this.noticeInfoId = newNoticeInfoId;
    }

    /**
     * <p>[概 要] アラーム名称／簡易しきい値名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return アラーム名称／簡易しきい値名称
     */

    public String getNoticeInfoNm() {
        return noticeInfoNm;
    }

    /**
     * <p>[概 要] アラーム名称／簡易しきい値名称を設定ます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newNoticeInfoNm アラーム名称／簡易しきい値名称
     */

    public void setNoticeInfoNm(String newNoticeInfoNm) {
        this.noticeInfoNm = newNoticeInfoNm;
    }

    /**
     * <p>[概 要] 東西ＯＰＣ識別ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 東西ＯＰＣ識別ＣＤ
     */

    public int getOpcCd() {
        return opcCd;
    }

    /**
     * <p>[概 要] 東西ＯＰＣ識別ＣＤを設定ます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOpcCd 東西ＯＰＣ識別ＣＤ
     */

    public void setOpcCd(int newOpcCd) {
        this.opcCd = newOpcCd;
    }

    /**
     * <p>[概 要] 連絡先を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 連絡先
     */

    public String getContactTo() {
        return contactTo;
    }

    /**
     * <p>[概 要] 連絡先を設定ます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newcontactTo 連絡先
     */

    public void setcontactTo(String newcontactTo) {
        this.contactTo = newcontactTo;
    }

    /**
     * <p>[概 要] アラーム通知受信システム日時を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return アラーム通知受信システム日時
     */

    public Date getSystemTime() {
        return systemTime;
    }

    /**
     * <p>[概 要] アラーム通知受信システム日時を設定ます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSystemTime アラーム通知受信システム日時
     */

    public void setSystemTime(Date newSystemTime) {
        this.systemTime = newSystemTime;
    }

    /**
     * <p>[概 要] ＭＡＰキーを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ＭＡＰキー
     */

    public String getMapKey() {
        return mapKey;
    }

    /**
     * <p>[概 要] ＭＡＰキーを設定ます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMapKey ＭＡＰキー
     */

    public void setMapKey(String newMapKey) {
        this.mapKey = newMapKey;
    }

    /**
     * <p>[概 要] 警報格納リストを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報格納リスト
     */
    public List getKeihouList() {
        return keihoList;
    }

}
/*
 * $Log: NoticeKnniCommonInfo.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */