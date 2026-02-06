package jp.co.ntt_f.ops.measurement.bizcomponent.equipinfoget.dayreptinfoextr.dayreptinfoextr;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;


/**
 * <p>[概 要] 日報情報記録エラー更新格納クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福島 徹
 */
final class DayReptInfoRecErrUpdBO extends AbstractDayReptInfoExtrBO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: DayReptInfoRecErrUpdBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 監視装置IDです。
     */
    private String sotiId;

    /**
     * 計測端子番号です。
     */
    private int keisokuNo = NullValueConstants.INT_NULL;

    /**
     * 計測値エラーコードです。
     */
    private int keisokuErrCd = NullValueConstants.INT_NULL;

    /**
     * レコード更新者です。
     */
    private String recUpdateId;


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
     * <p>[概 要] 計測端子番号を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測端子番号
     */
    public int getKeisokuNo() {
        return keisokuNo;
    }

    /**
     * <p>[概 要] 計測端子番号を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisokuNo 計測端子番号
     */
    public void setKeisokuNo(int newKeisokuNo) {
        keisokuNo = newKeisokuNo;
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
        sb.append(", sotiId = ");
        sb.append(sotiId);
        sb.append(", keisokuNo = ");
        sb.append(keisokuNo);
        sb.append(", keisokuErrCd = ");
        sb.append(keisokuErrCd);
        sb.append(", recUpdateId = ");
        sb.append(recUpdateId);

        return sb.toString();

    }
}
/*
 * $Log: DayReptInfoRecErrUpdBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */