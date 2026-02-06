package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.opestatinfochg.opestatinfochg;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 蓄電池計測情報記録登録情報格納クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/11/20 v3_1-437 新規。</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/11/20 野崎 啓史 初版
 */
final class BattInfoEntryBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BattInfoEntryBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     *  正常を表します。
     */
    public static final int NGFLG_NORMAL = 0;

    /**
     * 異常を表します。
     */
    public static final int NGFLG_ABNORMAL = 1;

    /**
     * 浮動時低電圧異常を表します。
     */
    public static final int NGFLG_FLOAT_LOWVOLT = 3;

    /**
     * 浮動時高電圧異常を表します。
     */
    public static final int NGFLG_FLOAT_HIGHVOLT = 4;

    /**
     * 放電時低電圧異常を表します。
     */
    public static final int NGFLG_DISCHARGE_LOWVOLT = 5;

    /**
     * セル番号です。
     */
    private int cell = NullValueConstants.INT_NULL;

    /**
     * 電圧値です。
     */
    private double battVlt = NullValueConstants.LONG_NULL;

    /**
     * 電圧値・単位です。
     */
    private String battVltTni = null;

    /**
     * 異常フラグです。
     */
    private int ngFlg = NullValueConstants.INT_NULL;

    /**
     * <p>[概 要] 電圧値を返します。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 電圧値
     */
    public double getBattVlt() {
        return battVlt;
    }

    /**
     * <p>[概 要] 電圧値を設定します。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBattVlt 電圧値
     */
    public void setBattVlt(double newBattVlt) {
        battVlt = newBattVlt;
    }

    /**
     * <p>[概 要] 電圧値・単位を返します。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 電圧値・単位
     */
    public String getBattVltTni() {
        return battVltTni;
    }

    /**
     * <p>[概 要] 電圧値・単位を設定します。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBattVltTni 電圧値・単位
     */
    public void setBattVltTni(String newBattVltTni) {
        battVltTni = newBattVltTni;
    }

    /**
     * <p>[概 要] セル番号を返します。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return セル番号
     */
    public int getCell() {
        return cell;
    }

    /**
     * <p>[概 要] セル番号を設定します。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCell セル番号
     */
    public void setCell(int newCell) {
        cell = newCell;
    }

    /**
     * <p>[概 要] 異常フラグを返します。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 異常フラグ
     */
    public int getNgFlg() {
        return ngFlg;
    }

    /**
     * <p>[概 要] 異常フラグを設定します。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newNgFlg 異常フラグ
     */
    public void setNgFlg(int newNgFlg) {
        ngFlg = newNgFlg;
    }

    /**
     * <p>[概 要] このオブジェクトの文字列表現を返します。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列表現
     */
    public String toString() {
        StringBuffer sb = new StringBuffer();
        sb.append("cell = ");
        sb.append(cell);
        sb.append(", battVlt = ");
        sb.append(battVlt);
        sb.append(", battVltTni = ");
        sb.append(battVltTni);
        sb.append(", ngFlg = ");
        sb.append(ngFlg);
        return sb.toString();
    }
}

/*
 * $Log: BattInfoEntryBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
