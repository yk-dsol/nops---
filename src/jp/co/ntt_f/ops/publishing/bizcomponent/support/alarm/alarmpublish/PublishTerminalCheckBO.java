package jp.co.ntt_f.ops.publishing.bizcomponent.support.alarm.alarmpublish;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] アラーム設定情報取得クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2006/04/21 CWK2-0049SI4 対応。
 *            2006/07/04 CWK2-0255PT2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 武正 貴嗣 初版
 * @author 2006/04/21 内海 淳 CWK2-0049SI4 対応
 * @author 2006/07/04 内海 淳 CWK2-0255PT2 対応
 */
public final class PublishTerminalCheckBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: PublishTerminalCheckBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 当クラスを取得するキーです。
     */
    public static final String PUBLISHTERMINALCHECK = "PUBLISHTERMINALCHECK";

    /**
     * IPアドレスです。
     */
    private String ipAddress;

    /**
     * 端末管理IDです。
     */
    private String termId;

    /**
     * ビルIDです。
     */
    private String billId;

    /**
     * 警報区分CDです。
     */
    private String keihouKbn;

    /**
     * 監視端末種別CDです。
     */
    private String ktermSbt;

    /**
     * ユーザ区分CDです。
     */
    private int[] userkbnCd;

    /**
     * 端末状態コードです。
     */
    private int[] termPosCd;

    /**
     * 検索パターン区分です。
     */
    private int selectPattern = 0;  //1:統制措置端末、2:対象端末（統合）、3:対象端末（ピンポイント）、4:対象端末（停電）、5:対象端末（予備）

    //CWK2-0049SI4 追加開始
    /**
     * 自ホストIPアドレスです。
     */
    private String hostIpAddress = null;
    //CWK2-0049SI4 追加終了

    //CWK2-0255PT2 追加開始
    /**
     * 管理サーバIPアドレスです。
     */
    private String serverIpAddress = null;
    //CWK2-0255PT2 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] this(<code>null</code>) へ処理を委譲します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public PublishTerminalCheckBO() {
        super();
    }

    /**
     * <p>[概 要] IPアドレスを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ipAddress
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
     * <p>[概 要] 端末管理IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return termId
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
     * <p>[概 要] ビルIDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return billId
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
     * <p>[概 要] 警報区分CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return keihouKbn
     */
    public String getKeihouKbn() {
        return keihouKbn;
    }

    /**
     * <p>[概 要] 警報区分CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihouKbn 警報区分CD
     */
    public void setKeihouKbn(String newKeihouKbn) {
        keihouKbn = newKeihouKbn;
    }

    /**
     * <p>[概 要] 監視端末種別CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ktermSbt
     */
    public String getKtermSbt() {
        return ktermSbt;
    }

    /**
     * <p>[概 要] 監視端末種別CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKtermSbt 監視端末種別CD
     */
    public void setKtermSbt(String newKtermSbt) {
        ktermSbt = newKtermSbt;
    }

    /**
     * <p>[概 要] ユーザ区分CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return userkbnCd
     */
    public int[] getUserkbnCd() {
        return userkbnCd;
    }

    /**
     * <p>[概 要] ユーザ区分CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserkbnCd ユーザ区分CD
     */
    public void setUserkbnCd(int[] newUserkbnCd) {
        userkbnCd = newUserkbnCd;
    }

    /**
     * <p>[概 要] 端末状態CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return termPosCd
     */
    public int[] getTermPosCd() {
        return termPosCd;
    }

    /**
     * <p>[概 要] ユーザ区分CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newtermPosCd 端末状態CD
     */
    public void setTermPosCd(int[] newtermPosCd) {
        termPosCd = newtermPosCd;
    }

    /**
     * <p>[概 要] 検索パターンを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return selectPattern
     */
    public int getSelectPattern() {
        return selectPattern;
    }

    /**
     * <p>[概 要] 検索パターンを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newselectPattern 検索パターン
     */
    public void setSelectPattern(int newselectPattern) {
        selectPattern = newselectPattern;
    }

    //CWK2-0049SI4 追加開始
    /**
     * <p>[概 要] 自ホストIPアドレスを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0049SI4対応により追加。</p>
     * @return hostIpAddress
     */
    public String getHostIpAddress() {
        return hostIpAddress;
    }
    //CWK2-0049SI4 追加終了

    //CWK2-0049SI4 追加開始
    /**
     * <p>[概 要] 自ホストIPアドレスを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0049SI4対応により追加。</p>
     * @param newHostIpAddress 自ホストIPアドレス
     */
    public void setHostIpAddress(String newHostIpAddress) {
        hostIpAddress = newHostIpAddress;
    }
    //CWK2-0049SI4 追加終了

    //CWK2-0255PT2 追加開始
    /**
     * <p>[概 要] 管理サーバIPアドレスを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0255PT2対応により追加。</p>
     * @return serverIpAddress
     */
    public String getServerIpAddress() {
        return serverIpAddress;
    }
    //CWK2-0255PT2 追加終了

    //CWK2-0255PT2 追加開始
    /**
     * <p>[概 要] 管理サーバIPアドレスを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0255PT2対応により追加。</p>
     * @param newServerIpAddress 管理サーバIPアドレス
     */
    public void setServerIpAddress(String newServerIpAddress) {
        serverIpAddress = newServerIpAddress;
    }
    //CWK2-0255PT2 追加終了

    //CWK2-0049SI4 追加開始
    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append(super.toString());
        sb.append(",ipAddress  = ");
        sb.append(ipAddress);
        sb.append(", termId = ");
        sb.append(termId);
        sb.append(", billId = ");
        sb.append(billId);
        sb.append(", keihouKbn = ");
        sb.append(keihouKbn);
        sb.append(", ktermSbt = ");
        sb.append(ktermSbt);
        sb.append(", userkbnCd = ");
        sb.append(userkbnCd);
        sb.append(", termPosCd = ");
        sb.append(termPosCd);
        sb.append(", selectPattern = ");
        sb.append(selectPattern);
        sb.append(", hostIpAddress = ");
        sb.append(hostIpAddress);
        //CWK2-0255PT2 追加開始
        sb.append(", serverIpAddress = ");
        sb.append(serverIpAddress);
        //CWK2-0255PT2 追加終了

        return sb.toString();

    }
    //CWK2-0049SI4 追加終了
}

/*
 * $Log: PublishTerminalCheckBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
