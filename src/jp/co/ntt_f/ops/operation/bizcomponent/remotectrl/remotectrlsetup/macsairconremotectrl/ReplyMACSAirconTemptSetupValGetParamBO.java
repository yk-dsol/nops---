package jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.macsairconremotectrl;

import java.sql.Timestamp;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.macsairconremotectrl.DaihyoOndoGroup;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.macsairconremotectrl.MACSAirconCtrlOpeStatRsltGroup;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.macsairconremotectrl.UnitSetupStatGroup;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] ＭＡＣＳ空調温度設定値取得処理（応答）パラメータです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2 WebLogic8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 中嶋 崇明
 */
public final class ReplyMACSAirconTemptSetupValGetParamBO
        extends AbstractMACSAirconRemoteCtrlComponentReplyParamBO
        implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ReplyMACSAirconTemptSetupValGetParamBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * コンテキストから応答パラメータを取得するためのキーです。
     */
    public static final String PARAM_KEY = "REPLY_MACS_AIRCON_TEMPT_SETUP_VAL_GET_BO";

    /**
     * 代表点温度情報件数です。
     */
    private int daihyoOndoGroupNum = 0;

    /**
     * 採取時刻です。
     */
    private Timestamp time;

    /**
     * 代表点温度情報です。
     */
    private DaihyoOndoGroup[] daihyoOndoGroup = null;

    /**
     * 空調温度設定取得結果です。
     */
    private int ondoKekka = NullValueConstants.INT_NULL;

    /**
     * ユニット設定値情報件数です。
     */
    private int unitSetupStatGroupNum = 0;

    /**
     * ユニット設定値情報です。
     */
    private UnitSetupStatGroup[] unitSetupStatGroup = null;

    /**
     * ＭＡＣＳ空調制御結果情報件数です。
     */
    private int macsAirconCtrlOpeStatRsltGroupNum = 0;

    /**
     * ＭＡＣＳ空調制御結果情報です。
     */
    private MACSAirconCtrlOpeStatRsltGroup[] macsAirconCtrlOpeStatRsltGroup = null;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public ReplyMACSAirconTemptSetupValGetParamBO() {

        super();
    }


    /**
     * <p>[概 要] 代表点温度情報件数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 代表点温度情報件数
     */
    public int getDaihyoOndoGroupNum() {

        return daihyoOndoGroupNum;
    }


    /**
     * <p>[概 要] 代表点温度情報件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDaihyoOndoGroupNum 代表点温度情報件数
     */
    public void setDaihyoOndoGroupNum(int newDaihyoOndoGroupNum) {

        daihyoOndoGroupNum = newDaihyoOndoGroupNum;
    }


    /**
     * <p>[概 要] 代表点温度情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 代表点温度情報
     */
    public DaihyoOndoGroup[] getDaihyoOndoGroup() {

        return daihyoOndoGroup;
    }


    /**
     * <p>[概 要] 代表点温度情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDaihyoOndoGroup 代表点温度情報
     */
    public void setDaihyoOndoGroup(DaihyoOndoGroup[] newDaihyoOndoGroup) {

        daihyoOndoGroup = newDaihyoOndoGroup;
    }


    /**
     * <p>[概 要] 空調温度設定取得結果を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 空調温度設定取得結果
     */
    public int getOndoKekka() {

        return ondoKekka;
    }


    /**
     * <p>[概 要] 空調温度設定取得結果を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOndoKekka 空調温度設定取得結果
     */
    public void setOndoKekka(int newOndoKekka) {

        ondoKekka = newOndoKekka;
    }


    /**
     * <p>[概 要] 採取時刻を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 採取時刻
     */
    public Timestamp getTime() {

        return time;
    }


    /**
     * <p>[概 要] 採取時刻を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTime 採取時刻
     */
    public void setTime(Timestamp newTime) {

        time = newTime;
    }


    /**
     * <p>[概 要] ユニット設定値情報件数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ユニット設定値情報件数
     */
    public int getUnitSetupStatGroupNum() {

        return unitSetupStatGroupNum;
    }


    /**
     * <p>[概 要] ユニット設定値情報件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUnitSetupStatGroupNum ユニット設定値情報件数
     */
    public void setUnitSetupStatGroupNum(int newUnitSetupStatGroupNum) {

        unitSetupStatGroupNum = newUnitSetupStatGroupNum;
    }


    /**
     * <p>[概 要] ユニット設定値情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ユニット設定値情報
     */
    public UnitSetupStatGroup[] getUnitSetupStatGroup() {

        return unitSetupStatGroup;
    }


    /**
     * <p>[概 要] ユニット設定値情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUnitSetupStatGroup ユニット設定値情報
     */
    public void setUnitSetupStatGroup(UnitSetupStatGroup[] newUnitSetupStatGroup) {

        unitSetupStatGroup = newUnitSetupStatGroup;
    }


    /**
     * <p>[概 要] ＭＡＣＳ空調制御結果情報件数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ＭＡＣＳ空調制御結果情報件数
     */
    public int getMacsAirconCtrlOpeStatRsltGroupNum() {

        return macsAirconCtrlOpeStatRsltGroupNum;
    }


    /**
     * <p>[概 要] ＭＡＣＳ空調制御結果情報件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMacsAirconCtrlOpeStatRsltGroupNum ＭＡＣＳ空調制御結果情報件数
     */
    public void setMacsAirconCtrlOpeStatRsltGroupNum(
            int newMacsAirconCtrlOpeStatRsltGroupNum) {

        macsAirconCtrlOpeStatRsltGroupNum = newMacsAirconCtrlOpeStatRsltGroupNum;
    }


    /**
     * <p>[概 要] ＭＡＣＳ空調制御結果情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ＭＡＣＳ空調制御結果情報
     */
    public MACSAirconCtrlOpeStatRsltGroup[] getMacsAirconCtrlOpeStatRsltGroup() {

        return macsAirconCtrlOpeStatRsltGroup;
    }


    /**
     * <p>[概 要] ＭＡＣＳ空調制御結果情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMacsAirconCtrlOpeStatRsltGroup ＭＡＣＳ空調制御結果情報
     */
    public void setMacsAirconCtrlOpeStatRsltGroup(
            MACSAirconCtrlOpeStatRsltGroup[] newMacsAirconCtrlOpeStatRsltGroup) {

        macsAirconCtrlOpeStatRsltGroup = newMacsAirconCtrlOpeStatRsltGroup;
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
        sb.append(", ondoKekka = ");
        sb.append(ondoKekka);
        sb.append(", time = ");
        sb.append(time);
        sb.append(", daihyoOndoGroupNum = ");
        sb.append(daihyoOndoGroupNum);
        if (daihyoOndoGroup != null) {
            for (int i = 0; i < daihyoOndoGroup.length; i++) {
                sb.append(", ");
                if (i == 0) {
                    sb.append("{");
                }
                sb.append(daihyoOndoGroup[i].toString(i));
                if (i == (daihyoOndoGroup.length - 1)) {
                    sb.append("}");
                }
            }
        }
        sb.append(", unitSetupStatGroupNum = ");
        sb.append(unitSetupStatGroupNum);
        if (unitSetupStatGroup != null) {
            for (int i = 0; i < unitSetupStatGroup.length; i++) {
                sb.append(", ");
                if (i == 0) {
                    sb.append("{");
                }
                sb.append(unitSetupStatGroup[i].toString(i));
                if (i == (unitSetupStatGroup.length - 1)) {
                    sb.append("}");
                }
            }
        }
        sb.append(", macsAirconCtrlOpeStatRsltGroupNum = ");
        sb.append(macsAirconCtrlOpeStatRsltGroupNum);
        if (macsAirconCtrlOpeStatRsltGroup != null) {
            for (int i = 0; i < macsAirconCtrlOpeStatRsltGroup.length; i++) {
                sb.append(", ");
                if (i == 0) {
                    sb.append("{");
                }
                sb.append(macsAirconCtrlOpeStatRsltGroup[i].toString(i));
                if (i == (macsAirconCtrlOpeStatRsltGroup.length - 1)) {
                    sb.append("}");
                }
            }
        }

        return sb.toString();

    }
}
/*
 * $Log: ReplyMACSAirconTemptSetupValGetParamBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
