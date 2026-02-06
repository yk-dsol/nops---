package jp.co.ntt_f.ops.message.cs.eventhistory.eventhistorysrch.eventhistorysrch;

import java.sql.Timestamp;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;

/**
 * <P>[概 要] イベント履歴検索設定用警報確認情報BOです。</P>
 * <P>[詳 細] 特にありません。</P>
 * <P>[備 考] 特にありません。</P>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2006/06/05 CWK2-0082PT2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 柳 立川 初版
 * @author 2006/06/05 山口 優 CWK2-0082PT2 警報確認取得項目変更
 */
public class EventAlarmConfirmInfoGetBO extends AbstractCsMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EventAlarmConfirmInfoGetBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 警報確認日時です。
     */
    private Timestamp kakuninMdt;

    // CWK2-0082PT2 修正開始
    /**
     * 端末名称です。
     */
//    private String termNm;

    /**
     * 端末種別です。
     */
    private String userKbnNm;
    // CWK2-0082PT2 修正終了

    /**
     * IPアドレスです。
     */
    private String ipAddress;

    /**
     * 確認者所属会社名称です。
     */
    private String kakuCompNm;

    /**
     * 確認者所属部署名称です。
     */
    private String kakuBumnNm;

    /**
     * 警報確認者名です。
     */
    private String kakuninNm;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public EventAlarmConfirmInfoGetBO() {
        super();
    }

    /**
     * <p>[概 要] コピーコンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param requestMessage 対象の電文
     */
    public EventAlarmConfirmInfoGetBO(AbstractCsMessage requestMessage) {
        super(requestMessage);
    }

    /**
     * <p>[概 要] 警報確認日時を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報確認日時
     */
    public Timestamp getKakuninMdt() {
        return kakuninMdt;
    }

    /**
     * <p>[概 要] 警報確認日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKakuninMdt 警報確認日時
     */
    public void setKakuninMdt(Timestamp newKakuninMdt) {
        kakuninMdt = newKakuninMdt;
    }

    // CWK2-0082PT2 修正開始
    /**
     * <p>[概 要] 端末名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] CWK2-0082PT2対応により削除。</p>
     * @return 端末名称
     */
//    public String getTermNm() {
//        return termNm;
//    }

    /**
     * <p>[概 要] 端末名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] CWK2-0082PT2対応により削除。</p>
     * @param newTermNm 端末名称
     */
//    public void setTermNm(String newTermNm) {
//        termNm = newTermNm;
//    }

    /**
     * <p>[概 要] 端末種別を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] CWK2-0082PT2対応により追加。</p>
     * @return 端末種別
     */
    public String getUserKbnNm() {
        return userKbnNm;
    }

    /**
     * <p>[概 要] 端末種別を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] CWK2-0082PT2対応により追加。</p>
     * @param newUserKbnNm 端末種別
     */
    public void setUserKbnNm(String newUserKbnNm) {
        userKbnNm = newUserKbnNm;
    }
    // CWK2-0082PT2 修正終了

    /**
     * <p>[概 要] IPアドレスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return IPアドレス
     */
    public String getIpAddress() {
        return ipAddress;
    }

    /**
     * <p>[概 要] IPアドレスを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newIpAddress IPアドレス
     */
    public void setIpAddress(String newIpAddress) {
        ipAddress = newIpAddress;
    }

    /**
     * <p>[概 要] 確認者所属会社名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 確認者所属会社名称
     */
    public String getKakuCompNm() {
        return kakuCompNm;
    }

    /**
     * <p>[概 要] 確認者所属会社名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKakuCompNm 確認者所属会社名称
     */
    public void setKakuCompNm(String newKakuCompNm) {
        kakuCompNm = newKakuCompNm;
    }

    /**
     * <p>[概 要] 確認者所属部署名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 確認者所属部署名称
     */
    public String getKakuBumnNm() {
        return kakuBumnNm;
    }

    /**
     * <p>[概 要] 確認者所属部署名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKakuBumnNm 確認者所属部署名称
     */
    public void setKakuBumnNm(String newKakuBumnNm) {
        kakuBumnNm = newKakuBumnNm;
    }

    /**
     * <p>[概 要] 警報確認者名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報確認者名
     */
    public String getKakuninNm() {
        return kakuninNm;
    }

    /**
     * <p>[概 要] 警報確認者名を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKakuninNm 警報確認者名
     */
    public void setKakuninNm(String newKakuninNm) {
        kakuninNm = newKakuninNm;
    }

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();
        sb.append(super.toString());
        sb.append(", kakuninMdt = ");
        sb.append(kakuninMdt);
        // CWK2-0082PT2 修正開始
//        sb.append(", termNm = ");
//        sb.append(termNm);
        sb.append(", userKbnNm = ");
        sb.append(userKbnNm);
        // CWK2-0082PT2 修正終了
        sb.append(", ipAddress = ");
        sb.append(ipAddress);
        sb.append(", kakuCompNm = ");
        sb.append(kakuCompNm);
        sb.append(", kakuBumnNm = ");
        sb.append(kakuBumnNm);
        sb.append(", kakuninNm = ");
        sb.append(kakuninNm);

        return sb.toString();

    }
}

/*
 * $Log: EventAlarmConfirmInfoGetBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
