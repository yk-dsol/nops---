package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.opestatinfochg.opestatinfochg;

import java.sql.Timestamp;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 自動劣化判定運転状態最新取得情報格納クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/01/10 v2_2-51 変更</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 山中 泉 初版
 * @author 2007/01/10 野崎 啓史 v2_2-51 変更
 */
public class AutoLostJudgeOpeStatNewstGetBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AutoLostJudgeOpeStatNewstGetBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 監視装置IDです。
     */
    private String sotiId;

    /**
     * 次回試験実施日時です。
     */
    private Timestamp sikenNextMdt;

    //v2_2-51 追加開始
    /**
     * 設置フロアCDです。
     */
    private short floorCd = NullValueConstants.SHORT_NULL;

    /**
     * 設置フロア名称です。
     */
    private String floorNm;

    /**
     * 監視装置履歴IDです。
     */
    private long ksouchiRid = NullValueConstants.LONG_NULL;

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
    //v2_2-51 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public AutoLostJudgeOpeStatNewstGetBO() {
    }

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
     * <p>[概 要] 設置フロアCDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/01/10 v2_2-51 追加</p>
     * @return 設置フロアCD
     */
    public short getFloorCd() {
        return floorCd;
    }

    /**
     * <p>[概 要] 設置フロアCDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/01/10 v2_2-51 追加</p>
     * @param newFloorCd 設置フロアCD
     */
    public void setFloorCd(short newFloorCd) {
        floorCd = newFloorCd;
    }

    /**
     * <p>[概 要] 設置フロア名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/01/10 v2_2-51 追加</p>
     * @return 設置フロア名称
     */
    public String getFloorNm() {
        return floorNm;
    }

    /**
     * <p>[概 要] 設置フロア名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/01/10 v2_2-51 追加</p>
     * @param newFloorNm 設置フロア名称
     */
    public void setFloorNm(String newFloorNm) {
        floorNm = newFloorNm;
    }

    /**
     * <p>[概 要] 監視装置履歴IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/01/10 v2_2-51 追加</p>
     * @return 監視装置履歴ID
     */
    public long getKsouchiRid() {
        return ksouchiRid;
    }

    /**
     * <p>[概 要] 監視装置履歴IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/01/10 v2_2-51 追加</p>
     * @param newKsouchiRid 監視装置履歴ID
     */
    public void setKsouchiRid(long newKsouchiRid) {
        ksouchiRid = newKsouchiRid;
    }

    /**
     * <p>[概 要] 前回試験実施日時を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/01/10 v2_2-51 追加</p>
     * @return 前回試験実施日時
     */
    public Timestamp getSikenLastMdt() {
        return sikenLastMdt;
    }

    /**
     * <p>[概 要] 前回試験実施日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/01/10 v2_2-51 追加</p>
     * @param newSikenLastMdt 前回試験実施日時
     */
    public void setSikenLastMdt(Timestamp newSikenLastMdt) {
        sikenLastMdt = newSikenLastMdt;
    }

    /**
     * <p>[概 要] 前回試験結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/01/12 v2_2-51 追加</p>
     * @return 前回試験結果
     */
    public int getBsknSt() {
        return bsknSt;
    }

    /**
     * <p>[概 要] 前回試験結果を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/01/12 v2_2-51 追加</p>
     * @param newBsknSt 前回試験結果
     */
    public void setBsknSt(int newBsknSt) {
        bsknSt = newBsknSt;
    }

    /**
     * <p>[概 要] 診断計測名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/01/10 v2_2-51 追加</p>
     * @return 診断計測名称
     */
    public String getSindanKeisokuNm() {
        return sindanKeisokuNm;
    }

    /**
     * <p>[概 要] 診断計測名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/01/10 v2_2-51 追加</p>
     * @param newSindanKeisokuNm 診断計測名称
     */
    public void setSindanKeisokuNm(String newSindanKeisokuNm) {
        sindanKeisokuNm = newSindanKeisokuNm;
    }

    /**
     * <p>[概 要] 容量を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/01/10 v2_2-51 追加</p>
     * @return 容量
     */
    public String getYoryo() {
        return yoryo;
    }

    /**
     * <p>[概 要] 容量を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/01/10 v2_2-51 追加</p>
     * @param newYoryo 容量
     */
    public void setYoryo(String newYoryo) {
        yoryo = newYoryo;
    }

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();
        sb.append("sotiId = ");
        sb.append(sotiId);
        sb.append(", sikenNextMdt = ");
        sb.append(sikenNextMdt);
        //v2_2-51 追加開始
        sb.append(", floorCd = ");
        sb.append(floorCd);
        sb.append(", floorNm = ");
        sb.append(floorNm);
        sb.append(", ksouchiRid = ");
        sb.append(ksouchiRid);
        sb.append(", sikenLastMdt = ");
        sb.append(sikenLastMdt);
        sb.append(", bsknSt = ");
        sb.append(bsknSt);
        sb.append(", sindanKeisokuNm = ");
        sb.append(sindanKeisokuNm);
        sb.append(", yoryo = ");
        sb.append(yoryo);
        //v2_2-51 追加終了

        return sb.toString();

    }
}
/*
 * $Log: AutoLostJudgeOpeStatNewstGetBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
