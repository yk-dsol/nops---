package jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.macsairconremotectrl;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.macsairconremotectrl.MACSAirconCtrlOpeStatRsltGroup;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.macsairconremotectrl.OpeStatGetGroup;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 運転状態取得処理（応答）パラメータです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2 WebLogic8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 中嶋 崇明
 */
public final class ReplyMACSAirconOpeStatGetParamBO
        extends AbstractMACSAirconRemoteCtrlComponentReplyParamBO
        implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ReplyMACSAirconOpeStatGetParamBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * コンテキストから応答パラメータを取得するためのキーです。
     */
    public static final String PARAM_KEY = "REPLY_MACS_AIRCON_OPE_STAT_GET_BO";

    /**
     * 運転状態取得結果です。
     */
    private int untnKekka = NullValueConstants.INT_NULL;

    /**
     * 運転状態取得状況です。
     */
    private String untnJyokyo;

    /**
     * 運転状態取得状況メッセージです。
     */
    private String untnJyokyoMsg;

    /**
     * 運転状態情報繰り返し数です。
     */
    private int opeStatGetGroupNum = 0;

    /**
     * 運転状態情報です。
     */
    private OpeStatGetGroup[] opeStatGetGroup;

    /**
     * 運転状態項目取得結果です。
     */
    private int opeStatKomokuKekka = NullValueConstants.INT_NULL;

    /**
     * 試験項目名称です。
     */
    private String sknkomokuNm = null;

    /**
     * 処理番号です。
     */
    private String shoriNo = null;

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
    public ReplyMACSAirconOpeStatGetParamBO() {

        super();
    }


    /**
     * <p>[概 要] 運転状態取得結果を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 運転状態取得結果
     */
    public int getUntnKekka() {

        return untnKekka;
    }


    /**
     * <p>[概 要] 運転状態取得結果を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUntnKekka 運転状態取得結果
     */
    public void setUntnKekka(int newUntnKekka) {

        untnKekka = newUntnKekka;
    }


    /**
     * <p>[概 要] 運転状態取得状況を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 運転状態取得状況
     */
    public String getUntnJyokyo() {

        return untnJyokyo;
    }


    /**
     * <p>[概 要] 運転状態取得状況を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUntnJyokyo 運転状態取得状況
     */
    public void setUntnJyokyo(String newUntnJyokyo) {

        untnJyokyo = newUntnJyokyo;
    }


    /**
     * <p>[概 要] 運転状態取得状況メッセージを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 運転状態取得状況メッセージ
     */
    public String getUntnJyokyoMsg() {

        return untnJyokyoMsg;
    }


    /**
     * <p>[概 要] 運転状態取得状況メッセージを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUntnJyokyoMsg 運転状態取得状況メッセージ
     */
    public void setUntnJyokyoMsg(String newUntnJyokyoMsg) {

        untnJyokyoMsg = newUntnJyokyoMsg;
    }


    /**
     * <p>[概 要] 運転状態情報繰り返し数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 運転状態情報繰り返し数
     */
    public int getOpeStatGetGroupNum() {

        return opeStatGetGroupNum;
    }


    /**
     * <p>[概 要] 運転状態情報繰り返し数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOpeStatGetGroupNum 運転状態情報繰り返し数
     */
    public void setOpeStatGetGroupNum(int newOpeStatGetGroupNum) {

        opeStatGetGroupNum = newOpeStatGetGroupNum;
    }


    /**
     * <p>[概 要] 運転状態情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 運転状態情報
     */
    public OpeStatGetGroup[] getOpeStatGetGroup() {

        return opeStatGetGroup;
    }


    /**
     * <p>[概 要] 運転状態情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOpeStatGetGroup 運転状態情報
     */
    public void setOpeStatGetGroup(OpeStatGetGroup[] newOpeStatGetGroup) {

        opeStatGetGroup = newOpeStatGetGroup;
    }


    /**
     * <p>[概 要] 運転状態項目取得結果を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 運転状態項目取得結果
     */
    public int getOpeStatKomokuKekka() {

        return opeStatKomokuKekka;
    }


    /**
     * <p>[概 要] 運転状態項目取得結果を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOpeStatKomokuKekka 運転状態項目取得結果
     */
    public void setOpeStatKomokuKekka(int newOpeStatKomokuKekka) {

        opeStatKomokuKekka = newOpeStatKomokuKekka;
    }


    /**
     * <p>[概 要] 処理番号を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 処理番号
     */
    public String getShoriNo() {

        return shoriNo;
    }


    /**
     * <p>[概 要] 処理番号を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newShoriNo 処理番号
     */
    public void setShoriNo(String newShoriNo) {

        shoriNo = newShoriNo;
    }


    /**
     * <p>[概 要] 試験項目名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 試験項目名称
     */
    public String getSknkomokuNm() {

        return sknkomokuNm;
    }


    /**
     * <p>[概 要] 試験項目名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSknkomokuNm 試験項目名称
     */
    public void setSknkomokuNm(String newSknkomokuNm) {

        sknkomokuNm = newSknkomokuNm;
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
        sb.append(", untnKekka = ");
        sb.append(untnKekka);
        sb.append(", untnJyokyo = ");
        sb.append(untnJyokyo);
        sb.append(", opeStatGetGroupNum = ");
        sb.append(opeStatGetGroupNum);
        if (opeStatGetGroup != null) {
            for (int i = 0; i < opeStatGetGroup.length; i++) {
                sb.append(", ");
                if (i == 0) {
                    sb.append("{");
                }
                sb.append(opeStatGetGroup[i].toString(i));
                if (i == (opeStatGetGroup.length - 1)) {
                    sb.append("}");
                }
            }
        }
        sb.append(", opeStatKomokuKekka = ");
        sb.append(opeStatKomokuKekka);
        sb.append(", sknkomokuNm = ");
        sb.append(sknkomokuNm);
        sb.append(", shoriNo = ");
        sb.append(shoriNo);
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
 * $Log: ReplyMACSAirconOpeStatGetParamBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
