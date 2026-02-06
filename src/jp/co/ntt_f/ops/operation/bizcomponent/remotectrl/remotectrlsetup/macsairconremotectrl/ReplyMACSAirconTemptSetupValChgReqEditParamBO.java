package jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.macsairconremotectrl;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 温度設定値変更要求補完処理（応答）パラメータです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 中嶋 崇明
 */
public final class ReplyMACSAirconTemptSetupValChgReqEditParamBO
        extends AbstractMACSAirconRemoteCtrlComponentReplyParamBO
        implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ReplyMACSAirconTemptSetupValChgReqEditParamBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * コンテキストから応答パラメータを取得するためのキーです。
     */
    public static final String PARAM_KEY = "REPLY_MACS_AIRCON_AAAA_BO";

    /**
     * 温度設定値情報繰り返し数です。
     */
    private int temptSetupValInfoNum = 0;

    /**
     * 温度設定値情報です。
     */
    private TemptSetupValGroup[] temptSetupValGroup = null;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public ReplyMACSAirconTemptSetupValChgReqEditParamBO() {
        super();
    }

    /**
     * <p>[概 要] 温度設定値情報繰り返し数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 温度設定値情報繰り返し数
     */
    public int getTemptSetupValInfoNum() {
        return temptSetupValInfoNum;
    }

    /**
     * <p>[概 要] 温度設定値情報繰り返し数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTemptSetupValInfoNum 温度設定値情報繰り返し数
     */
    public void setTemptSetupValInfoNum(int newTemptSetupValInfoNum) {
        temptSetupValInfoNum = newTemptSetupValInfoNum;
    }

    /**
     * <p>[概 要] 温度設定値情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 温度設定値情報
     */
    public TemptSetupValGroup[] getTemptSetupValGroup() {
        return temptSetupValGroup;
    }

    /**
     * <p>[概 要] 温度設定値情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTemptSetupValGroup 温度設定値情報
     */
    public void setTemptSetupValGroup(TemptSetupValGroup[] newTemptSetupValGroup) {
        temptSetupValGroup = newTemptSetupValGroup;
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
        sb.append(", temptSetupValInfoNum = ");
        sb.append(temptSetupValInfoNum);
        for (int i = 0; i < temptSetupValInfoNum && i < temptSetupValGroup.length; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append("[");
            sb.append(String.valueOf(i));
            sb.append("] = ");
            sb.append(temptSetupValGroup[i].toString());
        }

        return sb.toString();

    }
}
/*
 * $Log: ReplyMACSAirconTemptSetupValChgReqEditParamBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
