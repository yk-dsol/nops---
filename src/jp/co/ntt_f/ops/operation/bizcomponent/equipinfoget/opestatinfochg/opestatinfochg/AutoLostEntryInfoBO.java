package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.opestatinfochg.opestatinfochg;

import java.sql.Timestamp;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 自動劣化登録情報格納クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/02/27 CW22-0043 SI 修正</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 山中 泉
 * @author 2007/02/27 野崎 啓史 CW22-0043 SI 修正
 */
public class AutoLostEntryInfoBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AutoLostEntryInfoBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * BusinessComponentContextに設定する時のキー名です。
     */
    public static final String PARAM_KEY = "AUTOLOSTENTRYINFOBO_PARAM_KEY";

    /**
     * 前回試験実施日時です。
     */
    private Timestamp sikenLastMdt;

    /**
     * 前回試験結果です。
     */
    private int bsknSt = NullValueConstants.INT_NULL;

    /**
     * 診断計測名称です。
     */
    private String sindanKeisokuNm;

    /**
     * 容量です。
     */
    private String yoryo;

    /**
     * 次回試験実施日時です。
     */
    private Timestamp sikenNextMdt;

    //CW22-0043SI 追加開始
    /**
     * 監視装置IDです。
     */
    private String sotiId = null;
    //CW22-0043SI 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public AutoLostEntryInfoBO() {
    }

    /**
     * <p>[概 要] 前回試験実施日時を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 前回試験実施日時
     */
    public Timestamp getSikenLastMdt() {
        return sikenLastMdt;
    }

    /**
     * <p>[概 要] 前回試験実施日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSikenLastMdt 前回試験実施日時
     */
    public void setSikenLastMdt(Timestamp newSikenLastMdt) {
        sikenLastMdt = newSikenLastMdt;
    }

    /**
     * <p>[概 要] 前回試験結果を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 前回試験結果
     */
    public int getBsknSt() {
        return bsknSt;
    }

    /**
     * <p>[概 要] 前回試験結果を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBsknSt 前回試験結果
     */
    public void setBsknSt(int newBsknSt) {
        bsknSt = newBsknSt;
    }

    /**
     * <p>[概 要] 診断計測名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 診断計測名称
     */
    public String getSindanKeisokuNm() {
        return sindanKeisokuNm;
    }

    /**
     * <p>[概 要] 診断計測名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSindanKeisokuNm 診断計測名称
     */
    public void setSindanKeisokuNm(String newSindanKeisokuNm) {
        sindanKeisokuNm = newSindanKeisokuNm;
    }

    /**
     * <p>[概 要] 容量を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 容量
     */
    public String getYoryo() {
        return yoryo;
    }

    /**
     * <p>[概 要] 容量を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newYoryo 容量
     */
    public void setYoryo(String newYoryo) {
        yoryo = newYoryo;
    }

    /**
     * <p>[概 要] 次回試験実施日時を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 次回試験実施日時
     */
    public Timestamp getSikenNextMdt() {
        return sikenNextMdt;
    }

    /**
     * <p>[概 要] 次回試験実施日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSikenNextMdt 次回試験実施日時
     */
    public void setSikenNextMdt(Timestamp newSikenNextMdt) {
        sikenNextMdt = newSikenNextMdt;
    }

    /**
     * <p>[概 要] 監視装置IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/02/27 CW22-0043 SI 追加</p>
     * @return sotiId 監視装置ID
     */
    public String getSotiId() {
        return sotiId;
    }

    /**
     * <p>[概 要] 監視装置IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/02/27 CW22-0043 SI 追加</p>
     * @param newSotiId 監視装置ID
     */
    public void setSotiId(String newSotiId) {
        sotiId = newSotiId;
    }

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {
        StringBuffer sb = new StringBuffer();
        sb.append("sikenLastMdt = ");
        sb.append(sikenLastMdt);
        sb.append(", bsknSt = ");
        sb.append(bsknSt);
        sb.append(", sindanKeisokuNm = ");
        sb.append(sindanKeisokuNm);
        sb.append(", yoryo = ");
        sb.append(yoryo);
        sb.append(", sikenNextMdt = ");
        sb.append(sikenNextMdt);
        //CW22-0043SI 追加開始
        sb.append(", sotiId = ");
        sb.append(sotiId);
        //CW22-0043SI 追加終了
        return sb.toString();
    }
}
/*
 * $Log: AutoLostEntryInfoBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
