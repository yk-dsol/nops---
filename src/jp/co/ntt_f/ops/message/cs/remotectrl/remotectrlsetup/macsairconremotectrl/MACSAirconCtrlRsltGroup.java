package jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.macsairconremotectrl;

import java.sql.Timestamp;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] ＭＡＣＳ空調制御結果情報クラスです。</p>
 * <p>[詳 細] ＭＡＣＳ空調制御結果情報の繰り返し部です。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2 WebLogic8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 中嶋 崇明
 */
public class MACSAirconCtrlRsltGroup implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MACSAirconCtrlRsltGroup.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * MACS空調制御結果です。
     */
    private String macsSeigyok;

    /**
     * MACS空調遠隔制御結果IDです。
     */
    private long macsSeigyokId = NullValueConstants.LONG_NULL;

    /**
     * 時計情報です。
     */
    private Timestamp time;

    /**
     * MACS空調制御エラー内容です。
     */
    private String macsSeigyoErrorNaiyo;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public MACSAirconCtrlRsltGroup() {

        super();
    }


    /**
     * <p>[概 要] MACS空調制御結果を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return MACS空調制御結果
     */
    public String getMacsSeigyok() {

        return macsSeigyok;
    }


    /**
     * <p>[概 要] MACS空調制御結果を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMacsSeigyok MACS空調制御結果
     */
    public void setMacsSeigyok(String newMacsSeigyok) {

        macsSeigyok = newMacsSeigyok;
    }


    /**
     * <p>[概 要] MACS空調遠隔制御結果IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return MACS空調遠隔制御結果ID
     */
    public long getMacsSeigyokId() {

        return macsSeigyokId;
    }


    /**
     * <p>[概 要] MACS空調遠隔制御結果IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMacsSeigyokId MACS空調遠隔制御結果ID
     */
    public void setMacsSeigyokId(long newMacsSeigyokId) {

        macsSeigyokId = newMacsSeigyokId;
    }


    /**
     * <p>[概 要] 時計情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 時計情報
     */
    public Timestamp getTime() {

        return time;
    }


    /**
     * <p>[概 要] 時計情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTime 時計情報
     */
    public void setTime(Timestamp newTime) {

        time = newTime;
    }


    /**
     * <p>[概 要] MACS空調制御エラー内容を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return MACS空調制御エラー内容
     */
    public String getMacsSeigyoErrorNaiyo() {

        return macsSeigyoErrorNaiyo;
    }


    /**
     * <p>[概 要] MACS空調制御エラー内容を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMacsSeigyoErrorNaiyo MACS空調制御エラー内容
     */
    public void setMacsSeigyoErrorNaiyo(String newMacsSeigyoErrorNaiyo) {

        macsSeigyoErrorNaiyo = newMacsSeigyoErrorNaiyo;
    }


    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @param index 配列添字
     * @return 文字列
     */
    public String toString(int index) {

        StringBuffer sb = new StringBuffer();

        sb.append("macsSeigyok[" + index + "] = ");
        sb.append(macsSeigyok);
        sb.append(", macsSeigyokId[" + index + "] = ");
        sb.append(macsSeigyokId);
        sb.append(", time[" + index + "] = ");
        sb.append(time);
        sb.append("macsSeigyoErrorNaiyo[" + index + "] = ");
        sb.append(macsSeigyoErrorNaiyo);

        return sb.toString();

    }
}
/*
 * $Log: MACSAirconCtrlRsltGroup.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
