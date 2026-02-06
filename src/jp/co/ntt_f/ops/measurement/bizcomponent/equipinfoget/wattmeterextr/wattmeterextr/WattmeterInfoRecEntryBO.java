package jp.co.ntt_f.ops.measurement.bizcomponent.equipinfoget.wattmeterextr.wattmeterextr;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 電力量情報記録登録情報格納クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 西野 淳子
 */
public class WattmeterInfoRecEntryBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: WattmeterInfoRecEntryBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 電力量情報記録IDです。
     */
    private long denryokukiId = NullValueConstants.LONG_NULL;

    /**
     * 電力量情報索引IDです。
     */
    private long denryokuSakuinId = NullValueConstants.LONG_NULL;

    /**
     * 計測日時です。
     */
    private String denKeiMdt;

    /**
     * 計測値エラーコードです。
     */
    private int keisokuErrCd = NullValueConstants.INT_NULL;

    /**
     * レコード更新者です。
     */
    private String recUpdateId;


    /**
     * <p>[概 要] 電力量情報記録IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 電力量情報記録ID
     */
    public long getDenryokukiId() {
        return denryokukiId;
    }

    /**
     * <p>[概 要] 電力量情報記録IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDenryokukiId 電力量情報記録ID
     */
    public void setDenryokukiId(long newDenryokukiId) {
        denryokukiId = newDenryokukiId;
    }

    /**
     * <p>[概 要] 電力量情報索引IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 電力量情報索引ID
     */
    public long getDenryokuSakuinId() {
        return denryokuSakuinId;
    }

    /**
     * <p>[概 要] 電力量情報索引IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDenryokuSakuinId 電力量情報索引ID
     */
    public void setDenryokuSakuinId(long newDenryokuSakuinId) {
        denryokuSakuinId = newDenryokuSakuinId;
    }

    /**
     * <p>[概 要] 計測日時を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測日時
     */
    public String getDenKeiMdt() {
        return denKeiMdt;
    }

    /**
     * <p>[概 要] 計測日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDenKeiMdt 計測日時
     */
    public void setDenKeiMdt(String newDenKeiMdt) {
        denKeiMdt = newDenKeiMdt;
    }

    /**
     * <p>[概 要] 計測値エラーコードを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測値エラーコード
     */
    public int getKeisokuErrCd() {
        return keisokuErrCd;
    }

    /**
     * <p>[概 要] 計測値エラーコードを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisokuErrCd 計測値エラーコード
     */
    public void setKeisokuErrCd(int newKeisokuErrCd) {
        keisokuErrCd = newKeisokuErrCd;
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
        sb.append(super.toString());
        sb.append(", denryokukiId = ");
        sb.append(denryokukiId);
        sb.append(", denryokuSakuinId = ");
        sb.append(denryokuSakuinId);
        sb.append(", denKeiMdt = ");
        sb.append(denKeiMdt);
        sb.append(", keisokuErrCd = ");
        sb.append(keisokuErrCd);
        sb.append(", recUpdateId = ");
        sb.append(recUpdateId);

        return sb.toString();

    }
}
/*
 * $Log: WattmeterInfoRecEntryBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */