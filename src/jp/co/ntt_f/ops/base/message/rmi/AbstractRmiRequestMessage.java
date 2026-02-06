package jp.co.ntt_f.ops.base.message.rmi;

import java.io.UnsupportedEncodingException;

import jp.co.ntt_f.ops.base.util.misc.StringUtil;
import jp.co.ntt_f.ops.common.constants.OpsSbtCdConstants;

//CWK2-0039SP 追加行
import jp.co.ntt_f.ops.base.util.log.ILogTraceKeyGetter;

/**
 * <p>[概 要] RMI で使用される要求パラメータオブジェクトの骨格実装です。</p>
 * <p>[詳 細] このクラスでは、要求パラメータオブジェクトの共通フィールドと、
 *            共通フィールドに対するアクセッサメソッドを実装します。</p>
 * <p>[備 考] 要求パラメータオブジェクトは全てこのクラスを継承したサブクラスとして
 *            実装されなければなりません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE6</p>
 * <p>[履 歴] CWK2-0039SP 対応。
 *            2012/08/30 NPS-SI-NF-002 対応。</p>
 * <p>Copyright(c) 2005,2012 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 上田 友彦
 * @author 2006/03/28 重井 真 CWK2-0039SP ログ改善
 * @author 2012/08/30 林 範そく NPS-SI-NF-002 対応
 */
//CWK2-0039SP 修正行
//public abstract class AbstractRmiRequestMessage implements IRmiMessage {
public abstract class AbstractRmiRequestMessage implements IRmiMessage, ILogTraceKeyGetter {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AbstractRmiRequestMessage.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * セッション ID の長さです。
     */
    // NPS-SI-NF-002 修正行
    //private static final int LENGTH_SESSION_ID = 12;
    private static final int LENGTH_SESSION_ID = 21;

    /**
     * 画面 ID の長さです。
     */
    private static final int LENGTH_FRAME_ID = 13;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public AbstractRmiRequestMessage() {
    }

    /**
     * IP アドレスです。
     */
    private String ipAddress;

    /**
     * セッション ID + 画面 ID です。
     */
    private String sessIdFrameId;

    /**
     * 東西 OPC 識別 CD です。
     */
    private String opcSbtCd;

    /**
     * ユーザ ID です。
     */
    private String userId;

    /**
     * ユーザ名称 です。
     */
    private String userName;

    /**
     * ユーザ所属会社名 です。
     */
    private String companyNm;

    /**
     * ユーザ所属部署名 です。
     */
    private String busyoNm;

    //CWK2-0039SP 追加開始
    /**
     * ログトレースキーです。
     */
    private String logTraceKey = null;
    //CWK2-0039SP 追加終了

    /**
     * <p>[概 要] IP アドレスを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newIpAddress IP アドレス
     */
    public void setIpAddress(String newIpAddress) {
        this.ipAddress = newIpAddress;
        //CWK2-0039SP 追加開始
        StringBuffer sb = new StringBuffer();
        sb.append("ES-");
        sb.append(newIpAddress);
        sb.append('-');
        sb.append(System.currentTimeMillis());
        logTraceKey = new String(sb);
        //CWK2-0039SP 追加終了
    }

    /**
     * <p>[概 要] IP アドレスを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return IP アドレス
     */
    public String getIpAddress() {
        return ipAddress;
    }

    /**
     * <p>[概 要] セッション ID + 画面 ID を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSessIdFrameId セッション ID + 画面 ID
     */
    public void setSessIdFrameId(String newSessIdFrameId) {
        this.sessIdFrameId = newSessIdFrameId;
    }

    /**
     * <p>[概 要] セッション ID + 画面 ID を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return セッション ID + 画面 ID
     */
    public String getSessIdFrameId() {
        return sessIdFrameId;
    }

    /**
     * <p>[概 要] 東西 OPC 識別 CD を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 東西 OPC 識別 CD
     */
    public String getOpcSbtCd() {
        return opcSbtCd;
    }

    /**
     * <p>[概 要] 東西 OPC 識別 CD を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOpcSbtCd 東西 OPC 識別 CD
     */
    public void setOpcSbtCd(String newOpcSbtCd) {
        this.opcSbtCd = newOpcSbtCd;
    }

    /**
     * <p>[概 要] ユーザ ID を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ユーザ ID
     */
    public String getUserId() {
        return userId;
    }

    /**
     * <p>[概 要] ユーザ ID を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザ ID
     */
    public void setUserId(String newUserId) {
        this.userId = newUserId;
    }

    /**
     * <p>[概 要] ユーザ名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ユーザ名称を戻します。
     */
    public String getUserName() {
        return userName;
    }

    /**
     * <p>[概 要] ユーザ名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserNm ユーザ名称を設定。
     */
    public void setUserName(String newUserNm) {
        this.userName = newUserNm;
    }

    /**
     * <p>[概 要] ユーザ所属会社名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ユーザ所属会社名を戻します。
     */
    public String getCompanyNm() {
        return companyNm;
    }

    /**
     * <p>[概 要] ユーザ所属会社名を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserCompanyNm ユーザ所属会社名 を設定。
     */
    public void setCompanyNm(String newUserCompanyNm) {
        this.companyNm = newUserCompanyNm;
    }

    /**
     * <p>[概 要] ユーザ所属部署名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ユーザ所属部署名を戻します。
     */
    public String getBusyoNm() {
        return busyoNm;
    }

    /**
     * <p>[概 要] ユーザ所属部署名を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserBusyoNm ユーザ所属部署名を設定。
     */
    public void setBusyoNm(String newUserBusyoNm) {
        this.busyoNm = newUserBusyoNm;
    }
    /**
     * <p>[概 要] セッション ID を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] セッション ID を取得できない場合は null を返します。</p>
     * @return セッション ID
     */
    public String getSessionId() {

        if (sessIdFrameId == null) {
            return null;
        }

        int length = sessIdFrameId.length();

        if (length == 0) {
            return null;
        } else if (length > LENGTH_SESSION_ID) {
            length = LENGTH_SESSION_ID;
        }

        return sessIdFrameId.substring(0, length);

    }

    /**
     * <p>[概 要] 画面 ID を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 画面 ID を取得できない場合は null を返します。</p>
     * @return 画面 ID
     */
    public String getFrameId() {

        if (sessIdFrameId == null) {
            return null;
        }

        int offset = sessIdFrameId.length() - LENGTH_FRAME_ID;

        if (offset < 0) {
            return null;
        }

        return sessIdFrameId.substring(offset);

    }

    /**
     * <p>[概 要] IPアドレスの妥当性を検証します。</p>
     * <p>[詳 細] 必須チェック、桁数チェックを行います。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 正しい値なら true、そうでなければ false
     */
    public boolean isValidIpAddress() {
        return (StringUtil.toNull(StringUtil.rtrim(ipAddress)) != null && ipAddress.length() <= 39);
    }

    /**
     * <p>[概 要] セッションID + 画面IDの妥当性を検証します。</p>
     * <p>[詳 細] 必須チェック、桁数チェックを行います。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 正しい値なら true、そうでなければ false
     */
    public boolean isValidSessIdFrameId() {
        // NPS-SI-NF-002 修正行
        //return (sessIdFrameId != null && sessIdFrameId.length() == 25);
        return (sessIdFrameId != null && sessIdFrameId.length() == 34);
    }

    /**
     * <p>[概 要] 東西OPC識別CDの妥当性を検証します。</p>
     * <p>[詳 細] 必須チェック、範囲チェックを行います。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 正しい値なら true、そうでなければ false
     */
    public boolean isValidOpcSbtCd() {
        return (opcSbtCd != null && (opcSbtCd.equals(String.valueOf(OpsSbtCdConstants.EAST))
                || opcSbtCd.equals(String.valueOf(OpsSbtCdConstants.WEST))));
    }

    /**
     * <p>[概 要] ユーザIDの妥当性を検証します。</p>
     * <p>[詳 細] 必須チェック、桁数チェックを行います。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 正しい値なら true、そうでなければ false
     */
    public boolean isValidUserId() {
        return (StringUtil.toNull(StringUtil.rtrim(userId)) != null && userId.length() <= 15);
    }

    /**
     * <p>[概 要] ユーザ名称の妥当性を検証します。</p>
     * <p>[詳 細] 桁数(バイト数)チェックを行います。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 正しい値なら true、そうでなければ false
     */
    public boolean isValidUserName() {
        if (userName == null) {
            return true;
        }
        return (lengthByte(userName) <= 30);
    }

    /**
     * <p>[概 要] ユーザ所属会社名の妥当性を検証します。</p>
     * <p>[詳 細] 桁数(バイト数)チェックを行います。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 正しい値なら true、そうでなければ false
     */
    public boolean isValidCompanyNm() {
        if (companyNm == null) {
            return true;
        }
        return (lengthByte(companyNm) <= 40);
    }

    /**
     * <p>[概 要] ユーザ所属部署名の妥当性を検証します。</p>
     * <p>[詳 細] 桁数(バイト数)チェックを行います。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 正しい値なら true、そうでなければ false
     */
    public boolean isValidBusyoNm() {
        if (busyoNm == null) {
            return true;
        }
        return (lengthByte(busyoNm) <= 60);
    }

    /**
     * <p>[概 要] 文字列のバイト数を返します。</p>
     * <p>[詳 細] 文字エンコーディングはMS932です</p>
     * <p>[備 考] 特にありません。</p>
     * @param s 文字列
     * @return 文字列のバイト数
     */
    private int lengthByte(String s) {

        int length = 0;
        try {
            length = s.getBytes("MS932").length;
        } catch (UnsupportedEncodingException e) {
            // 起こりえないので処理しない
        }
        return length;
    }

    /**
     * <p>[概 要] ログトレースキーを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0039SP 対応により追加。</p>
     * @return ログトレースキー
     */
    public String getLogTraceKey() {
        return logTraceKey;
    }

    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] "name = value, name = value, ..." の書式で全てのパラメータの内容を
     *            書式編集した文字列を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        // 共通項目系ダンプ
        //CWK2-0039SP 修正開始
        //sb.append("ipAddress = ");
        sb.append("logTraceKey = ");
        sb.append(logTraceKey);
        sb.append(", ipAddress = ");
        //CWK2-0039SP 修正終了
        sb.append(ipAddress);
        sb.append(", sessIdFrameId = ");
        sb.append(sessIdFrameId);
        sb.append(", opcSbtCd = ");
        sb.append(opcSbtCd);
        sb.append(", userId = ");
        sb.append(userId);
        sb.append(", userName = ");
        sb.append(userName);
        sb.append(", companyNm = ");
        sb.append(companyNm);
        sb.append(", busyoNm = ");
        sb.append(busyoNm);

        return new String(sb);

    }
}

/*
 * $Log: AbstractRmiRequestMessage.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
