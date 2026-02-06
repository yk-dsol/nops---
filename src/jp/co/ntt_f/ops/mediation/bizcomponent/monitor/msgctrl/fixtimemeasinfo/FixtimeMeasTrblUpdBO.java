package jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.fixtimemeasinfo;

import java.util.List;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 定時計測値異常更新格納クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 廣瀬 直之
 */
final class FixtimeMeasTrblUpdBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: FixtimeMeasTrblUpdBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 情報転送装置IDです。
     */
    private List xferId;

    /**
     * 現用フラグです。
     */
    private int genyouFlg = NullValueConstants.INT_NULL;

    /**
     * 計測値エラーコードです。
     */
    private int keisokuErrCd = NullValueConstants.INT_NULL;

    /**
     * レコード更新者です。
     */
    private String recUpdateId;

    /**
     * 計測値エラーコード(条件)です。
     */
    private int[] keisokuErrCds;

    /**
     * 定時計測スケジュールIDです。
     */
    private long teijiScheId = NullValueConstants.LONG_NULL;

    /**
     * 設備I/F種別です。
     */
    private int sotiIfCd = NullValueConstants.INT_NULL;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public FixtimeMeasTrblUpdBO() {
        super();
    }

    /**
     * <p>[概 要] 情報転送装置IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 情報転送装置ID
     */
    public List getXferId() {
        return xferId;
    }

    /**
     * <p>[概 要] 情報転送装置IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newXferId 情報転送装置ID
     */
    public void setXferId(List newXferId) {
        xferId = newXferId;
    }

    /**
     * <p>[概 要] 現用フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 現用フラグ
     */
    public int getGenyouFlg() {
        return genyouFlg;
    }

    /**
     * <p>[概 要] 現用フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGenyouFlg 現用フラグ
     */
    public void setGenyouFlg(int newGenyouFlg) {
        genyouFlg = newGenyouFlg;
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
     * <p>[概 要] 計測値エラーコード(条件)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測値エラーコード(条件)
     */
    public int[] getKeisokuErrCds() {
        return keisokuErrCds;
    }

    /**
     * <p>[概 要] 計測値エラーコード(条件)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisokuErrCds 計測値エラーコード(条件)
     */
    public void setKeisokuErrCds(int[] newKeisokuErrCds) {
        keisokuErrCds = newKeisokuErrCds;
    }

    /**
     * <p>[概 要] 定時計測スケジュールIDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 定時計測スケジュールID
     */
    public long getTeijiScheId() {
        return teijiScheId;
    }

    /**
     * <p>[概 要] 定時計測スケジュールIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTeijiScheId 定時計測スケジュールID
     */
    public void setTeijiScheId(long newTeijiScheId) {
        teijiScheId = newTeijiScheId;
    }

    /**
     * <p>[概 要] 設備I/F種別を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備I/F種別
     */
    public int getSotiIfCd() {
        return sotiIfCd;
    }

    /**
     * <p>[概 要] 設備I/F種別を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotiIfCd 設備I/F種別
     */
    public void setSotiIfCd(int newSotiIfCd) {
        sotiIfCd = newSotiIfCd;
    }

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        if (xferId != null) {
            sb.append("xferId = {");
            for (int i = 0; i < xferId.size(); i++) {
                if (i == 0) {
                    sb.append("[" + i + "] = ");
                } else {
                    sb.append(", [" + i + "] = ");
                }
                sb.append(xferId.get(i));
            }
            sb.append("}");
        } else {
            sb.append("xferId = null");
        }
        sb.append(", genyouFlg = ");
        sb.append(genyouFlg);
        sb.append(", keisokuErrCd = ");
        sb.append(keisokuErrCd);
        sb.append(", recUpdateId = ");
        sb.append(recUpdateId);
        sb.append(", keisokuErrCds = ");
        if (keisokuErrCds != null) {
            sb.append("{");
            for (int i = 0; i < keisokuErrCds.length; i++) {
                if (i > 0) {
                    sb.append(", ");
                }
                sb.append("[");
                sb.append(i);
                sb.append("] = ");
                sb.append(keisokuErrCds[i]);
            }
            sb.append("}");
        } else {
            sb.append(keisokuErrCds);
        }
        sb.append(", teijiScheId = ");
        sb.append(teijiScheId);
        sb.append(", sotiIfCd = ");
        sb.append(sotiIfCd);

        return sb.toString();
    }
}

/*
 * $Log: FixtimeMeasTrblUpdBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
