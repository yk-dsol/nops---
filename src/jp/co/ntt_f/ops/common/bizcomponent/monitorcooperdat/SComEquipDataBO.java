package jp.co.ntt_f.ops.common.bizcomponent.monitorcooperdat;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.message.cs.common.SComMonitorCooperDataBO;

/**
 * <p>[概 要] 監視装置情報取得用BOです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 平野 学
 */
public class SComEquipDataBO extends AbstractCsMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SComEquipDataBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 監視装置を示す対応装置種別コードです。
     */
    public static final int TAIOU_SOUTI_SHUBETU_EQUIP = 1;

    /**
     * 監視装置ＩＤです
     */
    private String soutiId = null;

    /**
     * センタ接続装置を示す対応装置種別コードです。
     */
    public static final int TAIOU_SOUTI_SHUBETU_CENTER_CONNECT = 2;
    /**
     * 情報転送装置を示す対応装置種別コードです。
     */
    public static final int TAIOU_SOUTI_SHUBETU_INFO_TRANS = 3;
    /**
     * 情報転送装置ユニットを示す対応装置種別コードです。
     */
    public static final int TAIOU_SOUTI_SHUBETU_INFO_TRANS_UNIT = 4;
    /**
     * 簡易ＲＥを示す対応装置種別コードです。
     */
    public static final int TAIOU_SOUTI_SHUBETU_BKUP_RE = 5;

    /**
     * 東西OPC識別CDです。
     */
    private int opssbtCd = NullValueConstants.INT_NULL;

    /**
     * ブロック支店CDです。
     */
    private int sitenCd = NullValueConstants.INT_NULL;

    /**
     * 県域支店CDです。
     */
    private int eigyoCd = NullValueConstants.INT_NULL;

    /**
     * サービスセンタCDです。
     */
    private int scCd = NullValueConstants.INT_NULL;

    /**
     * ビルIDです。
     */
    private String billId;

    /**
     * 設置フロアCDです。
     */
    private int floorCd = NullValueConstants.INT_NULL;

    /**
     * 対応装置種別CDです。
     */
    private int taiouSotisbtCd = NullValueConstants.INT_NULL;

    /**
     * 検索結果を保持するArrayListです。
     */
    private ArrayList result = null;

    /**
     * 検索結果用ArrayList内のマップから監視装置ＩＤを取得するためのキーです。
     */
    public static final String SOUTI_ID = "SOUTI_ID";
    /**
     * 検索結果用ArrayList内のマップから設置フロアＣＤを取得するためのキーです。
     */
    public static final String FLOOR_CODE = "FLOOR_CODE";

    /**
     * 検索結果用ArrayList内のマップから設置フロア名称を取得するためのキーです。
     */
    public static final String FLOOR_NAME = "FLOOR_NAME";

    /**
     * 検索結果用ArrayList内のマップから対応装置種別ＣＤを取得するためのキーです。
     */
    public static final String TAIOU_SOTI_SHUBETU_CODE = "TAIOU_SOTI_SHUBETU_CODE";

    /**
     * 検索結果用ArrayList内のマップから監視装置名称(共有）を取得するためのキーです。
     */
    public static final String SOTI_NAME1 = "SOTI_NAME1";

    /**
     * 検索結果用ArrayList内のマップから監視装置名称(個別）を取得するためのキーです。
     */
    public static final String SOTI_NAME2 = "SOTI_NAME2";

    /**
     * 検索結果用ArrayList内のマップから号器を取得するためのキーです。
     */
    public static final String GOKI = "GOKI";

    /**
     * <p>[概 要] 検索結果１レコード分のMapを追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] キーにはこのクラスの定数を使用してください。</p>
     * @param map 検索結果１レコード分のMap
     */
    public void addResult(Map map) {
        result.add(map);
    }

    /**
     * <p>[概 要] 検索結果のMapを格納したListを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newResult 検索結果
     */
     public void setResult(List newResult) {
         result = (ArrayList)newResult;
     }

    /**
     * <p>[概 要] 検索結果のMapを格納したListを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 検索結果のMapを格納したList
     */
     public List getResult() {
         return result;
     }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SComEquipDataBO() {
        super();
        result = new ArrayList();
    }

    /**
     * <p>[概 要] SComMonitorCooperDataBOをコピー元とするコピーコンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param requestMessage 対象の電文
     */
    public SComEquipDataBO(SComMonitorCooperDataBO requestMessage) {
        super(requestMessage);
        SComMonitorCooperDataBO monitorCooper = (SComMonitorCooperDataBO) requestMessage;
        this.sitenCd = monitorCooper.getSitenKeyCd();
        this.eigyoCd = monitorCooper.getEigyoKeyCd();
        this.scCd = monitorCooper.getScKeyCd();
        this.billId = monitorCooper.getBillKeyId();
        this.floorCd = monitorCooper.getFloorKeyCd();
        result = new ArrayList();
    }

    /**
     * <p>[概 要] SComEquipDataBOをコピー元とするコピーコンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param requestMessage 対象の電文
     */
    public SComEquipDataBO(SComEquipDataBO requestMessage) {
        super(requestMessage);
        SComEquipDataBO equipData = (SComEquipDataBO) requestMessage;
        this.sitenCd = equipData.getSitenCd();
        this.eigyoCd = equipData.getEigyoCd();
        this.scCd = equipData.getScCd();
        this.billId = equipData.getBillId();
        this.floorCd = equipData.getFloorCd();
        result = requestMessage.result;
    }

    /**
     * <p>[概 要] 監視装置ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置ＩＤ
     */
    public String getSoutiId() {
        return soutiId;
    }

    /**
     * <p>[概 要] 監視装置ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSoutiId 監視装置ＩＤ
     */
    public void setSoutiId(String newSoutiId) {
        soutiId = newSoutiId;
    }

    /**
     * <p>[概 要] ブロック支店CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ブロック支店CD
     */
    public int getSitenCd() {
        return sitenCd;
    }

    /**
     * <p>[概 要] ブロック支店CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSitenCd ブロック支店CD
     */
    public void setSitenCd(int newSitenCd) {
        sitenCd = newSitenCd;
    }

    /**
     * <p>[概 要] 県域支店CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域支店CD
     */
    public int getEigyoCd() {
        return eigyoCd;
    }

    /**
     * <p>[概 要] 県域支店CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEigyoCd 県域支店CD
     */
    public void setEigyoCd(int newEigyoCd) {
        eigyoCd = newEigyoCd;
    }

    /**
     * <p>[概 要] サービスセンタCDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サービスセンタCD
     */
    public int getScCd() {
        return scCd;
    }

    /**
     * <p>[概 要] サービスセンタCDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newScCd サービスセンタCD
     */
    public void setScCd(int newScCd) {
        scCd = newScCd;
    }

    /**
     * <p>[概 要] ビルIDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルID
     */
    public String getBillId() {
        return billId;
    }

    /**
     * <p>[概 要] ビルIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillId ビルID
     */
    public void setBillId(String newBillId) {
        billId = newBillId;
    }

    /**
     * <p>[概 要] 設置フロアCDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設置フロアCD
     */
    public int getFloorCd() {
        return floorCd;
    }

    /**
     * <p>[概 要] 設置フロアCDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFloorCd 設置フロアCD
     */
    public void setFloorCd(int newFloorCd) {
        floorCd = newFloorCd;
    }

    /**
     * <p>[概 要] 対応装置種別CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応装置種別CD
     */
    public int getTaiouSotisbtCd() {
        return taiouSotisbtCd;
    }

    /**
     * <p>[概 要] 対応装置種別CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaiouSotisbtCd 対応装置種別CD
     */
    public void setTaiouSotisbtCd(int newTaiouSotisbtCd) {
        taiouSotisbtCd = newTaiouSotisbtCd;
    }

    /**
     * <p>[概 要] 監視装置ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param index 行インデックス
     * @return 監視装置ＩＤ
     */
    public String getSoutiId(int index) {
        HashMap row = (HashMap) result.get(index);
        String soutiID = (String) row.get(SOUTI_ID);
        return soutiID;
    }

    /**
     * <p>[概 要] 設置フロアCDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param index 行インデックス
     * @return 設置フロアCD
     */
    public int getFloorCd(int index) {
        HashMap row = (HashMap) result.get(index);
        Integer floorCode = (Integer) row.get(FLOOR_CODE);
        return floorCode.intValue();
    }

    /**
     * <p>[概 要] 設置フロア名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param index 行インデックス
     * @return 設置フロア名称
     */
    public String getFloorNm(int index) {
        HashMap row = (HashMap) result.get(index);
        String floorNm = (String) row.get(FLOOR_NAME);
        return floorNm;
    }

    /**
     * <p>[概 要] 対応装置種別CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param index 行インデックス
     * @return 対応装置種別CD
     */
    public int getTaiouSotisbtCd(int index) {
        HashMap row = (HashMap) result.get(index);
        Integer taiouSotisbtCode = (Integer) row.get(TAIOU_SOTI_SHUBETU_CODE);
        return taiouSotisbtCode.intValue();
    }

    /**
     * <p>[概 要] 監視装置名称(共有)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param index 行インデックス
     * @return 監視装置名称(共有)
     */
    public String getSotNm1(int index) {
        HashMap row = (HashMap) result.get(index);
        String sotNm1 = (String) row.get(SOTI_NAME1);
        return sotNm1;
    }

    /**
     * <p>[概 要] 監視装置名称(個別)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param index 行インデックス
     * @return 監視装置名称(個別)
     */
    public String getSotNm2(int index) {
        HashMap row = (HashMap) result.get(index);
        String sotNm2 = (String) row.get(SOTI_NAME2);
        return sotNm2;
    }

    /**
     * <p>[概 要] 号器を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param index 行インデックス
     * @return 号器
     */
    public int getGoki(int index) {
        HashMap row = (HashMap) result.get(index);
        Integer goki = (Integer) row.get(GOKI);
        return goki.intValue();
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
        sb.append(", opssbtCd = ");
        sb.append(opssbtCd);
        sb.append(", sitenCd = ");
        sb.append(sitenCd);
        sb.append(", eigyoCd = ");
        sb.append(eigyoCd);
        sb.append(", scCd = ");
        sb.append(scCd);
        sb.append(", billId = ");
        sb.append(billId);
        sb.append(", floorCd = ");
        sb.append(floorCd);
        sb.append(", taiouSotisbtCd = ");
        sb.append(taiouSotisbtCd);

        return sb.toString();

    }
}

/*
 * $Log: SComEquipDataBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
