package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.opestatinfochg.opestatinfochg;

import java.sql.Timestamp;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 自動劣化判定運転状態登録情報格納クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/01/10 v2_2-51 変更</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 山中 泉 初版
 * @author 2007/01/10 野崎 啓史 v2_2-51 変更
 */
final class AutoLostJudgeOpeStatEntryBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AutoLostJudgeOpeStatEntryBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 監視装置IDです。
     */
    private String sotiId;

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

    /**
     * レコード更新者です。
     */
    private String recUpdateId;

    //v2_2-51 追加開始
    /**
     * ブロック支店CDです。
     */
    private short sitenCd;

    /**
     * ブロック支店履歴IDです。
     */
    private long sitenRid;

    /**
     * 県域支店CDです。
     */
    private short eigyoCd;

    /**
     * 県域支店履歴IDです。
     */
    private long eigyoRid;

    /**
     * サービスセンタCDです。
     */
    private short scCd;

    /**
     * サービスセンタ履歴IDです。
     */
    private long scRid;

    /**
     * ビルIDです。
     */
    private String billId;

    /**
     * ビル履歴IDです。
     */
    private long billRid;

    /**
     * 設置フロアCDです。
     */
    private short floorCd;

    /**
     * 設置フロア名称です。
     */
    private String floorNm;

    /**
     * 監視装置履歴IDです。
     */
    private long ksouchiRid;
    //v2_2-51 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public AutoLostJudgeOpeStatEntryBO() {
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
     * <p>[概 要] ビルIDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/01/10 v2_2-51 追加</p>
     * @return ビルID
     */
    public String getBillId() {
        return billId;
    }

    /**
     * <p>[概 要] ビルIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/01/10 v2_2-51 追加</p>
     * @param newBillId ビルID
     */
    public void setBillId(String newBillId) {
        billId = newBillId;
    }

    /**
     * <p>[概 要] ビル履歴IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/01/10 v2_2-51 追加</p>
     * @return ビル履歴ID
     */
    public long getBillRid() {
        return billRid;
    }

    /**
     * <p>[概 要] ビル履歴IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/01/10 v2_2-51 追加</p>
     * @param newBillRid ビル履歴ID
     */
    public void setBillRid(long newBillRid) {
        billRid = newBillRid;
    }

    /**
     * <p>[概 要] 県域支店CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/01/10 v2_2-51 追加</p>
     * @return 県域支店CD
     */
    public short getEigyoCd() {
        return eigyoCd;
    }

    /**
     * <p>[概 要] 県域支店CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/01/10 v2_2-51 追加</p>
     * @param newEigyoCd 県域支店CD
     */
    public void setEigyoCd(short newEigyoCd) {
        eigyoCd = newEigyoCd;
    }

    /**
     * <p>[概 要] 県域支店履歴IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/01/10 v2_2-51 追加</p>
     * @return 県域支店履歴ID
     */
    public long getEigyoRid() {
        return eigyoRid;
    }

    /**
     * <p>[概 要] 県域支店履歴IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/01/10 v2_2-51 追加</p>
     * @param newEigyoRid 県域支店履歴ID
     */
    public void setEigyoRid(long newEigyoRid) {
        eigyoRid = newEigyoRid;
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
     * <p>[概 要] サービスセンタCDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/01/10 v2_2-51 追加</p>
     * @return サービスセンタCD
     */
    public short getScCd() {
        return scCd;
    }

    /**
     * <p>[概 要] サービスセンタCDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/01/10 v2_2-51 追加</p>
     * @param newScCd サービスセンタCD
     */
    public void setScCd(short newScCd) {
        scCd = newScCd;
    }

    /**
     * <p>[概 要] サービスセンタ履歴IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/01/10 v2_2-51 追加</p>
     * @return サービスセンタ履歴ID
     */
    public long getScRid() {
        return scRid;
    }

    /**
     * <p>[概 要] サービスセンタ履歴IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/01/10 v2_2-51 追加</p>
     * @param newScRid サービスセンタ履歴ID
     */
    public void setScRid(long newScRid) {
        scRid = newScRid;
    }

    /**
     * <p>[概 要] ブロック支店CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/01/10 v2_2-51 追加</p>
     * @return ブロック支店CD
     */
    public short getSitenCd() {
        return sitenCd;
    }

    /**
     * <p>[概 要] ブロック支店CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/01/10 v2_2-51 追加</p>
     * @param newSitenCd ブロック支店CD
     */
    public void setSitenCd(short newSitenCd) {
        sitenCd = newSitenCd;
    }

    /**
     * <p>[概 要] ブロック支店履歴IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/01/10 v2_2-51 追加</p>
     * @return ブロック支店履歴ID
     */
    public long getSitenRid() {
        return sitenRid;
    }

    /**
     * <p>[概 要] ブロック支店履歴IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/01/10 v2_2-51 追加</p>
     * @param newSitenRid ブロック支店履歴ID
     */
    public void setSitenRid(long newSitenRid) {
        sitenRid = newSitenRid;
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
        sb.append(", sikenLastMdt = ");
        sb.append(sikenLastMdt);
        sb.append(", bsknSt = ");
        sb.append(bsknSt);
        sb.append(", sindanKeisokuNm = ");
        sb.append(sindanKeisokuNm);
        sb.append(", yoryo = ");
        sb.append(yoryo);
        sb.append(", sikenNextMdt = ");
        sb.append(sikenNextMdt);
        sb.append(", recUpdateId = ");
        sb.append(recUpdateId);
        //v2_2-51 追加開始
        sb.append(", sitenCd = ");
        sb.append(sitenCd);
        sb.append(", sitenRid = ");
        sb.append(sitenRid);
        sb.append(", eigyoCd = ");
        sb.append(eigyoCd);
        sb.append(", eigyoRid = ");
        sb.append(eigyoRid);
        sb.append(", scCd = ");
        sb.append(scCd);
        sb.append(", scRid = ");
        sb.append(scRid);
        sb.append(", billId = ");
        sb.append(billId);
        sb.append(", billRid = ");
        sb.append(billRid);
        sb.append(", floorCd = ");
        sb.append(floorCd);
        sb.append(", floorNm = ");
        sb.append(floorNm);
        sb.append(", ksouchiRid = ");
        sb.append(ksouchiRid);
        //v2_2-51 追加終了
        return sb.toString();
    }
}
/*
 * $Log: AutoLostJudgeOpeStatEntryBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
