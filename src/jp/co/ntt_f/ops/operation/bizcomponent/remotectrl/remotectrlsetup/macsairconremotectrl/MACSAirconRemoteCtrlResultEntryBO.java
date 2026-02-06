package jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.macsairconremotectrl;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] ＭＡＣＳ空調遠隔制御結果の登録格納クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2 WebLogic8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 中嶋 崇明
 */
public final class MACSAirconRemoteCtrlResultEntryBO
        implements IBusinessObject {


    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MACSAirconRemoteCtrlResultEntryBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * MACS空調遠隔制御結果IDです。
     */
    private long macsSeigyokId = NullValueConstants.LONG_NULL;

    /**
     * MACS空調遠隔制御設定IDです。
     */
    private long macsSeigyosId = NullValueConstants.LONG_NULL;

    /**
     * レコード更新者です。
     */
    private String recUpdateId;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public MACSAirconRemoteCtrlResultEntryBO() {
        super();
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
     * <p>[概 要] MACS空調遠隔制御設定IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return MACS空調遠隔制御設定ID
     */
    public long getMacsSeigyosId() {
        return macsSeigyosId;
    }

    /**
     * <p>[概 要] MACS空調遠隔制御設定IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMacsSeigyosId MACS空調遠隔制御設定ID
     */
    public void setMacsSeigyosId(long newMacsSeigyosId) {
        macsSeigyosId = newMacsSeigyosId;
    }

    /**
     * <p>[概 要] レコード更新者を返します。</p>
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
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();
        sb.append(", macsSeigyokId = ");
        sb.append(macsSeigyokId);
        sb.append(", macsSeigyosId = ");
        sb.append(macsSeigyosId);
        sb.append(", recUpdateId = ");
        sb.append(recUpdateId);

        return sb.toString();

    }
}
/*
 * $Log: MACSAirconRemoteCtrlResultEntryBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
