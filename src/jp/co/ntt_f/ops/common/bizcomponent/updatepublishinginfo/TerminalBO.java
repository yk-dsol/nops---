package jp.co.ntt_f.ops.common.bizcomponent.updatepublishinginfo;

import java.sql.Timestamp;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;

/**
 * <p>[概 要] 端末管理エンティティの項目を格納します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 戸谷 孝太郎
 * @see IBusinessObject
 */
public final class TerminalBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TerminalBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 当クラスを取得するキーです。
     */
    public static final String TERM_INFO = "TERM_INFO";

    /**
     * 端末管理識別IDです。
     */
    private long termSbtId = NullValueConstants.LONG_NULL;

    /**
     * 端末管理IDです。
     */
    private String termId;

    /**
     * 端末名称です。
     */
    private String termNm;

    /**
     * 端末種別CDです。
     */
    private int termSbt = NullValueConstants.INT_NULL;

    /**
     * 監視端末種別CDです。
     */
    private int ktermSbt = NullValueConstants.INT_NULL;

    /**
     * IPアドレスです。
     */
    private String ipAddress;

    /**
     * 予備端末管理IDです。
     */
    private String yobiTermId;

    /**
     * 予備端末切替状況CDです。
     */
    private int yobiTermSwId = NullValueConstants.INT_NULL;;

    /**
     * 初期ロード区分CDです。
     */
    private int initLoadKbnCd = NullValueConstants.INT_NULL;;

    /**
     * 個別監視フラグです。
     */
    private int kansiFlg = NullValueConstants.INT_NULL;

    /**
     * 端末状態CDです。
     */
    private int termPosCd = NullValueConstants.INT_NULL;

    /**
     * ユーザIDです。
     */
    private String userId;

    /**
     * 接続先配信サーバのIPアドレスです。
     */
    private String publishingIpAddress;

    /**
     * レコード更新日時です。
     */
    private Timestamp recTimestamp;

    /**
     * レコード更新者です。
     */
    private String recUpdateId;

    /**
     * 参照スキーマ区分です。
     */
    private boolean reverseOpcAccessFlg;

    /**
     * 東西OPC識別CDです。
     */
    private int opcSbtCd = NullValueConstants.INT_NULL;

    /**
     * <p>[概 要] 端末管理識別IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 端末管理識別ID
     */
    public long getTermSbtId() {
        return termSbtId;
    }

    /**
     * <p>[概 要] 端末管理識別IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTermSbtId 端末管理識別ID
     */
    public void setTermSbtId(long newTermSbtId) {
        termSbtId = newTermSbtId;
    }

    /**
     * <p>[概 要] 端末管理IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 端末管理ID
     */
    public String getTermId() {
        return termId;
    }

    /**
     * <p>[概 要] 端末管理IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTermId 端末管理ID
     */
    public void setTermId(String newTermId) {
        termId = newTermId;
    }

    /**
     * <p>[概 要] 端末名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 端末名称
     */
    public String getTermNm() {
        return termNm;
    }

    /**
     * <p>[概 要] 端末名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTermNm 端末名称
     */
    public void setTermNm(String newTermNm) {
        termNm = newTermNm;
    }

    /**
     * <p>[概 要] 端末種別CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 端末種別CD
     */
    public int getTermSbt() {
        return termSbt;
    }

    /**
     * <p>[概 要] 端末種別CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTermSbt 端末種別CD
     */
    public void setTermSbt(int newTermSbt) {
        termSbt = newTermSbt;
    }

    /**
     * <p>[概 要] 監視端末種別CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視端末種別CD
     */
    public int getKtermSbt() {
        return ktermSbt;
    }

    /**
     * <p>[概 要] 監視端末種別CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKtermSbt 監視端末種別CD
     */
    public void setKtermSbt(int newKtermSbt) {
        ktermSbt = newKtermSbt;
    }

    /**
     * <p>[概 要] IPアドレスを取得します。</p>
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
     * <p>[概 要] 予備端末管理IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 予備端末管理ID
     */
    public String getYobiTermId() {
        return yobiTermId;
    }

    /**
     * <p>[概 要] 予備端末管理IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newYobiTermId 予備端末管理ID
     */
    public void setYobiTermId(String newYobiTermId) {
        yobiTermId = newYobiTermId;
    }

    /**
     * <p>[概 要] 予備端末切替状況CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 予備端末切替状況CD
     */
    public int getYobiTermSwId() {
        return yobiTermSwId;
    }

    /**
     * <p>[概 要] 予備端末切替状況CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newYobiTermSwId 予備端末切替状況CD
     */
    public void setYobiTermSwId(int newYobiTermSwId) {
        yobiTermSwId = newYobiTermSwId;
    }

    /**
     * <p>[概 要] 初期ロード区分CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 初期ロード区分CD
     */
    public int getInitLoadKbnCd() {
        return initLoadKbnCd;
    }

    /**
     * <p>[概 要] 初期ロード区分CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newInitLoadKbnCd 初期ロード区分CD
     */
    public void setInitLoadKbnCd(int newInitLoadKbnCd) {
        initLoadKbnCd = newInitLoadKbnCd;
    }

    /**
     * <p>[概 要] 個別監視フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 個別監視フラグ
     */
    public int getKansiFlg() {
        return kansiFlg;
    }

    /**
     * <p>[概 要] 個別監視フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKansiFlg 個別監視フラグ
     */
    public void setKansiFlg(int newKansiFlg) {
        kansiFlg = newKansiFlg;
    }

    /**
     * <p>[概 要] 端末状態CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 端末状態CD
     */
    public int getTermPosCd() {
        return termPosCd;
    }

    /**
     * <p>[概 要] 端末状態CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTermPosCd 端末状態CD
     */
    public void setTermPosCd(int newTermPosCd) {
        termPosCd = newTermPosCd;
    }

    /**
     * <p>[概 要] ユーザIDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ユーザID
     */
    public String getUserId() {
        return userId;
    }

    /**
     * <p>[概 要] ユーザIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public void setUserId(String newUserId) {
        userId = newUserId;
    }

    /**
     * <p>[概 要] 接続先配信サーバのIPアドレスを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 接続先配信サーバのIPアドレス
     */
    public String getPublishingIpAddress() {
        return publishingIpAddress;
    }

    /**
     * <p>[概 要] 接続先配信サーバのIPアドレスを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newPublishingIpAddress 接続先配信サーバのIPアドレス
     */
    public void setPublishingIpAddress(String newPublishingIpAddress) {
        publishingIpAddress = newPublishingIpAddress;
    }

    /**
     * <p>[概 要] レコード更新日時を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return レコード更新日時
     */
    public Timestamp getRecTimestamp() {
        return recTimestamp;
    }

    /**
     * <p>[概 要] レコード更新日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRecTimestamp レコード更新日時
     */
    public void setRecTimestamp(Timestamp newRecTimestamp) {
        recTimestamp = newRecTimestamp;
    }

    /**
     * <p>[概 要] レコード更新者を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return レコード更新者
     */
    public String getRecUpdateId() {
        return recUpdateId;
    }

    /**
     * <p>[概 要] レコード更新者を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRecUpdateId レコード更新者
     */
    public void setRecUpdateId(String newRecUpdateId) {
        recUpdateId = newRecUpdateId;
    }

    /**
     * <p>[概 要] 参照スキーマ区分を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 参照スキーマ区分
     */
    public boolean getReverseOpcAccessFlg() {
        return reverseOpcAccessFlg;
    }

    /**
     * <p>[概 要] 参照スキーマ区分を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSchemaKbn 参照スキーマ区分
     */
    public void setReverseOpcAccessFlg(boolean newSchemaKbn) {
        reverseOpcAccessFlg = newSchemaKbn;
    }

    /**
     * <p>[概 要] 東西OPC識別CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 東西OPC識別CD
     */
    public int getOpcSbtCd() {
        return opcSbtCd;
    }

    /**
     * <p>[概 要] 東西OPC識別CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOpcSbtCd 東西OPC識別CD
     */
    public void setOpcSbtCd(int newOpcSbtCd) {
        this.opcSbtCd = newOpcSbtCd;
    }


    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append("termSbtId = ");
        sb.append(termSbtId);
        sb.append(", termId = ");
        sb.append(termId);
        sb.append(", termNm = ");
        sb.append(termNm);
        sb.append(", termSbt = ");
        sb.append(termSbt);
        sb.append(", ktermSbt = ");
        sb.append(ktermSbt);
        sb.append(", ipAddress = ");
        sb.append(ipAddress);
        sb.append(", yobiTermId = ");
        sb.append(yobiTermId);
        sb.append(", yobiTermSwId = ");
        sb.append(yobiTermSwId);
        sb.append(", initLoadKbnCd = ");
        sb.append(initLoadKbnCd);
        sb.append(", kansiFlg = ");
        sb.append(kansiFlg);
        sb.append(", termPosCd = ");
        sb.append(termPosCd);
        sb.append(", userId = ");
        sb.append(userId);
        sb.append(", recTimestamp = ");
        sb.append(recTimestamp);
        sb.append(", recUpdateId = ");
        sb.append(recUpdateId);
        sb.append(", reverseOpcAccessFlg = ");
        sb.append(reverseOpcAccessFlg);
        sb.append(", opcSbtCd = ");
        sb.append(opcSbtCd);

        return sb.toString();
    }
}

/*
 * $Log: TerminalBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */