package jp.co.ntt_f.ops.snmp.bizcomponent.mline.monitoring.msgctrl.snmpinfocollect;

import java.sql.Timestamp;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 定時計測スケジュール検索のビジネスオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 兼子 英明
 */
public class FixtimeMeasScdulSrchBO implements IBusinessObject {


    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: FixtimeMeasScdulSrchBO.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 計測情報リストをコンテキストにマッピングする際のキーです。
     */
    public static final String FIXTIME_MSG_KEY = "FixtimeMeasScdulSrchBO";

    /**
     * 監視装置IDです。
     */
    private String sotiId;

    /**
     * スケジュール開始日時です。
     */
    private Timestamp scheStrtMdt;

    /**
     * スケジュール実行間隔です。
     */
    private short scheExe;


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
     * <p>[概 要] 監視装置IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotiId 監視装置ID
     */
    public void setSotiId(String newSotiId) {
        sotiId = newSotiId;
    }

    /**
     * <p>[概 要] スケジュール開始日時を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return スケジュール開始日時
     */
    public Timestamp getScheStrtMdt() {
        return scheStrtMdt;
    }

    /**
     * <p>[概 要] スケジュール開始日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newScheStrtMdt スケジュール開始日時
     */
    public void setScheStrtMdt(Timestamp newScheStrtMdt) {
        scheStrtMdt = newScheStrtMdt;
    }

    /**
     * <p>[概 要] スケジュール実行間隔を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return スケジュール実行間隔
     */
    public short getScheExe() {
        return scheExe;
    }

    /**
     * <p>[概 要] スケジュール実行間隔を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newScheExe スケジュール実行間隔
     */
    public void setScheExe(short newScheExe) {
        scheExe = newScheExe;
    }

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();
        sb.append("fixtimeMeasScdulSrchBO = [");
        sb.append("sotiId = ");
        sb.append(sotiId);
        sb.append(", scheStrtMdt = ");
        sb.append(scheStrtMdt);
        sb.append(", scheExe = ");
        sb.append(scheExe);
        sb.append("]");

        return sb.toString();

    }
}

/*
 * $Log: FixtimeMeasScdulSrchBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
