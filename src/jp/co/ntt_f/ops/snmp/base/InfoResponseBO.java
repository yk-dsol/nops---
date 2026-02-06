package jp.co.ntt_f.ops.snmp.base;

import java.util.ArrayList;
import java.util.Date;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

//CWK2-0039SP 追加開始
import jp.co.ntt_f.ops.base.util.log.ILogTraceKeyGetter;
import jp.co.ntt_f.ops.base.util.log.ILogTraceKeySetter;
//CWK2-0039SP 追加終了

/**
 * <p>[概 要] 装置ごとのSNMP送受信の結果を格納するクラスです。</p>
 * <p>[詳 細] OIDごとの情報は、detailフィールドに
 *            {@link jp.co.ntt_f.ops.snmp.base.InfoResponseDetailBO InfoResponseDetailBO}
 *             オブジェクトをリストで格納します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, Parts 6.3</p>
 * <p>[履 歴] CWK2-0039SP 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 上田 友彦
 * @author 2006/03/28 重井 真 CWK2-0039SP ログ改善
 */
//CWK2-0039 修正行
//public class InfoResponseBO implements IBusinessObject {
public class InfoResponseBO implements IBusinessObject, ILogTraceKeyGetter, ILogTraceKeySetter {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: InfoResponseBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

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
     * 時計情報（最後に取得した時刻）です。
     */
    private Date lastGetTime;

    /**
     * SNMP Stack が throw した Exceptionです。
     */
    private Exception stackException;

    /**
     * 詳細です。
     */
    private ArrayList detail;

    //CWK2-0039SP 追加開始
    /**
     * ログトレースキーです。
     */
    private String logTraceKey = null;
    //CWK2-0039SP 追加終了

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
     * <p>[概 要] 取得件数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 取得件数
     */
    public int getGetKensu() {
        if (detail == null) {
            return 0;
        } else {
            return detail.size();
        }
    }

    /**
     * <p>[概 要] 時計情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 時計情報
     */
    public Date getLastGetTime() {
        return lastGetTime;
    }

    /**
     * <p>[概 要] SNMP Stack が throw した Exception を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return SNMP Stack が throw した Exception
     */
    public Exception getStackException() {
        return stackException;
    }

    /**
     * <p>[概 要] OIDごとの情報のリストを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return OIDごとの情報のリスト
     */
    public ArrayList getDetail() {
        return detail;
    }

    /**
     * <p>[概 要] 監視装置IDをセットします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param string 監視装置ID
     */
    public void setSotiId(String string) {
        this.sotiId = string;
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
        this.ipAddress = string;
    }

    /**
     * <p>[概 要] 時計情報をセットします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param date 時計情報
     */
    public void setLastGetTime(Date date) {
        this.lastGetTime = date;
    }

    /**
     * <p>[概 要] SNMP Stack が throw した Exceptionをセットします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newStackException SNMP Stack が throw した Exception
     */
    public void setStackException(Exception newStackException) {
        this.stackException = newStackException;
    }

    /**
     * <p>[概 要] OIDごとの情報のリストの要素に詳細をセットします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param paramDetail OIDごとの情報のリスト
     */
    public void setDetail(InfoResponseDetailBO paramDetail) {
        if (this.detail == null) {
            this.detail = new ArrayList();
        }
        this.detail.add(paramDetail);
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
     * <p>[概 要] ログトレースキーをセットします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0039SP 対応により追加。</p>
     * @param newLogTraceKey ログトレースキー
     */
    public void setLogTraceKey(String newLogTraceKey) {
        logTraceKey = newLogTraceKey;
    }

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
        //if (detail == null) {
        //    buffer.append(", 取得件数 = 0");
        //} else {
        //    buffer.append(", 取得件数 = ").append(detail.size());
        //}
        //buffer.append(", 時計情報 = ").append(lastGetTime);
        //if (stackException == null) {
        //    buffer.append(", 例外 = ").append(stackException);
        //} else {
        //    buffer.append(", 例外 = ").append(stackException.getMessage());
        //}
        //buffer.append(", 詳細 = ");

        //if (detail != null) {
        //    for (int i = 0; i != detail.size(); i++) {
        //        InfoResponseDetailBO var = (InfoResponseDetailBO) detail.get(i);
        //        buffer.append(var.toString()).append(",");
        //    }

        //} else {
        //    buffer.append("null");
        //}
        //buffer.append("]");
        //return buffer.toString();
        StringBuffer sb = new StringBuffer();

        sb.append("logTraceKey = ");
        sb.append(logTraceKey);
        sb.append(", sotiId = ");
        sb.append(sotiId);
        sb.append(", opcSbtCd = ");
        sb.append(opcSbtCd);
        sb.append(", ipAddress = ");
        sb.append(ipAddress);

        boolean isDetailNull = (detail == null);
        int size = 0;

        if (!isDetailNull) {
            size = detail.size();
        }

        sb.append(", getKensu = ");
        sb.append(size);
        sb.append(", lastGetTime = ");
        sb.append(lastGetTime);
        sb.append(", stackException = ");

        if (stackException == null) {
            sb.append("null");
        } else {
            sb.append(stackException.getMessage());
        }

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
 * $Log: InfoResponseBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
