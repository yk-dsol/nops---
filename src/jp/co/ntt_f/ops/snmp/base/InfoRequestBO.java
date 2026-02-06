package jp.co.ntt_f.ops.snmp.base;

import java.util.ArrayList;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 装置ごとのSNMP送受信の要求を格納するクラスです。</p>
 * <p>[詳 細] OIDごとの情報は、detaiフィールドに
 *            {@link jp.co.ntt_f.ops.snmp.base.InfoRequestDetailBO InfoRequestDetail}
 *             オブジェクトをリストで格納します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, Parts 7.0</p>
 * <p>[履 歴] 2006/01/26 CWK2-0084PT, CWK2-0087PT 対応。<br>
 *            CWK2-0039SP 対応。<br>
 *            2017/06/29 III-V1-5-8 変更。</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.3 $</p>
 * @author 上田 友彦
 * @author 2006/03/31 重井 真 CWK2-0039SP ログ改善
 * @author 2017/06/29 陳 ろ III-V1-5-8 変更
 */
public class InfoRequestBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: InfoRequestBO.java,v 1.3 2017/07/10 00:49:25 chin Exp $";

    /**
     * 監視装置IDです。
     */
    private String sotiId;

    /**
     * 東西OPC識別CDです。
     */
    private int opcSbtCd = NullValueConstants.INT_NULL;

    /**
     * 装置のIPアドレスです。
     */
    private String ipAddress;

    /**
     * ポート番号です。
     */
    private int port = 161;

    /**
     * コミュニティーです。
     */
    private String community = "public";

    /**
     * 詳細です。
     */
    private ArrayList detail;

    /**
     * Trap情報です。
     */
    private InfoResponseBO trapResponse;

    // III-V1-5-8 追加開始
    /**
     * 電文ＩＤです。
     */
    private String messageId;

    /**
     * ユーザ ID です。
     */
    private static final String USER_ID = null;
    // III-V1-5-8 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] GetRequest(GetNextRequest)のポートが設定ファイルに設定されていた場合
     *            は設定されていたポート番号をセットします。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public InfoRequestBO() {
        if (SnmpConfigMap.get(SnmpConfigMap.GET_PORT) != null) {
            port = Integer.parseInt(SnmpConfigMap.get(SnmpConfigMap.GET_PORT));
        }
    }

    /**
     * <p>[概 要] 監視装置IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置ID
     */
    public String getSotiId() {
        return sotiId;
    }

    /**
     * <p>[概 要] 東西OPC識別CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 東西OPC識別CD
     */
    public int getOpcSbtCd() {
        return opcSbtCd;
    }

    /**
     * <p>[概 要] 装置のIPアドレスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 装置のIPアドレス
     */
    public String getIpAddress() {
        return ipAddress;
    }

    /**
     * <p>[概 要] ポートを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ポート
     */
    public int getPort() {
        return port;
    }

    /**
     * <p>[概 要] コミュニティーを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return コミュニティー
     */
    public String getCommunity() {
        return community;
    }

    /**
     * <p>[概 要] 要求件数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 要求件数
     */
    public int getRequestCount() {
        if (detail == null) {
            return 0;
        } else {
            return detail.size();
        }
    }

    /**
     * <p>[概 要] 詳細のリストを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 詳細のリスト
     */
    public ArrayList getDetail() {
        return detail;
    }

    /**
     * <p>[概 要] TrapのResponseオブジェクトを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return TrapのResponseオブジェクト
     */
    public InfoResponseBO getTrapResponse() {
        return trapResponse;
    }

    // III-V1-5-8 追加開始
    /**
     * <p>[概 要] メッセージIDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/29 III-V1-5-8 新規。</p>
     * @return メッセージ ID
     */
    public String getMessageId() {
        return messageId;
    }

    /**
     * <p>[概 要] ユーザ ID を返します。</p>
     * <p>[詳 細] SNMPにはユーザ ID が存在しないので固定値を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/29 III-V1-5-8 新規。</p>
     * @return ユーザ ID
     */
    public String getUserId() {
        return USER_ID;
    }
    // III-V1-5-8 追加終了

    /**
     * <p>[概 要] 監視装置IDをセットします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param string 監視装置ID
     */
    public void setSotiId(String string) {
        sotiId = string;
    }

    /**
     * <p>[概 要] 東西OPC識別CDをセットします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOpcSbtCd 東西OPC識別CD
     */
    public void setOpcSbtCd(int newOpcSbtCd) {
        this.opcSbtCd = newOpcSbtCd;
    }

    /**
     * <p>[概 要] 装置のIPアドレスをセットします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param string 装置のIPアドレス
     */
    public void setIpAddress(String string) {
        ipAddress = string;
    }

    /**
     * <p>[概 要] ポートをセットします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param i ポート番号
     */
    public void setPort(int i) {
        port = i;
    }

    /**
     * <p>[概 要] コミュニティーをセットします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param string コミュニティー
     */
    public void setCommunity(String string) {
        community = string;
    }

    /**
     * <p>[概 要] 詳細のリストの要素に詳細をセットします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param paramDetail 詳細のリスト
     */
    public void setDetail(InfoRequestDetailBO paramDetail) {
        if (this.detail == null) {
            this.detail = new ArrayList();
        }
        this.detail.add(paramDetail);
    }

    /**
     * <p>[概 要] TrapのResponseオブジェクトをセットします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param response TrapのResponseオブジェクト
     */
    public void setTrapResponse(InfoResponseBO response) {
        trapResponse = response;
    }

    // III-V1-5-8 追加開始
    /**
     * <p>[概 要] 電文ＩＤをセットします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/29 III-V1-5-8 新規。</p>
     * @param id メッセージID
     */
    public void setMessageId(String id) {
        messageId = id;
    }
    // III-V1-5-8 追加終了

    /**
     * <p>[概 要] このオブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {
        //CWK2-0039SP 修正開始
        //StringBuffer buffer = new StringBuffer(getClass().getName());
        //buffer.append("[");
        //buffer.append("監視装置ID = ").append(sotiId);
        //buffer.append("東西OPC識別CD = ").append(opcSbtCd);
        //buffer.append(", 装置のIPアドレス = ").append(ipAddress);
        //buffer.append(", 装置のポート番号 = ").append(port);
        //buffer.append(", コミュニティー = ").append(community);
        //if (detail == null) {
        //    buffer.append(", 要求件数 = 0");
        //} else {
        //    buffer.append(", 要求件数 = ").append(detail.size());
        //}
        //buffer.append(", 詳細 = ");

        //if (detail != null) {
        //    for (int i = 0; i != detail.size(); i++) {
        //        InfoRequestDetailBO var = (InfoRequestDetailBO) detail.get(i);
        //        buffer.append(var.toString()).append(",");
        //    }

        //} else {
        //    buffer.append("null");
        //}
        //buffer.append("]");
        //return buffer.toString();
        StringBuffer sb = new StringBuffer();

        sb.append("sotiId = ");
        sb.append(sotiId);
        sb.append(", opcSbtCd = ");
        sb.append(opcSbtCd);
        sb.append(", ipAddress = ");
        sb.append(ipAddress);
        sb.append(", port = ");
        sb.append(port);
        sb.append(", community = ");
        sb.append(community);
        // III-V1-5-8 追加開始
		sb.append(", messageId = ");
        sb.append(messageId);
        // III-V1-5-8 追加終了

        boolean isDetailNull = (detail == null);
        int size = 0;

        if (!isDetailNull) {
            size = detail.size();
        }

        sb.append(", getKensu = ");
        sb.append(size);
        sb.append(", detail = ");

        if (isDetailNull) {
            sb.append("null");
        } else {
            sb.append('{');

            for (int i = 0; i < size; i++) {
                if (i > 0) {
                    sb.append(", ");
                }

                sb.append('[');
                sb.append(i);
                sb.append("] = [");
                sb.append(detail.get(i));
                sb.append(']');
            }

            sb.append('}');
        }

        return new String(sb);
        //CWK2-0039SP 修正終了
    }

}

/*
 * $Log: InfoRequestBO.java,v $
 * Revision 1.3  2017/07/10 00:49:25  chin
 * III-V1-5-8 変更 CDレビュー反映（コメント修正）
 *
 */

